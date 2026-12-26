#!/usr/bin/env bash
# Compiles and runs your answer files against the test cases in tests/,
# diffing stdout against each expected*.txt.
#
# Usage:
#   scripts/verify.sh                    # verify everything
#   scripts/verify.sh 01-arrays-strings  # verify one stage
#   scripts/verify.sh 01-arrays-strings Q03  # verify one question
#
# Layout expected (built stage by stage, see ROADMAP.md):
#   answers/<stage>/QNN.java       -- public class QNN, a main() that reads
#                                      stdin and writes stdout
#   tests/<stage>/qNN/input*.txt   -- one file per test case
#   tests/<stage>/qNN/expected*.txt -- matching expected output
set -uo pipefail
cd "$(dirname "$0")/.."

STAGE_FILTER="${1:-}"
QUESTION_FILTER="${2:-}"

pass=0
fail=0
skip=0

shopt -s nullglob
for stage_dir in answers/*/; do
  stage=$(basename "$stage_dir")
  if [[ -n "$STAGE_FILTER" && "$stage" != "$STAGE_FILTER" ]]; then
    continue
  fi

  for answer_file in "$stage_dir"*.java; do
    qname=$(basename "$answer_file" .java)
    if [[ -n "$QUESTION_FILTER" && "$qname" != "$QUESTION_FILTER" ]]; then
      continue
    fi

    qname_lc=$(echo "$qname" | tr '[:upper:]' '[:lower:]')
    test_dir="tests/$stage/$qname_lc"
    if [[ ! -d "$test_dir" ]]; then
      echo "SKIP  $stage/$qname (no test cases on file)"
      skip=$((skip+1))
      continue
    fi

    # Unattempted = nothing left once blank lines, comments and the
    # boilerplate (imports/class/main signature/braces) are stripped out.
    code_lines=$(grep -cvE '^[[:space:]]*($|//|import |public class |public static void main)|^[[:space:]]*[{}][[:space:]]*$' "$answer_file")
    if [[ "$code_lines" -eq 0 ]]; then
      echo "SKIP  $stage/$qname (not attempted yet)"
      skip=$((skip+1))
      continue
    fi

    build_dir="$(mktemp -d)"
    if ! javac -d "$build_dir" "$answer_file" 2> "$build_dir/compile.err"; then
      echo "ERROR $stage/$qname -- compile failed:"
      sed 's/^/      /' "$build_dir/compile.err"
      fail=$((fail+1))
      rm -rf "$build_dir"
      continue
    fi

    question_pass=true
    for input_file in "$test_dir"/input*.txt; do
      case_id=$(basename "$input_file" | sed 's/^input//; s/\.txt$//')
      expected_file="$test_dir/expected${case_id}.txt"
      if [[ ! -f "$expected_file" ]]; then
        echo "SKIP  $stage/$qname case '$case_id' (no matching expected file)"
        continue
      fi

      actual="$(mktemp)"
      if ! java -cp "$build_dir" "$qname" < "$input_file" > "$actual" 2>"$build_dir/run.err"; then
        echo "ERROR $stage/$qname case '$case_id' -- runtime error:"
        sed 's/^/      /' "$build_dir/run.err"
        question_pass=false
        rm -f "$actual"
        continue
      fi

      if ! diff -q <(sed -e '$a\' "$actual") <(sed -e '$a\' "$expected_file") >/dev/null 2>&1; then
        echo "FAIL  $stage/$qname case '$case_id'"
        echo "  --- expected ---"
        sed 's/^/      /' "$expected_file" | head -10
        echo "  --- got ---"
        sed 's/^/      /' "$actual" | head -10
        question_pass=false
      fi
      rm -f "$actual"
    done

    if [[ "$question_pass" == true ]]; then
      echo "PASS  $stage/$qname"
      pass=$((pass+1))
    else
      fail=$((fail+1))
    fi
    rm -rf "$build_dir"
  done
done

echo
echo "Passed: $pass  Failed: $fail  Skipped: $skip"
[[ $fail -eq 0 ]]

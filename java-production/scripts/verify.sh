#!/usr/bin/env bash
# Verifies whatever has been built so far:
#   - isolated-stage exercises under answers/<stage>/QNN.java, checked against
#     tests/<stage>/qNN/ (same compile-and-diff approach as java-cp/).
#   - Stage 0 specifically is a real Maven project (not a single .java file),
#     since its practice task is the build tooling itself; it's verified by
#     running `mvn compile exec:java` and diffing stdout, same spirit as the
#     rest but adapted to Maven instead of plain javac.
#   - once project/client-server/ exists, also runs its test suite
#     (mvn test / gradle test) for the current build-up stage.
#
# Usage:
#   scripts/verify.sh                 # verify everything
#   scripts/verify.sh 01-core-java    # verify one isolated stage
#   scripts/verify.sh 01-core-java Q03  # verify one question
set -uo pipefail
cd "$(dirname "$0")/.."

STAGE_FILTER="${1:-}"
QUESTION_FILTER="${2:-}"

pass=0
fail=0
skip=0

shopt -s nullglob

if [[ -z "$STAGE_FILTER" || "$STAGE_FILTER" == "00-environment-setup" ]] &&
   [[ -z "$QUESTION_FILTER" || "$QUESTION_FILTER" == "q01" ]]; then
  stage="00-environment-setup"
  proj_dir="answers/$stage/hello-world"
  main_file="$proj_dir/src/main/java/com/practice/Main.java"
  test_dir="tests/$stage/q01"
  if [[ -f "$proj_dir/pom.xml" && -f "$main_file" ]]; then
    code_lines=$(grep -cvE '^[[:space:]]*($|//|package |import |public class |public static void main)|^[[:space:]]*[{}][[:space:]]*$' "$main_file")
    if [[ "$code_lines" -eq 0 ]]; then
      echo "SKIP  $stage/q01 (not attempted yet)"
      skip=$((skip+1))
    else
      actual="$(mktemp)"
      err="$(mktemp)"
      if ! (cd "$proj_dir" && mvn -q compile exec:java) > "$actual" 2>"$err"; then
        echo "ERROR $stage/q01 -- build/run failed:"
        sed 's/^/      /' "$err"
        fail=$((fail+1))
      elif ! diff -q <(sed -e '$a\' "$actual") <(sed -e '$a\' "$test_dir/expected1.txt") >/dev/null 2>&1; then
        echo "FAIL  $stage/q01"
        fail=$((fail+1))
      else
        echo "PASS  $stage/q01"
        pass=$((pass+1))
      fi
      rm -f "$actual" "$err"
    fi
  fi
fi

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
      [[ -f "$expected_file" ]] || continue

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

if [[ -d project/client-server ]]; then
  echo
  echo "Running project/client-server test suite..."
  if [[ -f project/client-server/pom.xml ]]; then
    (cd project/client-server && mvn -q test) && pass=$((pass+1)) || fail=$((fail+1))
  elif [[ -f project/client-server/build.gradle || -f project/client-server/build.gradle.kts ]]; then
    (cd project/client-server && ./gradlew -q test) && pass=$((pass+1)) || fail=$((fail+1))
  fi
fi

echo
echo "Passed: $pass  Failed: $fail  Skipped: $skip"
[[ $fail -eq 0 ]]

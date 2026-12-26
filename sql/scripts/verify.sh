#!/usr/bin/env bash
# Runs your answer files against the practice DB and checks them against
# the expected output.
#
# Usage:
#   scripts/verify.sh                 # verify everything
#   scripts/verify.sh 01-basics       # verify one stage
#   scripts/verify.sh 01-basics q03   # verify one question
set -uo pipefail
cd "$(dirname "$0")/.."

export PGPASSWORD=practice
CONN=(-h localhost -p 5544 -U practice -d practice)

STAGE_FILTER="${1:-}"
QUESTION_FILTER="${2:-}"

pass=0
fail=0
skip=0

for stage_dir in answers/*/; do
  stage=$(basename "$stage_dir")
  if [[ -n "$STAGE_FILTER" && "$stage" != "$STAGE_FILTER" ]]; then
    continue
  fi

  for answer_file in "$stage_dir"*.sql; do
    [[ -e "$answer_file" ]] || continue
    qname=$(basename "$answer_file" .sql)
    if [[ -n "$QUESTION_FILTER" && "$qname" != "$QUESTION_FILTER" ]]; then
      continue
    fi

    expected_csv="expected/$stage/$qname.csv"
    if [[ ! -f "$expected_csv" ]]; then
      echo "SKIP  $stage/$qname (no expected output on file)"
      skip=$((skip+1))
      continue
    fi

    # Treat an untouched template as "not attempted" rather than a failure.
    if grep -qx -- '-- your answer here' "$answer_file" && \
       [[ $(grep -vc '^\s*--' "$answer_file") -eq 0 ]]; then
      echo "SKIP  $stage/$qname (not attempted yet)"
      skip=$((skip+1))
      continue
    fi

    order_mode="any"
    order_file="expected/$stage/$qname.order"
    [[ -f "$order_file" ]] && order_mode=$(cat "$order_file")

    # A .rollback marker means this question's answer mutates data (INSERT/UPDATE/
    # DELETE/CREATE/etc). Run it inside a transaction that always gets rolled back,
    # so whatever the answer does to the shared DB is undone once we've captured its
    # output -- the student never has to remember to do this themselves.
    rollback_marker="expected/$stage/$qname.rollback"

    actual_csv="$(mktemp)"
    err_log="$(mktemp)"
    if [[ -f "$rollback_marker" ]]; then
      run_ok=0
      { echo "BEGIN;"; cat "$answer_file"; echo "ROLLBACK;"; } | \
        psql "${CONN[@]}" -v ON_ERROR_STOP=1 -X -q -A -F',' -t > "$actual_csv" 2>"$err_log" && run_ok=1
    else
      run_ok=0
      psql "${CONN[@]}" -v ON_ERROR_STOP=1 -X -q -A -F',' -t -f "$answer_file" > "$actual_csv" 2>"$err_log" && run_ok=1
    fi
    if [[ "$run_ok" -ne 1 ]]; then
      echo "ERROR $stage/$qname -- query failed:"
      sed 's/^/      /' "$err_log"
      fail=$((fail+1))
      rm -f "$actual_csv" "$err_log"
      continue
    fi
    rm -f "$err_log"

    if [[ "$order_mode" == "strict" ]]; then
      cmp_actual="$actual_csv"
      cmp_expected="$expected_csv"
    else
      cmp_actual="$(mktemp)"; sort "$actual_csv" > "$cmp_actual"
      cmp_expected="$(mktemp)"; sort "$expected_csv" > "$cmp_expected"
    fi

    if diff -q "$cmp_actual" "$cmp_expected" >/dev/null 2>&1; then
      echo "PASS  $stage/$qname"
      pass=$((pass+1))
    else
      echo "FAIL  $stage/$qname"
      echo "  --- expected ---"
      sed 's/^/      /' "$cmp_expected" | head -10
      echo "  --- got ---"
      sed 's/^/      /' "$cmp_actual" | head -10
      fail=$((fail+1))
    fi
    rm -f "$actual_csv"
    [[ "$cmp_actual" != "$actual_csv" ]] && rm -f "$cmp_actual" "$cmp_expected"
  done
done

echo
echo "Passed: $pass  Failed: $fail  Skipped: $skip"
[[ $fail -eq 0 ]]

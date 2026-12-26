#!/usr/bin/env bash
# Runs your DDL answer against a fresh, empty schema, then runs that
# question's structural checks (information_schema/pg_catalog assertions)
# against what you built. A check script is written to return rows only for
# violated requirements -- zero rows out means every requirement is met.
#
# This is a different grading style from the sql/ module: there's no single
# "correct" row-for-row output for a schema design, so instead of diffing a
# CSV, we assert the structural properties the question asked for (the right
# tables/columns exist, the right keys/constraints/relationships exist).
# Your design is free to differ from reference/ in naming or extra columns,
# as long as it satisfies the checks.
#
# Usage:
#   scripts/verify.sh                                 # verify everything
#   scripts/verify.sh 01-normalization-and-keys        # verify one stage
#   scripts/verify.sh 01-normalization-and-keys q03    # verify one question
set -uo pipefail
cd "$(dirname "$0")/.."

export PGPASSWORD=design
CONN=(-h localhost -p 5545 -U design -d design)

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

    checks_file="checks/$stage/$qname.sql"
    if [[ ! -f "$checks_file" ]]; then
      echo "SKIP  $stage/$qname (no checks on file)"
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

    err_log="$(mktemp)"
    psql "${CONN[@]}" -v ON_ERROR_STOP=1 -X -q -c \
      "DROP SCHEMA IF EXISTS design CASCADE; CREATE SCHEMA design;" >/dev/null 2>"$err_log"

    ddl_ok=0
    { echo "SET search_path TO design;"; cat "$answer_file"; } | \
      psql "${CONN[@]}" -v ON_ERROR_STOP=1 -X -q > /dev/null 2>"$err_log" && ddl_ok=1

    if [[ "$ddl_ok" -ne 1 ]]; then
      echo "ERROR $stage/$qname -- your DDL failed to run:"
      sed 's/^/      /' "$err_log"
      fail=$((fail+1))
      rm -f "$err_log"
      continue
    fi

    violations="$(mktemp)"
    { echo "SET search_path TO design;"; cat "$checks_file"; } | \
      psql "${CONN[@]}" -v ON_ERROR_STOP=1 -X -q -A -F' | ' -t > "$violations" 2>"$err_log"
    check_ok=$?

    if [[ "$check_ok" -ne 0 ]]; then
      echo "ERROR $stage/$qname -- the check script itself failed:"
      sed 's/^/      /' "$err_log"
      fail=$((fail+1))
      rm -f "$err_log" "$violations"
      continue
    fi
    rm -f "$err_log"

    if [[ -s "$violations" ]]; then
      echo "FAIL  $stage/$qname -- unmet requirements:"
      sed 's/^/      - /' "$violations"
      fail=$((fail+1))
    else
      echo "PASS  $stage/$qname"
      pass=$((pass+1))
    fi
    rm -f "$violations"
  done
done

echo
echo "Passed: $pass  Failed: $fail  Skipped: $skip"
[[ $fail -eq 0 ]]

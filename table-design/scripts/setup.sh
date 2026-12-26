#!/usr/bin/env bash
# Starts the scratch Postgres used to check your table-design answers.
# Unlike the sql/ module, this database holds no seed data -- every question
# gets a fresh, empty schema right before your DDL runs against it.
set -euo pipefail
cd "$(dirname "$0")/.."

docker compose up -d

echo -n "Waiting for Postgres to be ready"
for _ in $(seq 1 30); do
  if docker exec table_design_db pg_isready -U design -d design >/dev/null 2>&1; then
    echo " - ready."
    exit 0
  fi
  echo -n "."
  sleep 1
done

echo
echo "Postgres did not become ready in time. Check 'docker compose logs'."
exit 1

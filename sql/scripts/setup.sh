#!/usr/bin/env bash
# Spins up the practice Postgres instance and (re)loads schema + seed data.
set -euo pipefail
cd "$(dirname "$0")/.."

echo "Starting Postgres container..."
docker compose up -d

echo "Waiting for Postgres to be ready..."
until docker compose exec -T postgres pg_isready -U practice -d practice >/dev/null 2>&1; do
  sleep 1
done

export PGPASSWORD=practice
PSQL=(psql -h localhost -p 5544 -U practice -d practice -v ON_ERROR_STOP=1)

echo "Applying schema (drops and recreates all tables)..."
"${PSQL[@]}" -f db/schema.sql

echo "Loading seed data..."
"${PSQL[@]}" -f db/seed.sql

echo
echo "Done. Connect with:"
echo "  PGPASSWORD=practice psql -h localhost -p 5544 -U practice -d practice"

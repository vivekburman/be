#!/usr/bin/env bash
# Checks that a JDK + build tool are available, then brings up any service
# a build-up stage under project/ needs (currently: Postgres for
# project/client-server/, added in Stage 5).
set -euo pipefail
cd "$(dirname "$0")/.."

# Check more than PATH presence: macOS ships a `java`/`javac` stub that
# `command -v` finds even with no JDK installed, but that fails when run.
if ! java -version >/dev/null 2>&1 || ! javac -version >/dev/null 2>&1; then
  echo "java/javac not found or not working. Install a JDK (17+) and retry." >&2
  exit 1
fi
echo "Found: $(java -version 2>&1 | head -n1)"

if command -v mvn >/dev/null 2>&1; then
  echo "Found: $(mvn -v | head -n1)"
elif command -v gradle >/dev/null 2>&1; then
  echo "Found: $(gradle -v | grep Gradle | head -n1)"
else
  echo "No Maven or Gradle found on PATH. Install one before Stage 0's project setup." >&2
  exit 1
fi

if [[ -f project/client-server/docker-compose.yml ]]; then
  if ! command -v docker >/dev/null 2>&1; then
    echo "Docker not found -- needed for project/client-server/'s Postgres (Stage 5+)." >&2
    exit 1
  fi
  echo "Starting project/client-server/'s Postgres container..."
  (cd project/client-server && docker compose up -d)
  until (cd project/client-server && docker compose exec -T postgres pg_isready -U practice -d java_production) >/dev/null 2>&1; do
    sleep 1
  done
  echo "Postgres ready on localhost:5545/java_production."
fi

echo "Ready. See README.md for the workflow once stages are built."

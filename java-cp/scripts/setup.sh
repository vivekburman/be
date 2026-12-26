#!/usr/bin/env bash
# Checks that a JDK is available. No DB/server needed for this repo.
set -euo pipefail

# Check more than PATH presence: macOS ships a `java`/`javac` stub that
# `command -v` finds even with no JDK installed, but that fails when run.
if ! java -version >/dev/null 2>&1 || ! javac -version >/dev/null 2>&1; then
  echo "java/javac not found or not working. Install a JDK (17+) and retry." >&2
  exit 1
fi

echo "Found: $(java -version 2>&1 | head -n1)"
echo "Ready. See README.md for the workflow once stages are built."

#!/usr/bin/env bash
set -euo pipefail

OUT_DIR="out"

if [ ! -d "$OUT_DIR" ]; then
  echo "Build output not found. Run ./build.sh first."
  exit 1
fi

echo "Running Snake and Ladder..."
java -cp "$OUT_DIR" com.snakeandladder.Main "$@"

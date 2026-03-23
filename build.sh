#!/usr/bin/env bash
set -euo pipefail

SRC_DIR="src/main/java"
OUT_DIR="out"

echo "Compiling Java sources from $SRC_DIR to $OUT_DIR"
mkdir -p "$OUT_DIR"

FILES=$(find "$SRC_DIR" -name "*.java")
if [ -z "$FILES" ]; then
  echo "No Java source files found in $SRC_DIR"
  exit 1
fi

javac -d "$OUT_DIR" $FILES

echo "Compilation finished. Classes are in $OUT_DIR"

#!/usr/bin/env bash
# Compile and run every Java reference solution under _JAVA (assert-based).
# Usage: bash _JAVA/selftest.sh
set -u
cd "$(dirname "$0")"
java -ea 2>&1 | head -1 >/dev/null || { echo "java not found"; exit 1; }
pass=0; fail=0
for src in D*.java; do
  cls="${src%.java}"
  if javac -d . "$src" 2>/tmp/javac-err.txt && java -ea "$cls" >/tmp/java-out.txt 2>&1; then
    echo "PASS  $src : $(tail -1 /tmp/java-out.txt)"
    pass=$((pass+1))
  else
    echo "FAIL  $src"
    cat /tmp/javac-err.txt /tmp/java-out.txt
    fail=$((fail+1))
  fi
  rm -f "$cls".class
done
echo "--- $pass passed, $fail failed (Java, -ea active) ---"
[ "$fail" -eq 0 ]
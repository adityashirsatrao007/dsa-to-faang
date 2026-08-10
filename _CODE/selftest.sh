#!/usr/bin/env bash
# Run every reference solution; require zero warnings.
# Usage: bash _CODE/selftest.sh
set -uo pipefail
cd "$(dirname "$0")/../_CODE" || exit 1
failed=0
for f in *.py; do
  if python3 -W error "$f" > /dev/null 2>&1; then
    echo "PASS  $f"
  else
    echo "FAIL  $f"
    python3 -W error "$f" 2>&1 | tail -3
    failed=1
  fi
done
[ $failed -eq 0 ] && echo "--- all reference solutions pass ---"
exit $failed
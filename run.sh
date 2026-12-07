#!/usr/bin/env bash
# Run one day against inputs/dayNN.txt:   ./run.sh 1
# Test one day against its examples:      ./run.sh test 1
set -euo pipefail
cd "$(dirname "$0")"
if [ "${1:-}" = test ]; then
    nn=$(printf '%02d' "$((10#$2))")
    exec mvn -q test -Dtest="Day${nn}Test" -Dsurefire.failIfNoSpecifiedTests=false
fi
exec mvn -q compile exec:java -Dexec.args="$*"

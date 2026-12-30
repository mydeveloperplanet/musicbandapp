#!/usr/bin/env bash

set -euo pipefail

# Separates expected skips of manual tests from real results in "Statistics by Tag".
exec robot --outputdir results \
    --tagstatcombine 'STD.* NOT manual:Automated' \
    --tagdoc 'manual:Executed by hand; see tests/manual-test-cases.md' \
    "$@" tests

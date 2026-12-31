#!/usr/bin/env bash

set -euo pipefail

# Any lint finding fails the run before a browser starts.
robocop check --config robocop.toml tests

# Separates expected skips of manual tests from real results in "Statistics by Tag".
exec robot --outputdir results \
    --tagstatcombine 'STD.* NOT manual:Automated' \
    --tagdoc 'manual:Executed by hand; see tests/manual-test-cases.md' \
    "$@" tests

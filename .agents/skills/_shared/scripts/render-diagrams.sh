#!/usr/bin/env bash
# Renders all PlantUML diagrams in a directory to SVG (next to the .puml sources).
# Usage: render-diagrams.sh [diagrams-dir]   (e.g. docs/srs/diagrams, docs/sdd/diagrams)
set -euo pipefail

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
DIAGRAMS_DIR="${1:-docs/srs/diagrams}"

shopt -s nullglob
files=("$DIAGRAMS_DIR"/*.puml)
if [ ${#files[@]} -eq 0 ]; then
  echo "No .puml files found in $DIAGRAMS_DIR" >&2
  exit 1
fi

java -jar "$SCRIPT_DIR/plantuml.jar" -tsvg -charset UTF-8 -failfast2 "${files[@]}"
echo "Rendered ${#files[@]} diagram(s) to SVG in $DIAGRAMS_DIR"

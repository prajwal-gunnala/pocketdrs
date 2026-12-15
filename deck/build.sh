#!/usr/bin/env bash
# Renders deck/src/pitch.html to deck/PocketDRS_Pitch_Deck.pdf using headless Chrome.
set -euo pipefail
cd "$(dirname "$0")"
google-chrome --headless=new --disable-gpu --no-pdf-header-footer \
  --print-to-pdf="$PWD/PocketDRS_Pitch_Deck.pdf" "file://$PWD/src/pitch.html"

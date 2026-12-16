#!/bin/bash
BASE="/run/media/clash/UTASHI/media/c_l_a_s_h/UTASHI/сборки ек/ElementCraft"
PLUGINS_DIR="$BASE/plugins"
OUT="$BASE/_decomp"
CFR="$BASE/cfr.jar"

if [ ! -f "$CFR" ]; then
  echo "ERROR: cfr.jar not found at $CFR"
  echo "Download it from https://www.cfr.fr/ and place it in $BASE/"
  exit 1
fi

mkdir -p "$OUT"

for jar in "$PLUGINS_DIR"/*.jar; do
  name=$(basename "$jar" .jar)
  echo "Decompiling: $name"
  mkdir -p "$OUT/$name"
  java -jar "$CFR" "$jar" --outputdir "$OUT/$name" 2>/dev/null
  if [ $? -ne 0 ]; then
    echo "  WARNING: $name may have failed"
  fi
done

echo "ALL DONE"
#!/bin/bash
# Procyon Decompiler Script
# Decompiles ALL plugins and merges into _decomp/

PROCYON="/usr/share/java/procyon-decompiler.jar"
BASE="/run/media/clash/UTASHI/media/c_l_a_s_h/UTASHI/сборки ек/ElementCraft"
PLUGINS_DIR="$BASE/plugins"
OUT="$BASE/_decomp"

if [ ! -f "$PROCYON" ]; then
  echo "ERROR: Procyon not found at $PROCYON"
  exit 1
fi

mkdir -p "$OUT"

total=$(find "$PLUGINS_DIR" -maxdepth 1 -name "*.jar" | wc -l)
current=0
success=0
failed=0

for jar in "$PLUGINS_DIR"/*.jar; do
  [ -f "$jar" ] || continue
  current=$((current + 1))
  name=$(basename "$jar" .jar)
  out_dir="$OUT/$name"

  echo "[$current/$total] Decompiling: $name"
  mkdir -p "$out_dir"
  java -jar "$PROCYON" -o "$out_dir" "$jar" 2>/dev/null

  if [ $? -eq 0 ] && [ "$(ls -A "$out_dir" 2>/dev/null)" ]; then
    echo "  OK"
    success=$((success + 1))
  else
    echo "  FAILED"
    failed=$((failed + 1))
  fi
done

echo ""
echo "=============================="
echo "DONE: $success OK | $failed FAILED"
echo "Output: $OUT"
echo "=============================="

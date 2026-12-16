#!/bin/bash
# CFR Decompiler Script
# Downloads CFR if missing, then decompiles all plugins

BASE="$(cd "$(dirname "$0")" && pwd)"
PLUGINS_DIR="$BASE/plugins"
OUT="$BASE/_decomp"
CFR="$BASE/cfr.jar"
CFR_URL="https://downloads.sourceforge.net/project/cfr/0.152/cfr_0_152.jar"

# --- Download CFR if missing ---
if [ ! -f "$CFR" ]; then
  echo "CFR not found. Downloading..."
  mkdir -p "$BASE"
  if command -v wget &>/dev/null; then
    wget -q --show-progress -O "$CFR" "$CFR_URL" 2>&1
  elif command -v curl &>/dev/null; then
    curl -L -o "$CFR" "$CFR_URL"
  else
    echo "ERROR: wget or curl required to download CFR"
    exit 1
  fi
  if [ ! -f "$CFR" ] || [ ! -s "$CFR" ]; then
    echo "ERROR: Failed to download cfr.jar"
    exit 1
  fi
  echo "CFR downloaded: $CFR"
else
  echo "CFR found: $CFR"
fi

# --- Check Java ---
if ! command -v java &>/dev/null; then
  echo "ERROR: Java is required but not found"
  exit 1
fi

# --- Count plugins ---
jar_count=$(find "$PLUGINS_DIR" -maxdepth 1 -name "*.jar" | wc -l)
if [ "$jar_count" -eq 0 ]; then
  echo "ERROR: No .jar files found in $PLUGINS_DIR"
  exit 1
fi
echo "Found $jar_count plugin(s) to decompile"

# --- Create output dir ---
mkdir -p "$OUT"

# --- Decompile ---
success=0
failed=0
skipped=0

for jar in "$PLUGINS_DIR"/*.jar; do
  [ -f "$jar" ] || continue
  name=$(basename "$jar" .jar)
  out_dir="$OUT/$name"

  echo ""
  echo "[$((++success + failed))/$jar_count] Decompiling: $name"

  # Skip if already decompiled and --force not set
  if [ -d "$out_dir" ] && [ "$(ls -A "$out_dir" 2>/dev/null)" ] && [ "${FORCE:-0}" != "1" ]; then
    echo "  SKIP: already decompiled (use FORCE=1 to overwrite)"
    ((skipped++))
    continue
  fi

  mkdir -p "$out_dir"

  # Run CFR with useful options
  java -jar "$CFR" "$jar" \
    --outputdir "$out_dir" \
    --decimals \
    --showcast \
    --deobfuscator \
    --strip-offset-lines \
    2>/dev/null

  if [ $? -eq 0 ] && [ "$(ls -A "$out_dir" 2>/dev/null)" ]; then
    echo "  OK: $(find "$out_dir" -name "*.java" | wc -l) .java files"
    ((success++))
  else
    echo "  FAILED"
    ((failed++))
  fi
done

echo ""
echo "=============================="
echo "DONE: $success OK | $failed FAILED | $skipped SKIPPED"
echo "Output: $OUT"
echo "=============================="

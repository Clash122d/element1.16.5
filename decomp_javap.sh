#!/bin/bash
# javap Decompiler Script
# Uses built-in JDK javap to decompile all plugins to readable Java

BASE="$(cd "$(dirname "$0")" && pwd)"
PLUGINS_DIR="$BASE/plugins"
OUT="$BASE/_decomp"

# Check Java
if ! command -v javap &>/dev/null; then
  echo "ERROR: Java (javap) is required but not found"
  exit 1
fi

# Count plugins
jar_count=$(find "$PLUGINS_DIR" -maxdepth 1 -name "*.jar" | wc -l)
if [ "$jar_count" -eq 0 ]; then
  echo "ERROR: No .jar files found in $PLUGINS_DIR"
  exit 1
fi
echo "Found $jar_count plugin(s) to decompile"

# Create output dir
mkdir -p "$OUT"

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

  # Extract jar to temp dir
  tmp_dir=$(mktemp -d)
  unzip -q -o "$jar" -d "$tmp_dir" 2>/dev/null

  if [ ! "$(find "$tmp_dir" -name '*.class' | head -1)" ]; then
    echo "  FAILED: not a valid jar"
    rm -rf "$tmp_dir"
    ((failed++))
    continue
  fi

  # Find all class files
  class_files=$(find "$tmp_dir" -name "*.class" 2>/dev/null)
  class_count=$(echo "$class_files" | grep -c ".class" 2>/dev/null || echo 0)

  if [ "$class_count" -eq 0 ]; then
    echo "  FAILED: no .class files found"
    rm -rf "$tmp_dir"
    ((failed++))
    continue
  fi

  echo "  Found $class_count .class files"

  # Create java output dir
  java_out="$out_dir/src"
  mkdir -p "$java_out"

  # Decompile each class
  decompiled=0
  while IFS= read -r class_file; do
    # Convert class path to java path
    rel_path="${class_file#$tmp_dir/}"
    rel_path="${rel_path%.class}"
    # Convert to file path
    java_file="$java_out/${rel_path}.java"
    java_dir=$(dirname "$java_file")
    mkdir -p "$java_dir"

    # Run javap with readable output
    javap -p -c "$class_file" > "$java_file" 2>/dev/null
    if [ $? -eq 0 ] && [ -s "$java_file" ]; then
      ((decompiled++))
    else
      rm -f "$java_file"
    fi
  done <<< "$class_files"

  rm -rf "$tmp_dir"

  if [ "$decompiled" -gt 0 ]; then
    echo "  OK: $decompiled/$class_count .java files"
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

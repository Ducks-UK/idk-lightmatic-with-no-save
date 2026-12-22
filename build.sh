#!/usr/bin/env bash
set -euo pipefail

cd "$(dirname "$0")"

source_jar="${1:?Usage: ./build.sh path/to/litematica-fabric-26.3-0.29.2.jar}"
output_jar="build/output/litematica-fabric-26.3-0.29.2-save-guard.jar"

if [[ ! -f "$source_jar" ]]; then
    printf 'Input jar not found: %s\n' "$source_jar" >&2
    exit 1
fi

python3 tools/verify_targets.py "$source_jar"

rm -rf build/classes build/stubs build/test-classes
mkdir -p build/classes build/stubs build/test-classes

find src/stubs -name '*.java' -print0 |
    xargs -0 javac --release 25 -d build/stubs

find src/patch -name '*.java' -print0 |
    xargs -0 javac --release 25 -classpath build/stubs -d build/classes

find src/test -name '*.java' -print0 |
    xargs -0 javac --release 25 -classpath "build/classes:build/stubs" -d build/test-classes

java -classpath "build/test-classes:build/classes:build/stubs" \
    fi.dy.masa.litematica.mixin.server.SaveRestrictionTest
java -classpath "build/test-classes:build/classes:build/stubs" \
    fi.dy.masa.litematica.mixin.server.MixinContractTest

javac --release 25 -d build/test-classes tools/OverlayIcon.java
java -Djava.awt.headless=true -classpath build/test-classes \
    OverlayIcon "$source_jar" build/patch/assets/litematica/icon.png

python3 tools/package_jar.py "$source_jar" build/classes \
    build/patch/assets/litematica/icon.png "$output_jar"
printf 'Built %s\n' "$output_jar"

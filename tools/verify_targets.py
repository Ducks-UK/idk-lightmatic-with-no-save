#!/usr/bin/env python3
import re
import subprocess
import sys


TARGETS = (
    (
        "fi.dy.masa.litematica.gui.GuiSchematicSaveBase",
        "createButton",
        "(IILfi/dy/masa/litematica/gui/GuiSchematicSaveBase$ButtonType;)I",
    ),
    (
        "fi.dy.masa.litematica.util.SchematicUtils",
        "saveSchematic",
        "(Z)Z",
    ),
    (
        "fi.dy.masa.litematica.util.SchematicUtils",
        "saveAreaSelectionToSchematic",
        "(Lfi/dy/masa/litematica/selection/AreaSelection;"
        "Lnet/minecraft/world/level/Level;)Z",
    ),
    (
        "fi.dy.masa.litematica.gui.GuiSchematicSave$ButtonListener",
        "actionPerformedWithButton",
        "(Lfi/dy/masa/malilib/gui/button/ButtonBase;I)V",
    ),
)


def fail(message):
    raise SystemExit(message)


def main():
    if len(sys.argv) != 2:
        fail("Usage: verify_targets.py INPUT.jar")

    jar_path = sys.argv[1]
    for class_name, method_name, descriptor in TARGETS:
        result = subprocess.run(
            ["javap", "-p", "-s", "-classpath", jar_path, class_name],
            check=False,
            capture_output=True,
            text=True,
        )
        if result.returncode:
            fail(f"Could not inspect {class_name}: {result.stderr.strip()}")

        method_pattern = re.compile(rf"\b{re.escape(method_name)}\s*\(")
        lines = result.stdout.splitlines()
        found = any(
            method_pattern.search(line)
            and index + 1 < len(lines)
            and lines[index + 1].strip() == f"descriptor: {descriptor}"
            for index, line in enumerate(lines)
        )
        if not found:
            fail(
                f"Expected {class_name}.{method_name}{descriptor} "
                "in the input jar"
            )
        print(f"Verified {class_name}.{method_name}{descriptor}")


if __name__ == "__main__":
    main()

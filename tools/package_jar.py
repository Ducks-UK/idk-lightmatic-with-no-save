#!/usr/bin/env python3
import json
import sys
from pathlib import Path
from zipfile import ZipFile


PATCH_CLASSES = (
    "fi/dy/masa/litematica/mixin/server/SaveRestriction.class",
    "fi/dy/masa/litematica/mixin/server/SaveSchematicButtonMixin.class",
    "fi/dy/masa/litematica/mixin/server/SaveSchematicEntryPointsMixin.class",
    "fi/dy/masa/litematica/mixin/server/SaveSchematicListenerMixin.class",
    "fi/dy/masa/litematica/mixin/server/ReflexMetricsMixin.class",
)
CLIENT_MIXINS = (
    "server.SaveSchematicButtonMixin",
    "server.SaveSchematicEntryPointsMixin",
    "server.SaveSchematicListenerMixin",
    "server.ReflexMetricsMixin",
)
MOD_DISPLAY_NAME = "LitematicaNoSave"
MOD_AUTHORS = ["Masa & Ducks_UK"]
ICON_ENTRY = "assets/litematica/icon.png"


def fail(message):
    raise SystemExit(message)


def main():
    if len(sys.argv) != 5:
        fail("Usage: package_jar.py INPUT.jar CLASS_DIR ICON.png OUTPUT.jar")

    source = Path(sys.argv[1])
    class_dir = Path(sys.argv[2])
    icon = Path(sys.argv[3])
    output = Path(sys.argv[4])
    if not source.is_file():
        fail(f"Input jar not found: {source}")
    if not icon.is_file():
        fail(f"Overlay icon not found: {icon}")
    if source.resolve() == output.resolve():
        fail("Output jar must not overwrite the input jar")

    output.parent.mkdir(parents=True, exist_ok=True)
    with ZipFile(source, "r") as original:
        names = set(original.namelist())
        if any(name in names for name in PATCH_CLASSES):
            fail("Input jar already contains patch classes")

        signatures = [
            name for name in names
            if name.upper().startswith("META-INF/")
            and name.upper().endswith((".SF", ".RSA", ".DSA", ".EC"))
        ]
        if signatures:
            fail("Refusing to modify a signed jar: " + ", ".join(signatures))

        mod = json.loads(original.read("fabric.mod.json"))
        if mod.get("id") != "litematica" or mod.get("version") != "0.29.2":
            fail("Expected Litematica version 0.29.2")
        if mod.get("depends", {}).get("minecraft") != ">=26.3 <26.4":
            fail("Expected the Minecraft 26.3 build")
        if not isinstance(mod.get("authors", []), list):
            fail("Expected the mod authors field to be a list")
        mod["name"] = MOD_DISPLAY_NAME
        mod["authors"] = MOD_AUTHORS

        config = json.loads(original.read("mixins.litematica.json"))
        if not isinstance(config.get("client"), list):
            fail("Expected a client mixin list in mixins.litematica.json")
        for mixin in CLIENT_MIXINS:
            if mixin not in config["client"]:
                config["client"].append(mixin)

        with ZipFile(output, "w") as patched:
            for entry in original.infolist():
                contents = original.read(entry.filename)
                if entry.filename == "fabric.mod.json":
                    contents = (json.dumps(mod, indent=4) + "\n").encode()
                elif entry.filename == ICON_ENTRY:
                    contents = icon.read_bytes()
                elif entry.filename == "mixins.litematica.json":
                    contents = (json.dumps(config, indent=4) + "\n").encode()
                patched.writestr(entry, contents)

            for entry in PATCH_CLASSES:
                class_file = class_dir / entry
                if not class_file.is_file():
                    fail(f"Missing compiled patch class: {class_file}")
                patched.write(class_file, entry)

    with ZipFile(output, "r") as patched:
        output_names = set(patched.namelist())
        if not set(PATCH_CLASSES).issubset(output_names):
            fail("Patched jar is missing a patch class")
        output_config = json.loads(patched.read("mixins.litematica.json"))
        if not set(CLIENT_MIXINS).issubset(set(output_config["client"])):
            fail("Patched mixin configuration is incomplete")
        output_mod = json.loads(patched.read("fabric.mod.json"))
        if output_mod.get("name") != MOD_DISPLAY_NAME or output_mod.get("authors") != MOD_AUTHORS:
            fail("Patched mod display name or authors are incorrect")


if __name__ == "__main__":
    main()

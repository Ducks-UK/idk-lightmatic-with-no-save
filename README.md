# idk Lightmatic With No Save

A small client-side patch for Litematica Fabric 0.29.2 on Minecraft 26.3. It appears in Mod Menu as **LitematicaNoSave**, authored by **Masa & Ducks_UK**.

The Save Schematic button is hidden and schematic-save entrypoints are blocked while connected to a remote multiplayer server or while holding a stick in either hand. Singleplayer saving remains available when no stick is held. The built jar overlays a large red X on Litematica's icon.

## Hide the Reflex metrics overlay

The `[Reflex Pipeline]` overlay is produced by the separate Minecraft-Reflex mod. When both mods are installed, this patch suppresses its live-metrics display while leaving Reflex's frame pacing and latency features enabled. The integration is optional and has no effect when Minecraft-Reflex is absent. If using Minecraft-Reflex without this patched Litematica jar, set `showLatencyMetrics` to `false` in the Dawn instance's `config/reflex.json`; a minimal preset is included at [`client-config/reflex.json`](client-config/reflex.json).

The build downloads the exact upstream Modrinth jar, verifies its SHA-256, confirms the injected method signatures against that jar, compiles the patch mixins with Java 25, and packages a patched jar. The compile-only API stubs under `src/stubs` are not included in the output.

## Build

Requires Java 25 and Python 3. Run:

```sh
./build.sh path/to/litematica-fabric-26.3-0.29.2.jar
```

The patched jar is written to `build/output/`. The GitHub Actions workflow downloads and verifies the upstream jar, runs the same build and tests, then uploads the patched jar as a workflow artifact.

# City Bloxx portability work

## Confirmed from the supplied Nokia 6300 JAR

The manifest declares **CLDC 1.0 + MIDP 2.0**. The bytecode references these API families:

- Standard MIDP UI: Canvas, Graphics, Image, Form, Command and TextField.
- RMS: RecordStore.
- JSR-184 / M3G: Graphics3D, Loader, World, Mesh, Camera and Transform.
- JSR-135 / MMAPI: Manager, Player, PlayerListener and VolumeControl.
- Nokia extensions:
  - `com.nokia.mid.ui.FullCanvas` in the game canvas.
  - `com.nokia.mid.ui.DirectUtils` for a transformed image draw.
  - `com.nokia.mid.ui.DeviceControl.startVibra` for vibration.
  - A Nokia localization/platform helper whose static initializer reads the `Nokia-Platform` manifest attribute and calls `System.exit(0)` if the runtime platform does not match. `g.java` calls this helper for localized strings, so the dependency must be removed from the portable build.

## Work started in this branch

The portable compatibility helpers are in `portable/src/cityblox/compat`:

- `OptionalApis` probes optional API classes without importing them.
- `RuntimeProfile` reads standard Java ME properties and the actual Canvas dimensions.
- `KeyMapper` translates runtime key codes to game actions; it does not assume Nokia numeric key codes.
- `Localization` reads the indexed `lang.*` resource format without loading the Nokia platform-checking helper.
- `Haptics` defines an optional vibration service with a silent default, so vibration is never required for gameplay.
- `NokiaGraphicsCompat` replaces the specific Nokia horizontal-flip operation with standard MIDP 2.0 image-region drawing.
- `portable/src/p.java` is a drop-in portable replacement for the Nokia `FullCanvas` class. It uses standard MIDP `Canvas` and `CommandListener` APIs, retaining game callbacks and softkey label painting.
- `portable/src/b.java` is a drop-in replacement for the Nokia vibration wrapper. It defaults to silent haptics and allows an optional runtime adapter through `setHaptics`.

These are support classes and replacement source files, not yet a complete game build. The new `p.java` and `b.java` replacements were compiled together against a minimal local MIDP API stub (including `Canvas`, `CommandListener`, `Display`, and the game-facing interfaces); this catches Java syntax and basic signature mismatches but is not a substitute for compiling against a real CLDC/MIDP SDK.

## Next integration steps

1. The portable canvas and vibration wrappers now exist as replacement source files under `portable/src`. The Canvas replacement also now preserves the original Nokia `-6`/`-7` softkey dispatch to the left/right MIDP Commands. They still need to be selected by a portable build.
2. `portable/src/g.java` now preserves the game's resource-index and asset-loading logic while routing localized text lookups to `cityblox.compat.Localization`. It no longer imports or invokes `com.nokia.mid.appl.bloxx.a`, so the Nokia manifest/platform guard and `System.exit(0)` path are bypassed in this portable source set. The language resource files themselves are not copied into the repository; packaging still needs a lawful source for them.
3. The only `DirectGraphics` call found in `House.java` uses `FLIP_HORIZONTAL` (`0x2000`) with a `LEFT | TOP` anchor. `NokiaGraphicsCompat.drawHorizontalFlip` maps this to MIDP 2.0 `Graphics.drawRegion(..., Sprite.TRANS_MIRROR, ..., Graphics.LEFT | Graphics.TOP)`. The original `House.java` call still needs to be changed in the portable game source.
4. Isolate M3G and MMAPI behind optional services. Do not load either API during startup when it is absent.
5. Determine whether the M3G scene can be replaced with a 2D renderer on MIDP-only devices.
6. Build against a real CLDC 1.0 / MIDP 2.0 SDK and test on more than one emulator/runtime.

## Important status

No complete portable game build or playable JAR is produced yet. The original decompiled classes remain reference material. The next step is integration and compilation against a real Java ME SDK.

## Source and licensing

The original Nokia game assets and decompiled code are not copied into the new compatibility package. Before publishing original game assets, music, or decompiled game code, confirm redistribution rights. New compatibility code can be licensed independently.


## Latest dependency assessment

`PORTABLE_API_ASSESSMENT.md` documents the original M3G and MMAPI usage. The key finding is that M3G is deeply involved in scene/model loading and camera projection in `n.java`; an availability probe or reflection wrapper cannot create a working MIDP-only renderer. MMAPI in `o.java` is a more practical optional feature and may be replaced with silent playback, but callers still need auditing before that is safe. The original `House.java` DirectUtils call has a standard MIDP horizontal-flip helper available, but there is not yet a `portable/src/House.java` call-site replacement. No complete source build or playable JAR exists yet.


## MMAPI-free audio compatibility source

Added `portable/src/o.java`, a silent replacement for the original JSR-135 player manager. It preserves the four public method signatures used by the game (`a(int, boolean)`, `a(boolean)`, `a(int, int)`, and `a()`) and has no compile-time references to `javax.microedition.media`. This allows a MIDP-only build to link without MMAPI, at the cost of disabling music and sound effects in this profile. It is a deliberate first compatibility backend, not an audio implementation. The original `original/o.java` remains unchanged as reference source.


## Nokia graphics call-site patch

Added `portable/patches/House.java.patch`. It removes the sole Nokia UI import found in the original `House.java` and replaces its `DirectGraphics.FLIP_HORIZONTAL` draw with `NokiaGraphicsCompat.drawHorizontalFlip(...)`. The patch is intentionally separate from the decompiled reference file: apply it to a locally authorized working copy of `House.java`, then include that patched class in the portable source set. The repository's original reference file is not modified.

The patch resolves the identified Nokia-specific graphics dependency in `House.java`; it does not solve the M3G dependency. The game still cannot run on a MIDP-only JVM until the M3G scene/model pipeline is implemented or replaced, and the complete game source set is assembled and compiled.


## M3G dependency map

Added `M3G_PORTING_MAP.md`, based on inspection of the original `n.java`, `d.java`, and their call sites in `House.java`. It records the scene helper's operations (initialization, target binding, model loading/caching, camera transforms, point projection and mesh rendering) and the mesh wrapper's transform/render responsibilities. It also records why a no-op replacement would be incorrect and proposes a two-backend migration: retain M3G where available, and build a separate MIDP 2D renderer after inventorying/converting the model assets.

This is analysis and architecture documentation only. No replacement renderer or converted model assets have been implemented, and the game is still not playable from the portable source set.


## Original JAR re-inspected

The user re-uploaded the original City Bloxx JAR and its archive was inspected locally. It contains 82 entries. The resource named `90` is confirmed as the sole M3G binary (`JSR184` signature, 121,614 bytes). The game requests mesh IDs 7–13, 20–23, 30–33 and 40–43 from this resource. Resources `80`–`88` are nine Standard MIDI files. The `r0` packed image bank is 65,955 bytes and contains 80 valid embedded PNGs plus one unidentified image-bank chunk indexed by a 92-entry offset table. There are 43 localized text files, including Hebrew `lang.he-IL`. The separate `m` resource remains unidentified.

See `M3G_PORTING_MAP.md` for the verified inventory and implications. This materially narrows the next task: structurally inspect resource `90` and map its mesh IDs to the existing 2D PNG assets. The JAR's proprietary assets remain local and have not been committed to the public repository.


Further inspection of `r0` produced a private contact sheet of the 80 valid PNGs. It confirms that the bank includes UI/HUD icons, digits, colored block/building pieces, small environmental sprites (tree, clouds, balloon, crane-like object), and medal/badge artwork. This provides reusable 2D art for parts of a fallback renderer, but does not by itself replace the M3G models. One image-bank chunk is still unidentified.


## Software-renderer foundation added

Added `portable/src/cityblox/render/Software3DMath.java`.

The class is deliberately independent of M3G and Nokia APIs and uses conservative Java syntax suitable for a CLDC-oriented source set. It currently provides:
- 4x4 identity and matrix multiplication.
- Translation and X/Y/Z rotation matrix builders.
- Point transformation.
- Right-handed look-at view-matrix construction.
- Perspective projection matrix construction.
- Viewport projection to screen coordinates with a behind-camera guard.

Important limitations:
- This is a math foundation, not yet a triangle renderer.
- It has not yet been validated against a real CLDC/MIDP SDK or the target handset JVM.
- Its generic look-at/perspective path is not yet proven numerically equivalent to the original game's custom M3G camera setup in `original/n.java`.
- No original M3G model data is embedded in this new source file, and no runnable JAR is produced by this commit.

Next implementation step: add a MIDP `Graphics`-based triangle/wireframe renderer that consumes decoded vertex/index arrays, then compare projected reference points against the original camera equations.


## MIDP triangle renderer milestone

Added `portable/src/cityblox/render/Software3DRenderer.java`. It uses only MIDP `Graphics` drawing operations plus the new software math utilities. It accepts packed XYZ vertices, triangle index triples, and view/projection matrices; it projects vertices and draws wireframe or flat-filled triangles. Projected vertex buffers are retained by the renderer to avoid allocating per vertex on every frame.

This is not yet a complete M3G replacement or a playable game. It currently skips a whole triangle if one of its vertices is behind the camera or outside normalized depth, has no polygon clipping or Z-buffer, uses approximate back-to-front painter sorting by average triangle depth (which can fail for intersecting geometry), and has no texture mapping, lighting, animation or scene hierarchy. It is not yet connected to `House.java` or to converted model assets. The source has not been compiled against a real CLDC 1.0 / MIDP 2.0 SDK or tested on the target handset.


## Portable mesh-data loader

Added `portable/src/cityblox/render/SoftwareMeshData.java`. This defines and reads the new CBM1 geometry container: big-endian header, version, vertex count, triangle count, XYZ float triples and triangle index triples. The loader validates file identity/version, array limits, coordinate values and index bounds before the data can reach the MIDP renderer.

This is only the runtime-side reader. No converted CBM1 mesh assets or offline M3G-to-CBM exporter have been added yet, and the loader does not preserve materials, UVs, textures, M3G transforms or animation. The original M3G resource remains excluded from the public repository.


## Reusable mesh instances

Added `portable/src/cityblox/render/SoftwareMeshInstance.java`. It allows multiple independently transformed instances to share one `SoftwareMeshData` object. Each instance stores its own model matrix and transformed-vertex cache, and delegates wireframe or flat drawing to `Software3DRenderer`. This is the initial equivalent of the original game's reusable mesh plus per-draw transform wrapper.

The current transform expects an affine matrix; composition order is supplied by the caller and has not yet been proven equivalent to the original M3G transform calls. It is not connected to `House.java`, and the overall project remains uncompiled against a real Java ME SDK.

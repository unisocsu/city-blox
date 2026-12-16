# M3G Porting Map

This document maps the actual M3G responsibilities found in the original decompiled classes. It is an implementation plan, not a claim that a replacement renderer exists.

## Classes and responsibilities

### `original/n.java` — scene and camera utility

The class is tightly coupled to JSR-184 (`javax.microedition.m3g`) and exposes these static operations through overloaded method name `a`:

| Signature | Responsibility |
|---|---|
| `a(int top, int width, int height)` | Initialize the Graphics3D singleton, clear/depth background state, viewport dimensions, camera, transforms and projection parameters. |
| `a()` | Return the shared `Graphics3D` renderer. |
| `a(Object graphics)` | Set the MIDP clip, bind the Graphics3D target, clear the target and reset lights. |
| `b()` | Release the Graphics3D target. |
| `a(int[] objectIds, int resourceId)` | Load an M3G resource, find its World, locate requested Mesh IDs, wrap/cache them. |
| `a(int objectId, int resourceId, boolean load)` | Retrieve a cached mesh wrapper or load/find/cache one from an M3G resource. |
| `a(float[] point)` | Transform/project a 3D point through the camera into screen coordinates. |
| `a(float fov)` | Update the camera perspective. |
| `a(9 floats)` | Build the camera transform from position and direction/up vectors. |

### `original/d.java` — mesh instance wrapper

This class is also M3G-dependent:
- Stores a `Mesh` and its `Transform`.
- `a()` renders the mesh through `Graphics3D.render`.
- `b()` configures submesh materials and texture blending/wrapping.
- `c()` resets the transform.
- `a(x,y,z)` translates the mesh.
- `a(angle,x,y,z)` rotates the mesh.

A MIDP-only implementation cannot simply provide empty versions of these methods: the game expects actual rendered geometry and projected coordinates.

## Calls observed in `original/House.java`

The House class uses the following parts of `n`:
- Startup: initializes the scene helper and preloads a group of object IDs from one M3G resource.
- Resource loading: repeatedly requests mesh wrappers by object ID/resource ID.
- Camera setup: changes perspective and camera transform during rendering.
- Projection: writes world coordinates into the shared `n.a` float array, calls the projection method, then uses the resulting screen coordinates for 2D drawing and clipping.
- Frame lifecycle: binds the MIDP Graphics object to Graphics3D before 3D work and releases the target afterward.

This confirms that the M3G code is not a decorative feature isolated from gameplay. Some 2D elements are positioned using the 3D camera projection.

## Recommended migration strategy

1. **Keep the existing M3G implementation as the reference backend.** Do not replace it with no-op methods; that would silently remove models and produce incorrect screen coordinates.
2. **Separate the game-facing operations from JSR-184 types.** A portable scene facade should expose operations such as initialize, beginFrame, endFrame, loadModel, getModel, setCamera, projectPoint and drawModel. The public game-facing signatures can be migrated gradually.
3. **Provide two implementations:** an M3G backend for runtimes that have JSR-184, and a MIDP 2D backend for devices that do not.
4. **Convert assets before writing the 2D backend.** Identify each referenced M3G resource, its mesh IDs, textures, animation and camera assumptions. Static sprites or pre-rendered views may be enough for some objects; animated or freely rotated objects need more work.
5. **Preserve projection semantics.** The 2D backend must return screen coordinates compatible with the existing callers, or those callers must be migrated to a new layout API.
6. **Test on a real MIDP 2.0 / CLDC 1.0 toolchain and the target phone JVM.** Runtime detection alone does not establish that an implementation is correct.

## Current limitation

No M3G replacement backend or converted model assets are included yet. The existing portable source files therefore do not form a playable build. The original decompiled files remain reference-only; this document does not copy them into the portable source set.


## Asset inventory status

The current `portable-midp` Git tree contains source files and documentation but no model or image assets with extensions such as `.m3g`, `.png`, `.jpg`, `.gif`, `.bin` or `.dat`. The original JAR is not currently available as a mounted file in this working session, so its archive contents could not be inventoried in this step.

Before attempting model conversion, extract a resource manifest from the original JAR: archive path, byte size, file type, and (for M3G files) the mesh IDs and World objects they contain. Do not commit copyrighted game assets to the public repository unless redistribution rights are confirmed. The inventory can be performed locally without publishing the assets.


## Confirmed original-JAR resource inventory (re-upload inspected)

The uploaded JAR is a MIDlet named City Bloxx, version 1.0.12, with CLDC 1.0 / MIDP 2.0 manifest metadata and a Nokia platform declaration. The archive contains 82 entries.

| Entry | Size | Identification |
|---|---:|---|
| `90` | 121,614 bytes | Confirmed JSR-184 / M3G binary resource. Its first bytes contain the `JSR184` identifier. |
| `80`–`88` | 17,993 bytes total | Nine Standard MIDI files (SMF); each begins with `MThd`. Embedded track names include title, test, city, fanfare and Nokia feedback/milestone/explosion cues. |
| `r0` | 65,955 bytes | Packed image bank. Its first 368 bytes are a 92-entry big-endian offset table; 81 positive entries point to embedded image chunks: 80 are valid PNG images, and one chunk remains unidentified. The inspected images include gameplay/UI artwork and sprite-like elements. |
| `lang.*` | 43 files | Localized text resources, including `lang.he-IL`. |
| `m` | 388 bytes | Opaque binary resource; not identified yet. |
| `icon.png` | 1,200 bytes | MIDlet icon. |
| `*.class` | 19 class files | Compiled application classes, including Nokia-specific package classes. |

### What this changes

- The M3G blocker is now narrowed to one confirmed resource file, `/90`, rather than an unknown collection of model files.
- The game does have a substantial 2D image bank: 80 valid PNG images are packed into `r0`, plus one unidentified image-bank chunk. This gives us material for a possible MIDP 2D renderer, although it does not prove that all 3D scene elements can be replaced by existing sprites.
- The audio files are standard MIDI containers, but playback still depends on MMAPI or a device-specific sound implementation.
- The archive confirms Hebrew localization data exists; the existing portable localization layer should be tested against `lang.he-IL`.

### Remaining asset analysis

The M3G file still needs structural parsing to enumerate its World, Mesh IDs, materials, textures, and animation tracks. The resource IDs requested by the game-facing loader include mesh IDs `7–13`, `20–23`, `30–33`, and `40–43`, loaded from resource ID `-2147483558`; the loader masks the sign bit and therefore resolves that resource to `/90`.

The original JAR is being used as a local analysis source. Its proprietary assets and decompiled application code are not copied into the public portable source tree.


### Visual inspection of the image bank

A private contact sheet was generated from the 80 valid PNGs. It shows that the image bank already contains:
- UI icons and buttons, including navigation, help, trophy and pause-style symbols.
- Digit/score graphics and small HUD elements.
- Several colored building/block pieces and outline variants.
- A building-side/ground segment, tree, crane-like object, clouds, balloon and other decorative/gameplay sprites.
- Planet/space-themed illustrations and medal/badge graphics.

This is promising for a 2D compatibility renderer: we are not starting from zero on art assets. However, the contact sheet alone does not establish how the original game composes or animates every sprite, nor whether the M3G meshes have direct 2D equivalents. The unidentified final image-bank chunk also remains to be decoded.

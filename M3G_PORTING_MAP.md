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

The M3G file's structure and Mesh IDs have now been parsed; see the detailed results below. The resource IDs requested by the game-facing loader include mesh IDs `7–13`, `20–23`, `30–33`, and `40–43`, loaded from resource ID `-2147483558`; the loader masks the sign bit and therefore resolves that resource to `/90`.

The original JAR is being used as a local analysis source. Its proprietary assets and decompiled application code are not copied into the public portable source tree.


### Visual inspection of the image bank

A private contact sheet was generated from the 80 valid PNGs. It shows that the image bank already contains:
- UI icons and buttons, including navigation, help, trophy and pause-style symbols.
- Digit/score graphics and small HUD elements.
- Several colored building/block pieces and outline variants.
- A building-side/ground segment, tree, crane-like object, clouds, balloon and other decorative/gameplay sprites.
- Planet/space-themed illustrations and medal/badge graphics.

This is promising for a 2D compatibility renderer: we are not starting from zero on art assets. However, the contact sheet alone does not establish how the original game composes or animates every sprite, nor whether the M3G meshes have direct 2D equivalents. The unidentified final image-bank chunk also remains to be decoded.


## Parsed M3G structure — resource `/90`

The binary structure of `/90` was parsed against the JSR-184 file format. This is no longer just a magic-byte identification.

- File size: 121,614 bytes. Header version: 1.0. External references: none.
- Authoring field: `HI 3D Text plug-in for 3ds max`.
- Four sections: 60 bytes, 13 bytes (empty), 119,664 bytes, and 1,865 bytes. All four use the uncompressed section scheme.
- 270 serialized objects were read across the sections.
- Object type counts: 19 Mesh, 1 World, 1 Camera, 57 VertexArray, 19 VertexBuffer, 44 TriangleStripArray, 44 Material, 44 Appearance, 17 Image2D, 17 Texture2D, 3 CompositingMode, 2 PolygonMode and 1 AnimationController, plus the file header.

### Confirmed Mesh user IDs

All 19 Mesh objects in the file have user IDs that match the complete set requested by the game's loader:

| Mesh user ID | M3G object index | Submesh count |
|---:|---:|---:|
| 7 | 261 | 2 |
| 8 | 260 | 1 |
| 9 | 269 | 5 |
| 10 | 252 | 2 |
| 11 | 263 | 2 |
| 12 | 264 | 2 |
| 13 | 265 | 2 |
| 20 | 262 | 3 |
| 21 | 266 | 3 |
| 22 | 267 | 3 |
| 23 | 268 | 3 |
| 30 | 253 | 2 |
| 31 | 251 | 2 |
| 32 | 254 | 2 |
| 33 | 255 | 2 |
| 40 | 256 | 2 |
| 41 | 257 | 2 |
| 42 | 258 | 2 |
| 43 | 259 | 2 |

The mesh IDs are stored as M3G `Object3D.userID` values, not as object-table indices. The game's lookup IDs therefore correspond to these user IDs. Each mesh references its own vertex buffer and one or more triangle-strip arrays and appearances.

### What this establishes — and what remains

- The game's requested mesh-ID list is fully accounted for in the actual M3G resource: no requested ID is missing.
- The file is self-contained at the M3G level; it declares no external references.
- The M3G resource contains its own Image2D and Texture2D objects, so the next step is to trace each mesh's Appearance → Texture2D → Image2D references and inspect the embedded texture pixels.
- This parse does not yet decode vertex positions into viewable models, reconstruct the scene graph visually, or prove which M3G textures correspond to which sprites in `r0`.
- No replacement renderer or playable JAR has been produced yet.

The file-format structure and object-type definitions used for this analysis are described in the [JSR-184 M3G file-format specification](https://wupp.cc/j2meapi/JSR_184_Mobile_3D_Graphics_API_1_1/file-format.html).


### Texture links traced from Mesh to Image2D

The next reference chain was also decoded: Mesh → submesh Appearance → Texture2D → Image2D. The M3G resource contains 17 embedded Image2D objects (all 2D pixel textures), and no external texture files are needed.

| Mesh user ID | Image2D object IDs by submesh |
|---:|---|
| 7 | 14, 15 |
| 8 | 13 |
| 9 | no textures on its five submeshes |
| 10 | 5, 4 |
| 11 | 17, 4 |
| 12 | 18, 4 |
| 13 | 19, 4 |
| 20 | 16, 4, 5 |
| 21 | 16, 4, 17 |
| 22 | 16, 4, 18 |
| 23 | 16, 4, 19 |
| 30 | 6, 4 |
| 31 | 3, 4 |
| 32 | 7, 4 |
| 33 | 8, 4 |
| 40 | 9, 4 |
| 41 | 10, 4 |
| 42 | 11, 4 |
| 43 | 12, 4 |

The repeated Image2D object 4 is a shared texture used by many meshes. Image2D object 16 is another shared texture used by meshes 20–23. Image2D objects 13–15 are small 16×16 / 8×8 textures; the remaining building textures are mainly 32×32 or 64×64. The textures were decoded into a private local contact sheet for inspection; no proprietary texture files were added to the public repository.

This mapping narrows the 2D-renderer work: the geometry still needs decoding or pre-rendering, but the texture dependencies and sharing relationships are now known.


### Reconstructed geometry — vertex and triangle data decoded

The binary geometry has now been decoded as well, not just enumerated. For all 19 Mesh objects, the parser followed the Mesh → VertexBuffer → position VertexArray and Mesh → TriangleStripArray references, decoded the vertex values using each buffer's position bias and scale, and expanded triangle strips into individual triangles.

| Mesh user ID | Vertices | Triangles |
|---:|---:|---:|
| 7 | 11 | 6 |
| 8 | 8 | 4 |
| 9 | 132 | 44 |
| 10 | 42 | 32 |
| 11 | 42 | 32 |
| 12 | 42 | 32 |
| 13 | 42 | 32 |
| 20 | 36 | 28 |
| 21 | 36 | 28 |
| 22 | 36 | 28 |
| 23 | 84 | 28 |
| 30 | 190 | 93 |
| 31 | 224 | 143 |
| 32 | 132 | 58 |
| 33 | 365 | 215 |
| 40 | 176 | 86 |
| 41 | 613 | 300 |
| 42 | 465 | 204 |
| 43 | 316 | 150 |
 
A private flat-shaded geometry contact sheet was generated for visual inspection. It is a diagnostic preview of the decoded local mesh geometry, not a faithful in-game screenshot: node/world transforms, camera, material lighting, texture coordinates and final texture rendering have not yet been applied in that preview.

### Geometry decoding caveats and next implementation work

- The preview confirms that vertex and triangle-strip data are parseable for every mesh requested by the game.
- The mesh shapes are not all complete buildings by themselves: several are box-like pieces or narrow structural components. The game combines and transforms these parts during play.
- The current preview uses local vertex coordinates and neutral flat shading. It does not yet apply the full scene graph transforms or animate objects.
- Next, reconstruct each mesh's local transform and parent/world relationships, decode the appearance/material state, then render textured meshes. After that, the game code's per-frame transforms and camera can be ported to a MIDP 2D renderer or pre-rendered sprite frames.
- This is still analysis tooling and documentation; no playable replacement JAR has been built yet.


### Private OBJ export generated

A local diagnostic export was generated for all 19 Mesh objects:
- One Wavefront OBJ and MTL pair per Mesh user ID.
- Local vertex positions and decoded UV coordinates are included.
- Faces are grouped by submesh and assigned the material/texture reference from the corresponding M3G Appearance.
- All 17 embedded Image2D textures were exported as PNG files and linked from the MTL files.
- Mesh user ID 9 has no texture-coordinate array in its VertexBuffer and is exported as geometry-only.

The archive is a private analysis artifact and is not committed to this public repository because it contains extracted proprietary game assets. The export preserves local mesh geometry and material/texture links, but does not yet apply World/Group parent transforms, animation, camera projection, runtime game transforms or full M3G lighting. It is therefore useful for inspection and further conversion, not a ready-to-use replacement game asset pack.


## Camera and projection analysis from `original/n.java`

A closer read of the original scene helper identifies the exact responsibilities a fallback must preserve.

### Viewport setup

The initialization method receives `top`, `width`, and `height`. It stores these as `l`, `m`, and `n`, then computes two aspect-related factors:

```java
j = (float)m / (float)(n - top) * 0.7f + 0.3f;
k = (float)(n - top) / (float)m * 0.7f + 0.3f;
```

The camera perspective is then configured with:
- vertical field-of-view argument: `fov * k`
- aspect argument: `j`
- near plane: `10.0f`
- far plane: `10000.0f`

The 0.7/0.3 blend is game-specific; a replacement should preserve it rather than substitute the raw screen aspect ratio.

### Camera basis

The nine-float camera method accepts a camera position `(x,y,z)`, a direction vector, and an up vector. It computes a normalized right vector from the direction/up cross product, then recomputes an orthogonal up vector. It writes a 4x4 camera transform and calls `Graphics3D.setCamera`.

The method also clamps near-zero direction/up components to zero before calculating the basis. A portable implementation should preserve this normalization and the same coordinate handedness.

### Point projection

The original projection method performs these operations in order:

1. Copy the camera transform into a scratch transform.
2. Invert it to obtain the view transform.
3. Transform the supplied 4-component point into camera space.
4. Obtain the camera projection matrix and transform the point again.
5. Divide clip-space X and Y by W.
6. Convert normalized coordinates into pixels:
   - `screenX = 0.5 * width * clipX / W + width / 2`
   - `screenY = -0.5 * height * clipY / W + height / 2`

The Y axis is inverted for screen coordinates. The method writes the resulting X and Y back into the caller's float array. It does not itself perform clipping or depth rejection.

### Consequences for the MIDP fallback

- The portable renderer must use the same viewport top/height convention. The Graphics clip begins at `top`, while the projection's vertical pixel conversion uses the full stored `height`; callers may depend on this distinction.
- It must preserve the blended perspective parameters and the 10/10000 near/far planes.
- It must support per-instance transforms because `d.java` stores a separate transform for each Mesh instance and applies post-translation and post-rotation.
- It must not silently return 2D coordinates for points behind the camera or with near-zero W. Those cases need explicit handling and regression tests.
- A first MIDP renderer milestone can implement camera-space projection and wireframe/flat-triangle drawing, then add texture mapping only after the projection matches the original.

### Verified scope versus remaining work

This section is based on the checked-in decompiled `original/n.java` and `original/d.java`. It is an analysis of their behavior, not an implemented or tested replacement. No generated OBJ package, preview images, or playable JAR are present in this repository at this point; earlier conversational references to such exports should not be treated as committed project artifacts.


## House render-call analysis

A closer inspection of `original/House.java` shows how the loaded meshes are selected and transformed during gameplay.

### Model families loaded by House

The game derives a model variant from `bl` and loads four related families:

- `cy`: mesh ID `9 + bl`
- `cB`: mesh ID `19 + bl`
- `cz`: mesh ID `29 + bl`
- `cA`: mesh ID `39 + bl`

It also loads three fixed meshes: `cC` = mesh 9, `cD` = mesh 8, and `cE` = mesh 7.

This shows that the 19 mesh IDs are organized into four variant families plus three fixed scene objects.

### Per-frame draw behavior observed

- Mesh 9 (`cC`) is reset and drawn while `bs <= 5`.
- Mesh 8 (`cD`) is reset, translated by `(aK, aL, 0)`, rotated around Z by `aM / 540.0` turns, then drawn in the applicable branch.
- Mesh 7 (`cE`) is reset and translated by `(aK, aL, 0)` before drawing in its branch.
- The shared helper `House.b(x,y,z,rotZ,rotY)` selects a mesh based on sentinel values:
  - `rotZ == 888`: choose `cA` or `cz` depending on `bD`.
  - `rotZ == 999`: choose `cB`.
  - otherwise choose `cy`.
  It resets the selected mesh, translates by `(x,y,z)`, rotates around Z by `rotZ / 360.0` turns and around Y by `rotY / 360.0` turns, then renders it.
- Additional 2D drawing follows the M3G frame setup; the meshes are composited with ordinary MIDP Graphics calls rather than replacing the entire frame.

### Practical implementation consequence

The first renderer milestone should target these concrete operations:

1. Select one of the four model families by variant.
2. Reset a model instance transform.
3. Apply translation, Z rotation and Y rotation in the same order as the original helper.
4. Project and draw its triangles.
5. Preserve the interleaving order with surrounding MIDP 2D drawing.

The `888` and `999` values are selection sentinels, not literal rotation angles; the helper resets them to zero before applying transforms.

This is analysis of checked-in `original/House.java` call sites, not an implementation. It does not yet establish semantic names or visual purpose for every mesh family.


## First MIDP software renderer milestone

Added `portable/src/cityblox/render/Software3DRenderer.java`, a MIDP `Graphics`-based triangle renderer that consumes packed XYZ vertex arrays and triangle index triples. It transforms vertices through supplied view and projection matrices, caches projected screen coordinates between frames, and can draw either wireframe edges or flat-filled triangles using standard MIDP drawing calls.

This is an actual drawing component, but it is not yet connected to `House.java` or to the decoded M3G object data. It deliberately does not load M3G files. Current limitations are important: triangles crossing the near plane are skipped rather than clipped, there is no Z-buffer, filled triangles use approximate back-to-front painter sorting by average projected vertex depth (which can fail for intersecting geometry), and texture mapping, materials, lighting, animation and M3G scene hierarchy are not implemented. The next steps are to build a lawful model-data conversion pipeline, add depth ordering/clipping, and integrate the renderer behind a scene facade while preserving the original game's 2D/3D composition.


## Converted mesh container format

Added `portable/src/cityblox/render/SoftwareMeshData.java`, a small reader for a proposed geometry-only runtime format named CBM1. The format is big-endian and stores a magic value, version, reserved flags, vertex and triangle counts, packed XYZ float coordinates, and triangle index triples. The reader validates the header, conservative array-size limits, finite/bounded coordinates, and every triangle index before exposing the arrays to the renderer. It leaves ownership of the supplied input stream with the caller.

CBM1 is a new portable format, not the original M3G format. No CBM1 model files are included yet: the local OBJ export mentioned above is not in the repository, and the original proprietary M3G resource is not copied into the public tree. The next conversion step is a separate offline exporter that reads an authorized local copy of the original resource and writes one CBM1 file per mesh, preserving mesh IDs in a manifest. Materials, UVs, textures, transforms and animation are intentionally outside version 1.


## Per-instance mesh transform layer

Added `portable/src/cityblox/render/SoftwareMeshInstance.java`. A mesh instance shares immutable geometry from `SoftwareMeshData` but owns its own model matrix and transformed-vertex cache. It can reset or accept a caller-composed model matrix and then draw the instance through `Software3DRenderer` in wireframe or flat mode. This provides the basic resource-versus-instance split needed by the original game's `d.java` wrapper, where one loaded mesh can be reset and transformed for each draw.

The current instance transform path expects an affine model matrix (the usual last row is 0,0,0,1); it does not apply perspective division at the model stage. Transform composition order remains the caller's responsibility until the original M3G post-translation/post-rotation behavior is reproduced and regression-tested. The class is not yet wired into `House.java`.

# Portable API assessment

This document records what the original game actually requires from optional Java ME APIs. It is an assessment, not a claim that the game already has a fallback renderer or audio implementation.

## M3G / JSR-184

The original `n.java` is a central 3D scene utility, not an isolated convenience wrapper. Its imports and operations include:

- `Graphics3D.getInstance()`, target binding/release, clearing and light reset.
- `Loader.load()` to load scene resources from the JAR.
- `World.find()` and `Mesh` extraction, wrapped in the game's `d` model class.
- `Camera` perspective configuration and camera transforms.
- `Transform` matrix operations, inversion, projection and camera setup.

The original `House` constructor initializes this subsystem and preloads a set of model identifiers from a resource. Therefore, merely guarding one call to `Graphics3D` is not enough: the game flow and rendering code expect the model/scene objects later.

### Consequence

A MIDP-only runtime without JSR-184 cannot run the original 3D path as-is. A genuine fallback requires tracing every call site and replacing the relevant scene/model drawing with a 2D implementation, or supplying a runtime that implements M3G. Reflection alone would remove compile-time linkage but would not provide the missing rendering behavior.

The existing `OptionalApis.hasM3g()` probe is diagnostic only. It must not be treated as proof that a playable non-M3G mode exists.

## MMAPI / JSR-135

The original `o.java` implements MIDI playback using `Manager`, `Player`, `PlayerListener` and `VolumeControl`. It:
- preloads players from game resource bytes;
- starts tracks with a requested loop count;
- listens for end-of-media and restarts/decrements loops;
- stops/closes active playback;
- attempts to set volume to 40.

This is a much better candidate for an optional service boundary. If MMAPI is missing, the game can plausibly continue silently, provided all callers tolerate the absence of playback. That caller audit and replacement are still outstanding; this document does not claim the silent path has been integrated.

## Nokia graphics extension

The original `House.java` imports `DirectUtils` for one transformed image draw. The already-added `NokiaGraphicsCompat.drawHorizontalFlip` implements the observed horizontal mirror using standard MIDP 2.0 `Graphics.drawRegion` and `Sprite.TRANS_MIRROR`. The original call site still needs to be replaced in the portable `House.java` source set; there is currently no `portable/src/House.java`.

## Recommended order

1. Obtain or build the portable source set for the main game classes, including `House.java`, and replace the one Nokia image operation.
2. Audit all references to `n` and `o` across the game before changing their contracts.
3. Make MMAPI playback optional with a silent implementation, preserving the methods the game calls.
4. Decide whether the target handset's JVM actually includes M3G. If it does not, scope a real 2D renderer before promising MIDP-only support.
5. Compile the complete source set against an actual CLDC 1.0 / MIDP 2.0 SDK plus only the optional APIs selected for the build, then test on the target handset.

## Current limitation

No complete portable source set, M3G fallback renderer, MMAPI replacement, or runnable JAR is produced by this assessment. The original decompiled sources and proprietary assets remain reference material; do not redistribute assets or decompiled game code without confirming the relevant rights.

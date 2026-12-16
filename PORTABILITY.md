# Portable City Bloxx (Java ME)

This branch is the portability track for rebuilding City Bloxx as an open, device-neutral Java ME project.

## Goal

Keep the game independent of Nokia handset APIs. The target is a normal Java ME runtime on any phone that provides the required standard APIs. This is **not** an Android port and it does not assume a particular handset, screen size, key layout, or vendor JVM.

## What the supplied original JAR tells us

The supplied `City Bloxx` JAR identifies itself as:

- MIDP 2.0
- CLDC 1.0
- Nokia Series 40 / Nokia platform metadata
- 240 x 320 source resolution (the supplied Nokia 6300 build)

The class references show these API families:

| API | Use in the game | Portability plan |
|---|---|---|
| MIDP 2.0 (`javax.microedition.lcdui`) | Canvas, Graphics, Images, Forms, Commands | Keep as the main UI baseline |
| CLDC 1.0 | Base Java runtime | Compile conservatively for CLDC 1.0 |
| JSR 184 / M3G (`javax.microedition.m3g`) | 3D scene loading and rendering | Detect at startup; use a renderer adapter, with a 2D fallback/port as a separate milestone |
| JSR 135 / MMAPI (`javax.microedition.media`) | Music and sound playback | Optional audio service; game must remain playable without it |
| Nokia UI extensions | `FullCanvas`, `DirectUtils` | Remove from game logic and replace with standard MIDP adapters |

## Device-neutral architecture

The port should keep game rules separate from handset-specific behavior:

1. **Game core** — building physics, scoring, levels, timing and state.
2. **MIDP presentation** — standard `Canvas`, `Graphics`, `Image` and `Font`.
3. **Input adapter** — maps arrows, fire, softkeys and touch (where available) to game actions. Never assume Nokia key codes.
4. **Graphics backend** — M3G backend when JSR 184 exists; a separately implemented MIDP 2D backend for runtimes without M3G.
5. **Audio adapter** — MMAPI when available, otherwise silent operation.
6. **Storage adapter** — standard RMS when available, with safe defaults if persistent storage is unavailable.

## Compatibility contract

The first portable release will target:

- Required: CLDC 1.0 + MIDP 2.0.
- Optional: JSR 184 (M3G) for the original 3D presentation.
- Optional: JSR 135 (MMAPI) for music and sound.
- No required `com.nokia.*` classes.
- No Android classes or Android build system.

A device that has only MIDP 2.0 but no M3G should still be able to launch the portable build once the 2D renderer is implemented. It will not be claimed to have visual parity until that renderer is complete.

## Current technical findings

- The original MIDlet entry point is `House`; `GameMIDlet` contains the shared MIDlet lifecycle.
- `p` extends Nokia's `FullCanvas`; this must become a standard MIDP `Canvas` implementation.
- `House` calls Nokia `DirectUtils` for a transformed image draw. That operation needs a standard `Graphics.drawRegion` equivalent.
- `n` uses M3G classes including `Graphics3D`, `Loader`, `World`, `Mesh`, `Camera` and `Transform`.
- `o` uses MMAPI `Player` and `PlayerListener`.
- The supplied JAR contains MIDI tracks, language resources and a JSR-184 asset. Resource names and references must be mapped before packaging a portable build.

## Build and validation stages

1. Recover and document every resource ID used by the decompiled classes.
2. Rename obfuscated classes and methods without changing behavior.
3. Replace Nokia-only calls with the adapters described above.
4. Compile the standard MIDP build against a CLDC 1.0 / MIDP 2.0 SDK.
5. Validate on a MIDP 2.0 emulator with M3G and MMAPI.
6. Validate the no-M3G / no-MMAPI path and implement the 2D renderer.
7. Test on the target phone once its JVM/API capabilities are known.

## Important source and licensing note

The files under `original/` are decompiled reference material, not yet a clean, portable source release. Decompiled output may contain incomplete control flow and obfuscated names. Do not treat this branch as a finished build.

Before redistributing Nokia's original game code, music, graphics, language files or 3D assets, confirm that you have permission to publish them. The portability layer and any clean-room replacement code can be released separately under an open-source license.

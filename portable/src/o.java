/**
 * Portable silent audio backend.
 *
 * The original game uses JSR-135 (MMAPI) directly. This replacement keeps
 * the small public method surface used by GameMIDlet and House, but has no
 * references to javax.microedition.media classes, so a MIDP-only handset can
 * load the class without MMAPI being present.
 *
 * Sound is intentionally disabled in this first portable profile. A real
 * MMAPI adapter can be added later behind this class without changing callers.
 */
public final class o {
    private boolean enabled = true;

    /** Preload hook retained for compatibility; silent backend has nothing to preload. */
    public void a(int resourceId, boolean preload) {
        // No-op: audio resources are not opened on this profile.
    }

    /** Enable or disable music. */
    public void a(boolean value) {
        enabled = value;
    }

    /** Play a track with the requested loop count. */
    public void a(int resourceId, int loopCount) {
        // No-op: intentionally silent when MMAPI is not linked.
    }

    /** Stop current playback. */
    public void a() {
        // No-op.
    }

    /** Exposed for diagnostics and future backend selection. */
    public boolean isEnabled() {
        return enabled;
    }

    /** Exposed for diagnostics: this implementation never produces sound. */
    public boolean isAvailable() {
        return false;
    }
}

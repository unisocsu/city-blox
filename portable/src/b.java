import cityblox.compat.Haptics;

/**
 * Portable replacement for the Nokia DeviceControl vibration wrapper.
 * Vibration is optional and silent unless a runtime-specific adapter is set.
 */
public final class b {
    private static Haptics haptics = Haptics.NONE;
    private boolean a = true;

    public static void setHaptics(Haptics service) {
        haptics = service == null ? Haptics.NONE : service;
    }

    public final void a(int durationMillis) {
        if (this.a) {
            try {
                haptics.vibrate(durationMillis);
            } catch (Throwable ignored) {
            }
        }
    }

    public final void a(boolean enabled) {
        this.a = enabled;
    }
}

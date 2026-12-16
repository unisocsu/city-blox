package cityblox.compat;

/**
 * Optional vibration service.
 *
 * The portable default is intentionally silent. A device-specific vibration
 * implementation can be supplied by the host without making the game depend
 * on Nokia's DeviceControl class.
 */
public interface Haptics {
    void vibrate(int durationMillis);

    Haptics NONE = new Haptics() {
        public void vibrate(int durationMillis) {
            // No haptics API is required by MIDP 2.0.
        }
    };
}

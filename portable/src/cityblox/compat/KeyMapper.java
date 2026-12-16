package cityblox.compat;

import javax.microedition.lcdui.Canvas;

/**
 * Converts implementation-specific key codes into game actions.
 *
 * Game code should consume these values instead of assuming Nokia key codes.
 * Softkey handling should preferably use MIDP Command objects; the -6/-7
 * checks below are only a fallback for runtimes that expose those key codes.
 */
public final class KeyMapper {
    public static final int NONE = 0;
    public static final int UP = 1;
    public static final int DOWN = 2;
    public static final int LEFT = 3;
    public static final int RIGHT = 4;
    public static final int FIRE = 5;
    public static final int SOFT_LEFT = 6;
    public static final int SOFT_RIGHT = 7;

    private KeyMapper() {
    }

    public static int map(Canvas canvas, int keyCode) {
        if (keyCode == -6) {
            return SOFT_LEFT;
        }
        if (keyCode == -7) {
            return SOFT_RIGHT;
        }
        if (canvas == null) {
            return NONE;
        }

        try {
            int action = canvas.getGameAction(keyCode);
            if (action == Canvas.UP) {
                return UP;
            }
            if (action == Canvas.DOWN) {
                return DOWN;
            }
            if (action == Canvas.LEFT) {
                return LEFT;
            }
            if (action == Canvas.RIGHT) {
                return RIGHT;
            }
            if (action == Canvas.FIRE) {
                return FIRE;
            }
        } catch (Throwable ignored) {
            // Unknown key on this handset; leave it unmapped.
        }
        return NONE;
    }
}

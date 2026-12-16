package cityblox.compat;

import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.lcdui.game.Sprite;

/**
 * Replacements for the small subset of Nokia DirectGraphics used by the game.
 *
 * MIDP 2.0 Graphics.drawRegion supports the same horizontal mirror needed by
 * the original House renderer, without linking against Nokia UI classes.
 */
public final class NokiaGraphicsCompat {
    private NokiaGraphicsCompat() {
    }

    /**
     * Draws the complete image horizontally mirrored, using Nokia's original
     * LEFT | TOP anchor (20) and DirectGraphics.FLIP_HORIZONTAL (0x2000).
     */
    public static void drawHorizontalFlip(
        Graphics graphics, Image image, int x, int y) {
        graphics.drawRegion(
            image,
            0,
            0,
            image.getWidth(),
            image.getHeight(),
            Sprite.TRANS_MIRROR,
            x,
            y,
            Graphics.LEFT | Graphics.TOP
        );
    }
}

package cityblox.compat;

import javax.microedition.lcdui.Canvas;

/**
 * A small, device-neutral snapshot of the Java ME runtime.
 *
 * Keep this class conservative: it uses only CLDC/MIDP-era language
 * features and does not assume a Nokia platform or a particular screen.
 */
public final class RuntimeProfile {
    public final String configuration;
    public final String profile;
    public final String platform;
    public final String locale;
    public final int screenWidth;
    public final int screenHeight;

    private RuntimeProfile(String configuration,
                           String profile,
                           String platform,
                           String locale,
                           int screenWidth,
                           int screenHeight) {
        this.configuration = configuration;
        this.profile = profile;
        this.platform = platform;
        this.locale = locale;
        this.screenWidth = screenWidth;
        this.screenHeight = screenHeight;
    }

    public static RuntimeProfile capture(Canvas canvas) {
        int width = 0;
        int height = 0;

        if (canvas != null) {
            try {
                width = canvas.getWidth();
                height = canvas.getHeight();
            } catch (Throwable ignored) {
                // Some early runtimes may not report dimensions yet.
            }
        }

        return new RuntimeProfile(
            property("microedition.configuration"),
            property("microedition.profile"),
            property("microedition.platform"),
            property("microedition.locale"),
            width,
            height
        );
    }

    private static String property(String name) {
        try {
            String value = System.getProperty(name);
            return value == null ? "" : value;
        } catch (Throwable ignored) {
            return "";
        }
    }

    public boolean isMidp2() {
        return profile.indexOf("MIDP-2") >= 0;
    }

    public boolean isCldc10() {
        return configuration.indexOf("CLDC-1.0") >= 0;
    }

    public boolean hasUsableScreen() {
        return screenWidth > 0 && screenHeight > 0;
    }
}

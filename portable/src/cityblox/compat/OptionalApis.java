package cityblox.compat;

/**
 * Runtime probes for optional Java ME APIs.
 *
 * This class deliberately has no compile-time dependency on M3G, MMAPI,
 * or vendor-specific APIs. It can therefore be compiled with a plain
 * CLDC/MIDP API set.
 */
public final class OptionalApis {
    private OptionalApis() {
    }

    /**
     * Returns true when the runtime can load the named API class.
     * A successful probe does not guarantee that every API operation works.
     */
    public static boolean hasClass(String className) {
        if (className == null) {
            return false;
        }
        try {
            Class.forName(className);
            return true;
        } catch (Throwable ignored) {
            return false;
        }
    }

    public static boolean hasM3g() {
        return hasClass("javax.microedition.m3g.Graphics3D")
            && hasClass("javax.microedition.m3g.Loader");
    }

    public static boolean hasMmapi() {
        return hasClass("javax.microedition.media.Manager")
            && hasClass("javax.microedition.media.Player");
    }

    public static boolean hasNokiaUiExtensions() {
        return hasClass("com.nokia.mid.ui.FullCanvas")
            || hasClass("com.nokia.mid.ui.DirectUtils");
    }
}

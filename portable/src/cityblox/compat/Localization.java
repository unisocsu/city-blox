package cityblox.compat;

import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;

/**
 * Reader for the indexed lang.* resource format used by the supplied game.
 *
 * This class has no Nokia dependency. It looks for /lang.<locale> and falls
 * back to /lang.xx. The resource files themselves are not included here.
 */
public final class Localization {
    private Localization() {
    }

    public static String getString(int index, String[] replacements) {
        String locale = property("microedition.locale");
        InputStream stream = null;

        try {
            if (locale.length() > 0) {
                stream = Localization.class.getResourceAsStream("/lang." + locale);
            }
            if (stream == null && locale.indexOf('-') >= 0) {
                String shortLocale = locale.substring(0, locale.indexOf('-'));
                stream = Localization.class.getResourceAsStream("/lang." + shortLocale);
            }
            if (stream == null) {
                stream = Localization.class.getResourceAsStream("/lang.xx");
            }
            if (stream == null) {
                return "X";
            }

            DataInputStream input = new DataInputStream(stream);
            int tableBytes = index * 2;
            skipFully(input, tableBytes);
            int endOffset = input.readUnsignedShort();
            int payloadSkip = endOffset - tableBytes - 2;
            if (payloadSkip < 0) {
                return "E";
            }
            skipFully(input, payloadSkip);
            String value = input.readUTF();
            input.close();
            return replace(value, replacements);
        } catch (IOException error) {
            return "E";
        } catch (Throwable error) {
            return "E";
        } finally {
            if (stream != null) {
                try {
                    stream.close();
                } catch (IOException ignored) {
                }
            }
        }
    }

    private static void skipFully(DataInputStream input, int count)
        throws IOException {
        int remaining = count;
        while (remaining > 0) {
            int skipped = input.skipBytes(remaining);
            if (skipped <= 0) {
                if (input.read() < 0) {
                    throw new IOException("Unexpected end of language resource");
                }
                skipped = 1;
            }
            remaining -= skipped;
        }
    }

    private static String replace(String value, String[] replacements) {
        if (replacements == null) {
            return value;
        }
        if (replacements.length == 1) {
            return replaceAll(value, "%U", replacements[0]);
        }
        for (int i = 0; i < replacements.length; i++) {
            value = replaceAll(value, "%" + i + "U", replacements[i]);
        }
        return value;
    }

    private static String replaceAll(String source, String token, String value) {
        if (value == null) {
            value = "";
        }
        int from = 0;
        StringBuffer result = new StringBuffer();
        int found;
        while ((found = source.indexOf(token, from)) >= 0) {
            result.append(source.substring(from, found));
            result.append(value);
            from = found + token.length();
        }
        result.append(source.substring(from));
        return result.toString();
    }

    private static String property(String name) {
        try {
            String value = System.getProperty(name);
            return value == null ? "" : value;
        } catch (Throwable ignored) {
            return "";
        }
    }
}

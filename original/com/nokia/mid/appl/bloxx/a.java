/*
 * Decompiled with CFR 0.152.
 */
package com.nokia.mid.appl.bloxx;

import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Vector;

public final class a {
    private static a b = null;
    private static DataInputStream c = null;
    public static String a = System.getProperty("microedition.locale");

    private a() {
    }

    private static String a(String string, String string2, String string3) {
        int n2;
        do {
            if ((n2 = string.indexOf(string2)) < 0) continue;
            string = string.substring(0, n2) + string3 + string.substring(n2 + string2.length());
        } while (n2 >= 0);
        return string;
    }

    public static synchronized String a(int n2, String[] stringArray) {
        try {
            if (b == null) {
                b = new a();
            }
            if (c == null) {
                InputStream inputStream = b.getClass().getResourceAsStream("/lang." + a);
                if (inputStream == null) {
                    inputStream = b.getClass().getResourceAsStream("/lang.xx");
                }
                if (inputStream == null) {
                    return "X";
                }
                c = new DataInputStream(inputStream);
                c.mark(512);
            }
            c.skipBytes(n2 * 2);
            int n3 = c.readUnsignedShort();
            c.skipBytes(n3 - n2 * 2 - 2);
            String string = c.readUTF();
            if (!c.markSupported()) {
                c.close();
                c = null;
            } else {
                try {
                    c.reset();
                }
                catch (IOException iOException) {
                    c.close();
                    c = null;
                }
            }
            if (stringArray != null) {
                if (stringArray.length == 1) {
                    string = com.nokia.mid.appl.bloxx.a.a(string, "%U", stringArray[0]);
                } else {
                    for (int i2 = 0; i2 < stringArray.length; ++i2) {
                        string = com.nokia.mid.appl.bloxx.a.a(string, "%" + i2 + "U", stringArray[i2]);
                    }
                }
            }
            return string;
        }
        catch (IOException iOException) {
            c = null;
            return "E";
        }
    }

    private static boolean a(String string, String string2) {
        return com.nokia.mid.appl.bloxx.a.a(string, string2, 0, 0);
    }

    private static boolean a(String string, String string2, int n2, int n3) {
        block4: while (true) {
            if (n2 == string.length() && n3 == string2.length()) {
                return true;
            }
            if (n2 == string.length() || n3 == string2.length()) {
                return false;
            }
            switch (string2.charAt(n3)) {
                case '?': {
                    ++n2;
                    ++n3;
                    continue block4;
                }
                case '*': {
                    if (n3 == string2.length() - 1) {
                        return true;
                    }
                    if (com.nokia.mid.appl.bloxx.a.a(string, string2, n2, n3 + 1)) {
                        return true;
                    }
                    ++n2;
                    continue block4;
                }
            }
            if (string.charAt(n2) != string2.charAt(n3)) break;
            ++n2;
            ++n3;
        }
        return false;
    }

    private static void a() {
        InputStream inputStream;
        String string = System.getProperty("microedition.platform");
        boolean bl = false;
        StringBuffer stringBuffer = new StringBuffer();
        if (b == null) {
            b = new a();
        }
        if ((inputStream = b.getClass().getResourceAsStream("/META-INF/MANIFEST.MF")) != null) {
            block2: while (true) {
                try {
                    while (true) {
                        int n2;
                        if ((n2 = inputStream.read()) < 0) {
                            return;
                        }
                        if ((char)n2 == '\r') continue;
                        if ((char)n2 == '\n') {
                            if (stringBuffer.toString().trim().startsWith("Nokia-Platform:")) {
                                stringBuffer.append((Object)com.nokia.mid.appl.bloxx.a.a(inputStream));
                                break block2;
                            }
                            stringBuffer.delete(0, stringBuffer.length());
                            continue;
                        }
                        stringBuffer.append((char)n2);
                    }
                }
                catch (IOException iOException) {
                    continue;
                }
                break;
            }
            String string2 = stringBuffer.toString().trim().substring(15);
            Vector<String> vector = new Vector<String>();
            int n3 = 0;
            while ((n3 = string2.indexOf("@")) != -1) {
                vector.addElement(string2.substring(0, n3));
                string2 = string2.substring(n3 + 1, string2.length());
            }
            vector.addElement(string2);
            for (int i2 = 0; i2 < vector.size(); ++i2) {
                if (!com.nokia.mid.appl.bloxx.a.a(string, ((String)vector.elementAt(i2)).trim())) continue;
                bl = true;
                break;
            }
        }
        if (!bl) {
            System.exit(0);
        }
    }

    private static StringBuffer a(InputStream inputStream) {
        StringBuffer stringBuffer = new StringBuffer();
        try {
            int n2 = inputStream.read();
            if ((char)n2 != ' ') {
                return stringBuffer;
            }
            while ((n2 = inputStream.read()) >= 0) {
                if ((char)n2 == '\r') continue;
                if ((char)n2 == '\n') {
                    stringBuffer.append((Object)com.nokia.mid.appl.bloxx.a.a(inputStream));
                    break;
                }
                stringBuffer.append((char)n2);
            }
        }
        catch (IOException iOException) {}
        return stringBuffer;
    }

    static {
        com.nokia.mid.appl.bloxx.a.a();
    }
}


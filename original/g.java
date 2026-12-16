/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
import com.nokia.mid.appl.bloxx.a;
import java.io.DataInputStream;
import java.io.InputStream;
import javax.microedition.lcdui.Image;

public final class g {
    private static g a;
    private static int[] b;
    private static int[] c;
    private static int d;
    private static DataInputStream e;
    private static String f;
    private static DataInputStream g;

    private g() {
    }

    public static void a() {
        if (a == null) {
            a = new g();
        }
        try {
            f = "r0";
            InputStream inputStream = a.getClass().getResourceAsStream(f);
            e = new DataInputStream(inputStream);
            b = new int[92];
            for (int i2 = 0; i2 < b.length; ++i2) {
                g.b[i2] = e.readInt();
            }
            d = b.length * 4;
            c = new int[153];
            g.f(f.a(2));
            if (g.d(152).compareTo("0") != 0) {
                f.a(4, 0);
                return;
            }
            f.a(4, 1);
        }
        catch (Exception exception) {}
    }

    public static byte[] a(int n2) {
        byte[] byArray = null;
        if (n2 != -1) {
            try {
                DataInputStream dataInputStream;
                int n3 = (n2 & Integer.MAX_VALUE) >> 16;
                if (d == -2 || b[n2 & Short.MAX_VALUE] < d || !f.equals("r" + n3) || (n2 & Integer.MIN_VALUE) != 0) {
                    if (e != null) {
                        e.close();
                        e = null;
                    }
                    f = "r" + n3;
                    dataInputStream = g.b(n2);
                } else {
                    e.skipBytes(b[n2 & Short.MAX_VALUE] - d);
                    dataInputStream = e;
                }
                DataInputStream dataInputStream2 = dataInputStream;
                byArray = new byte[g.e(n2)];
                dataInputStream2.read(byArray);
                if ((n2 & Integer.MIN_VALUE) == 0) {
                    d = b[n2 & Short.MAX_VALUE] + byArray.length;
                    e = dataInputStream2;
                } else {
                    d = -2;
                    dataInputStream2.close();
                }
            }
            catch (Exception exception) {}
        }
        return byArray;
    }

    public static DataInputStream b(int n2) {
        DataInputStream dataInputStream = null;
        if (n2 != -1) {
            try {
                int n3;
                StringBuffer stringBuffer;
                if ((n2 & Integer.MIN_VALUE) != 0) {
                    stringBuffer = new StringBuffer().append("");
                    n3 = n2 & Short.MAX_VALUE;
                } else {
                    stringBuffer = new StringBuffer().append("r");
                    n3 = (n2 & Integer.MAX_VALUE) >> 16;
                }
                String string = stringBuffer.append(n3).toString();
                InputStream inputStream = a.getClass().getResourceAsStream(string);
                dataInputStream = new DataInputStream(inputStream);
                if ((n2 & Integer.MIN_VALUE) == 0) {
                    dataInputStream.skipBytes(b[n2 & Short.MAX_VALUE]);
                }
            }
            catch (Exception exception) {}
        }
        d = -2;
        return dataInputStream;
    }

    public static Image c(int n2) {
        Image image = null;
        if (n2 != -1) {
            byte[] byArray = g.a(n2);
            try {
                image = Image.createImage((byte[])byArray, (int)0, (int)byArray.length);
            }
            catch (Exception exception) {}
        }
        return image;
    }

    private static int e(int n2) {
        int n3 = 0;
        if (n2 != -1) {
            int n4;
            int n5 = n2 & Short.MAX_VALUE;
            if ((n2 & Integer.MIN_VALUE) == 0) {
                int n6 = n5 + 1;
                while (b[n6] < 0) {
                    ++n6;
                }
                n4 = n6 >= 91 || b[n6] <= b[n5] ? b[91 + ((n2 & Integer.MAX_VALUE) >> 16)] - b[n5] : b[n6] - b[n5];
            } else {
                n4 = -b[n5];
            }
            n3 = n4;
        }
        return n3;
    }

    public static void b() {
        try {
            if (e != null) {
                d = -2;
                e.close();
                e = null;
            }
            if (g != null) {
                g.close();
                g = null;
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    private static void f(int n2) {
        try {
            InputStream inputStream = a.getClass().getResourceAsStream("l" + n2);
            if (inputStream == null) {
                return;
            }
            g = new DataInputStream(inputStream);
            g.skipBytes(7);
            g.readUTF();
            for (int i2 = 0; i2 < c.length; ++i2) {
                g.c[i2] = g.readInt();
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public static synchronized String d(int n2) {
        return g.a(n2, null);
    }

    public static synchronized String a(int n2, String[] stringArray) {
        String string = null;
        try {
            string = g.b(n2, stringArray);
        }
        catch (Exception exception) {}
        return string;
    }

    /*
     * Unable to fully structure code
     */
    private static String b(int var0, String[] var1_1) {
        var2_2 = -1;
        var3_3 = null;
        switch (var0) {
            case 0: {
                v0 = 30;
                ** GOTO lbl358
            }
            case 152: {
                v0 = 93;
                ** GOTO lbl358
            }
            case 158: {
                v0 = 27;
                ** GOTO lbl358
            }
            case 155: {
                v0 = 47;
                ** GOTO lbl358
            }
            case 156: {
                v0 = 48;
                ** GOTO lbl358
            }
            case 157: {
                v0 = 49;
                ** GOTO lbl358
            }
            case 154: {
                v0 = 46;
                ** GOTO lbl358
            }
            case 4: {
                v0 = 43;
                ** GOTO lbl358
            }
            case 6: {
                v0 = 37;
                ** GOTO lbl358
            }
            case 7: {
                v0 = 31;
                ** GOTO lbl358
            }
            case 5: {
                v0 = 39;
                ** GOTO lbl358
            }
            case 22: {
                v0 = 34;
                ** GOTO lbl358
            }
            case 8: {
                v0 = 32;
                ** GOTO lbl358
            }
            case 9: {
                v0 = 44;
                ** GOTO lbl358
            }
            case 10: {
                v0 = 38;
                ** GOTO lbl358
            }
            case 150: {
                v0 = 33;
                ** GOTO lbl358
            }
            case 146: {
                v0 = 84;
                ** GOTO lbl358
            }
            case 92: {
                v0 = 63;
                ** GOTO lbl358
            }
            case 91: {
                v0 = 64;
                ** GOTO lbl358
            }
            case 15: {
                v0 = 41;
                ** GOTO lbl358
            }
            case 153: {
                v0 = 42;
                ** GOTO lbl358
            }
            case 17: {
                v0 = 40;
                ** GOTO lbl358
            }
            case 83: {
                v0 = 91;
                ** GOTO lbl358
            }
            case 84: {
                v0 = 85;
                ** GOTO lbl358
            }
            case 85: {
                v0 = 87;
                ** GOTO lbl358
            }
            case 86: {
                v0 = 89;
                ** GOTO lbl358
            }
            case 87: {
                v0 = 92;
                ** GOTO lbl358
            }
            case 88: {
                v0 = 86;
                ** GOTO lbl358
            }
            case 89: {
                v0 = 88;
                ** GOTO lbl358
            }
            case 90: {
                v0 = 90;
                ** GOTO lbl358
            }
            case 93: {
                var2_2 = 83;
                if (var1_1 == null) break;
                var3_3 = var1_1;
                break;
            }
            case 94: {
                var2_2 = 81;
                if (var1_1 == null) break;
                var3_3 = var1_1;
                break;
            }
            case 95: {
                var2_2 = 80;
                if (var1_1 == null) break;
                var3_3 = var1_1;
                break;
            }
            case 96: {
                v0 = 82;
                ** GOTO lbl358
            }
            case 98: {
                v0 = 25;
                ** GOTO lbl358
            }
            case 159: {
                v0 = 26;
                ** GOTO lbl358
            }
            case 100: {
                v0 = 61;
                ** GOTO lbl358
            }
            case 99: {
                v0 = 53;
                ** GOTO lbl358
            }
            case 102: {
                v0 = 62;
                ** GOTO lbl358
            }
            case 101: {
                v0 = 57;
                ** GOTO lbl358
            }
            case 118: {
                v0 = 2;
                ** GOTO lbl358
            }
            case 65: {
                var2_2 = 51;
                if (var1_1 != null) break;
                v1 = new String[1];
                var3_3 = v1;
                v1[0] = GameMIDlet.r().w.getKeyName(53);
                break;
            }
            case 64: {
                var2_2 = 50;
                if (var1_1 != null) break;
                v2 = new String[1];
                var3_3 = v2;
                v2[0] = GameMIDlet.r().w.getKeyName(53);
                break;
            }
            case 66: {
                v0 = 52;
                ** GOTO lbl358
            }
            case 67: {
                var2_2 = 59;
                if (var1_1 == null) break;
                var3_3 = var1_1;
                break;
            }
            case 68: {
                v0 = 60;
                ** GOTO lbl358
            }
            case 69: {
                var2_2 = 58;
                if (var1_1 == null) break;
                var3_3 = var1_1;
                break;
            }
            case 70: {
                v0 = 56;
                ** GOTO lbl358
            }
            case 71: {
                v0 = 71;
                ** GOTO lbl358
            }
            case 72: {
                v0 = 72;
                ** GOTO lbl358
            }
            case 73: {
                v0 = 73;
                ** GOTO lbl358
            }
            case 74: {
                v0 = 74;
                ** GOTO lbl358
            }
            case 75: {
                v0 = 75;
                ** GOTO lbl358
            }
            case 76: {
                v0 = 76;
                ** GOTO lbl358
            }
            case 77: {
                v0 = 77;
                ** GOTO lbl358
            }
            case 78: {
                v0 = 78;
                ** GOTO lbl358
            }
            case 79: {
                v0 = 79;
                ** GOTO lbl358
            }
            case 80: {
                v0 = 45;
                ** GOTO lbl358
            }
            case 81: {
                v0 = 28;
                ** GOTO lbl358
            }
            case 160: {
                v0 = 29;
                ** GOTO lbl358
            }
            case 82: {
                v0 = 65;
                ** GOTO lbl358
            }
            case 62: {
                var2_2 = 54;
                if (var1_1 == null) break;
                var3_3 = var1_1;
                break;
            }
            case 63: {
                var2_2 = 55;
                if (var1_1 == null) break;
                var3_3 = var1_1;
                break;
            }
            case 151: {
                v0 = 35;
                ** GOTO lbl358
            }
            case 19: {
                v0 = 36;
                ** GOTO lbl358
            }
            case 3: {
                var2_2 = 0;
                if (var1_1 != null) break;
                v3 = new String[1];
                var3_3 = v3;
                v3[0] = GameMIDlet.r().w.getKeyName(53);
                break;
            }
            case 2: {
                var2_2 = 1;
                if (var1_1 != null) break;
                v4 = new String[1];
                var3_3 = v4;
                v4[0] = GameMIDlet.r().w.getKeyName(53);
                break;
            }
            case 34: {
                var2_2 = 23;
                if (var1_1 == null) break;
                v5 = new String[2];
                var3_3 = v5;
                v5[0] = GameMIDlet.r().w.getKeyName(53);
                var3_3[1] = var1_1[0];
                break;
            }
            case 55: {
                var2_2 = 21;
                if (var1_1 == null) break;
                v6 = new String[2];
                var3_3 = v6;
                v6[0] = GameMIDlet.r().w.getKeyName(53);
                var3_3[1] = var1_1[0];
                break;
            }
            case 56: {
                v0 = 70;
                ** GOTO lbl358
            }
            case 57: {
                v0 = 22;
                ** GOTO lbl358
            }
            case 38: {
                var2_2 = 7;
                if (var1_1 != null) break;
                v7 = new String[1];
                var3_3 = v7;
                v7[0] = GameMIDlet.r().w.getKeyName(53);
                break;
            }
            case 39: {
                var2_2 = 19;
                if (var1_1 != null) break;
                v8 = new String[5];
                var3_3 = v8;
                v8[0] = GameMIDlet.r().w.getKeyName(52);
                var3_3[1] = GameMIDlet.r().w.getKeyName(54);
                var3_3[2] = GameMIDlet.r().w.getKeyName(50);
                var3_3[3] = GameMIDlet.r().w.getKeyName(56);
                var3_3[4] = GameMIDlet.r().w.getKeyName(53);
                break;
            }
            case 40: {
                v0 = 18;
                ** GOTO lbl358
            }
            case 41: {
                var2_2 = 8;
                if (var1_1 == null) break;
                var3_3 = var1_1;
                break;
            }
            case 42: {
                v0 = 9;
                ** GOTO lbl358
            }
            case 43: {
                var2_2 = 67;
                if (var1_1 == null) break;
                var3_3 = var1_1;
                break;
            }
            case 44: {
                var2_2 = 68;
                if (var1_1 == null) break;
                var3_3 = var1_1;
                break;
            }
            case 45: {
                v0 = 69;
                ** GOTO lbl358
            }
            case 58: {
                var2_2 = 10;
                if (var1_1 == null) break;
                var3_3 = var1_1;
                break;
            }
            case 59: {
                var2_2 = 11;
                if (var1_1 == null) break;
                var3_3 = var1_1;
                break;
            }
            case 60: {
                v0 = 12;
                ** GOTO lbl358
            }
            case 46: {
                v0 = 6;
                ** GOTO lbl358
            }
            case 47: {
                var2_2 = 14;
                if (var1_1 != null) break;
                v9 = new String[2];
                var3_3 = v9;
                v9[0] = GameMIDlet.r().w.getKeyName(50);
                var3_3[1] = GameMIDlet.r().w.getKeyName(56);
                break;
            }
            case 48: {
                v0 = 15;
                ** GOTO lbl358
            }
            case 49: {
                v0 = 16;
                ** GOTO lbl358
            }
            case 50: {
                v0 = 17;
                ** GOTO lbl358
            }
            case 51: {
                var2_2 = 20;
                if (var1_1 == null) break;
                var3_3 = var1_1;
                break;
            }
            case 52: {
                v0 = 13;
                ** GOTO lbl358
            }
            case 53: {
                var2_2 = 66;
                if (var1_1 == null) break;
                var3_3 = var1_1;
                break;
            }
            case 54: {
                var2_2 = 3;
                if (var1_1 == null) break;
                var3_3 = var1_1;
                break;
            }
            case 35: {
                v0 = 24;
                ** GOTO lbl358
            }
            case 36: {
                v0 = 4;
                ** GOTO lbl358
            }
            case 37: {
                v0 = 5;
lbl358:
                // 70 sources

                var2_2 = v0;
            }
        }
        return com.nokia.mid.appl.bloxx.a.a(var2_2, var3_3);
    }

    static {
        d = -2;
        char[] cArray = new char[]{'#', '\u2212', '-'};
    }
}


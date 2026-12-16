/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Font
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 */
import java.util.Vector;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class i {
    protected static int a = -1;
    public static Image b;
    private static String[] d;
    private static int[] e;
    private static int f;
    private static int g;
    private static boolean h;
    private static int i;
    private static Image j;
    private static boolean k;
    private static int l;
    protected static int c;
    private static long m;
    private static Image[] n;
    private static String[][] o;
    private static int[] p;
    private static int q;
    private static int r;
    private static String[][] s;
    private static int t;
    private static int u;
    private static int v;
    private static int w;
    private static int x;
    private static int y;
    private static int z;
    private static int A;
    private static int[] B;
    private static Font C;
    private static Font D;
    private static Font E;
    private static boolean F;

    public static void a(int[] nArray) {
        C = Font.getFont((int)32, (int)1, (int)0);
        D = Font.getFont((int)32, (int)0, (int)8);
        E = Font.getFont((int)32, (int)1, (int)8);
        f = Font.getFont((int)32, (int)1, (int)8).getHeight() + 4;
        e = nArray;
        j = g.c(0);
        f.c = true;
    }

    public static void a(Graphics graphics) {
        switch (a) {
            case 1: {
                i.b(graphics);
                break;
            }
            case 2: {
                i.c(graphics);
                break;
            }
            case 3: {
                i.d(graphics);
            }
        }
        if (F || d == null || d.length == 1) {
            f.c = false;
        }
    }

    public static void a(int n2, Image image, String string, int n3, int n4, int n5, int n6, int n7, String string2) {
        l = 0;
        i.c();
        n = new Image[n2];
        o = new String[n2][];
        p = new int[n2];
        u = n4;
        v = n5;
        w = n6;
        x = n7;
        a = 1;
        g = n3;
        i.a(image, string);
        m = 0L;
        f.c = true;
    }

    public static void a(Image image, String string, int n2, int n3, int n4, int n5, int n6, String string2) {
        i.c();
        a = 2;
        u = n3;
        v = n4;
        w = n5;
        x = n6;
        A = 255;
        g = n2;
        i.a(image, string);
        t = w - 32 - 0;
        f.c = true;
    }

    public static void a(int n2, int n3, int n4, int n5, int n6, int n7, int[] nArray) {
        i.c();
        a = 3;
        A = n6;
        g = n7;
        u = n2;
        v = n3;
        w = n4;
        w = Math.min(w, GameMIDlet.E - u);
        x = n5;
        x = Math.min(x, GameMIDlet.F - v);
        t = w - 16 - 0;
        if (nArray != null) {
            for (int i2 = 0; i2 < 3; ++i2) {
                i.B[i2] = nArray[i2];
            }
        }
        f.c = true;
    }

    public static void a() {
        i.c();
        f.c = true;
    }

    public static void a(int n2, Image image, String string, int n3) {
        if (a == 1) {
            if (image != null) {
                q = Math.max(q, image.getHeight());
                r = Math.max(r, image.getWidth());
            }
            if (n2 + 1 > l) {
                ++l;
            }
            i.n[n2] = image;
            i.o[n2] = i.a(string, w - 24 - r, D);
            i.p[n2] = n3;
        }
    }

    public static void a(String string) {
        int n2 = x - 36 - 16;
        s = i.a(string, n2, t, D);
        D.getHeight();
        if (s.length > 1) {
            h = true;
            i = 0;
        } else {
            k = true;
        }
        f.c = true;
    }

    public static void a(int n2) {
        if (h) {
            i += n2;
            i = Math.max(0, i);
            k = (i = Math.min(s.length - 1, i)) == s.length - 1;
        }
        f.c = true;
        c = f.a;
    }

    public static boolean b() {
        return k;
    }

    private static void a(Image image, String string) {
        F = false;
        b = image;
        if (string == null) {
            d = new String[]{""};
            F = true;
        } else {
            int n2 = GameMIDlet.E - 6;
            n2 = b != null ? (n2 -= 30) : (n2 -= 8);
            d = i.a(string, n2, C);
        }
        z = 0;
        y = 26;
        if (b != null) {
            y = Math.max(y, b.getHeight() + 12 + C.getHeight());
        }
        v = Math.max(v, z + y);
        if (w == -1) {
            w = GameMIDlet.E;
        }
        w = Math.min(w, GameMIDlet.E - u);
        if (x == -1) {
            x = GameMIDlet.F;
        }
        x = Math.min(GameMIDlet.F - v - f, x);
        f.c = true;
    }

    private static void c() {
        a = 0;
        d = null;
        k = false;
        i = 0;
        l = 0;
        c = 0;
        b = null;
        n = null;
        q = 0;
        r = 0;
        o = null;
        p = null;
        s = null;
        t = -1;
        u = -1;
        v = -1;
        w = -1;
        x = -1;
        y = -1;
        z = -1;
        A = -1;
        for (int i2 = 0; i2 < B.length; ++i2) {
            i.B[i2] = -1;
        }
        h = false;
    }

    private static void b(Graphics graphics) {
        i.e(graphics);
        if (f.c) {
            int n2;
            int n3;
            int n4;
            int n5;
            int n6 = D.getHeight();
            n6 = Math.max(n6, q + 2);
            graphics.setFont(D);
            int n7 = 0;
            n7 = f.a(4) == 1 ? u + w - 16 - r : u + 16 + r;
            int n8 = n5 = f.a(4) == 1 ? u + w - 8 : u + 8;
            if (g == 1) {
                n7 = u + (w >> 1);
            }
            int n9 = n4 = v + 8;
            int n10 = x - 16;
            int n11 = n10 / (n6 + 0);
            if (n11 < l) {
                n9 = n4 = v + 18 + 8;
                n10 = x - 52;
                n11 = n10 / (n6 + 0);
            }
            int n12 = n11 - 1 >> 1;
            int n13 = n6 - q >> 1;
            int n14 = n6 - D.getHeight() >> 1;
            int n15 = n6;
            int n16 = 0;
            int n17 = 0;
            for (n3 = 0; n3 < l; ++n3) {
                String[] stringArray = o[n3];
                if (n3 == c) {
                    n15 = n16;
                }
                n17 = n6 + D.getHeight() * (stringArray.length - 1);
                n16 += n17;
            }
            n3 = n15 - n12 * n6;
            boolean bl = false;
            boolean bl2 = false;
            n3 = Math.min(n3, n16 - n11 * n6);
            n3 = Math.max(0, n3);
            n9 -= n3;
            for (n2 = 0; n2 < l; ++n2) {
                int n18;
                String[] stringArray = o[n2];
                if (n2 == c) {
                    int n19;
                    int n20;
                    int n21;
                    Graphics graphics2;
                    graphics.setColor(e[6]);
                    if (f.a(4) == 1) {
                        n18 = D.stringWidth(o[n2][0]) + 16 + r + 3;
                        graphics2 = graphics;
                        n21 = u + w - 4 - n18;
                        n20 = n9 - -1;
                        n19 = n18;
                    } else {
                        graphics2 = graphics;
                        n21 = u + 8;
                        n20 = n9 - -1;
                        n19 = w - 16;
                    }
                    graphics2.fillRect(n21, n20, n19, n6 + D.getHeight() * (stringArray.length - 1));
                }
                if (p[n2] == 2) {
                    graphics.setColor(e[5]);
                } else {
                    graphics.setColor(e[2]);
                    graphics.setFont(D);
                    if (GameMIDlet.r().C == 1) {
                        graphics.setColor(0);
                    }
                    if (n2 == c) {
                        graphics.setColor(e[7]);
                        if (GameMIDlet.r().C == 1) {
                            graphics.setColor(0xFFFFFF);
                        }
                        graphics.setFont(E);
                    }
                }
                n18 = 17;
                if (g == 0) {
                    n18 = f.a(4) == 0 ? 20 : 24;
                }
                for (int i2 = 0; i2 < stringArray.length; ++i2) {
                    if (n9 >= n4 && n9 + n6 <= n4 + n10) {
                        if (n[n2] != null && i2 == 0) {
                            int n22;
                            int n23;
                            int n24;
                            Image image;
                            Graphics graphics3;
                            int n25 = 0;
                            if (g == 1) {
                                int n26 = 0;
                                for (int i3 = 0; i3 < stringArray.length; ++i3) {
                                    n26 = Math.max(n26, D.stringWidth(stringArray[i3]));
                                }
                                n25 = n7 - (r + 8 + (n26 >> 1));
                            }
                            n25 = n2 == c ? ++n25 : --n25;
                            if (f.a(4) == 1) {
                                graphics3 = graphics;
                                image = n[n2];
                                n24 = n5 - n25;
                                n23 = n9 + n13 - -1;
                                n22 = 24;
                            } else {
                                graphics3 = graphics;
                                image = n[n2];
                                n24 = n5 + n25;
                                n23 = n9 + n13 - -1;
                                n22 = 20;
                            }
                            graphics3.drawImage(image, n24, n23, n22);
                        }
                        graphics.drawString(stringArray[i2], n7, n9 + n14, n18);
                    } else if (n2 < c) {
                        bl = true;
                    } else {
                        bl2 = true;
                    }
                    if (i2 >= stringArray.length - 1) continue;
                    n9 += D.getHeight();
                }
                n9 += n6;
            }
            if (bl) {
                n2 = u + w / 2 - 9;
                int n27 = v + 8;
                i.a(graphics, n2, n27, true);
            }
            if (bl2) {
                n2 = u + w / 2 - 9;
                int n28 = v + x - 18 - 8;
                i.b(graphics, n2, n28, false);
            }
        }
    }

    private static void c(Graphics graphics) {
        i.e(graphics);
        if (f.c) {
            i.a(graphics, false);
        }
    }

    private static void d(Graphics graphics) {
        if (f.c) {
            int n2 = u + w;
            int n3 = v + x;
            graphics.setClip(u, v, n2, n3);
            if (A != 0) {
                int n4;
                int[] nArray;
                Graphics graphics2;
                int n5;
                int[] nArray2;
                Graphics graphics3;
                if (B[1] == -1) {
                    graphics3 = graphics;
                    nArray2 = e;
                    n5 = 4;
                } else {
                    graphics3 = graphics;
                    nArray2 = B;
                    n5 = 1;
                }
                graphics3.setColor(nArray2[n5]);
                graphics.fillRect(u, v, w, x);
                if (B[2] == -1) {
                    graphics2 = graphics;
                    nArray = e;
                    n4 = 8;
                } else {
                    graphics2 = graphics;
                    nArray = B;
                    n4 = 2;
                }
                graphics2.setColor(nArray[n4]);
                graphics.drawLine(u, v, n2, v);
                graphics.drawLine(n2, v, n2, n3);
                graphics.drawLine(u, n3, n2, n3);
                graphics.drawLine(u, v, u, n3);
            }
            i.a(graphics, true);
        }
    }

    private static void e(Graphics graphics) {
        block16: {
            int n2;
            int n3;
            int n4;
            block17: {
                int n5;
                int n6;
                int n7;
                int n8;
                block19: {
                    int n9;
                    int n10;
                    String string;
                    Graphics graphics2;
                    block20: {
                        String string2;
                        int n11;
                        int n12;
                        block18: {
                            graphics.setClip(0, 0, GameMIDlet.E, GameMIDlet.F);
                            n4 = f.a(4) == 1 ? GameMIDlet.E - 14 : 14;
                            graphics.setColor(e[1]);
                            if (F ? f.c : (f.c || d.length > 1) && b != null) {
                                graphics.drawImage(b, GameMIDlet.E >> 1, 6 + z, 17);
                            }
                            if (d == null) break block16;
                            n3 = z + (y - C.getHeight() >> 1);
                            if (b != null) {
                                n3 += b.getHeight() + C.getHeight() >> 1;
                            }
                            graphics.setColor(e[0]);
                            graphics.setFont(C);
                            n2 = 20;
                            if (f.a(4) == 1) {
                                n2 = 24;
                            }
                            if (b == null && g == 1) {
                                n4 = GameMIDlet.E >> 1;
                                n2 = 17;
                            }
                            if (b != null && f.a(4) == 0) {
                                n4 = GameMIDlet.E >> 1;
                                n2 = 17;
                            }
                            if (b != null && f.a(4) == 1) {
                                n4 = GameMIDlet.E >> 1;
                                n2 = 17;
                            }
                            if (d.length <= 1) break block17;
                            long l2 = System.currentTimeMillis();
                            if (m == 0L) {
                                m = l2;
                            }
                            int n13 = (int)(l2 - m);
                            int n14 = n13 % (1500 * d.length + 500);
                            n12 = n14 / 1500;
                            n11 = n14 % 1500;
                            if (n12 < d.length) {
                                n11 -= 1000;
                            } else {
                                n12 = -1;
                            }
                            n8 = graphics.getClipX();
                            n7 = graphics.getClipY();
                            n6 = graphics.getClipWidth();
                            n5 = graphics.getClipHeight();
                            graphics.setClip(0, z, GameMIDlet.E, y);
                            string2 = null;
                            if (n12 >= 0) {
                                string2 = d[n12];
                            }
                            if (n11 >= 0) break block18;
                            if (string2 == null) break block19;
                            graphics2 = graphics;
                            string = string2;
                            n10 = n4;
                            n9 = n3;
                            break block20;
                        }
                        String string3 = null;
                        if (n12 + 1 < d.length) {
                            string3 = d[n12 + 1];
                        }
                        int n15 = y * n11 / 500;
                        if (string2 != null) {
                            graphics.drawString(string2, n4, n3 - n15, n2);
                        }
                        if (string3 == null) break block19;
                        graphics2 = graphics;
                        string = string3;
                        n10 = n4;
                        n9 = n3 + y - n15;
                    }
                    graphics2.drawString(string, n10, n9, n2);
                }
                graphics.setClip(n8, n7, n6, n5);
                return;
            }
            if (f.c) {
                graphics.drawString(d[0], n4, n3, n2);
            }
        }
    }

    private static void a(Graphics graphics, boolean bl) {
        block13: {
            boolean bl2;
            int n2;
            int n3;
            Graphics graphics2;
            block14: {
                int n4;
                int n5;
                int n6;
                block12: {
                    int n7;
                    int n8;
                    int[] nArray;
                    Graphics graphics3;
                    int n9 = u;
                    int n10 = u + w;
                    n6 = u + w / 2;
                    int n11 = v;
                    n5 = v + x;
                    int n12 = n11 + 8;
                    int n13 = D.getHeight();
                    int n14 = n9 + 8;
                    if (f.a(4) == 1) {
                        n14 = n10 - 8;
                    }
                    if (a == 2) {
                        n14 = f.a(4) == 0 ? (n14 += 8) : (n14 -= 8);
                    }
                    if (B[0] == -1) {
                        graphics3 = graphics;
                        nArray = e;
                        n8 = 2;
                    } else {
                        graphics3 = graphics;
                        nArray = B;
                        n8 = 0;
                    }
                    graphics3.setColor(nArray[n8]);
                    graphics.setFont(D);
                    if (h && i > 0) {
                        n7 = n6 - 9;
                        n4 = n11 + 2;
                        i.a(graphics, n7, n4, false);
                    }
                    n12 += 18;
                    graphics.setClip(n9, n11, n10, n5);
                    for (n7 = 0; n7 < s[i].length; ++n7) {
                        int n15;
                        int n16;
                        int n17;
                        String string;
                        Graphics graphics4;
                        if (g == 1) {
                            graphics4 = graphics;
                            string = s[i][n7];
                            n17 = n6;
                            n16 = n12;
                            n15 = 17;
                        } else {
                            n4 = 24;
                            if (f.a(4) == 0) {
                                n4 = 20;
                            }
                            graphics4 = graphics;
                            string = s[i][n7];
                            n17 = n14;
                            n16 = n12;
                            n15 = n4;
                        }
                        graphics4.drawString(string, n17, n16, n15);
                        n12 += n13;
                    }
                    if (!k) break block12;
                    if (!bl) break block13;
                    n4 = n6 - 9;
                    int n18 = n5 - 18 - 1;
                    graphics2 = graphics;
                    n3 = n4;
                    n2 = n18;
                    bl2 = true;
                    break block14;
                }
                if (!h) break block13;
                n4 = n6 - 9;
                int n19 = n5 - 18 - 1;
                graphics2 = graphics;
                n3 = n4;
                n2 = n19;
                bl2 = false;
            }
            i.b(graphics2, n3, n2, bl2);
        }
        graphics.setClip(0, 0, GameMIDlet.E, GameMIDlet.F);
    }

    public static void a(Graphics graphics, int n2, int n3, boolean bl) {
        graphics.setClip(n2, n3, 18, 18);
        graphics.drawImage(j, n2, n3, 20);
        if (bl) {
            graphics.setClip(0, 0, GameMIDlet.E, GameMIDlet.F);
        }
    }

    public static void b(Graphics graphics, int n2, int n3, boolean bl) {
        int n4;
        int n5;
        Image image;
        Graphics graphics2;
        if (bl) {
            int n6 = n3 - 36;
            graphics.setClip(n2, n3, 18, 18);
            graphics2 = graphics;
            image = j;
            n5 = n2;
            n4 = n6;
        } else {
            graphics.setClip(n2, n3, 18, 18);
            graphics2 = graphics;
            image = j;
            n5 = n2;
            n4 = n3 - 18;
        }
        graphics2.drawImage(image, n5, n4, 20);
        graphics.setClip(0, 0, GameMIDlet.E, GameMIDlet.F);
    }

    private static String[] a(String string, int n2, Font font) {
        return i.a(string, -1, n2, font)[0];
    }

    private static String[][] a(String string, int n2, int n3, Font font) {
        int n4;
        int n5;
        int n6;
        System.currentTimeMillis();
        int n7 = string.length();
        Vector vector = new Vector();
        Vector<String> vector2 = null;
        new Vector();
        int n8 = 0;
        int n9 = 0;
        int n10 = 0;
        String string2 = null;
        String string3 = null;
        int n11 = 0;
        int n12 = 0;
        int n13 = font.getHeight();
        int n14 = 0;
        int n15 = 0;
        int n16 = 0;
        do {
            String string4;
            int n17;
            int n18;
            int n19;
            boolean bl;
            boolean bl2;
            block40: {
                int n20;
                block37: {
                    block41: {
                        block42: {
                            block38: {
                                block39: {
                                    block36: {
                                        bl2 = false;
                                        n5 = 0;
                                        bl = false;
                                        if (vector2 == null) {
                                            vector2 = new Vector<String>();
                                            n9 = 0;
                                        }
                                        if (n14 <= n8 && (n14 = string.indexOf(10, n8)) == -1) {
                                            n14 = n7;
                                        }
                                        if (n15 <= n8 && (n15 = string.indexOf("\\p", n8)) == -1) {
                                            n15 = n7;
                                        }
                                        if (n15 < n14) {
                                            n11 = n8;
                                            n12 = n15;
                                            n6 = n15 + "\\p".length();
                                            bl2 = true;
                                            n5 = 1;
                                        } else if (n14 < n15) {
                                            n11 = n8;
                                            n12 = n14;
                                            n6 = n14 + 1;
                                            n5 = 1;
                                        } else {
                                            n11 = n8;
                                            n12 = n7;
                                            n6 = n7;
                                        }
                                        n19 = string.indexOf(32, n11);
                                        n18 = string.indexOf(46, n11);
                                        if (n19 != -1 || n18 != -1) break block36;
                                        n20 = n7;
                                        break block37;
                                    }
                                    if (n19 != -1) break block38;
                                    n17 = n18 + 1;
                                    if (n17 >= n7) break block39;
                                    if (string.charAt(n17) != '.' && string.charAt(n17) != ' ') break block40;
                                    n20 = n7;
                                    break block37;
                                }
                                n20 = n7;
                                break block37;
                            }
                            if (n18 == -1 || n18 >= n19) break block41;
                            n17 = n18 + 1;
                            if (n17 >= n7) break block42;
                            if (string.charAt(n17) != '.' && string.charAt(n17) != ' ') break block40;
                            n20 = n19;
                            break block37;
                        }
                        n20 = n19;
                        break block37;
                    }
                    n20 = n19;
                }
                n17 = n20;
            }
            n17 = Math.min(n17, n12);
            n4 = n10 + font.substringWidth(string, n8, n17 - n8);
            int n21 = -1;
            while (n4 <= n3 && n17 != -1 && (n21 = n17) != n12) {
                int n22;
                n19 = string.indexOf(32, n17 + 1);
                n18 = string.indexOf(46, n17 + 1);
                if (n19 == -1 && n18 == -1) {
                    n22 = n7;
                } else if (n19 == -1) {
                    n17 = n18 + 1;
                    if (n17 < n7) {
                        if (string.charAt(n17) == '.' || string.charAt(n17) == ' ') {
                            n22 = n19;
                        }
                    } else {
                        n22 = n19;
                    }
                } else if (n18 != -1 && n18 < n19) {
                    n17 = n18 + 1;
                    if (n17 < n7) {
                        if (string.charAt(n17) == '.' || string.charAt(n17) == ' ') {
                            n22 = n19;
                        }
                    } else {
                        n22 = n19;
                    }
                } else {
                    n22 = n17 = n19;
                }
                if (n17 > n12 || n17 == -1) {
                    n17 = n12;
                }
                n4 = n10 + font.substringWidth(string, n8, n17 - n8);
            }
            if (n21 == -1) {
                bl = true;
            } else if (n21 < n12) {
                n12 = n21;
                n6 = string.charAt(n21) == ' ' ? n21 + 1 : n21;
                n5 = 1;
                bl2 = false;
            }
            n4 = n10 + font.substringWidth(string, n8, n12 - n8);
            string2 = string.substring(n8, n12);
            if (bl) {
                n6 = n8;
                do {
                    if (font.stringWidth(string4 = string.substring(n8, ++n6)) > n3) {
                        --n6;
                        break;
                    }
                    string2 = string4;
                } while (n6 < n7);
                n5 = 1;
            }
            n10 = n4;
            if (n5 != 0) {
                if (n2 != -1 && n9 + n13 > n2) {
                    vector.addElement(vector2);
                    vector2 = new Vector();
                    n9 = 0;
                }
                if ((n16 = string2.indexOf(12290, 0)) == 0) {
                    string4 = string3.substring(string3.length() - 2, string3.length() - 1);
                    string2 = string4.concat(string2);
                }
                vector2.addElement(string2);
                n9 += n13;
                string3 = string2;
                string2 = null;
                n10 = 0;
            }
            if (!bl2) continue;
            vector.addElement(vector2);
            vector2 = null;
        } while ((n8 = n6) < n7);
        if (vector2 != null) {
            if (string2 != null) {
                if (n2 != -1 && n9 + n13 > n2) {
                    vector.addElement(vector2);
                    vector2 = new Vector();
                }
                vector2.addElement(string2);
            }
            vector.addElement(vector2);
        }
        String[][] stringArray = new String[vector.size()][];
        for (n5 = 0; n5 < vector.size(); ++n5) {
            Vector vector3 = (Vector)vector.elementAt(n5);
            n4 = vector3.size();
            stringArray[n5] = new String[n4];
            for (int i2 = 0; i2 < n4; ++i2) {
                stringArray[n5][i2] = (String)vector3.elementAt(i2);
            }
        }
        return stringArray;
    }

    static {
        g = 0;
        l = 0;
        c = 0;
        t = -1;
        u = -1;
        v = -1;
        w = -1;
        x = -1;
        y = -1;
        z = -1;
        A = -1;
        B = new int[3];
    }
}


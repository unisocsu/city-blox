/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Font
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 */
import java.io.DataInputStream;
import java.io.DataOutputStream;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class k {
    private static final int[] A;
    private static final int[] B;
    private static final int[] C;
    private static final int[] D;
    private static final int[] E;
    private static final int[] F;
    public static int[] a;
    public static int[] b;
    private static boolean G;
    private static boolean H;
    private static boolean I;
    private static boolean J;
    private static boolean K;
    private static Image L;
    private static Image M;
    private static Image N;
    private static Image O;
    private static Image[] P;
    private static Image Q;
    private static Image R;
    private static Image S;
    private static Image T;
    private static Image U;
    public static Image[] c;
    public static boolean d;
    public static int e;
    public static int f;
    public static int g;
    public static int h;
    private static final int[] V;
    public static int i;
    public static int j;
    private static int W;
    private static int X;
    private static int Y;
    public static int k;
    private static int Z;
    private static int aa;
    public static boolean l;
    private static int ab;
    private static Font ac;
    private static String[][] ad;
    private static String[] ae;
    private static String[] af;
    private static String[] ag;
    private static String[] ah;
    private static final int[] ai;
    private static final int[] aj;
    private static int ak;
    public static int m;
    private static final int[] al;
    public static int n;
    private static String[] am;
    private static String[] an;
    private static String[] ao;
    static boolean o;
    public static int p;
    static boolean q;
    public static boolean[] r;
    public static int s;
    private static int ap;
    public static int t;
    private static Image aq;
    private static int ar;
    private static boolean as;
    private static boolean at;
    private static final char[] au;
    private static int av;
    public static int u;
    private static int aw;
    private static int ax;
    private static boolean ay;
    private static int az;
    public static boolean v;
    private static int aA;
    private static int[] aB;
    private static int aC;
    public static String[] w;
    private static int aD;
    private static int aE;
    private static int aF;
    private static int aG;
    public static int x;
    public static int y;
    private static boolean aH;
    static int z;

    public static void a() {
        ac = House.q();
        aC = 51;
        aC -= 2;
        aC /= ac.getHeight();
        a = new int[75];
        b = new int[25];
        r = new boolean[46];
        aB = new int[16];
        ao = new String[]{g.d(83), g.d(84), g.d(85), g.d(86), g.d(87), g.d(88), g.d(89), g.d(90)};
        ad = new String[12][];
        int n2 = GameMIDlet.E - 14;
        String[] stringArray = new String[]{g.d(99), g.d(100), g.d(101), g.d(102)};
        for (int i2 = 0; i2 < 4; ++i2) {
            k.ad[i2] = House.a(stringArray[i2], ac, n2);
            k.ad[4 + i2] = House.a(g.a(62, new String[]{ao[i2], "" + House.l[i2]}), ac, n2);
            k.ad[8 + i2] = House.a(g.a(63, new String[]{"" + V[ai[i2]]}), ac, n2);
        }
        ae = House.a(g.d(65), ac, n2);
        af = House.a(g.d(66), ac, n2);
        ag = House.a(g.d(64), ac, n2);
    }

    public static void b() {
        d = false;
        f = 0;
        i = 2;
        j = 2;
        g = 0;
        t = 0;
        av = 0;
        m = -1;
        o = false;
        q = true;
        k = 0;
        l = false;
        s = 0;
        u = 0;
        v = false;
        g = 0;
        x = -1;
        y = -1;
        k.m();
        k.g();
        k.h();
        e = 0;
        if (!r[0]) {
            House.a(g.d(36), null, null);
            k.r[0] = true;
            o = true;
        }
    }

    public static boolean c() {
        House.b.a();
        L = g.c(21);
        M = g.c(22);
        N = g.c(23);
        if (!House.e(20)) {
            return false;
        }
        O = g.c(24);
        P = new Image[5];
        k.P[0] = g.c(25);
        if (!House.e(25)) {
            return false;
        }
        k.P[1] = g.c(26);
        k.P[2] = g.c(27);
        k.P[3] = g.c(28);
        if (!House.e(30)) {
            return false;
        }
        k.P[4] = g.c(29);
        Q = g.c(30);
        if (!House.e(40)) {
            return false;
        }
        R = g.c(31);
        S = g.c(15);
        T = g.c(16);
        if (!House.e(50)) {
            return false;
        }
        U = g.c(17);
        c = new Image[9];
        k.c[0] = g.c(71);
        if (!House.e(60)) {
            return false;
        }
        k.c[1] = g.c(72);
        k.c[2] = g.c(73);
        if (!House.e(70)) {
            return false;
        }
        k.c[3] = g.c(74);
        k.c[4] = g.c(75);
        if (!House.e(80)) {
            return false;
        }
        k.c[5] = g.c(76);
        k.c[6] = g.c(77);
        if (!House.e(90)) {
            return false;
        }
        k.c[7] = g.c(78);
        k.c[8] = g.c(79);
        if (!House.e(100)) {
            return false;
        }
        am = new String[]{"-", g.d(71), g.d(72), g.d(73), g.d(74), g.d(75), g.d(76), g.d(77), g.d(78), g.d(79)};
        an = new String[]{g.d(47), g.d(49), g.d(50)};
        return true;
    }

    public static void a(int n2, int n3, int n4) {
        d = false;
        f = 1;
        W = n2;
        X = n3;
        Y = n4;
        i = 2;
        j = 2;
        aF = 700;
        aG = 0;
        aH = true;
        if (at && n3 == 0) {
            k.o();
        }
        if (!r[3]) {
            String string = g.d(39) + '\n' + g.d(158);
            House.a(string, null, null);
            k.r[3] = true;
            o = true;
        }
        if (!r[38] && House.d == 2) {
            House.a(g.d(46), null, null);
            k.r[38] = true;
            o = true;
        }
    }

    public static int d() {
        if (m >= e) {
            return e + 5;
        }
        return e + 1;
    }

    public static void a(int n2, int n3) {
        int n4 = k.c(n2, n3);
        if (n4 == 0) {
            G = true;
        } else if (n4 == 1) {
            H = true;
        } else if (n4 == 2) {
            I = true;
        } else if (n4 == 3) {
            J = true;
        } else if (n4 == 5) {
            K = true;
        }
        int n5 = n2 - 48;
        if (n5 >= 0 && n5 <= 9 && n5 == au[av++] - 48) {
            if (av == au.length) {
                at = true;
                av = 0;
                k.g();
                return;
            }
        } else {
            av = 0;
        }
    }

    private static int c(int n2, int n3) {
        int n4;
        block12: {
            int n5;
            block3: {
                block7: {
                    block11: {
                        block10: {
                            block9: {
                                block8: {
                                    block6: {
                                        block5: {
                                            block4: {
                                                block2: {
                                                    n4 = -1;
                                                    if (n2 != 50) break block2;
                                                    n5 = 0;
                                                    break block3;
                                                }
                                                if (n2 != 56) break block4;
                                                n5 = 1;
                                                break block3;
                                            }
                                            if (n2 != 52) break block5;
                                            n5 = 2;
                                            break block3;
                                        }
                                        if (n2 != 54) break block6;
                                        n5 = 3;
                                        break block3;
                                    }
                                    if (n2 == 53) break block7;
                                    if (n3 != 1) break block8;
                                    n5 = 0;
                                    break block3;
                                }
                                if (n3 != 6) break block9;
                                n5 = 1;
                                break block3;
                            }
                            if (n3 != 2) break block10;
                            n5 = 2;
                            break block3;
                        }
                        if (n3 != 5) break block11;
                        n5 = 3;
                        break block3;
                    }
                    if (n3 != 8) break block12;
                }
                n5 = 5;
            }
            n4 = n5;
        }
        return n4;
    }

    public static void e() {
        G = false;
        H = false;
        I = false;
        J = false;
        K = false;
    }

    public static boolean f() {
        return d;
    }

    /*
     * Unable to fully structure code
     */
    public static void b(int var0, int var1_1) {
        block85: {
            block86: {
                block87: {
                    block84: {
                        block77: {
                            block83: {
                                block82: {
                                    block81: {
                                        block80: {
                                            block79: {
                                                block78: {
                                                    block76: {
                                                        if (k.k >= 0) {
                                                            k.k -= var0;
                                                        }
                                                        if (k.s >= 0) {
                                                            k.s -= var0;
                                                            if (k.t > 0) {
                                                                k.ap = k.ap % 2 + 1;
                                                                if (k.s < 0) {
                                                                    k.s = --k.t > 0 ? 300 : 1199;
                                                                }
                                                            }
                                                        }
                                                        k.aA += var0 >> 4;
                                                        k.aA %= 71;
                                                        if (k.f == 0) {
                                                            k.ar += var0;
                                                            k.ar %= 500;
                                                        }
                                                        k.ax += var0;
                                                        k.ax %= 800;
                                                        if (!k.o && !k.r[1]) {
                                                            House.a(g.d(37), null, null);
                                                            k.r[1] = true;
                                                            k.o = true;
                                                        }
                                                        if (!k.o && !k.r[2]) {
                                                            House.a(g.d(38), null, null);
                                                            k.r[2] = true;
                                                            k.o = true;
                                                        }
                                                        if (!k.o && !k.r[5] && k.h == 1) {
                                                            House.a(g.a(41, new String[]{"" + k.V[k.h]}), null, null);
                                                            k.r[5] = true;
                                                            k.o = true;
                                                        }
                                                        if (!k.o && !k.r[4 + k.h] && k.h > 1 && k.h < 20) {
                                                            switch (k.h) {
                                                                case 5: {
                                                                    v0 = 58;
                                                                    break;
                                                                }
                                                                case 17: {
                                                                    v0 = 59;
                                                                    break;
                                                                }
                                                                case 19: {
                                                                    v0 = 60;
                                                                    break;
                                                                }
                                                                default: {
                                                                    v0 = 43;
                                                                }
                                                            }
                                                            var2_2 = v0;
                                                            House.a(g.a(v0, new String[]{"" + k.V[k.h]}), null, null);
                                                            k.r[4 + k.h] = true;
                                                            k.o = true;
                                                        }
                                                        if (!k.o && !k.r[43] && k.h == 20) {
                                                            House.a(g.d(52), null, null);
                                                            k.r[43] = true;
                                                            k.o = true;
                                                        }
                                                        if (!k.o && !k.r[24] && k.n == 1) {
                                                            House.a(g.d(45), null, k.c[0]);
                                                            k.p = 0;
                                                            k.r[24] = true;
                                                            k.o = true;
                                                        }
                                                        if (!k.o && !k.r[23 + k.n] && k.n > 1) {
                                                            House.a(g.a(44, new String[]{k.am[k.n - 1], k.am[k.n]}), null, k.c[k.n - 1]);
                                                            k.p = k.n - 1;
                                                            k.r[23 + k.n] = true;
                                                            k.o = true;
                                                        }
                                                        if (!k.o && !k.r[33] && k.h == 2) {
                                                            House.a(g.d(42), null, null);
                                                            k.r[33] = true;
                                                            k.o = true;
                                                        }
                                                        if (!(k.o || k.r[33 + k.ak] || k.ak <= 0 || k.l)) {
                                                            House.a(k.an[k.ak - 1], null, null);
                                                            k.r[33 + k.ak] = true;
                                                            k.o = true;
                                                        }
                                                        if (!k.o && !k.r[37] && k.r[34]) {
                                                            House.a(g.d(48), null, null);
                                                            k.r[37] = true;
                                                            k.o = true;
                                                        }
                                                        if (!(k.o || k.r[39 + k.m] || k.m < 0 || k.l)) {
                                                            House.a(g.a(51, new String[]{k.ao[4 + k.m]}), null, null);
                                                            k.r[39 + k.m] = true;
                                                            k.o = true;
                                                        }
                                                        if (!k.o && !k.r[44] && k.ay) {
                                                            House.a(g.a(53, new String[]{k.am[k.n]}), null, null);
                                                            k.r[44] = true;
                                                            k.o = true;
                                                        }
                                                        if (!k.o && !k.r[45] && k.r[44]) {
                                                            House.a(g.a(54, new String[]{"" + k.V[20]}), null, null);
                                                            k.r[45] = true;
                                                            k.o = true;
                                                        }
                                                        if (k.x >= 0 && (k.x -= var0) < 0) {
                                                            k.d = true;
                                                            k.e();
                                                        }
                                                        if (k.f == 1) {
                                                            if (k.aF >= 0) {
                                                                k.aF -= var0;
                                                            } else {
                                                                k.aG += var0;
                                                                k.aG %= 2000;
                                                            }
                                                        }
                                                        if (k.y >= 0 && k.f == 1 && (k.y -= var0) < 750) {
                                                            k.f = 0;
                                                        }
                                                        if (k.l && !k.o) {
                                                            k.ab -= var0;
                                                            if (k.i >= 0) {
                                                                k.u = 0;
                                                                if (k.ab > 0) {
                                                                    k.u = (k.aw - k.g) * k.ab / 3000;
                                                                }
                                                            }
                                                            if (k.ab < 0 && k.aH && k.i >= 0) {
                                                                k.a[(k.j * 5 + k.i) * 3 + 0] = k.W;
                                                                k.a[(k.j * 5 + k.i) * 3 + 1] = k.X;
                                                                k.a[(k.j * 5 + k.i) * 3 + 2] = k.Y;
                                                                k.n();
                                                                k.g();
                                                                v1 = false;
                                                            } else if (k.ab < 0) {
                                                                if (k.i >= 0) {
                                                                    k.v = true;
                                                                    k.h();
                                                                }
                                                                if (!k.r[4]) {
                                                                    House.a(g.d(40), null, null);
                                                                    k.r[4] = true;
                                                                    k.o = true;
                                                                }
                                                                k.y = 1500;
                                                                k.l = false;
                                                                v1 = k.aH = true;
                                                            }
                                                        }
                                                        if (!k.o) break block76;
                                                        if (k.G) {
                                                            House.l(-1);
                                                        } else if (k.H) {
                                                            if (House.l(1)) {
                                                                k.o = false;
                                                                k.q = true;
                                                                k.n();
                                                            }
                                                        } else if (k.K && House.l(0)) {
                                                            k.o = false;
                                                            k.q = true;
                                                            k.n();
                                                        }
                                                        break block77;
                                                    }
                                                    if (k.f != 0) break block78;
                                                    if (k.x < 0 && k.y < 0) {
                                                        if (k.G) {
                                                            if (k.e > 0) {
                                                                --k.e;
                                                            }
                                                        } else if (k.H) {
                                                            if (k.e < 3) {
                                                                ++k.e;
                                                            }
                                                        } else if (k.K && (k.e <= k.ak && k.e <= k.az || k.at)) {
                                                            k.x = 500;
                                                        }
                                                    }
                                                    break block77;
                                                }
                                                if (k.aF >= 0 || k.l || k.y >= 0) break block77;
                                                if (!k.G) break block79;
                                                if (k.i >= 0 && k.j > 0) {
                                                    --k.j;
                                                    k.Z = 0;
                                                    k.aa = 34;
                                                    k.k = 150;
                                                }
                                                break block77;
                                            }
                                            if (!k.H) break block80;
                                            if (k.j < 4) {
                                                ++k.j;
                                                k.Z = 0;
                                                k.aa = -34;
                                                k.k = 150;
                                            }
                                            break block77;
                                        }
                                        if (!k.I) break block81;
                                        if (k.i > 0) {
                                            --k.i;
                                            k.Z = 34;
                                            k.aa = 0;
                                            k.k = 150;
                                        } else if (k.i == 0) {
                                            k.Z = 8 + k.i * 34 - -32;
                                            k.aa = 29 + k.j * 34 - 161;
                                            --k.i;
                                            k.j = 4;
                                            k.k = 150;
                                        }
                                        break block77;
                                    }
                                    if (!k.J) break block82;
                                    if (k.i < 0) {
                                        k.Z = -32 - (8 + ++k.i * 34);
                                        k.aa = 161 - (29 + k.j * 34);
                                        k.k = 150;
                                    } else if (k.i < 4) {
                                        ++k.i;
                                        k.Z = -34;
                                        k.aa = 0;
                                        k.k = 150;
                                    }
                                    break block77;
                                }
                                if (!k.K || k.i >= 0 && k.b[k.j * 5 + k.i] < k.W - 1 && !k.at) break block77;
                                k.l = true;
                                k.ab = 3000;
                                if (k.i < 0) break block77;
                                k.aw = k.g;
                                k.g -= k.a[(k.j * 5 + k.i) * 3 + 1];
                                k.u = k.aw - (k.g += k.X);
                                k.aq = k.T;
                                var2_2 = GameMIDlet.E - 14;
                                if (k.g <= k.aw) break block83;
                                v2 = g.a(67, new String[]{"" + (k.g - k.aw)});
                                ** GOTO lbl214
                            }
                            if (k.g < k.aw) {
                                var3_4 = g.a(69, new String[]{"" + (k.aw - k.g)});
                                k.ah = House.a(var3_4, k.ac, var2_2);
                                k.aq = k.U;
                            } else {
                                v2 = g.d(68);
lbl214:
                                // 2 sources

                                var3_4 = v2;
                                k.ah = House.a(v2, k.ac, var2_2);
                            }
                            k.t = 0;
                            if (k.g / 10000 != k.aw / 10000) {
                                v3 = 5;
                            } else if (k.g / 1000 != k.aw / 1000) {
                                v3 = 4;
                            } else if (k.g / 100 != k.aw / 100) {
                                v3 = 3;
                            } else if (k.g / 10 != k.aw / 10) {
                                v3 = 2;
                            } else if (k.g != k.aw) {
                                v3 = k.t = 1;
                            }
                            if (k.t > 0) {
                                k.s = 300;
                            }
                            k.as = k.a[(k.j * 5 + k.i) * 3 + 0] != 0;
                            k.a[(k.j * 5 + k.i) * 3 + 0] = 0;
                        }
                        k.e();
                        var2_3 = k.w;
                        if (k.ad == null) {
                            k.ad = new String[12][];
                        }
                        if (k.f != 0) break block84;
                        v4 = k.e <= k.m ? k.ad[4 + k.e] : (k.e <= k.ak ? k.ad[k.e] : k.ad[8 + k.e]);
                        break block85;
                    }
                    if (k.ah != null) break block86;
                    var3_5 = GameMIDlet.E - 14;
                    if (k.g <= k.aw) break block87;
                    v5 = g.a(67, new String[]{"" + (k.g - k.aw)});
                    ** GOTO lbl256
                }
                if (k.g < k.aw) {
                    var4_6 = g.a(69, new String[]{"" + (k.aw - k.g)});
                    k.ah = House.a(var4_6, k.ac, var3_5);
                    k.aq = k.U;
                } else {
                    v5 = g.d(68);
lbl256:
                    // 2 sources

                    var4_7 = v5;
                    k.ah = House.a(v5, k.ac, var3_5);
                }
            }
            v4 = k.i < 0 ? k.ag : (k.l != false || k.y >= 0 ? k.ah : (k.b[k.j * 5 + k.i] < k.W - 1 ? k.af : k.ae));
        }
        k.w = v4;
        k.aE -= var1_1;
        if (!k.w.equals(var2_3)) {
            k.aE = 2000;
            k.aD = 0;
        }
        if (k.aE < 0 && k.w.length > k.aC) {
            k.aE = 2000;
            if ((k.aD += k.aC) >= k.w.length + k.aC) {
                k.aD = 0;
            }
        }
    }

    public static void a(Graphics graphics) {
        int n2;
        int n3;
        int n4;
        int n5;
        int n6;
        int n7;
        block59: {
            block62: {
                int n8;
                int n9;
                int n10;
                Image image;
                Graphics graphics2;
                block63: {
                    int n11;
                    int n12;
                    int n13;
                    int n14;
                    block60: {
                        int n15;
                        block61: {
                            int n16;
                            int n17;
                            int n18;
                            int n19;
                            int n20;
                            int n21;
                            int n22;
                            int n23;
                            int n24;
                            int n25;
                            int n26;
                            int n27 = GameMIDlet.F;
                            n27 -= 55;
                            for (n7 = 58; n7 <= n27; ++n7) {
                                graphics.setColor(A[0] + A[3] * (n7 - 58) / (n27 - 58), A[1] + A[4] * (n7 - 58) / (n27 - 58), A[2] + A[5] * (n7 - 58) / (n27 - 58));
                                graphics.drawLine(0, n7, GameMIDlet.E, n7);
                            }
                            n7 = 0;
                            for (n26 = 0; n26 < 18; ++n26) {
                                graphics.setColor(B[n26]);
                                if (n26 == 2) {
                                    graphics.fillRect(3, n7, 56, 40);
                                    continue;
                                }
                                if (n26 == 3) {
                                    graphics.fillRect(59, n7, GameMIDlet.E - 6 - 56, 40);
                                    n7 += 40;
                                    continue;
                                }
                                graphics.drawLine(3, n7, GameMIDlet.E - 3, n7);
                                ++n7;
                            }
                            n26 = GameMIDlet.E - 6;
                            if (h < V.length - 1) {
                                for (n6 = h; n6 < V.length - 2 && g + u > V[n6 + 1]; ++n6) {
                                }
                                n25 = V[n6];
                                n24 = V[n6 + 1];
                                n26 = (g + u - n25) * n26 / (n24 - n25);
                            }
                            graphics.setColor(-89856);
                            graphics.fillRect(3, 43, n26, 6);
                            graphics.setColor(-130816);
                            graphics.fillRect(3, 49, n26, 3);
                            graphics.setClip(0, 0, 3, L.getHeight());
                            graphics.drawImage(L, 0, 0, 20);
                            graphics.setClip(GameMIDlet.E - 3, 0, 3, L.getHeight());
                            graphics.drawImage(L, GameMIDlet.E - 3 - 3, 0, 20);
                            n25 = 0;
                            n24 = -15922164;
                            if (h == 0) {
                                n25 = -42;
                                n24 = -4602071;
                            }
                            graphics.setClip(8, 12, 14, M.getHeight());
                            graphics.drawImage(M, 8 + n25, 12, 20);
                            graphics.setClip(0, 0, GameMIDlet.E, GameMIDlet.F);
                            graphics.setColor(-5858534);
                            graphics.drawLine(24, 16, 53, 16);
                            graphics.setColor(n24);
                            graphics.fillRect(24, 17, 30, 10);
                            graphics.setColor(-1971082);
                            graphics.drawLine(24, 27, 53, 27);
                            if (h > 0) {
                                k.a(graphics, S, h + "<20", 54, 18, 7, 6, 1, 0);
                            }
                            graphics.setClip(76, 12, 14, M.getHeight());
                            graphics.drawImage(M, 62, 12, 20);
                            graphics.setClip(0, 0, GameMIDlet.E, GameMIDlet.F);
                            if (s >= 0) {
                                k.a(graphics, aq, ":", 96, 16, 7, 0, 0, 0);
                            }
                            int n28 = 0;
                            for (int i2 = 0; i2 < 6; ++i2) {
                                n28 = i2 == 5 ? 3 : (5 - i2 <= t ? ap : 0);
                                graphics.setClip(100 + i2 * 14, 10, 14, 25);
                                graphics.drawImage(N, 100 + (i2 - n28) * 14, 10, 20);
                            }
                            Image image2 = T;
                            if (t == 0 && s >= 0 && s % 400 < 200) {
                                image2 = aq;
                            }
                            k.a(graphics, image2, "" + g, 167, 16, 7, 14, 5, t);
                            int n29 = -1907998;
                            n24 = -15922164;
                            n25 = -28;
                            int n30 = 0;
                            if (i >= 0) {
                                n30 = a[(j * 5 + i) * 3 + 0];
                            }
                            if (f == 0 || y >= 0 || l) {
                                n29 = -3686478;
                                n24 = -5399421;
                                n25 -= 28;
                            }
                            n6 = GameMIDlet.E - 60;
                            graphics.setClip(n6, 12, 14, M.getHeight());
                            graphics.drawImage(M, n6 + n25, 12, 20);
                            graphics.setClip(0, 0, GameMIDlet.E, GameMIDlet.F);
                            graphics.setColor(n29);
                            graphics.fillRect(n6 += 20, 8, 30, 12);
                            graphics.setColor(n24);
                            graphics.fillRect(n6 + 1, 9, 28, 10);
                            if (n30 == 0) {
                                n29 = -3686478;
                                n24 = -5399421;
                            }
                            graphics.setColor(n29);
                            graphics.fillRect(n6, 21, 30, 12);
                            graphics.setColor(n24);
                            graphics.fillRect(n6 + 1, 22, 28, 10);
                            if (f == 1 && y < 0 && !l) {
                                graphics.setColor(C[4 + W - 1]);
                                graphics.fillRect(n6 + 1, 9, 7, 10);
                                graphics.setColor(C[W - 1]);
                                graphics.fillRect(n6 + 1, 9, 6, 9);
                                k.a(graphics, S, "" + X, n6 + 26, 9, 7, 6, 1, 0);
                                if (n30 > 0) {
                                    graphics.setColor(C[4 + n30 - 1]);
                                    graphics.fillRect(n6 + 1, 22, 7, 10);
                                    graphics.setColor(C[n30 - 1]);
                                    graphics.fillRect(n6 + 1, 22, 6, 9);
                                    n5 = a[(j * 5 + i) * 3 + 1];
                                    k.a(graphics, S, "" + n5, n6 + 26, 22, 7, 6, 1, 0);
                                }
                            }
                            n7 = GameMIDlet.F - 56;
                            graphics.setColor(-15463412);
                            graphics.drawLine(3, n7, GameMIDlet.E - 3, n7);
                            graphics.setColor(-8556946);
                            graphics.drawLine(3, n7 + 1, GameMIDlet.E - 3, n7 + 1);
                            graphics.setColor(-1318431);
                            graphics.drawLine(3, n7 + 2, GameMIDlet.E - 3, n7 + 2);
                            graphics.setColor(-1);
                            graphics.fillRect(3, n7 + 3, GameMIDlet.E - 6, 51);
                            graphics.setColor(-1318431);
                            graphics.drawLine(3, n7 + 56 - 2, GameMIDlet.E - 3, n7 + 56 - 2);
                            graphics.setColor(-8556946);
                            graphics.drawLine(3, n7 + 56 - 1, GameMIDlet.E - 3, n7 + 56 - 1);
                            graphics.setClip(0, n7, 3, L.getHeight());
                            graphics.drawImage(L, -6, n7, 20);
                            graphics.setClip(GameMIDlet.E - 3, n7, 3, L.getHeight());
                            graphics.drawImage(L, GameMIDlet.E - 12, n7, 20);
                            graphics.setClip(0, 0, GameMIDlet.E, GameMIDlet.F);
                            n5 = n7 + 4;
                            graphics.setColor(-16777216);
                            for (n23 = aD; n23 < aD + aC && n23 < w.length; ++n23) {
                                int n31;
                                int n32;
                                int n33;
                                String string;
                                Graphics graphics3;
                                if (f.a(4) == 1) {
                                    graphics.setFont(ac);
                                    graphics3 = graphics;
                                    string = w[n23];
                                    n33 = GameMIDlet.E - 7;
                                    n32 = n5;
                                    n31 = 24;
                                } else {
                                    graphics.setFont(ac);
                                    graphics3 = graphics;
                                    string = w[n23];
                                    n33 = 7;
                                    n32 = n5;
                                    n31 = 20;
                                }
                                graphics3.drawString(string, n33, n32, n31);
                                n5 += ac.getHeight();
                            }
                            n5 = 0;
                            if (y >= 0) {
                                n5 = y - 750;
                                if (n5 > 0) {
                                    n5 = -n5;
                                }
                                n5 += 750;
                            }
                            n6 = (GameMIDlet.E - 28 - 11 - 173 >> 1) + 28 + 11;
                            n7 = 60 + (GameMIDlet.F - 60 - 56 - 173 + 1 >> 1);
                            if (f == 1) {
                                n23 = 0;
                                if (y >= 0) {
                                    n22 = -(n6 + -37 + (O.getWidth() << 1));
                                    n23 = n22 * n5 / 750;
                                }
                                graphics.drawImage(O, n6 + -37 + n23, n7 + 140, 20);
                            }
                            graphics.setColor(-1);
                            graphics.fillRect(n6, n7, 173, 173);
                            graphics.setColor(-12566464);
                            graphics.fillRect(n6 + 1, n7 + 1, 171, 171);
                            n23 = e;
                            if (f == 1) {
                                n23 = W - 1;
                            }
                            n22 = F[n23] >> 16 & 0xFF;
                            int n34 = F[n23] >> 8 & 0xFF;
                            int n35 = F[n23] & 0xFF;
                            int n36 = F[n23 + 4] >> 16 & 0xFF;
                            int n37 = F[n23 + 4] >> 8 & 0xFF;
                            int n38 = F[n23 + 4] & 0xFF;
                            n14 = ax - 400;
                            if (n14 > 0) {
                                n14 = -n14;
                            }
                            n22 += (n36 - n22) * (n14 += 400) / 400;
                            n34 += (n37 - n34) * n14 / 400;
                            n35 += (n38 - n35) * n14 / 400;
                            int n39 = n22 << 16 | n34 << 8 | n35;
                            for (n4 = 0; n4 < 5; ++n4) {
                                for (n3 = 0; n3 < 5; ++n3) {
                                    n2 = E[ak];
                                    n15 = D[ak];
                                    if (!(b[n4 * 5 + n3] < n23 || l || y >= 0 || e > ak || aF >= 0 && f == 1)) {
                                        n2 = n39;
                                        n15 = n39;
                                    }
                                    graphics.setColor(D[ak]);
                                    graphics.fillRect(n6 + 5 + n3 * 34, n7 + 5 + n4 * 34, 27, 27);
                                    graphics.setColor(n2);
                                    graphics.fillRect(n6 + 5 + 1 + n3 * 34, n7 + 5 + 1 + n4 * 34, 25, 25);
                                    graphics.setColor(n15);
                                    graphics.fillRect(n6 + 5 + 2 + n3 * 34, n7 + 5 + 2 + n4 * 34, 23, 23);
                                    graphics.setColor(E[ak]);
                                    graphics.fillRect(n6 + 5 + 3 + n3 * 34, n7 + 5 + 3 + n4 * 34, 21, 21);
                                }
                            }
                            graphics.setStrokeStyle(1);
                            graphics.setColor(-7171438);
                            for (n4 = 0; n4 < 4; ++n4) {
                                n3 = n6 + 5 + 27 + 3 + n4 * 34;
                                graphics.drawLine(n3, n7 + 5 + 1, n3, n7 + 173 - 5 - 2);
                            }
                            for (n4 = 0; n4 < 4; ++n4) {
                                n3 = n7 + 5 + 27 + 3 + n4 * 34;
                                graphics.drawLine(n6 + 5 + 1, n3, n6 + 173 - 5 - 2, n3);
                            }
                            graphics.setStrokeStyle(0);
                            graphics.setColor(-13108);
                            n4 = 32 * aA >> 8;
                            for (n3 = 0; n3 < 4; ++n3) {
                                n2 = n7 + 5 + aB[n3 * 2 + 0] * 34;
                                n15 = n7 + 5 + aB[n3 * 2 + 1] * 34 - 7 - 1;
                                n21 = n6 + 5 + 27 + 3 + n3 * 34;
                                for (n20 = n2 + n4; n20 < n15; n20 += 9) {
                                    graphics.drawLine(n21 - 1, n20, n21 - 1, n20 + 1);
                                }
                                for (n20 = n15 - n4; n20 > n2; n20 -= 9) {
                                    graphics.drawLine(n21 + 1, n20, n21 + 1, n20 + 1);
                                }
                            }
                            for (n3 = 0; n3 < 4; ++n3) {
                                n2 = n6 + 5 + aB[8 + n3 * 2 + 0] * 34;
                                n15 = n6 + 5 + aB[8 + n3 * 2 + 1] * 34 - 7 - 1;
                                n21 = n7 + 5 + 27 + 3 + n3 * 34;
                                for (n20 = n2 + n4; n20 < n15; n20 += 9) {
                                    graphics.drawLine(n20, n21 + 1, n20 + 1, n21 + 1);
                                }
                                for (n20 = n15 - n4; n20 > n2; n20 -= 9) {
                                    graphics.drawLine(n20, n21 - 1, n20 + 1, n21 - 1);
                                }
                            }
                            for (n2 = 0; n2 < 25; ++n2) {
                                n15 = a[n2 * 3 + 0];
                                n21 = a[n2 * 3 + 2];
                                if (n15 == 0) continue;
                                n4 = n6 + 8 + n2 % 5 * 34;
                                n3 = n7 + 29 + n2 / 5 * 34 - P[n15 - 1].getHeight();
                                graphics.setClip(n4, n3 += 0, P[n15 - 1].getWidth() / 4, P[n15 - 1].getHeight());
                                graphics.drawImage(P[n15 - 1], n4 - n21 * (P[n15 - 1].getWidth() / 4), n3, 20);
                            }
                            graphics.setClip(0, 0, GameMIDlet.E, GameMIDlet.F);
                            if (f != 1 || y >= 0) break block59;
                            if (i >= 0) {
                                n4 = n6 + 8 + i * 34;
                                n19 = n7 + 29;
                                n18 = j * 34;
                            } else {
                                n4 = n6 + -37 + 5;
                                n19 = n7 + 140;
                                n18 = 21;
                            }
                            n3 = n19 + n18;
                            if (!l) break block60;
                            n2 = ab - 2250;
                            if (n2 > 0 && i >= 0) {
                                n4 += 9 * n2 / 750;
                                n3 += -9 * n2 / 750;
                            }
                            if (i < 0) break block61;
                            if (as) {
                                n17 = 5;
                                n16 = 6;
                            } else {
                                n2 = ab - 1500;
                                n17 = 5;
                                n16 = 4;
                            }
                            n15 = n17 - n16 * n2 / 750;
                            if (n2 < 0 || n2 >= 750) break block62;
                            graphics.setClip(n4 + -10, n3 + -31, Q.getWidth() / 6, Q.getHeight());
                            graphics2 = graphics;
                            image = Q;
                            n10 = n4 + -10 - n15 * (Q.getWidth() / 6);
                            n9 = n3;
                            n8 = -31;
                            break block63;
                        }
                        if (n2 < 0 || n2 >= 750) break block62;
                        n15 = 5 - 6 * n2 / 750;
                        graphics.setClip(n4 + -8, n3 + -24, R.getWidth() / 6, R.getHeight());
                        graphics2 = graphics;
                        image = R;
                        n10 = n4 + -8 - n15 * (R.getWidth() / 6);
                        n9 = n3;
                        n8 = -24;
                        break block63;
                    }
                    n4 += 9;
                    n3 -= 9;
                    if (aF >= 0) {
                        n4 += 20 * aF / 700;
                        n13 = n3;
                        n12 = -20 * aF;
                        n11 = 700;
                    } else {
                        n14 = aG - 1000;
                        if (n14 > 0) {
                            n14 = -n14;
                        }
                        n4 += -3 * (n14 += 1000) / 1001;
                        n13 = n3;
                        n12 = 3 * n14;
                        n11 = 1001;
                    }
                    n3 = n13 + n12 / n11;
                    if (k > 0) {
                        n4 += Z * k / 150;
                        n3 += aa * k / 150;
                    }
                    if (aF >= 0) break block62;
                    graphics.setClip(n4 + -2, n3 + -27, P[4].getWidth() / 5, P[4].getHeight());
                    graphics2 = graphics;
                    image = P[4];
                    n10 = n4 + -2 - (P[4].getWidth() / 5 << 2);
                    n9 = n3;
                    n8 = -27;
                }
                graphics2.drawImage(image, n10, n9 + n8, 20);
            }
            if (!l || i >= 0) {
                n3 -= P[W - 1].getHeight();
                graphics.setClip(n4, n3 += 0, P[W - 1].getWidth() / 4, P[W - 1].getHeight());
                graphics.drawImage(P[W - 1], n4 - Y * (P[W - 1].getWidth() / 4), n3, 20);
            }
            graphics.setClip(0, 0, GameMIDlet.E, GameMIDlet.F);
        }
        n6 -= 39;
        n7 += 0;
        if (f == 0) {
            if (y >= 0) {
                n2 = -(n6 + 56);
                n6 += n2 * n5 / 750;
            }
            graphics.setColor(-8556946);
            graphics.fillRect(n6, n7, 28, 100);
            graphics.setColor(-1);
            graphics.fillRect(n6 + 1, n7 + 1, 26, 98);
            for (n2 = 0; n2 < 4; ++n2) {
                n4 = n6 + 3;
                n3 = n7 + 3 + n2 * 24;
                graphics.setColor(-5460820);
                if (n2 == e && ar < 250) {
                    graphics.setColor(-89856);
                }
                graphics.fillRect(n4, n3, 22, 22);
                if (n2 <= m) {
                    graphics.setClip(n4 + -5, n3 + 12, 10, M.getHeight());
                    graphics.drawImage(M, n4 + -5 - 28 - 14 - 28, n3 + 12, 20);
                }
                if (n2 <= ak) {
                    n4 += 3;
                    n3 += 19;
                    if (n2 == e) {
                        if (x < 250) {
                            n4 += 2;
                            n3 -= 2;
                        }
                        graphics.setClip(n4 + -2, n3 + -27, P[4].getWidth() / 5, P[4].getHeight());
                        graphics.drawImage(P[4], n4 + -2 - n2 * (P[4].getWidth() / 5), n3 + -27, 20);
                    }
                    n3 -= P[n2].getHeight();
                    graphics.setClip(n4, n3 += 0, P[n2].getWidth() / 4, P[n2].getHeight());
                    graphics.drawImage(P[n2], n4 - 3 * (P[n2].getWidth() / 4), n3, 20);
                }
                graphics.setClip(0, 0, GameMIDlet.E, GameMIDlet.F);
            }
        }
        if (o) {
            House.c(graphics);
        }
        q = false;
    }

    private static void a(Graphics graphics, Image image, String string, int n2, int n3, int n4, int n5, int n6, int n7) {
        char[] cArray = string.toCharArray();
        int n8 = n4;
        int n9 = image.getHeight();
        int n10 = cArray.length;
        if (n6 > n10) {
            n10 = n6;
        }
        int n11 = cArray.length - 1 - n7;
        for (int i2 = n7; i2 < n10; ++i2) {
            int n12 = 0;
            if (n11 >= 0) {
                n12 = cArray[n11] - 48;
            }
            graphics.setClip(n2 - i2 * n5 - n8, n3, n8, n9);
            graphics.drawImage(image, n2 - i2 * n5 - n8 - n12 * n8, n3, 20);
            --n11;
        }
        graphics.setClip(0, 0, GameMIDlet.E, GameMIDlet.F);
    }

    public static void g() {
        int n2;
        int n3;
        for (n3 = 0; n3 < V.length; ++n3) {
            if (g + u < V[n3]) continue;
            h = n3;
        }
        n3 = ak;
        for (n2 = 0; n2 < ai.length; ++n2) {
            if (h >= ai[n2] || at) {
                ak = n2;
            }
            if (h < aj[n2] && !at) continue;
            m = n2;
        }
        if (n3 != ak) {
            e = ak;
        }
        for (n2 = 0; n2 < al.length; ++n2) {
            if (h < al[n2]) continue;
            n = n2;
        }
    }

    public static void h() {
        int n2;
        int n3;
        int n4;
        int n5;
        int n6;
        int n7;
        int[] nArray = new int[4];
        boolean[] blArray = new boolean[3];
        az = 0;
        ay = true;
        for (n7 = 0; n7 < 5; ++n7) {
            for (n6 = 0; n6 < 5; ++n6) {
                block22: {
                    int n8;
                    block20: {
                        block21: {
                            block19: {
                                for (n5 = 0; n5 < nArray.length; ++n5) {
                                    nArray[n5] = 0;
                                }
                                for (n5 = 0; n5 < blArray.length; ++n5) {
                                    blArray[n5] = false;
                                }
                                if (n6 - 1 >= 0) {
                                    nArray[0] = a[(n7 * 5 + (n6 - 1)) * 3 + 0];
                                }
                                if (n6 + 1 < 5) {
                                    nArray[1] = a[(n7 * 5 + (n6 + 1)) * 3 + 0];
                                }
                                if (n7 - 1 >= 0) {
                                    nArray[2] = a[((n7 - 1) * 5 + n6) * 3 + 0];
                                }
                                if (n7 + 1 < 5) {
                                    nArray[3] = a[((n7 + 1) * 5 + n6) * 3 + 0];
                                }
                                for (n5 = 0; n5 < nArray.length; ++n5) {
                                    if (nArray[n5] <= 0 || nArray[n5] >= 4) continue;
                                    blArray[nArray[n5] - 1] = true;
                                }
                                n5 = 0;
                                if (!blArray[0] || !blArray[1] || !blArray[2]) break block19;
                                n8 = 3;
                                break block20;
                            }
                            if (!blArray[0] || !blArray[1]) break block21;
                            n8 = 2;
                            break block20;
                        }
                        if (!blArray[0]) break block22;
                        n8 = 1;
                    }
                    n5 = n8;
                }
                k.b[n7 * 5 + n6] = n5;
                if (n5 > az) {
                    az = n5;
                }
                if (a[(n7 * 5 + n6) * 3 + 0] != 0) continue;
                ay = false;
            }
        }
        for (n7 = 0; n7 < 4; ++n7) {
            n6 = -1;
            n5 = -1;
            for (n4 = 0; n4 < 5; ++n4) {
                n3 = a[(n4 * 5 + n7) * 3 + 0];
                n2 = a[(n4 * 5 + n7 + 1) * 3 + 0];
                if (n3 <= 0 || n2 <= 0) continue;
                if (n6 < 0) {
                    n6 = n4;
                }
                n5 = n4 + 1;
            }
            k.aB[n7 * 2 + 0] = n6;
            k.aB[n7 * 2 + 1] = n5;
        }
        for (n7 = 0; n7 < 4; ++n7) {
            n6 = -1;
            n5 = -1;
            for (n4 = 0; n4 < 5; ++n4) {
                n3 = a[(n7 * 5 + n4) * 3 + 0];
                n2 = a[((n7 + 1) * 5 + n4) * 3 + 0];
                if (n3 <= 0 || n2 <= 0) continue;
                if (n6 < 0) {
                    n6 = n4;
                }
                n5 = n4 + 1;
            }
            k.aB[8 + n7 * 2 + 0] = n6;
            k.aB[8 + n7 * 2 + 1] = n5;
        }
    }

    public static boolean i() {
        return at;
    }

    private static void o() {
        Y = House.i(3);
        X = (W - 1) * 100 + House.i(W * 100);
    }

    public static boolean j() {
        boolean bl = v;
        v = false;
        return bl;
    }

    public static int k() {
        return g;
    }

    public static void l() {
        L = null;
        M = null;
        N = null;
        O = null;
        P = null;
        Q = null;
        R = null;
        S = null;
        T = null;
        U = null;
        c = null;
        am = null;
        an = null;
        System.gc();
    }

    public static void m() {
        try {
            int n2;
            DataInputStream dataInputStream = f.a("citymode");
            House.e = dataInputStream.readInt();
            House.f = dataInputStream.readInt();
            f = dataInputStream.readInt();
            d = dataInputStream.readBoolean();
            h = dataInputStream.readInt();
            n = dataInputStream.readInt();
            p = dataInputStream.readInt();
            g = dataInputStream.readInt();
            aw = dataInputStream.readInt();
            u = dataInputStream.readInt();
            X = dataInputStream.readInt();
            i = dataInputStream.readInt();
            j = dataInputStream.readInt();
            W = dataInputStream.readInt();
            Y = dataInputStream.readInt();
            l = dataInputStream.readBoolean();
            ab = dataInputStream.readInt();
            ap = dataInputStream.readInt();
            s = dataInputStream.readInt();
            y = dataInputStream.readInt();
            t = dataInputStream.readInt();
            e = dataInputStream.readInt();
            ar = dataInputStream.readInt();
            ax = dataInputStream.readInt();
            x = dataInputStream.readInt();
            aF = dataInputStream.readInt();
            aG = dataInputStream.readInt();
            k = dataInputStream.readInt();
            Z = dataInputStream.readInt();
            aa = dataInputStream.readInt();
            ak = dataInputStream.readInt();
            az = dataInputStream.readInt();
            m = dataInputStream.readInt();
            aA = dataInputStream.readInt();
            as = dataInputStream.readBoolean();
            o = dataInputStream.readBoolean();
            for (n2 = 0; n2 < 16; ++n2) {
                k.aB[n2] = dataInputStream.readInt();
            }
            for (n2 = 0; n2 < 25; ++n2) {
                k.b[n2] = dataInputStream.readInt();
            }
            for (n2 = 0; n2 < 25; ++n2) {
                k.a[n2 * 3 + 0] = dataInputStream.readByte();
                k.a[n2 * 3 + 1] = dataInputStream.readInt();
                k.a[n2 * 3 + 2] = dataInputStream.readByte();
            }
            for (n2 = 0; n2 < r.length; ++n2) {
                k.r[n2] = dataInputStream.readBoolean();
            }
            z = dataInputStream.readInt();
            k.r[k.z] = dataInputStream.readBoolean();
            f.c();
            if (o) {
                o = false;
            }
            k.a(z);
            return;
        }
        catch (Exception exception) {
            System.out.println("Exception in CityMode::loadState(), e:" + exception.getMessage());
            return;
        }
    }

    /*
     * Unable to fully structure code
     */
    private static void a(int var0) {
        switch (var0) {
            case 0: {
                House.a(g.d(36), null, null);
                v0 = k.r;
                v1 = 0;
                ** GOTO lbl17
            }
            case 3: {
                House.a(g.d(39), null, null);
                v0 = k.r;
                v1 = 3;
                ** GOTO lbl17
            }
            case 38: {
                if (House.d != 2) break;
                House.a(g.d(46), null, null);
                v0 = k.r;
                v1 = 38;
lbl17:
                // 3 sources

                v0[v1] = true;
                k.o = true;
            }
        }
    }

    public static void n() {
        if (at) {
            return;
        }
        try {
            int n2;
            DataOutputStream dataOutputStream = f.b("citymode");
            dataOutputStream.writeInt(House.e);
            dataOutputStream.writeInt(House.f);
            dataOutputStream.writeInt(f);
            dataOutputStream.writeBoolean(d);
            dataOutputStream.writeInt(h);
            dataOutputStream.writeInt(n);
            dataOutputStream.writeInt(p);
            dataOutputStream.writeInt(g);
            dataOutputStream.writeInt(aw);
            dataOutputStream.writeInt(u);
            dataOutputStream.writeInt(X);
            dataOutputStream.writeInt(i);
            dataOutputStream.writeInt(j);
            dataOutputStream.writeInt(W);
            dataOutputStream.writeInt(Y);
            dataOutputStream.writeBoolean(l);
            dataOutputStream.writeInt(ab);
            dataOutputStream.writeInt(ap);
            dataOutputStream.writeInt(s);
            dataOutputStream.writeInt(y);
            dataOutputStream.writeInt(t);
            dataOutputStream.writeInt(e);
            dataOutputStream.writeInt(ar);
            dataOutputStream.writeInt(ax);
            dataOutputStream.writeInt(x);
            dataOutputStream.writeInt(aF);
            dataOutputStream.writeInt(aG);
            dataOutputStream.writeInt(k);
            dataOutputStream.writeInt(Z);
            dataOutputStream.writeInt(aa);
            dataOutputStream.writeInt(ak);
            dataOutputStream.writeInt(az);
            dataOutputStream.writeInt(m);
            dataOutputStream.writeInt(aA);
            dataOutputStream.writeBoolean(as);
            dataOutputStream.writeBoolean(o);
            if (aB != null) {
                for (n2 = 0; n2 < 16; ++n2) {
                    dataOutputStream.writeInt(aB[n2]);
                }
            }
            if (b != null) {
                for (n2 = 0; n2 < 25; ++n2) {
                    dataOutputStream.writeInt(b[n2]);
                }
            }
            if (a != null) {
                for (n2 = 0; n2 < 25; ++n2) {
                    dataOutputStream.writeByte(a[n2 * 3 + 0]);
                    dataOutputStream.writeInt(a[n2 * 3 + 1]);
                    dataOutputStream.writeByte(a[n2 * 3 + 2]);
                }
            }
            if (r != null) {
                for (n2 = 0; n2 < r.length; ++n2) {
                    int n3;
                    dataOutputStream.writeBoolean(r[n2]);
                    if (n2 == 0 && r[n2]) {
                        n3 = 0;
                    } else {
                        if (n2 == 0 || r[n2] || !r[n2 - 1]) continue;
                        n3 = n2 - 1;
                    }
                    z = n3;
                }
            }
            if (o) {
                k.r[k.z] = false;
            }
            dataOutputStream.writeInt(z);
            dataOutputStream.writeBoolean(r[z]);
            f.c();
            return;
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.printStackTrace();
            System.out.println("Exception in CityMode::saveState(), e:" + exception2.getMessage());
            return;
        }
    }

    static {
        int[] nArray = new int[]{2, 8, 4, 6, 5};
        A = new int[]{175, 229, 255, -87, -89, 0};
        B = new int[]{-8556946, -1318431, -3351282, -5399421, -11456464, -14475756, -14475756, -14475756, -14475756, -14475756, -14475756, -14475756, -14475756, -14475756, -11456464, -1318431, -8556946, -15463412};
        C = new int[]{-12357161, -2024952, -15618292, -2449664, -16044658, -8122095, -16491520, -11520000};
        D = new int[]{-12355561, -11506121, -10983088, -10329750};
        E = new int[]{-8864728, -8409274, -8084131, -7693196};
        F = new int[]{-16755552, -6290944, -16738304, -7120384, -12793601, -38586, -13107401, -983296};
        a = null;
        d = true;
        V = new int[]{0, 75, 150, 250, 400, 600, 800, 1000, 1400, 1800, 2200, 3000, 4000, 5000, 6500, 8000, 9500, 11500, 14000, 17000, 19000};
        ai = new int[]{0, 3, 6, 10};
        aj = new int[]{8, 12, 14, 16};
        al = new int[]{0, 1, 4, 7, 9, 11, 13, 15, 18, 20};
        p = -1;
        at = false;
        au = "626428826".toCharArray();
        aH = true;
        z = -1;
    }
}


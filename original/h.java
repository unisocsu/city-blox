/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Command
 *  javax.microedition.lcdui.Display
 *  javax.microedition.lcdui.Font
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 *  javax.microedition.midlet.MIDlet
 */
import java.io.DataInputStream;
import java.io.DataOutputStream;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.midlet.MIDlet;

public final class h
implements a {
    private String[][] a = null;
    private int[][][] b = null;
    private String c;
    private int[] d;
    private int e;
    private int f;
    private GameMIDlet g;
    private j h;
    private int i = 0;
    private int j = 0;
    private int k = 0;
    private boolean l;
    private Command[] m;
    private static m n;
    private static int[][] o;
    private static Command p;
    private static Command q;
    private static final int r;
    private static final int s;
    private static final int t;
    private static final int u;
    private static final int v;
    private static final int w;
    private static final Font x;
    private static final Font y;
    private static Image z;
    private static Image A;
    private static Image B;
    private static Image C;
    private static Image D;
    private static boolean E;
    private static boolean F;
    private static boolean G;
    private static boolean H;

    public h() {
        z = g.c(6);
        A = g.c(7);
        B = g.c(8);
        C = h.c(GameMIDlet.E, w);
        D = h.c(GameMIDlet.E, 2 * w);
    }

    public final void a(GameMIDlet gameMIDlet, j j2, m m2) {
        n = m2;
        this.g = gameMIDlet;
        this.h = j2;
        Display.getDisplay((MIDlet)gameMIDlet);
        o = this.g.p();
        this.a = new String[o.length][4];
        int n2 = o[0].length - 1;
        if (n2 == 0) {
            n2 = 1;
        }
        this.d = new int[n2];
        this.b = new int[o.length][4][n2];
        try {
            DataInputStream dataInputStream = f.a("HoF");
            if (dataInputStream == null) {
                f.c();
                this.c = "-";
                for (int i2 = 0; i2 < this.b.length; ++i2) {
                    for (int i3 = 0; i3 < this.b[i2].length; ++i3) {
                        this.a[i2][i3] = "-";
                        for (int i4 = 0; i4 < this.b[i2][i3].length; ++i4) {
                            this.b[i2][i3][i4] = 0;
                        }
                    }
                }
                this.a();
                return;
            }
            dataInputStream.close();
            f.c();
            this.d();
        }
        catch (Exception exception) {}
    }

    private void a() {
        try {
            DataOutputStream dataOutputStream = f.b("HoF");
            dataOutputStream.writeUTF(this.c);
            for (int i2 = 0; i2 < o.length; ++i2) {
                for (int i3 = 0; i3 < 3; ++i3) {
                    dataOutputStream.writeUTF(this.a[i2][i3]);
                    for (int i4 = 0; i4 < this.b[i2][i3].length; ++i4) {
                        dataOutputStream.writeInt(this.b[i2][i3][i4]);
                    }
                }
            }
            dataOutputStream.close();
            f.c();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public final int a(int n2, int[] nArray, String string) {
        int n3;
        block5: {
            block6: {
                h h2;
                block3: {
                    String string2;
                    int[] nArray2;
                    h h3;
                    block4: {
                        this.f = 4;
                        for (int i2 = 0; i2 < nArray.length; ++i2) {
                            this.d[i2] = nArray[i2];
                        }
                        this.e = n2;
                        if (this.d[0] <= this.b[n2][2][0]) break block3;
                        if (string != null) break block4;
                        h2 = this;
                        n3 = 2;
                        break block5;
                    }
                    if (string != "-") {
                        h3 = this;
                        nArray2 = this.d;
                        string2 = string;
                    } else {
                        h3 = this;
                        nArray2 = this.d;
                        string2 = "-";
                    }
                    h3.a(nArray2, string2);
                    h2 = this;
                    break block6;
                }
                h2 = this;
            }
            n3 = -1;
        }
        h2.i = n3;
        return this.f;
    }

    private void b() {
        block7: {
            int n2;
            int n3;
            j j2;
            block6: {
                block5: {
                    if (this.m != null) {
                        for (int i2 = 0; i2 < this.m.length; ++i2) {
                            n.a(this.m[i2]);
                        }
                        this.m = null;
                    }
                    if (this.i != 2) break block5;
                    i.a(null, g.d(146), 0, 0, 0, -1, -1, null);
                    f.a(0, this.c);
                    p = new Command(g.d(5), 4, 1);
                    this.m = new Command[]{p};
                    j2 = this.h;
                    n3 = 3;
                    n2 = 0;
                    break block6;
                }
                if (this.i != 1) break block7;
                this.k = -2;
                i.a(null, g.d(151), 0, 0, 0, -1, -1, "");
                i.a("");
                new Command(g.d(143), 4, 1);
                q = new Command(g.d(7), 2, 1);
                this.m = new Command[]{q};
                j2 = this.h;
                n3 = 1;
                n2 = 1;
            }
            j2.a(n3, n2, this.m);
        }
        this.j = this.i;
    }

    private void c() {
        switch (this.j) {
            case 2: {
                this.i = -1;
                this.c = f.c(0);
                this.a(this.d, this.c);
                ((House)this.g).b(1);
            }
        }
    }

    private void d() {
        try {
            DataInputStream dataInputStream = f.a("HoF");
            this.c = dataInputStream.readUTF();
            for (int i2 = 0; i2 < o.length; ++i2) {
                for (int i3 = 0; i3 < 3; ++i3) {
                    this.a[i2][i3] = dataInputStream.readUTF();
                    for (int i4 = 0; i4 < this.b[i2][i3].length; ++i4) {
                        this.b[i2][i3][i4] = dataInputStream.readInt();
                    }
                }
            }
            dataInputStream.close();
            f.c();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    private void a(int[] nArray, String string) {
        int n2;
        int[] nArray2 = new int[nArray.length];
        for (n2 = 0; n2 < nArray.length; ++n2) {
            nArray2[n2] = nArray[n2];
        }
        n2 = 0;
        for (int i2 = 2; i2 >= 0; --i2) {
            if (nArray[0] > this.b[this.e][i2][0] && n2 == 0) {
                this.b[this.e][i2 + 1] = this.b[this.e][i2];
                this.a[this.e][i2 + 1] = this.a[this.e][i2];
                --this.f;
                if (i2 == 0) {
                    this.b[this.e][i2] = nArray2;
                    this.a[this.e][i2] = string;
                    n2 = 1;
                }
            }
            if (nArray[0] > this.b[this.e][i2][0] || n2 != 0) continue;
            this.b[this.e][i2 + 1] = nArray2;
            this.a[this.e][i2 + 1] = string;
            n2 = 1;
        }
        this.a();
    }

    public final void o() {
        block4: {
            int n2;
            j j2;
            block3: {
                block2: {
                    if (this.j != -2) break block2;
                    j2 = this.h;
                    n2 = 2;
                    break block3;
                }
                if (this.j != -1) break block4;
                j2 = this.h;
                n2 = 1;
            }
            j2.a(n2);
        }
    }

    public final void n() {
        if (f.a(13) == 1) {
            this.i = 1;
            f.a(13, 0);
        }
    }

    public final void a(int n2, int n3) {
        if (this.i != 0) {
            this.b();
            this.i = 0;
        }
        if (this.l) {
            this.c();
            this.l = false;
            return;
        }
        this.h.a(n2, n3);
    }

    public final void a(Graphics graphics, boolean bl) {
        if (this.j == 1) {
            i.a(graphics);
            if (F || G || H) {
                this.a(graphics);
            }
            if (E && !H) {
                h.a(graphics, 42, true);
            }
        }
    }

    private static final Image c(int n2, int n3) {
        int[] nArray = new int[n2 * n3];
        for (int i2 = 0; i2 < n3; ++i2) {
            for (int i3 = 0; i3 < n2; ++i3) {
                int n4 = 2 * i3 - n2;
                n4 *= n4;
                n4 /= n2;
                n4 *= n4;
                n4 /= n2;
                n4 *= n4;
                n4 /= n2;
                n4 = n2 - n4;
                int n5 = 2 * i2 - n3;
                n5 *= n5;
                n5 /= n3;
                n5 = n3 - n5;
                int n6 = 160 * n4 * n5 / (n2 * n3);
                int n7 = i2 * n2 + i3;
                nArray[n7] = (n6 & 0xFF) << 24 | 0xFFFFFF;
            }
        }
        return Image.createRGBImage((int[])nArray, (int)n2, (int)n3, (boolean)true);
    }

    private void a(Graphics graphics) {
        int n2;
        int n3;
        int n4;
        String string;
        Graphics graphics2;
        graphics.setClip(0, 0, GameMIDlet.E, GameMIDlet.F);
        graphics.setFont(x);
        new StringBuffer();
        graphics.setColor(0);
        int n5 = 0;
        if (f.a(4) == 1) {
            graphics.setFont(y);
            graphics.drawString(g.d(92) + ":", t - 8, 42, 24);
            graphics.setFont(x);
            n5 = 42 + w;
            graphics.drawString(" " + g.d(154), t - 8, n5, 24);
            graphics.drawImage(C, 0, (n5 += w) - 3, 20);
            graphics.setClip(t - 8 - A.getWidth(), n5 + 2, A.getWidth(), A.getHeight());
            graphics.drawImage(A, t - 8 - A.getWidth(), n5 + 2, 20);
            graphics.setClip(0, 0, GameMIDlet.E, GameMIDlet.F);
            graphics.drawString(this.g.g(this.b[0][0][0]), t - 8 - A.getWidth() - 8 - x.stringWidth("000000"), n5, 20);
            graphics.setFont(y);
            graphics2 = graphics;
            string = g.d(91) + ":";
            n4 = t - 8;
            n3 = n5 += 3 * w / 2;
            n2 = 24;
        } else {
            graphics.setFont(y);
            graphics.drawString(g.d(92) + ":", s + 8, 42, 20);
            graphics.setFont(x);
            n5 = 42 + w;
            graphics.drawString(g.d(154) + " ", s + 8, n5, 20);
            graphics.drawImage(C, 0, (n5 += w) - 3, 20);
            graphics.setClip(s + 8, n5 + 2, A.getWidth(), A.getHeight());
            graphics.drawImage(A, s + 8, n5 + 2, 20);
            graphics.setClip(0, 0, GameMIDlet.E, GameMIDlet.F);
            graphics.drawString(this.g.g(this.b[0][0][0]), s + 8 + A.getWidth() + 8 + x.stringWidth("000000"), n5, 24);
            graphics.setFont(y);
            graphics2 = graphics;
            string = g.d(91) + ":";
            n4 = s + 8;
            n3 = n5 += 3 * w / 2;
            n2 = 20;
        }
        graphics2.drawString(string, n4, n3, n2);
        graphics.setFont(x);
        n5 += w;
        for (int i2 = 0; i2 < 3; ++i2) {
            int n6;
            int n7;
            int n8;
            String string2;
            Graphics graphics3;
            int n9;
            int n10;
            int n11;
            String string3;
            Graphics graphics4;
            String string4;
            int n12;
            int n13;
            int n14;
            String string5;
            Graphics graphics5;
            int n15;
            int n16;
            int n17;
            String string6;
            Graphics graphics6;
            graphics.drawImage(D, 0, n5 - 3, 20);
            if (f.a(4) == 1) {
                graphics6 = graphics;
                string6 = i2 + 1 + ". ";
                n17 = t;
                n16 = n5;
                n15 = 20;
            } else {
                graphics6 = graphics;
                string6 = i2 + 1 + ". ";
                n17 = s;
                n16 = n5;
                n15 = 24;
            }
            graphics6.drawString(string6, n17, n16, n15);
            if (f.a(4) == 1) {
                graphics.setClip(u - z.getWidth(), n5 + 2, z.getWidth(), z.getHeight());
                graphics.drawImage(z, u - z.getWidth(), n5 + 2, 20);
                graphics.setClip(0, 0, GameMIDlet.E, GameMIDlet.F);
                graphics5 = graphics;
                string5 = this.a[1][i2];
                n14 = u - z.getWidth() - 8;
                n13 = n5;
                n12 = 24;
            } else {
                graphics.setClip(v, n5 + 2, z.getWidth(), z.getHeight());
                graphics.drawImage(z, v, n5 + 2, 20);
                graphics.setClip(0, 0, GameMIDlet.E, GameMIDlet.F);
                graphics5 = graphics;
                string5 = this.a[1][i2];
                n14 = v + z.getWidth() + 8;
                n13 = n5;
                n12 = 20;
            }
            graphics5.drawString(string5, n14, n13, n12);
            n5 += w;
            if (f.a(4) == 1) {
                string4 = this.g.g(this.b[1][i2][0]);
                graphics.setClip(u - A.getWidth(), n5 + 2, A.getWidth(), A.getHeight());
                graphics.drawImage(A, u - A.getWidth(), n5 + 2, 20);
                graphics.setClip(0, 0, GameMIDlet.E, GameMIDlet.F);
                graphics4 = graphics;
                string3 = string4;
                n11 = u - A.getWidth() - 8 - x.stringWidth("000000");
                n10 = n5;
                n9 = 20;
            } else {
                string4 = this.g.g(this.b[1][i2][0]);
                graphics.setClip(v, n5 + 2, A.getWidth(), A.getHeight());
                graphics.drawImage(A, v, n5 + 2, 20);
                graphics.setClip(0, 0, GameMIDlet.E, GameMIDlet.F);
                graphics4 = graphics;
                string3 = string4;
                n11 = v + A.getWidth() + 8 + x.stringWidth("000000");
                n10 = n5;
                n9 = 24;
            }
            graphics4.drawString(string3, n11, n10, n9);
            if (f.a(4) == 1) {
                string4 = this.g.g(this.b[1][i2][1]);
                graphics.setClip(u - A.getWidth() - 8 - x.stringWidth("000000") - 64 - B.getWidth(), n5 + 2, B.getWidth(), B.getHeight());
                graphics.drawImage(B, u - A.getWidth() - 8 - x.stringWidth("000000") - 64 - B.getWidth(), n5 + 2, 20);
                graphics.setClip(0, 0, GameMIDlet.E, GameMIDlet.F);
                graphics3 = graphics;
                string2 = string4;
                n8 = u - A.getWidth() - 8 - x.stringWidth("000000") - 64 - B.getWidth() - 8 - x.stringWidth("000");
                n7 = n5;
                n6 = 20;
            } else {
                string4 = this.g.g(this.b[1][i2][1]);
                graphics.setClip(v + A.getWidth() + 8 + x.stringWidth("000000") + 64, n5 + 2, B.getWidth(), B.getHeight());
                graphics.drawImage(B, v + A.getWidth() + 8 + x.stringWidth("000000") + 64, n5 + 2, 20);
                graphics.setClip(0, 0, GameMIDlet.E, GameMIDlet.F);
                graphics3 = graphics;
                string2 = string4;
                n8 = v + A.getWidth() + 8 + x.stringWidth("000000") + 64 + B.getWidth() + 8 + x.stringWidth("000");
                n7 = n5;
                n6 = 24;
            }
            graphics3.drawString(string2, n8, n7, n6);
            n5 += w;
        }
        if ((n5 += w) + 3 * w <= GameMIDlet.F - 8) {
            H = true;
            h.a(graphics, n5, false);
            return;
        }
        i.b(graphics, (GameMIDlet.E - 18) / 2, GameMIDlet.F - 36, false);
    }

    private static void a(Graphics graphics, int n2, boolean bl) {
        int n3;
        int n4;
        int n5;
        String string;
        Graphics graphics2;
        if (bl) {
            i.a(graphics, GameMIDlet.E - 18 >> 1, n2, true);
            n2 += 18;
            n2 += 8;
        }
        graphics.setFont(x);
        if (f.a(4) == 1) {
            graphics.setClip(u - z.getWidth(), n2 + 2, z.getWidth(), z.getHeight());
            graphics.drawImage(z, u - z.getWidth(), n2 + 2, 20);
            graphics.setClip(0, 0, GameMIDlet.E, GameMIDlet.F);
            graphics.drawString("- " + g.d(155), u - z.getWidth() - 8, n2, 24);
            graphics.setClip(0, 0, GameMIDlet.E, GameMIDlet.F);
            graphics.setClip(u - A.getWidth(), (n2 += w) + 2, A.getWidth(), A.getHeight());
            graphics.drawImage(A, u - A.getWidth(), n2 + 2, 20);
            graphics.setClip(0, 0, GameMIDlet.E, GameMIDlet.F);
            graphics.drawString("- " + g.d(156), u - A.getWidth() - 8, n2, 24);
            graphics.setClip(0, 0, GameMIDlet.E, GameMIDlet.F);
            graphics.setClip(u - B.getWidth(), (n2 += w) + 2, B.getWidth(), B.getHeight());
            graphics.drawImage(B, u - B.getWidth(), n2 + 2, 20);
            graphics.setClip(0, 0, GameMIDlet.E, GameMIDlet.F);
            graphics2 = graphics;
            string = "- " + g.d(157);
            n5 = u - B.getWidth() - 8;
            n4 = n2;
            n3 = 24;
        } else {
            graphics.setClip(v, n2 + 2, z.getWidth(), z.getHeight());
            graphics.drawImage(z, v, n2 + 2, 20);
            graphics.setClip(0, 0, GameMIDlet.E, GameMIDlet.F);
            graphics.drawString("- " + g.d(155), v + z.getWidth() + 8, n2, 20);
            graphics.setClip(0, 0, GameMIDlet.E, GameMIDlet.F);
            graphics.setClip(v, (n2 += w) + 2, A.getWidth(), A.getHeight());
            graphics.drawImage(A, v, n2 + 2, 20);
            graphics.setClip(0, 0, GameMIDlet.E, GameMIDlet.F);
            graphics.drawString("- " + g.d(156), v + A.getWidth() + 8, n2, 20);
            graphics.setClip(0, 0, GameMIDlet.E, GameMIDlet.F);
            graphics.setClip(v, (n2 += w) + 2, B.getWidth(), B.getHeight());
            graphics.drawImage(B, v, n2 + 2, 20);
            graphics.setClip(0, 0, GameMIDlet.E, GameMIDlet.F);
            graphics2 = graphics;
            string = "- " + g.d(157);
            n5 = v + B.getWidth() + 8;
            n4 = n2;
            n3 = 20;
        }
        graphics2.drawString(string, n5, n4, n3);
    }

    public final void b(int n2, int n3) {
        if (n2 == 56 || n3 == 6) {
            E = true;
            F = false;
            G = false;
            return;
        }
        if (n2 == 50 || n3 == 1) {
            E = false;
            F = true;
            return;
        }
        if (n2 == 53 || n3 == 8) {
            return;
        }
        this.h.b(n2, n3);
    }

    public final void a(Command command) {
        switch (command.getCommandType()) {
            case 4: {
                this.l = true;
                return;
            }
            case 2: 
            case 3: {
                if (this.j == 2) {
                    this.h.a(command);
                    return;
                }
                this.i = this.k;
            }
        }
    }

    static {
        r = Font.getFont((int)32, (int)0, (int)8).stringWidth("3. ");
        Font.getFont((int)32, (int)0, (int)8).stringWidth("999999");
        s = 8 + r;
        t = GameMIDlet.E - 8 - r;
        u = t - 8;
        v = s + 8;
        w = Font.getFont((int)32, (int)0, (int)8).getHeight();
        x = Font.getFont((int)32, (int)0, (int)8);
        y = Font.getFont((int)32, (int)1, (int)8);
        E = false;
        F = false;
        G = true;
        H = false;
    }
}


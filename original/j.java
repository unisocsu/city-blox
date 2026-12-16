/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Command
 *  javax.microedition.lcdui.CommandListener
 *  javax.microedition.lcdui.Display
 *  javax.microedition.lcdui.Displayable
 *  javax.microedition.lcdui.Form
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 *  javax.microedition.lcdui.Item
 *  javax.microedition.lcdui.TextField
 *  javax.microedition.midlet.MIDlet
 */
import java.io.DataInputStream;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.lcdui.Item;
import javax.microedition.lcdui.TextField;
import javax.microedition.midlet.MIDlet;

public final class j
implements e {
    private static int[] b;
    private static int[][] c;
    private static String[] d;
    private static int[] e;
    private static int f;
    private static int g;
    private static int h;
    private static int i;
    private static DataInputStream j;
    private static boolean k;
    private static boolean l;
    private static boolean m;
    private static int n;
    private static int o;
    private static m p;
    private static Command[] q;
    private static boolean r;
    private static int s;
    private StringBuffer t;
    private int u;
    private Form v;
    private TextField w;
    private static TextField x;
    private boolean y = false;
    private boolean z = false;
    private boolean A = false;
    Command a = new Command(g.d(150), 2, 0);
    private int B;

    public j(m m2) {
        try {
            p = m2;
            j = new DataInputStream(this.getClass().getResourceAsStream("m"));
            b = new int[9];
            int n2 = j.d(2);
            j.d(-n2 * 2);
            for (int i2 = 0; i2 < 9; ++i2) {
                j.b[i2] = j.d(4);
            }
            j.close();
            j = null;
            f.b = new int[n2];
            this.b(6);
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public static int[] a() {
        return b;
    }

    public final void a(int n2, int n3, Command[] commandArray) {
        i = n2;
        f = n3;
        f.a = 0;
        if (i == 3) {
            TextField textField;
            j j2;
            f.a(f.e, 0);
            int n4 = 0;
            switch (n3) {
                case 1: {
                    n4 = 3;
                }
            }
            this.v = new Form(g.d(146));
            if (f.c(0).equals("-")) {
                j2 = this;
                textField = new TextField("", "", 10, n4);
            } else {
                j2 = this;
                textField = new TextField("", f.c(0), 10, n4);
            }
            j2.w = textField;
            this.v.append((Item)this.w);
            for (int i2 = 0; i2 < commandArray.length; ++i2) {
                this.v.addCommand(commandArray[i2]);
            }
            this.v.addCommand(this.a);
            l l2 = new l(this);
            this.v.setCommandListener((CommandListener)l2);
            x = this.w;
            p.a(false);
            Display.getDisplay((MIDlet)GameMIDlet.r()).setCurrent((Displayable)this.v);
        }
        q = commandArray;
        if (commandArray != null) {
            this.e();
        }
    }

    private void b(int n2) {
        int n3;
        if (n2 == 19) {
            this.c(2);
            return;
        }
        j = new DataInputStream(this.getClass().getResourceAsStream("m"));
        int n4 = 2 * n2 - 1;
        j.d(-n4);
        int n5 = j.d(3);
        j.d(-n5);
        i = j.d(2);
        if (i == 7) {
            j.d(2);
            n3 = j.d(2);
            int n6 = f.a(n3);
            j.d(-n6);
            int n7 = j.d(2);
            this.b(n7);
        } else {
            g = j.d(2);
            h = j.d(2);
            switch (i) {
                case 5: {
                    s = 2;
                    break;
                }
                case 6: {
                    s = 3;
                    break;
                }
                case 4: {
                    s = 1;
                    break;
                }
                default: {
                    s = 0;
                    k = true;
                }
            }
            if (f.b() != s) {
                r = true;
            }
            f.d(n2);
        }
        if (q != null) {
            for (n3 = 0; n3 < q.length; ++n3) {
                if (q[n3] == null) continue;
                p.a(q[n3]);
            }
        }
        q = null;
    }

    private void d() {
        int n2;
        int n3 = j.d(2);
        int n4 = j.d(3);
        c = new int[1][8];
        if (i == 2) {
            i.a(20, 0, GameMIDlet.E - 40, GameMIDlet.F - 0, 255, n3, new int[]{-1, -1, -1});
            i.a(g.d(n4));
            return;
        }
        int n5 = j.d(4);
        Image image = g.c(n5);
        String string = g.d(n4);
        j.d(1);
        int n6 = j.d(2);
        q = new Command[n6];
        for (n2 = 0; n2 < n6; ++n2) {
            j.q[n2] = new Command(g.d(j.d(3)), j.d(2), 1);
        }
        if (i == 0) {
            f = 0;
            if (f.a() != 18) {
                n2 = j.d(2);
                i.a(n2, image, string, n3, 0, 0, -1, -1, null);
                c = new int[n2][8];
                d = new String[j.d(2)];
                e = new int[j.d(2)];
                int n7 = 0;
                int n8 = 0;
                for (int i2 = 0; i2 < n2; ++i2) {
                    int n9 = j.d(2);
                    int n10 = j.d(2);
                    if (n10 != 0) {
                        n10 = f.b(n9);
                    }
                    j.c[j.f][7] = n10;
                    if (n10 != 1) {
                        int n11;
                        int n12;
                        int n13;
                        j.c[j.f][0] = n9;
                        String string2 = g.d(j.d(3));
                        Image image2 = g.c(j.d(4));
                        j.c[j.f][1] = j.d(2);
                        j.c[j.f][2] = j.d(2);
                        j.c[j.f][3] = n13 = j.d(2);
                        j.c[j.f][4] = n7;
                        if (n13 > 0) {
                            j.c[j.f][0] = j.d(2);
                            n12 = n7 + f.a(c[f][0]);
                            for (n11 = 0; n11 < n13; ++n11) {
                                j.d[n7] = string2 + " [" + g.d(j.d(3)) + "]";
                                ++n7;
                            }
                            string2 = d[n12];
                        }
                        j.c[j.f][5] = n12 = j.d(2);
                        j.c[j.f][6] = n8;
                        if (n12 > 0) {
                            for (n11 = 0; n11 < n12; ++n11) {
                                j.e[n8] = j.d(2);
                                ++n8;
                            }
                        }
                        i.a(f, image2, string2, n10);
                        ++f;
                        continue;
                    }
                    j.d(-8);
                    int n14 = j.d(2);
                    j.d(-(n14 * 2 + Math.min(1, n14)));
                    int n15 = j.d(2);
                    j.d(-n15);
                }
            }
        } else {
            int n16;
            String string3 = null;
            if (i == 1) {
                string3 = g.d(j.d(3));
            }
            j.c[0][7] = 0;
            j.c[0][1] = g;
            j.c[0][2] = j.d(2);
            j.c[0][5] = n16 = j.d(2);
            e = new int[n16 * 2];
            for (int i3 = 0; i3 < n16; ++i3) {
                j.e[i3] = j.d(2);
            }
            i.a(image, string, n3, 0, 0, -1, -1, null);
            i.a(string3);
        }
        try {
            j.close();
        }
        catch (Exception exception) {}
        j = null;
        f.a = f.b[f.a() - 1];
        if (this.y) {
            if (this.z) {
                f.a = 0;
                this.z = false;
            } else if (this.A) {
                f.a = 1;
                this.A = false;
            }
            this.y = false;
        }
        this.e();
        i.a(0);
    }

    private void e() {
        if (i == 3) {
            return;
        }
        for (int i2 = 0; i2 < q.length; ++i2) {
            p.a(q[i2]);
            if (i == 3 && this.t.length() != 0 && q[i2].getCommandType() == 2) continue;
            p.a(q[i2], null);
        }
    }

    private void c(int n2) {
        for (int i2 = 7; i2 >= 0; --i2) {
            int n3;
            int n4 = 1;
            for (n3 = 0; n3 < i2; ++n3) {
                n4 <<= 1;
            }
            if (n2 < n4) continue;
            n3 = c[f.a][1];
            switch (i2) {
                case 0: {
                    f.b[n3 - 1] = 0;
                    this.b(n3);
                    break;
                }
                case 1: {
                    s = 4;
                    r = true;
                    break;
                }
                case 2: {
                    int n5 = (f.a(c[f.a][0]) + o) % c[f.a][3];
                    if (n5 < 0) {
                        n5 = c[f.a][3] - 1;
                    }
                    f.a(c[f.a][0], n5);
                    i.a(f.a, null, d[c[f.a][4] + n5], 0);
                    i.a(0);
                    break;
                }
                case 5: {
                    int n6 = c[f.a][5];
                    int n7 = c[f.a][6];
                    for (int i3 = 0; i3 < n6; i3 += 2) {
                        f.a(e[n7 + i3], e[n7 + i3 + 1]);
                    }
                    break;
                }
            }
            n2 -= n4;
        }
    }

    /*
     * Unable to fully structure code
     */
    public final void a(int var1_1) {
        if (f.a(12) == 5 && f.b(8) == 0) {
            this.y = true;
            this.z = true;
            this.A = false;
        } else if (f.a(12) == 6 && f.b(8) == 1 && f.b(9) == 0) {
            this.y = true;
            this.z = true;
            this.A = false;
        } else if (f.a(12) == 6 && f.b(8) == 0 && f.b(9) == 0) {
            this.y = true;
            this.A = true;
            this.z = false;
        }
        f.e(0);
        switch (var1_1) {
            case 1: {
                v0 = this;
                v1 = j.g;
                ** GOTO lbl24
            }
            case 2: {
                v0 = this;
                v1 = j.h;
lbl24:
                // 2 sources

                v0.b(v1);
            }
        }
    }

    public final void o() {
        if (r) {
            i.a();
            f.e(s);
            r = false;
        }
    }

    public final void n() {
    }

    public final void a(int n2, int n3) {
        if (k) {
            this.d();
            k = false;
            n = 0;
            o = 0;
            l = false;
        }
        if (n != 0) {
            if (i == 0) {
                if (f.a + n >= 0 && f.a + n < f) {
                    i.a(n);
                    f.b[f.a() - 1] = f.a += n;
                }
            } else if (i == 2 && n == 1 && i.b()) {
                i.a();
                this.b(h);
            } else {
                i.a(n);
            }
            n = 0;
        }
        if (o != 0) {
            if (i == 0 && f.a < c.length && c[f.a][2] == 4 && c[f.a][7] == 0) {
                this.c(4);
            }
            o = 0;
        }
        if (l) {
            l = false;
            if (i == 2) {
                i.a();
                this.b(h);
            } else if (c[f.a][7] == 0) {
                if (c[f.a][2] == 4) {
                    o = 1;
                    this.c(c[f.a][2]);
                    o = 0;
                } else {
                    this.c(c[f.a][2]);
                }
            }
        }
        if (m) {
            this.b(h);
            m = false;
        }
    }

    public final void a(Graphics graphics, boolean bl) {
        i.a(graphics);
    }

    public final void b(int n2, int n3) {
        block14: {
            int n4;
            block11: {
                block12: {
                    block13: {
                        block10: {
                            if (n2 == 50) {
                                n = -1;
                                return;
                            }
                            if (n2 == 56) {
                                n = 1;
                                return;
                            }
                            if (n2 == 53) {
                                l = true;
                                return;
                            }
                            if (n2 != 52) break block10;
                            n4 = -1;
                            break block11;
                        }
                        if (n2 == 54) break block12;
                        if (n2 >= 48 && n2 <= 57 || n2 == 35 || n2 == 42) {
                            return;
                        }
                        if (n3 == 1) {
                            n = -1;
                            return;
                        }
                        if (n3 == 6) {
                            n = 1;
                            return;
                        }
                        if (n3 == 8) {
                            l = true;
                            return;
                        }
                        if (n3 != 2) break block13;
                        n4 = -1;
                        break block11;
                    }
                    if (n3 != 5) break block14;
                }
                n4 = 1;
            }
            o = n4;
        }
    }

    public final void a(Command command) {
        switch (command.getCommandType()) {
            case 4: {
                l = true;
                return;
            }
            case 2: {
                if (i != 0 && i != 1 && i != 3) break;
                m = true;
                return;
            }
            case 3: {
                return;
            }
            case 7: {
                this.c(2);
            }
        }
    }

    private static int d(int n2) {
        int n3 = 0;
        try {
            switch (n2) {
                case 1: {
                    n3 = j.readByte();
                    break;
                }
                case 3: {
                    n3 = j.readShort();
                    break;
                }
                case 2: {
                    n3 = j.readUnsignedByte();
                    break;
                }
                case 4: {
                    n3 = j.readInt();
                    break;
                }
                default: {
                    j.skipBytes(-n2);
                    break;
                }
            }
        }
        catch (Exception exception) {}
        return n3;
    }

    public static String b() {
        return x.getString().trim().replace('\n', ' ');
    }

    static int a(j j2, int n2) {
        j2.B = n2;
        return j2.B;
    }

    static TextField a(j j2) {
        return j2.w;
    }

    static int b(j j2) {
        return j2.B;
    }

    static int b(j j2, int n2) {
        j2.u = n2;
        return j2.u;
    }

    static int c(j j2) {
        return j2.u;
    }

    static Form a(j j2, Form form) {
        j2.v = form;
        return j2.v;
    }

    static TextField a(j j2, TextField textField) {
        j2.w = textField;
        return j2.w;
    }

    static m c() {
        return p;
    }
}


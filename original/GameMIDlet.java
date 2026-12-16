/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Canvas
 *  javax.microedition.lcdui.Command
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.midlet.MIDlet
 */
import java.io.DataInputStream;
import java.io.DataOutputStream;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.Graphics;
import javax.microedition.midlet.MIDlet;

public abstract class GameMIDlet
extends MIDlet
implements Runnable,
e {
    private int a = -1;
    private long b = -1L;
    public int u = -1;
    public int[] v;
    private int c = -1;
    private e d;
    protected m w;
    protected o x;
    protected b y;
    protected j z;
    protected h A;
    private boolean e;
    private boolean f;
    private boolean g;
    private boolean h;
    private boolean i;
    private boolean j;
    public boolean B;
    private boolean k;
    public int C = -1;
    private boolean l = true;
    public Thread D;
    public static int E;
    public static int F;
    private static GameMIDlet m;

    public GameMIDlet() {
        m = this;
        try {
            this.v = new int[8];
            this.v();
            this.w = c.a();
            E = this.w.getWidth();
            F = this.w.getHeight();
            this.x = c.c();
            this.x.a(true);
            f.a(3, 1);
            f.a(0, 1);
            this.y = c.b();
            this.z = new j(this.w);
            DataInputStream dataInputStream = f.a("settings");
            if (dataInputStream != null) {
                f.a(0, dataInputStream.readInt());
                f.a(3, dataInputStream.readInt());
                if (f.a(3) == 0) {
                    this.x.a(false);
                }
                dataInputStream.close();
            }
            f.c();
            g.a();
            i.a(j.a());
            f.b(4, 1);
            this.A = c.d();
            this.A.a(this, this.z, this.w);
            f.b(7, 1);
            f.b(6, 1);
            return;
        }
        catch (Throwable throwable) {
            return;
        }
    }

    public static GameMIDlet r() {
        return m;
    }

    private void g() {
        if (!this.i) {
            g.b();
            this.i = true;
        }
    }

    protected void startApp() {
        try {
            if (!this.f) {
                boolean bl = false;
                this.k = true;
                this.a();
                this.f();
                this.w.a(this);
                this.w.a(true);
                this.D = new Thread(this);
                this.D.start();
                this.f = true;
                return;
            }
            this.s();
        }
        catch (Throwable throwable) {}
    }

    protected void pauseApp() {
        try {
            this.x.a();
            if (this.k && this.C != 2 && this.C != 1) {
                this.l = false;
                this.x.a(false);
            }
            this.h = true;
            this.c();
            return;
        }
        catch (Throwable throwable) {
            return;
        }
    }

    protected final void s() {
        try {
            if (this.C == -1) {
                this.b();
            }
            f.c = true;
            this.b = System.currentTimeMillis();
            this.h = false;
            if (this.C != -1) {
                i.a(0);
            }
            return;
        }
        catch (Throwable throwable) {
            return;
        }
    }

    protected void destroyApp(boolean bl) {
        try {
            this.g = true;
            this.e = true;
            if (this.D != null) {
                this.D.join();
                this.D = null;
            }
            return;
        }
        catch (Throwable throwable) {
            return;
        }
    }

    public void run() {
        try {
            while (!this.e) {
                if (!this.h) {
                    int n2 = this.j();
                    this.d = this.q();
                    if (this.d != null) {
                        this.d.o();
                        e e2 = this.q();
                        if (this.d != e2) {
                            if (e2 != null) {
                                e2.n();
                                this.v();
                            }
                            this.d = e2;
                        } else if (this.d == this.z) {
                            this.m();
                        }
                        if (!this.e && !this.h) {
                            if (this.d != this) {
                                this.h(n2);
                            }
                            this.d.a(n2, this.a);
                            this.t();
                        }
                    } else if (this.k) {
                        boolean bl = this.d(n2, this.a);
                        if (!this.e && !this.h && bl) {
                            this.t();
                        }
                    }
                }
                try {
                    Thread.yield();
                }
                catch (Exception exception) {}
            }
            if (this.e) {
                this.x.a();
                GameMIDlet.w();
                this.e();
                this.d();
                this.g();
                if (!this.g) {
                    this.notifyDestroyed();
                }
            }
            return;
        }
        catch (Throwable throwable) {
            return;
        }
    }

    public final void t() {
        this.B = true;
        Canvas canvas = (Canvas)this.w;
        canvas.repaint();
        canvas.serviceRepaints();
        this.B = false;
    }

    public final void u() {
        this.j = true;
        this.t();
        this.j = false;
    }

    public final void d(Graphics graphics) {
        if (!this.B) {
            return;
        }
        if (this.d != null) {
            if (this.d != this && f.c) {
                this.b(graphics);
            }
            this.d.a(graphics, this.j);
        } else if (this.k) {
            this.c(graphics);
        }
        if (!f.d) {
            f.d = true;
        }
    }

    public final void m(int n2) {
        int n3 = 0;
        try {
            n3 = this.w.getGameAction(n2);
        }
        catch (Exception exception) {}
        if (this.d != null) {
            this.d.b(n2, n3);
            return;
        }
        if (this.k) {
            this.c(n2, n3);
        }
    }

    public final void n(int n2) {
        if (this.d != null) {
            this.w.getGameAction(n2);
        }
    }

    public void f(int n2) {
        if (this.d != null) {
            this.w.getGameAction(n2);
        }
    }

    public final void b(Command command) {
        if (!f.d) {
            return;
        }
        if (this.d != null) {
            this.d.a(command);
        } else if (this.k && this.C == 3) {
            this.a(command);
            this.c(53, 8);
        }
        if (f.d) {
            f.d = false;
        }
    }

    protected abstract void a();

    protected abstract void b();

    protected abstract void c();

    protected abstract void d();

    protected abstract void f();

    protected abstract void e();

    protected abstract void k();

    protected abstract void l();

    protected abstract boolean d(int var1);

    protected abstract void a(Graphics var1);

    protected abstract void b(Graphics var1);

    protected abstract void h(int var1);

    protected abstract void m();

    public abstract int[][] p();

    public abstract String g(int var1);

    public abstract void b(int var1, int var2);

    public abstract void a(Command var1);

    private void h() {
        this.k();
    }

    private void i() {
        this.l();
    }

    private void c(int n2, int n3) {
        switch (this.C) {
            case -1: {
                return;
            }
            case 0: {
                return;
            }
            case 1: {
                return;
            }
            case 2: {
                return;
            }
            case 3: {
                this.b(n2, n3);
            }
        }
    }

    private boolean d(int n2, int n3) {
        boolean bl = true;
        i.a(0);
        switch (this.C) {
            case -1: {
                this.h();
                this.C = 3;
                bl = this.d(n2, n3);
                break;
            }
            case 1: {
                break;
            }
            case 3: {
                boolean bl2;
                int n4;
                int n5;
                if (g.d(152).compareTo("1") == 0) {
                    n5 = 4;
                    n4 = 1;
                } else {
                    n5 = 4;
                    n4 = 0;
                }
                f.a(n5, n4);
                if (!this.l) {
                    this.x.a(false);
                }
                if (bl2 = this.d(n3)) break;
                if (!this.l) {
                    if (f.a(3) == 1) {
                        this.x.a(true);
                    }
                    this.l = true;
                }
                this.i();
                this.C = -1;
                this.k = false;
                bl = false;
                f.e(0);
            }
        }
        return bl;
    }

    private void c(Graphics graphics) {
        switch (this.C) {
            case 0: {
                return;
            }
            case 1: {
                return;
            }
            case 2: {
                return;
            }
            case 3: {
                this.a(graphics);
            }
        }
    }

    protected final void v() {
        this.a = 0;
        this.b = System.currentTimeMillis();
        this.u = 0;
        for (int i2 = 0; i2 < 8; ++i2) {
            this.v[i2] = 40;
        }
        this.c = 320;
    }

    private int j() {
        long l2 = System.currentTimeMillis();
        int n2 = (int)(l2 - this.b);
        this.a += n2;
        this.b = l2;
        if (n2 > 500) {
            n2 = 500;
        }
        this.c -= this.v[this.u];
        this.c += n2;
        this.v[this.u] = n2;
        this.u = this.u + 1 & 7;
        return this.c >> 3;
    }

    private e q() {
        if (this.k) {
            return null;
        }
        switch (f.b()) {
            case 1: {
                return this;
            }
            case 0: {
                return this.z;
            }
            case 2: {
                return this.A;
            }
            case 3: {
                return this.d;
            }
            case 6: {
                return this.d;
            }
            case 4: {
                this.e = true;
                return null;
            }
        }
        return this.d;
    }

    private static void w() throws Exception {
        DataOutputStream dataOutputStream = f.b("settings");
        dataOutputStream.writeInt(f.a(0));
        dataOutputStream.writeInt(f.a(3));
        dataOutputStream.close();
        f.c();
    }
}


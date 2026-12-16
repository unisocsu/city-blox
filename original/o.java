/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.media.Manager
 *  javax.microedition.media.Player
 *  javax.microedition.media.PlayerListener
 *  javax.microedition.media.control.VolumeControl
 */
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Hashtable;
import javax.microedition.media.Manager;
import javax.microedition.media.Player;
import javax.microedition.media.PlayerListener;
import javax.microedition.media.control.VolumeControl;

public final class o
implements PlayerListener {
    private Player a = null;
    private Player b = null;
    private int c = 0;
    private Hashtable d = new Hashtable();
    private Player e;
    private boolean f = true;
    private boolean g = false;
    private boolean h = false;

    public final void a(int n2, boolean bl) {
        if (!this.d.containsKey(new Integer(n2)) && bl) {
            try {
                this.e = Manager.createPlayer((InputStream)new ByteArrayInputStream(g.a(n2)), (String)"audio/midi");
                this.e.realize();
                this.e.prefetch();
                this.d.put(new Integer(n2), this.e);
                return;
            }
            catch (Exception exception) {}
        }
    }

    public final void a(boolean bl) {
        this.f = bl;
        if (!this.f) {
            this.a();
        }
    }

    public final void a(int n2, int n3) {
        if (this.f && n2 != -1) {
            this.c();
            this.g = true;
            this.b(n2, n3);
        }
    }

    private void b() {
        if (this.b != null && !this.h) {
            this.f();
        }
    }

    private void c() {
        if (this.a != null && this.g) {
            this.d();
        }
        this.g = false;
    }

    public final void a() {
        this.c();
        this.b();
    }

    public final void playerUpdate(Player player, String string, Object object) {
        if (string == "endOfMedia" && player == this.b) {
            if (this.c == 0) {
                this.e();
                return;
            }
            if (this.c != -1) {
                --this.c;
            }
            try {
                this.b.start();
                return;
            }
            catch (Exception exception) {}
        }
    }

    private void b(int n2, int n3) {
        if (!this.f || n2 == -1) {
            return;
        }
        try {
            this.a = Manager.createPlayer((InputStream)new ByteArrayInputStream(g.a(n2)), (String)"audio/midi");
            this.a.setLoopCount(n3);
            this.a.addPlayerListener((PlayerListener)this);
            this.a.prefetch();
            VolumeControl volumeControl = (VolumeControl)this.a.getControl("VolumeControl");
            if (volumeControl != null) {
                volumeControl.setLevel(40);
            }
            this.a.start();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    private void d() {
        try {
            this.a.close();
            this.a = null;
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    private void e() {
        try {
            this.a.start();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    private void f() {
        try {
            this.b.stop();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }
}


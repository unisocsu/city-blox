/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.m3g.Background
 *  javax.microedition.m3g.Camera
 *  javax.microedition.m3g.Graphics3D
 *  javax.microedition.m3g.Loader
 *  javax.microedition.m3g.Mesh
 *  javax.microedition.m3g.Object3D
 *  javax.microedition.m3g.Transform
 *  javax.microedition.m3g.World
 */
import java.io.IOException;
import java.util.Hashtable;
import javax.microedition.lcdui.Graphics;
import javax.microedition.m3g.Background;
import javax.microedition.m3g.Camera;
import javax.microedition.m3g.Graphics3D;
import javax.microedition.m3g.Loader;
import javax.microedition.m3g.Mesh;
import javax.microedition.m3g.Object3D;
import javax.microedition.m3g.Transform;
import javax.microedition.m3g.World;

public final class n {
    public static float[] a = new float[4];
    private static Graphics3D b;
    private static Hashtable c;
    private static Background d;
    private static Camera e;
    private static Transform f;
    private static Transform g;
    private static float[] h;
    private static float i;
    private static float j;
    private static float k;
    private static int l;
    private static int m;
    private static int n;

    private n() {
    }

    public static final void a(int n2, int n3, int n4) {
        c = new Hashtable();
        new Hashtable();
        b = Graphics3D.getInstance();
        d = new Background();
        d.setColorClearEnable(false);
        d.setDepthClearEnable(true);
        n.b(n2, n3, n4);
    }

    public static final Graphics3D a() {
        return b;
    }

    public static final void a(Object object) {
        n.b(object);
        b.bindTarget(object, true, 0);
        b.clear(d);
        b.resetLights();
    }

    public static final void b() {
        b.releaseTarget();
    }

    public static final void a(int[] nArray, int n2) {
        World world = null;
        try {
            Object3D[] object3DArray = null;
            object3DArray = Loader.load((String)("/" + (n2 & Integer.MAX_VALUE)));
            for (int i2 = 0; i2 < object3DArray.length; ++i2) {
                if (!(object3DArray[i2] instanceof World)) continue;
                world = (World)object3DArray[i2];
                break;
            }
        }
        catch (IOException iOException) {}
        if (world == null) {
            return;
        }
        for (int i3 = 0; i3 < nArray.length; ++i3) {
            Mesh mesh;
            if (c.get(new Integer(nArray[i3])) != null || (mesh = (Mesh)world.find(nArray[i3])) == null) continue;
            d d2 = new d(mesh);
            d2.b();
            c.put(new Integer(nArray[i3]), d2);
        }
    }

    public static final d a(int n2, int n3, boolean bl) {
        d d2 = (d)c.get(new Integer(n2));
        if (d2 == null && bl) {
            Mesh mesh;
            World world = null;
            try {
                mesh = null;
                mesh = Loader.load((String)("/" + (n3 & Integer.MAX_VALUE)));
                for (int i2 = 0; i2 < ((Mesh)mesh).length; ++i2) {
                    if (!(mesh[i2] instanceof World)) continue;
                    world = (World)mesh[i2];
                    break;
                }
            }
            catch (Exception mesh2) {
                mesh = mesh2;
                mesh2.printStackTrace();
            }
            if (world == null) {
                System.out.println("NO world");
            }
            if (world == null) {
                return null;
            }
            mesh = (Mesh)world.find(n2);
            if (mesh == null) {
                return null;
            }
            d2 = new d(mesh);
            d2.b();
            c.put(new Integer(n2), d2);
        }
        return d2;
    }

    private static final void b(int n2, int n3, int n4) {
        l = n2;
        m = n3;
        n = n4;
        j = (float)m / (float)(n - n2) * 0.7f + 0.3f;
        k = (float)(n - n2) / (float)m * 0.7f + 0.3f;
        e = new Camera();
        n.a(60.0f);
        f = new Transform();
        g = new Transform();
        h = new float[16];
    }

    private static void b(Object object) {
        ((Graphics)object).setClip(0, l, m, n - l);
    }

    public static final void a(float[] fArray) {
        g.set(f);
        g.invert();
        g.transform(fArray);
        e.getProjection(g);
        g.transform(fArray);
        fArray[0] = 0.5f * (float)m * fArray[0] / fArray[3] + (float)(m >> 1);
        fArray[1] = -0.5f * (float)n * fArray[1] / fArray[3] + (float)(n >> 1);
    }

    public static final void a(float f2) {
        i = f2;
        e.setPerspective(i * k, j, 10.0f, 10000.0f);
    }

    public static final void a(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10) {
        if (f5 < 1.0E-4f && f5 > -1.0E-4f) {
            f5 = 0.0f;
        }
        if (f6 < 1.0E-4f && f6 > -1.0E-4f) {
            f6 = 0.0f;
        }
        if (f7 < 1.0E-4f && f7 > -1.0E-4f) {
            f7 = 0.0f;
        }
        float f11 = f6 * f10 - f7 * f9;
        float f12 = f7 * f8 - f5 * f10;
        float f13 = f5 * f9 - f6 * f8;
        float f14 = 1.0f / (float)Math.sqrt(f11 * f11 + f12 * f12 + f13 * f13);
        f8 = (f12 *= f14) * f7 - (f13 *= f14) * f6;
        f9 = f13 * f5 - (f11 *= f14) * f7;
        f10 = f11 * f6 - f12 * f5;
        n.h[0] = f11;
        n.h[1] = f8;
        n.h[2] = -f5;
        n.h[3] = f2;
        n.h[4] = f12;
        n.h[5] = f9;
        n.h[6] = -f6;
        n.h[7] = f3;
        n.h[8] = f13;
        n.h[9] = f10;
        n.h[10] = -f7;
        n.h[11] = f4;
        n.h[12] = 0.0f;
        n.h[13] = 0.0f;
        n.h[14] = 0.0f;
        n.h[15] = 1.0f;
        f.set(h);
        n.a().setCamera(e, f);
    }
}


/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.m3g.Mesh
 *  javax.microedition.m3g.Node
 *  javax.microedition.m3g.Texture2D
 *  javax.microedition.m3g.Transform
 */
import javax.microedition.m3g.Mesh;
import javax.microedition.m3g.Node;
import javax.microedition.m3g.Texture2D;
import javax.microedition.m3g.Transform;

public final class d {
    private Transform a = new Transform();
    private Mesh b;

    public d(Object object) {
        this.a.setIdentity();
        this.b = (Mesh)object;
    }

    public final void a() {
        n.a().render((Node)this.b, this.a);
    }

    public final void b() {
        for (int i2 = 0; i2 < this.b.getSubmeshCount(); ++i2) {
            this.b.getAppearance(i2).setMaterial(null);
            Texture2D texture2D = this.b.getAppearance(i2).getTexture(0);
            if (texture2D == null) continue;
            texture2D.setBlending(228);
            texture2D.setWrapping(240, 240);
        }
    }

    public final void c() {
        this.a.setIdentity();
    }

    public final void a(float f2, float f3, float f4) {
        if (f2 < 1.0E-4f && f2 > -1.0E-4f) {
            f2 = 0.0f;
        }
        if (f3 < 1.0E-4f && f3 > -1.0E-4f) {
            f3 = 0.0f;
        }
        if (f4 < 1.0E-4f && f4 > -1.0E-4f) {
            f4 = 0.0f;
        }
        this.a.postTranslate(f2, f3, f4);
    }

    public final void a(float f2, float f3, float f4, float f5) {
        this.a.postRotate(f2 * 360.0f, f3, f4, f5);
    }
}


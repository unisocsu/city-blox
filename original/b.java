/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.nokia.mid.ui.DeviceControl
 */
import com.nokia.mid.ui.DeviceControl;

public final class b {
    private boolean a = true;

    public final void a(int n2) {
        if (this.a) {
            try {
                DeviceControl.startVibra((int)100, (long)n2);
                return;
            }
            catch (Exception exception) {}
        }
    }

    public final void a(boolean bl) {
        this.a = bl;
    }
}


/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.rms.RecordStore
 */
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import javax.microedition.rms.RecordStore;

public final class f {
    private static int f = 0;
    private static int g = 5;
    public static int a = 0;
    public static int[] b;
    public static boolean c;
    private static String h;
    private static ByteArrayOutputStream i;
    private static DataOutputStream j;
    private static DataInputStream k;
    public static boolean d;
    public static int e;
    private static int[] l;
    private static int[] m;
    private static String[] n;

    public static void a(int n2, int n3) {
        f.l[n2] = n3;
    }

    public static int a(int n2) {
        return l[n2];
    }

    public static void b(int n2, int n3) {
        f.m[n2] = n3;
    }

    public static int b(int n2) {
        return m[n2];
    }

    public static void a(int n2, String string) {
        f.n[n2] = string;
    }

    public static String c(int n2) {
        return n[n2];
    }

    public static void d(int n2) {
        f = n2;
    }

    public static int a() {
        return f;
    }

    public static void e(int n2) {
        g = n2;
    }

    public static int b() {
        return g;
    }

    public static DataInputStream a(String string) {
        try {
            RecordStore recordStore = RecordStore.openRecordStore((String)string, (boolean)false);
            k = new DataInputStream(new ByteArrayInputStream(recordStore.getRecord(1)));
            recordStore.closeRecordStore();
        }
        catch (Exception exception) {
            k = null;
        }
        return k;
    }

    public static DataOutputStream b(String string) {
        try {
            h = string;
            i = new ByteArrayOutputStream();
            j = new DataOutputStream(i);
        }
        catch (Exception exception) {}
        return j;
    }

    public static void c() {
        try {
            if (i != null) {
                f.d();
            }
            if (j != null) {
                j.close();
                j = null;
            }
            if (k != null) {
                k.close();
                k = null;
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    private static void d() {
        try {
            byte[] byArray = i.toByteArray();
            i.close();
            i = null;
            RecordStore recordStore = RecordStore.openRecordStore((String)h, (boolean)true);
            if (recordStore.getNumRecords() > 0) {
                recordStore.setRecord(1, byArray, 0, byArray.length);
            } else {
                recordStore.addRecord(byArray, 0, byArray.length);
            }
            recordStore.closeRecordStore();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    static {
        h = null;
        i = null;
        j = null;
        k = null;
        d = false;
        l = new int[14];
        m = new int[12];
        n = new String[1];
    }
}


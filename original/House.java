/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.nokia.mid.ui.DirectUtils
 *  javax.microedition.lcdui.Command
 *  javax.microedition.lcdui.Font
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 */
import com.nokia.mid.ui.DirectUtils;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.util.Random;
import java.util.Vector;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class House
extends GameMIDlet
implements e {
    static final int[][] a = new int[][]{{92, -1, -1}, {91, -1, -1}};
    private static int G;
    private static int H;
    private int I = -1;
    private int J = -1;
    private boolean K = false;
    private Image L = null;
    private Image M = null;
    private boolean N = false;
    private int O = 0;
    private Command P = null;
    private Image Q = null;
    private boolean R = true;
    private boolean S = false;
    private static boolean T;
    public static o b;
    public static b c;
    private static Image U;
    private static Image V;
    private static Image W;
    private static Image X;
    private static Image Y;
    private static Image Z;
    private static Image aa;
    private static Image ab;
    private static Image ac;
    private static Image ad;
    private static Image ae;
    private static Image af;
    private static Image ag;
    private static Image ah;
    private static Image ai;
    private static Image aj;
    private static Image ak;
    private static Image al;
    private static Image am;
    private static Image an;
    private static int ao;
    private static int ap;
    private static int aq;
    private static int ar;
    private static int as;
    private static boolean at;
    private static boolean au;
    private static boolean av;
    public static int d;
    private static int[] aw;
    private static int[] ax;
    private static int[] ay;
    private static int[] az;
    private static int[] aA;
    private static int[] aB;
    private static int[] aC;
    private static int[] aD;
    private static int aE;
    private static byte[] aF;
    private static short[][] aG;
    private static int aH;
    private static int aI;
    private static int aJ;
    private static int aK;
    private static int aL;
    private static int aM;
    private static int aN;
    private static int aO;
    private static int aP;
    private static final int[] aQ;
    private static final int[] aR;
    private static final int[] aS;
    private static int aT;
    private static int aU;
    private static int aV;
    private static int aW;
    private static int aX;
    private static int aY;
    public static int e;
    public static int f;
    private static int aZ;
    static boolean g;
    static boolean h;
    static boolean i;
    static boolean j;
    private static int ba;
    private static int bb;
    private static int bc;
    private static int bd;
    private static int be;
    private static boolean bf;
    public static final int[] k;
    public static int[] l;
    private static int bg;
    private static int[] bh;
    private static int[] bi;
    private static int[] bj;
    private static int bk;
    private static int bl;
    private static int bm;
    private static int bn;
    private static int bo;
    private static int bp;
    private static int bq;
    private static int br;
    private static int bs;
    private static int bt;
    private static int bu;
    private static int bv;
    private static int bw;
    private static int bx;
    private static int by;
    private static int bz;
    private static int bA;
    private static int bB;
    private static int bC;
    private static boolean bD;
    private static int[][] bE;
    private static int[] bF;
    private static int[] bG;
    private static short[][] bH;
    private static byte[][] bI;
    private static int[] bJ;
    private static int bK;
    private static int bL;
    private static int bM;
    private static int bN;
    private static int[] bO;
    public static String[] m;
    private static int bP;
    private static int bQ;
    private static int bR;
    private static int bS;
    private static int bT;
    private static int bU;
    private static int bV;
    private static int bW;
    private static int bX;
    private static String[] bY;
    private static int bZ;
    private static Image ca;
    private static int cb;
    private static int cc;
    public static boolean n;
    private static int cd;
    private static Image[] ce;
    public static Font o;
    private static Random cf;
    private static int cg;
    private static int ch;
    private static int[] ci;
    private static int[] cj;
    private static final int[] ck;
    private static int[] cl;
    private static int[][] cm;
    private static int cn;
    private static int co;
    private static int cp;
    private static int cq;
    private static int cr;
    private static int[] cs;
    private static int ct;
    private static int[] cu;
    private static int[] cv;
    private static Image cw;
    private static boolean cx;
    private static d cy;
    private static d cz;
    private static d cA;
    private static d cB;
    private static d cC;
    private static d cD;
    private static d cE;
    private static int[] cF;
    private static int[] cG;
    private static int[] cH;
    private static int cI;
    private static boolean cJ;
    private static boolean cK;
    public static boolean p;
    public static boolean q;
    private static boolean cL;
    int r;
    int s;
    int t;
    private int cM;
    private static int cN;
    private static int cO;
    private static int cP;
    private static int cQ;
    private static int cR;
    private static int cS;
    private static int cT;
    private static int cU;
    private static int cV;
    private static int[][] cW;
    private static boolean cX;
    private static boolean cY;
    private static boolean cZ;
    private static boolean da;
    private static boolean db;
    private static int[][] dc;
    private static int[][] dd;
    private static boolean de;
    private static boolean df;
    private static int dg;
    private static int dh;
    private static int di;
    private static int dj;
    private static int dk;
    private static int dl;
    private static int dm;
    private static int dn;
    private static int do;
    private static int dp;
    private static int dq;
    private static int dr;
    private static int ds;
    private static int dt;
    private static int du;
    private static int dv;
    private static int dw;
    private static int dx;
    private static int[] dy;
    private static final int[] dz;
    private static final int[][] dA;
    private static int[][] dB;
    private static final int[] dC;
    private static int dD;
    private static int dE;
    private static int dF;
    private static int[][] dG;
    private static final int[] dH;
    private static int dI;

    public House() {
        try {
            byte[] byArray = new byte[262144];
            byte[] byArray2 = new byte[262144];
            System.arraycopy(byArray, 0, byArray2, 1, 261888);
        }
        catch (Throwable throwable) {}
        int n2 = 512;
        int n3 = 60000;
        int n4 = 307;
        int n5 = 50000;
        try {
            n2 = Integer.parseInt(GameMIDlet.r().getAppProperty("DChoc-Rain-Probability"));
        }
        catch (Exception exception) {}
        try {
            n3 = Integer.parseInt(GameMIDlet.r().getAppProperty("DChoc-Rain-Duration")) * 1000;
        }
        catch (Exception exception) {}
        try {
            n4 = Integer.parseInt(GameMIDlet.r().getAppProperty("DChoc-Snow-Probability"));
        }
        catch (Exception exception) {}
        try {
            n5 = Integer.parseInt(GameMIDlet.r().getAppProperty("DChoc-Snow-Duration")) * 1000;
        }
        catch (Exception exception) {}
        cU = n2 * 1024 / 100;
        cV = n4 * 1024 / 100;
        cW = new int[][]{{n3 / 3, n3 / 30, n3 / 3, n3 / 12, n3 / 3, n3 / 30, 409, n3 / 3, 90, 1024, 32, 4, 5, 128, 16, 96, 0, 10, 256, 64}, {n5 / 5, n5 / 25, 3 * n5 / 5, n5 / 10, n5 / 5, n5 / 25, 819, n5 / 5, 90, 1024, 2, 0, 10, 50, 10, 2, 0, 10, 150, 32}};
        this.Q = g.c(10);
        c = this.y;
        b = this.x;
        this.x.a(-2147483568, false);
        this.x.a(-2147483567, false);
        this.x.a(-2147483566, false);
        this.x.a(-2147483565, false);
        this.x.a(-2147483564, false);
        this.x.a(-2147483563, false);
        n.a(0, E, F);
        n.a(new int[]{7, 8, 9, 10, 11, 12, 13, 20, 21, 22, 23, 30, 31, 32, 33, 40, 41, 42, 43}, -2147483558);
        G = E * 1024;
        H = F * 1024;
    }

    protected final void a() {
        House.M();
        String[] stringArray = new String[]{this.w.getKeyName(52), this.w.getKeyName(54), this.w.getKeyName(50), this.w.getKeyName(56), this.w.getKeyName(53)};
    }

    protected final void b() {
        this.x.a(-2147483568, -1);
    }

    protected final void c() {
        n = true;
        this.O = 2;
    }

    protected final void d() {
        this.e();
        if (e == 2 && f.a(f.e) != 1) {
            if (!k.i()) {
                this.A.a(1, new int[]{bt, bs}, j.b());
                return;
            }
        } else {
            if (e == 5) {
                k.n();
                House.i();
                return;
            }
            House.g();
        }
    }

    public static boolean a(int n2) {
        if (n2 == 3) {
            return f.b(8) == 0;
        }
        if (n2 == 1) {
            return f.b(9) == 0;
        }
        return false;
    }

    public final void b(int n2) {
        block4: {
            int n3;
            block3: {
                block2: {
                    if (n2 != 3) break block2;
                    n3 = 8;
                    break block3;
                }
                if (n2 != 1) break block4;
                n3 = 9;
            }
            f.b(n3, 1);
            f.a(10, 0);
        }
        this.e();
    }

    public final void c(int n2) {
        block4: {
            int n3;
            block3: {
                block2: {
                    if (n2 != 3) break block2;
                    f.b(8, 0);
                    n3 = 9;
                    break block3;
                }
                if (n2 != 1) break block4;
                f.b(9, 0);
                n3 = 10;
            }
            f.a(n3, 1);
        }
        this.e();
    }

    protected final void e() {
        if (k.i()) {
            return;
        }
        try {
            DataOutputStream dataOutputStream = f.b("towermode");
            for (int i2 = 0; i2 < 6; ++i2) {
                dataOutputStream.writeInt(cj[i2]);
            }
            dataOutputStream.writeBoolean(House.a(1));
            dataOutputStream.writeBoolean(House.a(3));
            f.c();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    protected final void f() {
        cj = new int[6];
        f.b(9, 1);
        f.a(10, 0);
        f.b(8, 1);
        f.a(9, 0);
        try {
            int n2;
            int n3;
            int n4;
            int n5;
            DataInputStream dataInputStream = f.a("towermode");
            for (int i2 = 0; i2 < 6; ++i2) {
                House.cj[i2] = dataInputStream.readInt();
            }
            if (dataInputStream.readBoolean()) {
                f.b(9, 0);
                n5 = 10;
                n4 = 1;
            } else {
                f.b(9, 1);
                n5 = 10;
                n4 = 0;
            }
            f.a(n5, n4);
            if (dataInputStream.readBoolean()) {
                f.b(8, 0);
                n3 = 9;
                n2 = 1;
            } else {
                f.b(8, 1);
                n3 = 9;
                n2 = 0;
            }
            f.a(n3, n2);
            f.c();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    protected static void g() {
        try {
            int n2;
            int n3;
            DataOutputStream dataOutputStream = f.b("quickModeRS");
            dataOutputStream.writeInt(e);
            dataOutputStream.writeInt(f);
            dataOutputStream.writeInt(bk);
            dataOutputStream.writeInt(cg);
            dataOutputStream.writeInt(aT);
            dataOutputStream.writeInt(aU);
            dataOutputStream.writeInt(aV);
            dataOutputStream.writeInt(aW);
            dataOutputStream.writeInt(cI);
            dataOutputStream.writeInt(aX);
            dataOutputStream.writeInt(aY);
            dataOutputStream.writeInt(aI);
            dataOutputStream.writeInt(aJ);
            dataOutputStream.writeInt(aK);
            dataOutputStream.writeInt(aL);
            dataOutputStream.writeInt(aM);
            dataOutputStream.writeInt(aP);
            dataOutputStream.writeInt(cO);
            dataOutputStream.writeInt(aH);
            dataOutputStream.writeInt(cP);
            dataOutputStream.writeInt(aN);
            dataOutputStream.writeInt(aO);
            dataOutputStream.writeInt(cQ);
            dataOutputStream.writeInt(cR);
            dataOutputStream.writeInt(cp);
            dataOutputStream.writeInt(ao);
            dataOutputStream.writeInt(ap);
            dataOutputStream.writeInt(ar);
            dataOutputStream.writeInt(aq);
            dataOutputStream.writeInt(cd);
            dataOutputStream.writeInt(bs);
            dataOutputStream.writeInt(bg);
            dataOutputStream.writeInt(bl);
            dataOutputStream.writeInt(bo);
            dataOutputStream.writeInt(bp);
            dataOutputStream.writeInt(bn);
            dataOutputStream.writeInt(bm);
            dataOutputStream.writeInt(by);
            dataOutputStream.writeInt(bu);
            dataOutputStream.writeInt(bv);
            dataOutputStream.writeInt(bw);
            for (n3 = 0; n3 < bi.length; ++n3) {
                dataOutputStream.writeInt(bi[n3]);
            }
            for (n3 = 0; n3 < bj.length; ++n3) {
                dataOutputStream.writeInt(bj[n3]);
            }
            for (n3 = 0; n3 < cF.length; ++n3) {
                dataOutputStream.writeInt(cF[n3]);
            }
            for (n3 = 0; n3 < bh.length; ++n3) {
                dataOutputStream.writeInt(bh[n3]);
            }
            dataOutputStream.writeBoolean(bD);
            dataOutputStream.writeInt(dD);
            dataOutputStream.writeInt(bq);
            for (n3 = 0; n3 < az.length; ++n3) {
                dataOutputStream.writeInt(az[n3]);
            }
            for (n3 = 0; n3 < aA.length; ++n3) {
                dataOutputStream.writeInt(aA[n3]);
            }
            for (n3 = 0; n3 < aw.length; ++n3) {
                dataOutputStream.writeInt(aw[n3]);
            }
            for (n3 = 0; n3 < cG.length; ++n3) {
                dataOutputStream.writeInt(cG[n3]);
            }
            for (n3 = 0; n3 < ax.length; ++n3) {
                dataOutputStream.writeInt(ax[n3]);
            }
            for (n3 = 0; n3 < aB.length; ++n3) {
                dataOutputStream.writeInt(aB[n3]);
            }
            for (n3 = 0; n3 < aC.length; ++n3) {
                dataOutputStream.writeInt(aC[n3]);
            }
            for (n3 = 0; n3 < aD.length; ++n3) {
                dataOutputStream.writeInt(aD[n3]);
            }
            for (n3 = 0; n3 < ay.length; ++n3) {
                dataOutputStream.writeInt(ay[n3]);
            }
            for (n3 = 0; n3 < aF.length; ++n3) {
                dataOutputStream.writeByte(aF[n3]);
            }
            for (n3 = 0; n3 < cH.length; ++n3) {
                dataOutputStream.writeInt(cH[n3]);
            }
            for (n3 = 0; n3 < 8; ++n3) {
                for (n2 = 0; n2 < 8; ++n2) {
                    dataOutputStream.writeInt(bE[n3][n2]);
                }
            }
            for (n3 = 0; n3 < 2; ++n3) {
                for (n2 = 0; n2 < 5; ++n2) {
                    dataOutputStream.writeInt(cm[n3][n2]);
                }
            }
            dataOutputStream.writeInt(cn);
            dataOutputStream.writeInt(co);
            dataOutputStream.writeInt(bt);
            dataOutputStream.writeInt(ba);
            dataOutputStream.writeInt(bb);
            dataOutputStream.writeInt(bc);
            dataOutputStream.writeInt(ch);
            dataOutputStream.writeInt(bA);
            dataOutputStream.writeInt(bB);
            dataOutputStream.writeInt(bz);
            dataOutputStream.writeInt(dE);
            dataOutputStream.writeInt(dI);
            for (n3 = 0; n3 < 12; ++n3) {
                for (n2 = 0; n2 < 7; ++n2) {
                    dataOutputStream.writeInt(dG[n3][n2]);
                }
            }
            for (n3 = 0; n3 < 9; ++n3) {
                for (n2 = 0; n2 < 6; ++n2) {
                    dataOutputStream.writeInt(dB[n3][n2]);
                }
            }
            for (n3 = 0; n3 < cj.length; ++n3) {
                dataOutputStream.writeInt(cj[n3]);
            }
            dataOutputStream.writeBoolean(g);
            dataOutputStream.writeInt(bC);
            dataOutputStream.writeBoolean(j);
            dataOutputStream.writeBoolean(bf);
            dataOutputStream.writeBoolean(cX);
            dataOutputStream.writeBoolean(cY);
            dataOutputStream.writeBoolean(cZ);
            dataOutputStream.writeBoolean(da);
            dataOutputStream.writeBoolean(db);
            dataOutputStream.writeBoolean(de);
            dataOutputStream.writeBoolean(df);
            dataOutputStream.writeInt(dg);
            dataOutputStream.writeInt(dh);
            dataOutputStream.writeInt(di);
            dataOutputStream.writeInt(dj);
            dataOutputStream.writeInt(dk);
            dataOutputStream.writeInt(dl);
            dataOutputStream.writeInt(dm);
            dataOutputStream.writeInt(dn);
            dataOutputStream.writeInt(do);
            dataOutputStream.writeInt(dp);
            dataOutputStream.writeInt(dq);
            dataOutputStream.writeInt(dr);
            dataOutputStream.writeInt(ds);
            dataOutputStream.writeInt(dt);
            dataOutputStream.writeInt(du);
            dataOutputStream.writeInt(dv);
            dataOutputStream.writeInt(dw);
            dataOutputStream.writeInt(dx);
            for (n3 = 0; n3 < 2; ++n3) {
                for (n2 = 0; n2 < 7; ++n2) {
                    dataOutputStream.writeInt(dc[n3][n2]);
                }
            }
            dataOutputStream.writeInt(cN);
            f.c();
            return;
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.printStackTrace();
            System.out.println("Exception in saveTowerQuickMode(), e:" + exception2.getMessage());
            return;
        }
    }

    protected final void h() {
        try {
            int n2;
            int n3;
            DataInputStream dataInputStream = f.a("quickModeRS");
            e = dataInputStream.readInt();
            f = dataInputStream.readInt();
            bk = dataInputStream.readInt();
            cg = dataInputStream.readInt();
            aT = dataInputStream.readInt();
            aU = dataInputStream.readInt();
            aV = dataInputStream.readInt();
            aW = dataInputStream.readInt();
            cI = dataInputStream.readInt();
            aX = dataInputStream.readInt();
            aY = dataInputStream.readInt();
            aI = dataInputStream.readInt();
            aJ = dataInputStream.readInt();
            aK = dataInputStream.readInt();
            aL = dataInputStream.readInt();
            aM = dataInputStream.readInt();
            aP = dataInputStream.readInt();
            cO = dataInputStream.readInt();
            aH = dataInputStream.readInt();
            cP = dataInputStream.readInt();
            aN = dataInputStream.readInt();
            aO = dataInputStream.readInt();
            cQ = dataInputStream.readInt();
            cR = dataInputStream.readInt();
            cp = dataInputStream.readInt();
            ao = dataInputStream.readInt();
            ap = dataInputStream.readInt();
            ar = dataInputStream.readInt();
            aq = dataInputStream.readInt();
            cd = dataInputStream.readInt();
            bs = dataInputStream.readInt();
            bg = dataInputStream.readInt();
            bl = dataInputStream.readInt();
            bo = dataInputStream.readInt();
            bp = dataInputStream.readInt();
            bn = dataInputStream.readInt();
            bm = dataInputStream.readInt();
            by = dataInputStream.readInt();
            bu = dataInputStream.readInt();
            bv = dataInputStream.readInt();
            bw = dataInputStream.readInt();
            for (n3 = 0; n3 < bi.length; ++n3) {
                House.bi[n3] = dataInputStream.readInt();
            }
            for (n3 = 0; n3 < bj.length; ++n3) {
                House.bj[n3] = dataInputStream.readInt();
            }
            for (n3 = 0; n3 < cF.length; ++n3) {
                House.cF[n3] = dataInputStream.readInt();
            }
            for (n3 = 0; n3 < bh.length; ++n3) {
                House.bh[n3] = dataInputStream.readInt();
            }
            bD = dataInputStream.readBoolean();
            dD = dataInputStream.readInt();
            bq = dataInputStream.readInt();
            for (n3 = 0; n3 < az.length; ++n3) {
                House.az[n3] = dataInputStream.readInt();
            }
            for (n3 = 0; n3 < aA.length; ++n3) {
                House.aA[n3] = dataInputStream.readInt();
            }
            for (n3 = 0; n3 < aw.length; ++n3) {
                House.aw[n3] = dataInputStream.readInt();
            }
            for (n3 = 0; n3 < cG.length; ++n3) {
                House.cG[n3] = dataInputStream.readInt();
            }
            for (n3 = 0; n3 < ax.length; ++n3) {
                House.ax[n3] = dataInputStream.readInt();
            }
            for (n3 = 0; n3 < aB.length; ++n3) {
                House.aB[n3] = dataInputStream.readInt();
            }
            for (n3 = 0; n3 < aC.length; ++n3) {
                House.aC[n3] = dataInputStream.readInt();
            }
            for (n3 = 0; n3 < aD.length; ++n3) {
                House.aD[n3] = dataInputStream.readInt();
            }
            for (n3 = 0; n3 < ay.length; ++n3) {
                House.ay[n3] = dataInputStream.readInt();
            }
            for (n3 = 0; n3 < aF.length; ++n3) {
                House.aF[n3] = dataInputStream.readByte();
            }
            for (n3 = 0; n3 < cH.length; ++n3) {
                House.cH[n3] = dataInputStream.readInt();
            }
            for (n3 = 0; n3 < 8; ++n3) {
                for (n2 = 0; n2 < 8; ++n2) {
                    House.bE[n3][n2] = dataInputStream.readInt();
                }
            }
            for (n3 = 0; n3 < 2; ++n3) {
                for (n2 = 0; n2 < 5; ++n2) {
                    House.cm[n3][n2] = dataInputStream.readInt();
                }
            }
            cn = dataInputStream.readInt();
            co = dataInputStream.readInt();
            bt = dataInputStream.readInt();
            ba = dataInputStream.readInt();
            bb = dataInputStream.readInt();
            bc = dataInputStream.readInt();
            ch = dataInputStream.readInt();
            bA = dataInputStream.readInt();
            bB = dataInputStream.readInt();
            bz = dataInputStream.readInt();
            dE = dataInputStream.readInt();
            dI = dataInputStream.readInt();
            for (n3 = 0; n3 < 12; ++n3) {
                for (n2 = 0; n2 < 7; ++n2) {
                    House.dG[n3][n2] = dataInputStream.readInt();
                }
            }
            for (n3 = 0; n3 < 9; ++n3) {
                for (n2 = 0; n2 < 6; ++n2) {
                    House.dB[n3][n2] = dataInputStream.readInt();
                }
            }
            for (n3 = 0; n3 < cj.length; ++n3) {
                House.cj[n3] = dataInputStream.readInt();
            }
            g = dataInputStream.readBoolean();
            bC = dataInputStream.readInt();
            j = dataInputStream.readBoolean();
            bf = dataInputStream.readBoolean();
            cX = dataInputStream.readBoolean();
            cY = dataInputStream.readBoolean();
            cZ = dataInputStream.readBoolean();
            da = dataInputStream.readBoolean();
            db = dataInputStream.readBoolean();
            de = dataInputStream.readBoolean();
            df = dataInputStream.readBoolean();
            dg = dataInputStream.readInt();
            dh = dataInputStream.readInt();
            di = dataInputStream.readInt();
            dj = dataInputStream.readInt();
            dk = dataInputStream.readInt();
            dl = dataInputStream.readInt();
            dm = dataInputStream.readInt();
            dn = dataInputStream.readInt();
            do = dataInputStream.readInt();
            dp = dataInputStream.readInt();
            dq = dataInputStream.readInt();
            dr = dataInputStream.readInt();
            ds = dataInputStream.readInt();
            dt = dataInputStream.readInt();
            du = dataInputStream.readInt();
            dv = dataInputStream.readInt();
            dw = dataInputStream.readInt();
            dx = dataInputStream.readInt();
            for (n3 = 0; n3 < 2; ++n3) {
                for (n2 = 0; n2 < 7; ++n2) {
                    House.dc[n3][n2] = dataInputStream.readInt();
                }
            }
            for (n3 = 0; n3 < 2; ++n3) {
                int[] nArray = dc[n3];
                int[] nArray2 = nArray;
                nArray[0] = dc[n3][0];
                nArray2[1] = dc[n3][1];
                nArray2[2] = dc[n3][2];
                nArray2[3] = dc[n3][3];
                nArray2[4] = dc[n3][4];
                nArray2[5] = dc[n3][5];
                nArray2[6] = dc[n3][6];
            }
            cN = dataInputStream.readInt();
            f.c();
            House.B();
            for (n3 = 0; n3 < 8; ++n3) {
                House.bE[0][n3] = 0;
                House.bE[3][n3] = 7;
            }
            if (aw[0] == 4) {
                aH = 1664;
                if (bk != 2) {
                    House.aw[0] = 1;
                    House.az[0] = aK;
                    House.aA[0] = aL;
                    House.cH[0] = 0;
                    House.cG[0] = 0;
                    dD = Math.max(0, Math.min(4, bs - 1));
                }
            }
            if (g) {
                this.a(true);
                bk = 3;
            }
            if (cj[2] == 0 && cj[1] != 0 && j) {
                House.a(g.d(35), null, null);
                f = 8;
            }
            return;
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.printStackTrace();
            System.out.println("Exception in loadTowerQuickMode(), e:" + exception2.getMessage());
            return;
        }
    }

    protected static void i() {
        try {
            int n2;
            int n3;
            DataOutputStream dataOutputStream = f.b("cityModeRS");
            dataOutputStream.writeInt(e);
            dataOutputStream.writeInt(f);
            dataOutputStream.writeInt(bk);
            dataOutputStream.writeInt(cg);
            dataOutputStream.writeInt(aT);
            dataOutputStream.writeInt(aU);
            dataOutputStream.writeInt(aV);
            dataOutputStream.writeInt(aW);
            dataOutputStream.writeInt(cI);
            dataOutputStream.writeInt(aX);
            dataOutputStream.writeInt(aY);
            dataOutputStream.writeInt(aI);
            dataOutputStream.writeInt(aJ);
            dataOutputStream.writeInt(aK);
            dataOutputStream.writeInt(aL);
            dataOutputStream.writeInt(aM);
            dataOutputStream.writeInt(aP);
            dataOutputStream.writeInt(cO);
            dataOutputStream.writeInt(aH);
            dataOutputStream.writeInt(cP);
            dataOutputStream.writeInt(aN);
            dataOutputStream.writeInt(aO);
            dataOutputStream.writeInt(cQ);
            dataOutputStream.writeInt(cR);
            dataOutputStream.writeInt(cp);
            dataOutputStream.writeInt(ao);
            dataOutputStream.writeInt(ap);
            dataOutputStream.writeInt(ar);
            dataOutputStream.writeInt(aq);
            dataOutputStream.writeInt(cd);
            dataOutputStream.writeInt(bs);
            dataOutputStream.writeInt(bg);
            dataOutputStream.writeInt(bl);
            dataOutputStream.writeInt(bo);
            dataOutputStream.writeInt(bp);
            dataOutputStream.writeInt(bn);
            dataOutputStream.writeInt(bm);
            dataOutputStream.writeInt(by);
            dataOutputStream.writeInt(bu);
            dataOutputStream.writeInt(bv);
            dataOutputStream.writeInt(bw);
            for (n3 = 0; n3 < bi.length; ++n3) {
                dataOutputStream.writeInt(bi[n3]);
            }
            for (n3 = 0; n3 < bj.length; ++n3) {
                dataOutputStream.writeInt(bj[n3]);
            }
            for (n3 = 0; n3 < cF.length; ++n3) {
                dataOutputStream.writeInt(cF[n3]);
            }
            for (n3 = 0; n3 < bh.length; ++n3) {
                dataOutputStream.writeInt(bh[n3]);
            }
            dataOutputStream.writeBoolean(bD);
            dataOutputStream.writeInt(dD);
            dataOutputStream.writeInt(bq);
            for (n3 = 0; n3 < az.length; ++n3) {
                dataOutputStream.writeInt(az[n3]);
            }
            for (n3 = 0; n3 < aA.length; ++n3) {
                dataOutputStream.writeInt(aA[n3]);
            }
            for (n3 = 0; n3 < aw.length; ++n3) {
                dataOutputStream.writeInt(aw[n3]);
            }
            for (n3 = 0; n3 < cG.length; ++n3) {
                dataOutputStream.writeInt(cG[n3]);
            }
            for (n3 = 0; n3 < ax.length; ++n3) {
                dataOutputStream.writeInt(ax[n3]);
            }
            for (n3 = 0; n3 < aB.length; ++n3) {
                dataOutputStream.writeInt(aB[n3]);
            }
            for (n3 = 0; n3 < aC.length; ++n3) {
                dataOutputStream.writeInt(aC[n3]);
            }
            for (n3 = 0; n3 < aD.length; ++n3) {
                dataOutputStream.writeInt(aD[n3]);
            }
            for (n3 = 0; n3 < ay.length; ++n3) {
                dataOutputStream.writeInt(ay[n3]);
            }
            for (n3 = 0; n3 < aF.length; ++n3) {
                dataOutputStream.writeByte(aF[n3]);
            }
            for (n3 = 0; n3 < cH.length; ++n3) {
                dataOutputStream.writeInt(cH[n3]);
            }
            for (n3 = 0; n3 < 8; ++n3) {
                for (n2 = 0; n2 < 8; ++n2) {
                    dataOutputStream.writeInt(bE[n3][n2]);
                }
            }
            for (n3 = 0; n3 < 2; ++n3) {
                for (n2 = 0; n2 < 5; ++n2) {
                    dataOutputStream.writeInt(cm[n3][n2]);
                }
            }
            dataOutputStream.writeInt(cn);
            dataOutputStream.writeInt(co);
            dataOutputStream.writeInt(bt);
            dataOutputStream.writeInt(ba);
            dataOutputStream.writeInt(bb);
            dataOutputStream.writeInt(bc);
            dataOutputStream.writeInt(ch);
            dataOutputStream.writeInt(bA);
            dataOutputStream.writeInt(bB);
            dataOutputStream.writeInt(bz);
            dataOutputStream.writeInt(dE);
            dataOutputStream.writeInt(dI);
            for (n3 = 0; n3 < 12; ++n3) {
                for (n2 = 0; n2 < 7; ++n2) {
                    dataOutputStream.writeInt(dG[n3][n2]);
                }
            }
            for (n3 = 0; n3 < 9; ++n3) {
                for (n2 = 0; n2 < 6; ++n2) {
                    dataOutputStream.writeInt(dB[n3][n2]);
                }
            }
            for (n3 = 0; n3 < cj.length; ++n3) {
                dataOutputStream.writeInt(cj[n3]);
            }
            dataOutputStream.writeBoolean(h);
            dataOutputStream.writeInt(bC);
            dataOutputStream.writeBoolean(i);
            dataOutputStream.writeBoolean(bf);
            dataOutputStream.writeBoolean(cX);
            dataOutputStream.writeBoolean(cY);
            dataOutputStream.writeBoolean(cZ);
            dataOutputStream.writeBoolean(da);
            dataOutputStream.writeBoolean(db);
            dataOutputStream.writeBoolean(de);
            dataOutputStream.writeBoolean(df);
            dataOutputStream.writeInt(dg);
            dataOutputStream.writeInt(dh);
            dataOutputStream.writeInt(di);
            dataOutputStream.writeInt(dj);
            dataOutputStream.writeInt(dk);
            dataOutputStream.writeInt(dl);
            dataOutputStream.writeInt(dm);
            dataOutputStream.writeInt(dn);
            dataOutputStream.writeInt(do);
            dataOutputStream.writeInt(dp);
            dataOutputStream.writeInt(dq);
            dataOutputStream.writeInt(dr);
            dataOutputStream.writeInt(ds);
            dataOutputStream.writeInt(dt);
            dataOutputStream.writeInt(du);
            dataOutputStream.writeInt(dv);
            dataOutputStream.writeInt(dw);
            dataOutputStream.writeInt(dx);
            for (n3 = 0; n3 < 2; ++n3) {
                for (n2 = 0; n2 < 7; ++n2) {
                    dataOutputStream.writeInt(dc[n3][n2]);
                }
            }
            dataOutputStream.writeInt(cN);
            f.c();
            return;
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.printStackTrace();
            System.out.println("Exception in saveTowerCityMode(), e:" + exception2.getMessage());
            return;
        }
    }

    protected final void j() {
        System.out.println("loadTowerInfoCityMode()");
        try {
            int n2;
            int n3;
            DataInputStream dataInputStream = f.a("cityModeRS");
            e = dataInputStream.readInt();
            f = dataInputStream.readInt();
            bk = dataInputStream.readInt();
            cg = dataInputStream.readInt();
            aT = dataInputStream.readInt();
            aU = dataInputStream.readInt();
            aV = dataInputStream.readInt();
            aW = dataInputStream.readInt();
            cI = dataInputStream.readInt();
            aX = dataInputStream.readInt();
            aY = dataInputStream.readInt();
            aI = dataInputStream.readInt();
            aJ = dataInputStream.readInt();
            aK = dataInputStream.readInt();
            aL = dataInputStream.readInt();
            aM = dataInputStream.readInt();
            aP = dataInputStream.readInt();
            cO = dataInputStream.readInt();
            aH = dataInputStream.readInt();
            cP = dataInputStream.readInt();
            aN = dataInputStream.readInt();
            aO = dataInputStream.readInt();
            cQ = dataInputStream.readInt();
            cR = dataInputStream.readInt();
            cp = dataInputStream.readInt();
            ao = dataInputStream.readInt();
            ap = dataInputStream.readInt();
            ar = dataInputStream.readInt();
            aq = dataInputStream.readInt();
            cd = dataInputStream.readInt();
            bs = dataInputStream.readInt();
            bg = dataInputStream.readInt();
            bl = dataInputStream.readInt();
            bo = dataInputStream.readInt();
            bp = dataInputStream.readInt();
            bn = dataInputStream.readInt();
            bm = dataInputStream.readInt();
            by = dataInputStream.readInt();
            bu = dataInputStream.readInt();
            bv = dataInputStream.readInt();
            bw = dataInputStream.readInt();
            for (n3 = 0; n3 < bi.length; ++n3) {
                House.bi[n3] = dataInputStream.readInt();
            }
            for (n3 = 0; n3 < bj.length; ++n3) {
                House.bj[n3] = dataInputStream.readInt();
            }
            for (n3 = 0; n3 < cF.length; ++n3) {
                House.cF[n3] = dataInputStream.readInt();
            }
            for (n3 = 0; n3 < bh.length; ++n3) {
                House.bh[n3] = dataInputStream.readInt();
            }
            bD = dataInputStream.readBoolean();
            dD = dataInputStream.readInt();
            bq = dataInputStream.readInt();
            for (n3 = 0; n3 < az.length; ++n3) {
                House.az[n3] = dataInputStream.readInt();
            }
            for (n3 = 0; n3 < aA.length; ++n3) {
                House.aA[n3] = dataInputStream.readInt();
            }
            for (n3 = 0; n3 < aw.length; ++n3) {
                House.aw[n3] = dataInputStream.readInt();
            }
            for (n3 = 0; n3 < cG.length; ++n3) {
                House.cG[n3] = dataInputStream.readInt();
            }
            for (n3 = 0; n3 < ax.length; ++n3) {
                House.ax[n3] = dataInputStream.readInt();
            }
            for (n3 = 0; n3 < aB.length; ++n3) {
                House.aB[n3] = dataInputStream.readInt();
            }
            for (n3 = 0; n3 < aC.length; ++n3) {
                House.aC[n3] = dataInputStream.readInt();
            }
            for (n3 = 0; n3 < aD.length; ++n3) {
                House.aD[n3] = dataInputStream.readInt();
            }
            for (n3 = 0; n3 < ay.length; ++n3) {
                House.ay[n3] = dataInputStream.readInt();
            }
            for (n3 = 0; n3 < aF.length; ++n3) {
                House.aF[n3] = dataInputStream.readByte();
            }
            for (n3 = 0; n3 < cH.length; ++n3) {
                House.cH[n3] = dataInputStream.readInt();
            }
            for (n3 = 0; n3 < 8; ++n3) {
                for (n2 = 0; n2 < 8; ++n2) {
                    House.bE[n3][n2] = dataInputStream.readInt();
                }
            }
            for (n3 = 0; n3 < 2; ++n3) {
                for (n2 = 0; n2 < 5; ++n2) {
                    House.cm[n3][n2] = dataInputStream.readInt();
                }
            }
            cn = dataInputStream.readInt();
            co = dataInputStream.readInt();
            bt = dataInputStream.readInt();
            ba = dataInputStream.readInt();
            bb = dataInputStream.readInt();
            bc = dataInputStream.readInt();
            ch = dataInputStream.readInt();
            bA = dataInputStream.readInt();
            bB = dataInputStream.readInt();
            bz = dataInputStream.readInt();
            dE = dataInputStream.readInt();
            dI = dataInputStream.readInt();
            for (n3 = 0; n3 < 12; ++n3) {
                for (n2 = 0; n2 < 7; ++n2) {
                    House.dG[n3][n2] = dataInputStream.readInt();
                }
            }
            for (n3 = 0; n3 < 9; ++n3) {
                for (n2 = 0; n2 < 6; ++n2) {
                    House.dB[n3][n2] = dataInputStream.readInt();
                }
            }
            for (n3 = 0; n3 < cj.length; ++n3) {
                House.cj[n3] = dataInputStream.readInt();
            }
            h = dataInputStream.readBoolean();
            bC = dataInputStream.readInt();
            i = dataInputStream.readBoolean();
            bf = dataInputStream.readBoolean();
            cX = dataInputStream.readBoolean();
            cY = dataInputStream.readBoolean();
            cZ = dataInputStream.readBoolean();
            da = dataInputStream.readBoolean();
            db = dataInputStream.readBoolean();
            de = dataInputStream.readBoolean();
            df = dataInputStream.readBoolean();
            dg = dataInputStream.readInt();
            dh = dataInputStream.readInt();
            di = dataInputStream.readInt();
            dj = dataInputStream.readInt();
            dk = dataInputStream.readInt();
            dl = dataInputStream.readInt();
            dm = dataInputStream.readInt();
            dn = dataInputStream.readInt();
            do = dataInputStream.readInt();
            dp = dataInputStream.readInt();
            dq = dataInputStream.readInt();
            dr = dataInputStream.readInt();
            ds = dataInputStream.readInt();
            dt = dataInputStream.readInt();
            du = dataInputStream.readInt();
            dv = dataInputStream.readInt();
            dw = dataInputStream.readInt();
            dx = dataInputStream.readInt();
            for (n3 = 0; n3 < 2; ++n3) {
                for (n2 = 0; n2 < 7; ++n2) {
                    House.dc[n3][n2] = dataInputStream.readInt();
                }
            }
            for (n3 = 0; n3 < 2; ++n3) {
                int[] nArray = dc[n3];
                int[] nArray2 = nArray;
                nArray[0] = dc[n3][0];
                nArray2[1] = dc[n3][1];
                nArray2[2] = dc[n3][2];
                nArray2[3] = dc[n3][3];
                nArray2[4] = dc[n3][4];
                nArray2[5] = dc[n3][5];
                nArray2[6] = dc[n3][6];
            }
            cN = dataInputStream.readInt();
            f.c();
            if (aw[0] == 4) {
                aH = 1664;
                if (bk != 2) {
                    House.aw[0] = 1;
                    House.az[0] = aK;
                    House.aA[0] = aL;
                    House.cH[0] = 0;
                    House.cG[0] = 0;
                    dD = Math.max(0, Math.min(4, bs - 1));
                }
            }
            if (h) {
                if (bq == 0) {
                    House.a(g.d(56), null, null);
                    f = 5;
                } else if (bq == 2) {
                    House.a(g.d(57), null, null);
                    f = 5;
                } else {
                    this.a(false);
                }
                bk = 3;
            }
            if (cj[2] == 0 && cj[0] != 0 && i) {
                House.a(g.d(35), null, null);
                f = 8;
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    protected final void k() {
        this.L = g.c(-1);
        this.M = g.c(11);
    }

    protected final void l() {
        this.L = null;
        this.M = null;
    }

    private boolean w() {
        b.a();
        if (!House.e(0)) {
            return false;
        }
        DataInputStream dataInputStream = g.b(89);
        try {
            int n2;
            this.r = dataInputStream.readUnsignedByte();
            bI = new byte[this.r][3];
            bH = new short[this.r][2];
            this.s = dataInputStream.readUnsignedByte();
            bJ = new int[this.s];
            for (n2 = 0; n2 < this.s; ++n2) {
                House.bJ[n2] = dataInputStream.readInt();
            }
            for (n2 = 0; n2 < this.r; ++n2) {
                int n3 = dataInputStream.readUnsignedByte();
                int n4 = dataInputStream.readUnsignedByte();
                int n5 = dataInputStream.readUnsignedShort();
                int n6 = dataInputStream.readUnsignedShort();
                House.bI[n2][0] = (byte)(E * n3 / 176);
                House.bI[n2][1] = (byte)Math.max(1, E * (n4 + n3) / 176 - bI[n2][0]);
                House.bH[n2][0] = (short)(32 * (n5 << 1) / 32);
                House.bH[n2][1] = (short)Math.max(1, 32 * (n5 + n6 << 1) / 32 - bH[n2][0]);
                House.bI[n2][2] = (byte)dataInputStream.readUnsignedByte();
            }
            dataInputStream.close();
        }
        catch (Exception exception) {}
        if (!House.e(10)) {
            return false;
        }
        if (cy == null) {
            cy = n.a(9 + bl, -2147483558, true);
            if (!House.e(12)) {
                return false;
            }
            cB = n.a(19 + bl, -2147483558, true);
            if (!House.e(13)) {
                return false;
            }
            cz = n.a(29 + bl, -2147483558, true);
            if (!House.e(14)) {
                return false;
            }
            cA = n.a(39 + bl, -2147483558, true);
            if (!House.e(16)) {
                return false;
            }
            cC = n.a(9, -2147483558, true);
            if (!House.e(18)) {
                return false;
            }
            cD = n.a(8, -2147483558, true);
            if (!House.e(19)) {
                return false;
            }
            cE = n.a(7, -2147483558, true);
        }
        if (!House.e(20)) {
            return false;
        }
        g.c(32);
        if (!House.e(30)) {
            return false;
        }
        U = g.c(14);
        Y = g.c(15);
        Z = g.c(16);
        V = g.c(18);
        X = g.c(19);
        W = g.c(20);
        if (!House.e(40)) {
            return false;
        }
        try {
            ae = g.c(33);
            af = g.c(34);
            ag = g.c(35);
            ah = g.c(36);
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.printStackTrace();
        }
        if (!House.e(50)) {
            return false;
        }
        ce = new Image[28];
        for (int i2 = 0; i2 < 28; ++i2) {
            int n7;
            int n8;
            int[] nArray;
            House.ce[i2] = g.c(dC[i2]);
            if (ce[i2] != null) {
                nArray = dz;
                n8 = i2;
                n7 = 256 * Math.max(ce[i2].getHeight(), ce[i2].getWidth()) / 32;
            } else {
                nArray = dz;
                n8 = i2;
                n7 = nArray[n8] = 1;
            }
            if (i2 != 5 && i2 != 11) continue;
            int n9 = i2;
            dz[n9] = dz[n9] / 2;
        }
        if (!House.e(60)) {
            return false;
        }
        ai = g.c(37);
        if (!House.e(70)) {
            return false;
        }
        ao = ae.getHeight();
        ap = ae.getWidth();
        aq = ag.getWidth();
        ar = af.getWidth();
        as = ah.getWidth();
        ak = g.c(41);
        al = g.c(38);
        am = g.c(39);
        if (!House.e(80)) {
            return false;
        }
        an = g.c(40);
        if (!House.e(90)) {
            return false;
        }
        System.gc();
        if (!House.e(95)) {
            return false;
        }
        this.v();
        return House.e(100);
    }

    private static void x() {
        cy = null;
        cz = null;
        cB = null;
        cA = null;
        cC = null;
        cD = null;
        cE = null;
        bI = null;
        bH = null;
        bJ = null;
        U = null;
        Y = null;
        Z = null;
        V = null;
        X = null;
        W = null;
        ae = null;
        af = null;
        ag = null;
        ah = null;
        ai = null;
        System.gc();
        an = null;
    }

    private void y() {
        int n2;
        aT = E >> 1;
        aU = (F >> 1) + 0;
        bd = 256 * E / 32;
        be = 256 * F / 32;
        cw = g.c(9);
        aj = g.c(0);
        if (aa == null) {
            aa = g.c(12);
        }
        if (ab == null) {
            ab = g.c(13);
        }
        if (ac == null) {
            ac = g.c(69);
        }
        if (ad == null) {
            ad = g.c(70);
        }
        if (ce == null) {
            ce = new Image[28];
        }
        if (ce[3] == null) {
            House.ce[3] = g.c(45);
        }
        cp = -1;
        int n3 = 0;
        int n4 = 0;
        for (n2 = 0; n2 <= 6; ++n2) {
            House.bG[n2] = n4;
            House.bF[n2] = n3;
            n4 += 5 + n2;
            n3 += 5 - n2;
        }
        cn = E / 20;
        co = F / 15;
        this.t = 24;
        this.t = 13;
        aG = new short[2][this.t];
        for (n2 = 0; n2 < this.t; ++n2) {
            short s = (short)(n2 % 5 * 45);
            short s2 = (short)(n2 / 5 * 45);
            House.aG[0][n2] = s;
            House.aG[1][n2] = s2;
        }
        n2 = F;
        cI = 128;
        while (n2 > 48) {
            n.a(0.0f, 0.0f, cI += 100, 0.0f, 0.0f, -1.0f, 0.0f, 1.0f, 0.0f);
            n.a[0] = 0.0f;
            n.a[1] = -384.0f;
            n.a[2] = 128.0f;
            n.a[3] = 1.0f;
            n.a(n.a);
            n2 = (int)(n.a[1] - 0.5f * (float)F);
        }
        cd = Math.max(be, 2048);
        l = new int[]{70, 250, 550, 1000};
        this.f();
        if (House.a(3)) {
            q = true;
        }
        if (House.a(1)) {
            p = true;
        }
    }

    protected final boolean d(int n2) {
        boolean bl = true;
        if (this.I == -1) {
            this.I = 1;
            this.J = n2 + 3000;
            this.N = true;
        }
        if (this.I == 1) {
            if (this.J < n2 || this.K) {
                this.y();
                this.I = -1;
                bl = false;
                this.K = false;
            }
            if (this.R && !this.S) {
                this.x.a(-2147483568, -1);
                this.S = true;
            }
            this.N = true;
        }
        return bl;
    }

    protected final void a(Graphics graphics) {
        block8: {
            block10: {
                Image image;
                Graphics graphics2;
                block11: {
                    block9: {
                        if (!this.N) break block8;
                        if (this.I != 0) break block9;
                        House.a(graphics, 0, 0, GameMIDlet.E, GameMIDlet.F);
                        graphics.setColor(-1);
                        graphics.fillRect(0, 0, GameMIDlet.E, GameMIDlet.F);
                        if (this.L == null) break block10;
                        graphics2 = graphics;
                        image = this.L;
                        break block11;
                    }
                    if (this.I != 1) break block10;
                    House.a(graphics, 0, 0, GameMIDlet.E, GameMIDlet.F);
                    graphics.setColor(10143978);
                    graphics.fillRect(0, 0, GameMIDlet.E, GameMIDlet.F);
                    if (ac == null) {
                        ac = g.c(69);
                    }
                    if (ad == null) {
                        ad = g.c(70);
                    }
                    if (aa == null) {
                        aa = g.c(12);
                    }
                    if (ab == null) {
                        ab = g.c(13);
                    }
                    if (ce == null && (ce = new Image[28])[3] == null) {
                        House.ce[3] = g.c(45);
                    }
                    House.a(graphics, E >> 1, 30, ce[3].getWidth(), ce[3].getHeight());
                    graphics.drawImage(ce[3], E >> 1, 30, 20);
                    House.a(graphics, 0, 0, E, F);
                    House.a(graphics, 10, 40, ad.getWidth(), ad.getHeight());
                    graphics.drawImage(ad, 10, 40, 20);
                    House.a(graphics, 0, 0, GameMIDlet.E, GameMIDlet.F);
                    House.a(graphics, E - 80, 60, ac.getWidth(), ac.getHeight());
                    graphics.drawImage(ac, E - 80, 60, 20);
                    House.a(graphics, 0, 0, GameMIDlet.E, GameMIDlet.F);
                    House.b(graphics, 20, F - 40, 4, 1, 1);
                    House.a(graphics, 0, 0, GameMIDlet.E, GameMIDlet.F);
                    House.b(graphics, 80, F - 50, 1, -1, 0);
                    House.a(graphics, 0, 0, GameMIDlet.E, GameMIDlet.F);
                    House.b(graphics, 20, 50, 2, -1, 0);
                    House.a(graphics, 0, 0, GameMIDlet.E, GameMIDlet.F);
                    House.a(graphics, E - 60, F - 40, ad.getWidth(), ad.getHeight());
                    graphics.drawImage(ad, E - 60, F - 40, 20);
                    House.a(graphics, 0, 0, GameMIDlet.E, GameMIDlet.F);
                    if (this.M == null) break block10;
                    graphics2 = graphics;
                    image = this.M;
                }
                graphics2.drawImage(image, GameMIDlet.E >> 1, GameMIDlet.F >> 1, 3);
            }
            this.N = false;
        }
    }

    /*
     * Unable to fully structure code
     */
    public final void a(int var1_1, int var2_2) {
        block41: {
            block43: {
                block42: {
                    if (this.O != 0) {
                        return;
                    }
                    if (House.f != 7) break block41;
                    House.cL = false;
                    if (House.q || House.p) {
                        House.cy = null;
                        House.cz = null;
                        House.cB = null;
                        House.cA = null;
                        House.cC = null;
                        House.cD = null;
                        House.cE = null;
                    }
                    if (House.aZ != 2) break block42;
                    House.e(5);
                    if (House.cJ) {
                        House.cJ = false;
                        if (!House.cx) {
                            k.a();
                            House.e(10);
                            House.cx = true;
                        }
                        if (k.d) {
                            k.b();
                        }
                    }
                    House.x();
                    House.e(15);
                    if (!k.c()) {
                        return;
                    }
                    this.v();
                    this.x.a(-2147483566, -1);
                    House.f = House.aZ;
                    House.h = false;
                    House.g = false;
                    break block41;
                }
                k.l();
                if (!this.w()) {
                    return;
                }
                House.cp = -1;
                this.v();
                if (!House.h || !House.g) {
                    this.x.a(-2147483567, -1);
                }
                if (House.e != 6) break block43;
                if (House.g) {
                    if (!House.bf) {
                        House.b.a(-2147483564, 1);
                    }
                    if (House.bf) {
                        House.b.a(-2147483563, 1);
                    }
                }
                if (House.cj[1] == 0) {
                    House.a(g.a(34, new String[]{"3"}), null, null);
                    v0 = 4;
                } else {
                    v0 = House.aZ;
                }
                ** GOTO lbl75
            }
            if (House.h) {
                if (House.bq == 0) {
                    v1 = House.b;
                    v2 = -2147483565;
                } else if (House.bq == 2) {
                    v1 = House.b;
                    v2 = -2147483563;
                } else {
                    v1 = House.b;
                    v2 = -2147483564;
                }
                v1.a(v2, 1);
            }
            if (House.cj[0] == 0) {
                House.a(g.a(55, new String[]{"3"}), null, null);
                House.f = 4;
                House.bk = 4;
            } else {
                v0 = House.aZ;
lbl75:
                // 3 sources

                House.f = v0;
            }
        }
        var3_3 = var1_1;
        if (var1_1 > 150) {
            var1_1 = 150;
        }
        if (House.f == 2) {
            House.cg += var1_1;
            k.b(var1_1, var3_3);
            if (k.j() && !k.i()) {
                this.A.a(0, new int[]{k.k(), 0}, "-");
            }
            if (k.f()) {
                House.bl = k.d();
                if (House.bl > 4) {
                    House.bl -= 4;
                    v3 = true;
                } else {
                    v3 = false;
                }
                House.bD = v3;
                House.bg = House.k[House.bl - 1];
                House.K();
                House.f = 7;
                House.aZ = 1;
            }
            return;
        }
        this.J();
        if (House.bk == 2 && House.cg - House.aE > 2000) {
            if (House.e == 5) {
                House.h = true;
                House.b.a();
                if (House.bq == 0) {
                    House.b.a(-2147483565, 1);
                    House.a(g.d(56), null, null);
                    House.f = 5;
                } else if (House.bq == 2) {
                    House.b.a(-2147483563, 1);
                    House.a(g.d(57), null, null);
                    House.f = 5;
                } else {
                    House.b.a(-2147483564, 1);
                    this.a(false);
                }
            } else {
                House.g = true;
                House.b.a();
                this.a(true);
                if (!House.bf) {
                    House.b.a(-2147483564, 1);
                }
                if (House.bf) {
                    House.b.a(-2147483563, 1);
                }
            }
            House.bk = 3;
        }
        this.cM += var1_1;
        if (this.cM >= 25) {
            House.cg += this.cM;
            if (House.f == 4 || House.f == 6 || House.f == 5 || House.f == 8) {
                this.cM = 0;
                return;
            }
            House.z();
            House.u(this.cM);
            House.E();
            House.p(this.cM);
            House.s(this.cM);
            House.q(this.cM);
            House.A();
            House.B();
            if (House.bA > 0) {
                if ((House.bA = House.bA - this.cM - (House.bz - 1) * this.cM / 6) <= 0) {
                    House.H();
                }
            } else if (House.bA > -2000) {
                House.bA -= this.cM;
            }
            this.cM = 0;
        }
    }

    private void a(boolean bl) {
        String string = g.a(93, new String[]{"" + bt}) + '\n';
        String string2 = g.d(96);
        if (bl && bt > cj[3]) {
            bf = true;
            string = string + string2 + '\n';
            House.cj[3] = bt;
        }
        string = string + g.a(94, new String[]{"" + bs}) + '\n';
        if (bl && bs > cj[4]) {
            bf = true;
            string = string + string2 + '\n';
            House.cj[4] = bs;
        }
        string = string + g.a(95, new String[]{"" + bC});
        if (bl && bC > cj[5]) {
            string = string + '\n' + string2;
            House.cj[5] = bC;
        }
        this.e();
        House.a(string, null, null);
        f = 6;
        bk = 3;
        if (e == 5) {
            h = true;
        } else if (e == 6) {
            g = true;
        }
        if (e == 6 && !k.i()) {
            this.A.a(1, new int[]{bt, bs}, null);
        }
        if (e == 5) {
            ++d;
        }
    }

    public static boolean e(int n2) {
        cc = n2;
        GameMIDlet.r().u();
        return !n;
    }

    private static void z() {
        block5: {
            block6: {
                block4: {
                    if (aW >= aX) break block4;
                    aW = Math.min(aX, aX + (cg - aY - 500) * 256 / 500);
                    if (bk == 1 || bk == 4) break block5;
                    break block6;
                }
                if (aW <= aX) break block5;
                aW = Math.max(aX, aX - (cg - aY - 500) * 256 / 500);
                dI = 0;
                if (bk == 1 || bk == 4) break block5;
            }
            aJ = aW + 1792 + 128;
        }
        if (cg - cN < 800) {
            aW = aW + 32 - House.i(64);
        }
    }

    private static void o(int n2) {
        aY = cg;
        aX = bs > 1 ? aX + n2 : 512;
    }

    private static void p(int n2) {
        int n3;
        aP += n2;
        if (aw[0] == 6) {
            aH += 2 * n2 / 3;
            n3 = 1664;
            if (bk == 1) {
                n3 = 1408;
            }
            if (aH >= n3) {
                aH = n3;
                House.aw[0] = 1;
            }
        }
        aK = cQ * House.k(200 * aP / cP % 360) >> 15;
        aM = aK >> 4;
        n3 = -(cR * House.j(200 * aP / cP % 360) >> 15);
        aL = aJ - cO - aH + n3;
        if (aw[0] == 1 && bk != 4) {
            House.aB[0] = (aK - aN) * 256 / n2;
            House.aC[0] = (aL - aO) * 256 / n2;
        }
        aN = aK;
        aO = aL;
    }

    private static void q(int n2) {
        block3: {
            int n3;
            block2: {
                block0: {
                    block1: {
                        cS = 0;
                        if (bk != 2) break block0;
                        if (bu <= 0) break block1;
                        n3 = bu - 1;
                        break block2;
                    }
                    if (bu >= 0) break block3;
                    n3 = bu + 1;
                    break block2;
                }
                bw = (bw + n2) % 3600;
                cS = House.k(bw / 10);
                n3 = bv * cS >> 16;
            }
            bu = n3;
        }
        br = -(cS * bv) / 10000;
        House.k(bu);
    }

    private static void r(int n2) {
        Math.max(Math.abs(0), 80);
        int n3 = 1;
        if (aB[0] != 0) {
            n3 = aB[0] / Math.abs(aB[0]);
        }
        bw = bw < 1800 ? bw - n3 * 0 * 2 : bw + n3 * 0 * 2;
    }

    private static void s(int n2) {
        boolean bl = false;
        cK = false;
        for (int i2 = 0; i2 < 5; ++i2) {
            boolean bl2;
            block29: {
                int n3;
                int n4;
                block32: {
                    int n5;
                    block31: {
                        int n6;
                        int[] nArray;
                        block30: {
                            int n7;
                            int n8;
                            int[] nArray2;
                            block28: {
                                n4 = aw[i2];
                                if (n4 == 1 || n4 == 6) {
                                    House.ax[i2] = aM;
                                    House.az[i2] = aK;
                                    House.aA[i2] = aL;
                                    return;
                                }
                                if (n4 == 3) {
                                    int n9 = i2;
                                    aA[n9] = aA[n9] + (15 * (cg - aE) >> 8);
                                    if (aA[i2] >= aJ - 512 && bk != 2) {
                                        House.aw[0] = 6;
                                        aH = 0;
                                        dD = Math.min(4, bs - 1);
                                        cP = aS[1];
                                    }
                                    aK = az[0];
                                    aL = aA[0];
                                    House.ax[0] = 888;
                                    return;
                                }
                                if (n4 != 7) break block28;
                                if (aE + cl[i2] < cg) {
                                    House.aA[i2] = bj[by];
                                    House.az[i2] = bi[by];
                                    House.aw[i2] = 5;
                                    House.aD[i2] = aA[i2];
                                    House.ax[i2] = bh[by];
                                    House.t(bs);
                                    House.z(-1);
                                }
                                bl2 = true;
                                break block29;
                            }
                            if (n4 != 2 && n4 != 5) continue;
                            n3 = cg - aE - cl[i2];
                            if (ax[i2] < ay[i2] && ax[i2] != 999) {
                                nArray2 = ax;
                                n8 = i2;
                                n7 = Math.min(ay[i2], ax[i2] + n3 * (ay[i2] - ax[i2]) / 500);
                            } else if (ax[i2] > ay[i2] && ax[i2] != 999) {
                                nArray2 = ax;
                                n8 = i2;
                                n7 = nArray2[n8] = Math.max(ay[i2], ax[i2] - n3 * (ax[i2] - ay[i2]) / 500);
                            }
                            if (cG[i2] >= cH[i2] || cG[i2] == 999) break block30;
                            nArray = cG;
                            n6 = i2;
                            n5 = Math.min(cH[i2], cG[i2] + n3 * (cH[i2] - cG[i2]) / 500);
                            break block31;
                        }
                        if (cG[i2] <= cH[i2] || cG[i2] == 999) break block32;
                        nArray = cG;
                        n6 = i2;
                        n5 = Math.max(cH[i2], cG[i2] - n3 * (cG[i2] - cH[i2]) / 500);
                    }
                    nArray[n6] = n5;
                }
                int n10 = 200;
                if (bk == 1) {
                    n10 = 400;
                }
                int n11 = aA[i2];
                House.aA[i2] = aD[i2] + aC[i2] * n3 / 256 - n3 * n3 / n10;
                if (aA[i2] < n11 - 256) {
                    House.aA[i2] = n11 - 256;
                }
                int n12 = i2;
                az[n12] = az[n12] + aB[i2] * n2 / 512;
                if (aA[i2] < aW - (be >> 1)) {
                    House.cm[0][i2] = aT + (32 * (az[i2] - aV) >> 8);
                    House.cm[1][i2] = cg;
                    House.aw[i2] = 4;
                    if (n4 == 2) {
                        if (bA > 0) {
                            House.H();
                        }
                        House.A(1);
                        cK = true;
                    }
                }
                if (n4 == 2 && House.G()) {
                    if (bk == 4) {
                        bk = 0;
                    } else if (bs == bg - 1 && e == 5 && bk != 1) {
                        bk = 1;
                        if (bA > 0) {
                            House.H();
                        }
                        if (bD && bt < l[House.bl - 1]) {
                            bD = false;
                        }
                        House.aA[0] = aJ;
                        House.aw[0] = 6;
                        aH = 0;
                        dD = Math.min(4, bs - 1);
                        cP = aS[1];
                    } else if (bk == 1) {
                        bk = 2;
                        aE = cg;
                    }
                }
                bl2 = true;
            }
            bl = bl2;
        }
        if (bk == 1 || bk == 2) {
            aK = az[0];
            aL = aA[0];
            if (bk != 2) {
                House.ax[0] = 888;
            }
        }
        if (aw[0] == 4 && aE < cg - 400 && !bl) {
            aH = 1664;
            if (bk != 2) {
                House.aw[0] = 1;
                House.az[0] = aK;
                House.aA[0] = aL;
                House.cH[0] = 0;
                House.cG[0] = 0;
                dD = Math.max(0, Math.min(4, bs - 1));
            }
        }
    }

    /*
     * Unable to fully structure code
     */
    private static void A() {
        var0 = 0;
        var1_1 = 0;
        var2_2 = House.bn + House.br;
        var3_3 = Math.max(0, House.bs - 5);
        var4_4 = (var3_3 - 1) * 256 + 128;
        var5_5 = 0;
        for (var6_6 = var3_3; var6_6 < House.bs; ++var6_6) {
            block13: {
                block15: {
                    block16: {
                        block14: {
                            block12: {
                                block10: {
                                    block11: {
                                        var7_7 = House.aF[var6_6 % 20];
                                        if (House.cS <= 0) break block10;
                                        if (var7_7 >= 0) break block11;
                                        v0 = House.dF * var7_7 * House.cS;
                                        v1 = 29491200;
                                        break block12;
                                    }
                                    v0 = -(House.dF * var7_7 * House.cS);
                                    ** GOTO lbl23
                                }
                                if (var7_7 > 0) {
                                    v0 = -(House.dF * var7_7 * House.cS);
                                    v1 = 29491200;
                                } else {
                                    v0 = House.dF * var7_7 * House.cS;
lbl23:
                                    // 2 sources

                                    v1 = 58982400;
                                }
                            }
                            var9_8 = v0 / v1;
                            if (var6_6 != House.bs - 1 || var6_6 == House.bg - 1) break block13;
                            var10_9 = House.cg - House.dE;
                            if (var10_9 >= 100) break block14;
                            v2 = var1_1 / 8 + var7_7 / 6 + var10_9 * var7_7 / 600;
                            break block15;
                        }
                        if (var10_9 >= 500) break block16;
                        House.cT = var1_1 = var1_1 / 8 + var7_7 / 6 + (400 - (var10_9 - 100)) * var7_7 / 2400;
                        break block13;
                    }
                    if (var10_9 >= 800) break block13;
                    v2 = House.cT - (House.cT - var1_1) * (var10_9 - 500) / 300;
                }
                var1_1 = v2;
            }
            v3 = var5_5 = House.cS > 0 ? var1_1 >> 1 : -((var1_1 += var9_8) >> 1);
            if (var6_6 == 0) {
                v4 = House.bh;
                v5 = 0;
                v6 = -999;
            } else if (House.bk == 2 && var6_6 == House.bs - 1 && House.bq != 0) {
                v4 = House.bh;
                v5 = 4;
                v6 = -888;
            } else {
                v4 = House.bh;
                v5 = var0;
                v6 = var1_1;
            }
            v4[v5] = v6;
            var10_9 = 2 * var1_1;
            House.bi[var0] = var2_2 += var7_7 + var10_9;
            House.bj[var0] = var4_4 + var5_5 + 256;
            var4_4 = House.bj[var0];
            ++var0;
        }
    }

    private static void c(int n2, int n3) {
        if (bk == 1) {
            return;
        }
        House.y(n2);
        int n4 = n2 >>= 1;
        for (int i2 = 0; i2 < 8; ++i2) {
            if (n4 <= 0) {
                return;
            }
            if (bE[0][i2] != 0) continue;
            House.bE[0][i2] = 1;
            House.bE[5][i2] = n3;
            int n5 = 1 - House.i(2) * 2;
            House.bE[1][i2] = aV + n5 * ((bd >> 1) + 256);
            House.bE[9][i2] = bm;
            int n6 = House.i(1000);
            House.bE[2][i2] = aW + (be >> 1) + House.i(768);
            House.bE[4][i2] = cg - n6;
            House.bE[10][i2] = House.i(2);
            House.bE[6][i2] = -n5;
            --n4;
        }
    }

    private static void t(int n2) {
        int n3;
        int n4;
        int n5;
        int n6;
        block11: {
            int n7;
            block9: {
                int n8;
                block10: {
                    block8: {
                        n8 = Math.abs(aF[n2 % 20]);
                        n6 = 1;
                        if (n8 >= 25) break block8;
                        n7 = 4;
                        break block9;
                    }
                    if (n8 >= 50) break block10;
                    n7 = 3;
                    break block9;
                }
                if (n8 >= 80) break block11;
                n7 = 2;
            }
            n6 = n7;
        }
        n6 >>= 1;
        for (n5 = 0; n5 < 8; ++n5) {
            if (bE[5][n5] != n2 || bE[0][n5] == 0) continue;
            House.bE[1][n5] = bE[7][n5];
            House.bE[2][n5] = bE[8][n5];
            House.bE[0][n5] = 3;
            n4 = bE[4][n5] - cg;
            n3 = 1;
            if (bE[1][n5] < 0) {
                n3 = -1;
            }
            House.bE[5][n5] = n3 * n4 / 500;
            House.bE[4][n5] = cg;
            --n6;
        }
        for (n5 = 0; n5 < 8; ++n5) {
            if (n6 <= 0) {
                return;
            }
            if (bE[0][n5] != 0) continue;
            House.bE[4][n5] = cg;
            House.bE[0][n5] = 4;
            House.bE[5][n5] = House.i(4);
            n4 = House.i(2);
            if (n4 == 0) {
                n4 = -1;
            }
            House.bE[6][n5] = n4;
            n3 = Math.min(4, bs - 1) - (bs - n2);
            House.bE[1][n5] = bi[n3];
            House.bE[2][n5] = bj[n3];
            --n6;
        }
    }

    private static void B() {
        for (int i2 = 0; i2 < 8; ++i2) {
            int n2 = bE[0][i2];
            if (n2 == 0) continue;
            int n3 = 0;
            int n4 = cg - bE[4][i2];
            switch (n2) {
                case 1: {
                    int n5;
                    int n6 = n4 / 500;
                    int n7 = n4 - n6 * 500;
                    if (n6 > 5) {
                        n6 = 5;
                        n7 = 500;
                    }
                    int n8 = bE[1][i2];
                    int n9 = bE[2][i2];
                    int n10 = bE[5][i2];
                    House.bE[7][i2] = n8 - bG[n6] * (n8 - bE[9][i2]) / 45 - n7 * (bG[n6 + 1] - bG[n6]) * (n8 - bE[9][i2]) / 22500;
                    House.bE[8][i2] = n9 - bF[n6] * (n9 - (n10 - 1) * 256 - 128) / 15 - n7 * (bF[n6 + 1] - bF[n6]) * (n9 - (n10 - 1) * 256 - 128) / 7500;
                    n3 = 1 + (n4 - 1200) / 280 % 8;
                    if (n3 > 5) {
                        n3 = 5 - (n3 - 5);
                    }
                    if (n4 < 2000 || Math.abs(bE[7][i2] - bi[n5 = Math.min(4, bs - 1) - (bs - bE[5][i2])]) >= 128 || bE[8][i2] > (n10 - 1) * 256 + 128) break;
                    House.bE[0][i2] = 2;
                    int n11 = bE[7][i2] - bi[n5];
                    int n12 = (n10 - 1) * 256 + 128 - bE[8][i2];
                    House.bE[1][i2] = n11;
                    House.bE[2][i2] = n12;
                    House.bE[4][i2] = cg;
                    int n13 = 1;
                    if (n11 < 0) {
                        n13 = -1;
                    }
                    House.bE[9][i2] = n13;
                    House.bE[6][i2] = 1;
                    break;
                }
                case 2: {
                    int n5 = Math.min(4, bs - 1) - (bs - bE[5][i2]);
                    int n11 = bE[1][i2];
                    int n12 = bE[2][i2];
                    int n13 = bE[9][i2];
                    House.bE[7][i2] = bi[n5] + n11 - n13 * n4 / 12;
                    if (Math.abs(bE[7][i2] - bi[n5]) < 64) {
                        House.bE[7][i2] = bi[n5] + n13 * 64;
                    }
                    House.bE[8][i2] = Math.min(bj[n5], bj[n5] - n12 + n4 / 12);
                    if (bE[7][i2] == bi[n5] + n13 * 64 && bE[8][i2] == bj[n5]) {
                        House.bE[1][i2] = n13 * 64;
                        House.bE[0][i2] = 5;
                        House.bE[4][i2] = cg;
                    }
                    int n14 = 6 + cg / 200 % 2;
                    break;
                }
                case 5: {
                    int n5 = Math.min(4, bs - 1) - (bs - bE[5][i2]);
                    House.bE[7][i2] = bi[n5] + bE[1][i2];
                    House.bE[8][i2] = bj[n5];
                    if (n4 > 500) {
                        House.bE[0][i2] = 0;
                    }
                    int n14 = 7;
                    break;
                }
                case 4: {
                    int n10 = bE[5][i2];
                    int n15 = bE[6][i2];
                    House.bE[7][i2] = bE[1][i2] - n15 * (10 - n10) * n4 / 15;
                    House.bE[8][i2] = bE[2][i2] + bE[6][i2] * n10 * n4 / 15;
                    if (n4 > 300) {
                        House.bE[1][i2] = bE[7][i2];
                        House.bE[2][i2] = bE[8][i2];
                        House.bE[0][i2] = 3;
                        House.bE[4][i2] = cg;
                    }
                    int n14 = 0;
                    break;
                }
                case 3: {
                    int n15 = bE[5][i2];
                    House.bE[7][i2] = bE[1][i2] - n15 * n4 / 30;
                    House.bE[8][i2] = bE[2][i2] - Math.abs(10 - n15) * n4 / 30;
                    n3 = 1 + n4 / 280 % 8;
                    if (n3 <= 5) break;
                    int n14 = n3 = 5 - (n3 - 5);
                }
            }
            if (bE[8][i2] < aW - (be >> 1) || bE[7][i2] < aV - (bd >> 1) - 256 || bE[7][i2] > aV + (bd >> 1) + 256) {
                House.bE[0][i2] = 0;
            }
            House.bE[3][i2] = n3;
        }
    }

    /*
     * Unable to fully structure code
     */
    private static void u(int var0) {
        House.dv = Math.min(House.dv + var0, House.dr);
        switch (House.dq) {
            case 0: {
                var1_1 = false;
                if (!House.cX || House.da || House.aW < 0 || House.aW > 3840) ** GOTO lbl12
                House.da = true;
                var1_1 = true;
                House.C();
                House.v(1);
                v0 = 1;
                ** GOTO lbl18
lbl12:
                // 1 sources

                if (!House.cY || House.db || House.aW < 10240 || House.aW > 12800) ** GOTO lbl20
                House.db = true;
                var1_1 = true;
                House.C();
                House.v(2);
                v0 = 2;
lbl18:
                // 2 sources

                House.dw = v0;
                House.de = true;
lbl20:
                // 2 sources

                if (!var1_1) break;
                House.dg = 1024;
                House.dk = 0;
                House.dq = 1;
                House.dr = House.ds;
                House.dv = 0;
                return;
            }
            case 1: {
                House.dg = House.a(0, House.dj, 1024, House.di, Math.min(House.dv, House.dj));
                House.dc[0][1] = House.dc[0][0] * House.a(0, House.dr, 0, 512, Math.min(House.dv, House.dr));
                House.dc[1][1] = House.dc[1][0] * House.a(0, House.dr, 0, 512, Math.min(House.dv, House.dr));
                if (House.dv == House.dr) {
                    House.dq = 2;
                    House.dr = House.dt;
                    House.dv = 0;
                }
                v1 = var0;
                ** GOTO lbl86
            }
            case 2: {
                if (House.dv < House.dr / 2) {
                    House.dc[0][1] = House.dc[0][0] * House.a(0, House.dr / 2, 512, 1024, Math.min(House.dv, House.dr / 2) + 512);
                    v2 = House.dc[1];
                    v3 = 1;
                    v4 = House.dc[1][0];
                    v5 = 0;
                    v6 = House.dr / 2;
                    v7 = 512;
                    v8 = 1024;
                    v9 = Math.min(House.dv, House.dr / 2);
                    v10 = 512;
                } else {
                    House.dc[0][1] = House.dc[0][0] * House.a(House.dr / 2, House.dr, 1024, 512, Math.min(House.dv - House.dr / 2, House.dr / 2) + 1024);
                    v2 = House.dc[1];
                    v3 = 1;
                    v4 = House.dc[1][0];
                    v5 = House.dr / 2;
                    v6 = House.dr;
                    v7 = 1024;
                    v8 = 512;
                    v9 = Math.min(House.dv - House.dr / 2, House.dr / 2);
                    v10 = 1024;
                }
                v2[v3] = v4 * House.a(v5, v6, v7, v8, v9 + v10);
                if (House.dw == 1) {
                    House.dn = Math.min(House.dn + var0, House.do);
                    if (House.i(100) == 7) {
                        House.dl = 512;
                        House.dm = 0;
                        House.dn = 0;
                        House.dk = House.dl;
                    }
                    if (House.dk > 0) {
                        House.dk = House.a(House.dk, House.dn, House.do);
                    }
                }
                if (House.dv == House.dr) {
                    House.dq = 3;
                    House.dh = House.dg;
                    House.dr = House.du;
                    House.dv = 0;
                }
                v1 = var0;
                ** GOTO lbl86
            }
            case 3: {
                House.dg = House.a(0, House.dj, House.dh, 1024, Math.min(House.dv, House.dj));
                House.dc[0][1] = House.dc[0][0] * House.a(0, House.dr - 1000, 512, 0, Math.min(House.dv, House.dr - 1000));
                House.dc[1][1] = House.dc[1][0] * House.a(0, House.dr - 1000, 512, 0, Math.min(House.dv, House.dr - 1000));
                if (House.dv == House.dr) {
                    House.dq = 0;
                    House.C();
                    return;
                }
                v1 = var0;
lbl86:
                // 3 sources

                House.w(v1);
            }
        }
    }

    private static void v(int n2) {
        int n3;
        int[][] nArray;
        if (n2 == 1) {
            nArray = cW;
            n3 = 0;
        } else {
            nArray = cW;
            n3 = 1;
        }
        int[] nArray2 = nArray[n3];
        ds = nArray2[0] + House.i(nArray2[1] + 1);
        dt = nArray2[2] + House.i(nArray2[3] + 1);
        du = nArray2[4] + House.i(nArray2[5] + 1);
        dh = dg;
        di = nArray2[6];
        dj = nArray2[7];
        int n4 = nArray2[8];
        int n5 = House.i(2) - 1;
        House.a(0, 300 - n4, 0, n5 * nArray2[10], nArray2[13], nArray2[11], nArray2[11]);
        House.a(1, n4, 0, n5 * nArray2[15], nArray2[18], nArray2[16], nArray2[16]);
    }

    private static int a(int n2, int n3, int n4, int n5, int n6) {
        if (n3 - n2 == 0) {
            return 0;
        }
        return (n5 - n4) * n6 / (n3 - n2) + n4;
    }

    private static int a(int n2, int n3, int n4) {
        return n2 >> n3 / n4;
    }

    private static int a(int n2, int n3, boolean bl) {
        int n4 = n2;
        if (de && bl) {
            int n5 = (n2 & 0xFF0000) >> 16;
            int n6 = (n2 & 0xFF00) >> 8;
            int n7 = (n2 & 0xFF) >> 0;
            n5 = n5 * n3 >> 10;
            n6 = n6 * n3 >> 10;
            n7 = n7 * n3 >> 10;
            n5 = Math.max(0, Math.min(n5, 255));
            n6 = Math.max(0, Math.min(n6, 255));
            n7 = Math.max(0, Math.min(n7, 255));
            n4 = n5 << 16 | n6 << 8 | n7;
        }
        return n4;
    }

    private static void C() {
        int n2;
        for (n2 = 0; n2 < 2; ++n2) {
            House.a(n2, 0, 0, 0, 0, 0, 0);
        }
        for (n2 = 0; n2 < 300; ++n2) {
            int[] nArray = dd[n2];
            int[] nArray2 = nArray;
            nArray[0] = 0;
            nArray2[1] = 0;
            nArray2[2] = 0;
            nArray2[3] = 0;
            nArray2[4] = 0;
            nArray2[5] = 0;
            nArray2[6] = 0;
        }
    }

    private static void D() {
        int n2 = 0;
        for (int i2 = 0; i2 < 2; ++i2) {
            int[] nArray = dc[i2];
            int n3 = nArray[5] + 1;
            int n4 = nArray[6] + 1;
            int n5 = nArray[1] >> 10;
            for (int i3 = 0; i3 < n5; ++i3) {
                int[] nArray2 = dd[i3 + n2];
                int[] nArray3 = nArray2;
                nArray2[0] = 1;
                nArray3[1] = House.i(G);
                nArray3[2] = House.i(H);
                nArray3[3] = House.i(4);
                nArray3[4] = House.i(368640);
                nArray3[5] = (nArray[3] + House.i(n3) - n3 / 2) / (4 - nArray3[3]);
                nArray3[6] = (nArray[4] + House.i(n4) - n4 / 2) / (4 - nArray3[3]);
            }
            nArray[2] = 0;
            n2 += nArray[0];
        }
    }

    private static void a(int n2, int n3, int n4, int n5, int n6, int n7, int n8) {
        int[] nArray = dc[n2];
        int[] nArray2 = nArray;
        nArray[0] = n3;
        nArray2[1] = n4;
        nArray2[2] = 0;
        nArray2[3] = n5;
        nArray2[4] = n6;
        nArray2[5] = n7;
        nArray2[6] = n8;
    }

    private static void w(int n2) {
        int n3 = 0;
        for (int i2 = 0; i2 < 2; ++i2) {
            int[] nArray = dc[i2];
            int[] nArray2 = nArray;
            nArray[2] = nArray[2] + nArray2[1] * nArray2[4] / 2 / H * n2;
            for (int i3 = 0; i3 < nArray2[0]; ++i3) {
                int n4;
                int n5;
                int[] nArray3;
                int n6;
                int[] nArray4 = dd[i3 + n3];
                if (nArray4[0] == 1) {
                    n6 = (256 * aW >> 8) + 384;
                    nArray4[1] = nArray4[1] + nArray4[5] * n2;
                    nArray4[2] = nArray4[2] + nArray4[6] * n2;
                    switch (dw) {
                        case 1: {
                            break;
                        }
                        case 2: {
                            nArray4[4] = nArray4[4] + (90 + 90 * (3 - nArray4[3])) * n2;
                            nArray4[4] = nArray4[4] % 368640;
                            nArray4[1] = nArray4[1] + (64 * nArray4[3] * House.j(nArray4[4] >> 10) >> 15);
                        }
                    }
                    if (nArray4[2] > H) {
                        nArray3 = nArray4;
                        n5 = 0;
                        n4 = 0;
                    } else if (n6 < 1024 && nArray4[2] > n6 * H / 1024) {
                        nArray3 = nArray4;
                        n5 = 0;
                        n4 = 0;
                    } else if (nArray4[1] < 0) {
                        nArray3 = nArray4;
                        n5 = 1;
                        n4 = G;
                    } else {
                        if (nArray4[1] <= G) continue;
                        nArray3 = nArray4;
                        n5 = 1;
                        n4 = 0;
                    }
                } else {
                    if (nArray2[2] < 1024) continue;
                    n6 = nArray2[5] + 1;
                    int n7 = nArray2[6] + 1;
                    nArray4[0] = 1;
                    nArray4[1] = House.i(G);
                    nArray4[2] = 0;
                    nArray4[3] = House.i(4);
                    nArray4[4] = House.i(368640);
                    nArray4[5] = (nArray2[3] + House.i(n6) - n6 / 2) / (4 - nArray4[3]);
                    nArray4[6] = (nArray2[4] + House.i(n7) - n7 / 2) / (4 - nArray4[3]);
                    n5 = 2;
                    nArray3 = nArray2;
                    n4 = nArray2[2] - 1024;
                }
                nArray3[n5] = n4;
            }
            n3 += nArray2[0];
        }
    }

    private static void b(Graphics graphics, boolean bl) {
        int n2;
        int[][] nArray;
        int n3;
        int n4 = n3 = bl ? dc[0][0] : 0;
        if (bl) {
            nArray = dc;
            n2 = 1;
        } else {
            nArray = dc;
            n2 = 0;
        }
        int[] nArray2 = nArray[n2];
        block5: for (int i2 = 0; i2 < nArray2[0]; ++i2) {
            int[] nArray3 = dd[i2 + n3];
            if (nArray3[0] != 1) continue;
            switch (dw) {
                case 1: {
                    House.a(graphics, nArray3[1] >> 10, nArray3[2] >> 10, nArray3[5] * 32 >> 10, nArray3[6] * 32 >> 10, bl ? nArray3[3] : -1);
                    continue block5;
                }
                case 2: {
                    House.a(graphics, nArray3[1] >> 10, nArray3[2] >> 10, nArray3[3] >> (bl ? 0 : 1));
                    continue block5;
                }
                case 3: {
                    House.b(graphics, nArray3[1] >> 10, nArray3[2] >> 10, 0);
                }
            }
        }
    }

    private static void a(Graphics graphics, int n2, int n3, int n4, int n5, int n6) {
        int n7;
        int n8;
        Graphics graphics2;
        if (n6 < 0) {
            graphics.setColor(House.a(0xAAAACC, 512 + dg / 2, true));
            graphics.drawLine(n2, n3, n4 + n2, n5 + n3);
        }
        if (n6 < 2) {
            graphics.setColor(House.a(0xAAAACC, 768 + dg / 4, true));
            graphics2 = graphics;
            n8 = n2;
            n7 = n3;
        } else {
            graphics.setColor(0xAAAACC);
            graphics.drawLine(n2, n3, n4 + n2, n5 + n3);
            graphics.setColor(0xFFFFFF);
            graphics2 = graphics;
            n8 = n4 + n2;
            n7 = n5 + n3;
        }
        graphics2.drawLine(n8, n7, n4 + n2, n5 + n3);
    }

    private static void a(Graphics graphics, int n2, int n3, int n4) {
        if (n4 > 1) {
            graphics.setColor(0xDDDDFF);
            graphics.fillRect(n2 + 1, n3 + 1, n4 - 1, n4 - 1);
            graphics.drawLine(n2, n3, n2, n3);
            graphics.drawLine(n2 + n4, n3, n2 + n4, n3);
            graphics.drawLine(n2, n3 + n4, n2, n3 + n4);
            graphics.drawLine(n2 + n4, n3 + n4, n2 + n4, n3 + n4);
            return;
        }
        graphics.setColor(0xAAAADD);
        graphics.fillRect(n2, n3, n4 + 1, n4 + 1);
    }

    private static void b(Graphics graphics, int n2, int n3, int n4) {
        int[] nArray = new int[]{512, 256, 128, 64, 32, 16, 8, 4, 2, 1};
        int[] nArray2 = new int[]{6885390, 12152341, 0xDDDD20, 0xEEEE30, 0xFFFF30, 0xFFFF80, 0xFFFFFF, 0xFFFFFF, 0xFFFFFF, 0xFFFFFF};
        House.i(10);
        int n5 = 4 * n4 + 4;
        int n6 = 4 * n4 + 4;
        for (int i2 = 0; i2 < 8; ++i2) {
            int n7 = House.i(n5);
            int n8 = House.i(n6);
            graphics.setColor(nArray2[i2]);
            graphics.fillRect(n2 + n7, n3 + n8, n4 + 1, n4 + 1);
        }
    }

    private static void E() {
        for (int i2 = 0; i2 < 9; ++i2) {
            int[] nArray = dB[i2];
            int n2 = nArray[0];
            if (n2 != 0) {
                int[] nArray2 = dB[i2];
                nArray2[1] = nArray2[1] + dA[3][n2];
                if (dB[i2][1] <= bd + dz[n2 - 1] && dB[i2][1] >= -bd - dz[n2 - 1] && 3 * aW / 4 - dB[i2][2] <= be + dz[n2 - 1]) continue;
                House.dB[i2][0] = 0;
                House.dB[i2][3] = cg + House.i(2000);
                if (dy[n2] < 0) continue;
                int n3 = n2;
                dy[n3] = dy[n3] + 1;
                continue;
            }
            if (nArray[3] >= cg) continue;
            House.x(i2);
        }
    }

    private static void x(int n2) {
        int n3;
        block9: {
            int n4;
            int n5;
            block6: {
                int n6;
                int n7;
                int[] nArray;
                block8: {
                    int n8;
                    int[] nArray2;
                    block7: {
                        block5: {
                            n3 = 0;
                            for (int i2 = 0; i2 <= 28; ++i2) {
                                if (cp < dA[0][i2] || cp >= dA[1][i2] || dy[i2] <= 0 && dy[i2] != -1 || House.i(100) >= dA[2][i2]) continue;
                                n3 = i2;
                                break;
                            }
                            if (n3 == 0) {
                                House.dB[n2][0] = n3;
                                House.dB[n2][3] = cg + 1000 + House.i(2500);
                                return;
                            }
                            int n9 = n3;
                            dy[n9] = dy[n9] - 1;
                            if (dA[3][n3] != 0 && House.i(2) != 0) break block5;
                            House.dB[n2][1] = House.i(bd);
                            nArray = dB[n2];
                            n7 = 2;
                            n5 = 3 * aW / 4 + dz[n3 - 1];
                            n4 = 512;
                            break block6;
                        }
                        if (dA[3][n3] <= 0) break block7;
                        nArray2 = dB[n2];
                        n8 = 1;
                        n6 = 0 - dz[n3 - 1];
                        break block8;
                    }
                    if (dA[3][n3] >= 0) break block9;
                    nArray2 = dB[n2];
                    n8 = 1;
                    n6 = bd + dz[n3 - 1];
                }
                nArray2[n8] = n6;
                nArray = dB[n2];
                n7 = 2;
                n5 = 3 * aW / 4 - (be >> 1) - 512;
                n4 = 1024;
            }
            nArray[n7] = n5 + House.i(n4);
        }
        House.dB[n2][0] = n3;
    }

    private static void e(Graphics graphics) {
        int n2 = 3 * aW / 4;
        for (int i2 = 0; i2 < 9; ++i2) {
            int n3;
            int n4;
            int[] nArray = dB[i2];
            int n5 = nArray[0];
            if (n5 == 0) continue;
            int n6 = aT + 32 * (nArray[1] - aV) >> 8;
            int n7 = aU - 32 * (nArray[2] - n2) >> 8;
            if (n5 == 13) {
                graphics.setColor(255, 255, 255);
                graphics.drawLine(n6, n7, n6, n7);
                continue;
            }
            if (n5 == 6 || n5 == 12) {
                n4 = ce[n5 - 1].getWidth() >> 1;
                n3 = ce[n5 - 1].getHeight();
                House.a(graphics, n6 - (n4 >> 1), n7 - (n3 >> 1), n4, n3);
                graphics.drawImage(ce[n5 - 1], n6 - (n4 >> 1) - cg / 400 % 2 * n4, n7 - (n3 >> 1), 20);
                House.a(graphics, 0, 0, E, F);
                continue;
            }
            if (n5 == 28) {
                n4 = ce[n5 - 1].getWidth();
                n3 = ce[n5 - 1].getHeight() >> 1;
                House.a(graphics, n6 - (n4 >> 1), n7 - (n3 >> 1), n4, n3);
                graphics.drawImage(ce[n5 - 1], n6 - (n4 >> 1), n7 - (n3 >> 1) - cg / 400 % 2 * n3, 20);
                House.a(graphics, 0, 0, E, F);
                continue;
            }
            graphics.drawImage(ce[n5 - 1], n6, n7, 3);
        }
    }

    private static void a(Graphics graphics, int n2, boolean bl, boolean bl2) {
        int n3 = 32 * (2 * n2 / 3 % cd) >> 8;
        int n4 = 2 * n2 / 3 / cd;
        if (n4 != cp) {
            int n5;
            int[] nArray;
            cp = n4;
            if (bl) {
                bK = bO[1 + n4 % 3];
                nArray = bO;
                n5 = 1 + (n4 + 1) % 3;
            } else {
                bK = bO[Math.min(cp, Math.max(9, 9 + (cp - 9) % 8))];
                nArray = bO;
                n5 = Math.min(cp + 1, Math.max(9, 9 + (cp + 1 - 9) % 8));
            }
            bL = nArray[n5];
            bM = (((bK & 0xFFFF0000) >> 16) + ((bL & 0xFFFF0000) >> 16) >> 1 << 16) + (((bK & 0xFF00FF00) >> 8) + ((bL & 0xFF00FF00) >> 8) >> 1 << 8) + ((bK & 0xFF0000FF) + (bL & 0xFF0000FF) >> 1);
            bN = (E >> 2) + House.i(E >> 1);
        }
        if (n3 < F) {
            graphics.setColor(House.a(bK, dg + dk, bl2));
            graphics.fillRect(0, n3, E, F - n3);
        }
        if (n3 > 0) {
            graphics.setColor(House.a(bL, dg + dk, bl2));
            graphics.fillRect(0, 0, E, n3);
        }
        graphics.setColor(House.a(bM, dg + dk, bl2));
        graphics.fillRect(0, n3 - 7, bN, 7);
        graphics.fillRect(bN, n3 - 1, E - bN, 7);
        graphics.fillRect(bN - 24, n3 - 2, 48, 3);
        graphics.fillRect(bN - 18, n3 - 3, 36, 5);
        graphics.fillRect(bN - 16, n3 - 5, 32, 9);
        graphics.fillRect(bN - 15, n3 - 6, 30, 11);
        graphics.fillRect(bN - 13, n3 - 7, 26, 13);
    }

    private static int F() {
        int n2 = -1;
        do {
            if (aA[0] < bj[dD]) {
                dD = Math.max(0, dD - 1);
            }
            if (aA[0] >= bj[dD] + 256 || aA[0] <= bj[dD] - 256 || az[0] >= bi[dD] + 256 || az[0] <= bi[dD] - 256) {
                return n2;
            }
            n2 = dD--;
        } while (dD >= 0);
        return n2;
    }

    private static boolean G() {
        block21: {
            int n2;
            int n3;
            int n4;
            block22: {
                block26: {
                    block25: {
                        block24: {
                            block23: {
                                n4 = House.F();
                                if (bk == 1 && dD != 4 && n4 != 4) {
                                    bq = 0;
                                    House.aw[0] = 3;
                                    House.A(1);
                                    return false;
                                }
                                if (n4 == -1) break block21;
                                aE = cg;
                                n3 = az[0] - bi[n4];
                                n2 = Math.abs(n3);
                                if (bs == 0) {
                                    dE = cg;
                                    cN = cg;
                                    c.a(800);
                                    House.aw[0] = 4;
                                    House.ax[0] = 0;
                                    bo = n3;
                                    bn = n3;
                                    bm = n3;
                                    House.z(1);
                                    return true;
                                }
                                if (n4 != Math.min(4, bs - 1)) break block22;
                                House.r(n3);
                                if (n3 <= 127 && n3 >= -127) break block23;
                                if (bA > 0) {
                                    House.H();
                                }
                                if (bk == 1) {
                                    bq = 0;
                                    House.aw[0] = 3;
                                    House.A(1);
                                    return false;
                                }
                                House.aw[0] = 5;
                                int n5 = n3 / Math.abs(n3);
                                House.d(n5, -1);
                                House.aB[0] = n5 * 500;
                                House.aD[0] = aA[0];
                                House.ay[0] = -n5 * 45;
                                House.cH[0] = (1 - House.i(2) * 2) * 60;
                                aE = cg;
                                House.aC[0] = 50;
                                break block21;
                            }
                            House.aw[0] = 4;
                            dE = cg;
                            if (bz != 0) break block24;
                            bB = 0;
                            break block25;
                        }
                        if (bA <= 0) break block26;
                    }
                    ++bz;
                }
                if (bz > 1) {
                    bC = Math.max(bC, bz);
                }
                bm += n3;
                if (n2 < 25) {
                    if (cj[2] == 0 && !i && !j) {
                        if (e == 5) {
                            i = true;
                        } else if (e == 6) {
                            j = true;
                        }
                        House.a(g.d(35), null, null);
                        f = 8;
                    }
                    House.aF[House.bs % 20] = 0;
                    if (bk != 1) {
                        bA = 6000;
                    }
                    House.c(4, bs + 1);
                    ch = cg;
                } else {
                    House.aF[House.bs % 20] = (byte)n3;
                    House.c(n2 < 50 ? 3 : (n2 < 80 ? 2 : 1), bs + 1);
                }
                for (int i2 = 1; i2 < 5; ++i2) {
                    House.cF[i2 - 1] = cF[i2];
                }
                House.cF[n4] = n3 / 4;
                if (House.i(2) == 0) {
                    House.cF[n4] = -cF[n4];
                }
                House.z(1);
                if (bk == 1) {
                    int n6;
                    if (bD) {
                        bB = (128 - n2) * bl / 2;
                        n6 = 2;
                    } else {
                        bB = (128 - n2) / (5 - bl);
                        n6 = 1;
                    }
                    bq = n6;
                    House.y(bB);
                    bA = 0;
                }
                return true;
            }
            int n7 = n3 / n2;
            int n8 = Math.min(4, bs - 1) - n4 + 1;
            House.d(-n7, n8);
            if (bA > 0) {
                House.H();
            }
            House.aw[0] = 5;
            House.aB[0] = n7 * 500;
            House.aD[0] = aA[0];
            House.ay[0] = -n7 * 45;
            aE = cg;
            House.aC[0] = 50;
            return true;
        }
        return false;
    }

    private static void y(int n2) {
        int n3;
        if (bk == 1) {
            n3 = bt + n2;
        } else if (n2 > 0) {
            if (bA > 0) {
                bB += bz * (2 + bs / 10 * 2);
            }
            n3 = bt + (bs / 10 + n2);
        } else {
            n3 = bt - (bs / 10 - n2);
        }
        bt = n3;
    }

    private static void H() {
        bt += bB;
        bz = 0;
        bA = 0;
    }

    /*
     * Unable to fully structure code
     */
    private static void z(int var0) {
        block9: {
            if (var0 < 0) {
                var1_1 = Math.abs(House.aF[(House.bs - 1) % 20]);
                House.y(var1_1 < 25 ? -4 : (var1_1 < 50 ? -3 : (var1_1 < 80 ? -2 : -1)));
            }
            if (var0 > 0 && House.bs > 4) {
                House.bn += House.aF[House.bx % 20];
            } else if (var0 < 0) {
                House.bm -= House.aF[(House.bs - 1) % 20];
            }
            House.bx = Math.max(0, (House.bs += var0) - 5);
            House.by = Math.min(4, House.bs - 1);
            if (var0 < 0) {
                House.bn -= House.aF[House.bx % 20];
            }
            House.dF = 0;
            for (var1_1 = House.bx; var1_1 < House.bs; ++var1_1) {
                House.dF += Math.abs(House.aF[var1_1 % 20]);
            }
            House.dF /= 5;
            House.dF = Math.min(House.bs * House.dF / 20, 100);
            House.bv = Math.min(House.bs / 2 + Math.abs(House.bm) / 20, House.bs * (House.bs / 2 + Math.abs(House.bm) / 20) / 6);
            if (House.e != 5) break block9;
            var1_1 = House.cP;
            var2_2 = House.bl;
            House.cP = House.aS[var2_2] - House.bs * (House.aS[var2_2] - House.aS[var2_2 + 2]) / House.k[House.bl - 1];
            House.cQ = Math.min(House.aQ[var2_2], House.aQ[1] + House.bs * (House.aQ[var2_2] - House.aQ[1]) / (House.bg >> 1));
            House.cR = Math.min(House.aR[var2_2], House.aR[1] + House.bs * (House.aR[var2_2] - House.aR[1]) / (House.bg >> 1));
            v0 = 128;
            v1 = House.bs * 256 / 100;
            ** GOTO lbl40
        }
        var1_1 = House.cP;
        House.cQ = Math.min(House.aQ[House.bl], House.aQ[0] + House.bs * (House.aQ[House.bl] - House.aQ[0]) / 60);
        House.cR = Math.min(House.aR[House.bl], House.aR[0] + House.bs * (House.aR[House.bl] - House.aR[0]) / 60);
        if (House.bs < 100) {
            House.cO = -Math.min(128, House.bs * 256 / 200);
            House.cP = Math.max(House.aS[House.bl + 2], House.aS[0] - House.bs * (House.aS[0] - House.aS[House.bl + 2]) / 100);
        } else {
            House.cP = House.aS[House.bl + 1] - (House.bs - 100) * 100 / 150;
            v0 = 256;
            v1 = 128 + (House.bs - 100) * 256 / 300;
lbl40:
            // 2 sources

            House.cO = -Math.min(v0, v1);
        }
        House.aP = House.aP * House.cP / var1_1;
        if (House.bk != 1 && House.bk != 4) {
            House.o(var0 * 256);
        }
    }

    private static void A(int n2) {
        cN = cg;
        c.a(800);
        bb = n2;
        bc = cg;
        if ((ba -= n2) == 0 && !k.i()) {
            bk = 2;
        }
    }

    private static void d(int n2, int n3) {
        int n4;
        if (n3 != -1) {
            int n5 = by;
            if (n3 > 4) {
                n3 = 4;
            }
            for (int i2 = 0; i2 < n3; ++i2) {
                if (bs == 1) {
                    House.A(1);
                    return;
                }
                House.ay[i2 + 1] = -n2 * 45;
                House.aC[i2 + 1] = 50 + (4 - i2) * 30;
                House.aB[i2 + 1] = n2 * 400 - (4 - i2) * 30;
                House.aw[i2 + 1] = 5;
                House.aA[i2 + 1] = bj[n5];
                House.az[i2 + 1] = bi[n5];
                House.aD[i2 + 1] = aA[i2 + 1];
                House.cH[i2 + 1] = (1 - House.i(2) * 2) * 60;
                House.cG[i2 + 1] = 0;
                House.cl[i2 + 1] = 0;
                House.ax[i2 + 1] = bh[n5];
                House.t(bs);
                House.z(-1);
                --n5;
            }
            if (!cK) {
                House.A(1);
            }
            return;
        }
        int n6 = 20;
        boolean bl = false;
        int n7 = 1;
        int n8 = 0;
        for (int i3 = Math.min(4, bs - 1); i3 > 0 && Math.abs(n4 = bi[i3] - bi[i3 - 1]) > n6; n6 <<= 1, --i3) {
            n8 = n4 / Math.abs(n4);
            Math.min(5 - n7, i3);
            House.ay[n7] = -n8 * 45;
            House.aC[n7] = 50;
            House.aB[n7] = n8 * 400;
            House.aw[n7] = 7;
            House.cl[n7] = ck[n7];
            House.cH[n7] = (1 - House.i(2) * 2) * 60;
            House.cG[n7] = 0;
            ++n7;
        }
        House.A(1);
    }

    protected final void m() {
        boolean bl;
        House house;
        int n2 = this.R;
        int n3 = f.a(3);
        if (n3 == 1) {
            house = this;
            bl = true;
        } else {
            house = this;
            bl = false;
        }
        house.R = bl;
        this.x.a(this.R);
        if (n2 == 0 && this.R) {
            this.x.a(-2147483568, -1);
        }
        if (this.y != null) {
            n2 = f.a(0);
            T = n2 == 1;
            this.y.a(T);
        }
    }

    public final void n() {
        int n2;
        House house;
        int n3;
        this.P = new Command("", 2, 1);
        bT = E / 60;
        bU = Math.max(bT, F - 5 * (o.getHeight() + 2) - 48 >> 1);
        bR = 24;
        bS = E / 30;
        n = false;
        this.O = 0;
        this.w.a(this.P, this.Q);
        if (f.a(12) == 3) {
            if (!q) {
                q = true;
            }
            k.a();
            k.m();
            if (k.d) {
                House.K();
                this.j();
                House.D();
            }
            k.e();
            aZ = f != 7 ? f : (k.d ? 3 : 2);
            f = 7;
            return;
        }
        if (f.a(12) == 4) {
            if (!p) {
                p = true;
            }
            bl = 4;
            bg = k[bl - 1];
            House.K();
            this.h();
            House.D();
            aZ = f != 7 ? f : 1;
            f = 7;
            return;
        }
        e = f.a(12);
        if (e == 5) {
            cJ = true;
            if (q) {
                int n4;
                if (k.f()) {
                    k.d = false;
                }
                if (cx) {
                    cx = false;
                }
                k.a();
                if (bD) {
                    bD = false;
                }
                if (k.n > 0) {
                    k.n = 0;
                }
                if (k.h > 0) {
                    k.h = 0;
                }
                if (k.g > 0) {
                    k.g = 0;
                }
                if (k.a == null || k.r == null || k.b == null) {
                    k.a = new int[75];
                    k.r = new boolean[46];
                    k.b = new int[25];
                }
                for (n4 = 0; n4 < k.a.length; ++n4) {
                    k.a[n4] = 0;
                }
                for (n4 = 0; n4 < k.r.length; ++n4) {
                    k.r[n4] = false;
                }
                k.f = 0;
                k.i = 2;
                k.j = 2;
                k.g = 0;
                k.t = 0;
                k.m = -1;
                k.o = false;
                k.q = true;
                k.k = 0;
                k.l = false;
                k.s = 0;
                k.u = 0;
                k.v = false;
                k.x = -1;
                k.y = -1;
                k.g();
                k.h();
                k.e = 0;
                if (!k.r[0]) {
                    House.a(g.d(36), null, null);
                    k.r[0] = true;
                    k.o = true;
                }
            }
            h = false;
            f = 7;
            n3 = 2;
        } else {
            bl = 4;
            bg = k[bl - 1];
            House.K();
            g = false;
            f = 7;
            n3 = aZ = 1;
        }
        if (e == 6) {
            house = this;
            n2 = 1;
        } else {
            house = this;
            n2 = 3;
        }
        house.c(n2);
    }

    public final void o() {
        switch (this.O) {
            case 1: {
                House.x();
                if (cx) {
                    k.l();
                }
                cp = -1;
                if (this.P != null) {
                    this.w.a(this.P);
                }
                this.z.a(1);
                break;
            }
            case 2: {
                House.x();
                if (cx) {
                    k.l();
                }
                cp = -1;
                if (this.P != null) {
                    this.w.a(this.P);
                }
                if (e == 6) {
                    this.c(1);
                    p = true;
                    House.g();
                } else if (e == 5) {
                    this.c(3);
                    q = true;
                    k.n();
                    House.i();
                }
                this.z.a(2);
                break;
            }
            case 3: {
                f.e(2);
                e = f.b();
            }
        }
        this.O = 0;
    }

    public final void a(Graphics graphics, boolean bl) {
        if (this.O != 0) {
            return;
        }
        if (f == 7) {
            House.g(graphics);
            return;
        }
        graphics.setFont(o);
        if (f == 2) {
            k.a(graphics);
            return;
        }
        House.i(graphics);
        House.b(graphics, false);
        if (bk == 1) {
            House.ax[0] = 888;
        }
        if (bk == 4) {
            House.ax[0] = 999;
        }
        this.f(graphics);
        House.b(graphics, true);
        House.h(graphics);
        House.k(graphics);
        if (bs > 5) {
            for (int i2 = 0; i2 < 5; ++i2) {
                if (cg - cm[1][i2] >= 300) continue;
                int n2 = cm[0][i2];
                int n3 = (cg - cm[1][i2]) / 100;
                House.a(graphics, n2 - 11, F - 34, 23, 34);
                graphics.drawImage(an, n2 - 11 - n3 * 23, F - 34, 20);
            }
        }
        House.j(graphics);
        if (f == 4 || f == 6 || f == 5 || f == 8) {
            House.c(graphics);
        }
    }

    private void f(Graphics graphics) {
        int n2;
        block9: {
            d d2;
            block8: {
                block7: {
                    n.a(55.0f);
                    n.a(aV, aW, cI, 0.0f, 0.0f, -1.0f, 0.0f, 1.0f, 0.0f);
                    if (bk == 1 || aw[0] == 3 || bk == 4 && aw[0] != 2) {
                        n.a[0] = aK;
                        n.a[1] = aL + 528;
                        n.a[2] = 0.0f;
                        n.a[3] = 1.0f;
                        n.a(n.a);
                        graphics.setColor(0);
                        n2 = aT + (32 * (aI - aV) >> 8);
                        int n3 = aU - (32 * (aJ - aW) >> 8);
                        int n4 = (int)n.a[0];
                        int n5 = (int)n.a[1];
                        graphics.drawImage(ak, n2 + 4, n3, 40);
                        graphics.drawLine(n2, n3, n4, n5);
                        graphics.drawLine(n2 + 1, n3, n4 + 1, n5);
                    }
                    n.a(graphics);
                    if (bs <= 5) {
                        cC.c();
                        cC.a();
                    }
                    if (bk != 0) break block7;
                    cD.c();
                    cD.a(aK, aL, 0.0f);
                    cD.a((float)aM / 540.0f, 0.0f, 0.0f, 1.0f);
                    d2 = cD;
                    break block8;
                }
                if (bk != 1 && aw[0] != 3 && (bk != 4 || aw[0] == 2)) break block9;
                cE.c();
                cE.a(aK, aL, 0.0f);
                d2 = cE;
            }
            d2.a();
        }
        for (n2 = 0; n2 < 5; ++n2) {
            if (aw[n2] == 4 || aw[n2] == 0) continue;
            House.b(az[n2], aA[n2], 0, ax[n2], cG[n2]);
        }
        for (n2 = 0; n2 < Math.min(bs, 5); ++n2) {
            House.b(bi[n2], bj[n2], cF[n2], -bh[n2], 0);
        }
        n.b();
    }

    private static void b(int n2, int n3, int n4, int n5, int n6) {
        if (n3 < -256) {
            return;
        }
        d d2 = null;
        if (n5 == 888) {
            d2 = bD ? cA : cz;
            n5 = 0;
        } else {
            d d3;
            if (n5 == 999) {
                n5 = 0;
                d3 = cB;
            } else {
                d3 = cy;
            }
            d2 = d3;
        }
        d2.c();
        d2.a(n2, n3, n4);
        d2.a((float)n5 / 360.0f, 0.0f, 0.0f, 1.0f);
        d2.a((float)n6 / 360.0f, 0.0f, 1.0f, 0.0f);
        d2.a();
    }

    private static void g(Graphics graphics) {
        if (cc == 100) {
            return;
        }
        House.a(graphics, 32 * cr >> 8, true, false);
        int n2 = F >> 1;
        int n3 = (E << 1) / 3;
        graphics.drawImage(cw, E >> 1, n2 += cw.getHeight() >> 3, 33);
        graphics.setColor(-15463412);
        graphics.fillRect((E >> 1) - (n3 >> 1) + 1, (n2 += cw.getHeight() >> 3) + 1, n3, 10);
        graphics.setColor(-8556946);
        graphics.fillRect((E >> 1) - (n3 >> 1), n2, n3, 10);
        graphics.setColor(-1);
        graphics.fillRect((E >> 1) - (n3 >> 1) + 1, n2 + 1, n3 - 2, 8);
        graphics.setColor(-14475756);
        graphics.fillRect((E >> 1) - (n3 >> 1) + 2, n2 + 2, n3 - 4, 6);
        graphics.setColor(-4980736);
        graphics.fillRect((E >> 1) - (n3 >> 1) + 2, n2 + 2, cc * (n3 - 4) / 100, 6);
        graphics.setColor(-9895936);
        graphics.fillRect((E >> 1) - (n3 >> 1) + 3, n2 + 3, cc * (n3 - 4) / 100 - 1, 5);
        graphics.setColor(-487168);
        graphics.fillRect((E >> 1) - (n3 >> 1) + 3, n2 + 3, cc * (n3 - 4) / 100 - 2, 1);
        graphics.setColor(-510464);
        graphics.fillRect((E >> 1) - (n3 >> 1) + 3, n2 + 4, cc * (n3 - 4) / 100 - 2, 3);
    }

    private static void h(Graphics graphics) {
        int n2 = cg - ch;
        if (n2 < 600) {
            int n3 = 0;
            int n4 = 48;
            int n5 = 32;
            int n6 = 0;
            int n7 = aT + 32 * (bi[by] - aV) / 256;
            int n8 = aU - 32 * (bj[by] - aW) / 256;
            if (n2 < 30) {
                graphics.setColor(0xFFFFFF);
            } else if (n2 < 200) {
                graphics.setColor(255, 255 - (n2 >> 2), 0);
                int n9 = 48 - n2 * 32 / 200;
                n3 = Math.max(2, 6 - n2 * 6 / 200);
                graphics.fillRect(n7 - (n9 >> 1), n8 + (32 - n3 >> 1), n9, n3);
                n4 = 16 + n2 * 32 / 200;
                n5 = 16 + n2 * 32 / 400;
                graphics.drawLine(n7 + 16, n8 + 16, n7 + n4, n8 + n5);
                graphics.drawLine(n7 - 16, n8 + 16, n7 - n4, n8 + n5);
                graphics.drawLine(n7 - 16, n8 - 16, n7 - n5, n8 - n5);
            } else {
                n6 = n2 / 50 % 3;
            }
            House.a(graphics, n7 + n4 - 6, n8 + n5 - 6, 13, 13);
            graphics.drawImage(ai, n7 + n4 - 6 - n6 * 13, n8 - 6 + n5, 20);
            House.a(graphics, n7 - n4 - 6, n8 + n5 - 6, 13, 13);
            graphics.drawImage(ai, n7 - n4 - 6 - n6 * 13, n8 - 6 + n5, 20);
            House.a(graphics, n7 - n4 - 6, n8 - n4 - 6, 13, 13);
            graphics.drawImage(ai, n7 - n4 - 6 - n6 * 13, n8 - 6 - n4, 20);
        }
    }

    private static void i(Graphics graphics) {
        int n2;
        int n3 = 0;
        n.a(aV, aW, cI, 0.0f, 0.0f, -1.0f, 0.0f, 1.0f, 0.0f);
        n.a[0] = 0.0f;
        n.a[1] = -19.0f;
        n.a[2] = -80.0f;
        n.a[3] = 1.0f;
        n.a(n.a);
        n3 = (int)n.a[1] - ao + 9;
        House.a(graphics, aW, false, true);
        House.l(graphics);
        House.a(graphics, n3);
        House.e(graphics);
        if (n3 - as < F) {
            graphics.drawImage(ah, (E >> 1) + (ap >> 1), n3 - as + 9, 17);
        }
        if (n3 < F) {
            n2 = (E >> 1) - (ap >> 1);
            Graphics graphics2 = graphics;
            Image image = ae;
            while (true) {
                graphics2.drawImage(image, n2, n3, 20);
                if ((n2 -= ar) <= 0 - ar) break;
                graphics2 = graphics;
                image = af;
            }
            int n4 = E >> 1;
            int n5 = ap >> 1;
            while ((n2 = n4 + n5) < E) {
                graphics.drawImage(ag, n2, n3, 20);
                n4 = n2;
                n5 = aq;
            }
        }
        if ((n2 = n3 + ao) < F) {
            graphics.setColor(4602900);
            graphics.fillRect(0, n2, E, 2);
            graphics.setColor(1972495);
            graphics.fillRect(0, n2 + 2, E, F - 2 - n2);
        }
    }

    private static void j(Graphics graphics) {
        block23: {
            boolean bl;
            int n2;
            int n3;
            int n4;
            int n5;
            Graphics graphics2;
            block24: {
                block22: {
                    int n6;
                    int n7;
                    House.a(graphics, cn + (cn >> 1) + 14 + 4, F - co - 72, 11, 72);
                    for (n7 = 0; n7 <= 3; ++n7) {
                        block21: {
                            int n8;
                            block20: {
                                block19: {
                                    n6 = (House.bl - 1) * 2;
                                    if (n7 <= ba) break block19;
                                    n8 = cg - bc < 100 && n7 <= ba + bb ? (House.bl - 1) * 2 + 1 : 8;
                                    break block20;
                                }
                                if (ba != 1 || cg / 500 % 2 != 0) break block21;
                                n8 = 9;
                            }
                            n6 = n8;
                        }
                        graphics.drawImage(X, cn + (cn >> 1) + 14 - n6 * 11 + 4, F - co - n7 * 12, 20);
                    }
                    if (bs > 0) {
                        House.a(graphics, bt, E - cn, F - co - 2 - 12, 5, false);
                        House.a(graphics, E - cn - 28 - 3 - 11, F - co - 2 - 19, 11, 19);
                        graphics.drawImage(V, E - cn - 28 - 3 - 11, F - co - 2 - 19, 20);
                    }
                    if (e == 5) {
                        House.a(graphics, cn - 3, F - co - 21 - 3 * bg, 20, 21);
                        n7 = House.bl - 1;
                        if (bk == 1 && cg / 500 % 2 == 0) {
                            n7 = 4;
                        }
                        graphics.drawImage(U, cn - 3 - n7 * 20, F - co - 21 - 3 * bg, 20);
                        for (n6 = 0; n6 < Math.min(bs, bg - 1); ++n6) {
                            House.a(graphics, cn, F - co - 2 - (n6 + 1) * 3, 14, 3);
                            graphics.drawImage(V, cn + 2, F - co - 2 - 20 - (n6 + 1) * 3 - (House.bl - 1) * 3, 20);
                        }
                        House.a(graphics, cn - 1, F - co - 2, 14, 2);
                        graphics.drawImage(V, cn + 2 - 1, F - co - 2 - 28 - 1, 20);
                        House.a(graphics, 0, 0, E, F);
                        graphics.setColor(4725760);
                        graphics.drawLine(cn - 1, F - co - 2 - 3 * (bg - 1), cn - 1, F - co - 2);
                        graphics.drawLine(cn + 14, F - co - 2 - 3 * (bg - 1), cn + 14, F - co - 2);
                        graphics.setColor(0xFFFF00);
                        graphics.drawLine(cn, F - co - 2 - 3 * (bg - 1), cn, F - co - 2);
                        graphics.drawLine(cn + 14 - 1, F - co - 2 - 3 * (bg - 1), cn + 14 - 1, F - co - 2);
                        graphics.setColor(2301460);
                        graphics.fillRect(cn + 1, F - co - 2 - 3 * (bg - 1), 12, 3 * (bg - bs - 1));
                        if (cg - dE < 100 && bk != 2) {
                            graphics.setColor(0xFFFF00);
                            graphics.fillRect(cn + 1, F - co - 2 - 3 * bs, 12, 3);
                        }
                    } else {
                        House.a(graphics, 0, 0, E, F);
                        graphics.drawImage(W, cn - 9, F - co - 50, 20);
                        House.b(graphics, bs, cn - 9 + 23, F - co - 50 + 37, 3, false);
                    }
                    House.a(graphics, 0, 0, E, F);
                    if (bA <= 0) break block22;
                    graphics.setColor(107, 26, 0);
                    graphics.drawRect((E >> 1) - (E >> 2) - 2 - 1, co - 1, (E >> 1) + 4 + 1, 9);
                    graphics.setColor(252, 255, 0);
                    graphics.drawRect((E >> 1) - (E >> 2) - 2, co, (E >> 1) + 4 - 1, 7);
                    if (bA > 5850) {
                        graphics.setColor(255, 255, 255);
                    }
                    graphics.fillRect((E >> 1) - (E >> 2), co + 2, bA * (E >> 1) / 6000, 4);
                    House.a(graphics, (E >> 1) - (E >> 2) - 11, co + -7, 22, 22);
                    graphics.drawImage(al, (E >> 1) - (E >> 2) - 11 - cg / 80 % 4 * 22, co + -7, 20);
                    if (aw[0] == 1 || aw[0] == 2) {
                        n7 = aT + (32 * (az[0] - aV) >> 8);
                        n6 = aU - (32 * (aA[0] - aW) >> 8);
                        House.a(graphics, n7 - 22, n6 - 22, 44, 44);
                        graphics.drawImage(am, n7 - 22 - cg / 100 % 3 * 44, n6 - 22, 20);
                    }
                    if (bz <= 0) break block23;
                    for (n7 = by; n7 > Math.max(0, by - bz); --n7) {
                        n6 = aT + (32 * (bi[n7] - aV) >> 8);
                        int n9 = aU - (32 * (bj[n7] - aW) >> 8);
                        House.a(graphics, n6 - 22, n9 - 22, 44, 44);
                        graphics.drawImage(am, n6 - 22 - (cg / 100 + n7) % 3 * 44, n9 - 22, 20);
                    }
                    if (bz <= 1) break block23;
                    House.a(graphics, (E >> 1) + (E >> 2) + 5, co, 7, 12);
                    graphics.drawImage(Z, (E >> 1) + (E >> 2) + 5 - 91, co - 2, 20);
                    n7 = 1;
                    if (bz > 9) {
                        n7 = 2;
                    }
                    graphics2 = graphics;
                    n5 = bz;
                    n4 = (E >> 1) + (E >> 2) + 10 + 2 + n7 * 7;
                    n3 = co - 2;
                    n2 = n7;
                    bl = false;
                    break block24;
                }
                if (bB == 0 || bA <= -2000 || -bA / 100 % 2 != 0) break block23;
                graphics2 = graphics;
                n5 = bB;
                n4 = (E >> 1) + 14;
                n3 = co;
                n2 = 3;
                bl = true;
            }
            House.a(graphics2, n5, n4, n3, n2, bl);
        }
    }

    private static void a(Graphics graphics, int n2, int n3, int n4, int n5, boolean bl) {
        int n6 = n3 - 6;
        for (int i2 = 0; n2 > 0 || i2 < n5; ++i2) {
            House.a(graphics, n6, n4, 7, 12);
            int n7 = n2 % 10;
            n2 /= 10;
            graphics.drawImage(Z, n6 - n7 * 7, n4, 20);
            n6 -= 6;
        }
        if (bl) {
            House.a(graphics, n6, n4, 7, 12);
            graphics.drawImage(Z, n6 - 70, n4, 20);
        }
    }

    private static void b(Graphics graphics, int n2, int n3, int n4, int n5, boolean bl) {
        int n6 = n3 - 6;
        for (int i2 = 0; n2 > 0 || i2 < n5; ++i2) {
            House.a(graphics, n6, n4, 7, 9);
            int n7 = n2 % 10;
            n2 /= 10;
            graphics.drawImage(Y, n6 - n7 * 7, n4, 20);
            n6 -= 6;
        }
        if (bl) {
            House.a(graphics, n6, n4, 7, 9);
            graphics.drawImage(Y, n6 - 70, n4, 20);
        }
    }

    private static void k(Graphics graphics) {
        for (int i2 = 0; i2 < 8; ++i2) {
            int n2 = bE[0][i2];
            if (n2 == 0) continue;
            int n3 = aT + (32 * (bE[7][i2] - aV) >> 8) - 10;
            int n4 = aU - (32 * (bE[8][i2] - aW) >> 8) - 14;
            House.b(graphics, n3, n4, bE[3][i2], bE[6][i2], bE[10][i2]);
        }
    }

    private static void b(Graphics graphics, int n2, int n3, int n4, int n5, int n6) {
        int n7;
        int n8;
        Image image;
        Graphics graphics2;
        House.a(graphics, n2, n3, 21, 28);
        Image image2 = null;
        Image image3 = image2 = n6 == 1 ? aa : ab;
        if (n5 < 0) {
            DirectUtils.getDirectGraphics((Graphics)graphics).drawImage(image2, n2 - (9 - n4) * 21, n3, 20, 8192);
            return;
        }
        if (n5 < 0) {
            n4 = 7 - n4;
            graphics2 = graphics;
            image = image2;
            n8 = n2 - n4 * 21;
            n7 = n3 - 28;
        } else {
            graphics2 = graphics;
            image = image2;
            n8 = n2 - n4 * 21;
            n7 = n3;
        }
        graphics2.drawImage(image, n8, n7, 20);
    }

    public final void b(int n2, int n3) {
        if (f == 2) {
            k.a(n2, n3);
            return;
        }
        if (n2 == 35 && k.i()) {
            bk = 2;
        }
        if (this.I == -1) {
            if (f == 7) {
                return;
            }
            int n4 = House.e(n2, n3);
            if (n4 == 0) {
                at = true;
                if (f == 5 || f == 6) {
                    cL = true;
                    return;
                }
            } else {
                if (n4 == 1) {
                    au = true;
                    return;
                }
                if (n4 == 2) {
                    av = true;
                    return;
                }
            }
        } else {
            this.K = true;
        }
    }

    public final void f(int n2) {
        super.f(n2);
    }

    public final void a(Command command) {
        if (command == this.P) {
            if (f == 7) {
                n = true;
            }
            if (!cL) {
                this.O = 2;
            }
            this.R = false;
        }
    }

    public final int[][] p() {
        return a;
    }

    public final String g(int n2) {
        return "" + n2;
    }

    private static void I() {
        at = false;
        au = false;
        av = false;
    }

    private void J() {
        boolean bl = false;
        if (at) {
            if ((f == 4 || f == 5 || f == 6 || f == 8) && House.l(0)) {
                bl = true;
            } else if ((f == 1 || f == 3) && aw[0] == 1 && aW == aX) {
                House.aw[0] = 2;
                House.aD[0] = aL;
                House.ay[0] = 0;
                aE = cg;
                House.I();
            }
        } else if (av) {
            if ((f == 4 || f == 5 || f == 6 || f == 8) && House.l(1)) {
                bl = true;
            }
        } else if (au) {
            House.l(-1);
        }
        if (bl) {
            if (f == 4) {
                int n2;
                int[] nArray;
                if (e == 5) {
                    nArray = cj;
                    n2 = 0;
                } else {
                    nArray = cj;
                    n2 = 1;
                }
                nArray[n2] = 1;
                this.e();
                f = 1;
            } else if (f == 5) {
                if (h) {
                    h = false;
                }
                if (g) {
                    g = false;
                }
                this.a(false);
                if (e == 6) {
                    this.b(1);
                }
            } else if (f == 6) {
                if (h) {
                    h = false;
                }
                if (g) {
                    g = false;
                }
                if (e == 5) {
                    k.a(House.bl, bt, bq);
                    f = 7;
                    aZ = 2;
                } else {
                    this.R = false;
                    this.O = 3;
                    House.g();
                }
                if (e == 6) {
                    this.b(1);
                }
            } else if (f == 8) {
                f = 1;
                House.cj[2] = 1;
                this.e();
                if (e == 5) {
                    i = false;
                } else if (e == 6) {
                    j = false;
                }
            }
        }
        House.I();
    }

    private static int e(int n2, int n3) {
        int n4;
        block11: {
            int n5;
            block9: {
                block10: {
                    block8: {
                        int n6;
                        n4 = -1;
                        if (n2 == 53) {
                            n6 = 0;
                        } else if (n2 == 56) {
                            n6 = 2;
                        } else if (n2 == 50) {
                            n6 = n4 = 1;
                        }
                        if (n3 != 8) break block8;
                        n5 = 0;
                        break block9;
                    }
                    if (n3 != 6) break block10;
                    n5 = 2;
                    break block9;
                }
                if (n3 != 1) break block11;
                n5 = 1;
            }
            n4 = n5;
        }
        return n4;
    }

    protected final void h(int n2) {
        int n3;
        int n4;
        int n5;
        int n6;
        if (cu == null) {
            cu = new int[40];
            for (n6 = 0; n6 < cu.length / 5; ++n6) {
                House.cu[n6 * 5 + 1] = be;
            }
        }
        if (cs == null) {
            cs = new int[18];
            for (n6 = 0; n6 < cs.length / 6; ++n6) {
                House.cs[n6 * 6 + 1] = be;
            }
        }
        if (ce[3] == null) {
            House.ce[3] = g.c(45);
        }
        if (cv == null) {
            cv = new int[20];
            for (n6 = 0; n6 < cv.length / 5; ++n6) {
                House.cv[n6 * 5 + 1] = be;
            }
        }
        if (n2 > 150) {
            n2 = 150;
        }
        if ((cq += n2) < 25) {
            return;
        }
        n2 = cq;
        cq = 0;
        cr += n2 >> 1;
        for (int i2 = 0; i2 < cu.length / 5; ++i2) {
            n5 = cu[i2 * 5 + 2];
            n4 = cu[i2 * 5 + 3];
            int n7 = i2 * 5 + 0;
            cu[n7] = cu[n7] + (n5 * n2 >> 6);
            int n8 = i2 * 5 + 1;
            cu[n8] = cu[n8] + (n4 * n2 >> 6);
            if (cu[i2 * 5 + 1] < be) continue;
            House.cu[i2 * 5 + 0] = -(ac.getWidth() >> 1 << 8) / 32 + House.i(bd);
            House.cu[i2 * 5 + 1] = -(ac.getHeight() << 8) / 32 - House.i(be);
            House.cu[i2 * 5 + 4] = n3 = House.i(2);
            House.cu[i2 * 5 + 2] = 0 + n3 * 0;
            House.cu[i2 * 5 + 3] = 6 + n3 * 3;
        }
        if ((ct -= n2) < 0) {
            ct = 300;
            for (n5 = 0; n5 < cs.length / 6; ++n5) {
                int n9 = n5 * 6 + 2;
                int n10 = cs[n9] + 1;
                cs[n9] = n10;
                House.cs[n5 * 6 + 2] = n10 % 8;
            }
        }
        for (n5 = 0; n5 < cs.length / 6; ++n5) {
            n4 = cs[n5 * 6 + 3];
            n3 = cs[n5 * 6 + 4];
            int n11 = n5 * 6 + 0;
            cs[n11] = cs[n11] + (n4 * n2 >> 6);
            int n12 = n5 * 6 + 1;
            cs[n12] = cs[n12] + (n3 * n2 >> 6);
            if (cs[n5 * 6 + 1] < be) continue;
            House.cs[n5 * 6 + 0] = House.i(bd);
            House.cs[n5 * 6 + 1] = -224 - House.i(be);
            House.cs[n5 * 6 + 2] = House.i(8);
            House.cs[n5 * 6 + 3] = House.i(16) - 8;
            House.cs[n5 * 6 + 4] = 10 + House.i(10);
            House.cs[n5 * 6 + 5] = House.i(2);
        }
        for (int i3 = 0; i3 < cv.length / 5; ++i3) {
            int n13 = cv[i3 * 5 + 2];
            int n14 = cv[i3 * 5 + 3];
            int n15 = i3 * 5 + 0;
            cv[n15] = cv[n15] + (n13 * n2 >> 6);
            int n16 = i3 * 5 + 1;
            cv[n16] = cv[n16] + (n14 * n2 >> 6);
            if (cv[i3 * 5 + 1] < be) continue;
            House.cv[i3 * 5 + 0] = -(ce[3].getWidth() >> 1 << 8) / 32 + House.i(bd) - bd;
            House.cv[i3 * 5 + 1] = -(ce[3].getHeight() << 8) / 32 - House.i(be);
            int n17 = House.i(2);
            House.cv[i3 * 5 + 2] = 6 + n17 * 6;
            House.cv[i3 * 5 + 3] = 6 + n17 * 3;
        }
        f.c = true;
    }

    protected final void b(Graphics graphics) {
        int n2;
        int n3;
        int n4;
        if (ce[3] == null) {
            House.ce[3] = g.c(45);
        }
        if (cv == null) {
            cv = new int[20];
            for (n4 = 0; n4 < cv.length / 5; ++n4) {
                House.cv[n4 * 5 + 1] = be;
            }
        }
        House.a(graphics, 32 * cr >> 8, true, false);
        for (n4 = 0; n4 < cu.length / 5; ++n4) {
            if (cu[n4 * 5 + 4] != 0) continue;
            n3 = 32 * cu[n4 * 5 + 0] >> 8;
            n2 = 32 * cu[n4 * 5 + 1] >> 8;
            House.a(graphics, n3, n2, ad.getWidth(), ad.getHeight());
            graphics.drawImage(ad, n3, n2, 20);
        }
        for (n4 = 0; n4 < cu.length / 5; ++n4) {
            if (cu[n4 * 5 + 4] != 1) continue;
            n3 = 32 * cu[n4 * 5 + 0] >> 8;
            n2 = 32 * cu[n4 * 5 + 1] >> 8;
            House.a(graphics, n3, n2, ac.getWidth(), ac.getHeight());
            graphics.drawImage(ac, n3, n2, 20);
        }
        for (n4 = 0; n4 < cs.length / 6; ++n4) {
            n3 = 32 * cs[n4 * 6 + 0] >> 8;
            n2 = 32 * cs[n4 * 6 + 1] >> 8;
            int n5 = cs[n4 * 6 + 2] + 1;
            if (n5 > 5) {
                n5 = 5 - (n5 - 5);
            }
            int n6 = 1;
            if (cs[n4 * 6 + 3] < 0) {
                n6 = -1;
            }
            int n7 = cs[n4 * 6 + 5];
            House.b(graphics, n3, n2, n5, n6, n7);
        }
        for (n4 = 0; n4 < cv.length / 5; ++n4) {
            n3 = 32 * cv[n4 * 5 + 0] >> 8;
            n2 = F - 32 * cv[n4 * 5 + 1] >> 8;
            House.a(graphics, n3, n2, ce[3].getWidth(), ce[3].getHeight());
            graphics.drawImage(ce[3], n3, n2, 20);
            House.a(graphics, 0, 0, E, F);
        }
    }

    private static void K() {
        aw = new int[5];
        ax = new int[5];
        ay = new int[5];
        az = new int[5];
        aA = new int[5];
        aB = new int[5];
        aC = new int[5];
        aD = new int[5];
        cg = 0;
        House.bj[0] = -256;
        aF = new byte[20];
        bs = 0;
        bo = 0;
        bp = 0;
        bn = 0;
        aI = 0;
        aJ = 2432;
        bh = new int[5];
        bi = new int[5];
        bj = new int[5];
        aK = 0;
        aV = aI;
        aW = aJ;
        House.aw[0] = 1;
        aH = 1664;
        aX = 512;
        aY = cg + 3000;
        House.aA[0] = aJ - aH;
        aL = aJ - aH;
        cF = new int[5];
        cG = new int[5];
        cH = new int[5];
        br = 0;
        bm = 0;
        bv = 0;
        bw = 0;
        cg = 0;
        bt = 0;
        bA = -2000;
        ba = 3;
        bq = 0;
        dD = 1;
        bE = new int[11][8];
        aP = 2000;
        cP = aS[bl];
        cQ = 128;
        cR = 64;
        cO = 0;
        ch = cg - 600;
        cp = -1;
        dE = cg - 100;
        House.L();
        dI = 0;
        bB = 0;
        bk = 4;
        bC = 0;
        cN = cg - 800;
        House.I();
        cX = cU >= House.i(1024);
        cY = cV >= House.i(1024);
        cZ = 1024 >= House.i(1024);
        da = false;
        db = false;
        dq = 0;
        de = false;
        df = false;
        House.C();
        dB = new int[9][6];
        dy = new int[]{8, 3, 2, 1, 1, 8, 2, 8, 1, 1, 4, 4, -1, 8, -1, 1, 5, 4, -1, 5, 2, -1, 1, 1, -1, -1, -1, -1, -1};
        cm = new int[2][5];
    }

    private static void L() {
        dG = new int[12][7];
        int n2 = E / 12;
        for (int i2 = 0; i2 < 12; ++i2) {
            int n3;
            House.dG[i2][1] = n3 = 8 + House.i(8);
            House.dG[i2][0] = i2 * n2 - House.i(n3);
            House.dG[i2][2] = 640 + House.i(256);
            House.dG[i2][3] = 16 + House.i(16);
            House.dG[i2][4] = 1;
            House.dG[i2][5] = dH[House.i(3)];
            House.dG[i2][6] = House.i(3);
        }
    }

    private static void l(Graphics graphics) {
        int n2 = 32 * aW >> 8;
        for (int i2 = 0; i2 < 12; ++i2) {
            int n3;
            int n4;
            int n5;
            int n6;
            Graphics graphics2;
            int[] nArray = dG[i2];
            boolean bl = false;
            if (nArray[4] == 0) continue;
            int n7 = dG[i2][2];
            int n8 = aU - n7 + n2;
            int n9 = n8 + n7;
            if (n8 < 0) {
                n8 = 0;
            } else {
                bl = true;
            }
            if (n8 + n9 > F) {
                n9 = F - n8;
            }
            if (n8 > F + 32) {
                House.dG[i2][4] = 0;
                continue;
            }
            graphics.setColor(House.a(nArray[5], dg, true));
            int n10 = nArray[1];
            if (n8 < F) {
                graphics.fillRect(dG[i2][0], n8, n10, n9);
            }
            if (!bl) continue;
            int n11 = nArray[6];
            if (n11 == 1) {
                graphics.fillRect(dG[i2][0] + (n10 >> 1), n8 - dG[i2][3], 3, dG[i2][3]);
                if ((cg + n7) / 200 % 2 != 0) continue;
                graphics.setColor(0xFF0000);
                graphics2 = graphics;
                n6 = dG[i2][0] + (n10 >> 1);
                n5 = n8 - dG[i2][3];
                n4 = 3;
                n3 = 3;
            } else {
                if (n11 != 2) continue;
                graphics2 = graphics;
                n6 = dG[i2][0] + n10 / 10;
                n5 = n8 - 16;
                n4 = n10 - n10 / 5;
                n3 = 16;
            }
            graphics2.fillRect(n6, n5, n4, n3);
        }
    }

    private static void a(Graphics graphics, int n2) {
        int n3 = n2;
        for (int i2 = dI; i2 < bI.length; ++i2) {
            short s = bH[i2][1];
            int n4 = aU - bH[i2][0] - s + n3;
            if (n4 + s < 0) {
                return;
            }
            if (n4 > F) continue;
            graphics.setColor(House.a(bJ[bI[i2][2]], dg, true));
            graphics.fillRect(0xFF & bI[i2][0], n4, 0xFF & bI[i2][1], (int)s);
        }
    }

    private static void M() {
        int n2 = 0;
        int n3 = 32768;
        long l2 = (long)32768 * 31416L * 2L / 3600000L;
        ci = new int[360];
        for (int i2 = 0; i2 < 360; ++i2) {
            House.ci[i2] = n2;
            n3 = (int)((long)n3 - ((long)n2 * l2 >> 15));
            n2 = (int)((long)n2 + ((long)n3 * l2 >> 15));
        }
    }

    public static int i(int n2) {
        return Math.abs(cf.nextInt() % n2);
    }

    public static int j(int n2) {
        if (n2 < 0) {
            return -ci[Math.abs(n2)];
        }
        return ci[n2];
    }

    public static int k(int n2) {
        return House.j(n2 - 90);
    }

    private static int[] N() {
        int[] nArray = new int[256];
        for (int i2 = 0; i2 < 256; ++i2) {
            int n2 = i2;
            for (int i3 = 0; i3 < 8; ++i3) {
                n2 = (n2 & 1) == 0 ? n2 >>> 1 : 0xEDB88320 ^ n2 >>> 1;
            }
            nArray[i2] = n2;
        }
        return nArray;
    }

    public static String[] a(String string, Font font, int n2) {
        int n3;
        int n4 = 0;
        int n5 = 0;
        int n6 = 0;
        int n7 = string.length();
        Vector<String> vector = new Vector<String>();
        while (n6 < n7) {
            n6 = string.indexOf(10, n4);
            if (n6 == -1) {
                n6 = n7;
            }
            boolean bl = false;
            while (!bl) {
                char c2;
                int n8;
                n5 = n4;
                int n9 = n8 = -1;
                for (n3 = 0; n3 < n2 && n5 < n6; n3 += font.stringWidth("" + c2), ++n5) {
                    c2 = string.charAt(n5);
                    if (c2 != ' ') continue;
                    n9 = n5;
                }
                if (n5 == n6 && n3 <= n2) {
                    bl = true;
                } else {
                    n5 = n8 != -1 ? n8 : --n5;
                }
                vector.addElement(string.substring(n4, n5));
                if (!bl || n5 < n7) {
                    // empty if block
                }
                n4 = ++n5;
            }
        }
        String[] stringArray = new String[vector.size()];
        for (n3 = 0; n3 < stringArray.length; ++n3) {
            stringArray[n3] = new String(((String)vector.elementAt(n3)).trim());
        }
        return stringArray;
    }

    public static void a(String string, String[] stringArray, Image image) {
        House.O();
        m = null;
        if (string == null) {
            return;
        }
        m = House.a(string, o, E - (bT + bS << 1));
        int n2 = m.length;
        bW = o.getHeight() + 2;
        bV = (F - (bU + bR << 1)) / bW;
        bP = n2 / bV;
        if (n2 % bV > 0) {
            ++bP;
        }
        if (stringArray != null) {
            if (n2 - (bP - 1) * bV + stringArray.length > bV) {
                ++bP;
            }
            bY = stringArray;
        }
        if (image != null && F - (bU + bR << 1) < (n2 - (bP - 1) * bV) * bW + (cb = (ca = image).getHeight())) {
            ++bP;
        }
        bX = cg;
    }

    public static void c(Graphics graphics) {
        int n2;
        int n3 = F - (bT + bR << 1);
        int n4 = Math.min(n3, n3 * (cg - bX) / 600);
        House.a(graphics, 0, 0, E, F);
        graphics.setColor(8220270);
        graphics.drawRect(bT, bU + (n3 - n4), E - (bT << 1), F - (bU << 1) - (n3 - n4));
        graphics.setColor(0xEBE1E1);
        graphics.drawRect(bT + 1, bU + 1 + (n3 - n4), E - (bT + 1 << 1), F - (bU + 1 << 1) - (n3 - n4));
        graphics.drawRect(bT + 2, bU + 2 + (n3 - n4), E - (bT + 2 << 1), F - (bU + 2 << 1) - (n3 - n4));
        graphics.setColor(0x915555);
        graphics.drawRect(bT + 3, bU + 3 + (n3 - n4), E - (bT + 3 << 1), F - (bU + 3 << 1) - (n3 - n4));
        graphics.setColor(0xFFFFFF);
        graphics.fillRect(bT + 4, bU + 4 + (n3 - n4), E - (bT + 4 << 1) + 1, F - (bU + 4 << 1) + 1 - (n3 - n4));
        graphics.setColor(1313804);
        graphics.drawRect(E - bT + 1, bU + (n3 - n4) + 1, 0, F - (bU << 1) - (n3 - n4));
        graphics.drawLine(bT + 1, F - bU + 1, E - bT + 1, F - bU + 1);
        House.a(graphics, 0, bU + 4 + (n3 - n4), E, F - (bU + 4 << 1) + 1 - (n3 - n4 + 18));
        for (n2 = 0; n2 < bV; ++n2) {
            if (n2 + bQ * bV >= m.length) continue;
            graphics.drawString(m[n2 + bQ * bV], E >> 1, bU + bR + n2 * bW + (n3 - n4), 17);
        }
        if (House.P() && bY != null) {
            n2 = Math.max(0, m.length - bQ * bV);
            graphics.setColor(16266752);
            graphics.drawRect(bT + bS + 4, bU + bR + (n2 + bZ) * bW + (n3 - n4), E - (bT + 4 + bS << 1), bW);
            for (int i2 = 0; i2 < bY.length; ++i2) {
                graphics.drawString(bY[i2], E >> 1, bU + bR + (n2 + i2) * bW + (n3 - n4), 17);
            }
        } else if (House.P() && ca != null) {
            n2 = Math.max(0, m.length - bQ * bV);
            graphics.drawImage(ca, E >> 1, bU + bR + n2 * bW + (n3 - n4), 17);
        }
        if (cg - bX < 600) {
            return;
        }
        n2 = 1;
        if (House.P()) {
            n2 = 2;
        }
        House.a(graphics, E - 18 >> 1, F - bU - 18 - 4, 18, 18);
        graphics.drawImage(aj, E - 18 >> 1, F - bU - (1 + n2) * 18 - 4, 20);
        if (bQ > 0) {
            House.a(graphics, E - 18 >> 1, bU + 4, 18, 18);
            graphics.drawImage(aj, E - 18 >> 1, bU + 4, 20);
        }
    }

    public static boolean l(int n2) {
        if (cg - bX < 600) {
            return false;
        }
        House.I();
        boolean bl = House.P();
        if (bl && bY != null) {
            if ((bZ = Math.min(bZ + n2, bY.length - 1)) < 0) {
                bQ = Math.max(0, bQ - 1);
                bZ = 0;
            } else if (n2 == 0) {
                House.O();
                return true;
            }
            return false;
        }
        if (n2 == 0) {
            n2 = 1;
        }
        if ((bQ += n2) < 0) {
            bQ = 0;
        } else if (bQ >= bP && bl) {
            House.O();
            return true;
        }
        return false;
    }

    private static void O() {
        bP = 0;
        bQ = 0;
        bX = 0;
        bY = null;
        ca = null;
        cb = 0;
    }

    private static boolean P() {
        return bQ == bP - 1;
    }

    public static Font q() {
        return o;
    }

    public static void a(Graphics graphics, int n2, int n3, int n4, int n5) {
        graphics.setClip(n2, n3, n4, n5);
    }

    static {
        T = true;
        at = false;
        au = false;
        av = false;
        d = 0;
        aw = new int[5];
        ax = new int[5];
        ay = new int[5];
        az = new int[5];
        aA = new int[5];
        aB = new int[5];
        aC = new int[5];
        aD = new int[5];
        aF = new byte[20];
        aH = 1664;
        aM = 0;
        aN = 0;
        aO = 0;
        aP = 0;
        aQ = new int[]{213, 256, 298, 341, 384};
        aR = new int[]{85, 106, 128, 149, 170};
        aS = new int[]{1670, 1700, 1650, 1600, 1550, 1500, 1450};
        g = false;
        h = false;
        i = false;
        j = false;
        bd = 0;
        be = 0;
        k = new int[]{10, 20, 30, 40};
        bh = new int[5];
        bi = new int[5];
        bj = new int[5];
        bm = 0;
        bn = 0;
        bo = 0;
        bp = 0;
        bv = 0;
        bE = new int[8][8];
        bF = new int[11];
        bG = new int[11];
        bO = new int[]{11720434, 10143978, 8436711, 6729700, 5344996, 4225726, 1858454, 802684, 1257578, 3416140, 3615825, 2968395, 4876098, 6768419, 5449523, 8399403, 5315119};
        n = false;
        o = Font.getFont((int)32, (int)0, (int)8);
        cf = new Random();
        cg = 0;
        cj = new int[6];
        ck = new int[]{0, 150, 350, 550, 750};
        cl = new int[5];
        cm = new int[2][5];
        House.N();
        cF = new int[5];
        cG = new int[5];
        cH = new int[5];
        p = false;
        q = false;
        cL = false;
        cN = 0;
        cX = false;
        cY = false;
        cZ = false;
        da = false;
        db = false;
        dc = new int[2][7];
        dd = new int[300][7];
        de = false;
        df = false;
        dg = 0;
        dh = 0;
        di = 0;
        dj = 0;
        dk = 0;
        dl = 0;
        dm = 0;
        dn = 0;
        do = 100;
        dp = 0;
        dq = 0;
        dr = 0;
        ds = 0;
        dt = 0;
        du = 0;
        dv = 0;
        dw = 2;
        dx = 0;
        dz = new int[28];
        dA = new int[][]{{0, 0, 0, 2, 3, 2, 3, 3, 4, 5, 6, 6, 6, 7, 8, 8, 9, 9, 10, 10, 11, 12, 12, 13, 14, 15, 17, 18, 21}, {1, 1, 1, 3, 4, 4, 4, 5, 5, 6, 7, 7, 7, 999, 9, 10, 999, 999, 11, 999, 12, 13, 14, 999, 15, 16, 18, 19, 999}, {0, 30, 30, 20, 20, 40, 60, 60, 30, 30, 50, 50, 10, 50, 100, 20, 40, 50, 100, 30, 100, 100, 30, 10, 100, 100, 100, 100, 100}, {60, 2, 1, 3, 2, 2, -2, 3, -4, 5, 2, 2, 6, 0, 0, -2, 0, 0, 0, 0, 0, 0, 3, -3, 0, 0, 0, 0, -3}};
        dB = new int[9][6];
        dC = new int[]{42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, -1, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68};
        dE = 0;
        dF = 0;
        dH = new int[]{7317456, 6070481, 5216461};
    }
}


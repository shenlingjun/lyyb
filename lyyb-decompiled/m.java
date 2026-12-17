import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FilterInputStream;
import java.io.OutputStream;
import java.util.Vector;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/*
 * Illegal identifiers detected
 */
public final class m
extends f {
    private o aq;
    public o a;
    public o b;
    public o c;
    public j d;
    public j e;
    private j ar;
    public j f;
    public j g;
    public j h;
    public j i;
    public j j;
    public o[] k;
    private o as;
    private o at;
    public j l;
    private j au;
    public j m;
    public Vector n = new Vector();
    private b av;
    public b o;
    public b p;
    public b q;
    public b r;
    private b aw;
    private boolean ax;
    private byte ay;
    private b az;
    public b s;
    public b t;
    public b u;
    public b v;
    public b w;
    private b aA;
    public boolean x = false;
    public int y;
    public b[] z;
    public static byte A = (byte)38;
    public int B;
    public int C;
    private int aB;
    private int aC;
    private byte aD;
    public byte D;
    private byte aE;
    private byte aF = (byte)-1;
    public byte[] E = new byte[]{0, 0, 1};
    private byte aG = (byte)3;
    public byte F;
    public byte G;
    public byte H;
    public boolean I;
    public boolean J;
    private boolean aH;
    public boolean K;
    public boolean L;
    public boolean M;
    private boolean aI;
    public boolean N;
    private int aJ;
    private int aK;
    private byte aL;
    public byte O;
    private static boolean aM;
    private byte[] aN = new byte[]{1, 0, 0};
    private int aO;
    private int aP;
    public int P;
    public int Q;
    private int aQ;
    public long R;
    public long S;
    private long aR;
    private long aS;
    private long aT;
    private boolean aU;
    private boolean aV;
    private int aW;
    private boolean aX;
    private int aY;
    private boolean aZ;
    private boolean ba;
    private int bb;
    private byte bc;
    private t bd;
    private t be;
    private byte bf;
    private o[] bg;
    private byte[][] bh;
    public byte[][] T;
    public int U;
    public int V;
    private int bi;
    private int bj;
    private byte bk;
    private byte bl;
    private byte bm;
    private byte bn;
    private o bo;
    private o[] bp;
    private o bq;
    private r br;
    public o[] W;
    public o[] X;
    public static int Y;
    private byte bs;
    private byte bt;
    public byte Z = (byte)-1;
    private byte bu = (byte)-1;
    private byte bv = (byte)-1;
    private byte[] bw;
    private int bx;
    private p by;
    private boolean bz;
    private boolean bA;
    private boolean[] bB;
    public a aa;
    private String bC;
    public byte[][] ab;
    private byte[][] bD;
    private o[] bE;
    private a bF;
    private a[] bG;
    private a bH;
    private a bI;
    private a bJ;
    private byte bK;
    private a bL;
    private a bM;
    private a bN;
    private a bO;
    private a bP;
    private a bQ;
    private a bR;
    private a bS;
    private a bT;
    private a bU;
    public String[] ac;
    private String[] bV;
    private String[] bW;
    private String[] bX;
    private String[] bY;
    private String[] bZ;
    private String[] ca;
    private String[] cb;
    private String[] cc;
    private String[] cd;
    private String[] ce;
    private String[] cf;
    private String[] cg;
    private String[] ch;
    private byte[] ci;
    private byte[] cj;
    private byte[] ck;
    private String[] cl;
    private static byte[] cm;
    private static byte[] cn;
    private static byte[] co;
    private byte cp;
    private static byte[] cq;
    private boolean cr;
    private a cs;
    private a ct;
    private a cu;
    private a cv;
    private byte[][] cw;
    private byte cx;
    private int cy;
    private int cz;
    private int cA;
    private int cB;
    private static boolean cC;
    private static short cD;
    private String[] cE;
    private int cF;
    private o cG;
    private b cH;
    public static Vector ad;
    public static Vector ae;
    private boolean cI;
    private boolean cJ;
    private int[] cK;
    private static byte[][] cL;
    private int cM;
    private int cN;
    public boolean af;
    private b[][] cO;
    private byte cP;
    private int cQ;
    private int cR;
    private int cS;
    private b cT;
    private b cU;
    private b[] cV;
    private b[] cW;
    private b cX;
    private int[][] cY;
    private int cZ;
    private int da;
    private int db;
    private byte dc;
    private byte dd;
    public boolean ag;
    private Vector de;
    public boolean ah;
    private boolean df;
    private long dg;
    private long dh;
    private boolean di;
    private int dj;
    private int dk;
    public boolean ai;
    private int dl;
    private int dm;
    private a dn;
    private a do;
    private a dp;
    private a dq;
    private a dr;
    private a ds;
    private a dt;
    private a du;
    private a dv;
    private a dw;
    private a dx;
    private byte dy;
    private a dz;
    private a dA;
    private a dB;
    private a[] dC;
    private byte dD;
    private a dE;
    private a dF;
    private a dG;
    private a[] dH;
    private a dI;
    private a[] dJ;
    private a dK;
    private a dL;
    public a aj;
    private a dM;
    private a dN;
    private a dO;
    private a dP;
    private a[] dQ;
    private String[] dR;
    private String[] dS;
    private o[] dT;
    private Image dU;
    private Graphics dV;
    private boolean[] dW;
    private boolean[] dX;
    private int dY;
    private int dZ;
    private int ea;
    private int eb;
    private int ec;
    private int ed;
    private int ee;
    private int ef;
    private int eg;
    private int eh;
    private int[] ei;
    private Vector ej;
    private boolean ek;
    private boolean el;
    private byte em;
    private byte en;
    private byte eo;
    private Vector ep;
    private t[] eq;
    private short er;
    private int es;
    private a et;
    private a eu;
    private a ev;
    private a ew;
    private a ex;
    private a ey;
    private static String ez;
    private static String eA;
    private a eB;
    private a eC;
    private a eD;
    private a eE;
    private a eF;
    private Vector eG;
    private o eH;

    public m() {
        new StringBuffer();
        this.bx = 0;
        this.bE = new o[40];
        this.ac = new String[]{f.a(7), f.a(8), f.a(9), f.a(10), f.a(11), f.a(12), f.a(13), f.a(14), f.a(15), f.a(16), f.a(17), f.a(18), f.a(19), f.a(20), f.a(21)};
        this.bV = new String[]{f.a(44), f.a(59), f.a(137), f.a(117), f.a(45), f.a(103)};
        this.bW = new String[]{f.a(58), f.a(119)};
        this.bX = new String[]{f.a(100), f.a(61)};
        this.bY = new String[]{f.a(61), f.a(62)};
        this.bZ = new String[]{f.a(38, f.a(15)), f.a(38, f.a(39)), f.a(40)};
        this.ca = new String[]{f.a(25), f.a(26)};
        this.cb = new String[]{f.a(29), f.a(30), f.a(31), f.a(35), f.a(32), "\u62c9\u9614\u793e\u533a", f.a(33), f.a(150), f.a(34)};
        this.cc = new String[]{f.a(31), f.a(30), f.a(35), f.a(32), "\u62c9\u9614\u793e\u533a", f.a(33), f.a(150), f.a(34)};
        this.cd = new String[]{f.a(72), f.a(73), f.a(28), f.a(144), f.a(35), f.a(32), f.a(74)};
        this.ce = new String[]{f.a(72), f.a(73), f.a(148), f.a(144), f.a(35), f.a(32), f.a(74)};
        this.cf = new String[]{f.a(41), f.a(42), f.a(43), f.a(44), f.a(45), f.a(46), f.a(47)};
        this.cg = new String[]{f.a(48), f.a(49), f.a(50)};
        this.ch = new String[]{f.a(58), f.a(119), f.a(63), f.a(101), f.a(115), f.a(90), f.a(30), f.a(130), f.a(135), f.a(74)};
        this.ci = new byte[]{1, 5, 6, 4, 2, 7, 3};
        this.cj = new byte[]{8, 9, 10, 11, 12};
        this.ck = new byte[]{8, 10, 9, 12, 14, 13};
        this.cp = (byte)-1;
        this.cr = false;
        this.cw = new byte[][]{{0, 1}, {2, 3}, {0, 1}, {2}};
        this.cK = new int[3];
        this.cM = 1;
        this.cN = 8;
        this.ag = false;
        this.dU = null;
        this.dV = null;
        this.dW = null;
        this.dX = null;
        this.dY = 0;
        this.dZ = 0;
        this.ea = 0;
        this.eb = 0;
        this.ec = 0;
        this.ed = 0;
        this.ei = new int[32];
        String[] stringArray = new String[]{f.a(97), f.a(98)};
        this.B = this.al;
        this.C = this.am;
        this.aB = this.B >> 1;
        this.aC = this.C >> 1;
        if (this.C >= 260) {
            A = (byte)45;
        }
        this.aD = (byte)3;
    }

    public final void c() {
        try {
            int n2;
            int n3;
            this.f(0);
            h.i();
            for (int i2 = 0; i2 < 5; ++i2) {
                h.a(false, i2);
                this.f(i2 + 2);
            }
            this.f(18);
            h.g();
            this.f(28);
            a.a = this;
            b.a = this;
            k.a = this;
            u.a = this;
            p.a = this;
            h.a("/fe");
            this.f(30);
            h.c();
            this.f(32);
            this.e = new j("item");
            this.f(34);
            this.ar = new j("letter");
            this.f(36);
            this.l = new j("cursor");
            this.l.a(this.cw[0]);
            this.au = new j(this.l);
            this.au.a(this.cw[3]);
            o[] oArray = o.a("miss");
            this.m = new j(new o[]{oArray});
            this.f(38);
            this.f = new j("buttons");
            this.f(40);
            this.h = new j("arrow");
            this.f(42);
            this.g = new j("side_arrow");
            this.i = new j("effud");
            oArray = new o[8];
            for (n3 = 0; n3 < oArray.length; ++n3) {
                oArray[n3] = o.a("menu_0" + n3);
            }
            this.j = new j(oArray);
            this.k = new o[8];
            for (n3 = 0; n3 < this.k.length; ++n3) {
                this.k[n3] = o.a("menubar_0" + n3);
            }
            this.f(46);
            this.a = o.a("finger");
            this.b = o.a("exp");
            this.c = o.a("equip");
            this.f(48);
            this.aq = o.a("alpha");
            this.f(50);
            o[] oArray2 = new o[4];
            for (n2 = 0; n2 < oArray2.length; ++n2) {
                oArray2[n2] = o.a("corner_0" + n2);
            }
            this.d = new j(oArray2);
            i.c = h.e("all.fr");
            this.f(60);
            i.b(2);
            this.f(68);
            new r(String.valueOf(99), 0);
            new r(String.valueOf(104), 0);
            new r(String.valueOf(105), 0);
            new r(String.valueOf(107), 0);
            new r(String.valueOf(108), 0);
            new r(String.valueOf(110), 0);
            new r(String.valueOf(111), 0);
            new r(String.valueOf(113), 0);
            new r(String.valueOf(114), 0);
            new r(String.valueOf(115), 0);
            new r(String.valueOf(116), 0);
            new r(String.valueOf(117), 0);
            new r(String.valueOf(118), 0);
            new r(String.valueOf(207), 0);
            new r(String.valueOf(208), 0);
            new r(String.valueOf(209), 0);
            new r(String.valueOf(210), 0);
            this.f(75);
            this.cl = new String[2];
            cm = new byte[2];
            for (n2 = 0; n2 < 2; ++n2) {
                m.cm[n2] = -1;
            }
            co = new byte[2];
            cn = new byte[2];
            try {
                m.a(h.a("firevs", 0));
            }
            catch (Exception exception) {}
            for (n2 = 0; n2 < 2; ++n2) {
                this.cl[n2] = cm[n2] == -1 ? f.a(22) : m.a((int)cn[n2], true, (int)co[n2]);
            }
            m.c(12);
            this.f(92);
            f.ak.l();
            this.f(100);
            this.e((byte)34);
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    private void l() {
        this.bo = null;
        this.bp = null;
        this.bq = null;
        this.br = null;
        v0.W = null;
        this.X = null;
        System.gc();
        System.gc();
    }

    private static void d(int n2) {
        if (n2 == 80) {
            for (n2 = 100; n2 <= 122; ++n2) {
                String string = String.valueOf(n2);
                r.z.remove(string);
                r.A.remove(string);
            }
            System.gc();
        }
    }

    public final void a(byte by) {
        this.I = false;
        this.bu = by;
    }

    private void m() {
        int n2;
        if (this.D != 20) {
            return;
        }
        for (n2 = 0; n2 < this.bv; ++n2) {
            s.d[n2] = null;
        }
        s.e = this.bv;
        if (this.bw != null) {
            for (n2 = 0; n2 < this.bw.length; ++n2) {
                s.a(n2, this.bw[n2]);
            }
        }
    }

    public final void e() {
        if (this.D != 20) {
            return;
        }
        this.br.a(l.a((int)this.bs, (byte)0), l.a((int)this.bs, (byte)1));
        this.l.a(l.a((int)this.bs, (byte)0), l.a((int)this.bs, (byte)1));
    }

    private void a(boolean bl) {
        this.as = null;
        this.at = null;
        this.bE = null;
        ad = new Vector();
        this.p = null;
        this.r = null;
        this.aA = null;
        this.F = 0;
        this.C = this.am - A;
        this.aC = this.C >> 1;
        this.aD = (byte)11;
        this.D = (byte)20;
        this.G();
        i.c();
        this.bg = null;
        System.gc();
        if (this.bo == null) {
            this.bo = o.a("world");
        }
        if (this.bo == null) {
            this.bp = new o[4];
            for (int i2 = 0; i2 < 4; ++i2) {
                System.gc();
                Thread.yield();
                this.bp[i2] = o.a("world" + i2);
            }
        }
        System.gc();
        if (this.bq == null) {
            this.bq = o.a("worldicon");
        }
        if (this.br == null) {
            this.br = new r(String.valueOf(207), 0);
            this.br.b(0);
        }
        m m2 = this;
        if (m2.W == null) {
            j j2 = new j("em");
            Y = j2.g;
            m2.W = j2.b;
        }
        this.bi = this.al;
        this.bj = this.am;
        if (this.bo != null) {
            this.bi = this.bo.a;
            this.bj = this.bo.b;
        } else if (this.bp != null) {
            this.bi = this.bp[0].a + this.bp[1].a;
            this.bj = this.bp[0].b + this.bp[2].b;
        }
        this.i(l.a((int)this.bs, (byte)0), l.a((int)this.bs, (byte)1));
        this.e();
        if (l.a(this.aF)) {
            this.I = true;
            this.J = true;
        }
        if (bl) {
            s.a(-1, this.bv, true);
        }
        this.Z = (byte)-1;
        this.bt = this.bs;
        this.b();
        f.ak.l();
        h.b(5, 0);
    }

    private void b(Graphics graphics) {
        int n2;
        if (this.bo != null) {
            this.bo.a(graphics, this.aO, this.aP);
        } else if (this.bp != null) {
            this.bp[0].a(graphics, this.aO, this.aP);
            this.bp[1].a(graphics, this.aO + this.bp[0].a, this.aP);
            this.bp[2].a(graphics, this.aO, this.aP + this.bp[0].b);
            this.bp[3].a(graphics, this.aO + this.bp[0].a, this.aP + this.bp[0].b);
        }
        for (n2 = 0; n2 < l.a.length; ++n2) {
            if (l.a[n2] == null) continue;
            int n3 = l.a(n2, (byte)0);
            int n4 = l.a(n2, (byte)1);
            if (n3 == -1 && n4 == -1) continue;
            if (l.a[n2].b != 0 && this.bq != null) {
                this.bq.a(graphics, this.aO + n3, this.aP + n4, 0);
            }
            if (l.a[n2].b != 1) continue;
            int n5 = 0;
            if (this.aU) {
                n5 = 2;
            }
            this.i.a(graphics, 0, this.aO + n3 + (this.bq.a >> 1) - 1, this.aP + n4 + (this.bq.b >> 1) + n5, 17);
        }
        if (this.br != null) {
            this.br.a(graphics, this.aO + (this.bq.a >> 1), this.aP + (this.bq.b >> 1) + 2);
        }
        graphics.setClip(0, 0, this.B, this.C);
        if (this.J && this.a != null) {
            n2 = this.l.i + this.aP + (this.bq.b >> 1);
            if (this.bs == this.bt) {
                n2 -= 10;
            }
            this.a.a(graphics, this.l.h + this.aO + (this.bq.a >> 1), n2, 10);
        }
    }

    public final void d() {
        int n2;
        int n3;
        block277: {
            Object object;
            ((m)object).S += 50L;
            if (((m)object).S - ((m)object).aS >= 300L) {
                ((m)object).aU = !((m)object).aU;
                ((m)object).aS = ((m)object).S;
            }
            if (((m)object).aD == 37) {
                if (f.ak.d(2048)) {
                    f.ak.a((byte)-1);
                    return;
                }
                if (f.ak.d(1024) || f.ak.d(16)) {
                    ((m)object).bL = ((m)object).a(null, f.a(142), null, (f)object);
                }
                return;
            }
            if (((m)object).aD == 34) {
                if (f.ak.m()) {
                    ((m)object).e((byte)4);
                    h.X[0] = true;
                    h.b(0, 0);
                    return;
                }
                if (f.ak.d(2048)) {
                    ((m)object).e((byte)4);
                    h.X[0] = false;
                }
                return;
            }
            if (((m)object).aD == 36) {
                m m2 = object;
                boolean bl = false;
                if (f.ak.af && f.ak.f(1024)) {
                    f.ak.c(16);
                    f.ak.g(1024);
                }
                if (f.ak.d(2048)) {
                    if (!m2.ek) {
                        m2.a((String)null, f.a(108));
                        return;
                    }
                    if (l.a(m2.aF) && m2.eo <= 0) {
                        m2.a((String)null, f.a(109));
                        return;
                    }
                    m2.ds = m2.a(null, f.a(110), null, (f)m2);
                    return;
                }
                if (f.ak.d(16)) {
                    m2.r = m2.b(m2.P, m2.Q, false);
                    if (m2.r != null) {
                        if (!m2.ek) {
                            b b2 = m2.b(m2.P, m2.Q, true);
                            if (b2 != null) {
                                m2.a((String)null, f.a(111));
                                return;
                            }
                            m2.ej = m.a(m2.ej);
                        }
                        m m3 = m2;
                        int n4 = 0;
                        for (int i2 = 0; i2 < m3.ej.size(); ++i2) {
                            b b3 = (b)m3.ej.elementAt(i2);
                            if (b3.f < m3.bk || b3.f >= m3.bk + 5 || b3.g < m3.bl || b3.g >= m3.bl + 5) continue;
                            ++n4;
                        }
                        m2.eo = (byte)n4;
                        if (m2.eo > m2.bn) {
                            m2.a((String)null, f.a(112));
                            return;
                        }
                        m2.ek = !m2.ek;
                    }
                } else if (f.ak.d(1)) {
                    if (m2.Q > m2.bl) {
                        --m2.Q;
                    }
                    bl = true;
                } else if (f.ak.d(2)) {
                    if (m2.Q < m2.bl + 5 - 1) {
                        ++m2.Q;
                    }
                    bl = true;
                } else if (f.ak.d(4)) {
                    if (m2.P > m2.em) {
                        --m2.P;
                    }
                    bl = true;
                } else if (f.ak.d(8)) {
                    if (m2.P < m2.en - 1) {
                        ++m2.P;
                    }
                    bl = true;
                } else if (f.ak.d(524288) && m2.r != null) {
                    m2.a(m2.r, m2);
                }
                if (bl) {
                    m2.l.a(m2.P << 4, m2.Q << 4);
                    if (m2.ek) {
                        m2.r = m2.b(m2.P, m2.Q, false);
                    } else if (m2.r != null) {
                        m2.r.a(m2.P, m2.Q);
                    }
                }
                m2.aO = m2.g(m2.l.h + 8);
                m2.aP = m2.h(m2.l.i + 8);
                return;
            }
            if (((m)object).aD == 35) {
                m m4 = object;
                if (cC) {
                    m4.e(m4.cx);
                    m4.cH = null;
                    m4.cG = null;
                    m4.cE = null;
                    return;
                }
                boolean bl = false;
                if (m4.cH != null) {
                    m4.cH.u.c();
                    if (m4.cH.u.m != -1) {
                        bl = true;
                    }
                }
                if (!bl) {
                    if (m4.cF > 0) {
                        --m4.cF;
                    }
                    if ((cD = (short)(cD + 1)) == 118) {
                        cD = 0;
                        m4.cA += m4.cz;
                        if (m4.cA >= m4.cE.length) {
                            cC = true;
                        }
                    }
                }
                return;
            }
            if (((m)object).aD == 8) {
                return;
            }
            if (((m)object).aD == 17) {
                m m5 = object;
                if (m5.aQ == 100) {
                    m5.aD = m5.cx;
                    if (m5.D == 20) {
                        f.ak.a(m5.cs);
                    } else {
                        f.ak.a(m5);
                    }
                    m5.aQ = 0;
                    if (m5.cr) {
                        m m6;
                        m m7 = m5;
                        boolean bl = false;
                        boolean bl2 = false;
                        boolean bl3 = true;
                        String string = "\u8bf7\u6309\u786e\u5b9a\u952e\u5173\u95ed\u6e38\u620f\uff01";
                        m5 = m6 = m5;
                        boolean bl4 = false;
                        boolean bl5 = false;
                        boolean bl6 = true;
                        String string2 = string;
                        m m8 = m6;
                        if (bl4) {
                            String[] stringArray = new String[]{String.valueOf(ez), String.valueOf(eA)};
                            string2 = string2 + f.a(140, stringArray);
                        }
                        a a2 = new a(10, 15, 15);
                        a2.a(null, null, string2, m8.al, m8.am, (byte)2);
                        a2.ab = 0;
                        a2.u = h.a;
                        a2.t = h.a;
                        a2.a(m5);
                        a2.a((byte)0, bl6);
                        a2.a((byte)1, bl5);
                        f.ak.a(a2);
                        m7.eC = a2;
                    }
                    return;
                }
                m5.aQ += 10;
                if (m5.aQ >= 100) {
                    m5.aQ = 100;
                }
                return;
            }
            if (((m)object).aD == 4) {
                m m9 = object;
                switch (m9.bx) {
                    case 0: {
                        ++m9.bx;
                        return;
                    }
                    case 1: 
                    case 2: {
                        m9.aV = true;
                        f.ak.l();
                        ++m9.bx;
                        return;
                    }
                    case 3: {
                        m9.q();
                        m9.aV = false;
                        ++m9.bx;
                        return;
                    }
                    case 4: {
                        if (!f.ak.k()) break;
                        int n5 = 0;
                        n5 = m9.aC + (m9.as.b >> 1) + h.ac - 2;
                        if (n5 > m9.C || m9.as.a <= 128) {
                            n5 = m9.C - 2;
                        }
                        a a3 = new a(14, 15, 15);
                        a3.a(aM ? m9.cb : m9.cc, m9.aB, h.ac);
                        a3.a(m9.aB, n5, 33);
                        a3.r = false;
                        a3.Q = true;
                        a3.a(m9);
                        a3.a((byte)0, true);
                        f.ak.a(a3);
                    }
                }
                return;
            }
            if (f.ak.T != object) {
                return;
            }
            if (((m)object).ah && ((m)object).S - ((m)object).dg >= ((m)object).dh) {
                ((m)object).ah = false;
            }
            if (((m)object).ai) {
                --((m)object).dl;
                if (((m)object).dl <= 0) {
                    ((m)object).ai = false;
                }
            }
            if (((m)object).di) {
                --((m)object).dj;
                if (((m)object).dj <= 0) {
                    ((m)object).di = false;
                }
            }
            if (((m)object).aX) {
                ++((m)object).aY;
                if (((m)object).aY > 6) {
                    if (((m)object).D == 10 || ((m)object).D == 14) {
                        ((m)object).aW = 1;
                    } else if (((m)object).D == 11) {
                        ((m)object).p();
                    }
                    ((m)object).aX = false;
                }
                return;
            }
            if (((m)object).ba && ((m)object).aZ && ((m)object).bb < 6) {
                ++((m)object).bb;
            }
            if (((m)object).J && ((m)object).S - ((m)object).aR >= 200L) {
                ((m)object).l.b();
                ((m)object).aR = ((m)object).S;
            }
            if (((m)object).bu != -1) {
                byte by = ((m)object).bu;
                m m10 = object;
                try {
                    m10.I = false;
                    m10.Z = (byte)-1;
                    m10.aF = by;
                    m10.aV = true;
                    f.ak.j();
                    m10.n();
                    m m11 = m10;
                    if (m11.D == 20) {
                        m11.bv = s.e;
                        m11.bw = s.c;
                    }
                    m10.u();
                    m10.a((int)m10.aF, false, true, false);
                    m10.v();
                    m10.F();
                    m10.aV = false;
                    m11 = m10;
                    if (m11.bC != null) {
                        m11.aa = m11.a(null, m11.bC, m11.am, -1, 2000, 12, 15, false);
                        m11.aa.a(m11.an, m11.ao, 3);
                        f.ak.a(m11.aa);
                        m11.aa.u = h.C;
                        m11.aa.t = h.D;
                    }
                    m11.ba = true;
                    m11.aZ = true;
                    m11.bb = 0;
                    m11.b(0, 0);
                    m11.I = false;
                    m11.J = false;
                    m11.n = m.a(m11.n);
                    h.b(m11.j(), 0);
                }
                catch (Exception exception) {}
                ((m)object).bu = (byte)-1;
                return;
            }
            if (((m)object).aI) {
                s.c();
                ((m)object).aW = 1;
                ((m)object).O = (byte)(((m)object).O | 0x10);
                ((m)object).d((byte)14);
                ((m)object).aI = false;
            }
            if (((m)object).L) {
                s.c();
                ((m)object).aW = 0;
                ((m)object).d((byte)10);
                ((m)object).L = false;
                return;
            }
            if (((m)object).M) {
                s.c();
                ((m)object).aX = true;
                ((m)object).aY = 0;
                ((m)object).d((byte)11);
                ((m)object).M = false;
                return;
            }
            if (k.b() && !s.b) {
                k.a();
            } else {
                s.b();
            }
            ((m)object).Z = (byte)-1;
            ((m)object).ag = false;
            ((m)object).y();
            if (((m)object).br != null) {
                ((m)object).br.c();
            }
            if (((m)object).x) {
                if (b.a(((m)object).s.l, 7) != 0) {
                    int n6;
                    ((m)object).z = ((m)object).a(((m)object).w, -1, -1, (byte)2, ((m)object).s.l);
                    ((m)object).bz = true;
                    int n7 = ((m)object).z.length;
                    for (n6 = 0; n6 < n7; ++n6) {
                        ((m)object).d(((m)object).s, ((m)object).z[n6]);
                    }
                    for (n6 = 0; n6 < ((m)object).z.length; ++n6) {
                        if (((m)object).z[n6].e > 0) continue;
                        ((m)object).bA = true;
                    }
                    object = new k();
                    new k().c = (byte)-99;
                    ((k)object).b = ((m)object).by;
                    k.e.addElement(object);
                    ((m)object).by = null;
                    ((m)object).s.a(((m)object).s.l, ((m)object).s.q == 2);
                } else {
                    ((m)object).c(((m)object).s, ((m)object).w);
                }
                object = new k();
                new k().c = (byte)-99;
                p p2 = new p(6);
                new p(6).s = ((m)object).s;
                p2.m = ((m)object).w;
                ((k)object).b = p2;
                k.e.addElement(object);
                ((m)object).l.a(((m)object).cw[0]);
                ((m)object).x = false;
            } else if (((m)object).ax && ((m)object).aw != null) {
                if (((m)object).ay == 0) {
                    ((m)object).aw.a(((m)object).P, ((m)object).Q);
                    object = r.a(((m)object).aw.u.h, (int)((m)object).aw.u.i, (byte)39);
                    ae.addElement(object);
                    ((m)object).ay = 1;
                } else {
                    ((m)object).ay = (byte)(((m)object).ay + 1);
                    if (((m)object).ay == 10) {
                        ((m)object).ay = 0;
                        ((m)object).a(((m)object).aw);
                        ((m)object).o.j();
                        ((m)object).i();
                        ((m)object).l.a(((m)object).cw[0]);
                        ((m)object).dM = null;
                        ((m)object).E();
                        ((m)object).J = true;
                        ((m)object).aw = null;
                        ((m)object).ax = false;
                    }
                }
            } else if (((m)object).D == 8) {
                if (((m)object).bc == 0) {
                    if (k.e.size() == 0 && ((m)object).I) {
                        ((m)object).A();
                        a a4 = null;
                        if (((m)object).F == 2) {
                            h.h();
                            a4 = ((m)object).a(null, f.a(76), ((m)object).C, 1500);
                            ((m)object).a(null, f.a(76), ((m)object).C, 1500).u = h.i;
                            a4.t = h.k;
                            h.b(3, 0);
                            f.ak.a(a4);
                        } else if (((m)object).F == 0) {
                            h.h();
                            a4 = ((m)object).a(f.a(75), f.a(67, String.valueOf(((m)object).G)), ((m)object).C, 1500);
                            h.b(((m)object).j(), 0);
                            f.ak.a(a4);
                        }
                        ((m)object).bc = 1;
                    }
                } else if (((m)object).bc == 1) {
                    ((m)object).B();
                    ((m)object).bc = (byte)2;
                } else if (((m)object).bc == 2 && ad.size() <= 0) {
                    ((m)object).D = 0;
                    if (((m)object).aN[((m)object).F] == 1) {
                        ((m)object).b();
                    }
                    ((m)object).bc = 0;
                }
            } else if (((m)object).D == 10 || ((m)object).D == 14) {
                object = object;
                if (((m)object).aW == 0) {
                    ((m)object).aX = true;
                    ((m)object).aY = 0;
                } else if (((m)object).aW == 1) {
                    super.n();
                    ++((m)object).aW;
                } else if (((m)object).aW == 2) {
                    ++((m)object).aW;
                    if (((m)object).D == 14) {
                        a a5 = ((m)object).a(f.a(114), super.o(), ((f)object).am, 4000);
                        ((m)object).a(f.a(114), super.o(), ((f)object).am, 4000).s = h.p;
                        f.ak.a(a5);
                    }
                } else {
                    ((m)object).N = false;
                    ((m)object).aV = true;
                    f.ak.j();
                    super.a(true);
                    super.m();
                    ((m)object).aV = false;
                }
            } else if (!((m)object).L) {
                if (((m)object).D == 2) {
                    if (((m)object).o.s != 1 && ((m)object).af) {
                        ((m)object).b(((m)object).o);
                    }
                } else if (((m)object).aN[((m)object).F] == 0) {
                    try {
                        object = object;
                        if (((m)object).D == 20) break block277;
                        if (((m)object).cP == 4) {
                            if (((m)object).cT != null || ((m)object).cU != null) {
                                ((m)object).cP = (byte)5;
                                if (((m)object).cU != null) {
                                    byte by = b.a(((m)object).bd, 4);
                                    byte by2 = b.a(((m)object).bd, 5);
                                    if (by2 != 99) {
                                        ((m)object).o.a(((m)object).ab, (int)((m)object).o.f, (int)((m)object).o.g, (int)by, (int)by2, null);
                                    }
                                } else {
                                    if (b.a(((m)object).o.l, 7) != 0) {
                                        ((m)object).cP = (byte)8;
                                    }
                                    ((m)object).o.a(((m)object).ab, (int)((m)object).o.f, (int)((m)object).o.g, -1, -1, null);
                                }
                                ((m)object).l.a(((m)object).cw[1]);
                                if (((m)object).cT != null) {
                                    ((m)object).c(((m)object).cT.f, ((m)object).cT.g);
                                } else {
                                    ((m)object).c(((m)object).cU.f, ((m)object).cU.g);
                                }
                                ((m)object).K = true;
                                ((m)object).J = true;
                                ((m)object).aT = ((m)object).S;
                            } else {
                                if (((m)object).be != null) {
                                    b.a(((m)object).o, ((m)object).be, false);
                                    ((m)object).be = null;
                                    ((m)object).o.j();
                                    ((m)object).aT = ((m)object).S;
                                    ((m)object).cP = (byte)6;
                                } else {
                                    ((m)object).cP = 0;
                                }
                                ((m)object).o.j();
                                ((m)object).o = null;
                            }
                            break block277;
                        }
                        if (((m)object).cP == 5) {
                            if (((m)object).S - ((m)object).aT >= 500L) {
                                if (((m)object).cT != null) {
                                    super.b(((m)object).o, ((m)object).cT);
                                    ((m)object).aT = ((m)object).S;
                                    ((m)object).cP = (byte)6;
                                } else if (((m)object).cU != null) {
                                    ((m)object).az = null;
                                    ((m)object).cP = (byte)7;
                                    k k2 = new k();
                                    new k().c = (byte)-99;
                                    p p3 = new p(7);
                                    new p(7).d = ((m)object).o;
                                    p3.e = ((m)object).cU;
                                    p3.c = ((m)object).bd;
                                    k2.b = p3;
                                    k.e.addElement(k2);
                                    ((m)object).cU = null;
                                    ((m)object).l.a(((m)object).cw[0]);
                                }
                                ((m)object).K = false;
                            }
                            break block277;
                        }
                        if (((m)object).cP == 8) {
                            if (((m)object).S - ((m)object).aT >= 500L) {
                                ((m)object).a(((m)object).ab, 0);
                                ((m)object).o.a(((m)object).ab, (int)((m)object).cT.f, (int)((m)object).cT.g, -1, -1, ((m)object).o.l);
                                ((m)object).aT = ((m)object).S;
                                ((m)object).cP = (byte)5;
                            }
                            break block277;
                        }
                        if (((m)object).cP == 7) {
                            if (!k.b()) {
                                ((m)object).cP = 0;
                                ((m)object).D = 0;
                            }
                            break block277;
                        }
                        if (((m)object).cP == 6) {
                            if (k.b()) {
                                ((m)object).aT = ((m)object).S;
                            } else if (((m)object).S - ((m)object).aT >= 300L) {
                                ((m)object).cT = null;
                                ((m)object).cP = 0;
                                ((m)object).D = 0;
                            }
                            break block277;
                        }
                        if (((m)object).cP == 2) break block277;
                        if (((m)object).cP == 3) {
                            Vector vector;
                            if (((m)object).cQ == 0) {
                                byte by = ((m)object).o.g;
                                n3 = ((m)object).o.f;
                                vector = object;
                                int n8 = (by << 4) + 8;
                                Vector vector2 = vector;
                                int n9 = (n3 << 4) + 8;
                                if (((m)((Object)vector)).aO == super.g(n9) && ((m)((Object)vector2)).aP == super.h(n8)) {
                                    ((m)object).cQ = 1;
                                    ((m)object).aT = ((m)object).S;
                                }
                            } else if (((m)object).cQ == 1) {
                                if (((m)object).S - ((m)object).aT >= 100L) {
                                    if (((m)object).cR == ((m)object).o.f && ((m)object).cS == ((m)object).o.g) {
                                        ((m)object).cQ = 3;
                                    } else {
                                        ((m)object).K = true;
                                        ((m)object).cQ = 2;
                                    }
                                    ((m)object).aT = ((m)object).S;
                                }
                            } else if (((m)object).cQ == 2) {
                                if (((m)object).S - ((m)object).aT >= 200L) {
                                    ((m)object).P = ((m)object).cR;
                                    ((m)object).Q = ((m)object).cS;
                                    ((m)object).l.a(((m)object).cR << 4, ((m)object).cS << 4);
                                    ((m)object).cQ = 3;
                                    ((m)object).aT = ((m)object).S;
                                }
                            } else if (((m)object).cQ == 3 && ((m)object).S - ((m)object).aT >= 200L) {
                                vector = ((m)object).o.a(((m)object).P, ((m)object).Q, true);
                                k.a(((m)object).o, vector, (byte)0);
                                ((m)object).K = false;
                                ((m)object).cP = (byte)2;
                                ((m)object).cQ = 0;
                                ((m)object).D = (byte)2;
                            }
                            break block277;
                        }
                        if (((m)object).de.size() == 0) {
                            ((m)object).cV = null;
                            ((m)object).cW = null;
                            ((m)object).de = null;
                            ((m)object).cT = null;
                            ((m)object).cU = null;
                            ((m)object).cY = null;
                            ((m)object).cO = null;
                            ((m)object).ag = true;
                            super.s();
                            break block277;
                        }
                        b b4 = ((m)object).cX;
                        if (b4 == null) {
                            b4 = (b)((m)object).de.elementAt(0);
                        }
                        try {
                            super.e(b4);
                        }
                        catch (Exception exception) {}
                        if (((m)object).cX == null) {
                            ((m)object).de.removeElement(b4);
                        }
                    }
                    catch (Exception exception) {}
                } else if (((m)object).t()) {
                    if (((m)object).D != 0 && f.ak.af && f.ak.f(1024)) {
                        f.ak.c(16);
                        f.ak.g(1024);
                    }
                    if (((m)object).D == 20) {
                        object = object;
                        if (f.ak.d(4) || f.ak.d(1)) {
                            ((m)object).bt = (byte)l.a(-1, (int)((m)object).bt);
                            ((m)object).l.a(l.a((int)((m)object).bt, (byte)0), l.a((int)((m)object).bt, (byte)1));
                        } else if (f.ak.d(8) || f.ak.d(2)) {
                            ((m)object).bt = (byte)l.a(1, (int)((m)object).bt);
                            ((m)object).l.a(l.a((int)((m)object).bt, (byte)0), l.a((int)((m)object).bt, (byte)1));
                        } else if (f.ak.d(16)) {
                            if (((m)object).bt == ((m)object).bs) {
                                int n10;
                                Vector vector = object;
                                n3 = 0;
                                byte[] byArray = new byte[((m)((Object)vector)).ch.length];
                                boolean bl = false;
                                l l2 = l.c(((m)((Object)vector)).bs);
                                if (l2 != null && l2.c != null) {
                                    bl = true;
                                }
                                if (bl) {
                                    ++n3;
                                    byArray[0] = 0;
                                    ++n3;
                                    byArray[1] = 1;
                                } else {
                                    ++n3;
                                    byArray[0] = 2;
                                    boolean bl7 = false;
                                    if (l2 != null && l2.d != null) {
                                        bl7 = true;
                                    }
                                    if (bl7) {
                                        ++n3;
                                        byArray[1] = 3;
                                    }
                                    n10 = 0;
                                    if (l2 != null && l2.e != null) {
                                        n10 = 1;
                                    }
                                    if (l.e(((m)((Object)vector)).bs).size() <= 0) {
                                        n10 = 0;
                                    }
                                    if (n10 != 0) {
                                        byArray[n3++] = 4;
                                    }
                                    byArray[n3++] = 5;
                                    byArray[n3++] = 6;
                                    if (!m.c(4)) {
                                        byArray[n3++] = 7;
                                    }
                                    byArray[n3++] = 8;
                                    byArray[n3++] = 9;
                                }
                                String[] stringArray = new String[n3];
                                for (n10 = 0; n10 < stringArray.length; ++n10) {
                                    stringArray[n10] = ((m)((Object)vector)).ch[byArray[n10]];
                                }
                                super.a(null, stringArray, ((m)object).br, (f)object);
                            } else {
                                boolean bl;
                                boolean bl8 = false;
                                if ((((m)object).O & 0x10) == 0 && (((m)object).aF == 0 && ((m)object).bt == 3 || ((m)object).bt == 8)) {
                                    bl8 = true;
                                }
                                if (!bl8 || (bl = m.k(1))) {
                                    Vector vector = object;
                                    ((m)object).Z = ((m)((Object)vector)).bt;
                                    ((m)((Object)vector)).bs = ((m)((Object)vector)).bt;
                                    if (((m)((Object)vector)).br != null) {
                                        ((m)((Object)vector)).br.a(l.a((int)((m)((Object)vector)).bs, (byte)0), l.a((int)((m)((Object)vector)).bs, (byte)1));
                                    }
                                }
                            }
                        }
                    } else if (((m)object).D == 22) {
                        if (f.ak.d(16)) {
                            ((m)object).b(((m)object).o, ((m)object).z[((m)object).y]);
                            ((m)object).K = false;
                            ((m)object).dM = null;
                            ((m)object).E();
                        }
                    } else if (((m)object).D == 6 || ((m)object).D == 7 || ((m)object).D == 9) {
                        if (f.ak.d(4) || f.ak.d(1)) {
                            --((m)object).y;
                            if (((m)object).y < 0) {
                                ((m)object).y = ((m)object).z.length - 1;
                            }
                            ((m)object).aH = true;
                        } else if (f.ak.d(8) || f.ak.d(2)) {
                            ++((m)object).y;
                            if (((m)object).y >= ((m)object).z.length) {
                                ((m)object).y = 0;
                            }
                            ((m)object).aH = true;
                        }
                        ((m)object).c(((m)object).z[((m)object).y].f, ((m)object).z[((m)object).y].g);
                        if (((m)object).aH) {
                            ((m)object).r = ((m)object).d(((m)object).P, ((m)object).Q);
                        }
                        if (f.ak.d(16)) {
                            if (((m)object).D == 7 || ((m)object).D == 9) {
                                if (((m)object).D == 7) {
                                    if (((m)object).bd != null) {
                                        if (((m)object).bd.a.a(25)) {
                                            ((m)object).aw = ((m)object).z[((m)object).y];
                                            super.d((byte)21);
                                            ((m)object).J = false;
                                            return;
                                        }
                                        object = new k();
                                        new k().c = (byte)-99;
                                        p p4 = new p(7);
                                        new p(7).d = ((m)object).o;
                                        p4.e = ((m)object).z[((m)object).y];
                                        p4.c = ((m)object).bd;
                                        ((k)object).b = p4;
                                        k.e.addElement(object);
                                    }
                                } else {
                                    if (((m)object).o.n.size() <= 0 && ((m)object).z[((m)object).y].n.size() <= 0) {
                                        super.a(f.a(69), (f)object, null, 1000, -1);
                                        return;
                                    }
                                    super.a(((m)object).o, ((m)object).z[((m)object).y], (f)object);
                                    ((m)object).b((int)((m)object).o.f, (int)((m)object).o.g);
                                }
                                ((m)object).D = 0;
                                ((m)object).b();
                                ((m)object).l.a(((m)object).cw[0]);
                                ((m)object).dM = null;
                                super.E();
                            } else if (((m)object).z[((m)object).y].s == 4) {
                                super.b(((m)object).o, ((m)object).z[((m)object).y]);
                                ((m)object).K = false;
                                ((m)object).dM = null;
                                super.E();
                            } else if (b.a(((m)object).o.l, 7) != 0) {
                                ((m)object).D = (byte)22;
                                ((m)object).a(((m)object).ab, 0);
                                ((m)object).o.a(((m)object).ab, (int)((m)object).z[((m)object).y].f, (int)((m)object).z[((m)object).y].g, -1, -1, ((m)object).o.l);
                            } else {
                                ((m)object).dt = new a(12, 15, 15);
                                ((m)object).dt.a((f)object);
                                f.ak.a(((m)object).dt);
                            }
                        }
                        ((m)object).aH = false;
                    } else {
                        if (((m)object).l.h % 16 == 0 && ((m)object).l.i % 16 == 0) {
                            if (f.ak.d(4) || f.ak.e(4)) {
                                if (((m)object).P > 0) {
                                    --((m)object).P;
                                }
                                ((m)object).aH = true;
                            } else if (f.ak.d(8) || f.ak.e(8)) {
                                if (((m)object).P < ((m)object).V - 1) {
                                    ++((m)object).P;
                                }
                                ((m)object).aH = true;
                            }
                            if (f.ak.d(1) || f.ak.e(1)) {
                                if (((m)object).Q > 0) {
                                    --((m)object).Q;
                                }
                                ((m)object).aH = true;
                            } else if (f.ak.d(2) || f.ak.e(2)) {
                                if (((m)object).Q < ((m)object).U - 1) {
                                    ++((m)object).Q;
                                }
                                ((m)object).aH = true;
                            }
                            if (((m)object).aH && ((m)object).D != 1) {
                                ((m)object).r = ((m)object).d(((m)object).P, ((m)object).Q);
                            }
                            ((m)object).aH = false;
                        }
                        if ((((m)object).D == 0 || ((m)object).D == 1) && f.ak.d(524288)) {
                            object = ((m)object).d(((m)object).P, ((m)object).Q);
                            if (object != null) {
                                ((m)object).a((b)object, (f)object);
                            }
                            f.ak.g(524288);
                        }
                        if (((m)object).D == 0 && f.ak.d(32) && ((m)object).af) {
                            ((m)object).w();
                        }
                        if (((m)object).D == 21) {
                            if (f.ak.d(16)) {
                                if (((m)object).a(((m)object).aw, ((m)object).P, ((m)object).Q)) {
                                    ((m)object).ax = true;
                                    ((m)object).K = false;
                                    super.d((byte)0);
                                } else {
                                    ((m)object).a(f.a(99), (f)object, null, 1000, 0);
                                }
                                f.ak.l();
                            }
                        } else if (((m)object).D == 1) {
                            if (f.ak.d(16) && ((m)object).o != null) {
                                object = ((m)object).d(((m)object).P, ((m)object).Q);
                                if (((m)object).aN[((m)object).o.q] != 1) {
                                    f.ak.c(2048);
                                } else if (((m)object).ab[((m)object).Q][((m)object).P] > 0 && (object == null || object == ((m)object).o)) {
                                    ((m)object).aJ = ((m)object).o.f;
                                    ((m)object).aK = ((m)object).o.g;
                                    Vector vector = ((m)object).o.a(((m)object).P, ((m)object).Q, true);
                                    k.a(((m)object).o, vector, (byte)0);
                                    ((m)object).J = false;
                                    ((m)object).K = false;
                                    ((m)object).dM = null;
                                    super.E();
                                    super.d((byte)2);
                                }
                                f.ak.g(16);
                            }
                        } else if (((m)object).D == 0) {
                            if (f.ak.d(262144)) {
                                b b5;
                                int n11;
                                object = new Vector();
                                for (n11 = 0; n11 < ((m)object).n.size(); ++n11) {
                                    b b6 = (b)((m)object).n.elementAt(n11);
                                    if (b6 == null || b6.s != 0 || b6.c((byte)1) || b6.q != 0) continue;
                                    ((Vector)object).addElement(b6);
                                }
                                n11 = 0;
                                int n12 = ((Vector)object).size();
                                for (n3 = 0; n3 < n12; ++n3) {
                                    b5 = (b)((Vector)object).elementAt(n3);
                                    if (((m)object).r == null || ((m)object).r.q != 0 || b5.k.c != ((m)object).r.k.c) continue;
                                    n11 = n3;
                                    break;
                                }
                                for (n3 = 0; n3 < n12; ++n3) {
                                    ++n11;
                                    b5 = (b)((Vector)object).elementAt(n11 %= n12);
                                    if (b5 == null) continue;
                                    ((m)object).b((int)b5.f, (int)b5.g);
                                    break;
                                }
                            } else if (f.ak.d(16)) {
                                ((m)object).o = ((m)object).d(((m)object).P, ((m)object).Q);
                                if (((m)object).o != null) {
                                    if (((m)object).o.s == 0) {
                                        super.d(((m)object).o);
                                    }
                                    f.ak.l();
                                } else {
                                    f.ak.l();
                                    f.ak.c(1024);
                                }
                            } else if (f.ak.af && f.ak.d(1024)) {
                                ((m)object).o = null;
                                ((m)object).dM = super.a((f)object, m.c(12) ? ((m)object).ce : ((m)object).cd, null);
                                f.ak.l();
                            }
                        }
                    }
                }
            }
        }
        if (((m)object).D != 20) {
            int n13 = ((m)object).n.size();
            for (int i3 = 0; i3 < n13; ++i3) {
                ((b)((m)object).n.elementAt(i3)).f();
            }
        }
        int n14 = ((m)object).P << 4;
        int n15 = ((m)object).Q << 4;
        n3 = ((m)object).l.h;
        int n16 = ((m)object).l.i;
        if (n14 > n3) {
            n3 += 8;
        } else if (n14 < n3) {
            n3 -= 8;
        }
        if (n15 > n16) {
            n16 += 8;
        } else if (n15 < n16) {
            n16 -= 8;
        }
        if (((m)object).D != 20) {
            ((m)object).l.a(n3, n16);
        }
        m m12 = object;
        if (m12.p == null) {
            m12.j(m12.l.h + 8, m12.l.i + 8);
        } else {
            m12.j(m12.p.u.h + 8, m12.p.u.i + 8);
        }
        if (f.ak.ag && f.ak.f(2048)) {
            if (((m)object).D == 1) {
                ((m)object).D = 0;
                ((m)object).a(((m)object).ab, 0);
                ((m)object).l.a(((m)object).cw[0]);
                if (((m)object).o.q == 0) {
                    ((m)object).c(((m)object).o.f, ((m)object).o.g);
                } else {
                    ((m)object).r = null;
                }
                ((m)object).o = null;
                ((m)object).K = false;
            } else if (((m)object).D == 22) {
                ((m)object).D = (byte)6;
                ((m)object).a(((m)object).ab, 0);
                ((m)object).o.a(((m)object).ab, (int)((m)object).o.f, (int)((m)object).o.g, -1, -1, null);
            } else if (((m)object).D == 6 || ((m)object).D == 7 || ((m)object).D == 9) {
                ((m)object).D = ((m)object).aE;
                ((m)object).a(((m)object).ab, 0);
                ((m)object).l.a(((m)object).cw[0]);
                ((m)object).c(((m)object).o.f, ((m)object).o.g);
                if (((m)object).dI != null && ((m)object).dK != null) {
                    f.ak.a(((m)object).dI);
                } else {
                    f.ak.a(((m)object).dM);
                }
                ((m)object).K = false;
            } else if (((m)object).D == 21) {
                ((m)object).D = (byte)7;
                ((m)object).c(((m)object).aw.f, ((m)object).aw.g);
                ((m)object).aw = null;
                ((m)object).J = true;
            }
            f.ak.g(2048);
            ((m)object).b();
        }
        for (n2 = ad.size() - 1; n2 >= 0; --n2) {
            Object object = ad.elementAt(n2);
            if (object instanceof j) {
                object = (j)object;
                ((j)object).c();
                if (((j)object).r) continue;
                ad.removeElement(object);
                continue;
            }
            object = (r)object;
            ((r)object).c();
            if (((j)object).r) continue;
            ad.removeElement(object);
        }
        int n17 = ae.size();
        for (n2 = 0; n2 < n17; ++n2) {
            ad.addElement(ae.elementAt(n2));
        }
        ae.removeAllElements();
    }

    public final void a(b b2) {
        if (this.o.q == 0) {
            this.a(this.o, b2, false, true, false);
        }
        this.o.a(this.bd, true);
    }

    private void n() {
        i.a();
        for (int i2 = this.n.size() - 1; i2 >= 0; --i2) {
            b b2 = (b)this.n.elementAt(i2);
            r.a(b2);
            if (b2.q == 2) {
                b2.g();
                continue;
            }
            if (b2.k.b == 1) {
                b2.g();
                continue;
            }
            if (b2.k.b == 2 && b2.e <= 0) {
                b2.g();
                continue;
            }
            b.b(b2);
            if (b2.q == 1) {
                b2.g();
            }
            if (b2.q != 0) continue;
            b2.d((byte)1);
        }
    }

    private final String o() {
        int n2 = 0;
        for (int i2 = 0; i2 < d.c.length; ++i2) {
            if (d.c[i2] == null || d.c[i2].a == 2) continue;
            ++n2;
        }
        if (this.H < 6 && n2 <= 0) {
            return "S";
        }
        if (this.H < 16 && n2 <= 2) {
            return "A";
        }
        return "B";
    }

    private void p() {
        h.h();
        this.aV = true;
        f.ak.j();
        this.l();
        this.bE = null;
        this.bg = null;
        this.G();
        i.c();
        this.q();
        this.aD = (byte)4;
        this.b();
        this.C = this.am;
        this.aC = this.C >> 1;
        this.I = true;
        this.L = false;
        this.M = false;
        this.aI = false;
        this.aV = false;
        h.b(0, 0);
    }

    private void q() {
        System.gc();
        if (this.as == null) {
            this.as = o.a("splash");
        }
        if (this.at == null) {
            this.at = o.a("title");
        }
    }

    public final void f() {
        this.aL = (byte)(this.aL + 1);
        this.r();
        h.b(6, 1);
        f.ak.a(this.a(null, f.a(70), this.C, 3700));
        this.L = true;
    }

    public final void g() {
        this.aI = true;
        this.r();
    }

    public final void h() {
        this.aL = (byte)(this.aL + 1);
        this.r();
        h.h();
        h.b(7, 1);
        f.ak.a(this.a(null, f.a(71), this.C, 2000));
        this.M = true;
    }

    private void r() {
        this.F = 0;
        this.I = false;
        this.J = false;
    }

    private void b(b b2) {
        this.p = null;
        this.a(this.ab, 0);
        this.K = false;
        if (this.aN[this.F] == 1) {
            this.cM = 1;
            this.J = true;
            this.l.a(this.cw[0]);
            this.D = (byte)3;
            b b3 = b2;
            Object object = this;
            int n2 = 0;
            byte[] byArray = new byte[((m)object).cf.length];
            if (u.a((int)((m)object).o.f, (int)((m)object).o.g, (byte)0) == 1) {
                ++n2;
                byArray[0] = 0;
            }
            if (((m)object).a(b3, (byte)0).size() > 0) {
                byArray[n2++] = 1;
            }
            if ((b3.p.c & 8) != 0 && ((m)object).a(b3, (byte)2).size() > 0) {
                byArray[n2++] = 2;
            }
            byArray[n2++] = 3;
            if (((m)object).a(((m)object).o, 1, 1, (byte)3, null).length > 0) {
                byArray[n2++] = 4;
            }
            if (b3.n.size() > 0) {
                byArray[n2++] = 5;
            }
            byArray[n2++] = 6;
            object = new byte[n2];
            System.arraycopy(byArray, 0, object, 0, n2);
            this.dM = this.a((byte[])object, this.cf, b2.u, (f)this);
            this.b();
            return;
        }
        if (this.aN[this.F] == 0) {
            this.cP = (byte)4;
            this.D = 0;
        }
    }

    private void a(byte by, int n2, int n3, byte by2) {
        this.a(this.ab, 0);
        this.aE = this.D;
        this.D = by2;
        this.aH = true;
        this.z = by == 2 || by == 3 ? this.a(this.o, n2, n3, by, null) : this.o.a((int)this.o.f, (int)this.o.g, by);
        this.y = 0;
        this.K = true;
        if (by == 2 || by == 3) {
            if (n3 != 99) {
                this.o.a(this.ab, (int)this.o.f, (int)this.o.g, n2, n3, null);
            }
        } else {
            this.o.a(this.ab, (int)this.o.f, (int)this.o.g, -1, -1, null);
        }
        this.l.a(this.cw[1]);
        this.c(this.z[this.y].f, this.z[this.y].g);
        f.ak.a(this);
    }

    public final void i() {
        this.y = 0;
        this.o = null;
        this.z = new b[0];
        this.a(this.ab, 0);
        this.K = false;
    }

    private void s() {
        this.bc = 0;
        this.d((byte)8);
    }

    private void b(b object, b b2) {
        if (b2.s == 4) {
            object = new k();
            new k().c = (byte)-99;
            ((k)object).b = k.a(b2.f, b2.g);
            k.e.addElement(object);
            this.o.j();
            this.D = 0;
            this.b();
            this.i();
            this.l.a(this.cw[0]);
            if (this.aN[this.F] == 0) {
                this.aT = this.S;
                this.cP = (byte)6;
                return;
            }
            return;
        }
        this.s = object;
        this.w = b2;
        this.r = null;
        this.x = true;
    }

    private static void c(b b2) {
        if (b2.q != 2 && b2.l != null && b2.l.b == 3) {
            h.g(f.a(146));
        }
        if (b2.n.size() <= 0) {
            return;
        }
        for (int i2 = b2.n.size() - 1; i2 >= 0; --i2) {
            t t2 = (t)b2.n.elementAt(i2);
            if (!t2.a.a() || t2.b > 0) continue;
            b2.a(t2, false, b2.q == 0);
        }
        b2.d();
        b2.e((byte)4);
        b2.e((byte)6);
    }

    public final void a(b b2, b b3) {
        m.c(b2);
        m.c(b3);
        this.i();
        b b4 = b3;
        b b5 = b2;
        m m2 = this;
        if (b5.e <= 0) {
            m2.aA = b5;
        }
        if (b4.e <= 0) {
            m2.aA = b4;
        }
        if (m2.aA != null && m2.aA.q == 2 && (b5 = m2.aA == b5 ? b4 : b5) != null && m2.aA.m != null) {
            for (int i2 = 0; i2 < m2.aA.n.size(); ++i2) {
                t t2 = (t)m2.aA.n.elementAt(i2);
                if (m2.aA.m != t2) continue;
                m2.a(b5, t2);
                break;
            }
            m2.aA.m = null;
        }
        if (this.bz) {
            if (this.s.q != 2) {
                this.a(this.s, this.w, this.bA, true, false);
            }
        } else {
            boolean bl;
            boolean bl2 = true;
            if (this.aA != null && this.aA.q != 2) {
                bl2 = false;
            }
            if (b2.q == 2 && b3.q == 2) {
                bl2 = false;
            }
            boolean bl3 = bl = this.aA != null && this.aA.q == 2;
            if (bl2) {
                b b6 = b2;
                b4 = b3;
                if (this.F == 2) {
                    b6 = b3;
                    b4 = b2;
                }
                this.a(b6, b4, bl, b.x, false);
            }
            this.aA = null;
        }
        this.l.a(this.cw[0]);
        this.d((byte)0);
        b2.j();
        b2.y = true;
        b3.y = true;
        this.w = null;
        this.s = null;
        this.aA = null;
        b.x = false;
        this.bz = false;
        this.bA = false;
    }

    private void a(b object, b b2, boolean bl, boolean bl2, boolean bl3) {
        Object object4;
        if (((b)object).j == b.a() - 1) {
            return;
        }
        boolean bl4 = false;
        int n2 = ((b)object).a(b2, bl, bl2, false);
        if (((b)object).o + n2 >= 100) {
            bl4 = true;
        }
        Object object2 = object;
        int bl42 = n2;
        byte object3 = ((b)object).o;
        f f2 = object4;
        a a2 = new a(30, 12, 15);
        a2.a(f2.an, ((m)f2).aC, 3);
        a2.ac = object3;
        a2.ae = object3;
        a2.ad = bl42;
        a2.b = f2;
        a2.g = object2;
        a2.u = h.g;
        a2.t = h.g;
        f2 = a2;
        k k2 = new k();
        new k().c = (byte)-99;
        p p2 = new p(2);
        new p(2).k = object;
        p2.l = f2;
        k2.b = p2;
        k.e.addElement(k2);
        ((b)object).o = (byte)((((b)object).o + n2) % 100);
        if (bl4) {
            boolean bl5 = false;
            Object object5 = object;
            f2 = object4;
            object2 = f.a(65);
            a2 = ((m)f2).a(((b)object5).k.e, (String)object2, ((m)f2).C, 1500);
            ((m)f2).a(((b)object5).k.e, (String)object2, ((m)f2).C, 1500).s = h.p;
            a2.g = object5;
            a2.u = h.g;
            a2.t = h.g;
            object4 = new k();
            new k().c = (byte)-99;
            object = new p(2);
            new p(2).k = object5;
            ((p)object).l = a2;
            ((k)object4).b = object;
            k.e.addElement(object4);
            ((b)object5).j = (byte)(((b)object5).j + 1);
            a a3 = super.a(b.a(((b)object5).h()), (b)object5, false);
            object4 = new k();
            new k().c = (byte)-99;
            object = new p(2);
            new p(2).k = object5;
            ((p)object).l = a3;
            ((k)object4).b = object;
            k.e.addElement(object4);
        }
    }

    private a a(byte[] byArray, b b2, boolean bl) {
        if (b2.j == b.a() - 1) {
            h.g(b2.k.e + "\u7b49\u7ea7\u5df2\u8fbe\u5230\u4e0a\u965025,\u6309'0'\u53ef\u63d0\u5347\u7b49\u7ea7\u4e0a\u9650\uff01");
        }
        a a2 = new a(31, 12, 3);
        int n2 = byArray.length;
        o[] oArray = new o[n2];
        String[] stringArray = new String[n2];
        String[] stringArray2 = new String[n2];
        String[] stringArray3 = new String[n2];
        for (int i2 = 0; i2 < n2; ++i2) {
            switch (i2) {
                case 0: {
                    oArray[i2] = this.ar.b[1];
                    break;
                }
                case 1: {
                    oArray[i2] = this.ar.b[5];
                    break;
                }
                case 2: {
                    oArray[i2] = this.ar.b[6];
                    break;
                }
                case 3: {
                    oArray[i2] = this.ar.b[2];
                    break;
                }
                case 4: {
                    oArray[i2] = this.ar.b[4];
                    break;
                }
                case 5: {
                    oArray[i2] = this.ar.b[7];
                    break;
                }
                case 6: {
                    oArray[i2] = this.ar.b[0];
                    break;
                }
                case 7: {
                    oArray[i2] = this.ar.b[3];
                }
            }
            byte by = b2.d[i2];
            byte by2 = byArray[i2];
            int n3 = b.b((byte)i2);
            if (by >= n3) {
                by2 = 0;
            }
            n3 = by + by2;
            b2.d[i2] = (byte)n3;
            stringArray[i2] = String.valueOf(by);
            stringArray2[i2] = String.valueOf(by2);
            stringArray3[i2] = String.valueOf(n3);
        }
        a2.a(stringArray, oArray, stringArray2, stringArray3, false);
        a2.a(this.an, this.aC, 3);
        a2.b = this;
        a2.g = b2;
        a2.u = h.g;
        a2.t = h.g;
        return a2;
    }

    private void c(b b2, b b3) {
        int n2;
        this.bz = false;
        b2.y = true;
        b3.y = true;
        int n3 = 1;
        int n4 = 1;
        if (b2.l != null) {
            n3 = g.a(b2.l.a);
        }
        if (b3.l != null) {
            n4 = g.a(b3.l.a);
        }
        boolean bl = b3.a(b3.l, b2, (int)b2.f, b2.g);
        for (n2 = 0; n2 < n3; ++n2) {
            this.d(b2, b3);
            if (b3.e > 0) continue;
            return;
        }
        if (bl && b3.y) {
            for (n2 = 0; n2 < n4; ++n2) {
                this.d(b3, b2);
                if (b2.e > 0) continue;
                return;
            }
        }
        if (b.a(b2, b3)) {
            for (n2 = 0; n2 < n3; ++n2) {
                this.d(b2, b3);
                if (b3.e > 0) continue;
                return;
            }
            return;
        }
        if (bl && b.a(b3, b2) && b3.y) {
            for (n2 = 0; n2 < n4; ++n2) {
                this.d(b3, b2);
                if (b2.e > 0) continue;
                return;
            }
        }
    }

    /*
     * Exception decompiling
     */
    private int d(b var1_1, b var2_2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Statement already marked as first in another block
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.markFirstStatementInBlock(Op03SimpleStatement.java:461)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.Misc.markWholeBlock(Misc.java:251)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.ConditionalRewriter.considerAsSimpleIf(ConditionalRewriter.java:673)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.ConditionalRewriter.identifyNonjumpingConditionals(ConditionalRewriter.java:56)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:722)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doClass(Driver.java:84)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:78)
         *     at software.coley.recaf.services.decompile.cfr.CfrDecompiler.decompileInternal(CfrDecompiler.java:61)
         *     at software.coley.recaf.services.decompile.AbstractJvmDecompiler.decompile(AbstractJvmDecompiler.java:49)
         *     at java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:104)
         *     at java.base/java.lang.reflect.Method.invoke(Method.java:565)
         *     at org.jboss.weld.bean.proxy.AbstractBeanInstance.invoke(AbstractBeanInstance.java:39)
         *     at org.jboss.weld.bean.proxy.ProxyMethodHandler.invoke(ProxyMethodHandler.java:109)
         *     at software.coley.recaf.services.decompile.Decompiler$JvmDecompiler$1269202896$Proxy$_$$_WeldClientProxy.decompile(Unknown Source)
         *     at software.coley.recaf.services.decompile.DecompilerManager.lambda$decompile$2(DecompilerManager.java:156)
         *     at java.base/java.util.concurrent.CompletableFuture$AsyncSupply.run(CompletableFuture.java:1814)
         *     at software.coley.recaf.util.threading.ThreadUtil.lambda$wrap$2(ThreadUtil.java:250)
         *     at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1095)
         *     at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:619)
         *     at java.base/java.lang.Thread.run(Thread.java:1447)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    private boolean t() {
        return k.e.size() == 0 && this.I && f.ak.T == this;
    }

    /*
     * WARNING - void declaration
     */
    private void a(int n2, boolean bl, boolean bl2, boolean bl3) {
        void var4_7;
        h.h();
        ad = new Vector();
        this.J = true;
        this.aZ = false;
        this.aX = false;
        this.az = null;
        this.cK[2] = 0;
        this.cK[1] = 0;
        this.G = 1;
        this.F = 0;
        if (var4_7 == false) {
            this.cp = (byte)-1;
        }
        this.b(bl);
        this.de = null;
        this.cV = null;
        this.cW = null;
        this.cT = null;
        this.cU = null;
        this.cY = null;
        this.cO = null;
        this.T = null;
        this.ab = null;
        this.bD = null;
        this.aH = true;
        this.bC = null;
        if (n2 != 99) {
            this.bC = m.a((int)this.bs, false, (int)this.O);
        }
        this.aj = null;
        m.d(n2);
        if (var4_7 == false) {
            this.e(n2);
            if (bl2) {
                int dataInputStream = n2;
                m m2 = this;
                try {
                    DataInputStream dataInputStream2 = new DataInputStream(h.c("p" + dataInputStream));
                    m2.a(dataInputStream2);
                    dataInputStream2.close();
                }
                catch (Exception exception) {}
            }
            s.c();
            s.a(n2);
        }
        this.L = false;
        this.M = false;
        this.aI = false;
        this.N = false;
    }

    private void c(byte by) {
        if (by == -1) {
            return;
        }
        this.bB[by & 0xFF] = true;
    }

    private void u() {
        this.as = null;
        this.at = null;
        this.l();
        this.bE = null;
        System.gc();
        this.C = this.am - A;
        this.aC = this.C >> 1;
        h.h();
        this.aD = (byte)11;
        this.D = 0;
    }

    private void v() {
        this.bg = null;
        System.gc();
        try {
            int n2 = -2;
            if (this.bm == 1) {
                n2 = 0;
            } else if (this.bm == 2) {
                n2 = 1;
            }
            this.bg = new o[200];
            for (int i2 = 0; i2 < 200; ++i2) {
                int n3 = i2;
                m m2 = this;
                if (!(n3 >= m2.bB.length ? false : m2.bB[n3])) continue;
                this.bg[i2] = i2 < 10 ? o.a("map_0" + i2, n2) : o.a("map_" + i2, n2);
            }
            if (this.aF == 80) {
                i.b();
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public final int j() {
        if (this.aF == 99) {
            return 5;
        }
        if (this.F == 2) {
            return 3;
        }
        if (this.aF >= 80 || this.aF == 5) {
            return 1;
        }
        return 2;
    }

    private void b(boolean bl) {
        if (bl) {
            this.n = new Vector();
            t.c = new Vector();
            b.b = 5000;
        }
        this.z = null;
        this.p = null;
        this.o = null;
    }

    private void e(int n2) {
        try {
            int n3;
            int n4;
            DataInputStream dataInputStream = new DataInputStream(h.c("m" + n2));
            this.T = null;
            this.ab = null;
            this.bD = null;
            this.V = dataInputStream.readByte();
            this.U = dataInputStream.readByte();
            this.T = new byte[this.U][this.V];
            this.ab = new byte[this.U][this.V];
            this.bD = new byte[this.U][this.V];
            this.bB = new boolean[255];
            int n5 = 0;
            byte[][] byArray = new byte[40][2];
            for (n4 = 0; n4 < this.U; ++n4) {
                for (n3 = 0; n3 < this.V; ++n3) {
                    this.T[n4][n3] = dataInputStream.readByte();
                    if (n2 == -1) continue;
                    this.c(this.T[n4][n3]);
                    byte by = m.g(n3, n4);
                    if (by < 0) continue;
                    this.c(by);
                    byArray[n5][0] = (byte)n3;
                    byArray[n5][1] = (byte)n4;
                    ++n5;
                }
            }
            if (n2 != -1) {
                this.bh = new byte[n5][];
                for (n4 = 0; n4 < n5; n4 = (int)((short)(n4 + 1))) {
                    this.bh[n4] = byArray[n4];
                }
                n4 = dataInputStream.read();
                if (n4 > 0) {
                    cL = new byte[n4][7];
                    block11: for (n3 = 0; n3 < n4; ++n3) {
                        boolean bl = false;
                        n2 = 0;
                        m.cL[n3][0] = dataInputStream.readByte();
                        m.cL[n3][1] = dataInputStream.readByte();
                        m.cL[n3][2] = dataInputStream.readByte();
                        switch (cL[n3][0]) {
                            case 1: {
                                m.cL[n3][3] = dataInputStream.readByte();
                                continue block11;
                            }
                            case 4: {
                                n2 = dataInputStream.readInt();
                                bl = true;
                            }
                            case 2: {
                                n5 = dataInputStream.readInt();
                                if (bl) {
                                    n5 = h.a(n2, n5);
                                }
                                m.cL[n3][3] = (byte)(n5 >>> 24);
                                m.cL[n3][4] = (byte)(n5 >> 16);
                                m.cL[n3][5] = (byte)(n5 >> 8);
                                m.cL[n3][6] = (byte)n5;
                                continue block11;
                            }
                            case 3: {
                                n2 = h.b(100);
                                n5 = -1;
                                int n6 = dataInputStream.readByte();
                                byte[] byArray2 = new byte[n6];
                                byte[] byArray3 = new byte[n6];
                                for (int i2 = 0; i2 < n6; ++i2) {
                                    byArray2[i2] = dataInputStream.readByte();
                                    byArray3[i2] = dataInputStream.readByte();
                                    if (n2 >= 0 && n2 < byArray3[i2]) {
                                        n5 = byArray2[i2];
                                    }
                                    n2 -= byArray3[i2];
                                }
                                m.cL[n3][3] = n5;
                            }
                        }
                    }
                }
                this.bk = dataInputStream.readByte();
                this.bl = dataInputStream.readByte();
                this.bm = dataInputStream.readByte();
                this.bn = dataInputStream.readByte();
            }
            this.bi = this.V << 4;
            this.bj = this.U << 4;
            dataInputStream.close();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    private void a(DataInputStream dataInputStream) {
        byte[][] byArray = new byte[this.U][this.V];
        int n2 = dataInputStream.readByte();
        for (int i2 = 0; i2 < n2; ++i2) {
            int n3;
            int n4;
            byte by = dataInputStream.readByte();
            byte by2 = dataInputStream.readByte();
            byte[] byArray2 = new byte[8];
            if (by == 0) {
                dataInputStream.read(byArray2);
            }
            byte by3 = dataInputStream.readByte();
            byte by4 = dataInputStream.readByte();
            if (by4 > 0) {
                by4 = (byte)(by4 - 1);
            }
            byte by5 = dataInputStream.readByte();
            byte by6 = dataInputStream.readByte();
            byte by7 = dataInputStream.readByte();
            byte by8 = dataInputStream.readByte();
            byte[] byArray3 = new byte[3];
            dataInputStream.read(byArray3);
            if (by8 == 1) {
                by8 = h.a(2);
                for (n4 = 0; n4 < byArray3.length; ++n4) {
                    if (n4 == by8) continue;
                    byArray3[n4] = -1;
                }
            }
            by8 = dataInputStream.readByte();
            n4 = dataInputStream.readByte();
            int n5 = -1;
            int n6 = -1;
            if (n4 == 0) {
                n5 = dataInputStream.readByte();
                n6 = dataInputStream.readByte();
            } else {
                byte by9;
                byte by10;
                int n7;
                int n8 = 0;
                for (n7 = 0; n7 < n4; ++n7) {
                    n3 = dataInputStream.readByte();
                    by10 = dataInputStream.readByte();
                    by9 = dataInputStream.readByte();
                    byte by11 = dataInputStream.readByte();
                    while (n3 <= by9) {
                        for (byte by12 = by10; by12 <= by11; by12 = (byte)(by12 + 1)) {
                            if (byArray[by12][n3] == 1 || byArray[by12][n3] == 2) continue;
                            byArray[by12][n3] = 2;
                            ++n8;
                        }
                        n3 = (byte)(n3 + 1);
                    }
                }
                if (n8 != 0) {
                    n7 = h.b(n8);
                    n3 = 0;
                    for (by10 = 0; by10 < this.V; by10 = (byte)(by10 + 1)) {
                        for (by9 = 0; by9 < this.U; by9 = (byte)(by9 + 1)) {
                            if (byArray[by9][by10] != 2) continue;
                            if (n3 == n7) {
                                n5 = by10;
                                n6 = by9;
                            }
                            ++n3;
                            byArray[by9][by10] = 0;
                        }
                    }
                }
            }
            if (n5 == -1 || n6 == -1) continue;
            byArray[n6][n5] = 1;
            b b2 = null;
            if (by5 != 2) {
                b2 = this.b(by3);
            }
            if (b2 != null) {
                b2.r = by6;
                b2.a(n5, n6);
                continue;
            }
            b b3 = b.a(by3, by2, by5, n5, n6);
            b.a(by3, by2, by5, n5, n6).j = by4;
            b3.d = byArray2;
            for (n3 = 0; n3 < byArray3.length; ++n3) {
                b3.a(byArray3[n3], (byte)-1);
            }
            b3.m = t.a(by8);
            b3.b(b3.m);
            b3.r = by6;
            b3.c = by7;
            if (by == 1) {
                b3.i();
            }
            b.a(b3);
        }
    }

    public final void a(byte[][] byArray, int n2) {
        for (n2 = 0; n2 < this.U; ++n2) {
            for (int i2 = 0; i2 < this.V; ++i2) {
                byArray[n2][i2] = 0;
            }
        }
    }

    private void d(b b2) {
        this.d((byte)1);
        this.aH = true;
        this.a(this.ab, 0);
        b2.a(this.ab);
        this.K = true;
        this.l.a(this.cw[2]);
    }

    private static Vector a(b b2, Vector vector, byte by) {
        Vector<t> vector2 = new Vector<t>();
        for (int i2 = 0; i2 < vector.size(); ++i2) {
            t t2 = (t)vector.elementAt(i2);
            if (by == 3) {
                if (!b.a(b2, t2, (byte)0)) continue;
                vector2.addElement(t2);
                continue;
            }
            if (by == 4) {
                if (!b.a(b2, t2, (byte)2)) continue;
                vector2.addElement(t2);
                continue;
            }
            if (by != 5) continue;
            vector2.addElement(t2);
        }
        return vector2;
    }

    private Vector a(b b2, byte by) {
        Vector<t> vector = new Vector<t>();
        for (int i2 = 0; i2 < b2.n.size(); ++i2) {
            t t2 = (t)b2.n.elementAt(i2);
            if (by == 2 && !b.a(b2, t2, (byte)4)) continue;
            if (by == 2 && t2.a.a(26)) {
                Object var6_6 = null;
                continue;
            }
            if (by == 0 && !b.a(b2, t2, (byte)3)) continue;
            byte by2 = b.a(t2, 4);
            byte by3 = b.a(t2, 5);
            if (by == 2) {
                if (this.a(b2, (int)by2, (int)by3, by, null).length <= 0) continue;
                vector.addElement(t2);
                continue;
            }
            if (b2.a(t2, (int)b2.f, (int)b2.g, (int)by2, (int)by3, by).length <= 0) continue;
            vector.addElement(t2);
        }
        return vector;
    }

    public final b[] a(b b2, int n2, int n3, byte by, t t2) {
        Vector<b> vector = new Vector<b>();
        int n4 = this.n.size();
        for (int i2 = 0; i2 < n4; ++i2) {
            b b3 = (b)this.n.elementAt(i2);
            if (b3.c((byte)1) || by == 0 && this.E[b3.q] == this.E[b2.q] || by == 2 && this.E[b3.q] != this.E[b2.q] || by == 3 && b3.q != b2.q) continue;
            int n5 = Math.abs(b3.f - b2.f) + Math.abs(b3.g - b2.g);
            if (t2 != null) {
                byte by2 = b.a(t2, 7);
                if (by2 == 2) {
                    if (Math.abs(b3.f - b2.f) > 1 || Math.abs(b3.g - b2.g) > 1) {
                        continue;
                    }
                } else if (by2 == 4) {
                    if (Math.abs(b3.f - b2.f) > 2 || Math.abs(b3.g - b2.g) > 2) {
                        continue;
                    }
                } else if (by2 != 1 ? by2 == 3 && (n5 < 0 || n5 > 2) : n5 < 0 || n5 > 1) continue;
                vector.addElement(b3);
                continue;
            }
            if (n5 < n2 || n5 > n3) continue;
            vector.addElement(b3);
        }
        Object[] objectArray = new b[vector.size()];
        vector.copyInto(objectArray);
        return objectArray;
    }

    private a a(byte[] byArray, String[] stringArray, r r2, f f2) {
        int n2;
        String[] stringArray2 = null;
        if (byArray != null) {
            stringArray2 = new String[byArray.length];
            for (n2 = 0; n2 < byArray.length; ++n2) {
                stringArray2[n2] = stringArray[byArray[n2]];
            }
        } else {
            stringArray2 = stringArray;
        }
        n2 = 0;
        int n3 = 20;
        int n4 = 11;
        if (r2.h + this.aO > this.an) {
            n2 = this.al;
            n3 = 24;
            n4 = 7;
        }
        a a2 = new a(11, 12, n4);
        a2.a(stringArray2, n2, 14, -1, this.C - 14, n3, 0, this.a);
        a2.y = false;
        a2.t = h.g;
        a2.q = 100;
        m.a(a2);
        a2.a(f2);
        f.ak.a(a2);
        return a2;
    }

    /*
     * WARNING - void declaration
     */
    private void a(Vector vector, byte by, boolean bl, f f2) {
        void var4_8;
        int n2;
        if (vector.size() <= 0) {
            return;
        }
        this.bf = by;
        t t2 = (t)vector.elementAt(0);
        this.a(t2, (int)A, bl);
        int n22 = 0;
        int n3 = 20;
        byte by2 = 11;
        if (this.o.u.h + this.aO > this.an) {
            n22 = this.al;
            n2 = 24;
            by2 = 7;
        }
        this.dK = this.a(this.o, vector, n22, 14, -1, this.C - 14, false, this.a, (byte)12, by2, n2);
        this.dK.y = false;
        this.dI.a(this.dK, this.dK.E, this.dK.F, 0);
        this.dK.u = h.f;
        this.dK.t = h.h;
        this.dI.a((f)var4_8);
        m.a(this.dK);
        this.dI.a((byte)0, true);
        f.ak.a(this.dI);
    }

    public final void a(Graphics graphics) {
        if (this.aD == 37) {
            this.b(graphics, h.l);
            if (this.eH != null) {
                this.eH.a(graphics, this.an, this.ao, 3);
            }
            graphics.setColor(h.m);
            int n2 = this.am - h.ac;
            graphics.drawString(f.a(34), this.al, n2, 24);
            graphics.drawString(f.a(147), 0, n2, 20);
            this.d(graphics);
            return;
        }
        if (this.aD == 34) {
            this.b(graphics, h.a);
            graphics.setColor(h.p);
            graphics.drawString(f.a(113), this.an, this.ao - 10, 17);
            graphics.setClip(0, 0, this.al, this.am);
            this.d(graphics);
            return;
        }
        if (this.aD == 3) {
            this.e(graphics);
            graphics.setFont(h.Y);
            int n3 = 0;
            boolean bl = false;
            boolean bl2 = false;
            boolean bl3 = false;
            n3 = this.ao;
            graphics.setColor(h.H);
            if (this.aQ > 0) {
                graphics.drawString(this.aQ + "%", this.an, n3, 33);
            }
            a.a(graphics, 2, n3 + 2, this.aQ * (this.al - 6) / 100, 3);
            return;
        }
        if (this.aD == 36) {
            this.i(graphics);
            return;
        }
        if (this.aD == 35) {
            this.g(graphics);
            return;
        }
        if (this.aD == 8) {
            return;
        }
        if (this.aD == 4) {
            if (this.bx != 0) {
                if (this.bx < 4 || this.aV) {
                    this.c(graphics);
                    return;
                }
                this.b(graphics, 273492);
                int n4 = 0;
                n4 = this.aC;
                if (this.am <= 128) {
                    n4 -= 3;
                }
                this.as.a(graphics, this.aB, n4, 3);
                if (this.at != null && this.S % 100L == 0L) {
                    this.at.a(graphics, this.aB, n4, 3);
                }
                if ((n4 = this.aC + (this.as.b >> 1) - 2) > this.C) {
                    n4 = this.C - 2;
                }
                if (f.ak.T != this) {
                    this.S += 50L;
                    return;
                }
                if (this.aU) {
                    int n5 = h.l;
                    int n6 = h.m;
                    int n7 = 33;
                    int n8 = n4;
                    int n9 = this.aB;
                    String string = f.a(36);
                    Graphics graphics2 = graphics;
                    graphics2.setFont(h.Y);
                    graphics2.setColor(n5);
                    graphics2.drawString(string, n9 - 1, n8 - 1, 33);
                    graphics2.drawString(string, n9 - 1, n8 + 1, 33);
                    graphics2.drawString(string, n9 + 1, n8 + 1, 33);
                    graphics2.drawString(string, n9 + 1, n8 - 1, 33);
                    graphics2.setColor(n6);
                    graphics2.drawString(string, n9, n8, 33);
                }
                if (n4 + h.ac <= this.C) {
                    graphics.setFont(h.Y);
                    graphics.setColor(h.m);
                    graphics.drawString(f.a(37), this.aB, this.C, 33);
                }
            }
            return;
        }
        if (this.aD == 17) {
            this.f(graphics);
            return;
        }
        if (this.aV) {
            this.c(graphics);
            return;
        }
        if (this.aX) {
            if (this.aY >= 6) {
                this.c(graphics);
                return;
            }
            m.a(graphics, h.a, this.aY, 6, 0, 0, 0, this.al, this.am);
            return;
        }
        if (this.N) {
            graphics.setClip(0, 0, this.al, this.am);
            this.e(graphics);
        } else if (this.D == 14 && this.aW >= 1) {
            graphics.setClip(0, 0, this.al, this.am);
            this.e(graphics);
        } else if (this.D == 10 && this.aW >= 1) {
            graphics.setClip(0, 0, this.al, this.am);
            this.e(graphics);
        } else {
            Object object;
            int n10;
            int n11;
            graphics.setClip(0, 0, this.B, this.C);
            if (this.bi < this.B || this.bj < this.C) {
                graphics.setColor(h.a);
                graphics.fillRect(0, 0, this.B, this.C);
            }
            if (this.D == 20) {
                this.b(graphics);
            } else {
                if (this.ah) {
                    n11 = h.d() % 10;
                    if (this.df) {
                        n11 = 0;
                    }
                    n10 = h.d() % 4;
                    graphics.translate(n11, n10);
                    this.h(graphics);
                    graphics.translate(-n11, -n10);
                } else {
                    this.h(graphics);
                }
                if (this.di) {
                    graphics.setColor(this.dk);
                    graphics.fillRect(0, 0, this.B, this.C);
                }
                n11 = 0;
                int n12 = this.n.size();
                for (n10 = 0; n10 < n12; ++n10) {
                    object = (b)this.n.elementAt(n10);
                    if (((b)object).c((byte)1)) continue;
                    if (object == this.u && this.v != null && ((b)object).g == this.v.g) {
                        n11 = 1;
                        continue;
                    }
                    ((b)object).a(graphics, this.aO, this.aP);
                }
                if (n11 != 0 && this.u != null) {
                    this.u.a(graphics, this.aO, this.aP);
                    if (this.t != null) {
                        this.t.a(graphics, this.aO, this.aP);
                    }
                }
                if (this.J) {
                    graphics.setClip(0, 0, this.al, this.am);
                    this.l.a(graphics, this.aO + 8, this.aP + 8, 3);
                }
            }
            n10 = ad.size();
            for (n11 = 0; n11 < n10; ++n11) {
                Object e2 = ad.elementAt(n11);
                if (e2 instanceof j) {
                    graphics.setClip(0, 0, this.al, this.am);
                    object = (j)e2;
                    ((j)object).a(graphics, this.aO, this.aP + ((j)object).l);
                    continue;
                }
                object = (r)e2;
                ((r)object).a(graphics, this.aO, this.aP);
            }
            graphics.setClip(0, 0, this.al, this.am);
            if (this.f != null) {
                this.a(graphics, this.f.f);
            } else {
                this.a(graphics, 0);
            }
        }
        if (this.t()) {
            this.d(graphics);
        }
        if (this.ai && (this.dl & 1) == 0) {
            graphics.setColor(this.dm);
            graphics.fillRect(0, 0, this.al, this.am);
        }
        if (this.aZ) {
            m.a(graphics, h.a, this.bb, 6, 1, 0, 0, this.al, this.am);
        }
    }

    private void a(Graphics graphics, int n2) {
        graphics.setFont(h.Y);
        int n3 = n2;
        int n4 = this.C;
        int n5 = 0;
        n5 = h.g;
        int n6 = h.f;
        if (this.r != null && this.r.q == 2) {
            n5 = h.j;
            n6 = h.i;
        }
        a.a(graphics, 0, n4, this.B, A, 14, n6, n5, 0, 5, 1, 12, 3, true);
        graphics.setClip(0, 0, this.al, this.am);
        n4 += 5;
        if (this.D == 20) {
            n2 = this.am - n4 - h.ac >> 1;
            h.a(graphics, h.m);
            graphics.drawString(l.b(this.bt), this.an, n4 + n2, 17);
            return;
        }
        if (this.r != null) {
            h.a(graphics, h.m);
            h.a(graphics, this.r.k.e, n3, n4, 0);
            if ((n3 += h.Y.stringWidth(this.r.k.e) + 5) < 40) {
                n3 = 40;
            }
            n5 = this.am - n4 - 24 >> 1;
            this.r.a(graphics, n3, n4 + n5, 0, this.r.e, -1, true, true, true);
            n3 = n2;
            n4 = this.am - 13 - 1;
            this.a(graphics, 13, n3, n4, 0);
            h.a(graphics, String.valueOf(this.r.j + 1), n3 += 18, n4 + 6, 0, 6);
            return;
        }
        if (this.aD == 36) {
            n2 = this.am - n4 - h.ac >> 1;
            h.a(graphics, h.p);
            graphics.drawString(f.a(105), this.an, n4 + n2, 17);
            return;
        }
        n3 = n2;
        n5 = this.am - n4 - 16 >> 1;
        this.bg[this.T[this.Q][this.P] & 0xFF].a(graphics, n3, n4 += n5);
        this.a(graphics, 11, n3 += 16, (n4 += 16) - 13, 20);
        n3 += 26;
        n2 = u.a(this.P, this.Q);
        String string = String.valueOf(n2);
        if (n2 >= 0) {
            h.a(graphics, "+", n3, n4 - 6, 0, 6);
            n3 += h.a((byte)0, "+");
        }
        h.a(graphics, string, n3, n4 - 6, 0, 6);
        this.a(graphics, 2, n3 += h.a((byte)0, string), n4 - 13, 20);
        n3 += 26;
        n2 = u.b(this.P, this.Q);
        string = String.valueOf(n2);
        if (n2 >= 0) {
            h.a(graphics, "+", n3, n4 - 6, 0, 6);
            n3 += h.a((byte)0, "+");
        }
        h.a(graphics, string, n3, n4 - 6, 0, 6);
    }

    private boolean a(b b2, int n2, int n3) {
        if (b2 == null) {
            return false;
        }
        if (this.d(n2, n3) != null) {
            return false;
        }
        return u.a(b2, n2, n3) <= 60;
    }

    public final o b(int n2) {
        if (this.bE == null) {
            this.bE = new o[40];
        }
        for (int i2 = 0; i2 < 40; ++i2) {
            this.bE[i2] = null;
        }
        System.gc();
        if (n2 < 0 || n2 >= this.bE.length) {
            return null;
        }
        try {
            if (this.bE[n2] == null) {
                this.bE[n2] = n2 < 10 ? o.a("portraits_0" + n2) : o.a("portraits_" + n2);
            }
        }
        catch (Exception exception) {
            return null;
        }
        return this.bE[n2];
    }

    private a a(f f2, byte by) {
        a a2 = new a(15, 15, 15);
        new a(15, 15, 15).aa = this.am;
        a a3 = new a(10, 0, 15);
        new a(10, 0, 15).u = h.L;
        a3.t = h.M;
        a3.a(null, f.a(32), this.B, -1);
        a2.a(a3, 0, 0, 20);
        int n2 = a3.H;
        String[] stringArray = h.W;
        int n3 = (this.am - n2) / stringArray.length;
        a[] aArray = new a[stringArray.length];
        this.bG = new a[stringArray.length];
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            int n4 = 8;
            if (i2 != 0) {
                n4 = 9;
            }
            if (i2 != 2) {
                n4 |= 2;
            }
            aArray[i2] = new a(10, n4, 15);
            if (this.B <= 128) {
                aArray[i2].a(null, stringArray[i2].substring(2), this.aB, n3);
            } else {
                aArray[i2].a(null, stringArray[i2], this.aB, n3);
            }
            a2.a(aArray[i2], 0, n2, 20);
            aArray[i2].t = aArray[i2].u = h.d;
            n4 = 4;
            if (i2 != 0) {
                n4 = 5;
            }
            if (i2 != 2) {
                n4 |= 2;
            }
            this.bG[i2] = new a(14, n4, 15);
            this.bG[i2].a(this.ca, this.aB, aArray[i2].H);
            this.bG[i2].J = h.X[i2] ? 0 : 1;
            this.bG[i2].t = this.bG[i2].u = h.d;
            a2.a(this.bG[i2], this.an, n2, 20);
            n2 += aArray[i2].H;
        }
        a2.W = 2;
        a2.a(f2);
        f.ak.a(a2);
        return a2;
    }

    private void a(String string, String string2, byte by, a a2) {
        byte by2;
        this.bK = by;
        this.bH = new a(15, 15, 15);
        this.bH.aa = this.am;
        byte by3 = 1;
        if (by == 1) {
            by3 = 8;
        } else if (by == 4) {
            by3 = l.g.size();
        }
        String[] stringArray = new String[by3];
        for (by2 = 1; by2 <= by3; ++by2) {
            stringArray[by2 - 1] = string + " " + by2 + "/" + by3;
        }
        this.bI = new a(14, 12, 15);
        this.bI.a(stringArray, this.B, -1);
        this.bI.u = h.N;
        this.bI.t = h.O;
        this.bJ = new a(10, 12, 15);
        by2 = 3;
        if (this.bK == 4) {
            this.bJ.ab = 1;
            by2 = 2;
        }
        this.bJ.a(null, null, string2, this.B, this.am - this.bI.H, by2);
        this.bJ.t = this.bJ.u = h.d;
        int n2 = 0;
        this.bH.a(this.bI, this.aB, 0, 17);
        n2 = 0 + this.bI.H;
        this.bH.a(this.bJ, this.aB, n2, 17);
        this.bH.a((f)a2);
        this.bH.Y = true;
        f.ak.a(this.bH);
    }

    private a a(String string, String string2, a a2, f f2) {
        f f3 = ((m)f3).a(null, string2, ((m)f3).C, -1);
        ((a)f3).a((byte)0, true);
        ((a)f3).a(f2);
        ((a)f3).u = h.v;
        ((a)f3).f = a2;
        f.ak.a(f3);
        return f3;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(a object, int n2, String object2, byte by) {
        Object object3;
        int n3;
        block283: {
            boolean bl;
            boolean bl2;
            block282: {
                block280: {
                    boolean bl3;
                    block281: {
                        block276: {
                            block278: {
                                int n4;
                                Vector<g> vector;
                                boolean bl4;
                                byte by2;
                                m m2;
                                block277: {
                                    try {
                                        block287: {
                                            block279: {
                                                block289: {
                                                    block290: {
                                                        block288: {
                                                            block284: {
                                                                block286: {
                                                                    block285: {
                                                                        if (object == this.eE) {
                                                                            if (by == 0) {
                                                                                this.bd = (t)this.eG.elementAt(this.eF.J);
                                                                                f.ak.a(this);
                                                                                boolean bl5 = m.k(9);
                                                                                if (bl5 && this.bd != null) {
                                                                                    t.c.addElement(this.bd);
                                                                                    this.a(f.a(51), this.bd.a.h);
                                                                                }
                                                                            }
                                                                            this.E();
                                                                            this.eE = null;
                                                                            this.eF = null;
                                                                            this.eG = null;
                                                                            return;
                                                                        }
                                                                        if (this.eE != null && object == this.eF) {
                                                                            t t2;
                                                                            if (by != 2) {
                                                                                if (by != 3) return;
                                                                            }
                                                                            t t3 = t2 = (t)this.eG.elementAt(this.eF.J);
                                                                            object = this;
                                                                            ((m)object).a(t3, -1, false);
                                                                            return;
                                                                        }
                                                                        if (object == null) {
                                                                            if (by == 0) {
                                                                                f.ak.a(this);
                                                                            }
                                                                            this.eD = null;
                                                                            return;
                                                                        }
                                                                        if (object == null) {
                                                                            if (by == 0) {
                                                                                f.ak.a(this);
                                                                            }
                                                                            this.eB = null;
                                                                            return;
                                                                        }
                                                                        if (object == this.eC) {
                                                                            if (by == 0) {
                                                                                f.ak.a(this);
                                                                                f.ak.a((byte)-1);
                                                                            }
                                                                            this.eC = null;
                                                                            return;
                                                                        }
                                                                        if (object == this.ex) {
                                                                            if (by == 0) {
                                                                                t t4;
                                                                                this.eq[this.ew.J] = t4 = (t)this.ep.elementAt(this.ey.J);
                                                                                this.ew.B[this.ew.J] = t4.a.h;
                                                                                this.ew.m[this.ew.J] = this.ew.J == 3 ? h.B : h.p;
                                                                                this.L();
                                                                                this.K();
                                                                                this.I();
                                                                                f.ak.a(this.et);
                                                                                this.et.a();
                                                                                this.et.P = false;
                                                                            }
                                                                            this.E();
                                                                            this.ex = null;
                                                                            this.ey = null;
                                                                            this.ep = null;
                                                                            return;
                                                                        }
                                                                        if (this.ex != null && object == this.ey) {
                                                                            t t5;
                                                                            if (by != 2) {
                                                                                if (by != 3) return;
                                                                            }
                                                                            t t6 = t5 = (t)this.ep.elementAt(this.ey.J);
                                                                            object = this;
                                                                            ((m)object).a(t6, -1, false);
                                                                            return;
                                                                        }
                                                                        if (object == this.eu) {
                                                                            if (by != 0) break block276;
                                                                            m2 = this;
                                                                            b.b -= m2.es;
                                                                            int n5 = h.b(100);
                                                                            if (n5 < m2.er) {
                                                                                by = (byte)m2.O();
                                                                                by2 = -1;
                                                                                switch (by) {
                                                                                    case 1: {
                                                                                        by2 = 3;
                                                                                        break;
                                                                                    }
                                                                                    case 3: {
                                                                                        by2 = 7;
                                                                                        break;
                                                                                    }
                                                                                    case 7: {
                                                                                        by2 = 11;
                                                                                        break;
                                                                                    }
                                                                                    case 11: {
                                                                                        by2 = 16;
                                                                                        break;
                                                                                    }
                                                                                    case 16: {
                                                                                        by2 = 22;
                                                                                        break;
                                                                                    }
                                                                                    case 22: {
                                                                                        by2 = 30;
                                                                                        break;
                                                                                    }
                                                                                }
                                                                                bl4 = true;
                                                                                for (int i2 = 0; i2 < m2.eq.length; ++i2) {
                                                                                    byte by3;
                                                                                    if (m2.eq[i2] == null || (by3 = m2.eq[i2].a()) == 13 || by3 == 5) continue;
                                                                                    bl4 = false;
                                                                                }
                                                                                vector = new Vector<g>();
                                                                                break block277;
                                                                            }
                                                                            if (m2.eq[m2.eq.length - 1] != null) {
                                                                                t.c.removeElement(m2.eq[m2.eq.length - 1]);
                                                                            }
                                                                            m2.a(f.a(125), m2.et, m2.et, 1000, -1);
                                                                            break block278;
                                                                        }
                                                                        if (object == this.et) {
                                                                            if (by != 0) {
                                                                                if (by != 1) return;
                                                                                m m3 = this;
                                                                                this.et = null;
                                                                                m3.ev = null;
                                                                                m3.ew = null;
                                                                                m3.ep = null;
                                                                                m3.eq = null;
                                                                                m3.er = 0;
                                                                                m3.es = 0;
                                                                                return;
                                                                            }
                                                                            byte by4 = m.i(this.ew.J);
                                                                            switch (by4) {
                                                                                case 0: 
                                                                                case 1: {
                                                                                    this.a(this.et);
                                                                                    return;
                                                                                }
                                                                                case 2: {
                                                                                    if (!this.J()) return;
                                                                                    if (b.b < this.es) {
                                                                                        this.a(f.a(54), this.et, this.et, 1000, -1);
                                                                                        return;
                                                                                    }
                                                                                    object2 = "\n(\u5b8c\u6210\u540e\u4f1a\u81ea\u52a8\u8bb0\u5f55\u5230'\u5b58\u6863" + this.cp + "')";
                                                                                    this.eu = this.a(null, "\u786e\u8ba4\u8981\u5408\u6210\u5417\uff1f" + (String)(this.cp != -1 ? object2 : ""), this.et, (f)this.et);
                                                                                }
                                                                            }
                                                                            return;
                                                                        }
                                                                        if (object == this.ds) {
                                                                            if (by == 0) {
                                                                                f.ak.a(this);
                                                                                this.e(this.cx);
                                                                                this.H();
                                                                                this.ej = null;
                                                                                this.r = null;
                                                                            }
                                                                            this.ds = null;
                                                                            return;
                                                                        }
                                                                        if (object == this.dr) {
                                                                            if (by == 0) {
                                                                                if (this.av.k.b != 2) {
                                                                                    this.a(f.a(106), this.dr.b, this.du, 1500, -1);
                                                                                } else {
                                                                                    f.ak.a(this.dr.b);
                                                                                    this.n.removeElement(this.av);
                                                                                    this.f(this.dy);
                                                                                }
                                                                            }
                                                                            this.av = null;
                                                                            this.dr = null;
                                                                            return;
                                                                        }
                                                                        if (object == this.dq) {
                                                                            if (by == 0) {
                                                                                f.ak.a(this.dq.b);
                                                                                if (b.b < this.av.p.d) {
                                                                                    this.a(f.a(54), this.dq.b, this.dn, 1500, -1);
                                                                                } else if (this.z().size() >= 10) {
                                                                                    this.a(f.a(102), this.dq.b, this.dn, 1500, -1);
                                                                                } else {
                                                                                    b.b(this.av, (byte)2, (byte)0);
                                                                                    String string = Integer.toString(b.b -= this.av.p.d);
                                                                                    this.dH[0].a(null, string, this.an, -1);
                                                                                }
                                                                            }
                                                                            this.dq = null;
                                                                            return;
                                                                        }
                                                                        if (object == this.dp) {
                                                                            if (by != 0) return;
                                                                            this.av = (b)l.f.elementAt(this.do.J);
                                                                            if (((String)object2).equals(f.a(100))) {
                                                                                this.a(this.av, (f)object);
                                                                                return;
                                                                            }
                                                                            if (!((String)object2).equals(f.a(61))) return;
                                                                            this.dq = this.a(null, this.av.p.g + f.a(93, "" + this.av.p.d), this.dn, (f)this.dn);
                                                                            return;
                                                                        }
                                                                        if (object == this.dn) {
                                                                            if (by == 0) {
                                                                                this.dp = null;
                                                                                this.dp = new a(11, 12, 15);
                                                                                this.dp.a(this.bX, this.an, this.ao, -1, this.am, 3, 4, this.a);
                                                                                this.dp.y = false;
                                                                                this.dp.q = 100;
                                                                                this.dp.t = h.x;
                                                                                this.dp.u = h.w;
                                                                                this.dp.f = this.dn;
                                                                                this.dp.a((f)this.dn);
                                                                                f.ak.a(this.dp);
                                                                            }
                                                                            if (by != 1) return;
                                                                            m m4 = this;
                                                                            this.dn = null;
                                                                            m4.do = null;
                                                                            m4.dp = null;
                                                                            this.dH = null;
                                                                            this.av = null;
                                                                            l.f = null;
                                                                            return;
                                                                        }
                                                                        if (object == this.dt) {
                                                                            if (by == 0) {
                                                                                f.ak.a(this);
                                                                                this.b(this.o, this.z[this.y]);
                                                                                this.K = false;
                                                                                this.dM = null;
                                                                                this.E();
                                                                                f.ak.n();
                                                                            }
                                                                            this.dt = null;
                                                                            return;
                                                                        }
                                                                        if (object != this.dv) break block284;
                                                                        if (by != 0) break block285;
                                                                        if (this.dv.K == -1) {
                                                                            if (this.dy == 0) {
                                                                                this.dz = null;
                                                                                this.a((byte)1, this.du, this.dv.n[this.dv.J]);
                                                                                return;
                                                                            }
                                                                            this.dz = new a(11, 12, 3);
                                                                            int n6 = this.dx.F + this.dx.H / 2;
                                                                            int n7 = this.dx.H;
                                                                            if (this.am <= 160) {
                                                                                n6 = this.ao;
                                                                                n7 = this.am - 4;
                                                                            }
                                                                            this.dz.a(this.dy == 1 ? this.bV : this.bW, this.an, n6, -1, n7, 3, 4, this.a);
                                                                            this.dz.y = false;
                                                                            this.dz.t = h.x;
                                                                            this.dz.u = h.w;
                                                                            this.dz.f = this.du;
                                                                            this.dz.a((f)this.du);
                                                                            m.a(this.dz);
                                                                            f.ak.a(this.dz);
                                                                            this.dv.a((byte)1, true);
                                                                            this.dv.M = this.dv.N;
                                                                            break block286;
                                                                        } else if (this.dv.J != this.dv.K) {
                                                                            this.a(this.dv.n[this.dv.K], this.dv.n[this.dv.J], this.du);
                                                                        }
                                                                        break block286;
                                                                    }
                                                                    if (by == 1) {
                                                                        this.dv.J = this.dv.K;
                                                                        this.dv.N = this.dv.M;
                                                                        this.dv.K = -1;
                                                                        f.ak.a(this.dz);
                                                                        this.dv.a((byte)1, false);
                                                                    }
                                                                }
                                                                this.C();
                                                                return;
                                                            }
                                                            if (object == this.dz) {
                                                                if (by != 0) {
                                                                    if (by != 1) return;
                                                                    this.dv.a((byte)1, false);
                                                                    this.dz = null;
                                                                    return;
                                                                }
                                                                b b2 = this.dv.n[this.dv.J];
                                                                if (((String)object2).equals(f.a(117))) {
                                                                    l.g = new Vector();
                                                                    int n8 = 0;
                                                                    while (true) {
                                                                        if (n8 >= d.c.length) {
                                                                            if (l.g.size() <= 0) return;
                                                                            this.a(f.a(117), ((d)l.g.elementAt(0)).a(), (byte)4, (a)object);
                                                                            return;
                                                                        }
                                                                        if (d.c[n8] != null && d.c[n8].a != 0) {
                                                                            l.g.addElement(d.c[n8]);
                                                                        }
                                                                        ++n8;
                                                                    }
                                                                }
                                                                if (((String)object2).equals(f.a(59))) {
                                                                    if (b2.n.size() <= 0 && t.c.size() <= 0) {
                                                                        return;
                                                                    }
                                                                    this.a((byte)2, this.dz, b2);
                                                                    return;
                                                                }
                                                                if (((String)object2).equals(f.a(45))) {
                                                                    this.dv.a((byte)1, true);
                                                                    this.dv.K = this.dv.J;
                                                                    this.du.a();
                                                                    f.ak.a(this.du);
                                                                    return;
                                                                }
                                                                if (((String)object2).equals(f.a(44))) {
                                                                    this.a(b2, (f)object);
                                                                    return;
                                                                }
                                                                if (((String)object2).equals(f.a(103))) {
                                                                    object2 = f.a(104, b2.k.e + " " + b2.p.g);
                                                                    this.dv.a((byte)1, false);
                                                                    this.dz = null;
                                                                    this.av = b2;
                                                                    this.dr = this.a(null, (String)object2, this.du, (f)this.du);
                                                                    return;
                                                                }
                                                                if (!((String)object2).equals(f.a(137))) return;
                                                                if (b2.j >= b.a() - 1) return;
                                                                this.av = b2;
                                                                boolean bl6 = m.k(11);
                                                                if (!bl6) return;
                                                                f.ak.a(this);
                                                                if (this.av == null) return;
                                                                this.av.j = (byte)(this.av.j + 1);
                                                                a a2 = this.a(b.a(this.av.h()), this.av, false);
                                                                f.ak.a(a2);
                                                                this.av = null;
                                                                return;
                                                            }
                                                            if (this.dE != null && object == this.dF) {
                                                                if (by == 2 || by == 3) {
                                                                    if (this.dF.K >= 0) {
                                                                        return;
                                                                    }
                                                                    Vector vector2 = this.a(this.dF.J, this.dE.g);
                                                                    if (vector2.size() <= 0) {
                                                                        this.dF.J = (this.dF.J + 1) % 2;
                                                                        return;
                                                                    }
                                                                    this.dG.l = this.dF.J != 0;
                                                                    this.a(this.dE.g, vector2, true, this.dG);
                                                                    this.d(false);
                                                                } else if (by == 0) {
                                                                    if (this.dG.j == null) return;
                                                                    if (this.dG.j.size() <= 0) {
                                                                        return;
                                                                    }
                                                                    if (this.dD == 1) {
                                                                        this.d(true);
                                                                    }
                                                                    this.dF.J = this.dF.K = this.dF.J;
                                                                    this.dF.x = false;
                                                                    this.dF.d = false;
                                                                    this.dG.x = true;
                                                                    this.dG.d = true;
                                                                    if (this.dI != null) {
                                                                        this.dI.x = true;
                                                                    }
                                                                }
                                                                this.dG.a(this.dR, this.dT, this.dS, true, 0, this.dG.F, this.B, this.dG.H, 0, 0, this.a, true);
                                                                this.dI.x = this.dG.y = this.dG.x;
                                                                this.dE.a();
                                                                this.dE.P = false;
                                                                return;
                                                            }
                                                            if (this.dE == null || object != this.dG) break block287;
                                                            if (by != 2 && by != 3) break block288;
                                                            this.d(true);
                                                            break block279;
                                                        }
                                                        if (by != 0 && by != 1) break block279;
                                                        if (by != 0) break block289;
                                                        t t7 = (t)this.dG.j.elementAt(this.dG.J);
                                                        object2 = t7.a.h;
                                                        if (this.dD != 1) break block290;
                                                        if (this.dF.J == 0) {
                                                            short s2 = t7.a.k;
                                                            if (b.b < s2) {
                                                                this.a(f.a(54), this.dE, this.dE, 1500, -1);
                                                                return;
                                                            }
                                                            if (t.c.size() >= 20 && this.dE.g.n.size() >= 6) {
                                                                this.a(f.a(66, f.a(59)), this.dE, this.dE, 1500, -1);
                                                                return;
                                                            }
                                                            this.bU = this.a(null, (String)object2 + f.a(93, String.valueOf(s2)), this.dE, (f)this.dE);
                                                            break block279;
                                                        } else {
                                                            this.bU = this.a(null, f.a(68, new String[]{f.a(62), object2}), this.dE, (f)this.dE);
                                                        }
                                                        break block279;
                                                    }
                                                    if (this.dD == 2) {
                                                        if (this.dF.J == 0) {
                                                            if (this.dE.g.n.size() >= 6) {
                                                                this.a(f.a(53), this.dE, this.dE, 1500, -1);
                                                                return;
                                                            }
                                                            String[] stringArray = new String[]{f.a(94), object2};
                                                            this.bU = this.a(null, f.a(68, stringArray), this.dE, (f)this.dE);
                                                            break block279;
                                                        } else {
                                                            if (t.c.size() >= 20) {
                                                                this.a(f.a(66, f.a(59)), this.dE, this.dE, 1500, -1);
                                                                return;
                                                            }
                                                            this.bU = this.a(null, f.a(95, (String)object2), this.dE, (f)this.dE);
                                                        }
                                                    }
                                                    break block279;
                                                }
                                                if (by == 1) {
                                                    this.D();
                                                    return;
                                                }
                                            }
                                            this.dE.a();
                                            this.dE.P = false;
                                            return;
                                        }
                                        if (object == this.bU) {
                                            boolean bl7 = false;
                                            int n9 = -1;
                                            int n10 = 0;
                                            if (by == 0) {
                                                f.ak.a(this.bU.b);
                                                object = (t)this.dG.j.elementAt(this.dG.J);
                                                Object var2_14 = null;
                                                by = (byte)((t)object).a.k;
                                                b b3 = this.dE.g;
                                                if (this.dD == 1) {
                                                    if (this.dF.J == 0) {
                                                        boolean bl8 = b3.b((t)object);
                                                        b.b -= by;
                                                        if (!bl8) {
                                                            t.c.addElement(object);
                                                            this.a(f.a(53) + "\n" + f.a(55, f.a(59)), this.dE, this.dE, 800, 0);
                                                        }
                                                        n9 = this.dG.J;
                                                        n10 = this.dG.N;
                                                    } else {
                                                        if ((b.b += t.b((t)object)) >= 9999999) {
                                                            b.b = 9999999;
                                                        }
                                                        b3.n.removeElement(object);
                                                        if (b3.n.size() == 0) {
                                                            bl7 = true;
                                                        }
                                                    }
                                                    this.dH[0].a(null, String.valueOf(b.b), this.an, -1);
                                                } else if (this.dD == 2) {
                                                    if (this.dF.J == 0) {
                                                        b3.n.addElement(object);
                                                        t.c.removeElementAt(this.dG.J);
                                                        if (t.c.size() == 0) {
                                                            bl7 = true;
                                                        }
                                                    } else {
                                                        t.c.addElement(object);
                                                        b3.n.removeElement(object);
                                                        if (b3.n.size() == 0) {
                                                            bl7 = true;
                                                        }
                                                    }
                                                }
                                                b3.d();
                                                if (bl7) {
                                                    this.D();
                                                    this.dF.J = (this.dF.J + 1) % 2;
                                                }
                                                this.a(this.dE.g, this.a(this.dF.J, b3), true, this.dG);
                                                this.dG.a(this.dR, this.dT, this.dS, true, 0, this.dG.F, this.B, this.dG.H, 0, 0, this.a, true);
                                                if (n9 != -1) {
                                                    this.dG.J = n9;
                                                    this.dG.N = n10;
                                                }
                                                this.d(!bl7);
                                            }
                                            this.bU = null;
                                            return;
                                        }
                                        if (object == this.dE && by == 1) {
                                            if (this.dE.g != null) {
                                                this.dE.g.d();
                                            }
                                            if (this.dv != null) {
                                                this.C();
                                            }
                                            if (this.dz != null) {
                                                this.dz.a();
                                                this.dz.P = false;
                                            }
                                            this.dF = null;
                                            this.dG = null;
                                            this.dH = null;
                                            this.dE = null;
                                            this.E();
                                            return;
                                        }
                                        if (object == this.du && by == 1) {
                                            this.dv = null;
                                            this.dw = null;
                                            this.dx = null;
                                            this.du = null;
                                            this.E();
                                            return;
                                        }
                                        if (object == this.dA && by == 1) {
                                            if (this.dv != null) {
                                                this.C();
                                            }
                                            this.dA.g.d();
                                            this.dA.h.d();
                                            this.dC = null;
                                            this.dB = null;
                                            this.dA = null;
                                            if (this.D == 20) return;
                                            this.b(this.o);
                                            if (this.dM == null) return;
                                            this.dM.A = true;
                                            return;
                                        }
                                        if (object == this.dB) {
                                            if (by == 2 || by == 3) {
                                                this.dB.J = this.dC[0].L == 0 || this.dC[1].z ? 1 : this.dB.J;
                                                int n11 = this.dB.J = this.dC[1].L == 0 || this.dC[0].z ? 0 : this.dB.J;
                                                if (!this.dC[0].z && !this.dC[1].z && this.dC[0].L > 0 && this.dC[1].L > 0) {
                                                    for (int i3 = 0; i3 < this.dC.length; ++i3) {
                                                        this.dC[i3].x = false;
                                                        this.dC[i3].y = false;
                                                    }
                                                    this.dC[this.dB.J].y = true;
                                                    this.dC[this.dB.J].x = true;
                                                }
                                                break block280;
                                            }
                                            if (by == 0) {
                                                t t8;
                                                int n12;
                                                int n13;
                                                int n14;
                                                b b4;
                                                if (!this.dC[0].z && !this.dC[1].z) {
                                                    int n15 = this.dC[0].y ? 1 : 0;
                                                    bl3 = true;
                                                    if (this.dC[n15].L >= 6) {
                                                        bl3 = false;
                                                    }
                                                    break block281;
                                                }
                                                if (this.dB.J == 0) {
                                                    b4 = this.dA.h;
                                                    object2 = this.dA.g;
                                                    n14 = this.dC[1].J;
                                                    n13 = this.dC[0].J;
                                                } else {
                                                    b4 = this.dA.g;
                                                    object2 = this.dA.h;
                                                    n14 = this.dC[0].J;
                                                    n13 = this.dC[1].J;
                                                }
                                                Object object4 = object2;
                                                int n16 = n14;
                                                by = (byte)n13;
                                                object2 = b4;
                                                Object object5 = object4;
                                                if (n16 < 0 || n16 >= ((b)object2).n.size() || by < 0 || by > ((b)object5).n.size()) {
                                                    n12 = -1;
                                                } else if (by >= ((b)object5).n.size()) {
                                                    t8 = (t)((b)object2).n.elementAt(n16);
                                                    ((b)object5).n.addElement(t8);
                                                    ((b)object2).n.removeElementAt(n16);
                                                    n12 = 0;
                                                } else {
                                                    t8 = (t)((b)object2).n.elementAt(n16);
                                                    t t9 = (t)((b)object5).n.elementAt(by);
                                                    ((b)object2).n.setElementAt(t9, n16);
                                                    ((b)object5).n.setElementAt(t8, by);
                                                    n12 = 1;
                                                }
                                                int n17 = n12;
                                                this.a(this.dA.g, this.dA.g.n, true, this.dC[0]);
                                                this.dC[0].a(this.dR, this.dT, this.dS, true, 0, this.dC[0].F, this.B, this.dC[0].H, 0, 0, this.a, true);
                                                this.a(this.dA.h, this.dA.h.n, true, this.dC[1]);
                                                this.dC[1].a(this.dR, this.dT, this.dS, true, 0, this.dC[1].F, this.B, this.dC[1].H, 0, 0, this.a, true);
                                                this.dC[1].y = false;
                                                this.dC[0].y = false;
                                                this.dC[1].x = false;
                                                this.dC[0].x = false;
                                                by = (byte)this.dB.J;
                                                if (this.dB.J == 0 && this.dC[1].L > 0) {
                                                    this.dB.J = 1;
                                                } else if (this.dB.J == 1 && this.dC[0].L > 0) {
                                                    this.dB.J = 0;
                                                }
                                                if (by != this.dB.J) {
                                                    if (n17 == 1) {
                                                        this.dC[this.dB.J].J = n14;
                                                    }
                                                    int n18 = this.dC[this.dB.J].L;
                                                    if (n17 == 0) {
                                                        this.dC[this.dB.J].J = (n14 - 1 + n18) % n18;
                                                    }
                                                } else {
                                                    this.dC[this.dB.J].J = n13;
                                                }
                                                int n19 = this.dB.J;
                                                if (this.dC[n19].J >= this.dC[n19].M) {
                                                    this.dC[n19].N = this.dC[n19].J - this.dC[n19].M + 1;
                                                }
                                                this.dC[n19].x = true;
                                                this.dC[n19].y = true;
                                                this.dC[1].z = false;
                                                this.dC[0].z = false;
                                            } else {
                                                if (by != 1) break block280;
                                                if (this.dC[0].z || this.dC[1].z) {
                                                    f.ak.a(this.dA);
                                                    int n20 = this.dB.J;
                                                    this.dC[n20].z = false;
                                                    this.dC[n20].c();
                                                    this.dC[1].y = false;
                                                    this.dC[0].y = false;
                                                    this.dC[1].x = false;
                                                    this.dC[0].x = false;
                                                    this.dB.J = this.dB.J == 0 ? 1 : 0;
                                                    n20 = this.dB.J;
                                                    this.dC[n20].y = true;
                                                    this.dC[n20].x = true;
                                                }
                                            }
                                            this.dB.a((byte)1, false);
                                            break block280;
                                        }
                                        if (object == this.dM && by == 1) {
                                            if (this.D != 3) return;
                                            if (this.dM.A) {
                                                this.d((byte)0);
                                                this.o.j();
                                                this.i();
                                                this.E();
                                                this.dM = null;
                                                return;
                                            }
                                            this.o.a(this.aJ, this.aK);
                                            this.n = m.a(this.n);
                                            this.d(this.o);
                                            this.aH = true;
                                            return;
                                        }
                                        if (object == this.dL && by == 1) {
                                            this.dL = null;
                                            return;
                                        }
                                        if (object == this.dP) {
                                            f.ak.l();
                                            int n21 = this.dQ.length;
                                            for (int i4 = 0; i4 < n21; ++i4) {
                                                this.dQ[n2].o = false;
                                                this.dQ[n2].v = (byte)3;
                                                this.dQ[n2].N = 0;
                                                this.dQ[n2].J = 0;
                                                this.dQ[n2].S = 0;
                                            }
                                            if (by == 2) {
                                                int n22 = n2 + 1;
                                                if (n22 >= n21) {
                                                    n22 = 0;
                                                }
                                                this.dQ[n22].E = this.dQ[n22].G;
                                                this.dQ[n22].C = this.dQ[n22].E - this.dQ[n22].G;
                                                this.dQ[n22].v = 0;
                                                this.dQ[n22].o = true;
                                                this.dQ[n2].E = 0;
                                                this.dQ[n2].C = this.dQ[n2].E - this.dQ[n22].G;
                                                this.dQ[n2].v = 0;
                                                return;
                                            }
                                            if (by != 3) return;
                                            int n23 = n2 - 1;
                                            if (n23 < 0) {
                                                n23 = n21 - 1;
                                            }
                                            this.dQ[n23].E = -this.dQ[n23].G;
                                            this.dQ[n23].C = this.dQ[n23].E + this.dQ[n23].G;
                                            this.dQ[n23].v = 0;
                                            this.dQ[n23].o = true;
                                            this.dQ[n2].E = 0;
                                            this.dQ[n2].C = this.dQ[n2].E + this.dQ[n23].G;
                                            this.dQ[n2].v = 0;
                                            return;
                                        }
                                        if (this.dQ != null && object == this.dQ[2]) {
                                            t t10;
                                            if (by != 0) return;
                                            t t11 = t10 = (t)((a)object).j.elementAt(((a)object).J);
                                            object = this;
                                            ((m)object).a(t11, -1, false);
                                            this.dI.f = this.dN;
                                            this.dI.a((f)this.dN);
                                            this.dI.a((byte)0, false);
                                            f.ak.a(this.dI);
                                            return;
                                        }
                                        if (object == this.dN) {
                                            this.dN = null;
                                            this.dO = null;
                                            this.dP = null;
                                            this.dQ = null;
                                            return;
                                        }
                                        if (object == this.dK) {
                                            if (by != 3) {
                                                if (by != 2) return;
                                            }
                                            this.a(false, true);
                                            return;
                                        }
                                        if (object == this.dI) {
                                            if (by == 0 && this.dK != null) {
                                                t t12;
                                                this.bd = t12 = (t)this.dK.j.elementAt(this.dK.J);
                                                if (this.bf == 3 || this.bf == 4 || this.bf == 5) {
                                                    object2 = f.a(50);
                                                    if (this.bf == 4) {
                                                        object2 = f.a(49);
                                                    } else if (this.bf == 3) {
                                                        object2 = f.a(48);
                                                    }
                                                    String[] stringArray = new String[]{object2, t12.a.h};
                                                    this.bT = this.a(null, f.a(68, stringArray), null, (f)object);
                                                    return;
                                                }
                                                if (this.bf == 1) {
                                                    if (t12.a.a(26)) {
                                                        this.a(this.ab, 0);
                                                        this.aH = true;
                                                        f.ak.a(this);
                                                        this.o.j();
                                                        this.i();
                                                        this.d((byte)0);
                                                        this.l.a(this.cw[0]);
                                                        this.dM = null;
                                                        this.E();
                                                        return;
                                                    }
                                                    this.a((byte)2, (int)b.a(t12, 4), (int)b.a(t12, 5), (byte)7);
                                                    return;
                                                }
                                                this.o.a(t12);
                                                this.dK.j.removeElementAt(this.dK.J);
                                                this.dK.j.insertElementAt(t12, 0);
                                                this.a(true, false);
                                                if (b.a(t12, 7) == 5) {
                                                    return;
                                                }
                                                this.a((byte)0, -1, -1, (byte)6);
                                                return;
                                            }
                                            this.E();
                                            return;
                                        }
                                        if (object == this.bT) {
                                            if (by == 0) {
                                                if (this.bf == 3) {
                                                    b.a(this.o, this.bd, true);
                                                    this.o.j();
                                                    f.ak.a(this);
                                                    this.i();
                                                    this.D = 0;
                                                    this.b();
                                                    this.bT = null;
                                                    this.dL = null;
                                                    this.dM = null;
                                                    this.E();
                                                    return;
                                                }
                                                if (this.bf == 4) {
                                                    this.o.a(this.bd);
                                                    this.o.f();
                                                    if (this.dK != null) {
                                                        this.dK.j.removeElementAt(this.dK.J);
                                                        this.dK.j.insertElementAt(this.bd, 0);
                                                    }
                                                } else if (this.bf == 5) {
                                                    this.o.a(this.bd, true, false);
                                                    this.dK.j = this.o.n;
                                                    if (this.o.n.size() <= 0) {
                                                        this.bT = null;
                                                        this.dL = null;
                                                        this.E();
                                                        this.b(this.o);
                                                        return;
                                                    }
                                                }
                                                this.a(true, true);
                                                f.ak.a(this.bT.b);
                                            }
                                            this.bT = null;
                                            return;
                                        }
                                        if (object == this.aj) {
                                            if (by != 0) return;
                                            f.ak.a(this);
                                            return;
                                        }
                                        if (object == this.bF) {
                                            if (by != 1) return;
                                            bl2 = h.X[0];
                                            bl = false;
                                            break block282;
                                        }
                                        if (object == this.bN) {
                                            if (by == 0) {
                                                int n24 = this.cv.J;
                                                this.b(n24, true);
                                            }
                                            this.bN = null;
                                            return;
                                        }
                                        if (object == this.cs) {
                                            if (by != 0) {
                                                this.cs = null;
                                                this.cv = null;
                                                this.ct = null;
                                                return;
                                            }
                                            int n25 = this.cv.J;
                                            if (cm[n25] == -1) {
                                                this.b(n25, true);
                                                return;
                                            }
                                            this.bN = this.a(null, f.a(92), ((a)object).f, (f)object);
                                            return;
                                        }
                                        if (object == this.cu) {
                                            if (by != 0) {
                                                this.cu = null;
                                                this.cv = null;
                                                this.ct = null;
                                                return;
                                            }
                                            int n26 = this.cv.J;
                                            object2 = null;
                                            try {
                                                object2 = h.a("firevs", this.cv.J + 2);
                                            }
                                            catch (Exception exception) {}
                                            if (object2 == null) return;
                                            this.cp = (byte)n26;
                                            this.b((byte[])object2, true);
                                            return;
                                        }
                                        if (object == this.cv) {
                                            if (by != 2) {
                                                if (by != 3) return;
                                            }
                                            this.ct.a(null, this.cl[n2], this.B, (a.aj << 1) + h.ac * 3 + 2);
                                            this.ct.a();
                                            return;
                                        }
                                        if (object == this.bP) {
                                            if (by == 0) {
                                                f.ak.a(this);
                                                aM = true;
                                                this.cr = true;
                                                this.b(-1, false);
                                                this.dM = null;
                                            }
                                            this.bP = null;
                                            return;
                                        }
                                        if (object == this.bQ) {
                                            if (by == 0) {
                                                f.ak.a(this);
                                                aM = true;
                                                this.b(-1, false);
                                                this.dM = null;
                                            }
                                            this.bQ = null;
                                            return;
                                        }
                                        if (object == this.bR) {
                                            if (by == 0) {
                                                f.ak.a(this);
                                                byte[] byArray = cq;
                                                if (cq == null) {
                                                    byArray = h.a("firevs", 1);
                                                }
                                                this.b(byArray, false);
                                                this.dM = null;
                                            }
                                            this.bR = null;
                                            return;
                                        }
                                        if (object == this.bI) {
                                            if (by != 2) {
                                                if (by != 3) return;
                                            }
                                            if (this.bK == 1) {
                                                this.bJ.a(null, f.a(n2 + 78), this.B, this.bJ.H);
                                            } else if (this.bK == 4) {
                                                String string = ((d)l.g.elementAt(n2)).a();
                                                this.bJ.a(null, null, string, this.B, this.bJ.H, (byte)2);
                                            }
                                            this.bJ.a();
                                            return;
                                        }
                                        if (object == this.bH) {
                                            if (by == 0) {
                                                d d2 = (d)l.g.elementAt(this.bI.J);
                                                object2 = d2;
                                                m m5 = this;
                                                if (object2 != null) {
                                                    ((d)object2).a = 1;
                                                    m5.a(f.a(51) + f.a(115), ((d)object2).b);
                                                }
                                            }
                                            l.g = null;
                                            this.bH = null;
                                            this.bI = null;
                                            this.bJ = null;
                                            return;
                                        }
                                        if (object == this.bS) {
                                            if (by == 0) {
                                                f.ak.a(this);
                                                this.s();
                                                this.dM = null;
                                            }
                                            this.bS = null;
                                            return;
                                        }
                                        if (object == this.bO) {
                                            if (by == 0) {
                                                f.ak.a(this);
                                                this.p();
                                                this.dM = null;
                                            }
                                            this.bO = null;
                                            return;
                                        }
                                        if (object == this.bL) {
                                            if (by == 0) {
                                                m.l(1);
                                                f.ak.a((byte)-1);
                                            }
                                            this.bL = null;
                                            return;
                                        }
                                        if (object == this.bM) {
                                            if (by == 0) {
                                                f.ak.a((byte)3);
                                            }
                                            this.bM = null;
                                            return;
                                        }
                                        if (((a)object).O == 7) {
                                            f.ak.a(this);
                                            f.ak.l();
                                            return;
                                        }
                                        if (object2 == null) return;
                                        if (by != 0) {
                                            return;
                                        }
                                        if (((String)object2).equals(f.a(34))) {
                                            this.bL = this.a(null, f.a(68, new String[]{object2, ""}), null, (f)object);
                                            return;
                                        }
                                        if (((String)object2).equals(f.a(32))) {
                                            this.bF = this.a((f)object, (byte)0);
                                            return;
                                        }
                                        if (((String)object2).equals(f.a(33))) {
                                            f.a(77);
                                            String string = null;
                                            string = "\u5317\u4eac\u5fc3\u60c5\u4e92\u52a8\u4fe1\u606f\u6280\u672f\u6709\u9650\u516c\u53f8\n\u5ba2\u670d\u7535\u8bdd\uff1a64391107\n800\u7535\u8bdd\uff1a800-810-6568\n\u5ba2\u670d\u90ae\u7bb1\uff1aservice@m-in.cn";
                                            this.a(f.a(33), string, (byte)3, (a)object);
                                            return;
                                        }
                                        if (((String)object2).equals(f.a(150))) {
                                            String string = f.a(151);
                                            this.a(f.a(150), string, (byte)2, (a)object);
                                            return;
                                        }
                                        if (((String)object2).equals(f.a(35))) {
                                            this.a(f.a(35), f.a(78), (byte)1, (a)object);
                                            return;
                                        }
                                        if (((String)object2).equals(f.a(31))) {
                                            f.ak.a(this);
                                            m m6 = this;
                                            m6.b(true);
                                            m6.cp = (byte)-1;
                                            m6.bv = 0;
                                            m6.bs = 0;
                                            m6.H = 0;
                                            m6.aF = (byte)-1;
                                            m6.aL = 0;
                                            m6.cK[0] = 0;
                                            m6.O = 0;
                                            l.a();
                                            d.b();
                                            m6.aV = true;
                                            f.ak.j();
                                            m6.a(true);
                                            m6.Z = 0;
                                            m6.aV = false;
                                            return;
                                        }
                                        if (((String)object2).equals(f.a(101))) {
                                            l.f = l.f(this.bs);
                                            this.a((a)object, l.f);
                                        }
                                        if (((String)object2).equals(f.a(115))) {
                                            l.g = l.e(this.bs);
                                            this.a(f.a(115), ((d)l.g.elementAt(0)).a(), (byte)4, (a)object);
                                            this.bH.a((byte)0, true);
                                            this.bH.b();
                                        }
                                        if (((String)object2).equals(f.a(72))) {
                                            this.bS = this.a(null, f.a(68, new String[]{object2, ""}), null, (f)object);
                                            return;
                                        }
                                        if (((String)object2).equals(f.a(73))) {
                                            if (this.aj == null) return;
                                            this.aj.a((byte)0, false);
                                            this.aj.a((f)object);
                                            m.a(this.aj);
                                            f.ak.a(this.aj);
                                            return;
                                        }
                                        if (((String)object2).equals(f.a(90))) {
                                            this.cs = this.a((String)object2, (byte)0);
                                            this.cs.a((f)object);
                                            f.ak.a(this.cs);
                                            return;
                                        }
                                        if (((String)object2).equals(f.a(28))) {
                                            this.bP = this.a(null, f.a(127), null, (f)object);
                                            h.g("\u6309'0'\u952e\u6fc0\u6d3b\u5b58\u6863\uff0c\u6218\u6597\u4e2d\u5c31\u80fd\u968f\u65f6\u4fdd\u5b58\u8fdb\u5ea6\u4e86\uff01\uff01");
                                            return;
                                        }
                                        if (((String)object2).equals(f.a(148))) {
                                            this.bQ = this.a(null, f.a(68, new String[]{f.a(148), ""}), null, (f)object);
                                            return;
                                        }
                                        if (((String)object2).equals(f.a(30))) {
                                            this.cu = this.a((String)object2, (byte)0);
                                            this.cu.a((f)object);
                                            f.ak.a(this.cu);
                                            return;
                                        }
                                        if (((String)object2).equals(f.a(29))) {
                                            if (this.aD != 4) {
                                                this.bR = this.a(null, f.a(68, new String[]{object2, ""}), null, (f)object);
                                                return;
                                            }
                                            f.ak.a(this);
                                            byte[] byArray = cq;
                                            if (cq == null) {
                                                byArray = h.a("firevs", 1);
                                            }
                                            this.b(byArray, false);
                                            return;
                                        }
                                        if (((String)object2).equals(f.a(63))) {
                                            this.f((byte)1);
                                            return;
                                        }
                                        if (((String)object2).equals(f.a(58))) {
                                            this.f((byte)0);
                                            return;
                                        }
                                        if (((String)object2).equals(f.a(119))) {
                                            object2 = object;
                                            m m7 = this;
                                            m7.M();
                                            m7.et = new a(15, 15, 15);
                                            m7.et.aa = m7.am;
                                            by = 0;
                                            a a3 = m7.b(f.a(119));
                                            m7.et.a(a3, 0, 0, 0);
                                            by = (byte)(0 + a3.H);
                                            m7.ev = new a(1, 14, 15);
                                            m7.I();
                                            m7.ev.x = false;
                                            m7.ev.ah = false;
                                            m7.ev.s = h.p;
                                            m7.ev.u = h.N;
                                            m7.ev.t = h.O;
                                            m7.et.a(m7.ev, 0, (int)by, 0);
                                            by = (byte)(by + m7.ev.H);
                                            m7.ew = new a(11, 12, 15);
                                            m7.ew.a(m7.N(), null, null, true, 0, by, m7.al, m7.am - by, 0, 0, null, true);
                                            m7.ew.ah = false;
                                            m7.ew.t = h.d;
                                            m7.ew.u = h.d;
                                            m7.et.a(m7.ew, 0, (int)by, 0);
                                            m7.et.Y = true;
                                            m7.et.a((f)object2);
                                            m7.et.a((byte)1, true);
                                            m7.et.a((byte)0, true);
                                            f.ak.a(m7.et);
                                            return;
                                        }
                                        if (((String)object2).equals(f.a(74))) {
                                            this.bO = this.a(null, f.a(68, new String[]{object2, ""}), null, (f)object);
                                            return;
                                        }
                                        if (((String)object2).equals(f.a(42))) {
                                            this.a(this.a(this.o, (byte)0), (byte)2, true, (f)object);
                                            return;
                                        }
                                        if (((String)object2).equals(f.a(43))) {
                                            this.a(this.a(this.o, (byte)2), (byte)1, false, (f)object);
                                            return;
                                        }
                                        if (((String)object2).equals(f.a(48))) {
                                            this.a(m.a(this.o, this.o.n, (byte)3), (byte)3, false, (f)object);
                                            return;
                                        }
                                        if (((String)object2).equals(f.a(49))) {
                                            this.a(m.a(this.o, this.o.n, (byte)4), (byte)4, true, (f)object);
                                            return;
                                        }
                                        if (((String)object2).equals(f.a(50))) {
                                            this.a(m.a(this.o, this.o.n, (byte)5), (byte)5, false, (f)object);
                                            return;
                                        }
                                        if (((String)object2).equals(f.a(45))) {
                                            this.a((byte)3, 1, 1, (byte)9);
                                            return;
                                        }
                                        if (((String)object2).equals(f.a(44))) {
                                            this.a(this.o, (f)object);
                                            return;
                                        }
                                        if (((String)object2).equals(f.a(46))) {
                                            object2 = this.o;
                                            m m8 = this;
                                            by = 0;
                                            byte[] byArray = new byte[m8.cg.length];
                                            if (m.a((b)object2, ((b)object2).n, (byte)3).size() > 0) {
                                                by = (byte)(by + 1);
                                                byArray[0] = 0;
                                            }
                                            if (m.a((b)object2, ((b)object2).n, (byte)4).size() > 0) {
                                                byte by5 = by;
                                                by = (byte)(by + 1);
                                                byArray[by5] = 1;
                                            }
                                            if (m.a((b)object2, ((b)object2).n, (byte)5).size() > 0) {
                                                byte by6 = by;
                                                by = (byte)(by + 1);
                                                byArray[by6] = 2;
                                            }
                                            byte[] byArray2 = new byte[by];
                                            System.arraycopy(byArray, 0, byArray2, 0, by);
                                            this.dL = this.a(byArray2, this.cg, this.o.u, (f)object);
                                            return;
                                        }
                                        if (((String)object2).equals(f.a(41)) || ((String)object2).equals(f.a(47))) {
                                            f.ak.a(this);
                                            if (((String)object2).equals(f.a(41))) {
                                                this.cI = true;
                                                if ((this.T[this.Q][this.P] & 0xFF) == 111 && !m.c(10)) {
                                                    this.a("\u5df2\u9501", "\u65e0\u6cd5\u6253\u5f00\uff0c\u8bf7\u5148\u5f00\u542f\u9ad8\u7ea7\u5b9d\u7bb1\u529f\u80fd\uff01");
                                                    this.cI = false;
                                                }
                                            }
                                            this.cJ = true;
                                            this.o.j();
                                            this.i();
                                            this.r = this.d(this.P, this.Q);
                                            this.D = 0;
                                            this.b();
                                            return;
                                        }
                                        if (((String)object2).equals(f.a(128))) {
                                            f.ak.a(this);
                                            boolean bl9 = m.k(2);
                                            if (!bl9) return;
                                            this.a("\u606d\u559c", "\u7b49\u7ea7\u4e0a\u9650\u5f00\u653e\u523040\u7ea7\uff01");
                                            return;
                                        }
                                        if (((String)object2).equals(f.a(129))) {
                                            f.ak.a(this);
                                            boolean bl10 = m.k(3);
                                            if (!bl10) return;
                                            this.a("\u606d\u559c", "\u53cc\u500d\u7ecf\u9a8c\u529f\u80fd\u542f\u52a8\uff0c\u6c38\u4e45\u6709\u6548\uff01\uff01");
                                            return;
                                        }
                                        if (((String)object2).equals(f.a(130))) {
                                            f.ak.a(this);
                                            boolean bl11 = m.k(4);
                                            if (!bl11) return;
                                            int n27 = 100000;
                                            b.a(100000);
                                            this.a(f.a(51), n27 + f.a(52));
                                            return;
                                        }
                                        if (((String)object2).equals(f.a(131))) {
                                            f.ak.a(this);
                                            boolean bl12 = m.k(5);
                                            if (!bl12) return;
                                            for (n3 = 0; n3 < t.c.size(); ++n3) {
                                                object3 = (t)t.c.elementAt(n3);
                                                ((t)t.c.elementAt(n3)).b = ((t)object3).a.j;
                                            }
                                            n3 = 0;
                                            break block283;
                                        }
                                        if (((String)object2).equals(f.a(132))) {
                                            f.ak.a(this);
                                            boolean bl13 = m.k(6);
                                            if (!bl13) return;
                                            int n28 = 0;
                                            while (true) {
                                                if (n28 >= this.n.size()) {
                                                    this.a("\u606d\u559c", "\u5df1\u65b9\u961f\u4f0d\u5168\u4f53\u590d\u6d3b\u5e76\u4e14\u72b6\u6001\u5168\u6062\u590d\uff01");
                                                    return;
                                                }
                                                b b5 = (b)this.n.elementAt(n28);
                                                if (b5 != null && b5.q != 2 && b5.e != b5.d[6]) {
                                                    b5.e = b5.d[6];
                                                    if (this.d(b5.f, b5.g) == null) {
                                                        b5.s = 0;
                                                        b5.e((byte)1);
                                                        object = r.a(b5.u.h, (int)b5.u.i, (byte)39);
                                                        ae.addElement(object);
                                                    }
                                                }
                                                ++n28;
                                            }
                                        }
                                        if (((String)object2).equals(f.a(133))) {
                                            f.ak.a(this);
                                            boolean bl14 = m.k(7);
                                            if (!bl14) return;
                                            this.a("\u606d\u559c", "\u60a8\u83b7\u5f97\u5347\u7ea7100\u6210\u957f\u7387,\u6c38\u4e45\u6709\u6548\uff01");
                                            return;
                                        }
                                        if (((String)object2).equals(f.a(134))) {
                                            f.ak.a(this);
                                            boolean bl15 = m.k(8);
                                            if (!bl15) return;
                                            this.a("\u606d\u559c", "\u5408\u6210\u6210\u529f\u7387\u63d0\u9ad840%,\u6c38\u4e45\u6709\u6548\uff01");
                                            return;
                                        }
                                        if (((String)object2).equals(f.a(135))) {
                                            if (t.c.size() >= 20) {
                                                this.a((String)null, f.a(66, f.a(59)));
                                                return;
                                            }
                                            this.b((f)object);
                                            return;
                                        }
                                        if (((String)object2).equals(f.a(136))) {
                                            f.ak.a(this);
                                            boolean bl16 = m.k(10);
                                            if (!bl16) return;
                                            this.a("\u606d\u559c", "\u60a8\u5df2\u5f00\u901a\u9ad8\u7ea7\u5b9d\u7bb1,\u6c38\u4e45\u6709\u6548\uff01");
                                            return;
                                        }
                                        if (((String)object2).equals(f.a(149))) {
                                            f.ak.a(this);
                                            boolean bl17 = m.k(12);
                                            if (!bl17) return;
                                            this.a("\u606d\u559c", "\u6218\u573a\u5b58\u6863\u6fc0\u6d3b\uff01");
                                            return;
                                        }
                                        if (((String)object2).equals("\u62c9\u9614\u793e\u533a")) {
                                            f.ak.a(this);
                                            m.l(0);
                                            return;
                                        }
                                        if (((String)object2).equals(f.a(147))) {
                                            this.bM = this.a(null, f.a(142), null, (f)object);
                                            return;
                                        }
                                        if (!((String)object2).equals(f.a(144))) return;
                                        this.w();
                                        return;
                                    }
                                    catch (Exception exception) {
                                        return;
                                    }
                                }
                                for (n4 = 0; n4 < g.e.length; ++n4) {
                                    g g2 = g.e[n4];
                                    if (g2 == null || g2.q != by2) continue;
                                    if (g2.g == 12) {
                                        vector.addElement(g2);
                                        continue;
                                    }
                                    if (bl4) {
                                        if (g2.g != 5 || g2.c == null || g2.c[8] == 4) continue;
                                        vector.addElement(g2);
                                        continue;
                                    }
                                    if (g2.g >= 5) continue;
                                    vector.addElement(g2);
                                }
                                if (vector.size() > 0) {
                                    n4 = h.b(vector.size());
                                    t t13 = t.a(((g)vector.elementAt((int)n4)).f);
                                    for (n4 = 0; n4 < m2.eq.length; ++n4) {
                                        if (m2.eq[n4] == null) continue;
                                        t.c.removeElement(m2.eq[n4]);
                                    }
                                    t.c.addElement(t13);
                                    a a4 = m2.a(f.a(126), t13.a.h, m2.am, 1200);
                                    a4.a((f)m2.et);
                                    a4.f = m2.et;
                                    a4.s = h.p;
                                    f.ak.a(a4);
                                    m2.M();
                                    m2.I();
                                    m2.ew.B = m2.N();
                                }
                            }
                            if (this.cp != -1) {
                                h.a("firevs", this.cp + 2, this.c(true));
                            }
                        }
                        this.eu = null;
                        return;
                    }
                    for (int i5 = 0; i5 < this.dC.length; ++i5) {
                        this.dC[i5].y = !this.dC[i5].y;
                        this.dC[i5].z = this.dC[i5].y;
                        if (this.dC[i5].z) {
                            if (bl3) {
                                this.dC[i5].c();
                            }
                            this.dC[i5].x = true;
                            this.dB.J = i5;
                            continue;
                        }
                        this.dC[i5].x = false;
                    }
                    this.dB.a((byte)1, true);
                }
                this.dA.a();
                this.dA.P = false;
                return;
            }
            for (int i6 = 0; i6 < this.bG.length; ++i6) {
                boolean bl18 = this.bG[i6].J == 0;
                if (bl18 == h.X[i6]) continue;
                h.X[i6] = bl18;
                bl = true;
            }
            if (bl) {
                h.a("firevs", 0, m.x());
                if (bl2 != h.X[0]) {
                    if (!h.X[0]) {
                        h.h();
                        return;
                    }
                    if (this.aD == 11) {
                        h.b(this.j(), 0);
                        return;
                    }
                    if (this.aD == 4) {
                        h.b(0, 0);
                        return;
                    }
                }
            }
            this.bF = null;
            this.bG = null;
            return;
        }
        while (true) {
            if (n3 >= this.n.size()) {
                this.a("\u606d\u559c", "\u60a8\u6240\u6709\u6b66\u5668\u8010\u4e45\u5df2\u4fee\u590d\uff01\uff01");
                return;
            }
            object3 = (b)this.n.elementAt(n3);
            if (object3 != null && ((b)object3).q != 2) {
                for (int i7 = 0; i7 < ((b)object3).n.size(); ++i7) {
                    t t14 = (t)((b)object3).n.elementAt(i7);
                    ((t)((b)object3).n.elementAt(i7)).b = t14.a.j;
                }
            }
            ++n3;
        }
    }

    private void w() {
        Vector<String> vector = new Vector<String>();
        if (!m.c(2)) {
            vector.addElement(f.a(128));
        }
        if (!m.c(3)) {
            vector.addElement(f.a(129));
        }
        if (!m.c(5)) {
            vector.addElement(f.a(131));
        }
        if (!m.c(6)) {
            vector.addElement(f.a(132));
        }
        if (!m.c(7)) {
            vector.addElement(f.a(133));
        }
        if (!m.c(8)) {
            vector.addElement(f.a(134));
        }
        if (!m.c(10)) {
            vector.addElement(f.a(136));
        }
        if (!m.c(12)) {
            vector.addElement(f.a(149));
        }
        Object[] objectArray = new String[vector.size()];
        vector.copyInto(objectArray);
        this.a(this, (String[])objectArray, null);
    }

    private void c(Graphics graphics) {
        graphics.setFont(h.Y);
        this.e(graphics);
        graphics.setColor(h.m);
        h.a(graphics, f.a(27), 0, this.am - 6, 36);
        graphics.setColor(h.y);
        graphics.fillRect(0, this.am - 6, this.al + 4, 5);
        graphics.setColor(h.z);
        graphics.fillRect(0, this.am - 6 + 1, this.al + 4, 3);
        graphics.setColor(h.A);
        graphics.fillRect(0, this.am - 6 + 2, this.al + 4, 1);
    }

    private void d(Graphics graphics) {
        if (f.ak.af) {
            this.a(graphics, 0, (int)f.ak.ah, this.am);
        }
        if (f.ak.ag) {
            this.a(graphics, 1, (int)f.ak.ai, this.am);
        }
    }

    public final void a(Graphics graphics, int n2, int n3, int n4) {
        int n5 = 0;
        int n6 = 0;
        if (n2 == 0) {
            n6 = 36;
        } else if (n2 == 1) {
            n5 = this.al;
            n6 = 40;
        }
        if (this.f != null) {
            this.f.a(graphics, n3, n5, n4, n6);
        }
    }

    private static void a(Graphics graphics, int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9) {
        boolean bl = false;
        n7 = 0;
        n6 = 0;
        n4 = 6;
        Graphics graphics2 = graphics;
        n8 = n8 / 10 + 1;
        for (int i2 = 0; i2 < 10; ++i2) {
            int n10;
            int n11 = n3;
            if (n11 >= n4) {
                n10 = 0;
                n11 = n8;
            } else {
                n11 = n8 * n11 / n4;
            }
            if (n5 == 1) {
                n10 = i2 * n8 + n11;
                n11 = n8 - n11;
            } else {
                n10 = i2 * n8;
            }
            h.a(graphics2, n2);
            graphics2.fillRect(n6 + n10, n7, n11, n9);
        }
    }

    private void a(byte by, byte by2) {
        this.aD = by;
        this.D = by2;
        this.b();
    }

    private void d(byte by) {
        this.a(this.aD, by);
    }

    private void e(byte by) {
        this.a(by, this.D);
        if (by == 37) {
            this.as = null;
            this.at = null;
            System.gc();
            this.eH = o.a("ad");
        }
    }

    public final void b() {
        if (f.ak.T != this) {
            return;
        }
        f.ak.n();
        switch (this.aD) {
            case 34: {
                f.ak.a(f.a(97), f.a(98));
                return;
            }
            case 29: 
            case 32: 
            case 36: {
                f.ak.a(null, f.a(4));
                return;
            }
            case 8: {
                f.ak.a(f.a(5), null);
                return;
            }
            case 37: {
                f.ak.a(f.a(3), f.a(4));
                return;
            }
            case 11: {
                if (this.aN[this.F] != 1) break;
                switch (this.D) {
                    case 0: {
                        f.ak.a(f.a(6), null);
                        return;
                    }
                    case 20: {
                        f.ak.a(f.a(3), null);
                        return;
                    }
                    case 1: 
                    case 6: 
                    case 7: 
                    case 9: 
                    case 21: 
                    case 22: {
                        f.ak.a(f.a(3), f.a(4));
                    }
                }
            }
        }
    }

    public final void a(Graphics graphics, int n2, int n3, int n4, int n5) {
        this.ar.a(graphics, n2, n3, n4, n5);
    }

    private void e(Graphics graphics) {
        graphics.setColor(h.a);
        graphics.fillRect(0, 0, this.al, this.am);
    }

    private void b(Graphics graphics, int n2) {
        graphics.setColor(n2);
        graphics.fillRect(0, 0, this.al, this.am);
    }

    public static String[] a(b b2, b b3, boolean bl) {
        Vector<String> vector = new Vector<String>(3);
        for (int i2 = 0; i2 < 3; ++i2) {
            String string = "--";
            if (bl) {
                if (i2 == 0) {
                    string = String.valueOf(b.a(b2, b2.l, b3, false));
                }
                if (i2 == 1) {
                    string = String.valueOf(b.b(b2, b2.l, b3));
                }
                if (i2 == 2) {
                    string = String.valueOf(b.a(b2, b2.l, b3));
                }
            }
            vector.addElement(string);
        }
        Object[] objectArray = new String[vector.size()];
        vector.copyInto(objectArray);
        return objectArray;
    }

    public final void a(Graphics graphics, String[] stringArray, int n2, int n3) {
        n2 = n3;
        n3 = this.B / 3;
        int n4 = 0;
        this.a(graphics, 8, 0, n2, 20);
        h.a(graphics, stringArray[0], 26, n2 + 6, 0, 6);
        n4 = n3 + 0;
        this.a(graphics, 10, n4, n2, 20);
        h.a(graphics, stringArray[1], n4 += 26, n2 + 6, 0, 6);
        n4 = 0 + (n3 << 1);
        this.a(graphics, 9, n4, n2, 20);
        h.a(graphics, stringArray[2], n4 += 26, n2 + 6, 0, 6);
    }

    public static void a(Graphics graphics, b b2, byte by, int n2, int n3, int n4) {
        h.a(graphics, h.l);
        a.a(graphics, n2, n3, n4, 6);
        h.a(graphics, h.c);
        a.a(graphics, n2 + 1, n3 + 1, n4 -= 2, 4);
        h.a(graphics, h.b);
        if (b2.d[6] == 0) {
            return;
        }
        int n5 = n4 * by / b2.d[6];
        if (by > 0 && n5 == 0) {
            n5 = 1;
        }
        a.a(graphics, n2 + 1, n3 + 1, n5, 4);
    }

    public static int a(int n2, int n3, int n4, int n5) {
        if (n4 == 0) {
            return n2;
        }
        if (n4 == n5) {
            return n3;
        }
        int n6 = n2 & 0xFF0000;
        int n7 = n2 & 0xFF00;
        n2 &= 0xFF;
        n6 = (((n3 & 0xFF0000) - n6) * n4 / n5 & 0xFF0000) + n6;
        n7 = (((n3 & 0xFF00) - n7) * n4 / n5 & 0xFF00) + n7;
        n2 = ((n3 & 0xFF) - n2) * n4 / n5 + n2;
        return n6 | n7 | n2;
    }

    public static final int a(int n2, int n3, boolean n4) {
        if (n2 != n3 && (n4 = n2) == (n2 = n2 * 3 + n3 >> 2)) {
            n2 = n3;
        }
        return n2;
    }

    private void f(int n2) {
        this.aQ = n2;
        f.ak.j();
    }

    private static byte[] x() {
        int n2;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        int n3 = 0;
        for (n2 = 0; n2 < h.X.length; ++n2) {
            if (!h.X[n2]) continue;
            n3 = (byte)(n3 | 1 << n2);
        }
        dataOutputStream.writeByte(n3);
        for (n2 = 0; n2 < 2; ++n2) {
            dataOutputStream.writeByte(cm[n2]);
            dataOutputStream.writeByte(cn[n2]);
            dataOutputStream.writeByte(co[n2]);
        }
        dataOutputStream.writeBoolean(aM);
        dataOutputStream.writeByte(h.ae);
        byte[] byArray = byteArrayOutputStream.toByteArray();
        dataOutputStream.close();
        return byArray;
    }

    private static void a(byte[] object) {
        int n2;
        if (object == null) {
            return;
        }
        DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream((byte[])object));
        object = dataInputStream;
        byte by = dataInputStream.readByte();
        for (n2 = 0; n2 < h.X.length; ++n2) {
            h.X[n2] = (by & 1 << n2) != 0;
        }
        for (n2 = 0; n2 < 2; ++n2) {
            m.cm[n2] = ((DataInputStream)object).readByte();
            m.cn[n2] = ((DataInputStream)object).readByte();
            m.co[n2] = ((DataInputStream)object).readByte();
        }
        aM = ((DataInputStream)object).readBoolean();
        h.ae = ((DataInputStream)object).readByte();
        ((FilterInputStream)object).close();
    }

    private static String a(int n2, boolean bl, int n3) {
        String string = l.b((byte)n2);
        String string2 = "";
        if ((n3 & 0x10) != 0 && bl) {
            string2 = f.a(23) + "\n";
        }
        return string2 + string;
    }

    private byte[] c(boolean n2) {
        Object object;
        int n3;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        dataOutputStream.writeByte(this.aF);
        if (n2 == 0) {
            dataOutputStream.writeByte(this.P);
            dataOutputStream.writeByte(this.Q);
        }
        dataOutputStream.writeByte(2);
        dataOutputStream.writeByte(this.O);
        dataOutputStream.writeByte(this.H);
        dataOutputStream.writeByte(this.bs);
        for (n3 = 0; n3 < l.a.length; ++n3) {
            if (l.a[n3] == null) {
                dataOutputStream.writeByte(0);
                continue;
            }
            dataOutputStream.writeByte(l.a[n3].b);
        }
        for (n3 = 0; n3 < d.c.length; ++n3) {
            if (d.c[n3] == null) {
                dataOutputStream.writeByte(0);
                continue;
            }
            dataOutputStream.writeByte(d.c[n3].a);
        }
        if (n2 == 0) {
            for (n3 = 0; n3 < this.bh.length; ++n3) {
                dataOutputStream.writeByte(this.T[this.bh[n3][1]][this.bh[n3][0]]);
            }
            dataOutputStream.writeByte(this.G);
            dataOutputStream.writeInt(this.cK[1]);
            dataOutputStream.writeInt(this.cK[2]);
        }
        dataOutputStream.writeInt(b.b);
        dataOutputStream.writeByte(t.c.size());
        n2 = t.c.size();
        for (n3 = 0; n3 < n2; ++n3) {
            object = (t)t.c.elementAt(n3);
            dataOutputStream.writeByte(((t)object).a.f);
            dataOutputStream.writeByte(((t)object).b);
        }
        dataOutputStream.writeByte(this.n.size());
        n2 = this.n.size();
        for (n3 = 0; n3 < n2; ++n3) {
            object = (b)this.n.elementAt(n3);
            dataOutputStream.writeByte(((b)object).k.c);
            dataOutputStream.writeByte(((b)object).p.a);
            dataOutputStream.writeByte(((b)object).j);
            dataOutputStream.writeByte(((b)object).o);
            dataOutputStream.writeByte(((b)object).q);
            dataOutputStream.writeByte(((b)object).e);
            ((OutputStream)dataOutputStream).write(((b)object).d);
            if (((b)object).m == null) {
                dataOutputStream.writeByte(-1);
            } else {
                dataOutputStream.writeByte(((b)object).m.a.f);
            }
            if (((b)object).u == null) {
                dataOutputStream.writeByte(-1);
            } else {
                dataOutputStream.writeByte(((b)object).u.x);
            }
            dataOutputStream.writeByte(((b)object).r);
            dataOutputStream.writeByte(((b)object).s);
            dataOutputStream.writeByte(((b)object).f);
            dataOutputStream.writeByte(((b)object).g);
            dataOutputStream.writeByte(((b)object).c);
            dataOutputStream.writeShort(((b)object).t);
            dataOutputStream.writeByte(((b)object).n.size());
            for (int i2 = 0; i2 < ((b)object).n.size(); ++i2) {
                t t2 = (t)((b)object).n.elementAt(i2);
                dataOutputStream.writeByte(t2.a.f);
                dataOutputStream.writeByte(t2.b);
            }
        }
        dataOutputStream.writeByte(s.e);
        if (s.c == null) {
            dataOutputStream.writeByte(-1);
        } else {
            dataOutputStream.writeByte(s.c.length);
            ((OutputStream)dataOutputStream).write(s.c);
        }
        dataOutputStream.writeByte(this.bv);
        if (this.bw == null) {
            dataOutputStream.writeByte(-1);
        } else {
            dataOutputStream.writeByte(this.bw.length);
            ((OutputStream)dataOutputStream).write(this.bw);
        }
        byte[] byArray = byteArrayOutputStream.toByteArray();
        dataOutputStream.close();
        return byArray;
    }

    private void a(byte[] object, boolean bl) {
        byte by;
        byte by2;
        int n2;
        byte by3;
        DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream((byte[])object));
        object = dataInputStream;
        this.aF = by3 = dataInputStream.readByte();
        this.a((int)this.aF, true, false, bl);
        if (!bl) {
            this.P = ((DataInputStream)object).readByte();
            this.Q = ((DataInputStream)object).readByte();
        }
        by3 = ((DataInputStream)object).readByte();
        this.O = ((DataInputStream)object).readByte();
        if (by3 >= 1) {
            this.H = ((DataInputStream)object).readByte();
        }
        this.bs = ((DataInputStream)object).readByte();
        for (n2 = 0; n2 < l.a.length; ++n2) {
            by2 = ((DataInputStream)object).readByte();
            if (l.a[n2] == null) continue;
            l.a[n2].b = by2;
        }
        if (by3 >= 2) {
            for (n2 = 0; n2 < d.c.length; ++n2) {
                by2 = ((DataInputStream)object).readByte();
                if (d.c[n2] == null) continue;
                d.c[n2].a = by2;
            }
        }
        if (!bl) {
            for (n2 = 0; n2 < this.bh.length; ++n2) {
                this.T[this.bh[n2][1]][this.bh[n2][0]] = ((DataInputStream)object).readByte();
            }
            this.G = ((DataInputStream)object).readByte();
            this.cK[1] = ((DataInputStream)object).readInt();
            this.cK[2] = ((DataInputStream)object).readInt();
        }
        b.b = ((DataInputStream)object).readInt();
        n2 = ((DataInputStream)object).readByte();
        for (by2 = 0; by2 < n2; by2 = (byte)(by2 + 1)) {
            by3 = ((DataInputStream)object).readByte();
            by = ((DataInputStream)object).readByte();
            t t2 = t.a(by3, by);
            t.c.addElement(t2);
        }
        n2 = ((DataInputStream)object).readByte();
        for (by2 = 0; by2 < n2; by2 = (byte)(by2 + 1)) {
            by3 = ((DataInputStream)object).readByte();
            by = ((DataInputStream)object).readByte();
            int n3 = ((DataInputStream)object).readByte();
            byte by4 = ((DataInputStream)object).readByte();
            byte by5 = ((DataInputStream)object).readByte();
            byte by6 = ((DataInputStream)object).readByte();
            byte[] byArray = new byte[8];
            ((DataInputStream)object).read(byArray);
            byte by7 = ((DataInputStream)object).readByte();
            byte by8 = ((DataInputStream)object).readByte();
            byte by9 = ((DataInputStream)object).readByte();
            byte by10 = ((DataInputStream)object).readByte();
            byte by11 = ((DataInputStream)object).readByte();
            byte by12 = ((DataInputStream)object).readByte();
            byte by13 = ((DataInputStream)object).readByte();
            short s2 = ((DataInputStream)object).readShort();
            b b2 = b.a(by3, by, by5, (int)by11, (int)by12);
            b.a(by3, by, by5, (int)by11, (int)by12).j = n3;
            b2.o = by4;
            b2.e = by6;
            b2.d = byArray;
            b2.r = by9;
            b2.s = by10;
            b2.c = by13;
            b2.t = s2;
            if (by8 != -1 && b2.u != null) {
                b2.u.x = by8;
            }
            by = ((DataInputStream)object).readByte();
            for (n3 = 0; n3 < by; ++n3) {
                by4 = ((DataInputStream)object).readByte();
                by5 = ((DataInputStream)object).readByte();
                t t3 = t.a(by4, by5);
                b2.n.addElement(t3);
                if (by7 < 0 || by7 != by4) continue;
                b2.m = t3;
            }
            b2.d();
        }
        by2 = ((DataInputStream)object).readByte();
        if (bl) {
            s.a(-1, by2, true);
        }
        for (by3 = 0; by3 < by2; ++by3) {
            s.d[by3] = null;
        }
        s.e = by2;
        byte by14 = ((DataInputStream)object).readByte();
        by3 = by14;
        if (by14 > 0) {
            byte[] byArray = new byte[by3];
            ((DataInputStream)object).read(byArray);
            for (byte by15 = 0; by15 < by3; ++by15) {
                s.a(by15, byArray[by15]);
            }
        }
        this.bv = ((DataInputStream)object).readByte();
        byte by16 = ((DataInputStream)object).readByte();
        if (by16 > 0) {
            this.bw = new byte[by16];
            ((DataInputStream)object).read(this.bw);
        }
        ((FilterInputStream)object).close();
        if (bl) {
            return;
        }
        this.b(this.P, this.Q);
        this.n = m.a(this.n);
        h.b(this.j(), 0);
    }

    private void b(byte[] byArray, boolean bl) {
        if (byArray == null) {
            return;
        }
        this.cu = null;
        this.cv = null;
        this.ct = null;
        f.ak.a(this);
        this.aV = true;
        f.ak.j();
        if (bl) {
            s.c();
            this.a(byArray, true);
            this.a(false);
            this.I = true;
            this.J = true;
        } else {
            boolean bl2 = this.aD == 4;
            byte by = this.aF;
            this.u();
            this.a(byArray, false);
            if (bl2 || by != this.aF) {
                this.v();
            }
            this.F();
            this.I = true;
        }
        this.aV = false;
        if (!bl) {
            this.D = 0;
        }
        this.b();
    }

    private void b(int n2, boolean bl) {
        try {
            if (!bl) {
                cq = this.c(bl);
                h.a("firevs", 1, cq);
                cq = null;
            } else {
                h.a("firevs", n2 + 2, this.c(bl));
                this.cl[n2] = m.a((int)this.bs, true, (int)this.O);
                m.cm[n2] = this.bs;
                m.cn[n2] = this.bs;
                m.co[n2] = this.O;
                this.ct.a(null, this.cl[n2], this.B, (a.aj << 1) + h.ac * 3 + 2);
                this.ct.a();
                this.ct.U = 4;
            }
            h.a("firevs", 0, m.x());
            f.ak.a(this);
            this.cx = this.aD;
            this.aQ = 0;
            this.aD = (byte)17;
            this.b();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    private void f(Graphics graphics) {
        this.e(graphics);
        graphics.setFont(h.Y);
        String string = f.a(27);
        if (this.aD == 17) {
            string = f.a(86);
        }
        int n2 = this.al - 100 >> 1;
        int n3 = this.ao + 10;
        graphics.setColor(h.m);
        o o2 = null;
        if (this.bE != null) {
            for (int i2 = 0; i2 < this.bE.length; ++i2) {
                if (this.bE[i2] == null) continue;
                o2 = this.bE[i2];
            }
        }
        if (o2 != null) {
            o2.a(graphics, n2, n3, 36);
            graphics.drawString(string, n2 + o2.a + 3, n3, 36);
        } else {
            graphics.drawString(string, this.an, n3, 33);
        }
        graphics.setColor(h.E);
        graphics.fillRect(n2 - 2, n3 += 2, 104, 8);
        graphics.setColor(h.F);
        graphics.fillRect(n2 - 1, n3 + 1, 102, 6);
        graphics.setColor(h.G);
        graphics.fillRect(n2, n3 + 2, this.aQ, 4);
    }

    private a a(String string, byte by) {
        Object object;
        String[] stringArray = new String[2];
        boolean bl = false;
        if (this.am < 128) {
            bl = true;
        }
        for (int i2 = 0; i2 < 2; ++i2) {
            object = f.a(91);
            if (bl) {
                object = string;
            }
            stringArray[i2] = (String)object + (i2 + 1) + "/" + 2;
        }
        this.cv = new a(14, 15, 15);
        this.cv.t = h.d;
        this.cv.u = h.d;
        this.cv.a(stringArray, this.B, -1);
        this.ct = new a(10, 0, 15);
        this.ct.a(null, this.cl[0], this.B, (a.aj << 1) + h.ac * 3 + 2);
        this.ct.u = h.f;
        this.ct.t = h.g;
        this.ct.q = 1;
        this.ct.p = 12;
        a a2 = new a(15, 15, 15);
        new a(15, 15, 15).aa = this.am;
        object = new a(10, 15, 15);
        ((a)object).a(null, null, this.B, this.am);
        ((a)object).t = h.d;
        ((a)object).u = h.d;
        a2.f = object;
        int n2 = (this.am - this.cv.H - this.ct.H) / 2;
        object = new a(10, 0, 15);
        ((a)object).a(null, string, this.B, -1);
        ((a)object).u = h.N;
        ((a)object).t = h.O;
        ((a)object).x = false;
        if (!bl) {
            a2.a((a)object, 0, 0, 0);
            n2 += ((a)object).H / 2;
        }
        a2.a(this.cv, 0, n2, 0);
        a2.a(this.ct, 0, n2 += this.cv.H, 20);
        a2.Y = true;
        a2.a((byte)0, true);
        return a2;
    }

    public final void a(b b2, String string) {
        this.cF = 5;
        this.cx = this.aD;
        if (b2 != null) {
            String string2 = b2.k.e;
            Object object = b2;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(f.a(20) + String.valueOf(((b)object).j + 1) + "\n");
            stringBuffer.append(f.a(39) + b.c((b)object) + "\n");
            object = this.a(string2, stringBuffer.toString(), this.am, 2000);
            this.a(string2, stringBuffer.toString(), this.am, 2000).s = h.p;
            f.ak.a((f)object);
            this.cH = b2;
            this.cH.u.x = 1;
            this.cH.u.a(this.cH, (byte)4, true);
            this.cH.u.v = (byte)3;
            this.cH.u.m = 1;
            this.cH.u.h = 0;
            this.cH.u.i = 0;
            this.cH.u.w = (byte)8;
            this.cG = this.b((int)b2.b());
        }
        this.cB = h.aa;
        this.cy = b2 != null ? (this.cG != null ? this.cG.b : 24) : 0;
        this.cz = (this.am - this.cy) / this.cB;
        this.cE = f.a(string, this.al, h.Z);
        this.cA = 0;
        cD = 0;
        cC = false;
        f.ak.l();
        this.e((byte)35);
    }

    private void g(Graphics graphics) {
        this.e(graphics);
        if (f.ak.T != this) {
            return;
        }
        graphics.setFont(h.Z);
        if (this.cH != null) {
            this.cH.u.a(graphics, this.al - 12 - 5, this.am);
            graphics.setClip(0, 0, this.al, this.am);
            if (this.cG != null) {
                this.cG.a(graphics, 0, this.am, 36);
            }
        }
        if (this.cF > 0) {
            return;
        }
        if (cD >= 108) {
            return;
        }
        int n2 = this.cE.length - this.cA;
        int n3 = 0;
        if (n2 < this.cz) {
            n3 = (this.cz - n2) * this.cB >> 1;
        }
        for (n2 = 0; n2 < this.cz; ++n2) {
            int n4 = h.m;
            if (cD < 24) {
                n4 = m.a(h.a, n4, cD, 24);
            }
            if (cD >= 84 && cD < 108) {
                n4 = m.a(n4, h.a, cD - 84, 24);
            }
            graphics.setColor(n4);
            if (n2 + this.cA < this.cE.length) {
                graphics.drawString(this.cE[n2 + this.cA], this.an, n3, 17);
            }
            n3 += this.cB;
        }
    }

    public static j a(j j2, int n2, int n3, int n4, int n5, int n6, int n7, byte by) {
        by = (byte)6;
        n7 = 0;
        n6 = -1;
        boolean bl = false;
        n5 = 0;
        n4 = 0;
        j j3 = j2;
        j j4 = null;
        j4 = j3 != null ? new j(j3) : new j(0, 0);
        j4.a = by;
        j4.m = n6;
        j4.o = (short)n7;
        j4.p = (byte)n4;
        j4.q = (byte)n5;
        j4.k = 0;
        j4.s = true;
        j3 = j4;
        j3.a(n2, n3);
        ae.addElement(j3);
        return j3;
    }

    private void y() {
        if (this.q != null && this.q.q == 0) {
            if (this.cJ) {
                boolean bl = true;
                if (u.a((int)this.q.f, (int)this.q.g, (byte)0) == 1 && !this.cI) {
                    bl = false;
                }
                if (bl) {
                    boolean bl2;
                    b b2 = this.q;
                    m m2 = this;
                    if (cL != null) {
                        byte by = 0;
                        int n2 = 0;
                        byte by2 = 0;
                        by = 0;
                        for (int i2 = 0; i2 < cL.length; ++i2) {
                            by2 = cL[i2][0];
                            by = cL[i2][1];
                            n2 = cL[i2][2];
                            if (b2.f != by || b2.g != n2) continue;
                            int n3 = i2;
                            n2 = 2;
                            m m3 = m2;
                            if (!((m3.cK[n2] & 1 << n3) == 0)) break;
                            if (by2 == 2 || by2 == 4) {
                                int n4 = (cL[i2][3] & 0xFF) << 24 | (cL[i2][4] & 0xFF) << 16 | (cL[i2][5] & 0xFF) << 8 | cL[i2][6] & 0xFF;
                                b.a(n4);
                                m2.a(f.a(51), n4 + f.a(52), b2, null, h.p, -1);
                                m2.h(2, i2);
                                bl2 = true;
                            } else {
                                if (by2 != 1 && by2 != 3) break;
                                byte by3 = cL[i2][3];
                                if (by3 < 0) {
                                    m2.a(null, f.a(22), b2, null, h.p, -1);
                                    m2.h(2, i2);
                                    bl2 = true;
                                } else {
                                    t t2 = t.a(by3);
                                    boolean bl3 = m2.a(b2, t2);
                                    if (!bl3) break;
                                    m2.h(2, i2);
                                    bl2 = true;
                                }
                            }
                            break;
                        }
                    } else {
                        bl2 = false;
                    }
                    this.a((int)this.q.f, (int)this.q.g);
                }
            }
            boolean bl = true;
            int n5 = this.n.size();
            for (int i3 = 0; i3 < n5; ++i3) {
                b b3 = (b)this.n.elementAt(i3);
                if (b3 == null || b3.c((byte)1) || b3.q != 0 || b3.s == 2) continue;
                bl = false;
                break;
            }
            if (bl) {
                this.s();
            }
        }
        this.cI = false;
        this.cJ = false;
        this.q = null;
    }

    public final void a(int n2, int n3) {
        byte by = m.g(n2, n3);
        if (by < 0) {
            return;
        }
        this.T[n3][n2] = by;
        for (n2 = 0; n2 < this.dW.length; ++n2) {
            this.dW[n2] = true;
        }
    }

    private static byte g(int n2, int n3) {
        if (u.a(n2, n3, (byte)0) == 0) {
            return -1;
        }
        byte by = u.a(n2, n3, (byte)1);
        n2 = by;
        return by;
    }

    public final boolean a(b b2, t t2) {
        if (b2 == null || t2 == null) {
            return false;
        }
        if (b2.b(t2)) {
            this.a(f.a(51), t2.a.h, b2, this.e.b[b.c(t2)], h.p, -1);
            return true;
        }
        if (t.a(t2)) {
            this.a(f.a(51), t2.a.h + "\n" + f.a(53) + f.a(55, f.a(59)), b2, this.e.b[b.c(t2)], h.p, -1);
            return true;
        }
        this.a(null, f.a(66, f.a(59)), b2, this.e.b[b.c(t2)], h.p, -1);
        return false;
    }

    private void h(int n2, int n3) {
        this.cK[2] = this.cK[2] | 1 << n3;
    }

    public final void b(int n2, int n3) {
        this.c(n2, n3);
        this.i((n2 << 4) + 8, (n3 << 4) + 8);
    }

    private void i(int n2, int n3) {
        this.aO = this.g(n2);
        this.aP = this.h(n3);
    }

    public final void c(int n2, int n3) {
        this.P = n2;
        this.Q = n3;
        this.l.a(n2 << 4, n3 << 4);
        this.r = this.d(this.P, this.Q);
    }

    private void j(int n2, int n3) {
        int n4;
        this.af = true;
        n2 = this.g(n2);
        n3 = this.h(n3);
        n3 -= this.aP;
        if ((n2 -= this.aO) != 0) {
            n4 = n2 / 2;
            if (n2 < 0) {
                if (n4 > -this.cM) {
                    n4 = -this.cM;
                } else if (n4 < -this.cN) {
                    n4 = -this.cN;
                }
            } else if (n4 < this.cM) {
                n4 = this.cM;
            } else if (n4 > this.cN) {
                n4 = this.cN;
            }
            this.aO += n4;
            this.af = false;
        }
        if (n3 != 0) {
            n4 = n3 / 2;
            if (n3 < 0) {
                if (n4 > -this.cM) {
                    n4 = -this.cM;
                } else if (n4 < -this.cN) {
                    n4 = -this.cN;
                }
            } else if (n4 < this.cM) {
                n4 = this.cM;
            } else if (n4 > this.cN) {
                n4 = this.cN;
            }
            this.aP += n4;
            this.af = false;
        }
    }

    private int g(int n2) {
        if (this.bi > this.B) {
            if ((n2 = this.aB - n2) > 0) {
                n2 = 0;
            } else if (n2 < this.B - this.bi) {
                n2 = this.B - this.bi;
            }
        } else {
            n2 = (this.B - this.bi) / 2;
        }
        return n2;
    }

    private int h(int n2) {
        if (this.bj > this.C) {
            if ((n2 = this.aC - n2) > 0) {
                n2 = 0;
            } else if (n2 < this.C - this.bj) {
                n2 = this.C - this.bj;
            }
        } else {
            n2 = (this.C - this.bj) / 2;
        }
        return n2;
    }

    public final b d(int n2, int n3) {
        if (this.cO != null) {
            if (n2 < 0 || n2 >= this.V) {
                return null;
            }
            if (n3 < 0 || n3 >= this.U) {
                return null;
            }
            return this.cO[n2][n3];
        }
        int n4 = this.n.size();
        for (int i2 = 0; i2 < n4; ++i2) {
            byte by;
            byte by2;
            b b2 = (b)this.n.elementAt(i2);
            if (b2.s == 1) {
                by2 = b2.h;
                by = b2.i;
            } else {
                by2 = b2.f;
                by = b2.g;
            }
            if (n2 != by2 || n3 != by || b2.c((byte)1)) continue;
            return b2;
        }
        return null;
    }

    public final b b(byte by) {
        int n2 = this.n.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            b b2 = (b)this.n.elementAt(i2);
            if (b2.c() != by) continue;
            return b2;
        }
        return null;
    }

    private Vector z() {
        Vector<b> vector = new Vector<b>();
        int n2 = this.n.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            b b2 = (b)this.n.elementAt(i2);
            if (b2.k.b != 2) continue;
            vector.addElement(b2);
        }
        return vector;
    }

    private int b(int n2, int n3, byte by) {
        n2 = 0;
        int n4 = this.n.size();
        for (n3 = 0; n3 < n4; ++n3) {
            b b2 = (b)this.n.elementAt(n3);
            if (b2.c((byte)1) || 0 != b2.s || by != -1 && b2.q != by) continue;
            ++n2;
        }
        return n2;
    }

    public final b[] a(int n2, int n3, byte by) {
        Vector<b> vector = new Vector<b>();
        int n4 = this.n.size();
        for (int i2 = 0; i2 < n4; ++i2) {
            b b2 = (b)this.n.elementAt(i2);
            if (this.D != 20 && b2.c((byte)1) || n3 != -1 && n3 != b2.s || by != -1 && b2.q != by) continue;
            vector.addElement(b2);
        }
        Object[] objectArray = new b[vector.size()];
        vector.copyInto(objectArray);
        return objectArray;
    }

    private b[] c(int n2, int n3, byte by) {
        Vector<b> vector = new Vector<b>();
        int n4 = this.n.size();
        for (n3 = 0; n3 < n4; ++n3) {
            b b2 = (b)this.n.elementAt(n3);
            if (b2.c((byte)1) || by != -1 && this.E[b2.q] != this.E[by]) continue;
            vector.addElement(b2);
        }
        Object[] objectArray = new b[vector.size()];
        vector.copyInto(objectArray);
        return objectArray;
    }

    private void e(b b2) {
        int n2;
        int n3;
        int n4;
        b b3;
        int n5;
        this.o = b2;
        this.J = true;
        this.a(this.ab, 0);
        this.o.a(this.ab);
        this.K = false;
        m m2 = this;
        this.cO = null;
        m2.cO = new b[m2.V][m2.U];
        int n6 = m2.n.size();
        for (n5 = 0; n5 < n6; ++n5) {
            b3 = (b)m2.n.elementAt(n5);
            if (b3.c((byte)1)) continue;
            if (b3.s == 1) {
                n4 = b3.h;
                n3 = b3.i;
            } else {
                n4 = b3.f;
                n3 = b3.g;
            }
            m2.cO[n4][n3] = b3;
        }
        this.cV = this.c(-1, -1, this.F);
        this.cW = this.c(-1, -1, this.F == 2 ? (byte)0 : 2);
        int n7 = 0;
        n5 = this.cW.length + this.cV.length;
        this.cY = new int[n5][5];
        this.cZ = 0;
        n5 = 10000;
        n6 = 10000;
        n4 = 10000;
        this.da = -1;
        this.db = -1;
        for (n3 = 0; n3 < this.cV.length + this.cW.length; ++n3) {
            b3 = null;
            if (n3 >= this.cV.length) {
                if (b2.l != null && (b3 = this.cW[n3 - this.cV.length]) != null) {
                    int[] nArray = this.cY[n7];
                    nArray[2] = nArray[2] + (b.a(b3, (int)b3.f, (int)b3.g, null) << 1);
                }
            } else {
                b3 = this.cV[n3];
            }
            if (b3 != null) {
                this.cY[n7][0] = b3.f;
                this.cY[n7][1] = b3.g;
                if (this.E[b3.q] == this.E[this.F]) {
                    b[] bArray = this.a(b3, 1, 3, (byte)0, null);
                    for (n2 = 0; n2 < bArray.length; ++n2) {
                        if (bArray[n2].s == 4) continue;
                        int[] nArray = this.cY[n7];
                        nArray[2] = nArray[2] + b.a(bArray[n2], (int)bArray[n2].f, (int)bArray[n2].g, b3);
                    }
                }
                if (this.cY[n7][2] > 0) {
                    int[] nArray = this.cY[n7];
                    nArray[4] = nArray[4] + b.a(b3, (int)b3.f, (int)b3.g, null);
                    int[] nArray2 = this.cY[n7];
                    nArray2[4] = nArray2[4] + b3.z;
                    if (this.cY[n7][2] > this.cZ) {
                        this.cZ = this.cY[n7][2];
                    }
                    this.cY[n7][3] = Math.abs(b3.f - b2.f) + Math.abs(b3.g - b2.g);
                    if (this.cY[n7][3] < 1) {
                        this.cY[n7][3] = 1;
                    }
                    if (this.cY[n7][3] < n4) {
                        n4 = this.cY[n7][3];
                    }
                    if (this.E[b3.q] == this.E[b2.q]) {
                        if (this.cY[n7][3] < n6) {
                            n6 = this.cY[n7][3];
                        }
                    } else if (this.cY[n7][3] < n5) {
                        n5 = this.cY[n7][3];
                    }
                } else {
                    this.cY[n7][2] = -6666;
                }
            } else {
                this.cY[n7][2] = -6666;
            }
            ++n7;
        }
        n3 = -1;
        int n8 = -6666;
        int n9 = 10000;
        for (n2 = 0; n2 < n7; ++n2) {
            if (this.cY[n2][2] <= -6666 && b2.l != null) continue;
            if (this.cY[n2][2] > 0) {
                this.cY[n2][2] = b2.l == null ? this.cY[n2][2] * (this.cY[n2][3] - n4) / this.cY[n2][3] : this.cY[n2][2] * n4 / this.cY[n2][3];
            }
            int[] nArray = this.cY[n2];
            nArray[2] = nArray[2] - this.cY[n2][4];
            if (b2.l != null) {
                if (this.cY[n2][2] <= n8) continue;
                n8 = this.cY[n2][2];
                n3 = n2;
                continue;
            }
            if (this.cY[n2][2] >= n9) continue;
            n9 = this.cY[n2][2];
            n3 = n2;
        }
        if (n3 != -1) {
            n2 = b.a(b2, (int)b2.f, (int)b2.g, null);
            if (n3 < this.cV.length) {
                this.cV[n3].z += n2;
            } else {
                this.cW[n3 - this.cV.length].z += n2;
            }
            this.da = this.cY[n3][0];
            this.db = this.cY[n3][1];
            this.a(this.bD, 0);
            b.a(this.bD, this.da, this.db, 10, -1, b2.p.b, this.F, false, b2.p.a);
        }
        n3 = -10000;
        n9 = 0;
        n2 = -1;
        this.cR = b2.f;
        this.cS = b2.g;
        while (n9 < b2.n.size() && n9 < 4) {
            t t2 = (t)b2.n.elementAt(n9);
            n5 = n9++;
            t t3 = t2;
            t t4 = null;
            t t5 = null;
            if (b.a(b2, t2, (byte)0)) {
                t5 = t2;
            }
            if (!b.a(b2, t2, (byte)3)) {
                t3 = null;
            }
            if (t2.a() == 2 && b2.a(t2.a()) && t2.a.a(28) && !t2.a.a(25)) {
                t4 = t2;
            }
            n7 = this.ab.length;
            for (n8 = 0; n8 < n7; ++n8) {
                int n10 = this.ab[n8].length;
                for (int i2 = 0; i2 < n10; ++i2) {
                    int n11;
                    byte by;
                    int n12;
                    int n13;
                    b[] bArray;
                    if (this.ab[n8][i2] <= 0 || (bArray = this.d(i2, n8)) != null && bArray != b2 || b2.c == 2 && bArray != b2) continue;
                    if (t3 != null) {
                        bArray = b2.a(b2.l, i2, n8, (int)b.a(t3, 4), (int)b.a(t3, 5), (byte)0);
                        for (n13 = 0; n13 < bArray.length; ++n13) {
                            n12 = this.a(b2, t3, i2, n8, bArray[n13], null, null);
                            if (n12 <= n3) continue;
                            this.cU = null;
                            this.cT = bArray[n13];
                            n3 = n12;
                            n2 = n5;
                            this.cR = i2;
                            this.cS = n8;
                        }
                    }
                    if (t3 == null && t4 != null) {
                        int n14 = b.a(t4, 4);
                        n13 = b.a(t4, 5);
                        n12 = b.a(t4, 0);
                        this.z = n12 > 0 ? (n13 == 99 ? this.cV : b2.a(b2.l, i2, n8, n14, n13, (byte)2)) : null;
                        if (this.z != null) {
                            for (n14 = 0; n14 < this.z.length; ++n14) {
                                if (this.z[n14] == b2 || this.z[n14].e == this.z[n14].d[6] || (n13 = this.a(b2, t4, i2, n8, null, this.z[n14], null)) <= n3) continue;
                                this.cT = null;
                                this.cU = this.z[n14];
                                this.bd = t4;
                                n3 = n13;
                                this.cR = i2;
                                this.cS = n8;
                            }
                        }
                    }
                    if (t5 != null && (by = b.b(t5, 2)) > 0 && b2.e != b2.d[6] && (n13 = this.a(b2, t5, i2, n8, null, null, null)) > n3) {
                        this.cT = null;
                        this.cU = null;
                        this.be = t5;
                        n3 = n13;
                        this.cR = i2;
                        this.cS = n8;
                    }
                    if ((n11 = this.a(b2, t3, i2, n8, null, null, null)) <= n3) continue;
                    this.cT = null;
                    this.cU = null;
                    n3 = n11;
                    this.cR = i2;
                    this.cS = n8;
                }
            }
        }
        if (b2.c == 1) {
            if (this.cT == null && this.cU == null) {
                this.cR = b2.f;
                this.cS = b2.g;
            } else {
                b2.c = 0;
            }
        }
        if (n2 != -1) {
            t t6 = (t)b2.n.elementAt(n2);
            b2.a(t6);
        }
        this.cX = null;
        b b4 = this.d(this.cR, this.cS);
        if (b4 != null && b4 != b2) {
            this.cX = b4;
            this.cP = 0;
            return;
        }
        n5 = Math.abs(b2.f - this.P);
        n6 = Math.abs(b2.g - this.Q);
        if (n5 >= 8 || n6 >= 8) {
            this.b((int)b2.f, (int)b2.g);
        } else {
            this.c(b2.f, b2.g);
        }
        this.p = b2;
        this.cP = (byte)3;
    }

    private int a(b b2, t t2, int n2, int n3, b b3, b b4, b b5) {
        byte by;
        int n4;
        int n5;
        int n6 = 0;
        if (this.da != -1) {
            if (this.bD[n3][n2] > 0) {
                n6 = 0 + (100 + 100 * this.bD[n3][n2] / 10);
            } else {
                n5 = Math.abs(this.da - b2.f) + Math.abs(this.db - b2.g);
                n4 = Math.abs(this.da - n2) + Math.abs(this.db - n3);
                if (b2.d[7] > 0) {
                    n6 = 0 + 100 * (n5 - n4) / b2.d[7];
                }
                if (u.a(b2.p.b, n2, n3) <= 1) {
                    n6 += 20;
                }
            }
        }
        if (b3 != null) {
            if (b3.s == 4) {
                n5 = 0;
                if (b2.q == 2) {
                    n5 = 1;
                }
                n6 = n5 != 0 ? (n6 += b.d(b2) + 15) : (n6 -= 250);
            } else {
                if (!b3.a(t2, b2, n2, n3)) {
                    n6 += b.a(b2, n2, n3, b3) * 5;
                } else {
                    n5 = b.a(b2, n2, n3, b3) * 9 / 2 - b.a(b3, n2, n3, b2);
                    n6 += n5;
                }
                if (t2 != null) {
                    n6 += b.a(t2, 0) * 10;
                    n6 += b.a(t2, 1);
                }
                if (b.a(t2, 7) != 0) {
                    b[] bArray = this.a(b3, -1, -1, (byte)0, t2);
                    n6 += 150 * bArray.length;
                }
            }
        }
        if (b4 != null) {
            if (b4.k.b == 5) {
                n6 += 500;
            }
            n6 += 200 + (b4.d[6] - b4.e) * 15;
        }
        if (t2 != null && (by = b.b(t2, 2)) > 0) {
            n4 = b2.d[6] - b2.e;
            if (n4 >= by) {
                n6 += 5000;
            }
            n6 += 40 + n4 * 150;
        }
        n6 += u.b(n2, n3) << 3;
        n6 += u.a(n2, n3);
        if (b2.e < b2.d[6] && u.c(n2, n3) > 0) {
            n6 += b2.d[6] - b2.e;
        }
        if (this.bD[n3][n2] > 0) {
            int n7 = this.bD[n3][n2];
            n4 = 10 - (b2.d[7] + 1) / 2;
            if (n7 > n4) {
                n7 = n4;
            }
            n6 += 50 + n7 * 100 / n4;
        } else if (this.da != -1) {
            int n8 = Math.abs(this.da - b2.f) + Math.abs(this.db - b2.g);
            n4 = Math.abs(this.da - n2) + Math.abs(this.db - n3);
            if (b2.d[7] > 0) {
                n6 += 50 * (n8 - n4) / b2.d[7];
            }
        }
        if (b2.d[7] > 0) {
            n6 += 20 * (Math.abs(n2 - b2.f) + Math.abs(n3 - b2.g)) / b2.d[7];
        }
        return n6;
    }

    private void A() {
        b[] bArray;
        if (this.F == 0) {
            this.dc = (byte)this.P;
            this.dd = (byte)this.Q;
        }
        this.F = (byte)((this.F + 1) % this.aG);
        if (this.F == 0) {
            this.G = (byte)(this.G + 1);
        }
        if (this.aN[this.F] == 2) {
            this.A();
            return;
        }
        for (int i2 = this.n.size() - 1; i2 >= 0; --i2) {
            bArray = (b[])this.n.elementAt(i2);
            ((b[])this.n.elementAt(i2)).s = 0;
            bArray.z = 0;
            bArray.e((byte)7);
            if (this.F != 0) continue;
            bArray.e((byte)4);
            bArray.e((byte)6);
        }
        if (this.aN[this.F] == 1) {
            b b2 = this.b((byte)0);
            if (b2 != null && !b2.c((byte)1)) {
                this.dc = b2.f;
                this.dd = b2.g;
            }
            this.c(this.dc, this.dd);
        }
        if (this.aN[this.F] == 0) {
            m m2 = this;
            bArray = m2.a(-1, 0, m2.F);
            m2.de = new Vector(bArray.length);
            for (int i3 = 0; i3 < bArray.length; ++i3) {
                int n2;
                for (n2 = 0; n2 < i3; ++n2) {
                    b b3 = (b)m2.de.elementAt(n2);
                    int n3 = u.a(b3.p.b);
                    int n4 = u.a(bArray[i3].p.b);
                    if (b3.k.b == 5) {
                        n3 = 100;
                    }
                    if (bArray[i3].k.b == 5) {
                        n4 = 100;
                    }
                    if (n4 >= n3 && (n4 != n3 || bArray[i3].d[6] - bArray[i3].e >= b3.d[6] - b3.e)) continue;
                    m2.de.insertElementAt(bArray[i3], n2);
                    break;
                }
                if (n2 != i3) continue;
                m2.de.addElement(bArray[i3]);
            }
            m2.cQ = 0;
            m2.cP = 0;
        }
        if (this.b(-1, 0, this.F) <= 0) {
            this.A();
        }
    }

    private void B() {
        for (int i2 = 0; i2 < this.n.size(); ++i2) {
            int n2;
            b b2 = (b)this.n.elementAt(i2);
            if (b2.c((byte)1) || b2.e <= 0) continue;
            if (this.E[this.F] == this.E[b2.q] && g.a(b2, (byte)14) != null) {
                n2 = 0;
                n2 = b2.d[6] * 10 / 100;
                if (b2.e + n2 > b2.d[6]) {
                    n2 = b2.d[6] - b2.e;
                }
                b2.e = (byte)(b2.e + n2);
                if (n2 == 0) continue;
                p.a(b2, (byte)n2, b2.e, null, true);
                continue;
            }
            n2 = u.c(b2.f, b2.g);
            if ((n2 = b2.d[6] * n2 / 100) == 0) continue;
            if (this.E[this.F] == this.E[b2.q]) {
                if (n2 <= 0) continue;
                if (b2.e + n2 > b2.d[6]) {
                    n2 = b2.d[6] - b2.e;
                }
                b2.e = (byte)(b2.e + n2);
                if (n2 == 0) continue;
                p.a(b2, (byte)n2, b2.e, null, true);
                continue;
            }
            if (n2 >= 0 || b2.e <= 1) continue;
            if (b2.e + n2 <= 1) {
                n2 = 1 - b2.e;
            }
            b2.e = (byte)(b2.e + n2);
            p.a(b2, (byte)n2, b2.e, null, true);
        }
    }

    public static Vector a(Vector vector) {
        int n2 = vector.size();
        Vector<b> vector2 = new Vector<b>();
        for (int i2 = 0; i2 < n2; ++i2) {
            int n3;
            b b2 = (b)vector.elementAt(i2);
            for (n3 = 0; n3 < vector2.size(); ++n3) {
                b b3 = (b)vector2.elementAt(n3);
                if (b2.u.i < b3.u.i) {
                    vector2.insertElementAt(b2, n3);
                    break;
                }
                if (b2.u.i != b3.u.i || b2.u.h >= b3.u.h) continue;
                vector2.insertElementAt(b2, n3);
                break;
            }
            if (n3 != vector2.size()) continue;
            vector2.addElement(b2);
        }
        return vector2;
    }

    public final void a(int n2, boolean bl) {
        if (this.ah) {
            return;
        }
        this.ah = true;
        this.df = false;
        this.dg = this.S;
        this.dh = n2;
    }

    public final void e(int n2, int n3) {
        this.di = true;
        this.dk = n3;
        this.dj = 5;
    }

    public final void f(int n2, int n3) {
        this.ai = true;
        this.dm = n3;
        this.dl = n2;
    }

    public final boolean a(r r2, int n2, int n3) {
        if (r2 == null) {
            return false;
        }
        n2 = r2.h + n2 + 8 - 12;
        int n4 = r2.i + n3 + 16 - 24;
        n3 = this.B;
        int n5 = this.C;
        return r.a(n2, n4, 24, 24, 0, 0, n3, n5);
    }

    private a b(String string) {
        a a2 = new a(10, 15, 15);
        a2.a(null, null, string, this.B, -1, (byte)3);
        a2.x = false;
        a2.s = h.q;
        a2.u = h.g;
        a2.t = h.g;
        return a2;
    }

    private void a(a a2, Vector object) {
        Object object2;
        int n2;
        this.dn = new a(15, 15, 15);
        this.dn.aa = this.am;
        boolean bl = false;
        a a3 = this.b(f.a(101));
        this.dn.a(a3, 0, 0, 0);
        int n3 = 0 + a3.H;
        this.dH = new a[2];
        for (n2 = 0; n2 < this.dH.length; ++n2) {
            this.dH[n2] = new a(1, 14, 15);
            object2 = n2 == 0 ? Integer.toString(b.b) : "";
            this.dH[n2].a(null, (String)object2, this.an, -1);
            if (n2 == 0) {
                this.dn.a(this.dH[n2], 0, n3, 0);
            } else {
                this.dn.a(this.dH[n2], this.an, n3, 0);
            }
            this.dH[n2].x = false;
            this.dH[n2].i = true;
            this.dH[n2].ah = false;
            this.dH[n2].u = h.N;
            this.dH[n2].t = h.O;
        }
        n3 += this.dH[0].H;
        this.do = new a(11, 12, 15);
        this.do.af = Y;
        this.do.ag = Y;
        object2 = object;
        object = this;
        n2 = ((Vector)object2).size();
        Vector<String> vector = new Vector<String>(n2);
        Vector<o> vector2 = new Vector<o>(n2);
        Vector<String> vector3 = new Vector<String>(n2);
        for (int i2 = 0; i2 < n2; ++i2) {
            b b2 = (b)((Vector)object2).elementAt(i2);
            vector.addElement(b2.p.g);
            byte by = b2.p.a;
            if (b2.p.a >= ((m)object).W.length) {
                by = 0;
            }
            vector2.addElement(((m)object).W[by]);
            vector3.addElement(String.valueOf(b2.p.d));
        }
        ((m)object).dR = null;
        ((m)object).dT = null;
        ((m)object).dS = null;
        ((m)object).dR = new String[vector.size()];
        ((m)object).dT = new o[vector2.size()];
        ((m)object).dS = new String[vector3.size()];
        vector.copyInto(((m)object).dR);
        vector2.copyInto(((m)object).dT);
        vector3.copyInto(((m)object).dS);
        if (((f)object).am < 170) {
            ((m)object).dT = null;
        }
        this.do.a(this.dR, this.dT, this.dS, true, 0, n3, this.al, this.am - n3, 0, 0, this.a, true);
        this.do.y = false;
        this.do.ah = false;
        this.do.u = h.d;
        this.do.t = h.d;
        this.do.q = 100;
        this.dn.a(this.do, 0, n3, 0);
        this.dn.Y = true;
        this.dn.a((f)a2);
        this.dn.a((byte)1, true);
        this.dn.a((byte)0, true);
        f.ak.a(this.dn);
    }

    public final a a(String string, String string2, int n2, int n3) {
        return this.a(string, string2, n2, -1, n3, 12, 15, true);
    }

    private final a a(String string, String string2, int n2, int n3, int n4, int n5, int n6, boolean bl) {
        a a2 = new a(10, 12, 15);
        a2.a(string, string2, this.al, -1);
        a2.a(this.an, n2 / 2, 3);
        a2.b = this;
        a2.T = n4;
        a2.u = h.N;
        a2.t = h.O;
        if (bl) {
            m.a(a2);
        }
        return a2;
    }

    private a a(String string, f f2, a a2, int n2, int n3) {
        a a3 = new a(10, 12, 15);
        a3.a(null, string, this.al, -1);
        a3.a(this.an, this.ao, 3);
        a3.T = n2;
        a3.s = h.p;
        if (n3 != -1) {
            a3.t = h.R;
        }
        a3.u = h.R;
        a3.f = a2;
        a3.a(f2);
        f.ak.a(a3);
        m.a(a3);
        return a3;
    }

    public final void a(String string, String string2) {
        f f2 = f2.a(string, string2, f2.C, 1200);
        v0.s = h.p;
        f.ak.a(f2);
    }

    public final void a(String object, String object2, b b2, o o2, int n2, int n3) {
        f f2 = f2.a((String)object, (String)object2, f2.C, 1200);
        v0.c = o2;
        ((a)f2).g = b2;
        if (n2 != -1) {
            ((a)f2).s = n2;
        }
        object = new k();
        new k().c = (byte)-99;
        object2 = new p(2);
        new p(2).k = b2;
        ((p)object2).l = f2;
        ((k)object).b = object2;
        k.e.addElement(object);
    }

    private void f(byte by) {
        this.dy = by;
        this.du = new a(15, 15, 15);
        this.du.aa = this.am;
        this.dv = new a(3, 15, 15);
        this.dv.u = h.P;
        this.dv.t = h.Q;
        by = 0;
        this.dw = new a(10, 13, 15);
        this.dw.a(this.dv.n[0].a(false), null, this.dv.n[0].k.e, this.B, -1, (byte)3);
        this.dw.s = h.q;
        this.dw.u = h.L;
        this.dw.t = h.M;
        this.du.a(this.dw, 0, 0, 0);
        this.dw.x = false;
        by = (byte)(0 + this.dw.H);
        this.du.a(this.dv, 0, (int)by, 20);
        by = (byte)(this.dw.H + this.dv.H);
        this.dx = this.a(this.dv.n[0], this.dv.n[0].n, 0, by, this.B, this.am - by, true, null, (byte)2, (byte)15, 20);
        this.du.a(this.dx, 0, (int)by, 20);
        this.dx.y = false;
        this.dx.ah = false;
        this.dx.u = h.d;
        this.dx.t = h.d;
        this.du.Y = true;
        this.du.a(this);
        this.du.a((byte)0, false);
        this.dv.a((byte)0, true);
        f.ak.a(this.du);
    }

    private void C() {
        b b2 = this.dv.n[this.dv.J];
        this.dw.R = 0;
        this.dw.a(b2.a(false), null, b2.k.e, this.dw.G, -1, (byte)3);
        this.a(b2, b2.n, true, this.dx);
        this.dx.a(this.dR, this.dT, this.dS, true, 0, this.dx.F, this.B, this.dx.H, 0, 0, null, true);
        this.dw.a();
        this.dx.a();
    }

    private void d(boolean bl) {
        try {
            t t2;
            t t3 = t2 = (t)this.dG.j.elementAt(this.dG.J);
            m m2 = this;
            m2.a(t3, -1, false);
            if (this.dD == 1 && bl) {
                int n2;
                short s2 = t2.a.k;
                if (this.dF != null && this.dF.J == 1) {
                    n2 = t.b(t2);
                }
                this.dH[1].a(null, String.valueOf(n2), this.an, -1);
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    private void a(b b2, b b3, f f2) {
        if (b2.n.size() <= 0 && b3.n.size() <= 0) {
            return;
        }
        this.dA = new a(15, 15, 15);
        this.dA.aa = this.am;
        this.dA.g = b2;
        this.dA.h = b3;
        boolean bl = false;
        String[] stringArray = new String[]{b2.k.e, b3.k.e};
        this.dB = new a(14, 15, 15);
        this.dB.a(stringArray, this.al, -1, this.a, (byte)1);
        this.dB.w = false;
        this.dB.t = this.dB.u = h.g;
        this.dA.a(this.dB, 0, 0, 0);
        int n2 = 0 + this.dB.H;
        int n3 = (this.am - n2) / 2;
        this.dC = new a[2];
        for (int i2 = 0; i2 < this.dC.length; ++i2) {
            b b4 = i2 == 0 ? b2 : b3;
            this.dC[i2] = this.a(b4, b4.n, 0, n2, this.B, n3, true, this.a, (byte)14, (byte)15, 20);
            this.dC[i2].u = this.dC[i2].t = h.d;
            this.dA.a(this.dC[i2], 0, n2, 0);
            n2 += this.dC[i2].H;
            this.dC[i2].ah = false;
        }
        if (this.dC[0].L > 0) {
            this.dC[1].y = false;
            this.dC[1].x = false;
        } else {
            this.dC[0].y = false;
            this.dC[0].x = false;
            this.dB.J = 1;
        }
        this.dA.Y = true;
        this.dA.a((byte)0, false);
        this.dB.a((byte)0, true);
        this.dA.a(f2);
        f.ak.a(this.dA);
    }

    private Vector a(int n2, b b2) {
        Vector vector = null;
        if (n2 == 1) {
            vector = b2.n;
        } else if (this.dD == 2) {
            vector = t.c;
        } else if (this.dD == 1) {
            vector = l.d(this.bs);
        }
        return vector;
    }

    private void D() {
        try {
            if (this.dD == 1) {
                this.dH[1].a(null, "", this.an, -1);
            }
            this.dF.K = -1;
            this.dF.v = (byte)2;
            this.dF.d = true;
            this.dG.J = 0;
            this.dG.N = 0;
            this.dG.x = false;
            this.dG.y = false;
            this.dG.d = false;
            if (this.dI != null) {
                this.dI.x = false;
            }
            this.dF.x = true;
            this.dE.a();
            this.dE.P = false;
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    private void a(byte by, f f2, b object) {
        this.dD = by;
        Object object2 = this.a(0, (b)object);
        Object object3 = new String[]{""};
        if (by == 1 || by == 2) {
            this.dE = new a(15, 15, 15);
            this.dF = new a(14, 15, 15);
            this.dG = new a(11, 14, 15);
            object3 = by == 1 ? this.bY : new String[]{f.a(59), ((b)object).k.e};
        }
        this.dE.aa = this.am;
        this.dE.g = object;
        int n2 = 0;
        this.dF.a((String[])object3, this.al, -1, this.a, (byte)1);
        this.dF.K = -1;
        this.dF.u = h.g;
        this.dF.t = h.g;
        this.dE.a(this.dF, 0, 0, 0);
        n2 = 0 + this.dF.H;
        if (this.dD == 1) {
            this.dH = new a[2];
            for (int i2 = 0; i2 < this.dH.length; ++i2) {
                this.dH[i2] = new a(1, 14, 15);
                object3 = i2 == 0 ? Integer.toString(b.b) : "";
                this.dH[i2].a(null, (String)object3, this.an, -1);
                if (i2 == 0) {
                    this.dE.a(this.dH[i2], 0, n2, 0);
                } else {
                    this.dE.a(this.dH[i2], this.an, n2, 0);
                }
                this.dH[i2].x = false;
                this.dH[i2].i = true;
                this.dH[i2].ah = false;
                this.dH[i2].u = h.N;
                this.dH[i2].t = h.O;
            }
            n2 += this.dH[0].H;
        }
        if (object2.size() > 0) {
            this.a((b)object, (Vector)object2, true, this.dG);
            object3 = (t)object2.elementAt(0);
            this.dG.l = false;
        } else {
            this.a((b)object, ((b)object).n, true, this.dG);
            object3 = (t)((b)object).n.elementAt(0);
            this.dF.J = 1;
            this.dG.l = true;
        }
        object2 = object3;
        object = this;
        this.dI = ((m)object).a((t)object2, -1, false);
        this.dI.x = false;
        this.dG.a(this.dR, this.dT, this.dS, true, 0, n2, this.B, this.am - n2 - this.dJ[0].H, 0, 0, this.a, true);
        this.dG.x = false;
        this.dG.y = false;
        this.dG.d = false;
        this.dG.ah = false;
        this.dG.u = this.dG.t = h.d;
        if (by == 2) {
            this.dG.u = h.C;
            this.dG.t = h.D;
            this.dG.q = 100;
        }
        this.dE.a(this.dG, 0, n2, 0);
        this.dE.a(this.dI, 0, 0, 20);
        this.dE.Y = true;
        this.dE.a((byte)0, false);
        this.dF.a((byte)0, true);
        this.dG.a((byte)0, true);
        this.dG.a((byte)1, true);
        this.dE.a(f2);
        f.ak.a(this.dE);
    }

    private void E() {
        this.dI = null;
        this.dJ = null;
        this.dK = null;
    }

    private a a(t t2, int n2, boolean bl) {
        int n3;
        int n4;
        byte stringArray2;
        Object object;
        this.dJ = null;
        int n5 = 14;
        boolean bl2 = bl;
        int n6 = n2;
        t t3 = t2;
        m m2 = this;
        String[] stringArray = f.a(t3.a.i, m2.al - 4 - (a.ai << 1), h.Y);
        int aArray = m2.ck.length;
        if (bl2) {
            aArray = m2.cj.length;
        }
        Vector<String> n8 = new Vector<String>(aArray);
        Vector<o> i3 = new Vector<o>(aArray);
        Vector<Object[]> n9 = new Vector<Object[]>(aArray);
        for (int objectArray = 0; objectArray < aArray; ++objectArray) {
            byte objectArray2 = m2.ck[objectArray];
            if (bl2) {
                objectArray2 = m2.cj[objectArray];
            }
            if (!t3.a.a() && objectArray2 != 14 && objectArray2 != 13) continue;
            n8.addElement(m2.ac[objectArray2]);
            i3.addElement(m2.ar.b[objectArray2]);
            object = "-";
            switch (objectArray2) {
                case 8: {
                    if (bl2) {
                        object = String.valueOf(b.a(m2.o, t3, null, false));
                        break;
                    }
                    object = String.valueOf(b.a(t3, 0));
                    break;
                }
                case 10: {
                    if (bl2) {
                        object = String.valueOf(b.b(m2.o, t3, null));
                        break;
                    }
                    object = String.valueOf(b.a(t3, 1));
                    break;
                }
                case 9: {
                    if (bl2) {
                        object = String.valueOf(b.a(m2.o, t3, null));
                        break;
                    }
                    object = String.valueOf(b.a(t3, 2));
                    break;
                }
                case 11: {
                    if (!bl2) break;
                    object = String.valueOf(b.a(m2.o, t3));
                    break;
                }
                case 12: {
                    stringArray2 = b.a(t3, 4);
                    byte by = b.a(t3, 5);
                    n4 = by;
                    if (by == 99) break;
                    if (stringArray2 == n4) {
                        object = String.valueOf(stringArray2);
                        break;
                    }
                    object = stringArray2 + "." + n4;
                    break;
                }
                case 13: {
                    object = String.valueOf(t3.a.q);
                    break;
                }
                case 14: {
                    byte by = t3.a.j;
                    n3 = by;
                    if (by <= 0) break;
                    object = String.valueOf(n3);
                }
            }
            n9.addElement((Object[])object);
        }
        Object[] objectArray = new String[n8.size()];
        Object[] objectArray2 = new o[i3.size()];
        object = new String[n9.size()];
        n8.copyInto(objectArray);
        i3.copyInto(objectArray2);
        n9.copyInto((Object[])object);
        stringArray2 = 0;
        if (objectArray.length < 3) {
            stringArray2 = 1;
        }
        n3 = n4 = stringArray.length;
        if (stringArray2 != 0) {
            --n3;
        }
        int n7 = 1 + n3 / 2;
        if (n3 % 2 != 0) {
            ++n7;
        }
        if (stringArray[0].equals("")) {
            n7 = 1;
            n3 = n4;
        }
        a[] aArray2 = new a[n7];
        int n10 = 0;
        for (int i2 = 0; i2 < n7; ++i2) {
            aArray2[i2] = new a(17, 14, 15);
            int n11 = i2 == 0 ? n4 - n3 : 2;
            String[] stringArray3 = null;
            if (n11 != 0) {
                if (n10 + n11 > stringArray.length) {
                    n11 = stringArray.length - n10;
                }
                stringArray3 = new String[n11];
                System.arraycopy(stringArray, n10, stringArray3, 0, n11);
                n10 += n11;
            }
            if (i2 == 0) {
                aArray2[i2].a((String[])objectArray, (o[])objectArray2, (String[])object, true, stringArray3, n6);
                if (bl2) {
                    aArray2[i2].g = m2.o;
                }
            } else {
                aArray2[i2].a(stringArray3, n6);
            }
            if (i2 != 0) {
                aArray2[i2].v = (byte)3;
            }
            aArray2[i2].X = true;
            aArray2[i2].ah = false;
            aArray2[i2].t = h.I;
            aArray2[i2].u = h.J;
        }
        this.dJ = aArray2;
        if (this.dI == null) {
            this.dI = new a(16, 15, 15);
            this.dI.aa = this.am;
        } else {
            this.dI.V.removeAllElements();
        }
        for (int i4 = 0; i4 < this.dJ.length; ++i4) {
            this.dI.a(this.dJ[i4], 0, this.am, 36);
        }
        this.dI.Z = this.dJ.length;
        this.dI.W = 0;
        return this.dI;
    }

    private a a(f f2, String[] stringArray, byte[] object) {
        if (stringArray == null || stringArray.length == 0) {
            return null;
        }
        object = new a(11, 12, 3);
        if (this.am <= 128) {
            ((a)object).a(stringArray, this.aB, this.ao, -1, this.am - 14, 3, 0, this.a);
        } else {
            ((a)object).a(stringArray, this.aB, this.aC, -1, this.C - 14, 3, 0, this.a);
        }
        ((a)object).y = false;
        ((a)object).t = h.g;
        ((a)object).q = 100;
        ((a)object).a(f2);
        m.a((a)object);
        f.ak.a((f)object);
        return object;
    }

    private static void a(a a2) {
        if (a2 == null) {
            return;
        }
        if (a2.H > 30) {
            a2.D = a2.F + (a2.H >> 1) - 10;
            a2.I = a2.H;
            a2.H = 20;
            a2.v = 0;
        }
    }

    private void a(b b2, f f2) {
        int n2 = 0;
        this.dN = new a(15, 15, 15);
        this.dN.aa = this.am;
        this.dN.u = h.K;
        this.dO = new a(5, 13, 15);
        this.dO.g = b2;
        this.dO.a(b2);
        this.dO.e = this.b((int)b2.b());
        this.dO.u = h.L;
        this.dO.t = h.M;
        this.dN.a(this.dO, this.aB, 0, 17);
        n2 = 0 + this.dO.H;
        this.dP = new a(14, 15, 15);
        this.dP.a(this.bZ, this.B, -1);
        this.dP.s = h.q;
        this.dP.u = h.N;
        this.dP.t = h.O;
        this.dN.a(this.dP, this.aB, n2, 17);
        n2 += this.dP.H;
        this.dQ = new a[3];
        for (int i2 = 0; i2 < this.dQ.length; ++i2) {
            if (i2 == 0) {
                this.dQ[i2] = this.a(this.cj, b2, 0, n2, this.B, this.am - n2, 0);
            } else if (i2 == 1) {
                this.dQ[i2] = this.a(this.ci, b2, 0, n2, this.B, this.am - n2, 0);
            } else if (i2 == 2) {
                this.dQ[i2] = this.a(b2, b2.n, 0, n2, this.B, this.am - n2, true, null, (byte)2, (byte)15, 20);
            }
            if (i2 != 0) {
                this.dQ[i2].v = (byte)3;
            }
            this.dQ[i2].u = this.dQ[i2].t = h.d;
            this.dN.a(this.dQ[i2], 0, n2, 20);
            this.dQ[i2].ah = false;
        }
        this.dQ[2].a((byte)0, true);
        this.dN.a(f2);
        this.dN.a((byte)0, false);
        this.dN.Y = true;
        f.ak.a(this.dN);
    }

    private a a(byte[] byArray, b b2, int n2, int n3, int n4, int n5, int n6) {
        Object object;
        a a2 = new a(1, 2, 15);
        n6 = byArray.length;
        Vector<String> vector = new Vector<String>(n6);
        Vector<o> vector2 = new Vector<o>(n6);
        Vector<Object[]> vector3 = new Vector<Object[]>(n6);
        for (int i2 = 0; i2 < n6; ++i2) {
            byte by = byArray[i2];
            vector.addElement(this.ac[by]);
            vector2.addElement(this.ar.b[by]);
            object = "--";
            switch (by) {
                case 8: {
                    if (b2.l == null) break;
                    object = String.valueOf(b.a(b2, b2.l, null, false));
                    break;
                }
                case 9: {
                    if (b2.l == null) break;
                    object = String.valueOf(b.a(b2, b2.l, null));
                    break;
                }
                case 10: {
                    if (b2.l == null) break;
                    object = String.valueOf(b.b(b2, b2.l, null));
                    break;
                }
                case 11: {
                    if (b2.l == null) break;
                    object = String.valueOf(b.a(b2, b2.l));
                    break;
                }
                case 1: {
                    object = String.valueOf(b.a(b2, (byte)0));
                    break;
                }
                case 2: {
                    object = String.valueOf(b.a(b2, (byte)3));
                    break;
                }
                case 3: {
                    object = String.valueOf(b.a(b2, (byte)7));
                    break;
                }
                case 4: {
                    object = String.valueOf(b.a(b2, (byte)4));
                    break;
                }
                case 5: {
                    object = String.valueOf(b.a(b2, (byte)1));
                    break;
                }
                case 6: {
                    object = String.valueOf(b.a(b2, (byte)2));
                    break;
                }
                case 7: {
                    object = String.valueOf(b.a(b2, (byte)5));
                    break;
                }
                case 12: {
                    if (b2.l == null) break;
                    by = b.a(b2.l, 4);
                    byte by2 = b.a(b2.l, 5);
                    if (by2 == 99) break;
                    object = by == by2 ? String.valueOf(by) : by + "." + by2;
                }
            }
            vector3.addElement((Object[])object);
        }
        Object[] objectArray = new String[vector.size()];
        Object[] objectArray2 = new o[vector2.size()];
        object = new String[vector3.size()];
        vector.copyInto(objectArray);
        vector2.copyInto(objectArray2);
        vector3.copyInto((Object[])object);
        a2.a((String[])objectArray, (o[])objectArray2, (String[])object, true, n4, n5);
        a2.a(0, n3, 0);
        return a2;
    }

    private a a(b b2, Vector vector, int n2, int n3, int n4, int n5, boolean bl, o o2, byte by, byte by2, int n6) {
        a a2 = new a(11, by, by2);
        this.a(b2, vector, true, a2);
        a2.a(this.dR, this.dT, this.dS, true, n2, n3, n4, n5, n6, 0, o2, bl);
        a2.j = vector;
        return a2;
    }

    private void a(b b2, Vector vector, boolean bl, a a2) {
        Vector vector2 = vector;
        int n2 = vector2.size();
        Vector<String> vector3 = new Vector<String>(n2);
        Vector<o> vector4 = new Vector<o>(n2);
        Vector<String> vector5 = new Vector<String>(n2);
        new Vector(n2);
        new Vector();
        for (int i2 = 0; i2 < n2; ++i2) {
            t t2 = (t)vector2.elementAt(i2);
            vector3.addElement(t2.a.h);
            byte by = b.c(t2);
            if (by != -1) {
                vector4.addElement(this.e.b[by]);
            } else {
                vector4.addElement(null);
            }
            if (t2.b == 0) {
                vector5.addElement("-");
                continue;
            }
            vector5.addElement(String.valueOf(t2.b));
        }
        this.dR = null;
        this.dT = null;
        this.dS = null;
        this.dR = new String[vector3.size()];
        this.dT = new o[vector4.size()];
        this.dS = new String[vector5.size()];
        vector3.copyInto(this.dR);
        vector4.copyInto(this.dT);
        vector5.copyInto(this.dS);
        a2.j = vector;
        if (!bl) {
            return;
        }
        a2.k = (byte)-1;
        if (vector.size() > 0 && bl) {
            a2.m = new int[vector.size()];
            for (int i3 = 0; i3 < vector.size(); ++i3) {
                t t3 = (t)vector.elementAt(i3);
                a2.m[i3] = a2.s;
                if (b2.q == 2 && b2.m == t3) {
                    a2.m[i3] = h.o;
                    continue;
                }
                if (!b.a(b2, t3, (byte)1)) {
                    a2.m[i3] = h.n;
                }
                if (!a2.l || t3 != b2.l) continue;
                a2.k = (byte)i3;
            }
        }
    }

    public final a a(String string, byte by, int n2) {
        if (string.trim().equals("")) {
            return null;
        }
        a a2 = new a(7, 14, 15);
        int n3 = (h.ac << 1) + (a.aj << 1);
        if (n3 < A) {
            n3 = A;
        }
        a2.a(string, this.al, n3, by, n2 == 0);
        a2.a(0, this.am - n3, 0);
        if (n2 == 1) {
            a2.u = h.i;
            a2.t = h.j;
        } else if (n2 == 0) {
            a2.u = h.f;
            a2.t = h.g;
        } else {
            a2.u = h.r;
            a2.t = h.s;
            a2.s = h.t;
        }
        m.a(a2);
        f.ak.a(a2);
        return a2;
    }

    public final a a(String string, b b2) {
        byte by = -1;
        int n2 = -1;
        if (b2 != null) {
            by = b2.b();
            int n3 = n2 = b2.q == 2 ? 1 : 0;
        }
        if (b2 != null && by == -1) {
            string = b2.k.e + "\uff1a\n" + string;
        }
        f f2 = f2.a(string, by, n2);
        return f2;
    }

    private void a(boolean bl, boolean bl2) {
        try {
            if (bl) {
                this.a(null, this.dK.j, false, this.dK);
                this.dK.a(this.dR, this.dT, this.dS, true, this.dK.E, this.dK.F, this.dK.G, this.dK.H, 0, 0, this.a, false);
            }
            if (bl2) {
                t t2 = (t)this.dK.j.elementAt(this.dK.J);
                this.a(t2, (int)A, this.bf == 2 || this.bf == 4);
                this.dI.a(this.dK, this.dK.E, this.dK.F, 0);
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    private void F() {
        int n2;
        this.ee = -this.aO / 16;
        this.ef = -this.aP / 16;
        this.eh = 0;
        this.eg = 0;
        this.ec = this.B;
        this.ed = this.C;
        this.dY = (this.B + 15) / 16 + 1;
        this.dZ = (this.C + 15) / 16 + 1;
        this.ea = this.dY << 4;
        this.eb = this.dZ << 4;
        if (this.dU == null || this.ea != this.dU.getWidth() || this.eb != this.dU.getHeight()) {
            this.dW = new boolean[this.dY];
            this.dX = new boolean[this.dZ];
            this.G();
            this.dU = Image.createImage((int)this.ea, (int)this.eb);
            this.dV = this.dU.getGraphics();
            this.dV.setColor(h.l);
            this.dV.fillRect(0, 0, this.ea, this.eb);
        }
        for (n2 = this.dY - 1; n2 >= 0; --n2) {
            this.b(n2 + this.ee, this.ef, n2, 0);
        }
        for (n2 = this.dZ - 1; n2 >= 0; --n2) {
            this.dX[n2] = false;
        }
    }

    private void G() {
        this.dU = null;
        this.dV = null;
        System.gc();
    }

    private final void b(int n2, int n3, int n4, int n5) {
        int n6;
        int[] nArray = this.ei;
        this.dW[n4] = false;
        for (n6 = this.dZ - 1; n6 >= 0; --n6) {
            int n7;
            nArray[n6] = n7 = n2 >= 0 && n2 < this.V && n3 >= 0 && n3 < this.U ? this.T[n3][n2] & 0xFF : 255;
            ++n3;
        }
        this.dV.setClip(n4 << 4, 0, 16, this.eb);
        for (n6 = this.dZ - 1; n6 >= 0; --n6) {
            if (nArray[n6] < 252) {
                this.bg[nArray[n6]].a(this.dV, n4 << 4, n5 << 4);
            }
            if (++n5 < this.dZ) continue;
            n5 = 0;
        }
    }

    private void h(Graphics graphics) {
        int n2;
        int n3;
        int n4;
        int n5 = this.aP;
        int n6 = this.aO;
        m m2 = this;
        int n7 = -n5 - (m2.ef << 4);
        for (n4 = -n6 - (m2.ee << 4); n4 < 0; n4 += 16) {
            --m2.ee;
            --m2.eh;
            if (m2.eh < 0) {
                m2.eh = m2.dY - 1;
            }
            m2.dW[m2.eh] = true;
        }
        while (n4 >= 16) {
            ++m2.ee;
            ++m2.eh;
            if (m2.eh >= m2.dY) {
                m2.eh = 0;
                m2.dW[m2.dY - 1] = true;
            } else {
                m2.dW[m2.eh - 1] = true;
            }
            n4 -= 16;
        }
        int n8 = 0;
        int n9 = m2.eh;
        while (n8 < m2.dY) {
            if (n9 >= m2.dY) {
                n9 -= m2.dY;
            }
            if (m2.dW[n9]) {
                m2.b(m2.ee + n8, m2.ef, n9, m2.eg);
            }
            ++n8;
            ++n9;
        }
        while (n7 < 0) {
            --m2.ef;
            --m2.eg;
            if (m2.eg < 0) {
                m2.eg = m2.dZ - 1;
            }
            m2.dX[m2.eg] = true;
            n7 += 16;
        }
        while (n7 >= 16) {
            ++m2.ef;
            ++m2.eg;
            if (m2.eg >= m2.dZ) {
                m2.eg = 0;
                m2.dX[m2.dZ - 1] = true;
            } else {
                m2.dX[m2.eg - 1] = true;
            }
            n7 -= 16;
        }
        n8 = 0;
        n9 = m2.eg;
        while (n8 < m2.dZ) {
            if (n9 >= m2.dZ) {
                n9 -= m2.dZ;
            }
            if (m2.dX[n9]) {
                int n10;
                n6 = n9;
                n3 = m2.eh;
                n2 = m2.ef + n8;
                n7 = m2.ee;
                m m3 = m2;
                m3.dX[n6] = false;
                int[] nArray = m3.ei;
                n4 = n3;
                for (n10 = m3.dY - 1; n10 >= 0; --n10) {
                    n3 = 255;
                    if (n7 >= 0 && n7 < m3.V && n2 >= 0 && n2 < m3.U) {
                        n3 = m3.T[n2][n7] & 0xFF;
                    }
                    nArray[n10] = n3;
                    ++n7;
                }
                n3 = n4;
                m3.dV.setClip(0, n6 << 4, m3.ea, 16);
                for (n10 = m3.dY - 1; n10 >= 0; --n10) {
                    if (nArray[n10] < 252) {
                        m3.bg[nArray[n10]].a(m3.dV, n3 << 4, n6 << 4);
                    }
                    if (++n3 < m3.dY) continue;
                    n3 = 0;
                }
            }
            ++n8;
            ++n9;
        }
        int n11 = -this.aO % 16;
        n6 = -this.aP % 16;
        n5 = this.eh << 4;
        n4 = this.eg << 4;
        if (this.ec > this.bi) {
            n5 = 0;
        }
        if (this.ed > this.bj) {
            n4 = 0;
        }
        graphics.setClip(0, 0, this.ec, this.ed);
        graphics.drawImage(this.dU, -(n5 += n11), -(n4 += n6), 0);
        graphics.drawImage(this.dU, -n5, this.eb - n4, 0);
        graphics.drawImage(this.dU, this.ea - n5, -n4, 0);
        graphics.drawImage(this.dU, this.ea - n5, this.eb - n4, 0);
        Graphics graphics2 = graphics;
        m m4 = this;
        if (m4.K) {
            n5 = -m4.aO / 16;
            if (n5 < 0) {
                n5 = 0;
            }
            if ((n4 = (m4.B - m4.aO - 1) / 16) >= m4.V) {
                n4 = m4.V - 1;
            }
            if ((n7 = -m4.aP / 16) < 0) {
                n7 = 0;
            }
            if ((n8 = (m4.C - m4.aP - 1) / 16) >= m4.U) {
                n8 = m4.U - 1;
            }
            n9 = m4.aO < 0 ? m4.aO % 16 : m4.aO;
            int n12 = m4.aP < 0 ? m4.aP % 16 : m4.aP;
            while (n7 <= n8) {
                n2 = n9;
                for (n3 = n5; n3 <= n4; ++n3) {
                    if (m4.K && m4.ab[n7][n3] > 0) {
                        m4.aq.a(graphics2, n2, n12);
                    }
                    n2 += 16;
                }
                n12 += 16;
                ++n7;
            }
        }
        if (m4.D == 21) {
            if (m4.a(m4.aw, m4.P, m4.Q)) {
                graphics2.setColor(1868533);
            } else {
                graphics2.setColor(0xFF0000);
            }
            graphics2.fillRect(m4.l.h + m4.aO, m4.l.i + m4.aP, 16, 16);
        }
        if (k.d != null && m4.aU) {
            graphics2.setColor(1868533);
            for (n5 = k.d[0]; n5 <= k.d[2]; ++n5) {
                for (n4 = k.d[1]; n4 <= k.d[3]; ++n4) {
                    graphics2.fillRect((n5 << 4) + m4.aO + 1, (n4 << 4) + m4.aP + 1, 14, 14);
                }
            }
        }
    }

    public final void k() {
        int n2;
        if (this.bk == -1 || this.bl == -1) {
            return;
        }
        this.el = this.bk + 2 >= this.V / 2;
        this.r = null;
        this.eo = 0;
        this.ek = true;
        this.ej = this.z();
        if (l.a(this.aF)) {
            for (n2 = 0; n2 < this.n.size(); ++n2) {
                b b2 = (b)this.n.elementAt(n2);
                if (b2.k.b != 0) continue;
                this.ej.addElement(b2);
            }
        }
        if (this.ej.size() <= 0) {
            this.a((String)null, f.a(107));
            return;
        }
        n2 = this.ej.size() / 5;
        if (this.ej.size() % 5 != 0) {
            ++n2;
        }
        this.em = this.bk;
        if (this.el) {
            this.em = (byte)(this.em - n2);
        }
        this.en = (byte)(this.em + 5 + n2);
        int n3 = this.em;
        if (!this.el) {
            n3 = this.em + 5;
        }
        n2 = 0;
        int n4 = 0;
        for (int i2 = 0; i2 < this.ej.size(); ++i2) {
            b b3 = (b)this.ej.elementAt(i2);
            b3.e((byte)1);
            b3.a(n3 + n4, this.bl + n2);
            b3.u.x = this.el ? (byte)1 : 0;
            if (++n2 != 5) continue;
            n2 = 0;
            ++n4;
        }
        this.P = this.bk;
        this.Q = this.bl;
        this.l.a(this.P << 4, this.Q << 4);
        this.cx = this.aD;
        f.ak.l();
        this.e((byte)36);
    }

    private void H() {
        for (int i2 = 0; i2 < this.ej.size(); ++i2) {
            b b2 = (b)this.ej.elementAt(i2);
            if (b2.f >= this.bk && b2.f < this.bk + 5 && b2.g >= this.bl && b2.g < this.bl + 5) continue;
            b2.d((byte)1);
        }
        this.n = m.a(this.n);
    }

    private b b(int n2, int n3, boolean bl) {
        for (int i2 = 0; i2 < this.ej.size(); ++i2) {
            b b2 = (b)this.ej.elementAt(i2);
            if (bl && b2 == this.r || b2.f != n2 || b2.g != n3) continue;
            return b2;
        }
        return null;
    }

    private void i(Graphics graphics) {
        int n2;
        this.e(graphics);
        this.h(graphics);
        for (n2 = 0; n2 < 5; ++n2) {
            for (int i2 = 0; i2 < 5; ++i2) {
                this.aq.a(graphics, this.aO + (n2 + this.bk << 4), this.aP + (i2 + this.bl << 4));
            }
        }
        for (n2 = 0; n2 < this.ej.size(); ++n2) {
            b b2 = (b)this.ej.elementAt(n2);
            if (b2 == this.r) continue;
            b2.a(graphics, this.aO, this.aP, false);
        }
        if (this.r != null) {
            if (!this.ek) {
                this.r.f();
            }
            this.r.a(graphics, this.aO, this.aP, false);
        }
        graphics.setClip(0, 0, this.al, this.am);
        if (this.S % 200L == 0L) {
            this.l.b();
        }
        this.l.a(graphics, this.aO + 8, this.aP + 8, 3);
        n2 = this.al - 30;
        if (this.el) {
            n2 = 0;
        }
        h.a(graphics, this.eo + "/" + this.bn, n2, 2, 1, 20);
        this.a(graphics, 10);
        this.d(graphics);
    }

    private static byte i(int n2) {
        if (n2 < 3) {
            return 0;
        }
        if (n2 < 4) {
            return 1;
        }
        return 2;
    }

    private final void I() {
        String string = "";
        string = string + f.a(122, this.er <= 0 ? "-" : "" + this.er + "%");
        string = string + " ";
        string = string + f.a(123, this.es <= 0 ? "-" : "" + this.es);
        this.ev.a(null, string, this.al, -1);
    }

    private final boolean J() {
        int n2 = 0;
        for (int i2 = 0; i2 < this.eq.length; ++i2) {
            if (this.eq[i2] == null || this.eq[i2].a() == 13) continue;
            ++n2;
        }
        return n2 >= 2;
    }

    private final void K() {
        this.er = 0;
        if (!this.J()) {
            return;
        }
        if (m.c(8)) {
            this.er = (short)40;
        }
        block7: for (int i2 = 0; i2 < this.eq.length; ++i2) {
            if (this.eq[i2] == null) continue;
            if (this.eq[i2].a() == 13) {
                this.er = (short)(this.er + b.b(this.eq[i2], 5));
                continue;
            }
            switch (this.eq[i2].a.q) {
                case 1: {
                    this.er = (short)(this.er + 30);
                    continue block7;
                }
                case 3: {
                    this.er = (short)(this.er + 25);
                    continue block7;
                }
                case 7: {
                    this.er = (short)(this.er + 20);
                    continue block7;
                }
                case 11: {
                    this.er = (short)(this.er + 15);
                    continue block7;
                }
                case 16: {
                    this.er = (short)(this.er + 10);
                    continue block7;
                }
                default: {
                    this.er = (short)(this.er + 5);
                }
            }
        }
        if (this.er >= 100) {
            this.er = (short)100;
        }
    }

    private final void L() {
        this.es = 0;
        if (!this.J()) {
            return;
        }
        block7: for (int i2 = 0; i2 < this.eq.length; ++i2) {
            if (this.eq[i2] == null || this.eq[i2].a() == 13) continue;
            switch (this.eq[i2].a.q) {
                case 1: {
                    this.es = 400;
                    continue block7;
                }
                case 3: {
                    this.es = 1000;
                    continue block7;
                }
                case 7: {
                    this.es = 2500;
                    continue block7;
                }
                case 11: {
                    this.es = 6000;
                    continue block7;
                }
                case 16: {
                    this.es = 15000;
                    continue block7;
                }
                default: {
                    this.es = 40000;
                }
            }
        }
    }

    private final void M() {
        this.eq = new t[4];
        this.L();
        this.K();
    }

    private final String[] N() {
        String[] stringArray = new String[]{f.a(120), f.a(120), f.a(120), f.a(121), f.a(119)};
        this.ew.m = new int[stringArray.length];
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            this.ew.m[i2] = h.m;
        }
        return stringArray;
    }

    private final boolean a(t t2) {
        int n2 = this.eq.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            t t3 = this.eq[i2];
            if (t3 == null || t3 != t2) continue;
            return true;
        }
        return false;
    }

    private final int O() {
        int n2 = -1;
        for (int i2 = 0; i2 < this.eq.length; ++i2) {
            t t2 = this.eq[i2];
            if (t2 == null || t2.a() == 13) continue;
            n2 = t2.a.q;
        }
        return n2;
    }

    private void a(f f2) {
        int n2 = this.O();
        byte by = m.i(this.ew.J);
        this.ep = new Vector();
        for (int i2 = 0; i2 < t.c.size(); ++i2) {
            t t2 = (t)t.c.elementAt(i2);
            if (this.a(t2) || (by != 1 ? !t2.a.a() || n2 != -1 && t2.a.q != n2 : t2.a() != 13)) continue;
            this.ep.addElement(t2);
        }
        if (this.ep.size() <= 0) {
            this.a(f.a(124), f2, (a)f2, 1000, -1);
            return;
        }
        this.ex = new a(15, 15, 15);
        this.ex.aa = this.am;
        this.ey = new a(11, 14, 15);
        this.a(null, this.ep, false, this.ey);
        t t3 = (t)this.ep.elementAt(0);
        m m2 = this;
        this.dI = m2.a(t3, -1, false);
        this.ey.a(this.dR, this.dT, this.dS, true, 0, 0, this.B, this.am - this.dJ[0].H, 0, 0, this.a, true);
        this.ey.ah = false;
        this.ex.a(this.ey, 0, 0, 0);
        this.ex.a(this.dI, 0, 0, 20);
        this.ex.Y = true;
        this.ex.a((byte)0, true);
        this.ex.a((byte)1, true);
        this.ex.a(f2);
        f.ak.a(this.ex);
    }

    private void b(f f2) {
        this.eG = new Vector();
        Object object = g.c((byte)(g.r - 1));
        for (int i2 = 0; i2 < ((byte[])object).length; ++i2) {
            t t2 = t.a(object[i2]);
            if (t2 == null) continue;
            this.eG.addElement(t2);
        }
        this.eE = new a(15, 15, 15);
        this.eE.aa = this.am;
        this.eF = new a(11, 14, 15);
        this.a(null, this.eG, false, this.eF);
        m m2 = this;
        t t3 = (t)this.eG.elementAt(0);
        object = m2;
        this.dI = m2.a(t3, -1, false);
        this.eF.a(this.dR, this.dT, this.dS, true, 0, 0, this.B, this.am - this.dJ[0].H, 0, 0, this.a, true);
        this.eF.ah = false;
        this.eE.a(this.eF, 0, 0, 0);
        this.eE.a(this.dI, 0, 0, 20);
        this.eE.Y = true;
        this.eE.a((byte)0, true);
        this.eE.a((byte)1, true);
        this.eE.a(f2);
        f.ak.a(this.eE);
    }

    private static final int j(int n2) {
        int n3 = 0;
        switch (n2) {
            case 1: {
                n3 = 400;
                break;
            }
            default: {
                n3 = 200;
            }
        }
        return n3;
    }

    public static boolean c(int n2) {
        return b.b.c("" + n2, m.j(n2));
    }

    private static boolean k(int n2) {
        f.ak.e();
        int bl = m.j(n2);
        int n3 = n2;
        String bl2 = "";
        switch (n3) {
            case 1: {
                bl2 = "\u53ef\u6c38\u4e45\u5f00\u901a\u6240\u6709\u5173\u5361";
                break;
            }
            case 2: {
                bl2 = "\u80fd\u5c06\u7b49\u7ea7\u4e0a\u9650\u4ece\u539f\u6765\u768425\u63d0\u5347\u523040";
                break;
            }
            case 3: {
                bl2 = "\u80fd\u8ba9\u6211\u65b9\u5168\u4f53\u5355\u4f4d\u6218\u6597\u83b7\u5f97\u7684\u7ecf\u9a8c\u7ffb\u500d";
                break;
            }
            case 4: {
                bl2 = "\u53ef\u5151\u6362100,000\u91d1\u5e01";
                break;
            }
            case 5: {
                bl2 = "\u53ef\u4fee\u590d\u6240\u6709\u6b66\u5668";
                break;
            }
            case 6: {
                bl2 = "\u53ef\u6062\u590d\u6218\u573a\u4e2d\u6211\u65b9\u5168\u4f53\u5355\u4f4d";
                break;
            }
            case 7: {
                bl2 = "\u80fd\u8ba9\u6240\u6709\u89d2\u8272\u5347\u7ea7\u65f6\u83b7\u5f97\u6700\u9ad8\u5c5e\u6027\u52a0\u6210";
                break;
            }
            case 8: {
                bl2 = "\u80fd\u8ba9\u6e38\u620f\u4e2d\u5408\u6210\u6210\u529f\u7387\u63d0\u9ad840%";
                break;
            }
            case 9: {
                bl2 = "\u53ef\u4ee5\u83b7\u5f97\u8be5\u8d85\u5f3a\u88c5\u5907";
                break;
            }
            case 10: {
                bl2 = "\u53ef\u6253\u5f00\u9ad8\u7ea7\u5b9d\u7bb1";
                break;
            }
            case 11: {
                bl2 = "\u53ef\u63d0\u5347\u5f53\u524d\u4eba\u7269\u7b49\u7ea7";
                break;
            }
            case 12: {
                bl2 = "\u6218\u6597\u4e2d\u4e5f\u80fd\u968f\u65f6\u4fdd\u5b58\u8fdb\u5ea6\uff0c\u8fdb\u5ea6\u53ef\u53cd\u590d\u8bfb\u53d6";
            }
        }
        boolean bl3 = b.b.a(GameMIDlet.b, (Displayable)f.ak, bl2, "0B04", "" + n2, "0", bl, false);
        h.S.setCurrent((Displayable)f.ak);
        if (bl3) {
            n3 = n2;
            try {
                boolean bl4 = false;
                switch (n3) {
                    case 4: 
                    case 5: 
                    case 6: 
                    case 9: 
                    case 11: {
                        bl4 = true;
                    }
                }
                if (bl4) {
                    b.b.a("" + n3, 0);
                }
            }
            catch (Exception exception) {}
        }
        f.ak.f();
        return bl3;
    }

    private static void l(int n2) {
        f.ak.e();
        int n3 = f.ak.getHeight();
        String string = GameMIDlet.b.getAppProperty("MIDlet-Name");
        String string2 = "10";
        b.a.a = (byte)n2;
        b.a.a(GameMIDlet.b, (Displayable)f.ak, "0B04", string, string2, h.U, n3, -6, -7);
        f.ak.f();
        System.gc();
    }

    static {
        Y = 24;
        String[] stringArray = new String[]{"1248124821", "18241824"};
        cq = null;
        ad = new Vector();
        ae = new Vector();
        ez = "";
        eA = "";
    }
}

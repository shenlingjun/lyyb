import java.io.DataInputStream;
import java.util.Vector;

public final class k {
    public static m a;
    private byte f = 0;
    private e g;
    p b;
    private k[] h;
    private b i;
    byte c = (byte)-1;
    private boolean j = false;
    private short[] k;
    private byte[] l;
    private byte[] m;
    private byte[] n;
    private byte[] o;
    private byte[] p;
    private byte[] q;
    private String r;
    private byte[] s;
    private String t;
    private String[] u;
    private byte[] v;
    private byte[] w;
    private String x;
    private byte[] y;
    private byte[] z;
    private byte[] A;
    private byte[] B;
    private byte[] C;
    private byte[] D;
    private byte[] E;
    public static byte[] d;
    private static byte F;
    private byte[] G;
    private byte[] H;
    private byte[] I;
    private byte[] J;
    private byte[] K;
    private byte[] L;
    private byte[] M;
    private byte[] N;
    private short[] O;
    private byte[] P;
    private byte[] Q;
    private byte[] R;
    private byte[] S;
    private byte[] T;
    private byte[] U;
    private byte[] V;
    private byte[] W;
    private byte[] X;
    private byte[] Y;
    private byte[] Z;
    private byte[] aa;
    private byte[] ab;
    private byte[] ac;
    private byte[] ad;
    private byte[] ae;
    private byte[] af;
    private byte[] ag;
    private byte[] ah;
    private byte[] ai;
    private byte[] aj;
    private byte[] ak;
    private byte[] al;
    private byte[] am;
    private byte[] an;
    private byte[] ao;
    private String ap;
    public static Vector e;

    public static void a() {
        if (!k.b()) {
            return;
        }
        k k2 = (k)e.firstElement();
        k2.c();
        if (k2.j) {
            e.removeElement(k2);
            if (e.size() == 0) {
                k.a.J = true;
            }
        }
    }

    public static boolean b() {
        return e.size() > 0;
    }

    public static k a(DataInputStream dataInputStream, e e2) {
        try {
            k k2 = new k();
            new k().g = e2;
            k2.c = dataInputStream.readByte();
            switch (k2.c) {
                case 0: {
                    k2.k = new short[1];
                    k2.k[0] = dataInputStream.readShort();
                    break;
                }
                case 1: {
                    k2.l = new byte[3];
                    dataInputStream.read(k2.l);
                    break;
                }
                case 2: {
                    k2.m = new byte[2];
                    dataInputStream.read(k2.m);
                    break;
                }
                case 3: {
                    k2.n = new byte[5];
                    dataInputStream.read(k2.n);
                    break;
                }
                case 4: {
                    k2.o = new byte[1];
                    dataInputStream.read(k2.o);
                    break;
                }
                case 5: {
                    k2.p = new byte[2];
                    dataInputStream.read(k2.p);
                    break;
                }
                case 6: {
                    k2.q = new byte[2];
                    dataInputStream.read(k2.q);
                    k2.r = dataInputStream.readUTF();
                    break;
                }
                case 7: {
                    k2.s = new byte[1];
                    dataInputStream.read(k2.s);
                    k2.t = dataInputStream.readUTF();
                    break;
                }
                case 8: {
                    int n = dataInputStream.readByte();
                    k2.k = new short[n];
                    k2.u = new String[n];
                    for (int i = 0; i < n; ++i) {
                        k2.k[i] = dataInputStream.readShort();
                        k2.u[i] = dataInputStream.readUTF();
                    }
                    break;
                }
                case 9: {
                    k2.v = new byte[2];
                    dataInputStream.read(k2.v);
                    break;
                }
                case 10: {
                    k2.w = new byte[1];
                    dataInputStream.read(k2.w);
                    break;
                }
                case 11: {
                    k2.x = dataInputStream.readUTF();
                    k.a.aj = a.a(null, k2.x, k.a.C, -1);
                    k.a.aj.a((byte)0, true);
                    k.a.aj.a((byte)1, false);
                    break;
                }
                case 12: {
                    k2.y = new byte[4];
                    dataInputStream.read(k2.y);
                    break;
                }
                case 13: {
                    k2.z = new byte[2];
                    dataInputStream.read(k2.z);
                    k2.A = k2.z[0] == 0 ? new byte[1] : new byte[5];
                    dataInputStream.read(k2.A);
                    break;
                }
                case 14: {
                    k2.B = new byte[7];
                    dataInputStream.read(k2.B);
                    break;
                }
                case 15: {
                    k2.k = new short[1];
                    k2.k[0] = dataInputStream.readShort();
                    k2.C = new byte[5];
                    dataInputStream.read(k2.C);
                    break;
                }
                case 16: {
                    k2.k = new short[1];
                    k2.k[0] = dataInputStream.readShort();
                    k2.D = new byte[3];
                    dataInputStream.read(k2.D);
                    break;
                }
                case 17: {
                    k2.E = new byte[4];
                    dataInputStream.read(k2.E);
                    break;
                }
                case 18: {
                    k2.G = new byte[6];
                    dataInputStream.read(k2.G);
                    break;
                }
                case 19: {
                    k2.H = new byte[7];
                    dataInputStream.read(k2.H);
                    break;
                }
                case 20: {
                    k2.I = new byte[4];
                    dataInputStream.read(k2.I);
                    break;
                }
                case 21: {
                    k2.J = new byte[1];
                    dataInputStream.read(k2.J);
                    k2.K = k2.J[0] == 0 ? new byte[1] : new byte[5];
                    dataInputStream.read(k2.K);
                    break;
                }
                case 22: {
                    k2.L = new byte[1];
                    dataInputStream.read(k2.L);
                    break;
                }
                case 23: {
                    k2.M = new byte[2];
                    dataInputStream.read(k2.M);
                    break;
                }
                case 24: {
                    k2.N = new byte[5];
                    dataInputStream.read(k2.N);
                    break;
                }
                case 25: {
                    k2.O = new short[1];
                    k2.O[0] = dataInputStream.readShort();
                    break;
                }
                case 30: {
                    k2.k = new short[1];
                    k2.k[0] = dataInputStream.readShort();
                    k2.P = new byte[dataInputStream.readByte()];
                    dataInputStream.read(k2.P);
                    k2.Q = new byte[dataInputStream.readByte()];
                    dataInputStream.read(k2.Q);
                    break;
                }
                case 31: 
                case 32: 
                case 61: {
                    k2.k = new short[1];
                    k2.k[0] = dataInputStream.readShort();
                    break;
                }
                case 33: {
                    k2.k = new short[1];
                    k2.k[0] = dataInputStream.readShort();
                    k2.R = new byte[5];
                    dataInputStream.read(k2.R);
                    break;
                }
                case 34: {
                    k2.k = new short[1];
                    k2.k[0] = dataInputStream.readShort();
                    k2.S = new byte[4];
                    dataInputStream.read(k2.S);
                    break;
                }
                case 35: {
                    k2.k = new short[1];
                    k2.k[0] = dataInputStream.readShort();
                    k2.T = new byte[3];
                    dataInputStream.read(k2.T);
                    break;
                }
                case 36: {
                    k2.k = new short[1];
                    k2.k[0] = dataInputStream.readShort();
                    k2.U = new byte[1];
                    dataInputStream.read(k2.U);
                    break;
                }
                case 37: {
                    k2.k = new short[1];
                    k2.k[0] = dataInputStream.readShort();
                    k2.V = new byte[4];
                    dataInputStream.read(k2.V);
                    break;
                }
                case 38: {
                    k2.W = new byte[5];
                    dataInputStream.read(k2.W);
                    break;
                }
                case 39: {
                    k2.X = new byte[4];
                    dataInputStream.read(k2.X);
                    break;
                }
                case 40: {
                    k2.Y = new byte[3];
                    dataInputStream.read(k2.Y);
                    break;
                }
                case 41: {
                    k2.Z = new byte[1];
                    dataInputStream.read(k2.Z);
                    break;
                }
                case 42: 
                case 43: 
                case 44: 
                case 47: 
                case 55: {
                    break;
                }
                case 45: {
                    k2.aa = new byte[2];
                    dataInputStream.read(k2.aa);
                    break;
                }
                case 46: {
                    k2.ab = new byte[5];
                    dataInputStream.read(k2.ab);
                    break;
                }
                case 48: {
                    k2.ac = new byte[3];
                    dataInputStream.read(k2.ac);
                    break;
                }
                case 49: 
                case 51: {
                    k2.k = new short[1];
                    k2.k[0] = dataInputStream.readShort();
                    k2.ad = new byte[1];
                    dataInputStream.read(k2.ad);
                    break;
                }
                case 50: {
                    k2.ae = new byte[2];
                    dataInputStream.read(k2.ae);
                    break;
                }
                case 52: {
                    k2.af = new byte[3];
                    dataInputStream.read(k2.af);
                    break;
                }
                case 53: {
                    k2.ag = new byte[2];
                    dataInputStream.read(k2.ag);
                    break;
                }
                case 54: {
                    k2.ah = new byte[1];
                    dataInputStream.read(k2.ah);
                    break;
                }
                case 56: {
                    k2.k = new short[1];
                    k2.k[0] = dataInputStream.readShort();
                    k2.ai = new byte[2];
                    dataInputStream.read(k2.ai);
                    break;
                }
                case 57: {
                    k2.k = new short[1];
                    k2.k[0] = dataInputStream.readShort();
                    k2.aj = new byte[1];
                    dataInputStream.read(k2.aj);
                    break;
                }
                case 58: {
                    k2.ak = new byte[1];
                    dataInputStream.read(k2.ak);
                    break;
                }
                case 59: {
                    k2.al = new byte[5];
                    dataInputStream.read(k2.al);
                    break;
                }
                case 60: {
                    k2.am = new byte[1];
                    dataInputStream.read(k2.am);
                    break;
                }
                case 62: {
                    k2.an = new byte[2];
                    dataInputStream.read(k2.an);
                    break;
                }
                case 63: {
                    k2.k = new short[1];
                    k2.k[0] = dataInputStream.readShort();
                    k2.ao = new byte[2];
                    dataInputStream.read(k2.ao);
                    break;
                }
                case 64: {
                    k2.ap = dataInputStream.readUTF();
                }
            }
            return k2;
        }
        catch (Exception exception) {
            return null;
        }
    }

    public final void c() {
        block0 : switch (this.c) {
            case -99: {
                this.j = this.b.a();
                return;
            }
            case 0: {
                if (this.g.d()) {
                    k.a.I = true;
                }
                this.g.a(this.k[0]);
                this.g.b();
                return;
            }
            case 1: {
                switch (this.f) {
                    case 0: {
                        if (this.l[0] == 0) {
                            a.b((int)this.l[1], (int)this.l[2]);
                        } else {
                            a.c(this.l[1], this.l[2]);
                        }
                        this.f = (byte)2;
                        break block0;
                    }
                    case 2: {
                        if (!k.a.af) break;
                        this.a(true);
                    }
                }
                return;
            }
            case 2: {
                byte by;
                this.i = a.b(this.m[0]);
                if (this.i != null && (by = this.i.u.c(this.m[1])) >= 0) {
                    this.i.u.b(by);
                    this.i.u.w = (byte)8;
                    this.i.u.m = 1;
                }
                this.a(true);
                return;
            }
            case 3: {
                if (this.f == 0) {
                    this.i = a.b(this.n[0]);
                    this.f = 1;
                    return;
                }
                if (this.f == 1) {
                    if (this.b != null && !this.b.a()) break;
                    b b2 = a.b(this.n[1]);
                    p p2 = new p(3);
                    new p(3).s = this.i;
                    boolean bl = false;
                    if (this.n[2] == 1) {
                        bl = true;
                    }
                    p2.v = bl;
                    byte by = 0;
                    if (this.i.l != null) {
                        by = b.a(this.i.l, 8);
                    }
                    p2.a(b2, this.n[3], this.n[4], by);
                    p2.w = false;
                    this.b = p2;
                    this.f = (byte)2;
                    return;
                }
                this.d();
                return;
            }
            case 4: {
                switch (this.f) {
                    case 0: {
                        a.f(this.o[0], h.l);
                        this.f = (byte)2;
                        break block0;
                    }
                    case 2: {
                        if (k.a.ai) break;
                        this.a(true);
                    }
                }
                return;
            }
            case 5: {
                switch (this.f) {
                    case 0: {
                        a.a(this.p[0] * 50, false);
                        this.f = (byte)2;
                        break block0;
                    }
                    case 2: {
                        if (k.a.ah) break;
                        this.a(true);
                    }
                }
                return;
            }
            case 6: {
                if (this.q[1] == 0 && !h.X[1]) {
                    this.a(true);
                    return;
                }
                if (this.f == 0) {
                    this.i = a.b(this.q[0]);
                    if (this.i != null && k.a.D != 20) {
                        a.c(this.i.f, this.i.g);
                        k.a.r = null;
                    }
                    this.f = (byte)2;
                    return;
                }
                if (!k.a.af) break;
                if (this.i != null) {
                    a.a(this.r, this.i);
                } else {
                    q q2 = q.a(this.q[0]);
                    if (q2 != null) {
                        int n2 = 0;
                        if (q2.b == 5) {
                            n2 = 1;
                        }
                        a.a(this.r, q2.d, n2);
                    } else {
                        a.a(this.r, (byte)-1, -1);
                    }
                }
                this.a(true);
                return;
            }
            case 7: {
                this.i = a.b(this.s[0]);
                a.a(this.i, this.t);
                this.a(true);
                return;
            }
            case 8: {
                return;
            }
            case 9: {
                s.a(this.v[0], this.v[1]);
                this.a(true);
                return;
            }
            case 10: {
                switch (this.f) {
                    case 0: {
                        this.b = new p(1);
                        this.b.b = this.w[0];
                        this.f = (byte)2;
                        break block0;
                    }
                    case 2: {
                        this.d();
                    }
                }
                return;
            }
            case 11: {
                if (this.f == 0) {
                    k.a.aa = null;
                    if (k.a.aj != null) {
                        f.ak.a(k.a.aj);
                    }
                    k.a.J = true;
                    k.a.I = true;
                    h.b(a.j(), 0);
                    this.f = (byte)2;
                    return;
                }
                if (f.ak.T != a) break;
                a.k();
                this.a(true);
                return;
            }
            case 12: {
                return;
            }
            case 13: {
                byte by = this.z[1];
                if (this.z[0] == 0) {
                    b b3 = a.b(this.A[0]);
                    a.b(this.A[0]).c = by;
                } else {
                    byte by2;
                    byte by3 = this.A[0];
                    byte by4 = this.A[1];
                    byte by5 = this.A[2];
                    byte by6 = this.A[3];
                    byte by7 = by2 = this.A[4];
                    by2 = 0;
                    byte by8 = by7;
                    k k2 = this;
                    Vector vector = k2.a(by8, (byte)-1, (byte)-1, (byte)-1, (byte)-1, false, false);
                    for (int i2 = 0; i2 < vector.size(); ++i2) {
                        b b4 = (b)vector.elementAt(i2);
                        if (b4.f < by3 || b4.f > by5 || b4.g < by4 || b4.g > by6) continue;
                        b4.c = by;
                    }
                }
                this.a(true);
                return;
            }
            case 14: {
                if (this.f == 0) {
                    this.i = a.b(this.B[0]);
                    if (this.i == null) {
                        this.a(true);
                        return;
                    }
                    if (this.B[6] == 0) {
                        a.c(this.i.f, this.i.g);
                    }
                    this.f = (byte)2;
                    return;
                }
                if (!k.a.af) break;
                byte by = this.B[2];
                byte by9 = this.B[1];
                if (!(by9 == -1 && by == -1)) {
                    this.i.a((int)this.B[1], (int)this.B[2]);
                }
                if (this.B[5] == 0) {
                    this.i.d((byte)1);
                } else {
                    this.i.e((byte)1);
                }
                this.i.c = this.B[4];
                k.a(this.i, this.B[3]);
                this.a(true);
                return;
            }
            case 15: {
                boolean bl = false;
                if (this.f == 0) {
                    this.i = a.b(this.C[0]);
                    this.f = (byte)2;
                    return;
                }
                if (k.a.D != 0) break;
                if (this.i != null && this.i.s == 2 && this.i.f >= this.C[1] && this.i.f <= this.C[3] && this.i.g >= this.C[2] && this.i.g <= this.C[4]) {
                    bl = true;
                }
                this.b(bl);
                return;
            }
            case 16: {
                if (this.f == 0) {
                    this.i = a.b(this.D[0]);
                    this.f = (byte)2;
                    return;
                }
                if (k.a.D != 0) break;
                boolean bl = false;
                if (this.i != null && this.i.s == 2 && this.i.f == this.D[1] && this.i.g == this.D[2]) {
                    bl = true;
                }
                this.b(bl);
                return;
            }
            case 17: {
                if (this.f == 0) {
                    F = 0;
                    byte[] byArray = new byte[4];
                    d = byArray;
                    byArray[0] = this.E[0];
                    k.d[1] = this.E[1];
                    k.d[2] = this.E[2];
                    k.d[3] = this.E[3];
                    this.f = 1;
                    return;
                }
                if ((F = (byte)(F + 1)) < 40) break;
                d = null;
                this.a(true);
                return;
            }
            case 18: {
                if (this.f == 0) {
                    this.i = a.b(this.G[0]);
                    this.b = k.a(this, this.i, this.G[1], this.G[2], this.G[4]);
                    if (this.b != null) {
                        this.b.o = (short)(8 / this.G[5]);
                    }
                    k.a(this.i, this.G[3]);
                    this.f = (byte)2;
                    return;
                }
                this.d();
                return;
            }
            case 19: {
                if (this.f == 0) {
                    Object object;
                    this.i = a.b(this.H[0]);
                    if (this.H[6] == 0) {
                        this.i = b.b(this.i, (byte)6, (byte)2);
                    }
                    k.a(this.i, this.H[3]);
                    p p3 = k.a(this, this.i, this.H[1], this.H[2], this.H[4]);
                    if (p3 != null) {
                        p3.o = (short)(8 / this.H[5]);
                    }
                    if (this.i.h == this.H[1] && this.i.i == this.H[2] && (object = a.d(this.H[1], this.H[2])) != null) {
                        this.i.s = 0;
                        if (this.H[6] == 0) {
                            this.i.g();
                        }
                        this.a(true);
                        return;
                    }
                    object = r.a(this.i.u.h, (int)this.i.u.i, (byte)39);
                    m.ae.addElement(object);
                    this.b = p3;
                    this.f = (byte)2;
                    return;
                }
                this.d();
                return;
            }
            case 20: {
                this.i = a.b(this.I[0]);
                this.i.e = this.i.d[6];
                k.a(this.i, this.I[3]);
                this.a(true);
                return;
            }
            case 21: {
                Vector vector = new Vector();
                if (this.J[0] == 0) {
                    vector.addElement(a.b(this.K[0]));
                } else {
                    vector = this.a(this.K[4], this.K[0], this.K[1], this.K[2], this.K[3], true, true);
                }
                for (int i3 = 0; i3 < vector.size(); ++i3) {
                    b b5 = (b)vector.elementAt(i3);
                    b5.d((byte)1);
                    r r2 = r.a(b5.u.h, (int)b5.u.i, (byte)38);
                    m.ae.addElement(r2);
                }
                this.a(true);
                return;
            }
            case 22: {
                switch (this.f) {
                    case 0: {
                        this.i = a.b(this.L[0]);
                        if (this.i == null) {
                            this.a(true);
                            break block0;
                        }
                        a.c(this.i.f, this.i.g);
                        this.f = (byte)2;
                        break block0;
                    }
                    case 2: {
                        if (!k.a.af) break;
                        this.a(true);
                    }
                }
                return;
            }
            case 23: {
                b b6 = a.b(this.M[0]);
                t t2 = t.a(this.M[1]);
                if (b6 == null) {
                    t.a(t2);
                    a.a(f.a(51), t2.a.h, b6, k.a.e.b[b.c(t2)], h.p, -1);
                } else {
                    a.a(b6, t2);
                }
                this.a(true);
                return;
            }
            case 24: {
                t t3 = t.a(this.N[0]);
                t t4 = t.a(this.N[1]);
                t t5 = t.a(this.N[2]);
                int n3 = h.b(this.N, 3);
                b.a(n3);
                boolean bl = t.a(t3);
                boolean bl2 = t.a(t4);
                boolean bl3 = t.a(t5);
                String string = n3 + f.a(52) + "\n";
                if (bl) {
                    string = string + t3.a.h + "\n";
                }
                if (bl2) {
                    string = string + t4.a.h + "\n";
                }
                if (bl3) {
                    string = string + t5.a.h;
                }
                a.a(f.a(51), string, null, null, h.p, -1);
                this.a(true);
                return;
            }
            case 25: {
                int n4;
                if (this.f == 0) {
                    int n5;
                    short s2 = this.O[0];
                    e e2 = this.g;
                    this.g.d = s2;
                    Vector<k> vector = new Vector<k>();
                    for (n5 = this.g.b + 1; n5 < this.O[0]; ++n5) {
                        vector.addElement(this.g.a[n5]);
                    }
                    this.h = new k[vector.size()];
                    for (n5 = 0; n5 < vector.size(); ++n5) {
                        this.h[n5] = (k)vector.elementAt(n5);
                    }
                    this.f = (byte)2;
                    return;
                }
                boolean bl = true;
                boolean bl4 = false;
                for (n4 = 0; n4 < this.h.length; ++n4) {
                    if (this.h[n4].b != null) {
                        this.h[n4].b.r = false;
                        this.h[n4].b.p = true;
                        if (this.h[n4].b.f == 0) {
                            bl4 = true;
                        }
                    }
                    if (this.h[n4].f == 3) continue;
                    this.h[n4].c();
                    bl = false;
                }
                if (bl4) {
                    k.a.n = m.a(k.a.n);
                }
                if (!bl) break;
                for (n4 = 0; n4 < this.h.length; ++n4) {
                    this.h[n4].f = 0;
                }
                this.g.a(this.O[0]);
                return;
            }
            case 30: {
                int n6;
                boolean bl = true;
                for (n6 = 0; n6 < this.P.length; ++n6) {
                    if (s.c[this.P[n6]] == 1) continue;
                    bl = false;
                    break;
                }
                n6 = 1;
                for (int i4 = 0; i4 < this.Q.length; ++i4) {
                    if (s.c[this.Q[i4]] == 0) continue;
                    n6 = 0;
                    break;
                }
                if (!bl || n6 == 0) {
                    this.g.b();
                }
                this.b(bl && n6 != 0);
                return;
            }
            case 31: {
                this.b(k.a.L);
                return;
            }
            case 32: {
                this.b(k.a.M);
                return;
            }
            case 61: {
                this.b((k.a.O & 0x10) != 0);
                return;
            }
            case 33: {
                if (k.a.D != 0) break;
                if (this.f == 0) {
                    this.i = a.b(this.R[0]);
                    this.f = (byte)2;
                    return;
                }
                int n7 = h.b(this.R, 3);
                byte by = this.R[1];
                boolean bl = false;
                if (this.i != null) {
                    switch (this.R[2]) {
                        case 2: {
                            if (by == 8) {
                                if (this.i.e >= n7) break;
                                if (n7 == 0) {
                                    if (!this.i.c((byte)1)) break;
                                    bl = true;
                                    break;
                                }
                                bl = true;
                                break;
                            }
                            if (this.i.d[by] >= n7) break;
                            bl = true;
                            break;
                        }
                        case 5: {
                            if (by == 8) {
                                if (this.i.e < n7) break;
                                bl = true;
                                break;
                            }
                            if (this.i.d[by] < n7) break;
                            bl = true;
                            break;
                        }
                        case 0: {
                            if (by == 8) {
                                if (this.i.e != n7) break;
                                if (n7 == 0) {
                                    if (!this.i.c((byte)1)) break;
                                    bl = true;
                                    break;
                                }
                                bl = true;
                                break;
                            }
                            if (this.i.d[by] != n7) break;
                            bl = true;
                        }
                    }
                }
                this.b(bl);
                return;
            }
            case 34: {
                return;
            }
            case 35: {
                if (!k.a.ag) break;
                boolean bl = false;
                int n8 = h.b(this.T, 1);
                switch (this.T[0]) {
                    case 0: {
                        if (n8 < 0) {
                            if (k.a.G % -n8 != 0) break;
                            bl = true;
                            break;
                        }
                        if (k.a.G != n8) break;
                        bl = true;
                        break;
                    }
                    case 2: {
                        if (k.a.G >= n8) break;
                        bl = true;
                        break;
                    }
                    case 5: {
                        if (k.a.G < n8) break;
                        bl = true;
                    }
                }
                this.b(bl);
                return;
            }
            case 36: {
                if (k.a.D != 0) break;
                boolean bl = false;
                if (k.a.F == this.U[0]) {
                    bl = true;
                }
                this.b(bl);
                return;
            }
            case 37: {
                if (k.a.D != 0) break;
                boolean bl = false;
                int n9 = h.b(this.V, 2);
                boolean bl5 = true;
                byte by = this.V[0];
                k k3 = this;
                int n10 = k3.b(by, (byte)-1, (byte)-1, (byte)-1, (byte)-1, false, true);
                switch (this.V[1]) {
                    case 0: {
                        if (n10 != n9) break;
                        bl = true;
                        break;
                    }
                    case 2: {
                        if (n10 >= n9) break;
                        bl = true;
                        break;
                    }
                    case 5: {
                        if (n10 < n9) break;
                        bl = true;
                    }
                }
                this.b(bl);
                return;
            }
            case 38: {
                this.i = a.b(this.W[0]);
                int n11 = h.b(this.W, 3);
                byte by = this.W[1];
                if (this.i != null) {
                    switch (this.W[2]) {
                        case 6: {
                            if (by == 8) {
                                int n12 = this.i.e + n11;
                                b.b(this.i, (byte)n12);
                                break;
                            }
                            int n13 = this.i.d[by] + n11;
                            b.a(this.i, by, (byte)n13);
                            break;
                        }
                        case 7: {
                            if (by == 8) {
                                int n14 = this.i.e - n11;
                                b.b(this.i, (byte)n14);
                                break;
                            }
                            int n15 = this.i.d[by] - n11;
                            b.a(this.i, by, (byte)n15);
                            break;
                        }
                        case 0: {
                            if (by == 8) {
                                b.b(this.i, (byte)n11);
                                break;
                            }
                            b.a(this.i, by, (byte)n11);
                        }
                    }
                }
                this.a(true);
                return;
            }
            case 39: {
                byte by = this.X[0];
                int n16 = h.b(this.X, 2);
                switch (this.X[1]) {
                    case 6: {
                        if (by != 0) break;
                        b.a(n16);
                        a.a(f.a(57), "+" + n16, null, null, h.p, -1);
                        break;
                    }
                    case 7: {
                        if (by != 0) break;
                        b.a(-n16);
                        a.a(f.a(57), "" + -n16, null, null, h.p, -1);
                        break;
                    }
                    case 0: {
                        if (by != 0) break;
                        b.b = n16;
                        b.a(0);
                    }
                }
                this.a(true);
                return;
            }
            case 40: {
                return;
            }
            case 41: {
                if (this.Z[0] == 0) {
                    k.a.I = true;
                    k.a.J = true;
                    a.e();
                } else {
                    k.a.I = false;
                }
                this.a(true);
                return;
            }
            case 42: {
                this.g.e.a = false;
                k.a.I = true;
                this.g.b();
                this.a(true);
                return;
            }
            case 43: {
                this.g.c = false;
                k.a.I = true;
                this.g.b();
                this.a(true);
                return;
            }
            case 44: {
                a.h();
                this.a(true);
                return;
            }
            case 45: {
                return;
            }
            case 46: {
                if (this.f == 0) {
                    Vector<byte[]> vector = new Vector<byte[]>();
                    for (byte by = 0; by < this.ab[1]; by = (byte)(by + 1)) {
                        byte[] byArray = new byte[]{this.ab[2]};
                        vector.addElement(byArray);
                    }
                    this.b = k.b(a.b(this.ab[0]), vector, this.ab[3]);
                    if (this.b != null) {
                        this.b.o = (short)(8 / this.ab[4]);
                    }
                    this.f = (byte)2;
                    return;
                }
                this.d();
                return;
            }
            case 47: {
                a.f();
                this.a(true);
                return;
            }
            case 55: {
                a.g();
                this.a(true);
                return;
            }
            case 48: {
                b b7 = a.b(this.ac[0]);
                if (b7 != null) {
                    b7.a((int)this.ac[1], (int)this.ac[2]);
                }
                this.a(true);
                return;
            }
            case 49: {
                if (this.f == 0) {
                    this.i = a.b(this.ad[0]);
                    this.f = (byte)2;
                    return;
                }
                boolean bl = false;
                if (k.a.x && this.i != null && !this.i.c((byte)1) && (this.i == k.a.s || this.i == k.a.w)) {
                    this.g.a();
                    bl = true;
                }
                this.b(bl);
                return;
            }
            case 51: {
                if (this.f == 0) {
                    this.i = a.b(this.ad[0]);
                    this.f = (byte)2;
                    return;
                }
                boolean bl = false;
                if (this.i != null && !this.i.c((byte)1) && this.i.w != null) {
                    this.g.a();
                    bl = true;
                }
                this.b(bl);
                return;
            }
            case 50: {
                if (this.f == 0) {
                    this.b = k.a(this.ae[0], this.ae[1]);
                    this.f = (byte)2;
                    return;
                }
                this.d();
                return;
            }
            case 52: {
                if (this.f == 0) {
                    this.i = a.b(this.af[0]);
                    if (this.af[2] == 0) {
                        a.c(this.i.f, this.i.g);
                    }
                    this.f = (byte)2;
                    return;
                }
                if (!k.a.af) break;
                k.a(this.i, this.af[1]);
                this.a(true);
                return;
            }
            case 53: {
                l l2 = l.c(this.ag[0]);
                if (l2 != null) {
                    l2.b = this.ag[1];
                }
                this.a(true);
                return;
            }
            case 62: {
                d d2 = d.a(this.an[0]);
                if (d2 != null) {
                    d2.a = this.an[1];
                }
                this.a(true);
                return;
            }
            case 54: {
                a.a(this.ah[0]);
                this.a(true);
                return;
            }
            case 56: {
                boolean bl = false;
                l l3 = l.c(this.ai[0]);
                if (l3 != null && l3.b == this.ai[1]) {
                    bl = true;
                }
                this.b(bl);
                return;
            }
            case 63: {
                boolean bl = false;
                d d3 = d.a(this.ao[0]);
                if (d3 != null && d3.a == this.ao[1]) {
                    bl = true;
                }
                this.b(bl);
                return;
            }
            case 57: {
                boolean bl = false;
                if (k.a.Z == this.aj[0]) {
                    bl = true;
                }
                this.b(bl);
                return;
            }
            case 58: {
                if (this.f == 0) {
                    k.a.l.a(l.a((int)this.ak[0], (byte)0), l.a((int)this.ak[0], (byte)1));
                    this.f = (byte)2;
                    return;
                }
                if (!k.a.af) break;
                this.a(true);
                return;
            }
            case 59: {
                for (int i5 = this.al[0]; i5 <= this.al[2]; ++i5) {
                    for (int i6 = this.al[1]; i6 <= this.al[3]; ++i6) {
                        byte by = this.al[4];
                        i.a((byte)r.a(by));
                        r r3 = r.a(i5 << 4, i6 << 4, by);
                        m.ae.addElement(r3);
                    }
                }
                this.a(true);
                return;
            }
            case 60: {
                k.a.N = this.am[0] == 0;
                this.a(true);
                return;
            }
            case 64: {
                a.a((String)null, this.ap);
                this.a(true);
            }
        }
    }

    private final void a(boolean bl) {
        if (bl) {
            ((k)((Object)e2)).f = ((k)((Object)e2)).g.c() ? (byte)3 : (byte)0;
        }
        if (((k)((Object)e2)).b != null && ((k)((Object)e2)).b.p) {
            return;
        }
        if (!((k)((Object)e2)).g.c()) {
            if (((k)((Object)e2)).g.d()) {
                k.a.I = true;
            }
            e e2 = ((k)((Object)e2)).g;
            e2.b = (short)(e2.b + 1);
            if (e2.b >= e2.d) {
                e2.d = (short)-1;
            }
        }
    }

    private final void d() {
        if (this.b != null && this.b.a()) {
            k k2 = this;
            k2.a(true);
            this.b = null;
        }
    }

    private final Vector a(byte by, byte by2, byte by3, byte by4, byte by5, boolean bl, boolean bl2) {
        Vector vector = new Vector();
        for (int i2 = 0; i2 < k.a.n.size(); ++i2) {
            b b2 = (b)k.a.n.elementAt(i2);
            if (b2 == null || bl2 && b2.c((byte)1) || bl && (b2.f < by2 || b2.f > by4 || b2.g < by3 || b2.g > by5)) continue;
            if (b2.q == 0) {
                if (!(k.b(by, (byte)1) | k.b(by, (byte)2))) continue;
                vector.addElement(b2);
                continue;
            }
            if (b2.q == 2) {
                if (!(k.b(by, (byte)1) | k.b(by, (byte)8) | b2.k.b == 6)) continue;
                vector.addElement(b2);
                continue;
            }
            if (b2.q != 1 || !(k.b(by, (byte)1) | k.b(by, (byte)4))) continue;
            vector.addElement(b2);
        }
        return vector;
    }

    private final int b(byte by, byte by2, byte by3, byte by4, byte by5, boolean bl, boolean bl2) {
        int n2 = 0;
        for (by2 = 0; by2 < k.a.n.size(); by2 = (byte)(by2 + 1)) {
            b b2 = (b)k.a.n.elementAt(by2);
            if (b2 == null || bl2 && b2.c((byte)1)) continue;
            if (b2.q == 0) {
                if (!(k.b(by, (byte)1) | k.b(by, (byte)2))) continue;
                ++n2;
                continue;
            }
            if (b2.q == 2) {
                if (!(k.b(by, (byte)1) | k.b(by, (byte)8) | b2.k.b == 6)) continue;
                ++n2;
                continue;
            }
            if (b2.q != 1 || !(k.b(by, (byte)1) | k.b(by, (byte)4))) continue;
            ++n2;
        }
        return n2;
    }

    private static boolean b(byte by, byte by2) {
        return (by & by2) != 0;
    }

    public static void a(b b2, Vector vector, byte by) {
        k k2 = new k();
        new k().c = (byte)-99;
        k2.b = k.b(b2, vector, (byte)0);
        k2.b.q = true;
        k2.b.r = false;
        e.addElement(k2);
    }

    public static p a(byte by, byte by2) {
        p p2 = new p(4);
        new p(4).g = by;
        p2.h = by2;
        return p2;
    }

    private static p b(b b2, Vector vector, byte by) {
        p p2 = new p(0);
        new p(0).i = vector;
        p2.j = b2;
        p2.n = by;
        return p2;
    }

    private static p a(k object, b b2, byte by, byte by2, byte by3) {
        if (by == -1 && by2 == -1) {
            by = b2.f;
            by2 = b2.g;
        }
        object = b2.a(by, (int)by2, false, true);
        return k.b(b2, (Vector)object, by3);
    }

    /*
     * Enabled aggressive block sorting
     */
    private void b(boolean bl) {
        if (!bl) {
            this.g.a(this.k[0]);
            return;
        }
        this.a(false);
        Object object = this.g;
        object = ((e)object).a[((e)object).b];
        if (object == null) return;
        if (object == this) return;
        if (((k)object).k != null && this.k.length == 1) {
            object = this.g;
            ((e)object).a((byte)-1);
            return;
        }
        k.a.I = false;
    }

    private static final void a(b b2, byte by) {
        if (b2 == null) {
            return;
        }
        if (by != 0) {
            if (by == 1) {
                b2.u.x = 0;
            }
            if (by == 3) {
                b2.u.x = 1;
            }
        }
    }

    static {
        e = new Vector();
    }
}

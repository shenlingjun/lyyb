import java.util.Vector;

public final class p {
    public static m a;
    private byte x = 0;
    private byte y;
    byte b;
    t c;
    b d;
    b e;
    private b[] z;
    byte f = (byte)-1;
    private boolean A = false;
    byte g;
    byte h;
    Vector i;
    private byte[] B;
    b j;
    b k;
    a l;
    b m;
    private byte C;
    byte n;
    short o = (short)4;
    boolean p = false;
    boolean q = false;
    boolean r = true;
    b s;
    private Vector D;
    private Vector E;
    private Vector F;
    private Vector G;
    private Vector H;
    byte t;
    byte u;
    boolean v;
    private long I;
    private boolean J;
    public boolean w = true;

    public p(byte by) {
        this.f = by;
    }

    public p() {
        this(-1);
    }

    public final boolean a() {
        switch (this.f) {
            case 7: {
                p p2 = this;
                switch (p2.x) {
                    case 0: {
                        p2.d.s = 0;
                        p.a.r = null;
                        p.a.o = p2.d;
                        a.c(p2.e.f, p2.e.g);
                        if (b.a(p2.c, 7) != 0) {
                            p2.z = a.a(p2.e, -1, -1, (byte)2, p2.c);
                            a.a(p.a.ab, 0);
                            p2.d.a(p.a.ab, (int)p2.e.f, (int)p2.e.g, -1, -1, p2.c);
                        } else {
                            p2.v = h.b(100) < p2.d.d[5];
                            p2.z = new b[1];
                            p2.z[0] = p2.e;
                        }
                        p2.I = p.a.S;
                        p2.x = 1;
                        break;
                    }
                    case 1: {
                        if (!p.a.af) {
                            p2.I = p.a.S;
                            break;
                        }
                        if (p.a.S - p2.I < 300L) break;
                        p.a.K = false;
                        p2.x = (byte)2;
                        break;
                    }
                    case 2: {
                        p.a.J = false;
                        int n2 = p2.v ? 24 : 23;
                        p2.d.u.b(p2.d.u.c(n2));
                        p2.d.u.m = 1;
                        p2.d.u.w = (byte)8;
                        if (p2.v) {
                            a.e(5, h.l);
                        }
                        p2.x = (byte)3;
                        break;
                    }
                    case 3: {
                        boolean bl = false;
                        byte by = p2.d.u.e();
                        if (by >= 0) {
                            if (p2.d.u.d() - 1 == by) {
                                bl = true;
                            } else if (p2.d.u.m == 0) {
                                bl = true;
                            }
                        } else if (p2.d.u.m == 0) {
                            bl = true;
                        }
                        if (!bl) break;
                        for (int k = 0; k < p2.z.length; ++k) {
                            int n3 = b.a(p2.d, p2.c, null, p2.v);
                            if (p2.z[k].e + n3 > p2.z[k].d[6]) {
                                n3 = p2.z[k].d[6] - p2.z[k].e;
                            }
                            p2.z[k].e = (byte)(p2.z[k].e + n3);
                            p.a(p2.z[k], (byte)n3, p2.z[k].e, null, true);
                        }
                        p2.x = (byte)4;
                        break;
                    }
                    case 4: {
                        if (m.ad.size() != 0) break;
                        p2.d.u.a(p2.d, (byte)0, true);
                        p2.d.u.m = -1;
                        p2.x = (byte)5;
                        break;
                    }
                    case 5: {
                        a.a(p2.e);
                        p2.d.j();
                        a.i();
                        p2.A = true;
                    }
                }
                break;
            }
            case 0: {
                p p3 = this;
                if (p3.A) break;
                if (p3.x == 0) {
                    p3.B = new byte[p3.i.size()];
                    for (int k = 0; k < p3.B.length; ++k) {
                        byte[] byArray = (byte[])p3.i.elementAt(k);
                        p3.B[k] = byArray[0];
                    }
                    p3.i = null;
                    p3.j.e((byte)1);
                    if (p3.q) {
                        p.a.J = false;
                    }
                    if (!p3.r) {
                        p3.b();
                        break;
                    }
                    if (p3.n == 0) {
                        a.c(p3.j.f, p3.j.g);
                    }
                    p3.x = 1;
                    break;
                }
                if (p3.x == 1) {
                    if (!p.a.af) break;
                    p3.b();
                    break;
                }
                if (p3.C >= p3.B.length) {
                    p3.j.s = 0;
                    p3.j.u.a(p3.j, (byte)0, true);
                    p3.C = 0;
                    if (p3.q) {
                        p.a.J = true;
                    }
                    if (p3.q || p.a.p == p3.j) {
                        p.a.P = p3.j.f;
                        p.a.Q = p3.j.g;
                        p.a.l.a(p3.j.f << 4, p3.j.g << 4);
                    }
                    if (p.a.p == p3.j) {
                        p.a.p = null;
                    }
                    p3.A = true;
                } else {
                    int n4;
                    short s;
                    byte by = p3.j.f;
                    byte by2 = p3.j.g;
                    short s2 = s = p3.B[p3.C];
                    for (n4 = p3.C; n4 < p3.B.length; ++n4) {
                        if (p3.B[n4] == s) continue;
                        s2 = p3.B[n4];
                        break;
                    }
                    switch (s) {
                        case 4: {
                            by2 = (byte)(by2 - 1);
                            break;
                        }
                        case 2: {
                            by2 = (byte)(by2 + 1);
                            break;
                        }
                        case 3: {
                            by = (byte)(by - 1);
                            break;
                        }
                        case 1: {
                            by = (byte)(by + 1);
                        }
                    }
                    n4 = (short)(by << 4);
                    s = (short)(by2 << 4);
                    if (n4 < p3.j.u.h) {
                        p3.j.u.x = 1;
                        p3.j.u.h = (short)(p3.j.u.h - p3.o);
                        if (p3.j.u.h <= n4) {
                            p3.j.u.h = (short)n4;
                        }
                    } else if (n4 > p3.j.u.h) {
                        p3.j.u.x = 0;
                        p3.j.u.h = (short)(p3.j.u.h + p3.o);
                        if (p3.j.u.h >= n4) {
                            p3.j.u.h = (short)n4;
                        }
                    } else if (s < p3.j.u.i) {
                        if (s2 == 3) {
                            p3.j.u.x = 1;
                        } else if (s2 == 1) {
                            p3.j.u.x = 0;
                        }
                        p3.j.u.i = (short)(p3.j.u.i - p3.o);
                        if (p3.j.u.i <= s) {
                            p3.j.u.i = s;
                        }
                    } else if (s > p3.j.u.i) {
                        if (s2 == 3) {
                            p3.j.u.x = 1;
                        } else if (s2 == 1) {
                            p3.j.u.x = 0;
                        }
                        p3.j.u.i = (short)(p3.j.u.i + p3.o);
                        if (p3.j.u.i >= s) {
                            p3.j.u.i = s;
                        }
                    }
                    if (p3.j.u.h == n4 && p3.j.u.i == s) {
                        p3.j.f = by;
                        p3.j.g = by2;
                        p3.C = (byte)(p3.C + 1);
                    }
                }
                p3.j.u.a(p3.j.u.h, p3.j.u.i);
                if (p3.p) break;
                p.a.n = m.a(p.a.n);
                break;
            }
            case 1: {
                this.y = (byte)(this.y + 1);
                if (this.y < this.b) break;
                this.A = true;
                break;
            }
            case 2: {
                if (this.x == 0) {
                    if (this.k != null && p.a.D != 20) {
                        a.c(this.k.f, this.k.g);
                    }
                    this.x = 1;
                    break;
                }
                if (this.x == 1) {
                    if (!p.a.af) break;
                    f.ak.a(this.l);
                    this.x = (byte)2;
                    break;
                }
                if (f.ak.T != a) break;
                this.A = true;
                break;
            }
            case 3: {
                p p4 = this;
                if (!p4.A) {
                    int n5;
                    int n6;
                    Object object;
                    int n7;
                    if (p4.J) {
                        if (p4.v) {
                            a.a(300, false);
                        }
                        for (n7 = 0; n7 < p4.D.size(); ++n7) {
                            object = (b)p4.D.elementAt(n7);
                            if (((b)object).f != p4.s.f) {
                                ((b)object).u.x = p4.s.u.x == 0 ? (byte)1 : 0;
                            }
                            n6 = ((Byte)p4.E.elementAt(n7)).byteValue();
                            n5 = ((Byte)p4.G.elementAt(n7)).byteValue();
                            byte by = (Byte)p4.H.elementAt(n7);
                            if (n6 != 1) {
                                p.a((b)object, (byte)n5, by, p4, false);
                                ((b)object).u.a((b)object, (byte)2, true);
                                ((b)object).u.w = n6 == 2 ? (byte)2 : (byte)8;
                                ((b)object).u.m = 1;
                                ((b)object).u.t = (byte)5;
                                continue;
                            }
                            n6 = ((b)object).u.h + 8 - (p.a.m.f >> 1);
                            int n8 = ((b)object).u.i - 12 - p.a.m.g;
                            object = m.a(p.a.m, n6, n8, 0, 0, -1, 0, (byte)6);
                            m.a(p.a.m, n6, n8, 0, 0, -1, 0, (byte)6).k = (short)-2;
                        }
                        if (p4.t > 0) {
                            p.a(p4.s, p4.t, p4.u, p4, true);
                        }
                        p4.J = false;
                    }
                    switch (p4.x) {
                        case 0: {
                            p.a.u = p4.s;
                            p.a.t = a.d(p4.s.f, p4.s.g + 1);
                            p4.s.s = 0;
                            for (n7 = 0; n7 < p4.D.size(); ++n7) {
                                object = (b)p4.D.elementAt(n7);
                                ((b)p4.D.elementAt(n7)).s = 0;
                                if (n7 != 0) continue;
                                p.a.v = object;
                                a.c(((b)object).f, ((b)object).g);
                            }
                            p.a.r = null;
                            p4.I = p.a.S;
                            p4.x = 1;
                            break;
                        }
                        case 1: {
                            if (!p.a.af) break;
                            p.a.J = false;
                            n7 = p4.v ? 4 : 3;
                            p4.s.u.a(p4.s, (byte)n7, true);
                            p4.s.u.m = 1;
                            for (int k = 0; k < p4.D.size(); ++k) {
                                b b2 = (b)p4.D.elementAt(k);
                                if (b2.f == p4.s.f) continue;
                                p4.s.u.x = b2.f < p4.s.f ? (byte)1 : 0;
                            }
                            if (p4.v) {
                                a.e(5, h.l);
                            }
                            p4.I = p.a.S;
                            p4.x = (byte)3;
                            break;
                        }
                        case 3: {
                            int n9 = 0;
                            n6 = p4.s.u.e();
                            if (n6 >= 0) {
                                if (p4.s.u.d() - 1 == n6) {
                                    n9 = 1;
                                } else if (p4.s.u.m == 0) {
                                    n9 = 1;
                                }
                            } else if (p4.s.u.m == 0) {
                                n9 = 1;
                            }
                            if (n9 == 0) break;
                            if (p4.F.size() == 0) {
                                if (!p4.J) {
                                    p4.J = true;
                                }
                                p4.x = (byte)4;
                                break;
                            }
                            for (n5 = 0; n5 < p4.D.size(); ++n5) {
                                b b3 = (b)p4.D.elementAt(n5);
                                n6 = ((Byte)p4.F.elementAt(n5)).byteValue();
                                i.a((byte)n6);
                                r r2 = r.a(b3.u.h, (int)b3.u.i, (byte)0);
                                n9 = r2.a((byte)n6, p4.v);
                                r2.r = true;
                                r2.b(n9);
                                r2.m = 1;
                                r2.a(b3.u.h + 8, b3.u.i + 16);
                                r2.s = true;
                                b3.v = r2;
                            }
                            p4.x = (byte)6;
                            break;
                        }
                        case 6: {
                            boolean bl = false;
                            for (n5 = 0; n5 < p4.D.size(); ++n5) {
                                b b4 = (b)p4.D.elementAt(n5);
                                if (b4.v == null) {
                                    bl = true;
                                    break;
                                }
                                n6 = b4.v.e();
                                if (n6 >= 0) {
                                    if (b4.v.d() - 1 == n6) {
                                        bl = true;
                                        continue;
                                    }
                                    if (b4.v.m != 0) continue;
                                    bl = true;
                                    continue;
                                }
                                if (b4.v.m != 0) continue;
                                bl = true;
                            }
                            if (!bl) break;
                            if (!p4.J) {
                                p4.J = true;
                            }
                            p4.x = (byte)4;
                            break;
                        }
                        case 4: {
                            if (p4.v && m.ad.size() != 0 || p4.s.u.m > 0 || !p4.v && p.a.S - p4.I < 650L) break;
                            p4.I = p.a.S;
                            p4.s.u.a(p4.s, (byte)0, true);
                            p4.s.u.m = -1;
                            p4.x = (byte)5;
                            p4.I = p.a.S;
                            break;
                        }
                        case 5: {
                            if (m.ad.size() != 0 || p.a.S - p4.I < 150L) break;
                            f.ak.l();
                            p.a.u = null;
                            p.a.v = null;
                            p.a.t = null;
                            p4.A = true;
                        }
                    }
                }
                break;
            }
            case 4: {
                this.y = (byte)(this.y + 1);
                if (this.y < 1) break;
                a.a((int)this.g, (int)this.h);
                r r3 = r.a(this.g << 4, this.h << 4, (byte)40);
                m.ae.addElement(r3);
                this.A = true;
                break;
            }
            case 6: {
                a.a(this.s, this.m);
                this.A = true;
            }
        }
        return this.A;
    }

    private final void b() {
        if (this.n == 0) {
            p.a.p = this.j;
        }
        this.x = (byte)2;
        if (this.B.length > 0) {
            this.j.u.a(this.j, (byte)1, true);
        }
    }

    public final void a(b b2, byte by, byte by2, byte by3) {
        if (this.D == null) {
            this.D = new Vector();
        }
        this.D.addElement(b2);
        if (this.E == null) {
            this.E = new Vector();
        }
        this.E.addElement(new Byte(by));
        if (this.G == null) {
            this.G = new Vector();
        }
        if (this.H == null) {
            this.H = new Vector();
        }
        this.G.addElement(new Byte(by2));
        this.H.addElement(new Byte(b2.e));
        if (this.F == null) {
            this.F = new Vector();
        }
        if (by3 == 0) {
            return;
        }
        this.F.addElement(new Byte(by3));
    }

    public static j a(b object, byte by, byte by2, p p2, boolean bl) {
        Object object2 = String.valueOf(by);
        int n2 = 1;
        if (by > 0) {
            object2 = "+" + (String)object2;
            n2 = 2;
        }
        object2 = j.a((String)object2, -3, (byte)n2);
        ((j)object2).a(((b)object).u.h + 8, ((b)object).u.i - 12);
        by = (byte)(by2 - by);
        if (p2 == null || p2.w) {
            n2 = ((b)object).d[6];
            byte by3 = by2;
            by2 = by;
            Object object3 = object2;
            ((j)object2).u = new int[3];
            ((j)object3).u[0] = by2;
            ((j)object3).u[1] = by3;
            ((j)object3).u[2] = n2;
        }
        m.ae.addElement(object2);
        if (bl) {
            object = r.a(((b)object).u.h, (int)((b)object).u.i, (byte)37);
            m.ae.addElement(object);
        }
        return object2;
    }
}

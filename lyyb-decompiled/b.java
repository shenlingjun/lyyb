import java.util.Vector;
import javax.microedition.lcdui.Graphics;

public final class b {
    public static m a;
    public static int b;
    public byte c;
    public byte[] d = new byte[8];
    public byte e;
    public byte f;
    public byte g;
    public byte h;
    public byte i;
    public byte j;
    public q k;
    public t l;
    public t m;
    public Vector n = new Vector();
    public byte o;
    public n p;
    public byte q;
    public byte r;
    public byte s;
    public short t;
    public r u;
    public r v;
    public r w;
    public static boolean x;
    public boolean y = true;
    public int z;

    public static byte a() {
        byte by = 25;
        if (m.c(2)) {
            by = 40;
        }
        return by;
    }

    public static void a(int n2) {
        if ((b += n2) < 0) {
            b = 0;
        }
        if (b >= 9999999) {
            b = 9999999;
        }
    }

    public final byte b() {
        if (this.k == null) {
            return -1;
        }
        if (this.k.d <= 0) {
            return -1;
        }
        return this.k.d;
    }

    public final byte c() {
        return this.k.c;
    }

    public static byte a(t t2, int n2) {
        if (t2 == null) {
            return 0;
        }
        if (t2.a == null) {
            return 0;
        }
        if (t2.a.c == null) {
            return 0;
        }
        return t2.a.c[n2];
    }

    public static byte b(t t2, int n2) {
        if (t2 == null) {
            return 0;
        }
        if (t2.a == null) {
            return 0;
        }
        if (t2.a.d == null) {
            return 0;
        }
        return t2.a.d[n2];
    }

    public static void a(b b2) {
        b2.e = b2.d[6];
        b2.d();
    }

    public static void b(b b2) {
        b2.e = b2.d[6];
        b2.r = 0;
        b2.s = 0;
    }

    public final boolean d() {
        this.l = null;
        if (this.n.size() <= 0) {
            return false;
        }
        for (int i = 0; i < this.n.size(); ++i) {
            t t2 = (t)this.n.elementAt(i);
            if (!b.a(this, t2, (byte)2)) continue;
            this.l = t2;
            this.n.removeElement(t2);
            this.n.insertElementAt(t2, 0);
            if (this.u != null) {
                this.u.a(this, (byte)0, false);
                this.u.c();
            }
            return true;
        }
        return false;
    }

    public final boolean a(t t2) {
        if (t2 == null) {
            return false;
        }
        if (this.n.size() > 6) {
            return false;
        }
        this.n.removeElement(t2);
        this.n.insertElementAt(t2, 0);
        return this.d();
    }

    public final void a(t t2, boolean bl) {
        if (t2 == null) {
            return;
        }
        this.t = (short)(this.t + 1);
        if (this.t > 800) {
            this.t = (short)800;
        }
        boolean bl2 = false;
        if (g.a(this, (byte)11) != null) {
            bl2 = true;
        }
        if (bl2) {
            return;
        }
        t2.b = (byte)(t2.b - 1);
        if (t2.b <= 0 && bl) {
            this.a(t2, bl, false);
        }
    }

    public static boolean a(b b2, t t2, boolean bl) {
        if (b2 == null) {
            return false;
        }
        if (t2 == null) {
            return false;
        }
        if (t2.b <= 0) {
            return false;
        }
        byte by = b.b(t2, 3) * 100;
        int n2 = b.b(t2, 4) * 100;
        if (by != 0 || n2 != 0) {
            by = h.a((int)by, n2);
            b.a(by);
            a.a(f.a(51), by + f.a(52), b2, null, h.p, -1);
        } else if (t2.a.a(3)) {
            if (!b.a(b2, (int)b.a(t2, 0))) {
                return false;
            }
        } else if (t2.a.a(6)) {
            if (!b.a(b2, (int)((byte)(b2.d[6] - b2.e)))) {
                return false;
            }
        } else {
            byte by2 = b.b(t2, 2);
            by = by2;
            if (by2 != 0) {
                if (!b.a(b2, (int)by)) {
                    return false;
                }
            } else {
                by = b.b(t2, 0);
                byte by3 = b.b(t2, 1);
                n2 = by3;
                if (by3 != 0) {
                    b.a(b2, by, (byte)(b2.d[by] + n2));
                    a.a(null, t2.a.h + f.a(48), b2, b.a.e.b[b.c(t2)], h.p, -1);
                }
            }
        }
        t2.b = (byte)(t2.b - 1);
        if (t2.b <= 0) {
            b2.a(t2, false, bl);
        }
        return true;
    }

    private static boolean a(b b2, int n2) {
        if (b2.e == b2.d[6]) {
            a.a(null, f.a(88), b2, null, -1, -1);
            return false;
        }
        byte by = b2.e;
        b.b(b2, (byte)(b2.e + n2));
        n2 = b2.e;
        b.a.r = null;
        p.a(b2, (byte)(n2 - by), (byte)n2, null, true);
        return true;
    }

    public final void a(int n2, int n3) {
        this.f = (byte)n2;
        this.g = (byte)n3;
        if (this.u != null) {
            this.u.h = (short)(this.f << 4);
            this.u.i = (short)(this.g << 4);
        }
    }

    private b(byte by, byte by2, byte by3, int n2, int n3, boolean bl) {
        this.k = q.a(by);
        this.p = n.a(by2);
        this.q = by3;
        this.f = (byte)n2;
        this.g = (byte)n3;
        b b2 = this;
        this.u = new r(String.valueOf(this.e()), b2.q == 2 && b2.b() < 0 ? (byte)1 : 0);
        this.u.a(this.f << 4, this.g << 4);
        this.u.a(this, (byte)0, true);
        this.u.y = this;
        if (bl) {
            b.a.n.addElement(this);
        }
    }

    public b(int n2, int n3) {
        this.f = (byte)n2;
        this.g = (byte)n3;
    }

    public final int e() {
        int n2 = 0;
        n2 = this.k.d > 0 ? this.k.d + 200 : this.p.a + 100;
        return n2;
    }

    public final o a(boolean bl) {
        if (b.a.D != 20) {
            return null;
        }
        return b.a.W[this.p.b];
    }

    public static b a(byte by, byte by2, byte by3, int n2, int n3) {
        try {
            return b.a(by, by2, by3, n2, n3, true);
        }
        catch (Exception exception) {
            h.h("createPlayer() error: " + exception);
            return null;
        }
    }

    private static b a(byte by, byte by2, byte by3, int n2, int n3, boolean bl) {
        b b2 = new b(by, by2, by3, n2, n3, true);
        return b2;
    }

    public final void f() {
        if (this.v != null) {
            this.v.c();
            if (!this.v.r) {
                this.v = null;
            }
        }
        if (this.w != null && !s.b) {
            t t2 = g.a(this, (byte)0);
            if (t2 == null) {
                this.d((byte)1);
            } else {
                this.e = this.d[6];
                this.a(t2, false, false);
            }
            this.w = null;
        }
        if (this.c((byte)1)) {
            return;
        }
        if (this.s == 0 || this.s == 1) {
            this.u.c();
        }
    }

    public final void g() {
        b.a.n.removeElement(this);
    }

    public final byte[] h() {
        Object object = null;
        if (((b)((Object)t3)).k.g != null) {
            object = ((b)((Object)t3)).k.g;
        } else {
            object = t3;
            object = n.b(((b)object).p.b);
        }
        t t2 = g.a((b)((Object)t3), (byte)9);
        t t3 = g.a((b)((Object)t3), (byte)10);
        if (t2 != null) {
            Object object2 = object;
            object2[0] = (byte)(object2[0] + 10);
            Object object3 = object;
            object3[1] = (byte)(object3[1] + 10);
            Object object4 = object;
            object4[2] = (byte)(object4[2] + 10);
            Object object5 = object;
            object5[3] = (byte)(object5[3] + 10);
        }
        if (t3 != null) {
            Object object6 = object;
            object6[4] = (byte)(object6[4] + 10);
            Object object7 = object;
            object7[5] = (byte)(object7[5] + 10);
            Object object8 = object;
            object8[6] = (byte)(object8[6] + 10);
        }
        return object;
    }

    public static byte[] a(byte[] byArray) {
        byte[] byArray2 = new byte[byArray.length];
        for (int i = 0; i < byArray.length; ++i) {
            int n2 = h.b(100);
            if (n2 < byArray[i]) {
                byArray2[i] = 1;
            }
            if (!m.c(7) || i == 7) continue;
            byArray2[i] = 1;
        }
        return byArray2;
    }

    public final void i() {
        Object object = this;
        byte[] byArray = null;
        byArray = ((b)object).k.f != null ? ((b)object).k.f : ((b)object).p.f;
        object = byArray;
        byArray = this.h();
        for (int i = 0; i < 8; ++i) {
            this.d[i] = (byte)(object[i] + byArray[i] * (this.j + 1) / 100);
        }
    }

    public final boolean a(byte by, byte by2) {
        t t2 = t.a(by, (byte)-1);
        return this.b(t2);
    }

    public final boolean b(t t2) {
        if (this.n.size() >= 6 || t2 == null) {
            return false;
        }
        this.n.addElement(t2);
        return true;
    }

    public final void a(t t2, boolean bl, boolean bl2) {
        if (t2 == null) {
            return;
        }
        this.n.removeElement(t2);
        if (this.l == t2) {
            this.l = null;
        }
        if (this.m == t2) {
            this.m = null;
        }
        if (bl) {
            this.d();
        }
        if (bl2) {
            a.a(null, t2.a.h + f.a(56), this, b.a.e.b[b.c(t2)], -1, -1);
        }
    }

    public static boolean a(b b2, t t2, byte by) {
        if (b2 == null || t2 == null) {
            return false;
        }
        if (b2.j + 1 < t2.a.q) {
            return false;
        }
        if (b.a.G % t2.a.p != 0) {
            return false;
        }
        switch (by) {
            case 4: {
                if (t2.a.a(28)) break;
                return false;
            }
            case 0: {
                if (t2.a.a(21)) break;
                return false;
            }
            case 1: {
                byte by2 = t2.a();
                if (by2 > 5) {
                    return true;
                }
                if (b2.a(by2)) break;
                return false;
            }
            case 2: 
            case 3: {
                if (!b2.a(t2.a())) {
                    return false;
                }
                if (t2.a() != 2 || t2.a.a(27)) break;
                return false;
            }
        }
        return true;
    }

    public final boolean a(byte by) {
        int n2 = 0;
        switch (by) {
            case 0: {
                n2 = 1;
                break;
            }
            case 1: {
                n2 = 2;
                break;
            }
            case 3: {
                n2 = 4;
                break;
            }
            case 2: {
                n2 = 8;
                break;
            }
            case 4: {
                n2 = 16;
                break;
            }
            case 5: {
                n2 = 32;
                break;
            }
            default: {
                return false;
            }
        }
        return (this.p.c & n2) != 0;
    }

    public static int b(byte by) {
        switch (by) {
            case 0: 
            case 1: 
            case 2: 
            case 3: 
            case 4: 
            case 5: {
                return 60;
            }
            case 6: {
                return 99;
            }
            case 7: {
                return 10;
            }
        }
        return 0;
    }

    public static int a(b b2, byte by) {
        int n2;
        if (b2 == null) {
            return 0;
        }
        if (by < 0) {
            return 0;
        }
        if (by >= b2.d.length) {
            return 0;
        }
        int n3 = b2.d[by];
        for (n2 = 0; n2 < b2.n.size(); ++n2) {
            t t2 = (t)b2.n.elementAt(n2);
            if (t2 != b2.l && !t2.a.a(24)) continue;
            if (t2.a.l == by) {
                n3 += t2.a.m;
            }
            if (t2.a.n != by) continue;
            n3 -= t2.a.o;
        }
        n2 = b.b(by);
        if (n3 > n2) {
            n3 = n2;
        }
        if (n3 < 0) {
            n3 = 0;
        }
        return n3;
    }

    public static void a(b b2, byte by, byte by2) {
        if (b2 == null) {
            return;
        }
        if (by < 0) {
            return;
        }
        if (by >= b2.d.length) {
            return;
        }
        b2.d[by] = by2;
        by2 = (byte)b.b(by);
        if (b2.d[by] > by2) {
            b2.d[by] = by2;
        }
        if (b2.d[by] < 0) {
            b2.d[by] = 0;
        }
    }

    public static void b(b b2, byte by) {
        if (b2 == null) {
            return;
        }
        b2.e = by;
        if (b2.e >= b2.d[6]) {
            b2.e = b2.d[6];
        }
        if (b2.e < 0) {
            b2.e = 0;
        }
    }

    public static int a(b b2, t t2, b b3, boolean bl) {
        if (t2 == null) {
            return 0;
        }
        int n2 = 0;
        int n3 = b.a(t2, 0);
        if (t2.a.a()) {
            n2 = 0;
            int n4 = t2.a.a(8);
            if (n4 != 0) {
                if (b3 != null && (n4 = Math.abs(b2.f - b3.f) + Math.abs(b2.g - b3.g)) > 1) {
                    n2 = 1;
                }
            } else if (t2.a.c[6] == 1) {
                n2 = 1;
            }
            n2 = n2 != 0 ? n3 + b.a(b2, (byte)4) : n3 + b.a(b2, (byte)0);
        }
        if (b3 != null) {
            if (b.b(b2, b3)) {
                ++n2;
            } else if (b.b(b3, b2)) {
                --n2;
            }
        }
        if (t2.a.a(12)) {
            n2 += b2.d[3];
        }
        if (b3 != null) {
            if (t2.a.a(17)) {
                n2 += b2.d[6] - b2.e;
            }
            if (t2.a.a(15)) {
                n2 += t2.a.j - t2.b;
            }
            if (!t2.a.a(5)) {
                int n5;
                Object object = b2;
                b2 = b3;
                n3 = 0;
                t t3 = ((b)object).l;
                if (t3 == null) {
                    n5 = 0;
                } else if (t3.a() == 2 && b.a.E[b2.q] == b.a.E[((b)object).q]) {
                    n5 = 0;
                } else {
                    if (t3.a.a()) {
                        n3 = 0;
                        boolean bl2 = t3.a.a(8);
                        if (bl2) {
                            int n6;
                            if (object != null && (n6 = Math.abs(b2.f - ((b)object).f) + Math.abs(b2.g - ((b)object).g)) > 1) {
                                n3 = 1;
                            }
                        } else if (t3.a.c[6] == 1) {
                            n3 = 1;
                        }
                        if (n3 != 0) {
                            n3 = b.a(b2, (byte)4) >> 1;
                            object = g.b(b2, (byte)4);
                            if (object != null) {
                                n3 += ((t)object).a.m;
                            }
                        } else {
                            n3 = b.a(b2, (byte)3);
                            if (b2.l != null && b2.l.a.a(12)) {
                                n3 = 0;
                            }
                            if ((object = g.b(b2, (byte)3)) != null) {
                                n3 += ((t)object).a.m;
                            }
                        }
                    }
                    if ((n3 += u.b(b2.f, b2.g)) < 0) {
                        n3 = 0;
                    }
                    n5 = n3;
                }
                n2 -= n5;
            }
            if (t2.a.b(b3.p.b) && !t2.a.a(22)) {
                n2 <<= 1;
            }
            if (bl) {
                n2 <<= 1;
            }
        }
        if (n2 <= 0) {
            n2 = 1;
        }
        if (n2 >= 99) {
            n2 = 99;
        }
        return n2;
    }

    public static int a(b object, t t2, b b2) {
        int n2 = b.a((b)object, (byte)1);
        if (t2 != null && t2.a.c != null) {
            n2 += t2.a.c[2];
        }
        b b3 = object;
        int n3 = b3.t / 10;
        if (n3 >= 99) {
            n3 = 99;
        }
        n3 = n2 + n3;
        if (t2.a.a(16)) {
            n3 += ((b)object).d[6] - ((b)object).e;
        }
        if (b2 != null) {
            object = g.a((b)object, (byte)7);
            t2 = g.a(b2, (byte)7);
            if (object != null || t2 != null) {
                n3 = 0;
            }
        }
        if (n3 > 99) {
            n3 = 99;
        }
        return n3;
    }

    public static int b(b b2, t t2, b b3) {
        int n2 = b.a(b2, (byte)1) * 3;
        if (t2 != null && t2.a.c != null) {
            n2 += t2.a.c[1];
        }
        if (b3 != null) {
            if (b.b(b2, b3)) {
                n2 += 15;
            } else if (b.b(b3, b2)) {
                n2 -= 15;
            }
        }
        if (b2.k.b == 5) {
            n2 += 20;
        }
        if (n2 < 0) {
            n2 = 0;
        }
        if (n2 > 200) {
            n2 = 200;
        }
        if (b3 != null) {
            if ((n2 -= b.a(b3, b3.l)) < 0) {
                n2 = 0;
            }
            if (n2 > 100) {
                n2 = 100;
            }
        }
        return n2;
    }

    public static int a(b b2, t t2) {
        int n2 = (b2.d(t2) << 1) + b.a(b2, (byte)5);
        if ((n2 += u.a(b2.f, b2.g)) > 200) {
            n2 = 200;
        }
        if (n2 <= 0) {
            n2 = 0;
        }
        return n2;
    }

    public static boolean a(b b2, b b3) {
        return b2.d(b2.l) - b3.d(b3.l) >= 5;
    }

    private int d(t t2) {
        int n2 = b.a(this, (byte)2);
        if (t2 != null && t2.a.c != null) {
            n2 -= t2.a.c[3];
        }
        return n2;
    }

    public final int a(b b2, boolean bl, boolean n2, boolean bl2) {
        if (n2 == 0) {
            return 1;
        }
        n2 = 0;
        if (!bl || b2 == null) {
            switch (this.j + 1) {
                case 1: {
                    n2 = 12;
                    break;
                }
                case 2: {
                    n2 = 12;
                    break;
                }
                case 3: {
                    n2 = 12;
                    break;
                }
                case 4: {
                    n2 = 11;
                    break;
                }
                case 5: {
                    n2 = 11;
                    break;
                }
                case 6: {
                    n2 = 11;
                    break;
                }
                case 7: {
                    n2 = 10;
                    break;
                }
                case 8: {
                    n2 = 10;
                    break;
                }
                case 9: {
                    n2 = 10;
                    break;
                }
                case 10: {
                    n2 = 9;
                    break;
                }
                case 11: {
                    n2 = 9;
                    break;
                }
                case 12: {
                    n2 = 9;
                    break;
                }
                case 13: {
                    n2 = 8;
                    break;
                }
                case 14: {
                    n2 = 8;
                    break;
                }
                case 15: {
                    n2 = 8;
                    break;
                }
                case 16: {
                    n2 = 7;
                    break;
                }
                case 17: {
                    n2 = 7;
                    break;
                }
                case 18: {
                    n2 = 7;
                    break;
                }
                case 19: {
                    n2 = 6;
                    break;
                }
                case 20: {
                    n2 = 6;
                    break;
                }
                case 21: {
                    n2 = 6;
                    break;
                }
                case 22: {
                    n2 = 5;
                    break;
                }
                case 23: {
                    n2 = 5;
                    break;
                }
                case 24: {
                    n2 = 5;
                    break;
                }
                case 25: {
                    n2 = 4;
                    break;
                }
                case 26: {
                    n2 = 4;
                    break;
                }
                case 27: {
                    n2 = 3;
                    break;
                }
                case 28: {
                    n2 = 2;
                    break;
                }
                default: {
                    n2 = 1;
                }
            }
            if (b2 != null && b2.q == this.q) {
                n2 += 3;
            }
        } else {
            if (b2.k.b == 5) {
                n2 = Math.max(40 + (b.c(b2) - b.c(this)) / 3, 30);
            } else {
                n2 = Math.max(30 + (b.c(b2) - b.c(this)) / 3, 10);
                int n3 = this.j - b2.j - 1;
                if (n3 > 0) {
                    n2 /= n3;
                }
            }
            if (bl2) {
                n2 /= 2;
            }
        }
        if (this.l != null && this.l.a.a(2)) {
            n2 <<= 1;
        }
        if (m.c(3)) {
            n2 <<= 1;
        }
        if (n2 > 100) {
            n2 = 100;
        }
        if (n2 <= 0) {
            n2 = 1;
        }
        return n2;
    }

    public static int c(b b2) {
        boolean bl = false;
        b b3 = b2;
        int n2 = 0;
        n2 = (b.a(b3, (byte)3) + b.a(b3, (byte)4)) * 3;
        n2 *= b.a(b3, b3.l) / 2 + 100;
        n2 /= 100;
        n2 *= b3.d(b3.l) + 100;
        int n3 = b2.d[6] + b.d(b2) + (n2 /= 100) + b2.d[7];
        if (b2.k.b == 5) {
            n3 += 1000;
        }
        return n3;
    }

    public static int d(b b2) {
        if (b2.l == null) {
            return 0;
        }
        int n2 = 0;
        n2 = b.a(b2, b2.l, null, false);
        if (b2.l.a() == 2) {
            return 0;
        }
        n2 = n2 * 3 * (b.b(b2, b2.l, null) / 2 + 50);
        n2 /= 100;
        n2 *= b2.d(b2.l) + 100;
        n2 /= 100;
        if (b2.l.a() == 5) {
            n2 *= 12;
            n2 /= 10;
        }
        if (g.a(b2.l.a) > 1) {
            n2 *= 13;
            n2 /= 10;
        }
        if (b2.l.a.a(1)) {
            n2 *= 15;
            n2 /= 10;
        }
        n2 *= b.a(b2, b2.l, null) + 100;
        return n2 /= 100;
    }

    public final boolean a(t t2, b b2, int n2, int n3) {
        block11: {
            try {
                if (!this.y) {
                    return false;
                }
                if (b.a.E[b2.q] == b.a.E[this.q]) {
                    return false;
                }
                if (t2 != null) break block11;
                return false;
            }
            catch (Exception exception) {}
        }
        if (t2.a.c[7] != 0) {
            return false;
        }
        if (b2.l != null && b2.l.a.c[7] != 0) {
            return false;
        }
        if (t2.a() == 2) {
            if (!t2.a.a(27)) {
                return false;
            }
            if (t2.a.a(22) && !t2.a.b(b2.p.b)) {
                return false;
            }
        }
        byte by = b.a(t2, 4);
        byte by2 = b.a(t2, 5);
        int n4 = Math.abs(this.f - n2) + Math.abs(this.g - n3);
        if (n4 >= by && n4 <= by2) {
            return true;
        }
        return false;
    }

    public static boolean b(b b2, b b3) {
        if (b2 == null || b3 == null) {
            return false;
        }
        if (b2.l == null || b3.l == null) {
            return false;
        }
        byte by = b2.l.a();
        byte by2 = b3.l.a();
        if (by == 0 && by2 == 3) {
            return true;
        }
        if (by == 3 && by2 == 1) {
            return true;
        }
        if (by == 1 && by2 == 0) {
            return true;
        }
        byte by3 = b.a(b2.l, 8);
        byte by4 = b.a(b3.l, 8);
        if (by3 == 2 && by4 == 1) {
            return true;
        }
        if (by3 == 1 && by4 == 3) {
            return true;
        }
        return by3 == 3 && by4 == 2;
    }

    public static byte c(t t2) {
        if (t2 == null) {
            return -1;
        }
        if (t2.a == null) {
            return -1;
        }
        return t2.a.g;
    }

    public final boolean c(byte by) {
        return (this.r & 1) != 0;
    }

    public final void d(byte by) {
        this.r = (byte)(this.r | 1);
    }

    public final void e(byte by) {
        this.r = (byte)(this.r & ~(1 << by - 1));
    }

    public final void j() {
        this.s = (byte)2;
        b.a.q = this;
    }

    /*
     * WARNING - void declaration
     */
    public final int a(Graphics graphics, int n2, int n3, int n4, byte by, int n5, boolean bl, boolean bl2, boolean bl3) {
        void var8_11;
        n5 = n2;
        int n6 = n3;
        a.a(graphics, 0, n2, n3, n4);
        String string = by + "/" + this.d[6];
        n4 = h.a((byte)0, string);
        h.a(graphics, string, n5 += 28, n6 + 6, 0, 6);
        int n62 = (n5 += n4) - n2;
        if (n62 < -1) {
            n62 = -1;
        }
        n4 = n6 + 13 + 2;
        if (var8_11 != false) {
            m.a(graphics, this, by, n2, n4, n62);
        }
        return n62;
    }

    public final void a(Graphics graphics, int n2, int n3) {
        if (!a.a(this.u, n2, n3)) {
            return;
        }
        this.a(graphics, n2, n3, false);
        if (this.v != null) {
            this.v.a(graphics, n2, n3);
        }
    }

    public final void a(Graphics graphics, int n2, int n3, boolean bl) {
        if (this.s != 4 && !this.c((byte)1)) {
            this.u.a(graphics, n2 + 8, n3 + 16);
            if (this.s == 2) {
                graphics.setClip(0, 0, b.a.B, b.a.C);
                b.a.c.a(graphics, n2 + this.u.h, n3 + this.u.i + 16 - 2, 36);
            }
        }
    }

    public final void a(byte[][] byArray) {
        b.a(byArray, this.f, this.g, this.d[7] + 1, -1, this.p.b, this.q, false, this.p.a);
    }

    public static boolean a(byte[][] byArray, int n2, int n3, int n4, int n5, byte by, byte by2, boolean bl, byte by3) {
        int n6;
        if (n4 > byArray[n3][n2]) {
            byArray[n3][n2] = (byte)n4;
            if (bl && a.d(n2, n3) == null) {
                return true;
            }
        } else {
            return false;
        }
        if (n5 != 1 && (n6 = n4 - b.a(n2, n3 - 1, by, by2)) >= 0 && b.a(byArray, n2, n3 - 1, n6, 2, by, by2, bl, by3) && bl) {
            return true;
        }
        if (n5 != 2 && (n6 = n4 - b.a(n2, n3 + 1, by, by2)) >= 0 && b.a(byArray, n2, n3 + 1, n6, 1, by, by2, bl, by3) && bl) {
            return true;
        }
        if (n5 != 4 && (n6 = n4 - b.a(n2 - 1, n3, by, by2)) >= 0 && b.a(byArray, n2 - 1, n3, n6, 8, by, by2, bl, by3) && bl) {
            return true;
        }
        return n5 != 8 && (n6 = n4 - b.a(n2 + 1, n3, by, by2)) >= 0 && b.a(byArray, n2 + 1, n3, n6, 4, by, by2, bl, by3) && bl;
    }

    private static int a(int n2, int n3, byte by, byte by2) {
        if (n2 >= 0 && n3 >= 0 && n2 < b.a.V && n3 < b.a.U) {
            b b2 = a.d(n2, n3);
            if (b2 != null && b.a.E[b2.q] != b.a.E[by2]) {
                return 1000;
            }
            return u.a(by, n2, n3);
        }
        return 10000;
    }

    private static Vector a(int n2, int n3, int n4, int n5, byte by) {
        int n6;
        Vector vector = null;
        byte[] byArray = new byte[]{by};
        if (n2 == n4 && n3 == n5) {
            vector = new Vector();
            if (by != 0) {
                vector.addElement(byArray);
            }
            return vector;
        }
        byte by2 = 0;
        byte by3 = 0;
        byte by4 = 0;
        int n7 = 0;
        if (n5 > 0) {
            by2 = b.a.ab[n5 - 1][n4];
        }
        if (n5 < b.a.U - 1) {
            by3 = b.a.ab[n5 + 1][n4];
        }
        if (n4 > 0) {
            by4 = b.a.ab[n5][n4 - 1];
        }
        if (n4 < b.a.V - 1) {
            n7 = b.a.ab[n5][n4 + 1];
        }
        if ((n6 = Math.max(Math.max(by2, by3), Math.max(by4, n7))) == by2) {
            vector = b.a(n2, n3, n4, n5 - 1, (byte)2);
        } else if (n6 == by3) {
            vector = b.a(n2, n3, n4, n5 + 1, (byte)4);
        } else if (n6 == by4) {
            vector = b.a(n2, n3, n4 - 1, n5, (byte)1);
        } else if (n6 == n7) {
            vector = b.a(n2, n3, n4 + 1, n5, (byte)3);
        }
        if (by != 0) {
            vector.addElement(byArray);
        }
        return vector;
    }

    public final Vector a(int n2, int n3, boolean bl) {
        return this.a(n2, n3, true, false);
    }

    public final Vector a(int n2, int n3, boolean bl, boolean by) {
        Vector vector;
        if (bl) {
            vector = b.a((int)this.f, (int)this.g, n2, n3, (byte)0);
        } else {
            byte by2;
            byte by3;
            if (by != 0 && a.d(n2, n3) != null) {
                by = 0;
                for (by3 = n2 - 1; by3 <= n2 + 1; ++by3) {
                    for (by2 = n3 - 1; by2 <= n3 + 1; ++by2) {
                        if ((by3 == n2 && by2 == n3 || by3 != n2) && by2 != n3 || a.d(by3, by2) != null || by3 < 0 || by3 >= b.a.V || by2 < 0 || by2 >= b.a.U) continue;
                        n2 = by3;
                        n3 = by2;
                        by = 1;
                        break;
                    }
                    if (by != 0) break;
                }
            }
            vector = new Vector();
            by = Math.abs(n2 - this.f);
            if (by > 0) {
                by3 = 3;
                if (n2 > this.f) {
                    by3 = 1;
                }
                for (by2 = 0; by2 < by; ++by2) {
                    byte[] byArray = new byte[]{by3};
                    vector.addElement(byArray);
                }
            }
            if ((by3 = Math.abs(n3 - this.g)) > 0) {
                by2 = 4;
                if (n3 > this.g) {
                    by2 = 2;
                }
                for (byte by4 = 0; by4 < by3; ++by4) {
                    byte[] byArray = new byte[]{by2};
                    vector.addElement(byArray);
                }
            }
        }
        this.h = (byte)n2;
        this.i = (byte)n3;
        this.s = 1;
        return vector;
    }

    public final b[] a(int n2, int n3, byte by) {
        return this.a(this.l, n2, n3, (int)b.a(this.l, 4), (int)b.a(this.l, 5), by);
    }

    public final b[] a(t t2, int n2, int n3, int n4, int n5, byte by) {
        int n6;
        int n7;
        int n8;
        Vector<b> vector = new Vector<b>();
        int n9 = n2 - n5;
        if (n9 < 0) {
            n9 = 0;
        }
        if ((n8 = n3 - n5) < 0) {
            n8 = 0;
        }
        if ((n7 = n2 + n5) >= b.a.V) {
            n7 = b.a.V - 1;
        }
        if ((n6 = n3 + n5) >= b.a.U) {
            n6 = b.a.U - 1;
        }
        while (n9 <= n7) {
            for (int i = n8; i <= n6; ++i) {
                b b2;
                int n10 = Math.abs(n9 - n2) + Math.abs(i - n3);
                if (n10 < n4 || n10 > n5) continue;
                if (by == 0) {
                    b b3 = a.d(n9, i);
                    if (b3 != null) {
                        if (b.a.E[b3.q] == b.a.E[this.q] || t2 != null && t2.a.a(22) && !t2.a.b(b3.p.b)) continue;
                        vector.addElement(b3);
                        continue;
                    }
                    if (u.a(n9, i, (byte)0) != 2 || t2 == null || t2.a() == 2) continue;
                    b3 = new b(n9, i);
                    new b(n9, i).s = (byte)4;
                    vector.addElement(b3);
                    continue;
                }
                if (by != 2 || (b2 = a.d(n9, i)) == null || b.a.E[b2.q] != b.a.E[this.q]) continue;
                vector.addElement(b2);
            }
            ++n9;
        }
        Object[] objectArray = new b[vector.size()];
        vector.copyInto(objectArray);
        return objectArray;
    }

    public final void a(byte[][] byArray, int n2, int n3, int n4, int n5, t t2) {
        int n6;
        int n7;
        int n8;
        int n9 = b.a(this.l, 4);
        int n10 = b.a(this.l, 5);
        if (n4 != -1) {
            n9 = n4;
        }
        if (n5 != -1) {
            n10 = n5;
        }
        n4 = b.a(t2, 7);
        if (t2 != null) {
            if (n4 == 1 || n4 == 2) {
                n9 = 0;
                n10 = 1;
            }
            if (n4 == 3 || n4 == 4) {
                n9 = 0;
                n10 = 2;
            }
        }
        if ((n5 = n2 - n10) < 0) {
            n5 = 0;
        }
        if ((n8 = n3 - n10) < 0) {
            n8 = 0;
        }
        if ((n7 = n2 + n10) >= b.a.V) {
            n7 = b.a.V - 1;
        }
        if ((n6 = n3 + n10) >= b.a.U) {
            n6 = b.a.U - 1;
        }
        while (n5 <= n7) {
            for (int i = n8; i <= n6; ++i) {
                if (t2 != null && (n4 == 2 || n4 == 4)) {
                    if (byArray[i][n5] > 0) continue;
                    byArray[i][n5] = 127;
                    continue;
                }
                int n11 = Math.abs(n5 - n2) + Math.abs(i - n3);
                if (n11 < n9 || n11 > n10 || byArray[i][n5] > 0) continue;
                byArray[i][n5] = 127;
            }
            ++n5;
        }
    }

    public static int a(b b2, int n2, int n3, b b3) {
        if (b2 == null) {
            return 0;
        }
        int n4 = b.c(b2);
        return n4 += u.c(n2, n3) >> 1;
    }

    public static b b(b b2, byte by, byte by2) {
        int n2;
        block6: {
            if (b2 == null) {
                return null;
            }
            int n3 = q.a.length;
            for (int i = 0; i < n3; ++i) {
                if (q.a[i] == null || q.a[i].b != by) continue;
                b b3 = a.b(q.a[i].c);
                if (b3 == null) {
                    n2 = q.a[i].c;
                } else {
                    if (!b3.c((byte)1) || b3.e > 0) continue;
                    b3.g();
                    n2 = i;
                }
                break block6;
            }
            n2 = -1;
        }
        by = (byte)n2;
        if (n2 == -1) {
            return null;
        }
        b b4 = b.a(by, b2.p.a, by2, b2.f, b2.g, true);
        b4.d((byte)1);
        b4.j = b2.j;
        b4.d = b2.d;
        for (by2 = 0; by2 < b2.n.size(); by2 = (byte)(by2 + 1)) {
            t t2 = (t)b2.n.elementAt(by2);
            if (t2 == null) continue;
            b4.a(t2.a.f, (byte)-1);
        }
        b.a(b4);
        return b4;
    }

    static {
        b = 5000;
    }
}

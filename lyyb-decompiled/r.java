import java.io.DataInputStream;
import java.io.FilterInputStream;
import java.util.Hashtable;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class r
extends j {
    private byte B;
    public byte v;
    private byte[][] C;
    public byte w;
    public byte x;
    private static byte[][] D = new byte[][]{{0, 4, 20, 8, 12}, {1, 5, 20, 9, 13}, {2, 6, 20, 10, 14}, {21, 22, 20, 23, 24}, {25, 26, 20, 27, 28}, {3, 7, 20, 11, 15}};
    b y;
    private byte E = 0;
    public static Hashtable z = new Hashtable();
    public static Hashtable A = new Hashtable();

    public r(String object, byte by) {
        super(0, 0);
        this.a();
        this.E = by;
        String string = object;
        object = this;
        Object object2 = (byte[][])z.get(string);
        if (object2 != null) {
            ((r)object).C = object2;
            ((j)object).e = (byte[][])A.get(string);
        } else {
            try {
                int n;
                int n2;
                DataInputStream dataInputStream = new DataInputStream(h.c(string + ".spr"));
                object2 = dataInputStream;
                int n3 = dataInputStream.readByte() & 0xFF;
                ((r)object).C = new byte[n3][];
                for (n2 = 0; n2 < n3; ++n2) {
                    n = ((DataInputStream)object2).readByte();
                    ((r)object).C[n2] = new byte[0 + (n << 2)];
                    ((DataInputStream)object2).read(((r)object).C[n2]);
                }
                z.put(string, ((r)object).C);
                n2 = ((DataInputStream)object2).readByte();
                ((j)object).e = new byte[n2][];
                for (n = 0; n < n2; ++n) {
                    n3 = ((DataInputStream)object2).readByte();
                    byte[] byArray = new byte[2 + n3 * 2];
                    byte[] byArray2 = byArray;
                    byArray[0] = ((DataInputStream)object2).readByte();
                    byArray2[1] = ((DataInputStream)object2).readByte();
                    for (int i = 2; i < byArray2.length; ++i) {
                        byArray2[i] = ((DataInputStream)object2).readByte();
                    }
                    ((j)object).e[n] = byArray2;
                }
                A.put(string, ((j)object).e);
                ((FilterInputStream)object2).close();
            }
            catch (Exception exception) {}
        }
        this.o = 1;
    }

    public final void b(int n) {
        if (n < 0) {
            return;
        }
        this.f = this.g;
        this.g = n;
        int n2 = n;
        n = 0;
        int n3 = n2;
        r r2 = this;
        if (r2.e != null && n3 < r2.e.length) {
            byte[] byArray = r2.e[n3];
            r2.a(byArray);
        }
        this.d = 2;
        this.v = 0;
    }

    public final void a(b b2, byte by, boolean bl) {
        byte by2 = this.b(b2, by, bl);
        if (by2 < 0) {
            return;
        }
        this.b(by2);
    }

    public static r a(int n, int n2, byte by) {
        r r2 = new r(String.valueOf(99), 0);
        by = r2.c(by);
        r2.b(by);
        r2.m = 1;
        r2.a(n + 8, n2 + 16);
        r2.s = true;
        return r2;
    }

    public final int a(byte by, boolean bl) {
        int n = 0;
        switch (by) {
            case 1: {
                n = bl ? 30 : 29;
                break;
            }
            case 2: {
                n = bl ? 34 : 33;
                break;
            }
            case 3: {
                n = bl ? 32 : 31;
                break;
            }
            case 4: {
                n = bl ? 36 : 35;
            }
        }
        return this.c(n);
    }

    public static int a(byte by) {
        switch (by) {
            case 29: 
            case 30: {
                return 1;
            }
            case 33: 
            case 34: {
                return 2;
            }
            case 31: 
            case 32: {
                return 3;
            }
            case 35: 
            case 36: {
                return 4;
            }
        }
        return -1;
    }

    private byte b(b b2, byte by, boolean n2) {
        try {
            byte by2 = -1;
            if (b2.l == null) {
                if (n2 == 0) {
                    return -1;
                }
                for (n2 = 0; n2 < D.length; ++n2) {
                    byte by3 = this.c(D[n2][by]);
                    if (by3 == -1) continue;
                    return by3;
                }
            } else {
                n2 = -1;
                switch (b2.l.a()) {
                    case 0: {
                        n2 = D[0][by];
                        break;
                    }
                    case 1: {
                        n2 = D[1][by];
                        break;
                    }
                    case 3: {
                        n2 = D[2][by];
                        break;
                    }
                    case 2: {
                        n2 = D[3][by];
                        break;
                    }
                    case 4: {
                        n2 = D[4][by];
                        break;
                    }
                    case 5: {
                        n2 = D[5][by];
                    }
                }
                by2 = this.c(n2);
            }
            return by2;
        }
        catch (Exception exception) {
            return -1;
        }
    }

    public final byte c(int n2) {
        int n3 = this.e.length;
        for (int i = 0; i < n3; ++i) {
            byte[] byArray = this.e[i];
            if (byArray[0] != n2) continue;
            return (byte)i;
        }
        return -1;
    }

    public final void b() {
        this.B = this.c[this.d++];
        this.v = this.c[this.d++];
        if (this.d >= this.c.length) {
            this.d = 2;
        }
    }

    public final int d() {
        return (this.d - 2) / 2;
    }

    public final byte e() {
        return this.c[1];
    }

    public final void c() {
        if (!this.r) {
            return;
        }
        ++this.n;
        if (this.t >= 0) {
            this.t = (byte)(this.t - 1);
        }
        this.a(this.h + this.p, this.i + this.q);
        this.l = (short)(this.l + this.k);
        if (this.m != 0 && this.n >= this.o + this.v - 1) {
            this.b();
            if (this.a == 0 && this.d == 2 && this.m > 0) {
                --this.m;
                if (this.m <= 0) {
                    if (this.w == 8) {
                        this.b(this.f);
                        this.m = -1;
                    } else if (this.w == 2) {
                        this.b(this.f);
                        this.m = -1;
                        b b2 = this.y;
                        if (b2 != null) {
                            if (b2.q == 0 && b2.k.c != 0) {
                                h.g(f.a(146));
                            }
                            r r2 = r.a(b2.u.h, (int)b2.u.i, (byte)40);
                            m.ae.addElement(r2);
                            b2.w = r2;
                            if (b2.q == 0 && p.a.H < 100) {
                                p.a.H = (byte)(p.a.H + 1);
                            }
                            if (b2.k.b == 5) {
                                r2.v = (byte)3;
                            }
                            s.a((byte)51);
                        }
                    }
                    this.w = (byte)-1;
                    if (this.s) {
                        this.r = false;
                    }
                }
            }
            this.n = 0;
        }
    }

    public final void a(Graphics graphics, int n2, int n3) {
        if (!this.j || !this.r) {
            return;
        }
        n2 = this.h + n2;
        n3 = this.i + n3;
        if (this.t > 0) {
            int n4 = (this.t & 1) == 0 ? -2 : 2;
            n2 += n4;
            h.d();
            n3 += 0;
        }
        byte[] byArray = this.C[this.B];
        int n5 = 0;
        block3: while (n5 < byArray.length) {
            int n6 = byArray[n5++];
            int n7 = byArray[n5++];
            int n8 = byArray[n5++];
            byte by = byArray[n5++];
            n6 = (n6 & 0xFF) << 8 | n7 & 0xFF;
            n6 *= 5;
            n7 = r.b(i.c[n6++]);
            int n9 = r.b(i.c[n6++]);
            byte by2 = i.c[n6++];
            byte by3 = i.c[n6++];
            n6 = i.c[n6];
            boolean bl = false;
            if (this.x == 1 && i.a(n6)) {
                bl = true;
            }
            Image image = null;
            if (this.E > 0) {
                n6 += this.E * 400;
            }
            switch (this.x) {
                case 1: {
                    n8 = -n8 - by2;
                    if (bl) {
                        n6 += 200;
                    }
                    if ((image = i.b[n6]) == null) continue block3;
                    if (!bl) break;
                    n7 = image.getWidth() - n7 - by2;
                    break;
                }
                default: {
                    image = i.b[n6];
                    if (image == null) continue block3;
                }
            }
            n6 = n2 + n8;
            n8 = n3 + by;
            graphics.setClip(n6, n8, (int)by2, (int)by3);
            graphics.drawImage(image, n6 - n7, n8 - n9, 0);
        }
    }

    public static void a(b object) {
        if (object == null) {
            return;
        }
        int n2 = ((b)object).e();
        if (n2 < 200) {
            return;
        }
        if (((b)object).k.b == 5 || ((b)object).k.b == 1) {
            object = String.valueOf(n2);
            z.remove(object);
            A.remove(object);
        }
    }

    private static int b(byte by) {
        if (by < 0) {
            return by + 256;
        }
        return by;
    }

    public static boolean a(int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9) {
        if (n2 + n4 < 0) {
            return false;
        }
        if (n2 > n8 + 0) {
            return false;
        }
        if (n3 + n5 < 0) {
            return false;
        }
        return n3 <= n9 + 0;
    }
}

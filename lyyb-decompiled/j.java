import java.io.InputStream;
import javax.microedition.lcdui.Graphics;

public class j {
    public byte a;
    public o[] b;
    public byte[] c;
    public int d;
    public byte[][] e;
    public int f;
    public int g;
    public short h;
    public short i;
    public boolean j;
    public short k;
    public short l;
    public int m;
    public int n;
    public short o;
    public byte p;
    public byte q;
    public boolean r;
    public boolean s;
    public byte t;
    private String v;
    private byte w;
    private byte[] x;
    private byte[] y;
    public int[] u;

    public final void a() {
        this.d = 0;
        this.h = 0;
        this.i = 0;
        this.j = true;
        this.a = 0;
        this.m = -1;
        this.r = true;
        this.t = (byte)-1;
    }

    private j(String string, String string2, byte by) {
        this.a();
        this.a(string, null, -2);
    }

    public j(String string) {
        this(string, null, -2);
    }

    public j(o[] oArray) {
        this.a();
        this.b = oArray;
        int n = this.b.length;
        this.c = new byte[n];
        for (int n2 = 0; n2 < n; n2 = (int)((byte)(n2 + 1))) {
            this.c[n2] = n2;
        }
        this.f = this.b[0].a;
        this.g = this.b[0].b;
    }

    public j(int n, int n2) {
        this.a();
        this.f = n;
        this.g = n2;
    }

    public j(j j2) {
        this.a();
        this.b = j2.b;
        this.c = j2.c;
        this.d = j2.d;
        this.h = j2.h;
        this.i = j2.i;
        this.l = j2.l;
        this.j = j2.j;
        this.f = j2.f;
        this.g = j2.g;
        this.o = j2.o;
        this.e = j2.e;
    }

    public final void a(int n) {
        if (n < this.c.length) {
            this.d = (byte)n;
        }
    }

    public void b() {
        ++this.d;
        if (this.d >= this.c.length) {
            this.d = 0;
        }
    }

    public final void a(byte[] byArray) {
        this.c = byArray;
        this.d = 0;
        this.n = 0;
    }

    public final void a(int n, int n2) {
        this.h = (short)n;
        this.i = (short)n2;
    }

    private final void a(String string, String object, int n) {
        try {
            int n2;
            int n3;
            byte by;
            int n4;
            int n5;
            if (object == null) {
                object = string;
            }
            object = h.c((String)object + ".sp");
            int n6 = ((InputStream)object).read();
            this.f = (byte)((InputStream)object).read();
            this.g = (byte)((InputStream)object).read();
            this.b = new o[n6];
            o[] oArray = new o[n6];
            try {
                o o2 = o.a(string, n);
                n5 = o2.a / this.f;
                n4 = o2.b / this.g;
                by = 0;
                for (n3 = 0; n3 < n4; ++n3) {
                    for (int i = 0; i < n5; ++i) {
                        oArray[by] = new o(o2, i, n3, this.f, this.g);
                        by = (byte)(by + 1);
                    }
                }
            }
            catch (Exception exception) {
                try {
                    for (n5 = 0; n5 < n6; ++n5) {
                        StringBuffer stringBuffer = new StringBuffer(string);
                        stringBuffer.append('_');
                        if (n5 < 10) {
                            stringBuffer.append('0');
                        }
                        stringBuffer.append(n5);
                        oArray[n5] = n == -2 ? o.a(stringBuffer.toString()) : o.a(stringBuffer.toString(), n);
                    }
                }
                catch (Exception exception2) {}
            }
            for (n2 = 0; n2 < n6; ++n2) {
                n5 = ((InputStream)object).read();
                n4 = ((InputStream)object).read();
                this.b[n2] = new o(oArray[n5], n4);
            }
            n2 = ((InputStream)object).read();
            if (n2 > 0) {
                for (n5 = 0; n5 < n6; ++n5) {
                    this.b[n5].a(n2, this.f, this.g);
                }
            }
            if ((n5 = ((InputStream)object).read()) > 0) {
                this.e = new byte[n5][];
                this.o = (short)(((InputStream)object).read() * 50);
                for (n3 = 0; n3 < n5; ++n3) {
                    n4 = ((InputStream)object).read();
                    this.e[n3] = new byte[n4];
                    for (by = 0; by < n4; by = (byte)(by + 1)) {
                        this.e[n3][by] = (byte)((InputStream)object).read();
                    }
                }
            }
            for (n4 = 0; n4 < n6; ++n4) {
                by = (byte)((InputStream)object).read();
                n3 = (byte)((InputStream)object).read();
                if (by == -1 || n3 == -1) break;
                this.b[n4].a(by, n3);
            }
            ((InputStream)object).close();
            if (this.e != null) {
                this.c = this.e[0];
                return;
            }
            this.c = new byte[n6];
            for (by = 0; by < n6; by = (byte)(by + 1)) {
                this.c[by] = by;
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public final void a(Graphics graphics, int n, int n2, int n3, int n4) {
        if (!this.j) {
            return;
        }
        n2 = this.h + n2;
        n3 = this.i + n3;
        this.b[n].a(graphics, n2, n3, n4);
    }

    public final void a(Graphics graphics, int n, int n2, int n3) {
        this.a(graphics, this.c[this.d], n, n2, 3);
    }

    public void a(Graphics graphics, int n, int n2) {
        if (!this.j) {
            return;
        }
        n = this.h + n;
        n2 = this.i + n2;
        if (this.a == 1) {
            return;
        }
        if (this.v != null) {
            int n3 = this.v.length();
            int n4 = n - (this.f >> 1);
            for (int i = 0; i < n3; ++i) {
                h.a(graphics, this.v.substring(i, i + 1), n4, n2 + this.x[i], this.w, 36);
                n4 += h.a(this.w, 1) - 2;
            }
            if (this.u != null) {
                this.u[0] = m.a(this.u[0], this.u[1], false);
                graphics.setColor(h.u);
                graphics.fillRect(n - 8, n2, 16, 2);
                if (this.u[2] == 0) {
                    return;
                }
                n3 = 16 * this.u[0] / this.u[2];
                if (this.u[0] > 0 && n3 == 0) {
                    n3 = 1;
                }
                graphics.setColor(h.b);
                graphics.fillRect(n - 8, n2, n3, 2);
            }
            return;
        }
        if (this.t > 0) {
            n += h.a(-4, 5);
            n2 += h.a(-1, 2);
        }
        byte by = this.c[this.d];
        this.b[by].a(graphics, n, n2);
    }

    public static j a(String string, int n, byte by) {
        int n2 = h.a(by, string);
        int n3 = h.b(by);
        j j2 = new j(n2, n3);
        new j(n2, n3).w = by;
        j2.v = string;
        j2.x = new byte[string.length()];
        j2.y = new byte[string.length()];
        for (int i = 0; i < j2.y.length; ++i) {
            j2.x[j2.y.length - 1 - i] = (byte)(-i);
            j2.y[j2.y.length - 1 - i] = (byte)(n + i);
        }
        j2.p = (byte)-1;
        j2.a = (byte)5;
        return j2;
    }

    public void c() {
        if (this.r) {
            this.n += 50;
            if (this.t >= 0) {
                this.t = (byte)(this.t - 1);
            }
            switch (this.a) {
                case 1: 
                case 10: {
                    this.k = (short)(this.k + 1);
                    if (this.k < 16) break;
                    this.r = false;
                    return;
                }
                case 5: {
                    if (this.m == -1) {
                        if (this.u != null) {
                            this.u[0] = m.a(this.u[0], this.u[1], false);
                        }
                        boolean bl = true;
                        for (int i = 0; i < this.x.length; ++i) {
                            int n = i;
                            this.x[n] = (byte)(this.x[n] + this.y[i]);
                            if (this.x[i] >= 0) {
                                this.x[i] = 0;
                                this.y[i] = (byte)(-this.y[i] / 2);
                                if (this.y[i] == 0) continue;
                                bl = false;
                                continue;
                            }
                            int n2 = i;
                            this.y[n2] = (byte)(this.y[n2] + 1);
                            bl = false;
                        }
                        if (!bl) break;
                        this.m = 1;
                        this.n = 0;
                        return;
                    }
                    if (this.n < 400) break;
                    this.r = false;
                    return;
                }
                case 6: {
                    if (this.m == -1) {
                        this.a(this.h + this.p, this.i);
                        this.l = (short)(this.l + this.k);
                        if (this.l >= 0) {
                            this.l = 0;
                            this.k = (short)(-this.k / 2);
                            if (this.k != 0) break;
                            this.m = 1;
                            this.n = 0;
                            return;
                        }
                        this.k = (short)(this.k + 1);
                        return;
                    }
                    if (this.n < 400) break;
                    this.r = false;
                    return;
                }
                default: {
                    this.a(this.h + this.p, this.i + this.q);
                    this.l = (short)(this.l + this.k);
                    if (this.m == 0 || this.n < this.o) break;
                    this.b();
                    if (this.a == 0 && this.d == 0 && this.m > 0) {
                        --this.m;
                        if (this.m <= 0) {
                            j j2 = this;
                            this.a(j2.c.length - 1);
                            if (this.s) {
                                this.r = false;
                            }
                        }
                    }
                    this.n = 0;
                }
            }
        }
    }
}

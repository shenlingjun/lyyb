import java.io.DataInputStream;

public final class e {
    public k[] a;
    public short b;
    public boolean c = true;
    public short d = (short)-1;
    public s e;
    public boolean f = false;

    public final void a() {
        this.f = true;
        s.b = true;
    }

    public final void b() {
        this.f = false;
        if (!s.b) {
            return;
        }
        s.a();
    }

    public final void a(byte by) {
        if (by == -1 || this.a[this.b].c == by) {
            this.a[this.b].c();
        }
    }

    public final boolean c() {
        return this.b < this.d;
    }

    public final boolean d() {
        return this.b == this.a.length - 1;
    }

    public final void a(short s2) {
        this.b = s2;
        if (this.b >= this.d) {
            this.d = (short)-1;
        }
    }

    public static e a(DataInputStream dataInputStream, s s2) {
        try {
            e e2 = new e();
            new e().e = s2;
            e2.a = new k[dataInputStream.readShort()];
            for (int i = 0; i < e2.a.length; ++i) {
                e2.a[i] = k.a(dataInputStream, e2);
            }
            return e2;
        }
        catch (Exception exception) {
            return null;
        }
    }
}

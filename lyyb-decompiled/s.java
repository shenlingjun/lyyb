import java.io.DataInputStream;

public final class s {
    private e[] f;
    public boolean a = true;
    public static boolean b = false;
    static byte[] c;
    public static s[] d;
    public static byte e;
    private static byte g;

    public static void a() {
        b = false;
        if (e >= 0 && e < d.length && d[e] != null) {
            s s2 = d[e];
            for (int i = 0; i < s2.f.length; ++i) {
                if (s2.f[i] == null || !s2.f[i].f) continue;
                b = true;
                return;
            }
        }
    }

    private static final s a(DataInputStream dataInputStream) {
        try {
            s s2 = new s();
            new s().f = new e[dataInputStream.readByte()];
            for (int i = 0; i < s2.f.length; ++i) {
                s2.f[i] = e.a(dataInputStream, s2);
            }
            return s2;
        }
        catch (Exception exception) {
            return null;
        }
    }

    public static void a(int n, byte by) {
        if (c == null) {
            return;
        }
        if (n < 0 || n >= c.length) {
            return;
        }
        s.c[n] = by;
    }

    public static void b() {
        s.a((byte)-1);
    }

    public static void a(byte by) {
        if (d == null) {
            return;
        }
        if (e >= 0 && e < d.length) {
            if (d[e] != null) {
                byte by2 = by;
                s s2 = d[e];
                for (int i = 0; i < s2.f.length; ++i) {
                    if (s2.f[i] == null) continue;
                    s2.f[i].a(by2);
                    if (s2.f[i].c) continue;
                    s2.f[i] = null;
                }
                if (!s.d[s.e].a) {
                    s.d[s.e] = null;
                    e = (byte)(e + 1);
                    return;
                }
            } else {
                s.a(g, e, false);
            }
        }
    }

    private static final void a(DataInputStream dataInputStream, int n) {
        int n2 = dataInputStream.readByte();
        d = new s[n2];
        e = 0;
        for (n2 = 0; n2 < d.length; ++n2) {
            short s2 = dataInputStream.readShort();
            if (n != -1 && n2 != n) {
                dataInputStream.skip(s2);
                continue;
            }
            s.d[n2] = s.a(dataInputStream);
        }
        if (n != -1) {
            e = (byte)n;
        }
    }

    public static void a(int n, int n2, boolean bl) {
        g = (byte)n;
        try {
            DataInputStream dataInputStream = null;
            dataInputStream = n == -1 ? new DataInputStream(h.c("world.e")) : new DataInputStream(h.c("ev" + n));
            n = dataInputStream.readByte();
            if (bl) {
                c = new byte[n];
            }
            s.a(dataInputStream, n2);
            dataInputStream.close();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public static void a(int n) {
        s.a(n, -1, true);
    }

    public static void c() {
        d = null;
        e = 0;
        k.e.removeAllElements();
        System.gc();
    }
}

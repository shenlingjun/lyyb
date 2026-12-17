import java.io.DataInputStream;
import java.util.Vector;

public final class l {
    private static short[] h = new short[]{128, 176, 128, 176, 112, 128, 80, 160, 96, 240, 32, 240, 64, 112, 16, 64, 32, 176, 160, 96, 96, 64, 160, 48, 208, 64, 192, 144, -1, -1};
    public static l[] a = new l[15];
    private String i;
    private byte j;
    byte b;
    byte[] c;
    byte[] d;
    byte[] e;
    public static Vector f;
    public static Vector g;

    public static boolean a(byte by) {
        return by >= 50 && by < 80;
    }

    public static String b(byte by) {
        l l2 = l.c(by);
        if (l2 != null) {
            return l2.i;
        }
        return "";
    }

    public static int a(int n, byte by) {
        n = h[(n << 1) + by];
        return n;
    }

    public static l c(byte by) {
        try {
            return a[by & 0xFF];
        }
        catch (Exception exception) {
            return null;
        }
    }

    public static int a(int n, int n2) {
        int n3 = 0;
        int n4 = n3 = n2;
        do {
            if ((n3 += n) < 0) {
                n3 = 14;
                continue;
            }
            if (n3 < 15) continue;
            if (n4 < 0) {
                return -1;
            }
            n3 = 0;
        } while (n3 != n2 && (a[n3] == null || l.a[n3].b == 0));
        return n3;
    }

    public static void a() {
        for (int i = 0; i < 15; ++i) {
            if (a[i] == null) continue;
            l.a[i].b = 0;
        }
    }

    public static Vector d(byte by) {
        Vector<t> vector = new Vector<t>();
        l l2 = l.c(by);
        if (l2 == null) {
            return vector;
        }
        if (l2.c != null) {
            for (int i = 0; i < l2.c.length; ++i) {
                t t2 = t.a(l2.c[i]);
                if (t2 == null) continue;
                vector.addElement(t2);
            }
        }
        return vector;
    }

    public static Vector e(byte by) {
        Vector<d> vector = new Vector<d>();
        l l2 = l.c(by);
        if (l2 == null) {
            return vector;
        }
        if (l2.e != null) {
            for (int i = 0; i < l2.e.length; ++i) {
                d d2 = d.a(l2.e[i]);
                if (d2 == null || d2.a != 0) continue;
                vector.addElement(d2);
            }
        }
        return vector;
    }

    public static Vector f(byte by) {
        Vector<b> vector = new Vector<b>();
        l l2 = l.c(by);
        if (l2 == null) {
            return vector;
        }
        if (l2.d != null) {
            for (int i = 0; i < l2.d.length; ++i) {
                int n2 = l2.d[i];
                b b2 = new b(0, 0);
                new b(0, 0).p = n.a((byte)n2);
                for (n2 = 0; n2 < q.a.length; ++n2) {
                    if (q.a[n2] == null || q.a[n2].b != 2) continue;
                    b2.k = q.a[n2];
                    break;
                }
                b2.i();
                b2.a(b2.p.e, (byte)-1);
                b.a(b2);
                vector.addElement(b2);
            }
        }
        return vector;
    }

    public static l a(DataInputStream dataInputStream) {
        try {
            l l2 = new l();
            new l().j = dataInputStream.readByte();
            l2.c = g.c(dataInputStream.readByte());
            l2.d = g.d(dataInputStream.readByte());
            l2.e = d.b(dataInputStream.readByte());
            l2.i = h.a(dataInputStream);
            l.a[l2.j] = l2;
            return l2;
        }
        catch (Exception exception) {
            return null;
        }
    }
}

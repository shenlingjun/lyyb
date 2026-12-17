import java.io.DataInputStream;
import java.util.Hashtable;

public final class g {
    public static int a = 12;
    public static int b = 12;
    public byte[] c;
    public byte[] d;
    public static g[] e = new g[120];
    public byte f;
    public byte g;
    public String h = "";
    public String i = "";
    public byte j;
    public short k;
    public byte l;
    public byte m;
    public byte n;
    public byte o;
    private byte[] s;
    public byte p;
    public byte q;
    private int t;
    private static Hashtable u = new Hashtable();
    public static byte r;
    private static Hashtable v;

    public static g a(byte by) {
        g g2 = e[by];
        return g2;
    }

    public final boolean a(int n) {
        return (this.t & 1 << n) != 0;
    }

    public final boolean a() {
        return this.c != null;
    }

    public final boolean b(byte by) {
        if (this.s == null) {
            return false;
        }
        for (int i = 0; i < this.s.length; ++i) {
            if (this.s[i] != by) continue;
            return true;
        }
        return false;
    }

    public static g a(DataInputStream dataInputStream) {
        try {
            g g2 = new g();
            new g().f = dataInputStream.readByte();
            g2.g = dataInputStream.readByte();
            g2.h = h.a(dataInputStream);
            g2.i = h.a(dataInputStream);
            g2.j = dataInputStream.readByte();
            g2.q = dataInputStream.readByte();
            g2.k = dataInputStream.readShort();
            g2.l = dataInputStream.readByte();
            g2.m = dataInputStream.readByte();
            g2.n = dataInputStream.readByte();
            g2.o = dataInputStream.readByte();
            if (dataInputStream.readByte() == 0) {
                g2.s = new byte[dataInputStream.readByte()];
                dataInputStream.read(g2.s);
                g2.c = new byte[9];
                dataInputStream.read(g2.c);
            } else {
                g2.d = new byte[6];
                dataInputStream.read(g2.d);
            }
            g2.p = dataInputStream.readByte();
            g2.t = dataInputStream.readInt();
            g.e[g2.f] = g2;
            return g2;
        }
        catch (Exception exception) {
            return null;
        }
    }

    public static int a(g g2) {
        if (g2.a(18)) {
            return 2;
        }
        if (g2.a(19)) {
            return 3;
        }
        if (g2.a(20) && h.b(100) < 15) {
            return 2;
        }
        return 1;
    }

    public static byte[] c(byte by) {
        byte[] byArray = (byte[])u.get(new Byte(by));
        return byArray;
    }

    public static void b(DataInputStream dataInputStream) {
        try {
            byte by = dataInputStream.readByte();
            byte[] byArray = new byte[dataInputStream.readByte()];
            dataInputStream.read(byArray);
            u.put(new Byte(by), byArray);
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public static void a(b b2, b b3) {
        if (b2 == null || b3 == null) {
            return;
        }
        if (b2.l == null) {
            return;
        }
        t t2 = null;
        t2 = g.a(b3, (byte)23);
        if (t2 == null) {
            byte by = b.a(b2.l, 6);
            switch (by) {
                case 1: {
                    t2 = g.b(b3, (byte)4);
                    break;
                }
                case 0: {
                    t2 = g.b(b3, (byte)3);
                }
            }
        }
        b.a(b3, t2, false);
    }

    public static t a(b b2, byte by) {
        if (b2 == null) {
            return null;
        }
        for (int i = 0; i < b2.n.size(); ++i) {
            t t2 = (t)b2.n.elementAt(i);
            if (!b.a(b2, t2, (byte)5) || !t2.a.a(by)) continue;
            return t2;
        }
        return null;
    }

    public static t b(b b2, byte by) {
        if (b2 == null) {
            return null;
        }
        for (int i = 0; i < b2.n.size(); ++i) {
            t t2 = (t)b2.n.elementAt(i);
            if (t2.a() != 11 || !b.a(b2, t2, (byte)5) || t2.a.l != by) continue;
            return t2;
        }
        return null;
    }

    public static byte[] d(byte by) {
        byte[] byArray = (byte[])v.get(new Byte(by));
        return byArray;
    }

    public static void c(DataInputStream dataInputStream) {
        try {
            byte by = dataInputStream.readByte();
            byte[] byArray = new byte[dataInputStream.readByte()];
            dataInputStream.read(byArray);
            v.put(new Byte(by), byArray);
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    static {
        v = new Hashtable();
    }
}

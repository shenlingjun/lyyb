import java.io.DataInputStream;

public final class u {
    public static m a;
    private byte[] c;
    private byte d;
    private byte e;
    private static u[] f;
    private static byte[][] g;
    public static byte b;

    private static u b(byte by) {
        by = (byte)(by & 0xFF);
        u u2 = f[by];
        return u2;
    }

    public static byte a(int n, int n2, byte by) {
        try {
            return u.b((byte)u.a.T[n2][n]).c[by];
        }
        catch (Exception exception) {
            return 0;
        }
    }

    public static u a(DataInputStream dataInputStream) {
        try {
            u u2 = new u();
            new u().d = dataInputStream.readByte();
            u2.e = dataInputStream.readByte();
            if (dataInputStream.readByte() != 0) {
                u2.c = new byte[2];
                dataInputStream.read(u2.c);
            }
            u.f[u2.d & 0xFF] = u2;
            return u2;
        }
        catch (Exception exception) {
            return null;
        }
    }

    public static void b(DataInputStream dataInputStream) {
        try {
            byte by = dataInputStream.readByte();
            u.g[by] = new byte[dataInputStream.readByte()];
            dataInputStream.read(g[by]);
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public static int a(b b2, int n2, int n3) {
        return u.a(b2.p.b, n2, n3);
    }

    public static int a(byte by, int n2, int n3) {
        byte by2 = u.d(n2, n3);
        n2 = by2;
        if (by2 < 0) {
            return 1;
        }
        by = (byte)(by + 3);
        return g[n2][by];
    }

    public static byte a(byte by) {
        try {
            return g[b - 1][by + 3];
        }
        catch (Exception exception) {
            return 1;
        }
    }

    private static byte d(int n2, int n3) {
        try {
            u u2 = u.b(u.a.T[n3][n2]);
            return u2.e;
        }
        catch (Exception exception) {
            return -1;
        }
    }

    public static int a(int n2, int n3) {
        byte by = u.d(n2, n3);
        n2 = by;
        if (by < 0) {
            return 0;
        }
        return g[n2][1];
    }

    public static int b(int n2, int n3) {
        byte by = u.d(n2, n3);
        n2 = by;
        if (by < 0) {
            return 0;
        }
        return g[n2][0];
    }

    public static int c(int n2, int n3) {
        byte by = u.d(n2, n3);
        n2 = by;
        if (by < 0) {
            return 0;
        }
        return g[n2][2];
    }

    static {
        f = new u[200];
        g = new byte[40][];
    }
}

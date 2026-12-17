import java.io.DataInputStream;

public final class q {
    public static q[] a = new q[200];
    private static String[] h;
    public byte b;
    public byte c;
    public byte d;
    public String e = "";
    public byte[] f;
    public byte[] g;

    public static q a(byte by) {
        try {
            return a[by & 0xFF];
        }
        catch (Exception exception) {
            return null;
        }
    }

    public static void a(DataInputStream dataInputStream) {
        try {
            int n = dataInputStream.readByte();
            h = new String[n];
            for (int i = 0; i < n; ++i) {
                q.h[i] = dataInputStream.readUTF();
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public static q b(DataInputStream dataInputStream) {
        try {
            q q2 = new q();
            new q().c = dataInputStream.readByte();
            q2.e = h[dataInputStream.readByte()];
            q2.d = dataInputStream.readByte();
            q2.b = dataInputStream.readByte();
            if (q2.b == 0) {
                q2.f = new byte[8];
                q2.g = new byte[8];
                dataInputStream.read(q2.f);
                dataInputStream.read(q2.g);
            }
            q.a[q2.c] = q2;
            return q2;
        }
        catch (Exception exception) {
            return null;
        }
    }
}

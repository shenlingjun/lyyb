import java.io.DataInputStream;

public final class n {
    public byte a;
    public byte b;
    public byte c;
    public short d;
    public byte e;
    public byte[] f;
    public String g = "";
    private static n[] h = new n[100];
    private static byte[][] i = new byte[100][];

    public static n a(byte by) {
        n n2 = h[by];
        return n2;
    }

    public static n a(DataInputStream dataInputStream) {
        try {
            n n2 = new n();
            new n().a = dataInputStream.readByte();
            dataInputStream.readByte();
            n2.d = dataInputStream.readShort();
            n2.c = dataInputStream.readByte();
            n2.b = dataInputStream.readByte();
            n2.e = dataInputStream.readByte();
            n2.f = new byte[8];
            dataInputStream.read(n2.f);
            n2.g = h.a(dataInputStream);
            n.h[n2.a] = n2;
            return n2;
        }
        catch (Exception exception) {
            return null;
        }
    }

    public static byte[] b(byte by) {
        byte[] byArray = i[by];
        return byArray;
    }

    public static void b(DataInputStream dataInputStream) {
        try {
            byte by = dataInputStream.readByte();
            n.i[by] = new byte[8];
            dataInputStream.read(i[by]);
            return;
        }
        catch (Exception exception) {
            return;
        }
    }
}

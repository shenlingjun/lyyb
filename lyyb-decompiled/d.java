import java.io.DataInputStream;
import java.util.Hashtable;

public final class d {
    private byte d;
    public byte a;
    private String e = "";
    public String b = "";
    public static d[] c = new d[15];
    private static Hashtable f = new Hashtable();

    public final String a() {
        String string = this.b;
        if (this.a == 2) {
            string = string + f.a(116);
        }
        string = string + "\uff1a\n";
        string = string + this.e;
        return string;
    }

    public static d a(byte by) {
        d d2 = c[by];
        return d2;
    }

    public static d a(DataInputStream dataInputStream) {
        try {
            d d2 = new d();
            new d().d = dataInputStream.readByte();
            d2.b = h.a(dataInputStream);
            d2.e = h.a(dataInputStream);
            d.c[d2.d] = d2;
            return d2;
        }
        catch (Exception exception) {
            return null;
        }
    }

    public static void b() {
        for (int i = 0; i < 15; ++i) {
            if (c[i] == null) continue;
            d.c[i].a = 0;
        }
    }

    public static byte[] b(byte by) {
        byte[] byArray = (byte[])f.get(new Byte(by));
        return byArray;
    }

    public static void b(DataInputStream dataInputStream) {
        try {
            byte by = dataInputStream.readByte();
            byte[] byArray = new byte[dataInputStream.readByte()];
            dataInputStream.read(byArray);
            f.put(new Byte(by), byArray);
            return;
        }
        catch (Exception exception) {
            return;
        }
    }
}

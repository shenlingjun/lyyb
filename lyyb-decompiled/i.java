import java.io.DataInputStream;
import javax.microedition.lcdui.Image;

public final class i {
    public static byte a = (byte)24;
    public static Image[] b;
    public static byte[] c;
    private static byte[] d;
    private static int e;
    private static byte[] f;

    public static void a() {
        i.b[14] = null;
    }

    public static void b() {
        if (b[14] == null) {
            i.b[14] = i.a(14, 0, 0);
        }
    }

    public static void a(byte by) {
        switch (by) {
            case 1: {
                if (b[10] != null) break;
                i.c();
                i.b[10] = i.a(10, 0, 0);
                return;
            }
            case 2: {
                if (b[12] != null) break;
                i.c();
                i.b[12] = i.a(12, 0, 0);
                return;
            }
            case 3: {
                if (b[11] != null) break;
                i.c();
                i.b[11] = i.a(11, 0, 0);
                return;
            }
            case 4: {
                if (b[13] != null) break;
                i.c();
                i.b[13] = i.a(13, 0, 0);
            }
        }
    }

    public static void c() {
        i.b[10] = null;
        i.b[11] = null;
        i.b[12] = null;
        i.b[13] = null;
        System.gc();
    }

    public static boolean a(int n) {
        return n == 0 || n == 1 || n == 3 || n == 5 || n == 7 || n == 8 || n == 15 || n == 9;
    }

    public static void b(int n) {
        b = new Image[800];
        for (n = 0; n < 2; ++n) {
            if (n == 0) {
                i.b[0] = i.a(0, 0, 0);
                i.b[1] = i.a(1, 0, 0);
                i.b[2] = i.a(2, 0, 0);
                i.b[3] = i.a(3, 0, 0);
                i.b[4] = i.a(4, 0, 0);
                i.b[5] = i.a(5, 0, 0);
                i.b[6] = i.a(6, 0, 0);
                i.b[7] = i.a(7, 0, 0);
                i.b[8] = i.a(8, 0, 0);
                i.b[9] = i.a(9, 0, 0);
                i.b[15] = i.a(15, 0, 0);
                i.b[200] = i.a(200, 0, 0);
                i.b[201] = i.a(201, 0, 0);
                i.b[203] = i.a(203, 0, 0);
                i.b[205] = i.a(205, 0, 0);
                i.b[207] = i.a(207, 0, 0);
                i.b[208] = i.a(208, 0, 0);
                i.b[209] = i.a(209, 0, 0);
                i.b[215] = i.a(215, 0, 0);
                continue;
            }
            i.b[400] = b[0];
            i.b[415] = b[15];
            i.b[401] = i.a(401, 0, 0);
            i.b[402] = i.a(402, 0, 0);
            i.b[403] = b[3];
            i.b[404] = b[4];
            i.b[405] = b[5];
            i.b[406] = b[6];
            i.b[407] = b[7];
            i.b[408] = b[8];
            i.b[409] = i.a(409, 0, 0);
            i.b[600] = b[200];
            i.b[615] = b[215];
            i.b[601] = i.a(601, 0, 0);
            i.b[603] = b[203];
            i.b[605] = b[205];
            i.b[607] = b[207];
            i.b[608] = b[208];
            i.b[609] = i.a(609, 0, 0);
        }
    }

    private static final void a(DataInputStream dataInputStream) {
        int n = e + 8;
        int n2 = h.a(d, e);
        for (int j = 0; j < n2; ++j) {
            i.d[n + j] = dataInputStream.readByte();
        }
        dataInputStream.close();
    }

    private static Image a(int n, int n2, int n3) {
        return i.a(n + ".png", 0);
    }

    private static Image a(String string, int n) {
        try {
            System.gc();
            d = h.e(string);
            e = -1;
            int n2 = 0;
            byte[] byArray = f;
            int n3 = 8;
            while (true) {
                n2 = h.a(d, n3);
                System.arraycopy(d, n3 + 4, byArray, 0, 4);
                n3 += 8;
                if (byArray[0] == 80 && byArray[1] == 76 && byArray[2] == 84 && byArray[3] == 69 && e == -1) break;
                n3 += n2;
                n3 += 4;
            }
            e = n3 - 8;
            if (n != 0) {
                i.a(h.d(n + ".pl"));
                o.a(d);
            }
            Image image = Image.createImage((byte[])d, (int)0, (int)d.length);
            d = null;
            System.gc();
            return image;
        }
        catch (Exception exception) {
            return null;
        }
    }

    static {
        d = null;
        e = -1;
        f = new byte[4];
    }
}

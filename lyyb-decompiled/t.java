import java.util.Vector;

public final class t {
    g a;
    byte b;
    public static Vector c = new Vector();

    public static boolean a(t t2) {
        if (c.size() >= 20 || t2 == null) {
            return false;
        }
        c.addElement(t2);
        return true;
    }

    public t() {
    }

    private t(byte by, byte by2) {
        if (by < 0) {
            return;
        }
        this.a = g.a(by);
        if (by2 == -1) {
            by2 = this.a.j;
        }
        this.b = by2;
    }

    public static t a(byte by, byte by2) {
        if (by < 0) {
            return null;
        }
        return new t(by, by2);
    }

    public static t a(byte by) {
        return t.a(by, (byte)-1);
    }

    public final byte a() {
        return this.a.g;
    }

    public static int b(t t2) {
        if (t2 == null || t2.b <= 0) {
            return 1;
        }
        int n = t2.a.k / 2;
        byte by = t2.a.j;
        if (by <= 0) {
            return n;
        }
        return n * t2.b / by;
    }
}

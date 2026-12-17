import java.io.DataInputStream;
import java.io.FilterInputStream;
import java.io.InputStream;
import java.util.Vector;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;

public class f {
    public static h ak;
    public int al = ak.a();
    public int am = ak.b();
    public int an = this.al >> 1;
    public int ao = this.am >> 1;
    public static String[] ap;

    public void a() {
    }

    public void d() {
    }

    public void b() {
    }

    public void a(Graphics graphics) {
    }

    public static String[] a(String string, int n, Font font) {
        int n2;
        if (string == null || string.equals("")) {
            String[] stringArray = new String[1];
            String[] stringArray2 = stringArray;
            stringArray[0] = "";
            return stringArray2;
        }
        Vector<String> vector = new Vector<String>();
        int n3 = 0;
        int n4 = string.length();
        String string2 = null;
        do {
            n2 = n3;
            int n5 = string.indexOf(10, n2);
            block1: do {
                int n6 = n2;
                String string3 = string2;
                n2 = f.a(string, n2);
                if (n5 > -1 && n5 < n2) {
                    n2 = n5;
                }
                if (font.stringWidth(string2 = string.substring(n3, n2).trim()) <= n) continue;
                if (n6 == n3) {
                    for (n3 = string2.length() - 1; n3 > 0; --n3) {
                        String string4 = string2.substring(0, n3);
                        if (font.stringWidth(string4) > n) continue;
                        n2 = n6 + n3;
                        string2 = string4;
                        break block1;
                    }
                    break;
                }
                n2 = n6;
                string2 = string3;
                break;
            } while (n2 != n5 && n2 < n4);
            vector.addElement(string2);
        } while ((n3 = ++n2) < n4);
        Object[] objectArray = new String[vector.size()];
        vector.copyInto(objectArray);
        return objectArray;
    }

    private static final int a(String string, int n) {
        if (f.b(string.charAt(n))) {
            return n + 1;
        }
        int n2 = 0;
        while ((n2 = string.indexOf(32, n)) == 0) {
            ++n;
        }
        n2 = n2 == -1 ? string.length() : ++n2;
        ++n;
        while (n < n2) {
            if (f.b(string.charAt(n))) {
                return n;
            }
            ++n;
        }
        return n2;
    }

    private static final boolean b(int n) {
        return n >= 11904 && n < 44032 || n >= 63744 && n < 64256 || n >= 65280 && n < 65504;
    }

    public static void a(String object) {
        object = "".getClass().getResourceAsStream((String)object);
        object = new DataInputStream((InputStream)object);
        ap = new String[((DataInputStream)object).readInt()];
        int n = ap.length;
        for (int i = 0; i < n; ++i) {
            String string;
            f.ap[i] = string = ((DataInputStream)object).readUTF();
        }
        ((FilterInputStream)object).close();
    }

    public static String a(int n) {
        int n2 = n;
        n = 0;
        n = n2;
        if (n2 < ap.length) {
            String string = ap[n];
            return string;
        }
        return "?: " + n;
    }

    public static String a(int n, String[] stringArray) {
        String string = new String(f.a(n));
        for (int i = 0; i < stringArray.length; ++i) {
            string = f.a(string, "%U", stringArray[i], false);
        }
        return string;
    }

    public static String a(int n, String string) {
        return f.a(f.a(n), "%U", string, false);
    }

    private static String a(String string, String string2, String string3, boolean n) {
        n = string.indexOf(string2);
        if (n != -1) {
            string = string.substring(0, n) + string3 + string.substring(n + string2.length());
        }
        return string;
    }
}

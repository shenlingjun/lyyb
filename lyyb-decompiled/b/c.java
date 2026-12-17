package b;

import java.io.IOException;
import java.util.Hashtable;
import java.util.Vector;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class c {
    public static final Font a = Font.getFont((int)0, (int)0, (int)8);
    public static final Font b;
    private static String f;
    public static String c;
    private static String g;
    public static String d;
    public static String e;
    private static String h;

    static {
        Font.getFont((int)0, (int)4, (int)8);
        b = Font.getFont((int)0, (int)1, (int)8);
        f = "0";
        c = "1";
        g = "2";
        d = "3";
        e = "4";
        h = "5";
    }

    public static Image a(String object) {
        Image image = null;
        try {
            image = Image.createImage((String)object);
        }
        catch (IOException iOException) {
            object = iOException;
            iOException.printStackTrace();
        }
        return image;
    }

    public static Hashtable a(Vector vector, int n, int n2, int n3, int n4, String string, String string2, String string3) {
        Hashtable<String, Object> hashtable = new Hashtable<String, Object>();
        hashtable.put("c", vector);
        hashtable.put("r", new Integer(n));
        hashtable.put("q", new Integer(n2));
        hashtable.put("k", new Integer(n3));
        hashtable.put("l", new Integer(-1));
        hashtable.put("b", string);
        hashtable.put("e", string2);
        hashtable.put("f", string3);
        return hashtable;
    }

    public static Hashtable a(String string, Image image, int n, String string2, String string3, String string4, String string5, int n2) {
        Hashtable<String, Object> hashtable = new Hashtable<String, Object>();
        hashtable.put("a", "2");
        hashtable.put("b", string);
        hashtable.put("c", image);
        hashtable.put("d", new Integer(n));
        hashtable.put("e", string2);
        hashtable.put("f", string3);
        hashtable.put("h", string4);
        hashtable.put("s", string5);
        hashtable.put("l", new Integer(-1));
        return hashtable;
    }

    public static Hashtable a(String object, String string, int n, String string2, String string3, String string4, String string5, Font font, int n2, int n3, int n4, int n5, int n6, int n7, String string6) {
        object = b.c.a((String)object, string, 5, string2, string3, string4, string5, font, n2, n3, n4, e, 0);
        ((Hashtable)object).put("a", "3");
        ((Hashtable)object).put("r", new Integer(n5));
        ((Hashtable)object).put("q", new Integer(n6));
        ((Hashtable)object).put("n", new Integer(n7));
        ((Hashtable)object).put("u", string6);
        return object;
    }

    public static void a(Vector vector, int n, int n2, int n3) {
        Vector vector2 = new Vector();
        int n4 = -1;
        int n5 = n2;
        int n6 = n;
        int n7 = n3;
        n4 = 0;
        String string = c;
        Hashtable<String, Object> hashtable = new Hashtable<String, Object>();
        hashtable.put("a", "5");
        hashtable.put("h", string);
        hashtable.put("d", new Integer(0));
        hashtable.put("r", new Integer(n7));
        hashtable.put("q", new Integer(n6));
        hashtable.put("k", new Integer(n5));
        hashtable.put("l", new Integer(-1));
        vector2.addElement(hashtable);
        vector.addElement(b.c.a(vector2, n3, n, n2, -1, "n", "", ""));
    }

    public static Hashtable a(String string, String string2, int n, String string3, String string4, String string5, String string6, Font font, int n2, int n3, int n4, String string7, int n5) {
        Hashtable<String, Object> hashtable = new Hashtable<String, Object>();
        hashtable.put("a", "1");
        hashtable.put("b", string);
        hashtable.put("c", string2);
        hashtable.put("d", new Integer(n));
        hashtable.put("e", string3);
        hashtable.put("f", string4);
        hashtable.put("h", string5);
        hashtable.put("s", string6);
        hashtable.put("i", font);
        hashtable.put("j", new Integer(n2));
        hashtable.put("k", new Integer(n3));
        hashtable.put("l", new Integer(n4));
        hashtable.put("g", string7);
        hashtable.put("r", String.valueOf(n5));
        return hashtable;
    }

    public static Hashtable a(int n, String[] stringArray, String[] stringArray2, String[] stringArray3) {
        Hashtable<String, Object> hashtable = new Hashtable<String, Object>();
        hashtable.put("a", "a");
        hashtable.put("c", stringArray);
        hashtable.put("e", stringArray2);
        hashtable.put("f", stringArray3);
        hashtable.put("t", String.valueOf(0));
        hashtable.put("r", "0");
        hashtable.put("q", "0");
        hashtable.put("d", "0");
        hashtable.put("m", "0");
        return hashtable;
    }

    public static Hashtable a(String string, int n, int n2, int n3) {
        Hashtable<String, Object> hashtable = new Hashtable<String, Object>();
        int n4 = n / 3 << 1;
        int n5 = n3 * 5;
        if (n5 > n2 - n3 * 3) {
            n5 = n2 - n3 * 3;
        }
        hashtable.put("a", "b");
        hashtable.put("c", new Vector());
        hashtable.put("v", "n");
        hashtable.put("x", string);
        hashtable.put("w", "0");
        hashtable.put("r", String.valueOf(n4));
        hashtable.put("q", String.valueOf(n5));
        hashtable.put("d", String.valueOf((n - n4) / 2));
        hashtable.put("m", String.valueOf((n2 - n5) / 2 - n3 / 2));
        return hashtable;
    }

    public static void a(Hashtable hashtable, String string) {
        if (hashtable != null) {
            Vector vector = (Vector)hashtable.get("c");
            vector.addElement("# " + string);
            hashtable.put("c", vector);
        }
    }

    public static Hashtable a(int n, int n2, int n3, int n4) {
        Hashtable<String, Integer> hashtable = new Hashtable<String, Integer>();
        hashtable.put("d", new Integer(n));
        hashtable.put("m", new Integer(n2));
        hashtable.put("r", new Integer(n3));
        hashtable.put("q", new Integer(n4));
        return hashtable;
    }

    public static void a(Hashtable hashtable, String string, String string2, String string3) {
        hashtable.put("c", string);
        hashtable.put("e", string2);
        hashtable.put("f", string3);
    }

    private static int a(String string, int n, int n2) {
        if (string == f) {
            return 0;
        }
        if (string == g) {
            return n2 - n;
        }
        return (n2 - n) / 2;
    }

    public static Object[] a(Graphics graphics, Hashtable hashtable, int n, Hashtable object, int n2, int n3, int[] nArray) {
        Font font = (Font)hashtable.get("i");
        int n4 = Integer.parseInt(hashtable.get("d").toString());
        int n5 = b.c.a(hashtable.get("h").toString(), font.getHeight(), n);
        int n6 = Integer.parseInt(hashtable.get("j").toString());
        int n7 = Integer.parseInt(hashtable.get("k").toString());
        int n8 = Integer.parseInt(hashtable.get("r").toString());
        int n9 = Integer.parseInt(hashtable.get("l").toString());
        String string = hashtable.get("g").toString();
        String string2 = hashtable.get("c").toString();
        if (n8 < font.stringWidth(string2)) {
            n8 = font.stringWidth(string2) + 2;
        }
        if (object == hashtable) {
            n7 = nArray[9];
        }
        b.c.a(graphics, n7, n4 - 1, n5 - 1 + n2 + n3, n8, font.getHeight() + 2);
        graphics.setColor(n6);
        graphics.setFont(font);
        n6 = n8;
        int n10 = font.stringWidth(string2) + 2;
        object = string;
        graphics.drawString(string2, n4 + (object == d ? 0 : (object == h ? n6 - n10 : (n6 - n10) / 2)), n5 + n2 + n3, 0);
        b.c.b(graphics, n9, n4 - 1, n5 - 1 + n2 + n3, n8, font.getHeight() + 2);
        return new Object[]{hashtable.get("b") == "y" ? hashtable : null, String.valueOf(n2 + n3), String.valueOf(n), String.valueOf(n4), String.valueOf(n8)};
    }

    private static void a(Graphics graphics, int n, int n2, int n3, int n4, int n5) {
        if (n != -1) {
            graphics.setColor(n);
            graphics.fillRect(n2, n3, n4, n5);
        }
    }

    private static void b(Graphics graphics, int n, int n2, int n3, int n4, int n5) {
        if (n != -1) {
            graphics.setColor(n);
            graphics.drawRect(n2, n3, n4, n5);
        }
    }

    public static Object[] a(Graphics graphics, Hashtable hashtable, int n, int n2, Hashtable hashtable2, int n3, int n4, int n5, int n6, int[] nArray) {
        Font font = (Font)hashtable.get("i");
        int n7 = Integer.parseInt(hashtable.get("d").toString());
        n2 = b.c.a(hashtable.get("h").toString(), font.getHeight(), n2);
        int n8 = Integer.parseInt(hashtable.get("j").toString());
        int n9 = Integer.parseInt(hashtable.get("k").toString());
        int n10 = Integer.parseInt(hashtable.get("l").toString());
        int n11 = Integer.parseInt(hashtable.get("r").toString());
        int n12 = Integer.parseInt(hashtable.get("q").toString());
        String string = hashtable.get("c").toString();
        String string2 = hashtable.get("u").toString();
        if (string2 == "n" && string.length() > 0) {
            string2 = "";
            while (string2.length() < string.length()) {
                string2 = String.valueOf(string2) + "*";
            }
            string = string2;
        }
        if (hashtable2 == hashtable) {
            n9 = nArray[9];
        }
        b.c.a(graphics, n9, n7, n2 + n3 + n4, n11, n12);
        graphics.setFont(font);
        graphics.setColor(n8);
        graphics.setClip(n7, n4 + n2 + n3, n11, n12);
        graphics.drawString(string, n7 + 5, n4 + n2 + n3 + (n12 - font.getHeight()) / 2, 0);
        graphics.setClip(0, 0, n5, n6);
        b.c.b(graphics, n10, n7, n2 + n3 + n4, n11, n12);
        return new Object[]{hashtable.get("b") == "y" ? hashtable : null, String.valueOf(n3 + n4), String.valueOf(n), String.valueOf(n7), String.valueOf(n11)};
    }

    public static Object[] a(Graphics graphics, Hashtable hashtable, int n, int n2, int n3) {
        Image image = (Image)hashtable.get("c");
        int n4 = Integer.parseInt(hashtable.get("d").toString());
        int n5 = Integer.parseInt(hashtable.get("l").toString());
        int n6 = b.c.a(hashtable.get("h").toString(), image.getHeight(), n);
        graphics.drawImage(image, n4, n6 + n2 + n3, 0);
        b.c.b(graphics, n5, n4 - 1, n6 + n2 - 1, image.getWidth() + 2 + n3, image.getHeight() + 2);
        return null;
    }

    public static void b(Graphics graphics, Hashtable hashtable, int n, int n2, int n3) {
        int n4 = Integer.parseInt(hashtable.get("r").toString());
        int n5 = Integer.parseInt(hashtable.get("q").toString());
        int n6 = Integer.parseInt(hashtable.get("k").toString());
        int n7 = Integer.parseInt(hashtable.get("l").toString());
        int n8 = Integer.parseInt(hashtable.get("d").toString());
        int n9 = b.c.a(hashtable.get("h").toString(), n5, n);
        b.c.a(graphics, n6, n8, n9 + n2 + n3, n4, n5);
        b.c.b(graphics, n7, n8, n9 + n2 + n3, n4, n5);
    }

    public static void a(Graphics graphics, Hashtable hashtable, int n, int n2) {
        int n3 = Integer.parseInt(hashtable.get("r").toString());
        int n4 = Integer.parseInt(hashtable.get("k").toString());
        int n5 = Integer.parseInt(hashtable.get("l").toString());
        int n6 = Integer.parseInt(hashtable.get("q").toString());
        b.c.a(graphics, n4, 0, n + n2, n3, n6);
        b.c.b(graphics, n5, 0, n + n2, n3, n6);
    }

    public static void a(Graphics graphics, int n, int n2, int n3, int[] nArray, String string, String string2) {
        graphics.setColor(nArray[7]);
        graphics.fillRect(0, n2 - n3, n, n3);
        graphics.setFont(b);
        graphics.setColor(nArray[0]);
        if (string != null) {
            graphics.drawString(string, 5, n2 - n3 + (n3 - a.getHeight()) / 2, 0);
        }
        if (string2 != null) {
            graphics.drawString(string2, n - 5 - b.stringWidth(string2), n2 - n3 + (n3 - a.getHeight()) / 2, 0);
        }
    }

    public static void a(Graphics graphics, Hashtable hashtable, int n, int n2, int n3, int[] nArray) {
        String[] stringArray = (String[])hashtable.get("c");
        int n4 = Integer.parseInt(hashtable.get("t").toString());
        int n5 = Integer.parseInt(hashtable.get("r").toString());
        int n6 = Integer.parseInt(hashtable.get("q").toString());
        int n7 = Integer.parseInt(hashtable.get("d").toString());
        int n8 = Integer.parseInt(hashtable.get("m").toString());
        Font font = b;
        if (n5 == 0) {
            n6 = 0;
            while (n6 < stringArray.length) {
                n7 = font.stringWidth(stringArray[n6]);
                if (n7 > n5) {
                    n5 = n7;
                }
                ++n6;
            }
            n6 = n3 * stringArray.length + 6;
            n7 = (n - (n5 += 20)) / 2;
            n8 = (n2 - n6) / 2;
            hashtable.put("r", String.valueOf(n5));
            hashtable.put("q", String.valueOf(n6));
            hashtable.put("d", String.valueOf(n7));
            hashtable.put("m", String.valueOf(n8));
        }
        graphics.setColor(nArray[6]);
        graphics.fillRect(n7, n8, n5, n6);
        graphics.setColor(nArray[0]);
        graphics.fillRect(n7 + 2, n8 + 2, n5 - 4, n6 - 4);
        graphics.setFont(font);
        n6 = 0;
        while (n6 < stringArray.length) {
            if (n4 == n6) {
                graphics.setColor(nArray[9]);
                graphics.fillRect(n7 + 2, n8 + 2 + n3 * n6, n5 - 5, n3 + 1);
                graphics.setColor(nArray[5]);
                graphics.drawRect(n7 + 2, n8 + 2 + n3 * n6, n5 - 5, n3 + 1);
            }
            graphics.setColor(nArray[1]);
            graphics.drawString(stringArray[n6], (n - font.stringWidth(stringArray[n6])) / 2, n8 + 3 + (n3 - font.getHeight()) / 2 + n3 * n6, 0);
            ++n6;
        }
    }

    public static void a(Graphics graphics, Hashtable hashtable, int n, int[] nArray, Vector vector) {
        int n2 = Integer.parseInt(hashtable.get("r").toString());
        int n3 = Integer.parseInt(hashtable.get("q").toString());
        int n4 = Integer.parseInt(hashtable.get("d").toString());
        int n5 = Integer.parseInt(hashtable.get("m").toString());
        int n6 = Integer.parseInt(hashtable.get("w").toString());
        String string = hashtable.get("v").toString();
        String string2 = hashtable.get("x").toString();
        graphics.setColor(nArray[7]);
        graphics.fillRect(n4, n5, n2, n3);
        graphics.setColor(nArray[6]);
        graphics.drawLine(n4 + 1, n5 - 1, n4 + 1 + n2, n5 - 1);
        graphics.drawLine(n4 + 2, n5 - 2, n4 + 2 + n2, n5 - 2);
        graphics.drawLine(n4 + 3, n5 - 3, n4 + 2 + n2, n5 - 3);
        graphics.drawLine(n4 + n2, n5 - 1, n4 + n2, n5 + n3 - 1);
        graphics.drawLine(n4 + n2 + 1, n5 - 2, n4 + n2 + 1, n5 + n3 - 2);
        graphics.drawLine(n4 + n2 + 2, n5 - 3, n4 + n2 + 2, n5 + n3 - 3);
        graphics.setColor(nArray[0]);
        graphics.fillRect(n4 + 1, n5 + 1, n2 - 2, n3 - 2);
        graphics.setColor(nArray[1]);
        int n7 = 0;
        graphics.setClip(n4 + 2, n5 + 2, n2 - 4, n3 - 4);
        int n8 = 0;
        while (n8 < vector.size()) {
            graphics.drawString(vector.elementAt(n8).toString(), n4 + 3, n6 + n7 + n5 + 3, 0);
            n7 += n;
            ++n8;
        }
        graphics.setClip(n4, n5, n2, n3 + 15);
        if (string == "n") {
            graphics.setColor(nArray[6]);
            graphics.fillRect(n4, n5 + n3 - 15, n2, 15);
            graphics.clipRect(n4 + 1, n5 + n3 - 15 + 1, n2 - 2, 13);
            graphics.setColor(nArray[8]);
            graphics.fillRect(n4 + 1, n5 + n3 - 15 + 1, n2 - 2, 13);
            graphics.setColor(nArray[6]);
            n8 = (int)(System.currentTimeMillis() % (long)((n2 - 4) * 10)) / 10;
            graphics.fillRect(n8 + n4 + 1, n5 + n3 - 15 + 2, 5, 11);
            graphics.fillRect(n8 + n4 + 8, n5 + n3 - 15 + 2, 5, 11);
            graphics.fillRect(n8 + n4 + 16, n5 + n3 - 15 + 2, 5, 11);
            return;
        }
        if (string2 == "y") {
            if (n7 + n6 > n3 - 5) {
                --n6;
            }
            if (n7 + n6 < n3) {
                n6 = n3 - 5;
                b.c.a(500L);
            }
            hashtable.put("w", String.valueOf(n6));
        }
    }

    public static void a(long l) {
        try {
            Thread.sleep(l);
            return;
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.printStackTrace();
            return;
        }
    }

    public static String a(String string, Hashtable hashtable) {
        if ((string = hashtable.get(string)) == null) {
            return "";
        }
        return string;
    }
}

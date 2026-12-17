package b;

import b.b;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.lcdui.Item;
import javax.microedition.lcdui.TextField;
import javax.microedition.midlet.MIDlet;

public final class a
extends Canvas
implements Runnable,
CommandListener {
    private MIDlet b;
    private static a c = null;
    private static Display d;
    private static Displayable e;
    private static boolean f;
    private static boolean g;
    private static String h;
    private int i;
    private int j;
    private int k;
    private int l;
    private Hashtable m;
    private Vector n;
    private Hashtable o;
    private String p = "";
    private int q = 0;
    private static byte r;
    private c.a s;
    private c.a t;
    private static boolean u;
    private int v = 0;
    private int w = 0;
    private int x = 0;
    private int y = 0;
    private int z = 0;
    private byte A;
    private static String B;
    private static String C;
    private static String D;
    private static String E;
    private static String F;
    private static boolean G;
    private Hashtable H = null;
    private static String I;
    private String J = null;
    public static byte a;
    private String[] K = new String[]{"lk_status", "lk_value"};
    private static byte L;
    private static boolean M;
    private String N = "";
    private static Font O;
    private static byte P;
    private int Q = 0;
    private Hashtable R = null;
    private Vector S;
    private Vector T;
    private byte U = 0;
    private int V = 0;
    private long W = 50L;
    private static int X;
    private long Y = 0L;
    private Form Z;
    private Command aa;
    private Command ab;
    private TextField ac = null;
    private boolean ad = false;
    private static Image ae;
    private static String af;
    private static String ag;
    private static String ah;
    private static String ai;
    private static String aj;
    private static String ak;
    private static String al;
    private static String am;
    private static String an;
    private static String ao;
    private static String ap;
    private static String aq;
    private static String ar;
    private static String as;
    private static String at;
    private static String au;
    private static String av;
    private static String aw;
    private static String ax;
    private static String ay;
    private static String az;
    private static String aA;
    private static String aB;
    private static String aC;
    private static String aD;
    private static String aE;
    private static String aF;
    private static String aG;
    private static String aH;
    private static String aI;
    private static String aJ;
    private static String aK;
    private static String aL;
    private static String aM;
    private static String aN;
    private static String aO;
    private static int[] aP;

    private a(MIDlet object, String object2, String stringArray, int n, int n2, int n3, int n4, String string) {
        this.setFullScreenMode(g);
        this.b = object;
        h = object2;
        this.k = n;
        this.l = n2;
        if (this.k == 0) {
            this.k = this.getWidth();
        }
        if (this.l == 0) {
            this.l = this.getHeight();
        }
        this.i = n3;
        this.j = n4;
        I = string;
        object = this;
        object2 = object;
        b.b.b();
        stringArray = b.b.a(object2.b, h);
        B = stringArray[0];
        C = stringArray[1];
        if (stringArray[4] != null && stringArray[4].toLowerCase().equals("false")) {
            u = false;
        }
        b.b.a(object2.b);
        F = b.b.d;
        E = b.b.c;
        object2 = object;
        b.b.a();
        if (b.b.a != 0) {
            object2.i = b.b.a;
        }
        if (b.b.b != 0) {
            object2.j = b.b.b;
        }
        ((a)object).o = new Hashtable();
        ae = Image.createImage((int)16, (int)16);
        ((a)object).z = O.getHeight();
        object2 = b.b.a(b.a.a("comTxt", ((a)object).H), ",");
        ((a)object).aa = new Command(object2[0], 4, 0);
        ((a)object).ab = new Command(object2[1], 2, 1);
        ((a)object).N = b.a.b("/t.lk");
        ((a)object).N = b.b.a(((a)object).N, "${v}", "2.0.5");
        c.a.a = ((a)object).K;
        object2 = I;
        if (object2.equals("")) {
            object2 = "/lkt/sns/g.do";
        }
        b.a.a("isjumpcp", ((a)object).H).toLowerCase().equals("y");
        object2 = super.a((String)object2);
        ((a)object).s = b.a.b((String)object2, "");
        r = 1;
    }

    private static String a(String string, Hashtable hashtable) {
        if ((string = hashtable.get(string)) == null) {
            return "";
        }
        return string;
    }

    private static void a() {
        f = false;
        X = 0;
        d.setCurrent(e);
    }

    protected final void paint(Graphics graphics) {
        graphics.setClip(0, 0, this.k, this.l);
        graphics.setFont(O);
        int n = this.m == null ? -1 : Integer.parseInt(this.m.get(ag).toString());
        if (n == -1) {
            n = aP[0];
        }
        graphics.setColor(n);
        graphics.fillRect(0, 0, this.k, this.l);
        this.v = 0;
        if (this.n != null) {
            if (this.S == null || this.U == 4) {
                this.S = new Vector();
                this.T = new Vector();
                this.U = (byte)5;
            }
            for (int i = 0; i < this.n.size(); ++i) {
                this.a(graphics, (Hashtable)this.n.elementAt(i), i);
            }
            if (this.R != null && "select".equals(this.R.get(ao)) && "1".equals(this.R.get(aK))) {
                this.a(graphics, this.R);
            }
            long l = Long.parseLong(this.m.get(aB).toString());
            long l2 = Long.parseLong(this.m.get(aA).toString()) * 1000L;
            if (l > 0L && l2 > 0L && System.currentTimeMillis() - l >= l2) {
                r = 1;
                this.m.put(aB, "0");
            }
        }
        this.x = this.v;
        if (this.U == 5) {
            this.U = (byte)-1;
        }
        if (r != 0 && !this.s.a().startsWith("file://")) {
            int n2 = this.k / 2;
            graphics.setClip(this.k - n2 >> 1, this.l - 10 >> 1, n2, 10);
            graphics.setColor(0xFFFFFF);
            graphics.fillRect(this.k - n2 >> 1, this.l - 10 >> 1, n2 - 1, 9);
            graphics.setColor(394086);
            graphics.drawRect(this.k - n2 >> 1, this.l - 10 >> 1, n2 - 1, 9);
            graphics.setClip((this.k - n2 >> 1) + 2, (this.l - 10 >> 1) + 2, n2 - 4, 6);
            graphics.fillRect((this.k - n2 >> 1) + this.Q, (this.l - 10 >> 1) + 2, n2 / 4, 6);
            this.Q += 2;
            if (this.Q >= n2) {
                this.Q = 0;
            }
        }
        graphics.setClip(0, 0, this.k, this.l);
        if (this.J != null && !this.J.equals("")) {
            graphics.setColor(aP[5]);
            graphics.fillRect((this.k - O.stringWidth(this.J)) / 2 - 6, (this.l - this.z) / 2 - 2, O.stringWidth(this.J) + 12, this.z + 4);
            graphics.setColor(aP[1]);
            graphics.drawRect((this.k - O.stringWidth(this.J)) / 2 - 6, (this.l - this.z) / 2 - 2, O.stringWidth(this.J) + 12, this.z + 4);
            graphics.setColor(aP[0]);
            graphics.drawString(this.J, (this.k - O.stringWidth(this.J)) / 2, (this.l - this.z) / 2, 0);
        }
        graphics.setColor(aP[7]);
        graphics.fillRect(0, this.l - (this.z + 2), this.k, this.z + 2);
        graphics.setColor(aP[0]);
        String[] stringArray = b.b.a(b.a.a("leftTxt", this.H), ",");
        graphics.drawString(stringArray[a], 5, this.l - (this.z + 2) + (this.z + 2 - O.getHeight() >> 2), 0);
        graphics.drawString(this.m == null ? "" : this.m.get(aE).toString(), this.k - 5 - O.stringWidth(this.m == null ? "" : this.m.get(aE).toString()), this.l - (this.z + 2) + (this.z + 2 - O.getHeight() >> 2), 0);
        if (this.x > this.l - (this.z + 2)) {
            graphics.setColor(aP[5]);
            int n3 = -1 * this.y * (this.l - (this.z + 2) - 25) / (this.x - (this.l - (this.z + 2) - 25));
            if (this.x + this.y <= this.l) {
                n3 = this.l - (this.z + 2) - 25;
            }
            graphics.fillRect(this.k - 3, n3, 3, 25);
        }
    }

    private void a(Graphics graphics, Hashtable hashtable, int n) {
        int n2 = b.a.a(this.l, Integer.parseInt(hashtable.get(ai).toString()));
        int n3 = Integer.parseInt(hashtable.get(ag).toString());
        Vector vector = (Vector)hashtable.get(aj);
        graphics.setClip(0, this.v + this.y > 0 ? this.v + this.y : 0, this.k, this.v + n2 + this.y <= this.l ? n2 : this.l - this.v + this.z - this.y);
        int n4 = this.v;
        if (n3 != -1) {
            graphics.setColor(n3);
            graphics.fillRect(0, this.y + this.v, this.k, n2);
        }
        if (vector != null) {
            for (n3 = 0; n3 < vector.size(); ++n3) {
                Object object = (Hashtable)vector.elementAt(n3);
                int n5 = n3;
                int n6 = n;
                Hashtable hashtable2 = hashtable;
                Hashtable hashtable3 = object;
                Graphics graphics2 = graphics;
                object = this;
                int n7 = b.a.a(((a)object).l, Integer.parseInt(hashtable3.get(ai).toString()));
                int n8 = Integer.parseInt(hashtable3.get(ag).toString());
                int n9 = Integer.parseInt(hashtable3.get(am).toString());
                if (((a)object).v + ((a)object).y + n7 >= 0 && ((a)object).v + ((a)object).y <= ((a)object).l) {
                    graphics2.setClip(0, ((a)object).v + ((a)object).y > 0 ? ((a)object).v + ((a)object).y : 0, ((a)object).k, ((a)object).v + n7 + ((a)object).y <= ((a)object).l ? n7 : ((a)object).l - ((a)object).v + ((a)object).z - ((a)object).y);
                    Vector vector2 = (Vector)hashtable3.get(aj);
                    int n10 = ((a)object).v;
                    if (n8 != -1) {
                        graphics2.setColor(n8);
                        graphics2.fillRect(0, ((a)object).v + ((a)object).y, ((a)object).k, n7);
                    }
                    if (n9 != -1) {
                        graphics2.setColor(n9);
                        graphics2.drawRect(0, ((a)object).v + ((a)object).y, ((a)object).k - 1, n7 - 1);
                    }
                    ((a)object).w = 0;
                    if (vector2 != null) {
                        for (n8 = 0; n8 < vector2.size(); ++n8) {
                            Object object2 = (Hashtable)vector2.elementAt(n8);
                            Object object3 = ((Hashtable)object2).get(ao).toString();
                            if (((String)object3).equals("image")) {
                                int n11 = n8;
                                int n12 = n5;
                                Hashtable hashtable4 = hashtable2;
                                Hashtable hashtable5 = hashtable3;
                                Hashtable hashtable6 = object2;
                                object3 = graphics2;
                                object2 = object;
                                int n13 = b.a.a(((a)object2).k, Integer.parseInt(hashtable6.get(ah).toString()));
                                int n14 = b.a.a(((a)object2).l, Integer.parseInt(hashtable6.get(ai).toString()));
                                String string = hashtable6.get(az).toString();
                                int n15 = Integer.parseInt(hashtable6.get(an).toString());
                                if (n13 < (string = ((a)object2).o.get(string) == null ? ae : (Image)((a)object2).o.get(string)).getWidth()) {
                                    n13 = string.getWidth() + 2;
                                }
                                if (n14 < string.getHeight()) {
                                    n14 = string.getHeight() + 2;
                                }
                                int n16 = 0;
                                if (((a)object2).k - ((a)object2).w >= n13 || string.getWidth() > ((a)object2).k) {
                                    n15 = ((a)object2).w + b.a.a(n15, string.getWidth(), n13);
                                    n16 = ((a)object2).y + ((a)object2).v;
                                    object3.drawImage((Image)string, n15, n16, 0);
                                    ((a)object2).w += n13;
                                    int n17 = b.a.a(((a)object2).l, Integer.parseInt(hashtable5.get(ai).toString()));
                                    if (n14 <= n17) continue;
                                    hashtable5.put(ai, String.valueOf(n14));
                                    continue;
                                }
                                if (r == 1 || r == 2) continue;
                                Hashtable hashtable7 = b.a.b(hashtable5);
                                hashtable7.put(aj, new Vector());
                                Vector vector3 = (Vector)hashtable7.get(aj);
                                object3 = b.a.b(hashtable6);
                                vector3.addElement(object3);
                                b.a.a(vector3, (Vector)hashtable5.get(aj), n11);
                                b.a.a(hashtable7, (Vector)hashtable4.get(aj), n12);
                                continue;
                            }
                            if (((String)object3).equals("hidden")) continue;
                            super.a(graphics2, (Hashtable)object2, hashtable3, hashtable2, n6, n5, n8);
                        }
                    }
                    if (((a)object).v - n10 > n7) {
                        hashtable3.put(ai, String.valueOf(((a)object).v - n10));
                    }
                }
                ((a)object).v += n7;
            }
        }
        if (this.v - n4 > n2) {
            hashtable.put(ai, String.valueOf(this.v - n4));
            return;
        }
        this.v = n4 + n2;
    }

    private void a(Graphics graphics, Hashtable hashtable, Hashtable hashtable2, Hashtable hashtable3, int n, int n2, int n3) {
        String string = hashtable.get(ao).toString();
        Object object = hashtable.get(at).toString();
        if (string.equals("submit") || string.equals("input")) {
            object = hashtable.get(ap).toString();
        } else if (string.equals("select")) {
            object = " " + b.b.b(hashtable.get(aG).toString(), Integer.parseInt(hashtable.get(aH).toString()) + 1) + "\u2193";
        }
        int n4 = Integer.parseInt(hashtable.get(au).toString());
        if (n4 == -1) {
            n4 = 0;
        }
        int n5 = Integer.parseInt(hashtable.get(ag).toString());
        int n6 = Integer.parseInt(hashtable.get(am).toString());
        int n7 = b.a.a(this.k, Integer.parseInt(hashtable.get(ah).toString()));
        int n8 = b.a.a(this.l, Integer.parseInt(hashtable.get(ai).toString()));
        int n9 = Integer.parseInt(hashtable.get(an).toString());
        int n10 = Integer.parseInt(hashtable.get(av).toString());
        int n11 = Integer.parseInt(hashtable.get(aw).toString());
        if (O.stringWidth((String)object) > n7) {
            n7 = O.stringWidth((String)object);
        }
        if (this.z > n8 && ((String)object).length() > 0) {
            n8 = this.z;
        }
        graphics.setClip(this.w, this.v + this.y > 0 ? this.v + this.y : 0, n7, this.v + n8 + this.y <= this.l ? n8 : this.l - this.v + this.z - this.y);
        int n12 = this.k - this.w;
        if (string.equals("input") && n7 > n12) {
            n7 = n12;
        }
        if ((n12 >= O.stringWidth((String)object) || !string.equals("label") && n12 > this.k >> 1) && ((String)object).indexOf("\n") == -1) {
            n9 = this.w + b.a.a(n9, O.stringWidth((String)object), n7);
            int n13 = this.v + this.y;
            int n14 = O.stringWidth((String)object);
            if (n14 > n12) {
                n14 = n12;
                n7 = n12;
            }
            n12 -= n14;
            if (this.R == hashtable) {
                n5 = aP[9];
                if (O.stringWidth((String)object) > n14) {
                    if (n11 == 0) {
                        if (--n10 + O.stringWidth((String)object) < n12 + n14 - 10) {
                            n11 = 1;
                        }
                    } else if (++n10 > 10) {
                        n11 = 0;
                    }
                    hashtable.put(av, String.valueOf(n10));
                    hashtable.put(aw, String.valueOf(n11));
                }
            } else {
                hashtable.put(av, String.valueOf(0));
                hashtable.put(aw, String.valueOf(0));
            }
            n11 = Integer.parseInt(hashtable.get(ax).toString());
            if (n5 != -1) {
                graphics.setColor(n5);
                graphics.fillRect(n11 == 0 && !"input".equals(string) && !"select".equals(string) && !"radio".equals(string) && !"checkbox".equals(string) ? n9 : this.w, this.v + this.y, n11 == 0 && !"input".equals(string) && !"select".equals(string) && !"radio".equals(string) && !"checkbox".equals(string) ? n14 : n7, n8);
            }
            if (n6 != -1) {
                graphics.setColor(n6);
                graphics.drawRect(n11 == 0 && !"input".equals(string) && !"select".equals(string) ? n9 : this.w, this.v + this.y, n11 == 0 && !"input".equals(string) && !"select".equals(string) ? n14 - 1 : n7 - 1, n8 - 1);
            }
            graphics.setColor(n4);
            if (string.equals("input") && Integer.parseInt(hashtable.get(as).toString()) == 2 && !"".equals(object)) {
                object = "******";
            }
            graphics.drawString((String)object, n10 + n9 + (string.equals("input") ? 2 : 0), n13 + (this.z - O.getHeight() >> 1), 0);
            if (string.equals("radio")) {
                graphics.setColor(aP[6]);
                int n15 = n10 + n9 + 7 - 2;
                int n16 = n13 + 7 - 1;
                graphics.drawArc(n15 - 5, n16 - 5, 10, 10, 0, 360);
                graphics.drawArc(n15 - 4, n16 - 4, 8, 8, 0, 360);
                if ("checked".equals(hashtable.get(aL))) {
                    graphics.fillArc(n15 - 1, n16 - 1, 4, 4, 0, 360);
                }
            }
            if (string.equals("checkbox")) {
                graphics.setColor(aP[6]);
                graphics.fillRect(n10 + n9 + 2, n13 + 2, 11, 12);
                graphics.setColor(aP[0]);
                graphics.fillRect(n10 + n9 + 3, n13 + 3, 9, 9);
                if ("checked".equals(hashtable.get(aL))) {
                    graphics.setColor(aP[6]);
                    graphics.fillRect(n10 + n9 + 6, n13 + 6, 3, 3);
                }
            }
            if (string.equals("a")) {
                graphics.drawLine(n9, n13 + (this.z - O.getHeight() >> 1) + O.getHeight() - 1, n9 + n14, n13 + (this.z - O.getHeight() >> 1) + O.getHeight() - 1);
            }
            if (this.w + n7 > this.k) {
                n7 = this.k - n12;
            }
            this.w += n7;
            hashtable.put(ah, String.valueOf(n7));
            hashtable.put(ai, String.valueOf(n8));
            int n17 = b.a.a(this.l, Integer.parseInt(hashtable2.get(ai).toString()));
            if (n8 > n17) {
                hashtable2.put(ai, String.valueOf(n8));
            }
            if (!string.equals("label")) {
                this.a(hashtable, n9, n13, n7, n8, n);
            }
            return;
        }
        if (r == 1 || r == 2) {
            return;
        }
        String string2 = "";
        if (string.equals("label")) {
            Object var15_21 = null;
            string2 = b.b.a((String)object, O, n12)[0];
        }
        String[] stringArray = b.b.a(((String)object).substring(string2.length(), ((String)object).length()), O, n7);
        Hashtable hashtable4 = b.a.b(hashtable2);
        hashtable4.put(aj, new Vector());
        Vector vector = (Vector)hashtable4.get(aj);
        for (int i = 0; i < stringArray.length; ++i) {
            object = b.a.b(hashtable);
            ((Hashtable)object).put(at, stringArray[i]);
            vector.addElement(object);
        }
        b.a.a(vector, (Vector)hashtable2.get(aj), n3);
        b.a.a(hashtable4, (Vector)hashtable3.get(aj), n2);
        if (!"".equals(string2)) {
            Hashtable hashtable5 = b.a.b(hashtable);
            hashtable5.put(at, string2);
            ((Vector)hashtable2.get(aj)).addElement(hashtable5);
        }
    }

    private void a(Graphics graphics, Hashtable hashtable) {
        if (hashtable == null || "".equals(hashtable.get(aG))) {
            return;
        }
        String[] stringArray = b.b.a(hashtable.get(aG).toString(), ",");
        if (stringArray != null || stringArray.length > 0) {
            int n;
            int n2 = Integer.parseInt(hashtable.get(aH).toString());
            if (n2 > stringArray.length - 1) {
                n2 = 0;
            }
            if (n2 < 0) {
                n2 = stringArray.length - 1;
            }
            hashtable.put(aH, String.valueOf(n2));
            int n3 = 0;
            int n4 = stringArray.length * this.z;
            for (n = 0; n < stringArray.length; ++n) {
                if (n3 >= O.stringWidth(stringArray[n])) continue;
                n3 = O.stringWidth(stringArray[n]);
            }
            graphics.setClip((this.k - (n3 += 10)) / 2, (this.l - n4) / 2, n3 + 1, n4 + 2);
            graphics.setColor(aP[0]);
            graphics.fillRect((this.k - n3) / 2, (this.l - n4) / 2, n3, n4 + 1);
            graphics.setColor(aP[6]);
            graphics.drawRect((this.k - n3) / 2, (this.l - n4) / 2, n3, n4 + 1);
            for (n = 0; n < stringArray.length; ++n) {
                if (n == n2) {
                    graphics.setColor(aP[9]);
                    graphics.fillRect((this.k - n3) / 2 + 1, (this.l - n4) / 2 + n * this.z + 1, n3 - 1, this.z);
                }
                graphics.setColor(aP[1]);
                graphics.drawString(stringArray[n], (this.k - n3) / 2 + 5, (this.l - n4) / 2 + n * this.z, 0);
            }
        }
    }

    private void a(Hashtable hashtable, int n, int n2, int n3, int n4, int n5) {
        if (this.S == null) {
            return;
        }
        if (this.U == 5 && hashtable != null) {
            this.S.addElement(hashtable);
            int n6 = n;
            int n7 = n2;
            n2 = n4;
            n = n3;
            int n8 = n7;
            int n9 = n6;
            Hashtable<String, Integer> hashtable2 = new Hashtable<String, Integer>();
            hashtable2.put(aC, new Integer(n9));
            hashtable2.put(aD, new Integer(n8));
            hashtable2.put(ah, new Integer(n));
            hashtable2.put(ai, new Integer(n2));
            this.T.addElement(hashtable2);
            return;
        }
        if (this.R == null && this.S != null && this.S.size() > 0) {
            this.R = (Hashtable)this.S.elementAt(0);
        }
        if (hashtable != null && this.R == hashtable) {
            this.q = n5;
            if (this.V == 6 && n2 + n4 > 0 + this.l) {
                this.y += 0 + this.l - (n2 + n4);
            }
        }
        if (System.currentTimeMillis() < this.W) {
            return;
        }
        if (this.R != null && this.a(this.R) == null) {
            this.R = null;
            this.U = (byte)4;
        }
        if (this.U == 6) {
            this.V = 6;
            int[] nArray = this.a(this.R);
            if (nArray == null || this.S != null && nArray != null && nArray[4] == this.S.size() - 1) {
                if (this.x + this.y > this.l - this.z) {
                    this.y -= this.z;
                }
            } else {
                this.R = (Hashtable)this.S.elementAt(nArray[4] + 1);
            }
            if (nArray != null && nArray[1] + nArray[3] > this.l - this.z) {
                this.y -= this.z;
            }
            this.U = (byte)4;
        }
        if (this.U == 7) {
            this.V = 7;
            int[] nArray = this.a(this.R);
            if (nArray == null || nArray[4] == 0) {
                if (this.y < 0) {
                    this.y += this.z;
                }
                if (this.y > 0) {
                    this.y = 0;
                }
            } else {
                this.R = (Hashtable)this.S.elementAt(nArray[4] - 1);
            }
            if (nArray != null && nArray[1] < 0) {
                this.y += this.z;
            }
            this.U = (byte)4;
        }
        if (this.R == null || this.R != hashtable) {
            return;
        }
        if (this.U == 3) {
            Object object = hashtable.get(ao).toString();
            if (((String)object).equals("select")) {
                hashtable.put(aK, "1");
                this.U = (byte)4;
                X = 0;
                return;
            }
            if (((String)object).equals("radio") || ((String)object).equals("checkbox")) {
                object = (Hashtable)this.n.elementAt(this.q);
                if (object != null) {
                    b.a.a((Hashtable)object, hashtable);
                }
                this.U = (byte)4;
                X = 0;
                return;
            }
            if (((String)object).equals("a")) {
                this.A = (byte)2;
            }
            if (((String)object).equals("submit")) {
                this.A = (byte)3;
            }
            if (((String)object).equals("input")) {
                this.A = 1;
                X = 0;
            }
            this.U = (byte)4;
        }
    }

    private int[] a(Hashtable hashtable) {
        int[] nArray = null;
        if (this.S != null) {
            for (int i = 0; i < this.S.size(); ++i) {
                if (this.S.elementAt(i) != hashtable) continue;
                nArray = new int[5];
                hashtable = (Hashtable)this.T.elementAt(i);
                nArray[0] = Integer.parseInt(hashtable.get(aC).toString());
                nArray[1] = Integer.parseInt(hashtable.get(aD).toString());
                nArray[2] = Integer.parseInt(hashtable.get(ah).toString());
                nArray[3] = Integer.parseInt(hashtable.get(ai).toString());
                nArray[4] = i;
                break;
            }
        }
        return nArray;
    }

    protected final void pointerReleased(int n, int n2) {
        int n3;
        int n4;
        if (r != 0) {
            return;
        }
        if (this.R != null && "select".equals(this.R.get(ao)) && "1".equals(this.R.get(aK))) {
            this.R.put(aH, String.valueOf(Integer.parseInt(this.R.get(aH).toString()) + 1));
            return;
        }
        if (n2 >= this.l - (this.z + 2)) {
            if (n <= this.k / 4) {
                b.a.a();
                return;
            }
            if (n >= this.k / 4 * 3) {
                this.a(this.m == null ? "" : this.m.get(aF).toString(), "");
            }
            return;
        }
        int n5 = n2;
        n2 = n;
        a a2 = this;
        if (a2.T != null) {
            for (int i = 0; i < a2.T.size(); ++i) {
                Hashtable hashtable = (Hashtable)a2.T.elementAt(i);
                int n6 = Integer.parseInt(hashtable.get(aC).toString());
                int n7 = Integer.parseInt(hashtable.get(aD).toString());
                int n8 = Integer.parseInt(hashtable.get(ah).toString());
                int n9 = Integer.parseInt(hashtable.get(ai).toString());
                if (n2 < n6 || n2 > n6 + n8 || n5 < n7 || n5 > n7 + n9) continue;
                n4 = i;
                break;
            }
        } else {
            n4 = n3 = -1;
        }
        if (n4 >= 0) {
            this.R = (Hashtable)this.S.elementAt(n3);
            this.U = (byte)3;
        }
    }

    public final void keyPressed(int n) {
        try {
            X = this.getGameAction(n);
        }
        catch (Exception exception) {}
        if ((n == -6 || n == -21 || n == 21 || n == this.i && this.i != 0) && X != 6 && X != 1 && X != 2 && X != 5) {
            X = 9;
        }
        if ((n == -7 || n == -22 || n == 22 || n == this.j && this.j != 0) && X != 6 && X != 1 && X != 2 && X != 5) {
            X = 10;
        }
        this.Y = System.currentTimeMillis();
        this.a(X);
    }

    protected final void keyReleased(int n) {
        X = 0;
    }

    private void a(int n) {
        if (this.A != 0 || r != 0 || n == 0) {
            return;
        }
        if (this.J != null) {
            this.J = null;
            return;
        }
        if (this.R != null && "select".equals(this.R.get(ao)) && "1".equals(this.R.get(aK))) {
            switch (n) {
                case 9: 
                case 10: {
                    this.R.put(aK, "0");
                    break;
                }
                case 6: {
                    this.R.put(aH, String.valueOf(Integer.parseInt(this.R.get(aH).toString()) + 1));
                    break;
                }
                case 1: {
                    this.R.put(aH, String.valueOf(Integer.parseInt(this.R.get(aH).toString()) - 1));
                    break;
                }
                case 8: {
                    if (!"0".equals(this.R.get(aI))) {
                        this.A = (byte)2;
                    }
                    this.R.put(aK, "0");
                }
            }
            X = 0;
            return;
        }
        switch (n) {
            case 9: {
                b.a.a();
                return;
            }
            case 10: {
                this.a(this.m == null ? "" : this.m.get(aF).toString(), "");
                return;
            }
            case 5: 
            case 6: {
                this.U = (byte)6;
                this.a(null, 0, 0, 0, 0, -1);
                return;
            }
            case 1: 
            case 2: {
                this.U = (byte)7;
                this.a(null, 0, 0, 0, 0, -1);
                return;
            }
            case 8: {
                this.U = (byte)3;
            }
        }
    }

    private static Hashtable b(Hashtable hashtable) {
        if (hashtable == null) {
            return null;
        }
        Hashtable hashtable2 = new Hashtable();
        Enumeration enumeration = hashtable.keys();
        while (enumeration.hasMoreElements()) {
            String string = (String)enumeration.nextElement();
            hashtable2.put(string, hashtable.get(string));
        }
        return hashtable2;
    }

    private static void a(Vector vector, Vector vector2, int n) {
        vector2.removeElementAt(n);
        while (vector2.size() > n) {
            vector.addElement(vector2.elementAt(n));
            vector2.removeElementAt(n);
        }
    }

    private static void a(Hashtable hashtable, Vector vector, int n) {
        if (hashtable == null || vector == null) {
            return;
        }
        vector.insertElementAt(hashtable, n + 1);
    }

    private void a(String string, String string2) {
        if (string == null || string.equals("")) {
            return;
        }
        if (string.startsWith("action://")) {
            if ("onclick".equals(string = string.substring(9, string.length()))) {
                this.U = (byte)3;
                return;
            }
        } else {
            string = this.a(string);
            this.t = this.s;
            this.s = b.a.b(string, string2);
            r = 1;
            this.A = 0;
        }
    }

    public final void run() {
        Hashtable hashtable;
        Object object;
        Object object2;
        Object object3;
        this.J = null;
        r = (byte)2;
        if (M && this.s != null && this.s.a().startsWith("http://")) {
            this.t = this.s;
            this.s = b.a.b("file://m.lk", "");
            M = false;
        }
        if (((String)(object3 = this.s.a())).startsWith("file://")) {
            object3 = b.a.b(((String)object3).substring(6, ((String)object3).length()));
            object3 = b.b.a(this.N, "${b}", (String)object3);
        } else {
            object3 = this.b(0);
        }
        String string = object3;
        object3 = this;
        Object object4 = ((a)object3).o.keys();
        while (object4.hasMoreElements()) {
            object2 = (String)object4.nextElement();
            if (object2 == null || ((String)object2).indexOf("sns_") > 0) continue;
            ((a)object3).o.remove(object2);
        }
        try {
            object2 = new a.a(string);
            for (int i = 0; i < ((a.a)object2).a(); ++i) {
                Cloneable cloneable;
                object4 = (a.b)((a.a)object2).a(i);
                String string2 = ((a.b)object4).b(af);
                if (string2.equals(aM)) {
                    object = object4;
                    hashtable = new Hashtable<String, String>();
                    hashtable.put(ag, String.valueOf(b.a.c(b.a.a((a.b)object, ag))));
                    hashtable.put(aA, String.valueOf(b.a.b((a.b)object, aA)));
                    hashtable.put(aB, String.valueOf(0));
                    hashtable.put(aE, b.a.a((a.b)object, aE));
                    hashtable.put(aF, b.a.a((a.b)object, aF));
                    ((a)object3).m = hashtable;
                    ((a)object3).n = new Vector();
                    continue;
                }
                if (string2.equals(aN)) {
                    object = object4;
                    hashtable = new Hashtable();
                    hashtable.put(ag, String.valueOf(b.a.c(b.a.a((a.b)object, ag))));
                    hashtable.put(ai, String.valueOf(b.a.b((a.b)object, ai)));
                    hashtable.put(aj, new Vector());
                    hashtable.put(ak, b.a.a((a.b)object, ak));
                    hashtable.put(al, String.valueOf(b.a.b((a.b)object, al)));
                    cloneable = hashtable;
                    ((a)object3).n.addElement(cloneable);
                    continue;
                }
                if (string2.equals(aO)) {
                    object = object4;
                    hashtable = new Hashtable<String, String>();
                    hashtable.put(ag, String.valueOf(b.a.c(b.a.a((a.b)object, ag))));
                    hashtable.put(am, String.valueOf(b.a.c(b.a.a((a.b)object, am))));
                    hashtable.put(ai, String.valueOf(b.a.b((a.b)object, ai)));
                    hashtable.put(aj, new Vector());
                    cloneable = hashtable;
                    ((Vector)((Hashtable)((a)object3).n.elementAt(((a)object3).n.size() - 1)).get(aj)).addElement(cloneable);
                    continue;
                }
                cloneable = (Vector)((Hashtable)((a)object3).n.elementAt(((a)object3).n.size() - 1)).get(aj);
                cloneable = (Vector)((Hashtable)((Vector)cloneable).elementAt(((Vector)cloneable).size() - 1)).get(aj);
                if (string2.equals("input")) {
                    object = b.a.a((a.b)object4);
                    ((Vector)cloneable).addElement(object);
                }
                if (string2.equals("label")) {
                    object = b.a.b((a.b)object4);
                    ((Vector)cloneable).addElement(object);
                }
                if (string2.equals("hidden")) {
                    object = object4;
                    hashtable = new Hashtable<String, String>();
                    hashtable.put(ao, "hidden");
                    hashtable.put(aq, b.a.a((a.b)object, aq));
                    hashtable.put(ap, b.a.a((a.b)object, ap));
                    object = hashtable;
                    ((Vector)cloneable).addElement(object);
                }
                if (string2.equals("submit")) {
                    object = object4;
                    hashtable = b.a.b((a.b)object);
                    hashtable.put(ao, "submit");
                    hashtable.put(ap, b.a.a((a.b)object, ap));
                    hashtable.put(aq, b.a.a((a.b)object, aq));
                    hashtable.put(ag, String.valueOf(aP[5]));
                    hashtable.put(am, String.valueOf(aP[1]));
                    object = hashtable;
                    ((Vector)cloneable).addElement(object);
                }
                if (string2.equals("a")) {
                    object = object4;
                    hashtable = b.a.b((a.b)object);
                    hashtable.put(ao, "a");
                    hashtable.put(aq, aq);
                    hashtable.put(al, String.valueOf(b.a.b((a.b)object, al)));
                    hashtable.put(ay, b.a.a((a.b)object, ay));
                    if (Integer.parseInt(hashtable.get(au).toString()) == -1) {
                        hashtable.put(au, String.valueOf(aP[6]));
                    }
                    object = hashtable;
                    ((Vector)cloneable).addElement(object);
                }
                if (string2.equals("image")) {
                    object = object4;
                    hashtable = new Hashtable();
                    hashtable.put(ao, "image");
                    hashtable.put(az, b.a.a((a.b)object, az));
                    hashtable.put(ah, String.valueOf(b.a.b((a.b)object, ah)));
                    hashtable.put(ai, String.valueOf(b.a.b((a.b)object, ai)));
                    hashtable.put(an, String.valueOf(b.a.b((a.b)object, an)));
                    object = hashtable;
                    if (!((Hashtable)object).get(az).equals("") && ((a)object3).o.get(((Hashtable)object).get(az)) == null) {
                        ((a)object3).o.put(((Hashtable)object).get(az), ae);
                    }
                    ((Vector)cloneable).addElement(object);
                }
                if (string2.equals("select")) {
                    object = object4;
                    hashtable = b.a.a((a.b)object);
                    hashtable.put(ao, "select");
                    hashtable.put(aG, b.a.a((a.b)object, aG));
                    hashtable.put(aJ, b.a.a((a.b)object, aJ));
                    hashtable.put(aH, String.valueOf(b.a.b((a.b)object, aH)));
                    hashtable.put(al, String.valueOf(b.a.b((a.b)object, al)));
                    hashtable.put(aI, String.valueOf(b.a.b((a.b)object, aI)));
                    hashtable.put(aK, "0");
                    object = hashtable;
                    ((Vector)cloneable).addElement(object);
                }
                if (string2.equals("radio")) {
                    object = b.a.c((a.b)object4);
                    ((Vector)cloneable).addElement(object);
                }
                if (!string2.equals("checkbox")) continue;
                object = object4;
                object = b.a.c((a.b)object);
                ((Hashtable)object).put(ao, "checkbox");
                ((Vector)cloneable).addElement(object);
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
            r = 0;
        }
        this.b();
        object = this;
        hashtable = ((a)object).s.a();
        if (hashtable != null && "file://q.lk".equals(hashtable)) {
            ((a)object).m.put(aE, "\u4e0b\u8f7d\u6e38\u620f");
            ((a)object).m.put(aF, "action://onclick");
        }
        this.Q = 0;
        this.y = 0;
        r = 0;
        this.U = (byte)4;
        if (this.m != null) {
            this.m.put(aB, String.valueOf(System.currentTimeMillis()));
        }
        b.a.a(150L);
        this.U = (byte)4;
    }

    private static Vector a(Hashtable cloneable, Hashtable hashtable) {
        Vector<String> vector = new Vector<String>();
        cloneable = (Vector)((Hashtable)cloneable).get(aj);
        for (int i = 0; i < ((Vector)cloneable).size(); ++i) {
            Vector vector2 = (Vector)((Hashtable)((Vector)cloneable).elementAt(i)).get(aj);
            for (int j = 0; j < vector2.size(); ++j) {
                Hashtable hashtable2 = (Hashtable)vector2.elementAt(j);
                String string = hashtable2.get(ao).toString();
                if (string.equals("input")) {
                    if (hashtable2.get(aq).equals("")) continue;
                    vector.addElement(hashtable2.get(aq).toString() + "=" + hashtable2.get(ap).toString());
                    continue;
                }
                if (string.equals("hidden")) {
                    if (hashtable2.get(aq).equals("")) continue;
                    vector.addElement(hashtable2.get(aq).toString() + "=" + hashtable2.get(ap).toString());
                    continue;
                }
                if (string.equals("radio")) {
                    if (!hashtable2.get(aq).equals("") && "checked".equals(hashtable2.get(aL))) {
                        vector.addElement(hashtable2.get(aq).toString() + "=" + hashtable2.get(ap).toString());
                    }
                    if (hashtable == null || !"radio".equals(hashtable.get(ao)) || !hashtable2.get(aq).equals(hashtable.get(aq))) continue;
                    if (hashtable == hashtable2) {
                        hashtable2.put(aL, "checked");
                        continue;
                    }
                    hashtable2.put(aL, "");
                    continue;
                }
                if (string.equals("checkbox")) {
                    if (!hashtable2.get(aq).equals("") && "checked".equals(hashtable2.get(aL))) {
                        vector.addElement(hashtable2.get(aq).toString() + "=" + hashtable2.get(ap).toString());
                    }
                    if (hashtable == null || !"checkbox".equals(hashtable.get(ao)) || !hashtable2.get(aq).equals(hashtable.get(aq)) || hashtable != hashtable2) continue;
                    if ("checked".equals(hashtable2.get(aL))) {
                        hashtable2.put(aL, "");
                        continue;
                    }
                    hashtable2.put(aL, "checked");
                    continue;
                }
                if (!string.equals("select") || hashtable2.get(aq).equals("")) continue;
                int n = Integer.parseInt(hashtable2.get(aH).toString());
                String[] stringArray = b.b.a(hashtable2.get(aJ).toString(), ",");
                String string2 = "";
                try {
                    string2 = stringArray[n];
                }
                catch (Exception exception) {}
                vector.addElement(hashtable2.get(aq).toString() + "=" + string2);
            }
        }
        return vector;
    }

    private String a(String string) {
        if (string.startsWith("file://") || string.startsWith("http://")) {
            return string;
        }
        return this.p + string;
    }

    private static c.a b(String string, String string2) {
        Hashtable<String, String> hashtable = new Hashtable<String, String>();
        hashtable.put("Content-Type", "application/x-www-form-urlencoded");
        string2 = string2 == null || string2.equals("") ? string2 + "ver=2.0.5" : string2 + "&ver=2.0.5";
        if (string2.indexOf("lid=") == -1) {
            string2 = string2 + "&lid=" + B;
        }
        if (string2.indexOf("pwd=") == -1) {
            string2 = string2 + "&pwd=" + C;
        }
        if (string2.indexOf("key=") == -1) {
            string2 = string2 + "&key=" + D;
        }
        if (string2.indexOf("gc=") == -1) {
            string2 = string2 + "&gc=" + h;
        }
        if (string2.indexOf("ls=") == -1) {
            string2 = string2 + "&ls=" + L;
        }
        if (string2.indexOf("cp=") == -1) {
            string2 = string2 + "&cp=" + E;
        }
        if (string2.indexOf("ua=") == -1) {
            string2 = string2 + "&ua=" + F;
        }
        return new c.a(string, "POST", string2, hashtable);
    }

    private static void a(MIDlet mIDlet, String string, String string2) {
        if (string == null || string.equals("")) {
            return;
        }
        if (string2 != null && !"".equals(string2)) {
            string = string.indexOf("?") > 0 ? string + "&" + string2 : string + "?" + string2;
        }
        try {
            if (mIDlet.platformRequest(string)) {
                mIDlet.notifyDestroyed();
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    private void b() {
        Enumeration enumeration = this.o.keys();
        while (enumeration.hasMoreElements()) {
            Object object;
            String string = (String)enumeration.nextElement();
            if (this.o.get(string) != ae) continue;
            if (string.startsWith("file://")) {
                object = b.a.d(string.substring(6, string.length()));
                if (object == null) continue;
                this.o.put(string, object);
                continue;
            }
            object = null;
            object = b.a.b(this.a(string), "");
            try {
                String string2 = (object = c.a.a((c.a)object, u, "")).get("contType").toString();
                if (string2 == null || string2.indexOf("image") == -1) continue;
                byte[] byArray = (byte[])object.get("data");
                object = byArray;
                object = Image.createImage((byte[])byArray, (int)0, (int)((Image)object).length);
                this.o.put(string, object);
            }
            catch (Exception exception) {}
        }
    }

    private static String a(Vector vector, String string) {
        String string2 = "";
        if (vector != null) {
            for (int i = 0; i < vector.size(); ++i) {
                if (!vector.elementAt(i).toString().startsWith(string + "=")) continue;
                string2 = vector.elementAt(i).toString().substring(vector.elementAt(i).toString().indexOf("=") + 1, vector.elementAt(i).toString().length());
                break;
            }
        }
        return string2;
    }

    /*
     * Loose catch block
     */
    private String b(int n) {
        Hashtable hashtable;
        Object object;
        String string;
        String string2;
        String string3;
        String string4;
        block28: {
            FilterInputStream filterInputStream;
            ByteArrayInputStream byteArrayInputStream;
            block27: {
                string4 = "";
                string3 = "";
                string2 = "";
                string = "";
                object = this.s;
                hashtable = null;
                byteArrayInputStream = null;
                filterInputStream = null;
                hashtable = c.a.a((c.a)object, u, "");
                try {
                    string3 = hashtable.get("respCode").toString();
                    string4 = hashtable.get("contType").toString();
                }
                catch (Exception exception) {}
                if (string4 != null && string4.indexOf("audio/midi") < 0 && n < 2) {
                    this.b(++n);
                }
                if ((byte[])hashtable.get("data") == null) break block27;
                byteArrayInputStream = new ByteArrayInputStream((byte[])hashtable.get("data"));
                filterInputStream = new DataInputStream(byteArrayInputStream);
                string = ((DataInputStream)filterInputStream).readUTF();
            }
            try {
                filterInputStream.close();
            }
            catch (Exception exception) {}
            try {
                byteArrayInputStream.close();
            }
            catch (Exception exception) {}
            break block28;
            catch (Exception exception) {
                try {
                    if (n < 2) {
                        u = !u;
                        this.b(++n);
                    }
                    string2 = exception.toString();
                }
                catch (Throwable throwable) {
                    try {
                        filterInputStream.close();
                    }
                    catch (Exception exception2) {}
                    try {
                        byteArrayInputStream.close();
                    }
                    catch (Exception exception3) {}
                    throw throwable;
                }
                try {
                    filterInputStream.close();
                }
                catch (Exception exception4) {}
                try {
                    byteArrayInputStream.close();
                }
                catch (Exception exception5) {}
            }
        }
        try {
            object = hashtable.get(this.K[0]).toString();
            if (object != null && !((String)object).equals("")) {
                if (((String)object).equals(String.valueOf(1))) {
                    String[] stringArray = b.b.a(hashtable.get(this.K[1]).toString(), ":");
                    B = stringArray[0];
                    C = stringArray[1];
                    D = stringArray[2];
                    b.b.a(B, C, u);
                    L = 1;
                } else if (((String)object).equals(String.valueOf(2))) {
                    D = "";
                }
            }
        }
        catch (Exception exception) {}
        if (string == null || string.length() < 10) {
            string = b.b.a(b.a.b("/e.lk"), "${e}", "respCode=" + string3 + ",contentType=" + string4 + ",errMsg=" + string2);
            string = b.b.a(this.N, "${b}", string);
        }
        return string;
    }

    private static String b(String object) {
        object = new DataInputStream("".getClass().getResourceAsStream((String)object));
        String string = null;
        try {
            string = ((DataInputStream)object).readUTF();
            ((FilterInputStream)object).close();
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
        return string;
    }

    public final void commandAction(Command command, Displayable displayable) {
        if (displayable != this.Z) {
            return;
        }
        if (command == this.aa) {
            if (this.R != null) {
                this.R.put(ap, this.ac.getString());
            }
            this.ad = false;
            return;
        }
        this.ad = false;
    }

    /*
     * Unable to fully structure code
     */
    public static void a(MIDlet var0, Displayable var1_1, String var2_2, String var3_4, String var4_8, int var5_12, int var6_14, int var7_16, int var8_17) {
        v0 = var0;
        v1 = var5_12;
        v2 = var6_14;
        var8_18 = "file://i.lk";
        var7_16 = -7;
        var6_14 = -6;
        var5_12 = v2;
        var4_9 = v1;
        var0 = var4_8;
        var0 = v0;
        b.a.d = Display.getDisplay((MIDlet)v0);
        b.a.e = var1_1;
        if (b.a.I == null || !var8_18.equals(b.a.I)) {
            b.a.c = null;
        }
        if (b.a.c == null) {
            b.a.c = new a((MIDlet)var0, (String)var2_2, var3_4, var4_9, var5_12, var6_14, var7_16, var8_18);
        }
        b.a.f = true;
        if (!b.a.a("isjumpcp", b.a.c.H).toLowerCase().equals("y")) {
            if (b.a.a("isjumpcp_q", b.a.c.H).toLowerCase().equals("y")) {
                // empty if block
            }
        } else {
            b.a.a((MIDlet)var0, b.a.a("cpurl", b.a.c.H), null);
            return;
        }
        b.a.d.setCurrent((Displayable)b.a.c);
        while (b.a.f && b.a.G) {
            block35: {
                block36: {
                    block34: {
                        var0 = b.a.c;
                        if (b.a.r != 1) break block34;
                        new Thread((Runnable)var0).start();
                        break block35;
                    }
                    switch (var0.A) {
                        case 1: {
                            var7_16 = Integer.parseInt(var0.R.get(b.a.as).toString());
                            var6_15 = var0.ab;
                            var5_13 = var0.aa;
                            var4_10 = Integer.parseInt(var0.R.get(b.a.ar).toString());
                            var3_4 = "";
                            var2_2 = var0.R.get(b.a.ap).toString();
                            var1_1 = var0;
                            var8_18 = new Form("\u8f93\u5165");
                            var9_19 = 0;
                            switch (var7_16) {
                                case 0: 
                                case 2: {
                                    var9_19 = 0;
                                    break;
                                }
                                case 1: {
                                    var9_19 = 5;
                                    break;
                                }
                                case 3: {
                                    var9_19 = 3;
                                }
                            }
                            var1_1.ac = new TextField(var3_4, (String)var2_2, var4_10, var9_19);
                            var8_18.append((Item)var1_1.ac);
                            var8_18.addCommand(var5_13);
                            var8_18.addCommand(var6_15);
                            var8_18.setCommandListener((CommandListener)var1_1);
                            var0.Z = var8_18;
                            super.a((Displayable)var0.Z);
                            ** GOTO lbl114
                        }
                        case 3: {
                            var1_1 = (Hashtable)var0.n.elementAt(var0.q);
                            if (var1_1 != null) {
                                var2_2 = var1_1.get(b.a.ak).toString();
                                var3_5 = Integer.parseInt(var1_1.get(b.a.al).toString());
                                if (!var2_2.equals("")) {
                                    var1_1 = b.a.a((Hashtable)var1_1, null);
                                    var4_11 = new StringBuffer();
                                    for (var5_12 = 0; var5_12 < var1_1.size(); ++var5_12) {
                                        if (var5_12 == 0 && var2_2.indexOf("?") == -1) {
                                            var4_11.append(var1_1.elementAt(var5_12).toString());
                                            continue;
                                        }
                                        var4_11.append("&" + var1_1.elementAt(var5_12).toString());
                                    }
                                    switch (var3_5) {
                                        case 0: {
                                            super.a((String)var2_2, var4_11.toString());
                                            break;
                                        }
                                        case 1: {
                                            var2_2 = var2_2.indexOf("?") > 0 ? (String)var2_2 + "&" + var4_11.toString() : (String)var2_2 + "?" + var4_11.toString();
                                            b.a.a(var0.b, (String)var2_2, null);
                                            var0.A = 0;
                                            break;
                                        }
                                        case 2: {
                                            if (!var2_2.equals("sendsms")) break;
                                            var2_2 = var1_1;
                                            var1_1 = var0;
                                            var3_6 = b.a.a((Vector)var2_2, "shortcode");
                                            var2_2 = b.a.a((Vector)var2_2, "content");
                                            var2_3 = b.b.c(var3_6, (String)var2_2);
                                            var3_6 = "\u77ed\u4fe1\u53d1\u9001";
                                            var1_1.J = var2_3 != false ? var3_6 + "\u6210\u529f" : var3_6 + "\u5931\u8d25";
                                        }
                                    }
                                }
                            }
                            var0.A = 0;
                            break;
                        }
                        case 2: {
                            var2_2 = var0.R.get(b.a.ay).toString();
                            var3_7 = Integer.parseInt(var0.R.get(b.a.al).toString());
                            if (var2_2.equals("")) ** GOTO lbl114
                            switch (var3_7) {
                                case 0: {
                                    super.a((String)var2_2, "");
                                    break block36;
                                }
                                case 1: {
                                    b.a.a(var0.b, (String)var2_2, "_gc=" + b.a.h + "&_cp=" + b.a.E + "&_ua=" + b.a.F);
                                    ** GOTO lbl114
                                }
                                case 2: {
                                    if (var2_2.equals("rest")) {
                                        b.a.r = 1;
                                    } else if (var2_2.equals("back") && var0.t != null) {
                                        var0.s = var0.t;
                                        b.a.r = 1;
                                    }
lbl114:
                                    // 7 sources

                                    var0.A = 0;
                                }
                            }
                        }
                    }
                }
                if (System.currentTimeMillis() - var0.Y > 132L) {
                    var0.Y = System.currentTimeMillis();
                    super.a(b.a.X);
                }
                var0.repaint();
                var0.serviceRepaints();
            }
            b.a.a(33L);
        }
    }

    private void a(Displayable displayable) {
        this.ad = true;
        d.setCurrent(displayable);
        while (this.ad) {
            b.a.a(60L);
        }
        c.setFullScreenMode(true);
        d.setCurrent((Displayable)c);
    }

    private void c() {
        String[] stringArray;
        this.H = new Hashtable();
        try {
            stringArray = null;
            String[] stringArray2 = b.b.a(b.b.a("/si.ini"), "\r\n");
            if (stringArray2 != null && stringArray2.length > 0) {
                for (int i = 0; i < stringArray2.length; ++i) {
                    int n;
                    String string = stringArray2[i];
                    if (string == null || string.equals("") || (n = string.indexOf("=")) < 0) continue;
                    this.H.put(string.substring(0, n), string.substring(n + 1, string.length()));
                }
            }
        }
        catch (Exception exception) {}
        if (!b.a.a("key1", this.H).equals("")) {
            this.p = b.b.b("lakoo", b.a.a("key1", this.H));
            this.H.remove("key1");
        }
        aP = new int[10];
        if (!b.a.a("colors", this.H).equals("")) {
            stringArray = b.b.a(b.a.a("colors", this.H), ",");
            if (stringArray.length == 10) {
                for (int i = 0; i < stringArray.length; ++i) {
                    b.a.aP[i] = Integer.parseInt(stringArray[i]);
                }
            }
            this.H.remove("colors");
        }
    }

    private static Hashtable a(a.b b2) {
        Hashtable hashtable = b.a.b(b2);
        hashtable.put(ao, "input");
        hashtable.put(ap, b.a.a(b2, ap));
        hashtable.put(aq, b.a.a(b2, aq));
        int n = b.a.b(b2, ah);
        if (n == 0) {
            n = -100;
        }
        hashtable.put(ah, String.valueOf(n));
        hashtable.put(ai, String.valueOf(O.getHeight()));
        n = b.a.b(b2, ar);
        if (n == 0) {
            n = 60;
        }
        hashtable.put(ar, String.valueOf(n));
        hashtable.put(as, String.valueOf(b.a.b(b2, as)));
        hashtable.put(am, String.valueOf(aP[1]));
        return hashtable;
    }

    private static Hashtable b(a.b b2) {
        Hashtable<String, String> hashtable = new Hashtable<String, String>();
        hashtable.put(ao, "label");
        hashtable.put(at, b.a.a(b2, at));
        hashtable.put(au, String.valueOf(b.a.c(b.a.a(b2, au))));
        hashtable.put(ag, String.valueOf(b.a.c(b.a.a(b2, ag))));
        hashtable.put(am, String.valueOf(b.a.c(b.a.a(b2, am))));
        hashtable.put(ah, String.valueOf(b.a.b(b2, ah)));
        hashtable.put(ai, String.valueOf(b.a.b(b2, ai)));
        hashtable.put(an, String.valueOf(b.a.b(b2, an)));
        hashtable.put(av, String.valueOf(0));
        hashtable.put(aw, String.valueOf(0));
        hashtable.put(ax, String.valueOf(b.a.b(b2, ax)));
        return hashtable;
    }

    private static Hashtable c(a.b b2) {
        Hashtable hashtable = b.a.a(b2);
        hashtable.put(ao, "radio");
        hashtable.put(ah, String.valueOf(O.getHeight()));
        hashtable.put(aL, b.a.a(b2, aL));
        return hashtable;
    }

    private static String a(a.b b2, String string) {
        String string2 = "";
        try {
            string2 = b2.a(string).toString();
        }
        catch (Exception exception) {}
        return string2;
    }

    private static int b(a.b b2, String string) {
        int n = 0;
        try {
            n = Integer.parseInt(b2.a(string).toString());
        }
        catch (Exception exception) {}
        return n;
    }

    private static int c(String string) {
        int n = -1;
        try {
            int n2 = Integer.parseInt(string);
            n = aP[n2];
        }
        catch (Exception exception) {}
        return n;
    }

    private static int a(int n, int n2, int n3) {
        if (n == 0) {
            return 0;
        }
        if (n == 2) {
            return n3 - n2;
        }
        return n3 - n2 >> 1;
    }

    private static int a(int n, int n2) {
        int n3 = n2;
        if (n2 < 0) {
            n3 = -n2 * n / 100;
        }
        return n3;
    }

    private static void a(long l) {
        try {
            Thread.sleep(l);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }

    private static Image d(String string) {
        Image image = null;
        try {
            image = Image.createImage((String)string);
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
        return image;
    }

    static {
        f = false;
        g = true;
        u = true;
        B = "";
        C = "";
        D = "";
        E = "0";
        F = "";
        G = true;
        I = "";
        a = 0;
        L = 0;
        M = true;
        O = Font.getFont((int)0, (int)0, (int)8);
        P = 0;
        X = 0;
        ae = null;
        af = "component";
        ag = "background-color";
        ah = "width";
        ai = "height";
        aj = "body";
        ak = "action";
        al = "target";
        am = "bordercolor";
        an = "align";
        ao = "type";
        ap = "value";
        aq = "name";
        ar = "maxlength";
        as = "format";
        at = "text";
        au = "color";
        av = "moveX";
        aw = "aspect";
        ax = "borderwidth";
        ay = "href";
        az = "src";
        aA = "refresh-count";
        aB = "st";
        aC = "sx";
        aD = "sy";
        aE = "rt";
        aF = "rturl";
        aG = "texts";
        aH = "vid";
        aI = "onchange";
        aJ = "values";
        aK = "status";
        aL = "checked";
        aM = "header";
        aN = "form";
        aO = "p";
        aP = null;
    }
}

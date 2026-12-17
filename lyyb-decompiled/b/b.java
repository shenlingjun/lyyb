package b;

import b.c;
import c.a;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import javax.microedition.io.Connector;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.lcdui.TextBox;
import javax.microedition.midlet.MIDlet;
import javax.microedition.rms.RecordStore;
import javax.microedition.rms.RecordStoreException;
import javax.microedition.rms.RecordStoreNotOpenException;
import javax.wireless.messaging.Message;
import javax.wireless.messaging.MessageConnection;
import javax.wireless.messaging.TextMessage;

public final class b
extends Canvas
implements Runnable,
CommandListener {
    private boolean e = false;
    private static b f = null;
    private static MIDlet g = null;
    private static boolean h = true;
    private boolean i = true;
    private boolean j = false;
    public static int a;
    public static int b;
    private static int k;
    private static int l;
    private Image m = null;
    private Image n = null;
    private Image o = null;
    private static int p;
    private int q = 0;
    private int r = 0;
    private int[] s;
    private Vector t = null;
    private Hashtable u = new Hashtable();
    private Hashtable v = new Hashtable();
    private String w;
    private Hashtable x = null;
    private Vector y;
    private Vector z;
    private byte A = 0;
    private long B = 0L;
    private boolean C = false;
    private int D = 0;
    private static Hashtable E;
    private String F = "a";
    private String G = "b";
    private String H = "c";
    private String I = "d";
    private String J = "e";
    private String K = "f";
    private String L = "g";
    private static Hashtable M;
    private static Hashtable N;
    private static Hashtable O;
    private static Hashtable P;
    private static Hashtable Q;
    private static String R;
    private static String S;
    private boolean T = false;
    private TextBox U;
    private Command V;
    private Command W;
    private Command X;
    private byte Y = 0;
    private static String Z;
    private String aa = "1";
    private String ab = "0";
    private int ac = 0;
    private String ad = "";
    private int ae;
    public static String c;
    public static String d;
    private static boolean af;
    private static String ag;
    private String ah = "";
    private String ai = "";
    private static String aj;
    private static String ak;
    private static String[] al;
    private static String[] am;
    private static Hashtable an;
    private int ao = 0;
    private static String ap;
    private static Hashtable aq;
    private Hashtable ar = new Hashtable();
    private Hashtable as = new Hashtable();
    private static Hashtable at;
    private static int au;
    private String av = "";
    private String aw = "";
    private String ax = "";
    private String ay = "";
    private String az = "";
    private String aA = "";
    private String aB = "";
    private String aC = "";
    private int aD;
    private int aE = 0;
    private int aF = 0;
    private int aG = 0;
    private int aH = 0;
    private static long aI;
    private static String aJ;
    private static int aK;
    private static String aL;
    private static String aM;
    private static byte aN;
    private static byte aO;
    private static byte aP;
    private static boolean aQ;
    private static String[] aR;
    private static String[] aS;
    private static String aT;
    private static int aU;
    private static String aV;
    private static String aW;
    private int aX = 1;
    private String aY = "";
    private String aZ = "";
    private static String ba;
    private String bb = "";
    private String[] bc = null;
    private String[] bd = null;
    private String[] be = null;
    private int bf = -1;
    private byte bg = 1;
    private byte bh = (byte)2;
    private byte bi = (byte)3;
    private static String bj;
    private static String bk;
    private static String bl;
    private static String bm;
    private static String bn;
    private static String bo;
    private static String bp;
    private static Hashtable bq;
    private static int br;
    private static boolean bs;
    private static char[] bt;
    private static boolean bu;
    private static boolean bv;
    private static String bw;

    private b(MIDlet objectArray, String string, int n, int n2, int n3, int n4, int n5) {
        this.setFullScreenMode(h);
        g = objectArray;
        this.w = string;
        a = 0;
        b = 0;
        k = 0;
        l = 0;
        this.ae = n5;
        if (k == 0) {
            k = this.getWidth();
        }
        if (l == 0) {
            l = this.getHeight();
        }
        b.b.s();
        this.c();
        try {
            if (!bs) {
                this.k();
                objectArray = b.b.n();
                if (M != null) {
                    M.put("c", objectArray[0]);
                }
                if (N != null) {
                    N.put("c", objectArray[1]);
                }
                if (a == 0 || a == 0) {
                    b.b.a();
                }
            }
        }
        catch (Exception exception) {}
        try {
            if (ap == null || ap.length() < 10) {
                ap = new String(b.b.a(5, null, "gil_api_private"));
            }
        }
        catch (Exception exception) {}
        try {
            if (ap == null || ap.length() < 10) {
                ap = System.currentTimeMillis() + "n" + Runtime.getRuntime().freeMemory();
                objectArray = ap.getBytes();
                b.b.a(5, (byte[])objectArray, "gil_api_private");
            }
        }
        catch (Exception exception) {}
        if (M != null && M.get("c").toString().length() > 0) {
            this.i = false;
        }
    }

    private void c() {
        Object object;
        this.aF = 0;
        this.Y = 0;
        this.j = false;
        R = "";
        S = "";
        b.b.a(g);
        if (!b.c.a("sids", an).equals("") && !b.c.a("neetcon", an).equals("")) {
            try {
                object = b.b.a(b.b.b("lakoo", b.c.a("neetcon", an)), ",");
                if (object != null && ((String[])object).length > 0) {
                    for (int i = 0; i < ((String[])object).length; ++i) {
                        if (!bo.startsWith(object[i]) && !bo.startsWith("+" + object[i])) continue;
                        an.put("sids", "");
                    }
                }
            }
            catch (Exception exception) {}
        }
        if (((String)(object = b.c.a("keyp", an))).equals("")) {
            aN = aP;
        }
        String[] stringArray = null;
        if (b.c.a("payVer", an).equals("")) {
            aN = aP;
        }
        ag = b.b.b("lakoo", (String)object);
        this.ah = b.b.b("lakoo", b.c.a("loginUrl", an));
        this.ai = b.b.b("lakoo", b.c.a("regUrl", an));
        aW = b.c.a("idType", an);
        aV = b.c.a("idName", an);
        aT = b.c.a("coinName", an);
        aU = Integer.parseInt(b.c.a("coinExc", an));
        if (aV.equals("") || aT.equals("")) {
            aW = "noid";
        }
        if (b.b.b(200).equals("")) {
            aN = aP;
        }
        if (!((String)(object = b.c.a("isSearchID", an))).equals("")) {
            ((String)object).toLowerCase().equals("false");
        }
        this.s = new int[10];
        if (!b.c.a("colors", an).equals("") && (stringArray = b.b.a(b.c.a("colors", an), ",")).length == 10) {
            for (int i = 0; i < stringArray.length; ++i) {
                this.s[i] = Integer.parseInt(stringArray[i]);
            }
        }
        Object object2 = b.c.a("sids", an);
        try {
            object2 = b.b.b("lakoo", (String)object2);
            stringArray = b.b.a((String)object2, ",");
            if (stringArray == null || stringArray.length < 2) {
                object2 = "";
            }
            an.put("sids", object2);
        }
        catch (Exception exception) {}
        stringArray = b.b.a(b.c.a("charge_14_info", an), ",");
        if (stringArray != null && stringArray.length > 0) {
            aS = stringArray;
        }
        stringArray = b.b.a(b.c.a("payMethod", an), ",");
        object2 = new Vector();
        Vector<String> vector = new Vector<String>();
        for (int i = 0; i < stringArray.length; ++i) {
            String string = "";
            String string2 = "";
            try {
                int n = Integer.parseInt(stringArray[i]);
                string = stringArray[i];
                switch (n) {
                    case 0: {
                        string2 = b.b.a(25, 0);
                        break;
                    }
                    case 1: {
                        string2 = b.b.a(b.b.a(1, 1), "$(str)", aT);
                        break;
                    }
                    case 2: {
                        string2 = b.b.a(2, 1);
                        break;
                    }
                    case 3: {
                        string2 = b.b.a(3, 1);
                        break;
                    }
                    case 4: {
                        string2 = b.b.a(4, 1);
                    }
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
            ((Vector)object2).addElement(string);
            vector.addElement(string2);
        }
        int[] nArray = new int[]{12, 14};
        for (int i = 0; i < nArray.length; ++i) {
            if (b.c.a("charge_" + nArray[i], an).equals("") || nArray[i] == 14 && Integer.parseInt(aS[0]) < this.ae) continue;
            try {
                int n = Integer.parseInt(b.b.a(b.c.a("charge_" + nArray[i], an), "|")[0]);
                if (n >= ((Vector)object2).size()) {
                    n = ((Vector)object2).size();
                }
                String string = b.b.a(b.c.a("charge_" + nArray[i], an), "|")[1];
                ((Vector)object2).insertElementAt(String.valueOf(nArray[i]), n);
                vector.insertElementAt(string, n);
                continue;
            }
            catch (Exception exception) {}
        }
        this.bc = new String[((Vector)object2).size()];
        this.bd = new String[((Vector)object2).size()];
        ((Vector)object2).copyInto(this.bc);
        vector.copyInto(this.bd);
        try {
            this.ao = Integer.parseInt(b.c.a("payDefault", an));
            this.aX = Integer.parseInt(this.bc[this.ao]);
        }
        catch (Exception exception) {}
        this.m = b.c.a("/sns_logo.png");
        this.n = b.c.a("/sns_pb.png");
        this.o = b.c.a("/s_cre.png");
        p = b.c.b.getHeight() + 2;
        this.V = new Command(b.b.a(0, 0), 4, 0);
        this.W = new Command(b.b.a(1, 0), 2, 1);
        M = b.c.a("y", "", 5, "n", "", b.c.c, "userName", b.c.a, this.s[1], this.s[0], this.s[1], k - 10, p, 60, "y");
        N = b.c.a("y", "", 5, "n", "", b.c.c, "password", b.c.a, this.s[1], this.s[0], this.s[1], k - 10, p, 60, "n");
        bq = new Hashtable<String, String>();
        bq.put("Content-Type", "application/x-www-form-urlencoded");
    }

    private void d() {
        this.y = null;
        this.z = null;
        this.x = null;
        this.D = 0;
        this.t = new Vector();
        Vector<Hashtable> vector = new Vector<Hashtable>();
        vector.addElement(b.c.a("n", this.m, 15, "", "", b.c.c, "", -1));
        vector.addElement(b.c.a("n", this.n, k - 5 - this.n.getWidth(), "", "", b.c.c, "", -1));
        this.t.addElement(b.c.a(vector, k, this.m.getHeight() > this.n.getHeight() ? this.m.getHeight() : this.n.getHeight(), this.s[0], -1, "n", "", ""));
        b.c.a(this.t, 5, this.s[2], k);
    }

    private void a(int n, String object, String string, String string2, String string3, String string4, int n2) {
        int n3;
        this.d();
        Vector<Hashtable> vector = new Vector<Hashtable>();
        vector.addElement(b.c.a("n", (String)object, 5, "", "", b.c.c, "", b.c.b, this.s[0], -1, -1, b.c.d, 0));
        this.t.addElement(b.c.a(vector, k, p, this.s[6], -1, "n", "", ""));
        b.c.a(this.t, 2, -1, k);
        object = "";
        if (n == 3) {
            object = b.b.a(12, 1);
        } else if (n == 4) {
            object = b.c.a("msg", this.as);
        }
        if (!object.equals("")) {
            object = b.b.a(b.b.a((String)object, "$(str)", this.aZ + ""), b.c.a, k - 10);
            for (n3 = 0; n3 < ((String[])object).length; ++n3) {
                vector = new Vector<Hashtable>();
                vector.addElement(b.c.a("n", object[n3], 5, "", "", b.c.c, "", b.c.a, this.s[1], -1, -1, b.c.d, 0));
                this.t.addElement(b.c.a(vector, k, p, this.s[2], -1, "n", "", ""));
            }
        }
        if (n == 4) {
            b.c.a(this.t, 5, -1, k);
            vector = new Vector<Hashtable>();
            vector.addElement(b.c.a("n", b.b.a(57, 1), 5, "", "", b.c.c, "", b.c.a, this.s[1], -1, -1, b.c.e, 0));
            this.t.addElement(b.c.a(vector, k, p, -1, -1, "n", "", ""));
            vector = new Vector();
            Q = b.c.a("y", "30", 5, "n", "", b.c.c, "money", b.c.a, this.s[1], this.s[0], this.s[1], 50, p, 10, "y");
            vector.addElement(Q);
            this.t.addElement(b.c.a(vector, k, p, -1, -1, "n", "", ""));
        }
        b.c.a(this.t, 5, -1, k);
        vector = new Vector<Hashtable>();
        vector.addElement(b.c.a("n", b.b.a(10, 1), 5, "", "", b.c.c, "", b.c.a, this.s[1], -1, -1, b.c.e, 0));
        this.t.addElement(b.c.a(vector, k, p, -1, -1, "n", "", ""));
        vector = new Vector<Hashtable>();
        vector.addElement(O);
        this.t.addElement(b.c.a(vector, k, p, -1, -1, "n", "", ""));
        b.c.a(this.t, 5, -1, k);
        vector = new Vector<Hashtable>();
        vector.addElement(b.c.a("n", b.b.a(11, 1), 5, "", "", b.c.c, "", b.c.a, this.s[1], -1, -1, b.c.e, 0));
        this.t.addElement(b.c.a(vector, k, p, -1, -1, "n", "", ""));
        vector = new Vector<Hashtable>();
        vector.addElement(P);
        this.t.addElement(b.c.a(vector, k, p, -1, -1, "n", "", ""));
        b.c.a(this.t, 15, -1, k);
        vector = new Vector<Hashtable>();
        vector.addElement(b.c.a("y", b.b.a(0, 0), 5, "m", String.valueOf(n2), b.c.c, "", b.c.b, this.s[1], this.s[4], -1, b.c.e, k - 10));
        this.t.addElement(b.c.a(vector, k, p, -1, -1, "n", "", ""));
        object = b.c.a("all_desc", this.as);
        if (!object.equals("")) {
            b.c.a(this.t, 5, -1, k);
            object = b.b.a(b.b.a((String)object, "$(str)", this.aZ + ""), b.c.a, k - 10);
            for (n3 = 0; n3 < ((String[])object).length; ++n3) {
                vector = new Vector<Hashtable>();
                vector.addElement(b.c.a("n", object[n3], 5, "", "", b.c.c, "", b.c.a, this.s[1], -1, -1, b.c.d, 0));
                this.t.addElement(b.c.a(vector, k, p, this.s[2], -1, "n", "", ""));
            }
        }
        b.c.a(this.u, b.b.a(0, 0), string, string2);
        b.c.a(this.v, b.b.a(1, 0), string3, string4);
        this.A = (byte)4;
    }

    private void a(String[] stringArray, Vector[] vectorArray, String string, String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, String string10, Image image) {
        this.d();
        Vector<Hashtable> vector = null;
        for (int i = 0; i < stringArray.length; ++i) {
            vector = new Vector<Hashtable>();
            vector.addElement(b.c.a("n", stringArray[i], 5, "", "", b.c.c, "", b.c.b, this.s[0], -1, -1, b.c.d, 0));
            this.t.addElement(b.c.a(vector, k, p, this.s[6], -1, "n", "", ""));
            b.c.a(this.t, 2, this.s[2], k);
            for (int j = 0; j < vectorArray[i].size(); ++j) {
                String[] stringArray2 = b.b.a((String)vectorArray[i].elementAt(j), b.c.a, k - 10);
                for (int k = 0; k < stringArray2.length; ++k) {
                    vector = new Vector<Hashtable>();
                    vector.addElement(b.c.a("n", stringArray2[k], 5, "", "", b.c.c, "", b.c.a, this.s[1], -1, -1, b.c.d, 0));
                    this.t.addElement(b.c.a(vector, b.b.k, p, this.s[2], -1, "n", "", ""));
                }
            }
            b.c.a(this.t, 2, this.s[2], k);
        }
        vector = new Vector<Hashtable>();
        vector.addElement(b.c.a("y", string7, 0, string8, string9, b.c.c, "", b.c.b, this.s[1], this.s[4], -1, b.c.e, k));
        this.t.addElement(b.c.a(vector, k, p, -1, -1, "n", "", ""));
        if (string10 != null && string10 == this.J) {
            if (!aW.equals("noid") && this.bc.length != 1 && (this.ac <= 0 || this.ac >= this.ae) && b.c.a("showpaylist", an).toLowerCase().equals("y")) {
                b.c.a(this.t, 2, this.s[2], k);
                vector = new Vector<Hashtable>();
                vector.addElement(b.c.a("y", b.b.a(22, 0) + b.b.a(0, 1), 0, "q", "payList", b.c.c, "", b.c.b, this.s[1], this.s[4], -1, b.c.e, k));
                this.t.addElement(b.c.a(vector, k, p, -1, -1, "n", "", ""));
            }
            if (this.be != null && this.be.length > 0 && (this.ac <= 0 || this.ac >= this.ae) && b.c.a("showlocals", an).toLowerCase().equals("y")) {
                b.c.a(this.t, 2, this.s[2], k);
                vector = new Vector<Hashtable>();
                vector.addElement(b.c.a("y", b.b.a(30, 0), 0, "q", "localeList2", b.c.c, "", b.c.b, this.s[1], this.s[4], -1, b.c.e, k));
                this.t.addElement(b.c.a(vector, k, p, -1, -1, "n", "", ""));
            }
        }
        if (image != null) {
            b.c.a(this.t, 10, this.s[2], k);
            vector = new Vector<Hashtable>();
            vector.addElement(b.c.a("n", image, (k - image.getWidth()) / 2, "", "", b.c.c, "", -1));
            this.t.addElement(b.c.a(vector, k, image.getHeight(), -1, -1, "n", "", ""));
        }
        b.c.a(this.u, string, string2, string3);
        b.c.a(this.v, string4, string5, string6);
        this.A = (byte)4;
    }

    private void e() {
        this.d();
        this.aX = Integer.parseInt(this.bc[this.ao]);
        Vector<Hashtable> vector = new Vector<Hashtable>();
        vector.addElement(b.c.a("n", b.b.a(20, 0), 5, "", "", b.c.c, "", b.c.b, this.s[0], -1, -1, b.c.d, 0));
        this.t.addElement(b.c.a(vector, k, p, this.s[6], -1, "n", "", ""));
        b.c.a(this.t, 2, this.s[2], k);
        String[] stringArray = b.b.a(this.ad, b.c.a, k - 10);
        for (int i = 0; i < stringArray.length; ++i) {
            vector = new Vector<Hashtable>();
            vector.addElement(b.c.a("n", stringArray[i], 5, "", "", b.c.c, "", b.c.a, this.s[1], -1, -1, b.c.d, 0));
            this.t.addElement(b.c.a(vector, k, p, this.s[2], -1, "n", "", ""));
        }
        b.c.a(this.t, 5, this.s[2], k);
        vector = new Vector<Hashtable>();
        vector.addElement(b.c.a("n", b.b.a(21, 0), 5, "", "", b.c.c, "", b.c.b, this.s[0], -1, -1, b.c.d, 0));
        this.t.addElement(b.c.a(vector, k, p, this.s[6], -1, "n", "", ""));
        if (!aW.equals("noid")) {
            vector = new Vector<Hashtable>();
            vector.addElement(b.c.a("n", aT + "\uff1a" + this.ae * aU / 100, 5, "", "", b.c.c, "", b.c.a, this.s[1], -1, -1, b.c.d, 0));
            this.t.addElement(b.c.a(vector, k, p, this.s[2], -1, "n", "", ""));
            if (aS != null && Integer.parseInt(aS[0]) >= this.ae) {
                vector = new Vector<Hashtable>();
                vector.addElement(b.c.a("n", aS[2] + "\uff1a" + this.ae * Integer.parseInt(aS[1]), 5, "", "", b.c.c, "", b.c.a, this.s[1], -1, -1, b.c.d, 0));
                this.t.addElement(b.c.a(vector, k, p, this.s[2], -1, "n", "", ""));
            }
        }
        vector = new Vector<Hashtable>();
        vector.addElement(b.c.a("n", aR[3] + "\uff1a" + b.b.b(this.ae), 5, "", "", b.c.c, "", b.c.a, this.s[1], -1, -1, b.c.d, 0));
        this.t.addElement(b.c.a(vector, k, p, this.s[2], -1, "n", "", ""));
        if (this.be != null && this.be.length > 0 && b.c.a("showlocals", an).toLowerCase().equals("y")) {
            vector = new Vector<Hashtable>();
            vector.addElement(b.c.a("n", this.be[0], 5, "", "", b.c.c, "", b.c.a, this.s[1], -1, -1, b.c.d, 0));
            this.t.addElement(b.c.a(vector, k, p, this.s[2], -1, "n", "", ""));
        }
        if (!aW.equals("noid") && this.bc.length != 1) {
            vector = new Vector<Hashtable>();
            vector.addElement(b.c.a("n", b.b.a(0, 1) + "\uff1a" + this.i(this.bc[this.ao]), 5, "", "", b.c.c, "", b.c.a, this.s[1], -1, -1, b.c.d, 0));
            this.t.addElement(b.c.a(vector, k, p, this.s[2], -1, "n", "", ""));
        }
        b.c.a(this.t, 10, this.s[2], k);
        vector = new Vector<Hashtable>();
        vector.addElement(b.c.a("y", b.b.a(0, 0), 0, "t", String.valueOf(this.aX), b.c.c, "", b.c.b, this.s[1], this.s[4], -1, b.c.e, k));
        this.t.addElement(b.c.a(vector, k, p, -1, -1, "n", "", ""));
        b.c.a(this.t, 2, this.s[2], k);
        if (!aW.equals("noid") && this.bc.length != 1 && b.c.a("showpaylist", an).toLowerCase().equals("y")) {
            vector = new Vector<Hashtable>();
            vector.addElement(b.c.a("y", b.b.a(22, 0) + b.b.a(0, 1), 0, "q", "payList", b.c.c, "", b.c.b, this.s[1], this.s[4], -1, b.c.e, k));
            this.t.addElement(b.c.a(vector, k, p, -1, -1, "n", "", ""));
        }
        if (this.be != null && this.be.length > 0 && (this.ac <= 0 || this.ac >= this.ae) && b.c.a("showlocals", an).toLowerCase().equals("y")) {
            b.c.a(this.t, 1, this.s[2], k);
            vector = new Vector<Hashtable>();
            vector.addElement(b.c.a("y", b.b.a(30, 0), 0, "q", "localeList1", b.c.c, "", b.c.b, this.s[1], this.s[4], -1, b.c.e, k));
            this.t.addElement(b.c.a(vector, k, p, -1, -1, "n", "", ""));
        }
        b.c.a(this.t, 2, this.s[2], k);
        if (aR[0].equals("cn")) {
            vector = new Vector<Hashtable>();
            vector.addElement(b.c.a("y", b.b.a(26, 0) + ":" + (af ? b.b.a(27, 0) : b.b.a(28, 0)).toString(), 0, "q", "connList", b.c.c, b.b.a(29, 0), b.c.b, this.s[1], this.s[4], -1, b.c.e, k));
            this.t.addElement(b.c.a(vector, k, p, -1, -1, "n", "", ""));
        }
        b.c.a(this.t, 16, this.s[2], k);
        vector = new Vector<Hashtable>();
        vector.addElement(b.c.a("n", "Ver\uff1a2.1.2", 5, "", "", b.c.c, "", b.c.a, this.s[1], -1, -1, b.c.d, 0));
        this.t.addElement(b.c.a(vector, k, p, this.s[2], -1, "n", "", ""));
        b.c.a(this.u, b.b.a(0, 0), "o", "");
        b.c.a(this.v, b.b.a(1, 0), "p", "");
        this.A = (byte)4;
    }

    protected final void paint(Graphics graphics) {
        graphics.setColor(this.s[2]);
        graphics.fillRect(0, 0, k, l);
        this.r = 0;
        if (this.y == null || this.A == 4) {
            this.y = new Vector();
            this.z = new Vector();
            this.A = (byte)5;
        }
        if (this.t != null) {
            for (int i = 0; i < this.t.size(); ++i) {
                this.a(graphics, (Hashtable)this.t.elementAt(i));
            }
        }
        this.q = this.r;
        if (this.A == 5) {
            this.A = (byte)-1;
        }
        b.c.a(graphics, k, l, p, this.s, this.u.get("c").toString(), this.v.get("c").toString());
        if (E != null) {
            Object object = E.get("a").toString();
            if (object == "a") {
                b.c.a(graphics, E, k, l, p, this.s);
                return;
            }
            if (object == "b") {
                object = (Vector)E.get("c");
                Vector<String> vector = new Vector<String>();
                for (int i = ((Vector)object).size() - 1; i >= 0; --i) {
                    String[] stringArray = b.b.a((String)((Vector)object).elementAt(i), b.c.a, Integer.parseInt(E.get("r").toString()) - b.c.a.getHeight());
                    for (int j = 0; j < stringArray.length; ++j) {
                        vector.addElement(stringArray[j]);
                    }
                }
                b.c.a(graphics, E, p, this.s, vector);
            }
        }
    }

    private void a(Graphics graphics, Hashtable cloneable) {
        int n = Integer.parseInt(((Hashtable)cloneable).get("q").toString());
        if (this.r + this.D < l && this.r + this.D + n > 0) {
            b.c.a(graphics, (Hashtable)cloneable, this.r, this.D);
            cloneable = (Vector)((Hashtable)cloneable).get("c");
            if (cloneable != null) {
                for (int i = 0; i < ((Vector)cloneable).size(); ++i) {
                    Object[] objectArray;
                    Hashtable hashtable = (Hashtable)((Vector)cloneable).elementAt(i);
                    String string = hashtable.get("a").toString();
                    if (string == "2") {
                        b.c.a(graphics, hashtable, n, this.r, this.D);
                    }
                    if (string == "5") {
                        b.c.b(graphics, hashtable, n, this.r, this.D);
                    }
                    if (string == "1") {
                        objectArray = b.c.a(graphics, hashtable, n, this.x, this.r, this.D, this.s);
                        this.a((Hashtable)objectArray[0], Integer.parseInt(objectArray[1].toString()), Integer.parseInt(objectArray[2].toString()), Integer.parseInt(objectArray[3].toString()), Integer.parseInt(objectArray[4].toString()));
                    }
                    if (string != "3") continue;
                    objectArray = b.c.a(graphics, hashtable, n, p, this.x, this.r, this.D, k, l, this.s);
                    this.a((Hashtable)objectArray[0], Integer.parseInt(objectArray[1].toString()), Integer.parseInt(objectArray[2].toString()), Integer.parseInt(objectArray[3].toString()), Integer.parseInt(objectArray[4].toString()));
                }
            }
        }
        this.r += n;
    }

    public final void run() {
        b.b.b();
        while (this.C) {
            switch (this.Y) {
                case 1: {
                    Object object;
                    Object object2;
                    Object object3;
                    if (this.U != null) {
                        TextBox textBox = this.U;
                        object3 = this;
                        object2 = Display.getDisplay((MIDlet)g);
                        object = object2.getCurrent();
                        ((b)object3).T = true;
                        object2.setCurrent((Displayable)textBox);
                        while (((b)object3).T) {
                            b.c.a(60L);
                        }
                        object2.setCurrent((Displayable)object);
                    }
                    object3 = this.U.getString();
                    if (this.X == this.V) {
                        this.x.put("c", object3);
                    }
                    this.A = (byte)4;
                    this.Y = 0;
                    break;
                }
                case 5: {
                    boolean bl = false;
                    if (this.q() < 0) {
                        this.i = false;
                        E.put("v", "y");
                        this.Y = 0;
                        break;
                    }
                    this.i = false;
                    this.Y = (byte)2;
                    break;
                }
                case 2: {
                    if (R == null || R.equals("")) {
                        boolean bl = false;
                        if (this.r() < 0) {
                            this.i = false;
                            E.put("v", "y");
                            this.Y = 0;
                            break;
                        }
                    }
                    this.i = false;
                    if (this.bf == this.bh) {
                        E = null;
                        this.C = false;
                        break;
                    }
                    if (this.bf == this.bi) {
                        this.Y = (byte)6;
                        break;
                    }
                    this.Y = (byte)3;
                    break;
                }
                case 3: {
                    if (aW.equals("noid")) {
                        E = b.c.a("n", k, l, p);
                        b.c.a(E, b.b.a(11, 0));
                    }
                    if (R == null || R.equals("")) {
                        try {
                            String[] stringArray = b.b.n();
                            if (M != null) {
                                M.put("c", stringArray[0]);
                            }
                            if (N != null) {
                                N.put("c", stringArray[1]);
                            }
                        }
                        catch (Exception exception) {}
                        if (M == null || M.get("c").toString() == null || M.get("c").toString().equals("")) {
                            if (this.aX == 3 || this.aX == 4) {
                                this.d("r", this.G);
                                this.Y = 0;
                                break;
                            }
                            if (this.ai == null || this.ai.equals("")) {
                                this.d("r", this.G);
                                this.Y = 0;
                                break;
                            }
                            boolean bl = false;
                            if (this.q() < 0) {
                                E.put("v", "y");
                                this.Y = 0;
                                break;
                            }
                        }
                    }
                    if (R == null || R.equals("")) {
                        boolean bl = false;
                        if (this.r() < 0) {
                            this.Y = 0;
                            E.put("v", "y");
                            this.Y = 0;
                            break;
                        }
                    }
                    this.f();
                    this.A = (byte)4;
                    this.Y = 0;
                    break;
                }
                case 4: {
                    Object object;
                    Object object2;
                    b b2 = this;
                    if (E == null) {
                        E = b.c.a("n", k, l, p);
                        b.c.a(E, b.b.a(61, 1));
                    }
                    boolean bl = false;
                    bw = "";
                    bl = b.c.a("addtimes", an).toLowerCase().equals("n") ? b.b.c(b2.av, b2.aw) : b.b.c(b2.av, b2.aw + (b2.aF + 1));
                    if (bl && bw.equals("2.1.2p")) {
                        Object object4;
                        ++b2.aG;
                        ++b2.aH;
                        b2.ac += b2.aE;
                        b.b.a(b2.aa, b2.ac);
                        ++b2.aF;
                        if (b2.ac < b2.ae) {
                            object2 = b2.az;
                            if (((String)object2).equals("")) {
                                object2 = b.b.a(8, 0) + "\uff0c" + b.b.a(10, 0);
                            }
                            object = b.b.a(b.b.a(b.b.a(b.b.a(b.b.a((String)object2, "$(str3)", b2.ax), "$(str2)", b2.aD - b2.aF + ""), "$(str1)", b2.aF + ""), "$(str4)", b.b.b(b2.ae)), "$(str5)", b2.aF + 1 + "");
                            object4 = new Vector<Object>();
                            ((Vector)object4).addElement(object);
                            if (M.get("c").toString() != null && !"".equals(M.get("c").toString()) && !aW.equals("noid")) {
                                ((Vector)object4).addElement(aV + ":" + " " + M.get("c").toString());
                                ((Vector)object4).addElement(b.b.a(5, 1) + ":" + " " + N.get("c").toString());
                            }
                            E = null;
                            b2.Y = 0;
                            b2.a(new String[]{b.b.a(20, 0)}, new Vector[]{object4}, b.b.a(0, 0), "o", "", "", "", "", b.b.a(0, 0), "m", String.valueOf(4), b2.J, null);
                        } else {
                            aK += b2.ac;
                            b.b.c(M.get("c").toString(), N.get("c").toString(), af);
                            b2.ar.remove(b2.aa);
                            object2 = b.b.b(b2.ae);
                            if (!aT.equals("") && !aW.equals("noid")) {
                                try {
                                    aU = Integer.parseInt(b.c.a("coinExc", an));
                                    int n = b2.ae * aU / 100;
                                    object2 = n + aT + "(" + (String)object2 + ")";
                                }
                                catch (Exception exception) {
                                    aN = aP;
                                    break;
                                }
                            }
                            object = new Vector();
                            if (!b.c.a("msg4", b2.as).equals("")) {
                                ((Vector)object).addElement(b.c.a("msg4", b2.as) + " " + (String)object2);
                            } else {
                                ((Vector)object).addElement(b.b.a(19, 0) + " " + (String)object2);
                            }
                            if (!aW.equals("noid")) {
                                if (b2.ac - b2.ae > 0 && M.get("c").toString() != null && !"".equals(M.get("c").toString())) {
                                    String string = null;
                                    string = b.b.a(b.b.a(b.b.a(50, 1), "$(str)", aV + " " + M.get("c").toString() + " "), "$(str1)", aT);
                                    ((Vector)object).addElement(string);
                                }
                                ((Vector)object).addElement(b.c.a("lidmsg", b2.as));
                            }
                            b2.j = true;
                            E = null;
                            object4 = b2.u();
                            if ("".equals(object4) || ((String)object4).indexOf("succ") == -1) {
                                b2.u();
                            }
                            b2.Y = 0;
                            b2.a(new String[]{b.b.a(20, 0)}, new Vector[]{object}, b.b.a(0, 0), "o", "", b.b.a(1, 0), "p", "", b.b.a(0, 0), "p", "", "", b2.o);
                        }
                        b2.d(b2.aa, 2);
                        break;
                    }
                    E.put("v", "y");
                    b.c.a(E, b.b.a(7, 0));
                    b2.Y = 0;
                    break;
                }
                case 6: {
                    Object object;
                    b b3 = this;
                    if (E == null) {
                        E = b.c.a("n", k, l, p);
                    }
                    b.c.a(E, b.b.a(b.b.a(20, 1), "$(str)", b.c.a("sentName", an)));
                    Object object5 = aW;
                    if (object5 == null || ((String)object5).equals("") || ((String)object5).equals("noid")) {
                        object5 = "lakoo";
                    }
                    Object object2 = new StringBuffer();
                    ((StringBuffer)object2).append("cmd=update");
                    ((StringBuffer)object2).append("&c=" + b3.w);
                    ((StringBuffer)object2).append("&cp=" + c);
                    ((StringBuffer)object2).append("&event=1");
                    ((StringBuffer)object2).append("&score=" + null);
                    ((StringBuffer)object2).append("&msg=" + null);
                    ((StringBuffer)object2).append("&k=" + R);
                    ((StringBuffer)object2).append("&idType=" + (String)object5);
                    ((StringBuffer)object2).append("&sms=" + b3.aG);
                    if (!b.c.a("isUpID", an).equals("n")) {
                        ((StringBuffer)object2).append("&lid=" + M.get("c").toString());
                    }
                    try {
                        object = new a(ag + "gs/partner/achieve.do", Z, ((StringBuffer)object2).toString(), bq);
                        new Hashtable();
                        object5 = c.a.a((a)object, af, "");
                        object5 = new String((byte[])((Hashtable)object5).get("data"), "UTF-8");
                        object2 = "";
                        int n = 0;
                        if (((String)object5).indexOf("code") > 0) {
                            n = ((String)object5).indexOf(":\"") + 2;
                            int n2 = ((String)object5).indexOf("\"", n);
                            object2 = ((String)object5).substring(n, n2);
                        } else {
                            Vector<String> vector = new Vector<String>();
                            vector.addElement(b.b.a(b.b.a(52, 1), "$(str)", b.c.a("sentName", an)));
                            vector.addElement(b.c.a("ContactUs", an));
                            b3.a(new String[]{b.b.a(20, 0)}, new Vector[]{vector}, b.b.a(0, 0), "o", "", b.b.a(1, 0), "p", "", b.b.a(0, 0), "p", "", "", null);
                        }
                        if ("1".equals(object2) || "-56".equals(object2)) {
                            b3.j = true;
                            object = new Vector<String>();
                            ((Vector)object).addElement(b.b.a(b.b.a(53, 1), "$(str)", b.c.a("sentName", an)));
                            b3.a(new String[]{b.b.a(20, 0)}, new Vector[]{object}, b.b.a(0, 0), "o", "", b.b.a(1, 0), "p", "", b.b.a(0, 0), "p", "", "", null);
                        } else {
                            object = new Vector<String>();
                            ((Vector)object).addElement(b.b.a(b.b.a(52, 1), "$(str)", b.c.a("sentName", an)));
                            ((Vector)object).addElement(b.c.a("ContactUs", an));
                            b3.a(new String[]{b.b.a(20, 0)}, new Vector[]{object}, b.b.a(0, 0), "o", "", b.b.a(1, 0), "p", "", b.b.a(0, 0), "p", "", "", null);
                        }
                    }
                    catch (Exception exception) {
                        object5 = new Vector<String>();
                        ((Vector)object5).addElement(b.b.a(b.b.a(52, 1), "$(str)", b.c.a("sentName", an)));
                        ((Vector)object5).addElement(b.c.a("ContactUs", an));
                        b3.a(new String[]{b.b.a(20, 0)}, new Vector[]{object5}, b.b.a(0, 0), "o", "", b.b.a(1, 0), "p", "", b.b.a(0, 0), "p", "", "", null);
                    }
                    E = null;
                    this.A = (byte)4;
                    this.Y = 0;
                    break;
                }
                case 8: {
                    this.c(b.c.a("getphone", this.as));
                    this.A = (byte)4;
                    this.Y = 0;
                    break;
                }
                case 9: {
                    this.h();
                    this.A = (byte)4;
                    this.Y = 0;
                    break;
                }
                case 7: 
                case 10: {
                    this.g();
                    this.A = (byte)4;
                    this.Y = 0;
                }
            }
            if (aN == 1) {
                String string = b.b.a(14, 0) + b.b.a(15, 0) + b.b.a(16, 0) + "\n" + b.c.a("ContactUs", an) + "\n";
                E = b.c.a("y", k, l, p);
                E.put("v", "y");
                b.c.a(E, string);
                aN = 0;
            }
            b.c.a(50L);
        }
        b.b.t();
    }

    private void f() {
        int n;
        this.j = false;
        if (E == null) {
            E = b.c.a("n", k, l, p);
        }
        if ((n = this.a(this.aX)) == -902) {
            n = this.a(this.aX);
        }
        if (n == -106) {
            af = !af;
            n = this.a(this.aX);
        }
        this.aY = "";
        if (n > 0) {
            this.aX = n;
        }
        this.Y = 0;
        E.put("v", "y");
        switch (n) {
            case 0: {
                if (Integer.parseInt((String)this.as.get("status")) >= 0) {
                    int n2 = Integer.parseInt(b.c.a("consume", this.as));
                    String string = b.c.a("balance", this.as);
                    aK += n2;
                    aI = System.currentTimeMillis();
                    b.b.a(this.aa, this.ae);
                    Vector<String> vector = new Vector<String>();
                    vector.addElement(b.b.a(5, 0));
                    if (!aW.equals("noid")) {
                        vector.addElement(aV + ":" + " " + M.get("c").toString());
                        vector.addElement(b.b.a(5, 1) + ":" + " " + N.get("c").toString());
                        if (!aT.equals("")) {
                            vector.addElement(b.c.a("msg", this.as));
                        } else {
                            vector.addElement(b.b.a(41, 1) + ":" + b.b.b(n2));
                            vector.addElement(b.b.a(42, 1) + ":" + b.b.b(Integer.parseInt(string)));
                        }
                        vector.addElement(b.c.a("lidmsg", this.as));
                    }
                    this.a(new String[]{b.b.a(20, 0)}, new Vector[]{vector}, b.b.a(0, 0), "o", "", b.b.a(1, 0), "p", "", b.b.a(0, 0), "p", "", "", this.o);
                    this.j = true;
                    E = null;
                    return;
                }
                Vector<String> vector = new Vector<String>();
                vector.addElement(b.c.a("msg", this.as));
                vector.addElement(b.c.a("ContactUs", an));
                this.a(new String[]{b.b.a(20, 0)}, new Vector[]{vector}, b.b.a(0, 0), "o", "", b.b.a(1, 0), "p", "", b.b.a(0, 0), "p", "", "", this.o);
                this.j = false;
                E = null;
                return;
            }
            case 2: {
                this.ax = b.c.a("price", this.as);
                this.aE = Integer.parseInt(b.c.a("lb", this.as));
                this.aD = Integer.parseInt(b.c.a("times", this.as));
                this.av = b.c.a("shortcode", this.as);
                this.aw = b.c.a("content", this.as);
                this.ay = b.c.a("msg1", this.as);
                this.az = b.c.a("msg2", this.as);
                this.aA = b.c.a("msg3", this.as);
                this.aB = b.c.a("msg4", this.as);
                this.aC = b.c.a("submitUrl", this.as);
                an.put("addtimes", b.c.a("addtimes", this.as));
                this.v();
                E = null;
                return;
            }
            case 3: {
                Object var2_7 = null;
                if (this.i(String.valueOf(n)).equals("")) {
                    b.c.a(E, b.b.a(4, 0) + "\u3002" + n + "\n" + b.c.a("ContactUs", an));
                    return;
                }
                O = b.c.a("y", "", 5, "n", "", b.c.c, "cardno", b.c.a, this.s[1], this.s[0], this.s[1], k - 10, p, 25, "y");
                P = b.c.a("y", "", 5, "n", "", b.c.c, "cardpwd", b.c.a, this.s[1], this.s[0], this.s[1], k - 10, p, 25, "y");
                this.d("r", this.H);
                E = null;
                return;
            }
            case 4: {
                Object var2_8 = null;
                if (this.i(String.valueOf(n)).equals("")) {
                    b.c.a(E, b.b.a(4, 0) + "\u3002" + n + "\n" + b.c.a("ContactUs", an));
                    return;
                }
                O = b.c.a("y", "", 5, "n", "", b.c.c, "cardno", b.c.a, this.s[1], this.s[0], this.s[1], k - 10, p, 50, "y");
                P = b.c.a("y", "", 5, "n", "", b.c.c, "cardpwd", b.c.a, this.s[1], this.s[0], this.s[1], k - 10, p, 50, "y");
                this.d("r", this.L);
                E = null;
                return;
            }
            case 12: {
                E = null;
                String string = b.c.a("msg1", this.as);
                Vector<String> vector = new Vector<String>();
                vector.addElement(string);
                String string2 = "r";
                string = this.F;
                if (!b.c.a("sids", an).equals("")) {
                    string2 = "p";
                    string = "";
                }
                this.a(new String[]{b.b.a(20, 0)}, new Vector[]{vector}, b.b.a(0, 0), "o", "", b.b.a(1, 0), string2, string, b.b.a(0, 0), "m", String.valueOf(8), this.K, null);
                return;
            }
            case 14: {
                Vector<String> vector = new Vector<String>();
                vector.addElement(b.c.a("msg", this.as));
                this.a(new String[]{b.b.a(20, 0)}, new Vector[]{vector}, b.b.a(0, 0), "o", "", b.b.a(1, 0), "p", "", b.b.a(0, 0), "p", "", "", this.o);
                try {
                    b.b.a(4, String.valueOf(++br).getBytes(), "gil_api_private");
                }
                catch (Exception exception) {}
                this.j = true;
                E = null;
                return;
            }
        }
        String string = b.c.a("msg", this.as);
        string = string != null && string.length() > 0 ? string + "(" + n + ")" : b.b.a(4, 0) + ":" + n;
        b.c.a(E, string);
    }

    private void g() {
        String string = null;
        String string2 = null;
        int n = 0;
        try {
            string = O.get("c").toString();
            string2 = P.get("c").toString();
            if (this.aX == 4 && !Q.get("c").equals("")) {
                n = Integer.parseInt(Q.get("c").toString());
                this.aZ = String.valueOf(n);
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        if (string == null || "".equals(string) || string2 == null || "".equals(string2) || this.aX == 4 && n <= 0) {
            E = null;
            return;
        }
        if (E == null) {
            E = b.c.a("n", k, l, p);
        }
        try {
            b.c.a(E, b.b.a(14, 1));
            String[] stringArray = b.b.a(b.c.a("orderID", this.as), M.get("c").toString(), R, this.w, ba, c, "" + this.aZ, string, string2, b.c.a("payurl", this.as), af, Z);
            int n2 = Integer.parseInt(stringArray[0]);
            if (n2 == -425 || n2 == -417 || n2 == -422 || n2 == -415) {
                b.c.a(E, b.b.a(44, 1) + "(" + n2 + ")");
                E.put("v", "y");
                return;
            }
            if (n2 < 0) {
                b.c.a(E, stringArray[1] + "(" + stringArray[0] + ")");
                E.put("v", "y");
                return;
            }
            string2 = stringArray[2];
            do {
                b.c.a(1000L);
                stringArray = b.b.b(string2, b.c.a("checkurl", this.as), af);
                n2 = Integer.parseInt(stringArray[0]);
                if (n2 != 0) continue;
                this.aX = 1;
                this.f();
                return;
            } while (n2 == 2 || n2 == -423 || n2 == -419);
            if (n2 == -425 || n2 == -417 || n2 == -422 || n2 == -415) {
                b.c.a(E, b.b.a(44, 1) + "(" + n2 + ")");
                E.put("v", "y");
                return;
            }
            string2 = stringArray[1];
            if (string2 == null || "".equals(string2)) {
                string2 = b.b.a(4, 0);
            }
            b.c.a(E, string2 + "(" + n2 + ")\n" + (this.aX == 3 ? b.b.a(46, 1) : b.b.a(49, 1)) + b.c.a("ContactUs", an) + "\n");
            E.put("v", "y");
            return;
        }
        catch (Exception exception) {
            System.out.println("ddddddddddddddddddddddddd");
            b.c.a(E, b.b.a(46, 1));
            E.put("v", "y");
            return;
        }
    }

    private static String[] a(String object, String object2, String string, String string2, String string3, String string4, String string5, String string6, String string7, String charSequence, boolean bl, String string8) {
        String[] stringArray = new String[3];
        if (string == null || string.equals("") || string2 == null || string2.equals("") || string6 == null || string6.equals("") || string7 == null || string7.equals("")) {
            stringArray[0] = "-1";
            stringArray[1] = "params error";
            return stringArray;
        }
        CharSequence charSequence2 = null;
        charSequence2 = charSequence == null || ((String)charSequence).equals("") ? "http://59.42.254.3:8081/pay/largecharge.do" : charSequence;
        string6 = b.b.b(string6);
        string7 = b.b.b(string7);
        charSequence = new StringBuffer();
        ((StringBuffer)charSequence).append("oid=" + (String)object).append("&");
        ((StringBuffer)charSequence).append("u=" + (String)object2).append("&");
        ((StringBuffer)charSequence).append("k=" + string).append("&");
        ((StringBuffer)charSequence).append("c=" + string2).append("&");
        ((StringBuffer)charSequence).append("v=" + string3).append("&");
        ((StringBuffer)charSequence).append("cp=" + string4).append("&");
        ((StringBuffer)charSequence).append("t=3&");
        ((StringBuffer)charSequence).append("goodsType=" + string5).append("&");
        ((StringBuffer)charSequence).append("sn=" + string6).append("&");
        ((StringBuffer)charSequence).append("pwd=" + string7);
        ((StringBuffer)charSequence).append("&dt=2");
        object = ((StringBuffer)charSequence).toString();
        object = new a((String)charSequence2, string8, (String)object, bq);
        try {
            object = c.a.a((a)object, bl, null);
        }
        catch (Exception exception) {
            object2 = exception;
            exception.printStackTrace();
            stringArray[0] = "-1";
            stringArray[1] = ((Throwable)object2).toString();
            stringArray[2] = "-1";
            return stringArray;
        }
        if (object == null) {
            stringArray[0] = "-1";
            stringArray[1] = "Response==null";
            stringArray[2] = "-1";
            return stringArray;
        }
        int n = Integer.parseInt(((Hashtable)object).get("respCode").toString());
        if (n >= 200 && n <= 299 && ((Hashtable)object).get("data") != null) {
            return b.b.a((byte[])((Hashtable)object).get("data"));
        }
        stringArray[0] = "-1";
        stringArray[1] = "ResponseCode==" + n;
        stringArray[2] = "-1";
        return stringArray;
    }

    private static String[] b(String object, String object2, boolean bl) {
        String[] stringArray = new String[2];
        if (object == null || ((String)object).equals("")) {
            stringArray[0] = "-1";
            stringArray[1] = "orderId is null";
            return stringArray;
        }
        Object object3 = null;
        object3 = object2 == null || ((String)object2).equals("") ? "http://59.42.254.3:8081/pay/largecheck.do" : object2;
        object = (String)object3 + "?payid=" + (String)object;
        object = new a((String)object, "GET", null, null);
        try {
            object = c.a.a((a)object, bl, null);
        }
        catch (Exception exception) {
            object2 = exception;
            exception.printStackTrace();
            stringArray[0] = "-1";
            stringArray[1] = ((Throwable)object2).toString();
            return stringArray;
        }
        if (object == null) {
            stringArray[0] = "-1";
            stringArray[1] = "Response==null";
            return stringArray;
        }
        int n = Integer.parseInt(((Hashtable)object).get("respCode").toString());
        if (n >= 200 && n <= 299 && ((Hashtable)object).get("data") != null) {
            return b.b.b((byte[])((Hashtable)object).get("data"));
        }
        stringArray[0] = "-1";
        stringArray[1] = "ResponseCode==" + n;
        return stringArray;
    }

    private static String[] a(byte[] object) {
        String[] stringArray = new String[7];
        String[] stringArray2 = stringArray;
        stringArray[0] = "-1";
        object = new ByteArrayInputStream((byte[])object);
        DataInputStream dataInputStream = new DataInputStream((InputStream)object);
        try {
            stringArray2[0] = Integer.toString(dataInputStream.readInt());
            stringArray2[1] = dataInputStream.readUTF();
            stringArray2[2] = dataInputStream.readUTF();
            stringArray2[3] = dataInputStream.readUTF();
            stringArray2[4] = dataInputStream.readUTF();
            stringArray2[5] = dataInputStream.readUTF();
            stringArray2[6] = dataInputStream.readUTF();
            ((ByteArrayInputStream)object).close();
            dataInputStream.close();
        }
        catch (Exception exception) {}
        return stringArray2;
    }

    private static String[] b(byte[] object) {
        String[] stringArray = new String[2];
        object = new ByteArrayInputStream((byte[])object);
        DataInputStream dataInputStream = new DataInputStream((InputStream)object);
        try {
            int n = dataInputStream.readInt();
            String string = dataInputStream.readUTF();
            ((ByteArrayInputStream)object).close();
            dataInputStream.close();
            stringArray[0] = Integer.toString(n);
            stringArray[1] = string;
            return stringArray;
        }
        catch (Exception exception) {
            stringArray[0] = "-1";
            stringArray[1] = "parseQueryResponse() ERR:" + exception.toString();
            return stringArray;
        }
    }

    private static String b(String string) {
        String string2 = "4vmgYafLZd";
        if (string == null || string.equals("") || string2.equals("")) {
            return null;
        }
        byte[] byArray = new byte[string.length()];
        String string3 = "";
        String string4 = null;
        int n = 0;
        for (int i = 0; i < string.length(); ++i) {
            byte by = 0;
            by = (byte)string.charAt(i);
            if (n == string2.length()) {
                n = 0;
            }
            byte by2 = 0;
            by2 = (byte)string2.charAt(n);
            byArray[i] = (byte)(by ^ by2);
            string4 = Integer.toHexString(byArray[i]);
            for (by2 = (byte)string4.length(); by2 < 2; by2 = (byte)(by2 + 1)) {
                string4 = "0" + string4;
            }
            string3 = string3 + string4;
            ++n;
        }
        return string3;
    }

    private void c(String string) {
        Object object;
        Object object2;
        if (E == null) {
            E = b.c.a("n", k, l, p);
        }
        b.c.a(E, b.b.a(11, 0));
        int n = 0;
        try {
            object2 = new StringBuffer();
            Object object3 = new a(string, Z, ((StringBuffer)object2).toString(), bq);
            new Hashtable();
            object = null;
            object = c.a.a((a)object3, af, "");
            object3 = ((Hashtable)object).get("contType").toString();
            object2 = null;
            if (object3 != null && ((String)object3).indexOf("audio/midi") != -1 && ((Hashtable)object).get("data") != null) {
                object2 = (byte[])((Hashtable)object).get("data");
            }
            if (object2 != null && ((CharSequence)object2).length > 5) {
                String string2;
                object2 = new ByteArrayInputStream((byte[])object2);
                object = new DataInputStream((InputStream)object2);
                n = ((DataInputStream)object).readInt();
                while ((string2 = ((DataInputStream)object).readUTF()) != null && !"".equals(string2)) {
                    String string3 = ((DataInputStream)object).readUTF();
                    this.as.put(string2, string3);
                }
                ((FilterInputStream)object).close();
                ((ByteArrayInputStream)object2).close();
            } else {
                n = -4;
            }
        }
        catch (Exception exception) {
            n = -5;
        }
        if (n < 0) {
            object2 = b.c.a("msg", this.as);
            object2 = object2 != null && ((String)object2).length() > 0 ? (String)object2 + "(" + n + ")" : "error:" + n;
            b.c.a(E, (String)object2);
            E.put("v", "y");
            return;
        }
        object2 = "";
        try {
            a a2 = new a(b.c.a("cmcclogin", this.as), "GET", "", bq);
            new Hashtable();
            object = c.a.a(a2, af, "");
            object2 = new String((byte[])((Hashtable)object).get("data"), "UTF-8");
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        if (((String)object2).indexOf("hRet=0") < 0) {
            if (((String)object2).indexOf("hRet=1") >= 0) {
                int n2 = ((String)object2).indexOf("status=") + 7;
                int n3 = ((String)object2).indexOf("\r", n2);
                String string4 = ((String)object2).substring(n2, n3);
                b.c.a(E, "error:" + string4);
                E.put("v", "y");
                return;
            }
            b.c.a(E, "\u8bf7\u4f7f\u7528\u79fb\u52a8\u624b\u673aCMWAP\u65b9\u5f0f\u8fdb\u884c\u5145\u503c\uff1a" + ((String)object2).trim());
            E.put("v", "y");
            return;
        }
        int n4 = ((String)object2).indexOf("userId=") + 7;
        int n5 = ((String)object2).indexOf("\r", n4);
        aM = ((String)object2).substring(n4, n5);
        this.ax = b.c.a("price", this.as);
        this.aE = Integer.parseInt(b.c.a("msgcost", this.as));
        this.aD = Integer.parseInt(b.c.a("times", this.as));
        this.av = string;
        this.aw = b.c.a("msg2", this.as);
        this.h();
    }

    private void h() {
        Object object;
        Vector<String> vector;
        if (E == null) {
            E = b.c.a("n", k, l, p);
            b.c.a(E, b.b.a(11, 0));
        }
        String string = "";
        try {
            vector = new a(b.c.a("yzchargeurl", this.as) + aM, Z, "", bq);
            new Hashtable();
            object = null;
            object = c.a.a((a)((Object)vector), af, "");
            string = new String((byte[])((Hashtable)object).get("data"), "UTF-8");
        }
        catch (Exception exception) {}
        if (string.equals("")) {
            b.c.a(E, b.b.a(4, 0) + ":-100");
            E.put("v", "y");
            return;
        }
        if (string.indexOf("result=0") == -1 && this.aF == 0) {
            vector = "";
            try {
                vector = (String)((Object)vector) + b.b.a(4, 0) + "\uff1a";
                vector = (String)((Object)vector) + string.substring(string.indexOf("description=") + 12, string.length());
            }
            catch (Exception exception) {}
            b.c.a(E, (String)((Object)vector));
            E.put("v", "y");
            return;
        }
        ++this.aG;
        ++this.aH;
        this.ac += this.aE;
        b.b.a(this.aa, this.ac);
        ++this.aF;
        if (this.ac < this.ae) {
            vector = b.b.b(this.ae);
            object = b.b.b(this.ae - this.ac);
            string = b.b.b(this.ac);
            string = b.b.a(b.b.a(b.b.a(b.b.a(b.b.a(b.b.a(b.b.a(this.aw, "$(str3)", this.ax), "$(str2)", this.aD - this.aF + ""), "$(str1)", this.aF + ""), "$(str4)", b.b.b(this.ae)), "$(str12)", (String)object), "$(str11)", string), "$(str10)", (String)((Object)vector));
            vector = new Vector<String>();
            vector.addElement(string);
            if (M.get("c").toString() != null && !"".equals(M.get("c").toString()) && !aW.equals("noid")) {
                vector.addElement(aV + ":" + " " + M.get("c").toString());
                vector.addElement(b.b.a(5, 1) + ":" + " " + N.get("c").toString());
            }
            E = null;
            this.Y = 0;
            this.a(new String[]{b.b.a(20, 0)}, new Vector[]{vector}, b.b.a(0, 0), "o", "", "", "", "", b.b.a(0, 0), "m", String.valueOf(9), this.J, null);
        } else {
            this.ar.remove(this.aa);
            vector = b.b.b(this.ae);
            if (!aT.equals("") && !aW.equals("noid")) {
                try {
                    aU = Integer.parseInt(b.c.a("coinExc", an));
                    int n = this.ae * aU / 100;
                    vector = n + aT + "(" + (String)((Object)vector) + ")";
                }
                catch (Exception exception) {
                    aN = aP;
                    return;
                }
            }
            Vector<String> vector2 = new Vector<String>();
            if (!this.aB.equals("")) {
                vector2.addElement(this.aB + " " + (String)((Object)vector));
            } else {
                vector2.addElement(b.b.a(19, 0) + " " + (String)((Object)vector));
            }
            if (!aW.equals("noid")) {
                if (this.ac - this.ae > 0 && M.get("c").toString() != null && !"".equals(M.get("c").toString())) {
                    string = b.b.a(b.b.a(b.b.a(50, 1), "$(str)", aV + " " + M.get("c").toString() + " "), "$(str1)", aT);
                    vector2.addElement(string);
                }
                vector2.addElement(b.c.a("lidmsg", this.as));
            }
            this.j = true;
            E = null;
            this.Y = 0;
            this.a(new String[]{b.b.a(20, 0)}, new Vector[]{vector2}, b.b.a(0, 0), "o", "", b.b.a(1, 0), "p", "", b.b.a(0, 0), "p", "", "", this.o);
        }
        this.d(this.aa, 12);
    }

    private int a(int n) {
        b.b.a(this.aa, this.ac);
        Object object = aW;
        if (object == null || ((String)object).equals("") || ((String)object).equals("noid")) {
            object = "lakoo";
        }
        Serializable serializable = new StringBuffer();
        serializable.append("idType=" + (String)object);
        serializable.append("&gc=" + this.w);
        serializable.append("&gv=" + ba);
        serializable.append("&ua=" + d);
        serializable.append("&ua2=" + aL);
        serializable.append("&cp=" + c);
        serializable.append("&rop=" + this.bb);
        serializable.append("&pv=2.1.2");
        serializable.append("&op=" + this.aa);
        serializable.append("&opd=" + this.ab);
        serializable.append("&lb=" + this.ae);
        serializable.append("&ct=" + n);
        serializable.append("&wt=" + br);
        if (!b.c.a("isUpID", an).equals("n")) {
            serializable.append("&lid=" + M.get("c").toString());
        }
        serializable.append("&key=" + R);
        serializable.append("&mobile=" + aJ);
        serializable.append("&sms=" + this.aG);
        serializable.append("&sid=" + aI);
        serializable.append("&lastct=" + this.aY);
        serializable.append("&locale=" + aR[0]);
        serializable.append("&sessionID=" + ap);
        if (Z.equals("POST")) {
            serializable.append("&platform=" + bk);
            serializable.append("&profiles=" + bl);
            serializable.append("&configuration=" + bm);
            serializable.append("&pimVer=" + bn);
            serializable.append("&smsc=" + bo);
            serializable.append("&mmsc=" + bp);
        }
        if (aj != null && !aj.equals("")) {
            serializable.append("&sms_type=" + aj);
            serializable.append("&apid=" + ak);
        }
        Object object2 = new a(ag + "gs/partner/getpayinfo.do", Z, serializable.toString(), bq);
        try {
            if (!"noid".equals(aW)) {
                b.c.a(E, b.b.a(11, 0));
            }
            if ((object2 = ((Hashtable)(object = c.a.a((a)object2, af, ""))).get("contType").toString()) != null && ((String)object2).indexOf("audio/midi") < 0) {
                return -902;
            }
        }
        catch (SecurityException securityException) {
            b.c.a(E, b.b.a(40, 1));
            return -901;
        }
        catch (Exception exception) {
            b.c.a(E, b.b.a(39, 1) + ": " + b.b.a(38, 1));
            return -106;
        }
        if (object == null) {
            b.c.a(E, b.b.a(39, 1) + ": -4 " + b.b.a(37, 1));
            return -4;
        }
        int n2 = Integer.parseInt(((Hashtable)object).get("respCode").toString());
        if (n2 >= 200 && n2 <= 299 && ((Hashtable)object).get("data") != null) {
            this.aG = 0;
            this.i();
            Object object3 = (byte[])((Hashtable)object).get("data");
            object3 = new ByteArrayInputStream((byte[])object3);
            object = new DataInputStream((InputStream)object3);
            try {
                String string;
                b.c.a(E, b.b.a(60, 1));
                int n3 = ((DataInputStream)object).readInt();
                while ((string = ((DataInputStream)object).readUTF()) != null && !"".equals(string)) {
                    String string2 = ((DataInputStream)object).readUTF();
                    this.as.put(string, string2);
                }
                ((FilterInputStream)object).close();
                ((ByteArrayInputStream)object3).close();
                b.c.a(E, b.b.a(36, 1));
                return n3;
            }
            catch (Exception exception) {
                serializable = exception;
                exception.printStackTrace();
                b.c.a(E, b.b.a(39, 1) + ": -6 " + b.b.a(35, 1) + ":" + serializable);
                return -6;
            }
        }
        b.c.a(E, b.b.a(39, 1) + ": -5 " + b.b.a(34, 1));
        b.c.a(E, "respCode==" + n2);
        return -5;
    }

    private static void a(RecordStore recordStore) {
        if (recordStore == null) {
            return;
        }
        try {
            recordStore.closeRecordStore();
            return;
        }
        catch (RecordStoreNotOpenException recordStoreNotOpenException) {
            recordStoreNotOpenException.printStackTrace();
            return;
        }
        catch (RecordStoreException recordStoreException) {
            recordStoreException.printStackTrace();
            return;
        }
    }

    private static byte[] a(int n, byte[] byArray, String string) {
        RecordStore recordStore = null;
        byte[] byArray2 = null;
        recordStore = RecordStore.openRecordStore((String)string, (boolean)false);
        if (byArray == null) {
            byArray2 = new byte[recordStore.getRecordSize(n)];
            recordStore.getRecord(n, byArray2, 0);
        } else {
            recordStore.setRecord(n, byArray, 0, byArray.length);
        }
        b.b.a(recordStore);
        return byArray2;
    }

    private void i() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        int n = ((b)object).ar.size();
        Enumeration enumeration = ((b)object).ar.keys();
        try {
            dataOutputStream.writeInt(n);
            dataOutputStream.writeInt(((b)object).aG);
            dataOutputStream.writeInt(((b)object).aH);
            while (enumeration.hasMoreElements()) {
                String string = (String)enumeration.nextElement();
                byte[] byArray = (byte[])((b)object).ar.get(string);
                dataOutputStream.writeUTF(string);
                dataOutputStream.writeInt(byArray.length);
                dataOutputStream.write(byArray);
            }
            Object object = byteArrayOutputStream.toByteArray();
            b.b.a(3, (byte[])object, "gil_api_private");
            dataOutputStream.close();
            byteArrayOutputStream.close();
            return;
        }
        catch (Exception exception) {
            aN = aO;
            return;
        }
    }

    public static String[] a() {
        Object object = "0";
        Object object2 = "0";
        Object object3 = "0";
        Object object4 = "0";
        Object object5 = "0";
        Object object6 = "0";
        Object object7 = "0";
        Object object8 = "false";
        RecordStore recordStore = null;
        try {
            recordStore = RecordStore.openRecordStore((String)("wappay_gil_api" + b.c.a("rmsName", an)), (String)"lakoo", (String)"\u62c9\u9614\u901a");
            Object[] objectArray = recordStore.getRecord(3);
            String[] stringArray = b.b.a(new String((byte[])objectArray, "UTF-8"), ",");
            objectArray = stringArray;
            if (stringArray != null && objectArray.length > 0) {
                object = objectArray[0];
                object2 = objectArray[1];
                a = Integer.parseInt((String)objectArray[2]);
                b = Integer.parseInt((String)objectArray[3]);
                object3 = objectArray[4];
                object4 = objectArray[5];
                object5 = objectArray[6];
                object6 = objectArray[7];
                object7 = objectArray[8];
                object8 = objectArray[9];
            }
        }
        catch (Exception exception) {}
        b.b.a(recordStore);
        return new String[]{object, object2, String.valueOf(a), String.valueOf(b), object3, object4, object5, object6, object7, object8};
    }

    public static String[] a(MIDlet object, String string) {
        Object object2;
        String string2 = "";
        String string3 = "";
        try {
            object2 = b.b.n();
            string2 = object2[0];
            string3 = object2[1];
        }
        catch (Exception exception) {}
        try {
            if (string2 == null || string2.equals("")) {
                b.b.a(object);
                if (bj != null && !bj.equals("") && string != null && !string.equals("")) {
                    object2 = string + c;
                    while (((String)object2).length() < bj.length() / 2) {
                        object2 = (String)object2 + string;
                    }
                    object = ((String)object2).getBytes();
                    string = "";
                    for (int i = 0; i < bj.length() - 1; i += 2) {
                        int n = 0;
                        n = (byte)b.b.g(bj.substring(i, i + 2)) ^ object[i / 2];
                        string = string + (char)n;
                    }
                    string2 = string.substring(0, string.indexOf("@"));
                    string3 = string.substring(string.indexOf("@") + 1, string.length());
                }
            }
        }
        catch (Exception exception) {}
        return new String[]{string2, string3, R, S, "" + af, aJ, aL};
    }

    public static void a(MIDlet mIDlet) {
        c = mIDlet.getAppProperty("CP");
        c = c == null ? "0" : c.trim();
        d = mIDlet.getAppProperty("UA");
        if (d == null || d.equals("")) {
            int n;
            int n2;
            d = mIDlet.getAppProperty("MIDlet-Install-Notify");
            d = d != null ? ((n2 = d.indexOf("ua=") + 3) >= 0 ? ((n = d.indexOf("&", n2)) >= 0 ? d.substring(n2, n) : "untrust") : "untrust") : "untrust";
        }
        ba = (ba = mIDlet.getAppProperty("MIDlet-Version")) == null ? "1" : ba.trim();
        bj = mIDlet.getAppProperty("key");
        b.b.j();
        aj = mIDlet.getAppProperty("sms_type");
        ak = mIDlet.getAppProperty("ApplicationID");
    }

    private static void j() {
        try {
            bk = System.getProperty("microedition.platform");
            bl = System.getProperty("microedition.profiles");
            bm = System.getProperty("microedition.configuration");
            bn = System.getProperty("microedition.pim.version");
            bo = System.getProperty("wireless.messaging.sms.smsc").trim();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public static void a(String string, String string2, boolean bl) {
        b.b.c(string, string2, bl);
    }

    private void k() {
        try {
            Object object = b.b.a(3, null, "gil_api_private");
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream((byte[])object);
            DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
            int n = dataInputStream.readInt();
            this.aG = dataInputStream.readInt();
            this.aH = dataInputStream.readInt();
            for (int i = 0; i < n; ++i) {
                object = dataInputStream.readUTF();
                boolean bl = false;
                byte[] byArray = new byte[dataInputStream.readInt()];
                dataInputStream.readFully(byArray);
                this.ar.put(object, byArray);
            }
            dataInputStream.close();
            byteArrayInputStream.close();
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }

    private boolean d(String object) {
        if ((object = this.ar.get(object)) == null) {
            return false;
        }
        object = (byte[])object;
        try {
            object = new ByteArrayInputStream((byte[])object);
            DataInputStream dataInputStream = new DataInputStream((InputStream)object);
            try {
                au = dataInputStream.readInt();
            }
            catch (Exception exception) {}
            this.av = dataInputStream.readUTF();
            this.aw = dataInputStream.readUTF();
            this.aE = dataInputStream.readInt();
            this.aF = dataInputStream.readInt();
            this.aD = dataInputStream.readInt();
            this.ax = dataInputStream.readUTF();
            this.ay = dataInputStream.readUTF();
            this.az = dataInputStream.readUTF();
            this.aA = dataInputStream.readUTF();
            this.aB = dataInputStream.readUTF();
            this.aC = dataInputStream.readUTF();
            an.put("addtimes", dataInputStream.readUTF());
            dataInputStream.close();
            ((ByteArrayInputStream)object).close();
            return true;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return false;
        }
    }

    private void d(String string, int n) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt(n);
            dataOutputStream.writeUTF(this.av);
            dataOutputStream.writeUTF(this.aw);
            dataOutputStream.writeInt(this.aE);
            dataOutputStream.writeInt(this.aF);
            dataOutputStream.writeInt(this.aD);
            dataOutputStream.writeUTF(this.ax);
            dataOutputStream.writeUTF(this.ay);
            dataOutputStream.writeUTF(this.az);
            dataOutputStream.writeUTF(this.aA);
            dataOutputStream.writeUTF(this.aB);
            dataOutputStream.writeUTF(this.aC);
            dataOutputStream.writeUTF(b.c.a("addtimes", an));
            this.ar.put(string, byteArrayOutputStream.toByteArray());
            dataOutputStream.close();
            byteArrayOutputStream.close();
            this.i();
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }

    private static void l() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        int n = aq.size();
        Enumeration enumeration = aq.keys();
        try {
            dataOutputStream.writeInt(n);
            while (enumeration.hasMoreElements()) {
                String string = (String)enumeration.nextElement();
                int n2 = b.b.e(string);
                long l = b.b.f(string);
                dataOutputStream.writeUTF(string);
                dataOutputStream.writeInt(n2);
                dataOutputStream.writeLong(l);
            }
            byte[] byArray = byteArrayOutputStream.toByteArray();
            b.b.a(1, byArray, "gil_api_private");
            dataOutputStream.close();
            byteArrayOutputStream.close();
            return;
        }
        catch (Exception exception) {
            aN = aO;
            return;
        }
    }

    private static int e(String string) {
        if ((string = aq.get(string)) != null) {
            return (Integer)((Object)string);
        }
        return 0;
    }

    private static long f(String string) {
        if ((string = at.get(string)) != null) {
            return (Long)((Object)string);
        }
        return System.currentTimeMillis();
    }

    private static void m() {
        Object object = b.b.a(1, null, "gil_api_private");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream((byte[])object);
        DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
        int n = dataInputStream.readInt();
        for (int i = 0; i < n; ++i) {
            object = dataInputStream.readUTF();
            int n2 = dataInputStream.readInt();
            long l = dataInputStream.readLong();
            aq.put(object, new Integer(n2));
            at.put(object, new Long(l));
        }
        dataInputStream.close();
        byteArrayInputStream.close();
    }

    public static void a(String string, int n) {
        aq.put(string, new Integer(n));
        b.b.l();
    }

    public static void b() {
        if (bs) {
            long l = System.currentTimeMillis();
            E = b.c.a("n", k, b.b.l, p);
            b.c.a(E, "\u6b63\u5728\u521d\u59cb\u5316\u6570\u636e\uff0c\u8bf7\u7a0d\u7b49");
            Object object = null;
            Object object2 = new byte[1024];
            try {
                RecordStore.deleteRecordStore((String)"gil_api_private");
            }
            catch (Exception exception) {}
            try {
                object = RecordStore.openRecordStore((String)"gil_api_private", (boolean)true);
                object.addRecord((byte[])object2, 0, 200);
                object.addRecord((byte[])object2, 0, 100);
                object.addRecord((byte[])object2, 0, 700);
                object.addRecord((byte[])object2, 0, 1);
                object.addRecord((byte[])object2, 0, 1);
                object.addRecord((byte[])object2, 0, 1);
                object.addRecord((byte[])object2, 0, 1);
            }
            catch (Exception exception) {
                aN = aO;
            }
            b.b.a(object);
            try {
                RecordStore.deleteRecordStore((String)("wappay_gil_api" + b.c.a("rmsName", an)));
            }
            catch (Exception exception) {}
            try {
                object = RecordStore.openRecordStore((String)("wappay_gil_api" + b.c.a("rmsName", an)), (boolean)true, (int)1, (boolean)false);
                if (bs) {
                    object.addRecord((byte[])object2, 0, 1);
                    object.addRecord((byte[])object2, 0, 100);
                }
            }
            catch (Exception exception) {
                aQ = false;
            }
            try {
                object = RecordStore.openRecordStore((String)("wappay_gil_api" + b.c.a("rmsName", an)), (String)"lakoo", (String)"\u62c9\u9614\u901a");
                object2 = object;
                object2 = new ByteArrayInputStream(object2.getRecord(2));
                DataInputStream dataInputStream = new DataInputStream((InputStream)object2);
                M.put("c", dataInputStream.readUTF());
                N.put("c", dataInputStream.readUTF());
                af = dataInputStream.readBoolean();
                dataInputStream.readBoolean();
                aJ = dataInputStream.readUTF();
                dataInputStream.readInt();
                aL = dataInputStream.readUTF();
                dataInputStream.close();
                ((ByteArrayInputStream)object2).close();
            }
            catch (Exception exception) {}
            b.b.a(object);
            object2 = "";
            object = "";
            try {
                object2 = M.get("c").toString();
                object = N.get("c").toString();
            }
            catch (Exception exception) {}
            if (aN == 0) {
                aI = System.currentTimeMillis();
                b.b.l();
                b.b.c((String)object2, (String)object, af);
            }
            if (System.currentTimeMillis() - l < 1000L) {
                b.c.a(1000L - (System.currentTimeMillis() - l));
            }
            bs = false;
            E = null;
        }
    }

    private static void c(String string, String string2, boolean bl) {
        Object object = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream((OutputStream)object);
        af = bl;
        Object object2 = null;
        try {
            if (string == null) {
                string = "";
            }
            if (string2 == null) {
                string2 = "";
            }
            dataOutputStream.writeUTF(string);
            dataOutputStream.writeUTF(string2);
            dataOutputStream.writeBoolean(af);
            dataOutputStream.writeBoolean(af);
            dataOutputStream.writeUTF(aJ);
            dataOutputStream.writeInt(aK);
            dataOutputStream.writeUTF(aL);
            object2 = ((ByteArrayOutputStream)object).toByteArray();
            b.b.a(2, (byte[])object2, "gil_api_private");
            dataOutputStream.close();
            ((ByteArrayOutputStream)object).close();
        }
        catch (Exception exception) {
            aN = aO;
        }
        try {
            if (aQ) {
                String string3 = object2;
                object2 = "wappay_gil_api" + b.c.a("rmsName", an);
                string2 = string3;
                boolean bl2 = false;
                RecordStore recordStore = null;
                recordStore = RecordStore.openRecordStore((String)object2, (boolean)false, (int)1, (boolean)false);
                if (string2 == null) {
                    boolean bl3 = false;
                    object = new byte[recordStore.getRecordSize(2)];
                    recordStore.getRecord(2, (byte[])object, 0);
                } else {
                    recordStore.setRecord(2, (byte[])string2, 0, ((String)string2).length);
                }
                b.b.a(recordStore);
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    private static String[] n() {
        String[] stringArray = new String[2];
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(b.b.a(2, null, "gil_api_private"));
        DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
        stringArray[0] = dataInputStream.readUTF();
        stringArray[1] = dataInputStream.readUTF();
        af = dataInputStream.readBoolean();
        dataInputStream.readBoolean();
        aJ = dataInputStream.readUTF();
        aK = dataInputStream.readInt();
        aL = dataInputStream.readUTF();
        dataInputStream.close();
        byteArrayInputStream.close();
        try {
            if ((M == null || M.get("c") == null || M.get("c").equals("")) && b.c.a("proxy", an).toLowerCase().equals("true")) {
                af = true;
            }
            if (b.c.a("method", an).toLowerCase().equals("get")) {
                Z = "GET";
            }
        }
        catch (Exception exception) {}
        return stringArray;
    }

    public final void commandAction(Command command, Displayable displayable) {
        if (displayable != this.U) {
            return;
        }
        if (this.U == null) {
            return;
        }
        if (command == this.W || command == this.V || command == null) {
            this.X = command;
            this.T = false;
            return;
        }
    }

    protected final void pointerPressed(int n, int n2) {
        int n3;
        int n4;
        if (E != null) {
            String[] stringArray = E.get("a").toString();
            if (stringArray == "a") {
                stringArray = (String[])E.get("c");
                int n5 = Integer.parseInt(E.get("r").toString());
                int n6 = Integer.parseInt(E.get("q").toString());
                int n7 = Integer.parseInt(E.get("d").toString());
                int n8 = Integer.parseInt(E.get("m").toString());
                int n9 = n6 / stringArray.length;
                if (n >= n7 && n <= n7 + n5 && n2 >= n8 && n2 <= n8 + n6) {
                    for (n5 = 0; n5 < stringArray.length; ++n5) {
                        if (n2 <= n8 + n9 * n5 || n2 >= n8 + n9 * (n5 + 1)) continue;
                        this.d(((String[])E.get("e"))[n5], ((String[])E.get("f"))[n5]);
                        E = null;
                        break;
                    }
                }
                if (E != null) {
                    n5 = Integer.parseInt(E.get("t").toString());
                    if (n2 >= l - p && n <= k / 3) {
                        this.d(((String[])E.get("e"))[n5], ((String[])E.get("f"))[n5]);
                        E = null;
                        return;
                    }
                    if (n2 >= l - p && n >= k - k / 3) {
                        this.d("u", "");
                        E = null;
                    }
                }
                return;
            }
            if (stringArray == "b" && E.get("v").toString() == "y") {
                E = null;
            }
            return;
        }
        int n10 = n2;
        int n11 = n;
        b b2 = this;
        if (b2.z != null) {
            for (int i = 0; i < b2.z.size(); ++i) {
                Hashtable hashtable = (Hashtable)b2.z.elementAt(i);
                int n12 = Integer.parseInt(hashtable.get("d").toString());
                int n13 = Integer.parseInt(hashtable.get("m").toString());
                int n14 = Integer.parseInt(hashtable.get("r").toString());
                int n15 = Integer.parseInt(hashtable.get("q").toString());
                if (n11 < n12 || n11 > n12 + n14 || n10 < n13 || n10 > n13 + n15) continue;
                n4 = i;
                break;
            }
        } else {
            n4 = n3 = -1;
        }
        if (n4 >= 0 && n2 < l - p) {
            this.x = (Hashtable)this.y.elementAt(n3);
            this.A = (byte)3;
            return;
        }
        n10 = n2;
        n11 = n;
        b b3 = this;
        if (n10 >= l - p && n11 <= k / 3) {
            b3.d(b3.u.get("e").toString(), b3.u.get("f").toString());
            return;
        }
        if (n10 >= l - p && n11 >= k - k / 3) {
            b3.d(b3.v.get("e").toString(), b3.v.get("f").toString());
        }
    }

    protected final void keyPressed(int n) {
        int n2;
        block23: {
            block26: {
                block25: {
                    String string;
                    block24: {
                        n2 = 0;
                        try {
                            n2 = this.getGameAction(n);
                        }
                        catch (Exception exception) {}
                        if ((n == -6 || n == -21 || n == 21 || n == a && a != 0) && n2 != 6 && n2 != 1 && n2 != 2 && n2 != 5) {
                            n2 = 9;
                        }
                        if ((n == -7 || n == -22 || n == 22 || n == b && b != 0) && n2 != 6 && n2 != 1 && n2 != 2 && n2 != 5) {
                            n2 = 10;
                        }
                        if (this.A == 4 || this.A == 5) {
                            return;
                        }
                        if (E == null) break block23;
                        string = E.get("a").toString();
                        if (string != "a") break block24;
                        n = ((String[])E.get("c")).length;
                        int n3 = Integer.parseInt(E.get("t").toString());
                        switch (n2) {
                            case 8: 
                            case 9: {
                                this.d(((String[])E.get("e"))[n3], ((String[])E.get("f"))[n3]);
                                break block25;
                            }
                            case 10: {
                                E = null;
                                return;
                            }
                            case 1: {
                                if (n3 > 0) {
                                    --n3;
                                }
                                E.put("t", String.valueOf(n3));
                                return;
                            }
                            case 6: {
                                if (n3 < n - 1) {
                                    ++n3;
                                }
                                E.put("t", String.valueOf(n3));
                            }
                            default: {
                                return;
                            }
                        }
                    }
                    if (string != "b" || E.get("v").toString() != "y" || n2 != 9 && n2 != 10 && n2 != 8) break block26;
                }
                E = null;
            }
            return;
        }
        switch (n2) {
            case 6: {
                this.A = 1;
                break;
            }
            case 1: {
                this.A = (byte)2;
                break;
            }
            case 8: {
                this.A = (byte)3;
                break;
            }
            case 9: {
                this.d(this.u.get("e").toString(), this.u.get("f").toString());
                break;
            }
            case 10: {
                this.d(this.v.get("e").toString(), this.v.get("f").toString());
            }
        }
        this.B = System.currentTimeMillis();
    }

    private void d(String object, String string) {
        if (object == "p") {
            ((b)((Object)string5)).C = false;
            return;
        }
        if (object == "o") {
            ((b)((Object)string5)).A = (byte)3;
            return;
        }
        if (object == "r") {
            if (string == ((b)((Object)string5)).G) {
                object = "r";
                string = ((b)((Object)string5)).F;
                if (((b)((Object)string5)).bf == ((b)((Object)string5)).bh) {
                    object = "p";
                    string = "";
                } else if (((b)((Object)string5)).bf == ((b)((Object)string5)).bi) {
                    object = "p";
                    string = "";
                } else if (!b.c.a("sids", an).equals("")) {
                    object = "r";
                    string = ((b)((Object)string5)).J;
                }
                String string2 = string;
                Object object2 = object;
                string = "";
                object = "o";
                ((b)((Object)string5)).d();
                R = "";
                Vector<Hashtable> vector = new Vector<Hashtable>();
                vector.addElement(b.c.a("n", b.b.a(6, 1), 5, "", "", b.c.c, "", b.c.b, ((b)((Object)string5)).s[0], -1, -1, b.c.d, 0));
                ((b)((Object)string5)).t.addElement(b.c.a(vector, k, p, ((b)((Object)string5)).s[6], -1, "n", "", ""));
                b.c.a(((b)((Object)string5)).t, 2, -1, k);
                vector = new Vector<Hashtable>();
                vector.addElement(b.c.a("n", aV + "\uff1a", 5, "", "", b.c.c, "", b.c.a, ((b)((Object)string5)).s[1], -1, -1, b.c.e, 0));
                ((b)((Object)string5)).t.addElement(b.c.a(vector, k, p, -1, -1, "n", "", ""));
                vector = new Vector<Hashtable>();
                vector.addElement(M);
                ((b)((Object)string5)).t.addElement(b.c.a(vector, k, p, -1, -1, "n", "", ""));
                b.c.a(((b)((Object)string5)).t, 5, -1, k);
                vector = new Vector<Hashtable>();
                vector.addElement(b.c.a("n", b.b.a(5, 1) + "\uff1a", 5, "", "", b.c.c, "", b.c.a, ((b)((Object)string5)).s[1], -1, -1, b.c.e, 0));
                ((b)((Object)string5)).t.addElement(b.c.a(vector, k, p, -1, -1, "n", "", ""));
                vector = new Vector<Hashtable>();
                vector.addElement(N);
                ((b)((Object)string5)).t.addElement(b.c.a(vector, k, p, -1, -1, "n", "", ""));
                b.c.a(((b)((Object)string5)).t, 15, -1, k);
                vector = new Vector<Hashtable>();
                vector.addElement(b.c.a("y", b.b.a(0, 0), 5, "m", String.valueOf(2), b.c.c, "", b.c.b, ((b)((Object)string5)).s[1], ((b)((Object)string5)).s[4], -1, b.c.e, k - 10));
                ((b)((Object)string5)).t.addElement(b.c.a(vector, k, p, -1, -1, "n", "", ""));
                if (((b)((Object)string5)).i && ((b)((Object)string5)).ai.length() > 0) {
                    b.c.a(((b)((Object)string5)).t, 5, -1, k);
                    vector = new Vector<Hashtable>();
                    vector.addElement(b.c.a("y", b.b.a(7, 1), 5, "m", String.valueOf(5), b.c.c, "", b.c.b, ((b)((Object)string5)).s[1], ((b)((Object)string5)).s[4], -1, b.c.e, k - 10));
                    ((b)((Object)string5)).t.addElement(b.c.a(vector, k, p, -1, -1, "n", "", ""));
                }
                b.c.a(((b)((Object)string5)).u, b.b.a(0, 0), (String)object, string);
                b.c.a(((b)((Object)string5)).v, b.b.a(1, 0), (String)object2, string2);
                ((b)((Object)string5)).A = (byte)4;
                return;
            }
            if (string == ((b)((Object)string5)).F) {
                ((b)((Object)string5)).e();
                return;
            }
            if (string == ((b)((Object)string5)).H) {
                object = "r";
                string = ((b)((Object)string5)).F;
                if (!b.c.a("sids", an).equals("")) {
                    object = "p";
                    string = "";
                }
                String string3 = string;
                Object object3 = object;
                string = "";
                object = "o";
                ((b)((Object)string5)).d();
                Vector<Hashtable> vector = new Vector<Hashtable>();
                vector.addElement(b.c.a("n", b.b.a(3, 1), 5, "", "", b.c.c, "", b.c.b, ((b)((Object)string5)).s[0], -1, -1, b.c.d, 0));
                ((b)((Object)string5)).t.addElement(b.c.a(vector, k, p, ((b)((Object)string5)).s[6], -1, "n", "", ""));
                b.c.a(((b)((Object)string5)).t, 2, -1, k);
                String[] stringArray = b.b.a(b.c.a("msg", ((b)((Object)string5)).as), b.c.a, k - 10);
                for (int i = 0; i < stringArray.length; ++i) {
                    vector = new Vector<Hashtable>();
                    vector.addElement(b.c.a("n", stringArray[i], 5, "", "", b.c.c, "", b.c.a, ((b)((Object)string5)).s[1], -1, -1, b.c.d, 0));
                    ((b)((Object)string5)).t.addElement(b.c.a(vector, k, p, ((b)((Object)string5)).s[2], -1, "n", "", ""));
                }
                b.c.a(((b)((Object)string5)).t, 5, -1, k);
                stringArray = b.b.a(b.c.a("fee_desc", ((b)((Object)string5)).as), ",");
                String[] stringArray2 = b.b.a(b.c.a("fee", ((b)((Object)string5)).as), ",");
                for (int i = 0; i < stringArray.length; ++i) {
                    vector = new Vector<Hashtable>();
                    vector.addElement(b.c.a("y", stringArray[i], 0, "r", ((b)((Object)string5)).I, b.c.c, stringArray2[i], b.c.b, ((b)((Object)string5)).s[1], ((b)((Object)string5)).s[4], -1, b.c.e, k));
                    ((b)((Object)string5)).t.addElement(b.c.a(vector, k, p, -1, -1, "n", "", ""));
                    b.c.a(((b)((Object)string5)).t, 2, -1, k);
                }
                b.c.a(((b)((Object)string5)).u, b.b.a(0, 0), (String)object, string);
                b.c.a(((b)((Object)string5)).v, b.b.a(1, 0), (String)object3, string3);
                ((b)((Object)string5)).A = (byte)4;
                return;
            }
            if (string == ((b)((Object)string5)).I) {
                ((b)((Object)string5)).aZ = ((b)((Object)string5)).x.get("s").toString();
                ((b)((Object)string5)).a(3, b.b.a(3, 1), "o", "", "r", ((b)((Object)string5)).H, 7);
                return;
            }
            if (string == ((b)((Object)string5)).L) {
                object = "r";
                string = ((b)((Object)string5)).F;
                if (!b.c.a("sids", an).equals("")) {
                    object = "p";
                    string = "";
                }
                ((b)((Object)string5)).a(4, b.b.a(4, 1), "o", "", (String)object, string, 10);
                return;
            }
            if (string == ((b)((Object)string5)).J) {
                ((b)((Object)string5)).w();
                return;
            }
        } else {
            if (object == "t") {
                int n = Integer.parseInt(string);
                if (n == 1 || n == 0 || n == 14) {
                    ((b)((Object)string5)).aX = n;
                    ((b)((Object)string5)).d("r", ((b)((Object)string5)).G);
                    return;
                }
                if (n == 2 || n == 3 || n == 4) {
                    ((b)((Object)string5)).aX = n;
                    ((b)((Object)string5)).Y = (byte)3;
                    ((b)((Object)string5)).A = (byte)4;
                    return;
                }
                if (n == 12) {
                    ((b)((Object)string5)).aX = n;
                    ((b)((Object)string5)).Y = (byte)3;
                    ((b)((Object)string5)).A = (byte)4;
                }
                return;
            }
            if (object == "u") {
                E = null;
                return;
            }
            if (object == "v") {
                try {
                    object = b.b.n();
                    if (M != null) {
                        M.put("c", object[0]);
                    }
                    if (N != null) {
                        N.put("c", object[1]);
                    }
                    af = string == "y";
                    ((b)((Object)string5)).x.put("c", b.b.a(26, 0) + ":" + (af ? b.b.a(27, 0) : b.b.a(28, 0)).toString());
                    E = null;
                    String string4 = object[0];
                    boolean bl = af;
                    object = object[1];
                    String string5 = string4;
                    b.b.c(string4, (String)object, bl);
                    return;
                }
                catch (Exception exception) {
                    return;
                }
            }
        }
    }

    private void o() {
        if (((b)((Object)string)).x != null && ((b)((Object)string)).x.get("s") != null && ((b)((Object)string)).x.get("s").toString().length() > 0 && E == null) {
            String string = ((b)((Object)string)).x.get("s").toString();
            if (string.startsWith("SHOW0:")) {
                E = b.c.a("n", k, l, p);
                b.c.a(E, string.substring(6, string.length()));
                E.put("v", "y");
                return;
            }
            if (string.startsWith("SHOW1:")) {
                E = b.c.a("n", k, l, p);
                b.c.a(E, string.substring(6, string.length()));
                E.put("v", "y");
            }
        }
    }

    private void a(Hashtable stringArray, int n, int n2, int n3, int n4) {
        if (this.y == null) {
            return;
        }
        if (this.A == 5 && stringArray != null) {
            this.y.addElement(stringArray);
            this.z.addElement(b.c.a(n3, n, n4, n2));
            return;
        }
        if (this.x == null && this.y != null && this.y.size() > 0) {
            this.x = (Hashtable)this.y.elementAt(0);
            this.o();
        }
        if (System.currentTimeMillis() - this.B < 50L) {
            return;
        }
        if (this.A == 1) {
            int n5 = this.p();
            if (n5 < 0) {
                if (this.q + this.D > l - p) {
                    this.D -= p;
                }
                this.A = (byte)4;
                return;
            }
            if (n5 < this.y.size() - 1) {
                this.x = (Hashtable)this.y.elementAt(n5 + 1);
                this.A = (byte)4;
                this.o();
            }
            if (n5 == this.y.size() - 1) {
                if (this.q + this.D > l - p) {
                    this.D -= p;
                }
                this.A = (byte)4;
            }
            return;
        }
        if (this.A == 2) {
            int n6 = this.p();
            if (n6 < 0) {
                if (this.D < 0) {
                    this.D += p;
                }
                this.A = (byte)4;
                return;
            }
            if (n6 == 0) {
                if (this.D < 0) {
                    this.D += p;
                }
                this.A = (byte)4;
            }
            if (n6 > 0) {
                this.x = (Hashtable)this.y.elementAt(n6 - 1);
                this.A = (byte)4;
                this.o();
            }
            return;
        }
        if (this.x == null || this.x != stringArray) {
            return;
        }
        if (this.A == 3) {
            stringArray = this.x.get("e").toString();
            String[] stringArray2 = this.x.get("f").toString();
            if (stringArray == "q") {
                if (stringArray2.equals("payList")) {
                    stringArray = new String[this.bd.length];
                    for (int i = 0; i < stringArray.length; ++i) {
                        stringArray[i] = "t";
                    }
                    E = b.c.a(0, this.bd, stringArray, this.bc);
                } else if (stringArray2.equals("connList")) {
                    E = b.c.a(0, new String[]{b.b.a(27, 0), b.b.a(28, 0)}, new String[]{"v", "v"}, new String[]{"y", "n"});
                } else if (stringArray2.equals("localeList2")) {
                    stringArray = new String[this.be.length];
                    stringArray2 = new String[this.be.length];
                    for (n2 = 0; n2 < stringArray.length; ++n2) {
                        stringArray[n2] = "t";
                        stringArray2[n2] = String.valueOf(2);
                    }
                    E = b.c.a(0, this.be, stringArray, stringArray2);
                } else if (stringArray2.equals("localeList1")) {
                    stringArray = new String[this.be.length];
                    stringArray2 = new String[this.be.length];
                    for (n2 = 0; n2 < stringArray.length; ++n2) {
                        stringArray[n2] = "t";
                        stringArray2[n2] = String.valueOf(2);
                    }
                    E = b.c.a(0, this.be, stringArray, stringArray2);
                }
            } else {
                if (stringArray == "n") {
                    Command command = this.W;
                    Command command2 = this.V;
                    n3 = Integer.parseInt(this.x.get("n").toString());
                    String string = this.x.get("s").toString();
                    stringArray2 = this.x.get("c").toString();
                    stringArray = this;
                    if (!string.equals("money") && !string.equals("cardno")) {
                        string.equals("cardpwd");
                    }
                    stringArray2 = new TextBox(string, (String)stringArray2, n3, 0);
                    stringArray2.addCommand(command2);
                    stringArray2.addCommand(command);
                    stringArray2.setCommandListener((CommandListener)stringArray);
                    this.U = stringArray2;
                    this.A = (byte)-1;
                    this.Y = 1;
                    return;
                }
                if (stringArray == "m") {
                    this.A = (byte)-1;
                    this.Y = (byte)Integer.parseInt((String)stringArray2);
                    return;
                }
                if (stringArray == "p") {
                    this.C = false;
                    return;
                }
                if (stringArray == "t") {
                    this.d("t", (String)stringArray2);
                    return;
                }
                if (stringArray == "r") {
                    this.d("r", (String)stringArray2);
                    return;
                }
            }
            this.A = (byte)4;
        }
    }

    private int p() {
        if (this.y == null || this.y.size() == 0) {
            return -1;
        }
        for (int i = 0; i < this.y.size(); ++i) {
            if (this.y.elementAt(i) != this.x) continue;
            return i;
        }
        return -1;
    }

    private int q() {
        String string;
        if (E == null) {
            E = b.c.a("n", k, l, p);
        }
        if (!aW.equals("noid")) {
            b.c.a(E, b.b.a(54, 1) + aV + "\uff0c" + b.b.a(31, 1) + ":" + (af ? b.b.a(32, 1) : b.b.a(33, 1)).toString());
        }
        if (b.b.h(string = this.a(aJ, this.w, this.bb, af)) == -106) {
            af = !af;
            string = this.a(aJ, this.w, this.bb, af);
        }
        if (b.b.h(string) < 0) {
            b.c.a(E, b.b.a(55, 1) + ": " + b.b.h(string));
            return b.b.h(string);
        }
        M.put("c", b.b.b(string, 2));
        N.put("c", b.b.b(string, 3));
        R = b.b.b(string, 4);
        b.b.c(b.b.b(string, 2), b.b.b(string, 3), af);
        return 0;
    }

    private String a(String string, String string2, String object, boolean bl) {
        Object object2 = ((b)object2).ai;
        boolean bl2 = false;
        if (((String)object2).indexOf("{") >= 0 && ((String)object2).indexOf("}") >= 0) {
            object2 = b.b.a((String)object2, "{gc}", string2);
            bl2 = true;
        }
        object = new Hashtable<String, Object>();
        ((Hashtable)object).put("api.url", object2);
        ((Hashtable)object).put("gamecode", string2);
        return b.b.a((Hashtable)object, bl, Z, bl2);
    }

    private int r() {
        String string;
        int n;
        if (E == null) {
            E = b.c.a("n", k, l, p);
        }
        if (M.get("c").equals("") || N.get("c").equals("")) {
            b.c.a(E, b.b.a(23, 0));
            return -1;
        }
        if (!aW.equals("noid")) {
            b.c.a(E, b.b.a(26, 1) + "\uff0c" + b.b.a(31, 1) + ":" + (af ? b.b.a(32, 1) : b.b.a(33, 1)).toString());
        }
        if ((n = b.b.h(string = this.a(M.get("c").toString(), N.get("c").toString(), this.w, c, d, af))) == -106) {
            af = !af;
            string = this.a(M.get("c").toString(), N.get("c").toString(), this.w, c, d, af);
            n = b.b.h(string);
        }
        if (n < 0) {
            R = "";
            if ((string = b.b.b(string, 2)) != null && string.length() > 0) {
                b.c.a(E, string.trim() + "(" + n + ")");
            } else {
                b.c.a(E, b.b.a(24, 1) + "(" + n + ")");
            }
            this.i = true;
            this.d("r", this.G);
            return n;
        }
        if ((string = b.b.b(string, 2)) == null) {
            R = "";
            b.c.a(E, b.b.a(24, 1));
            return -1;
        }
        R = string;
        b.b.c(M.get("c").toString(), N.get("c").toString(), af);
        return n;
    }

    private String a(String string, String string2, String string3, String string4, String object, boolean bl) {
        if (string == null || string2 == null || string3 == null || string3.equals("") || string4 == null) {
            return "-1," + b.b.a(29, 1);
        }
        Object object2 = ((b)object2).ah;
        boolean bl2 = false;
        if (((String)object2).indexOf("{") >= 0 && ((String)object2).indexOf("}") >= 0) {
            object2 = b.b.a(b.b.a(b.b.a((String)object2, "{name}", string), "{pwd}", string2), "{gc}", string3);
            bl2 = true;
        }
        object = new Hashtable<String, Object>();
        ((Hashtable)object).put("api.url", object2);
        ((Hashtable)object).put("userid", string);
        ((Hashtable)object).put("pwd", string2);
        ((Hashtable)object).put("gamecode", string3);
        return b.b.a((Hashtable)object, bl, Z, bl2);
    }

    private static String a(int n, int n2) {
        String string = "";
        try {
            switch (n2) {
                case 0: {
                    string = al[n];
                    break;
                }
                case 1: {
                    string = am[n];
                }
            }
        }
        catch (Exception exception) {}
        return string;
    }

    private static void s() {
        if (an == null || al == null || am == null) {
            String[] stringArray;
            String[] stringArray2;
            try {
                an = new Hashtable();
                stringArray2 = new Vector();
                stringArray = new Vector();
                String[] stringArray3 = b.b.a("/payInfo.ini");
                if (!stringArray3.equals("")) {
                    stringArray3 = b.b.a((String)stringArray3, "\r\n");
                    int n = 0;
                    block11: for (int i = 0; i < stringArray3.length; ++i) {
                        String string = stringArray3[i];
                        if (string == null) continue;
                        if (string.indexOf("[Settings]") >= 0) {
                            n = 2;
                            continue;
                        }
                        if (string.indexOf("[Language1]") >= 0) {
                            n = 3;
                            continue;
                        }
                        if (string.indexOf("[Language2]") >= 0) {
                            n = 5;
                            continue;
                        }
                        switch (n) {
                            case 2: {
                                int n2;
                                if (string.equals("") || (n2 = string.indexOf("=")) < 0) continue block11;
                                String string2 = string.substring(0, n2);
                                string = string.substring(n2 + 1, string.length());
                                an.put(string2, string);
                                continue block11;
                            }
                            case 3: {
                                stringArray2.addElement(string);
                                continue block11;
                            }
                            case 5: {
                                stringArray.addElement(string);
                            }
                        }
                    }
                }
                al = new String[stringArray2.size()];
                stringArray2.copyInto(al);
                am = new String[stringArray.size()];
                stringArray.copyInto(am);
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
            b.b.j();
            try {
                stringArray2 = b.b.a(b.c.a("smsclist", an), "|");
                stringArray = b.b.a(b.c.a("localelist", an), "|");
                if (stringArray2 != null && stringArray2.length > 0 && stringArray2.length == stringArray.length) {
                    for (int i = 0; i < stringArray2.length; ++i) {
                        if (!bo.startsWith(stringArray2[i]) && !bo.startsWith("+" + stringArray2[i])) continue;
                        an.put("locale", stringArray[i]);
                    }
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
            try {
                stringArray2 = b.b.a(b.c.a("smscheck", an), ";");
                if (stringArray2 != null && stringArray2.length > 0) {
                    for (int i = 0; i < stringArray2.length; ++i) {
                        String[] stringArray4 = b.b.a(stringArray2[i], "|");
                        if (!bo.startsWith(stringArray4[0]) && !bo.startsWith("+" + stringArray4[0])) continue;
                        an.put("sids", stringArray4[1]);
                        an.put("locale", stringArray4[2]);
                        an.put("showlocals", "n");
                        if (stringArray4.length < 4) break;
                        if (stringArray4[4] != null && !stringArray4[4].equals("")) {
                            b.b.al[12] = stringArray4[4];
                        }
                        if (stringArray4[3] != null && !stringArray4[3].equals("")) {
                            b.b.al[9] = stringArray4[3];
                        }
                        if (stringArray4[5] == null || stringArray4[5].equals("")) break;
                        b.b.al[8] = stringArray4[5];
                        return;
                    }
                }
                return;
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    public static String a(String string, String string2, String string3) {
        if (null == string || "".equals(string) || null == string2 || "".equals(string2)) {
            return string;
        }
        String string4 = "";
        int n = 0;
        int n2 = 0;
        while ((n2 = string.indexOf(string2, n)) != -1) {
            string4 = string4 + string.substring(n, n2);
            string4 = string4 + string3;
            n = n2 + string2.length();
        }
        if (n != string.length()) {
            string4 = string4 + string.substring(n);
        }
        return string4;
    }

    public static String[] a(String string, String string2) {
        if (string == null || string.trim().length() == 0) {
            return null;
        }
        if (string.equals("") || string2.equals("")) {
            return null;
        }
        try {
            boolean bl = false;
            Vector<String> vector = new Vector<String>();
            Object var2_3 = null;
            int n = 0;
            int n2 = string.indexOf(string2);
            if (n2 == -1) {
                return new String[]{string};
            }
            while (n2 < string.length() && n2 != -1) {
                String string3 = string.substring(n, n2);
                vector.addElement(string3);
                n = n2 + string2.length();
                n2 = string.indexOf(string2, n2 + string2.length());
            }
            vector.addElement(string.substring(n + 1 - string2.length()));
            Object[] objectArray = new String[vector.size()];
            vector.copyInto(objectArray);
            return objectArray;
        }
        catch (Exception exception) {
            return null;
        }
    }

    public static String[] a(String object, Font font, int n) {
        if (object == null || font == null) {
            return new String[]{"BUG split: " + (String)object};
        }
        StringBuffer stringBuffer = new StringBuffer((String)object);
        char[] cArray = ((String)object).toCharArray();
        object = cArray;
        int n2 = cArray.length;
        int n3 = 0;
        int n4 = 0;
        int n5 = 0;
        for (int i = 0; i < n2; ++i) {
            if (object[i] == 10) {
                ++n4;
                n3 = 0;
                continue;
            }
            if ((n3 += font.charWidth((char)object[i])) <= n) continue;
            stringBuffer.insert(i + n5, '\n');
            ++n4;
            ++n5;
            n3 = font.charWidth((char)object[i]);
        }
        stringBuffer.append('\n');
        return b.b.a(stringBuffer.toString(), '\n', ++n4);
    }

    private static String[] a(String string, char c2, int n) {
        if (n <= 0) {
            n = 1;
            c2 = (char)-1;
            while (true) {
                int n2 = string.indexOf(10, c2 + '\u0001');
                c2 = (char)n2;
                if (n2 < 0) break;
                ++n;
            }
            if (n < 0) {
                return new String[]{string};
            }
        }
        String[] stringArray = new String[n];
        for (int i = 0; i < n; ++i) {
            int n3 = string.indexOf(10);
            if (n3 == -1) {
                stringArray[i] = string;
                continue;
            }
            stringArray[i] = string.substring(0, n3);
            string = string.substring(n3 + 1);
        }
        return stringArray;
    }

    public static String b(String object, String string) {
        String string2 = "";
        try {
            while (((String)object).getBytes().length < string.getBytes().length / 2) {
                object = (String)object + (String)object;
            }
            byte[] byArray = new byte[string.length() / 2];
            object = ((String)object).getBytes("UTF-8");
            for (int i = 0; i < string.length() - 1; i += 2) {
                int n = 0;
                n = (byte)b.b.g(string.substring(i, i + 2)) ^ object[i / 2] & 0xFF;
                byArray[i / 2] = (byte)n;
            }
            string2 = new String(byArray, "UTF-8");
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return string2;
    }

    private static int g(String string) {
        if (string == null || string.length() < 1) {
            return 0;
        }
        int n = 1;
        int n2 = 0;
        block0: for (int i = string.length() - 1; i > -1; --i) {
            char c2 = string.charAt(i);
            for (int j = 0; j < bt.length; ++j) {
                if (bt[j] != c2) continue;
                n2 += n * j;
                n <<= 4;
                continue block0;
            }
        }
        return n2;
    }

    /*
     * Exception decompiling
     */
    private static String a(Hashtable var0, boolean var1_1, String var2_2, boolean var3_3) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doClass(Driver.java:84)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:78)
         *     at software.coley.recaf.services.decompile.cfr.CfrDecompiler.decompileInternal(CfrDecompiler.java:61)
         *     at software.coley.recaf.services.decompile.AbstractJvmDecompiler.decompile(AbstractJvmDecompiler.java:49)
         *     at java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:104)
         *     at java.base/java.lang.reflect.Method.invoke(Method.java:565)
         *     at org.jboss.weld.bean.proxy.AbstractBeanInstance.invoke(AbstractBeanInstance.java:39)
         *     at org.jboss.weld.bean.proxy.ProxyMethodHandler.invoke(ProxyMethodHandler.java:109)
         *     at software.coley.recaf.services.decompile.Decompiler$JvmDecompiler$1269202896$Proxy$_$$_WeldClientProxy.decompile(Unknown Source)
         *     at software.coley.recaf.services.decompile.DecompilerManager.lambda$decompile$2(DecompilerManager.java:156)
         *     at java.base/java.util.concurrent.CompletableFuture$AsyncSupply.run(CompletableFuture.java:1814)
         *     at software.coley.recaf.util.threading.ThreadUtil.lambda$wrap$2(ThreadUtil.java:250)
         *     at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1095)
         *     at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:619)
         *     at java.base/java.lang.Thread.run(Thread.java:1447)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    private static int h(String string) {
        try {
            int n;
            if (string.equals("") || string == null) {
                return -110;
            }
            if ((string = b.b.b(string, 1)) == null) {
                return -110;
            }
            try {
                n = Integer.parseInt(string);
            }
            catch (Exception exception) {
                return -110;
            }
            return n;
        }
        catch (Exception exception) {
            return -110;
        }
    }

    public static String b(String stringArray, int n) {
        if (n <= 0) {
            return null;
        }
        if (stringArray.indexOf(",") < 0) {
            return null;
        }
        if ((stringArray = b.b.a((String)stringArray, ",")) == null) {
            return null;
        }
        if (n > stringArray.length) {
            return null;
        }
        return stringArray[n - 1];
    }

    private static String b(int n) {
        String string;
        b.b.s();
        String[] stringArray = b.c.a("locale", an);
        if (stringArray.equals("")) {
            aN = aP;
            return "";
        }
        if ((stringArray = b.b.a((String)stringArray, ",")).length < 3) {
            aN = aP;
            return "";
        }
        aR = stringArray;
        int n2 = 0;
        int n3 = 0;
        n2 = Integer.parseInt(aR[2]);
        if (aR[1].equals("\u5143")) {
            n2 = n / 100;
            n3 = n % 100;
            string = n3 < 10 ? n2 + ".0" + n3 + aR[1] : n2 + "." + n3 + aR[1];
        } else {
            n3 = n * n2;
            n2 = n3 / 100;
            if (n3 % 100 >= 50) {
                ++n2;
            }
            string = aR[1] + " " + n2;
        }
        if (g == null) {
            b.b.t();
        }
        return string;
    }

    private static String a(int n, String[] stringArray) {
        String string;
        if (stringArray == null && stringArray.length < 3) {
            aN = aP;
            return "";
        }
        Object var2_2 = null;
        int n2 = 0;
        int n3 = 0;
        n2 = Integer.parseInt(stringArray[2]);
        if (stringArray[1].equals("\u5143")) {
            n2 = n / 100;
            n3 = n % 100;
            string = n3 < 10 ? n2 + ".0" + n3 + stringArray[1] : n2 + "." + n3 + stringArray[1];
        } else {
            n3 = n * n2;
            n2 = n3 / 100;
            if (n3 % 100 >= 50) {
                ++n2;
            }
            string = stringArray[1] + " " + n2;
        }
        return string;
    }

    private static void t() {
        al = null;
        am = null;
        an = null;
        M = null;
        N = null;
    }

    private String i(String string) {
        for (int i = 0; i < this.bc.length; ++i) {
            if (!this.bc[i].equals(string)) continue;
            return this.bd[i];
        }
        return "";
    }

    private String u() {
        if (((b)object2).aC == null || "".equals(((b)object2).aC)) {
            return "";
        }
        Object object = ((b)object2).aC;
        object = ((String)object).indexOf("?") > 0 ? (String)object + "&sid=" + ap + "&times=" + ((b)object2).aG : (String)object + "?sid=" + ap + "&times=" + ((b)object2).aG;
        if (E == null) {
            E = b.c.a("n", k, l, p);
        }
        b.c.a(E, "\u6b63\u5728\u67e5\u8be2\u2026\u2026");
        Object object2 = "";
        object = new a((String)object, Z, "", bq);
        Hashtable hashtable = null;
        try {
            hashtable = c.a.a((a)object, af, "");
            if (hashtable != null && hashtable.get("data") != null) {
                object2 = new String((byte[])hashtable.get("data"), "UTF-8");
            }
        }
        catch (Exception exception) {}
        E = null;
        return object2;
    }

    public static String a(String string) {
        DataOutputStream dataOutputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        InputStream inputStream;
        String string2;
        block5: {
            string2 = "";
            inputStream = null;
            byteArrayOutputStream = new ByteArrayOutputStream();
            dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            byte[] byArray = new byte[1024];
            try {
                int n;
                inputStream = "".getClass().getResourceAsStream(string);
                if (inputStream == null) break block5;
                while ((n = inputStream.read(byArray)) != -1) {
                    dataOutputStream.write(byArray, 0, n);
                }
                string2 = new String(byteArrayOutputStream.toByteArray(), "UTF-8");
            }
            catch (Exception exception) {
                try {
                    exception.printStackTrace();
                }
                catch (Throwable throwable) {
                    b.b.a(inputStream);
                    b.b.a(dataOutputStream);
                    b.b.a(byteArrayOutputStream);
                    throw throwable;
                }
                b.b.a(inputStream);
                b.b.a(dataOutputStream);
                b.b.a(byteArrayOutputStream);
            }
        }
        b.b.a(inputStream);
        b.b.a(dataOutputStream);
        b.b.a(byteArrayOutputStream);
        return string2;
    }

    private static void a(InputStream inputStream) {
        if (inputStream != null) {
            try {
                inputStream.close();
                return;
            }
            catch (IOException iOException) {
                iOException.printStackTrace();
            }
        }
    }

    private static void a(OutputStream outputStream) {
        try {
            outputStream.close();
            return;
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
            return;
        }
    }

    /*
     * Loose catch block
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean c(String string, String string2) {
        if (string == null || "".equals(string.trim())) {
            return false;
        }
        if (string2 == null || "".equals(string2.trim())) {
            return false;
        }
        string = "sms://" + string;
        MessageConnection messageConnection = null;
        boolean bl = false;
        messageConnection = (MessageConnection)Connector.open((String)string);
        TextMessage textMessage = (TextMessage)messageConnection.newMessage("text");
        textMessage.setAddress(string);
        textMessage.setPayloadText(string2);
        messageConnection.send((Message)textMessage);
        try {
            messageConnection.send(null);
        }
        catch (Exception exception) {
            bl = true;
        }
        bw = "2.1.2p";
        if (messageConnection == null) return bl;
        try {
            messageConnection.close();
            return bl;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return bl;
        catch (Throwable throwable) {
            try {
                throwable.printStackTrace();
                if (messageConnection == null) return bl;
            }
            catch (Throwable throwable2) {
                if (messageConnection == null) throw throwable2;
                try {
                    messageConnection.close();
                    throw throwable2;
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                }
                throw throwable2;
            }
            try {
                messageConnection.close();
                return bl;
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
            return bl;
        }
    }

    private void v() {
        Object object;
        Object object2 = new Vector<String>();
        if (this.ac > 0 && this.ac < this.ae) {
            object = this.az;
            if ("".equals(object)) {
                object = b.b.a(8, 0) + "\uff0c" + b.b.a(10, 0);
            }
            ((Vector)object2).addElement(b.b.a(b.b.a(b.b.a(b.b.a(b.b.a((String)object, "$(str3)", this.ax), "$(str2)", this.aD - this.aF + ""), "$(str1)", this.aF + ""), "$(str4)", b.b.b(this.ae)), "$(str5)", this.aF + 1 + ""));
        } else {
            object = this.ay;
            if (((String)object).equals("")) {
                object = b.b.a(9, 0) + "\uff0c" + b.b.a(10, 0);
            }
            ((Vector)object2).addElement(b.b.a(b.b.a(b.b.a((String)object, "$(str2)", this.ax), "$(str1)", this.aD + ""), "$(str3)", b.b.b(this.ae)));
        }
        if (M.get("c").toString() != null && !"".equals(M.get("c").toString()) && !aW.equals("noid")) {
            ((Vector)object2).addElement(aV + ":" + " " + M.get("c").toString());
            ((Vector)object2).addElement(b.b.a(5, 1) + ":" + " " + N.get("c").toString());
        }
        object = new Vector();
        String[] stringArray = null;
        Vector[] vectorArray = null;
        if (!b.c.a("areaTitle1", this.as).equals("")) {
            stringArray = new String[]{b.c.a("areaTitle1", this.as), b.c.a("areaTitle2", this.as)};
            ((Vector)object).addElement(b.c.a("areaMsg", this.as));
            vectorArray = new Vector[]{object, object2};
        } else {
            stringArray = new String[]{b.b.a(20, 0)};
            vectorArray = new Vector[]{object2};
        }
        object2 = "r";
        object = this.F;
        if (!b.c.a("sids", an).equals("")) {
            object2 = "p";
            object = "";
        }
        this.a(stringArray, vectorArray, b.b.a(0, 0), "o", "", b.b.a(1, 0), (String)object2, (String)object, b.b.a(0, 0), "m", String.valueOf(4), this.J, null);
    }

    private void w() {
        String[] stringArray = b.b.a(b.c.a("sids", an), ",");
        if (stringArray == null || stringArray.length < 2) {
            this.e();
        }
        if (Integer.parseInt(stringArray[3]) == -1) {
            this.aE = Integer.parseInt(stringArray[2]);
            this.ax = b.b.b(this.aE);
            this.aD = this.ae / b.b.f.aE;
            if (this.ae % b.b.f.aE > 0) {
                ++this.aD;
            }
        } else {
            this.aD = 1;
            this.aE = this.ae;
            this.ax = b.b.b(this.aE);
        }
        this.av = stringArray[1];
        this.aw = stringArray[0];
        this.aw = b.b.a(this.aw, "{gc}", this.w);
        this.aw = b.b.a(this.aw, "{cp}", c);
        this.aw = b.b.a(this.aw, "{op}", this.aa);
        this.aw = b.b.a(this.aw, "{opd}", this.ab);
        this.aw = b.b.a(this.aw, "{lid}", M.get("c").toString());
        f.v();
    }

    public static boolean c(String string, int n) {
        return b.b.e(string) >= n;
    }

    public static boolean a(MIDlet mIDlet, Displayable displayable, String string, String string2, String string3, String string4, int n, boolean bl) {
        return true;
    }

    static {
        p = 0;
        E = null;
        M = null;
        N = null;
        R = "";
        Z = "POST";
        c = "0";
        d = "";
        af = false;
        ag = "";
        aj = "";
        ak = "";
        al = null;
        am = null;
        an = null;
        ap = "";
        aq = new Hashtable();
        at = new Hashtable();
        au = -1;
        aI = 0L;
        aJ = "";
        aK = 0;
        aL = "";
        aM = "";
        aN = 0;
        aO = 1;
        aP = (byte)2;
        aQ = true;
        aR = new String[5];
        aS = null;
        aT = "";
        aU = 0;
        aV = "";
        aW = "";
        ba = "";
        bj = "";
        bk = "";
        bl = "";
        bm = "";
        bn = "";
        bo = "";
        bp = "";
        bq = null;
        br = 0;
        bs = false;
        try {
            b.b.m();
        }
        catch (Exception exception) {
            bs = true;
        }
        b.b.s();
        bt = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        bu = true;
        bv = false;
        bw = "";
    }
}

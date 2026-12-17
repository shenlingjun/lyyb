import com.nokia.mid.ui.FullCanvas;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.FilterInputStream;
import java.io.InputStream;
import java.util.Random;
import java.util.Vector;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.Graphics;
import javax.microedition.media.Manager;
import javax.microedition.media.Player;
import javax.microedition.midlet.MIDlet;
import javax.microedition.rms.RecordStore;

public final class h
extends FullCanvas
implements Runnable,
CommandListener {
    public static int a = 0;
    public static int b = 16760371;
    public static int c = 2312057;
    public static int d = 2182279;
    public static int e = 0x6888A8;
    public static int f = 6061751;
    public static int g = 1848415;
    public static int h = 3890583;
    public static int i = 11157567;
    public static int j = 0x400600;
    public static int k = 7476757;
    public static int l = 0;
    public static int m = 0xFFFFFF;
    public static int n = 0xA0A0A0;
    public static int o = 56576;
    public static int p = 0xFFFF00;
    public static int q = 15718144;
    public static int r = 11703934;
    public static int s = 7231814;
    public static int t = 3551021;
    public static int u = 5253120;
    public static int v = 207965;
    public static int w = 413313;
    public static int x = 1863593;
    public static int y = 279556;
    public static int z = 1278995;
    public static int A = 14213848;
    public static int B = 16246586;
    public static int C = 7226904;
    public static int D = 5188869;
    public static int E = 28364;
    public static int F = 15659249;
    public static int G = g;
    public static int H = 16225309;
    public static int I = 146243;
    public static int J = 1991791;
    public static int K = 3103382;
    public static int L = 4284563;
    public static int M = 141919;
    public static int N = 2181250;
    public static int O = 140117;
    public static int P = N;
    public static int Q = O;
    public static int R = 207965;
    public static Display S;
    public f T;
    public static int U;
    public static int V;
    public static String[] W;
    public static boolean[] X;
    public static final Font Y;
    public static final Font Z;
    private static int aj;
    public static final int aa;
    public static final int ab;
    public static final int ac;
    private boolean ak;
    public static boolean ad;
    private static boolean al;
    private static Vector am;
    private static short an;
    public static byte ae;
    private static byte ao;
    private static Random ap;
    private static j[] aq;
    private static byte[][] ar;
    private static int as;
    private static int at;
    private static int au;
    private static String[] av;
    private static byte[] aw;
    private static Player ax;
    private static boolean[] ay;
    private static int az;
    private static int aA;
    private static int aB;
    private boolean aC;
    private boolean aD = false;
    private static byte[][][] aE;
    private static String[][] aF;
    private int aG = 0;
    private int aH = 0;
    private int aI;
    private long aJ;
    private static Form aK;
    public boolean af;
    public boolean ag;
    public byte ah = 0;
    public byte ai = 0;

    public h(GameMIDlet gameMIDlet) {
        try {
            f.ak = this;
            f.a("/t.bin");
            h h2 = this;
            U = h2.getWidth();
            h2 = this;
            V = h2.getHeight();
            S = Display.getDisplay((MIDlet)gameMIDlet);
            S.setCurrent((Displayable)this);
            new Thread(this).start();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public final int a() {
        return this.getWidth();
    }

    public final int b() {
        return this.getHeight();
    }

    public final void showNotify() {
        this.l();
    }

    public final void hideNotify() {
        this.l();
        if (this.T != null) {
            if (!this.aD && !al) {
                this.n();
                al = true;
                if (ax != null && ay[0] && X[0] && aB == -1) {
                    as = aA;
                    at = aB;
                }
                h.h();
            }
            if (!this.aC) {
                this.aD = false;
            }
        }
    }

    public static void c() {
        h.aq[0] = new j("lchars");
        h.aq[1] = new j("chars");
        h.aq[2] = new j("mchars");
    }

    public final void run() {
        try {
            this.j();
            m m2 = null;
            W = new String[]{f.a(0), f.a(1)};
            m2 = new m();
            this.T = m2;
            c.b = System.currentTimeMillis();
            c.a();
            do {
                c.b();
                this.j();
                try {
                    Thread.sleep(50L);
                }
                catch (Exception exception) {}
            } while (c.a != 2);
            this.ak = true;
            m2.c();
            while (this.ak) {
                long l = System.currentTimeMillis();
                if (!al) {
                    if (as >= 0 && --au <= 0) {
                        h.b(as, at);
                        if (ax != null && ax.getState() == 400) {
                            as = -1;
                        }
                    }
                    this.T.d();
                    this.j();
                }
                int n = (int)(System.currentTimeMillis() - l);
                if ((n = 65 - n) < 10) {
                    n = 10;
                }
                if (n <= 0) continue;
                try {
                    Thread.sleep(n);
                }
                catch (Exception exception) {}
            }
            h.h();
            try {
                switch (ao) {
                    case 1: {
                        GameMIDlet.b.platformRequest("http://www.gameislive.com/wap/vs/?gamecode=0B04");
                        break;
                    }
                    case 0: {
                        break;
                    }
                    case 3: {
                        GameMIDlet.b.platformRequest("http://lakoo.cn");
                    }
                }
            }
            catch (Exception exception) {}
            if (GameMIDlet.a != null) {
                GameMIDlet.b.destroyApp(true);
            }
            return;
        }
        catch (Exception exception) {
            h.h("Game error: " + exception);
            return;
        }
    }

    public final void a(byte by) {
        this.ak = false;
        ao = by;
    }

    public static int a(int n) {
        return h.a(0, 2);
    }

    public static int a(int n, int n2) {
        int n3 = ap.nextInt();
        if (n3 < 0) {
            n3 = -n3;
        }
        return n3 % (n2 - n + 1) + n;
    }

    public static int d() {
        return ap.nextInt();
    }

    public static int a(byte[] byArray, int n) {
        int n2 = byArray[n];
        if (n + 1 < byArray.length) {
            n2 = n2 << 8 | byArray[n + 1] & 0xFF;
        }
        if (n + 2 < byArray.length) {
            n2 = n2 << 8 | byArray[n + 2] & 0xFF;
        }
        if (n + 3 < byArray.length) {
            n2 = n2 << 8 | byArray[n + 3] & 0xFF;
        }
        return n2;
    }

    public static int b(byte[] byArray, int n) {
        int n2 = byArray[n];
        if (n + 1 < byArray.length) {
            n2 = n2 << 8 | byArray[n + 1] & 0xFF;
        }
        return n2;
    }

    public static String a(DataInputStream dataInputStream) {
        return dataInputStream.readUTF();
    }

    public static int b(int n) {
        return h.a(0, n - 1);
    }

    public static void a(Graphics graphics, int n) {
        graphics.setColor(n);
    }

    public static int a(byte by, String string) {
        return (h.aq[by].f + 1) * string.length();
    }

    public static int a(byte by, int n) {
        return (h.aq[by].f + 1) * n;
    }

    public static int b(byte by) {
        return h.aq[by].g;
    }

    public static void a(Graphics graphics, String string, int n, int n2, int n3, int n4) {
        if ((n4 & 8) != 0) {
            n -= h.a((byte)n3, string);
        } else if ((n4 & 1) != 0) {
            n -= h.a((byte)n3, string) / 2;
        }
        if ((n4 & 0x20) != 0) {
            n2 -= h.b((byte)n3);
        } else if ((n4 & 2) != 0) {
            n2 -= h.b((byte)n3) / 2;
        }
        int n5 = string.length();
        for (n4 = 0; n4 < n5; ++n4) {
            char c2 = string.charAt(n4);
            if (c2 < '*' || c2 > ':') continue;
            byte by = ar[n3][c2 - 42];
            if (by != -1) {
                aq[n3].a(by);
                aq[n3].a(graphics, n, n2);
                n += h.aq[n3].f + 1;
                continue;
            }
            Object object = new byte[]{(byte)c2};
            object = new String((byte[])object);
            graphics.drawString((String)object, n, n2, 20);
            n += graphics.getFont().stringWidth((String)object);
        }
    }

    public static void a(Graphics graphics, String string, int n, int n2, int n3) {
        graphics.drawString(string, n, n2, n3);
    }

    public final void a(f f2) {
        this.l();
        f2.a();
        this.T = f2;
        f2.b();
    }

    public final void e() {
        this.aD = true;
        this.aC = true;
    }

    public final void f() {
        this.aD = false;
        this.aC = false;
    }

    public static void g() {
        ay = new boolean[av.length];
        for (int i = 0; i < av.length; ++i) {
            h.ay[i] = true;
        }
    }

    public static void h() {
        try {
            if (ax != null) {
                ax.stop();
                if (ax.getState() != 0) {
                    ax.close();
                }
                ax = null;
                az = -1;
                aA = -1;
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public static void b(int n, int n2) {
        if (!X[0]) {
            return;
        }
        if (az == n) {
            return;
        }
        if (aw[n] != 1) {
            return;
        }
        if (!ay[n]) {
            return;
        }
        try {
            if (ax != null) {
                ax.stop();
                ax.close();
                ax = null;
            }
            if (n2 == 0) {
                n2 = -1;
            }
            if (!al) {
                int n3 = n;
                try {
                    h.ay[n3] = false;
                    InputStream inputStream = h.c(av[n3] + ".mid");
                    ax = Manager.createPlayer((InputStream)inputStream, (String)"audio/midi");
                    h.ay[n3] = true;
                }
                catch (Exception exception) {}
                ax.setLoopCount(n2);
                ax.start();
                az = n;
                aA = n;
                aB = n2;
                return;
            }
            as = n;
            at = n2;
        }
        catch (Exception exception) {
            return;
        }
    }

    public static void a(String object) {
        try {
            int n2;
            object = "".getClass().getResourceAsStream((String)object);
            object = new DataInputStream((InputStream)object);
            int n3 = ((DataInputStream)object).readByte();
            for (n2 = 0; n2 < n3; n2 = (byte)(n2 + 1)) {
                n.a((DataInputStream)object);
            }
            n2 = ((DataInputStream)object).readByte();
            for (n3 = 0; n3 < n2; n3 = (byte)(n3 + 1)) {
                d.a((DataInputStream)object);
            }
            n3 = ((DataInputStream)object).readByte();
            for (n2 = 0; n2 < n3; n2 = (int)((byte)(n2 + 1))) {
                g.a((DataInputStream)object);
            }
            n2 = ((DataInputStream)object).readByte() & 0xFF;
            for (n3 = 0; n3 < n2; ++n3) {
                u.a((DataInputStream)object);
            }
            byte by = ((DataInputStream)object).readByte();
            n3 = by;
            g.r = by;
            for (n2 = 0; n2 < n3; n2 = (int)((byte)(n2 + 1))) {
                g.b((DataInputStream)object);
            }
            n2 = ((DataInputStream)object).readByte();
            for (n3 = 0; n3 < n2; n3 = (int)((byte)(n3 + 1))) {
                g.c((DataInputStream)object);
            }
            n3 = ((DataInputStream)object).readByte();
            for (n2 = 0; n2 < n3; n2 = (int)((byte)(n2 + 1))) {
                d.b((DataInputStream)object);
            }
            q.a((DataInputStream)object);
            n2 = ((DataInputStream)object).readByte() & 0xFF;
            for (n3 = 0; n3 < n2; ++n3) {
                q.b((DataInputStream)object);
            }
            n3 = ((DataInputStream)object).readByte();
            for (n2 = 0; n2 < n3; n2 = (int)((byte)(n2 + 1))) {
                n.b((DataInputStream)object);
            }
            byte by2 = ((DataInputStream)object).readByte();
            n2 = by2;
            u.b = by2;
            for (n3 = 0; n3 < n2; n3 = (int)((byte)(n3 + 1))) {
                u.b((DataInputStream)object);
            }
            n3 = ((DataInputStream)object).readByte();
            for (n2 = 0; n2 < n3; ++n2) {
                l.a((DataInputStream)object);
            }
            Object object2 = object;
            try {
                a.ai = ((DataInputStream)object2).readByte();
                a.aj = ((DataInputStream)object2).readByte();
                a = ((DataInputStream)object2).readInt();
                b = ((DataInputStream)object2).readInt();
                c = ((DataInputStream)object2).readInt();
                d = ((DataInputStream)object2).readInt();
                e = ((DataInputStream)object2).readInt();
                f = ((DataInputStream)object2).readInt();
                g = ((DataInputStream)object2).readInt();
                h = ((DataInputStream)object2).readInt();
                i = ((DataInputStream)object2).readInt();
                j = ((DataInputStream)object2).readInt();
                k = ((DataInputStream)object2).readInt();
                l = ((DataInputStream)object2).readInt();
                m = ((DataInputStream)object2).readInt();
                n = ((DataInputStream)object2).readInt();
                o = ((DataInputStream)object2).readInt();
                p = ((DataInputStream)object2).readInt();
                ((DataInputStream)object2).readInt();
                q = ((DataInputStream)object2).readInt();
                r = ((DataInputStream)object2).readInt();
                s = ((DataInputStream)object2).readInt();
                t = ((DataInputStream)object2).readInt();
                u = ((DataInputStream)object2).readInt();
                v = ((DataInputStream)object2).readInt();
                w = ((DataInputStream)object2).readInt();
                x = ((DataInputStream)object2).readInt();
                y = ((DataInputStream)object2).readInt();
                z = ((DataInputStream)object2).readInt();
                A = ((DataInputStream)object2).readInt();
                B = ((DataInputStream)object2).readInt();
                C = ((DataInputStream)object2).readInt();
                D = ((DataInputStream)object2).readInt();
                E = ((DataInputStream)object2).readInt();
                F = ((DataInputStream)object2).readInt();
                G = ((DataInputStream)object2).readInt();
                H = ((DataInputStream)object2).readInt();
                I = ((DataInputStream)object2).readInt();
                J = ((DataInputStream)object2).readInt();
                K = ((DataInputStream)object2).readInt();
                L = ((DataInputStream)object2).readInt();
                M = ((DataInputStream)object2).readInt();
                N = ((DataInputStream)object2).readInt();
                O = ((DataInputStream)object2).readInt();
                P = ((DataInputStream)object2).readInt();
                Q = ((DataInputStream)object2).readInt();
                R = ((DataInputStream)object2).readInt();
            }
            catch (Exception exception) {}
            ((FilterInputStream)object).close();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public static final void i() {
        aF = new String[5][];
        aE = new byte[5][][];
    }

    public static void a(boolean bl, int n2) {
        try {
            if (aF[n2] == null) {
                int n3;
                h.aF[n2] = null;
                Object object = null;
                object = GameMIDlet.a.getClass().getResourceAsStream("/" + n2 + ".pak");
                DataInputStream dataInputStream = new DataInputStream((InputStream)object);
                int n4 = dataInputStream.readShort();
                h.aF[n2] = new String[n4];
                object = new int[n4];
                for (n3 = 0; n3 < n4; ++n3) {
                    h.aF[n2][n3] = dataInputStream.readUTF();
                    object[n3] = dataInputStream.readShort();
                }
                h.aE[n2] = null;
                h.aE[n2] = new byte[aF[n2].length][];
                for (n3 = 0; n3 < n4; ++n3) {
                    h.aE[n2][n3] = new byte[object[n3]];
                    dataInputStream.readFully(aE[n2][n3]);
                }
                dataInputStream.close();
            }
            return;
        }
        catch (Exception exception) {
            h.aF[n2] = null;
            h.aE[n2] = null;
            System.gc();
            return;
        }
    }

    public static byte[] b(String string) {
        if (aF == null) {
            return null;
        }
        for (int i = 0; i < 5; ++i) {
            if (aF[i] == null) continue;
            int n2 = aF[i].length;
            for (int k = 0; k < n2; ++k) {
                if (!string.equals(aF[i][k])) continue;
                return aE[i][k];
            }
        }
        return null;
    }

    public static InputStream c(String string) {
        byte[] byArray = h.b(string);
        if (byArray == null) {
            return GameMIDlet.a.getClass().getResourceAsStream("/" + string);
        }
        return new ByteArrayInputStream(byArray);
    }

    public static DataInputStream d(String string) {
        return new DataInputStream(h.c(string));
    }

    public static byte[] e(String object) {
        try {
            int n2;
            Object object2 = h.b((String)object);
            if (object2 != null) {
                return object2;
            }
            object = new DataInputStream(GameMIDlet.a.getClass().getResourceAsStream("/" + (String)object));
            object2 = new ByteArrayOutputStream();
            byte[] byArray = new byte[4000];
            while ((n2 = ((DataInputStream)object).read(byArray)) != -1) {
                ((ByteArrayOutputStream)object2).write(byArray, 0, n2);
            }
            ((FilterInputStream)object).close();
            return ((ByteArrayOutputStream)object2).toByteArray();
        }
        catch (Exception exception) {
            return null;
        }
    }

    public static byte[] f(String string) {
        byte[] byArray = null;
        try {
            byArray = h.e(string + ".png");
            if (byArray == null) {
                return null;
            }
            int n2 = byArray.length;
            byte[] byArray2 = new byte[n2];
            System.arraycopy(byArray, 0, byArray2, 0, n2);
            byArray = byArray2;
        }
        catch (Exception exception) {
            return null;
        }
        return byArray;
    }

    public static byte[] a(String object, int n2) {
        RecordStore recordStore = null;
        try {
            recordStore = RecordStore.openRecordStore((String)((String)object + n2), (boolean)false);
            byte[] byArray = recordStore.getRecord(1);
            object = byArray;
            object = byArray;
        }
        catch (Exception exception) {
            h.a(recordStore);
            return null;
        }
        catch (Throwable throwable) {
            h.a(recordStore);
            throw throwable;
        }
        h.a(recordStore);
        return object;
    }

    private static final void a(RecordStore recordStore) {
        if (recordStore == null) {
            return;
        }
        try {
            recordStore.closeRecordStore();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public static void a(String string, int n2, byte[] byArray) {
        RecordStore recordStore;
        block5: {
            if (byArray == null) {
                return;
            }
            recordStore = null;
            try {
                recordStore = RecordStore.openRecordStore((String)(string + n2), (boolean)true);
                int n3 = recordStore.getNumRecords();
                if (n3 == 0) {
                    recordStore.addRecord(byArray, 0, byArray.length);
                    break block5;
                }
                recordStore.setRecord(1, byArray, 0, byArray.length);
            }
            catch (Exception exception) {
                h.a(recordStore);
                return;
            }
            catch (Throwable throwable) {
                h.a(recordStore);
                throw throwable;
            }
        }
        h.a(recordStore);
        return;
    }

    public final void j() {
        this.repaint();
        this.serviceRepaints();
    }

    public final void paint(Graphics graphics) {
        if (ad) {
            return;
        }
        if (al) {
            graphics.setColor(l);
            graphics.fillRect(0, 0, U, V);
            graphics.setColor(m);
            graphics.drawString(f.a(2), U >> 1, (V >> 1) - 10, 17);
            return;
        }
        if (c.a != 2) {
            c.a(graphics);
            return;
        }
        h2.T.a(graphics);
        h h2 = graphics;
        int n2 = am.size();
        if (n2 > 0) {
            h2.setClip(0, 0, U, V);
            String string = (String)am.elementAt(0);
            int n3 = U - an;
            h2.setColor(h);
            h2.fillRect(0, V - ac, U, ac);
            h2.setColor(m);
            h2.drawString(string, n3, V - ac, 20);
            an = (short)(an + 3);
            if (an >= U + Y.stringWidth(string)) {
                am.removeElementAt(0);
                an = 0;
            }
        }
    }

    public static void g(String string) {
        if (ae >= 6) {
            return;
        }
        ae = (byte)(ae + 1);
        am.addElement(string);
    }

    private int h(int n2) {
        switch (n2) {
            case -6: {
                return 1024;
            }
            case -7: {
                return 2048;
            }
            case 48: {
                return 32;
            }
            case 49: {
                return 64;
            }
            case 50: {
                return 1;
            }
            case 51: {
                return 128;
            }
            case 52: {
                return 4;
            }
            case 53: {
                return 16;
            }
            case 54: {
                return 8;
            }
            case 55: {
                return 256;
            }
            case 56: {
                return 2;
            }
            case 57: {
                return 512;
            }
            case 42: {
                return 262144;
            }
            case 35: {
                return 524288;
            }
        }
        switch (this.getGameAction(n2)) {
            case 1: {
                return 1;
            }
            case 6: {
                return 2;
            }
            case 2: {
                return 4;
            }
            case 5: {
                return 8;
            }
            case 8: {
                return 16;
            }
        }
        return 0;
    }

    public final void keyPressed(int n2) {
        if (al) {
            if (n2 == 42) {
                al = false;
                au = 10;
                if (this.T != null) {
                    this.T.a();
                    this.T.b();
                }
            }
            return;
        }
        n2 = this.h(n2);
        this.c(n2);
    }

    public final void c(int n2) {
        this.aH = n2;
        this.aJ = System.currentTimeMillis();
        this.aG |= n2;
        this.aI |= n2;
    }

    public final boolean k() {
        return this.aG != 0;
    }

    public final void l() {
        this.aI = 0;
        this.aG = 0;
        this.aH = 0;
    }

    public final boolean d(int n2) {
        boolean bl = (this.aI & n2) != 0;
        this.aI &= ~n2;
        return bl;
    }

    public final boolean e(int n2) {
        return this.aH == n2 && System.currentTimeMillis() - this.aJ >= 300L;
    }

    public final boolean m() {
        return this.d(16) || this.d(1024);
    }

    public final boolean f(int n2) {
        return (this.aG & n2) != 0;
    }

    public final void keyReleased(int n2) {
        this.g(this.h(n2));
    }

    public final void g(int n2) {
        if (n2 == this.aH) {
            this.aH = 0;
        }
        this.aG &= ~n2;
    }

    public static void h(String string) {
        if (aK != null) {
            return;
        }
        GameMIDlet.a.e();
        aK = new Form("\u9519\u8bef");
        aK.append(string);
        string = new Command("\u9000\u51fa", 7, 1);
        aK.addCommand((Command)string);
        aK.setCommandListener((CommandListener)GameMIDlet.a);
        S.setCurrent((Displayable)aK);
    }

    private static byte i(String string) {
        if (string.equals(f.ap[3]) || string.equals(f.ap[5]) || string.equals(f.ap[97])) {
            return 1;
        }
        if (string.equals(f.ap[4])) {
            return 0;
        }
        if (string.equals(f.ap[6])) {
            return 2;
        }
        if (string.equals(f.ap[98])) {
            return 3;
        }
        return -1;
    }

    public final void n() {
        this.af = false;
        this.ag = false;
    }

    public final void a(String string, String string2) {
        this.n();
        if (string != null) {
            this.af = true;
            this.ah = h.i(string);
        }
        if (string2 != null) {
            this.ag = true;
            this.ai = h.i(string2);
        }
    }

    public final void commandAction(Command command, Displayable displayable) {
        if (command == null) {
            this.c(1024);
            return;
        }
        if (command == null) {
            this.c(2048);
            return;
        }
        S.setCurrent((Displayable)this);
        f.ak.f();
    }

    static {
        X = new boolean[]{true, true, true};
        Z = Y = Font.getFont((int)0, (int)0, (int)8);
        aj = Y.getBaselinePosition();
        aa = aj + 6;
        ab = Y.getBaselinePosition();
        ac = ab + 6;
        ad = true;
        al = false;
        am = new Vector();
        an = 0;
        ae = 0;
        ap = new Random();
        aq = new j[3];
        ar = new byte[][]{{14, 11, -1, 12, 13, 10, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 15}, {-1, 11, -1, 12, -1, 10, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, -1}, {-1, 11, -1, 12, -1, 10, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, -1}};
        as = -1;
        av = new String[]{"title", "boss", "p", "e", "", "world", "win", "over", ""};
        aw = new byte[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1};
        az = -1;
    }
}

import javax.microedition.lcdui.Graphics;

public final class c {
    public static byte a = 0;
    public static long b;
    private static o[] c;
    private static o[] d;
    private static int e;
    private static o f;

    public static void a() {
        int n;
        for (n = 0; n < 5; ++n) {
            c.c[n] = o.a("logo" + n);
            if (n == 0) {
                b = System.currentTimeMillis();
                h.ad = false;
            }
            GameMIDlet.a.j();
        }
        for (n = 0; n < 4; ++n) {
            c.d[n] = o.a("gilbu_" + n);
        }
        f = o.a("gil");
    }

    public static void b() {
        switch (a) {
            case 0: {
                if (System.currentTimeMillis() - b < 10000L) break;
                c = null;
                System.gc();
                if (f != null) {
                    a = 1;
                    return;
                }
                a = (byte)2;
                return;
            }
            case 1: {
                if (++e <= 43) break;
                e = 0;
                d = null;
                f = null;
                System.gc();
                a = (byte)2;
            }
        }
    }

    public static void a(Graphics graphics) {
        switch (a) {
            case 0: {
                long l = System.currentTimeMillis() - b;
                int n = (int)(l / 2000L);
                if (n >= 5) break;
                if (c[n] != null) {
                    c.a(graphics, h.m);
                    c[n].a(graphics, h.U >> 1, h.V >> 1, 3);
                    return;
                }
                b -= (long)((n + 1) * 2000) - l;
                return;
            }
            case 1: {
                c.a(graphics, 6467659);
                graphics.setClip(0, 0, h.U, h.V);
                int n = h.U >> 1;
                if (h.U <= 128) {
                    n += 8;
                }
                if (e < 6) break;
                if (e < 8) {
                    graphics.setColor(7584341);
                    graphics.fillRect(0, 0, h.U >> 1, h.V >> -14);
                    graphics.setColor(8963946);
                    graphics.fillRect(h.U >> 1, h.V >> 1, h.U >> 1, h.V >> -14);
                    return;
                }
                if (e < 10) {
                    graphics.setColor(9817705);
                    graphics.fillRect(80, 15, 80, 80);
                    graphics.setColor(6665805);
                    graphics.fillRect(0, 96, 80, 80);
                    graphics.setColor(7584341);
                    graphics.fillRect(81, 16, 80, 80);
                    return;
                }
                if (e < 12) {
                    graphics.setColor(7584341);
                    graphics.fillRect(0, 0, 70, 70);
                    graphics.setColor(7584341);
                    graphics.fillRect(71, 71, 70, 70);
                    graphics.setColor(7584341);
                    graphics.fillRect(0, 142, 70, 70);
                    return;
                }
                if (e < 14) {
                    if (d[0] == null) break;
                    c.a(graphics, h.m);
                    d[0].a(graphics, n, h.V >> 1, 3);
                    return;
                }
                if (e < 15) {
                    if (d[1] == null) break;
                    c.a(graphics, h.m);
                    d[1].a(graphics, n, h.V >> 1, 3);
                    return;
                }
                c.a(graphics, h.m);
                if (f != null) {
                    f.a(graphics, n, h.V >> 1, 3);
                }
                if (e < 19) break;
                if (e < 21) {
                    if (d[2] == null) break;
                    d[2].a(graphics, n, h.V >> 1, 3);
                    return;
                }
                if (e >= 23 || d[3] == null) break;
                d[3].a(graphics, n, h.V >> 1, 3);
            }
        }
    }

    private static void a(Graphics graphics, int n) {
        graphics.setColor(n);
        graphics.fillRect(0, 0, h.U, h.V);
    }

    static {
        c = new o[5];
        d = new o[4];
    }
}

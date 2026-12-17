import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class o {
    private Image c;
    private boolean d = false;
    private int e;
    private int f;
    public int a;
    public int b;
    private int g;
    private int h;
    private int i;
    private static short[][][] j = new short[][][]{new short[][]{{200, 168, 112}, {216, 184, 128}, {232, 200, 144}, {240, 216, 168}, {120, 88, 64}, {128, 104, 72}, {152, 128, 80}, {176, 152, 96}, {200, 184, 120}, {232, 224, 160}}, new short[][]{{64, 136, 16}, {80, 152, 24}, {96, 168, 32}, {128, 184, 40}, {80, 64, 88}, {96, 72, 80}, {112, 80, 64}, {144, 112, 48}, {168, 128, 56}, {192, 152, 64}}, new short[][]{{96, 64, 104}, {104, 80, 96}, {120, 88, 80}, {136, 104, 64}, {64, 56, 80}, {80, 72, 80}, {104, 96, 88}, {120, 128, 96}, {152, 160, 112}, {184, 192, 144}}};
    private static byte[][] k = new byte[][]{{0, 1}, {0, 2}};

    public o(o o2, int n, int n2, int n3, int n4) {
        this.c = o2.c;
        this.a = n3;
        this.b = n4;
        this.e = n * n3 + o2.e;
        this.f = n2 * n4 + o2.f;
        this.d = true;
    }

    public o(o o2, int n) {
        this.c = o2.c;
        this.a = o2.a;
        this.b = o2.b;
        this.g = o2.g;
        this.h = o2.h;
        this.e = o2.e;
        this.f = o2.f;
        this.d = o2.d;
        this.i = n;
    }

    private o(String string) {
        if (this.c == null) {
            this.c = o.b(string);
        }
        this.a = this.c.getWidth();
        this.b = this.c.getHeight();
    }

    private o(String string, int n) {
        if (this.c == null) {
            this.c = n != -2 ? o.b(string, n) : o.b(string);
        }
        this.a = this.c.getWidth();
        this.b = this.c.getHeight();
    }

    public static o a(String string, int n) {
        try {
            return new o(string, n);
        }
        catch (Exception exception) {
            return null;
        }
    }

    public static o a(String string) {
        try {
            return new o(string);
        }
        catch (Exception exception) {
            return null;
        }
    }

    public final void a(int n, int n2, int n3) {
        if (this.d) {
            return;
        }
        int n4 = n & 0xD;
        n &= 0x20;
        if (this.i == 1) {
            if ((n4 & 4) != 0) {
                n4 = 8;
            } else if ((n4 & 8) != 0) {
                n4 = 4;
            }
        } else if (this.i == 2) {
            if ((n & 0x10) != 0) {
                n = 32;
            } else if ((n & 0x20) != 0) {
                n = 16;
            }
        }
        n = n4 | n;
        if ((n & 8) != 0) {
            this.g = n2 - this.g - this.a;
        } else if ((n & 1) != 0) {
            this.g = n2 - this.a >> 1;
        }
        if ((n & 0x20) != 0) {
            this.h = n3 - this.b;
            return;
        }
        if ((n & 2) != 0) {
            this.h = n3 - this.b >> 1;
        }
    }

    public final void a(int n, int n2) {
        this.g += n;
        this.h += n2;
    }

    public final void a(Graphics graphics, int n, int n2) {
        this.a(graphics, n, n2, 20);
    }

    public final void a(Graphics graphics, int n, int n2, int n3) {
        if (this.c == null) {
            return;
        }
        if (this.d) {
            if ((n3 & 8) != 0) {
                n -= this.a;
            } else if ((n3 & 1) != 0) {
                n -= this.a >> 1;
            }
            if ((n3 & 0x20) != 0) {
                n2 -= this.b;
            } else if ((n3 & 2) != 0) {
                n2 -= this.b >> 1;
            }
            n3 = graphics.getClipX();
            int n4 = graphics.getClipY();
            int n5 = graphics.getClipWidth();
            int n6 = graphics.getClipHeight();
            graphics.clipRect(n += this.g, n2 += this.h, this.a, this.b);
            graphics.drawImage(this.c, n - this.e, n2 - this.f, 0);
            graphics.setClip(n3, n4, n5, n6);
            return;
        }
        graphics.drawImage(this.c, n + this.g, n2 + this.h, n3);
    }

    public static void a(byte[] byArray) {
        o.a(byArray, -2, true);
    }

    private static void a(byte[] byArray, int n, boolean bl) {
        try {
            int n2;
            int n3 = 0;
            int n4 = -1;
            for (n2 = 0; n2 < byArray.length - 3; ++n2) {
                if (byArray[n2] != 80 || byArray[n2 + 1] != 76 || byArray[n2 + 2] != 84 || byArray[n2 + 3] != 69) continue;
                n3 = n2;
                break;
            }
            for (n2 = 0; n2 < 4; ++n2) {
                n4 = o.a(byArray[n3 + n2], n4);
            }
            int n5 = (byArray[n3 - 4] & 0xFF) << 24 | (byArray[n3 - 3] & 0xFF) << 16 | byArray[n3 - 2] & 0xFF00 | byArray[n3 - 1] & 0xFF;
            for (int i = 0; i < n5; i += 3) {
                if (!bl) {
                    n2 = byArray[n3 + 4 + i] & 0xFF;
                    int n6 = byArray[n3 + 4 + i + 1] & 0xFF;
                    int n7 = byArray[n3 + 4 + i + 2] & 0xFF;
                    if (n == -1) {
                        int n8;
                        n2 = n8 = (n2 + n6 + n7) / 3;
                        n6 = n8;
                        n7 = n8;
                        byArray[n3 + 4 + i] = (byte)n2;
                        byArray[n3 + 4 + i + 1] = (byte)n6;
                        byArray[n3 + 4 + i + 2] = (byte)n7;
                    } else {
                        short[][] sArray = j[k[n][0]];
                        short[][] sArray2 = j[k[n][1]];
                        for (int j = 0; j < sArray.length; ++j) {
                            if (sArray[j][0] != n2 || sArray[j][1] != n6 || sArray[j][2] != n7) continue;
                            byArray[n3 + 4 + i] = (byte)sArray2[j][0];
                            byArray[n3 + 4 + i + 1] = (byte)sArray2[j][1];
                            byArray[n3 + 4 + i + 2] = (byte)sArray2[j][2];
                            break;
                        }
                    }
                }
                n4 = o.a(byArray[n3 + 4 + i], n4);
                n4 = o.a(byArray[n3 + 4 + i + 1], n4);
                n4 = o.a(byArray[n3 + 4 + i + 2], n4);
            }
            byArray[n3 + 4 + n5] = (n4 ^= 0xFFFFFFFF) >> 24;
            byArray[n3 + 4 + n5 + 1] = (byte)(n4 >> 16);
            byArray[n3 + 4 + n5 + 2] = (byte)(n4 >> 8);
            byArray[n3 + 4 + n5 + 3] = (byte)n4;
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    private static int a(byte by, int n) {
        by = (byte)(by & 0xFF);
        n ^= by;
        for (by = 0; by < 8; by = (byte)(by + 1)) {
            if ((n & 1) != 0) {
                n = n >>> 1 ^ 0xEDB88320;
                continue;
            }
            n >>>= 1;
        }
        return n;
    }

    private static Image b(String string) {
        Object object = null;
        try {
            object = h.b(string + ".png");
            object = object == null ? (Object)Image.createImage((String)("/" + string + ".png")) : (Object)Image.createImage((byte[])object, (int)0, (int)((byte[])object).length);
        }
        catch (Exception exception) {
            return null;
        }
        return object;
    }

    private static Image b(String object, int n) {
        Object object2 = null;
        try {
            object2 = h.b((String)object + ".png");
            if (object2 == null) {
                object2 = h.f((String)object);
            }
            object = new byte[((byte[])object2).length];
            System.arraycopy(object2, 0, object, 0, ((byte[])object2).length);
            o.a((byte[])object, n, false);
            object2 = object;
        }
        catch (Exception exception) {
            return null;
        }
        return Image.createImage((byte[])object2, (int)0, (int)((byte[])object2).length);
    }
}

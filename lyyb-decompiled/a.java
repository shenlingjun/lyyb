import java.util.Vector;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;

public final class a
extends f {
    public static m a;
    public f b;
    private o aq;
    private o[] ar;
    public o c;
    private o as;
    public boolean d = true;
    public o e;
    public a f;
    private boolean[] at = new boolean[]{false, false};
    public b g;
    public b h;
    public boolean i = false;
    private String[] au;
    public Vector j;
    public byte k = (byte)-1;
    public boolean l = true;
    public int[] m;
    public b[] n;
    private o[] av;
    public boolean o;
    public int p = -1;
    public int q = -1;
    public boolean r = true;
    public int s;
    public int t;
    public int u;
    private static int aw;
    private static int ax;
    public byte v;
    private short ay;
    private int az;
    private int aA;
    public boolean w = true;
    public boolean x = true;
    public boolean y = true;
    public boolean z;
    public boolean A;
    public String[] B;
    public int C;
    public int D;
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    private int aB;
    private Font aC;
    public int J;
    public int K;
    public int L;
    private int aD;
    public int M;
    public int N;
    private int aE;
    public byte O;
    private byte aF;
    private boolean aG = false;
    public boolean P = false;
    public boolean Q;
    private int aH;
    private int aI;
    private int aJ;
    public int R;
    public int S;
    private String[] aK;
    public int T = -1;
    private int aL;
    public int U = 4;
    private boolean aM = false;
    public Vector V;
    public int W = -1;
    public boolean X;
    public boolean Y;
    private int aN;
    public int Z;
    private int[] aO;
    public int aa;
    public int ab = -1;
    public int ac;
    public int ad;
    public int ae;
    private Vector aP;
    private boolean aQ = true;
    public int af = g.a;
    public int ag = g.b;
    private int aR;
    private int aS;
    public boolean ah = true;
    public static byte ai;
    public static byte aj;

    public a(byte by, int n, int n2) {
        this.s = h.m;
        this.t = h.f;
        this.u = h.f;
        this.v = (byte)2;
        this.ay = (short)3;
        this.aC = h.Y;
        this.O = by;
        this.aR = n;
        this.aS = n2;
        if (a.a.d == null) {
            this.aS = 15;
        }
        if (by == 15 || by == 16) {
            this.aa = a.a.C;
            if (a.a.f != null) {
                this.aa -= a.a.f.g;
            }
            this.w = true;
            if (by == 16) {
                // empty if block
            }
        } else if (by == 0 || by == 11) {
            this.at[0] = true;
            this.at[1] = true;
        } else if (by == 3) {
            this.aH = h.ac - h.ab;
            this.G = a.a.B;
            b[] bArray = a.a(-1, -1, (byte)0);
            this.n = bArray;
            this.H = i.a + 2 * ax;
            this.K = -1;
            if ((n & 2) == 0) {
                this.H += 5;
            }
            this.L = this.n.length;
            int n3 = this.G - (a.a.g.f << 1);
            if ((n & 4) == 0) {
                n3 -= ai;
            }
            if ((n & 8) == 0) {
                n3 -= ai;
            }
            this.aD = n3 / (m.Y + a.a.a.a + 4);
            if (this.aD > this.L) {
                this.aD = this.L;
            }
            this.aB = n3 / this.aD;
            this.aI = (n3 - this.aB * this.aD) / 2;
            this.v = (byte)2;
        } else if (by == 2 || by == 5) {
            this.w = false;
            by = 0;
            if (this.e != null) {
                by = (byte)this.e.b;
            }
            this.H = aj + 26 + h.ac;
            if (this.H < by) {
                this.H = by;
            }
            this.G = a.a.B;
        } else if (by == 30) {
            this.aB = h.b((byte)0);
            this.H = (aj << 1) + 6 + 1 + this.aB + 2;
            this.G = (ai << 1) + 100 + 2;
        } else if (by == 12) {
            this.H = this.am;
            this.G = a.a.B;
            this.at[0] = true;
        } else if (by != 7 && by == 8) {
            this.ay = (short)8;
            this.at[0] = true;
        }
        this.aG = true;
    }

    public final void a(b b2) {
        this.g = b2;
        Vector<o> vector = new Vector<o>();
        if ((b2.p.c & 1) != 0) {
            vector.addElement(a.a.e.b[0]);
        }
        if ((b2.p.c & 2) != 0) {
            vector.addElement(a.a.e.b[1]);
        }
        if ((b2.p.c & 4) != 0) {
            vector.addElement(a.a.e.b[3]);
        }
        if ((b2.p.c & 0x10) != 0) {
            vector.addElement(a.a.e.b[4]);
        }
        if ((b2.p.c & 8) != 0) {
            vector.addElement(a.a.e.b[2]);
        }
        if ((b2.p.c & 0x20) != 0) {
            vector.addElement(a.a.e.b[5]);
        }
        if (vector.size() > 0) {
            this.ar = new o[vector.size()];
            vector.copyInto(this.ar);
        }
    }

    public final void a(a a2, int n2, int n3, int n4) {
        int n5;
        if (this.V == null) {
            this.V = new Vector();
        }
        if (this.aO == null) {
            this.aO = new int[5];
            for (n5 = 0; n5 < 5; ++n5) {
                this.aO[n5] = this.aa;
                if (n5 <= 0 || a.a.f == null) continue;
                int n6 = n5;
                this.aO[n6] = this.aO[n6] - a.a.f.g;
            }
        }
        a2.a(n2, n3, n4);
        n5 = a2.F;
        for (n2 = 0; n2 < 5; ++n2) {
            if (n5 < this.aO[n2]) {
                if (n5 + a2.H <= this.aO[n2]) break;
                this.aO[n2] = n5;
                if (n2 + 1 <= this.Z) break;
                this.Z = n2 + 1;
                break;
            }
            n5 -= this.aO[n2];
        }
        n4 = 0;
        n3 = 0;
        a a3 = a2;
        a3.at[n3] = n4;
        n4 = 0;
        n3 = 1;
        a3 = a2;
        a3.at[n3] = n4;
        this.V.addElement(a2);
    }

    public final void a(int n2, int n3, int n4) {
        this.E = n2;
        this.F = n3;
        if ((n4 & 1) != 0) {
            this.E -= this.G >> 1;
        } else if ((n4 & 8) != 0) {
            this.E -= this.G;
        }
        if ((n4 & 2) != 0) {
            this.F -= this.H >> 1;
        } else if ((n4 & 0x20) != 0) {
            this.F -= this.H;
        }
        this.C = this.E;
        this.D = this.F;
    }

    public final void a(String string, int n2, int n3, byte by, boolean bl) {
        this.ab = 2;
        this.aQ = bl;
        if (by != -1) {
            this.e = a.b((int)by);
        }
        by = (byte)(n2 - this.R - 2);
        this.B = f.a(string, by, h.Y);
        this.a(null, this.B, n2, n3, h.ac, (byte)0);
        this.aM = false;
        this.O = (byte)7;
    }

    public final void a(o o2, String string, String string2, int n2, int n3, byte by) {
        if (o2 != null) {
            this.aq = o2;
        }
        int n4 = n2 - this.R;
        if ((this.aR & 4) == 0) {
            n4 -= ai;
        }
        if ((this.aR & 8) == 0) {
            n4 -= ai;
        }
        this.B = f.a(string2, n4, h.Y);
        this.a(string, this.B, n2, n3, h.ac, by);
        if (this.aM) {
            this.B = f.a(string2, n4 -= a.a.h.f, h.Y);
            this.a(string, this.B, n2, n3, h.ac, by);
        }
    }

    public final void a(String string, String string2, int n2, int n3) {
        this.a(null, string, string2, n2, n3, (byte)3);
    }

    public final void a(String[] stringArray, o[] oArray, String[] stringArray2, boolean bl, int n2, int n3) {
        this.B = stringArray;
        this.av = oArray;
        this.i = true;
        this.au = stringArray2;
        this.a(null, this.B, n2, n3, 17, (byte)2);
        if (this.aM) {
            this.a(null, this.B, n2, n3, 17, (byte)2);
        }
        this.aH = 4;
        this.aJ = this.aH >> 1;
        this.O = 1;
    }

    public final void a(String[] stringArray, o[] oArray, String[] stringArray2, boolean bl, String[] stringArray3, int n2) {
        this.w = true;
        this.B = stringArray;
        this.av = oArray;
        this.au = stringArray2;
        this.i = bl;
        this.aK = stringArray3;
        this.aB = h.ac;
        if (this.aB < 13) {
            this.aB = 13;
        }
        this.H = this.aB << 1;
        this.aH = h.ac - h.ab;
        this.aJ = this.aH / 2;
        if ((this.aR & 1) == 0) {
            this.H += aj;
        }
        if ((this.aR & 2) == 0) {
            this.H += aj;
        }
        if (this.H < n2) {
            this.H = n2;
        }
        this.G = a.a.B;
        this.O = (byte)17;
        this.v = (byte)2;
    }

    public final void a(String[] stringArray, int n2) {
        this.a(null, null, null, false, stringArray, n2);
    }

    private void a(String string, String[] stringArray, int n2, int n3, int n4, byte by) {
        this.w = false;
        this.G = n2;
        this.H = n3;
        this.L = stringArray.length;
        this.J = 0;
        this.N = 0;
        this.S = 0;
        this.aM = false;
        n2 = n2 - this.R - (ai << 1);
        if (this.aq != null) {
            n2 -= this.aq.a;
            this.R += this.aq.a;
        }
        if (string != null) {
            this.aK = f.a(string, n2, h.Y);
        }
        this.B = stringArray;
        this.aB = n4;
        this.aH = h.ac - h.ab;
        this.aJ = this.aH / 2;
        int n5 = n3 <= 0 ? a.a.C : n3;
        if ((this.aR & 1) == 0) {
            n5 -= aj;
        }
        if ((this.aR & 2) == 0) {
            n5 -= aj;
        }
        if (string != null) {
            n5 -= this.aK.length * this.aB;
        }
        this.M = this.aD = (n5 - 2) / this.aB;
        if (this.aD > this.B.length) {
            this.aD = this.B.length;
        } else if (this.aD < this.B.length) {
            this.aM = true;
        }
        if (n3 < 0) {
            if (this.aK != null) {
                this.H = this.aK.length * this.aB;
            }
            this.H += this.aD * this.aB;
            if (this.aq != null && this.H < this.aq.b) {
                this.H = this.aq.b + this.aH;
            }
            if ((this.aR & 1) == 0) {
                this.H += aj;
            }
            if ((this.aR & 2) == 0) {
                this.H += aj;
                this.H += this.aJ;
            }
            if (this.H > a.a.C) {
                this.H = a.a.C;
            }
        } else {
            this.aI = by == 2 ? (string != null ? this.aK.length * this.aB + this.aJ : this.aJ) : (n5 - this.aD * this.aB) / 2;
        }
        this.O = (byte)10;
        this.v = (byte)2;
    }

    public final void a(String[] stringArray, int n2, int n3, int n4, int n5, int n6, int n7, o o2) {
        this.a(stringArray, null, null, false, n2, n3, -1, n5, n6, n7, o2, false);
    }

    public final void a(String[] object, o[] objectArray, String[] stringArray, boolean bl, int n2, int n3, int n4, int n5, int n6, int n7, o o2, boolean bl2) {
        this.B = object;
        this.au = stringArray;
        this.ar = objectArray;
        this.L = this.B.length;
        this.i = bl;
        this.aH = h.ac - h.ab;
        this.aB = h.ac;
        if (this.ar != null && this.ag > this.aB) {
            this.aB = this.ag + 2;
        }
        objectArray = this.B;
        object = this;
        int n8 = a.a((String[])objectArray, false);
        if (stringArray != null) {
            n8 += a.a(stringArray, bl);
        }
        this.G = n8 + 4 + (ai << 1);
        if (o2 != null) {
            this.as = o2;
            this.G = n8 + 4 + (o2.a << 1);
            this.ab = o2.a;
        }
        if (this.ar != null) {
            if (o2 == null) {
                this.G = n8 + 4 + (this.af << 1);
                this.ab = this.af;
            } else {
                this.G += this.af;
                this.ab += this.af;
            }
        }
        if (this.G > this.al) {
            this.G = this.al;
        } else if (this.G < n4) {
            if (n7 == 4) {
                this.ab = (n4 - this.G) / 2;
            } else if (n7 == 0) {
                this.ab = ai;
                if (o2 != null) {
                    this.ab = o2.a;
                }
                if (this.ar != null) {
                    this.ab = o2 == null ? this.af : this.af + o2.a;
                }
            }
            this.G = n4;
        }
        if (bl2) {
            this.H = n5;
            this.a(null, this.B, this.G, this.H, this.aB, (byte)2);
        } else {
            this.H = this.aB * this.B.length + this.aH + (aj << 1);
            if (this.H > n5 && n5 > 0) {
                this.H = n5;
            }
            this.a(null, this.B, this.G, this.H, this.aB, (byte)3);
        }
        if (this.G < this.al && this.aM) {
            this.G += a.a.h.f;
        }
        this.O = (byte)11;
        this.a(n2, n3, n6);
    }

    public final void a(String[] stringArray, int n2, int n3) {
        this.a(stringArray, n2, n3, null, (byte)0);
    }

    public final void a(String[] object, int n2, int n3, o o2, byte by) {
        this.B = object;
        this.L = this.B.length;
        this.J = 0;
        this.aF = by;
        this.X = true;
        this.w = false;
        this.H = n3;
        if (o2 != null) {
            this.as = o2;
            this.w = true;
        }
        String[] stringArray = this.B;
        object = this;
        int n4 = a.a(stringArray, false);
        this.G = n4 + 16;
        if (by == 0) {
            this.G += a.a.g.f << 1;
        }
        if (this.G < n2) {
            this.G = n2;
        }
        this.aB = h.ac;
        if (this.H < 0) {
            this.H = this.aB;
            if (a.a.g.g > this.H) {
                this.H = a.a.g.g;
            }
            if ((this.aR & 1) == 0) {
                this.H += aj;
            }
            if ((this.aR & 2) == 0) {
                this.H += aj;
            }
        }
        this.O = (byte)14;
        this.v = (byte)2;
    }

    public final void a(String[] stringArray, o[] oArray, String[] stringArray2, String[] stringArray3, boolean bl) {
        this.G = 130;
        if (this.G > a.a.B) {
            this.G = a.a.B;
        }
        this.aH = 4;
        this.aJ = this.aH >> 1;
        this.aB = 13 + this.aH;
        this.H = (aj << 1) + this.aB * 5;
        if (bl) {
            this.H -= this.aB;
        }
        this.B = stringArray;
        this.av = oArray;
        this.au = stringArray2;
        this.aK = stringArray3;
        this.i = bl;
        this.aL = 4;
        this.J = -1;
        this.aP = new Vector();
    }

    public final void a() {
        this.aG = true;
        this.P = true;
        if (a != null) {
            a.a();
        }
        if (this.f != null) {
            this.f.aG = true;
            this.f.a(true);
        }
        this.a(false);
    }

    private final void a(boolean bl) {
        if (this.O == 15 || this.O == 16) {
            for (int k = 0; k < this.V.size(); ++k) {
                a a2 = (a)this.V.elementAt(k);
                if (bl) {
                    a2.aG = true;
                } else {
                    a2.a();
                }
                a2.P = false;
            }
        }
        if (this.f != null) {
            this.f.aG = true;
        }
    }

    public final void b() {
        Object object;
        boolean bl;
        f.ak.n();
        boolean bl2 = this.at[0];
        boolean bl3 = bl = this.at[1];
        if (this.O == 15 || this.O == 16) {
            for (int k = 0; k < this.V.size(); ++k) {
                object = (a)this.V.elementAt(k);
                if (((a)object).at[0]) {
                    bl2 = true;
                }
                if (!((a)object).at[1]) continue;
                bl = true;
            }
        }
        String string = bl2 ? f.a(3) : null;
        object = bl ? f.a(4) : null;
        f.ak.a(string, (String)object);
    }

    public final void a(byte by, boolean bl) {
        this.at[by] = bl;
    }

    public final void a(f f2) {
        this.b = f2;
        this.at[1] = f2 != null;
    }

    private int b(int n2) {
        int n3;
        int n4 = n3 = this.W;
        int n5 = this.V.size();
        do {
            if ((n3 += n2) < 0) {
                n3 = n5 - 1;
                continue;
            }
            if (n3 < n5) continue;
            if (n4 < 0) {
                return -1;
            }
            n3 = 0;
        } while (!((a)this.V.elementAt((int)n3)).X);
        return n3;
    }

    private void a(a a2) {
        int n2 = a2.F;
        for (int k = 0; k < 5; ++k) {
            if (n2 < this.aO[k]) {
                if (this.aN == k) break;
                this.a();
                this.aN = k;
                return;
            }
            n2 -= this.aO[k];
        }
    }

    public final void c() {
        if (this.z) {
            this.L = this.B.length + 1;
            this.J = this.L - 1;
            this.N = this.L - this.M;
            if (this.N < 0) {
                this.N = 0;
            }
        } else {
            this.L = this.B.length;
            this.J = 0;
            this.N = 0;
        }
        this.aM = false;
        if (this.L > this.M) {
            this.aM = true;
        }
        this.aG = true;
    }

    public final void d() {
        this.b(true);
    }

    private void b(boolean bl) {
        int n2;
        block111: {
            block113: {
                block116: {
                    block115: {
                        block114: {
                            block112: {
                                a a2;
                                if (this.v == 3) {
                                    return;
                                }
                                if (this.O == 10 && this.T > 0 && this.T <= 250) {
                                    ++this.U;
                                    this.aG = true;
                                } else if (this.U > 0) {
                                    --this.U;
                                    this.aG = true;
                                }
                                if (!this.x) {
                                    return;
                                }
                                if (this.w && ++this.az >= this.ay) {
                                    this.aA = this.aA == 0 ? 2 : 0;
                                    this.az = 0;
                                    this.aG = true;
                                }
                                if (this.O == 9) {
                                    this.aE = this.aE;
                                    if (this.aE < 0) {
                                        this.aE = 0;
                                    }
                                    this.aG = true;
                                }
                                if (!bl || this.v != 2) break block111;
                                if (a.a.D == 20 && a.a.R > 50L) {
                                    a.a.R -= 50L;
                                }
                                bl = false;
                                if (this.at[0] && (f.ak.d(1024) || f.ak.d(16))) {
                                    bl = true;
                                    f.ak.l();
                                }
                                if (this.O != 15 && this.O != 16) break block112;
                                if (!this.Y && this.W >= 0) {
                                    if (this.O == 15 && f.ak.d(1) || this.O == 16 && f.ak.d(4)) {
                                        int n3 = n2 = this.W == 0 ? 1 : 0;
                                        if (this.O == 15) {
                                            a2 = null;
                                            ((a)this.V.elementAt((int)this.W)).aG = true;
                                            this.W = this.b(-1);
                                            a a3 = (a)this.V.elementAt(this.W);
                                            ((a)this.V.elementAt(this.W)).aG = true;
                                            this.a(a3);
                                        } else if (n2 == 0) {
                                            a2 = (a)this.V.elementAt(this.W);
                                            ((a)this.V.elementAt(this.W)).aG = true;
                                            this.W = this.b(-1);
                                            a a4 = (a)this.V.elementAt(this.W);
                                            ((a)this.V.elementAt(this.W)).aG = true;
                                            for (int k = 0; k < this.V.size(); ++k) {
                                                a a5 = (a)this.V.elementAt(k);
                                                if (a5.O != 17) continue;
                                                a5.o = false;
                                                a5.v = (byte)3;
                                            }
                                            a2.E = a2.G;
                                            a2.C = a2.E - a2.G;
                                            a2.v = 0;
                                            a2.o = true;
                                            a4.E = 0;
                                            a4.C = a4.E - a2.G;
                                            a4.v = 0;
                                        }
                                    } else if (this.O == 15 && f.ak.d(2) || this.O == 16 && f.ak.d(8)) {
                                        a a6 = (a)this.V.elementAt(this.W);
                                        ((a)this.V.elementAt(this.W)).aG = true;
                                        this.W = this.b(1);
                                        a2 = (a)this.V.elementAt(this.W);
                                        ((a)this.V.elementAt(this.W)).aG = true;
                                        if (this.O == 15) {
                                            this.a(a2);
                                        } else if (a6 != a2) {
                                            for (int k = 0; k < this.V.size(); ++k) {
                                                a a7 = (a)this.V.elementAt(k);
                                                if (a7.O != 17) continue;
                                                a7.o = false;
                                                a7.v = (byte)3;
                                            }
                                            a6.E = -a6.G;
                                            a6.C = a6.E + a6.G;
                                            a6.v = 0;
                                            a6.o = true;
                                            a2.E = 0;
                                            a2.C = a2.E + a6.G;
                                            a2.v = 0;
                                        }
                                    }
                                }
                                if (bl) {
                                    a.a(this, this.W, "", (byte)0);
                                    return;
                                }
                                for (n2 = 0; n2 < this.V.size(); ++n2) {
                                    boolean bl2;
                                    a a8;
                                    a2 = (a)this.V.elementAt(n2);
                                    if (this.Y || this.O == 16) {
                                        a8 = a2;
                                        bl2 = true;
                                    } else {
                                        a8 = a2;
                                        bl2 = n2 == this.W;
                                    }
                                    a8.b(bl2);
                                }
                                this.aG = true;
                                break block113;
                            }
                            if (this.O != 13 && this.O != 14) break block114;
                            if (f.ak.d(4)) {
                                --this.J;
                                if (this.J < 0) {
                                    this.J = this.L - 1;
                                }
                                if (this.O == 14) {
                                    a.a(this, this.J, null, (byte)2);
                                }
                                this.aG = true;
                            } else if (f.ak.d(8)) {
                                ++this.J;
                                if (this.J >= this.L) {
                                    this.J = 0;
                                }
                                if (this.O == 14) {
                                    a.a(this, this.J, null, (byte)3);
                                }
                                this.aG = true;
                            } else if (bl) {
                                a.a(this, this.J, this.B[this.J], (byte)0);
                                return;
                            }
                            break block113;
                        }
                        if (this.O != 3) break block115;
                        if (this.S != 0) {
                            this.S = Math.abs(this.S) < 2 ? 0 : (this.S -= this.S / 2);
                            this.aG = true;
                        }
                        if (bl) {
                            a.a(this, this.J, null, (byte)0);
                            return;
                        }
                        if (f.ak.d(4)) {
                            if (this.J < this.N) {
                                this.J += this.L;
                            }
                            --this.J;
                            if (this.J < this.N) {
                                if (this.J < 0) {
                                    this.J += this.L;
                                }
                                this.N = this.J;
                                this.S = -this.aB;
                            }
                            this.J %= this.L;
                            a.a(this, this.J, null, (byte)2);
                            this.aG = true;
                            return;
                        }
                        if (f.ak.d(8)) {
                            if (this.J < this.N) {
                                this.J += this.L;
                            }
                            ++this.J;
                            if (this.J >= this.N + this.aD) {
                                this.S = this.aB;
                                this.N = (this.N + 1) % this.L;
                            }
                            this.J %= this.L;
                            a.a(this, this.J, null, (byte)3);
                            this.aG = true;
                            return;
                        }
                        break block113;
                    }
                    if (this.O != 10 && this.O != 1 && this.O != 7 && this.O != 11) break block116;
                    if (this.T != -1) {
                        if (this.T > 0) {
                            this.T -= 50;
                        } else {
                            f.ak.a(this.b);
                        }
                    }
                    if (this.S > 0) {
                        this.S -= this.aB / 3 + 1;
                        if (this.S < 0) {
                            this.S = 0;
                        }
                        this.aG = true;
                    } else if (this.S < 0) {
                        this.S += this.aB / 3 + 1;
                        if (this.S > 0) {
                            this.S = 0;
                        }
                        this.aG = true;
                    }
                    if (this.S != 0) break block113;
                    if ((this.O == 11 || this.O == 10) && bl) {
                        if (this.B.length != 0) {
                            a.a(this, this.J, this.B[this.J], (byte)0);
                        }
                        return;
                    }
                    if (this.O != 7 && f.ak.d(1)) {
                        if (this.O == 11) {
                            --this.J;
                            if (this.J < 0) {
                                this.J = this.L - 1;
                                this.N = this.L - this.M;
                                if (this.N < 0) {
                                    this.N = 0;
                                }
                                if (this.O == 3) {
                                    this.N = this.J;
                                }
                            } else if (this.J < this.N) {
                                this.S = -this.aB;
                                --this.N;
                            }
                            a.a(this, this.J, null, (byte)2);
                            this.aG = true;
                        } else if (this.N > 0) {
                            this.S = -this.aB;
                            --this.N;
                            this.aG = true;
                        }
                        f.ak.l();
                    }
                    if (!f.ak.d(2) && (this.O != 7 || !f.ak.d(2048) && !f.ak.d(16))) break block113;
                    if (this.O == 11) {
                        ++this.J;
                        if (this.J >= this.L) {
                            this.J = 0;
                            this.N = 0;
                        } else if (this.J >= this.N + this.M) {
                            this.S = this.aB;
                            ++this.N;
                        }
                        a.a(this, this.J, null, (byte)3);
                        this.aG = true;
                    } else if (this.N + this.aD < this.B.length) {
                        this.S = this.aB;
                        ++this.N;
                        this.aG = true;
                    } else if (this.O == 7) {
                        a.a(this, 0, null, (byte)0);
                        return;
                    }
                    f.ak.l();
                    break block113;
                }
                if (this.O == 12) {
                    if (bl) {
                        a.a(this, 0, null, (byte)0);
                        return;
                    }
                } else if (this.O == 17) {
                    this.aG = true;
                } else if (this.O == 30 || this.O == 31) {
                    this.aG = true;
                    if (this.T != -1) {
                        if (this.T > 0) {
                            this.T -= 50;
                            return;
                        }
                        f.ak.a(this.b);
                        return;
                    }
                    if (this.O == 30) {
                        n2 = this.ac + this.ad;
                        int n4 = (n2 - this.ae) / 4;
                        if (n4 <= 0) {
                            n4 = 4;
                        } else if (n4 > 10) {
                            n4 = 10;
                        }
                        this.ae += n4;
                        if (this.ae >= n2) {
                            this.ae = n2;
                            this.T = 300;
                        }
                    } else if (this.O == 31) {
                        if (++this.aL == 8) {
                            for (n2 = 0; n2 < this.au.length; ++n2) {
                                if (Integer.parseInt(this.au[n2]) == 0) continue;
                                this.J = n2;
                                this.B[n2] = this.aK[n2];
                                break;
                            }
                            if (this.J == -1) {
                                this.T = 500;
                            }
                            this.aL = 0;
                        }
                        int n5 = this.aP.size();
                        for (n2 = 0; n2 < n5; ++n2) {
                            ((j)this.aP.elementAt(n2)).c();
                        }
                    }
                }
            }
            if (this.v == 2 && this.at[1] && f.ak.d(2048)) {
                f.ak.g(2048);
                f.ak.l();
                if (this.b != null) {
                    f.ak.a(this.b);
                }
                if (this.B != null && this.B.length != 0) {
                    a.a(this, this.J, this.B[this.J], (byte)1);
                    return;
                }
                a.a(this, -1, null, (byte)1);
                return;
            }
        }
        switch (this.v) {
            case 0: {
                if (this.O == 13) {
                    this.C += (this.E - this.C) / 2;
                    ++this.aL;
                    if (this.aL == 2) {
                        this.v = (byte)2;
                        this.C = this.E;
                    }
                } else {
                    bl = true;
                    if (this.E != this.C) {
                        n2 = (this.E - this.C) / 2;
                        this.C += n2;
                        if (Math.abs(n2) < 2) {
                            this.C = this.E;
                        } else {
                            bl = false;
                        }
                    }
                    if (this.F != this.D) {
                        n2 = (this.F - this.D) / 2;
                        if (Math.abs(n2) < 15) {
                            n2 <<= 1;
                        }
                        this.D += n2;
                        this.H -= n2 << 1;
                        if (Math.abs(n2) < 5) {
                            this.D = this.F;
                            this.H = this.I;
                        } else {
                            bl = false;
                        }
                        if (this.O == 7) {
                            this.P = true;
                        }
                    }
                    if (bl) {
                        if (this.o) {
                            this.v = (byte)3;
                            this.o = false;
                        } else {
                            this.v = (byte)2;
                        }
                    }
                }
                this.aG = true;
                return;
            }
            case 1: {
                this.v = (byte)3;
            }
        }
    }

    public final void a(Graphics graphics) {
        this.a(graphics, 0, 0, false);
    }

    private void a(Graphics graphics, int n2, int n3, boolean n4) {
        if (this.v == 3) {
            return;
        }
        if (!this.aG && !this.Q) {
            return;
        }
        this.aG = false;
        if (f.ak.T == this && this.P || this.Q || this.O == 0) {
            a.a(graphics);
        }
        this.P = false;
        graphics.setClip(0, 0, this.al, this.am);
        if (this.f != null) {
            this.f.a(graphics);
        }
        n2 = this.C;
        n3 = this.D + n3;
        int n5 = 0;
        int n6 = 0;
        if (this.r && this.O != 0 && this.O != 12 && this.O != 13) {
            a.a(graphics, n2, n3, this.G, this.H, this.aR, this.u, this.t, this.U, 5, this.q, this.p, this.aS, this.ah);
            graphics.setClip(0, 0, this.al, this.am);
        }
        n5 = this.G;
        n6 = this.H;
        if ((this.aR & 1) == 0) {
            n6 -= aj;
            n3 += aj;
        }
        if ((this.aR & 2) == 0) {
            n6 -= aj;
        }
        if ((this.aR & 4) == 0) {
            n2 += ai;
            n5 -= ai;
        }
        if ((this.aR & 8) == 0) {
            n5 -= ai;
        }
        graphics.translate(n2, n3);
        graphics.setFont(this.aC);
        if (this.aq != null && (this.B == null || this.aC.stringWidth(this.B[0]) < n5 - (this.aq.a << 1))) {
            this.aq.a(graphics, 0, n6 / 2 - (this.aq.b >> 1), 20);
        }
        if (n4 != 0) {
            graphics.setColor(h.e);
            if (n6 > h.ac) {
                a.a(graphics, 0, n6 - h.ac >> 1, n5, h.ac);
            } else {
                a.a(graphics, 0, 0, n5, n6);
            }
        }
        block0 : switch (this.O) {
            default: {
                break;
            }
            case 31: {
                int n7;
                Graphics graphics2 = graphics;
                a a2 = this;
                if (a2.B == null || a2.g == null) break;
                n6 = a2.G >> 1;
                int n8 = n6 - 40;
                int n9 = 0;
                int n10 = 0;
                if (!a2.i) {
                    a.a(graphics2, 13, n8, 0 + (a2.aB >> 1) - 6, 20);
                    h.a(graphics2, String.valueOf(a2.g.j), n8 += 18, 0 + (a2.aB >> 1) + 1 - (h.b((byte)0) >> 1), 0, 20);
                    String string = "--";
                    h.a(graphics2, string, n6 - (h.Y.stringWidth(string) >> 1), 0 + (a2.aB >> 1) - (h.b((byte)0) >> 1), 0, 20);
                    n8 = n6 + 40;
                    h.a(graphics2, String.valueOf(a2.g.j + 1), n8, 0 + (a2.aB >> 1) + 1 - (h.b((byte)0) >> 1), 0, 24);
                    n8 -= h.a((byte)0, String.valueOf(a2.g.j + 1));
                    a.a(graphics2, 13, n8 += 8, 0 + (a2.aB >> 1) - 6, 24);
                    n10 = a2.aB;
                }
                n9 = n10;
                int n11 = 1;
                for (n7 = 0; n7 < a2.B.length; ++n7) {
                    n8 = n11;
                    a2.av[n7].a(graphics2, n8, n9 + (a2.aB >> 1) - 6, 20);
                    h.a(graphics2, a2.B[n7], n8 += 28, n9 + (a2.aB >> 1) - (h.b((byte)0) >> 1), 0, 20);
                    n8 += h.a((byte)0, 2) + 2;
                    if (n7 == a2.J) {
                        j j2 = new j(a.a.i);
                        new j(a.a.i).m = 0;
                        j2.a(n8, n9 + (a2.aB >> 1) - 3 - (a.a.i.g >> 1));
                        a2.aP.addElement(j2);
                        j2 = j.a("+" + a2.au[n7], -1, (byte)0);
                        j2.a(n8 + h.a((byte)0, 1), n9 + (a2.aB >> 1) + (h.b((byte)0) >> 1));
                        a2.aP.addElement(j2);
                        a2.J = -1;
                        a2.au[n7] = String.valueOf(0);
                    }
                    n9 += a2.aB;
                    if (n7 != 3) continue;
                    n11 = n6;
                    n9 = n10;
                }
                int n12 = a2.aP.size();
                for (n7 = 0; n7 < n12; ++n7) {
                    j j3 = (j)a2.aP.elementAt(n7);
                    if (j3.a == 0) {
                        j3.a(graphics2, 0, -(a2.aA >> 1));
                        continue;
                    }
                    j3.a(graphics2, 0, (int)j3.l);
                }
                break;
            }
            case 30: {
                n4 = 0;
                n5 = ai;
                n6 = this.ae % 100;
                a.a.b.a(graphics, n5 + 50, 1 + (this.aB >> 1), 10);
                h.a(graphics, String.valueOf(n6), n5 + 50 + 1, 1 + (this.aB >> 1), 0, 6);
                n4 = 1 + (this.aB + 1);
                h.a(graphics, h.u);
                a.a(graphics, n5, n4, 102, 6);
                h.a(graphics, h.b);
                a.a(graphics, n5 + 1, n4 + 1, n6, 4);
                break;
            }
            case 17: {
                int n13;
                n4 = this.G / 3;
                n5 = 0;
                h.a(graphics, this.s);
                if (this.B != null) {
                    n6 = 0;
                    for (n13 = 0; n13 < this.B.length; ++n13) {
                        n6 = n4 * (n13 % 3);
                        if (this.av != null) {
                            if (this.av[n13] != null) {
                                this.av[n13].a(graphics, n6, n5, 20);
                            }
                            n6 += 26;
                        } else {
                            h.a(graphics, this.B[n13], n6, n5 + this.aJ, 20);
                            n6 += h.Y.stringWidth(this.B[n13]);
                        }
                        if (this.i) {
                            h.a(graphics, this.au[n13], n6, n5 + 6, 0, 6);
                            n6 += h.a((byte)0, this.au[n13]);
                        } else {
                            h.a(graphics, this.au[n13], n6, n5 + this.aJ, 20);
                            n6 += h.Y.stringWidth(this.au[n13]);
                        }
                        if (this.g != null && n13 < 4) {
                            int n14;
                            boolean bl = false;
                            boolean bl2 = false;
                            int n15 = n14 = Integer.parseInt(this.au[n13]);
                            if (this.B[n13].equals(a.a.ac[8])) {
                                n15 = b.a(this.g, this.g.l, null, false);
                            }
                            if (this.B[n13].equals(a.a.ac[9])) {
                                n15 = b.a(this.g, this.g.l, null);
                            }
                            if (this.B[n13].equals(a.a.ac[10])) {
                                n15 = b.b(this.g, this.g.l, null);
                            }
                            if (this.B[n13].equals(a.a.ac[11])) {
                                n15 = b.a(this.g, this.g.l);
                            }
                            if (n14 > n15) {
                                bl = true;
                            } else if (n14 < n15) {
                                bl2 = true;
                            }
                            if (bl) {
                                a.a.i.a(graphics, 0, n6, n5 + 6 - (this.aA >> 1), 6);
                            }
                            if (bl2) {
                                a.a.i.a(graphics, 1, n6, n5 + 6 + (this.aA >> 1), 6);
                            }
                        }
                        if (n13 != 2 && n13 != this.B.length - 1) continue;
                        n5 += this.aB;
                    }
                }
                if (this.aK == null) break;
                n6 = 0;
                for (n13 = 0; n13 < this.aK.length; ++n13) {
                    h.a(graphics, this.aK[n13], 0, n5 + this.aJ, 20);
                    n5 += this.aB;
                }
                break;
            }
            case 12: {
                n6 = 31;
                int n16 = this.G / 3;
                int n17 = h.g;
                int n18 = h.f;
                int n19 = 13;
                int n20 = 12;
                b b2 = a.a.o;
                b b3 = a.a.z[a.a.y];
                String[] stringArray = m.a(b2, b3, true);
                for (int k = 0; k < 2; ++k) {
                    int n21 = 0;
                    int n22 = 0;
                    boolean bl = false;
                    if (k == 1) {
                        n17 = h.j;
                        n18 = h.i;
                        n20 = 3;
                        n19 = 14;
                        if (n6 < m.A) {
                            n6 = m.A;
                        }
                        n22 = this.H - n6;
                        b2 = a.a.z[a.a.y];
                        b3 = a.a.o;
                        bl = b2.a(b2.l, b3, (int)b3.f, b3.g);
                        stringArray = m.a(b2, b3, bl);
                    }
                    a.a(graphics, 0, n22, this.G, n6, n19, n18, n17, this.U, 5, 1, 12, n20, this.ah);
                    if (k == 1) {
                        n22 += 5;
                    }
                    a.a(graphics, stringArray, 0, n22);
                    int n23 = h.b((byte)0) - 6 - 1;
                    n22 += 13;
                    if (b.a(b2, b3) && (k == 0 || k == 1 && bl)) {
                        h.a(graphics, "*2", 26, n22 + this.aA, 0, 20);
                    }
                    if (a.a.e != null && b2.l != null && b.c(b2.l) >= 0) {
                        a.a.e.a(graphics, b.c(b2.l), 26, n22, 24);
                    }
                    if (a.a.i != null && (k == 0 || k == 1 && bl)) {
                        if (b.b(b2, b3)) {
                            a.a.i.a(graphics, 0, 26 - g.a - 1, n22 + this.aA, 24);
                        } else if (b.b(b3, b2)) {
                            a.a.i.a(graphics, 1, 26 - g.a - 1, n22 + this.aA, 24);
                        }
                    }
                    n21 = n16 + 0;
                    m.a(graphics, b2, b2.e, n21, n22 + n23, n16);
                    h.a(graphics, String.valueOf(b2.e + "/" + b2.d[6]), n21 += n16, n22, 0, 20);
                    if (k != 1) continue;
                    a.a.h.a(graphics, 1, this.an, this.am - this.aA, 33);
                }
                graphics.setClip(0, 0, this.al, this.am);
                break;
            }
            case 16: {
                int n24 = 0;
                for (int k = 0; k < this.V.size(); ++k) {
                    a a3 = (a)this.V.elementAt(k);
                    a3.a(graphics, 0, 0, false);
                    if (a3.O != 17) continue;
                    n24 = a3.H >> 1;
                }
                graphics.setClip(0, 0, a.a.al, a.a.am);
                if (this.W > 0) {
                    a.a.g.a(graphics, 0, this.aA, a.a.am - n24, 6);
                }
                if (this.Z <= 1) break;
                a.a.g.a(graphics, 1, a.a.B - this.aA, a.a.am - n24, 10);
                break;
            }
            case 15: {
                int n25;
                int n26 = 0;
                int n27 = 0;
                int n28 = this.aO[0];
                for (n25 = 1; n25 <= this.aN; ++n25) {
                    n27 = n28;
                    n28 += this.aO[n25];
                }
                if (this.aN > 0) {
                    n26 = -n27;
                }
                for (n25 = 0; n25 < this.V.size(); ++n25) {
                    a a4 = (a)this.V.elementAt(n25);
                    if (a4.F < n27 || a4.F >= n28) continue;
                    a4.a(graphics, 0, n26, n25 == this.W);
                }
                graphics.setClip(0, 0, a.a.B, a.a.C);
                if (this.aN > 0) {
                    a.a.h.a(graphics, 0, a.a.B / 2, -this.aA, 17);
                }
                if (this.aN >= this.Z) break;
                graphics.setColor(2370117);
                n25 = this.aO[this.aN];
                if (this.aN > 0 && a.a.f != null) {
                    n25 += a.a.f.g;
                }
                graphics.fillRect(0, n25, this.al, a.a.C - n25);
                a.a.h.a(graphics, 1, a.a.B / 2, a.a.C + this.aA, 33);
                break;
            }
            case 3: {
                graphics.setClip(0, 0, n5, n6);
                n4 = aw;
                n4 = n4 + (1 + aw) + 12;
                n6 = a.a.g.f + this.S + this.aI - 10;
                int n29 = this.N;
                int n30 = this.N + this.aD;
                if (this.S > 0) {
                    if (n29 > 0) {
                        --n29;
                        n6 -= this.aB;
                    }
                } else if (this.S < 0) {
                    ++n30;
                }
                while (n29 < n30) {
                    int n31 = n29 % this.L;
                    if (n31 < 0) {
                        n31 += this.L;
                    }
                    int n32 = n6 + this.aB / 2;
                    o o2 = this.n[n29 % this.L].a(false);
                    if (o2 != null) {
                        o2.a(graphics, n32, aw);
                    }
                    int n33 = n32 - a.a.a.b;
                    int n34 = n4 - a.a.a.b;
                    if (n31 == this.K) {
                        a.a.a.a(graphics, n33 + 2, n34, 20);
                    }
                    if (n31 == this.J) {
                        a.a.a.a(graphics, n33 - this.aA, n34, 20);
                    }
                    n6 += this.aB;
                    ++n29;
                }
                a.a.g.a(graphics, 0, 0, n4, 6);
                a.a.g.a(graphics, 1, n5, n4, 10);
                break;
            }
            case 2: 
            case 5: {
                graphics.setClip(0, 0, n5, n6);
                int n35 = 0;
                graphics.setFont(this.aC);
                if (this.e != null) {
                    this.e.a(graphics, 0, 0, 20);
                    n35 = 0 + this.e.a;
                } else {
                    o o3 = this.g.a(false);
                    if (o3 != null) {
                        o3.a(graphics, 0, this.H - aj - m.Y >> 1);
                        n35 = 0 + m.Y;
                    }
                }
                int n36 = n35;
                int n37 = 0;
                h.a(graphics, h.m);
                h.a(graphics, this.g.k.e, n36, 0, 0);
                h.a(graphics, h.B);
                h.a(graphics, this.g.p.g, n36 += this.aC.stringWidth(this.g.k.e) + 1, 0, 0);
                n36 = n35;
                n37 = 0 + h.ac;
                int n38 = this.g.a(graphics, n36, n37, 20, this.g.e, -1, true, false, true);
                a.a.b.a(graphics, n36 += n38 + 2, n37 + 6, 6);
                h.a(graphics, String.valueOf(this.g.o), n36 += a.a.b.a + 2, n37 + 6, 0, 6);
                n36 = n35;
                a.a(graphics, 13, n36, n37 += 13, 0);
                h.a(graphics, String.valueOf(this.g.j + 1), n36 += 18, n37 + 6, 0, 6);
                n36 += h.a((byte)0, String.valueOf(this.g.j + 1)) + 2;
                if (this.ar == null) break;
                for (int k = 0; k < this.ar.length; ++k) {
                    this.ar[k].a(graphics, n36, n37 + 6, 6);
                    n36 += this.af + 1;
                }
                break;
            }
            case 14: {
                graphics.setFont(this.aC);
                if (this.aF == 0) {
                    graphics.setColor(m.a(this.s, this.u, this.U, 5));
                    int n39 = n6 / 2;
                    h.a(graphics, this.B[this.J], n5 / 2, (n6 - h.ab) / 2 - 1, 17);
                    a.a.g.a(graphics, 0, 0, n39, 6);
                    a.a.g.a(graphics, 1, n5, n39, 10);
                    break;
                }
                int n40 = n5 / 4;
                n4 = 0;
                for (int k = 0; k < this.B.length; ++k) {
                    if (k == this.J) {
                        graphics.setColor(h.B);
                        if (this.as != null && this.d) {
                            this.as.a(graphics, n40 - this.aC.stringWidth(this.B[this.J]) / 2 - this.aA, 0, 24);
                        }
                    } else {
                        graphics.setColor(m.a(h.m, this.u, this.U, 5));
                    }
                    h.a(graphics, this.B[k], n40, 0, 17);
                    n40 += n5 / 2;
                }
                break;
            }
            case 9: {
                int n41 = this.aE;
                for (n4 = 0; n4 < this.L; ++n4) {
                    h.a(graphics, this.B[0], n41, this.aJ, 20);
                }
                break;
            }
            case 1: 
            case 7: 
            case 10: 
            case 11: {
                int n42;
                int n43;
                int n44;
                graphics.setFont(this.aC);
                if (this.e != null) {
                    if (this.O == 7) {
                        graphics.setClip(0, 0 - aj - this.e.b, a.a.B, this.e.b);
                        if (this.aQ) {
                            this.e.a(graphics, 0, -aj, 36);
                        } else {
                            this.e.a(graphics, n5, -aj, 40);
                        }
                    } else {
                        this.e.a(graphics, -8, n6, 36);
                    }
                }
                n4 = 0;
                int n45 = 0;
                graphics.setClip(0, 0, n5 -= this.R, this.H - 10);
                if (this.aK != null) {
                    graphics.setColor(m.a(h.m, this.u, this.U, 5));
                    for (n44 = 0; n44 < this.aK.length; ++n44) {
                        h.a(graphics, this.aK[n44], this.R + n5 / 2, n45 + this.aJ, 17);
                        n45 += this.aB;
                    }
                    graphics.setColor(10463131);
                    n4 = n45;
                }
                n44 = n45 + this.aI;
                graphics.setColor(this.s);
                int n46 = this.N;
                int n47 = this.N + this.aD;
                if (this.O == 11) {
                    n47 = this.N + this.M;
                }
                if (this.S > 0) {
                    --n46;
                    n45 -= this.aB;
                } else if (this.S < 0) {
                    ++n47;
                }
                if (n47 > this.L) {
                    n47 = this.L;
                }
                n45 += this.S + this.aI;
                graphics.setClip(this.R, n4, n5, n6 - n4);
                n4 = n5;
                if (this.aM) {
                    n4 -= a.a.h.f;
                }
                int n48 = this.R + n4 / 2;
                if (this.ar != null) {
                    n43 = n45;
                    for (n42 = n46; n42 < n47; ++n42) {
                        if (this.L > this.B.length && n42 == this.L - 1) continue;
                        if (this.ar[n42] != null) {
                            this.ar[n42].a(graphics, this.ab, n43 + (this.aB >> 1) + 1, 10);
                        }
                        n43 += this.aB;
                    }
                }
                for (n43 = n46; n43 < n47; ++n43) {
                    n42 = 0;
                    if (n45 < n44) {
                        n42 = n44 - n45;
                    } else if (n45 + this.aB > n6 - this.aI) {
                        n42 = n45 + this.aB - n6 + this.aI;
                    }
                    if (this.O == 11 && n43 == this.J) {
                        graphics.setColor(h.e);
                        if (this.as != null && this.d) {
                            if (this.ag > 20) {
                                this.as.a(graphics, 0 + this.aA, n45 - this.S + (this.aB >> 1), 6);
                            } else {
                                this.as.a(graphics, 0 + this.aA, n45 - this.S + this.aB, 36);
                            }
                        }
                        if (this.y) {
                            a.a(graphics, this.ab, n45, n4 - this.ab, this.aB);
                            if (this.B.length == 0) break block0;
                        }
                        if (this.L > this.B.length && n43 == this.L - 1) continue;
                        n46 = this.m != null ? m.a(this.u, this.m[n43], this.aB - n42, this.aB) : m.a(this.u, this.s, this.aB - n42, this.aB);
                    } else {
                        if (this.L > this.B.length && n43 == this.L - 1) continue;
                        n46 = this.m != null ? m.a(this.u, this.m[n43], this.aB - n42, this.aB) : m.a(this.u, this.s, this.aB - n42, this.aB);
                    }
                    n46 = m.a(n46, this.u, this.U, 5);
                    graphics.setColor(n46);
                    if (this.O == 1) {
                        if (this.av != null) {
                            if (this.av[n43] != null) {
                                this.av[n43].a(graphics, this.R, n45 + this.aJ, 20);
                            }
                        } else {
                            h.a(graphics, this.B[n43], this.R, n45 + this.aJ, 20);
                        }
                        if (this.au != null) {
                            if (this.i) {
                                h.a(graphics, this.au[n43], this.R + n4, n45 + (this.aB >> 1), 0, 10);
                            } else {
                                h.a(graphics, this.au[n43], this.R + n4, n45 + this.aJ, 24);
                            }
                        }
                    } else {
                        if (this.ab >= 0) {
                            h.a(graphics, this.B[n43], this.ab, n45 + this.aJ, 20);
                            if (this.l && n43 == this.k) {
                                a.a.c.a(graphics, this.ab + this.aC.stringWidth(this.B[n43]), n45 + this.aJ + (this.aB >> 1), 6);
                            }
                        } else {
                            if (this.O == 10 && this.i) {
                                h.a(graphics, this.B[n43], n48, n45 + (this.aB >> 1), 0, 3);
                            } else {
                                h.a(graphics, this.B[n43], n48, n45 + this.aJ - 2, 17);
                            }
                            if (this.c != null && n43 == 0) {
                                this.c.a(graphics, n48 - 1 - (this.aC.stringWidth(this.B[n43]) >> 1), n45 + this.aJ, 24);
                            }
                        }
                        if (this.au != null) {
                            if (this.i) {
                                h.a(graphics, this.au[n43], this.R + n4, n45 + (this.aB >> 1), 0, 10);
                            } else {
                                h.a(graphics, this.au[n43], this.R + n4, n45 + this.aJ, 24);
                            }
                        }
                    }
                    n45 += this.aB;
                }
                if (!this.aM) break;
                n43 = a.a.h.g;
                n42 = a.a.h.f;
                n46 = a.a.h.f / 2;
                n4 = n6 - (n43 << 1) - 2;
                n45 = n5 - (n42 + n46) / 2;
                if (n4 > 2) {
                    graphics.setColor(this.s);
                    a.a(graphics, n45, n43 + 1, n46, n4);
                    n44 = (n4 - 2) * this.aD / this.L;
                    if (n44 < 1) {
                        n44 = 1;
                    }
                    graphics.setColor(2370117);
                    a.a(graphics, n45 + 1, n43 + (n4 - 2) * this.N / this.L + 2, n46 - 2, n44);
                    a.a.h.a(graphics, 0, n5 - n42, 0, 20);
                    a.a.h.a(graphics, 1, n5 - n42, n6, 36);
                    break;
                }
                if (this.N > 0) {
                    a.a.h.a(graphics, 0, n5 - n42, 0, 20);
                }
                if (this.N + this.aD >= this.L) break;
                a.a.h.a(graphics, 1, n5 - n42, n6, 36);
            }
        }
        graphics.translate(-n2, -n3);
        graphics.setClip(0, 0, this.al, this.am);
        if (f.ak.T == this && this.v == 2) {
            if (this.at[0] && this.O != 12) {
                a.a(graphics, 0, (int)f.ak.ah, this.am);
            }
            if (this.at[1]) {
                a.a(graphics, 1, (int)f.ak.ai, this.am);
            }
        }
    }

    private static int a(String[] stringArray, boolean bl) {
        if (stringArray == null) {
            return 0;
        }
        int n2 = 0;
        int n3 = stringArray.length;
        for (int k = 0; k < n3; ++k) {
            int n4 = bl ? h.a((byte)0, stringArray[k]) : h.Y.stringWidth(stringArray[k]);
            if (n4 <= n2) continue;
            n2 = n4;
        }
        return n2;
    }

    public static void a(Graphics graphics, int n2, int n3, int n4, int n5) {
        if (n5 <= 2) {
            graphics.fillRect(n2, n3, n4, n5);
            return;
        }
        graphics.fillRect(n2, n3 + 1, n4, n5 - 2);
        graphics.fillRect(n2 + 1, n3, n4 - 2, n5);
    }

    public static void a(Graphics graphics, int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9, int n10, int n11, int n12, int n13, boolean bl) {
        int n14;
        int n15;
        int n16;
        int n17;
        int n18;
        if (n11 == 0 || n12 == 0) {
            return;
        }
        n10 = n11;
        if (n11 == -1) {
            n11 = 4;
        }
        if (n12 == -1) {
            n12 = 12;
        }
        j j2 = a.a.j;
        int n19 = n3;
        if ((n6 & 1) == 0) {
            n19 += 4;
        }
        int n20 = n3 + n5;
        if ((n6 & 2) == 0) {
            n20 -= 4;
        }
        graphics.setClip(n2, n3, n4, n5);
        graphics.setColor(n7);
        graphics.fillRect(n2, n3, n4, n5);
        if (n8 != n7) {
            n18 = n5 / n11;
            n17 = n18 / n12;
            if (n12 > n18) {
                n12 = n18;
                n17 = 1;
            }
            if (n11 == 100) {
                n12 = 12;
                n17 = 1;
            }
            for (n16 = 0; n16 < n12; ++n16) {
                n15 = m.a(n8, n7, n16, n12);
                n14 = m.a(n15, n7, n9, 5);
                graphics.setColor(n14);
                graphics.fillRect(n2, n19, n4, n17);
                if (n11 == 4 && n10 != -1) {
                    graphics.fillRect(n2, n20, n4, n17);
                }
                n19 += n17;
                n20 -= n17;
            }
        }
        if (n6 != 15) {
            n18 = (n6 & 4) == 0 ? 1 : 0;
            n17 = (n6 & 8) == 0 ? 1 : 0;
            n16 = (n6 & 1) == 0 ? 1 : 0;
            n15 = (n6 & 2) == 0 ? 1 : 0;
            n14 = n4 / j2.f - 2;
            if (n4 % j2.f != 0) {
                ++n14;
            }
            if (n18 == 0) {
                ++n14;
            }
            if (n17 == 0) {
                ++n14;
            }
            n6 = n5 / j2.g - 2;
            if (n5 % j2.g != 0) {
                ++n6;
            }
            if (n16 == 0) {
                ++n6;
            }
            if (n15 == 0) {
                ++n6;
            }
            n7 = n2;
            if (n18 != 0) {
                n7 += j2.f;
            }
            n8 = n3 + n5 - j2.g;
            for (n9 = 0; n9 < n14; ++n9) {
                if (n16 != 0) {
                    j2.a(graphics, 1, n7, n3, 0);
                }
                if (n15 != 0) {
                    j2.a(graphics, 6, n7, n8, 0);
                }
                n7 += j2.f;
            }
            n9 = n3;
            if (n16 != 0) {
                n9 += j2.g;
            }
            n7 = n2 + n4 - j2.f;
            for (n10 = 0; n10 < n6; ++n10) {
                if (n18 != 0) {
                    j2.a(graphics, 3, n2, n9, 0);
                }
                if (n17 != 0) {
                    j2.a(graphics, 4, n7, n9, 0);
                }
                n9 += j2.g;
            }
            graphics.setClip(0, 0, a.a.al, a.a.am);
            if (n18 != 0 && n16 != 0) {
                j2.a(graphics, 0, n2, n3, 0);
            }
            if (n17 != 0 && n16 != 0) {
                j2.a(graphics, 2, n7, n3, 0);
            }
            if (n18 != 0 && n15 != 0) {
                j2.a(graphics, 5, n2, n8, 0);
            }
            if (n17 != 0 && n15 != 0) {
                j2.a(graphics, 7, n7, n8, 0);
            }
            if (bl) {
                if (n16 != 0) {
                    a.a.k[1].a(graphics, n2 + (n4 >> 1), n3 + (aj >> 1), 3);
                }
                if (n15 != 0) {
                    a.a.k[6].a(graphics, n2 + (n4 >> 1), n3 + n5 - (aj >> 1), 3);
                }
                if (n18 != 0) {
                    a.a.k[3].a(graphics, n2 + (ai >> 1), n3 + (n5 >> 1), 3);
                }
                if (n17 != 0) {
                    a.a.k[4].a(graphics, n2 + n4 - (ai >> 1), n3 + (n5 >> 1), 3);
                }
            }
        }
        if (n13 != 15) {
            n18 = (n13 & 4) == 0 ? 1 : 0;
            n17 = (n13 & 8) == 0 ? 1 : 0;
            n16 = (n13 & 1) == 0 ? 1 : 0;
            int n21 = n15 = (n13 & 2) == 0 ? 1 : 0;
            if (n18 != 0) {
                a.a.d.a(graphics, 0, n2, n3, 36);
            }
            if (n17 != 0) {
                a.a.d.a(graphics, 1, n2 + n4, n3, 40);
            }
            if (n16 != 0) {
                a.a.d.a(graphics, 2, n2, n3 + n5, 20);
            }
            if (n15 != 0) {
                a.a.d.a(graphics, 3, n2 + n4, n3 + n5, 24);
            }
        }
    }

    static {
        aw = h.V > 143 ? 2 : 1;
        ax = (aw << 1) + 1;
        ai = (byte)8;
        aj = (byte)6;
    }
}

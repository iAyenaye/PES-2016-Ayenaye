/*
 * Decompiled with CFR 0.152.
 */
/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class c {
    private static int P = i.e(4096);
    private static int Q = i.e(0x400000);
    private static final int R = i.c(80);
    private static final int S = i.c(32);
    private static final int T = i.c(32);
    private static final int U = (T - R << 8) / 142;
    private static final int V = i.c(32);
    private static final int W = i.b(32);
    private static final int X = i.c(36);
    public int a;
    public int b;
    public int c;
    public int d;
    public final int e;
    public byte[] a;
    public int f;
    public int g;
    public byte a;
    public byte b;
    public c a;
    public String a;
    public static int h;
    public static int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    private static int Y;
    private int Z;
    private int aa;
    public int t;
    private static int ab;
    public c b;
    public byte c;
    public boolean a;
    public int u;
    public static final int[] a;
    public static byte[] b;
    private static final byte[][] a;
    private static final int[][] b;
    public static final int[][] a;
    public int v;
    public int w;
    private int ac;
    private int ad;
    private boolean c;
    private boolean d;
    private boolean e;
    private static int ae;
    private static boolean f;
    public static int x;
    public static int y;
    public static int z;
    public static int A;
    public int B;
    public static final int[] b;
    private static int af;
    private static c d;
    private static boolean g;
    private static int ag;
    private static int ah;
    private static int ai;
    private static int aj;
    private static int ak;
    private static int al;
    public int C;
    public int D;
    public int E;
    private static c e;
    private static c f;
    private static int[] d;
    public byte d;
    public int F;
    public boolean b;
    public d a = new byte[6];
    private int am = 2;
    private static byte[] c;
    private static byte[] d;
    private static short[] a;
    private static short[] b;
    public int G = -1;
    public int H = -1;
    public int I = -1;
    private int an = -1;
    private int ao;
    public int J;
    private static final int[] e;
    public static c c;
    public int K;
    public static int L;
    public static int M;
    public static int N;
    public static final int[] c;
    private static final int[][] c;
    private static int ap;
    private static int aq;
    public int O;
    private static short[][][] a;
    private int ar;
    private int as;
    private int at;
    private static int[] f;
    private c g;
    private int au;
    private int av;
    private int aw;
    private int ax;
    private static int ay;
    private int az;
    private int aA;
    private boolean h;
    private boolean i;
    private int aB;
    private int aC;
    private int aD;
    private int aE;
    private int aF;
    private int aG;
    private int aH;
    private int aI;
    private static final int[][] d;
    private static int aJ;
    private static final int[] g;
    private static int aK;
    private static int aL;

    public c(int n) {
        this.e = n;
        this.F = 65536;
    }

    public final void a(int n) {
        this.c = n < 11 ? n : n - 11;
        if (this.c == 0) {
            this.j |= 1;
        }
        this.f();
        this.k = 14592;
        this.l = 10200;
        this.s = -1;
        this.o = 0;
        this.p = 0;
        this.aw = 2;
    }

    public static final void a() {
        d = null;
        e = null;
        f = null;
        c = null;
        c = null;
        a = null;
        d = null;
        b = null;
        c.a[0] = null;
        c.a[1] = null;
        c.b[0] = null;
        c.b[1] = null;
        b = null;
        a = null;
    }

    /*
     * Unable to fully structure code
     */
    public final void b() {
        block289: {
            if (this.a) {
                if (this.H == -1) {
                    var0_1 = ~(1 << this.c + this.b);
                    c.aJ &= var0_1;
                    c.aK &= var0_1;
                    c.aL &= var0_1;
                    return;
                }
                this.a(-1, true);
            }
            this.l();
            var1_2 = this;
            if (var1_2.I == var1_2.H) break block289;
            switch (var1_2.H) {
                case 0: {
                    var2_6 = null;
                    var1_2.aw = 2;
                    break;
                }
                case 1: {
                    break;
                }
                case 2: {
                    var2_7 = null;
                    var1_2.aw = 2;
                    break;
                }
                case 3: {
                    var2_8 = null;
                    var3_89 = false;
                    var1_2.at = 0;
                    break;
                }
                case 4: {
                    var2_9 = null;
                    var3_90 = false;
                    var1_2.at = 0;
                    break;
                }
                case 5: {
                    var2_10 = var1_2;
                    c.c(var2_10.a);
                    var3_91 = var2_10;
                    var2_10.aw = 2;
                    var2_11 = 0;
                    var3_91 = var2_10;
                    var2_10.at = var2_11;
                    break;
                }
                case 6: {
                    g.c = null;
                    break;
                }
                case 7: {
                    var2_12 = null;
                    var2_13 = 0;
                    var3_92 = var1_2;
                    var1_2.at = var2_13;
                    break;
                }
                case 8: {
                    var2_14 = null;
                    var1_2.e(0);
                    break;
                }
                case 9: {
                    break;
                }
                case 10: {
                    var2_15 = null;
                    var1_2.G();
                    break;
                }
                case 11: {
                    var2_16 = null;
                    var1_2.e(0);
                    break;
                }
                case 12: {
                    var2_17 = null;
                    var1_2.e(0);
                    break;
                }
                case 13: {
                    var2_18 = null;
                    var1_2.h();
                    break;
                }
                case 14: {
                    break;
                }
                case 15: {
                    break;
                }
                case 16: {
                    break;
                }
                case 17: {
                    break;
                }
                case 18: {
                    var2_19 = null;
                    var1_2.h();
                    break;
                }
                case 19: {
                    var2_20 = var1_2;
                    c.ap = -1;
                    var2_20.e(0);
                    break;
                }
                case 20: {
                    var2_21 = null;
                    var1_2.e(0);
                    break;
                }
                case 21: {
                    var2_22 = null;
                    var1_2.e(0);
                    break;
                }
                case 22: {
                    var2_23 = null;
                    var1_2.e(0);
                    break;
                }
                case 23: {
                    var2_24 = null;
                    var1_2.e(0);
                    break;
                }
                case 24: {
                    break;
                }
                case 25: {
                    var2_25 = var1_2;
                    var2_25.h();
                    var2_25.e(0);
                    break;
                }
                case 26: {
                    break;
                }
                case 27: {
                    g.c = null;
                    break;
                }
                case 28: {
                    var2_26 = null;
                    var1_2.e(0);
                    break;
                }
                case 29: {
                    var2_27 = null;
                    var1_2.e(0);
                    break;
                }
                case 30: {
                    var2_28 = null;
                    var1_2.e(0);
                    break;
                }
                case 31: {
                    var2_29 = null;
                    var1_2.e(0);
                    break;
                }
                case 33: {
                    var2_30 = null;
                    var1_2.h();
                    break;
                }
                case 32: {
                    var2_31 = var1_2;
                    var2_31.h();
                    var2_31.e(0);
                    break;
                }
                case 34: {
                    break;
                }
                case 35: {
                    var1_2.G();
                    break;
                }
                case 36: {
                    var2_32 = null;
                    var1_2.e(0);
                    break;
                }
                case 37: {
                    var2_33 = var1_2;
                    var2_33.h();
                    var2_33.e(0);
                    break;
                }
                case 38: {
                    var1_2.L();
                }
            }
            var1_2.G = var1_2.H;
            var1_2.H = var1_2.I;
            switch (var1_2.H) {
                case 0: {
                    var2_34 = null;
                    var1_2.l(1);
                    break;
                }
                case 1: {
                    var2_35 = var1_2;
                    var2_35.l(1);
                    var2_35.m(0);
                    c.c(var2_35.a);
                    if (c.f != null && c.f.a == var2_35.a) {
                        c.f = null;
                    }
                    if (c.e == null || c.e.a != var2_35.a) break;
                    c.e = null;
                    break;
                }
                case 2: {
                    var2_36 = null;
                    var1_2.l(1);
                    break;
                }
                case 3: {
                    var2_37 = var1_2;
                    var2_37.p();
                    var2_37.l(1);
                    var2_37.m(33);
                    var2_37.a(var2_37.k, var2_37.l, true, true);
                    var2_37.ao = 0;
                    break;
                }
                case 4: {
                    var2_38 = var1_2;
                    var2_38.r();
                    var2_38.ao = 0;
                    break;
                }
                case 5: {
                    var2_39 = var1_2;
                    var2_39.s();
                    var2_39.ao = 0;
                    break;
                }
                case 6: {
                    var2_40 = var1_2;
                    var2_40.l(1);
                    g.c = var2_40;
                    break;
                }
                case 7: {
                    var2_41 = var1_2;
                    var2_41.e(-1);
                    var2_41.o = 0;
                    var2_41.p = 0;
                    c.c(var2_41.a);
                    break;
                }
                case 8: {
                    var2_42 = var1_2;
                    var2_42.e(96);
                    var2_42.o = 0;
                    var2_42.p = 0;
                    var2_42.l(1);
                    var2_42.m(33);
                    var2_42.a(var2_42.k, var2_42.l, true, true);
                    c.aq = var2_42.r;
                    break;
                }
                case 9: {
                    var2_43 = var1_2;
                    var2_43.q();
                    var2_43.l(1);
                    var2_43.m(33);
                    var2_43.a(var2_43.k, var2_43.l, true, true);
                    break;
                }
                case 10: {
                    var2_44 = var1_2;
                    if (var2_44.G != 35) {
                        var2_44.H = var2_44.I = 35;
                        var2_44.E();
                        break;
                    }
                    c.c(var2_44.a);
                    var2_44.e(-2);
                    var2_44.m(33);
                    break;
                }
                case 11: {
                    var2_45 = var1_2;
                    var2_45.e(-1);
                    var2_45.l(1);
                    var2_45.m(33);
                    var2_45.o = 0;
                    var2_45.p = 0;
                    c.ae = 0;
                    var2_45.ao = 36;
                    c.f = false;
                    break;
                }
                case 12: {
                    var2_46 = var1_2;
                    var2_46.e(-1);
                    var2_46.b = false;
                    var2_46.J = 0;
                    var2_46.k = var2_46.c + var2_46.b - 11 << 8;
                    var2_46.l = 8704;
                    break;
                }
                case 13: {
                    var2_47 = var1_2;
                    var2_47.l(1);
                    var2_47.m(83);
                    var2_47.ao = -g.d[var2_47.a][10];
                    if (32 != b.a || 7 > g.m) break;
                    g.m();
                    break;
                }
                case 14: {
                    var2_48 = var1_2;
                    var2_48.l(1);
                    var2_48.h();
                    var2_48.ao = g.d[var2_48.a][8];
                    if (c.f != null && c.f.a == var2_48.a) {
                        c.f = null;
                    }
                    if (c.e == null || c.e.a != var2_48.a) break;
                    c.e = null;
                    break;
                }
                case 15: {
                    var2_49 = null;
                    var1_2.l(1);
                    break;
                }
                case 16: {
                    break;
                }
                case 17: {
                    var2_50 = null;
                    var1_2.l(1);
                    break;
                }
                case 18: {
                    var2_51 = var1_2;
                    var1_2.ao = 9;
                    var3_93 = 4 - (var2_51.a[3] >> 2);
                    var2_51.ao -= 9 >> var3_93;
                    var2_51.m(0);
                    var2_51.l(1);
                    var2_51.f(var2_51.k + i.c(var2_51.r), var2_51.l + i.b(var2_51.r));
                    break;
                }
                case 19: {
                    var2_52 = var1_2;
                    var2_52.l(1);
                    var2_52.e(-1);
                    var2_52.a(e.a, e.b, true, true);
                    var2_52.m(83);
                    break;
                }
                case 20: {
                    var2_53 = var1_2;
                    var2_53.p();
                    var2_53.l(0);
                    var2_53.ao = 45;
                    break;
                }
                case 21: {
                    var2_54 = var1_2;
                    ** GOTO lbl455
                }
                case 22: {
                    var2_55 = var1_2;
                    var2_55.r();
                    var2_55.ao = 45;
                    break;
                }
                case 23: {
                    var2_56 = var1_2;
                    var2_56.l(0);
                    var2_56.e(16);
                    var2_56.k = 0;
                    if (var2_56.a == 0) {
                        var2_56.l = 960;
                        var2_56.r = -64;
                    } else {
                        var2_56.l = -960;
                        var2_56.r = 64;
                    }
                    var2_56.l();
                    var2_56.o = 0;
                    var2_56.p = 0;
                    var2_56.ao = 0;
                    break;
                }
                case 24: {
                    var2_57 = var1_2;
                    var2_57.e(0);
                    var2_57.l(32);
                    if (g.a != null) break;
                    var3_94 = var2_57;
                    var3_94.k = var3_94.v + i.c(0, 128) - 64;
                    var3_94.l = var3_94.w + i.c(0, 128) - 64;
                    var3_94.o = 0;
                    var3_94.p = 0;
                    var4_107 = 0;
                    if (((var3_94.as | c.f[var3_94.a]) & ~var3_94.at & 32) != 0 && i.h(var3_94.k, var3_94.l) < c.g[var3_94.a]) {
                        var3_94.k = var3_94.a == 0 ? -c.g[var3_94.a] : c.g[var3_94.a];
                    }
                    var3_94.l();
                    var3_94.r = i.e(var3_94.Z, var3_94.aa);
                    break;
                }
                case 25: {
                    var2_58 = var1_2;
                    var2_58.s();
                    var2_58.ao = 45;
                    break;
                }
                case 26: {
                    var2_59 = var1_2;
                    var2_59.l(1);
                    var2_59.m(33);
                    var2_59.e(0);
                    var2_59.ao = 9;
                    var2_59.a(0, 0, false, false);
                    break;
                }
                case 27: {
                    var2_60 = var1_2;
                    var2_60.l(1);
                    var2_60.m(83);
                    var2_60.e(0);
                    var2_60.a(0, 0, false, false);
                    g.c = var2_60;
                    break;
                }
                case 28: {
                    var2_61 = var1_2;
                    var2_61.e(-1);
                    var2_61.o = 0;
                    var2_61.p = 0;
                    var2_61.ao = 45;
                    break;
                }
                case 29: {
                    var2_62 = var1_2;
                    var2_62.e(-1);
                    var2_62.o = 0;
                    var2_62.p = 0;
                    var2_62.ao = 18;
                    break;
                }
                case 30: {
                    var2_63 = var1_2;
                    var2_63.l(1);
                    var2_63.e(8);
                    var2_63.m(83);
                    var2_63.J = i.c(0, c.e.length) & -2;
                    var2_63.ao = i.c(0, 18);
                    break;
                }
                case 31: {
                    var2_64 = var1_2;
                    var2_64.e(-1);
                    var2_64.ao = 45;
                    break;
                }
                case 33: {
                    var2_65 = var1_2;
                    var2_65.l(1);
                    var2_65.ao = 0;
                    break;
                }
                case 32: {
                    var2_66 = var1_2;
                    var2_66.l(1);
                    var2_66.e(64);
                    break;
                }
                case 34: {
                    var2_67 = var1_2;
                    var2_67.q();
                    var2_67.l(0);
                    var2_67.ao = 45;
                    break;
                }
                case 35: {
                    var1_2.E();
                    break;
                }
                case 36: {
                    var2_68 = var1_2;
                    var2_68.e(-1);
                    var2_68.l(1);
                    var2_68.m(33);
                    var2_68.o = 0;
                    var2_68.p = 0;
                    c.ae = i.c(0, 5);
                    var2_68.ao = 36;
                    c.f = false;
                    break;
                }
                case 37: {
                    var2_54 = var1_2;
                    if (g.v == 16) {
                        if (var2_54.a == (g.d & 3)) {
                            if (c.c == var2_54) {
                                var3_95 = c.L;
                                var4_107 = c.M;
                                var2_54.l(1);
                                var2_54.e(66);
                            } else {
                                var3_95 = i.c(0, 2) == 0 ? c.L - 1280 + i.c(0, 1024) : c.L + 256 + i.c(0, 1280);
                                var4_107 = c.M - i.c(0, 2560);
                                var2_54.l(3);
                                var2_54.e(64);
                            }
                            var2_54.a(var3_95, var4_107, true, true);
                            var2_54.f(var3_95, var4_107 << 1);
                            var2_54.m(111);
                            break;
                        }
                    } else if (g.c != 4 && g.c != 5 && var2_54.a == 0 ^ (g.y & 4) != 0) {
                        var2_54.l(3);
                        var2_54.e(64);
                        if (c.c == var2_54) {
                            var2_54.a(c.L, c.M, true, true);
                        } else {
                            if ((c.N = -c.N) >= 0) {
                                c.N += 800;
                            }
                            var2_54.a(c.L + c.N, c.M, true, true);
                        }
                        var2_54.f(c.L, c.M << 1);
                        var2_54.m(111);
                        break;
                    }
lbl455:
                    // 4 sources

                    var2_54.e(-1);
                    var2_54.o = 0;
                    var2_54.p = 0;
                }
            }
        }
        block81 : switch (var1_2.H) {
            case 0: {
                var2_69 = var1_2;
                if (g.c[var2_69.a] != var2_69) {
                    if ((var2_69.j & 1) != 0) {
                        var2_69.a(32, true);
                        break;
                    }
                    if (g.i == var2_69.a) {
                        var2_69.a(16, true);
                        break;
                    }
                    var2_69.a(17, true);
                    break;
                }
                if (g.v != 3) {
                    if (g.i != var2_69.a) {
                        var2_69.a(1, true);
                        break;
                    }
                    if ((var2_69.B & 2) == 0) {
                        var2_69.a(2, true);
                        break;
                    }
                }
                if (32 == b.a) {
                    if (0 != b.f) break;
                    if (8 == g.m || 10 == g.m) {
                        if (1 == g.p) {
                            g.n();
                        } else {
                            g.m();
                        }
                    } else if (9 == g.m) {
                        g.m();
                    }
                }
                var2_69.i(-1);
                var2_69.n();
                var2_69.m();
                if (g.v == 3) {
                    c.b[2 + var2_69.a] = 1;
                    break;
                }
                if (var2_69.b(var2_69.H)) break;
                var3_96 = var2_69.aa;
                if (c.b[2 + var2_69.a] == 512 && c.ag * i.c(var2_69.r) + c.ah * i.b(var2_69.r) < -(c.ak * c.T)) {
                    var3_96 = c.ah > 0 ? (var3_96 -= 120) : (var3_96 += 120);
                    if (var2_69.a == 0) {
                        var2_69.f(13440, 0);
                    } else {
                        var2_69.f(-13440, 0);
                    }
                    var2_69.B &= -5;
                }
                var2_69.a(var2_69.Z, var3_96, false, false);
                break;
            }
            case 1: {
                var2_70 = var1_2;
                if (g.c[var2_70.a] != var2_70) {
                    if ((var2_70.j & 1) != 0) {
                        var2_70.a(32, true);
                        break;
                    }
                    if (g.i == var2_70.a) {
                        var2_70.a(16, true);
                        break;
                    }
                    var2_70.a(17, true);
                    break;
                }
                if (e.c >= 405) {
                    var2_70.a(2, true);
                    break;
                }
                if ((g.b[var2_70.a] && (b.c[12 + var2_70.a] & 4112) != 0 || !g.b[var2_70.a] && (b.c[8 + var2_70.a] & 128) != 0) && var2_70.i(2)) {
                    c.b[2 + var2_70.a] = 1;
                    break;
                }
                if ((var2_70.a == b.j || b.b) && !g.b[var2_70.a] && (b.c[8 + var2_70.a] & 262144) != 0) {
                    g.b(9);
                    var3_97 = g.a(var2_70.a, 2, 0, true, true);
                    var4_108 = var2_70 == var3_97[0] ? var3_97[1] : var3_97[0];
                    if (null == var4_108) break;
                    g.b(var4_108);
                    g.a[var2_70.a] = true;
                    g.g[var2_70.a] = 9;
                    break;
                }
                if ((b.c[0 + var2_70.a] & 4112) == 0) {
                    if (var2_70.e(0)) break;
                    var2_70.n();
                    var2_70.m();
                    break;
                }
                if (g.b != null && g.b.a != var2_70.a && !g.b.a && (g.b.B & 2) != 0) {
                    if (var2_70.k(2)) break;
                    var3_98 = g.b.k - var2_70.k;
                    var4_107 = g.b.l - var2_70.l;
                    var1_3 = g.b.o * g.b.o + g.b.p * g.b.p - 12321 >> 8;
                    var5_111 = g.b.o * var3_98 + g.b.p * var4_107 >> 8;
                    var3_98 = var3_98 * var3_98 + var4_107 * var4_107 >> 8;
                    var1_3 = var1_3 == 0 ? (var5_111 != 0 ? -var3_98 / var5_111 : -1) : ((var3_98 = var5_111 * var5_111 - (var1_3 * var3_98 << 2)) < 0 ? -1 : (var3_98 == 0 ? -var5_111 / (var1_3 << 1) : (var1_3 > 0 ? (-var5_111 + i.e(var3_98)) / (var1_3 << 1) : (-var5_111 - i.e(var3_98)) / (var1_3 << 1))));
                    if (var1_3 > 0) {
                        var3_98 = g.b.k + g.b.o * var1_3 - var2_70.k;
                        var1_3 = g.b.l + g.b.p * var1_3 - var2_70.l;
                    } else {
                        var3_98 = var2_70.Z;
                        var1_3 = var2_70.aa;
                    }
                    var4_107 = g.b.k - var2_70.k;
                    var5_111 = g.b.l - var2_70.l;
                    if (g.b.Z * var4_107 + g.b.aa * var5_111 > 0 && g.b.t != 0) {
                        var6_114 = 51200 / g.b.t;
                        if (g.b.Z * var5_111 < g.b.aa * var4_107) {
                            var3_98 -= g.b.aa * var6_114 >> 8;
                            var1_3 += g.b.Z * var6_114 >> 8;
                        } else {
                            var3_98 += g.b.aa * var6_114 >> 8;
                            var1_3 -= g.b.Z * var6_114 >> 8;
                        }
                    }
                    var2_70.a(var3_98, var1_3, false, false);
                    if (i.h(var3_98, var1_3) < 1024) {
                        var2_70.m(g.h[0]);
                    } else {
                        var2_70.m(111);
                    }
                } else {
                    if (var2_70.e(0)) break;
                    if (g.d[var2_70.a] == var2_70) {
                        var2_70.a(g.g[var2_70.a][0], g.g[var2_70.a][1], true, false);
                    } else {
                        var2_70.a(var2_70.Z, var2_70.aa, false, false);
                    }
                    var2_70.m(111);
                }
                var2_70.j(-8);
                break;
            }
            case 2: {
                var2_71 = var1_2;
                if (g.c[var2_71.a] != var2_71) {
                    if ((var2_71.j & 1) != 0) {
                        var2_71.a(32, true);
                        break;
                    }
                    if (g.i == var2_71.a) {
                        var2_71.a(16, true);
                        break;
                    }
                    var2_71.a(17, true);
                    break;
                }
                if (g.v == 3) {
                    var2_71.a(0, true);
                    break;
                }
                if (g.d[var2_71.a] != null && (g.d[var2_71.a].j & 1) != 0) {
                    var2_71.a(1, true);
                    break;
                }
                if (var2_71.c()) break;
                if (g.g[1 - var2_71.a][5] == 1 && e.c < 405) {
                    var2_71.a(1, true);
                    break;
                }
                var2_71.i(-1);
                if ((var2_71.B & 1) != 0 && (c.b[2 + var2_71.a] == 256 || c.b[2 + var2_71.a] == 512)) {
                    var3_99 = var2_71.a == 0 ? 13440 : -13440;
                    var1_4 = i.e(e.a - var2_71.k, e.b - var2_71.l);
                    var5_112 = i.e(var3_99 - var2_71.k, 0 - var2_71.l);
                    var2_71.f(var2_71.k + i.c(var1_4) + i.c(var5_112), var2_71.l + i.b(var1_4) + i.b(var5_112));
                } else {
                    var2_71.h();
                }
                if ((c.b[2 + var2_71.a] == 1 || c.b[2 + var2_71.a] == 2 || c.b[2 + var2_71.a] == 32 || c.b[2 + var2_71.a] == 256) && var2_71.e(0) || var2_71.b(0)) break;
                var2_71.m(111);
                if (c.b[2 + var2_71.a] == 1 && (b.c[0 + var2_71.a] & 126735) != 0) {
                    var3_100 = 0;
                    var4_107 = 0;
                    if ((b.c[0 + var2_71.a] & c.h) != 0) {
                        var3_100 = -256;
                    } else if ((b.c[0 + var2_71.a] & c.i) != 0) {
                        var3_100 = 256;
                    }
                    if ((b.c[0 + var2_71.a] & 1793) != 0) {
                        var4_107 = 256;
                    } else if ((b.c[0 + var2_71.a] & 114690) != 0) {
                        var4_107 = -256;
                    }
                    if (var2_71.Z > 0 ^ var3_100 < 0 || var2_71.aa > 0 ^ var4_107 < 0) {
                        var2_71.a(e.a, e.b, true, true);
                        break;
                    }
                }
                if (var2_71.d()) break;
                if (g.d[var2_71.a] == var2_71) {
                    var2_71.a(g.g[var2_71.a][0], g.g[var2_71.a][1], true, true);
                    break;
                }
                var2_71.a(e.a, e.b, true, true);
                break;
            }
            case 3: {
                var2_72 = var1_2;
                if (g.x < 3 || b.f != 0) break;
                if ((b.c[0 + var2_72.a] & c.h) != 0) {
                    if (var2_72.l > 0) {
                        if (var2_72.k < 0 && c.aq < 192 || var2_72.k > 0 && c.aq < 224) {
                            c.aq += 4;
                        }
                    } else if (var2_72.k < 0 && c.aq > 64 || var2_72.k > 0 && c.aq > 32) {
                        c.aq -= 4;
                    }
                } else if ((b.c[0 + var2_72.a] & c.i) != 0) {
                    if (var2_72.l > 0) {
                        if (var2_72.k < 0 && c.aq > 160 || var2_72.k > 0 && c.aq > 192) {
                            c.aq -= 4;
                        }
                    } else if (var2_72.k < 0 && c.aq < 96 || var2_72.k > 0 && c.aq < 64) {
                        c.aq += 4;
                    }
                }
                var2_72.a(e.a - (512 * i.c(c.aq) >> 8), e.b - (512 * i.b(c.aq) >> 8), true, true);
                if (c.aK == 0) {
                    var2_72.ao = 13;
                } else {
                    if (var2_72.ao == 0) break;
                    --var2_72.ao;
                }
                var2_72.i(68);
                if (c.b[2 + var2_72.a] == 4) {
                    var2_72.k(0);
                    break;
                }
                if (c.b[2 + var2_72.a] != 64) break;
                var2_72.k(3);
                break;
            }
            case 4: {
                var2_73 = var1_2;
                if (0 != b.f) break;
                if (c.aJ == 0 && c.aK == 0 && c.aL == 0) {
                    var2_73.ao = 13;
                } else {
                    if (var2_73.ao == 0) break;
                    --var2_73.ao;
                }
                var2_73.i(4);
                if (c.b[2 + var2_73.a] != 4 && 32 != b.a) break;
                if (var2_73.a == 0) {
                    var2_73.a(38, 94);
                    break;
                }
                var2_73.a(-38, -94);
                break;
            }
            case 5: {
                var2_74 = var1_2;
                var2_74.a(g.c[var2_74.a]);
                if (c.aK == 0) {
                    var2_74.ao = 13;
                } else {
                    if (var2_74.ao == 0) break;
                    --var2_74.ao;
                }
                var2_74.i(68);
                if (c.b[2 + var2_74.a] == 4) {
                    var2_74.c(g.c[var2_74.a], false, 29);
                    break;
                }
                if (c.b[2 + var2_74.a] != 64) break;
                var2_74.a(712, 128 + (c.b[6 + var2_74.a] * 184 >> 8), 29);
                break;
            }
            case 6: {
                var2_75 = var1_2;
                if (g.v == 2) {
                    var2_75.a(0, true);
                    break;
                }
                if ((b.c[2 + var2_75.a] & 126735) == 0) {
                    var2_75.m(0);
                } else if ((b.c[12 + var2_75.a] & 126735) != 0) {
                    var2_75.m(111);
                } else if (var2_75.ax < 83) {
                    var2_75.m(83);
                }
                if ((b.c[2 + var2_75.a] & 126735) == 0) break;
                var3_101 = (b.c[2 + var2_75.a] & c.h) != 0 && var2_75.k > e.a - 2560 ? -256 : ((b.c[2 + var2_75.a] & c.i) != 0 && var2_75.k < e.a + 2560 ? 256 : 0);
                var4_107 = (b.c[2 + var2_75.a] & 114690) != 0 ? -256 : ((b.c[2 + var2_75.a] & 1793) != 0 ? 256 : 0);
                var2_75.a(var3_101, var4_107, false, false);
                break;
            }
            case 7: {
                var2_76 = var1_2;
                if (0 != b.f) break;
                var2_76.i(512);
                if (c.b[2 + var2_76.a] != 512) break;
                c.f = true;
                var2_76.k(5);
                break;
            }
            case 8: {
                var2_77 = var1_2;
                if (g.x < 3 || b.f != 0) break;
                var3_102 = var2_77.a == 0 ? e.a - 13440 : e.a + 13440;
                var4_107 = c.aq;
                if (e.b > 0 && i.a(var3_102) < e.b) {
                    if ((b.c[0 + var2_77.a] & c.h) != 0) {
                        var4_107 += 2;
                    } else if ((b.c[0 + var2_77.a] & c.i) != 0) {
                        var4_107 -= 2;
                    }
                } else if (e.b < 0 && i.a(var3_102) < -e.b) {
                    if ((b.c[0 + var2_77.a] & c.h) != 0) {
                        var4_107 -= 2;
                    } else if ((b.c[0 + var2_77.a] & c.i) != 0) {
                        var4_107 += 2;
                    }
                } else if (var2_77.a == 0) {
                    if ((b.c[0 + var2_77.a] & 114690) != 0) {
                        var4_107 += 2;
                    } else if ((b.c[0 + var2_77.a] & 1793) != 0) {
                        var4_107 -= 2;
                    }
                } else if ((b.c[0 + var2_77.a] & 114690) != 0) {
                    var4_107 -= 2;
                } else if ((b.c[0 + var2_77.a] & 1793) != 0) {
                    var4_107 += 2;
                }
                var1_5 = i.c(var4_107);
                var5_113 = i.b(var4_107);
                if (var3_102 * var1_5 + e.b * var5_113 < -i.c(32) * i.h(var3_102, e.b)) {
                    var3_102 = e.b - (var5_113 * 1280 >> 8);
                    if (var3_102 < -9270) {
                        var3_102 = -9270;
                    } else if (var3_102 > 9310) {
                        var3_102 = 9310;
                    }
                    var2_77.a(e.a - (var1_5 * 1280 >> 8), var3_102, true, true);
                    c.aq = var4_107;
                }
                var2_77.i(580);
                if (c.b[2 + var2_77.a] == 4) {
                    var2_77.k(8);
                    break;
                }
                if (c.b[2 + var2_77.a] == 64) {
                    var2_77.k(9);
                    break;
                }
                if (c.b[2 + var2_77.a] != 512) break;
                var2_77.k(7);
                break;
            }
            case 9: {
                var2_78 = var1_2;
                var3_103 = i.b(c.aq);
                if ((b.c[0 + var2_78.a] & 1793) == 0 || var3_103 <= -c.W) ** GOTO lbl777
                if (var2_78.a == 0) ** GOTO lbl-1000
                c.aq += 4;
                ** GOTO lbl783
lbl777:
                // 1 sources

                if ((b.c[0 + var2_78.a] & 114690) != 0 && var3_103 < c.W) {
                    ** if (var2_78.a != 0) goto lbl-1000
lbl-1000:
                    // 1 sources

                    {
                        c.aq += 4;
                        ** GOTO lbl783
                    }
                }
                ** GOTO lbl783
lbl-1000:
                // 2 sources

                {
                    c.aq -= 4;
                }
lbl783:
                // 4 sources

                var2_78.a(e.a - (240 * i.c(c.aq) >> 6), e.b - (240 * i.b(c.aq) >> 6), true, true);
                var2_78.i(516);
                if (c.b[2 + var2_78.a] == 4) {
                    var2_78.k(0);
                    break;
                }
                if (c.b[2 + var2_78.a] != 512) break;
                var2_78.k(1);
                break;
            }
            case 10: {
                var2_79 = var1_2;
                ++var2_79.ao;
                if (g.c[var2_79.a] != var2_79 || var2_79.ao > 108) {
                    var2_79.a(35, true);
                    break;
                }
                if ((b.c[0 + var2_79.a] & c.h) != 0) {
                    if (var2_79.a == 0 && var2_79.k > -12672 || var2_79.a == 1 && var2_79.k > 10624) {
                        var2_79.a(var2_79.k - 256, var2_79.l, true, true);
                    }
                } else if ((b.c[0 + var2_79.a] & c.i) != 0 && (var2_79.a == 0 && var2_79.k < -10624 || var2_79.a == 1 && var2_79.k < 12672)) {
                    var2_79.a(var2_79.k + 256, var2_79.l, true, true);
                }
                if (g.v != 8) break;
                var2_79.i(516);
                if (c.b[2 + var2_79.a] == 4) {
                    var2_79.a(e.c, 199, 0, 32);
                    break;
                }
                if (c.b[2 + var2_79.a] != 512) break;
                var3_104 = 256 + (c.b[6 + var2_79.a] << 8 >> 8);
                var4_107 = var3_104 > 355 ? 2000 : 1100;
                var2_79.b(var4_107, var3_104, 32);
                break;
            }
            case 11: {
                var2_80 = var1_2;
                if (c.f) {
                    var2_80.e(-2);
                    if (var2_80.a == 0) {
                        var2_80.a(-13184, 0, true, true);
                    } else {
                        var2_80.a(13184, 0, true, true);
                    }
                }
                if (g.b == null) {
                    if ((b.c[8 + var2_80.a] & 1793) != 0) {
                        c.ae = 1 + i.c(0, 2);
                        break;
                    }
                    if ((b.c[8 + var2_80.a] & 114690) == 0) break;
                    c.ae = 3 + i.c(0, 2);
                    break;
                }
                if (c.ae == 0) {
                    if (var2_80.ao != 0) {
                        --var2_80.ao;
                        var2_80.f();
                        break;
                    }
                    var2_80.a(32, true);
                    break;
                }
                var2_80.ac = ((c.ae == 1 || c.ae == 2) ^ var2_80.a == 0) != false ? var2_80.r - 64 & 255 : var2_80.r + 64 & 255;
                var2_80.ad = 256;
                switch (c.ae) {
                    case 1: {
                        var2_80.a(38, 35, 38);
                        break;
                    }
                    case 2: {
                        var2_80.a(38, 34, 38);
                        break;
                    }
                    case 3: {
                        var2_80.a(38, 36, 38);
                        break;
                    }
                    case 4: {
                        var2_80.a(38, 33, 38);
                    }
                }
                break;
            }
            case 12: {
                var2_81 = var1_2;
                if (g.x < 2) break;
                var3_105 = c.c.length;
                while (var3_105-- > 0 && (var4_109 = g.b[var2_81.b + c.c[var3_105]]) != var2_81) {
                    if (!var4_109.a && var4_109.J < 2) break block81;
                }
                if (var2_81.J == c.c[g.q].length >> 2) break;
                var4_110 = (var2_81.a << 1) + (var2_81.J << 2);
                if (var2_81.J == 0) {
                    var2_81.b = true;
                    var2_81.k = c.c[g.q][var4_110];
                    var2_81.l = c.c[g.q][var4_110 + 1];
                    var2_81.l(1);
                    var2_81.e(-2);
                    var2_81.m(83);
                }
                if (i.a(var2_81.k - c.c[g.q][var4_110]) >= 83 || i.a(var2_81.l - c.c[g.q][var4_110 + 1]) >= 83) break;
                ++var2_81.J;
                if (var2_81.J < c.c[g.q].length >> 2) {
                    var4_110 = (var2_81.a << 1) + (var2_81.J << 2);
                    var2_81.a(c.c[g.q][var4_110], c.c[g.q][var4_110 + 1], true, false);
                    break;
                }
                if (var2_81.a == 0) {
                    var2_81.a((var3_105 << 8) - 3328, 6400, true, true);
                    break;
                }
                var2_81.a(3328 - (var3_105 << 8), 6400, true, true);
                break;
            }
            case 13: {
                var1_2.t();
                break;
            }
            case 14: {
                var1_2.u();
                break;
            }
            case 15: {
                var2_82 = var1_2;
                if ((var2_82.j & 1) != 0) {
                    var2_82.a(32, true);
                    break;
                }
                if (g.c[var2_82.a] == var2_82) {
                    var2_82.a(2, true);
                    break;
                }
                if (var2_82.c() || var2_82.e(13)) break;
                if (g.d[var2_82.a] != var2_82) {
                    if (g.i == var2_82.a) {
                        var2_82.a(16, true);
                        break;
                    }
                    var2_82.a(17, true);
                    break;
                }
                if (var2_82.d() || g.a != null && g.a.a != var2_82.a && c.ab + g.d[var2_82.a][9] > b.q) break;
                if (g.b != null && g.b.a != var2_82.a && !g.b.a && (g.b.B & 2) != 0) {
                    var2_82.a(14, true);
                    break;
                }
                if (var2_82.a != b.j && !b.b && ((((var3_106 = var2_82.c()) & 16) != 0 || e.c >= 140 && (var3_106 & 8) != 0) && var2_82.a(true, var4_107 = (var3_106 & 16) != 0 ? -1 : 0, 16) || (var3_106 & 256) != 0 && var2_82.a(16, false) || e.c > 405 && var2_82.a(e.c + 256, 256, 1, 16))) break;
                var2_82.a(g.g[var2_82.a][0], g.g[var2_82.a][1], true, true);
                var2_82.h();
                var2_82.m(111);
                break;
            }
            case 16: {
                var1_2.v();
                break;
            }
            case 17: {
                var1_2.w();
                break;
            }
            case 18: {
                var2_83 = var1_2;
                --var2_83.ao;
                if (var2_83.ao > 0) break;
                if ((var2_83.j & 1) != 0) {
                    var2_83.a(32, true);
                    break;
                }
                if (g.c[var2_83.a] == var2_83) {
                    var2_83.a(1, true);
                    break;
                }
                var2_83.a(17, true);
                break;
            }
            case 19: {
                var1_2.J();
                break;
            }
            case 20: {
                var2_84 = var1_2;
                if (var2_84.ao != 0) {
                    --var2_84.ao;
                    break;
                }
                if (g.x < 3 || c.aK != 0) break;
                var2_84.k(4);
                break;
            }
            case 21: {
                var2_85 = var1_2;
                if (g.a == null) break;
                if ((var2_85.j & 1) != 0) {
                    var2_85.a(32, true);
                    break;
                }
                if (g.i == var2_85.a) {
                    var2_85.a(16, true);
                    break;
                }
                var2_85.a(17, true);
                break;
            }
            case 22: {
                var2_86 = var1_2;
                if (var2_86.ao != 0) {
                    --var2_86.ao;
                    break;
                }
                if (c.aJ != 0 || c.aK != 0 || c.aL != 0) break;
                if (var2_86.a == 0) {
                    var2_86.a(38, 94);
                    break;
                }
                var2_86.a(-38, -94);
                break;
            }
            case 23: {
                var2_87 = var1_2;
                if ((var2_87.B & 4) != 0) {
                    var2_87.a(13, true);
                    g.e(2);
                } else if (var2_87.ao == 0 && g.a != null) {
                    var2_87.ao = 1;
                    var2_87.l(1);
                    var2_87.m(83);
                }
                var2_87.a(e.a, e.b, true, false);
                g.e[var2_87.a] = var2_87;
                break;
            }
            case 24: {
                var2_88 = var1_2;
                if (g.v != 2) break;
                if ((var2_88.j & 1) != 0) {
                    var2_88.a(32, true);
                    break;
                }
                var2_88.a(17, true);
                break;
            }
            case 25: {
                if (var1_2.ao != 0) {
                    --var1_2.ao;
                    if (var1_2.ao < 18 && c.aK == 0 && var1_2.c(null, true, 29)) break;
                    var1_2.a(var1_2.a(528, 199, false, false));
                    break;
                }
                if (c.aK != 0) break;
                var1_2.c(null, false, 29);
                break;
            }
            case 26: {
                var1_2.x();
                break;
            }
            case 27: {
                var1_2.y();
                break;
            }
            case 28: {
                if (var1_2.ao != 0) {
                    --var1_2.ao;
                    break;
                }
                c.f = true;
                var1_2.k(6);
                break;
            }
            case 29: {
                if (g.b == null || (var1_2.j & 1) == 0 && (g.c == 4 || g.c == 5) || g.v == 6 && (var1_2.j & 1) == 0 && g.d[var1_2.a] != var1_2 || b.a == 64) break;
                if (var1_2.ao != 0 && (g.u == 9 || g.v == 9 || g.u == 10 || g.v == 10)) {
                    --var1_2.ao;
                    break;
                }
                if ((var1_2.j & 1) != 0) {
                    var1_2.a(32, true);
                    break;
                }
                if (g.i == var1_2.a) {
                    var1_2.a(16, true);
                    break;
                }
                var1_2.a(17, true);
                break;
            }
            case 30: {
                var1_2.z();
                break;
            }
            case 31: {
                var1_2.A();
                break;
            }
            case 33: {
                var1_2.B();
                break;
            }
            case 32: {
                var1_2.C();
                break;
            }
            case 34: {
                var1_2.D();
                break;
            }
            case 35: {
                var1_2.F();
                break;
            }
            case 36: {
                var1_2.H();
                break;
            }
            case 37: {
                var1_2.I();
                break;
            }
            case 38: {
                var1_2.K();
            }
        }
        if (this.H == 38 || this.I == 38) {
            return;
        }
        this.N();
    }

    private final int c() {
        int n = this.a == 0 ? this.k : -this.k;
        n = n < -6720 ? 1 : (n > 6400 && (this.l < -5161 || this.l > 5161) ? 4 : (n > 8320 ? 16 : (n > 4480 ? 8 : 2)));
        int n2 = 1 - this.a;
        c c2 = g.d[n2];
        int n3 = n2 = c2 != null && c2.H != 18 && (g.g[n2][3] - g.g[this.a][3]) * 111 <= 1792 ? 1 : 0;
        if (n == 1 && (n2 != 0 || e.c >= 405)) {
            return n | 0x100;
        }
        if (n2 == 0) {
            return n | 0x20;
        }
        if (i.c(this.r) * (c2.k - this.k) + i.b(this.r) * (c2.l - this.l) > 0) {
            return n | 0x40;
        }
        return n | 0x80;
    }

    /*
     * WARNING - void declaration
     */
    private final int[] a(int n, int n2, int n3, boolean bl, boolean bl2) {
        byte by;
        void var5_7;
        int[] nArray = new int[3];
        int n4 = 0;
        n4 = this.am == 0 ? this.am : (this.am < 4 ? this.am - 1 : this.am - 2);
        n4 = bl && var5_7 != false ? 288 + n4 * 60 + n * 6 : (!bl && var5_7 != false ? 108 + n4 * 60 + n * 6 : (bl && var5_7 == false ? 612 + n4 * 48 + n * 6 : 468 + n4 * 48 + n * 6));
        n = n4 + 3;
        byte by2 = g.b[n];
        byte by3 = g.b[n + 1];
        n = g.b[n + 2];
        if (this.a == 1) {
            by = -by2;
        }
        nArray[2] = (n << 16) / 4197;
        nArray[1] = n3 + (by3 * -37744 << 8) / (by3 * 208 + 77482682 >> 8);
        nArray[0] = n2 + by * (nArray[1] * 208 - -9662464) / 520018;
        return nArray;
    }

    private final boolean a() {
        if (!g.b[this.a] && (b.c[0 + this.a] & zInput.goalkeeperMask(this.a)) != 0 && (this.a == b.j || b.b) && g.g[this.a][5] == 0) {
            return true;
        }
        int n = this.a == 1 ? 13440 : -13440;
        int n2 = i.h(e.a - n, e.b);
        if (n2 < (n = i.h(this.k - n, this.l)) && (g.d[this.a] == null || g.d[this.a] == this || (g.d[this.a].B & 4) == 0)) {
            return true;
        }
        if (g.d[this.a] == this) {
            n = this.a == 0 ? g.d[this.a].k - -13440 : g.d[this.a].k - 13440;
            n2 = g.d[this.a].l;
            int n3 = i.h(n, n2);
            return g.d[1 - this.a] == null || g.g[this.a][3] < g.g[1 - this.a][3] || g.g[this.a][3] == 40 && g.g[this.a][4] < g.g[1 - this.a][4] || (n << 8 < -n3 * i.c(32) && this.a == 1 || n << 8 > n3 * i.c(32) && this.a == 0) && n * i.c(g.d[1 - this.a].r) + n2 * i.b(g.d[1 - this.a].r) < 0 && ((b.a & 0x28) == 0 || n3 < 1536 + b.b[22] * 6144 / 11);
        }
        if (g.d[1 - this.a] != null) {
            n = this.a == 0 ? -(g.d[1 - this.a].k - -13440) : g.d[1 - this.a].k - 13440;
            n2 = g.d[1 - this.a].l;
            int n4 = i.h(n, n2);
            return g.d[this.a] != this && g.d[this.a] != null && (this.a == 0 && e.a < -7808 || this.a == 1 && e.a > 7808) && (g.d[1 - this.a].B & 2) != 0 && (n << 8 < -n4 * i.c(32) && this.a == 1 || n << 8 > n4 * i.c(32) && this.a == 0) && e.a < g.e[1 - this.a] + 256 && e.a > g.e[1 - this.a] - 256 && i.h(g.d[1 - this.a].k - this.k, g.d[1 - this.a].l - this.l) < i.h(g.d[this.a].k - this.k, g.d[this.a].l - this.l);
        }
        return false;
    }

    private final void l() {
        int n;
        this.Z = e.a - this.k;
        this.aa = e.b - this.l;
        this.t = i.h(this.Z, this.aa);
        this.B = 0;
        this.m = this.k;
        this.n = this.l;
        if (this.ax != 0) {
            int n2;
            if (this.h) {
                n = this.az - this.k;
                n2 = this.aA - this.l;
            } else {
                n = this.az;
                n2 = this.aA;
            }
            this.aB = i.h(n, n2);
            if (this.aB != 0) {
                int n3 = (this.ax * 6 << 8) / this.aB;
                this.m += n * n3 >> 8;
                this.n += n2 * n3 >> 8;
            }
        }
        if ((n = this.Z * i.c(this.r) + this.aa * i.b(this.r)) >= 0 || this.t <= 240) {
            this.B |= 1;
        }
        if (this.t > 960 || n < 0 && this.t > 480) {
            return;
        }
        this.B |= 2;
        if (e.c > 202 || this.t > 240 || n < 0 && this.t > 120 || e.a != null && e.a != this) {
            return;
        }
        this.B |= 4;
    }

    public final int a() {
        if ((this.j & 6) != 0) {
            return 3840;
        }
        if ((this.j & 0x38) != 0) {
            return 3840;
        }
        if ((this.j & 0xC0) != 0) {
            return 1280;
        }
        return 0;
    }

    public final int b() {
        if ((this.j & 6) != 0) {
            return 4352;
        }
        if ((this.j & 0x38) != 0) {
            return 4352;
        }
        if ((this.j & 0xC0) != 0) {
            return 4352;
        }
        return 0;
    }

    private final void m() {
        if (g.c[this.a] != this) {
            return;
        }
        if ((b.c[2 + this.a] & 0x1EF0F) == 0 && (b[2 + this.a] == 1 || (this.B & 2) == 0 || (this.B & 4) != 0)) {
            this.ax = 0;
            return;
        }
        if ((b.c[12 + this.a] & 0x1EF0F) != 0) {
            Y = 0;
            this.ax = 111;
            g.b(2);
            return;
        }
        if (this.ax >= 111 && Y < 18) {
            ++Y;
            this.ax = 111;
            return;
        }
        this.ax = 83;
    }

    private final void n() {
        if (g.c[this.a] != this || b[2 + this.a] != 1 || (b.c[2 + this.a] & 0x1EF0F) == 0) {
            return;
        }
        int n = (b.c[2 + this.a] & h) != 0 ? -256 : ((b.c[2 + this.a] & i) != 0 ? 256 : 0);
        int n2 = (b.c[2 + this.a] & 0x1C002) != 0 ? -256 : ((b.c[2 + this.a] & 0x701) != 0 ? 256 : 0);
        if (0 != n || 0 != n2) {
            this.a(n, n2, false, false);
            if (32 == b.a && 1 == g.m) {
                int n3 = g.p;
                if (0 < n) {
                    g.p = 0 < n2 ? (g.p |= 1) : (n2 < 0 ? (g.p |= 2) : (g.p |= 4));
                } else if (n < 0) {
                    g.p = 0 < n2 ? (g.p |= 8) : (n2 < 0 ? (g.p |= 0x10) : (g.p |= 0x20));
                } else if (0 < n2) {
                    g.p |= 0x40;
                } else if (n2 < 0) {
                    g.p |= 0x80;
                }
                n = 0;
                for (n2 = 1; 256 != n2; n2 <<= 1) {
                    if (0 == (g.p & n2)) continue;
                    ++n;
                }
                if (n3 != g.p) {
                    a.a(0, false);
                }
                if (5 <= n) {
                    g.n();
                }
            }
        }
    }

    private final void i(int n) {
        block49: {
            block58: {
                block57: {
                    block56: {
                        block55: {
                            block54: {
                                block47: {
                                    block53: {
                                        block52: {
                                            block51: {
                                                block50: {
                                                    block48: {
                                                        if (g.c[this.a] != this && this.H != 5) {
                                                            return;
                                                        }
                                                        if (!g.b[this.a]) break block47;
                                                        if ((b.c[8 + this.a] & 0x1010) != 0) {
                                                            if (b[2 + this.a] == 4 && (b.c[12 + this.a] & 0x1010) != 0 && (n & 0x10) != 0) {
                                                                c.b[2 + this.a] = 16;
                                                            } else if (b[2 + this.a] == 256 || b[2 + this.a] == 512 || b[2 + this.a] == 32 || b[2 + this.a] == 64) {
                                                                c.b[2 + this.a] = 1;
                                                                c.b[6 + this.a] = 0;
                                                                c.b[4 + this.a] = 0;
                                                            } else {
                                                                c.b[2 + this.a] = 2;
                                                                c.b[6 + this.a] = 0;
                                                                c.b[4 + this.a] = 0;
                                                            }
                                                            c.b[0 + this.a] = b.q;
                                                            return;
                                                        }
                                                        if (b[2 + this.a] != 2) break block48;
                                                        if ((b.c[0 + this.a] & 0x1010) != 0) {
                                                            boolean bl = g.g[this.a] != null && (n & 0x80) != 0;
                                                            boolean bl2 = (this.a == 0 && this.k < 4480 && (this.k > -4480 || i.c(this.r) >= 0) || this.a == 1 && this.k > -4480 && (this.k < 4480 || i.c(this.r) <= 0) || (n & 0x200) == 0) && (n & 0x40) != 0;
                                                            int n2 = bl || bl2 ? 3 : 2;
                                                            if (b[4 + this.a] < n2) {
                                                                int n3 = 4 + this.a;
                                                                b[n3] = b[n3] + 1;
                                                            } else if (bl) {
                                                                c.b[2 + this.a] = 128;
                                                            } else if (bl2) {
                                                                c.b[2 + this.a] = 32;
                                                            } else if ((n & 0x200) != 0) {
                                                                c.b[2 + this.a] = 256;
                                                            }
                                                            c.b[0 + this.a] = b.q;
                                                            return;
                                                        }
                                                        if ((b.c[18 + this.a] & 0x1010) != 0 && (n & 4) != 0) {
                                                            c.b[2 + this.a] = 4;
                                                            c.b[0 + this.a] = b.q;
                                                            return;
                                                        }
                                                        break block49;
                                                    }
                                                    if (b[2 + this.a] != 32) break block50;
                                                    if ((b.c[18 + this.a] & 0x1010) != 0 || b[6 + this.a] >= 256) {
                                                        c.b[2 + this.a] = 64;
                                                        c.b[0 + this.a] = b.q;
                                                        return;
                                                    }
                                                    if ((b.c[0 + this.a] & 0x1010) != 0) {
                                                        int n4 = 6 + this.a;
                                                        b[n4] = b[n4] + 25;
                                                        if (b[6 + this.a] > 256) {
                                                            c.b[6 + this.a] = 256;
                                                        }
                                                        c.b[0 + this.a] = b.q;
                                                        return;
                                                    }
                                                    break block49;
                                                }
                                                if (b[2 + this.a] != 256) break block49;
                                                if ((b.c[18 + this.a] & 0x1010) == 0 && b[6 + this.a] < 256) break block51;
                                                c.b[2 + this.a] = 512;
                                                break block52;
                                            }
                                            if ((b.c[0 + this.a] & 0x1010) == 0) break block53;
                                            int n5 = 6 + this.a;
                                            b[n5] = b[n5] + 51;
                                            if (b[6 + this.a] > 256) {
                                                c.b[6 + this.a] = 256;
                                            }
                                        }
                                        c.b[0 + this.a] = b.q;
                                    }
                                    this.c();
                                    return;
                                }
                                if ((b.c[8 + this.a] & 0x1010) != 0) {
                                    if (b[2 + this.a] == 4 && (b.c[12 + this.a] & 0x1010) != 0 && (n & 8) != 0) {
                                        c.b[2 + this.a] = 8;
                                    } else if ((b[2 + this.a] == 256 || b[2 + this.a] == 512) && (this.B & 2) != 0 && e.c < 72 && (n & 0x400) != 0) {
                                        c.b[2 + this.a] = 1024;
                                    } else if (b[2 + this.a] == 256 || b[2 + this.a] == 512 || b[2 + this.a] == 32 || b[2 + this.a] == 64) {
                                        c.b[2 + this.a] = 1;
                                        c.b[6 + this.a] = 0;
                                        c.b[4 + this.a] = 0;
                                    } else {
                                        c.b[2 + this.a] = 2;
                                        c.b[6 + this.a] = 0;
                                        c.b[4 + this.a] = 0;
                                    }
                                    c.b[0 + this.a] = b.q;
                                    return;
                                }
                                if ((b.c[8 + this.a] & 0x80) != 0 && (n & 0x200) != 0) {
                                    c.b[2 + this.a] = 256;
                                    c.b[6 + this.a] = 0;
                                    c.b[4 + this.a] = 0;
                                    c.b[0 + this.a] = b.q;
                                    return;
                                }
                                if ((b.c[8 + this.a] & 0x60000) != 0 && (n & 0x10) != 0) {
                                    c.b[2 + this.a] = 16;
                                    c.b[6 + this.a] = 0;
                                    c.b[4 + this.a] = 0;
                                    c.b[0 + this.a] = b.q;
                                    return;
                                }
                                if (b[2 + this.a] != 2) break block54;
                                if ((b.c[18 + this.a] & 0x1010) != 0 && (n & 4) != 0) {
                                    c.b[2 + this.a] = 4;
                                    c.b[0 + this.a] = b.q;
                                    return;
                                }
                                if ((b.c[0 + this.a] & 0x1010) != 0) {
                                    if (b[4 + this.a] < 3) {
                                        int n6 = 4 + this.a;
                                        b[n6] = b[n6] + 1;
                                    } else if (g.g[this.a] != null && (n & 0x80) != 0) {
                                        c.b[2 + this.a] = 128;
                                    } else if ((n & 0x40) != 0) {
                                        c.b[2 + this.a] = 32;
                                        c.b[6 + this.a] = 0;
                                    }
                                    c.b[0 + this.a] = b.q;
                                    return;
                                }
                                break block49;
                            }
                            if (b[2 + this.a] != 32) break block55;
                            if ((b.c[18 + this.a] & 0x1010) != 0 || b[6 + this.a] >= 256) {
                                c.b[2 + this.a] = 64;
                                c.b[0 + this.a] = b.q;
                                return;
                            }
                            if ((b.c[0 + this.a] & 0x1010) != 0) {
                                int n7 = 6 + this.a;
                                b[n7] = b[n7] + 25;
                                if (b[6 + this.a] > 256) {
                                    c.b[6 + this.a] = 256;
                                }
                                c.b[0 + this.a] = b.q;
                                return;
                            }
                            break block49;
                        }
                        if (b[2 + this.a] != 256) break block49;
                        if ((b.c[18 + this.a] & 0x80) == 0 && b[6 + this.a] < 256) break block56;
                        c.b[2 + this.a] = 512;
                        break block57;
                    }
                    if ((b.c[0 + this.a] & 0x1090) == 0) break block58;
                    int n8 = 6 + this.a;
                    b[n8] = b[n8] + 51;
                    if (b[6 + this.a] > 256) {
                        c.b[6 + this.a] = 256;
                    }
                }
                c.b[0 + this.a] = b.q;
            }
            this.c();
        }
    }

    private final void o() {
        if (g.c[this.a] != this || b[2 + this.a] != 4) {
            return;
        }
        if (!g.b[this.a] && (b.c[12 + this.a] & 0x1010) != 0) {
            this.a(g.e[this.a]);
        }
    }

    public final void c() {
        if ((b.c[0 + this.a] & 0x701) != 0) {
            int n = 8 + this.a;
            b[n] = b[n] + 1;
        } else if ((b.c[0 + this.a] & 0x1C002) != 0) {
            int n = 8 + this.a;
            b[n] = b[n] - 1;
        }
        if ((b.c[0 + this.a] & i) != 0) {
            int n = 10 + this.a;
            b[n] = b[n] + 1;
            return;
        }
        if ((b.c[0 + this.a] & h) != 0) {
            int n = 10 + this.a;
            b[n] = b[n] - 1;
        }
    }

    private final boolean b(int n) {
        block13: {
            boolean bl;
            block15: {
                int n2;
                int n3;
                int n4;
                int n5;
                block18: {
                    block17: {
                        block16: {
                            block14: {
                                if (g.c[this.a] != this) {
                                    return false;
                                }
                                switch (b[2 + this.a]) {
                                    case 4: {
                                        if (!this.a(g.e[this.a], 0, 355, false, n)) break;
                                        g.c(3);
                                        return true;
                                    }
                                    case 8: {
                                        if (!this.b(g.e[this.a], false, n)) break;
                                        return true;
                                    }
                                    case 128: {
                                        if (!this.f(n)) break;
                                        g.c(5);
                                        return true;
                                    }
                                    case 64: {
                                        if (!this.b(950, 256 + (b[6 + this.a] * 99 >> 8), n)) break;
                                        g.c(5);
                                        return true;
                                    }
                                    case 16: {
                                        if (!this.a(g.e[this.a], false, n)) break;
                                        g.c(4);
                                        return true;
                                    }
                                    case 512: {
                                        if (!this.g(n)) break;
                                        return true;
                                    }
                                    case 1024: {
                                        if (!this.h(n)) break;
                                        this.a(38, 21, n);
                                        return true;
                                    }
                                }
                                if (this.q == 0 && b[2 + this.a] != 1) break block13;
                                if (this.b() && (this.B & 4) != 0) break block14;
                                bl = false;
                                break block15;
                            }
                            if (this.h) {
                                n5 = this.az - this.k;
                                n4 = this.aA - this.l;
                            } else {
                                n5 = this.az;
                                n4 = this.aA;
                            }
                            n3 = i.h(n5, n4);
                            if (n3 != 0) break block16;
                            bl = false;
                            break block15;
                        }
                        if ((b.c[0 + this.a] & 0x1EF0F) != 0) break block17;
                        n2 = i.e((g.j << 1) * this.q * b.c[4 + this.a]);
                        if (n2 >= 33) break block18;
                        bl = false;
                        break block15;
                    }
                    n2 = this.q >= 97 ? 155 : (this.q > 33 ? 113 : (this.q > 14 ? 56 : 0));
                }
                n3 = (n2 << 8) / n3;
                this.C = n5 * n3 >> 8;
                this.D = n4 * n3 >> 8;
                this.E = 0;
                this.j(17);
                e.a(this, false);
                this.a(n, true);
                bl = true;
            }
            if (bl) {
                return true;
            }
        }
        return false;
    }

    public static final void b(int n) {
        if (b[n] + 27 <= b.q) {
            c.c(n);
        }
    }

    public static final void c(int n) {
        c.b[n + 2] = 1;
        c.b[n + 6] = 0;
        c.b[n + 4] = 0;
        c.b[n] = b.q;
        c.b[n + 8] = 0;
        c.b[n + 10] = 0;
        g.g[n] = 0;
    }

    public final int a(int n, int n2, int n3, int n4, int n5, boolean bl) {
        ag = n - this.k;
        ah = n2 - this.l;
        ak = i.h(ag, ah);
        if (ak == 0) {
            ai = 0;
            aj = 0;
            return 4;
        }
        al = (ag * i.c(this.r) + ah * i.b(this.r)) / ak;
        int n6 = e.c;
        if (ak > y || n6 > 36 || n3 > 36) {
            if (ak <= y && n3 <= 36) {
                n4 = n6 + 64;
            } else {
                if (n4 <= 36) {
                    if (n6 > 36 || n3 > 36) {
                        return 2;
                    }
                    if (bl && !c.c(n5)) {
                        return 1;
                    }
                    ai = 0;
                    aj = ak;
                    return 3;
                }
                if (n4 < n6 || n4 < n3) {
                    return 2;
                }
            }
            n6 = i.e(n4 - n6 << 8);
            n = i.e(n4 - n3 << 8);
            n = (n6 + n) * Q >> 8;
            ag = (ag << 8) / n;
            ah = (ah << 8) / n;
            ai = n6 * P >> 8;
            aj = i.b(ag, ah, ai);
            if (aj > n5) {
                if (bl && !c.c(n5)) {
                    return 1;
                }
                return 3;
            }
        } else if (ak > x) {
            n6 = (i.e((g.j << 1) * ak + z) - A << 8) / ak;
            ag = ag * n6 >> 8;
            ah = ah * n6 >> 8;
            ai = 42;
            aj = i.b(ag, ah, ai);
        } else {
            aj = i.e((g.j << 1) * ak + 16384);
            n6 = (aj << 8) / ak;
            ag = ag * n6 >> 8;
            ah = ah * n6 >> 8;
            ai = 0;
        }
        if (bl && !c.c(aj)) {
            return 1;
        }
        return 0;
    }

    /*
     * Enabled aggressive block sorting
     */
    private final boolean b() {
        boolean bl;
        if (af != b.q) {
            af = b.q;
        } else if (d == this) {
            return g;
        }
        d = this;
        if (b.f != 0 || g.a != null) {
            bl = false;
        } else {
            if (e.a != null) {
                g = e.a == this;
                return g;
            }
            if (this.Z * e.h + this.aa * e.i > 0) {
                g = this.t <= 646;
                return g;
            }
            bl = this.t <= 646 + i.h(e.h, e.i) * 15;
        }
        g = bl;
        return g;
    }

    public final boolean a(int n) {
        int n2;
        int n3 = ak / aj;
        int n4 = aj * aj - 12321 >> 8;
        int n5 = n2 + 11;
        for (n2 = 11 - this.b; n2 != n5; ++n2) {
            int n6;
            int n7;
            int n8;
            c c2 = g.b[n2];
            if (c2.a || (n8 = (n7 = c2.k - this.k) * ag + (n6 = c2.l - this.l) * ah + 26640 >> 8) < 0 && n4 > 0) continue;
            n6 = n7 * n7 + n6 * n6 - 57600 >> 8;
            if (n4 == 0) {
                if (n8 == 0) continue;
                n6 /= n8 << 1;
            } else {
                if ((n6 = n8 * n8 - n4 * n6) < 0) continue;
                n6 = (n8 - i.e(n6)) / n4;
            }
            if ((n6 - n3) * 111 >= n) continue;
            return false;
        }
        return true;
    }

    private static boolean c(int n) {
        int n2;
        if (n < 170) {
            return true;
        }
        if (n > 355) {
            n2 = T;
        } else {
            n2 = R;
            if (n > 213) {
                n2 += (n - 213) * U >> 8;
            }
        }
        return al >= n2;
    }

    /*
     * Unable to fully structure code
     */
    private final boolean d(int var1_1) {
        block56: {
            block63: {
                block66: {
                    block65: {
                        block64: {
                            block62: {
                                block61: {
                                    block59: {
                                        block60: {
                                            block58: {
                                                block57: {
                                                    block55: {
                                                        var3_2 = i.c(this.r);
                                                        var4_3 = i.b(this.r);
                                                        if (this.H != 5 && this.H != 25) break block55;
                                                        var2_4 = 27;
                                                        break block56;
                                                    }
                                                    if (this.H != 35 && this.H != 10) break block57;
                                                    var2_4 = c.aj > 355 || c.ai > 42 ? 11 : 12;
                                                    break block56;
                                                }
                                                var6_8 = var4_3;
                                                var5_9 = var3_2;
                                                var2_5 = this;
                                                if ((var2_5.k <= -9216 || var2_5.k >= 9216) && var2_5.l <= 5161 && var2_5.l >= -5161) break block58;
                                                v0 = false;
                                                break block59;
                                            }
                                            if (!(var5_9 >= 0 ^ c.ag > 0) && i.a(var6_8) < i.a(var5_9 << 1) && (!(var5_9 >= 0 ^ e.h > 0) || i.a(e.i) > i.a(e.h))) break block60;
                                            v0 = false;
                                            break block59;
                                        }
                                        if (!var2_5.a.a(28)) ** GOTO lbl-1000
                                        e.a(4);
                                        var7_10 = e.e - var2_5.k;
                                        var5_9 = e.f - var2_5.l;
                                        var6_8 = i.h(var7_10, var5_9);
                                        if (var6_8 < 240 || var7_10 >= 0 ^ c.ag > 0 || i.a(var5_9) >= i.a(var7_10 << 1)) {
                                            v0 = false;
                                        } else {
                                            var8_11 = 0;
                                            var6_8 = 21248 / var6_8;
                                            var7_10 = var7_10 * var6_8 >> 8;
                                            var5_9 = var5_9 * var6_8 >> 8;
                                            var6_8 = var2_5.k + (var7_10 << 2) + (var7_10 * 740 >> 8);
                                            var2_6 = var2_5.l + (var5_9 << 2) + (var5_9 * 740 >> 8);
                                            for (var9_12 = 4; var9_12 < 8; ++var9_12) {
                                                var10_13 = 0;
                                                if (i.h(e.e - var6_8, e.f - var2_6) <= 160) {
                                                    if (var9_12 < 6) {
                                                        if (e.g >= 312 && e.g <= 405) {
                                                            var8_11 = 1;
                                                            break;
                                                        }
                                                    } else if (e.g >= 140 && e.g <= 312) {
                                                        var8_11 = 1;
                                                        break;
                                                    }
                                                }
                                                if (var9_12 >= 8) continue;
                                                e.a(var9_12 + 1);
                                                var6_8 += var7_10;
                                                var2_6 += var5_9;
                                            }
                                            if (var8_11 != 0) {
                                                var9_12 = i.b(e.h, e.i, e.j) + 142;
                                                if (c.aj > var9_12) {
                                                    var10_13 = (var9_12 << 8) / c.aj;
                                                    c.ag = c.ag * var10_13 >> 8;
                                                    c.ah = c.ah * var10_13 >> 8;
                                                    c.ai = c.ai * var10_13 >> 8;
                                                    c.aj = var9_12;
                                                }
                                                v0 = true;
                                            } else lbl-1000:
                                            // 2 sources

                                            {
                                                v0 = false;
                                            }
                                        }
                                    }
                                    if (!v0) break block61;
                                    var2_4 = 18;
                                    break block56;
                                }
                                var5_9 = var3_2;
                                var2_7 = this;
                                if (var2_7.k > -4480 && var2_7.k < 4480) {
                                    v1 = false;
                                } else if (!var2_7.a.a(36)) {
                                    v1 = false;
                                } else if (var2_7.a[0] + var2_7.a[1] < 28 || c.aj <= 355 || var5_9 >= 0 ^ c.ag < 0) {
                                    v1 = false;
                                } else {
                                    e.a(6);
                                    v1 = e.g >= 405 && e.g <= 468;
                                }
                                if (!v1) break block62;
                                var5_9 = 6;
                                var2_4 = 20;
                                break block63;
                            }
                            var6_8 = var4_3;
                            var5_9 = var3_2;
                            var2_7 = this;
                            if (!var2_7.a.a(25) || !var2_7.a.a(26)) {
                                v2 = false;
                            } else if (var5_9 * e.h + var6_8 * e.i > 0) {
                                v2 = false;
                            } else {
                                e.a(3);
                                if (e.g < 405 || e.g > 468) {
                                    v2 = false;
                                } else {
                                    var7_10 = i.b(e.h, e.i, e.j);
                                    var7_10 = var5_9 >= 0 ^ var2_7.C < 0 || i.a(var6_8) >= i.a(var5_9 << 1) ? (var7_10 += 142) : (var7_10 += 71);
                                    if (var7_10 > 355) {
                                        var7_10 = 355;
                                    }
                                    if (c.aj > var7_10) {
                                        var5_9 = (var7_10 << 8) / c.aj;
                                        c.ag = c.ag * var5_9 >> 8;
                                        c.ah = c.ah * var5_9 >> 8;
                                        c.ai = c.ai * var5_9 >> 8;
                                        c.aj = var7_10;
                                    }
                                    v2 = true;
                                }
                            }
                            if (!v2) break block64;
                            var5_9 = 3;
                            var2_4 = 16;
                            break block63;
                        }
                        var6_8 = var4_3;
                        var5_9 = var3_2;
                        var2_7 = this;
                        if (!var2_7.a.a(24) || !var2_7.a.a(27)) {
                            v3 = false;
                        } else if (var5_9 * e.h + var6_8 * e.i > 0) {
                            v3 = false;
                        } else {
                            e.a(3);
                            if (e.g < 468 || e.g > 530) {
                                v3 = false;
                            } else {
                                var7_10 = i.b(e.h, e.i, e.j);
                                var7_10 = var5_9 >= 0 ^ var2_7.C < 0 || i.a(var6_8) >= i.a(var5_9 << 1) ? (var7_10 += 142) : (var7_10 += 71);
                                if (var7_10 > 355) {
                                    var7_10 = 355;
                                }
                                if (c.aj > var7_10) {
                                    var5_9 = (var7_10 << 8) / c.aj;
                                    c.ag = c.ag * var5_9 >> 8;
                                    c.ah = c.ah * var5_9 >> 8;
                                    c.ai = c.ai * var5_9 >> 8;
                                    c.aj = var7_10;
                                }
                                v3 = true;
                            }
                        }
                        if (!v3) break block65;
                        var5_9 = 3;
                        var2_4 = 17;
                        break block63;
                    }
                    var5_9 = var3_2;
                    var2_7 = this;
                    if (c.aj <= 355 || var5_9 >= 0 ^ c.ag > 0) {
                        v4 = false;
                    } else if (!var2_7.a.a(35)) {
                        v4 = false;
                    } else {
                        e.a(3);
                        v4 = e.g >= 140 && e.g <= 312;
                    }
                    if (!v4) break block66;
                    var5_9 = 3;
                    var2_4 = 19;
                    break block63;
                }
                if (c.ai <= 42) ** GOTO lbl189
                var6_8 = c.ag * var3_2 + c.ah * var4_3;
                var7_10 = i.h(c.ag, c.ah);
                if (var6_8 <= var7_10 * c.T) ** GOTO lbl178
                if (c.aj < 355 && this.a.a(19)) {
                    var5_9 = 4;
                    var2_4 = 7;
                } else if (this.a.a(11)) {
                    var5_9 = 3;
                    var2_4 = 5;
                } else {
                    return false;
lbl178:
                    // 1 sources

                    if (var6_8 < -var7_10 * c.T) {
                        return false;
                    }
                    if (c.aj < 355 && i.a(var4_3) < i.a(var3_2 >> 1) && this.a.a(20) && this.a.a(21)) {
                        var5_9 = 5;
                        var2_4 = 8;
                    } else if (this.a.a(17) && this.a.a(18)) {
                        var5_9 = 4;
                        var2_4 = 6;
                    } else {
                        return false;
lbl189:
                        // 1 sources

                        if (this.q > 33 && this.a.a(10)) {
                            var5_9 = 1;
                            var2_4 = 9;
                        } else if (this.a.a(9)) {
                            var5_9 = 1;
                            var2_4 = 15;
                        } else {
                            return false;
                        }
                    }
                }
                e.a(var5_9);
                if (e.g > 140) {
                    return false;
                }
            }
            var6_8 = this.k;
            var7_10 = this.l;
            if (var2_4 <= 13) {
                var8_11 = 0;
                var9_12 = 0;
                var10_14 = c.a[var2_4];
                for (var11_16 = 0; var11_16 < var5_9; ++var11_16) {
                    var8_11 += var10_14[var11_16][0];
                    var9_12 += var10_14[var11_16][1];
                }
                var6_8 += var3_2 * var8_11 - var4_3 * var9_12 >> 8;
                var7_10 += var4_3 * var8_11 + var3_2 * var9_12 >> 8;
            }
            var10_15 = (var8_11 = e.e - var6_8) * var3_2 + (var9_12 = e.f - var7_10) * var4_3 < 0 ? 120 : 240;
            var11_16 = i.h(var8_11, var9_12);
            if (var11_16 > var10_15 - 20) {
                if (var11_16 > var10_15 + 150) {
                    return false;
                }
                var3_2 = (var11_16 - var10_15 + 20 << 8) / var11_16;
                this.k += var8_11 * var3_2 >> 8;
                this.l += var9_12 * var3_2 >> 8;
                this.l();
            }
        }
        this.C = c.ag;
        this.D = c.ah;
        this.E = c.ai;
        this.a(38, var2_4, var1_1);
        return true;
    }

    public final c a(int n, int n2, boolean bl, boolean bl2) {
        c c2 = null;
        int n3 = 0x7FFFFF;
        int n4 = 0;
        int n5 = 0;
        int n6 = 0;
        int n7 = 0;
        int n8 = 0;
        byte[] byArray = g.b[this.a];
        for (int j = 0; j < 11; ++j) {
            c c3 = g.b[byArray[j]];
            if (c3 == this) {
                if (!bl) continue;
                break;
            }
            if (c3.a) break;
            if (c3.H == 29 || bl && (c3.j & 1) != 0 || c3.m > 13440 || c3.m < -13440 || c3.n > 8704 || c3.n < -8704) continue;
            int n9 = this.a(c3.m, c3.n, 0, n, n2, bl2);
            if (n9 == 0) {
                boolean bl3 = this.a(1024);
                n9 = bl3 ? 1 : 0;
                if (bl3 && (bl || al > V)) {
                    return c3;
                }
                if (n4 != 0 || n9 == 0 && (bl || ak >= n3)) continue;
                c2 = c3;
                n3 = ak;
                n4 = n9;
                n5 = ag;
                n6 = ah;
                n7 = ai;
                n8 = aj;
                continue;
            }
            if (n9 != 3 || n4 != 0 || bl || ak >= n3) continue;
            c2 = c3;
            n3 = ak;
            n9 = (n2 << 8) / aj;
            n5 = ag * n9 >> 8;
            n6 = ah * n9 >> 8;
            n7 = ai * n9 >> 8;
            n8 = n2;
        }
        if (c2 != null) {
            ag = n5;
            ah = n6;
            ai = n7;
            aj = n8;
        }
        return c2;
    }

    private final boolean a(int n, int n2) {
        if (!this.b()) {
            return false;
        }
        ag = n;
        ah = n2;
        ai = 0;
        aj = i.b(n, n2, 0);
        return this.d(24);
    }

    private final boolean a(int n, int n2, int n3) {
        if (!this.b()) {
            return false;
        }
        if (n <= e.c) {
            n = n2;
            ai = 0;
        } else {
            int n4 = n - e.c << 3 << 1;
            n = i.e(n2 * n2 - n4);
            ai = i.e(n4);
        }
        ag = n * i.c(this.r) >> 8;
        ah = n * i.b(this.r) >> 8;
        aj = n2;
        return this.d(n3);
    }

    private final boolean a(int n, boolean bl) {
        int n2;
        int n3;
        int n4;
        short s;
        short s2;
        short s3;
        int n5;
        int n6;
        if (!this.b()) {
            return false;
        }
        if ((this.j & 1) != 0) {
            n6 = 2000;
            n5 = 512;
        } else if (e.c > 405) {
            n6 = 950;
            n5 = 256;
        } else {
            n6 = 1100;
            n5 = 355;
        }
        int n7 = i.e(n6 - e.c << 8);
        int n8 = i.e(n6 - 467 << 8);
        n8 = (n7 + n8) * Q >> 8;
        n7 = n7 * P >> 8;
        int n9 = i.e(n5 * n5 - n7 * n7);
        n8 = n8 * n9 >> 8;
        if (this.a == 0) {
            s3 = -32767;
            s2 = -32767;
            s = -32767;
            n4 = 225;
            n3 = 257;
        } else {
            s3 = Short.MAX_VALUE;
            s2 = Short.MAX_VALUE;
            s = Short.MAX_VALUE;
            n4 = 254;
            n3 = 286;
        }
        int n10 = 0;
        int n11 = 0;
        int n12 = 0;
        int n13 = i.c(this.r);
        int n14 = i.b(this.r);
        for (n2 = 32; n2 < 480; ++n2) {
            int n15;
            short s4;
            if (n2 == n4 || n2 == n3 || (s4 = (short)(n2 & 0x1F)) == 0 || s4 == 31) continue;
            short s5 = (short)(g.a[n2] + 512);
            if (!(this.a == 0 && (s4 >= s && s5 > s3 || s4 <= s && s5 > s2)) && (this.a != 1 || (s4 > s || s5 >= s2) && (s4 < s || s5 >= s3))) continue;
            g.d(n2);
            int n16 = g.s - this.k;
            int n17 = g.t - this.l;
            int n18 = i.h(n16, n17);
            if (n18 >= n8 || n16 * n13 + n17 * n14 <= n18 * (n15 = bl ? S : R)) continue;
            s3 = (short)(s5 * 3 / 4);
            s2 = (short)((s5 << 2) / 3);
            s = s4;
            n10 = n16;
            n11 = n17;
            n12 = n18;
        }
        if (n12 == 0) {
            return false;
        }
        if (bl || this.a(this.k + n10, this.l + n11, 468, n6, n5, false) != 0) {
            n2 = (n9 << 8) / n12;
            ag = n10 * n2 >> 8;
            ah = n11 * n2 >> 8;
            ai = n7;
            aj = n5;
        }
        return this.d(n);
    }

    private final boolean e(int n) {
        if ((this.B & 4) == 0 || i.h(e.h, e.i) > 256) {
            return false;
        }
        this.ax = 0;
        this.C = 0;
        this.D = 0;
        this.E = 0;
        e.a(this, false);
        this.a(n, true);
        return true;
    }

    private final boolean a(c c2, int n, int n2, boolean bl, int n3) {
        if (!this.b()) {
            return false;
        }
        if (c2 != null && c2 != this) {
            int n4 = this.a(c2.m, c2.n, 0, n, n2, true);
            if (n4 == 0) {
                return (!bl || this.a(1024)) && this.d(n3);
            }
            if (bl) {
                return false;
            }
            if (n4 == 3) {
                n4 = (n2 << 8) / aj;
                ag = ag * n4 >> 8;
                ah = ah * n4 >> 8;
                ai = ai * n4 >> 8;
                aj = n2;
                return this.d(n3);
            }
        } else if (bl) {
            return false;
        }
        return this.a(0, 256, n3);
    }

    private final boolean a(c c2, boolean bl, int n) {
        int n2;
        int n3;
        int n4;
        if (!this.b()) {
            return false;
        }
        if (c2 != null && c2 != this) {
            n4 = c2.k;
            n3 = c2.l;
        } else {
            if (bl) {
                return false;
            }
            n4 = this.k;
            n3 = this.l;
        }
        int n5 = this.a == 0 ? n4 + 1792 : n4 - 1792;
        int n6 = 0;
        int n7 = n3 + 1536;
        int n8 = 0;
        int n9 = 0;
        int n10 = 0;
        int n11 = -8388607;
        for (n2 = 0; n2 < 3; ++n2) {
            n6 = n7;
            for (int j = 0; j < 5; ++j) {
                if (this.a == 0 && n5 > 11904) {
                    n5 = 11904;
                } else if (this.a == 1 && n5 < -11904) {
                    n5 = -11904;
                }
                if (n6 > 7168) {
                    n6 = 7168;
                } else if (n6 < -7168) {
                    n6 = -7168;
                }
                n8 = i.h(n5 - this.k, n6 - this.l);
                int n12 = n5 - n4;
                int n13 = n6 - n3;
                n12 = i.h(n12, n13);
                if (n8 > n12 && this.a(n5, n6, 0, 0, 256, true) == 0) {
                    int n14;
                    int n15 = n6;
                    n13 = n5;
                    c c3 = this;
                    int n16 = 0x7FFFFF;
                    int n17 = aj * aj - 12321 >> 8;
                    int n18 = n14 + 11;
                    for (n14 = 11 - c3.b; n14 != n18; ++n14) {
                        int n19;
                        c c4 = g.b[n14];
                        if (c4.a) continue;
                        int n20 = n13 - c4.k;
                        int n21 = n15 - c4.l;
                        if ((n20 = i.h(n20, n21) / 111) < n16) {
                            n16 = n20;
                        }
                        if ((n21 = (n20 = c4.k - c3.k) * ag + (n19 = c4.l - c3.l) * ah + 26640 >> 8) < 0 && n17 > 0) continue;
                        n20 = n20 * n20 + n19 * n19 - 57600 >> 8;
                        if (n17 == 0) {
                            if (n21 == 0) continue;
                            n20 /= n21 << 1;
                        } else {
                            if ((n20 = n21 * n21 - n17 * n20) < 0) continue;
                            n20 = (n21 - i.e(n20)) / n17;
                        }
                        if (n20 <= 0 || n20 >= n16) continue;
                        n16 = n20;
                    }
                    n8 = n16;
                    if ((n8 -= (n12 = i.a(n12 / 83, ak / aj))) >= n11) {
                        n11 = n8;
                        n9 = n5;
                        n10 = n6;
                    }
                }
                n6 -= 768;
            }
            if (this.a == 0) {
                n5 += 768;
                continue;
            }
            n5 -= 768;
        }
        if (bl && n11 <= 0) {
            return false;
        }
        if (n11 != -8388607) {
            n8 = this.a(n9, n10, 0, 0, 256, true);
            if (n8 == 0) {
                if (!this.d(n)) {
                    return false;
                }
                if (c2 != null) {
                    c.d[0] = n9;
                    c.d[1] = n10;
                    f = c2;
                }
                return true;
            }
            if (bl) {
                return false;
            }
            if (n8 == 3) {
                n2 = 65536 / aj;
                ag = ag * n2 >> 8;
                ah = ah * n2 >> 8;
                ai = ai * n2 >> 8;
                aj = 256;
                return this.d(n);
            }
        }
        return this.a(c2, 0, 256, bl, n);
    }

    private final boolean a(int n, int n2, int n3, int n4) {
        if (!this.b()) {
            return false;
        }
        if (this.a(n, n2, n3 == 2, true) != null) {
            return this.d(n4);
        }
        if (n3 != 0) {
            return false;
        }
        return this.a(0, 256, n4);
    }

    private final boolean f(int n) {
        int n2;
        if (!this.b()) {
            return false;
        }
        if (g.g[this.a] != null && g.g[this.a] != this) {
            n2 = this.a(g.g[this.a].m, g.g[this.a].n, 467, 900, 398, false);
        } else {
            n2 = this.a == 0 ? 10624 : -10624;
            n2 = this.a(n2, 0, 467, 900, 398, false);
        }
        if (n2 == 3) {
            n2 = 101888 / aj;
            ag = ag * n2 >> 8;
            ah = ah * n2 >> 8;
            ai = ai * n2 >> 8;
            aj = 398;
        } else if (al < -T && g.c[this.a] == this) {
            return this.a(900, 398, n);
        }
        return this.d(n);
    }

    private final boolean b(int n, int n2, int n3) {
        if (!this.b()) {
            return false;
        }
        int n4 = i.e(n - e.c << 8);
        n = i.e(n - 468 << 8);
        n = (n4 + n) * Q >> 8;
        ai = n4 * P >> 8;
        aj = n2;
        n2 = i.e(n2 * n2 - ai * ai);
        n = n * n2 >> 8;
        n4 = i.c(this.r);
        int n5 = i.b(this.r);
        byte[] byArray = g.b[this.a];
        for (int j = 0; j < 11; ++j) {
            c c2 = g.b[byArray[j]];
            if (c2.a) break;
            ag = c2.k - this.k;
            ah = c2.l - this.l;
            ak = i.h(ag, ah);
            if (ak == 0 || i.a(ak - n) > 512 || ag * n4 + ah * n5 < ak * T) continue;
            n = (n2 << 8) / ak;
            ag = n * ag >> 8;
            ah = n * ah >> 8;
            return this.d(n3);
        }
        ag = n2 * n4 >> 8;
        ah = n2 * n5 >> 8;
        return this.d(n3);
    }

    private final boolean b(c c2, boolean bl, int n) {
        if (this.a != b.j && !b.b && !this.l(0)) {
            return false;
        }
        if (!this.b()) {
            return false;
        }
        if (c2 != null && c2 != this) {
            int n2 = this.a(c2.m, c2.n, 0, 0, 355, true);
            if (n2 == 0) {
                if (bl && !this.a(1024) || !this.d(n)) {
                    return false;
                }
                this.a(c2);
                return true;
            }
            if (bl) {
                return false;
            }
            if (n2 == 3) {
                int n3 = 90880 / aj;
                ag = ag * n3 >> 8;
                ah = ah * n3 >> 8;
                ai = ai * n3 >> 8;
                aj = 355;
                return this.d(n);
            }
        }
        if (bl) {
            return false;
        }
        return this.a(0, 256, n);
    }

    private final boolean a(c c2) {
        if (c2 != null && c2 != this) {
            e = this;
            if (this.a == 0) {
                c.d[0] = this.k + 3840;
                if (d[0] > g.e[this.a]) {
                    c.d[0] = g.e[this.a];
                }
            } else if (this.a == 1) {
                c.d[0] = this.k - 3840;
                if (d[0] < g.e[this.a]) {
                    c.d[0] = g.e[this.a];
                }
            }
            c.d[1] = c2.l - this.l >= 0 ? c2.l - 2560 : c2.l + 2560;
            if (d[1] > 8704) {
                c.d[1] = 8704;
            } else if (d[1] < -8704) {
                c.d[1] = -8704;
            }
            f = this;
            return true;
        }
        return false;
    }

    private final boolean c() {
        if (e != null && c.e.a == this.a && e != this) {
            if (this.a(e, false, 16)) {
                e = null;
                return true;
            }
            this.ax = 111;
            if (g.d[this.a] == this) {
                this.a(g.g[this.a][0], g.g[this.a][1], true, true);
            } else {
                this.a(e.a, e.b, true, true);
            }
        }
        return false;
    }

    private final boolean d() {
        if (f == this) {
            int n;
            int n2;
            if (i.h(d[0] - this.k, d[1] - this.l) >= 1024 && ((n2 = d[0] - e.a) * e.h + (n = d[1] - e.b) * e.i >= 0 || e != null)) {
                this.a(d[0], d[1], true, false);
                this.ax = 111;
                this.as = 1;
                return true;
            }
            f = null;
        }
        return false;
    }

    private final boolean c(c object, boolean bl, int n) {
        if (!this.b()) {
            return false;
        }
        if (object != null) {
            if (this.a(((c)object).k, ((c)object).l, 202, 528, 199, true) == 0) {
                return (!bl || this.a(1024)) && this.d(29);
            }
        } else {
            object = g.b[this.a];
            for (n = 0; n < 11; ++n) {
                c c2 = g.b[object[n]];
                if (c2.a) break;
                if (c2.m > 13440 || c2.m < -13440 || c2 == this || this.a(c2.k, c2.l, 202, 528, 199, true) != 0 || bl && !this.a(1024)) continue;
                return this.d(29);
            }
        }
        if (bl) {
            return false;
        }
        return this.a(528, 199, 29);
    }

    private final boolean g(int n) {
        if (!this.b()) {
            return false;
        }
        int n2 = 13440;
        if (this.a == 1) {
            n2 = -13440;
        }
        if (g.l == 0 && b[8 + this.a] == 0) {
            c.b[8 + this.a] = i.c(0, 3) - 1;
        }
        int n3 = 0;
        if (b[8 + this.a] > 0) {
            n3 += 837;
        } else if (b[8 + this.a] < 0) {
            n3 -= 837;
        }
        int n4 = b[6 + this.a] < 153 ? 355 + (b[6 + this.a] * 118 >> 8) : 426;
        ag = n2 - this.k;
        ah = n3 - this.l;
        ak = i.h(ag, ah);
        if (ak == 0) {
            return false;
        }
        if (ag * i.c(this.r) + ah * i.b(this.r) < -ak * T && this.t > this.ax) {
            return false;
        }
        n2 = b[6 + this.a] <= 153 ? 28 + (b[6 + this.a] * 47 >> 8) : 66 + ((b[6 + this.a] - 153) * 69 >> 8);
        if (e.c > 405) {
            n2 -= 28;
        }
        n3 = (n4 << 8) / ak;
        ai = n2 * n4 >> 8;
        if ((n3 = i.b(ag = ag * n3 >> 8, ah = ah * n3 >> 8, ai)) == 0) {
            return false;
        }
        n3 = (n4 << 8) / n3;
        ag = ag * n3 >> 8;
        ah = ah * n3 >> 8;
        ai = ai * n3 >> 8;
        aj = n4;
        if (this.d(n)) {
            c.b[8 + this.a] = 0;
            c.b[10 + this.a] = 0;
            return true;
        }
        return false;
    }

    private final boolean a(boolean n, int n2, int n3) {
        if (n2 >= 0 && !this.l(0)) {
            return false;
        }
        if (!this.b()) {
            return false;
        }
        int n4 = this.a == 0 ? 13440 : -13440;
        if (n4 > this.k ^ this.a == 0) {
            return false;
        }
        n = n ? (i.c(0, 2) == 0 ? 546 + i.c(0, 546) : -546 - i.c(0, 546)) : i.c(0, 2186) - 1093;
        ag = n4 - this.k;
        ah = n - this.l;
        ak = i.h(ag, ah);
        n = ak > 1408 ? i.c(0, 468) + 156 + 36 : i.c(0, 156) + 36;
        ai = n - e.c;
        n = ak << 3 >> 8;
        n4 = ai << 3 >> 7;
        n = 708 * (708 - n4) - n * n;
        if (n < 0) {
            return false;
        }
        n = 708 - (n4 >> 1) + i.e(n) << 7;
        n4 = i.e(n);
        ag = ag * n4 / ak;
        ah = ah * n4 / ak;
        ai = i.e(181476 - n);
        aj = 426;
        if (n2 >= 0 && !this.a(n2)) {
            return false;
        }
        return this.d(n3);
    }

    private final boolean h(int n) {
        if (!this.b()) {
            return false;
        }
        if (!this.a.a(37) || !this.a.a(38)) {
            return false;
        }
        e.a(4);
        if (e.g > 72 || i.h(e.e - this.k - (this.o << 1), e.f - this.l - (this.p << 1)) >= 240) {
            return false;
        }
        this.a(38, 21, n);
        return true;
    }

    private final boolean e() {
        if (!this.b() || (this.B & 4) == 0) {
            return false;
        }
        int n = 0;
        int n2 = 0;
        int n3 = this.a == 0 ? 13440 : -13440;
        int n4 = i.h(n3 -= e.a, e.b);
        if (n4 != 0) {
            n4 = 28928 / n4;
            n = 0 + (n3 * n4 >> 8);
            n2 = 0 - (e.b * n4 >> 8);
        }
        int n5 = n3 + 11;
        for (n3 = 11 - this.b; n3 != n5; ++n3) {
            c c2 = g.b[n3];
            int n6 = c2.k - this.k;
            int n7 = c2.l - this.l;
            n4 = n6 * n6 + n7 * n7 >> 8;
            if (n4 == 0) continue;
            n4 = 115712 / n4;
            n -= n6 * n4 >> 8;
            n2 -= n7 * n4 >> 8;
        }
        if (e.a <= -12416) {
            n = i.a(n, 0);
        } else if (e.a >= 12416) {
            n = i.b(n, 0);
        }
        if (e.b <= -7680) {
            n2 = i.a(n2, 0);
        } else if (e.b >= 7680) {
            n2 = i.b(n2, 0);
        }
        n4 = i.h(n, n2);
        if (n4 < 33) {
            return false;
        }
        n5 = n * i.c(this.r) + n2 * i.b(this.r) < 0 ? 56 : (this.q < 97 ? 113 : 155);
        n4 = (n5 << 8) / n4;
        this.C = n * n4 >> 8;
        this.D = n2 * n4 >> 8;
        this.E = 0;
        this.j(17);
        e.a(this, false);
        return true;
    }

    private final boolean i(int n) {
        int n2;
        int n3;
        int n4;
        int n5;
        if (g.b == null || g.b.a == this.a || g.g[this.a][5] == 1 || (this.B & 4) != 0 || (this.j & 1) != 0 || (this.B & 1) == 0) {
            return false;
        }
        if (i.c(this.r) * this.Z + i.b(this.r) * this.aa > 32 * this.t) {
            this.r = i.e(this.Z, this.aa);
            this.o = i.c(this.r) * this.q >> 8;
            this.p = i.b(this.r) * this.q >> 8;
        }
        if (this.t > 240 && this.t < 540 && (n5 = i.h(n4 = g.b.k - this.k, n3 = g.b.l - this.l)) > 200 && n5 < 480 && (n5 = i.c(this.r)) * n4 + (n2 = i.b(this.r)) * n3 > 0 && n5 * i.c(g.b.r) + n2 * i.b(g.b.r) >> 8 > i.c(32)) {
            if (i.c(this.r) * n3 < i.b(this.r) * n4) {
                this.a(38, 26, n);
                return true;
            }
            this.a(38, 25, n);
            return true;
        }
        this.a(38, 24, n);
        return true;
    }

    private final boolean b(int n, int n2) {
        if (32 == b.a) {
            return false;
        }
        boolean bl = false;
        int n3 = i.h(n - e.a, n2 - e.b);
        int n4 = g.b.length;
        while (n4-- > 0) {
            c c2 = g.b[n4];
            if (c2 == this || (c2.j & 1) != 0 || c2.H == 38 && (c2.O == 14 || c2.O == 10)) continue;
            int n5 = 0;
            if (i.h(n - c2.k, n2 - c2.l) >= 160) continue;
            n5 = i.c(this.r) * i.c(c2.r) + i.b(this.r) * i.b(c2.r) >> 8;
            if (c2.a != this.a && (g.b != this || n5 > i.c(16))) {
                bl = true;
                n5 = n5 > i.c(21) || g.b != this && n3 > 240 ? 2 : (n5 > i.c(42) ? 1 : 0);
                g.a(this, n, n2, n5);
                c2.a(38, 14, 18);
                continue;
            }
            c2.a(38, 10, 18);
        }
        return bl;
    }

    private final boolean j(int n) {
        int n2;
        n = 0;
        int n3 = n2 + 11;
        for (n2 = 11 - this.b; n2 != n3; ++n2) {
            boolean bl;
            c c2 = g.b[n2];
            if (c2.a) continue;
            c c3 = c2;
            c2 = this;
            if (c3 == null || c3.a == c2.a || (c3.B & 4) == 0 || c3.a) {
                bl = false;
            } else if ((c3.j & 1) != 0 || c3.H == 38 && (c3.O == 10 || c3.O == 14 || c3.O == 24 || c3.O == 25 || c3.O == 26)) {
                bl = false;
            } else if (i.h(c3.k - c2.k, c3.l - c2.l) <= 480 && c2.a[3] >> 2 >= c3.a[3] >> 2) {
                c3.a(38, 10, 17);
                bl = true;
            } else {
                bl = false;
            }
            if (!bl) continue;
            n = 1;
        }
        return n != 0;
    }

    private final boolean k(int n) {
        if (g.b == null || g.b.a == this.a || (g.b.B & 2) == 0 || e.c > 72 || (this.B & 1) == 0) {
            return false;
        }
        if (this.t < 420 && i.c(this.r) * this.Z + i.b(this.r) * this.aa > i.c(42) * this.t) {
            this.r = i.e(this.Z, this.aa);
            this.o = i.c(this.r) * this.q >> 8;
            this.p = i.b(this.r) * this.q >> 8;
            this.a(38, 23, n);
            return true;
        }
        return false;
    }

    private final boolean f() {
        if (g.a != null && g.a.a == this.a) {
            return false;
        }
        e.a(2);
        if (e.g <= 405 && e.g >= 140 && i.h(this.k - e.e, this.l - e.f) < 240) {
            this.a(38, 29, 35);
            return true;
        }
        e.a(4);
        if (e.g <= 140 && i.h(this.k - e.e, this.l - e.f) < 240) {
            this.a(38, 28, 35);
            return true;
        }
        e.a(2);
        if (e.g > 405 && e.g <= 546 && i.h(this.k - e.e, this.l - e.f) < 240) {
            this.a(38, 31, 35);
            return true;
        }
        e.a(6);
        if (e.g > 546 && e.g <= 687 && i.h(this.k - e.e, this.l - e.f) < 240) {
            this.a(38, 32, 35);
            return true;
        }
        return false;
    }

    private final boolean g() {
        if (e.a < 0 ^ this.a == 0) {
            return false;
        }
        if (!(this.l >= 3753 || this.l <= -3753 || this.k <= 10624 && this.k >= -10624 || g.a != null && g.a.a == this.a)) {
            boolean bl;
            int n;
            int n2;
            int n3;
            int n4;
            int n5;
            int n6;
            c c2;
            if (this.f()) {
                return true;
            }
            if (!this.e) {
                c2 = this;
                if (!((e.b(36) & 0xC) == 0 || c2.a == 0 && i.c(c2.r) <= 0 || c2.a == 1 && i.c(c2.r) >= 0)) {
                    int n7;
                    int n8;
                    int n9;
                    int n10;
                    if ((c2.a == 0 && c2.k < -12032 && c2.k > -13440 || c2.a == 1 && c2.k > 12032 && c2.k < 13440) && c2.l < 2345 && c2.l > -2345) {
                        n10 = i.c(64);
                        n6 = i.b(64);
                    } else {
                        n10 = i.c(c2.r + 64);
                        n6 = i.b(c2.r + 64);
                    }
                    int[] nArray = new int[3];
                    n5 = -1;
                    e.a(0);
                    n4 = e.e;
                    n3 = e.f;
                    n2 = e.g;
                    for (n = 0; n < 15; ++n) {
                        e.a(n + 1);
                        n9 = e.e;
                        n8 = e.f;
                        n7 = e.g;
                        if (i.b(n4, n3, n9, n8, c2.k, c2.l, n10, n6)) {
                            nArray[0] = n4 + n9 >> 1;
                            nArray[1] = n3 + n8 >> 1;
                            nArray[2] = n2 + n7 >> 1;
                            n5 = n;
                            break;
                        }
                        n4 = n9;
                        n3 = n8;
                        n2 = n7;
                    }
                    if (n5 != -1) {
                        n = nArray[0] - c2.k;
                        n9 = nArray[1] - c2.l;
                        n8 = i.h(n, n9);
                        n7 = c2.k;
                        n10 = c2.l;
                        if (n8 != 0) {
                            n6 = (g.d[c2.a][13] << 8) * n5 / n8;
                            n7 += n * n6 >> 8;
                            n10 += n9 * n6 >> 8;
                        }
                        if (nArray[0] <= 13440 && nArray[0] >= -13440 && n8 >= 240 && n8 >= i.h(c2.k - n7, c2.l - n10)) {
                            int[] nArray2;
                            int n11;
                            n6 = i.e(n, n9);
                            n10 = (c2.a == 0 ? 1 : 0) ^ (i.b(n6 - c2.r) < 0 ? 1 : 0);
                            n4 = i.c(n6);
                            n3 = i.b(n6);
                            n = n4 >= 0 ? n4 : -n4;
                            n = n3 >= 0 ? (n3 < n >> 1 ? 2 : 3) : (n3 > -(n >> 1) ? 2 : 1);
                            if (n != 0) {
                                n = n < 4 ? --n : (n -= 2);
                            }
                            n2 = c2.k;
                            n9 = c2.l;
                            n8 = 0x7FFFFF;
                            n7 = -1;
                            int n12 = -1;
                            int n13 = -1;
                            boolean bl2 = false;
                            for (n11 = 0; n11 < 10; ++n11) {
                                int n14 = 60 + (n << 4) + n11;
                                nArray2 = c2.a(n11 >> 1, n2 += g.b[n14] * n4 >> 8, n9 += g.b[n14] * n3 >> 8, n10 != 0, false);
                                if (i.h(c2.k - nArray2[0], c2.l - nArray2[1]) <= i.h(c2.k - nArray[0], c2.l - nArray[1]) || i.a(nArray2[2] - nArray[2]) >= n8) continue;
                                n12 = i.h(nArray2[0] - c2.k, nArray2[1] - c2.l);
                                n13 = i.h(nArray[0] - c2.k, nArray[1] - c2.l);
                                bl2 = false;
                                n7 = n11;
                                n8 = i.a(nArray2[2] - nArray[2]);
                            }
                            n2 = c2.k;
                            n9 = c2.l;
                            for (n11 = 4; n11 < 10; ++n11) {
                                int n15 = 0 + n * 20 + n11;
                                nArray2 = c2.a(n11 >> 1, n2 += g.b[n15] * n4 >> 8, n9 += g.b[n15] * n3 >> 8, n10 != 0, true);
                                if (i.h(c2.k - nArray2[0], c2.l - nArray2[1]) <= i.h(c2.k - nArray[0], c2.l - nArray[1]) || nArray[2] <= nArray2[2] || i.a(nArray2[2] - nArray[2]) >= n8) continue;
                                n12 = i.h(nArray2[0] - c2.k, nArray2[1] - c2.l);
                                n13 = i.h(nArray[0] - c2.k, nArray[1] - c2.l);
                                n7 = n11;
                                bl2 = true;
                                n8 = i.a(nArray2[2] - nArray[2]);
                            }
                            if (n5 < n7) {
                                c2.ac = n6;
                                if (n12 != -1) {
                                    c2.ad = (n13 << 8) / n12;
                                }
                                c2.c = bl2;
                                c2.d = n10;
                                c2.e = true;
                            }
                        }
                    }
                }
            }
            if (this.e && b.q >= ab + (2 * (15 - this.a[5]) >> 2)) {
                if (this.c) {
                    if (this.d) {
                        this.a(38, 34, 38);
                    } else {
                        this.a(38, 33, 38);
                    }
                } else if (this.d) {
                    this.a(38, 35, 38);
                } else {
                    this.a(38, 36, 38);
                }
                this.e = false;
                return true;
            }
            c2 = this;
            c c3 = g.a;
            if (c3 == null || c3.a == c2.a || (c3.B & 2) == 0 || e.c > 140 || e.b > 5161 || e.b < -5161 || e.a > -9216 && e.a < 9216) {
                bl = false;
            } else if (c2.l > 3753 || c2.l < -3753 || c2.a == 0 && c2.k > -10624 || c2.a == 1 && c2.k < 10624) {
                bl = false;
            } else {
                n6 = e.a + 6 * c3.o - c2.k;
                n = e.b + 6 * c3.p - c2.l;
                if (n6 * i.c(c2.r) + n * i.b(c2.r) < 0) {
                    bl = false;
                } else {
                    int n16 = 0x7FFFFF;
                    for (n5 = 0; n5 <= 6; ++n5) {
                        if (n5 == 6) {
                            n4 = n6;
                            n3 = n;
                        } else {
                            n4 = e.a + n5 * c3.o - c2.k;
                            n3 = e.b + n5 * c3.p - c2.l;
                        }
                        n2 = i.h(n4, n3);
                        if (n2 >= n16) continue;
                        n16 = n2;
                    }
                    if (n16 > 498) {
                        bl = false;
                    } else {
                        c2.a(38, 13, 38);
                        bl = true;
                    }
                }
            }
            if (bl) {
                return true;
            }
        }
        if (g.y != 0) {
            return false;
        }
        if (this.a(1100, 355, 2, 32)) {
            return true;
        }
        if (g.d[1 - this.a] != null && g.d[this.a] != null && g.b != null && g.b.a == this.a && g.g[1 - this.a][3] - g.g[this.a][3] < 15 && this.a(32, true)) {
            return true;
        }
        if ((this.a == 0 && this.k > -10624 || this.a == 1 && this.k < 10624 || this.l > 4649 || this.l < -4649) && this.a(32, false)) {
            return true;
        }
        return this.e();
    }

    private final boolean l(int n) {
        return i.c(0, 4 - (this.a[n] >> 2)) == 0;
    }

    private final void j(int n) {
        this.F += (n *= g.b);
        this.F += i.a(n) * g.e[this.a][this.d] >> 8;
        if (this.F < 0) {
            this.F = 0;
            return;
        }
        if (this.F > 65536) {
            this.F = 65536;
        }
    }

    public static final void d(int n) {
        int n2 = g.b.length;
        while (n2-- > 0) {
            c c2 = g.b[n2];
            int n3 = (n << 2) * (256 + g.e[c2.a][c2.d]);
            c2.F = i.b(65536, c2.F + n3);
        }
    }

    public final void a(int n, int n2) {
        boolean bl = false;
        int n3 = n2;
        int n4 = n;
        d d2 = this.a;
        for (int j = 1; j < 6; ++j) {
            d2.a(n4, n3, j, true);
        }
        if (this.a(true)) {
            this.a.a(n, n2, 6, true);
        }
        this.a.a(n, n2, 7, true);
        if ((this.j & 1) != 0) {
            this.a.a(n, n2, this.a.i - 1, true);
        }
        if (!g.a) {
            this.a.a();
        }
        zHudPort.actor(this, n, n2);
    }

    public final void d() {
        this.a(false);
        if (!g.a) {
            this.a.a();
        }
    }

    private final boolean a(boolean bl) {
        if (e.a != this) {
            return false;
        }
        if (this.a.a(6) == 0) {
            e.a = null;
            if (bl) {
                g.a(e.a, e.b, e.c, g.b);
                e.a(g.e, g.f);
            }
            return false;
        }
        int n = (this.a.a(6) << 1) + this.a.a(6);
        int n2 = (this.a.b(6) << 1) + this.a.b(6);
        n2 = (e.c * 4197 >> 8) + (n2 << 7);
        n2 = n2 * -37744 / (n2 * 208 + 77482682 >> 8);
        int n3 = n * (n2 * 208 - -9662464) / 1040036;
        e.a = g.b ? this.k - n3 : this.k + n3;
        e.b = this.l + n2;
        return true;
    }

    public final void b(int n, int n2) {
        this.a.a(this.am);
        this.a.a(n, n2, 0, true);
    }

    public final void e() {
        int n = i.c(this.r);
        int n2 = i.b(this.r);
        Object var3_3 = null;
        long l = 1L << (this.a.c >> 1);
        boolean bl = (0x3FD3017010000000L & l) != 0L;
        boolean bl2 = (0x11C181800000000L & l) != 0L;
        boolean bl3 = (0x180800C00000L & l) != 0L;
        int n3 = i.a(n);
        if (n2 >= 0) {
            if ((n2 < n3 >> 1 || bl2) && !bl3) {
                this.am = 2;
            } else if ((n2 < n3 << 1 || bl) && !bl2) {
                this.am = 3;
            } else {
                this.am = 4;
                if ((0x787F378000L & l) == 0L) {
                    this.a.f = 0;
                    return;
                }
            }
        } else if ((n2 > -(n3 >> 1) || bl2) && !bl3) {
            this.am = 2;
        } else if ((n2 > -(n3 << 1) || bl) && !bl2) {
            this.am = 1;
        } else {
            this.am = 0;
            if ((0x787F378000L & l) == 0L) {
                this.a.f = 0;
                return;
            }
        }
        if (n >= 0 ^ g.b) {
            this.a.f = 0;
            return;
        }
        this.a.f = 2;
    }

    public final void f() {
        int n;
        Object object;
        int n2;
        if ((this.j & 1) != 0) {
            n2 = 2;
            if (d == null && b == null) {
                d = g.a(57188, 19980);
                b = g.a(77168, 248);
            }
            this.a = new d(9, d, b);
            object = g.c;
            n = this.a.i - 1;
            this.a.a[n] = object;
            object = g.f;
            n = this.a.i - 1;
            this.a.a[n] = (byte[])object;
        } else {
            n2 = this.a;
            if (c == null) {
                c = g.a(19848, 37152);
                a = g.a(57000, 188);
            }
            this.a = new d(8, c, a);
        }
        n = 0;
        Object var2_4 = null;
        this.a.e = 33;
        int n3 = Math.min((this.f & 0xC) >> 2, 2);
        int n4 = this.f & 3;
        if (n4 >= 3) {
            n4 = 2;
        }
        this.a.a[0] = object = g.b;
        this.a.a[1] = object = g.c[n2];
        this.a.a[2] = object = g.a[n4];
        this.a.a[3] = object = g.c[n2];
        this.a.a[4] = object = g.b[n3];
        this.a.a[5] = object = g.a[n4];
        this.a.a[6] = object = e.a;
        this.a.a[7] = object = g.a[n4];
        object = g.e;
        this.a.a[0] = (byte[])object;
        object = g.a[n2];
        this.a.a[1] = (byte[])object;
        object = g.c;
        this.a.a[2] = (byte[])object;
        object = g.a[n2];
        this.a.a[3] = (byte[])object;
        object = g.d;
        this.a.a[4] = (byte[])object;
        object = g.c;
        this.a.a[5] = (byte[])object;
        object = e.a;
        this.a.a[6] = (byte[])object;
        object = g.c;
        this.a.a[7] = (byte[])object;
    }

    private final void p() {
        this.at = 96;
        this.o = 0;
        this.p = 0;
        aq = (g.y & 0x10) != 0 ? 80 : 48;
        if ((g.y & 0x40) != 0) {
            aq = -aq;
        }
        this.k = e.a - (512 * i.c(aq &= 0xFF) >> 8);
        this.l = e.b - (512 * i.b(aq) >> 8);
        this.l();
    }

    private final void q() {
        this.o = 0;
        this.p = 0;
        if ((g.y & 0x10) != 0) {
            this.k = e.a - 960;
            aq = 0;
        } else {
            this.k = e.a + 960;
            aq = 128;
        }
        this.l = e.b;
        this.l();
    }

    private final void r() {
        this.at = -1;
        this.o = 0;
        this.p = 0;
        if (this.a == 0) {
            this.k = -160;
            this.r = 0;
        } else {
            this.k = 160;
            this.r = 128;
        }
        this.l = 0;
        this.l();
    }

    private final void s() {
        this.at = -1;
        this.o = 0;
        this.p = 0;
        this.k = e.a;
        this.l = e.b;
        this.l();
        e.a = this;
        e.c = 512;
        this.r = (g.y & 2) != 0 ? 64 : -64;
        if ((g.y & 2) != 0) {
            this.f(this.k, this.l + 256);
            return;
        }
        this.f(this.k, this.l - 256);
    }

    public final void c(int n, int n2) {
        this.k = e.a + n;
        this.l = e.b;
        this.l = this.l < 0 ? (this.l += n2) : (this.l -= n2);
        this.l();
    }

    private final void t() {
        boolean bl;
        if (g.c[this.a] == this) {
            this.a(0, true);
            return;
        }
        if (g.b != this) {
            if (g.i == this.a) {
                this.a(16, true);
                return;
            }
            this.a(17, true);
            return;
        }
        if (g.v == 3) {
            boolean bl2 = false;
            Object var3_3 = null;
            this.ax = 0;
            return;
        }
        if (g.v == 9) {
            return;
        }
        ++this.ao;
        int n = this.c();
        boolean bl3 = bl = g.e[this.a] != null && g.e[this.a] != this;
        if (!(this.ao < 0 && (n & 0x100) == 0 || this.a == b.j || b.b)) {
            boolean bl4;
            boolean bl5 = this.ao < 0x7FFFFF;
            int n2 = bl5 ? 2 : 1;
            int n3 = !bl5 || (n & 0x100) != 0 ? 1 : 0;
            boolean bl6 = !bl5 || (n & 0x20) == 0;
            boolean bl7 = bl4 = !bl5 || (n & 0x40) != 0;
            if ((n & 1) != 0) {
                if (n3 != 0 && this.a(16, false)) {
                    return;
                }
                if (bl && (this.a(g.e[this.a], 0, 398, bl5, 16) || this.a(g.e[this.a], true, 16))) {
                    return;
                }
                c c2 = this.a(0, 398, true, true);
                if (c2 != null && (this.a(c2, 0, 398, bl5, 16) || this.a(c2, true, 16))) {
                    return;
                }
            } else if ((n & 2) != 0) {
                if (bl && (this.a(g.e[this.a], true, 16) || this.a(g.e[this.a], 0, 398, true, 16))) {
                    return;
                }
                c c3 = this.a(0, 398, true, true);
                if (c3 != null) {
                    if (this.a(c3, true, 16)) {
                        return;
                    }
                    if (bl4 && this.b(c3, true, 16)) {
                        return;
                    }
                }
                if (this.a(0, 398, 2, 16)) {
                    return;
                }
                if (bl4 && this.a(1100, 398, n2, 16)) {
                    return;
                }
                if (bl6 && this.q >= 55 && this.a == 1 ^ this.o < 0 && this.a(1100, 398, 1, 16)) {
                    return;
                }
            } else if ((n & 4) != 0) {
                if (g.g[this.a] != null && g.g[this.a] != this && this.f(16)) {
                    return;
                }
                if (bl && (this.a(g.e[this.a], true, 16) || this.a(g.e[this.a], 0, 398, true, 16))) {
                    return;
                }
                c c4 = this.a(0, 398, true, true);
                if (c4 != null) {
                    if (this.a(c4, true, 16)) {
                        return;
                    }
                    if (bl4 && this.b(c4, true, 16)) {
                        return;
                    }
                }
                if (this.a(0, 398, 2, 16)) {
                    return;
                }
                if (bl4 && this.a(1100, 398, n2, 16)) {
                    return;
                }
            } else if ((n & 8) != 0) {
                if (bl && (this.a(g.e[this.a], true, 16) || this.a(g.e[this.a], 0, 398, true, 16))) {
                    return;
                }
                c c5 = this.a(0, 398, true, true);
                if (c5 != null && (this.a(c5, true, 16) || this.b(c5, true, 16))) {
                    return;
                }
                if (this.a(0, 398, 2, 16)) {
                    return;
                }
                if (bl6 && this.a(1100, 398, n2, 16)) {
                    return;
                }
                if (bl4 && this.a[3] >= 12 && this.a(true, 1024, 16)) {
                    return;
                }
            } else if ((n & 0x10) != 0) {
                if (this.a(true, 0, 16)) {
                    return;
                }
                if (bl4) {
                    boolean bl8;
                    c c6 = this;
                    if (c6.a[0] < 10) {
                        bl8 = false;
                    } else if (c6.a == 0 && c6.k > 12032 || c6.a == 1 && c6.k < -12032) {
                        bl8 = false;
                    } else {
                        n2 = i.c(c6.r);
                        n3 = i.b(c6.r);
                        bl8 = c6.a == 1 ^ n2 < 0 || i.a(n3) >= i.a(n2 << 1) ? false : c6.h(15);
                    }
                    if (bl8) {
                        return;
                    }
                }
                if (bl && (this.a(g.e[this.a], true, 16) || this.a(g.e[this.a], 1100, 398, true, 16))) {
                    return;
                }
                c c7 = this.a(0, 398, true, true);
                if (c7 != null && this.a(c7, true, 16)) {
                    return;
                }
                if ((bl6 || i.a(this.k) > 10624 && i.a(this.l) < 2345) && this.a(true, -1, 16)) {
                    return;
                }
            }
        }
        this.ax = i.a(this.k + 9 * i.c(this.r)) > 13440 || i.a(this.l + 9 * i.b(this.r)) > 8704 || (n & 0x40) != 0 ? 83 : 111;
        if (this.e()) {
            return;
        }
        if ((this.B & 4) != 0) {
            this.ax = 0;
            if ((n & 0x10) != 0) {
                if (this.a == 0) {
                    this.f(13440, 0);
                } else {
                    this.f(-13440, 0);
                }
            } else if (bl) {
                this.a(g.e[this.a]);
            } else {
                this.a(this.a(1100, 398, false, false));
            }
            this.ao = 0x7FFFFF;
            return;
        }
        this.aw = 2;
        if (g.d[this.a] == this) {
            this.a(g.g[this.a][0] - this.k, g.g[this.a][1] - this.l, false, false);
            return;
        }
        this.a(this.Z, this.aa, false, false);
    }

    private final void u() {
        int n;
        int n2;
        block20: {
            block19: {
                c c2;
                if (g.c[this.a] == this) {
                    this.a(0, true);
                    return;
                }
                if (g.b == this) {
                    this.a(13, true);
                    return;
                }
                if (g.d[this.a] != this) {
                    if (g.i == this.a) {
                        this.a(16, true);
                        return;
                    }
                    this.a(17, true);
                    return;
                }
                if (e.a != null && (e.a.j & 1) != 0) {
                    this.ao = g.d[this.a][8];
                    return;
                }
                if (g.a != null && g.a.a != this.a && ab + g.d[this.a][9] > b.q) {
                    return;
                }
                if ((this.B & 1) == 0) {
                    boolean bl = false;
                    Object var1_3 = null;
                    this.ax = 0;
                    this.aw = 2;
                    return;
                }
                if (g.b == null || g.b.a == this.a || g.b.a || (g.b.B & 2) == 0) {
                    this.a(15, true);
                    return;
                }
                if (this.ao != 0) {
                    --this.ao;
                    int n3 = this.a == 0 ? -13440 : 13440;
                    if ((g.b.k - n3) * (n2 = g.b.k - this.k) + g.b.l * (n = g.b.l - this.l) > 0) {
                        int n4 = g.b.Z * n2 + g.b.aa * n;
                        if (n4 > 0) {
                            if (this.t > 1024) {
                                this.a(g.g[this.a][0], g.g[this.a][1], true, true);
                                Object var1_5 = null;
                                this.ax = 83;
                                this.ao = g.d[this.a][8];
                                return;
                            }
                            Object var1_6 = null;
                            this.ax = 0;
                            return;
                        }
                        int n5 = i.h(n2, n) * g.b.t >> 8;
                        if (n4 < -i.c(32) * n5) {
                            Object var1_7 = null;
                            this.ax = 0;
                            return;
                        }
                        n3 = i.c(g.b.r) * g.d[this.a][7] >> 8;
                        n2 = i.b(g.b.r) * g.d[this.a][7] >> 8;
                        this.a(g.b.k + n3, g.b.l + n2, true, true);
                        Object var1_8 = null;
                        this.ax = 83;
                        this.ao = g.d[this.a][8];
                        return;
                    }
                }
                if (!(c2 = this).l(2) || (c2.B & 4) == 0 && g.b != null && g.b.q > 0 ? false : c2.k(15)) break block19;
                c2 = this;
                if (!(c2.a == b.j || b.b || g.g[1 - c2.a][5] == 0 || c2.t > 540 || e.c > 72 || ab + g.d[c2.a][11] > b.q || !c2.l(2) || i.c(c2.r) * c2.Z + i.b(c2.r) * c2.aa < 32 * c2.t ? false : c2.i(15)) && !this.e(13)) break block20;
            }
            return;
        }
        int n6 = this.Z;
        n2 = this.aa;
        n = g.b.k - this.k;
        int n7 = g.b.l - this.l;
        if (g.b.Z * n + g.b.aa * n7 > 0 && g.b.t != 0) {
            int n8 = 51200 / g.b.t;
            if (g.b.Z * n7 < g.b.aa * n) {
                n6 -= g.b.aa * n8 >> 8;
                n2 += g.b.Z * n8 >> 8;
            } else {
                n6 += g.b.aa * n8 >> 8;
                n2 -= g.b.Z * n8 >> 8;
            }
        }
        this.a(n6, n2, false, false);
        this.ax = g.d[this.a][6];
        this.j(-8);
    }

    private final void v() {
        int n;
        if (g.c[this.a] == this) {
            this.a(2, true);
            return;
        }
        if (g.d[this.a] == this) {
            this.a(15, true);
            return;
        }
        if (g.i != this.a) {
            this.a(17, true);
            return;
        }
        if (this.d()) {
            return;
        }
        int n2 = g.f[this.a];
        int n3 = this.s & 0x1F;
        int n4 = this.s & 0xFFFFFFE0;
        int n5 = this.b == 0 ? -1 : 1;
        if (this.a == 0 && this.k > g.e[this.a] || this.a == 1 && this.k < g.e[this.a]) {
            this.b(n4 + n2 + n5, false);
            this.ax = 111;
            this.as = 1;
            return;
        }
        if (g.f[0] == this || g.f[1] == this) {
            int n6 = g.f[0] == this ? g.i[0] : g.i[1];
            if (this.s != n6) {
                this.b(n6, true);
                this.ax = i.g(g.s - this.k, g.t - this.l) >= 1280 || g.g[this.a] != null || g.d.ax == 111 ? 111 : 83;
                this.as = 1;
                return;
            }
            this.ax = 33;
            this.as = 4;
            return;
        }
        if ((this.j & 0xC0) == 0 || g.b == null) {
            int n7 = (this.j & 4) != 0 ? g.h[this.a][1] : ((this.j & 0x10) != 0 ? g.h[this.a][2] : this.v);
            this.a(n7, this.w, true, true);
            if (i.g(n7 - this.k, this.w - this.l) < 1280) {
                this.as = 9;
                this.ax = 33;
                return;
            }
            this.as = 1;
            this.ax = 83;
            return;
        }
        if (this.s == -1) {
            return;
        }
        int n8 = this.s;
        boolean bl = false;
        int n9 = this.b == 0 ? 1 : -1;
        if (n3 != n2 + n5) {
            n5 = this.a == 0 ? n4 + 32 - 1 : n4;
            n4 = g.g[this.a] != null ? 12032 : 10624;
            for (n = this.s; n5 != n; n += n9) {
                int n10;
                int n11;
                short s;
                int n12 = (n & 0x1F) * 896 - 14336;
                if (n == this.s || g.g[n] > 0 || n12 > n4 && this.a == 0 || n12 < -n4 && this.a == 1) continue;
                if (this.a == 0) {
                    n12 = g.a[n];
                    s = g.a[this.s];
                    n11 = n & 0x1F;
                    n10 = n2 - 4;
                } else {
                    n12 = g.a[this.s];
                    s = g.a[n];
                    n11 = n2 + 4;
                    n10 = n & 0x1F;
                }
                if (n12 <= s || n11 <= n10) continue;
                n8 = n;
                bl = false;
                break;
            }
        }
        if (b[(this.b + this.c << 1) + 1] > 0) {
            n5 = n3 + 32;
            n4 = n3 + 256;
        } else {
            n5 = n3 + 256;
            n4 = n3 + 512 - 32;
        }
        for (n = n5; n4 != n; n += 32) {
            if (n == this.s || g.g[n] > 0 || g.a[n] == g.a[n8] || !(g.a[n] > g.a[n8] ^ this.a != 0)) continue;
            n8 = n;
            bl = true;
            break;
        }
        if (n8 != this.s) {
            this.b(n8, bl);
            this.as = 1;
        } else {
            this.as = 4;
        }
        if (g.g[this.a] != null || this.a == 0 && this.k < g.e[this.a] - 1280 || this.a == 1 && this.k > g.e[this.a] + 1280) {
            this.ax = 111;
            return;
        }
        this.ax = 83;
    }

    /*
     * Unable to fully structure code
     */
    private final void w() {
        block16: {
            block15: {
                block18: {
                    block20: {
                        block19: {
                            block17: {
                                if (g.c[this.a] == this) {
                                    this.a(1, true);
                                    return;
                                }
                                if (g.d[this.a] == this) {
                                    this.a(14, true);
                                    return;
                                }
                                if (g.i == this.a) {
                                    this.a(16, true);
                                    return;
                                }
                                if (this.b == null) break block15;
                                if ((b.q & 3) != 0) break block16;
                                if (this.b == g.d[1 - this.a]) {
                                    var1_1 = g.g[1 - this.a][0];
                                    var2_2 = g.g[1 - this.a][1];
                                    var4_3 = g.d[this.a][4];
                                    var3_4 = null;
                                    this.ax = var4_3;
                                } else {
                                    var1_1 = this.b.k;
                                    var2_2 = this.b.l;
                                    if (g.g[1 - this.a] != null || this.a == 1 ^ this.k >= this.b.k) {
                                        var4_3 = g.d[this.a][4];
                                        var3_4 = null;
                                        this.ax = var4_3;
                                    } else {
                                        var4_3 = i.b(i.a(this.b.q, 33), g.d[this.a][4]);
                                        var3_4 = null;
                                        this.ax = var4_3;
                                    }
                                }
                                var3_5 = this.a == 0 ? -13440 : 13440;
                                var4_3 = 0 - var2_2;
                                var5_6 = i.h(var3_5 -= var1_1, var4_3);
                                var6_7 = this;
                                if (g.v != 10 && g.v != 6 && g.v != 9) break block17;
                                v0 = (var6_7.j & 6) != 0 ? 768 : ((var6_7.j & 56) != 0 ? 768 : ((var6_7.j & 192) != 0 ? 768 : 0));
                                break block18;
                            }
                            var7_9 = 0;
                            if ((var6_7.j & 6) == 0) break block19;
                            var7_9 = g.d[var6_7.a][1];
                            ** GOTO lbl50
                        }
                        if ((var6_7.j & 56) == 0) break block20;
                        var7_9 = g.d[var6_7.a][2];
                        ** GOTO lbl50
                    }
                    if ((var6_7.j & 192) == 0) {
                        v0 = 0;
                    } else {
                        var7_9 = g.d[var6_7.a][3];
lbl50:
                        // 3 sources

                        v0 = var7_9 + (512 - (var6_7.a[2] << 5));
                    }
                }
                var6_8 = v0;
                var3_5 = var3_5 * var6_8 / var5_6;
                var4_3 = var4_3 * var6_8 / var5_6;
                this.a(var1_1 += var3_5, var2_2 += var4_3, true, true);
                this.as = 1;
                break block16;
            }
            if (g.v == 6) {
                this.a(30, true);
                return;
            }
            this.a(this.v, this.w, true, true);
            if (g.g[1 - this.a] != null || i.h(this.v - this.k, this.w - this.l) > 2560 || e.a == g.e[1 - this.a]) {
                this.ax = g.d[this.a][4];
                this.as = 1;
            } else {
                this.ax = 33;
                this.as = 9;
            }
        }
        var1_1 = this.az;
        if (this.a == 0 && var1_1 < -12032) {
            var1_1 = -12032;
            this.as = 1;
        } else if (this.a == 1 && var1_1 > 12032) {
            var1_1 = 12032;
            this.as = 1;
        }
        this.a(var1_1, this.aA, true, true);
    }

    private final void x() {
        if (g.v == 2) {
            this.a(16, true);
            return;
        }
        if (g.c == null) {
            this.a(0, 0, false, false);
            return;
        }
        int n = this.k;
        int n2 = this.l;
        boolean bl = false;
        if (g.c.k > e.a ^ this.k < e.a) {
            if (this.k < e.a) {
                bl = true;
                n = e.a + 768;
            } else if (this.k > e.a) {
                bl = true;
                n = e.a - 768;
            }
        }
        if (e.b > 0) {
            if (g.c.l > e.b - 2560 ^ this.l < e.b - 2560) {
                if (this.l > e.b - 2560) {
                    bl = true;
                    n2 = e.b - 3840;
                } else if (this.l < e.b - 2560) {
                    bl = true;
                    n2 = e.b - 1280;
                }
            }
        } else if (g.c.l > e.b + 2560 ^ this.l < e.b + 2560) {
            if (this.l < e.b + 2560) {
                bl = true;
                n2 = e.b + 3840;
            } else if (this.l > e.b + 2560) {
                bl = true;
                n2 = e.b + 1280;
            }
        }
        if (bl) {
            this.a(n, n2, true, true);
        }
        if (this.a == b.j || b.b) {
            if (this.ao != 0) {
                --this.ao;
                return;
            }
            if ((b.c[8 + this.a] & 0x60000) != 0) {
                g.c[this.a].a(26, false);
                g.c[this.a] = this;
                this.a(6, true);
            }
        }
    }

    private final void y() {
        if (e.i != 0) {
            this.a(16, true);
            return;
        }
        if (g.b != null) {
            g.b.a(this.k, this.l, 0, 528, 199, false);
            if (g.b.a(0)) {
                boolean bl = false;
                Object var1_3 = null;
                this.ax = 0;
                this.a(0, 0, false, false);
                return;
            }
            int n = g.a(g.b.k, g.b.l);
            int n2 = e.b > 0 ? 1 : -1;
            int n3 = this.a == 0 ? 1 : -1;
            for (int j = 0; j < g.a.length; j += 2) {
                int n4 = n3 * g.a[j];
                int n5 = n2 * g.a[j + 1];
                g.d(n + n4 + (n5 << 5));
                if (i.a(g.s) >= 13440) continue;
                g.b.a(g.s, g.t, 0, 528, 199, false);
                if (!g.b.a(0)) continue;
                this.ax = 83;
                this.a(g.s, g.t, true, true);
                return;
            }
        }
    }

    private final void z() {
        boolean bl;
        switch (g.v) {
            case 10: {
                bl = g.a != null;
                break;
            }
            case 6: {
                bl = e.a > -10624 && e.a < 10624 || g.d[this.a] == this;
                break;
            }
            default: {
                bl = true;
            }
        }
        if (bl) {
            this.a(16, false);
            return;
        }
        if ((this.J & 1) == 0) {
            this.a(this.k + e[this.J], this.l + e[this.J + 1], true, true);
            ++this.J;
            return;
        }
        if (this.aB < 256) {
            if (this.ao != 0) {
                --this.ao;
                return;
            }
            this.ao = i.c(0, 18);
            ++this.J;
            this.J %= e.length;
        }
    }

    private final void A() {
        if (this.ao != 0) {
            --this.ao;
            return;
        }
        if (g.x < 3) {
            return;
        }
        this.k(10);
    }

    private final void B() {
        int n;
        int n2;
        if (e.k != 0) {
            this.ax = 0;
            return;
        }
        if (this.g()) {
            return;
        }
        if ((this.B & 4) != 0) {
            if (this.ao < 4) {
                ++this.ao;
                return;
            }
            this.ao = 0;
            this.a(this.a(1100, 355, false, false));
            return;
        }
        if (g.d[this.a] == this) {
            n2 = g.g[this.a][0];
            n = g.g[this.a][1];
            this.ax = (n2 - this.k) * i.c(this.r) + (n - this.l) * i.b(this.r) > i.h(n2 - this.k, n - this.l) * X ? g.d[this.a][14] : g.d[this.a][13];
        } else if (g.d[1 - this.a] != null) {
            n2 = g.g[1 - this.a][0];
            n = g.g[1 - this.a][1];
            this.ax = g.d[this.a][14];
        } else {
            n2 = e.a;
            n = e.b;
            this.ax = g.d[this.a][14];
        }
        this.a(n2, n, true, false);
        if (!this.a()) {
            this.a(32, true);
        }
    }

    private final void C() {
        int n;
        Object var4_4;
        int n2;
        int n3;
        int n4;
        if (e.k != 0) {
            boolean bl = false;
            Object var4_3 = null;
            this.ax = 0;
            this.aw = 2;
            return;
        }
        if (this.g()) {
            return;
        }
        int n5 = this.a == 0 ? -13440 : 13440;
        if (g.d[this.a] != null && (g.d[1 - this.a] == null || g.g[this.a][3] < g.g[1 - this.a][3] || g.g[this.a][3] == 40 && g.g[this.a][4] < g.g[1 - this.a][4])) {
            n4 = g.d[this.a].k;
            n3 = g.d[this.a].l;
        } else if (g.d[1 - this.a] != null) {
            n4 = g.d[1 - this.a].k;
            n3 = g.d[1 - this.a].l;
        } else {
            n4 = e.a;
            n3 = e.b;
        }
        this.f(this.k + (n4 -= n5), this.l + n3);
        if (this.o * n5 > 0) {
            n2 = 0;
            var4_4 = null;
            this.ax = 83;
        } else {
            n2 = g.d[this.a][13];
            var4_4 = null;
            this.ax = n2;
        }
        if (i.a(n4) < 256 && i.a(n3) < 256) {
            this.a(this.Z, this.aa, false, false);
            return;
        }
        if ((this.a == 0 && e.a < g.e[1] + 256 || this.a == 1 && e.a > g.e[0] - 256) && g.d[1 - this.a] != null && (g.d[1 - this.a].B & 2) != 0) {
            n = g.d[this.a][15];
        } else if (this.a == 0 && g.e[1] > -2560 || this.a == 1 && g.e[0] < 2560) {
            n = 3072;
        } else if (this.a == 0 && g.e[1] < -7680 || this.a == 1 && g.e[0] > 7680) {
            n = b.a == 64 ? 384 : 768;
        } else {
            n2 = this.a == 0 ? (2560 + g.e[1] << 8) / -5120 : (2560 - g.e[0] << 8) / -5120;
            n = 3072 + (n2 * -2304 >> 8);
        }
        n2 = (n4 >>= 4) << 10 >> 8;
        int n6 = (n3 >>= 4) * n >> 8;
        n = (n << 10) / i.e(n2 * n2 + n6 * n6);
        n5 = (n * n4 >> 8) + n5;
        n4 = n * n3 >> 8;
        this.a(n5, n4, true, true);
        if (b.q >= ab + (2 * (15 - this.a[5]) >> 2) && this.a()) {
            this.a(33, true);
        }
    }

    private final void D() {
        if (this.ao != 0) {
            --this.ao;
            return;
        }
        if (aJ == 0) {
            this.k(2);
        }
    }

    private final void E() {
        this.at = -1;
        this.o = 0;
        this.p = 0;
        this.f(0, this.l);
        this.as = 1;
        this.ax = 55;
        if (this.a == 0) {
            this.a(-12288, this.l, true, true);
        } else {
            this.a(12288, this.l, true, true);
        }
        e.a = this;
        e.c = 31;
        if (this.G != 10) {
            this.ao = 0;
        }
        if (g.v == 2 || g.v == 6) {
            g.a(this.a, false);
            g.e(8);
        }
    }

    private final void F() {
        ++this.ao;
        int n = i.c(this.r);
        if (this.a == 0 && n <= i.c(32) || this.a == 1 && n >= -i.c(32)) {
            return;
        }
        if (this.a == 0 && this.k > -11776 || this.a == 1 && this.k < 11776) {
            this.at = -2;
            return;
        }
        if (this.ao > 54) {
            if (g.v == 2) {
                this.a(32, true);
                return;
            }
            if (!(g.v != 8 || i.c(0, 4) == 0 && this.a(e.c, 199, 2, 32))) {
                this.a(32, false);
                return;
            }
        } else if (g.c[this.a] == this) {
            this.a(10, true);
        }
    }

    private final void G() {
        if (this.I != 10 && this.I != 35) {
            this.aw = 2;
            this.at = 0;
            if (g.v == 8) {
                g.e(2);
            }
        }
    }

    private final void H() {
        if (f) {
            this.at = -2;
            if (this.a == 0) {
                this.a(-13184, 0, true, true);
            } else {
                this.a(13184, 0, true, true);
            }
        }
        if (g.b == null) {
            return;
        }
        if (ae == 0) {
            if (this.ao != 0) {
                --this.ao;
                this.f();
                return;
            }
            this.a(32, true);
            return;
        }
        this.ac = (ae == 1 || ae == 2) ^ this.a == 0 ? this.r - 64 & 0xFF : this.r + 64 & 0xFF;
        this.ad = 256;
        switch (ae) {
            case 1: {
                this.a(38, 35, 38);
                return;
            }
            case 2: {
                this.a(38, 34, 38);
                return;
            }
            case 3: {
                this.a(38, 36, 38);
                return;
            }
            case 4: {
                this.a(38, 33, 38);
            }
        }
    }

    public final void a(int n, boolean bl) {
        if (n != 38 && n != 19) {
            if (this.I != 38 || bl) {
                this.I = n;
                if (b.a == 32 && 7 <= g.m && this.a == b.k && b.k == g.i && (17 == n || 13 == n)) {
                    this.I = 30;
                    return;
                }
            } else {
                this.an = n;
            }
        }
    }

    public final void a(boolean n) {
        if (n != 0) {
            n = i.c(0, 6);
            if (n < 2) {
                if (n == 0) {
                    this.K = 0;
                    return;
                }
                this.K = 1;
                return;
            }
            if (n >= 4) {
                this.K = 5;
                return;
            }
        } else if (i.c(0, 5) == 0) {
            this.K = 1;
            return;
        }
        this.K = 3;
    }

    private final void I() {
        if (this.at == -1) {
            return;
        }
        if (g.v == 16 || c == null || c == this) {
            if (this.aB > this.ax) {
                return;
            }
        } else if (this.aB > this.ax || c.c.at != -1) {
            int n = (this.e & 3) << 6;
            if (M > 0) {
                n = -n;
            }
            this.a(this.az, c.c.l + n, true, true);
            return;
        }
        this.at = -1;
        this.o = 0;
        this.p = 0;
    }

    private final void k(int n) {
        this.I = 19;
        ap = n;
    }

    private final void J() {
        int n;
        if ((this.at & 1) != 0) {
            if (b.f != 0 || g.a != null) {
                return;
            }
            n = 0;
            Object var1_2 = null;
            this.at = -2;
        }
        int n2 = g.c == 4 || g.c == 5 ? 29 : ((this.j & 1) != 0 ? 32 : 16);
        this.c();
        switch (ap) {
            case 0: {
                this.a(0, 355, 0, n2);
                return;
            }
            case 1: {
                n = 256 + (b[6 + this.a] << 8 >> 8);
                int n3 = n > 355 ? 2000 : 1100;
                this.b(n3, n, n2);
                return;
            }
            case 2: {
                if (i.c(0, 4) == 0 && this.a(0, 355, 2, n2)) break;
                this.a(n2, false);
                return;
            }
            case 3: {
                n = this.r;
                this.r = aq;
                this.r = this.k < 0 ^ this.l > 0 ? (this.r -= 25) : (this.r += 25);
                this.a(1400, 256 + (b[6 + this.a] << 8 >> 8), n2);
                this.r = n;
                return;
            }
            case 4: {
                n = this.r;
                this.r = this.k < 0 ^ this.l > 0 ? (this.r -= 25) : (this.r += 25);
                this.a(1400, 512, 0, n2);
                this.r = n;
                return;
            }
            case 5: {
                this.g(n2);
                return;
            }
            case 6: {
                this.a(false, -1, n2);
                return;
            }
            case 8: {
                this.a(0, 355, 0, n2);
                return;
            }
            case 9: {
                this.b(1100, 256 + (b[6 + this.a] * 142 >> 8), n2);
                return;
            }
            case 7: {
                if (this.b()) {
                    n = b[6 + this.a] < 153 ? 355 + (b[6 + this.a] * 118 >> 8) : 426;
                    int n4 = b[6 + this.a] <= 153 ? 28 + (b[6 + this.a] * 47 >> 8) : 66 + ((b[6 + this.a] - 153) * 69 >> 8);
                    ag = i.c(this.r);
                    n4 = i.b(ag, ah = i.b(this.r), ai = n4);
                    if (n4 != 0) {
                        n4 = (n << 8) / n4;
                        ag = ag * n4 >> 8;
                        ah = ah * n4 >> 8;
                        ai = ai * n4 >> 8;
                        aj = n;
                        this.d(n2);
                    }
                }
                return;
            }
            case 10: {
                if (!(this.a == 0 && this.k < 4480 || this.a == 1 && this.k > -4480) && this.a(true, 0, n2)) break;
                this.a(1100, 355, 0, n2);
                return;
            }
            default: {
                this.a(n2, true);
            }
        }
    }

    public static final void g() {
        b.a(0, 866);
        int n = 0;
        ++n;
        ++n;
        int n2 = (b.a[0] & 0xFF) << 8 | b.a[1] & 0xFF;
        a = new short[n2][][];
        for (int j = 0; j < n2; ++j) {
            int n3 = (b.a[n++] & 0xFF) << 8 | b.a[n++] & 0xFF;
            c.a[j] = new short[n3][];
            int n4 = (b.a[n++] & 0xFF) << 8 | b.a[n++] & 0xFF;
            for (int k = 0; k != n3; ++k) {
                c.a[j][k] = new short[n4];
                for (int i2 = 0; i2 < n4; ++i2) {
                    c.a[j][k][i2] = (short)((b.a[n++] & 0xFF) << 8 | b.a[n++] & 0xFF);
                }
            }
        }
    }

    private final void K() {
        int n;
        int n2;
        int n3;
        boolean bl = this.a.a();
        Object var4_2 = null;
        int n4 = this.a.h;
        boolean bl2 = false;
        switch (this.O) {
            case 0: 
            case 1: 
            case 2: 
            case 3: {
                if (bl && e.a == this) {
                    this.C = this.o >> 1;
                    this.D = this.p >> 1;
                    this.E = 0;
                    e.a(this, false);
                }
                this.i(-1);
                break;
            }
            case 4: 
            case 5: {
                if (n4 == 3) {
                    if ((this.B & 4) != 0) {
                        e.a(this, true);
                        ab = b.q;
                    }
                    bl2 = true;
                    break;
                }
                if (n4 != 12) break;
                this.a.a(2, true);
                break;
            }
            case 6: {
                if (n4 != 4) break;
                if ((this.B & 4) != 0) {
                    e.a(this, true);
                    ab = b.q;
                }
                bl2 = true;
                break;
            }
            case 7: {
                if (n4 != 4) break;
                if ((this.B & 4) != 0) {
                    e.a(this, true);
                    ab = b.q;
                }
                bl2 = true;
                break;
            }
            case 8: {
                if (n4 != 5) break;
                if ((this.B & 4) != 0) {
                    e.a(this, true);
                    ab = b.q;
                }
                bl2 = true;
                break;
            }
            case 16: {
                if (n4 > 3) break;
                this.o();
                this.B |= 8;
                if (n4 != 3) break;
                if (e.c >= 405 && e.c <= 468 && this.t <= 240) {
                    e.a(this, true);
                    ab = b.q;
                }
                bl2 = true;
                break;
            }
            case 17: {
                if (n4 > 3) break;
                this.o();
                this.B |= 8;
                if (n4 != 3) break;
                if (e.c > 405 && e.c <= 530 && this.t <= 240) {
                    e.a(this, true);
                    ab = b.q;
                }
                bl2 = true;
                break;
            }
            case 18: {
                if (bl) {
                    this.a(38, 30, this.an);
                    return;
                }
                this.k += this.o;
                this.l += this.p;
                if (n4 <= 9) {
                    this.B |= 8;
                    if (n4 < 4) break;
                    boolean bl3 = false;
                    n3 = 61440 / this.q;
                    n2 = this.k + (this.o * n3 >> 8);
                    n = this.l + (this.p * n3 >> 8);
                    if (i.h(e.a - n2, e.b - n) <= 200) {
                        if (n4 < 6) {
                            if (e.c >= 312 && e.c <= 405) {
                                bl3 = true;
                            }
                        } else if (n4 < 8) {
                            if (e.c >= 140 && e.c <= 312) {
                                bl3 = true;
                            }
                        } else if (e.c >= 72 && e.c <= 202) {
                            bl3 = true;
                        }
                    }
                    if (bl3) {
                        e.a(this, true);
                        ab = b.q;
                        bl2 = true;
                    }
                    if (n4 > 9 || g.a == this) break;
                    bl2 = true;
                    break;
                }
                if (this.q >= 33) {
                    this.o >>= 1;
                    this.p >>= 1;
                    this.q >>= 1;
                    break;
                }
                this.q = 0;
                this.o = 0;
                this.p = 0;
                break;
            }
            case 19: {
                if (n4 > 3) break;
                this.B |= 8;
                if (n4 != 3) break;
                if (e.c > 0 && e.c <= 405 && this.t <= 240) {
                    e.a(this, true);
                    ab = b.q;
                }
                bl2 = true;
                break;
            }
            case 20: {
                this.B |= 8;
                if (bl) {
                    this.a(38, 30, this.an);
                    return;
                }
                if (n4 != 6) break;
                if (e.c > 405 && e.c < 468 && this.t <= 240 && i.c(0, 4) != 0) {
                    e.a(this, true);
                    ab = b.q;
                }
                bl2 = true;
                break;
            }
            case 21: {
                if (n4 == 4) {
                    int n5 = i.c(this.r);
                    int n6 = i.b(this.r);
                    Object var9_24 = null;
                    if (this.a.c >> 1 == 37 ^ i.c(this.r) < 0) {
                        n2 = n5 - n6 >> 1;
                        n = n6 + n5 >> 1;
                    } else {
                        n2 = n5 + n6 >> 1;
                        n = n6 - n5 >> 1;
                    }
                    this.o = n2 * 111 >> 8;
                    this.p = n * 111 >> 8;
                    ab = b.q;
                    if ((this.B & 4) != 0) {
                        this.j(17);
                        e.a = this;
                        e.c = 36;
                    }
                    bl2 = true;
                }
                if (n4 < 2 || n4 >= 6) {
                    this.k += this.o;
                    this.l += this.p;
                }
                if (n4 > 4) {
                    this.i(-1);
                }
                if (!bl || e.a != this) break;
                int n7 = (this.a[1] >> 2) - 1;
                if (n7 < 0) {
                    n7 = 0;
                }
                this.C = this.o + (this.o >> n7);
                this.D = this.p + (this.p >> n7);
                this.E = 0;
                e.a(this, true);
                break;
            }
            case 9: {
                if (n4 > 1) break;
                this.o();
                if (n4 != 1) break;
                if ((this.B & 4) != 0) {
                    e.a(this, true);
                    ab = b.q;
                }
                bl2 = true;
                break;
            }
            case 15: {
                if (n4 > 1) break;
                this.o();
                if (n4 != 1) break;
                if ((this.B & 4) != 0) {
                    e.a(this, true);
                    ab = b.q;
                }
                bl2 = true;
                break;
            }
            case 10: {
                if (n4 != 12) break;
                this.a.a(1, true);
                break;
            }
            case 14: {
                if (bl) {
                    this.a(38, 30, this.an);
                    return;
                }
                if (n4 >= 12) {
                    if (n4 != 15) break;
                    this.a.a(18, true);
                    break;
                }
                this.k += this.o;
                this.l += this.p;
                break;
            }
            case 24: {
                this.k += this.o;
                this.l += this.p;
                int n8 = this.k + (i.c(this.r) * 160 >> 8);
                int n9 = this.l + (i.b(this.r) * 160 >> 8);
                if (n4 >= 1 && n4 <= 6) {
                    n2 = n8 - e.a;
                    n = n9 - e.b;
                    n2 = i.h(n2, n);
                    if (e.a == null && n2 <= 196 && e.c <= 72) {
                        this.C = 0;
                        this.D = 0;
                        if (this.q > 0) {
                            int n10 = 28 + (this.q * 215 >> 8);
                            this.C = this.o * n10 / this.q;
                            this.D = this.p * n10 / this.q;
                        }
                        this.E = 0;
                        e.a(this, true);
                    }
                }
                if (n4 <= 6) {
                    this.b(n8, n9);
                }
                if (this.q <= 0) break;
                n2 = this.q;
                this.q -= this.ar / 6;
                if (this.q < 0) {
                    this.q = 0;
                    this.o = 0;
                    this.p = 0;
                    break;
                }
                n2 = (this.q << 8) / n2;
                this.o = this.o * n2 >> 8;
                this.p = this.p * n2 >> 8;
                break;
            }
            case 25: 
            case 26: {
                this.k += this.o;
                this.l += this.p;
                n2 = n4 < 5 ? n4 * 12 : 60;
                n2 = this.O == 25 ? this.r + n2 : this.r - n2;
                n = this.k + (i.c(n2) * 160 >> 8);
                n2 = this.l + (i.b(n2) * 160 >> 8);
                int n11 = n - e.a;
                int n12 = n2 - e.b;
                n12 = i.h(n11, n12);
                if (n4 >= 2 && n4 <= 5) {
                    if (e.a == null && n12 <= 196 && e.c <= 72) {
                        e.a(n, n2, 36, false);
                        this.C = 0;
                        this.D = 0;
                        this.E = 0;
                        e.a(this, true);
                    }
                    this.b(n, n2);
                }
                if (n4 > 5) break;
                n12 = this.q;
                this.q -= this.ar / 5;
                if (this.q <= 0) {
                    this.q = 0;
                    this.o = 0;
                    this.p = 0;
                    break;
                }
                n12 = (this.q << 8) / n12;
                this.o = this.o * n12 >> 8;
                this.p = this.p * n12 >> 8;
                break;
            }
            case 23: {
                if (n4 < 1 || this.t > 276 || e.c > 72 || !this.l(2)) break;
                if (g.b != null && g.b != this) {
                    int n13 = this.k - g.b.k;
                    int n14 = this.l - g.b.l;
                    n2 = 0;
                    if (i.h(n13, n14) <= 640) {
                        if (32 != b.a && i.c(this.r) * i.c(g.b.r) + i.b(this.r) * i.b(g.b.r) > 0 && g.a[g.l][12] > 0 && i.c(0, g.a[g.l][12]) == 0) {
                            g.a(this, this.k, this.l, 0);
                        }
                        g.b.a(38, 10, 18);
                    }
                }
                this.C = i.c(this.r) * 113 >> 8;
                this.D = i.b(this.r) * 113 >> 8;
                if (this.a == 0 && i.c(this.r) < 0 || this.a == 1 && i.c(this.r) > 0) {
                    this.C = -this.C;
                    this.D = -this.D;
                }
                this.E = 0;
                e.a(this, true);
                ab = b.q;
                break;
            }
            case 27: {
                if (n4 != 3) break;
                this.B |= 8;
                e.a(this, false);
                break;
            }
            case 11: {
                if (n4 != 14 || e.a != this) break;
                e.a(this, true);
                break;
            }
            case 12: {
                if (n4 != 13 || e.a != this) break;
                e.a(this, false);
                break;
            }
            case 28: {
                if (e.c < 268 && this.t < 240) {
                    e.a = this;
                    e.h = 0;
                    e.i = 0;
                    e.j = 0;
                }
                if (!bl) break;
                if (e.a != this) {
                    this.an = 32;
                    break;
                }
                this.an = 35;
                break;
            }
            case 31: {
                if (n4 == 2) {
                    if (e.c <= 277 || e.c >= 674 || this.t >= 240) break;
                    e.a(this);
                    break;
                }
                if (!bl) break;
                if (e.a != this) {
                    this.an = 32;
                    break;
                }
                this.an = 35;
                break;
            }
            case 32: {
                if (n4 == 6) {
                    if (e.c <= 418 || e.c >= 687 || this.t >= 240) break;
                    e.a(this);
                    break;
                }
                if (!bl) break;
                if (e.a != this) {
                    this.an = 32;
                    break;
                }
                this.an = 35;
                break;
            }
            case 33: 
            case 34: 
            case 35: 
            case 36: {
                this.B |= 8;
                int n15 = i.c(this.ac);
                int n16 = i.b(this.ac);
                n2 = n15 >= 0 ? n15 : -n15;
                n2 = n16 >= 0 ? (n16 < n2 >> 1 ? 2 : 3) : (n16 > -(n2 >> 1) ? 2 : 1);
                --n2;
                n2 = this.O == 34 || this.O == 33 ? 0 + n2 * 20 + n4 : 60 + (n2 << 4) + n4;
                n2 = (g.b[n2] * this.ad >> 8) * g.d[this.a][17] >> 8;
                this.k += n2 * n15 >> 8;
                this.l += n2 * n16 >> 8;
                if (i.c(this.r) * e.h + i.b(this.r) * e.i < 0 && g.a != this) {
                    n16 = n4;
                    c c2 = this;
                    Object var6_22 = null;
                    n2 = c2.a.a;
                    n = 0;
                    int n17 = c2.am == 0 ? c2.am : (c2.am < 4 ? c2.am - 1 : c2.am - 2);
                    Object var9_25 = null;
                    if (c2.a.c >> 1 == 59) {
                        n = 288 + n17 * 60 + n2 * 6;
                    } else if (c2.a.c >> 1 == 58) {
                        n = 108 + n17 * 60 + n2 * 6;
                    } else if (c2.a.c >> 1 == 60) {
                        n = 612 + n17 * 48 + n2 * 6;
                    } else if (c2.a.c >> 1 == 57) {
                        n = 468 + n17 * 48 + n2 * 6;
                    }
                    n2 = n + 3;
                    n17 = g.b[n2];
                    int n18 = g.b[n2 + 1];
                    n2 = g.b[n2 + 2];
                    int n19 = g.b[n];
                    int n20 = g.b[n + 1];
                    n = g.b[n + 2];
                    if (c2.a == 1) {
                        n17 = -n17;
                        n19 = -n19;
                    }
                    n2 = (n2 << 16) / 4197;
                    n18 = c2.l + (n18 * -37744 << 8) / (n18 * 208 + 77482682 >> 8);
                    n17 = c2.k + n17 * (n18 * 208 - -9662464) / 520018;
                    n = (n << 16) / 4197;
                    n20 = c2.l + (n20 * -37744 << 8) / (n20 * 208 + 77482682 >> 8);
                    n19 = c2.k + n19 * (n20 * 208 - -9662464) / 520018;
                    e.e = n17 + n19 >> 1;
                    e.f = n18 + n20 >> 1;
                    e.g = n2 + n >> 1;
                    if ((e.a - n19) * (n17 - n19) + (e.b - n20) * (n18 - n20) + (e.c - n) * (n2 - n) > 0 && (e.a - n17) * (n19 - n17) + (e.b - n18) * (n20 - n18) + (e.c - n2) * (n - n2) > 0 && i.a(n19, n20, n, n17, n18, n2, e.a, e.b, e.c, g.d[c2.a][16])) {
                        if ((c2.O == 34 || c2.O == 33) && n16 < 11 || i.b(e.h, e.i, e.j) > 256) {
                            n16 = n17 - n19;
                            n2 = n18 - n20;
                            n = i.h(e.h, e.i);
                            n16 = i.e(n16, n2);
                            n16 = (c2.a.c >> 1 == 59 || c2.a.c >> 1 == 60) ^ c2.a == 1 ? (n16 -= 32) : (n16 += 32);
                            e.h = i.c(n16) * (n >> 1) >> 8;
                            e.i = i.b(n16) * (n >> 1) >> 8;
                            g.a(c2);
                            g.a[c2.a] = false;
                        } else {
                            e.a = c2;
                            e.h = 0;
                            e.i = 0;
                            e.j = 0;
                            e.a = e.e;
                            e.b = e.f;
                            e.c = e.g;
                        }
                    }
                }
                if (!bl) break;
                if (e.a != this || g.y != 0) {
                    this.a(38, 30, 33);
                    return;
                }
                this.a(38, 30, 35);
                return;
            }
            case 29: {
                if (e.a != this && n4 >= 2 && e.c > 12 && e.c < 533 && this.t < 240) {
                    e.a = this;
                    e.h = 0;
                    e.i = 0;
                    e.j = 0;
                }
                if (!bl) break;
                if (e.a != this) {
                    this.an = 32;
                    break;
                }
                this.an = 35;
                break;
            }
            case 13: {
                int n21 = g.b.length;
                while (n21-- > 0) {
                    c c3 = g.b[n21];
                    if (c3 == this || (c3.j & 1) != 0 || c3.H == 38 && (c3.O == 14 || c3.O == 10) || i.h(n2 = this.k - c3.k, n = this.l - c3.l) >= 480) continue;
                    if (c3.a != this.a) {
                        if (e.a == this || c3.H != 38 || c3.O != 21 || 32 == b.a) {
                            c3.a(38, 10, 18);
                            continue;
                        }
                        g.a(this, this.k, this.l, 1);
                        c3.a(38, 14, 18);
                        continue;
                    }
                    c3.a(38, 10, 18);
                }
                this.B |= 8;
                if (this.t < 480 && e.c < 140) {
                    e.a = this;
                    e.h = 0;
                    e.i = 0;
                    e.j = 0;
                }
                if (!bl) break;
                if (e.a != this) {
                    this.a(38, 30, 32);
                    return;
                }
                this.a(38, 30, 35);
                return;
            }
        }
        if (this.O <= 13) {
            short s = a[this.O][n4][0];
            n3 = a[this.O][n4][1];
            n2 = i.c(this.r);
            n = i.b(this.r);
            this.k += n2 * s - n * n3 >> 8;
            this.l += n * s + n2 * n3 >> 8;
            boolean bl4 = bl = n4 == a[this.O].length - 1;
        }
        if (bl2 && g.c[this.a] == this) {
            c.c(this.a);
        }
        if (bl) {
            this.a(this.an, true);
            return;
        }
    }

    private final void L() {
        switch (this.O) {
            case 0: 
            case 1: 
            case 2: 
            case 3: {
                this.r = i.e(this.o, this.p);
                break;
            }
            case 6: 
            case 8: {
                this.r = i.e(this.C, this.D);
                this.o = 0;
                this.p = 0;
                this.q = 0;
                break;
            }
            case 18: {
                this.o = 0;
                this.p = 0;
                this.q = 0;
                break;
            }
            case 20: {
                this.r = i.c(this.r) >= 0 ? 128 : 0;
                this.o = 0;
                this.p = 0;
                this.q = 0;
                break;
            }
            case 21: {
                this.r = i.e(this.o, this.p);
                if (g.b != this) break;
                if (g.c[this.a] == this) {
                    this.a(2, true);
                    break;
                }
                this.a(15, true);
                break;
            }
            case 10: 
            case 14: 
            case 23: 
            case 28: 
            case 29: 
            case 30: {
                this.o = 0;
                this.p = 0;
                this.q = 0;
                break;
            }
            case 25: {
                this.r = i.e(-i.b(this.r), i.c(this.r));
                break;
            }
            case 26: {
                this.r = i.e(i.b(this.r), -i.c(this.r));
            }
        }
        this.O = -1;
    }

    public final void a(int n, int n2, int n3) {
        if (this.H == 38 && n2 == this.O) {
            return;
        }
        switch (n2) {
            case 0: {
                if (!this.a.a(6, 0)) {
                    this.r = i.e(this.o, this.p);
                    return;
                }
                this.a.a(1, true);
                if ((this.B & 4) == 0) break;
                this.j(17);
                e.a = this;
                e.c = 36;
                ab = b.q;
                break;
            }
            case 1: {
                if (!this.a.a(8, 0)) {
                    this.r = i.e(this.o, this.p);
                    return;
                }
                this.a.a(1, true);
                if ((this.B & 4) == 0) break;
                e.a = this;
                e.c = 36;
                ab = b.q;
                break;
            }
            case 2: 
            case 3: {
                n = i.c(this.r) < 0 ^ n2 == 2 ? 29 : 30;
                if (!this.a.a(n, 0)) {
                    this.r = i.e(this.o, this.p);
                    return;
                }
                this.a.a(1, true);
                if ((this.B & 4) == 0) break;
                this.j(17);
                e.a = this;
                e.c = 36;
                ab = b.q;
                break;
            }
            case 4: 
            case 5: {
                this.a.a(11, 0);
                this.a.a(1, true);
                break;
            }
            case 6: {
                if (i.c(this.r) * ah > i.b(this.r) * ag ^ i.c(this.r) < 0) {
                    this.a.a(17, 0);
                } else {
                    this.a.a(18, 0);
                }
                this.a.a(1, true);
                break;
            }
            case 7: {
                this.a.a(19, 0);
                this.a.a(1, true);
                break;
            }
            case 8: {
                if (i.c(this.r) * ah > i.b(this.r) * ag ^ i.c(this.r) < 0) {
                    this.a.a(20, 0);
                } else {
                    this.a.a(21, 0);
                }
                this.a.a(1, true);
                break;
            }
            case 16: {
                if (i.c(this.r) >= 0 ^ this.C < 0) {
                    this.a.a(25, 0);
                } else {
                    this.a.a(26, 0);
                }
                this.a.a(1, true);
                break;
            }
            case 17: {
                if (i.c(this.r) >= 0 ^ this.C < 0) {
                    this.a.a(24, 0);
                } else {
                    this.a.a(27, 0);
                }
                this.a.a(1, true);
                break;
            }
            case 18: {
                e.a(4);
                n = e.e - this.k;
                int n4 = e.f - this.l;
                int n5 = i.h(n, n4);
                if (n5 == 0) {
                    this.o = 83 * i.c(this.r) >> 8;
                    this.p = 83 * i.b(this.r) >> 8;
                } else {
                    n5 = 21248 / n5;
                    this.o = n * n5 >> 8;
                    this.p = n4 * n5 >> 8;
                }
                this.q = 83;
                this.a.a(28, 0);
                this.a.a(1, true);
                break;
            }
            case 19: {
                this.a.a(35, 0);
                this.a.a(1, true);
                break;
            }
            case 20: {
                this.a.a(36, 0);
                this.a.a(1, true);
                break;
            }
            case 21: {
                int n6;
                this.a.a(37, 0);
                n = i.c(this.r);
                int n7 = i.b(this.r);
                c c2 = null;
                int n8 = 0x7FFFFF;
                int n9 = n6 + 11;
                for (n6 = 11 - this.b; n6 != n9; ++n6) {
                    c c3 = g.b[n6];
                    int n10 = c3.k - this.k;
                    int n11 = c3.l - this.l;
                    if (n * n10 + n7 * n11 <= 0) continue;
                    n10 = i.h(n10, n11);
                    if (c2 != null && n10 >= n8) continue;
                    c2 = c3;
                    n8 = n10;
                }
                boolean bl = c2 == null ? this.l < 0 : (c2.k - this.k) * -n7 + (c2.l - this.l) * n < 0;
                if (bl ^ i.c(this.r) < 0) {
                    this.a.a(37, 0);
                } else {
                    this.a.a(38, 0);
                }
                this.a.a(1, true);
                break;
            }
            case 15: {
                this.a.a(9, 0);
                this.a.a(1, true);
                break;
            }
            case 9: {
                this.a.a(10, 0);
                this.a.a(1, true);
                break;
            }
            case 24: {
                this.a.a(12, 0);
                this.a.a(1, true);
                if (this.q > 83) {
                    this.q = 83;
                }
                this.q = this.ar = 111 + (this.q * 385 >> 8);
                this.o = i.c(this.r) * this.q >> 8;
                this.p = i.b(this.r) * this.q >> 8;
                ab = b.q;
                break;
            }
            case 25: 
            case 26: {
                if (this.q > 83) {
                    this.q = 83;
                }
                this.q = this.ar = 111 + (this.q * 385 >> 8);
                this.o = i.c(this.r) * this.q >> 8;
                this.p = i.b(this.r) * this.q >> 8;
                if (n2 == 25 ^ i.c(this.r) < 0) {
                    this.a.a(15, 0);
                } else {
                    this.a.a(16, 0);
                }
                this.a.a(1, true);
                ab = b.q;
                break;
            }
            case 22: {
                if (!this.a.a(34, 0)) {
                    return;
                }
                this.a.a(0, true);
                break;
            }
            case 23: {
                this.a.a(33, 0);
                this.a.a(1, true);
                if (this.q == 0 || this.t < 240) break;
                int n12 = 46080 / this.q;
                this.k += this.o * n12 >> 8;
                this.l += this.p * n12 >> 8;
                this.l();
                break;
            }
            case 10: {
                if (!this.a.a(13, 0)) {
                    return;
                }
                this.a.a(2, true);
                break;
            }
            case 14: {
                if (!this.a.a(14, 0)) {
                    return;
                }
                this.a.a(2, true);
                if (this.q < 33) {
                    this.q = 33;
                } else if (this.q > 83) {
                    this.q = 83;
                }
                this.q = this.q * 18 / 18;
                this.o = i.c(this.r) * this.q >> 8;
                this.p = i.b(this.r) * this.q >> 8;
                break;
            }
            case 27: {
                this.a.a(23, 0);
                this.a.a(1, true);
                break;
            }
            case 28: {
                this.a.a(48, 0);
                this.a.a(1, true);
                break;
            }
            case 29: {
                this.a.a(49, 0);
                this.a.a(1, true);
                break;
            }
            case 12: {
                this.a.a(51, 0);
                this.a.a(1, true);
                break;
            }
            case 11: {
                this.a.a(50, 0);
                this.a.a(1, true);
                break;
            }
            case 31: {
                this.a.a(54, 0);
                this.a.a(1, true);
                break;
            }
            case 32: {
                this.a.a(55, 0);
                this.a.a(1, true);
                break;
            }
            case 30: {
                if ((this.j & 1) == 0) {
                    this.a.a(32, 0);
                    this.a.a(2, true);
                    break;
                }
                this.a.a(56, 0);
                this.a.a(1, true);
                if (e.a != this) break;
                e.c = 218;
                break;
            }
            case 34: {
                this.a.a(59, 0);
                this.a.a(1, true);
                break;
            }
            case 33: {
                this.a.a(58, 0);
                this.a.a(1, true);
                break;
            }
            case 35: {
                this.a.a(60, 0);
                this.a.a(1, true);
                break;
            }
            case 36: {
                this.a.a(57, 0);
                this.a.a(1, true);
                break;
            }
            case 13: {
                this.a.a(61, 0);
                this.a.a(1, true);
                break;
            }
            default: {
                return;
            }
        }
        if (this.H == 38) {
            this.L();
        }
        this.I = 38;
        this.O = n2;
        if (n3 != 38) {
            this.an = n3;
        } else if (this.H != 38) {
            this.an = this.H;
        }
        this.K();
    }

    private final void l(int n) {
        this.as = n;
    }

    public final void e(int n) {
        this.at = n;
    }

    public static final void d(int n, int n2) {
        c.f[n2] = n;
    }

    public final void h() {
        this.aw = 2;
    }

    private final void a(c c2) {
        if (c2 != null && c2 != this) {
            this.g = c2;
            this.aw = 1;
        }
    }

    private final void f(int n, int n2) {
        this.au = n;
        this.av = n2;
        this.aw = 4;
    }

    private final void g(int n, int n2) {
        int n3 = i.c(this.r) * n2 - i.b(this.r) * n;
        int n4 = this.r;
        n4 = n3 > 0 ? (n4 += 16) : (n4 -= 16);
        n = i.c(n4) * n2 - i.b(n4) * n;
        if (n3 > 0 && (n > 0 || -n < n3) || n3 <= 0 && (n < 0 || n < -n3)) {
            this.r = n4;
        }
    }

    private final void M() {
        if (this.aw == 1) {
            this.g(this.g.k - this.k, this.g.l - this.l);
            return;
        }
        if (this.aw == 4) {
            this.g(this.au - this.k, this.av - this.l);
            return;
        }
        this.g(this.Z, this.aa);
    }

    private final void m(int n) {
        this.ax = n;
    }

    public static final void f(int n) {
        ay = n;
    }

    private final void a(int n, int n2, boolean bl, boolean bl2) {
        this.az = n;
        this.aA = n2;
        this.h = bl;
        this.i = bl2;
        this.aB = 0x7FFFFF;
    }

    private final void b(int n, boolean bl) {
        g.d(n);
        this.az = g.s;
        this.aA = bl ? g.t : this.w;
        this.h = true;
        this.i = true;
        this.aB = 0x7FFFFF;
    }

    public static final void i() {
        int n = 22;
        while (n-- > 0) {
            c c2 = g.b[n];
            g.b[n].aD = 0;
            c2.aE = 0;
            c2.aF = 0;
            c2.aG = 0;
            if (c2.aC < 0) {
                c2.aC = 0;
                continue;
            }
            if (c2.aC > 0) {
                --c2.aC;
                continue;
            }
            c2.aC = 2;
        }
        n = ((f[0] | f[1]) & 4) != 0 ? 1 : 0;
        int n2 = 22;
        while (n2-- > 1) {
            c c3 = g.b[n2];
            if (c3.a) continue;
            int n3 = c3.H == 0 || c3.H == 13 ? 1 : 0;
            for (int j = 0; j < n2; ++j) {
                int n4;
                int n5;
                int n6;
                int n7;
                int n8;
                c c4 = g.b[j];
                if (c4.a || c3.aC > 0 && c4.aC > 0 || (n8 = i.h(n7 = c4.k - c3.k, n6 = c4.l - c3.l)) == 0) continue;
                if (n8 <= 1600) {
                    c3.aC = -1;
                    c4.aC = -1;
                    if (n8 <= 400) {
                        n5 = 14208 / n8;
                        n4 = n7 * n5 >> 8;
                        n5 = n6 * n5 >> 8;
                        c3.aD -= n4;
                        c3.aE -= n5;
                        c4.aD += n4;
                        c4.aE += n5;
                    }
                }
                if (c3.a != c4.a) {
                    if (n == 0 && ((c3.as | c4.as) & 4) == 0 || (n5 = n8 <= 1024 ? 21248 / n8 : 84992 / (n8 * n8 >> 8)) == 0) continue;
                    n4 = n7 * n5 >> 8;
                    n5 = n6 * n5 >> 8;
                    c3.aF -= n4;
                    c3.aG -= n5;
                    c4.aF += n4;
                    c4.aG += n5;
                    c3.aC = -1;
                    c4.aC = -1;
                    continue;
                }
                if (n8 > 2048 || ((c3.j | c4.j) & 1) != 0) continue;
                int n9 = n5 = c4.H == 0 || c4.H == 13 ? 1 : 0;
                if ((n3 ^ n5) == 0) continue;
                n4 = 28416 / n8;
                n5 = n7 * n4 >> 8;
                n7 = n6 * n4 >> 8;
                if (n3 != 0) {
                    c4.aD += n5;
                    c4.aE += n7;
                } else {
                    c3.aD -= n5;
                    c3.aE -= n7;
                }
                c3.aC = -1;
                c4.aC = -1;
            }
        }
    }

    public static final void g(int n) {
        int n2;
        int n3;
        int n4;
        if (n == 0) {
            n4 = 0;
            g.b[0].v = -12032;
        } else {
            n4 = 11;
            g.b[11].v = 12032;
        }
        g.b[n4].w = 0;
        g.b[n4].j = 1;
        int n5 = n4 << 1;
        c.b[n5++] = -47;
        c.b[n5++] = 0;
        int n6 = b.a[n][2];
        int n7 = 0;
        n7 = b.a(n6) << 5;
        int n8 = b.h[n7 + 27] - b.h[n7];
        int n9 = 0x7FFFFF;
        int n10 = -8388607;
        int n11 = 0x7FFFFF;
        int n12 = -8388607;
        for (n3 = 1; n3 < 11; ++n3) {
            n2 = b.h[n7++] * 40 / n8;
            int n13 = b.h[n7++] * 68 / 254;
            g.b[n3 + n4].j = 1 << b.h[n7++];
            if (n == 1 ^ g.b) {
                n13 = -n13;
            }
            if (n10 < n2) {
                n10 = n2;
            } else if (n9 > n2) {
                n9 = n2;
            }
            if (n12 < n13) {
                n12 = n13;
            } else if (n11 > n13) {
                n11 = n13;
            }
            c.b[n5++] = (byte)n2;
            c.b[n5++] = (byte)n13;
        }
        c.a[n][0] = n10 - n9;
        c.a[n][1] = n9;
        c.a[n][2] = n12 - n11;
        c.a[n][3] = n11;
        n3 = (b.h[n7] & 0xFF) << 8 | b.h[n7 + 1] & 0xFF;
        n2 = b.a[n3];
        byte[] byArray = new byte[n2];
        int[] nArray = new int[n2];
        for (n7 = 0; n7 < n2; ++n7) {
            n8 = b.a[++n3];
            n9 = n4 + (n8 & 0xF);
            n10 = n4 + ((n8 & 0xF0) >> 4);
            n11 = b[n10 << 1] - b[n9 << 1] << 8;
            n9 = b[(n10 << 1) + 1] - b[(n9 << 1) + 1] << 8;
            byArray[n7] = n8;
            nArray[n7] = i.h(n11, n9);
        }
        c.a[n] = byArray;
        c.b[n] = nArray;
        c.a[n] = n6;
    }

    public static final void j() {
        int n = 1;
        int n2 = g.b.length;
        while (n2-- > 0) {
            c.b[n] = -b[n];
            c c2 = g.b[n2];
            if ((c2.j & 1) != 0) {
                c2.w = -c2.w;
            }
            n += 2;
        }
        c.a[0][3] = -(a[0][2] + a[0][3]);
        c.a[1][3] = -(a[1][2] + a[1][3]);
    }

    public static final void a(int n, int n2, int n3, int n4, int n5) {
        int n6;
        Object object = a[n];
        if (n == 0) {
            n6 = (n3 - n2) / object[0];
            n2 -= n6 * object[1];
        } else {
            n6 = (n2 - n3) / object[0];
            n2 = n3 - n6 * object[1];
        }
        n3 = (n5 - n4) / object[2];
        n4 -= n3 * object[3];
        n = n == 0 ? 0 : 11;
        n5 = n + 11;
        while (n5-- > n) {
            c c2 = g.b[n5];
            object = c2;
            if ((c2.j & 1) != 0) continue;
            int n7 = n + object.c << 1;
            object.v = n2 + b[n7] * n6;
            object.w = n4 + b[n7 + 1] * n3;
        }
    }

    public static final void k() {
        int n = g.b.length;
        while (n-- > 0) {
            c c2 = g.b[n];
            if (c2.a) continue;
            c2.k = c2.v;
            c2.l = c2.w;
            c2.k += i.c(0, 128) - 64;
            c2.l += i.c(0, 128) - 64;
            c2.o = 0;
            c2.p = 0;
            c2.r = i.e(e.a - c2.k, e.b - c2.l);
        }
    }

    public static final void h(int n) {
        Object object;
        int n2 = n == 0 ? 0 : 11;
        int n3 = n2 + 11;
        while (n3-- > n2) {
            object = g.b[n3];
            g.b[n3].aH = 0;
            ((c)object).aI = 0;
        }
        byte[] byArray = a[n];
        object = b[n];
        n = byArray.length;
        while (n-- > 0) {
            int n4;
            int n5;
            int n6;
            c c2 = g.b[n2 + (byArray[n] & 0xF)];
            c c3 = g.b[n2 + ((byArray[n] & 0xF0) >> 4)];
            if (c2.a || c3.a || (n6 = i.h(n5 = c3.k - c2.k, n4 = c3.l - c2.l)) == 0) continue;
            int n7 = c3.o - c2.o;
            int n8 = c3.p - c2.p;
            n7 = (32 * ((n7 * n5 + n8 * n4) / n6) + 192 * (n6 - object[n])) / n6;
            n5 = n7 * n5;
            n4 = n7 * n4;
            c2.aH += n5;
            c2.aI += n4;
            c3.aH -= n5;
            c3.aI -= n4;
        }
    }

    public static final void b(int n, int n2, int n3, int n4, int n5) {
        aJ = n5 == 0 ? (aJ |= 0x7FF) : (aJ |= 0x3FF800);
        c.d[n5][0] = n;
        c.d[n5][1] = n2;
        n = n3 - n;
        n2 = n4 - n2;
        n3 = i.h(n, n2);
        c.d[n5][2] = (n << 8) / n3;
        c.d[n5][3] = (n2 << 8) / n3;
    }

    public static final void e(int n, int n2) {
        aK = n2 == 0 ? (aK |= 0x7FF) : (aK |= 0x3FF800);
        c.g[n2] = n;
    }

    /*
     * Unable to fully structure code
     */
    private final void N() {
        block108: {
            block110: {
                block111: {
                    block109: {
                        var1_1 = (this.B & 4) != 0 ? 1 : 0;
                        var2_2 = this.o;
                        var3_5 = this.p;
                        this.o = 0;
                        this.p = 0;
                        var4_6 = (this.as | c.f[this.a]) & ~this.at;
                        if ((var4_6 & 1) == 0) break block108;
                        var5_7 = this;
                        if (var5_7.ax == 0) break block108;
                        if (var5_7.h) {
                            var6_10 = var5_7.az - var5_7.k;
                            var7_11 = var5_7.aA - var5_7.l;
                        } else {
                            var6_10 = var5_7.az;
                            var7_11 = var5_7.aA;
                        }
                        var5_7.aB = i.h(var6_10, var7_11);
                        if (var5_7.h) break block109;
                        if (var5_7.aB == 0) break block108;
                        var8_12 = (var5_7.ax << 8) / var5_7.aB;
                        break block110;
                    }
                    if (var5_7.i) break block111;
                    if (var5_7.aB < var5_7.ax) break block108;
                    var8_12 = (var5_7.ax << 8) / var5_7.aB;
                    break block110;
                }
                if (var5_7.aB < 33) break block108;
                var8_12 = var5_7.aB * 28;
                var8_12 = var8_12 > var5_7.ax * var5_7.ax ? (var5_7.ax << 8) / var5_7.aB : (i.e(var8_12) << 8) / var5_7.aB;
            }
            var5_7.o += var8_12 * var6_10 >> 8;
            var5_7.p += var8_12 * var7_11 >> 8;
        }
        if ((var4_6 & 2) != 0) {
            var5_7 = this;
            var5_7.o += var5_7.aD;
            var5_7.p += var5_7.aE;
        }
        if ((var4_6 & 4) != 0) {
            var5_7 = this;
            var5_7.o += var5_7.aF;
            var5_7.p += var5_7.aG;
        }
        if ((var4_6 & 8) != 0) {
            var5_7 = this;
            var6_10 = i.h(var5_7.aH, var5_7.aI);
            if (var6_10 > 21248) {
                var6_10 = 0x530000 / var6_10;
                var5_7.o += var5_7.aH * var6_10 >> 16;
                var5_7.p += var5_7.aI * var6_10 >> 16;
            } else {
                var5_7.o += var5_7.aH >> 8;
                var5_7.p += var5_7.aI >> 8;
            }
        }
        if ((var4_6 & 16) == 0) ** GOTO lbl-1000
        var5_7 = this;
        var6_10 = var5_7.k - c.d[var5_7.a][0];
        var7_11 = var5_7.l - c.d[var5_7.a][1];
        var8_12 = var6_10 * c.d[var5_7.a][3] - var7_11 * c.d[var5_7.a][2];
        if (var8_12 <= 0) ** GOTO lbl-1000
        var5_7.o -= var8_12 * c.d[var5_7.a][3] >> 8;
        var5_7.p += var8_12 * c.d[var5_7.a][2] >> 8;
        if (var8_12 > 128) {
            v0 = true;
        } else lbl-1000:
        // 2 sources

        {
            v0 = false;
        }
        if (!v0) lbl-1000:
        // 2 sources

        {
            c.aJ &= ~(1 << this.c + this.b);
        } else {
            c.aJ |= 1 << this.c + this.b;
        }
        if ((var4_6 & 32) == 0) ** GOTO lbl-1000
        var5_7 = this;
        if (var5_7.t >= c.g[var5_7.a] || var5_7.t == 0) {
            v1 = false;
        } else {
            var6_10 = (c.g[var5_7.a] - var5_7.t << 8) / var5_7.t;
            var5_7.o -= var6_10 * var5_7.Z >> 8;
            var5_7.p -= var6_10 * var5_7.aa >> 8;
            v1 = var5_7.t < c.g[var5_7.a] - 128;
        }
        if (!v1) lbl-1000:
        // 2 sources

        {
            c.aK &= ~(1 << this.c + this.b);
        } else {
            c.aK |= 1 << this.c + this.b;
        }
        if ((var4_6 & 64) == 0) ** GOTO lbl-1000
        var5_7 = this;
        var6_10 = 0;
        if (var5_7.k < -13440) {
            var5_7.o = i.a(-13440 - var5_7.k, var5_7.o);
            var6_10 = var5_7.k < -13568 ? 1 : 0;
        } else if (var5_7.k > 13440) {
            var5_7.o = i.b(13440 - var5_7.k, var5_7.o);
            v2 = var6_10 = var5_7.k > 13568 ? 1 : 0;
        }
        if (var5_7.l < -8704) {
            var5_7.p = i.a(-8704 - var5_7.l, var5_7.p);
            var6_10 |= var5_7.l < -8832 ? 1 : 0;
        } else if (var5_7.l > 8704) {
            var5_7.p = i.b(8704 - var5_7.l, var5_7.p);
            var6_10 |= var5_7.l > 8832 ? 1 : 0;
        }
        if (var6_10 == 0) lbl-1000:
        // 2 sources

        {
            c.aL &= ~(1 << this.c + this.b);
        } else {
            c.aL |= 1 << this.c + this.b;
        }
        if (var1_1 == 0) {
            var4_6 = i.h(var2_2 = this.o - var2_2, var3_5 = this.p - var3_5);
            if (var4_6 > 14) {
                var5_8 = (var4_6 - 14 << 8) / var4_6;
                this.o -= var2_2 * var5_8 >> 8;
                this.p -= var3_5 * var5_8 >> 8;
            }
        } else {
            this.o -= this.o >> 2;
            this.p -= this.p >> 2;
        }
        this.q = i.h(this.o, this.p);
        if (this.q != 0) {
            var2_2 = 138 * (48 + (1 + this.a[4])) >> 6;
            if (var2_2 > this.q) {
                var2_2 = this.q;
            }
            if (var2_2 > c.ay) {
                var2_2 = c.ay;
            }
            var2_2 = var2_2 * (768 + (this.F >> 8)) >> 10;
            var3_5 = (var2_2 << 8) / this.q;
            this.o = this.o * var3_5 >> 8;
            this.p = this.p * var3_5 >> 8;
            this.q = var2_2;
        }
        if (this.q > 83) {
            this.j(-20);
        } else if (this.q < 33) {
            this.j(4);
        }
        if (this.q == 0) {
            if (this.H == 5 || this.H == 25) {
                this.a.a(22, 0);
                this.a.a(0, true);
            } else if (this.H == 35 || this.H == 10) {
                this.a.a(47, 0);
                this.a.a(0, true);
            } else if (this.H == 37) {
                if (g.v == 16) {
                    var2_2 = this.a == (g.d & 3) ? 1 : 0;
                } else {
                    v3 = g.c != 4 && g.c != 5 ? (this.a == 0 ? 1 : 0) ^ ((g.y & 4) != 0 ? 1 : 0) : (var2_2 = this.a == g.i && (g.y & 12) != 0 ? 1 : 0);
                }
                if (var2_2 != 0) {
                    var2_3 = null;
                    if (this.a.c >> 1 == 40) {
                        return;
                    }
                    if (this.a.c >> 1 != 39) {
                        var3_5 = (int)this.a.a(39, 0);
                        this.a.a(1, true);
                    } else {
                        var3_5 = 1;
                    }
                } else {
                    var2_4 = null;
                    if (this.a.c >> 1 != 45 && this.a.c >> 1 != 46) {
                        var3_5 = g.v == 16 && i.c(0, 2) == 0 ? (int)this.a.a(46, 0) : (int)this.a.a(45, 0);
                        this.a.a(1, true);
                    } else {
                        var3_5 = 1;
                    }
                }
                if (var3_5 == 0) {
                    this.a.a(0, 0);
                }
            } else if (var1_1 != 0 && i.h(e.h, e.i) < 28 && this.a.a(31, 1)) {
                this.a.a(0, false);
                e.a = this;
                e.h = 0;
                e.i = 0;
                e.j = 0;
                e.c = 36;
            } else if (this.t < 2560) {
                this.a.a(1, 1);
                this.a.a(0, false);
            } else {
                this.a.a(0, 1);
                this.a.a(0, false);
            }
            this.M();
            return;
        }
        var2_2 = i.c(this.r) * this.o + i.b(this.r) * this.p;
        if (var2_2 >= (var3_5 = c.X * this.q)) {
            if ((this.j & 1) != 0) {
                if (g.v == 15 || g.v == 14) {
                    var1_1 = 1;
                    var4_6 = 5;
                    var5_9 = 1;
                } else if (this.H == 10 || this.H == 35) {
                    var1_1 = 1;
                    var4_6 = 53;
                    var5_9 = 1;
                } else if (this.a.c >> 1 != 3 && this.q >= 37 || this.a.c >> 1 == 3 && this.q >= 28) {
                    var1_1 = 1;
                    var4_6 = 3;
                    var5_9 = 1;
                } else if (this.a.c >> 1 != 2 && this.q >= 15 || this.a.c >> 1 == 2) {
                    var1_1 = 1;
                    var4_6 = 2;
                    var5_9 = 1;
                } else {
                    var1_1 = 0;
                    var4_6 = 1;
                    var5_9 = 1;
                }
                if (this.H == 12) {
                    this.g(this.o, this.p);
                } else {
                    this.M();
                }
            } else if (this.H == 37 && (this.a == (g.d & 3) || this.a == 0 ^ (g.y & 4) != 0)) {
                if (this.K == 1 && this.aB < 1280 && (c.c == null || c.c == this || c.c.at == -1)) {
                    var1_1 = 1;
                    var4_6 = 40;
                    var5_9 = 0;
                } else {
                    if (this.a.c >> 1 < 41 || this.a.c >> 1 > 44) {
                        var4_6 = this.K != 5 ? 41 : 43;
                        var1_1 = 1;
                        var5_9 = 0;
                    } else if (this.a.a()) {
                        var1_1 = 1;
                        var4_6 = (this.a.c >> 1) + 1;
                        var5_9 = 1;
                    } else {
                        var1_1 = 1;
                        var4_6 = this.a.c >> 1;
                        var5_9 = 1;
                    }
                    this.g(this.o, this.p);
                }
            } else if (this.a.c >> 1 != 4 && this.q >= 93 || this.a.c >> 1 == 4 && this.q >= 77) {
                var1_1 = 1;
                var4_6 = 4;
                var5_9 = 1;
                this.g(this.o, this.p);
            } else if (this.a.c >> 1 != 3 && this.q >= 37 || this.a.c >> 1 == 3 && this.q >= 28) {
                var1_1 = 1;
                var4_6 = 3;
                var5_9 = 1;
                this.g(this.o, this.p);
            } else if (this.a.c >> 1 != 2 && this.q >= 15 || this.a.c >> 1 == 2) {
                var1_1 = 1;
                var4_6 = 2;
                var5_9 = 1;
                this.M();
            } else {
                var1_1 = 0;
                var4_6 = 1;
                var5_9 = 1;
                this.M();
            }
        } else if (var2_2 > -var3_5) {
            if ((this.j & 1) == 0) {
                if (this.q >= 97 || var1_1 != 0 && this.q >= 72) {
                    if (i.c(this.r) * this.p > i.b(this.r) * this.o) {
                        this.a(38, 2, this.H);
                        return;
                    }
                    this.a(38, 3, this.H);
                    return;
                }
                if (this.q >= 72 || var1_1 != 0) {
                    var1_1 = 1;
                    var4_6 = 3;
                    var5_9 = 1;
                    this.g(this.o, this.p);
                } else {
                    var1_1 = 1;
                    var4_6 = 5;
                    var5_9 = 1;
                    this.M();
                }
            } else if (this.H == 12) {
                var1_1 = 1;
                var4_6 = 3;
                var5_9 = 1;
                this.g(this.o, this.p);
            } else {
                var1_1 = 1;
                var4_6 = 5;
                var5_9 = 1;
                this.M();
            }
        } else if ((this.j & 1) == 0) {
            if (this.q >= 97) {
                this.a(38, 0, this.H);
                return;
            }
            if (var1_1 != 0) {
                this.a(38, 1, this.H);
                return;
            }
            if (this.q >= 72) {
                var1_1 = 1;
                var4_6 = 3;
                var5_9 = 1;
                this.g(this.o, this.p);
            } else {
                var1_1 = 1;
                var4_6 = 7;
                var5_9 = 1;
                this.M();
            }
        } else if (this.H == 35 || this.H == 10) {
            var1_1 = 1;
            var4_6 = 52;
            var5_9 = 1;
            this.M();
        } else {
            var1_1 = 1;
            var4_6 = 7;
            var5_9 = 1;
            this.M();
        }
        this.k += this.o;
        this.l += this.p;
        if (var4_6 != this.a.c >> 1) {
            if (this.a.a(var4_6, var5_9)) {
                this.a.a(var1_1, false);
                return;
            }
            if (var4_6 == 2) {
                this.a.a(3, 1);
                this.a.a(1, false);
                return;
            }
        } else if (var1_1 != this.a.g) {
            this.a.a(var1_1, false);
        }
    }

    static {
        a = new int[2];
        a = new byte[2][];
        b = new int[2][];
        a = new int[2][4];
        b = new int[12];
        d = new int[2];
        e = new int[]{1024, 0, -512, 512, 0, -1024, -512, 512};
        c = new int[]{9, 8, 7, 6, 5, 4, 3, 2, 1, 0, 10};
        c = new int[][]{{16700, 16500, 17400, 16500, 16500, 15000, 17200, 15000, 15800, 11500, 16500, 11500, 14200, 9000, 14700, 8500}, {-650, 16500, 650, 16500, -650, 15250, 650, 15250, -650, 8022, 650, 8022}};
        f = new int[2];
        d = new int[2][4];
        g = new int[2];
    }

    public final void zzPassTarget(int n, int n2) {
        PlayerMenuOrder.receiverName(this, g.e[b.j], g.c[b.j], g.d[b.k], g.c, g.d, this.a, n, n2);
        if (g.d && zPlayer.visible()) {
            zPassTarget.draw(this, g.e[b.j], g.c[b.j], g.d[b.k], g.c, g.d, b.zzCameraGraphics(), g.d, n, n2);
        }
    }
}


/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
import javax.microedition.lcdui.Image;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class e {
    private static int l = 4;
    private static int m = 36 / l;
    public static int a;
    public static int b;
    public static int c;
    public static int d;
    public static int e;
    public static int f;
    public static int g;
    private static int[] a;
    public static int h;
    public static int i;
    public static int j;
    public static c a;
    public static int k;
    private static int n;
    private static int o;
    private static int p;
    private static int q;
    private static int r;
    private static int s;
    private static int t;
    private static boolean a;
    private static byte[] b;
    private static short[] a;
    public static Image a;
    public static byte[] a;
    private static Image b;
    public static d a;

    public static final void a() {
        Object object;
        a = 0;
        b = 0;
        c = 36;
        k = 0;
        h = 0;
        i = 0;
        j = 0;
        a = null;
        a = new int[60];
        d = g.a(a, b);
        g.a(d, (short)32);
        b.a("/u");
        if (b.b[12] == 2) {
            b.a(3054, 164);
            b.b(3218, 15);
            a = Image.createImage((String)"/Ervan/E/bola hujan.png");
        } else {
            a = Image.createImage((String)"/Ervan/E/bola cerah.png");
        }
        a = g.a(3233, 32);
        if (b == null) {
            b = g.a(3265, 20);
            a = g.a(3285, 4);
        }
        b = b.a(3289, 112);
        b.b();
        a = new d(1, b, a);
        e.a.a[0] = object = a;
        object = a;
        e.a.a[0] = (byte[])object;
        a.a(0, true);
        a.a(0, 1);
    }

    public static final void b() {
        a = null;
        a = null;
        b = null;
        a = null;
        b = null;
        a = null;
        a = null;
        a = null;
    }

    public static final void a(int n, int n2, int n3, boolean bl) {
        a = null;
        a = n;
        b = n2;
        c = n3;
        h = 0;
        i = 0;
        j = 0;
        k = e.a(a, b, c, false);
        if (bl) {
            g.b = null;
            g.a = null;
            g.a[0] = false;
            g.a[1] = false;
        }
    }

    public static final void a(c c2, boolean bl) {
        int n;
        int n2;
        if (a != null && a != c2 && (e.a.j & 1) != 0) {
            return;
        }
        h = c2.C;
        i = c2.D;
        j = c2.E;
        e.n = 0;
        o = 0;
        if (c2 != g.c[c2.a] || c > 312) {
            p = 0;
        } else {
            q = h >= 0 ? (i >= 0 ? 1 : 8) : (i >= 0 ? 2 : 4);
            n2 = i.b(8, i.a(0, c2.a[1] - 4));
            if (c2.a.f == 0 ^ g.b) {
                r = -n2 >> 3;
                s = n2 << 2 >> 3;
            } else {
                r = -(n2 << 2) >> 3;
                s = n2 >> 3;
            }
            t = n2 * 7 >> 3;
            p = 7;
        }
        n2 = i.b(h, i, j);
        if (n2 != 0) {
            a = null;
            n = 512 * (49 + c2.a[3]) >> 6;
            if (n2 > n) {
                n = (n << 8) / n2;
                h = h * n >> 8;
                i = i * n >> 8;
                j = j * n >> 8;
            }
            n = 16 - c2.a[1];
            n = i.c(0, (n << 1) + 1) - n;
            if (n2 > 355) {
                n *= 3;
            } else if (n2 > 256 || c > 140) {
                n <<= 1;
            }
            h += c2.D * n >> 7;
            i -= c2.C * n >> 7;
        }
        g.a(c2);
        g.a = c2;
        if (32 == b.a && 38 == c2.H && b.j == c2.a && (8 == g.m && 23 == c2.O || 10 == g.m && 24 <= c2.O && c2.O <= 26) && 0 == g.p) {
            g.p = 1;
            a.a(0, false);
        }
        g.a[c2.a] = false;
        g.f(c2);
        e.a[0] = 0;
        if (bl && n2 >= 355) {
            a.a(7, false);
        }
        if (g.v == 14 || g.v == 15) {
            return;
        }
        if (n2 < 256) {
            return;
        }
        if (c2.a == 0) {
            if (c2.k < 4480) {
                return;
            }
            n = 13440;
        } else {
            if (c2.k > -4480) {
                return;
            }
            n = -13440;
        }
        if (i.b(n, -5161, n, 5161, a, b, h, i)) {
            int n3 = 3 + c2.a;
            g.b[n3] = g.b[n3] + 1;
            if ((e.b(36) & 0xC) != 0) {
                int n4 = 6 + c2.a;
                g.b[n4] = g.b[n4] + 1;
            }
        }
    }

    public static final void a(c c2) {
        if ((c2.j & 1) == 0 || (g.y & 0x30) != 0) {
            return;
        }
        int n = i.b(h, i, j);
        if (n < 327) {
            a = c2;
            h = 0;
            i = 0;
            j = 0;
        } else {
            int n2 = 16;
            int n3 = 192;
            if (n < 355) {
                n2 = 16 - ((355 - n) * -37449 >> 16);
                n3 = 192 - ((355 - n) * 585 >> 8);
            }
            n2 += i.d((j << 8) / n);
            n3 = n * n3 >> 8;
            j = n3 * i.b(n2) >> 8;
            n = (i.e(n3 * n3 - j * j) << 8) / n;
            h = n * h >> 8;
            i = n * i >> 8;
        }
        g.a(c2);
        g.a[c2.a] = false;
        g.f(c2);
    }

    private static final int a(int n, int n2, int n3, boolean n4) {
        int n5;
        boolean bl;
        if (n2 > 8704) {
            return 1;
        }
        if (n2 < -8704) {
            return 2;
        }
        if (n >= 13466) {
            bl = false;
        } else if (n <= -13466) {
            n = -n;
            bl = true;
        } else {
            return 0;
        }
        if (n4 != 0) {
            n4 = 881;
            n5 = 1349;
        } else {
            n4 = 625;
            n5 = 1093;
        }
        if (n3 < n4 && n < 14040 && n2 > -n5 && n2 < n5) {
            if (bl) {
                return 4;
            }
            return 8;
        }
        if (n2 > 0) {
            if (bl) {
                return 80;
            }
            return 96;
        }
        if (bl) {
            return 144;
        }
        return 160;
    }

    public static final int a(int n) {
        int n2;
        int n3;
        int n4;
        int n5;
        int n6;
        int n7;
        int n8;
        if (n < 1 || a != null) {
            e = a;
            f = b;
            g = c;
            return k;
        }
        if (a[0] != b.q) {
            e.a[0] = b.q;
            n8 = 1;
            n7 = h;
            n6 = i;
            n5 = j;
            n4 = a + n7;
            n3 = b + n6;
            n2 = c + n5;
            if (n2 <= 36) {
                n2 = 36;
                n5 = n5 * g.k >> 8;
            }
            if (n2 > 36 || n5 >= 8) {
                int n9;
                int n10;
                int n11 = i.a(n7, n6, n5);
                if (n11 != 0) {
                    n10 = n7 * 5 / n11;
                    n9 = n6 * 5 / n11;
                    n11 = n5 * 5 / n11 + 8;
                } else {
                    n10 = 0;
                    n9 = 0;
                    n11 = 8;
                }
                int n12 = i.e(n5 * n5 + (n11 * (n2 - 36) << 1));
                int n13 = (n5 + n12 << 8) / n11;
                int n14 = a.length - 16;
                while (n8 < n14) {
                    e.a[n8++] = n13;
                    e.a[n8++] = n4;
                    e.a[n8++] = n3;
                    e.a[n8++] = n2;
                    e.a[n8++] = n7;
                    e.a[n8++] = n6;
                    e.a[n8++] = n5;
                    e.a[n8++] = n10;
                    e.a[n8++] = n9;
                    e.a[n8++] = n11;
                    int n15 = n13 * n13 >> 8;
                    n4 += (n7 * n13 >> 8) - (n10 * n15 >> 9);
                    n3 += (n6 * n13 >> 8) - (n9 * n15 >> 9);
                    n7 -= n10 * n13 >> 8;
                    n6 -= n9 * n13 >> 8;
                    if (n2 > 36) {
                        n2 = 36;
                        n5 = n12 * g.k >> 8;
                        n13 = (n5 << 9) / n11;
                    } else {
                        n5 = n5 * g.k >> 8;
                        n13 = n13 * g.k >> 8;
                    }
                    if (n5 < 8) break;
                    n11 = i.a(n7, n6, n5);
                    n10 = n7 * 5 / n11;
                    n9 = n6 * 5 / n11;
                    n11 = n5 * 5 / n11 + 8;
                }
            }
            e.a[n8++] = -1;
            e.a[n8++] = n4;
            e.a[n8++] = n3;
            e.a[n8++] = n7;
            e.a[n8++] = n6;
            e.a[n8] = i.f(n7, n6);
        }
        n = n - 1 << 8;
        n8 = 1;
        while ((n7 = a[n8]) != -1) {
            if (n <= n7) {
                e = a[++n8];
                f = a[++n8];
                g = a[++n8];
                n7 = a[++n8];
                n6 = a[++n8];
                n5 = a[++n8];
                n4 = a[++n8];
                n3 = a[++n8];
                ++n8;
                n8 = a[n8];
                n2 = n * n >> 8;
                return e.a(e += (n7 * n >> 8) - (n4 * n2 >> 9), f += (n6 * n >> 8) - (n3 * n2 >> 9), g += (n5 * n >> 8) - (n8 * n2 >> 9), true);
            }
            n -= n7;
            n8 += 10;
        }
        e = a[++n8];
        f = a[++n8];
        n7 = a[++n8];
        n6 = a[++n8];
        if ((n5 = a[++n8]) != 0) {
            n4 = n * g.j >> 8;
            if (n4 < n5) {
                n7 = n7 * n >> 8;
                n6 = n6 * n >> 8;
                e += n7 - n7 * (n4 >>= 1) / n5;
                f += n6 - n6 * n4 / n5;
            } else {
                e += n7 * n5 / (g.j << 1);
                f += n6 * n5 / (g.j << 1);
            }
        }
        g = 36;
        return e.a(e, f, g, true);
    }

    public static final int b(int n) {
        n = e.a(36);
        if ((n & 0xC3) == 0) {
            return n;
        }
        int n2 = 0;
        int n3 = 36;
        int n4;
        int n5;
        while (((n5 = e.a(n4 = n2 + n3 >> 1)) & 0xC) == 0) {
            if (n2 == n4) {
                return n;
            }
            if (n5 != 0) {
                n3 = n4;
                continue;
            }
            n2 = n4;
        }
        return n5;
    }

    public static final void c() {
        int n;
        int n2;
        if (a != null) {
            if (!e.a.a) {
                g.b = a;
                g.a[e.a.a] = false;
                k = e.a(a, b, c, false);
                return;
            }
            a = null;
        }
        e = a + h;
        f = b + i;
        g = c + j;
        if (f > 8704 || b > 8704) {
            if (i.a(9510, -256, 9510, 304, b, c, f, g) && (i.a(13800, 9510, 8330, 9510, a, b, e, f) || i.a(-13800, 9510, -8330, 9510, a, b, e, f) || b.a == 4 && (i.a(4200, 9510, 2010, 9510, a, b, e, f) || i.a(-4200, 9510, -2010, 9510, a, b, e, f)) || b.a != 4096 && (i.a(4200, 9510, 2450, 9510, a, b, e, f) || i.a(-4200, 9510, -2450, 9510, a, b, e, f)))) {
                f = 19020 - f;
                i = -(i << 7) >> 8;
            }
            if (i.a(9741, -256, 9741, 530, b, c, f, g) && (i.a(7375, 9741, 4720, 9741, a, b, e, f) || i.a(-7375, 9741, -4720, 9741, a, b, e, f))) {
                f = 19482 - f;
                i = -(i << 7) >> 8;
            }
            if (f > 11450) {
                if (f > 13950 || i.a(e) > 2100) {
                    h = 0;
                    i = 0;
                    j = 8;
                } else if (e > 0) {
                    e.g();
                } else {
                    a = -a;
                    e = -e;
                    h = -h;
                    e.g();
                    a = -a;
                    e = -e;
                    h = -h;
                }
            }
            n2 = 1;
        } else if (f < -8704 || b < -8704) {
            if (i.a(-9870, -256, -9870, 304, b, c, f, g) && (b.a != 4096 && i.a(-13340, -9870, 13590, -9870, a, b, e, f) || b.a == 4 && i.a(-11870, -9870, 12715, -9870, a, b, e, f) || b.a == 5 && i.a(-12450, -9870, 11845, -9870, a, b, e, f))) {
                f = -19740 - f;
                i = -(i << 7) >> 8;
            }
            n2 = 2;
        } else {
            n2 = k = 0;
        }
        if (e > 13404 || a > 13404) {
            k |= e.a(false);
        } else if (e < -13404 || a < -13404) {
            a = -a;
            e = -e;
            h = -h;
            k |= e.a(true);
            a = -a;
            e = -e;
            h = -h;
        }
        if (c <= 468 || g <= 468) {
            n = g.b.length;
            while (n-- > 0) {
                int n3;
                int n4;
                int n5;
                int n6;
                int n7;
                int n8;
                int n9;
                long l;
                c c2 = g.b[n];
                if (g.a == c2 && g.b == c2 || c2.a || (l = (long)((n9 = a - (c2.k - c2.o)) * (n8 = h - c2.o) + (n7 = b - (c2.l - c2.p)) * (n6 = i - c2.p) >> 8)) > 0L) continue;
                long l2 = n9 * n9 + n7 * n7 - 25600 >> 8;
                if (l2 <= 0L) {
                    n5 = 0;
                    n4 = g;
                } else {
                    long l3;
                    long l4;
                    long l5 = n8 * n8 + n6 * n6 >> 8;
                    if (l5 == 0L || (l4 = l * l - l5 * l2) < 0L || (l3 = -l - i.a(l4)) > l5) continue;
                    n5 = (int)((l3 << 8) / l5);
                    n4 = c + (n5 * j >> 8);
                }
                if (n4 > 468) continue;
                g.g(c2);
                if (n4 <= 140 || (c2.B & 8) != 0) continue;
                if (n9 * i.c(c2.r) + n7 * i.b(c2.r) >= 0) {
                    if (n4 > 405 || (c2.j & 1) != 0 && (g.a == null || g.a.a != c2.a) && c2.l < 3753 && c2.l > -3753 && (c2.k > 10624 || c2.k < -10624)) continue;
                    n3 = 20;
                    if (i.h(n8, n6) >= 113) {
                        c2.a(38, 22, c2.H);
                    }
                } else {
                    n3 = 80;
                }
                if (l2 <= 0L) {
                    int n10 = i.h(n9, n7);
                    if (n10 != 0) {
                        n10 = 40960 / n10;
                        e = c2.k + (n9 * n10 >> 8);
                        f = c2.l + (n7 * n10 >> 8);
                    } else {
                        e = c2.k + (160 * i.c(c2.r) >> 8);
                        f = c2.l + (160 * i.b(c2.r) >> 8);
                    }
                } else {
                    e = a + (n5 * h >> 8);
                    f = b + (n5 * i >> 8);
                    g = n4;
                }
                h = -(h * n3) >> 8;
                i = -(i * n3) >> 8;
                if (j > 0) {
                    j = j * n3 >> 8;
                }
                g.a(c2);
                g.a[c2.a] = false;
                if ((c2.j & 1) != 0) continue;
                g.a = null;
            }
        }
        if (g > 36) {
            n = i.a(h, i, j -= 8);
            if (n > 5) {
                h -= h * 5 / n;
                i -= i * 5 / n;
                j -= j * 5 / n;
                int n11 = h;
                if ((n11 = i.a(h -= e.n * i * (n -= 5) >> 15, i += e.n * n11 * n >> 15, j -= o * j * n >> 15)) != 0) {
                    h = n * h / n11;
                    i = n * i / n11;
                    j = n * j / n11;
                }
            } else {
                h = 0;
                i = 0;
                j = 0;
            }
        } else {
            p = -10;
            g = 36;
            if ((j = -(j * g.k) >> 8) < 8) {
                j = 0;
            }
            if ((n = i.f(h, i)) > g.j) {
                h -= h * g.j / n;
                i -= i * g.j / n;
            } else {
                h = 0;
                i = 0;
            }
        }
        a = e;
        b = f;
        c = g;
    }

    public static final void d() {
        if (p <= -10) {
            n = 0;
            o = 0;
            return;
        }
        if (--p < 0) {
            return;
        }
        if (g.a == null) {
            p = 0;
            return;
        }
        g.a.c();
        int n = g.a.a;
        int n2 = 4112;
        if (!g.b[n]) {
            n2 = 4240;
        }
        if ((b.c[n] & n2) != 0) {
            ++o;
        }
        switch (q) {
            case 1: {
                if (i.a(c.b[n + 8]) > i.a(c.b[n + 10])) {
                    e.n = c.b[n + 8];
                    break;
                }
                e.n = -c.b[n + 10];
                break;
            }
            case 8: {
                if (i.a(c.b[n + 8]) > i.a(c.b[n + 10])) {
                    e.n = c.b[n + 8];
                    break;
                }
                e.n = c.b[n + 10];
                break;
            }
            case 2: {
                if (i.a(c.b[n + 8]) > i.a(c.b[n + 10])) {
                    e.n = -c.b[n + 8];
                    break;
                }
                e.n = -c.b[n + 10];
                break;
            }
            default: {
                e.n = i.a(c.b[n + 8]) > i.a(c.b[n + 10]) ? -c.b[n + 8] : c.b[n + 10];
            }
        }
        if (e.n < r) {
            e.n = r;
        } else if (e.n > s) {
            e.n = s;
        }
        if (o > t) {
            o = t;
        }
    }

    private static final void f() {
        if (i.a(1093, -256, 1093, 625, b, c, f, g)) {
            if (i.a(13440, 1093, a, b, e, f, 62)) {
                a = true;
                if (i.a(a - 13440) > i.a(b - 1093)) {
                    e = 26880 - e;
                    h = -(h * 100) >> 8;
                } else {
                    f = 2186 - f;
                    i = -(i * 100) >> 8;
                }
                g.a = null;
                a.a(8, false);
            }
            if (i.a(13440, 1093, 14040, 1093, a, b, e, f)) {
                a = true;
                f = 2186 - f;
                if (i < 0) {
                    if (f < 1129) {
                        f = 1129;
                    }
                } else if (i > 0 && f > 1057) {
                    f = 1057;
                }
                i = -(i * 26) >> 8;
            }
        }
    }

    private static final int a(boolean bl) {
        int[] nArray;
        boolean bl2 = false;
        boolean bl3 = false;
        int n = 3;
        do {
            a = false;
            if (i.a(-1093, 625, 1093, 625, b, c, f, g)) {
                if (i.a(13440, 625, a, c, e, g, 62)) {
                    a = true;
                    if (i.a(a - 13440) > i.a(c - 625)) {
                        e = 26880 - e;
                        h = -(h * 100) >> 8;
                    } else {
                        g = 1250 - g;
                        j = -(j * 100) >> 8;
                    }
                    g.a = null;
                    a.a(8, false);
                }
                if (i.a(13440, 625, 14040, 625, a, c, e, g)) {
                    a = true;
                    g = 1250 - g;
                    if (j < 0) {
                        if (g < 661) {
                            g = 661;
                        }
                    } else if (j > 0 && g > 589) {
                        g = 589;
                    }
                    j = -(j * 26) >> 8;
                }
            }
            e.f();
            b = -b;
            f = -f;
            i = -i;
            e.f();
            b = -b;
            f = -f;
            i = -i;
            if (!i.a(14040, -256, 14040, 625, a, c, e, g) || !i.a(14040, -1093, 14040, 1093, a, b, e, f)) continue;
            bl2 = true;
            bl3 = h > 142;
            a = true;
            e = 28080 - e;
            if (h < 0) {
                if (e < 14076) {
                    e = 14076;
                }
            } else if (h > 0 && e > 14004) {
                e = 14004;
            }
            h = -(h * 26) >> 8;
        } while (a && n-- > 0);
        if (i.a(14950, 7130, 14560, -7730, a, b, e, f) && i.a((nArray = i.a(14950, 7130, 14560, -7730, a, b, e, f))[0], 0, nArray[0], 304, a, c, e, g)) {
            e = (nArray[0] << 1) - e;
            h = -(h << 7) >> 8;
        }
        if (e < 13466) {
            return 0;
        }
        if (g < 625 && e < 14040 && f > -1093 && f < 1093) {
            if (bl2) {
                g.b(bl3);
            }
            if (bl) {
                return 4;
            }
            return 8;
        }
        if (f > 0) {
            if (bl) {
                return 80;
            }
            return 96;
        }
        if (bl) {
            return 144;
        }
        return 160;
    }

    private static final void g() {
        int[] nArray;
        if (i.a(2100, 11450, 1560, 13950, a, b, e, f) && i.a((nArray = i.a(2100, 11450, 1560, 13950, a, b, e, f))[0], 0, nArray[0], 550, a, c, e, g)) {
            e = (nArray[0] << 1) - e;
            h = -(h << 8) >> 8;
        }
    }

    public static final boolean a() {
        if (b > 13950 && c < 640 && i.a(a) < 1560) {
            return false;
        }
        return b >= -9470 || b <= -9870 || c * 400 >= 304 * (-9470 - b) || !(b.a == 4 && a > -11870 && a < 12715 || b.a == 5 && a > -12450 && a < 11845) && b.a == 4096;
    }

    public static final void a(int n, int n2) {
        int n3;
        if (!g.a && (n3 = i.g(h, i)) != 0) {
            n3 = i.a(0, 355 / n3 - 1);
            a.a(n3, false);
            a.a();
        }
        a.a(n, n2, 0, true);
    }

    public static final void e() {
        if (b > -9870 && b < -9470) {
            return;
        }
        if (b > 13950 || b > 11450 && i.a(a) > 2100) {
            return;
        }
        g.a(a, b, 0, g.b);
        int n = g.e - (m >> 1);
        int n2 = g.f - 3;
        int n3 = i.b(l * c / 1280, l - 1);
        b.a.drawRegion(b, n3 * m, 0, m, 6, 0, n, n2, 20);
    }
}


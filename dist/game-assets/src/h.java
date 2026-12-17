/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 */
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class h {
    public static final byte[] a = new byte[18];
    private static final int[] a = new int[]{94925, 96773, 98591, 1848, 1818, 2125, 64, 64, 64};
    private static final byte[] b = new byte[]{1, 0, 2, 0, 1};
    private static Image a;
    private static byte[] c;
    private static byte[] d;
    private static Image b;
    private static byte[] e;
    private static byte[] f;
    private static Image c;
    private static byte[] g;
    private static int a;
    private static int b;
    private static int c;
    private static int d;
    private static Image d;
    private static Image e;
    private static Graphics a;
    private static int e;
    private static int f;
    private static int g;
    private static int h;
    private static int zzTerrainWidth;
    private static int zzTerrainHeight;

    public h() {
        b.a("/w");
        b.a(0, 9884);
        System.arraycopy(a, 0, b.a, 44, 18);
        int n = b.b[12];
        if (1 == n) {
            System.arraycopy(b.a(9884, 522), 0, b.a, 62, 522);
        } else if (2 == n) {
            System.arraycopy(b.a(10406, 522), 0, b.a, 62, 522);
        }
        a = b.a(584);
        c = b.a(10928, 4257);
        d = b.a(15185, 4257);
        switch (n) {
            case 0: {
                b = Image.createImage((String)"/Ervan/H/tribuncerah.png");
                e = b.a(44129, 4257);
                f = b.a(56900, 4257);
                break;
            }
            case 1: {
                b = Image.createImage((String)"/Ervan/H/tribunhujan.png");
                e = b.a(48386, 4257);
                f = b.a(61157, 4257);
                break;
            }
            case 2: {
                b = Image.createImage((String)"/Ervan/H/tribunsalju.png");
                e = b.a(44129, 4257);
                f = b.a(56900, 4257);
            }
        }
        if (4 == b.a) {
            c = b.a(72510, 6365);
            g = b.a(86411, 4257);
        } else if (5 == b.a) {
            c = b.a(78875, 3279);
            g = b.a(90668, 4257);
        } else {
            c = Image.createImage((String)"/Ervan/H/papan sponsor1.png");
            g = b.a(82154, 4257);
        }
        byte by = b[b.b[16]];
        int n2 = a[by];
        int n3 = a[by + 3];
        a = a[by + 6];
        b = a - 1;
        a -= 4;
        b.a(n2, n3);
        if (n == 2) {
            b.b(100812, 48);
        } else if (n == 1) {
            b.b(100764, 48);
        } else {
            b.b(100716, 48);
        }
        d = Image.createImage((String)"/Ervan/H/lapangan cerah.png");
        c = 50;
        d = 200;
        b.a();
        e = zCamera.terrainImage();
        a = e.getGraphics();
        e = 0;
        g = 0;
        f = 0;
        h = 0;
    }

    public static final void a(boolean bl) {
        c = null;
        d = null;
        e = null;
        f = null;
        g = null;
        if (bl) {
            a = null;
            b = null;
            c = null;
        }
        d = null;
        e = null;
        a = null;
    }

    public static final void a() {
        if (g.g > 989) {
            g.g = 989;
        } else if (g.g < zCamera.minX()) {
            g.g = zCamera.minX();
        }
        if (g.h > 446) {
            g.h = 446;
            return;
        }
        if (g.h < zCamera.minY()) {
            g.h = zCamera.minY();
        }
    }

    private static final void a(int n, int n2, int n3, int n4) {
        if (n4 < c || n2 >= d) {
            return;
        }
        if (n2 < c) {
            n2 = c;
        }
        if (n4 > d) {
            n4 = d;
        }
        if (n == n3 || n2 == n4) {
            return;
        }
        int n5 = n << 2;
        int n6 = n2 << 2;
        int n7 = n5 % zCamera.tileWidth();
        int n8 = n6 % zCamera.tileHeight();
        n5 -= 989;
        int n9 = (n6 -= 446) * -37744;
        n6 = 302666 + n6 * 208;
        n2 = n4 - n2;
        while (n2-- > 0) {
            n4 = (n9 << 6) / n6;
            int n10 = ((n4 * 208 << 8) - -618397696) / 520018;
            int n11 = n5 * n10 >> 2;
            if ((n4 = n4 >> 3 & b) > a) {
                n4 -= 4;
            }
            int n12 = n7;
            int n13 = n3 - n;
            while (n13-- > 0) {
                if (n11 >= -243712 && n11 < 243712) {
                    int n14 = n11 >> 9 & b;
                    if (n14 > a) {
                        n14 -= 4;
                    }
                    zCamera.region(a, d, n14, n4, 4, 4, 0, n12, n8, 20);
                }
                n11 += n10;
                if ((n12 += 4) < zCamera.tileWidth()) continue;
                n12 -= zCamera.tileWidth();
            }
            n9 -= 150976;
            n6 += 832;
            if ((n8 += 4) < zCamera.tileHeight()) continue;
            n8 -= zCamera.tileHeight();
        }
    }

    private static final void b(int n, int n2, int n3, int n4) {
        if (n == n3 || n2 == n4) {
            return;
        }
        int n5 = (n << 2) / 20;
        int n6 = (n2 << 2) / 20;
        int n7 = n5 * 20 % zCamera.tileWidth();
        int n8 = n6 * 20 % zCamera.tileHeight();
        int n9 = ((n3 << 2) + 19) / 20 - n5;
        int n10 = ((n4 << 2) + 19) / 20 - n6;
        int n11 = (n << 2) % zCamera.tileWidth();
        int n12 = (n2 << 2) % zCamera.tileHeight();
        n = n3 - n << 2;
        n2 = n4 - n2 << 2;
        n3 = n5 + n6 * 99;
        n4 = n10;
        while (n4-- > 0) {
            n5 = n7;
            n6 = n11;
            zCamera.clip(a, n6, n12, n, n2);
            n10 = n9;
            while (n10-- > 0) {
                byte by;
                int n13 = c[n3] & 0xFF;
                if (255 != n13) {
                    zCamera.region(a, a, 0, n13 * 20, 20, 20, d[n3], n5, n8, 20);
                }
                if (255 != (n13 = g[n3] & 0xFF)) {
                    zCamera.region(a, c, 0, n13 * 20, 20, 20, 0, n5, n8, 20);
                }
                if (255 != (n13 = e[n3] & 0xFF) && 0 == ((by = f[n3]) & 8)) {
                    zCamera.region(a, b, 0, n13 * 20, 20, 20, by & 7, n5, n8, 20);
                }
                ++n3;
                if ((n5 += 20) < zCamera.tileWidth()) continue;
                n5 -= zCamera.tileWidth();
                zCamera.clip(a, n6 -= zCamera.tileWidth(), n12, n, n2);
            }
            n3 += 99 - n9;
            if ((n8 += 20) < zCamera.tileHeight()) continue;
            n8 -= zCamera.tileHeight();
            zCamera.clip(a, n6, n12 -= zCamera.tileHeight(), n, n2);
        }
        zCamera.clip(a, 0, 0, zCamera.tileWidth(), zCamera.tileHeight());
    }

    public static final void b() {
        int n = (989 - g.g) / 20;
        int n2 = (446 - g.h) / 20;
        int n3 = (zCamera.rightLast() - g.g) / 20;
        int n4 = (zCamera.bottomLast() - g.h) / 20;
        int n5 = n3 - n;
        int n6 = n2 * 99 + n;
        n3 = n4 * 99 + n3;
        n4 = n6;
        n6 = n4 + n5;
        int n7 = n = n * 20 - (989 - g.g);
        n2 = n2 * 20 - (446 - g.h);
        while (true) {
            byte by;
            if (0 != ((by = f[n4]) & 8)) {
                zCamera.region(b.a, b, 0, (e[n4] & 0xFF) * 20, 20, 20, by & 7, n7, n2, 20);
            }
            if (n6 == n4) {
                if (n3 == n4) {
                    return;
                }
                n6 = (n4 += 99 - n5) + n5;
                n7 = n;
                n2 += 20;
                continue;
            }
            ++n4;
            n7 += 20;
        }
    }

    public static final void c() {
        int n;
        int n2;
        if (zCamera.width() != zzTerrainWidth || zCamera.height() != zzTerrainHeight) {
            f = Integer.MIN_VALUE;
            h = Integer.MIN_VALUE;
            zzTerrainWidth = zCamera.width();
            zzTerrainHeight = zCamera.height();
        }
        int n3 = 989 - g.g >> 2;
        int n4 = 446 - g.h >> 2;
        int n5 = zCamera.rightExtra() - g.g >> 2;
        int n6 = zCamera.bottomExtra() - g.h >> 2;
        if (n3 != e || n4 != g || n5 != f || n6 != h) {
            if (n3 >= f || n5 <= e || n4 >= h || n6 <= g) {
                h.a(n3, n4, n5, n6);
                h.b(n3, n4, n5, n6);
            } else {
                if (n4 < g) {
                    h.a(n3, n4, n5, g);
                    h.b(n3, n4, n5, g);
                    n2 = g;
                    n = n6;
                } else {
                    h.a(n3, h, n5, n6);
                    h.b(n3, h, n5, n6);
                    n2 = n4;
                    n = h;
                }
                if (n3 < e) {
                    h.a(n3, n2, e, n);
                    h.b(n3, n2, e, n);
                } else {
                    h.a(f, n2, n5, n);
                    h.b(f, n2, n5, n);
                }
            }
            e = n3;
            f = n5;
            g = n4;
            h = n6;
        }
        if ((n2 = (g.g - 989) % zCamera.tileWidth()) < 0) {
            n2 += zCamera.tileWidth();
        }
        if ((n = (g.h - 446) % zCamera.tileHeight()) < 0) {
            n += zCamera.tileHeight();
        }
        n3 = zCamera.width() - n2;
        n4 = zCamera.height() - n;
        n5 = zCamera.tileWidth() - n2;
        n6 = zCamera.tileHeight() - n;
        int n7 = n;
        if (n4 >= 0) {
            if (n3 >= 0) {
                zCamera.region(b.a, e, 0, 0, n3, n4, 0, n2, n7, 20);
            }
            zCamera.region(b.a, e, n5, 0, n2, n4, 0, n2, n7, 24);
        }
        if (n3 >= 0) {
            zCamera.region(b.a, e, 0, n6, n3, n, 0, n2, n7, 36);
        }
        zCamera.region(b.a, e, n5, n6, n2, n, 0, n2, n7, 40);
    }
}


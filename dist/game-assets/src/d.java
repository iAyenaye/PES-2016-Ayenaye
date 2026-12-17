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
public final class d {
    int a;
    int b = -1;
    private int j;
    int c;
    private byte[] a;
    public byte[][] a;
    private short[] a;
    public int d;
    int e = 20;
    public int f;
    private int k;
    int g;
    int h;
    int i;
    Image[] a;

    d(int n, byte[] byArray, short[] sArray) {
        this.i = n;
        this.a = new Image[this.i];
        this.a = new byte[this.i][];
        this.a = byArray;
        this.a = sArray;
    }

    public final boolean a(int n, int n2) {
        if ((this.a[(n << 1) + 1] & 0xFFFF) == 0) {
            return false;
        }
        this.c = n << 1;
        this.j = n2;
        this.a = 0;
        this.h = 0;
        this.a(0);
        return true;
    }

    public final void a(int n, boolean bl) {
        this.g = n;
        if (this.k > this.g || bl) {
            this.k = 0;
        }
    }

    public final boolean a(int n) {
        return (this.a[(n << 1) + 1] & 0xFFFF) != 0;
    }

    public final boolean a() {
        return this.j == 2 && this.k >= this.g;
    }

    public final void a(int n) {
        n = this.a != null ? (this.a[this.c] & 0xFFFF) + n * ((this.a[this.c + 1] & 0xFFFF) * (this.i << 2)) : 0;
        if (this.b != n) {
            this.b = n;
            this.d = this.b + this.a * (4 * this.i);
        }
    }

    public final void a() {
        if (this.a != null && this.k >= this.g && this.j != 2) {
            this.k = 0;
            ++this.a;
            int n = (this.a[this.c + 1] & 0xFFFF) - 1;
            if (this.j == 1) {
                if (this.a > n) {
                    this.a = 0;
                }
            } else if (this.a >= n) {
                this.a = n;
                this.j = 2;
            }
            this.d = this.b + this.a * (4 * this.i);
        } else {
            ++this.k;
        }
        ++this.h;
    }

    private final int c(int n) {
        if (this.d < 0) {
            return n << 2;
        }
        return this.d + (n << 2);
    }

    private int d(int n) {
        int n2 = this.b + n * (4 * this.i);
        if (n2 < 0) {
            return 0;
        }
        return n2;
    }

    private final int e(int n) {
        return ((this.a[n] & 0x1F) << 8 | this.a[n + 1] & 0xFF) << 2;
    }

    public final int a(int n) {
        int n2 = this.c(n);
        byte by = this.a[n2 + 2];
        if ((this.f & 2) == 0) {
            return by;
        }
        int n3 = this.e(n2);
        int n4 = (this.a(n2, true) & 4) != 0 ? this.a[n][n3 + 3] & 0xFF : this.a[n][n3 + 2] & 0xFF;
        return 1 - n4 - by;
    }

    public final int b(int n) {
        int n2 = this.c(n);
        byte by = this.a[n2 + 3];
        if ((this.f & 1) == 0) {
            return by;
        }
        int n3 = this.e(n2);
        int n4 = (this.a(n2, true) & 4) != 0 ? this.a[n][n3 + 2] & 0xFF : this.a[n][n3 + 3] & 0xFF;
        return 1 - n4 - by;
    }

    public final short a(int n) {
        int n2 = this.c(n);
        int n3 = this.e(n2);
        if ((this.a(n2, true) & 4) != 0) {
            return (short)(this.a[n][n3 + 3] & 0xFF);
        }
        return (short)(this.a[n][n3 + 2] & 0xFF);
    }

    public final short a(int n, int n2) {
        n = this.d(n2);
        n2 = this.e(n);
        if ((this.a(n, true) & 4) != 0) {
            return (short)(this.a[0][n2 + 3] & 0xFF);
        }
        return (short)(this.a[0][n2 + 2] & 0xFF);
    }

    public final short b(int n) {
        int n2 = this.c(n);
        int n3 = this.e(n2);
        if ((this.a(n2, true) & 4) != 0) {
            return (short)(this.a[n][n3 + 2] & 0xFF);
        }
        return (short)(this.a[n][n3 + 3] & 0xFF);
    }

    public final short b(int n, int n2) {
        n = this.d(0);
        n2 = this.e(n);
        if ((this.a(n, true) & 4) != 0) {
            return (short)(this.a[0][n2 + 2] & 0xFF);
        }
        return (short)(this.a[0][n2 + 3] & 0xFF);
    }

    private final int a(int n, boolean n2) {
        n2 = n2 == 0 ? 0 : this.f;
        int n3 = (this.a[n] & 0xE0) >> 5;
        if (n2 != 2) {
            return n3;
        }
        if ((n3 & 4) != 0) {
            return n3 ^ 1;
        }
        return n3 ^ 2;
    }

    public final void a(int n, int n2, int n3, boolean bl) {
        int n4 = this.c(n3);
        int n5 = this.e(n4);
        int n6 = this.a[n3][n5 + 2] & 0xFF;
        if (n6 == 0) {
            return;
        }
        int n7 = this.a[n3][n5] & 0xFF;
        int n8 = this.a[n3][n5 + 1] & 0xFF;
        n5 = this.a[n3][n5 + 3] & 0xFF;
        b.a.drawRegion(this.a[n3], n7, n8, n6, n5, this.a(n4, bl), n += this.a(n3), n2 += this.b(n3), 20);
    }

    final int zzHudFrame(int n) {
        return this.c(n);
    }

    final int zzHudAtlas(int n) {
        return this.e(n);
    }

    final int zzHudTransform(int n, boolean bl) {
        return this.a(n, bl);
    }

    final int zzHudX(int n) {
        return this.a(n);
    }

    final int zzHudY(int n) {
        return this.b(n);
    }
}


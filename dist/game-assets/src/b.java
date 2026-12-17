/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Canvas
 *  javax.microedition.lcdui.Display
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 *  javax.microedition.midlet.MIDlet
 *  javax.microedition.rms.RecordStore
 */
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.midlet.MIDlet;
import javax.microedition.rms.RecordStore;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class b
extends Canvas
implements Runnable {
    private static int[] d = new int[]{279, 221, 259};
    private static int r;
    private static int s;
    private static int t;
    private static int u;
    private static Image c;
    private static Image d;
    private static Image e;
    private static Image f;
    private static Image g;
    private static Image h;
    private static Image i;
    private static Image j;
    private static Image k;
    private static Image l;
    private static Image m;
    private static boolean c;
    private static int v;
    private static byte[] i;
    private static byte[] j;
    private static final int[][] b;
    private static final int[] e;
    public static final int[] a;
    private static int w;
    private static int x;
    private static int y;
    private static final int[] f;
    private static final String[] b;
    private static final int[] g;
    private static final String[] c;
    private static int[] h;
    private static final int[] i;
    private static final int[] j;
    private static final int[] k;
    private static final int z;
    private static short[] a;
    private static int[] l;
    public static final int[] b;
    private static short[][] a;
    private static final int[] m;
    private static final int[] n;
    private static int A;
    public static final int[] c;
    private static MIDlet a;
    public static Graphics a;
    public static boolean a;
    private static String b;
    private static byte b;
    private static boolean d;
    private static String c;
    public static Image a;
    private static Image n;
    private static Image o;
    private static Image p;
    private static Image q;
    private static Image r;
    private static Image s;
    private static Image t;
    private static Image u;
    private static Image v;
    private static Image w;
    private static Image[] b;
    private static Image x;
    private static Image y;
    private static Image z;
    private static Image A;
    private static Image B;
    private static Image C;
    private static Image D;
    private static Image E;
    public static Image b;
    public static Image[] a;
    private static Image F;
    private static Image G;
    private static Image H;
    private static Image I;
    private static Image J;
    private static Image K;
    private static InputStream a;
    private static int B;
    public static byte[] a;
    public static byte[] b;
    private static int[] o;
    private static RecordStore a;
    private static int C;
    private static byte c;
    private static short c;
    private static int[][] c;
    private static byte d;
    public static byte a;
    private static int D;
    private static int E;
    private static int F;
    private static int G;
    private static String d;
    private static int[] p;
    public static int a;
    private static final int[] q;
    private static final int[] r;
    private static final int[] s;
    public static int b;
    private static byte e;
    public static int c;
    private static int H;
    private static int I;
    private static String e;
    private static boolean e;
    private static int[] t;
    public static String[] a;
    private static String[] d;
    private static String[] e;
    private static d c;
    public static d a;
    public static d b;
    private static d d;
    private static byte[] k;
    public static final byte[] c;
    public static final byte[] d;
    private static byte[] l;
    public static int d;
    private static int J;
    private static int K;
    private static int L;
    public static int e;
    private static int M;
    private static int N;
    private static int O;
    private static int[] u;
    private static int P;
    private static int Q;
    private static int R;
    private static short[] b;
    private static byte[] m;
    public static byte[] e;
    private static byte[] n;
    private static int S;
    private static byte f;
    private static boolean f;
    private static int T;
    private static byte[] o;
    private static int[] v;
    private static boolean g;
    private static boolean h;
    private static int[] w;
    public static int f;
    private static int U;
    public static String a;
    public static int g;
    public static int h;
    private static int V;
    private static boolean i;
    private static short[] c;
    private static byte[] p;
    private static String[] f;
    private static int W;
    private static int X;
    private static boolean j;
    private static int Y;
    private static long a;
    private static int Z;
    public static int i;
    private static int aa;
    private static int ab;
    private static String f;
    public static short a;
    public static short b;
    private static int ac;
    private static int ad;
    private static String[] g;
    private static int[] x;
    private static int ae;
    public static int j;
    private static int af;
    public static int k;
    private static int[] y;
    private static int[] z;
    public static int[][] a;
    private static String[] h;
    private static int ag;
    private static int ah;
    private static int ai;
    private static int aj;
    private static int ak;
    private static int[] A;
    private static int al;
    private static int am;
    private static int an;
    private static boolean k;
    private static int ao;
    private static int ap;
    public static int l;
    public static byte[] f;
    public static byte[] g;
    public static byte[] h;
    private static int[][] d;
    private static int aq;
    private static int ar;
    private static int as;
    private static int at;
    private static long b;
    private static int au;
    private static int av;
    public static int m;
    public static int n;
    public static int o;
    public static int p;
    public static c[] a;
    private static String g;
    private static int[] B;
    private static int aw;
    private static int ax;
    private static int ay;
    private static short d;
    private static short e;
    private static short f;
    private static int[] C;
    private static String[] i;
    private static char[] a;
    private static byte[] q;
    private static byte[] r;
    public static int q;
    private static long c;
    public static boolean b;
    private static int az;
    private static int aA;
    private static final byte[] s;
    private static Image Liga;
    private static Image player;
    private static Image prs;
    private static Image kursortim;
    private static Image kursortim1;
    private static Image kursortim2;
    private static Image kursortim3;
    private static Image coach;

    private static void a(Graphics graphics, Image image, int n, int n2, int n3) {
        for (int j = 0; j < n3; ++j) {
            graphics.drawImage(image, n, n2 + j, 20);
        }
    }

    private static void a(Graphics graphics, Image image, int n, int n2, int n3, int n4, int n5) {
        zCamera.clip(graphics, n, n2, n3, n4);
        graphics.drawImage(image, n, n2 - n5, 20);
        zCamera.clip(graphics, 0, 0, 240, 320);
    }

    private static final void c(int n) {
        b.c[n] = 0;
        b.c[n + 2] = 0;
        b.c[n + 4] = 0;
        b.c[n + 6] = ~c[n];
        b.c[n + 8] = 0;
        b.c[n + 10] = 0;
        b.c[n + 12] = 0;
        b.c[n + 14] = 0;
        b.c[n + 16] = 0;
        b.c[n + 18] = 0;
    }

    private static void d(int n) {
        int n2;
        int n3 = n;
        c[n3] = zInput.decode(c[n3], n);
        b.c[n + 6] = ~c[n];
        int n4 = n + 8;
        c[n4] = c[n4] & c[n];
        int n5 = n + 18;
        c[n5] = c[n5] & c[n + 6];
        b.c[n + 10] = 0;
        b.c[n + 12] = 0;
        if (c[n + 8] != 0) {
            if (c[n + 8] != c[n + 14]) {
                b.c[n + 14] = c[n + 8];
            } else if (c[n + 16] < 6) {
                b.c[n + 12] = c[n + 14];
            }
            b.c[n + 16] = 0;
        } else {
            int n6 = n + 16;
            c[n6] = c[n6] + 1;
            if (c[n + 16] == 6) {
                b.c[n + 10] = c[n + 14];
            }
        }
        if ((c[n] & 0x20000 & zInput.sprintMask(n)) != 0) {
            int n7 = n + 8;
            c[n7] = c[n7] & 0xFFFDFFFF;
            b.c[n + 12] = c[n] & 0x1EF0F;
        }
        if ((n2 = c[n] & 0x1EF0F) != 0) {
            b.c[n + 2] = n2;
            b.c[n + 4] = 14;
            return;
        }
        if (c[n + 4] != 0) {
            int n8 = n + 4;
            c[n8] = c[n8] - 1;
            return;
        }
        b.c[n + 2] = 0;
    }

    private static void e(int n) {
        b.c[n + 8] = c[n + 6];
        b.c[n + 18] = c[n];
    }

    private static void f(int n) {
        b.c[n + 8] = 0;
    }

    public static final void a(int n) {
        b.c[n + 4] = 0;
    }

    private static final int b(int n) {
        switch (n) {
            case -1: {
                return 1;
            }
            case -2: {
                return 2;
            }
            case -3: {
                return 4;
            }
            case -4: {
                return 8;
            }
            case -5: {
                return 16;
            }
            case -6: {
                return 32;
            }
            case -7: {
                return 64;
            }
            case -8: {
                return 64;
            }
            case -11: {
                return 64;
            }
            case 48: {
                return 128;
            }
            case 49: {
                return 256;
            }
            case 50: {
                return 512;
            }
            case 51: {
                return 1024;
            }
            case 52: {
                return 2048;
            }
            case 53: {
                return 4096;
            }
            case 54: {
                return 8192;
            }
            case 55: {
                return 16384;
            }
            case 56: {
                return 32768;
            }
            case 57: {
                return 65536;
            }
            case 35: {
                return 131072;
            }
            case 42: {
                return 262144;
            }
        }
        return 0;
    }

    public final void keyPressed(int n) {
        if (zOnlineEditor.openEditors(n, this)) {
            return;
        }
        A |= b.b(n);
    }

    public final void keyReleased(int n) {
        A &= ~b.b(n);
    }

    public b(MIDlet object) {
        a = object;
        object = a.getAppProperty("ms-demoMode");
        if (object != null && (b = a.getAppProperty("ms-demoUrl")) != null) {
            try {
                int n = Integer.parseInt((String)object);
                if (n == 2) {
                    a = true;
                } else if (n == 1) {
                    a = true;
                    b = null;
                }
                object = a.getAppProperty("Glu-Demo-Type");
                if (object != null && Byte.parseByte((String)object) == 1) {
                    b = 1;
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        if (a) {
            int n = l.length;
            while (n-- > 0) {
                b.b(l[n], true);
            }
            switch (b) {
                case 0: {
                    b.l(3, 82);
                    b.l(5, 82);
                    break;
                }
                case 1: {
                    b.a[33][0] = 0;
                    b.b[0] = 0;
                }
            }
        }
        l = null;
        String string = a.getAppProperty("ms-upSell");
        if (string != null && (c = a.getAppProperty("ms-upSellUrl")) != null) {
            try {
                int n = Integer.parseInt(string);
                if (n == 2) {
                    d = true;
                } else if (n == 1) {
                    d = true;
                    c = null;
                }
            }
            catch (Throwable throwable) {}
        }
        A = 0;
        b.c(0);
        b.c(1);
        b.b(66);
        this.setFullScreenMode(true);
        b.zzSprintLoad();
    }

    public static final void a() {
        System.gc();
    }

    public static final byte[] a(int n, int n2) {
        try {
            B = (int)((long)B + a.skip(n - B));
        }
        catch (Throwable throwable) {}
        byte[] byArray = new byte[n2];
        int n3 = 0;
        while (n3 != n2) {
            try {
                n3 += a.read(byArray, n3, n2 - n3);
            }
            catch (Throwable throwable) {}
        }
        B += n2;
        return byArray;
    }

    public static final void a(int n, int n2) {
        a = null;
        System.gc();
        a = b.a(n, n2);
    }

    public static final void b(int n, int n2) {
        b = null;
        System.gc();
        b = b.a(n, n2);
    }

    public static final void b() {
        b.c();
        a = null;
        b = null;
        o = null;
        System.gc();
    }

    public static final void c() {
        if (a != null) {
            try {
                a.close();
            }
            catch (Exception exception) {}
        }
        a = null;
        System.gc();
    }

    public static final Image a(int n) {
        int n2;
        int n3;
        if (null == o) {
            o = new int[256];
            for (n3 = 0; n3 != 256; ++n3) {
                n2 = n3;
                for (int j = 8; j != 0; --j) {
                    if (0 == (n2 & 1)) {
                        n2 >>>= 1;
                        continue;
                    }
                    n2 = 0xEDB88320 ^ n2 >>> 1;
                }
                b.o[n3] = n2;
            }
        }
        n3 = -1;
        for (n2 = 37; n2 != n; ++n2) {
            n3 = o[(n3 ^ a[n2]) & 0xFF] ^ n3 >>> 8;
        }
        b.a[n] = (n3 ^= 0xFFFFFFFF) >> 24;
        b.a[n + 1] = (byte)(n3 >> 16);
        b.a[n + 2] = (byte)(n3 >> 8);
        b.a[n + 3] = (byte)n3;
        return Image.createImage((byte[])a, (int)0, (int)a.length);
    }

    public static final void a(String string) {
        a = a.a.getClass().getResourceAsStream(string);
        B = 0;
    }

    private static final void a(boolean bl, boolean bl2) {
        int n;
        af = 16 * j;
        int[] nArray = a[0];
        nArray[2] = nArray[2] | 0x1000;
        if (bl) {
            int[] nArray2 = a[1];
            nArray2[2] = nArray2[2] | 0x1000;
        }
        b.a("/o");
        b.a(0, 23532);
        b.c();
        int n2 = 16;
        if (bl) {
            n2 = 32;
        }
        int[] nArray3 = new int[n2];
        int n3 = 0;
        int n4 = 0;
        for (n = 0; n < n2; ++n) {
            if (n == 0) {
                n4 = 0;
                n3 = a[0][0] + 116;
            } else if (n == 16) {
                n4 = 0;
                n3 = a[1][0] + 116;
            }
            nArray3[n] = (a[n3 + n4++] & 0xFF) << 8 | a[n3 + n4++] & 0xFF;
        }
        b.b();
        a = new c[n2];
        n = 0;
        n3 = 0;
        n4 = 0;
        int n5 = 0;
        b.a("/p");
        b.a(0, 65535);
        b.c();
        for (int j = 0; j < n2; ++j) {
            int n6;
            if (bl2 && (j == 0 || j == 16)) {
                n = 3 + i.c(0, 3);
                n3 = 8 - n;
            }
            if (j == 16) {
                n4 = 1;
                n5 = 11;
            }
            b.a[j] = new c(j & 0xF);
            c c2 = a[j];
            int n7 = nArray3[j];
            c2.a = n4;
            c2.d = j;
            c2.b = n5;
            if (a == 8192 && j >= af && j < af + 16) {
                n6 = C[j - af];
                n7 += 3;
            } else {
                n6 = (a[n7++] & 0xFF) << 16 | (a[n7++] & 0xFF) << 8 | a[n7++] & 0xFF;
            }
            int n8 = 6;
            while (n8-- > 0) {
                c2.a[n8] = (byte)(n6 >> (n8 << 2) & 0xF);
            }
            c2.g = 1 << ((a[n7] & 0xF0) >> 4);
            c2.f = a[n7++] & 0xF;
            c2.a = a[n7++];
            try {
                n8 = ((a[n7] & 0xFF) << 8 | a[n7 + 1] & 0xFF) + 2;
                c2.a = a == 8192 && j >= af && j < af + 16 && i[j - af] != null ? i[j - af] : DataInputStream.readUTF(new DataInputStream(new ByteArrayInputStream(a, n7, n8)));
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            if (bl2) {
                int n9 = i.c(0, 3);
                if (n > 0 && n9 == 1) {
                    c2.d = 0;
                    --n;
                    continue;
                }
                if (n3 > 0 && n9 == 2) {
                    c2.d = (byte)2;
                    --n3;
                    continue;
                }
                c2.d = 1;
                continue;
            }
            c2.d = 1;
        }
        b.b();
    }

    private static final void h() {
        c.b = new byte[44];
        b.a(true, (a & 0x1C0) == 0);
        if (a != 64) {
            c c2;
            int n;
            int n2;
            int n3;
            int n4;
            int n5;
            if (w != null) {
                n5 = u[L * 3];
                n4 = w.length;
                block0: while (n4-- > 0) {
                    n3 = w[n4];
                    if ((n3 & 0xFFFF0) >> 4 != n5) continue;
                    byte by = (byte)((n3 & 0x700000) >> 20);
                    n2 = by;
                    if (by == 0) continue;
                    n3 &= 0xF;
                    n = 16;
                    while (n-- > 0) {
                        c2 = a[af + n];
                        if (n3 != c2.e) continue;
                        c2.c = (byte)n2;
                        if ((n2 & 4) != 4 && (n2 & 3) != 3) continue block0;
                        c2.a = true;
                        continue block0;
                    }
                }
            }
            n5 = 0;
            n5 = b.a(a[j][2]) << 5;
            for (n4 = 0; n4 < 11; ++n4) {
                if (!b.a[b.af + n4].a) continue;
                n3 = 0;
                block3: for (n2 = 0; n2 < 3; ++n2) {
                    n3 = n2 == 0 ? (n4 == 0 ? 1 : 1 << h[n5 + n4 * 3 - 1]) : (n2 == 1 ? ((n3 & 0xC0) != 0 ? 192 : ((n3 & 0x38) != 0 ? 56 : 6)) : -1);
                    for (n = 11; n < 16; ++n) {
                        c2 = a[af + n];
                        if (c2.a || (c2.g & n3) == 0) continue;
                        b.c(af + n4, af + n);
                        n2 = 3;
                        continue block3;
                    }
                }
            }
        }
    }

    public static final Image b(int n) {
        b.a("/o");
        b.b(a[1][0] + 67, 45);
        b.c();
        n = a[1][3] >> 20 & 3;
        b.a("/q");
        b.a(g.b[n][0], g.b[n][1]);
        System.arraycopy(b, 0, a, 44, 45);
        Image image = b.a(89);
        b.b();
        return image;
    }

    public static final Image a(int n, int n2) {
        b.a(n, n2);
        return Image.createImage((byte[])a, (int)0, (int)a.length);
    }

    public static final Image a(int n, int n2, int n3) {
        System.arraycopy(b, n2, a, n, n3);
        return b.a(n + n3);
    }

    private static final byte[] a(String string) {
        byte[] byArray = string.equals("fkcp") ? new byte[9] : (string.equals("fgc") ? new byte[25] : (string.equals("fkc") ? new byte[25] : (string.equals("cnf") ? new byte[21] : (string.equals("cup") ? new byte[D] : (string.equals("sc") ? new byte[F] : (string.equals("lg") ? new byte[E] : (string.equals("uefa") ? new byte[G] : new byte[262])))))));
        try {
            a = RecordStore.openRecordStore((String)string, (boolean)true);
            if (a.getNumRecords() > 0) {
                a.getRecord(1, byArray, 0);
            } else if (string.equals("fgc")) {
                byArray = b.a(true);
                b.a("fgc", byArray, 25);
            } else if (string.equals("fkc")) {
                byArray = b.a(false);
                b.a("fkc", byArray, 25);
            } else {
                byArray = b.a();
                b.a("cnf", byArray, 21);
            }
            a.closeRecordStore();
        }
        catch (Throwable throwable) {}
        return byArray;
    }

    private static final void a(String string, byte[] byArray, int n) {
        try {
            a = RecordStore.openRecordStore((String)string, (boolean)true);
            if (a.getNumRecords() > 0) {
                a.setRecord(1, byArray, 0, n);
            } else {
                a.addRecord(byArray, 0, n);
            }
            a.closeRecordStore();
            return;
        }
        catch (Throwable throwable) {
            return;
        }
    }

    private static final void b(String string) {
        try {
            RecordStore.deleteRecordStore((String)string);
            return;
        }
        catch (Throwable throwable) {
            return;
        }
    }

    private static final void e(int n, int n2) {
        b.a[n] = new int[5];
        b.a[n][0] = n2;
        b.a[n][1] = a[n2] & 0xFF;
        b.a[n][2] = (a[n2 + 112] & 0xFF) << 6;
        b.a[n][3] = (a[n2 + 113] & 0xFF) << 16 | (a[n2 + 113 + 1] & 0xFF) << 8 | a[n2 + 113 + 2] & 0xFF;
        b.a[n][4] = a[n2 + 148] & 0xFF;
        try {
            int n3 = ((a[n2 += 149] & 0xFF) << 8 | a[n2 + 1] & 0xFF) + 2;
            b.h[n << 1] = DataInputStream.readUTF(new DataInputStream(new ByteArrayInputStream(a, n2, n3)));
            n2 += n3;
            n3 = ((a[n2] & 0xFF) << 8 | a[n2 + 1] & 0xFF) + 2;
            b.h[(n << 1) + 1] = DataInputStream.readUTF(new DataInputStream(new ByteArrayInputStream(a, n2, n3)));
            return;
        }
        catch (Throwable throwable) {
            return;
        }
    }

    private static final void g(int n) {
        b.a("/m");
        b.a(5476, 911);
        b.c();
        ae = a[p[n]] & 0xFF;
        String[] stringArray = new String[ae << 1];
        int[] nArray = new int[ae * 5];
        n = p[n] + 1;
        int n2 = 0;
        int n3 = 0;
        b.a("/o");
        b.b(0, 23180);
        b.c();
        for (int j = 0; j < ae; ++j) {
            int n4 = (a[n++] & 0xFF) << 8 | a[n++] & 0xFF;
            nArray[n2++] = n4;
            nArray[n2++] = b[n4] & 0xFF;
            nArray[n2++] = (b[n4 + 112] & 0xFF) << 6;
            nArray[n2++] = (b[n4 + 113] & 0xFF) << 16 | (b[n4 + 113 + 1] & 0xFF) << 8 | b[n4 + 113 + 2] & 0xFF;
            nArray[n2++] = b[n4 + 148] & 0xFF;
            try {
                int n5 = ((b[n4 += 149] & 0xFF) << 8 | b[n4 + 1] & 0xFF) + 2;
                stringArray[n3 << 1] = DataInputStream.readUTF(new DataInputStream(new ByteArrayInputStream(b, n4, n5)));
                n4 += n5;
                n5 = ((b[n4] & 0xFF) << 8 | b[n4 + 1] & 0xFF) + 2;
                stringArray[(n3 << 1) + 1] = DataInputStream.readUTF(new DataInputStream(new ByteArrayInputStream(b, n4, n5)));
            }
            catch (Throwable throwable) {}
            ++n3;
        }
        b.b();
        g = stringArray;
        x = nArray;
    }

    private static final int a(int n, int n2) {
        n = n + 1 + (n2 << 1);
        return (a[n++] & 0xFF) << 8 | a[n] & 0xFF;
    }

    private static final void i() {
        d = b.a('x', 18);
        e = b.a('y', 62);
        b.a("/m");
        b.a(0, 5476);
        b.c();
        int n = 0;
        p = new int[11];
        for (int j = 0; j < 11; ++j) {
            b.p[j] = (a[n++] & 0xFF) << 8 | a[n++] & 0xFF;
        }
        D = Image.createImage((String)"/Ervan/B/Logo Liga.png");
        b.b();
        b.a("/n");
        E = Image.createImage((String)"/Ervan/B/Logo Tim 1.png");
        b.b();
        b.a("/k");
        A = Image.createImage((String)"/Ervan/B/Kemampuan Tim.png");
        if (a) {
            b.n = b.a(4769, 89);
        }
        a = Image.createImage((String)"/Ervan/B/Navibar.png");
        G = Image.createImage((String)"/Ervan/B/galeri.png");
        H = Image.createImage((String)"/Ervan/B/Logo UEFA.png");
        b.b();
        D = Image.createImage((String)"/Ervan/B/Logo Liga.png");
        Liga = Image.createImage((String)"/Ervan/B/Kursor Liga.png");
        kursortim = Image.createImage((String)"/Ervan/B/Kursor Tim.png");
        kursortim1 = Image.createImage((String)"/Ervan/B/Kursor Tim 1.png");
        kursortim2 = Image.createImage((String)"/Ervan/B/Kursor Tim 2.png");
        kursortim3 = Image.createImage((String)"/Ervan/B/Kursor Tim 3.png");
        prs = Image.createImage((String)"/Ervan/B/press.png");
        player = Image.createImage((String)"/Ervan/B/BG Pemain.png");
        coach = Image.createImage((String)"/Ervan/B/Pelatih.png");
    }

    private static final void b(boolean bl) {
        if (bl) {
            b.e();
        }
        b.a("/l");
        w = b.a(0, 116);
        if (bl) {
            F = b.a(116, 156);
            K = Image.createImage((String)"/Ervan/B/Posisi.png");
            C = Image.createImage((String)"/Ervan/B/Kondisi Pemain.png");
            B = Image.createImage((String)"/Ervan/B/Kemampuan Pemain.png");
        }
        b.b();
    }

    private static final void c(boolean bl) {
        g.h();
        b.b(bl);
        if (bl) {
            b.d[0] = b.a(0);
            b.d[1] = b.a(1);
        }
        System.gc();
    }

    private static void j() {
        if (r == null && g.v == -1) {
            b.a("/j");
            r = a == 4 ? Image.createImage((String)"/Ervan/B/BG UCL.png") : (a == 5 ? Image.createImage((String)"/Ervan/B/BG UEL.png") : Image.createImage((String)"/Ervan/B/BG Menu.png"));
            b.b();
        }
    }

    private static final void k() {
        F = null;
        K = null;
        C = null;
        B = null;
        b.d[0] = null;
        b.d[1] = null;
    }

    private static final void l() {
        h = null;
        g = null;
        f = null;
        b.k();
        g.a(true);
        System.gc();
    }

    public static final void a(boolean bl) {
        g.g();
        a = null;
        b.i();
        if (bl) {
            b.b(true);
        }
        System.gc();
    }

    private static final void m() {
        a = null;
        b.y[0] = -1;
        b.y[1] = -1;
        b.a[0] = null;
        b.a[1] = null;
        b.d[0] = null;
        b.d[1] = null;
        a = null;
        System.gc();
    }

    private static final void n() {
        b.b[16] = 0;
        b.b[12] = 0;
        b.b[14] = 1;
        if (a == 8192 && (C & 1) == 0 && b[2] == 3) {
            b.b[2] = 1;
        }
        if (a == 4096) {
            r = null;
        }
        j = 0;
        k = 1;
        b = (short)-1;
        a = 0;
        a = -1;
        b.j();
        x = null;
        g = null;
        C = null;
        i = null;
        e = null;
        b.y[0] = -1;
        b.y[1] = -1;
        b.z[0] = -1;
        b.z[1] = -1;
        a = null;
        b = null;
        a = null;
        b.a[0] = null;
        b.a[1] = null;
        b.u();
        System.gc();
    }

    private static final void d(boolean bl) {
        if (aq == 1) {
            b.b(-1);
            zCamera.save();
            return;
        }
        if (X >= V) {
            zCamera.save();
            return;
        }
        if (aq == 0 && c[X] == -1) {
            zCamera.save();
            return;
        }
        int n = a[c[X] * 3 + 2];
        if (aq == 0) {
            if ((n & 2) != 0) {
                if (67 == c[X]) {
                    g.i();
                }
                aq = 1;
                b.b(-1);
            } else {
                b.b(n >> 4 & 0x7F);
            }
            switch (n & 0xC) {
                case 4: {
                    b.b[n >> 11 & 0xF] = X;
                    break;
                }
                case 8: {
                    a = (short)(1 << (n >> 11 & 0xF));
                    break;
                }
                case 12: {
                    a = n >> 11 & 0xF;
                    break;
                }
            }
        } else if ((c[8] & 0x8203) != 0) {
            do {
                if ((c[8] & 0x8002) != 0) {
                    X = (X + 1) % V;
                    continue;
                }
                if (--X >= 0) continue;
                X = V - 1;
            } while ((a[c[X] * 3 + 2] & 0x8000) != 0);
            if (V > 12) {
                if (X < am) {
                    am = X;
                } else if (X >= an) {
                    am = X - 12 + 1;
                }
                an = am + 12;
            }
            a.a(1, false);
        } else if ((n & 3) == 1 && (c[8] & 0x280C) != 0) {
            n = n >> 4 & 0x7F;
            int n2 = b[n];
            int n3 = b[n + 1];
            if ((c[8] & 0x2008) != 0) {
                n2 = (n2 + 1) % n3;
            } else if (--n2 < 0) {
                n2 = n3 - 1;
            }
            b.b[n] = n2;
            if (n == 36) {
                zSprint.save(b[36]);
            }
            if (n == 6) {
                if (n2 == 1) {
                    a.a(0, false);
                } else {
                    a.c();
                }
            }
        }
        if (bl) {
            if ((a[c[X] * 3 + 2] & 3) != 1) {
                p = 319;
                zCamera.save();
                return;
            }
            p = -1;
        }
        zCamera.save();
    }

    private static final boolean a(int n) {
        if ((c[8] & 0x280C) != 0) {
            if ((c[8] & 0x2008) != 0) {
                if (++ad == n) {
                    ad = 0;
                }
            } else if (--ad < 0) {
                ad = n - 1;
            }
            return true;
        }
        return false;
    }

    private static final void f(int n, int n2) {
        int n3 = ad * n;
        int n4 = M - n3;
        X = 0;
        for (int j = 0; j < n; ++j) {
            b.p[j] = 0;
            if (j > n4) {
                b.c[j] = 110;
            } else {
                if (j == n4) {
                    X = j;
                    b.p[b.X] = 20;
                }
                b.c[j] = (short)n2;
            }
            b.f[j] = g[n3 + j];
        }
        if (n4 < 0) {
            X = V;
        } else if (n4 >= n) {
            X = 0;
            b.p[b.X] = 20;
        }
        if (n > 12) {
            am = X >= 12 && X < V ? X - 12 + 1 : 0;
            an = am + 12;
        }
        p = -1;
    }

    private static final void g(int n, int n2) {
        int n3;
        b.d(0, 0, n2, 240, 13, false);
        if ((f & 1) != 0 && M >= O) {
            b.a(a[108] + ' ' + String.valueOf(O), 6, n2 + 7, 6);
        } else {
            b.a(a[108] + ' ' + String.valueOf(M + 1), 6, n2 + 7, 6);
        }
        int n4 = 51;
        for (n3 = 0; n3 < 7; ++n3) {
            b.a(a[s[n3]], n4 + 13, n2 + 7, 3);
            if ((n3 & 1) != 0) {
                a.setColor(0);
            } else {
                a.setColor(0xFFFFFF);
            }
            n4 += 27;
        }
        n3 = n2 + 16;
        for (n2 = 0; n2 < n; ++n2) {
            int n5 = am + n2;
            String string = (f & 1) != 0 ? String.valueOf((am + n2 & 3) + 1) : String.valueOf(am + n2 + 1);
            b.a(string + '.', 21, n3 + 18, 40);
            b.b(22, n3 + 2, u[m[n5] * 3 + 1], 0);
            b.a(g[m[n5]], 32, n3 + 18, 17);
            if (m[n5] == L) {
                b.a(a, g, 42, n3, 28);
            }
            n4 = 51;
            for (int j = 0; j < 7; ++j) {
                if (m[n5] == L) {
                    if ((j & 1) != 0) {
                        a.setColor(0x7799AA);
                    } else {
                        a.setColor(0x99DDEE);
                    }
                    a.setColor(0x222222);
                }
                b.a(String.valueOf(b[m[n5] * 7 + j]), n4 + 13, n3 + 14, 3);
                n4 += 27;
            }
            a.setColor(0x222222);
            n3 += 28;
        }
    }

    public static final void d() {
        if (o != -1) {
            b.a(a[o], 234, 316, 40);
        }
        if (p != -1) {
            b.a(a[p], 6, 316, 36);
        }
    }

    private static void o() {
        if (p != -1 && (c[8] & 0x1030) != 0) {
            aq = 0;
            a.a(0, false);
        }
        if (o != -1 && (c[8] & 0x40) != 0) {
            aq = 1;
            if (o == 4) {
                a.a(2, false);
            }
        }
    }

    private static final int c(int n) {
        if ((n & 1) != 0) {
            return 0;
        }
        if ((n & 6) != 0) {
            return 1;
        }
        if ((n & 0x38) != 0) {
            return 2;
        }
        if ((n & 0xC0) != 0) {
            return 3;
        }
        return 0;
    }

    public static final void c(int n, int n2) {
        c c2 = a[n];
        a[n].d = n2;
        b.a[n2].d = n;
        b.a[n] = a[n2];
        b.a[n2] = c2;
    }

    private static final void a(int n, int n2, int n3, int n4, boolean bl) {
        I = b.a(n, n2);
        if (bl) {
            au = n3;
            return;
        }
        au = n4;
    }

    private static final void e(boolean bl) {
        int n = 0;
        b.a("/k");
        if (a == 2048 && h) {
            if (!g) {
                I = b.a(29366, 2315);
            }
        } else {
            switch (a) {
                case 0: {
                    if (a == 512) {
                        b.a(7580, 1731, 78, 270, bl);
                        n = 256;
                        break;
                    }
                    b.a(25532, 1655, 80, 381, bl);
                    n = 16384;
                    break;
                }
                case 1: {
                    if (a == 512) {
                        b.a(5640, 1940, 73, 265, bl);
                        n = 512;
                        break;
                    }
                    b.a(27187, 2179, 79, 379, bl);
                    n = 0 | 0x8000;
                    break;
                }
                case 2: {
                    b.a(16497, 1256, 72, 104, bl);
                    n = 1;
                    break;
                }
                case 3: {
                    b.a(17753, 1478, 71, 103, bl);
                    n = 2;
                    break;
                }
                case 4: {
                    b.a(13401, 1282, 81, 449, bl);
                    n = 64;
                    break;
                }
                case 5: {
                    b.a(14683, 1814, 82, 450, bl);
                    n = 128;
                    break;
                }
                case 6: 
                case 7: 
                case 8: 
                case 9: {
                    n = a - 6;
                    if (a == 1024) {
                        b.a(19231, 1835, n + 67, n + 98, bl);
                        n = 0 | 4 << n;
                        break;
                    }
                    if (a == 6) {
                        b.a(11086, 2315, n + 74, n + 266, bl);
                    } else {
                        b.a(9311, 1775, n + 74, n + 266, bl);
                    }
                    n = 0 | 1024 << n;
                }
            }
        }
        if (bl) {
            c = (short)(c | n);
        }
        b.b();
    }

    private static final void p() {
        switch (a) {
            case 1024: {
                au = 156;
                return;
            }
            case 512: {
                au = 157;
                return;
            }
            case 2048: {
                au = 158;
                return;
            }
            case 4096: {
                au = 159;
                return;
            }
        }
        au = 286;
    }

    private static final void h(int n, int n2) {
        b.a[n] = new int[5];
        for (int j = 0; j < 5; ++j) {
            b.a[n][j] = x[n2 * 5 + j];
        }
        b.h[n << 1] = g[n2 << 1];
        b.h[(n << 1) + 1] = g[(n2 << 1) + 1];
        b.h(n);
    }

    private static void h(int n) {
        if (a == null) {
            a = new Image[2];
        }
        b.a[n] = b.a(E, a[n][1], 22, 22, 20);
    }

    public static final Image a(Image image, int n, int n2, int n3, int n4) {
        Image image2 = Image.createImage((int)n2, (int)n3);
        Graphics graphics = image2.getGraphics();
        graphics.drawImage(image, 1, 1 + n * -n4, 20);
        graphics.setColor(0);
        graphics.drawRect(0, 0, n2 - 1, n3 - 1);
        return image2;
    }

    public static final void e() {
        b.a("/r");
        b.a(0, 808);
        b.c();
        int n = 0;
        g = new byte[20];
        f = new byte[30];
        int n2 = 0;
        int n3 = 0;
        int n4 = 0;
        while (n4 < 10) {
            if (n3 == 0) {
                n3 = n4 * 3;
                b.f[n3++] = a[n2++];
                b.f[n3++] = a[n2++];
                b.f[n3] = a[n2++];
                n3 = 1;
                continue;
            }
            b.g[n4] = a[n2++];
            b.g[n4 + 10] = n;
            n = (byte)(n + g[n4]);
            ++n4;
            n3 = 0;
        }
        n3 = n << 5;
        h = new byte[n3];
        n = 0;
        while (n3 != n) {
            b.h[n++] = a[n2++];
        }
        b.b();
    }

    public static final int a(int n) {
        if ((n & 0x1000) != 0) {
            return g[(n >> 8 & 0xF) + 10] + (n >> 6 & 3);
        }
        return g[(n >> 2 & 0xF) + 10] + (n & 3);
    }

    private static final int[] a(int n) {
        int[] nArray = new int[33];
        n = b.a(a[n][2]);
        int n2 = 0;
        ++n2;
        nArray[0] = -42;
        ++n2;
        nArray[1] = 0;
        ++n2;
        nArray[2] = 1;
        n <<= 5;
        for (int j = 1; j < 11; ++j) {
            nArray[n2++] = h[n++] * 47 + 64 >> 7;
            nArray[n2++] = h[n++] * 27 + 64 >> 7;
            nArray[n2++] = 1 << h[n++];
        }
        return nArray;
    }

    private static final void a(int n, int n2, int n3, int n4, int n5, boolean bl) {
        int n6;
        int n7;
        b.t[n *= 7] = n2;
        b.t[n + 4] = b.b(a[n2]);
        b.t[n + 5] = n3 + 1;
        if (n2 == 240 || n2 == 244) {
            n7 = 4;
            n6 = 10;
        } else {
            n7 = 1;
            n6 = 120;
        }
        if (n5 > 1) {
            b.t[n + 1] = n6;
            for (n3 = 1; n3 < n5; ++n3) {
                int n8 = n + 4;
                t[n8] = t[n8] + (8 + b.b(a[n2 + n3]));
            }
            if (t[n + 4] > n4) {
                av = n4;
                b.t[n + 2] = t[n + 5] + 1;
            } else {
                av = bl ? t[n + 4] + 10 : n4;
                b.t[n + 2] = t[n + 5] + (av - t[n + 4] >> 1);
            }
            b.t[n + 3] = 0x10 | n7;
        } else {
            b.t[n + 1] = n6;
            if (t[n + 4] > n4) {
                av = n4;
                b.t[n + 2] = t[n + 5] + 1;
                b.t[n + 3] = 17;
            } else {
                av = bl ? t[n + 4] + 10 : n4;
                b.t[n + 2] = n3 + (av >> 1);
                b.t[n + 3] = 2 | n7;
            }
        }
        b.t[n + 6] = av - 1;
        at = 45;
    }

    private static final void i(int n) {
        if (t[(n *= 7) + 4] > t[n + 6]) {
            if (at == 0) {
                int n2 = t[n + 2];
                if (q % 2 == 0) {
                    --n2;
                }
                if (n2 + t[n + 4] < t[n + 5] + 1) {
                    n2 = t[n + 5] + t[n + 6];
                }
                b.t[n + 2] = n2;
                return;
            }
            --at;
        }
    }

    private static final void q() {
        b.h();
        b.d[0] = b.a(0);
        b.d[1] = b.a(1);
        System.gc();
    }

    private static final void r() {
        b.a("/k");
        I = (c & 1 << ad) != 0 ? b.a(c[ad][0], c[ad][1]) : b.a(31681, 254);
        b.b();
    }

    public static final boolean a(boolean bl) {
        if (16 == a) {
            if (bl) {
                if (j == (g.d & 3)) {
                    switch (I) {
                        case 4: {
                            e = 3 <= g.c[0] - g.c[1];
                            break;
                        }
                        case 1: 
                        case 2: 
                        case 3: {
                            e = I - 1 + 2 <= g.c[0];
                            break;
                        }
                        default: {
                            e = true;
                            break;
                        }
                    }
                } else {
                    e = false;
                }
                b.b(90);
                return true;
            }
            if (H < g.c) {
                e = false;
                b.b(90);
                return true;
            }
        }
        return false;
    }

    private static final void a(byte[] byArray, int n, int n2) {
        b.a(n, n2);
        for (n = 0; n < byArray.length; ++n) {
            byArray[n] = -1;
        }
        for (n = 0; n < n2; ++n) {
            byArray[b.a[n] & 0xFF] = (byte)n;
        }
    }

    public static final void a(d d2, byte[] byArray) {
        c = d2;
        k = byArray;
        d = d2.b(0, 0);
    }

    public static final int a(char c2) {
        return c.a(0, k[c2]);
    }

    public static final int a(String string) {
        if (string == null) {
            return 0;
        }
        int n = string.length();
        if (n == 0) {
            return 0;
        }
        char[] cArray = new char[n];
        string.getChars(0, n, cArray, 0);
        int n2 = 0;
        int n3 = n;
        while (n3-- > 0) {
            char c2 = cArray[n3];
            if (c2 != ' ' && c2 != '|') {
                if ((c2 = k[c2]) == '\uffffffff') {
                    c2 = k[90];
                }
                n2 += c.a(0, c2);
                continue;
            }
            n2 += 4;
        }
        return n2 - (n - 1);
    }

    private static final String[] a(char c2, int n) {
        String[] stringArray = new String[n];
        Object object = new DataInputStream(a.a.getClass().getResourceAsStream('/' + String.valueOf(c2)));
        int n2 = 0;
        for (int j = 0; j < n; ++j) {
            try {
                stringArray[j] = ((DataInputStream)object).readUTF();
                if (j != 176) continue;
                n2 = 1;
                continue;
            }
            catch (Throwable throwable) {
                return zCamera.labels(null);
            }
        }
        try {
            if (n2 == 1) {
                String string = null;
                switch (b[4]) {
                    case 0: {
                        string = "gmg_en.txt";
                        break;
                    }
                    case 1: {
                        string = "gmg_fr.txt";
                        break;
                    }
                    case 2: {
                        string = "gmg_de.txt";
                        break;
                    }
                    case 3: {
                        string = "gmg_es.txt";
                        break;
                    }
                    case 4: {
                        string = "gmg_it.txt";
                        break;
                    }
                    case 5: {
                        string = "gmg_pt.txt";
                        break;
                    }
                    default: {
                        string = "gmg_en.txt";
                    }
                }
                object = new DataInputStream(a.a.getClass().getResourceAsStream("/" + string)).readUTF();
                b.a((String)object);
                b.a(a, c);
                object = ((String)object).trim();
                if (((String)object).indexOf(124, 0) > -1) {
                    ((String)object).replace('|', ' ');
                }
                n2 = ((String)object).length();
                int n3 = 0;
                int n4 = 0;
                String string2 = "";
                while (n3 < n2) {
                    int n5 = n2;
                    int n6 = n3 - 1;
                    n6 = ((String)object).indexOf(32, n6 + 1);
                    boolean bl = false;
                    if (n6 == -1) {
                        bl = true;
                        n6 = n5;
                    } else {
                        bl = false;
                    }
                    String string3 = "";
                    if (n3 >= 0 && n6 <= ((String)object).length() && n3 <= n6) {
                        string3 = ((String)object).substring(n3, n6);
                    }
                    n3 = b.a(string3);
                    if (n4 > 0) {
                        if (n4 + n3 + 5 < 240 * J / 100) {
                            string2 = string2 + " ";
                            n4 += 5;
                        } else {
                            string2 = string2 + "|";
                            n4 = 0;
                            if (n3 + 5 >= 240 * J / 100) {
                                if (string3.equals("Weltmeisterschaft")) {
                                    string3 = "Weltmeister-";
                                    n6 -= 7;
                                }
                                if (string3.equals("Mittelfeldspielern")) {
                                    string3 = "Mittelfeld-";
                                    n6 -= 9;
                                }
                                if (string3.equals("ausschlaggebender")) {
                                    string3 = "ausschlagge-";
                                    n6 -= 7;
                                }
                                if (string3.equals("Au\u00c3\u0178enverteidigern")) {
                                    string3 = "Au\u00c3\u0178envertei-";
                                    n6 -= 7;
                                }
                            }
                        }
                    }
                    string2 = string2 + string3;
                    if (bl) {
                        string2 = string2 + "|";
                        n4 = 0;
                    } else {
                        n4 += n3;
                    }
                    n3 = n6 + 1;
                }
                stringArray[176] = string2 = string2.substring(0, string2.length() - 1);
            }
        }
        catch (Throwable throwable) {
            return zCamera.labels(stringArray);
        }
        return zCamera.labels(stringArray);
    }

    private static final int a(String string, char c2) {
        c2 = '\u0000';
        int n = 0;
        do {
            n = string.indexOf(124, n);
            c2 = (char)(c2 + 1);
            if (n == -1) continue;
            ++n;
        } while (n != -1);
        return c2;
    }

    public static final int b(String string) {
        return b.a(string, '|') * (d + 4) - 4;
    }

    private static final String a(StringBuffer stringBuffer, int n) {
        n = stringBuffer.length();
        int n2 = 0;
        int n3 = n;
        for (int j = 1; n != j; ++j) {
            if (' ' == stringBuffer.charAt(j)) {
                n3 = j;
            }
            if (222 >= b.a(stringBuffer.toString().substring(n2, j + 1))) continue;
            stringBuffer.setCharAt(n3, '|');
            n2 = n3 + 1;
        }
        return stringBuffer.toString();
    }

    private static final void j(int n) {
        int n2 = n * 7;
        b.a(a[t[n2]], '|', t[n2 + 1], t[n2 + 2], t[n2 + 3], n);
    }

    public static final void a(String string, char c2, int n, int n2, int n3, int n4) {
        int n5;
        c2 = (char)b.a(string, '|');
        int n6 = string.length();
        int n7 = 0;
        if ((n3 & 0x42) != 0) {
            n2 -= c2 * d + (c2 - '\u0001' << 2) >> 1;
        } else if ((n3 & 0x20) != 0) {
            n2 -= c2 * d + (c2 - '\u0001' << 2);
        }
        n3 ^= n3 & 0x32;
        if (n4 == -1) {
            n4 = 0;
            n5 = 320;
        } else {
            c2 = (char)(n4 * 7);
            n4 = t[c2 + 5];
            n5 = t[c2 + 6];
        }
        zCamera.clip(a, 0, n4, 240, n5);
        while (n7 < n6 && n2 < n4 + n5) {
            int n8 = string.indexOf(124, n7);
            c2 = (char)n8;
            if (n8 == -1) {
                c2 = (char)n6;
            }
            if (n2 + d >= n4) {
                b.a(string.substring(n7, c2), n, n2, n3 | 0x10);
            }
            n7 = c2 + '\u0001';
            n2 += d + 4;
        }
        zCamera.clip(a, 0, 0, 240, 320);
    }

    public static final void a(String string, int n, int n2, int n3) {
        int n4;
        int n5 = string.length();
        char[] cArray = new char[n5];
        int[][] nArray = new int[n5][2];
        int n6 = 0;
        string.getChars(0, n5, cArray, 0);
        for (n4 = 0; n4 < n5; ++n4) {
            if (cArray[n4] != ' ' && cArray[n4] != '|') {
                int n7 = k[cArray[n4] & 0xFF];
                if (n7 == -1) {
                    n7 = k[90];
                }
                nArray[n4][0] = n7;
                nArray[n4][1] = c.a(0, n7);
                n6 += nArray[n4][1];
                continue;
            }
            nArray[n4][0] = -1;
            nArray[n4][1] = 4;
            n6 += 4;
        }
        n6 -= n5 - 1;
        if ((n3 & 0x42) != 0) {
            n2 -= d >> 1;
        } else if ((n3 & 0x20) != 0) {
            n2 -= d;
        }
        if ((n3 & 1) != 0) {
            n -= n6 >> 1;
        } else if ((n3 & 8) != 0) {
            n -= n6;
        }
        for (n4 = 0; n4 < n5; ++n4) {
            if (nArray[n4][0] != -1) {
                int n8 = nArray[n4][0];
                d d2 = c;
                c.a = n8;
                d2.d = d2.b + d2.a * (4 * d2.i);
                c.a(n, n2, 0, false);
            }
            n += nArray[n4][1] + -1;
        }
    }

    private static final byte[] a() {
        int n = a.getAppProperty("MIDlet-Version").hashCode();
        byte[] byArray = new byte[21];
        byte[] byArray2 = byArray;
        byArray[0] = n >> 24;
        byArray2[1] = (byte)(n >> 16);
        byArray2[2] = (byte)(n >> 8);
        byArray2[3] = (byte)n;
        byArray2[4] = c;
        byArray2[5] = (byte)b[4];
        byArray2[6] = (byte)(b[10] + (b[8] << 1) + (b[2] << 2) + (b[0] << 4));
        byArray2[7] = a;
        byArray2[8] = e;
        byArray2[9] = (byte)C;
        byArray2[10] = d;
        byArray2[11] = (byte)(D >> 8);
        byArray2[12] = (byte)D;
        byArray2[13] = (byte)(E >> 8);
        byArray2[14] = (byte)E;
        byArray2[15] = (byte)(F >> 8);
        byArray2[16] = (byte)F;
        byArray2[17] = (byte)(G >> 8);
        byArray2[18] = (byte)G;
        byArray2[19] = (byte)(c >> 8);
        byArray2[20] = (byte)c;
        return byArray2;
    }

    public static final void f() {
        b.a("cnf", b.a(), 21);
    }

    private static final void s() {
        byte[] byArray = new byte[262];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)M;
        byArray2[1] = (byte)(d >> 8);
        byArray2[2] = (byte)d;
        int n = a[j][3];
        byArray2[3] = (byte)(n >> 16);
        byArray2[4] = (byte)(n >> 8);
        byArray2[5] = (byte)n;
        n = 6;
        int n2 = 54;
        for (int j = 0; j < 16; ++j) {
            int n3 = C[j];
            byArray2[n++] = (byte)(n3 >> 16);
            byArray2[n++] = (byte)(n3 >> 8);
            byArray2[n++] = (byte)n3;
            if (i[j] != null) {
                byte[] byArray3 = i[j].getBytes();
                n3 = byArray3.length;
                byArray2[n2++] = (byte)n3;
                System.arraycopy(byArray3, 0, byArray2, n2, n3);
            } else {
                ++n2;
                n3 = 0;
            }
            n2 += n3;
        }
        b.a("et", byArray2, 262);
        d = (byte)(d | 0x20);
        b.f();
    }

    private static final void t() {
        d = (byte)(d & 0xFFFFFFDF);
        C &= 0xFFFFFFFB;
        String string = "et";
        try {
            RecordStore.deleteRecordStore((String)string);
        }
        catch (Throwable throwable) {}
        b.f();
    }

    private static final byte[] a(boolean bl) {
        int n;
        byte[] byArray = new byte[25];
        b.a("/m");
        b.a(5476, 911);
        b.c();
        ae = a[p[0]] & 0xFF;
        int n2 = p[0] + 1;
        b.a("/o");
        b.b(0, 23180);
        b.c();
        int[] nArray = new int[5];
        int[] nArray2 = new int[5];
        for (n = 0; n < 5; ++n) {
            nArray2[n] = i.c(0, ae);
        }
        n = 0;
        for (int j = 0; j < ae; ++j) {
            for (int k = 0; k < 5; ++k) {
                if (nArray2[k] != j) continue;
                nArray[n++] = (a[n2++] & 0xFF) << 8 | a[n2++] & 0xFF;
            }
        }
        b.b();
        int[] nArray3 = nArray;
        int n3 = 0;
        for (int j = 0; j < 5; ++j) {
            byArray[n3] = (byte)j;
            byArray[n3 + 1] = (byte)(nArray3[j] >> 8);
            byArray[n3 + 2] = (byte)nArray3[j];
            if (bl) {
                byArray[n3 + 3] = (byte)(f[j] >> 8);
                byArray[n3 + 4] = (byte)f[j];
            } else {
                byArray[n3 + 3] = (byte)(g[j] >> 8);
                byArray[n3 + 4] = (byte)g[j];
            }
            n3 += 5;
        }
        return byArray;
    }

    private static final void f(boolean bl) {
        byte[] byArray = bl ? b.a("fgc") : b.a("fkc");
        B = new int[15];
        int n = 0;
        for (int j = 0; j < 25; j += 5) {
            b.B[n] = byArray[j];
            b.B[n + 1] = ((byArray[j + 1] & 0xFF) << 8) + (byArray[j + 2] & 0xFF);
            b.B[n + 2] = ((byArray[j + 3] & 0xFF) << 8) + (byArray[j + 4] & 0xFF);
            n += 3;
        }
    }

    private static final void a(byte by) {
        int n;
        f = false;
        S = 0;
        O = 0;
        Q = 0;
        f = 0;
        w = null;
        if ((a & 0x1400) != 0) {
            int n2;
            if (a < 6) {
                f = (byte)(f | 1);
                switch (a) {
                    default: {
                        n = 32;
                        N = 7;
                        T = 3;
                        O = 3;
                        break;
                    }
                    case 3: {
                        n = 16;
                        N = 6;
                        T = 2;
                        O = 3;
                        break;
                    }
                    case 4: {
                        n = 32;
                        N = 10;
                        T = 1;
                        O = 6;
                        f = (byte)(f | 6);
                        break;
                    }
                    case 5: {
                        n = 48;
                        Q = 8;
                        N = 11;
                        T = 1;
                        O = 6;
                        f = (byte)(f | 6);
                    }
                }
                if (by != -1) {
                    f = by;
                }
                if ((f & 1) != 0) {
                    n2 = 7;
                    P = n;
                    m = new byte[P];
                    by = (byte)P;
                    while (true) {
                        byte by2 = by;
                        by = (byte)(by - 1);
                        if (by2 <= 0) break;
                        b.m[by] = by;
                    }
                    if ((f & 2) != 0) {
                        o = new byte[(P >> 2) * 18];
                    }
                    b.b[14] = 0;
                } else {
                    n2 = 3;
                    n = (n >> 1) + Q;
                    Q = 0;
                    if ((f & 0x20) != 0) {
                        P = M >= N - 2 ? n >> N - 2 - O : n >> M - O;
                        m = new byte[P];
                    } else {
                        P = n;
                    }
                    b.b[14] = (f & 4) == 0 ? 1 : 0;
                }
            } else {
                n2 = 3;
                n = 16;
                P = 16;
                N = 4;
                T = 3;
                b.b[14] = 1;
            }
            by = (byte)(n * n2);
        } else {
            if (a == 2048) {
                n = 16;
                by = (byte)112;
                N = 15;
                g = false;
                v = new int[16];
                m = new byte[16];
                int n3 = 16;
                while (n3-- > 0) {
                    b.m[n3] = (byte)n3;
                }
                h = false;
            } else {
                if (a >= 6) {
                    n = 20;
                    N = 38;
                    f = (byte)(f | 4);
                } else {
                    n = 16;
                    N = 15;
                }
                by = (byte)(n * 7);
                m = new byte[n];
                int n4 = n;
                while (n4-- > 0) {
                    b.m[n4] = (byte)n4;
                }
            }
            P = n;
            T = 0;
            b.b[14] = 0;
        }
        R = n + Q;
        u = new int[R * 3];
        b = new short[by];
    }

    private static final void u() {
        u = null;
        b = null;
        m = null;
        e = null;
        n = null;
        o = null;
        v = null;
        w = null;
        f = 0;
        h = false;
        g = false;
    }

    private static final int a() {
        switch (a) {
            case 0: 
            case 2: {
                return 0;
            }
            case 3: {
                return 8;
            }
            case 6: {
                return 2;
            }
            case 7: {
                return 1;
            }
            case 8: {
                return 4;
            }
            case 9: {
                return 3;
            }
        }
        return -1;
    }

    private static final void a(int n, int n2, String[] stringArray, int[] nArray, int n3) {
        if (n == n3) {
            L = n2;
        }
        stringArray[n2] = g[n];
        nArray[n2 *= 3] = u[n *= 3];
        nArray[n2 + 1] = u[n + 1];
        nArray[n2 + 2] = u[n + 2];
    }

    private static final void a(int n, String[] stringArray, int[] nArray) {
        P = n;
        Q = 0;
        R = P + Q;
        g = stringArray;
        u = nArray;
        b = new short[n * 3];
    }

    private static final String a(int n) {
        try {
            int n2 = ((a[n += 149] & 0xFF) << 8 | a[n + 1] & 0xFF) + 2;
            n += n2;
            n2 = ((a[n] & 0xFF) << 8 | a[n + 1] & 0xFF) + 2;
            return DataInputStream.readUTF(new DataInputStream(new ByteArrayInputStream(a, n, n2)));
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static final void v() {
        if (g != null) {
            return;
        }
        b.a("/o");
        b.a(0, 23180);
        b.c();
        g = new String[R];
        for (int j = 0; j < R; ++j) {
            b.g[j] = b.a(u[j * 3]);
        }
        b.b();
    }

    private static final void a(int n, int n2, int[] nArray) {
        int n3;
        n = u[n * 3 + 2];
        n2 = u[n2 * 3 + 2];
        int n4 = 5;
        int n5 = 5;
        for (n3 = 0; n3 < 5; ++n3) {
            n4 += n >> (n3 << 2) & 0xF;
            n5 += n2 >> (n3 << 2) & 0xF;
        }
        n3 = i.c(0, 6) == 5 ? i.c(0, 3) : 0;
        n = n4 + n5 >> 1;
        if ((n = i.c(0, n4 + n5 + n)) < n4) {
            n2 = i.c(0, 2);
            n = n2 + 1 + i.c(0, 3 - n2 + n3);
        } else if (n < n4 + n5) {
            n = i.c(0, 2);
            n2 = n + 1 + i.c(0, 3 - n + n3);
        } else {
            n2 = n = i.c(0, 2);
        }
        nArray[0] = n;
        nArray[1] = n2;
        if (n != 0) {
            while (n-- > 0) {
                int n6 = 4 + i.c(0, 3);
                nArray[n6] = nArray[n6] + 1;
            }
        }
        if (n2 != 0) {
            n = n2;
            while (n-- > 0) {
                int n7 = 7 + i.c(0, 3);
                nArray[n7] = nArray[n7] + 1;
            }
        }
    }

    private static final void g(boolean bl) {
        String string;
        if (a == 1024 || bl) {
            d = (byte)(d & 0xFFFFFFFD);
            D = 0;
            string = "cup";
            try {
                RecordStore.deleteRecordStore((String)string);
            }
            catch (Throwable throwable) {}
        }
        if (a == 512 || bl) {
            d = (byte)(d & 0xFFFFFFFE);
            E = 0;
            string = "lg";
            try {
                RecordStore.deleteRecordStore((String)string);
            }
            catch (Throwable throwable) {}
        }
        if (a == 2048 || bl) {
            d = (byte)(d & 0xFFFFFFFB);
            F = 0;
            string = "sc";
            try {
                RecordStore.deleteRecordStore((String)string);
            }
            catch (Throwable throwable) {}
        }
        if (a == 4096 || bl) {
            d = (byte)(d & 0xFFFFFFF7);
            G = 0;
            string = "uefa";
            try {
                RecordStore.deleteRecordStore((String)string);
            }
            catch (Throwable throwable) {}
        }
        b.f();
    }

    private static final String a(int n, int n2, String string) {
        if ((f & 1) != 0 && M < n2) {
            return a[88] + " - " + string;
        }
        if (n == 1) {
            return a[83];
        }
        String string2 = "1/" + String.valueOf(n) + ' ' + a[83];
        if ((f & 4) != 0) {
            if ((f & 8) != 0) {
                return string2 + " - " + a[87];
            }
            return string2 + " - " + a[86];
        }
        return string2;
    }

    private static final void w() {
        int n;
        int n2;
        int n3 = 0;
        byte[] byArray = a == 1024 ? b.a("cup") : (a == 512 ? b.a("lg") : (a == 2048 ? b.a("sc") : b.a("uefa")));
        a = (byArray[0] & 0xF0) >> 4;
        ++n3;
        b.b[2] = byArray[0] & 0xF;
        ++n3;
        M = byArray[1] & 0xFF;
        ++n3;
        f = byArray[2];
        b.a(f);
        ++n3;
        L = byArray[3] & 0xFF;
        b.a("/o");
        b.a(0, 23180);
        b.c();
        g = new String[R];
        for (n2 = 0; R != n2; ++n2) {
            n = (byArray[n3++] & 0xFF) << 8 | byArray[n3++] & 0xFF;
            int n4 = n2 * 3;
            b.u[n4] = n;
            b.u[n4 + 1] = a[n] & 0xFF;
            b.u[n4 + 2] = (a[n + 113] & 0xFF) << 16 | (a[n + 113 + 1] & 0xFF) << 8 | a[n + 113 + 2] & 0xFF;
            b.g[n2] = b.a(n);
        }
        b.b();
        if ((a & 0x1400) != 0) {
            if ((f & 1) != 0) {
                if ((f & 2) != 0) {
                    for (n2 = 0; n2 < o.length; ++n2) {
                        b.o[n2] = byArray[n3++];
                    }
                }
                n3 = b.a(byArray, n3);
            } else {
                if ((f & 0x20) != 0) {
                    for (n2 = 0; n2 < m.length; ++n2) {
                        b.m[n2] = byArray[n3++];
                    }
                }
                for (n2 = 0; R != n2; ++n2) {
                    n = n2 * 3;
                    b.b[n] = (short)(byArray[n3++] & 0xFF);
                    b.b[n + 1] = (short)(byArray[n3++] & 0xFF);
                    b.b[n + 2] = (short)(byArray[n3++] & 0xFF);
                }
            }
        } else {
            if (a != 512) {
                for (n2 = 0; P != n2; ++n2) {
                    b.v[n2] = (byArray[n3++] & 0xFF) << 8 | byArray[n3++] & 0xFF;
                }
                if (byArray[n3++] == 15) {
                    g = true;
                }
            }
            n3 = b.a(byArray, n3);
        }
        n = byArray[n3++] & 0xFF;
        if (n != 0) {
            w = new int[n];
            for (n2 = 0; n != n2; ++n2) {
                b.w[n2] = (byArray[n3++] & 0xFF) << 24 | (byArray[n3++] & 0xFF) << 16 | (byArray[n3++] & 0xFF) << 8 | byArray[n3++] & 0xFF;
            }
        }
        if ((f & 1) != 0) {
            n2 = P >> 2;
            for (n = 0; n2 != n; ++n) {
                int n5 = n << 2;
                b.i(n5, n5 + 4);
            }
        } else if ((a & 0xA00) != 0) {
            b.i(0, P);
            if (a == 2048 && M == N && (!g && (m[0] == L || m[1] == L) || g && (m[15] == L || m[14] == L))) {
                h = true;
            }
        }
        if (a == 4096) {
            r = null;
            b.j();
        }
    }

    private static final void a(int n, int n2, int n3) {
        a.drawImage(G, n, n2, n3);
    }

    private static final void h(boolean n) {
        if ((f & 4) == 0 || (f & 8) != 0) {
            ++M;
        }
        if (M == N - 1) {
            f = (byte)(f & 0x20);
            b.b[14] = 1;
        }
        if (n != 0 && (f & 0x18) == 24) {
            int n2;
            int n3;
            n = P >> 1;
            int[] nArray = new int[n];
            int n4 = 0;
            for (n3 = 0; n3 < P; ++n3) {
                n2 = m[n3];
                if (b[n2 * 3] != M - O) continue;
                nArray[n4++] = n2;
            }
            m = new byte[n];
            for (n3 = 0; n3 < n; ++n3) {
                while ((n2 = nArray[n4 = i.c(0, n)]) == -1) {
                }
                nArray[n4] = -1;
                b.m[n3] = (byte)n2;
            }
            P = n;
        }
        if ((f & 0x10) != 0 && M == N - 2) {
            f = (byte)(f & 0xFFFFFFEF);
        }
        if ((f & 4) != 0) {
            f = (byte)(f & 0xFFFFFFF7 | f & 8 ^ 8);
            return;
        }
        f = (byte)(f & 0xFFFFFFF7);
    }

    private static final int d(int n) {
        if (n == L) {
            return 0x99DDEE;
        }
        return 0xEEEEEE;
    }

    private static final void b(int n, int n2, int n3, int n4, int n5, boolean bl) {
        int n6 = n4;
        if ((f & 0x20) != 0) {
            n6 = m[n6];
        }
        if ((n6 = b[n6 * 3] - (N - O - (T + 1))) > 0) {
            a.setColor(0xFF0000);
            for (int j = 0; j < n6; ++j) {
                if (j >= n5) {
                    if (!bl) {
                        a.fillRect(n, n2, 37, 1);
                        continue;
                    }
                    a.fillRect(n - 37, n2, 37, 1);
                    continue;
                }
                if (bl) {
                    n -= 7;
                }
                a.fillRect(n, n2, 7, 1);
                if (!bl) {
                    n += 7;
                }
                if ((n4 & 1 << j) != 0) {
                    a.drawLine(n, n2, n, n2 - n3);
                    n2 -= n3;
                } else {
                    a.drawLine(n, n2, n, n2 + n3);
                    n2 += n3;
                }
                n3 <<= 1;
            }
        }
    }

    private static final void c(int n, int n2, int n3, int n4, int n5, boolean bl) {
        int n6 = 128 >> n4;
        int n7 = n2 - (n6 >> 1);
        a.setColor(0x666666);
        a.drawLine(n, n7, n, n2 += n6 >> 1);
        if (!bl) {
            n -= 7;
        }
        a.fillRect(n, n7, 7, 1);
        a.fillRect(n, n2, 7, 1);
        if (bl) {
            n += 7;
        }
        n3 <<= 1;
        if (++n4 >= n5) {
            if (bl) {
                n3 += 1 << n5;
            }
            n4 = n3++;
            b.b(n, n7, n6 >> 1, n4, n5, bl);
            b.b(n, n2, n6 >> 1, n3, n5, bl);
            if (!bl) {
                n -= 23;
            }
            n5 = n7 - 8;
            n2 -= 8;
            if ((f & 0x20) != 0) {
                n4 = m[n4];
                n3 = m[n3];
            }
            a.setColor(b.d(n4));
            a.drawRect(n, n5, 22, 15);
            b.b(n + 1, n5 + 1, u[n4 * 3 + 1], 0);
            a.setColor(b.d(n3));
            a.drawRect(n, n2, 22, 15);
            b.b(n + 1, n2 + 1, u[n3 * 3 + 1], 0);
            return;
        }
        b.c(n, n7, n3, n4, n5, bl);
        b.c(n, n2, n3 + 1, n4, n5, bl);
    }

    private static final void a(int n, int n2, short s, short s2) {
        short s3;
        int n3;
        if (n < n2) {
            n3 = n;
            s3 = s;
            n = n2;
            n2 = s2;
            s = -s2;
        } else {
            n3 = n2;
            s3 = s2;
            n2 = s;
            s = s2;
        }
        int n4 = n3 >> 2;
        s2 = (short)n4;
        n = n4 * 18 + i[n3 - (s2 << 2)] + (n - n3 - 1) * 3;
        if (s3 > n2) {
            int n5 = n;
            o[n5] = (byte)(o[n5] + 3);
        } else if (s3 < n2) {
            int n6 = n;
            o[n6] = (byte)(o[n6] - 3);
        }
        int n7 = n + 1;
        o[n7] = (byte)(o[n7] + (byte)(s3 - n2));
        int n8 = n + 2;
        o[n8] = (byte)(o[n8] + s);
    }

    public static final boolean a() {
        return (f & 0xE) == 14;
    }

    public static final int a(int n, int n2, int[] nArray) {
        int n3;
        int n4 = 0;
        int n5 = 0;
        if (nArray != null) {
            n4 = nArray[0];
            n5 = nArray[1];
        }
        if ((n3 = b[n + 1] + b[n + 2] + n4 - (b[n2 + 1] + b[n2 + 2] + n5)) > 0) {
            return 0;
        }
        if (n3 < 0) {
            return 1;
        }
        if ((n = b[n + 2] - (b[n2 + 2] + n5)) > 0) {
            return 32;
        }
        if (n < 0) {
            return 33;
        }
        return -1;
    }

    private static final void i(int n, int n2) {
        int n3 = 0;
        for (int j = n; n2 != j; ++j) {
            short s = -1;
            int n4 = -128;
            int n5 = -1;
            int n6 = -1;
            for (int k = n; n2 != k; ++k) {
                int n7;
                if ((n3 & 1 << k) != 0) continue;
                int n8 = k * 7;
                short s2 = b[n8];
                int n9 = b[n8 + 6];
                n8 = b[n8 + 4];
                if (s2 > s) {
                    s = s2;
                    n4 = n9;
                    n5 = n8;
                    n6 = k;
                    continue;
                }
                if (s2 != s) continue;
                s = s2;
                int n10 = k;
                int n11 = n6;
                if ((f & 2) != 0 && M == O - 1 && (o[n11 = (n7 = n11 >> 2) * 18 + i[n11 - (n7 << 2)] + (n10 - n11 - 1) * 3] < 0 || o[n11 + 1] < 0 || o[n11 + 2] < 0) || n9 > n4) {
                    n4 = n9;
                    n5 = n8;
                    n6 = k;
                    continue;
                }
                if (n9 != n4) continue;
                n4 = n9;
                if (n8 <= n5) continue;
                n5 = n8;
                s = s2;
                n6 = k;
            }
            b.m[j] = (byte)n6;
            n3 |= 1 << n6;
        }
    }

    private static final void b(int n, int n2, short s, short s2) {
        int n3 = n + 4;
        b[n3] = (short)(b[n3] + s);
        int n4 = n + 5;
        b[n4] = (short)(b[n4] + s2);
        int n5 = n + 6;
        b[n5] = (short)(b[n5] + s);
        int n6 = n + 6;
        b[n6] = (short)(b[n6] - s2);
        int n7 = n2 + 4;
        b[n7] = (short)(b[n7] + s2);
        int n8 = n2 + 5;
        b[n8] = (short)(b[n8] + s);
        int n9 = n2 + 6;
        b[n9] = (short)(b[n9] + s2);
        int n10 = n2 + 6;
        b[n10] = (short)(b[n10] - s);
        if (s > s2) {
            int n11 = n + 1;
            b[n11] = (short)(b[n11] + 1);
            int n12 = n;
            b[n12] = (short)(b[n12] + 3);
            int n13 = n2 + 3;
            b[n13] = (short)(b[n13] + 1);
            return;
        }
        if (s2 > s) {
            int n14 = n2 + 1;
            b[n14] = (short)(b[n14] + 1);
            int n15 = n2;
            b[n15] = (short)(b[n15] + 3);
            int n16 = n + 3;
            b[n16] = (short)(b[n16] + 1);
            return;
        }
        int n17 = n2 + 2;
        b[n17] = (short)(b[n17] + 1);
        int n18 = n2;
        b[n18] = (short)(b[n18] + 1);
        int n19 = n + 2;
        b[n19] = (short)(b[n19] + 1);
        int n20 = n;
        b[n20] = (short)(b[n20] + 1);
    }

    private static final byte[] a(int n) {
        int n2;
        int n3 = n << 1;
        byte[] byArray = new byte[n];
        byte[] byArray2 = new byte[n];
        byte[] byArray3 = new byte[n3];
        byte by = (byte)(n3 - M % n3);
        byArray[0] = 0;
        for (n2 = 1; n2 < n; ++n2) {
            if (by == n3) {
                by = 1;
            }
            byte by2 = by;
            by = (byte)(by + 1);
            byArray[n2] = by2;
        }
        n2 = n;
        while (n2-- > 0) {
            if (by == n3) {
                by = 1;
            }
            byte by3 = by;
            by = (byte)(by + 1);
            byArray2[n2] = by3;
        }
        for (n2 = 0; n2 < n; ++n2) {
            n3 = n2 << 1;
            if ((f & 8) != 0) {
                byArray3[n3] = byArray2[n2];
                byArray3[n3 + 1] = byArray[n2];
                continue;
            }
            byArray3[n3] = byArray[n2];
            byArray3[n3 + 1] = byArray2[n2];
        }
        return byArray3;
    }

    private static final int a(byte[] byArray, int n) {
        for (int j = 0; P != j; ++j) {
            short s = (short)(byArray[n++] & 0xFF);
            short s2 = (short)(byArray[n++] & 0xFF);
            short s3 = (short)((byArray[n++] & 0xFF) << 8 | byArray[n++] & 0xFF);
            short s4 = (short)((byArray[n++] & 0xFF) << 8 | byArray[n++] & 0xFF);
            int n2 = j * 7;
            b.b[n2 + 1] = s;
            b.b[n2 + 2] = s2;
            b.b[n2 + 4] = s3;
            b.b[n2 + 5] = s4;
            b.b[n2 + 3] = (short)(M - s - s2);
            b.b[n2] = (short)(s * 3 + s2);
            b.b[n2 + 6] = (short)(s3 - s4);
        }
        return n;
    }

    private static final int b(byte[] byArray, int n) {
        for (int j = 0; P != j; ++j) {
            int n2 = j * 7;
            byArray[n++] = (byte)b[n2 + 1];
            byArray[n++] = (byte)b[n2 + 2];
            short s = b[n2 + 4];
            byArray[n++] = (byte)(s >> 8);
            byArray[n++] = (byte)s;
            s = b[n2 + 5];
            byArray[n++] = (byte)(s >> 8);
            byArray[n++] = (byte)s;
        }
        return n;
    }

    private static final void i(boolean bl) {
        if (w == null) {
            return;
        }
        int n = w.length;
        int n2 = 0;
        for (int j = 0; j < n; ++j) {
            byte by;
            int n3 = w[j];
            if (bl && ((by = (byte)((n3 & 0x700000) >> 20)) & 4) != 4 && (by & 3) != 3) {
                n3 &= 0xFF8FFFFF;
            }
            if ((n3 & 0xFFF00000) == 0) continue;
            b.w[n2++] = n3;
        }
        int[] nArray = new int[n2];
        System.arraycopy(w, 0, nArray, 0, n2);
        w = nArray;
    }

    private static final void x() {
        int n = a[j][0];
        int n2 = a[k][0];
        int n3 = g.a[0] != null ? g.c[0] + g.c[1] : 0;
        for (int j = 0; n3 + 16 != j; ++j) {
            int n4;
            int n5;
            int n6;
            if (j < 16) {
                n6 = b.a[b.af + j].c;
                if (n6 == 0) continue;
                n5 = (n << 4) + b.a[b.af + j].e;
                if ((n6 & 4) == 4 || (n6 & 3) == 3) {
                    n6 = 0;
                } else if ((n6 & 0x10) != 0) {
                    n6 = 4;
                } else {
                    if ((n6 & 1) != 0) {
                        n6 |= 2;
                    }
                    n6 = (n6 & 8) != 0 ? (n6 |= 1) : (n6 &= 0xFFFFFFFE);
                }
                n6 = (n6 & 0xFFFFFFE7) << 20;
            } else {
                c c2 = g.a[j - 16];
                n5 = c2.a == b.j ? (n << 4) + c2.e : (n2 << 4) + c2.e;
                n6 = 0x800000;
            }
            if (w == null) {
                int[] nArray = new int[1];
                w = nArray;
                nArray[0] = n6 | n5;
                continue;
            }
            int n7 = n4 = w.length;
            while (n7-- > 0) {
                boolean bl = false;
                if ((w[n7] & 0xFFFFF) != n5) continue;
                if (j < 16) {
                    int n8 = n7;
                    w[n8] = w[n8] & 0xFF8FFFFF;
                    int n9 = n7;
                    w[n9] = w[n9] | n6;
                    break;
                }
                int n10 = n7;
                w[n10] = w[n10] + n6;
                break;
            }
            if (n7 >= 0) continue;
            int[] nArray = w;
            w = new int[n4 + 1];
            System.arraycopy(nArray, 0, w, 0, n4);
            b.w[n4] = n6 | n5;
        }
    }

    private static final void a(int[] nArray, int n, int n2) {
        if (nArray[0] == 0 && nArray[1] == 0) {
            return;
        }
        int n3 = w == null ? 0 : w.length;
        n = u[n * 3];
        n2 = u[n2 * 3];
        for (int j = 0; j < 6; ++j) {
            int n4;
            int n5 = nArray[j + 4];
            if (n5 == 0) continue;
            int n6 = j < 3 ? (n << 4) + 10 - j : (n2 << 4) + 10 - (j - 3);
            for (n4 = 0; n4 < n3; ++n4) {
                boolean bl = false;
                if ((w[n4] & 0xFFFFF) != n6) continue;
                int n7 = n4;
                w[n7] = w[n7] + (n5 << 23);
                break;
            }
            if (n4 != n3) continue;
            int[] nArray2 = w;
            w = new int[++n3];
            if (n4 != 0) {
                System.arraycopy(nArray2, 0, w, 0, n4);
            }
            b.w[n4] = n6 | n5 << 23;
        }
    }

    private static final void y() {
        if (w == null) {
            return;
        }
        int n = w.length;
        while (n-- > 1) {
            int n2 = w[n] >>> 23;
            int n3 = n;
            while (n3-- > 0) {
                int n4 = w[n3] >>> 23;
                if (n2 <= n4) continue;
                n2 = n4;
                n4 = w[n];
                b.w[n] = w[n3];
                b.w[n3] = n4;
            }
        }
    }

    public static final void d(int n, int n2) {
        a = a[n];
        h = n2;
        switch (n2) {
            case 1: {
                f = 36;
                U = 32;
                return;
            }
            case 2: {
                f = 36;
                U = 22;
                return;
            }
            case 4: {
                f = 36;
                U = 22 + b.b(a[g]) + 16;
                return;
            }
            case 3: {
                f = 81;
                U = 40;
                return;
            }
        }
        f = 54;
        U = 22;
    }

    public static final void a(int n, boolean bl) {
        if (0 == f) {
            return;
        }
        n = h == 3 ? 36 : (h == 4 ? -16 : 0);
        if (f - n <= 36) {
            int n2;
            int n3 = f - n >= 32 ? (36 - f + n) * U / 4 : (4 < f ? U : f * U / 4);
            int n4 = 160 - (n3 >> 1);
            n3 = n4 + n3;
            for (n2 = n4; n2 < n3; ++n2) {
                a.drawImage(a, 0, n2, 20);
            }
            if (4 < f && f - n < 32) {
                n2 = f - n >= 27 ? (32 - f + n << 7) / 5 : (9 < f ? 128 : (f - 4 << 7) / 5);
                a.setColor(0xFFFFFF);
                a.fillRect(240 - n2, n4 - 1, n2, 1);
                a.fillRect(240 - n2 + 2, n4 - 3, n2, 1);
                a.fillRect(0, n3, n2, 1);
                a.fillRect(0, n3 + 2, n2 - 2, 1);
                a.setColor(0xFFFFFF);
                a.fillRect(240 - n2 + 1, n4 - 2, n2, 1);
                a.fillRect(0, n3 + 1, n2 - 1, 1);
                if (9 < f && f - n < 27) {
                    switch (h) {
                        case 1: {
                            a.drawImage(g.a, 120, 160, 3);
                            break;
                        }
                        case 3: {
                            n = n4 + (d | 1);
                            n3 = n3 - 1 - d;
                            a.drawImage(a[0], 15, n, 3);
                            a.drawImage(a[1], 225, n3, 3);
                            b.a(h[0], 30, n, 6);
                            b.a(h[2], 210, n3, 10);
                            break;
                        }
                        case 4: {
                            b.a(d, l);
                            b.a(a, 120, n4 + 8, 17);
                            n = n4 + 16 + d;
                            b.a(a, c);
                            b.a(a[g], '|', 120, n, 17, -1);
                            break;
                        }
                        default: {
                            b.a(d, l);
                            b.a(a, 120, 160, 3);
                            b.a(a, c);
                        }
                    }
                }
            }
        }
        if (!bl || !g.a) {
            if (4 == h && 10 == f && 0 == (c[8 + j] & 0x1030)) {
                p = 319;
                o = -1;
                b.d();
                return;
            }
            if (4 == h && 10 == f) {
                a.a(2, false);
            }
            --f;
            if (32 == a) {
                if (0 == f) {
                    if (4 == h) {
                        if (0 == g.m || 7 == g.m || 11 == g.m) {
                            g.k();
                            return;
                        }
                    } else if (a[420] == a) {
                        g.n = ++g.m;
                        g.o = g.m;
                        if (7 < g.m) {
                            g.l();
                            return;
                        }
                        g.j();
                        return;
                    }
                } else if (27 == f && a[420] == a) {
                    a.a(9, false);
                }
            }
        }
    }

    private static final void k(int n) {
        am = n;
        n = k[(am << 1) + 1];
        for (int j = am; j < z; ++j) {
            if (k[(j << 1) + 1] <= n) continue;
            an = j;
            return;
        }
        an = z;
    }

    private static final void l(int n) {
        an = n;
        n = k[(an << 1) - 1];
        int n2 = an;
        while (n2-- > 0) {
            if (k[(n2 << 1) + 1] >= n) continue;
            am = n2 + 1;
            return;
        }
        am = 0;
    }

    private static final void a(int n, int n2, int n3, boolean bl) {
        if ((c[8] & 0x2008) != 0) {
            if (++X % n2 == 0) {
                X -= n2;
                return;
            }
            if (X >= n) {
                X -= n % n2;
                return;
            }
        } else if ((c[8] & 0x804) != 0) {
            if (X % n2 != 0) {
                --X;
                return;
            }
            if ((X += n2 - 1) >= n) {
                X = n - 1;
                return;
            }
        } else if ((c[8] & 0x8203) != 0) {
            if ((c[8] & 0x201) != 0) {
                if (X >= n2) {
                    if ((X -= n2) < am) {
                        am -= n2;
                    }
                } else {
                    if ((X += n2 * (n3 - 1)) >= n) {
                        X = bl || n3 > 4 ? n - 1 : (X -= n2);
                    }
                    if (n3 > 4) {
                        am = (n3 - 4) * n2;
                    }
                }
            } else if ((X += n2) < n) {
                if (X >= an) {
                    am += n2;
                }
            } else if ((bl || n3 > 4) && X < n3 * n2) {
                X = n - 1;
                if (n3 > 4) {
                    am = (n3 - 4) * n2;
                }
            } else {
                X %= n2;
                am = 0;
            }
            an = am + (n2 << 2);
        }
    }

    private static final void a(int n, int n2, boolean bl) {
        a.setColor(0x222222);
        if (bl) {
            a.drawImage(s, 18, n, 20);
            a.fillRect(33, n + 2, n2, 15);
            a.drawRegion(s, 0, 0, 15, 19, 3, n2 + 33, n, 20);
        }
        a.drawRegion(s, 0, 0, 15, 19, 2, 207, n, 20);
        a.fillRect(207 - n2, n + 2, n2, 15);
        a.drawRegion(s, 0, 0, 15, 19, 1, 192 - n2, n, 20);
    }

    private static final void d(int n, int n2, int n3, int n4, int n5, boolean bl) {
        Image image = u;
        Image image2 = v;
        int n6 = 0x222222;
        int n7 = 0xAAAAAA;
        int n8 = 0xFFFFFF;
        int n9 = 0xEEEEEE;
        int n10 = 0;
        n4 += n5;
        int n11 = 0;
        int n12 = n2;
        if (bl) {
            n11 = n5;
            n12 -= n4;
        }
        a.setColor(n6);
        a.fillRect(n12, n3, n4, 1);
        a.setColor(n7);
        a.fillRect(n12, n3 + 1, n4, 11);
        a.setColor(n8);
        a.fillRect(n12, n3 + 3, n4, 7);
        a.setColor(n9);
        a.fillRect(n12, n3 + 5, n4, 3);
        a.setColor(n7);
        a.fillRect(n2 - n11, n3 + 7, n5, 1);
        a.setColor(n10);
        a.fillRect(n2 - n11, n3 + 8, n5, 6);
        a.fillRect(n12, n3 + 12, n4, 2);
        a.setColor(n6);
        a.fillRect(n12, n3 + 14, n4, 1);
        if (!bl) {
            a.drawImage(image, n12 + n5, n3, 20);
            a.drawImage(image2, n12 + n4, n3, 20);
            return;
        }
        a.drawRegion(image, 0, 0, 17, 15, 2, n2 - 17 - n5, n3, 20);
        a.drawRegion(image2, 0, 0, 13, 15, 2, n12 - 13, n3, 20);
    }

    private static final void a(int n, int n2, int n3, int n4, int n5) {
        if (am > 0) {
            a.drawRegion(x, 0, 0, 11, 8, 1, n2, n3, 0x10 | n5);
        }
        if (an < n) {
            a.drawImage(x, n2, n4, 0x10 | n5);
        }
    }

    private static final void a(int n, int n2, int n3, int n4) {
        boolean bl = false;
        if (n == X) {
            bl = true;
        }
        if (!bl) {
            return;
        }
        n = a == 4 && i != 29 ? 1 : (a == 5 && i != 29 ? 2 : 0);
        zCamera.clip(a, n2, n4, 8, 8);
        a.drawImage(y, n2 - (n << 3), n4, 20);
        zCamera.clip(a, 0, 0, 240, 320);
        a.drawRegion(y, n << 3, 0, 8, 8, 2, n3, n4, 20);
    }

    private static final void j(int n, int n2) {
        if (r == null) {
            n = n2 >> 16 & 0xFF;
            int n3 = n2 >> 8 & 0xFF;
            int n4 = 0 - n;
            int n5 = 0 - n3;
            int n6 = 0 - (n2 &= 0xFF);
            for (int j = 0; j < 55; ++j) {
                int n7 = (j << 8) / 55;
                int n8 = (n7 * n4 >> 8) + n;
                int n9 = (n7 * n5 >> 8) + n3;
                n7 = (n7 * n6 >> 8) + n2;
                a.setColor(n8, n9, n7);
                a.fillRect(0, j, 240, 1);
                a.fillRect(0, 319 - j, 240, 1);
            }
            a.drawImage(g.ovBG("/Ervan/B/BG Suara.png"), 0, 0, 20);
            return;
        }
        a.drawImage(r, 0, 0, 20);
    }

    private static final void m(int n) {
        int n2;
        a.setColor(0);
        int n3 = V * 15 + 4;
        if (n % 2 != 0) {
            --n;
        }
        if (n < W) {
            n3 += W - n;
        }
        for (n2 = n; n2 < n + n3; n2 += 2) {
            a.fillRect(0, n2, 240, 1);
        }
        for (n2 = 0; n2 < 240; n2 += 2) {
            a.fillRect(n2, n, 1, n3);
        }
    }

    private static final void k(int n, int n2) {
        b.a(b, d);
        b.a(a[n], 120, n2, 3);
        b.a(a, c);
    }

    private static final void n(int n) {
        int n2 = W - 19;
        n2 = av != 0 ? (n2 -= av + 8 + 2) : (n2 -= 3);
        b.a(b, d);
        b.a(a[n], 120, n2 + 9, 3);
        b.a(a, c);
    }

    private static final void o(int n) {
        b.a[242] = (short)(a[242] & 0xFFFFFFFC | n);
    }

    private static final void l(int n, int n2) {
        n = n * 3 + 2;
        b.a[n] = (short)(a[n] & 0xFFFFF80F | n2 << 4);
    }

    private static final void m(int n, int n2) {
        b.a[n * 3] = (short)n2;
    }

    private static final void b(int n, boolean bl) {
        n = n * 3 + 2;
        if (bl) {
            int n2 = n;
            a[n2] = (short)(a[n2] | 0x8000);
            return;
        }
        int n3 = n;
        a[n3] = (short)(a[n3] & 0xFFFF7FFF);
    }

    private static final void a(int n, byte by, int n2) {
        if ((d & by) == 0) {
            b.l(n, n2);
            return;
        }
        b.l(n, 28);
    }

    private static final void p(int n) {
        int n2;
        int n3;
        if (c[0] == -1) {
            i = true;
            V = c[1];
            n3 = c[2];
            c = new short[V];
            for (n2 = 0; n2 < V; ++n2) {
                b.c[n2] = n3;
            }
        } else {
            i = false;
            V = c.length;
        }
        p = new byte[V];
        X = 0;
        for (n3 = 0; n3 < V; ++n3) {
            n2 = c[n3] * 3;
            if (X == n3) {
                if ((a[n2 + 2] & 0x8000) != 0) {
                    ++X;
                } else {
                    if ((a[n2 + 2] & 1) != 0) {
                        b.p[n3] = 4;
                        continue;
                    }
                    b.p[n3] = 20;
                    continue;
                }
            }
            b.p[n3] = 0;
        }
        p = X >= V || (a[c[X] * 3 + 2] & 3) == 1 ? -1 : 319;
        am = 0;
        if (V > 12) {
            an = am + 12;
            n3 = 12;
        } else {
            an = V;
            n3 = V;
        }
        if (n == -1) {
            W = 320 - n3 * 15 >> 1;
            return;
        }
        W = n;
    }

    private static final void z() {
        if (a) {
            b.a(a[150], 225, 69, 10);
        }
    }

    private static final void a(String[] stringArray) {
        String[] stringArray2 = stringArray == null ? a : stringArray;
        int n = W;
        for (int j = am; j < an; ++j) {
            int n2 = c[j] * 3;
            int n3 = p[j];
            int n4 = (a[n2 + 2] & 1) != 0 ? 4 : 20;
            if ((a[n2 + 2] & 0x8000) == 0) {
                if (j == X) {
                    if (n3 < n4) {
                        n3 += (n4 - n3) * 150 >> 8;
                    }
                } else if (n3 > 0) {
                    n3 -= 3;
                }
            }
            if (j == X) {
                Image image = a == 4 && i != 29 ? d : (a == 5 && i != 29 ? k : c);
                b.a(a, image, 0, n + 15 - s, r);
            }
            int n5 = 0;
            if (stringArray == null) {
                n5 = a[n2];
            }
            if (i) {
                n5 += j;
            }
            b.a(stringArray2[n5], n3 + 15, n + 8, 6);
            if ((a[n2 + 2] & 1) != 0) {
                b.a(j, 117, 205, n + 4);
                Object var6_9 = null;
                int n6 = a[n2 + 2] >> 4 & 0x7F;
                String string = a[n2 + 1] != -1 ? a[a[n2 + 1] + b[n6]] : String.valueOf(b[n6]);
                b.a(string, 165, n + 8, 3);
            }
            b.p[j] = (byte)n3;
            n += 15;
        }
        if (V > 12) {
            b.a(V, 228, W - 8, n, 4);
        }
    }

    private static final void a(int n, int n2, byte by) {
        a.setColor(0xEEEEEE);
        a.fillRect(0, n - 3, 240, 1);
        a.fillRect(0, n2 + 2, 240, 1);
        a.setColor(0xFFFFFF);
        a.fillRect(0, n - 2, 240, 2);
        a.fillRect(0, n2, 240, 2);
        if ((by & 1) != 0) {
            a.drawImage(w, 0, n2 + 3, 36);
        }
        if ((by & 2) != 0) {
            a.drawRegion(w, 0, 0, 13, 16, 3, 227, n - 3, 20);
        }
    }

    private static final void b(int n, int n2, int n3, int n4) {
        a.setColor(n4);
        a.drawRect(n, n, 0, 0);
        zCamera.clip(a, n + 0, n2 + 1, 20, 20);
        a.drawImage(E, n + 0, n2 + 0 - n3 * 20, 20);
        zCamera.clip(a, 0, 0, 240, 320);
    }

    private static final void a(int n, int n2, int n3, boolean bl, boolean n4) {
        int n5;
        String string;
        int n6;
        int n7;
        int n8;
        if (n3 == -1 && n == 0 || n3 == 4) {
            n3 = 18;
            n8 = 47;
            n7 = 0xFFFF00;
            n6 = 4;
        } else {
            n3 = 201;
            n8 = 193;
            n7 = 0x22DDFF;
            n6 = 8;
        }
        if (bl) {
            b.b(n3, n2, x[X * 5 + 1], 0);
            string = g[(X << 1) + 1];
            n = x[X * 5 + 3];
        } else {
            a.drawImage(a[n], n3, n2, 20);
            string = h[(n << 1) + 1];
            n = a[n][3];
        }
        b.a(string, n8, n2 + 8, 2 | n6);
        if (n5 != 0) {
            n2 = n;
            n = n7;
            a.setColor(n);
            n = 3 * (n2 >> 16 & 0xF) + 19;
            int n82 = 120 + (n * b[4][1] >> 6);
            int n9 = 117 + (n * b[4][2] >> 6);
            for (n5 = 0; n5 < 5; ++n5) {
                int n10;
                n = 3 * (n2 >> (n5 << 2) & 0xF) + 19;
                n8 = 120 + (n * b[n5][1] >> 6);
                n = 117 + (n * b[n5][2] >> 6);
                a.drawLine(n82, n10, n8, n);
                n82 = n8;
                n10 = n;
            }
        }
    }

    private static final void b(int n, int n2, int n3) {
        b.a("-", 120, n + 8, 3);
        b.a(String.valueOf(n2), 113, n + 8, 10);
        b.a(String.valueOf(n3), 127, n + 8, 6);
    }

    private static final void c(int n, int n2, int n3, int n4) {
        a.setColor(0x444444);
        a.fillRect(n, n2, n3, n4);
        a.setColor(0xEEEEEE);
        a.drawRect(n - 2, n2 - 3, n3 + 3, n4 + 5);
        a.setColor(0x889988);
        a.drawRect(n - 1, n2 - 2, n3 + 1, n4 + 3);
        a.fillRect(n - 1, n2 - 1, n3 + 1, 1);
        a.fillRect(n - 1, n2 + n4, n3 + 1, 1);
    }

    private static final void A() {
        a.drawImage(A, 120, 117, 3);
        for (int j = 0; j < 5; ++j) {
            b.a(a[b[j][0]], 120 + b[j][1] + b[j][3], 117 + b[j][2] + b[j][4], 33);
        }
    }

    private static final boolean a(c c2) {
        return c2.d == 0 || c2.d >= 11 && c2.g == 1;
    }

    private static final void a(byte[] byArray, byte[] byArray2, int n, boolean bl) {
        int n2;
        int n3;
        int n4;
        if (n == 1) {
            n4 = 120;
            n3 = 98;
            a.drawImage(A, 120, 98, 3);
        } else {
            n4 = 197;
            n3 = 130;
            a.drawImage(B, 197, 130, 3);
        }
        for (int j = 0; j < 5; ++j) {
            n2 = j == 2 && bl ? 60 : b[j][0];
            b.a(a[n2], n4 + b[j][n] + b[j][n + 2], n3 + b[j][n + 1] + b[j][n + 3], 33);
        }
        byte[] byArray3 = byArray;
        a.setColor(0xFFFF00);
        while (true) {
            n2 = 3 * byArray3[4] + 19;
            int n5 = n4 + (n2 * b[4][n] >> 6);
            int n6 = n3 + (n2 * b[4][n + 1] >> 6);
            for (int j = 0; j < 5; ++j) {
                n2 = j == 2 && bl ? byArray3[5] : byArray3[j];
                n2 = n2 * 3 + 19;
                int n7 = n4 + (n2 * b[j][n] >> 6);
                n2 = n3 + (n2 * b[j][n + 1] >> 6);
                a.drawLine(n5, n6, n7, n2);
                n5 = n7;
                n6 = n2;
            }
            if (byArray3 == byArray2 || byArray2 == null) {
                return;
            }
            byArray3 = byArray2;
            a.setColor(ao);
        }
    }

    private static final void b(int n, int n2, int n3, int n4, boolean bl) {
        int[] nArray = d[n];
        n <<= 4;
        a.drawRegion(F, 0, 0, 48, 28, 0, n2 + 1, n3 + 1, 40);
        a.drawRegion(F, 0, 0, 48, 28, 2, n2, n3 + 1, 36);
        a.drawRegion(F, 0, 0, 48, 28, 1, n2 + 1, n3, 24);
        a.drawRegion(F, 0, 0, 48, 28, 3, n2, n3, 20);
        int n5 = 0;
        for (int j = 0; j < 11; ++j) {
            int n6 = n2 - 4;
            n6 = bl ? (n6 -= nArray[n5++]) : (n6 += nArray[n5++]);
            int n7 = n3 - 4 - nArray[n5++];
            int n8 = (q & 4) == 0 && (n4 & 1 << j) != 0 ? 4 : b.c(nArray[n5]);
            ++n5;
            zCamera.clip(a, n6, n7, 9, 9);
            a.drawImage(K, n6 - n8 * 9, n7, 20);
            if (!b.a[n + j].a) continue;
            a.setColor(0);
            a.drawLine(n6, n7, n6 + 9, n7 + 9);
        }
        zCamera.clip(a, 0, 0, 240, 320);
    }

    private static final void c(int n, int n2, int n3) {
        a.drawImage(player, n2, n3, 20);
        a.setColor(r[b.c(n)]);
        a.drawImage(coach, 118, 43, 20);
        b.a(a[1 == n ? 335 : (2 == n ? 332 : (4 == n ? 337 : (8 == n ? 334 : (16 == n ? 338 : (32 == n ? 336 : (128 == n ? 339 : (64 == n ? 333 : 0)))))))], n2 + 13, n3 + 7, 3);
    }

    private static final void B() {
        if ((c[8] & 0x201) != 0) {
            if (--X < am) {
                if (am > 0) {
                    --am;
                    --an;
                    return;
                }
                an = 16;
                am = 2;
                X = an - 1;
                return;
            }
        } else if ((c[8] & 0x8002) != 0) {
            if (++X >= an) {
                if (an < 16) {
                    ++am;
                    ++an;
                    return;
                }
                am = 0;
                an = 14;
                X = 0;
                return;
            }
        } else if ((c[8] & 0x280C) != 0) {
            k = !k;
        }
    }

    private static final void b(byte by) {
        int n;
        int n2 = X + af;
        if ((by & 4) != 0) {
            b.a(30, 42, false);
            b.a(String.valueOf(e) + ' ' + a[36], 208, 39, 10);
        } else {
            b.a(30, 35, false);
            b.a(j, 32, 8, false, false);
        }
        b.a(16, 151, 85, 295, 8);
        if ((by & 2) != 0 && ap != -1) {
            b.a(b.a[b.af + b.ap].a, b.a[n2].a, 5, b.a(a[af + ap]) || b.a(a[n2]));
        } else {
            b.a(b.a[n2].a, null, 5, b.a(a[n2]));
        }
        int n3 = 227;
        b.c(b.a[n2].g, 184, 227);
        int n4 = 0;
        int n5 = 0;
        while (n5 < 3) {
            if (n4 >= 8) {
                a.setColor(0);
                a.setColor(0xEEEEEE);
                a.drawRect(183, (n3 += 17) - 1, 27, 15);
                ++n5;
            } else {
                n = b.a[n2].a & 1 << n4;
                if (n != 0) {
                    b.c(n, 184, n3 += 17);
                    ++n5;
                }
                a.setColor(0xEEEEEE);
                a.drawRect(183, n3 - 1, 27, 15);
            }
            ++n4;
        }
        if ((by & 4) != 0) {
            n5 = 7;
            n = 34;
            n3 = 37;
        } else {
            n5 = 24;
            n = 51;
            n3 = 54;
        }
        n4 = 96;
        for (int j = am; j < an; ++j) {
            int n6;
            int n7 = af + j;
            int n8 = 0;
            if ((j & 1) != 0) {
                n8 = 0x444444;
            }
            if (X != j) {
                n6 = (by & 2) != 0 && ap == j ? 0xFFFF00 : ((j & 1) != 0 ? (j < 11 ? 0 : 0x668866) : (j < 11 ? 0xFFFFFF : 0x99DD88));
            } else {
                c c2;
                n6 = ao;
                if ((by & 2) != 0 && (c2 = b.a[n2].a) != null) {
                    a.setColor(0xEEEEEE);
                    a.fillRect(105, 60, 129, 16);
                    b.c(c2.g, 106, 61);
                    if (X < 11) {
                        a.setColor(0x99DD88);
                    } else {
                        a.setColor(0xFFFFFF);
                    }
                    a.fillRect(133, 61, 100, 14);
                    b.a(c2.a, 183, 68, 3);
                }
            }
            a.setColor(n8);
            if ((by & 4) != 0) {
                a.fillRect(139, n4, 16, 14);
                int n9 = 0;
                n8 = 6;
                while (n8-- > 0) {
                    n9 += b.a[n7].a[n8];
                }
                b.a(String.valueOf(n9), 147, n4 + 7, 3);
            } else {
                zCamera.clip(a, 9, n4 + 1, 12, 12);
                a.drawImage(C, 9 - b.a[n7].d * 12, n4 + 1, 20);
                zCamera.clip(a, 0, 0, 240, 320);
            }
            if (k) {
                a.setColor(0x333333);
                a.fillRect(n5, n4, 26, 14);
                a.setColor(0xBBBBBB);
                a.fillRect(n5, n4 + 3, 26, 7);
                if (b.a[n7].F < 32768) {
                    a.setColor(0xCC2222);
                } else {
                    a.setColor(0x339933);
                }
                a.fillRect(n5, n4 + 3, 26 * b.a[n7].F >> 16, 7);
                a.setColor(0xEEEEEE);
                a.drawRect(n5, n4 + 3, 26, 7);
            } else if (j < 11) {
                b.c(d[b.j][j * 3 + 2], n5, n4);
            } else {
                b.c(b.a[n7].g, n5, n4);
            }
            if (X != j) {
                if ((by & 2) != 0 && ap == j) {
                    n6 = 0xFFFF00;
                    a.setColor(n6);
                    a.fillRect(n, n4, 104, 14);
                } else if (n6 == 0x668866 || n6 == 0x99DD88) {
                    b.a(a, i, n, n4, 14);
                }
            } else {
                Image image = a == 4 ? e : (a == 5 ? l : h);
                b.a(a, image, n, n4, 14);
            }
            b.a(b.a[n7].a, n3, n4 + 7, 6);
            if ((by & 1) != 0) {
                byte by2 = b.a[n7].c;
                n8 = by2 == 0 ? 0 : ((by2 & 0x10) != 0 ? 2 : ((by2 & 4) != 0 ? 3 : ((by2 & 3) == 0 ? 4 : ((by2 & 8) != 0 ? 21 : ((by2 & 3) == 3 ? 29 : 5)))));
                if ((n8 & 6) != 0 && ((n8 & 1) == 0 || (q & 6) != 0)) {
                    if ((n8 & 2) != 0) {
                        a.setColor(0xFF0000);
                    } else {
                        a.setColor(0xFFDD00);
                    }
                    a.fillRect(147, n4 + (14 - d >> 1), 6, d);
                    a.setColor(0);
                    a.drawRect(147, n4 + (14 - d >> 1), 5, d - 1);
                }
                if ((n8 & 0x10) != 0 && ((n8 & 8) == 0 || (q & 6) != 0)) {
                    a.setColor(0xFFDD00);
                    a.fillRect(145, n4 + (14 - d >> 1) + 2, 6, d);
                    a.setColor(0);
                    a.drawRect(145, n4 + (14 - d >> 1) + 2, 5, d - 1);
                }
            }
            n4 += 14;
        }
    }

    private static final void C() {
        b.a(50, 35, true);
        b.a(0, 52, -1, false, false);
        b.a(1, 52, -1, false, false);
        b.a("-", 120, 60, 3);
        b.a(b, d);
        b.a(String.valueOf(g.c[0]), 110, 60, 10);
        b.a(String.valueOf(g.c[1]), 130, 60, 6);
        b.a(a, c);
    }

    private static final void a(String string, int n) {
        b.a(string, '|', 120, n + (av >> 1), 3, -1);
    }

    private static final int a(int n, int n2, int n3, String string, String string2) {
        b.a(n2 + " .", 19, n + 8, 10);
        b.b(24, n + 1, n3, 0);
        b.a(string, 49, n + 8, 6);
        b.a(string2, 210, n + 8, 3);
        return n += 16;
    }

    private static final void D() {
        if (g.c > 3) {
            int n = g.c[2] & 0xFF;
            int n2 = g.c[3] & 0xFF;
            if (g.c == 5) {
                n += g.c[4];
                n2 += g.c[5];
            }
            String string = String.valueOf(n);
            String string2 = String.valueOf(n2);
            b.a("-", 173, 78, 3);
            b.a(string, 168, 78, 10);
            b.a(string2, 178, 78, 6);
            b.a("( ", 168 - b.a(string), 78, 10);
            b.a(" ) " + a[329], 178 + b.a(string2), 78, 6);
        }
    }

    private static final void E() {
        block18: {
            block17: {
                Object object;
                int n;
                int n2;
                a.drawImage(g.ovBG("/Ervan/B/back.png"), 0, 0, 20);
                if (++at < 8) {
                    int n3 = 255 - ((255 - e[0]) * at >> 3);
                    int n4 = 255 - ((255 - e[1]) * at >> 3);
                    int n5 = 255 - ((255 - e[2]) * at >> 3);
                    a.setColor(n3, n4, n5);
                    a.fillRect(45, 143, 162, 34);
                    a.drawImage(o, 0, 100, 20);
                    return;
                }
                if (at < 18) {
                    a.drawImage(p, 45, 143, 20);
                    return;
                }
                if (at < 34) {
                    if (at == 18) {
                        b.a("/0");
                        p = Image.createImage((String)"/Ervan/B/03.png");
                        b.b();
                    }
                    boolean bl = false;
                    Image image = p;
                    Graphics graphics = a;
                    zCamera.clip(graphics, 0, 0, 240, 320);
                    graphics.setColor(0xFFFFFF);
                    graphics.fillRect(0, 0, 240, 320);
                    graphics.drawImage(image, 31, 107, 20);
                    return;
                }
                if (at < 50) {
                    if (at == 34) {
                        b.a("/0");
                        p = Image.createImage((String)"/Ervan/B/04.png");
                        b.b();
                    }
                    boolean bl = false;
                    Image image = p;
                    Graphics graphics = a;
                    zCamera.clip(graphics, 0, 0, 240, 320);
                    graphics.setColor(0xFFFFFF);
                    graphics.fillRect(0, 0, 240, 320);
                    b.a(graphics, image, 37, 62, 66, 78, 78);
                    b.a(graphics, image, 136, 62, 66, 78, 156);
                    b.a(graphics, image, 37, 179, 66, 78, 234);
                    b.a(graphics, image, 136, 179, 66, 78, 312);
                    return;
                }
                if (at == 50) {
                    b.a("/0");
                    p = Image.createImage((String)"/Ervan/B/05.png");
                    b.b();
                }
                boolean bl = c;
                int n6 = at - 50;
                boolean bl2 = false;
                Image image = p;
                Graphics graphics = a;
                int n7 = 0;
                if (!bl && n6 >= 40) {
                    n7 = 1;
                }
                if (!bl) {
                    if (n7 == 0) {
                        n7 = (320 - v) / 2;
                        n2 = 0;
                        n = v;
                    } else {
                        n7 = (320 - (559 - v)) / 2;
                        n2 = v;
                        n = 559 - v;
                    }
                } else {
                    n7 = 0;
                    n = 320;
                    n2 = n6 < 10 ? 0 : n6 - 10 << 1;
                }
                b.a(graphics, image, 0, n7, 240, n, n2);
                if (!(!bl ? n6 >= 80 : n2 >= 244)) {
                    return;
                }
                at = 130;
                b.a("/0");
                b.a(d, 25672, 58);
                b = new d(1, g.a(25730, 232), null);
                b.b.a[0] = object = g.a(25962, 1317);
                object = g.a(27279, 220);
                b.b.a[0] = (byte[])object;
                b.a(0);
                b.a(l, 27499, 45);
                d = new d(1, g.a(27544, 180), null);
                b.d.a[0] = object = g.a(27724, 1500);
                object = g.a(29224, 180);
                b.d.a[0] = (byte[])object;
                d.a(0);
                a.a();
                q = Image.createImage((String)"/Ervan/B/BG Splash.png");
                b.b();
                ar = 14 + (b.b(0, 0) >> 1);
                as = 8 + (b.b(0, 0) >> 1);
                b.a("/j");
                x = b.a(0, 109);
                y = Image.createImage((String)"/Ervan/B/Panah Menu.png");
                b.a(515, 163);
                b.a(678, 124);
                b.a(802, 145);
                u = b.a(947, 106);
                v = b.a(1053, 121);
                b.a(1174, 102);
                b.a(1276, 120);
                s = b.a(1396, 3690);
                t = b.a(5086, 131);
                c = Image.createImage((String)"/Ervan/B/Kursor 240.png");
                d = Image.createImage((String)"/Ervan/B/Kursor 240.png");
                e = Image.createImage((String)"/Ervan/B/Kursor 102.png");
                f = Image.createImage((String)"/Ervan/B/Kursor 53.png");
                g = b.a(17227, 2815);
                h = Image.createImage((String)"/Ervan/B/Kursor 102.png");
                i = b.a(23032, 2811);
                j = Image.createImage((String)"/Ervan/B/Kursor 53.png");
                k = Image.createImage((String)"/Ervan/B/Kursor 240.png");
                l = Image.createImage((String)"/Ervan/B/Kursor 102.png");
                m = Image.createImage((String)"/Ervan/B/Kursor 53.png");
                r = 5;
                t = 34;
                u = 8;
                s = 3;
                g.d = Image.createImage((String)"/Ervan/B/Kepala Pemain.png");
                b.b();
                if (c < b) break block17;
                if (at >= 130) break block18;
            }
            return;
        }
        if (c == 1) {
            a = b.a((char)(49 + b[4]), 463);
            b.b(1);
            return;
        }
        b.b(0);
    }

    private static final void F() {
        p = 38 + X;
        b.o();
        b.d(false);
        b.j(0, 255);
        b.n(32 + X);
        b.a(null);
        b.d();
    }

    private static final void G() {
        b.o();
        b.d(true);
        b.j(0, 255);
        b.n(92);
        b.a(a[91], '|', 120, 190, 17, -1);
        b.a(null);
        b.d();
    }

    private static final void H() {
        b.o();
        b.d(true);
        b.j(0, 255);
        b.n(369);
        b.a(null);
        b.d();
    }

    private static final void I() {
        b.j(0, 255);
        a.drawImage(q, 0, 0, 20);
        if (a) {
            b.a(a[150], 10, 10, 20);
        }
        if (q % 18 < 9) {
            a.drawImage(prs, 3, 263, 20);
        }
        if (c[8] != 0) {
            b.b(5);
        }
    }

    private static final void J() {
        b.o();
        if (b != null && aq == 0 && c[X] == 0) {
            g = b;
            b.d(true);
        } else if (d && c != null && aq == 0 && c[X] == 9) {
            g = c;
            b.d(true);
        } else {
            g = null;
            b.d(true);
        }
        b.j(0, 255);
        b.k(283, ar);
        b.z();
        b.a(null);
        b.d();
    }

    private static final void K() {
        b.n();
        b.a(25, (byte)1, 27);
        b.a(26, (byte)2, 27);
        b.a(27, (byte)4, 27);
        b.a(97, (byte)32, 83);
        c = a[7];
        b.p(90);
        if (X < V && (c[X] == 97 || c[X] == 115)) {
            f = c[X] == 99 ? a[j[24]] : a[j[26]];
            av = b.b(f) + 10;
        } else {
            f = null;
        }
        o = 4;
    }

    private static final void L() {
        b.o();
        b.d(true);
        if ((c[8] & 0x8203) != 0 && X < V) {
            if (c[X] == 97) {
                f = a[j[24]];
                av = b.b(f) + 10;
            } else if (c[X] == 115) {
                f = a[j[26]];
                av = b.b(f) + 10;
            } else {
                f = null;
            }
        }
        b.j(0, 255);
        b.k(366, ar);
        b.z();
        b.a(null);
        if (f != null) {
            b.a(f, '|', 120, 215 + (av >> 1), 3, -1);
        }
        b.d();
    }

    private static final void M() {
        ac = -1;
        if (a.a() >= 10) {
            a.c();
        }
        a = 0L;
        b.q(63);
        if (a == 4) {
            b.q(70);
        }
        f = 1 == a ? a[113] + ' ' + a[114 + b[2]] + '|' + a[152] + ' ' + a[288 + b[0]] : null;
        if (b != 2 && (a || (a & 0x3E13) != 0 && a < 3)) {
            b = a;
            a = (short)32;
            a = (byte)(a + 1);
            b.f();
        }
        r = null;
    }

    private static final void N() {
        int n;
        int n2;
        b.j(0, 255);
        switch (ac) {
            case 0: {
                int n3;
                if (a != null) break;
                if (y[0] == -1) {
                    int n4;
                    b.a("/m");
                    b.a(5476, 911);
                    int n5 = i.c(0, 2) == 0 ? 0 : 6;
                    n2 = p[n5];
                    n = i.c(0, a[n2] & 0xFF);
                    n3 = b.a(n2, n);
                    int n6 = a[n2] & 0xFF;
                    while ((n5 = i.c(0, n6)) == n) {
                    }
                    n5 = b.a(n2, n5);
                    b.b();
                    b.a("/o");
                    b.a(0, 23180);
                    b.c();
                    b.e(0, n3);
                    b.e(1, n5);
                    n2 = n3 + 1;
                    n = ++n5 + 33;
                    n3 = 0;
                    n6 = 0;
                    for (n4 = 0; 33 != n4; ++n4) {
                        int n7 = a[n2 + n4] & 0xFF;
                        n3 += i.a(n7 - (a[n5 + n4] & 0xFF));
                        n6 += i.a(n7 - (a[n + n4] & 0xFF));
                    }
                    if (n6 < 2112 && n6 < n3) {
                        b.A[1] = 0;
                    }
                    b.b();
                    b.h(0);
                    b.b[16] = i.c(0, b[17]);
                    n4 = i.c(0, 10);
                    b.b[12] = n4 <= 4 ? 0 : (n4 <= 7 ? 1 : 2);
                }
                b.h(1);
                b.h();
                break;
            }
            case 1: {
                w = null;
                A = null;
                E = null;
                b.n = null;
                G = null;
                H = null;
                D = null;
                I = null;
                b = null;
                c = null;
                x = null;
                g = null;
                d = null;
                e = null;
                b.k();
                break;
            }
            case 2: {
                g.t();
                break;
            }
            case 3: {
                g.p();
                break;
            }
            case 4: {
                g.a(false);
                break;
            }
            case 5: {
                g.r();
                break;
            }
            case 6: {
                g.w();
                break;
            }
            case 7: {
                g.s();
                break;
            }
            case 8: {
                g.x();
                break;
            }
            case 9: {
                g.y();
                break;
            }
            case 10: {
                e.a();
                break;
            }
            case 11: {
                b.a("/v");
                g.d();
                break;
            }
            case 12: {
                Image[] imageArray = new Image[3];
                g.a = imageArray;
                imageArray[2] = g.a(1622, 5610);
                b.b(7232, 12);
                g.a[1] = g.a(44, 0, 6);
                g.a[0] = g.a(44, 6, 6);
                g.c = g.a(7244, 2940);
                Image[] imageArray2 = new Image[3];
                g.b = imageArray2;
                imageArray2[2] = g.a(10184, 123);
                b.b(10307, 6);
                g.b[1] = g.a(44, 0, 3);
                g.b[0] = g.a(44, 3, 3);
                g.d = g.a(10313, 48);
                g.c = new Image[3];
                g.a = new byte[3][];
                g.c[2] = Image.createImage((String)"/Ervan/B/Jersey Kiper.png");
                g.a[2] = g.a(18646, 1124);
                break;
            }
            case 13: {
                int n8 = (a[0][4] >> (A[0] << 2) & 0xF) * 6;
                n2 = (a[1][4] >> (A[1] << 2) & 0xF) * 6;
                if (n2 == n8) {
                    n2 = (a[1][4] >> (1 - A[1] << 2) & 0xF) * 6;
                }
                b.b(19770, 78);
                g.d[0] = (b[n8] & 0xFF) << 16 | (b[n8 + 1] & 0xFF) << 8 | b[n8 + 2] & 0xFF;
                g.d[1] = (b[n8 + 3] & 0xFF) << 16 | (b[n8 + 4] & 0xFF) << 8 | b[n8 + 5] & 0xFF;
                g.d[2] = (b[n2] & 0xFF) << 16 | (b[n2 + 1] & 0xFF) << 8 | b[n2 + 2] & 0xFF;
                g.d[3] = (b[n2 + 3] & 0xFF) << 16 | (b[n2 + 4] & 0xFF) << 8 | b[n2 + 5] & 0xFF;
                b.b();
                break;
            }
            case 14: {
                b.a("/n");
                b = b.a(6690, 4417);
                g.q();
                b.b();
                b.a("/o");
                byte[] byArray = new byte[66];
                n2 = a[0][0] + 1 + A[0] * 33;
                n = a[1][0] + 1 + A[1] * 33;
                if (a[0][0] == a[1][0]) {
                    if (n2 >= n) {
                        System.arraycopy(b.a(n, 33), 0, byArray, 33, 33);
                        if (n2 == n) {
                            System.arraycopy(byArray, 33, byArray, 0, 33);
                        } else {
                            System.arraycopy(b.a(n2, 33), 0, byArray, 0, 33);
                        }
                    } else {
                        System.arraycopy(b.a(n2, 33), 0, byArray, 0, 33);
                        System.arraycopy(b.a(n, 33), 0, byArray, 33, 33);
                    }
                    b.b(a[0][0] + 67, 45);
                } else if (a[0][0] > a[1][0]) {
                    System.arraycopy(b.a(n, 33), 0, byArray, 33, 33);
                    System.arraycopy(b.a(n2, 33), 0, byArray, 0, 33);
                    b.b(a[0][0] + 67, 45);
                } else {
                    System.arraycopy(b.a(n2, 33), 0, byArray, 0, 33);
                    b.b(a[0][0] + 67, 45);
                    System.arraycopy(b.a(n, 33), 0, byArray, 33, 33);
                }
                b.c();
                b.a("/q");
                System.arraycopy(byArray, 0, h.a, 0, 9);
                System.arraycopy(byArray, 33, h.a, 9, 9);
                int n3 = a[0][3] >> 20 & 3;
                b.a(g.b[n3][0], g.b[n3][1]);
                System.arraycopy(b, 0, a, 44, 45);
                g.e = b.a(89);
                b = byArray;
                b.a(4015, 12038);
                g.c[0] = g.a(47, 0, 33);
                g.c[1] = g.a(47, 33, 33);
                g.a[0] = g.a(16053, 1464);
                g.a[1] = g.a[0];
                b.b();
                break;
            }
            case 15: {
                b.a("/v");
                int n9 = 22;
                do {
                    g.b[--n9].a(n9);
                } while (0 != n9);
                b.b();
                break;
            }
            case 16: {
                new h();
                break;
            }
            case 17: {
                g.e();
                break;
            }
            case 18: {
                g.a();
                break;
            }
            case 19: {
                g.b();
                break;
            }
            case 20: {
                g.c();
                break;
            }
            case 21: {
                g.a(0);
                break;
            }
            case 22: {
                g.u();
                break;
            }
            case 23: {
                g.f();
                break;
            }
            case 24: {
                b.b(-1);
            }
        }
        System.gc();
        b.a(a[281], 120, 154, 33);
        b.c(31, 166, 177, x);
        int n10 = 167;
        n2 = ++ac * 7;
        for (n = 0; n < a.length; ++n) {
            a.setColor(a[n]);
            a.fillRect(32, n10++, n2, 1);
        }
        if (null != f) {
            b.a(f, '|', 120, y, 17, -1);
        }
    }

    private static final void O() {
        if (a > 256) {
            c = a[10];
        } else {
            c = a == 4 ? a[15] : a[9];
            b.a("/k");
            z = Image.createImage((String)"/Ervan/B/Stadion.png");
            b.b();
        }
        b.p(90);
        o = zDsp.a() == 6 ? 0 : 4;
        p = 319;
    }

    private static final void P() {
        b.o();
        if (aq == 0) {
            if ((a & 0x1E00) != 0) {
                b.b(29);
            } else {
                b.b(41);
            }
        } else {
            b.d(false);
        }
        b.j(0, 255);
        b.k(169, ar);
        b.z();
        if ((a & 0x1E00) == 0) {
            int n = W + V * 15 + 6;
            zCamera.clip(a, 77, n + 3, 120, 71);
            a.drawImage(z, 60, n + 3 - b[16] * 71, 20);
            zCamera.clip(a, 0, 0, 240, 320);
        }
        b.a(null);
        b.d();
    }

    private static final void Q() {
        b.o();
        b.d(true);
        b.j(0, 255);
        b.k(160, ar);
        b.z();
        b.a(null);
        b.d();
    }

    private static final void R() {
        if (!b) {
            String string = !a ? "A4CE1249EAF90C334496E2F0DA602709" : (b == 1 ? "A4CE1249EAF90C334496E2F0DA602709".substring(1) : "A4CE1249EAF90C334496E2F0DA602709".substring(2));
            b = c[X] == 86 ? !zDsp.a(string, 0, true) : (c[X] == 87 ? !zDsp.a(string, 1, true) : !zDsp.a(string, 2, true));
        }
        p = -1;
    }

    private static final void S() {
        b.j(0, 255);
        b.a(0, 160, 6);
        b.k(160, ar);
        int n = b ? zDsp.a() : -1;
        if (n == 7) {
            b.b(69);
            return;
        }
        if (n >= 6) {
            if (n == 8) {
                j = 1;
                k = 0;
                b.b(41);
            } else {
                j = 0;
                k = 1;
                b.b(27);
            }
            b.ck();
            return;
        }
        if (n <= 0) {
            o = 4;
        } else {
            o = 0;
            b.cl();
        }
        b.o();
        b.a(a[n + 8], 120, 160, 3);
        b.d();
        if (aq == 1) {
            zDsp.a();
            b = false;
            b.b(-1);
        }
    }

    private static final void T() {
        b.o();
        if (aq != -1) {
            if (aq == 1 || zDsp.a(X)) {
                zDsp.a();
                b = false;
                b.b();
            }
            b.b(-1);
        }
        b.j(0, 255);
        if (f == null || f.length == 0) {
            b.a(0, 160, 6);
            b.a(a[6], 120, 160, 3);
        } else {
            if (aq == -1) {
                b.d(true);
            }
            b.a(f);
        }
        b.k(160, ar);
        b.d();
    }

    private static final void U() {
        int n;
        block8: {
            boolean bl;
            block12: {
                block9: {
                    block10: {
                        byte[] byArray;
                        block11: {
                            block7: {
                                b.j(0, 255);
                                if (zDsp.a() >= 6) break block7;
                                n = 307;
                                o = -1;
                                p = 319;
                                break block8;
                            }
                            b.cl();
                            n = 311;
                            int n2 = ab;
                            if (!zDsp.a()) break block9;
                            byArray = new byte[5];
                            if (zDsp.b(byArray)) break block10;
                            if (byArray[0] != zDsp.a()) break block11;
                            bl = n2 == (byArray[1] & 0xFF | (byArray[2] & 0xFF) << 8 | (byArray[3] & 0xFF) << 16 | (byArray[4] & 0xFF) << 24);
                            break block12;
                        }
                        if (!zDsp.a(byArray)) break block9;
                    }
                    zDsp.a();
                    b = false;
                }
                bl = false;
            }
            if (bl) {
                o = -1;
                b.b(-1);
            } else {
                o = Z == 70 || Z == 7 ? 0 : 4;
            }
            p = -1;
        }
        b.o();
        b.a(a[n], '|', 120, 160, 3, -1);
        b.d();
        if (aq == 1 && o == 4) {
            g.e = Z == 64;
            b.b(Z);
            return;
        }
        if (aq == 1 || aq == 0) {
            b.a(true);
            b.b(5);
        }
    }

    private static final void V() {
        b.o();
        b.d(true);
        b.j(0, 255);
        b.k(66, ar);
        b.a(null);
        b.z();
        b.d();
    }

    private static final void W() {
        c = a[36];
        if (a == 64) {
            au = 25;
            b.m(29, 49);
            b.l(29, 41);
            b.l(30, 7);
            byte[] byArray = b.a("fkcp");
            aw = byArray[0] & 0xFF;
            ax = byArray[1] & 0xFF;
            ay = ((byArray[2] & 0xFF) << 8) + (byArray[3] & 0xFF);
            f = a[23] + ' ' + (aw + 1) + " - " + a[44] + ' ' + ax + '|' + a[40] + ' ' + ay + " - " + a[27] + ' ' + a[28 + (byArray[8] & 0xFF)];
        } else if (a == 8192) {
            au = 166;
            b.m(29, 316);
            b.l(29, 83);
            b.l(30, 83);
            f = null;
        } else {
            b.u();
            b.p();
            a = -1;
            Object object = a == 1024 ? b.a("cup") : (a == 512 ? b.a("lg") : (a == 2048 ? b.a("sc") : b.a("uefa")));
            byte by = (byte)((object[0] & 0xF0) >> 4);
            int n = object[0] & 0xF;
            M = object[1] & 0xFF;
            f = object[2];
            object = a[108] + ' ' + String.valueOf(M + 1);
            switch (by) {
                default: {
                    if (a == 512) {
                        f = a[270] + " - " + (String)object;
                        break;
                    }
                    f = a[381] + " - " + (String)object;
                    break;
                }
                case 2: {
                    f = a[104] + '|' + b.a(16 >> M - 3 + 1, 3, (String)object);
                    break;
                }
                case 3: {
                    f = a[103] + '|' + b.a(8 >> M - 3 + 1, 3, (String)object);
                    break;
                }
                case 4: {
                    f = a[449] + '|' + b.a(16 >> M - 6 + 1, 6, (String)object);
                    break;
                }
                case 5: {
                    f = a[450] + '|' + b.a(32 >> M - 6 + 1, 6, (String)object);
                    break;
                }
                case 1: {
                    if (a == 512) {
                        f = a[64] + " - " + (String)object;
                        break;
                    }
                    f = a[379] + " - " + (String)object;
                    break;
                }
                case 6: 
                case 7: 
                case 8: 
                case 9: {
                    f = a == 1024 ? a[98 + (by - 6)] + '|' + b.a(16 >> M + 1, 0, (String)object) : a[64] + " - " + (String)object;
                }
            }
            f = f + '|' + a[113] + ' ' + a[n + 114];
            if (a == 4096) {
                r = null;
                b.j();
            }
            if ((a & 0x1400) != 0) {
                if (a == 1024) {
                    b.m(29, 315);
                } else {
                    b.m(29, 318);
                }
                if ((f & 1) != 0) {
                    b.l(30, 38);
                } else if ((f & 0x10) != 0) {
                    b.l(30, 31);
                } else {
                    b.l(30, 36);
                }
            } else if (a == 2048 && M == 15) {
                b.m(29, 317);
                b.l(30, 55);
            } else {
                b.m(29, 317);
                b.l(30, 37);
            }
            b.l(29, 27);
            b.a[0] = null;
            b.a[1] = null;
        }
        b.p(90);
        X = 1;
        p = 319;
        o = 4;
    }

    private static final void X() {
        b.o();
        b.d(true);
        b.j(0, 255);
        b.k(au, ar);
        String string = c[X] == 30 ? f : (a == 64 ? a[46] : a[314]);
        if (string != null) {
            av = b.b(string) + 10;
            a.setColor(0xFFFFFF);
            b.a(string, '|', 120, 175, 17, -1);
        }
        b.a(null);
        b.d();
    }

    private static final void Y() {
        if (4 == a) {
            a.c();
        }
        M = 0;
        if (a == 4096) {
            r = null;
        }
        a = -1;
        b.j();
        b.p();
        b.z[b.j] = -1;
        switch (a) {
            case 1024: {
                c = a[37];
                break;
            }
            case 512: {
                c = a[38];
                break;
            }
            case 2048: {
                c = a[39];
                break;
            }
            case 4096: {
                c = a[40];
                ab = 0;
            }
        }
        b.p(90);
        Y = X;
        o = 4;
    }

    private static final void Z() {
        b.o();
        b.d(true);
        b.j(0, 255);
        b.k(au, ar);
        if (a == 4096) {
            if (c[X] == c[Y]) {
                if (ab < 94) {
                    ab += 10;
                }
            } else if (ab > 0) {
                ab -= 20;
            } else {
                Y = X;
            }
            if (ab >= 94) {
                a.drawRegion(H, 0, Y * 94, 94, 94, 0, 120, 280, 33);
            } else if (ab > 0) {
                int n = 240 - ab >> 1;
                int n2 = ab;
                while (n2-- > 0) {
                    a.drawRegion(H, n2 * 94 / ab, Y * 94, 1, 94, 0, n + n2, 280, 36);
                }
            }
        }
        b.a(null);
        b.d();
    }

    private static final void aa() {
        b.z[b.j] = -1;
        c = i == 34 ? (a == 1024 ? a[42] : a[43]) : a[41];
        b.p(90);
        o = 4;
    }

    private static final void ab() {
        b.o();
        b.d(true);
        b.j(0, 255);
        if (a == 1024) {
            b.k(358, ar);
        } else {
            b.k(360, ar);
        }
        b.a(null);
        b.d();
    }

    private static final void ac() {
        int n;
        int n2;
        int n3;
        int[] nArray;
        int n4;
        p = 367;
        o = 4;
        b.e(false);
        b.d(au, 2);
        b.a((byte)-1);
        L = i.c(0, P);
        int n5 = L * 3;
        b.u[n5] = a[j][0];
        b.u[n5 + 1] = a[j][1];
        b.u[n5 + 2] = a[j][3];
        String[] stringArray = new String[R];
        g = stringArray;
        stringArray[b.L] = h[(j << 1) + 1];
        n5 = u[L * 3];
        b.a("/m");
        b.a(5476, 911);
        b.c();
        int n6 = b.a();
        if (n6 == -1) {
            n6 = 6;
        }
        int n7 = p[n6] + 1;
        if (b[18] == 0) {
            n4 = a[p[n6]] & 0xFF;
            nArray = new int[n4];
            for (n3 = 0; n3 < n4; ++n3) {
                nArray[n3] = (a[n7++] & 0xFF) << 8 | a[n7++] & 0xFF;
            }
            if (a == 2048) {
                n3 = P;
                while (n3-- > 0) {
                    while ((n6 = nArray[n2 = i.c(0, n4)]) == -1 || n6 == n5) {
                    }
                    b.v[n3] = n6;
                    nArray[n2] = -1;
                }
            }
        } else {
            n3 = a[p[n6]] & 0xFF;
            n2 = a == 2048 ? P << 1 : R;
            n4 = R - 1;
            nArray = new int[n4];
            if (n3 > n2 && n6 != 6) {
                n7 += n3 << 1;
            }
            for (n6 = 0; n6 < n2 - 1; ++n6) {
                while ((n = (a[n7++] & 0xFF) << 8 | a[n7++] & 0xFF) == n5) {
                }
                if (a != 2048) {
                    nArray[n6] = n;
                    continue;
                }
                if (n6 < P) {
                    b.v[n6] = n;
                    continue;
                }
                nArray[n6 - b.P] = n;
            }
        }
        b.a("/o");
        b.a(0, 23180);
        b.c();
        n3 = R;
        while (n3-- > 0) {
            if (n3 == L) continue;
            while ((n6 = nArray[n2 = i.c(0, n4)]) == -1 || n6 == n5) {
            }
            n = n3 * 3;
            b.u[n] = n6;
            b.u[n + 1] = a[n6] & 0xFF;
            b.u[n + 2] = (a[n6 + 113] & 0xFF) << 16 | (a[n6 + 113 + 1] & 0xFF) << 8 | a[n6 + 113 + 2] & 0xFF;
            b.g[n3] = b.a(n6);
            nArray[n2] = -1;
        }
        b.b();
    }

    private static final void ad() {
        if (f <= 0) {
            aq = 0;
        } else {
            b.o();
        }
        if (aq == 1) {
            b.u();
            b.b(-1);
        } else if (aq == 0) {
            if ((a & 0xA00) != 0) {
                b.b(37);
            } else if ((f & 1) != 0) {
                b.b(38);
            } else {
                b.b(36);
            }
        }
        b.j(0, 255);
        b.a(0, 160, 6);
        a.drawImage(I, 120, 160, 3);
        b.a(d, l);
        b.a(160, false);
        b.a(a, c);
        b.d();
    }

    private static final void ae() {
        p = 319;
        o = 4;
        b.a("/k");
        J = b.a(21066, 2506);
        b.b();
        System.gc();
    }

    private static final void af() {
        int n;
        int n2;
        b.o();
        if (aq == 1) {
            b.b(-1);
        } else if (aq == 0) {
            if (w != null && !f) {
                b.b(31);
            } else {
                b.b(39);
            }
        }
        b.j(0, 255);
        b.k(102, as);
        int n3 = T * 14 + 124;
        int n4 = 20;
        for (n2 = 0; n2 < T; ++n2) {
            n4 += 128 >> n2;
        }
        n2 = 120 - (n3 >> 1);
        int n5 = 160 - (n4 >> 1);
        b.c(n2, n5, n3, n4);
        a.setColor(0x222222);
        a.fillRect(n2, n5, n3, n4);
        a.setColor(0x666666);
        a.fillRect(83, 160, 74, 1);
        b.c(83, 160, 0, 0, T, false);
        b.c(157, 160, 0, 0, T, true);
        zCamera.clip(a, 96, 133, 48, 55);
        switch (a) {
            case 4: {
                n = 0;
                break;
            }
            case 5: {
                n = 1;
                break;
            }
            case 2: {
                n = 2;
                break;
            }
            case 3: {
                n = 3;
                break;
            }
            default: {
                n = 4;
            }
        }
        a.drawImage(J, 120, 133 - n * 55, 17);
        zCamera.clip(a, 0, 0, 240, 320);
        b.d();
    }

    private static final void ag() {
        int n;
        ab = a == 512 ? 8 : 7;
        int n2 = 0;
        for (n = 0; n < P; ++n) {
            if (m[n] != L) continue;
            n2 = n;
            break;
        }
        am = 0;
        n = ab >> 1;
        if ((ab & 1) == 0) {
            --n;
        }
        if (n2 >= n) {
            am = n2 < P - 1 - n ? n2 - n : P - ab;
        }
        an = am + ab;
        o = 4;
        p = M == N && b.n == null ? -1 : 319;
        b.v();
    }

    private static final void ah() {
        int n;
        int n2;
        int n3;
        b.o();
        if (aq == 1) {
            b.b(-1);
        } else if (aq == 0) {
            if (w != null && (w[0] & 0xFF800000) >>> 23 != 0 && M < N) {
                b.b(31);
            } else {
                b.b(39);
            }
        } else if ((c[8] & 0x201) != 0 && am > 0) {
            an = --am + ab;
        } else if ((c[8] & 0x8002) != 0 && an < P) {
            an = ++am + ab;
        }
        b.j(0, 255);
        b.k(272, ar);
        if (a == 2048) {
            String string = a[118] + ' ';
            string = g ? string + String.valueOf(1) : string + String.valueOf(2);
            b.a(a, c, 0, 48, u);
            b.a(string, 120, 48 - u, 3);
            n3 = 56;
            n2 = 46;
            n = 273;
        } else {
            n3 = 40;
            n2 = 30;
            n = 285;
        }
        b.g(ab, n3);
        b.a(P, 234, n2, n, 1);
        b.d();
    }

    private static final void ai() {
        X = 0;
        am = L >> 2 << 2;
        p = 319;
        o = 4;
        b.v();
    }

    /*
     * Enabled aggressive block sorting
     */
    private static final void aj() {
        block28: {
            int[] nArray;
            int[] nArray2;
            int n;
            int n2;
            int n3;
            int n4;
            int n5;
            int[] nArray3;
            String[] stringArray;
            int n6;
            int[] nArray4;
            int[] nArray5;
            int n7;
            block27: {
                block21: {
                    block23: {
                        block26: {
                            block25: {
                                block24: {
                                    block22: {
                                        n7 = P >> 2;
                                        b.o();
                                        if (aq != 1) break block22;
                                        b.b(-1);
                                        break block21;
                                    }
                                    if (aq != 0) break block23;
                                    if (M == O) break block24;
                                    if (w != null && !f) {
                                        b.b(31);
                                        break block21;
                                    } else {
                                        b.b(39);
                                    }
                                    break block21;
                                }
                                if (!f) break block25;
                                b.b(39);
                                break block21;
                            }
                            if ((f & 2) == 0) break block26;
                            n7 = (P >> 1) + Q;
                            int n8 = P >> 2;
                            int n9 = n7 >> 1;
                            nArray5 = new int[n9];
                            nArray4 = new int[n9];
                            for (n6 = 0; n6 < n8; ++n6) {
                                nArray5[n6] = m[n6 << 2];
                                nArray4[n6] = m[(n6 << 2) + 1];
                            }
                            for (n6 = 0; n6 < Q >> 1; ++n6) {
                                nArray5[n8 + n6] = P + (n6 << 1);
                                nArray4[n8 + n6] = P + (n6 << 1) + 1;
                            }
                            n6 = n7 >> 1;
                            stringArray = new String[n7];
                            nArray3 = new int[n7 * 3];
                            m = new byte[n7];
                            n5 = L;
                            i.a((long)L);
                            for (int j = 0; j < n6 - 2; ++j) {
                                int n10;
                                n4 = j << 1;
                                while ((n3 = nArray5[n10 = i.c(0, n9)]) == -1) {
                                }
                                nArray5[n10] = -1;
                                while ((n2 = nArray4[n = i.c(0, n9)]) == -1 || n10 == n) {
                                }
                                nArray4[n] = -1;
                                b.m[n4] = (byte)n4;
                                b.a(n3, n4, stringArray, nArray3, n5);
                                b.m[n4 + 1] = (byte)(n4 + 1);
                                b.a(n2, n4 + 1, stringArray, nArray3, n5);
                            }
                            nArray2 = new int[]{-1, -1};
                            n4 = 0;
                            nArray = new int[]{-1, -1};
                            n3 = 0;
                            break block27;
                        }
                        b.b[14] = 1;
                        n7 = (P >> 1) + Q;
                        int[] nArray6 = new int[n7];
                        int n11 = 0;
                        for (int j = 0; j < P; n11 += 2, j += 8) {
                            nArray6[n11] = m[j];
                            nArray6[n11 + 1] = m[j + 5];
                            nArray6[n11 + (n7 >> 1)] = m[j + 1];
                            nArray6[n11 + (n7 >> 1) + 1] = m[j + 4];
                        }
                        String[] stringArray2 = new String[n7];
                        int[] nArray7 = new int[n7 * 3];
                        int n12 = L;
                        for (int j = 0; j < n7; ++j) {
                            b.a(nArray6[j], j, stringArray2, nArray7, n12);
                        }
                        b.a(n7, stringArray2, nArray7);
                        m = null;
                        f = (byte)(f & 0xFFFFFFF6);
                        break block28;
                    }
                    if ((c[8] & 0x804) != 0) {
                        if ((am -= 4) < 0) {
                            am = n7 - 1 << 2;
                        }
                    } else if ((c[8] & 0x2008) != 0 && (am += 4) > n7 - 1 << 2) {
                        am = 0;
                    }
                }
                b.j(0, 255);
                b.k(102, ar);
                Image image = a == 4 ? d : (a == 5 ? k : c);
                b.a(a, image, 0, 83, u);
                char c2 = '\u0000';
                c2 = (char)(65 + (am >> 2));
                b.a(a[180] + ' ' + c2, 120, 83 - u, 3);
                b.a(0, 62, 170, 79 - u);
                b.g(4, 91);
                b.d();
                return;
            }
            for (n = 0; n < n6; ++n) {
                if (nArray5[n] != -1) {
                    nArray2[n4] = nArray5[n];
                    nArray5[n] = -1;
                    if (nArray4[n] != -1) {
                        if (nArray[1 - n4] != -1) {
                            nArray[n4] = nArray[1 - n4];
                        } else {
                            n3 = n4;
                        }
                        nArray[1 - n4] = nArray4[n];
                        nArray4[n] = -1;
                    }
                    ++n4;
                    continue;
                }
                if (nArray4[n] == -1) continue;
                nArray[n3++] = nArray4[n];
                nArray4[n] = -1;
            }
            n4 = 0;
            for (n = n6 - 2; n < n6; ++n) {
                n2 = n << 1;
                b.m[n2] = (byte)n2;
                b.a(nArray2[n4], n2, stringArray, nArray3, n5);
                b.m[n2 + 1] = (byte)(n2 + 1);
                b.a(nArray[n4++], n2 + 1, stringArray, nArray3, n5);
            }
            b.a(n7, stringArray, nArray3);
            o = null;
            f = (byte)(f & 0xFFFFFFF6 | 0x10 | 0x20);
        }
        if ((f & 0x10) != 0) {
            b.b(30);
        } else {
            b.b(36);
        }
        b.i(true);
        b.ck();
    }

    private static final void ak() {
        b.j(0, 255);
        b.a(0, 160, 6);
        b.a(a[119], 120, 160, 3);
        if (at != 0) {
            --at;
            return;
        }
        if ((f & 0x10) != 0) {
            b.b(31);
        } else {
            b.b(36);
        }
        b.ck();
    }

    private static final void al() {
        b.p();
        c = a[44];
        b.p(90);
        o = 4;
    }

    private static final void am() {
        b.o();
        b.d(true);
        b.j(0, 255);
        b.k(au, ar);
        b.a(null);
        b.d();
    }

    private static final void an() {
        p = -1;
        o = 4;
        b.a("/o");
        b.a(0, 23532);
        b.c();
        b.a("/p");
        b.b(0, 65535);
        b.c();
    }

    private static final void ao() {
        int n;
        b.o();
        if (aq == 1) {
            b.b(-1);
        }
        b.j(0, 255);
        b.k(357, ar);
        int n2 = 90;
        int n3 = w.length > 5 ? 5 : w.length;
        for (int j = 0; j < n3 && ((n = w[j]) & 0xFF800000) >>> 23 != 0; ++j) {
            int n4 = (n & 0xFFFF0) >> 4;
            int n5 = n4 + 116 + ((n & 0xF) << 1);
            n5 = ((a[n5] & 0xFF) << 8 | a[n5 + 1] & 0xFF) + 5;
            try {
                int n6 = ((b[n5] & 0xFF) << 8 | b[n5 + 1] & 0xFF) + 2;
                String string = DataInputStream.readUTF(new DataInputStream(new ByteArrayInputStream(b, n5, n6)));
                n2 = b.a(n2, j + 1, a[n4] & 0xFF, string, Integer.toString((n & 0xFF800000) >>> 23));
                continue;
            }
            catch (Throwable throwable) {}
        }
        b.d();
    }

    private static final void ap() {
        int n;
        int n2;
        int n3;
        p = f || M == N ? -1 : 319;
        if (a != 0L) {
            if (e == null) {
                if ((a & 0x1400) != 0) {
                    int n4;
                    int n5;
                    int n6;
                    int n7;
                    if ((f & 0x11) != 0) {
                        S = P >> 1;
                        n7 = -1;
                    } else {
                        n3 = P >> N - M;
                        S = (byte)(P / (n3 << 1));
                        n7 = n3 = n3;
                    }
                    if ((f & 1) != 0) {
                        n3 = P >> 2;
                        e = new byte[S << 1];
                        byte[] byArray = null;
                        if ((f & 2) != 0) {
                            n6 = M << 2;
                            Object var6_6 = null;
                            byArray = new byte[]{j[n6], j[n6 + 1], j[n6 + 2], j[n6 + 3]};
                        } else {
                            byArray = b.a(2);
                        }
                        for (n2 = 0; n3 != n2; ++n2) {
                            n5 = n2 << 2;
                            for (n4 = 0; 4 != n4; ++n4) {
                                b.e[n5 + n4] = (byte)(byArray[n4] + n5);
                            }
                        }
                    } else if ((f & 0x10) != 0) {
                        e = new byte[S << 1];
                        for (n3 = 0; n3 < S; ++n3) {
                            int n8 = n3 << 1;
                            if ((f & 8) != 0) {
                                b.e[n8] = m[n8 + 1];
                                b.e[n8 + 1] = m[n8];
                                continue;
                            }
                            b.e[n8] = m[n8];
                            b.e[n8 + 1] = m[n8 + 1];
                        }
                    } else {
                        int n9 = S << 1;
                        e = new byte[n9];
                        n2 = M - O;
                        n5 = 0;
                        n4 = 0;
                        while (n9 != n4) {
                            for (n6 = 0; n3 != n6; ++n6) {
                                int n10 = (f & 0x20) != 0 ? m[n5 + n6] : n5 + n6;
                                int n11 = n10 * 3;
                                if (b[n11] < n2) continue;
                                if ((f & 8) != 0 && (n4 & 1) != 0) {
                                    b.e[n4] = e[n4 - 1];
                                    b.e[n4 - 1] = (byte)n10;
                                } else {
                                    b.e[n4] = (byte)n10;
                                }
                                ++n4;
                                break;
                            }
                            n5 += n3;
                        }
                    }
                } else {
                    S = a == 512 ? (a >= 6 ? 10 : 8) : 8;
                    e = b.a(S);
                }
                for (n3 = 0; n3 < S; ++n3) {
                    if (e[n3 << 1] != L && e[(n3 << 1) + 1] != L) continue;
                    e = n3;
                    break;
                }
            }
            o = 4;
        } else {
            o = -1;
        }
        if (b.n != null && b.n[0] != -1) {
            if ((f & 2) != 0) {
                n3 = 3;
                n = 56;
            } else {
                n3 = 5;
                n = 39;
            }
        } else if (b.n == null && (f & 0xE) == 14) {
            n3 = 5;
            n = 39;
        } else {
            n3 = 8;
            n = 22;
        }
        am = 0;
        if (S > n3) {
            n2 = n3 >> 1;
            if ((n3 & 1) == 0) {
                --n2;
            }
            if (e >= n2) {
                am = e < S - 1 - n2 ? e - n2 : S - n3;
            }
        } else {
            n3 = S;
        }
        an = am + n3;
        W = 176 - (n3 * n - 6 >> 1);
        ab = W + n3 * n - 6;
        String string = a[108] + ' ' + String.valueOf(M + 1);
        switch (a) {
            default: {
                f = string;
                break;
            }
            case 2048: {
                f = a[118] + ' ';
                f = g ? f + String.valueOf(1) : f + String.valueOf(2);
                f = f + " - " + string;
                break;
            }
            case 1024: 
            case 4096: {
                f = b.a(S, O, string);
            }
        }
        b.v();
    }

    private static final void aq() {
        int n = an - am;
        b.o();
        if (aq == 1) {
            b.b(-1);
        } else {
            if (aq == 0) {
                if (a == 0L) {
                    if ((a & 0xA00) != 0) {
                        b.b(37);
                        ++M;
                    } else if ((f & 1) != 0) {
                        b.b(38);
                        ++M;
                    } else {
                        if ((f & 0x10) != 0) {
                            if ((f & 8) != 0) {
                                b.b(30);
                            } else {
                                b.b(31);
                            }
                        } else {
                            b.b(36);
                        }
                        b.h(false);
                    }
                    e = null;
                    b.n = null;
                    b.ck();
                    return;
                }
                int n2 = e << 1;
                j = 0;
                if (e[n2 + 1] == L) {
                    j = 1;
                }
                k = 1 - j;
                b.y[b.j] = e[n2 + j];
                b.y[b.k] = e[n2 + k];
                b.a("/o");
                b.a(0, 23180);
                b.c();
                b.e(j, u[L * 3]);
                b.e(k, u[y[k] * 3]);
                b.b();
                b.h(j);
                b.h(k);
                b.b(43);
                return;
            }
            if ((c[8] & 0x8203) != 0) {
                if ((c[8] & 0x201) != 0 && am > 0) {
                    --am;
                } else if ((c[8] & 0x8002) != 0 && an < S) {
                    ++am;
                }
                an = am + n;
            }
        }
        b.j(0, 255);
        b.k(285, ar);
        Image image = a == 4 ? d : (a == 5 ? k : c);
        b.a(a, image, 0, W + -24, u);
        b.a(f, 120, W + -24 - u, 3);
        int n3 = W;
        for (int j = 0; j < n; ++j) {
            int n4 = j + am;
            int n5 = n4 << 3;
            byte by = e[n4 << 1];
            byte by2 = e[(n4 << 1) + 1];
            if (n4 == e) {
                a.setColor(0x99DDEE);
                b.a(a, g, 0, n3, 16);
            } else if (b.n != null && b.n[0] != -1 || (f & 0xE) == 14) {
                a.setColor(0);
            } else {
                a.setColor(0xFFFFFF);
            }
            b.b(30, n3 + 1, u[by * 3 + 1], 0);
            b.a(g[by], 55, n3 + 8, 6);
            b.b(189, n3 + 1, u[by2 * 3 + 1], 0);
            b.a(g[by2], 185, n3 + 8, 10);
            if (b.n != null) {
                b.b(n3, b.n[n5 + 2], b.n[n5 + 3]);
                if (b.n[n5] != -1 && S != 1) {
                    a.setColor(0xFFFFFF);
                    if ((f & 2) != 0) {
                        b.a(a[2], 90, (n3 += 17) + 8, 10);
                        b.b(n3, b.n[n5 + 6], b.n[n5 + 7]);
                    }
                    n3 += 17;
                    String string = g[b.n[n5]] + " (Q)";
                    if (b.n[n5 + 1] != 0) {
                        if (b.n[n5 + 1] == 16) {
                            b.a(string, 90, n3 + 8, 10);
                            b.a(a[347], 150, n3 + 8, 6);
                            b.b(n3, b.n[n5 + 4], b.n[n5 + 5]);
                        } else {
                            b.a("-", 120, n3 + 8, 3);
                            b.a(string, 105, n3 + 8, 10);
                            b.a(a[3], 135, n3 + 8, 6);
                        }
                    } else {
                        b.a(string, 120, n3 + 8, 3);
                    }
                }
            } else {
                b.a("-", 120, n3 + 8, 3);
                if ((f & 0xE) == 14) {
                    a.setColor(0xFFFFFF);
                    a.fillRect(0, n3 += 17, 240, 16);
                    b.a(a[2], 90, n3 + 8, 10);
                    b.b(n3, b[by * 3 + 2], b[by2 * 3 + 1]);
                }
            }
            n3 += 22;
        }
        b.d();
    }

    private static final void ar() {
        c = a[63];
        b.p(90);
        p = -1;
        o = 4;
    }

    private static final void as() {
        b.o();
        b.d(true);
        b.j(0, 255);
        b.k(394, ar);
        b.z();
        b.a(null);
        b.d();
    }

    private static final void at() {
        if (8 == a) {
            c = a[12];
        } else if (32 == a) {
            c = a[13];
        } else {
            if (a == 0L) {
                b.ck();
                b.q(72);
                b.q(41);
                b.q(42);
                if (a == 64) {
                    b.q(73);
                } else {
                    b.q(41);
                    b.q(42);
                    b.q(43);
                }
                b.q();
            }
            c = a[14];
        }
        b.p(90);
        p = 319;
        o = 4;
    }

    private static final void au() {
        b.o();
        if (aq == 0) {
            if (a == 64) {
                g.A = 0;
                g.G = 1;
                g.L = 0;
            }
            b.b(7);
        } else {
            b.d(false);
        }
        b.j(0, 255);
        b.k(169, ar);
        b.a(null);
        b.d();
    }

    private static final void av() {
        if (a == 0) {
            c = a[16];
            b.p(90);
        } else {
            c = a == 8 ? a[26] : (a == 256 ? a[27] : a[25]);
            b.p(-1);
        }
        o = 4;
    }

    private static final void aw() {
        b.o();
        b.d(true);
        if (a == 0) {
            b.j(0, 255);
            b.k(326, ar);
            b.z();
        } else {
            g.v();
            b.n(326);
            b.m(W);
        }
        b.a(null);
        b.d();
    }

    private static final void ax() {
        if (i == 19) {
            c = a[54];
            ab = 92;
        } else if (i == 17) {
            c = a[53];
            ab = 153;
        } else {
            c = a[55];
            ab = 251;
        }
        b.p(90);
        o = 4;
    }

    private static final void ay() {
        b.o();
        b.d(true);
        b.j(0, 255);
        b.k(ab, ar);
        b.z();
        b.a(null);
        b.d();
    }

    private static final void az() {
        t = new int[14];
        int n = X << 1;
        b.a(0, h[n], 80, 68, 0, false);
        b.a(1, h[n + 1], 188, 68, 0, false);
        p = -1;
        o = 4;
    }

    private static final void aA() {
        b.o();
        if (aq == 1) {
            b.b(-1);
        } else if ((c[8] & 0x280C) != 0) {
            if ((c[8] & 0x2008) != 0) {
                X = (X + 1) % V;
            } else if (--X < 0) {
                X = V - 1;
            }
            int n = X << 1;
            b.a(0, h[n], 80, 68, 0, false);
            b.a(1, h[n + 1], 188, 68, 0, false);
        } else {
            b.i(0);
            b.i(1);
        }
        b.j(0, 255);
        Image image = a == 4 ? d : (a == 5 ? k : c);
        b.a(a, image, 0, 38 + u, u);
        b.a(a[203 + X], 120, 38, 3);
        b.a(X, 42, 190, 34);
        b.d(0, 0, 62, 192, 0, false);
        b.a(a[94], 15, 69, 6);
        b.j(0);
        b.d(0, 0, 170, 192, 0, false);
        b.a(a[93], 15, 177, 6);
        b.j(1);
        b.d();
    }

    private static final void aB() {
        if (Z == 62) {
            b.c(false);
        }
        c = e == null || d == null ? a[52] : a[51];
        b.p(90);
        o = 4;
    }

    private static final void aC() {
        b.o();
        b.d(true);
        b.j(0, 255);
        b.k(182, ar);
        b.z();
        b.a(null);
        b.d();
    }

    private static final void aD() {
        t = new int[7];
        if (i == 21) {
            ab = i[(X << 1) + 1];
            b.a(0, i[X << 1], 81, 200, ab, true);
            au = 247;
        } else {
            ab = j[(X << 1) + 1];
            b.a(0, j[X << 1], 81, 200, ab, true);
            au = 154;
        }
        p = -1;
        o = 4;
    }

    private static final void aE() {
        b.o();
        if (aq == 1) {
            b.b(-1);
        } else if ((c[8] & 0x280C) != 0) {
            if ((c[8] & 0x2008) != 0) {
                X = (X + 1) % V;
            } else if (--X < 0) {
                X = V - 1;
            }
            if (i == 21) {
                ab = i[(X << 1) + 1];
                b.a(0, i[X << 1], 81, 200, ab, true);
            } else {
                ab = j[(X << 1) + 1];
                b.a(0, j[X << 1], 81, 200, ab, true);
            }
        } else {
            b.i(0);
        }
        b.j(0, 255);
        Image image = a == 4 ? d : (a == 5 ? k : c);
        b.a(a, image, 0, 58, u);
        b.a(a[au + X], 120, 58 - u, 3);
        b.a(X, 42, 190, 54 - u);
        if (ab > 1) {
            int n = t[0];
            int n2 = t[2];
            for (int j = 0; j < ab; ++j) {
                int n3 = t[1];
                switch (n + j) {
                    case 240: 
                    case 241: 
                    case 242: {
                        zCamera.clip(a, 0, t[5], 240, t[6]);
                        a.clipRect(n3, n2, 10, 6);
                        a.drawImage(g.d, n3, n2 - j * 6, 20);
                        n3 = 25;
                        break;
                    }
                    case 245: {
                        zCamera.clip(a, 0, t[5], 240, t[6]);
                        g.a(n3 + 2, n2 + 2);
                        n3 = 25;
                        break;
                    }
                    case 246: {
                        zCamera.clip(a, 0, t[5], 240, t[6]);
                        g.a(n3 + 2, n2 + 2, 0);
                        n3 = 25;
                    }
                }
                b.a(a[n + j], '|', n3, n2, t[3], 0);
                n2 += 8 + b.b(a[n + j]);
            }
        } else {
            b.j(0);
        }
        b.d();
    }

    private static final void aF() {
        ad = 0;
        X = 0;
        p = -1;
        o = 4;
        b.k(0);
    }

    private static final void aG() {
        b.o();
        if (aq == 1) {
            b.b(-1);
        } else if ((c[8] & 0x804) != 0) {
            switch (ad) {
                case 0: {
                    if (am == 0) {
                        ad = 2;
                        break;
                    }
                    b.l(am);
                    break;
                }
                case 1: {
                    if (am == 0) {
                        ad = 0;
                        b.l(z);
                        break;
                    }
                    am -= 3;
                    break;
                }
                default: {
                    ad = 1;
                    am = 17;
                    am = 15;
                    break;
                }
            }
        } else if ((c[8] & 0x2008) != 0) {
            switch (ad) {
                case 0: {
                    if (an >= z) {
                        ad = 1;
                        am = 0;
                        break;
                    }
                    b.k(an);
                    break;
                }
                case 1: {
                    if (am >= 15) {
                        ad = 2;
                        break;
                    }
                    am += 3;
                    break;
                }
                default: {
                    ad = 0;
                    b.k(0);
                    break;
                }
            }
        } else if (aq == 1) {
            b.b(-1);
        }
        b.j(0, 255);
        b.k(1, ar);
        b.a(a, c, 0, 75, u);
        b.a(0, 47, 185, 75 - u);
        a.setColor(0);
        int n = 90;
        block8 : switch (ad) {
            case 0: {
                b.a(a[251], 120, 78 - u, 3);
                for (int j = am; j < an; ++j) {
                    String string = "";
                    if (j == 0) {
                        string = a.getAppProperty("MIDlet-Name");
                    } else {
                        int n2 = k[j << 1];
                        if (n2 == 452) {
                            string = string + a[n2] + ' ' + a.getAppProperty("MIDlet-Version");
                            String string2 = a.getAppProperty("MIDlet-Build");
                            if (string2 != null) {
                                string = string + " - " + a[18] + ' ' + string2;
                            }
                        } else {
                            string = n2 == 351 ? string + a[n2] + ' ' + 240 + 'x' : e[n2];
                        }
                    }
                    av = b.b(string) + 10;
                    b.a(string, '|', 12, n + (av >> 1), 6, -1);
                    n += av;
                }
                break;
            }
            case 1: {
                b.a(a[97], 120, 78 - u, 3);
                int n3 = 3;
                for (int j = am << 1; j < 36; ++j) {
                    String string;
                    if ((j & 1) != 0) {
                        string = d[j >> 1];
                    } else {
                        if (n3-- <= 0) break block8;
                        string = e[44 + (j >> 1)];
                    }
                    av = b.b(string) + 8;
                    if ((j & 1) != 0) {
                        b.a(string, '|', 120, n + (av >> 1), 3, -1);
                        n += av + 8;
                        continue;
                    }
                    b.a(string, '|', 12, n + (av >> 1), 6, -1);
                    n += av;
                }
                break;
            }
            default: {
                b.a(a[97], 120, 78 - u, 3);
                av = b.b(a[109]) + 32;
                b.a(a[109], '|', 120, 90 + (av >> 1), 3, -1);
            }
        }
        b.d();
    }

    /*
     * Unable to fully structure code
     */
    private static final void aH() {
        block5: {
            block6: {
                block7: {
                    block4: {
                        b.V = 0;
                        b.t = new int[7];
                        if (b.i != 25) break block4;
                        if (b.g != null) {
                            var0 = 170;
                            b.p = 264;
                            b.o = 263;
                        } else {
                            var0 = 176;
                            b.p = -1;
                            b.o = 4;
                        }
                        break block5;
                    }
                    if ((b.a & 127L) != (long)b.Z) break block6;
                    if (b.b == null) break block7;
                    var0 = 170;
                    ** GOTO lbl31
                }
                var0 = 174;
                b.p = -1;
                b.o = 4;
                break block5;
            }
            b.p = 319;
            if (b.b == null) {
                var0 = 174;
                b.o = -1;
            } else {
                var0 = 172;
                b.o = b.Z == 26 ? 133 : 367;
lbl31:
                // 2 sources

                b.p = 264;
                b.o = 263;
                b.g = b.b;
            }
        }
        b.a(0, var0, 90, 130, 0, true);
    }

    private static final void aI() {
        b.o();
        if (aq == -1) {
            b.i(0);
        } else if (aq == 0 && g != null) {
            String string = g;
            try {
                a.c();
                a.platformRequest(string);
            }
            catch (Throwable throwable) {}
            b.b(65);
        } else {
            b.b(-1);
        }
        b.j(0, 255);
        if (i == 25) {
            b.k(175, ar);
        } else {
            b.k(173, ar);
        }
        a.setColor(0);
        a.fillRect(0, 90, 240, av);
        b.j(0);
        b.a(90, 90 + av, (byte)1);
        b.d();
    }

    private static final void aJ() {
        int n;
        c = a[17];
        if (i == 26) {
            b.l(13, 65);
            au = 133;
            n = a == 64 ? 33 : (a == 4 ? 135 : 134);
        } else {
            b.l(13, 5);
            au = 283;
            n = a == 64 ? 38 : (a == 4 ? 356 : 355);
        }
        f = a == 64 ? a[n] : (a == 4 ? a[n] : (a == 0 || (a & 0x128) != 0 || a ? a[n].substring(0, a[n].indexOf(42)) : ((a & 0x2013) != 0 ? a[n].substring(0, a[n].lastIndexOf(42)).replace('*', ' ') : a[n].replace('*', ' '))));
        av = b.b(f) + 10;
        if (Z != 62) {
            b.p(90 + av + 8);
        } else {
            b.p(-1);
            W += av + 8 >> 1;
        }
        o = 4;
    }

    private static final void aK() {
        b.o();
        b.d(true);
        if (Z != 62) {
            b.j(0, 255);
            b.k(au, ar);
            b.a(f, 93);
        } else {
            g.v();
            b.n(au);
            b.m(W - av - 5);
            b.a(f, W - av - 5);
        }
        b.a(null);
        b.d();
    }

    private static final void aL() {
        block15: {
            block13: {
                block14: {
                    if ((a & 0x1E00) != 0) {
                        ak = 3;
                        ah = 5;
                        aj = 62;
                        ai = 25;
                    } else {
                        ak = 3;
                        ah = 6;
                        aj = 63;
                        ai = 25;
                    }
                    ag = ah / ak;
                    if (ah % ak != 0) {
                        ++ag;
                    }
                    o = zDsp.a() == 8 ? 0 : 4;
                    p = 319;
                    ab = 0;
                    X = 0;
                    if (a != 0L) break block13;
                    b.a[0] = null;
                    b.a[1] = null;
                    b.z[0] = -1;
                    b.z[1] = -1;
                    b.y[0] = -1;
                    b.y[1] = -1;
                    System.gc();
                    b.ck();
                    if (a != 2) break block14;
                    b.q(27);
                    break block15;
                }
                if ((a & 0x1C0) == 0) break block15;
                b.q(72);
                break block15;
            }
            if (z[j] != -1) {
                int n;
                if (z[k] != -1) {
                    n = z[k];
                    b.z[b.k] = -1;
                } else if (a[j] == null) {
                    n = z[j];
                    b.z[b.j] = -1;
                } else {
                    n = -1;
                }
                if (!a && n > -1) {
                    int n2 = 0;
                    while (n != q[n2 << 1]) {
                        if ((aj & 1 << n2) != 0) {
                            ab = n2;
                            ++X;
                        }
                        ++n2;
                    }
                }
            }
        }
        if (z[j] != -1) {
            au = 361;
            return;
        }
        if (a == 512) {
            au = 360;
            return;
        }
        au = 362;
    }

    private static final void aM() {
        b.o();
        if (aq == 1) {
            b.b(-1);
        } else if (aq == 0) {
            b.b(42);
        } else if (!a) {
            b.a(ah, ak, ag, true);
        }
        b.j(0, 255);
        b.k(au, ar);
        if (a[j] != null) {
            b.a(50, 35, true);
            b.a(j, 52, -1, false, false);
        }
        int n = ag * 54;
        b.a(110, n + -126, (byte)3);
        n = ai;
        int n2 = 117;
        int n3 = 0;
        int n4 = 0;
        while (n4 < ah) {
            if ((aj & 1 << n3) != 0) {
                if (X == n4) {
                    ab = n3;
                    a.drawImage(Liga, n - 3, n2 - 3, 20);
                    a.drawImage(Liga, n - 2, n2 - 2, 20);
                }
                int n5 = n3;
                int n6 = n2;
                int n7 = n;
                a.setColor(0x667766);
                zCamera.clip(a, n7, n6, 60, 60);
                a.drawImage(D, n7, n6 - n5 * 60, 20);
                if (a && n5 != 0) {
                    n5 = n6;
                    do {
                        a.drawImage(b.n, n7, n5, 20);
                    } while ((n5 += 12) < n6 + 60);
                }
                zCamera.clip(a, 0, 0, 240, 320);
                if (++n4 % ak != 0) {
                    n += 68;
                } else {
                    n = ai;
                    if (ah - n4 < ak) {
                        n += 25;
                    }
                    n2 += 74;
                }
            }
            ++n3;
        }
        Image image = a == 4 ? d : (a == 5 ? k : c);
        b.a(a, image, 0, 99, u);
        b.a(X, 47, 185, 95 - u);
        int n8 = q[(ab << 1) + 1];
        b.a(a[n8], 120, 99 - u, 3);
        b.d();
    }

    private static final void aN() {
        int n;
        p = 319;
        o = 4;
        if (y[k] != -1) {
            if ((a & 0x28) != 0) {
                X = y[j];
                b.y[b.j] = -1;
                b.a[b.j] = null;
                a = null;
            } else {
                X = y[k];
                b.a[b.k] = null;
            }
            b.y[b.k] = -1;
            b.a[b.k] = null;
        } else if (y[j] != -1 && z[k] == -1) {
            X = y[j];
            b.y[b.j] = -1;
            b.a[b.j] = null;
            a = null;
        } else {
            X = 0;
        }
        if (y[j] == -1) {
            au = 362;
            b.g(z[j]);
        } else {
            au = 361;
            b.g(z[k]);
        }
        ag = ae / 8;
        if (ae % 8 != 0) {
            ++ag;
        }
        if ((n = !a ? ag : 1) > 4) {
            am = X / 8 << 3;
            if (am + 32 > ae) {
                am = n - 4 << 3;
            }
        } else {
            am = 0;
        }
        if ((an = am + 32) > ae) {
            an = ae;
        }
        if (Z == 70) {
            b.b();
            b.b();
            if (zDsp.a() == 8) {
                b.b();
            }
        }
    }

    private static final void aO() {
        b.o();
        if (aq == 1) {
            b.b(-1);
        } else {
            if (aq == 0) {
                if (a == 4) {
                    b.y[b.j] = X;
                    if (zDsp.a() == 8) {
                        b.q(7);
                        b.q(71);
                    } else {
                        b.q(43);
                    }
                    b.q(70);
                    b.b(-1);
                    return;
                }
                if (a[j] == null) {
                    b.y[b.j] = X;
                    b.h(j, y[j]);
                    if ((a & 0x1E00) != 0) {
                        b.b(35);
                    } else if ((a & 0x28) != 0) {
                        b.y[b.k] = y[j];
                        b.h(k, y[k]);
                        b.b(13);
                    } else if ((a & 0xC0) != 0) {
                        b.y[b.k] = 0;
                        b.a("/m");
                        b.a(5476, 911);
                        int n = p[7] + 1;
                        n = (a[n] & 0xFF) << 8 | a[n + 1] & 0xFF;
                        b.b();
                        b.a("/o");
                        b.a(0, 23180);
                        b.e(k, n);
                        b.b();
                        b.h(k);
                        if (a == 64) {
                            b.b(73);
                        } else {
                            b.b(44);
                        }
                    } else {
                        b.b(41);
                    }
                } else {
                    b.y[b.k] = X;
                    b.h(k, y[k]);
                    b.b(43);
                }
                x = null;
                return;
            }
            if (!a) {
                b.a(ae, 8, ag, false);
            } else if (b != 1) {
                b.a(7, 8, 1, false);
            } else {
                b.a(2, 8, 1, false);
            }
        }
        b.j(0, 255);
        b.k(au, ar);
        b.a(50, 35, true);
        b.A();
        if (a[j] == null) {
            b.a(j, 52, -1, true, true);
        } else {
            b.a(j, 52, -1, false, true);
            b.a(k, 52, -1, true, true);
        }
        Image image = a == 4 ? d : (a == 5 ? k : c);
        b.a(a, image, 0, 171, u);
        b.a(g[X << 1], 120, 171 - u, 3);
        b.a(X, 42, 190, 167 - u);
        int n = ag > 4 ? 88 : 22 * ag;
        int n2 = 0;
        while (n2 + am < ae && n2 + am < an) {
            int n3 = n2 + am;
            int n4 = 8 + 29 * (n2 % 8);
            int n5 = 186 + 22 * (n2 / 8);
            if (y[0] == n3 && z[0] == z[1]) {
                a.drawImage(kursortim1, n4 - 3, n5 - 3, 20);
                a.drawImage(kursortim2, n4 - 2, n5 - 2, 20);
                a.drawImage(kursortim3, n4 - 1, n5 - 1, 20);
            }
            if (X == n3) {
                a.drawImage(kursortim, n4 - 2, n5 - 2, 20);
            }
            b.b(n4, n5, x[n3 * 5 + 1], 0);
            if (a && (b != 1 && n2 >= 7 || b == 1 && n2 >= 2)) {
                zCamera.clip(a, n4 + 1, n5 + 1, 19, 12);
                a.drawImage(b.n, n4 + 1, n5 + 1, 20);
                zCamera.clip(a, 0, 0, 240, 320);
            }
            ++n2;
        }
        b.a(ae, 228, 169, n + 182 + 5, 4);
        b.d();
        a.drawImage(g.ovP("/Ervan/B/Profil Tim.png"), 0, 100, 20);
    }

    private static final void aP() {
        if (a == null) {
            al = 1;
            b.A[0] = 0;
            b.A[1] = 1;
        }
        if (b == null) {
            b.a("/o");
            b = new Image[8];
            b = new byte[132];
            int n = a[0][0] + 1;
            int n2 = a[1][0] + 1;
            if (n >= n2) {
                System.arraycopy(b.a(n2, 66), 0, b, 66, 66);
                if (n2 == n) {
                    System.arraycopy(b, 66, b, 0, 66);
                } else {
                    System.arraycopy(b.a(n, 66), 0, b, 0, 66);
                }
            } else {
                System.arraycopy(b.a(n, 66), 0, b, 0, 66);
                System.arraycopy(b.a(n2, 66), 0, b, 66, 66);
            }
            b.c();
            b.a("/q");
            b.a(0, 682);
            b.b[0] = b.a(56, 0, 33);
            b.b[1] = b.a(56, 33, 33);
            b.b[4] = b.a(56, 66, 33);
            b.b[5] = b.a(56, 99, 33);
            b.a(682, 249);
            b.b[2] = b.a(50, 0, 27);
            b.b[3] = b.a(50, 33, 27);
            b.b[6] = b.a(50, 66, 27);
            b.b[7] = b.a(50, 99, 27);
            b.b();
            System.gc();
        }
        o = a == 4 ? 0 : 4;
        p = 319;
    }

    private static final void aQ() {
        b.o();
        if (aq == 1) {
            if (a == 4) {
                b.b(5);
                return;
            }
            b = null;
            a = null;
            System.gc();
            if (a > 256) {
                b.a[b.k] = null;
                b.a[b.k] = null;
                b.y[b.k] = -1;
            }
            b.b(-1);
            return;
        }
        if (aq == 0) {
            if (a == 4) {
                b.q(7);
                b.q(70);
                b.b(-1);
            } else if (a == 256) {
                b.b(13);
            } else {
                b.b(44);
            }
        } else if ((c[8] & 0x280C) != 0) {
            if ((c[8] & 0x2008) != 0) {
                --al;
            } else if ((c[8] & 0x804) != 0) {
                ++al;
            }
            b.A[0] = al >> 1 & 1;
            b.A[1] = al + 1 >> 1 & 1;
        }
        if (q % 2 == 0) {
            ++ab;
            ab %= 6;
        }
        b.j(0, 255);
        b.k(363, ar);
        b.a(50, 35, true);
        b.A();
        b.a(0, 52, -1, false, true);
        b.a(1, 52, -1, false, true);
        Image image = a == 4 ? d : (a == 5 ? k : c);
        b.a(a, image, 0, 163 + u, u);
        b.a(a[451], 120, 171 - u, 3);
        b.a(X, 48, 184, 167 - u);
        a.drawImage(g.ovK("/Ervan/B/BG Kostum.png"), 20, 80, 20);
        b.a(182, 242, (byte)3);
        b.a(a[383 + A[0]], 50, 127, 24);
        b.a(a[383 + A[1]], 190, 127, 20);
        a.drawImage(g.ovL("/Ervan/B/Lantai.png"), 20, 178, 20);
        a.drawImage(b[2 + A[0]], 37, 90, 17);
        a.drawRegion(b[6 + A[1]], 0, 0, 19, 28, 2, 203, 90, 17);
        zCamera.clip(a, 77, 191, 17, 33);
        a.drawImage(b[0 + A[0]], 77, 191 - ab * 33, 20);
        zCamera.clip(a, 146, 191, 17, 33);
        a.drawImage(b[4 + A[1]], 146, 191 - ab * 33, 20);
        zCamera.clip(a, 0, 0, 240, 320);
        b.d();
    }

    private static final void aR() {
        int n;
        if (a == 0L) {
            b.ck();
            if (a == 8192) {
                b.q(83);
                b.q(87);
                b.q(43);
            } else {
                if (a == 128) {
                    b.q(72);
                } else {
                    b.q(27);
                }
                b.q(41);
                b.q(42);
                if (a != 128) {
                    b.q(41);
                    b.q(42);
                    b.q(43);
                }
            }
        }
        if (a == null) {
            b.q();
        }
        b.l(21, 7);
        c = a[11];
        if ((a & 0x1E00) != 0) {
            n = 0;
            int n2 = 11;
            while (n2-- > 0) {
                if (b.a[b.af + n2].a) continue;
                ++n;
            }
            n = n >= 7 ? 1 : 0;
        } else {
            n = 1;
        }
        b.c[0] = n != 0 ? 21 : 78;
        b.p(90);
        o = 4;
    }

    private static final void aS() {
        b.o();
        if (a == 128 && (c[8] & 0x40) != 0) {
            b.m();
            b.b(-1);
            return;
        }
        b.d(true);
        b.j(0, 255);
        b.k(287, ar);
        b.z();
        b.a(null);
        b.d();
    }

    private static final void aT() {
        X = 0;
        p = -1;
        o = 4;
        am = 0;
        an = 14;
        ap = -1;
        ao = 0xFFFF00;
        k = false;
    }

    private static final void aU() {
        b.o();
        if ((c[8] & 0x40) != 0) {
            b.b(-1);
        } else if ((c[8] & 0x1010) != 0) {
            if (ap == -1) {
                ap = X;
                ao = 0x88BBCC;
            } else {
                if (ap != X) {
                    int n = X + af;
                    int n2 = ap + af;
                    if (ap < 11 ^ X >= 11) {
                        b.c(n2, n);
                    } else {
                        c c2;
                        c c3;
                        if (ap < 11) {
                            c3 = a[n2];
                            c2 = a[n];
                        } else {
                            c3 = a[n];
                            c2 = a[n2];
                        }
                        if (c2.b == 2 || c3.a || c2.a) {
                            return;
                        }
                        if (g.b == null) {
                            b.c(n2, n);
                        } else if (c3.a != null) {
                            if (c2.a != c3) {
                                return;
                            }
                            c3.b = 0;
                            c3.a = null;
                            c2.b = 0;
                            c2.a = null;
                            --l;
                        } else {
                            if (c2.a != null || l >= 3) {
                                return;
                            }
                            c3.b = (byte)2;
                            c3.a = c2;
                            c2.b = 1;
                            c2.a = c3;
                            ++l;
                        }
                    }
                }
                ap = -1;
                ao = 0xFFFF00;
            }
        } else {
            b.B();
        }
        b.j(0, 255);
        b.k(57, as);
        b.b((byte)3);
        b.b(j, 53, 58, 1 << X | 1 << ap, false);
        b.d();
    }

    private static final void aV() {
        int n;
        int n2 = a[j][2];
        if ((n2 & 0x1000) != 0) {
            n = n2 >> 8 & 0xF;
            X = 0;
        } else {
            n = n2 >> 2 & 0xF;
            X = n + 1;
        }
        short[] sArray = new short[55];
        c = sArray;
        sArray[0] = 110;
        b.c[1] = (short)(n2 >> 8 & 0xF);
        b.c[2] = 1;
        b.c[3] = (short)(n2 >> 6 & 3);
        b.c[4] = 0;
        for (int j = 0; j < 10; ++j) {
            int n3 = (j + 1) * 5;
            b.c[n3] = -1;
            b.c[n3 + 1] = (short)j;
            b.c[n3 + 2] = g[j];
            b.c[n3 + 3] = X == j + 1 ? (short)(n2 & 3) : (short)0;
            b.c[n3 + 4] = 0;
        }
        am = i.a(0, X - 9);
        an = am + 10;
        int[] nArray = new int[7];
        t = nArray;
        nArray[0] = n + 138;
        b.t[1] = 123;
        b.t[2] = 155;
        b.t[3] = 20;
        b.t[4] = b.b(a[t[0]]);
        b.t[5] = 155;
        b.t[6] = 127;
        at = 45;
        p = -1;
        o = 4;
    }

    private static final void aW() {
        int n;
        int n2 = 5 * X;
        b.o();
        if (aq == 1) {
            b.b(-1);
        } else if ((c[8] & 0x201) != 0 && X > 0 || (c[8] & 0x8002) != 0 && X < 10) {
            a.a(1, false);
            if (X != 0) {
                b.c[n2 + 3] = 0;
            }
            if ((c[8] & 0x8002) != 0) {
                if (++X > 10) {
                    --X;
                }
                if (an < 11 && X == an) {
                    an = ++am + 10;
                }
            } else if (am > 0 && --X < am) {
                an = --am + 10;
            }
            n2 = 5 * X;
            n = c[n2 + 1];
            int[] nArray = a[j];
            nArray[2] = nArray[2] & 0xFC0;
            if (X == 0) {
                int[] nArray2 = a[j];
                nArray2[2] = nArray2[2] | 0x1000;
            } else {
                int[] nArray3 = a[j];
                nArray3[2] = nArray3[2] | n << 2;
            }
            b.d[b.j] = b.a(j);
            b.t[0] = n + 138;
            b.t[2] = 155;
            b.t[4] = b.b(a[t[0]]);
            at = 45;
        } else if ((c[8] & 0x280C) != 0 && c[n2 + 2] > 1) {
            n = c[n2 + 3];
            if ((c[8] & 0x804) != 0) {
                n = n > 0 ? --n : c[n2 + 2] - 1;
            } else {
                ++n;
                n %= c[n2 + 2];
            }
            b.a[b.j][2] = a[j][2] & 0xFFFFFFFC | n;
            b.d[b.j] = b.a(j);
            b.c[n2 + 3] = (short)n;
        } else {
            b.i(0);
        }
        b.j(0, 255);
        b.k(56, as);
        b.a(30, 35, true);
        b.a(0, 32, -1, false, false);
        b.a(1, 32, -1, false, false);
        b.b(0, 62, 81, 0, false);
        b.b(1, 178, 81, 0, true);
        n = 135;
        for (int j = am; j < an; ++j) {
            char c2;
            Object object;
            n2 = j * 5;
            int n3 = c[n2 + 4];
            if (c[n2 + 2] != 0) {
                if (j == X) {
                    if (n3 < 6) {
                        n3 += (6 - n3) * 150 >> 8;
                    }
                } else if (n3 > 0) {
                    n3 -= 3;
                }
            }
            if (j == X) {
                object = a == 4 ? f : (a == 5 ? m : b.j);
                b.a(a, object, 60 - t / 2, n, 15);
            }
            if (c[n2] != -1) {
                object = a[c[n2]];
            } else {
                c2 = c[n2 + 1] * 3;
                object = String.valueOf(f[c2]) + '-' + String.valueOf(f[c2 + 1]) + '-' + String.valueOf(f[c2 + 2]);
            }
            if (c[n2 + 2] > 1) {
                c2 = '\u0000';
                c2 = (char)(65 + c[n2 + 3]);
                object = (String)object + ' ';
                object = (String)object + c2;
                b.a(j, n3 + 27, n3 + 85, n + 4);
            }
            b.a((String)object, n3 + 60, n + 8, 3);
            b.c[n2 + 4] = (short)n3;
            n += 15;
        }
        b.a(11, 120, 126, 286, 1);
        Image image = a == 4 ? e : (a == 5 ? l : h);
        b.a(a, image, 129, 142, u);
        b.a(a[112], 174, 142 - u, 3);
        b.c(122, 154, 116, 129);
        a.drawImage(g.ovF("/Ervan/B/BG Formasi.png"), 122, 154, 20);
        b.j(0);
        b.d();
    }

    private static final void aX() {
        if (Z == 62) {
            b.c(true);
        }
        c = a[28];
        b.p(90);
        o = 4;
    }

    private static final void aY() {
        b.o();
        b.d(true);
        b.j(0, 255);
        b.k(137, ar);
        b.a(null);
        b.d();
    }

    private static final void aZ() {
        if (aq == -1) {
            b.c(true);
        }
        c = a == 4 ? (a && b != 2 ? a[32] : a[31]) : (a && b != 2 ? a[30] : a[29]);
        b.b(64, a && b == 0);
        b.m(64, n);
        b.p(90);
        o = -1;
    }

    private static final void ba() {
        b.o();
        if (b != null && aq == 0 && c[X] == 0) {
            g = b;
        }
        b.d(true);
        b.j(0, 255);
        b.k(m, ar);
        b.C();
        b.D();
        b.a(null);
        b.d();
    }

    private static final void bb() {
        if (aq == -1) {
            if (a != 256 && (g.d & 2) == 0) {
                if ((g.d & 3) == j) {
                    a.a(12);
                } else {
                    a.a(13);
                }
            }
            b.c(true);
            p = 319;
            o = -1;
            return;
        }
        p = -1;
        o = 4;
    }

    private static final void bc() {
        b.o();
        if (aq == 0) {
            b.b(52);
        } else if (aq == 1) {
            b.b(-1);
        }
        b.j(0, 255);
        b.k(284, ar);
        b.C();
        b.D();
        int n = 105;
        for (int j = 0; j < 18; j += 3) {
            String string;
            int n2 = g.b[j];
            int n3 = g.b[j + 1];
            if (j != 0) {
                string = "";
            } else {
                if (n2 == 0 && n3 == 0) {
                    n2 = 50;
                    n3 = 50;
                } else {
                    n2 = n2 * 100 / (n2 + n3);
                    n3 = 100 - n2;
                }
                string = " %";
            }
            if ((j & 1) != 0) {
                a.setColor(0);
            } else {
                a.setColor(0xFFFFFF);
            }
            b.a(a[g.b[j + 2]], 120, n += 10, 3);
            b.a(n2 + string, 40, n, 3);
            b.a(n3 + string, 200, n, 3);
            n += 10;
        }
        b.d();
    }

    private static final void bd() {
        p = -1;
        o = 4;
        am = 0;
        an = 9;
    }

    private static final void be() {
        b.o();
        if (aq == 1) {
            b.b(-1);
            return;
        }
        if ((c[8] & 0x201) != 0 && am > 0) {
            an = --am + 9;
        } else if ((c[8] & 0x8002) != 0 && an < g.c[0] + g.c[1]) {
            an = ++am + 9;
        }
        b.j(0, 255);
        b.k(178, ar);
        b.C();
        b.D();
        int n = am;
        if (g.a[n] != null) {
            int n2 = 108;
            do {
                int n3 = g.a[n << 1] & 0xFF;
                byte by = g.a[(n << 1) + 1];
                a.drawImage(a[by], 22, n2 + 2, 20);
                String string = g.a[n].a;
                if (by != g.a[n].a) {
                    string = string + " ( " + a[179] + " )";
                }
                b.a(string, 50, n2 + 9, 6);
                String string2 = n3 >= 128 ? n3 - 128 + " ' +" : n3 + " '";
                b.a(string2, 210, n2 + 9, 3);
                n2 += 18;
                a.setColor(0x222222);
                ++n2;
            } while (++n < g.a.length && g.a[n] != null && n < am + 9);
            b.a(g.c[0] + g.c[1], 236, 95, n2 - 1 + 3 + 2, 8);
        }
        b.d();
    }

    private static final void bf() {
        if (aq == -1) {
            b.c(true);
        }
        if (a && b != 2) {
            c = a[33];
        } else if (a == 2) {
            c = a[34];
            b.l(73, 44);
        } else if (a == 256) {
            c = a[35];
            b.l(73, 13);
        } else if (a == 8192) {
            c = (g.d & 1) == j ? a[62] : a[61];
        } else {
            c = a[33];
            if ((a & 0x1E00) != 0) {
                b.c[0] = 79;
                if ((a & 0x1400) != 0) {
                    b.m(79, 105);
                } else {
                    b.m(79, 271);
                }
                if (M < N - 1) {
                    b.l(79, 39);
                } else {
                    b.l(79, 55);
                }
            } else {
                b.c[0] = 72;
                if (a == 4) {
                    b.l(72, 41);
                } else {
                    b.l(72, 7);
                }
            }
        }
        b.p(90);
        p = 319;
        o = -1;
    }

    private static final void bg() {
        b.o();
        if (b != null && aq == 0 && c[X] == 0) {
            g = b;
        }
        b.d(true);
        b.j(0, 255);
        b.k(286, ar);
        b.C();
        b.D();
        b.a(null);
        b.d();
    }

    private static final void bh() {
        a.a(14);
        p = 319;
        o = -1;
        ad = 0;
        if (a == 8192) {
            b.d(90, 2);
            f = a[121];
        } else {
            b.d(au, 2);
            b.e(true);
            f = !h ? a[89] + '|' + a[au] : (!g ? a[85] : a[84]);
        }
        b.f();
        b.j();
    }

    private static final void bi() {
        b.o();
        if (aq == 0) {
            if (f > 0) {
                f = 0;
                aq = -1;
            } else if (d != null && ad == 0) {
                ++ad;
                aq = -1;
            } else {
                b.b(-1);
            }
        }
        b.j(0, 255);
        b.a(0, 160, 6);
        if (I != null) {
            a.drawImage(I, 120, 160, 3);
        }
        if (f > 0) {
            b.a(d, l);
            b.a(160, false);
            b.a(a, c);
        } else if (ad == 0) {
            b.a(f, '|', 120, 160, 3, -1);
        } else if (d != null) {
            b.a(d, l);
            b.a(a[14], 120, 150, 33);
            b.a(a, c);
            b.a(d, '|', 120, 154, 17, -1);
        }
        b.d();
    }

    private static final void bj() {
        b.f();
        a.a(14);
        p = 319;
        o = -1;
        ad = 0;
        b.j();
    }

    private static final void bk() {
        b.o();
        if (aq == 0) {
            b.b(-1);
        }
        b.j(0, 255);
        b.a(0, 160, 6);
        b.a(d, l);
        b.a(a[14], 120, 150, 33);
        b.a(a, c);
        b.a(d, '|', 120, 154, 17, -1);
        b.d();
    }

    /*
     * Unable to fully structure code
     */
    private static final void bl() {
        block6: {
            b.v();
            b.au = (b.a & 5120) != 0 ? 105 : 271;
            if (b.a != 2048 || b.f) break block6;
            b.c = b.a[46];
            ** GOTO lbl-1000
        }
        b.c = b.a[45];
        if ((b.a & 5120) != 0) {
            if ((b.f & 1) != 0) {
                b.l(77, 38);
            } else if ((b.f & 16) != 0) {
                b.l(77, 39);
            } else {
                b.l(77, 36);
            }
            b.m(77, 102);
        } else lbl-1000:
        // 2 sources

        {
            b.m(77, 272);
            b.l(77, 37);
        }
        b.p(90);
        b.o = -1;
        b.j();
    }

    private static final void bm() {
        b.o();
        b.d(true);
        b.j(0, 255);
        b.k(au, ar);
        b.a(null);
        b.d();
    }

    private static final void bn() {
        b.j(0, 255);
        b.a(0, 160, 6);
        b.a(a[107], 120, 160, 3);
        if (at != 0) {
            --at;
            return;
        }
        b.b(-1);
    }

    private static final void bo() {
        c = a[56];
        b.p(90);
        o = 4;
    }

    private static final void bp() {
        b.o();
        b.d(true);
        b.j(0, 255);
        b.k(282, ar);
        b.z();
        b.a(null);
        b.d();
    }

    private static final void bq() {
        p = -1;
        o = 4;
        ad = 0;
        b.r();
    }

    private static final void br() {
        b.o();
        if (aq == 1) {
            b.b(-1);
            return;
        }
        if (b.a(16)) {
            b.r();
            return;
        }
        b.j(0, 255);
        b.k(151, ar);
        b.a(a, c, 0, 69, u);
        b.a(a[m[ad]], 120, 69 - u, 3);
        b.a(X, 37, 195, 65 - u);
        b.a(120, 80, 17);
        a.drawImage(I, 120, 154, 3);
        a.setColor(0xFFFFFF);
        a.fillRect(0, 236, 240, 14);
        b.a(236, 250, (byte)0);
        int n = 3;
        for (int j = 0; j < 16; ++j) {
            int n2;
            if (ad == j) {
                a.setColor(0x991111);
                n2 = 0xEE9911;
            } else if ((c & 1 << j) != 0) {
                a.setColor(0x44AADD);
                n2 = 30651;
            } else {
                a.setColor(0x889988);
                n2 = 0;
            }
            a.drawRect(n, 238, 8, 8);
            a.setColor(n2);
            a.fillRect(n + 1, 239, 7, 7);
            n += 15;
        }
        b.d();
    }

    private static final void bs() {
        c = a[17];
        b.l(13, 60);
        av = b.b(a[350]) + 10;
        b.p(90 + av + 8);
        o = 4;
    }

    private static final void bt() {
        b.o();
        b.d(true);
        b.j(0, 255);
        b.k(132, ar);
        b.a(a[350], 93);
        b.a(null);
        b.d();
    }

    private static final void bu() {
        c = 0;
        C = 0;
        a = 0;
        e = 0;
        if (b[2] == 3) {
            b.b[2] = 0;
        }
        b.b[3] = 3;
        b.b(91, true);
        b.b(95, true);
        d = (byte)(d & 0xFFFFFFEF);
        byte[] byArray = b.a(true);
        b.a("fgc", byArray, 25);
        byArray = b.a(false);
        b.a("fkc", byArray, 25);
        b.g(true);
        b.t();
        at = 27;
        b.b();
    }

    private static final void bv() {
        b.j(0, 255);
        b.a(0, 160, 6);
        b.a(a[106], '|', 120, 160, 3, -1);
        if (at != 0) {
            --at;
            return;
        }
        b.b(-1);
    }

    private static final void bw() {
        c = a[0];
        b.p(90);
        X = ab = b[4];
        if (ab >= an) {
            am = X - 12 + 1;
            an = X + 1;
        }
        o = 4;
    }

    private static final void bx() {
        b.o();
        b.d(true);
        b.j(0, 255);
        b.k(254, ar);
        b.z();
        b.a(null);
        b.d();
    }

    private static final void by() {
        c = a[47];
        b.a(50, (byte)16, 41);
        b.p(90);
        if (X < V) {
            f = a[j[18 + (X << 1)]];
            av = b.b(f) + 10;
        }
        o = 4;
    }

    private static final void bz() {
        b.o();
        b.d(true);
        if ((c[8] & 0x8203) != 0 && X < V) {
            f = a[j[18 + (X << 1)]];
            av = b.b(f) + 10;
        }
        b.j(0, 255);
        b.k(19, ar);
        b.z();
        if (X < V) {
            b.a(f, '|', 120, 200 + (av >> 1), 3, -1);
        }
        b.a(null);
        b.d();
    }

    private static final void bA() {
        if (g.v != -1) {
            X = a == 64 ? g.M : g.e.c;
            b.c(true);
        } else {
            X = 0;
            b.q();
        }
        p = 319;
        o = 4;
        am = 0;
        an = 14;
        ao = 0xFFFF00;
        k = false;
    }

    private static final void bB() {
        block16: {
            block19: {
                block17: {
                    block18: {
                        b.o();
                        if ((c[8] & 0x40) != 0) {
                            if (g.v == -1) {
                                b.m();
                            }
                            b.b(-1);
                            return;
                        }
                        if ((c[8] & 0x1030) == 0) break block16;
                        if (a != 64) break block17;
                        ao = 0x88BBCC;
                        if (g.v != -1) break block18;
                        if (X >= 11) {
                            ap = X == 11 ? 0 : 10;
                            b.c(ap, X);
                            g.M = ap;
                        } else {
                            g.M = X;
                        }
                        b.b(13);
                        break block16;
                    }
                    if (X >= 11) {
                        c c2;
                        ap = X == 11 ? 0 : 10;
                        c c3 = a[ap + af];
                        c3.a = c2 = a[X + af];
                        g.a(c3);
                        g.M = ap;
                    } else {
                        g.M = X;
                    }
                    g.e.a = true;
                    g.f = true;
                    g.e = g.b[g.M];
                    g.b[g.M].a = false;
                    break block19;
                }
                if (X == 0 || X >= 11 || b.a[b.X + b.af].a) break block16;
                ao = 0x88BBCC;
                if (X != g.e.d) {
                    if (g.v == 10) {
                        g.c(a[X + af]);
                    } else if (g.v == 6) {
                        g.d(a[X + af]);
                    } else if (g.v == 14) {
                        g.e(a[X + af]);
                    }
                    g.c(true);
                }
            }
            b.b(-1);
        }
        b.B();
        if (a != 64) {
            p = X == 0 || X >= 11 ? -1 : 319;
        }
        b.j(0, 255);
        b.k(359, as);
        b.b((byte)1);
        b.b(j, 53, 58, 1 << X, false);
        b.d();
    }

    private static final void bC() {
        b.c(true);
        p = 319;
        o = -1;
        g.z();
        d = (byte)(d & 0xFFFFFFEF);
        b.f();
    }

    private static final void bD() {
        String string;
        int n;
        int n2;
        b.o();
        if (aq == 0) {
            if (g.A >= g.a - 1) {
                b.a(true);
                b.f(false);
                b.b(78);
                if (g.L > B[14]) {
                    b.q(aa);
                    b.q(57);
                    aa = 76;
                }
                B = null;
            } else {
                b.b(-1);
            }
        }
        b.j(0, 255);
        b.k(26, ar);
        int n3 = 16 + d * 3;
        b.a(a, c, 0, 68 + u, u);
        b.a(a[163], 20, 68, 6);
        b.a(Integer.toString(g.A + 1) + '/' + Integer.toString(g.a), 150, 68, 10);
        b.a(a[32], 20, 92, 20);
        b.a(Integer.toString(g.C >> 8) + a[34], 90, 92, 20);
        b.a(Integer.toString(g.B), 195, 92, 24);
        int n4 = 92 + d + 4;
        b.a(a[24], 20, n4, 20);
        b.a(Integer.toString(90 - g.E * 90 / 64) + '\u00b0', 90, n4, 20);
        b.a(Integer.toString(g.D), 195, n4, 24);
        b.a(a[54], 20, n4 += d + 4, 20);
        b.a(g.a(), 90, n4, 20);
        b.a(Integer.toString(g.F), 195, n4, 24);
        n4 = n3 + 101;
        b.d(0, 240, n4, 212, 0, true);
        b.a(a[41], 60, n4 + 8, 6);
        b.a(Integer.toString(g.H), 195, n4 + 8, 10);
        b.a(' ' + a[36], 195, n4 + 8, 6);
        b.a(a[44], 20, n4 += 28, 20);
        b.a('#' + Integer.toString(g.G), 90, n4, 20);
        b.a("/ " + Integer.toString(g.G), 145, n4, 20);
        b.a(Integer.toString(g.I), 195, n4, 24);
        n4 += 4 + d;
        if (g.c[g.A][3] == 1 && g.c[g.A][2] == 1) {
            n2 = 47;
            n = 47;
            string = "x 1.0";
        } else if (g.c[g.A][3] == 1 && g.c[g.A][2] == 0) {
            n2 = 47;
            n = 48;
            string = "x 0.7";
        } else if (g.c[g.A][3] == 0 && g.c[g.A][2] == 1) {
            n2 = 48;
            n = 47;
            string = "x 0.5";
        } else {
            n2 = 48;
            n = 48;
            string = "x 0.3";
        }
        b.a(a[60], 20, n4, 20);
        b.a(a[n2], 90, n4, 20);
        b.a(string, 145, n4 += d + 4 >> 1, 20);
        b.a(Integer.toString(g.J), 195, n4, 24);
        b.a(a[45], 20, n4 += d + 4 >> 1, 20);
        b.a(a[n], 90, n4, 20);
        n4 += 4 + d;
        switch (b[2]) {
            case 0: {
                string = "x 0.8";
                break;
            }
            case 1: {
                string = "x 1.0";
                break;
            }
            case 2: {
                string = "x 1.2";
                break;
            }
            default: {
                string = "x 1.4";
            }
        }
        b.a(a[27], 20, n4, 20);
        b.a(a[28 + b[2]], 90, n4, 20);
        b.a(string, 145, n4, 20);
        b.a(Integer.toString(g.K), 195, n4, 24);
        b.d(0, 240, n4 += d + 17, 212, 0, true);
        b.a(a[42], 60, n4 + 8, 6);
        b.a(Integer.toString(g.K), 195, n4 + 8, 10);
        b.a(' ' + a[36], 195, n4 + 8, 6);
        b.a(a, c, 0, (n4 += 25) + 8 + u, u);
        b.a(a[43], 60, n4 += 8, 6);
        b.a(Integer.toString(g.L), 195, n4, 10);
        b.a(' ' + a[36], 195, n4, 6);
        b.d();
    }

    private static final void bE() {
        b.a(true);
        p = 319;
        o = -1;
        b.j();
    }

    private static final void bF() {
        b.o();
        if (aq == 0) {
            if (g.c[j] == 0) {
                b.b(77);
            } else {
                b.b(79);
                b.f(true);
                if (g.z < B[14]) {
                    b.q(aa);
                    b.q(57);
                    aa = 76;
                }
                B = null;
            }
        }
        b.j(0, 255);
        b.a(0, 160, 6);
        b.k(165, ar);
        if (g.c[j] == 0) {
            b.a(d, l);
            b.a(a[22], 120, 155, 33);
            b.a(a, c);
            b.a(a[20], '|', 120, 159, 17, -1);
        } else {
            b.a(d, l);
            b.a(a[457], 120, 155, 33);
            b.a(a, c);
            b.a(g.a(), 120, 159, 17);
        }
        b.d();
    }

    private static final void bG() {
        int n;
        int n2;
        if (a == 128) {
            b.f(true);
            n2 = g.z;
        } else {
            b.f(false);
            n2 = g.L;
        }
        for (n = 9; n >= 0; n -= 3) {
            int n3 = B[n + 2];
            if (a == 128 && n2 > n3 || a == 64 && n2 < n3) break;
            b.B[n + 3] = B[n];
            b.B[n + 3 + 1] = B[n + 1];
            b.B[n + 3 + 2] = n3;
        }
        b.B[n + 3] = 5;
        b.B[n + 3 + 1] = a[j][0];
        b.B[n + 3 + 2] = n2;
        byte[] byArray = new byte[25];
        n2 = 0;
        n = 0;
        while (n < 15) {
            byArray[n2] = (byte)B[n++];
            byArray[n2 + 1] = (byte)(B[n] >> 8);
            byArray[n2 + 2] = (byte)B[n++];
            byArray[n2 + 3] = (byte)(B[n] >> 8);
            byArray[n2 + 4] = (byte)B[n++];
            n2 += 5;
        }
        if (a == 128) {
            b.a("fgc", byArray, 25);
            ab = 165;
        } else {
            b.a("fkc", byArray, 25);
            ab = 37;
        }
        B = null;
        p = 319;
        o = -1;
        b.j();
    }

    private static final void bH() {
        b.o();
        if (aq == 0) {
            b.b(-1);
        }
        b.j(0, 255);
        b.k(ab, ar);
        b.a(0, 160, 6);
        b.a(d, l);
        b.a(a[90], 120, 155, 33);
        b.a(a, c);
        String string = a[35] + '|';
        string = a == 128 ? string + g.a() : string + Integer.toString(g.L) + ' ' + a[36];
        b.a(string, '|', 120, 159, 17, -1);
        b.d();
    }

    private static final void bI() {
        c = a[48];
        if (a == 64) {
            b.l(74, 13);
            b.c[2] = 94;
            ab = 163;
        } else {
            b.l(74, 44);
            b.c[2] = 95;
            ab = 165;
        }
        b.p(90);
        o = -1;
    }

    private static final void bJ() {
        b.o();
        b.d(true);
        b.j(0, 255);
        b.k(ab, ar);
        b.a(null);
        b.d();
    }

    private static final void bK() {
        if (i == 79) {
            ab = 165;
            b.f(true);
        } else {
            ab = 39;
            b.f(false);
        }
        if (Z != 58 && Z != 77) {
            p = 319;
            o = -1;
        } else {
            p = -1;
            o = 4;
        }
        b.a("/o");
        b.a(0, 23180);
        b.c();
    }

    private static final void bL() {
        b.o();
        if (aq == 0) {
            b.b(77);
            return;
        }
        if (aq == 1) {
            b.b(-1);
            return;
        }
        b.j(0, 255);
        b.k(ab, ar);
        int n = 90;
        for (int j = 0; j < 5; ++j) {
            int n2 = j * 3;
            int n3 = B[n2];
            String string = n3 == 5 ? a[55] : (i == 79 ? b[n3] : c[n3]);
            String string2 = i == 79 ? g.a(B[n2 + 2]) : Integer.toString(B[n2 + 2]) + ' ' + a[36];
            n = b.a(n, j + 1, a[B[n2 + 1]] & 0xFF, string, string2);
        }
        b.d();
    }

    private static final void bM() {
        c = a[17];
        if (a == 64) {
            b.l(13, 13);
        } else {
            b.l(13, 44);
        }
        av = b.b(a[51]) + 10;
        b.p(-1);
        W += av + 8 >> 1;
        o = 4;
    }

    private static final void bN() {
        b.o();
        b.d(true);
        g.v();
        b.n(52);
        b.a(a[51], W - av - 5);
        b.a(null);
        b.d();
    }

    private static final void bO() {
        if (a == 0L) {
            b.ck();
        }
        ap = 0;
        a = null;
        g = null;
        System.gc();
        if ((d & 0x20) != 0) {
            c = a[58];
        } else {
            M = 0;
            C = new int[16];
            i = new String[16];
            c = a[57];
        }
        b.p(90);
        o = 4;
    }

    private static final void bP() {
        b.o();
        b.d(true);
        if (aq == 0 && c[X] != 100) {
            int n;
            b.a("/m");
            if (c[X] == 98) {
                if (X == 3) {
                    d = (short)540;
                } else {
                    b.a(6387, 219);
                    n = 75 + X * 48;
                    for (int j = 0; j < 16; ++j) {
                        b.C[j] = (a[n++] & 0xFF) << 16 | (a[n++] & 0xFF) << 8 | a[n++] & 0xFF;
                    }
                    d = 0;
                }
            }
            b.a(6606, 56);
            a = new char[56];
            for (n = 0; n < 56; ++n) {
                b.a[n] = (char)(a[n] & 0xFF);
            }
            b.b();
            e = d;
            b.a(false, false);
            b.d[0] = b.a(0);
        }
        b.j(0, 255);
        if ((d & 0x20) != 0) {
            b.k(166, ar);
        } else {
            b.k(341, ar);
        }
        b.a(null);
        b.d();
    }

    private static final void bQ() {
        X = ap;
        am = X - 7;
        an = am + 14;
        if (am < 0) {
            am = 0;
            an = 14;
        } else if (an > 16) {
            an = 16;
            am = 2;
        }
        ao = 0xFFFF00;
        k = false;
        p = 319;
        o = 4;
    }

    private static final void bR() {
        b.o();
        if ((c[8] & 0x40) != 0) {
            b.b(-1);
        } else if ((c[8] & 0x20) != 0) {
            int n;
            int n2;
            int n3;
            d = e;
            for (n3 = 0; n3 < 16; ++n3) {
                byte[] byArray = b.a[b.af + n3].a;
                n2 = 0;
                for (n = 0; n < 6; ++n) {
                    n2 |= (byArray[n] & 0xF) << (n << 2);
                }
                b.C[n3] = n2;
                b.i[n3] = b.a[b.af + n3].a;
            }
            b.a("/m");
            b.a(6387, 219);
            b.c();
            n3 = 0;
            int n4 = 0;
            for (n2 = 0; 5 != n2; ++n2) {
                int n5;
                n = 0;
                for (n5 = 0; 16 != n5; ++n5) {
                    n += b.a[b.af + n5].a[n2];
                }
                n5 = 0;
                int n6 = n3 + 15;
                while (n6 != n3) {
                    if ((a[n3] & 0xFF) <= n) {
                        ++n5;
                    }
                    ++n3;
                }
                n4 |= n5 << (n2 << 2);
            }
            b.a[b.j][3] = n4;
            b.b();
            b.s();
            b.b(-1);
            b.q(aa);
            aa = 57;
        } else if ((c[8] & 0x1010) != 0) {
            ap = X;
            b.b(85);
        } else {
            b.B();
        }
        b.j(0, 255);
        b.k(166, as);
        b.b((byte)4);
        b.b(j, 53, 58, 1 << X, false);
        b.d();
    }

    private static final void bS() {
        X = 0;
        ao = 0x88BBCC;
        if (r == null) {
            ab = 0;
            f = 0;
            f = b.a[b.ap].a;
            r = new byte[6];
            System.arraycopy(b.a[b.ap].a, 0, r, 0, 6);
            for (int j = 0; j < 6; ++j) {
                int n;
                b.b[24 + (j << 1)] = n = r[j];
                f = (short)(f + n);
                b.b[24 + (j << 1) + 1] = n + e < 15 ? n + e + 1 : 16;
            }
        }
        c = a[59];
        b.p(143);
        p = -1;
        o = 4;
    }

    private static final void bT() {
        b.o();
        if (c[X] == 108 && aq == 0) {
            ab = f;
            for (int j = 0; j < 6; ++j) {
                b.b[24 + (j << 1)] = 0;
                b.r[j] = 0;
                b.b[24 + (j << 1) + 1] = e + ab < 15 ? e + ab + 1 : 16;
            }
            aq = -1;
        } else {
            if (aq == 0 && c[X] == 109) {
                e = (short)(e + ab);
                ab = 0;
                System.arraycopy(r, 0, b.a[b.ap].a, 0, 6);
                b.a[b.ap].a = f;
            }
            b.d(true);
            if (c[X] >= 101 && c[X] <= 106 && (c[8] & 0x280C) != 0) {
                int n;
                b.r[b.X] = (byte)b[24 + (X << 1)];
                int n2 = 0;
                for (n = 0; n < 6; ++n) {
                    n2 += r[n];
                }
                ab = f - n2;
                for (n = 0; n < 6; ++n) {
                    n2 = b[24 + (n << 1)];
                    b.b[24 + (n << 1) + 1] = n2 + e + ab < 15 ? n2 + e + ab + 1 : 16;
                }
            }
        }
        b.j(0, 255);
        b.k(126, as);
        b.a(30, 42, false);
        b.a(f, 20, 39, 6);
        b.a(String.valueOf(e + ab) + ' ' + a[36], 208, 39, 10);
        b.a(b.a[b.ap].a, r, 1, c[X] == 106);
        b.a(null);
        b.d();
    }

    private static final void bU() {
        X = 0;
        p = 319;
        o = 4;
        int n = f.length();
        char[] cArray = new char[n];
        f.getChars(0, n, cArray, 0);
        q = new byte[12];
        for (int j = 0; j < 12 && j < n; ++j) {
            int n2 = 0;
            while (a[n2++] != cArray[j]) {
            }
            b.q[j] = (byte)(n2 - 1);
        }
    }

    private static final void bV() {
        int n;
        b.o();
        if (aq != -1) {
            b.b(-1);
            if (aq == 0) {
                String string = "";
                for (int j = 0; j < 12; ++j) {
                    string = string + a[q[j]];
                }
                String string2 = string.trim();
                if (string2.length() > 0) {
                    f = string2;
                }
            }
            return;
        }
        if ((c[8] & 0x2008) != 0) {
            X = (X + 1) % 12;
        } else if ((c[8] & 0x804) != 0) {
            if (X == 0) {
                X = 12;
            }
            --X;
        } else if ((c[8] & 0x8203) != 0) {
            n = q[X];
            if ((c[8] & 0x8002) != 0) {
                n = (n + 1) % 56;
            } else {
                if (n == 0) {
                    n = 56;
                }
                --n;
            }
            b.q[b.X] = (byte)n;
        }
        b.j(0, 255);
        b.k(125, as);
        a.setColor(0);
        a.fillRect(0, 128, 240, 65);
        b.a(128, 193, (byte)3);
        a.setColor(0x999999);
        b.a(b, d);
        n = 25;
        for (int j = 0; j < 12; ++j) {
            b.a(String.valueOf(a[q[j]]), n + 7, 165, 33);
            a.fillRect(n, 167, 14, 2);
            if (X == j) {
                a.drawRegion(x, 0, 0, 11, 8, 1, n + 1, 138, 20);
                a.drawImage(x, n + 1, 171, 20);
            }
            n += 16;
        }
        b.a(a, c);
        b.d();
    }

    private static final void bW() {
        ad = M / 8;
        c = a[60];
        b.p(90);
        if (g == null) {
            b.a("/o");
            b.a(0, 23180);
            b.c();
            g = new String[32];
            int n = 32;
            while (n-- > 0) {
                int n2 = u[n];
                try {
                    String string;
                    int n3 = ((a[n2 += 149] & 0xFF) << 8 | a[n2 + 1] & 0xFF) + 2;
                    b.g[n] = string = DataInputStream.readUTF(new DataInputStream(new ByteArrayInputStream(a, n2, n3)));
                }
                catch (Throwable throwable) {}
            }
        }
        b.b();
        f = new String[8];
        b.f(8, 111);
        o = 4;
    }

    private static final void bX() {
        b.o();
        if (b.a(4)) {
            b.f(8, 111);
        } else {
            b.d(true);
            if (aq == 0) {
                int n;
                b.b[2] = ad;
                k = 1 - j;
                b.y[b.k] = n = (ad << 3) + X;
                b.a("/o");
                b.a(0, 23180);
                b.c();
                b.e(k, u[n]);
                b.b();
                b.h(k);
            }
        }
        b.j(0, 255);
        b.k(124, ar);
        b.a(a, c, 0, 68, u);
        b.a(a[114 + ad], 120, 68 - u, 3);
        b.a(X, 42, 190, 64 - u);
        b.a(f);
        b.d();
    }

    private static final void bY() {
        if (a == 0L) {
            b.ck();
        }
        g.a = null;
        g.a = null;
        g.a = null;
        g.c = null;
        e = null;
        b.m();
        byte by = e;
        M = by;
        ad = by / 5;
        c = a[64];
        b.p(90);
        if (g == null) {
            g = new String[20];
            int n = 20;
            while (n-- > 0) {
                b.g[n] = a[291] + " " + (n + 1);
            }
        }
        f = new String[20];
        b.f(5, 116);
        o = 4;
    }

    private static final void bZ() {
        b.o();
        if (b.a(4)) {
            b.f(5, 116);
        } else {
            b.d(true);
            if (aq == 0) {
                int n;
                b = n = X + ad * 5;
                b.a("/m");
                byte[] byArray = b.a(6662, 198);
                b.b();
                int n2 = 0;
                while (0 != n) {
                    n2 += 7;
                    n2 += byArray[n2] << 1;
                    ++n2;
                    --n;
                }
                b.a("/o");
                b.a(0, 23180);
                b.c();
                b.e(0, (byArray[n2++] & 0xFF) << 8 | byArray[n2++] & 0xFF);
                b.y[0] = a[0][1];
                b.h(0);
                b.e(1, (byArray[n2++] & 0xFF) << 8 | byArray[n2++] & 0xFF);
                b.y[1] = a[1][1];
                b.h(1);
                b.q();
                b.A[0] = 0;
                b.A[1] = 1;
                g.a = new c[5];
                g.a = new byte[10];
                g.c = new c[2];
                g.c[0] = 0;
                g.c[1] = 0;
                g.c[2] = 0;
                g.c[3] = 0;
                g.c[4] = 5;
                g.c[5] = 5;
                c = byArray[n2++];
                H = byArray[n2++];
                I = byArray[n2++];
                for (n = byArray[n2++]; 0 != n; --n) {
                    byte by = byArray[n2++];
                    c c2 = a[by];
                    a[by].a = by / 16;
                    g.a(c2.a, c2, (int)byArray[n2++]);
                }
                b.b();
                b.a(a, c);
                e = "";
                StringBuffer stringBuffer = new StringBuffer();
                if (0 != c) {
                    stringBuffer.append(a[291 + c].replace('|', ' '));
                    stringBuffer.append(' ');
                    if (g.c[0] < g.c[1]) {
                        stringBuffer.append(a[305].replace('|', ' '));
                    } else {
                        stringBuffer.append(a[306].replace('|', ' '));
                    }
                    e = e + b.a(stringBuffer, 222) + "||";
                    stringBuffer.delete(0, stringBuffer.length());
                }
                stringBuffer.append(a[300 + I].replace('|', ' '));
                stringBuffer.append(' ');
                stringBuffer.append(a[297 + (H >> 1)].replace('|', ' '));
                e = e + b.a(stringBuffer, 222);
            }
        }
        b.j(0, 255);
        b.k(291, ar);
        b.a(a, c, 0, 68, u);
        b.a(a[114 + ad], 120, 68 - u, 3);
        b.a(X, 42, 190, 64 - u);
        b.a(f);
        b.d();
    }

    private static final void ca() {
        if (aq == -1) {
            a = 0L;
            b.c(true);
            o = -1;
            if (e) {
                f = a[296];
                if (e < 19 && b == e) {
                    e = (byte)(e + 1);
                    b.f();
                }
                a.a(12);
            } else {
                f = a[295];
                a.a(13);
            }
        } else {
            o = 4;
        }
        b.a(b, d);
        int n = b.a(a[291]);
        b.a(a, c);
        ab = 120 - (n + 6 + 30 >> 1) + n + 3;
        int[] nArray = new int[7];
        t = nArray;
        nArray[0] = -1;
        b.t[1] = 9;
        b.t[4] = b.b(e);
        b.t[5] = 180;
        b.t[6] = 78;
        if (t[4] < t[6]) {
            b.t[2] = 219;
            b.t[3] = 6;
        } else {
            b.t[2] = 180;
            b.t[3] = 20;
        }
        at = 45;
        p = 319;
    }

    private static final void cb() {
        b.o();
        if (aq == 1) {
            b.b(-1);
            return;
        }
        if (aq == 0) {
            if (a == 0L) {
                b.q(89);
                aa = 57;
                return;
            }
            b.b(7);
            return;
        }
        b.i(0);
        b.j(0, 255);
        a.setColor(0xEEEEEE);
        a.fillRect(ab + 3, ar + -10, 30, 20);
        a.setColor(0);
        a.fillRect(ab + 4, ar + -9, 28, 18);
        a.setColor(0xFFFFFF);
        a.fillRect(ab + 5, ar + -8, 26, 8);
        a.setColor(0xAAAAAA);
        a.fillRect(ab + 5, ar, 26, 8);
        b.a(b, d);
        b.a(a[291], ab - 3, ar, 10);
        b.a(String.valueOf(b + 1), ab + 18, ar, 3);
        b.a(a, c);
        b.C();
        b.D();
        if (0L == a) {
            b.a(d, l);
            b.a(f, 120, 116, 3);
            b.a(a, c);
        } else {
            a.setColor(0);
            a.fillRect(0, 72, 240, 59);
            b.a(72, 131, (byte)0);
            b.b(0, 62, 101, 0, false);
            b.b(1, 178, 101, 0, true);
        }
        b.a(a, c, 0, 167, u);
        b.a(a[112], 120, 167 - u, 3);
        b.a(e, '|', t[1], t[2], t[3], 0);
        b.d();
    }

    private static final void cc() {
        if (a == 128 && Z == 63) {
            K = q;
        }
        av = 0;
        if (a == 32) {
            c = b == -1 ? a[21] : a[20];
        } else if ((a & 0x108) != 0) {
            c = a[19];
        } else {
            if (a == 4) {
                c = a[24];
            } else if (a == 64) {
                c = a[22];
                b.b(92, g.x > 2);
            } else if (a == 128) {
                c = a[23];
            } else {
                c = a[18];
                b.b(92, g.i != j || g.e == null || g.e.H != 8 && g.e.I != 8 && g.e.H != 3 && g.e.I != 3 && g.e.H != 7 && g.e.I != 7 || c.b[6 + j] > 0);
            }
            if (g.r <= 0 || g.f == null) {
                b.b(65, true);
            } else {
                b.b(65, false);
            }
        }
        if ((a & 0x1C0) != 0) {
            b.m(64, 53);
        } else if (a == 8) {
            b.m(64, 353);
        } else if (a == 32) {
            b.m(64, 354);
        } else {
            b.m(64, 352);
        }
        b.p(-1);
        o = 4;
        at = 0;
    }

    private static final void cd() {
        if (a == 64) {
            if (at > 0) {
                --at;
            } else {
                o = 4;
            }
        }
        if (at == 0) {
            b.o();
            if (aq != 0 || c[X] != 96) {
                b.d(true);
            } else {
                at = 27;
                aq = -1;
                o = -1;
                p = -1;
                byte[] byArray = new byte[9];
                byte[] byArray2 = byArray;
                byArray[0] = (byte)g.A;
                byArray2[1] = (byte)g.G;
                byArray2[2] = (byte)(g.L >> 8);
                byArray2[3] = (byte)g.L;
                byArray2[4] = (byte)z[j];
                byArray2[5] = (byte)(a[j][0] >> 8);
                byArray2[6] = (byte)a[j][0];
                byArray2[7] = (byte)g.e.e;
                byArray2[8] = (byte)b[2];
                b.a("fkcp", byArray2, 9);
                d = (byte)(d | 0x10);
                b.f();
            }
        }
        g.v();
        b.n(327);
        b.m(W);
        b.a(null);
        if (at > 0) {
            a.setColor(0);
            a.fillRect(0, 145, 240, 30);
            b.a(145, 175, (byte)0);
            b.a(a[107], '|', 120, 160, 3, -1);
        }
        b.d();
    }

    private static final void ce() {
        a = 0L;
        g.a = false;
        boolean bl = g.b[b.az] = b[10] == 0;
        if ((a & 0x128) == 0) {
            if (g.v == 0 || g.v == 16) {
                a.a(9, true);
                return;
            }
            if (g.w == 3 && 0 != (g.y & 0xC)) {
                a.a(9, false);
            }
        }
    }

    private static final void cf() {
        if (a == 4 && zDsp.a() < 6) {
            b.b(70);
        } else if (g.e) {
            b.b(64);
        } else if (g.a) {
            b.b(62);
        }
        if (b) {
            int n = c[0 + az];
            b.s[0] = (byte)n;
            b.s[1] = (byte)(n >> 8);
            b.s[2] = (byte)(n >> 16);
            if (zDsp.a(s)) {
                zDsp.a();
                b = false;
            }
        }
        g.o();
        g.v();
        b.j(true);
    }

    private static final void cg() {
        if (g.e) {
            g.v();
            return;
        }
        b.b(-1);
    }

    private static final void ch() {
        b.a("/0");
        b.a(c, 23264, 127);
        a = new d(1, g.a(23391, 508), null);
        Object object = Image.createImage((String)"/Ervan/B/Font 1.png");
        int n = 0;
        byte[] byArray = null;
        b.a.a[0] = object;
        object = g.a(25228, 444);
        b.a.a[0] = (byte[])object;
        a.a(0);
        b.a(a, c);
        b.b();
        f = null;
        b.a("/disclaimer");
        if (a != null) {
            try {
                byArray = new byte[a.available()];
                a.read(byArray);
                f = new String(byArray);
            }
            catch (IOException iOException) {}
        }
        b.b();
        if (f == null) {
            b.b(3);
            return;
        }
        int n2 = 0;
        n = 0;
        int n3 = f.length();
        for (int j = 0; j < n3; ++j) {
            if (f.indexOf(13, j) == j) {
                f = f.substring(0, j) + f.substring(j + 1, n3);
                n3 = f.length();
            }
            if (f.indexOf(10, j) == j) {
                f = f.substring(0, j) + '|' + f.substring(j + 1, n3);
                n3 = f.length();
                n = j;
                continue;
            }
            if (f.charAt(j) != ' ' && f.charAt(j) != '|') continue;
            int n4 = f.indexOf(32, n2 + 1);
            Object var3_6 = null;
            if (b.a(f.substring(n, n4)) > 225) {
                n = n2;
                f = f.substring(0, n) + '|' + f.substring(n + 1, n3);
            }
            n2 = n4;
            j = n4;
        }
        at = 54;
    }

    private static final void ci() {
        if (f == null) {
            a.setColor(0xFFFFFF);
            a.fillRect(0, 0, 240, 320);
            return;
        }
        a.drawImage(g.ovBG("/Ervan/B/BG Disclaimer.png"), 0, 0, 20);
        b.a(f, '|', 120, 160, 3, -1);
        if (--at < 0) {
            b.b(3);
        }
    }

    private static final void cj() {
        b.o();
        if (aq == 0) {
            if (a == 4) {
                b.b(67);
            } else {
                b.b(27);
            }
            b.b();
        } else if (aq == 1) {
            b.b(-1);
        }
        b.j(0, 255);
        b.k(150, ar);
        b.z();
        b.a(a[111], 160 - (av >> 1));
        b.d();
    }

    public static final void b(int n) {
        if (n == -1) {
            aa = b.b();
            return;
        }
        aa = n;
        b.q(i);
    }

    private static final void q(int n) {
        a = a << 7 | (long)n;
    }

    private static final int b() {
        int n = (int)(a & 0x7FL);
        a >>>= 7;
        return n;
    }

    private static final void ck() {
        a = 0L;
        b.q(5);
        if ((a & 0x2FD3) != 0) {
            b.q(6);
        }
        b.j();
    }

    public final void run() {
        this.repaint();
        long l = c + 52L;
        try {
            long l2 = l - System.currentTimeMillis();
            if (l2 < 2L) {
                l2 = 2L;
            }
            Thread.sleep(l2);
        }
        catch (Exception exception) {}
        c = System.currentTimeMillis();
    }

    /*
     * Exception decompiling
     */
    public final void paint(Graphics var1_1) {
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
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public final void hideNotify() {
        a.c();
        if (i == 63) {
            g.a = true;
            zDsp.a();
            b = false;
        }
    }

    public final void showNotify() {
        a.b();
        A = 0;
        this.repaint();
        this.serviceRepaints();
    }

    private static final void r(int n) {
        byte[] byArray;
        byte[] byArray2;
        if (n == 0) {
            byte[] byArray3 = new byte[6];
            byArray2 = byArray3;
            byArray3[4] = (byte)z[j];
            byArray2[5] = (byte)y[j];
            byArray = byArray2;
        } else if (n == 1) {
            byte[] byArray4 = new byte[5];
            byArray2 = byArray4;
            byArray4[4] = (byte)b[10];
            byArray = byArray2;
        } else if (zDsp.a() == 8) {
            byArray2 = new byte[4];
            byArray = new byte[10];
        } else {
            byte[] byArray5 = new byte[10];
            byArray2 = byArray5;
            byArray5[4] = (byte)A[0];
            byArray2[5] = (byte)A[1];
            byArray2[6] = (byte)b[0];
            byArray2[7] = (byte)b[12];
            byArray2[8] = (byte)b[14];
            byArray2[9] = (byte)b[16];
            byArray = new byte[4];
        }
        byArray2[0] = (byte)q;
        byArray2[1] = (byte)(q >> 8);
        byArray2[2] = (byte)(q >> 16);
        byArray2[3] = q >> 24;
        if (zDsp.a(byArray2) || zDsp.b(byArray)) {
            zDsp.a();
            b = false;
            return;
        }
        q = i.a(q, byArray[0] & 0xFF | (byArray[1] & 0xFF) << 8 | (byArray[2] & 0xFF) << 16 | (byArray[3] & 0xFF) << 24);
        i.a((long)q);
        if (n == 0) {
            b.z[b.k] = byArray[4] & 0xFF;
            b.y[b.k] = byArray[5] & 0xFF;
            b.h(j, y[j]);
            b.g(z[k]);
            b.h(k, y[k]);
            x = null;
            return;
        }
        if (n == 1) {
            g.b[b.aA] = byArray[4] == 0;
            b.c(0);
            b.c(1);
            return;
        }
        if (zDsp.a() == 8) {
            b.A[0] = byArray[4] & 0xFF;
            b.A[1] = byArray[5] & 0xFF;
            b.b[0] = byArray[6] & 0xFF;
            b.b[12] = byArray[7] & 0xFF;
            b.b[14] = byArray[8] & 0xFF;
            b.b[16] = byArray[9] & 0xFF;
        }
    }

    private static final void cl() {
        int n = q;
        int n2 = q;
        for (int j = 0; j < 8; ++j) {
            n = (n & 7) + 1;
            int n3 = n * b.n[0] >> 3;
            int n4 = n * b.n[1] >> 3;
            int n5 = n * b.n[2] >> 3;
            int n6 = 118 + (20 * i.c(n2 += 32) >> 8);
            int n7 = 158 + (20 * i.b(n2) >> 8);
            a.setColor(n3, n4, n5);
            a.fillRect(n6, n7, 4, 4);
        }
    }

    public static final void g() {
        if (!b) {
            b.c[0 + b.aA] = 0;
        } else if (zDsp.b(s)) {
            b.c[0 + b.aA] = 0;
            zDsp.a();
            b = false;
        } else {
            b.c[0 + b.aA] = s[0] & 0xFF | (s[1] & 0xFF) << 8 | (s[2] & 0xFF) << 16;
        }
        b.d(aA);
    }

    private static final void j(boolean bl) {
        if (bl) {
            b.e(aA);
            return;
        }
        b.e(az);
    }

    static {
        c = false;
        i = new byte[]{0, 9, 15};
        j = new byte[]{1, 2, 3, 0, 0, 1, 2, 3, 2, 0, 1, 3, 0, 2, 3, 1, 2, 1, 0, 3, 1, 0, 3, 2};
        b = new int[][]{{58, 0, -23, 0, -2, 0, -19, 0, -1}, {63, 22, -5, 7, -5, 19, -3, 5, -1}, {59, 12, 22, 12, 1, 8, 18, 6, 8}, {61, -12, 22, -12, 1, -8, 18, -6, 8}, {62, -22, -5, -7, -5, -19, -3, -5, -1}};
        e = new int[]{156, 0, 16};
        a = new int[]{0xFFFFFF, 0xEEEEEE, 0xEEEEEE, 0, 0, 0xAAAAAA};
        w = a.length;
        x = 1 + w + 1;
        y = 166 + x + 12;
        f = new int[]{220, 398, 572, 830, 1170};
        b = new String[]{"NRX", "Yan", "David", "Pite", "Fabien"};
        g = new int[]{21499, 15420, 13602, 10513, 8250};
        c = new String[]{"Pahn", "Alain", "Sui-Yong", "Axel", "NLG"};
        h = new int[]{191, 191, 198, 198, 196, 195, 186, 186, 188, 187, 192, 192, 183, 183, 201, 184, 184, 322, 197, 322, 183, 183, 200, 184, 199, 322, 190, 322, 202, 202, 189, 185, 185, 185, 194, 193};
        i = new int[]{239, 1, 240, 3, 243, 1, 244, 3};
        j = new int[]{221, 1, 222, 1, 223, 1, 224, 1, 225, 1, 226, 1, 227, 1, 228, 1, 229, 1, 230, 2, 232, 1, 233, 2, 235, 2, 237, 1};
        k = new int[]{-1, 0, 452, 0, 351, 0, 22, 0, 23, 0, 24, 1};
        z = k.length >> 1;
        b.zzInitTbl(new short[]{173, -1, 384, 366, -1, 96, 154, -1, 120, 155, -1, 2488, 66, -1, 144, 160, -1, 5176, 161, -1, 6808, 326, -1, 224, 182, -1, 256, 175, -1, 400, 1, -1, 368, 133, -1, 416, 263, -1, 2, 264, -1, 0, 152, 288, 1, 113, 114, 33, 92, 93, 161, 453, 454, 193, 136, 263, 225, 370, 371, 257, 385, 387, 289, 330, -1, 112, 57, -1, 720, 56, -1, 736, 283, -1, 80, 157, -1, 18872, 156, -1, 20920, 158, -1, 22968, 159, -1, 25016, 317, -1, 432, 280, -1, 0, 313, -1, 684, 265, -1, 2716, 266, -1, 12972, 267, -1, 15020, 268, -1, 17068, 269, -1, 19116, 64, -1, 2716, 313, -1, 528, 64, -1, 544, 104, -1, 4780, 103, -1, 6828, 449, -1, 8860, 450, -1, 10908, 98, -1, 12972, 99, -1, 15020, 100, -1, 17068, 101, -1, 19116, 320, -1, 624, 357, -1, 512, 163, -1, 12952, 164, -1, 17048, 325, -1, 353, 238, 261, 321, 250, 261, 129, 254, -1, 976, 282, -1, 928, 132, -1, 944, 153, -1, 272, 92, -1, 304, 251, -1, 288, 154, -1, 320, 203, -1, 352, 247, -1, 336, 352, -1, 2, 348, -1, 1024, 137, -1, 752, 368, -1, 2, 283, -1, 816, 50, -1, 1280, 284, -1, 784, 178, -1, 800, 331, -1, 112, 340, -1, 704, 419, -1, 208, 386, -1, 656, 321, -1, 592, 272, -1, 592, 286, -1, 832, -1, -1, 0, 255, -1, 8198, 93, -1, 20500, 94, -1, 20500, 262, -1, 12356, 261, -1, 12356, 369, 261, 97, 308, -1, 1088, 309, -1, 1088, 310, -1, 1088, -1, -1, 0, 19, -1, 1152, 165, -1, -17768, 359, -1, 1168, 151, -1, 1296, 39, -1, 1248, 21, -1, -31504, 168, -1, 0, 166, -1, 27960, 342, -1, 1344, 166, -1, 1344, 320, -1, 1392, 120, -1, 385, 130, -1, 417, 122, -1, 449, 127, -1, 481, 129, -1, 513, 123, -1, 545, 125, -1, 1376, 128, -1, 0, 168, -1, 2, -1, -1, Short.MIN_VALUE, -1, -1, 688, 166, -1, 1328, 394, -1, 1408, 162, -1, 10456, 167, -1, 9624, -1, -1, 1440});
        l = new int[]{2, 25, 26, 27, 28, 6, 114, 14, 18, 19, 50, 51, 93, 57, 115, 97, 91, 95, 94};
        b = zCamera.state(new int[]{1, 3, 0, 3, 0, 6, 0, 2, 1, 2, 0, 2, 0, 3, 1, 2, 0, 5, 0, 2, 1, 2, 1, 12, 0, 16, 0, 16, 0, 16, 0, 16, 0, 16, 0, 16, 1, 2});
        b.zzInitMenu(new short[][]{{-1, (short)b[5], 80}, {81, 82}, {84, 83}, {1, 28, 5, 113, 56, 7, 8, 11}, {0, 1, 28, 5, 113, 56, 7, 8, 11}, {1, 28, 9, 5, 113, 56, 7, 8, 11}, {0, 1, 28, 9, 5, 113, 56, 7, 8, 11}, {2, 3, 4, 115, 97, 90}, {26, 25, 27}, {14, 15, 16, 17, 18, 19}, {14, 15, 16, 20}, {21, 22, 23, 24}, {15, 16, 52, 53}, {16}, {15, 16}, {14, 17, 18, 19}, {14, 15, 85, 54, 16, 55, 57}, {12, 13}, {64, 65, 66, 92, 7, 8, 68, 11}, {64, 7, 68, 11}, {64, 67, 7, 68, 11}, {64, 7, 68, 11}, {64, 65, 96, 92, 7, 8, 69, 68, 11}, {64, 65, 66, 7, 8, 69, 68, 11}, {64, 65, 7, 8, 68, 11}, {85, 54, 16}, {52, 53, 85, 54, 16}, {85, 16}, {22, 23}, {64, 66, 70, 71, 68, 11}, {0, 64, 66, 70, 71, 68, 11}, {64, 70, 71, 68, 11}, {0, 64, 70, 71, 68, 11}, {72, 70, 71, 24}, {73, 75, 70, 71, 24}, {73, 75, 24}, {29, 30}, {38, 39}, {31, 39}, {31, 37}, {42, 43}, {40, 41}, {44, 45, 46, 47}, {32, 33, 34, 35, 36}, {48, 49}, {77, 49, 24}, {76, 77, 49, 24}, {50, 51, 91}, {74, 75, 94, 24}, {86, 87, 88}, {-1, 0, 89}, {58, 59, 60, 10}, {58, 59, 60}, {-1, (short)(j.length >> 1), 61}, {-1, 18, 62}, {-1, (short)(i.length >> 1), 63}, {93, 94, 95}, {-1, 4, 98}, {99, 100}, {101, 102, 103, 104, 105, 106, 108, 107, 109}, {-1, 8, 110}, {73, 112, 70, 71, 24}, {112, 70, 71, 24}, {6, 114}, {-1, 5, 110}});
        m = new int[]{104, 103, 98, 99, 100, 101, 449, 450, 270, 265, 266, 267, 268, 269, 382, 380};
        n = new int[]{0, 96, 255};
        c = new int[20];
        a = new Image[2];
        c = new int[][]{{16497, 1256}, {17753, 1478}, {19231, 1835}, {19231, 1835}, {19231, 1835}, {19231, 1835}, {13401, 1282}, {14683, 1814}, {7580, 1731}, {5640, 1940}, {11086, 2315}, {9311, 1775}, {9311, 1775}, {9311, 1775}, {25532, 1655}, {27187, 2179}};
        a = -1;
        q = new int[]{0, 312, 1, 267, 2, 266, 3, 269, 4, 268, 5, 65};
        r = new int[]{0xEEDD11, 0x33CCDD, 0x11BB66, 0xFF2233};
        s = new int[]{278, 279, 273, 277, 276, 274, 275};
        c = new byte[256];
        d = new byte[256];
        l = new byte[256];
        J = 93;
        Z = -1;
        i = -1;
        aa = -1;
        y = new int[2];
        z = new int[2];
        a = new int[2][];
        h = new String[4];
        A = new int[2];
        ap = -1;
        d = new int[2][];
        s = new byte[3];
    }

    static int zzSel() {
        return c[X];
    }

    static void zzInitTbl(short[] sArray) {
        a = b.zzSprintTable(zDsp.ext(sArray));
    }

    static void zzInitMenu(short[][] sArray) {
        a = b.zzSprintMenu(zDsp.extMenu(sArray));
    }

    public static int zzSprintLocal() {
        return b[36];
    }

    public static int zzSprintMask() {
        return zDsp.sprintMode() * 131072;
    }

    public static int zzGoalkeeperMask() {
        return (1 - zDsp.sprintMode()) * 131072;
    }

    public static short[] zzSprintTable(short[] sArray) {
        short[] sArray2 = new short[sArray.length + 6];
        System.arraycopy(sArray, 0, sArray2, 0, sArray.length);
        sArray2[sArray.length] = (short)461;
        sArray2[sArray.length + 1] = (short)261;
        sArray2[sArray.length + 2] = (short)577;
        sArray2[sArray.length + 3] = (short)462;
        sArray2[sArray.length + 4] = (short)-1;
        sArray2[sArray.length + 5] = (short)1088;
        return zCamera.table(sArray2);
    }

    public static short[][] zzSprintMenu(short[][] sArray) {
        sArray[16] = new short[]{(short)14, (short)15, (short)85, (short)120, (short)54, (short)16, (short)55, (short)57};
        sArray[25] = new short[]{(short)85, (short)120, (short)54, (short)16};
        sArray[26] = new short[]{(short)52, (short)53, (short)85, (short)120, (short)54, (short)16};
        sArray[27] = new short[]{(short)85, (short)120, (short)16};
        return zCamera.menus(sArray);
    }

    public static void zzSprintLoad() {
        b.b[36] = zSprint.load();
        zCamera.load();
    }

    public static int zzCameraMode() {
        return b[38];
    }

    public static void zzCameraSetMode(int n) {
        b.b[38] = n;
    }

    public static Graphics zzCameraGraphics() {
        return a;
    }

    public static void zzCameraSetGraphics(Graphics graphics) {
        a = graphics;
    }

    public static int zzPlayerMode() {
        return PlayerMenuOrder.fromMenu(b[40]);
    }

    public static void zzPlayerSetMode(int n) {
        b.b[40] = PlayerMenuOrder.toMenu(n);
    }

    public static int zzPlayerSize() {
        return b[42];
    }

    public static void zzPlayerSetSize(int n) {
        b.b[42] = n;
    }

    public static int zzFontStyle() {
        return b[44];
    }

    public static void zzFontSetStyle(int n) {
        b.b[44] = n;
    }

    public static boolean zzLanEditable() {
        return i == 67 && aa == 67 && c != null && X >= 0 && X < c.length && b.zzSel() >= 117 && b.zzSel() <= 119;
    }

    public static Display zzLanDisplay() {
        return a.a;
    }

    public static void zzLanReset() {
        A = 0;
    }

    public static int[] zzLanKeys() {
        return c;
    }

    public static void zzLanHint() {
        b.a("USE * TO EDIT", 120, 276, 3);
    }

    public static boolean zzOnlineEditable() {
        return i == 67 && aa == 67 && c != null && X >= 0 && X < c.length && b.zzSel() >= 121 && b.zzSel() <= 121;
    }
}


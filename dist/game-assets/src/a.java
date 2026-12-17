/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Display
 *  javax.microedition.lcdui.Displayable
 *  javax.microedition.media.Manager
 *  javax.microedition.media.Player
 *  javax.microedition.midlet.MIDlet
 */
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.media.Manager;
import javax.microedition.media.Player;
import javax.microedition.midlet.MIDlet;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class a
extends MIDlet
implements Runnable {
    public static Display a;
    public static b a;
    private static Thread a;
    private static final int[] a;
    private static int a;
    private static int b;
    private static final Player[] a;

    public a() {
        a = Display.getDisplay((MIDlet)this);
        a = new b(this);
        new Thread(this).start();
        i.a(2);
    }

    public final void startApp() {
        if (a == null) {
            a.setCurrent((Displayable)a);
            a = new Thread(a);
            a.start();
        }
    }

    public final void pauseApp() {
    }

    public final void destroyApp(boolean bl) {
        a = null;
    }

    public static final int a() {
        return b;
    }

    private static final Player a(int n, byte[] byArray) {
        String string = byArray[0] == 0 ? "audio/midi" : "audio/amr";
        try {
            return Manager.createPlayer((InputStream)new ByteArrayInputStream(byArray, 1, a[n + 1]), (String)string);
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    public static final void a() {
        try {
            for (int j = 0; j != 10; ++j) {
                int n = j << 1;
                b.a(a[n], a[n + 1]);
                a.a[j] = a.a(n, b.a);
                a[j].prefetch();
            }
            return;
        }
        catch (Throwable throwable) {
            return;
        }
    }

    public static final void a(int n, boolean bl) {
        if (b.b[6] != 1 || g.v != -1 && g.a) {
            return;
        }
        if ((b == 10 || b == 11) && a[10] != null && a[10].getState() == 400) {
            return;
        }
        if (b == 9 && a[9].getState() == 400) {
            return;
        }
        a = 0x600 | n;
        if (bl) {
            a |= 0x100;
        }
    }

    public static final void a(int n) {
        if (b.b[6] != 1) {
            return;
        }
        try {
            int n2;
            if (null == a[10]) {
                n2 = 1;
            } else if (n == b) {
                n2 = 0;
            } else {
                n2 = 1;
                a[10].close();
            }
            if (n2 != 0) {
                b.a("/0");
                n2 = n << 1;
                b.a(a[n2], a[n2 + 1]);
                a.a[10] = a.a(n2, b.a);
                a[10].prefetch();
                b.b();
            }
            if (400 != a[10].getState()) {
                a.d();
                b = n;
                a[10].start();
            }
            return;
        }
        catch (Throwable throwable) {
            return;
        }
    }

    public static final void b() {
        if (b.b[6] != 1 || b < 10) {
            return;
        }
        if (null == a[10]) {
            a.a(b);
            return;
        }
        try {
            if (400 != a[10].getState()) {
                a[10].start();
            }
            return;
        }
        catch (Throwable throwable) {
            return;
        }
    }

    public static final void c() {
        a |= 0x400;
    }

    private static final void d() {
        if (b < 0) {
            return;
        }
        try {
            if (b < 10) {
                a[b].stop();
                a[b].setMediaTime(0L);
                return;
            }
            if (a[10] != null) {
                if (400 != a[10].getState()) {
                    b = -1;
                }
                a[10].stop();
                a[10].setMediaTime(0L);
            }
            return;
        }
        catch (Throwable throwable) {
            return;
        }
    }

    public final void run() {
        while (true) {
            try {
                while (true) {
                    if ((a & 0x400) != 0) {
                        a.d();
                        a &= 0xFFFFFBFF;
                    }
                    if ((a & 0x200) != 0) {
                        try {
                            int n = a & 0xFF;
                            if ((a & 0x100) == 0) {
                                a[n].setLoopCount(1);
                            } else {
                                a[n].setLoopCount(-1);
                            }
                            b = n;
                            a[n].start();
                        }
                        catch (Throwable throwable) {}
                        a &= 0xFFFFFDFF;
                    }
                    Thread.sleep(111L);
                }
            }
            catch (Throwable throwable) {
                continue;
            }
            break;
        }
    }

    static {
        a = new int[]{29404, 455, 29859, 429, 30288, 476, 30764, 280, 31044, 175, 31219, 193, 31412, 416, 31828, 128, 31956, 102, 32058, 5173, 37231, 4437, 41668, 3148, 44816, 1427, 46243, 916, 47159, 3023};
        b = -1;
        a = new Player[15];
    }
}


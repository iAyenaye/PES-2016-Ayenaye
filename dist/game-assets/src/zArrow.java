/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 */
import java.io.IOException;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class zArrow {
    private static final int LIMIT = 32;
    private static String[] names = new String[32];
    private static int[] xs = new int[32];
    private static int[] ys = new int[32];
    private static boolean[] reds = new boolean[32];
    private static boolean[] greens = new boolean[32];
    private static int count;
    static boolean centered;
    private static Image image;
    private static Image greenImage;

    private zArrow() {
    }

    public static boolean enabled() {
        int n = b.zzPlayerMode();
        return n == 3 || n == 4;
    }

    public static boolean centeredPair() {
        return centered;
    }

    public static Image sprite() {
        if (image == null) {
            try {
                image = Image.createImage((String)"/og_arrows.png");
            }
            catch (IOException iOException) {
                throw new RuntimeException("Original arrow resource missing");
            }
        }
        return image;
    }

    public static Image controlledSprite() {
        if (greenImage == null) {
            Image image = zArrow.sprite();
            int n = image.getWidth();
            int n2 = image.getHeight();
            int[] nArray = new int[n * n2];
            image.getRGB(nArray, 0, n, 0, 0, n, n2);
            for (int j = 0; j < 6; ++j) {
                for (int k = 0; k < n; ++k) {
                    int n3 = j * n + k;
                    int n4 = nArray[n3] & 0xFFFFFF;
                    if (nArray[n3] >>> 24 == 0) continue;
                    if (n4 == 0x664400) {
                        n4 = 1330458;
                    } else if (n4 == 0xFF9900) {
                        n4 = 2541894;
                    } else if (n4 == 0xFFFF44) {
                        n4 = 5698164;
                    } else if (n4 == 0xFFFF99) {
                        n4 = 12058565;
                    }
                    nArray[n3] = nArray[n3] & 0xFF000000 | n4;
                }
            }
            greenImage = Image.createRGBImage((int[])nArray, (int)n, (int)n2, (boolean)true);
        }
        return greenImage;
    }

    public static void reset() {
        for (int j = 0; j < count; ++j) {
            zArrow.names[j] = null;
        }
        count = 0;
    }

    public static boolean actor(Object object, Object object2, Object object3, boolean bl, boolean bl2, String string, int n, int n2) {
        return zArrow.actorWithReceiver(object, object2, object3, bl, bl2, string, n, n2, null);
    }

    public static boolean actorWithReceiver(Object object, Object object2, Object object3, boolean bl, boolean bl2, String string, int n, int n2, Object object4) {
        boolean bl3;
        boolean bl4;
        if (!zArrow.enabled()) {
            return false;
        }
        boolean bl5 = bl && object != null && object == object2;
        boolean bl6 = bl2 && object != null && object == object3;
        boolean bl7 = bl4 = bl2 && object != null && object == object4;
        if (!(bl5 || bl6 || bl4)) {
            return true;
        }
        int n3 = zCamera.zzArrowX(n);
        int n4 = zCamera.zzArrowY(n2 - 36);
        boolean bl8 = bl3 = !bl5 && bl6;
        if (!zPlayer.namesVisible()) {
            string = null;
        }
        if (zCamera.zzArrowActive()) {
            if (count < 32) {
                zArrow.names[zArrow.count] = string;
                zArrow.xs[zArrow.count] = n3;
                zArrow.ys[zArrow.count] = n4;
                zArrow.reds[zArrow.count] = bl3;
                zArrow.greens[zArrow.count] = bl5;
                ++count;
            }
        } else {
            zArrow.draw(b.zzCameraGraphics(), string, n3, n4, bl3, bl5);
        }
        return true;
    }

    public static void flush(Graphics graphics) {
        try {
            for (int j = 0; j < count; ++j) {
                zArrow.draw(graphics, names[j], xs[j], ys[j], reds[j], greens[j]);
            }
        }
        finally {
            zArrow.reset();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static void draw(Graphics graphics, String string, int n, int n2, boolean bl, boolean bl2) {
        centered = true;
        try {
            if (zPlayer.namesVisible() && string != null && string.length() > 0) {
                zCamera.zzPlayerText(graphics, string, n, n2 - 2, 33);
            }
            zPlayer.region(graphics, bl2 ? zArrow.controlledSprite() : zArrow.sprite(), 0, bl ? 6 : 0, 10, 6, 0, n - zPlayer.dimension(10) / 2, n2, 20);
        }
        finally {
            centered = false;
        }
    }
}


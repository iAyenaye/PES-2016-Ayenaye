/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 *  javax.microedition.rms.RecordStore
 */
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.rms.RecordStore;

public final class zCamera {
    private static final String STORE = "pes2016_camera";
    private static Graphics screen;
    private static Image world;
    private static int[] row;
    private static int[] pixels;
    static boolean active;
    static int vw;
    static int vh;
    private static int saved;
    private static int cacheW;
    private static int cacheH;
    private static final int OVERLAY_CAPACITY = 512;
    private static final byte TEXT_WORLD = 1;
    private static final byte TEXT_SCREEN = 2;
    private static final byte IMAGE_WORLD = 3;
    private static int overlayCount;
    private static final byte[] overlayKind;
    private static final String[] overlayText;
    private static final Image[] overlayImage;
    private static final int[][] overlayArgs;
    private static int[] sampleRows;
    private static Image smallTextCanvas;
    private static int[] smallSource;
    private static int[] smallOutput;
    private static int[] bandPixels;
    private static int bandStart;
    private static int bandEnd;

    public static int[] state(int[] nArray) {
        if (nArray.length != 38) {
            throw new IllegalArgumentException("camera state base");
        }
        int[] nArray2 = new int[40];
        System.arraycopy(nArray, 0, nArray2, 0, nArray.length);
        nArray2[38] = 0;
        nArray2[39] = 4;
        return zPlayer.state(nArray2);
    }

    public static short[] table(short[] sArray) {
        if (sArray.length != 366) {
            throw new IllegalArgumentException("camera table base");
        }
        short[] sArray2 = new short[369];
        System.arraycopy(sArray, 0, sArray2, 0, sArray.length);
        sArray2[366] = 463;
        sArray2[367] = 464;
        sArray2[368] = 609;
        return zPlayer.table(sArray2);
    }

    public static short[][] menus(short[][] sArray) {
        for (int j = 0; j < sArray.length; ++j) {
            short[] sArray2 = sArray[j];
            if (sArray2 == null) continue;
            int n = 0;
            for (int k = 0; k < sArray2.length; ++k) {
                if (sArray2[k] != 54) continue;
                ++n;
            }
            if (n == 0) continue;
            short[] sArray3 = new short[sArray2.length + n];
            int n2 = 0;
            for (int k = 0; k < sArray2.length; ++k) {
                sArray3[n2++] = sArray2[k];
                if (sArray2[k] != 54) continue;
                sArray3[n2++] = 122;
            }
            sArray[j] = sArray3;
        }
        return zPlayer.menus(sArray);
    }

    public static String[] labels(String[] stringArray) {
        if (stringArray == null || stringArray.length != 463) {
            return zPlayer.labels(stringArray);
        }
        String[] stringArray2 = new String[468];
        System.arraycopy(stringArray, 0, stringArray2, 0, stringArray.length);
        stringArray2[463] = "CAMERA VIEW";
        stringArray2[464] = "NORMAL";
        stringArray2[465] = "Tele";
        stringArray2[466] = "Dynamic Wide";
        stringArray2[467] = "Blimp";
        return zPlayer.labels(stringArray2);
    }

    public static void load() {
        int n = 0;
        RecordStore recordStore = null;
        try {
            byte[] byArray;
            recordStore = RecordStore.openRecordStore((String)STORE, (boolean)true);
            if (recordStore.getNumRecords() > 0 && (byArray = recordStore.getRecord(1)).length > 0 && byArray[0] >= 0 && byArray[0] < 4) {
                n = byArray[0];
            }
        }
        catch (Throwable throwable) {
            n = 0;
        }
        finally {
            if (recordStore != null) {
                try {
                    recordStore.closeRecordStore();
                }
                catch (Throwable throwable) {}
            }
        }
        b.zzCameraSetMode(n);
        saved = n;
        zPlayer.load();
    }

    public static void save() {
        int n = b.zzCameraMode();
        if (n == saved) {
            zPlayer.save();
            return;
        }
        RecordStore recordStore = null;
        try {
            recordStore = RecordStore.openRecordStore((String)STORE, (boolean)true);
            byte[] byArray = new byte[]{(byte)n};
            if (recordStore.getNumRecords() > 0) {
                recordStore.setRecord(1, byArray, 0, 1);
            } else {
                recordStore.addRecord(byArray, 0, 1);
            }
            saved = n;
        }
        catch (Throwable throwable) {
        }
        finally {
            if (recordStore != null) {
                try {
                    recordStore.closeRecordStore();
                }
                catch (Throwable throwable) {}
            }
        }
        zPlayer.save();
    }

    public static int width() {
        return active ? vw : 240;
    }

    public static int height() {
        return active ? vh : 320;
    }

    public static int halfWidth() {
        return zCamera.width() / 2;
    }

    public static int halfHeight() {
        return zCamera.height() / 2;
    }

    public static int tileWidth() {
        return cacheW;
    }

    public static int tileHeight() {
        return cacheH;
    }

    public static int rightLast() {
        return 988 + zCamera.width();
    }

    public static int bottomLast() {
        return 445 + zCamera.height();
    }

    public static int rightExtra() {
        return 992 + zCamera.width();
    }

    public static int bottomExtra() {
        return 449 + zCamera.height();
    }

    public static int minX() {
        return -991 + zCamera.width();
    }

    public static int minY() {
        return -414 + zCamera.height();
    }

    public static int followX() {
        return zCamera.width() - 45;
    }

    public static int followY() {
        return zCamera.height() - 45;
    }

    public static void begin() {
        Image image;
        int n;
        zHudPort.clear();
        zArrow.reset();
        if (active) {
            throw new RuntimeException("nested camera");
        }
        int n2 = b.zzCameraMode();
        if (n2 == 0) {
            return;
        }
        int n3 = n2 == 1 ? 300 : 352;
        int n4 = n = n2 == 1 ? 400 : 470;
        if (n2 == 3) {
            n3 = 480;
            n = 640;
        }
        try {
            if (world == null || vw != n3 || vh != n) {
                image = Image.createImage((int)n3, (int)n);
                int[] nArray = new int[n3];
                int[] nArray2 = new int[76800];
                world = image;
                row = nArray;
                pixels = nArray2;
                vw = n3;
                vh = n;
            }
        }
        catch (OutOfMemoryError outOfMemoryError) {
            world = null;
            row = null;
            pixels = null;
            return;
        }
        screen = b.zzCameraGraphics();
        active = true;
        image = world.getGraphics();
        image.setClip(0, 0, vw, vh);
        image.setColor(0);
        image.fillRect(0, 0, vw, vh);
        b.zzCameraSetGraphics((Graphics)image);
    }

    private static int addOverlay(int n) {
        if (overlayCount >= 512) {
            return -1;
        }
        int n2 = overlayCount++;
        zCamera.overlayKind[n2] = (byte)n;
        return n2;
    }

    private static void clearOverlays() {
        for (int j = 0; j < overlayCount; ++j) {
            zCamera.overlayText[j] = null;
            zCamera.overlayImage[j] = null;
        }
        overlayCount = 0;
    }

    static int mapX(int n, int n2) {
        return (int)((long)n * 240L / (long)n2);
    }

    static int mapY(int n, int n2) {
        return (int)((long)n * 320L / (long)n2);
    }

    public static void label(String string, int n, int n2, int n3) {
        if (!active) {
            b.a(string, n, n2, n3);
            return;
        }
        int n4 = zCamera.addOverlay(1);
        if (n4 < 0) {
            b.a(string, n, n2, n3);
            return;
        }
        zCamera.overlayText[n4] = string;
        zCamera.overlayArgs[n4][0] = n;
        zCamera.overlayArgs[n4][1] = n2;
        zCamera.overlayArgs[n4][2] = n3;
    }

    public static void fixedLabel(String string, int n, int n2, int n3) {
        if (!zPlayer.namesVisible()) {
            return;
        }
        if (!active) {
            zPlayer.text(string, n, n2, n3);
            return;
        }
        int n4 = zCamera.addOverlay(2);
        if (n4 < 0) {
            zPlayer.text(string, n, n2, n3);
            return;
        }
        zCamera.overlayText[n4] = string;
        zCamera.overlayArgs[n4][0] = n;
        zCamera.overlayArgs[n4][1] = n2;
        zCamera.overlayArgs[n4][2] = n3;
    }

    public static void playerMarker(Graphics graphics, Image image, int n, int n2, int n3, int n4, int n5, int n6, int n7, int n8) {
        int n9;
        if (!zPlayer.visible()) {
            return;
        }
        if (active && graphics == b.zzCameraGraphics() && (n9 = zCamera.addOverlay(3)) >= 0) {
            zCamera.overlayImage[n9] = image;
            zCamera.overlayArgs[n9][0] = n;
            zCamera.overlayArgs[n9][1] = n2;
            zCamera.overlayArgs[n9][2] = n3;
            zCamera.overlayArgs[n9][3] = n4;
            zCamera.overlayArgs[n9][4] = n5;
            zCamera.overlayArgs[n9][5] = n6;
            zCamera.overlayArgs[n9][6] = n7;
            zCamera.overlayArgs[n9][7] = n8;
            return;
        }
        zPlayer.region(graphics, image, n, n2, n3, n4, n5, n6, n7, n8);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static void replayOverlays(Graphics graphics, int n, int n2) {
        int n3 = overlayCount;
        try {
            for (int j = 0; j < n3; ++j) {
                int[] nArray = overlayArgs[j];
                if (overlayKind[j] == 1) {
                    b.a(overlayText[j], zCamera.mapX(nArray[0], n), zCamera.mapY(nArray[1], n2), nArray[2]);
                    continue;
                }
                if (overlayKind[j] == 2) {
                    b.a(overlayText[j], nArray[0], nArray[1], nArray[2]);
                    continue;
                }
                if (overlayKind[j] != 3) continue;
                graphics.drawRegion(overlayImage[j], nArray[0], nArray[1], nArray[2], nArray[3], nArray[4], zCamera.mapX(nArray[5], n), zCamera.mapY(nArray[6], n2), nArray[7]);
            }
        }
        finally {
            zCamera.clearOverlays();
        }
    }

    public static Image terrainImage() {
        cacheW = 520;
        cacheH = 680;
        return Image.createImage((int)cacheW, (int)cacheH);
    }

    public static void region(Graphics graphics, Image image, int n, int n2, int n3, int n4, int n5, int n6, int n7, int n8) {
        if (n < 0 || n2 < 0 || n3 < 0 || n4 < 0 || n + n3 > image.getWidth() || n2 + n4 > image.getHeight()) {
            throw new IllegalArgumentException("Camera terrain region " + n + "," + n2 + "," + n3 + "," + n4 + " image " + image.getWidth() + "x" + image.getHeight());
        }
        graphics.drawRegion(image, n, n2, n3, n4, n5, n6, n7, n8);
    }

    public static void clip(Graphics graphics, int n, int n2, int n3, int n4) {
        if (active && graphics == b.zzCameraGraphics() && n == 0 && n2 == 0 && n3 == 240 && n4 == 320) {
            n3 = vw;
            n4 = vh;
        }
        graphics.setClip(n, n2, n3, n4);
    }

    static {
        vw = 240;
        vh = 320;
        saved = -1;
        overlayKind = new byte[512];
        overlayText = new String[512];
        overlayImage = new Image[512];
        overlayArgs = new int[512][8];
    }

    public static int edgeRight() {
        return zCamera.width() - 5;
    }

    public static int edgeBottom() {
        return zCamera.height() - 5;
    }

    public static void edgeMarker(Graphics graphics, Image image, int n, int n2, int n3, int n4, int n5, int n6, int n7, int n8) {
        if (zArrow.enabled()) {
            image = zArrow.sprite();
            n = 0;
            n2 = n2 != 0 ? 6 : 0;
        }
        int n9 = overlayCount;
        zHudPort.edgeWorld(graphics, image, n, n2, n3, n4, n5, n6, n7, n8);
        if (active && graphics == b.zzCameraGraphics() && overlayCount > n9) {
            zCamera.overlayKind[n9] = 4;
        }
    }

    private static void filteredWorld() {
        if (sampleRows == null || sampleRows.length < vw * 3) {
            sampleRows = new int[vw * 3];
        }
        int n = vw * vh;
        for (int j = 0; j < 320; ++j) {
            int n2 = j * vh;
            int n3 = n2 + vh;
            int n4 = n2 / 320;
            int n5 = (n3 - 1) / 320;
            zCamera.cameraReadBand(world, sampleRows, 0, vw, 0, n4, vw, n5 - n4 + 1);
            for (int k = 0; k < 240; ++k) {
                int n6 = k * vw;
                int n7 = n6 + vw;
                int n8 = n6 / 240;
                int n9 = (n7 - 1) / 240;
                int n10 = 0;
                int n11 = 0;
                int n12 = 0;
                for (int i2 = n4; i2 <= n5; ++i2) {
                    int n13;
                    int n14 = i2 * 320;
                    if (n14 < n2) {
                        n14 = n2;
                    }
                    if ((n13 = (i2 + 1) * 320) > n3) {
                        n13 = n3;
                    }
                    int n15 = n13 - n14;
                    int n16 = (i2 - n4) * vw;
                    for (int i3 = n8; i3 <= n9; ++i3) {
                        int n17;
                        int n18 = i3 * 240;
                        if (n18 < n6) {
                            n18 = n6;
                        }
                        if ((n17 = (i3 + 1) * 240) > n7) {
                            n17 = n7;
                        }
                        int n19 = (n17 - n18) * n15;
                        int n20 = sampleRows[n16 + i3];
                        n10 += (n20 >> 16 & 0xFF) * n19;
                        n11 += (n20 >> 8 & 0xFF) * n19;
                        n12 += (n20 & 0xFF) * n19;
                    }
                }
                zCamera.pixels[j * 240 + k] = 0xFF000000 | (n10 + n / 2) / n << 16 | (n11 + n / 2) / n << 8 | (n12 + n / 2) / n;
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void end() {
        if (!active) {
            return;
        }
        Graphics graphics = screen;
        int n = vw;
        int n2 = vh;
        boolean bl = false;
        try {
            zCamera.filteredWorld();
            graphics.setClip(0, 0, 240, 320);
            graphics.drawRGB(pixels, 0, 240, 0, 0, 240, 320, false);
            bl = true;
        }
        finally {
            active = false;
            screen = null;
            b.zzCameraSetGraphics(graphics);
            if (!bl) {
                zCamera.clearOverlays();
            }
        }
        zHudPort.replay(graphics);
        zCamera.replayFixedOverlays(graphics, n, n2);
    }

    public static void playerName(String string, int n, int n2, int n3) {
        if (!zPlayer.namesVisible()) {
            return;
        }
        int n4 = n - 36;
        int n5 = n2 + 14;
        if (active) {
            n4 = zCamera.mapX(n4, vw);
            n5 = zCamera.mapY(n5, vh);
            int n6 = zCamera.addOverlay(5);
            if (n6 >= 0) {
                zCamera.overlayText[n6] = string;
                zCamera.overlayArgs[n6][0] = n4;
                zCamera.overlayArgs[n6][1] = n5 - 2;
                zCamera.overlayArgs[n6][2] = 33;
                return;
            }
            zCamera.smallName(b.zzCameraGraphics(), string, n4, n5 - 2, 33);
            return;
        }
        zCamera.smallName(b.zzCameraGraphics(), string, n4, n5 - 2, 33);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    static void smallName(Graphics graphics, String string, int n, int n2, int n3) {
        if (FontStyles.style() != 0) {
            FontStyles.name(graphics, string, n, n2, n3);
            return;
        }
        if (!zPlayer.namesVisible()) {
            return;
        }
        if (smallTextCanvas == null) {
            smallTextCanvas = Image.createImage((int)256, (int)32);
        }
        Graphics graphics2 = b.zzCameraGraphics();
        Graphics graphics3 = smallTextCanvas.getGraphics();
        graphics3.setClip(0, 0, 256, 32);
        graphics3.setColor(0xFF00FF);
        graphics3.fillRect(0, 0, 256, 32);
        try {
            b.zzCameraSetGraphics(graphics3);
            b.a(string, 128, 4, 17);
        }
        finally {
            b.zzCameraSetGraphics(graphics2);
        }
        if (smallSource == null) {
            smallSource = new int[8192];
        }
        smallTextCanvas.getRGB(smallSource, 0, 256, 0, 0, 256, 32);
        int n4 = 256;
        int n5 = -1;
        int n6 = 32;
        int n7 = -1;
        for (int j = 0; j < 32; ++j) {
            for (int k = 0; k < 256; ++k) {
                int n8 = j * 256 + k;
                int n9 = smallSource[n8];
                if ((n9 & 0xFFFFFF) == 0xFF00FF) {
                    zCamera.smallSource[n8] = 0;
                    continue;
                }
                if (k < n4) {
                    n4 = k;
                }
                if (k > n5) {
                    n5 = k;
                }
                if (j < n6) {
                    n6 = j;
                }
                if (j <= n7) continue;
                n7 = j;
            }
        }
        if (n5 >= n4) {
            zPlayer.namePixels(graphics, 256, n4, n6, n5 - n4 + 1, n7 - n6 + 1, n, n2, n3, false);
        }
    }

    private static void smallMarker(Graphics graphics, Image image, int[] nArray, int n, int n2) {
        if (FontStyles.markerBridge(graphics, image, nArray, n, n2)) {
            return;
        }
        Image image2 = Image.createImage((Image)image, (int)nArray[0], (int)nArray[1], (int)nArray[2], (int)nArray[3], (int)nArray[4]);
        int n3 = image2.getWidth();
        int n4 = image2.getHeight();
        if (smallSource == null || smallSource.length < n3 * n4) {
            smallSource = new int[n3 * n4 > 8192 ? n3 * n4 : 8192];
        }
        image2.getRGB(smallSource, 0, n3, 0, 0, n3, n4);
        zCamera.smallPixels(graphics, n3, 0, 0, n3, n4, n, n2, nArray[7], false);
    }

    private static void smallPixels(Graphics graphics, int n, int n2, int n3, int n4, int n5, int n6, int n7, int n8, boolean bl) {
        zPlayer.pixels(graphics, n, n2, n3, n4, n5, n6, n7, n8, bl);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static void replayFixedOverlays(Graphics graphics, int n, int n2) {
        zArrow.flush(graphics);
        int n3 = overlayCount;
        try {
            for (int j = 0; j < n3; ++j) {
                int[] nArray = overlayArgs[j];
                byte by = overlayKind[j];
                if (by == 1) {
                    zPlayer.text(overlayText[j], zCamera.mapX(nArray[0], n), zCamera.mapY(nArray[1], n2), nArray[2]);
                    continue;
                }
                if (by == 2) {
                    zPlayer.text(overlayText[j], nArray[0], nArray[1], nArray[2]);
                    continue;
                }
                if (by == 5) {
                    zCamera.smallName(graphics, overlayText[j], nArray[0], nArray[1], nArray[2]);
                    continue;
                }
                if (by != 3 && by != 4) continue;
                int n4 = zCamera.mapX(nArray[5], n);
                int n5 = zCamera.mapY(nArray[6], n2);
                int n6 = nArray[7];
                if (by == 3 && n == 480 && n2 == 640) {
                    zCamera.smallMarker(graphics, overlayImage[j], nArray, n4, n5);
                    continue;
                }
                if (by == 4) {
                    int n7;
                    int n8 = nArray[4] >= 4 ? nArray[3] : nArray[2];
                    int n9 = n7 = nArray[4] >= 4 ? nArray[2] : nArray[3];
                    if ((n6 & 8) != 0) {
                        n4 -= n8;
                    } else if ((n6 & 1) != 0) {
                        n4 -= n8 / 2;
                    }
                    if ((n6 & 0x20) != 0) {
                        n5 -= n7;
                    } else if ((n6 & 2) != 0) {
                        n5 -= n7 / 2;
                    }
                    if (n4 < 0) {
                        n4 = 0;
                    }
                    if (n4 > 240 - n8) {
                        n4 = 240 - n8;
                    }
                    if (n5 < 0) {
                        n5 = 0;
                    }
                    if (n5 > 320 - n7) {
                        n5 = 320 - n7;
                    }
                    n6 = 20;
                }
                zHudPort.edgeReplay(graphics, overlayImage[j], nArray[0], nArray[1], nArray[2], nArray[3], nArray[4], n4, n5, n6, by);
            }
        }
        finally {
            zCamera.clearOverlays();
        }
    }

    public static int[] zzPlayerSource() {
        return smallSource;
    }

    public static void zzPlayerText(Graphics graphics, String string, int n, int n2, int n3) {
        zCamera.smallName(graphics, string, n, n2, n3);
    }

    public static boolean zzArrowActive() {
        return active;
    }

    public static int zzArrowX(int n) {
        return active ? zCamera.mapX(n, vw) : n;
    }

    public static int zzArrowY(int n) {
        return active ? zCamera.mapY(n, vh) : n;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void cameraReadBand(Image image, int[] nArray, int n, int n2, int n3, int n4, int n5, int n6) {
        block8: {
            if (bandPixels == null) {
                try {
                    bandPixels = new int[7680];
                }
                catch (OutOfMemoryError outOfMemoryError) {
                    image.getRGB(nArray, n, n2, n3, n4, n5, n6);
                    return;
                }
            }
            if (n4 != 0 && n4 >= bandStart && n4 + n6 <= bandEnd) break block8;
            int n7 = vh - n4;
            if (n7 > 16) {
                n7 = 16;
            }
            image.getRGB(bandPixels, 0, n5, 0, n4, n5, n7);
            bandStart = n4;
            bandEnd = n4 + n7;
        }
        System.arraycopy(bandPixels, (n4 - bandStart) * n5, nArray, n, n5 * n6);
    }
}


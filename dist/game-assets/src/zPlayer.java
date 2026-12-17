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

public final class zPlayer {
    public static final String STORE = "pes2016_player";
    private static int savedMode = -1;
    private static int savedSize = -1;
    private static int savedStyle = -1;
    private static int[] output;

    public static int[] state(int[] nArray) {
        int[] nArray2 = new int[46];
        System.arraycopy(nArray, 0, nArray2, 0, nArray.length);
        nArray2[40] = 1;
        nArray2[41] = 6;
        nArray2[42] = 2;
        nArray2[43] = 5;
        nArray2[44] = 0;
        nArray2[45] = 6;
        return zLowMemory.state(nArray2);
    }

    public static short[] table(short[] sArray) {
        short[] sArray2 = new short[378];
        System.arraycopy(sArray, 0, sArray2, 0, sArray.length);
        sArray2[369] = 468;
        sArray2[370] = 478;
        sArray2[371] = 641;
        sArray2[372] = 472;
        sArray2[373] = 473;
        sArray2[374] = 673;
        sArray2[375] = 469;
        sArray2[376] = 484;
        sArray2[377] = 705;
        return zLowMemory.table(sArray2);
    }

    public static short[][] menus(short[][] sArray) {
        int n = 0;
        while (n < sArray.length) {
            short[] sArray2 = sArray[n];
            if (sArray2 != null) {
                int n2 = 0;
                int n3 = 0;
                while (n3 < sArray2.length) {
                    if (sArray2[n3] == 122) {
                        ++n2;
                    }
                    ++n3;
                }
                if (n2 != 0) {
                    short[] sArray3 = new short[sArray2.length + 3 * n2];
                    int n4 = 0;
                    int n5 = 0;
                    while (n5 < sArray2.length) {
                        sArray3[n4++] = sArray2[n5];
                        if (sArray2[n5] == 122) {
                            sArray3[n4++] = 123;
                            sArray3[n4++] = 124;
                            sArray3[n4++] = 125;
                        }
                        ++n5;
                    }
                    sArray[n] = sArray3;
                }
            }
            ++n;
        }
        return zLowMemory.menus(sArray);
    }

    public static String[] labels(String[] stringArray) {
        if (stringArray != null && stringArray.length == 468) {
            String[] stringArray2 = new String[490];
            System.arraycopy(stringArray, 0, stringArray2, 0, stringArray.length);
            stringArray2[468] = "PLAYER";
            stringArray2[469] = "FONT STYLE";
            stringArray2[470] = "OFF";
            stringArray2[471] = "P1/P2 ONLY";
            stringArray2[472] = "SIZE";
            stringArray2[473] = "50%";
            stringArray2[474] = "75%";
            stringArray2[475] = "100%";
            stringArray2[476] = "125%";
            stringArray2[477] = "150%";
            stringArray2[478] = "P1/P2";
            stringArray2[479] = "P1/P2 + NAME";
            stringArray2[480] = "INDICATOR";
            stringArray2[481] = "INDICATOR + NAME";
            stringArray2[482] = "OFF";
            stringArray2[483] = "NAME";
            int n = 0;
            while (n < 6) {
                stringArray2[484 + n] = FontStyles.LABELS[n];
                ++n;
            }
            return zLowMemory.labels(stringArray2);
        }
        return zLowMemory.labels(stringArray);
    }

    public static boolean visible() {
        int n = b.zzPlayerMode();
        return n == 0 || n == 2 || n == 3 || n == 4;
    }

    public static boolean namesVisible() {
        return b.zzPlayerMode() == 0 || b.zzPlayerMode() == 3 || b.zzPlayerMode() == 5;
    }

    public static int percent() {
        int n = b.zzPlayerSize();
        return n >= 0 && n < 5 ? 50 + 25 * n : 100;
    }

    public static int dimension(int n) {
        int n2 = (n * zPlayer.percent() + 50) / 100;
        return n2 < 1 ? 1 : n2;
    }

    public static void load() {
        int n = 0;
        int n2 = 2;
        int n3 = 0;
        RecordStore recordStore = null;
        try {
            try {
                byte[] byArray;
                recordStore = RecordStore.openRecordStore((String)STORE, (boolean)true);
                if (recordStore.getNumRecords() > 0 && (byArray = recordStore.getRecord(1)).length >= 2) {
                    if (byArray[0] >= 0 && byArray[0] < 6) {
                        n = byArray[0];
                    }
                    if (byArray[1] >= 0 && byArray[1] < 5) {
                        n2 = byArray[1];
                    }
                    if (byArray.length >= 3 && byArray[2] >= 0 && byArray[2] < 6) {
                        n3 = byArray[2];
                    }
                }
            }
            catch (Throwable throwable) {}
        }
        catch (Throwable throwable) {
            if (recordStore != null) {
                try {
                    recordStore.closeRecordStore();
                }
                catch (Throwable throwable2) {}
            }
            throw throwable;
        }
        if (recordStore != null) {
            try {
                recordStore.closeRecordStore();
            }
            catch (Throwable throwable) {}
        }
        b.zzPlayerSetMode(n);
        b.zzPlayerSetSize(n2);
        b.zzFontSetStyle(n3);
        savedMode = n;
        savedSize = n2;
        savedStyle = n3;
        zLowMemory.load();
    }

    public static void save() {
        zLowMemory.save();
        int n = b.zzPlayerMode();
        int n2 = b.zzPlayerSize();
        int n3 = FontStyles.style();
        if (n != savedMode || n2 != savedSize || n3 != savedStyle) {
            RecordStore recordStore = null;
            try {
                try {
                    recordStore = RecordStore.openRecordStore((String)STORE, (boolean)true);
                    byte[] byArray = new byte[]{(byte)n, (byte)n2, (byte)n3};
                    if (recordStore.getNumRecords() > 0) {
                        recordStore.setRecord(1, byArray, 0, 3);
                    } else {
                        recordStore.addRecord(byArray, 0, 3);
                    }
                    savedMode = n;
                    savedSize = n2;
                    savedStyle = n3;
                }
                catch (Throwable throwable) {}
            }
            catch (Throwable throwable) {
                if (recordStore != null) {
                    try {
                        recordStore.closeRecordStore();
                    }
                    catch (Throwable throwable2) {}
                }
                throw throwable;
            }
            if (recordStore != null) {
                try {
                    recordStore.closeRecordStore();
                }
                catch (Throwable throwable) {}
            }
        }
    }

    public static void pixels(Graphics graphics, int n, int n2, int n3, int n4, int n5, int n6, int n7, int n8, boolean bl) {
        if (zPlayer.visible() && n > 0 && n4 > 0 && n5 > 0) {
            int n9 = zPlayer.dimension(n4);
            int n10 = zPlayer.dimension(n5);
            int n11 = n9 * n10;
            int[] nArray = zCamera.zzPlayerSource();
            if (output == null || output.length < n11) {
                output = new int[n11 > 8192 ? n11 : 8192];
            }
            int n12 = 0;
            while (n12 < n10) {
                int n13 = (int)((2L * (long)n12 + 1L) * (long)n5 / (2L * (long)n10));
                if (n13 >= n5) {
                    n13 = n5 - 1;
                }
                int n14 = 0;
                while (n14 < n9) {
                    int n15 = (int)((2L * (long)n14 + 1L) * (long)n4 / (2L * (long)n9));
                    if (n15 >= n4) {
                        n15 = n4 - 1;
                    }
                    zPlayer.output[n12 * n9 + n14] = nArray[(n3 + n13) * n + n2 + n15];
                    ++n14;
                }
                ++n12;
            }
            if ((n8 & 8) != 0) {
                n6 -= n9;
            } else if ((n8 & 1) != 0) {
                n6 -= n9 / 2;
            }
            if ((n8 & 0x20) != 0) {
                n7 -= n10;
            } else if ((n8 & 2) != 0) {
                n7 -= n10 / 2;
            }
            if (bl && !zArrow.centeredPair()) {
                if (n6 > 240 - n9) {
                    n6 = 240 - n9;
                }
                if (n7 > 320 - n10) {
                    n7 = 320 - n10;
                }
                if (n6 < 0) {
                    n6 = 0;
                }
                if (n7 < 0) {
                    n7 = 0;
                }
            }
            graphics.drawRGB(output, 0, n9, n6, n7, n9, n10, true);
        }
    }

    public static void region(Graphics graphics, Image image, int n, int n2, int n3, int n4, int n5, int n6, int n7, int n8) {
        if (zPlayer.visible() && !FontStyles.marker(graphics, image, n, n2, n3, n4, n5, n6, n7, n8)) {
            if (zPlayer.percent() == 100 && !zArrow.enabled()) {
                graphics.drawRegion(image, n, n2, n3, n4, n5, n6, n7, n8);
            } else {
                Image image2 = Image.createImage((Image)image, (int)n, (int)n2, (int)n3, (int)n4, (int)n5);
                int n9 = image2.getWidth();
                int n10 = image2.getHeight();
                int[] nArray = new int[n9 * n10];
                image2.getRGB(nArray, 0, n9, 0, 0, n9, n10);
                int n11 = zPlayer.dimension(n9);
                int n12 = zPlayer.dimension(n10);
                int[] nArray2 = new int[n11 * n12];
                int n13 = 0;
                while (n13 < n12) {
                    int n14 = 0;
                    while (n14 < n11) {
                        int n15 = (int)((2L * (long)n13 + 1L) * (long)n10 / (2L * (long)n12));
                        int n16 = (int)((2L * (long)n14 + 1L) * (long)n9 / (2L * (long)n11));
                        nArray2[n13 * n11 + n14] = nArray[n15 * n9 + n16];
                        ++n14;
                    }
                    ++n13;
                }
                if ((n8 & 8) != 0) {
                    n6 -= n11;
                } else if ((n8 & 1) != 0) {
                    n6 -= n11 / 2;
                }
                if ((n8 & 0x20) != 0) {
                    n7 -= n12;
                } else if ((n8 & 2) != 0) {
                    n7 -= n12 / 2;
                }
                if (!zArrow.centeredPair()) {
                    if (n6 > 240 - n11) {
                        n6 = 240 - n11;
                    }
                    if (n7 > 320 - n12) {
                        n7 = 320 - n12;
                    }
                    if (n6 < 0) {
                        n6 = 0;
                    }
                    if (n7 < 0) {
                        n7 = 0;
                    }
                }
                graphics.drawRGB(nArray2, 0, n11, n6, n7, n11, n12, true);
            }
        }
    }

    public static void text(String string, int n, int n2, int n3) {
        if (zPlayer.namesVisible()) {
            if (FontStyles.style() != 0) {
                FontStyles.text(string, n, n2, n3);
            } else if (zPlayer.percent() == 100) {
                b.a(string, n, n2, n3);
            } else {
                zCamera.zzPlayerText(b.zzCameraGraphics(), string, n, n2, n3);
            }
        }
    }

    public static void namePixels(Graphics graphics, int n, int n2, int n3, int n4, int n5, int n6, int n7, int n8, boolean bl) {
        if (zPlayer.namesVisible() && n > 0 && n4 > 0 && n5 > 0) {
            int n9 = zPlayer.dimension(n4);
            int n10 = zPlayer.dimension(n5);
            int n11 = n9 * n10;
            int[] nArray = zCamera.zzPlayerSource();
            if (output == null || output.length < n11) {
                output = new int[n11 > 8192 ? n11 : 8192];
            }
            int n12 = 0;
            while (n12 < n10) {
                int n13 = (int)((2L * (long)n12 + 1L) * (long)n5 / (2L * (long)n10));
                if (n13 >= n5) {
                    n13 = n5 - 1;
                }
                int n14 = 0;
                while (n14 < n9) {
                    int n15 = (int)((2L * (long)n14 + 1L) * (long)n4 / (2L * (long)n9));
                    if (n15 >= n4) {
                        n15 = n4 - 1;
                    }
                    zPlayer.output[n12 * n9 + n14] = nArray[(n3 + n13) * n + n2 + n15];
                    ++n14;
                }
                ++n12;
            }
            if ((n8 & 8) != 0) {
                n6 -= n9;
            } else if ((n8 & 1) != 0) {
                n6 -= n9 / 2;
            }
            if ((n8 & 0x20) != 0) {
                n7 -= n10;
            } else if ((n8 & 2) != 0) {
                n7 -= n10 / 2;
            }
            if (bl && !zArrow.centeredPair()) {
                if (n6 > 240 - n9) {
                    n6 = 240 - n9;
                }
                if (n7 > 320 - n10) {
                    n7 = 320 - n10;
                }
                if (n6 < 0) {
                    n6 = 0;
                }
                if (n7 < 0) {
                    n7 = 0;
                }
            }
            graphics.drawRGB(output, 0, n9, n6, n7, n9, n10, true);
        }
    }
}


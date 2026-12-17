/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 */
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

final class zHudPort {
    private static final int[] PARTS = new int[]{1, 2, 3, 4, 5, 7};
    private static final int CAPACITY = 8;
    private static final int[] xs = new int[8];
    private static final int[] ys = new int[8];
    private static final int[] kinds = new int[8];
    private static final int[] rows = new int[8];
    private static final String[] names = new String[8];
    private static final Image[] labels = new Image[60];
    private static final Image[] badges = new Image[12];
    private static Image cornerSource;
    private static Image cornerBlank;
    private static final String[] nameKeys;
    private static final Image[] nameImages;
    private static final int[] nameStyles;
    private static int nextName;
    private static int count;

    zHudPort() {
    }

    private static Image headName(String string, int n, int n2) {
        int n3 = n * 10 + n2;
        for (int j = 0; j < nameKeys.length; ++j) {
            if (nameStyles[j] != n3 || !string.equals(nameKeys[j])) continue;
            return nameImages[j];
        }
        Image image = FontStyles.render(string, n, n2, 0);
        zHudPort.nameKeys[zHudPort.nextName] = string;
        zHudPort.nameStyles[zHudPort.nextName] = n3;
        zHudPort.nameImages[zHudPort.nextName] = image;
        nextName = (nextName + 1) % nameKeys.length;
        return image;
    }

    static void clear() {
        while (count > 0) {
            zHudPort.names[--zHudPort.count] = null;
        }
    }

    static void replay(Graphics graphics) {
        try {
            for (int j = 0; j < count; ++j) {
                zHudPort.head(graphics, xs[j], ys[j], names[j], kinds[j], rows[j]);
            }
        }
        finally {
            zHudPort.clear();
        }
    }

    static void actor(c c2, int n, int n2) {
        int n3;
        boolean bl;
        int n4 = b.zzPlayerMode();
        if (n4 == 1) {
            return;
        }
        boolean bl2 = g.c && c2 == g.c[b.j];
        boolean bl3 = g.d && c2 == g.d[b.k];
        boolean bl4 = bl = g.d && c2 == g.e[b.j];
        if (!(bl2 || bl3 || bl)) {
            return;
        }
        int n5 = n4 == 5 ? 0 : (n3 = n4 == 3 || n4 == 4 ? 2 : 1);
        int n6 = n3 == 2 ? (bl2 ? 2 : (bl3 ? 1 : 0)) : (bl2 || !bl3 ? 0 : ((c2.u & 1) != 0 ? 12 : 6));
        String string = zPlayer.namesVisible() ? c2.a : null;
        d d2 = c2.a;
        int n7 = n;
        int n8 = Integer.MAX_VALUE;
        for (int j = 0; j < PARTS.length; ++j) {
            int n9;
            int n10 = PARTS[j];
            int n11 = d2.zzHudFrame(n10);
            int n12 = d2.zzHudAtlas(n11);
            byte[] byArray = d2.a[n10];
            int n13 = byArray[n12 + 2] & 0xFF;
            int n14 = byArray[n12 + 3] & 0xFF;
            if (n13 == 0 || n14 == 0 || (n9 = n2 + d2.zzHudY(n10)) >= n8) continue;
            n8 = n9;
            int n15 = (d2.zzHudTransform(n11, true) & 4) != 0 ? n14 : n13;
            n7 = n + d2.zzHudX(n10) + (n15 >> 1);
        }
        if (n8 == Integer.MAX_VALUE) {
            n8 = n2 - 36;
        }
        if (zCamera.active) {
            if (count < 8) {
                zHudPort.xs[zHudPort.count] = zCamera.mapX(n7, zCamera.vw);
                zHudPort.ys[zHudPort.count] = zCamera.mapY(n8, zCamera.vh);
                zHudPort.names[zHudPort.count] = string;
                zHudPort.kinds[zHudPort.count] = n3;
                zHudPort.rows[zHudPort.count++] = n6;
            }
        } else {
            zHudPort.head(b.zzCameraGraphics(), n7, n8, string, n3, n6);
        }
    }

    private static Image label(int n, int n2) {
        int n3;
        Image image;
        int n4 = b.zzPlayerSize();
        if (n4 < 0 || n4 > 4) {
            n4 = 0;
        }
        if ((image = labels[n3 = n * 10 + n4 * 2 + n2 - 1]) == null) {
            zHudPort.labels[n3] = image = FontStyles.render(n2 == 1 ? "P1" : "P2", n, n4, n2);
        }
        return image;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static void head(Graphics graphics, int n, int n2, String string, int n3, int n4) {
        int n5 = n2 - 2;
        int n6 = 0;
        int n7 = FontStyles.style();
        boolean bl = zArrow.centered;
        zArrow.centered = true;
        try {
            Image image;
            if (n3 == 1 && n7 != 0) {
                image = zHudPort.label(n7, n4 == 6 ? 2 : 1);
                n6 = image.getHeight();
                graphics.drawImage(image, n - (image.getWidth() >> 1), n5 - n6, 20);
            } else if (n3 == 1 && g.d != null) {
                zPlayer.region(graphics, g.d, 0, n4, 10, 6, 0, n, n5, 33);
                n6 = zPlayer.dimension(6);
            } else if (n3 == 2) {
                Image image2 = image = n4 == 2 ? zArrow.controlledSprite() : zArrow.sprite();
                if (image != null) {
                    zPlayer.region(graphics, image, 0, n4 == 1 ? 6 : 0, 10, 6, 0, n, n5, 33);
                    n6 = zPlayer.dimension(6);
                }
            }
            if (string != null && string.length() != 0) {
                int n8 = n5 - (n6 == 0 ? 0 : n6 + 2);
                if (n7 == 0) {
                    zCamera.smallName(graphics, string, n, n8, 33);
                } else {
                    if ((string = string.trim()).length() == 0) {
                        return;
                    }
                    if (string.length() > 48) {
                        string = string.substring(0, 48);
                    }
                    Image image3 = zHudPort.headName(string, n7, b.zzPlayerSize());
                    graphics.drawImage(image3, n - (image3.getWidth() >> 1), n8 - image3.getHeight(), 20);
                }
            }
        }
        finally {
            zArrow.centered = bl;
        }
    }

    static void corner(Graphics graphics, Image image, int n, int n2, int n3) {
        int n4;
        int n5 = FontStyles.style();
        if (n5 == 0 || image.getWidth() != 240 || image.getHeight() != 22) {
            graphics.drawImage(image, n, n2, n3);
            return;
        }
        if (cornerSource != image) {
            int[] nArray = new int[5280];
            image.getRGB(nArray, 0, 240, 0, 0, 240, 22);
            for (n4 = 7; n4 <= 14; ++n4) {
                for (int j = 0; j < 15; ++j) {
                    nArray[n4 * 240 + 3 + j] = 0;
                    nArray[n4 * 240 + 222 + j] = 0;
                }
            }
            cornerBlank = Image.createRGBImage((int[])nArray, (int)240, (int)22, (boolean)true);
            cornerSource = image;
        }
        graphics.drawImage(cornerBlank, n, n2, n3);
        for (int j = 0; j < 2; ++j) {
            n4 = n5 * 2 + j;
            Image image2 = badges[n4];
            if (image2 == null) {
                String string = j == 0 ? "P1" : "P2";
                image2 = FontStyles.render(string, n5, 1, j + 1);
                if (image2.getWidth() > 15 || image2.getHeight() > 10) {
                    image2 = FontStyles.render(string, n5, 0, j + 1);
                }
                zHudPort.badges[n4] = image2;
            }
            graphics.drawImage(image2, n + (j == 0 ? 10 : 229) - (image2.getWidth() >> 1), n2 + 11 - (image2.getHeight() >> 1), 20);
        }
    }

    private static boolean styledEdge(Graphics graphics, int n, int n2, int n3, int n4, int n5) {
        if (FontStyles.style() == 0 || !zPlayer.visible() || zArrow.enabled()) {
            return false;
        }
        if (n2 == 5) {
            n3 = 0;
            n5 = 6;
        } else if (n2 == 6) {
            n3 = 240;
            n5 = 10;
        }
        int n6 = n == 0 ? 1 : 2;
        FontStyles.draw(graphics, n6 == 1 ? "P1" : "P2", n3, n4, n5, n6);
        return true;
    }

    static void edgeWorld(Graphics graphics, Image image, int n, int n2, int n3, int n4, int n5, int n6, int n7, int n8) {
        if ((!zCamera.active || graphics != b.zzCameraGraphics()) && zHudPort.styledEdge(graphics, n2, n5, n6, n7, n8)) {
            return;
        }
        zCamera.playerMarker(graphics, image, n, n2, n3, n4, n5, n6, n7, n8);
    }

    static void edgeReplay(Graphics graphics, Image image, int n, int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9) {
        if (n9 == 4 && zHudPort.styledEdge(graphics, n2, n5, n6, n7, n8)) {
            return;
        }
        zPlayer.region(graphics, image, n, n2, n3, n4, n5, n6, n7, n8);
    }

    static {
        nameKeys = new String[24];
        nameImages = new Image[24];
        nameStyles = new int[24];
    }
}


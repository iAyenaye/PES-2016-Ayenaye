/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 */
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class zPassTarget {
    private zPassTarget() {
    }

    public static void draw(Object object, Object object2, Object object3, Object object4, boolean bl, boolean bl2, Graphics graphics, Image image, int n, int n2) {
        if (!zPlayer.visible() || !bl2 || object == null || object != object2) {
            return;
        }
        if (bl && object == object3 || object == object4) {
            return;
        }
        if (graphics == null || image == null) {
            return;
        }
        zCamera.playerMarker(graphics, image, 0, 0, 10, 6, 0, n, n2 - 36, 17);
    }
}


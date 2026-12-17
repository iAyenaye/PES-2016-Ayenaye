/*
 * Decompiled with CFR 0.152.
 */
public final class zEdgeTarget {
    private zEdgeTarget() {
    }

    public static int row(Object object, Object object2, Object object3, Object object4, boolean bl, boolean bl2, int n) {
        if (object == null || !zPlayer.visible()) {
            return -1;
        }
        if (bl && object == object2) {
            return 0;
        }
        if (bl2 && object == object4) {
            return (n & 1) == 0 ? 6 : 12;
        }
        if (bl2 && object == object3) {
            return 0;
        }
        return -1;
    }
}


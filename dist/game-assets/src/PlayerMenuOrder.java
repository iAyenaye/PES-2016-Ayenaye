/*
 * Decompiled with CFR 0.152.
 */
public final class PlayerMenuOrder {
    private static final int[] LEGACY;
    private static final int[] MENU;

    static {
        int[] nArray = new int[6];
        nArray[0] = 2;
        nArray[2] = 4;
        nArray[3] = 3;
        nArray[4] = 1;
        nArray[5] = 5;
        LEGACY = nArray;
        int[] nArray2 = new int[6];
        nArray2[0] = 1;
        nArray2[1] = 4;
        nArray2[3] = 3;
        nArray2[4] = 2;
        nArray2[5] = 5;
        MENU = nArray2;
    }

    public static int fromMenu(int n) {
        return n >= 0 && n < 6 ? LEGACY[n] : 0;
    }

    public static int toMenu(int n) {
        return n >= 0 && n < 6 ? MENU[n] : 1;
    }

    public static void receiverName(Object object, Object object2, Object object3, Object object4, boolean bl, boolean bl2, String string, int n, int n2) {
        if (!(b.zzPlayerMode() != 0 || !bl2 || object == null || object != object2 || bl && object == object3 || bl2 && object == object4 || string == null || string.length() == 0)) {
            zCamera.playerName(string, n + 36, n2 - 50, 8);
        }
    }
}


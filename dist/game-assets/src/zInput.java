/*
 * Decompiled with CFR 0.152.
 */
public final class zInput {
    private static final int MARK = 0x400000;
    private static final int ENABLED = 0x800000;
    private static final int KEYS = 0x3FFFFF;
    private static final int[] modes = new int[]{1, 1};

    private zInput() {
    }

    public static int localMode() {
        return b.zzSprintLocal() == 0 ? 0 : 1;
    }

    public static void encode(byte[] byArray) {
        if (byArray.length == 3) {
            byArray[2] = (byte)(byArray[2] & 0x3F | 0x40 | zInput.localMode() << 7);
        }
    }

    public static int decode(int n, int n2) {
        zInput.modes[n2] = (n & 0x400000) == 0 ? zInput.localMode() : (n & 0x800000) >>> 23;
        return n & 0x3FFFFF;
    }

    public static int sprintMask(int n) {
        return modes[n] << 17;
    }

    public static int goalkeeperMask(int n) {
        return 1 - modes[n] << 17;
    }
}


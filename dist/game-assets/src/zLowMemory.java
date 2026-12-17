/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.rms.RecordStore
 */
import javax.microedition.rms.RecordStore;

public final class zLowMemory {
    private static int[] values;
    private static int saved;

    static {
        saved = -1;
    }

    public static int[] state(int[] nArray) {
        if (nArray.length != 46) {
            throw new IllegalArgumentException("low memory state");
        }
        int[] nArray2 = new int[48];
        System.arraycopy(nArray, 0, nArray2, 0, nArray.length);
        nArray2[46] = 0;
        nArray2[47] = 2;
        values = nArray2;
        return nArray2;
    }

    public static short[] table(short[] sArray) {
        if (sArray.length == 378 && sArray[162] == 250) {
            short[] sArray2 = new short[381];
            System.arraycopy(sArray, 0, sArray2, 0, sArray.length);
            sArray2[378] = 490;
            sArray2[379] = 261;
            sArray2[380] = 737;
            return sArray2;
        }
        throw new IllegalArgumentException("low memory table");
    }

    public static short[][] menus(short[][] sArray) {
        return sArray;
    }

    public static String[] labels(String[] stringArray) {
        if (stringArray != null && stringArray.length == 490) {
            String[] stringArray2 = new String[491];
            System.arraycopy(stringArray, 0, stringArray2, 0, stringArray.length);
            stringArray2[490] = "LOW MEMORY";
            return stringArray2;
        }
        return stringArray;
    }

    public static boolean enabled() {
        return values != null && values[46] == 1;
    }

    public static void load() {
        if (values != null) {
            zLowMemory.values[46] = 0;
        }
        saved = 0;
    }

    public static void save() {
        if (values != null && saved != values[46]) {
            RecordStore recordStore = null;
            try {
                try {
                    recordStore = RecordStore.openRecordStore((String)"pes2016_low_memory", (boolean)true);
                    byte[] byArray = new byte[]{(byte)values[46]};
                    if (recordStore.getNumRecords() > 0) {
                        recordStore.setRecord(1, byArray, 0, 1);
                    } else {
                        recordStore.addRecord(byArray, 0, 1);
                    }
                    saved = values[46];
                }
                catch (Exception exception) {}
            }
            catch (Throwable throwable) {
                if (recordStore != null) {
                    try {
                        recordStore.closeRecordStore();
                    }
                    catch (Exception exception) {}
                }
                throw throwable;
            }
            if (recordStore != null) {
                try {
                    recordStore.closeRecordStore();
                }
                catch (Exception exception) {}
            }
        }
    }
}


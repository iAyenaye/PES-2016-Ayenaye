/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.rms.RecordStore
 */
import javax.microedition.rms.RecordStore;

public final class zSprint {
    private static final String STORE = "pes2016_sprint";

    public static int load() {
        RecordStore recordStore = null;
        int n = 1;
        try {
            recordStore = RecordStore.openRecordStore((String)STORE, (boolean)true);
            if (recordStore.getNumRecords() > 0) {
                byte[] byArray = new byte[1];
                recordStore.getRecord(1, byArray, 0);
                n = byArray[0] == 0 ? 0 : 1;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (recordStore != null) {
            try {
                recordStore.closeRecordStore();
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        return n;
    }

    public static void save(int n) {
        RecordStore recordStore = null;
        try {
            recordStore = RecordStore.openRecordStore((String)STORE, (boolean)true);
            byte[] byArray = new byte[]{(byte)(n != 0 ? 1 : 0)};
            if (recordStore.getNumRecords() > 0) {
                recordStore.setRecord(1, byArray, 0, 1);
            } else {
                recordStore.addRecord(byArray, 0, 1);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (recordStore != null) {
            try {
                recordStore.closeRecordStore();
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }
}


/*
 * Decompiled with CFR 0.152.
 */
/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class zLocal {
    static boolean lan;

    static boolean a(String string, int n, boolean bl) {
        int n2 = b.zzSel();
        if (n2 >= 117 && n2 <= 119) {
            lan = true;
            return zLan.start(string, n2 - 117);
        }
        lan = false;
        return f.a(string, n, bl);
    }

    static int a() {
        return lan ? zLan.status() : f.a();
    }

    static boolean a(int n) {
        return lan ? zLan.select(n) : f.a(n);
    }

    static boolean a(byte[] byArray) {
        return lan ? zLan.send(byArray) : f.a(byArray);
    }

    static boolean b(byte[] byArray) {
        return lan ? zLan.recv(byArray) : f.b(byArray);
    }

    static boolean a() {
        return lan ? zLan.ready() : f.a();
    }

    static void a() {
        if (lan) {
            zLan.close();
        } else {
            f.a();
        }
    }

    static Object sess() {
        return lan ? zLan.self : f.a;
    }

    static String[] names() {
        if (lan) {
            return zLan.names();
        }
        f f2 = f.a;
        return f2 == null ? null : f2.a;
    }

    static int sprintMode() {
        return lan ? zLan.sprintMode() : (b.zzSprintLocal() == 0 ? 0 : 1);
    }

    static short[] ext(short[] sArray) {
        if (sArray == null || sArray.length != 351) {
            return sArray;
        }
        short[] sArray2 = new short[sArray.length + 9];
        System.arraycopy(sArray, 0, sArray2, 0, sArray.length);
        int n = sArray.length;
        for (int j = 0; j < 3; ++j) {
            sArray2[n++] = (short)(458 + j);
            sArray2[n++] = -1;
            sArray2[n++] = 1088;
        }
        return sArray2;
    }

    static short[][] extMenu(short[][] sArray) {
        if (sArray != null && sArray.length > 49 && sArray[49] != null && sArray[49].length == 3 && sArray[49][0] == 86) {
            short[] sArray2 = new short[]{121, 117, 118, 119, 86, 87, 88};
            sArray[49] = sArray2;
        }
        return sArray;
    }
}


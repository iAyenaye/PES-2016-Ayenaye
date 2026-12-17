/*
 * Decompiled with CFR 0.152.
 */
/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class zDsp {
    static boolean lan;
    private static boolean online;

    static boolean a(String string, int n, boolean bl) {
        boolean bl2 = online = b.zzSel() == 121;
        if (online) {
            lan = false;
            return zOnline.start(string);
        }
        int n2 = b.zzSel();
        lan = n2 >= 117 && n2 <= 119;
        return zLocal.a(string, n, bl);
    }

    static int a() {
        return online ? zOnline.status() : zLocal.a();
    }

    static boolean a(int n) {
        return online ? true : zLocal.a(n);
    }

    static boolean a(byte[] byArray) {
        zInput.encode(byArray);
        return online ? zOnline.send(byArray) : zLocal.a(byArray);
    }

    static boolean b(byte[] byArray) {
        return online ? zOnline.recv(byArray) : zLocal.b(byArray);
    }

    static boolean a() {
        return online ? zOnline.ready() : zLocal.a();
    }

    static void a() {
        if (online) {
            zOnline.close();
        } else {
            zLocal.a();
        }
    }

    static Object sess() {
        return online ? zOnline.self : zLocal.sess();
    }

    static String[] names() {
        return online ? null : zLocal.names();
    }

    static int sprintMode() {
        return zInput.localMode();
    }

    static short[] ext(short[] sArray) {
        return zLocal.ext(sArray);
    }

    static short[][] extMenu(short[][] sArray) {
        return zLocal.extMenu(sArray);
    }
}


/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.io.Connection
 *  javax.microedition.io.StreamConnection
 */
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Vector;
import javax.microedition.io.Connection;
import javax.microedition.io.StreamConnection;

public final class zOnline
extends Thread {
    static volatile zOnline self;
    private static final String ADDRESS = "88988m63.free.tryportwarp.cc:17019";
    private final String uuid;
    private final int localSprint;
    private volatile int state = 1;
    private volatile int sprint;
    private volatile boolean stopped;
    private StreamConnection connection;
    private InputStream input;
    private OutputStream output;
    private final Vector packets = new Vector();
    private static final int MAX_QUEUED = 32;

    private zOnline(String string) {
        this.uuid = string;
        this.sprint = this.localSprint = b.zzSprintLocal() == 0 ? 0 : 1;
    }

    static synchronized boolean start(String string) {
        zOnline zOnline2;
        if (self != null || string == null || string.length() > 128) {
            return true;
        }
        self = zOnline2 = new zOnline(string);
        zOnline2.start();
        return false;
    }

    static int status() {
        zOnline zOnline2 = self;
        return zOnline2 == null ? 0 : zOnline2.state;
    }

    static int sprintMode() {
        return zInput.localMode();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    static boolean ready() {
        zOnline zOnline2 = self;
        if (zOnline2 == null) {
            return false;
        }
        zOnline zOnline3 = zOnline2;
        synchronized (zOnline3) {
            return zOnline2.stopped || zOnline2.packets.size() != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    static boolean send(byte[] byArray) {
        OutputStream outputStream;
        zOnline zOnline2 = self;
        if (zOnline2 == null || byArray == null || byArray.length > 255) {
            return true;
        }
        Object object = zOnline2;
        synchronized (object) {
            block11: {
                if (!zOnline2.stopped && (zOnline2.state == 6 || zOnline2.state == 8)) break block11;
                return true;
            }
            outputStream = zOnline2.output;
        }
        if (outputStream == null) {
            return true;
        }
        try {
            object = outputStream;
            synchronized (object) {
                zOnline.writeFrame(outputStream, byArray);
            }
            return false;
        }
        catch (IOException iOException) {
            zOnline2.shutdown();
            return true;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static boolean recv(byte[] byArray) {
        zOnline zOnline2 = self;
        if (zOnline2 == null || byArray == null) {
            return true;
        }
        zOnline zOnline3 = zOnline2;
        synchronized (zOnline3) {
            long l = System.currentTimeMillis() + 30000L;
            while (true) {
                if (zOnline2.packets.size() != 0 || zOnline2.stopped) {
                    if (zOnline2.packets.size() != 0) break;
                    return true;
                }
                long l2 = l - System.currentTimeMillis();
                if (l2 <= 0L) {
                    return true;
                }
                try {
                    zOnline2.wait(l2);
                }
                catch (InterruptedException interruptedException) {
                    return true;
                }
            }
            byte[] byArray2 = (byte[])zOnline2.packets.elementAt(0);
            zOnline2.packets.removeElementAt(0);
            zOnline2.notifyAll();
            if (byArray2.length != byArray.length) {
                return true;
            }
            System.arraycopy(byArray2, 0, byArray, 0, byArray2.length);
            return false;
        }
    }

    static synchronized void close() {
        zOnline zOnline2 = self;
        self = null;
        if (zOnline2 != null) {
            zOnline2.shutdown();
        }
    }

    /*
     * Exception decompiling
     */
    public void run() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 21[MONITOR]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void shutdown() {
        OutputStream outputStream;
        InputStream inputStream;
        StreamConnection streamConnection;
        zOnline zOnline2 = this;
        synchronized (zOnline2) {
            this.stopped = true;
            this.state = 0;
            streamConnection = this.connection;
            this.connection = null;
            inputStream = this.input;
            this.input = null;
            outputStream = this.output;
            this.output = null;
            this.notifyAll();
        }
        zOnline.closeConnection((Connection)streamConnection);
        try {
            if (inputStream != null) {
                inputStream.close();
            }
        }
        catch (IOException iOException) {}
        try {
            if (outputStream != null) {
                outputStream.close();
            }
        }
        catch (IOException iOException) {}
    }

    private static void closeConnection(Connection connection) {
        try {
            if (connection != null) {
                connection.close();
            }
        }
        catch (IOException iOException) {}
    }

    private static void writeFrame(OutputStream outputStream, byte[] byArray) throws IOException {
        byte[] byArray2 = new byte[byArray.length + 1];
        byArray2[0] = (byte)byArray.length;
        System.arraycopy(byArray, 0, byArray2, 1, byArray.length);
        outputStream.write(byArray2);
        outputStream.flush();
    }

    private static byte[] readFrame(InputStream inputStream) throws IOException {
        int n = inputStream.read();
        if (n < 0) {
            throw new IOException("Disconnected");
        }
        byte[] byArray = new byte[n];
        int n2 = 0;
        while (n2 < n) {
            int n3 = inputStream.read(byArray, n2, n - n2);
            if (n3 < 0) {
                throw new IOException("Truncated frame");
            }
            if (n3 == 0) continue;
            n2 += n3;
        }
        return byArray;
    }
}


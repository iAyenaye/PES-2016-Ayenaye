/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.io.Connection
 *  javax.microedition.io.Connector
 *  javax.microedition.io.ServerSocketConnection
 *  javax.microedition.io.SocketConnection
 *  javax.microedition.io.StreamConnection
 */
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Vector;
import javax.microedition.io.Connection;
import javax.microedition.io.Connector;
import javax.microedition.io.ServerSocketConnection;
import javax.microedition.io.SocketConnection;
import javax.microedition.io.StreamConnection;

public final class zLan
extends Thread {
    static zLan self;
    String[] names;
    private static final int DEFAULT_PORT = 5555;
    private static final long RECV_TIMEOUT = 10000L;
    private static final int HELLO_MAGIC_0 = 80;
    private static final int HELLO_MAGIC_1 = 49;
    private static final int HELLO_MAGIC_2 = 54;
    private static final int HELLO_MAGIC_3 = 83;
    private static final int PROTOCOL = 2;
    private final String uuid;
    private final int role;
    private volatile int state;
    private volatile int sel;
    private volatile int sessionSprintMode;
    private Vector hostList;
    private int port;
    private ServerSocketConnection server;
    private StreamConnection conn;
    private InputStream in;
    private OutputStream out;
    private final byte[] rbuf;
    private int rlen;

    private zLan(String string, int n) {
        this.uuid = string;
        this.role = n;
        this.state = 1;
        this.sel = 0;
        this.sessionSprintMode = -1;
        this.rbuf = new byte[255];
        this.rlen = 0;
        this.port = 5555;
    }

    static boolean start(String string, int n) {
        zLan zLan2;
        if (self != null || string == null || n < 0 || n > 2) {
            return true;
        }
        self = zLan2 = new zLan(string, n);
        zLan2.start();
        return false;
    }

    static int status() {
        zLan zLan2 = self;
        return zLan2 == null ? 0 : zLan2.state;
    }

    static int sprintMode() {
        return zInput.localMode();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    static boolean select(int n) {
        zLan zLan2 = self;
        if (zLan2 == null || zLan2.state != 7) {
            return true;
        }
        zLan zLan3 = zLan2;
        synchronized (zLan3) {
            zLan2.sel = zLan2.hostList != null && n >= 0 && n < zLan2.hostList.size() ? n : 0;
            zLan2.state = 1;
            zLan2.notifyAll();
        }
        return false;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    static boolean send(byte[] byArray) {
        zLan zLan2 = self;
        if (byArray == null || zLan2 == null) {
            return true;
        }
        OutputStream outputStream = zLan2.out;
        if (outputStream == null || byArray.length > 255) {
            return true;
        }
        try {
            byte[] byArray2 = new byte[byArray.length + 1];
            byArray2[0] = (byte)byArray.length;
            System.arraycopy(byArray, 0, byArray2, 1, byArray.length);
            OutputStream outputStream2 = outputStream;
            synchronized (outputStream2) {
                outputStream.write(byArray2, 0, byArray2.length);
                outputStream.flush();
            }
            return false;
        }
        catch (Throwable throwable) {
            return true;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    static boolean recv(byte[] byArray) {
        zLan zLan2 = self;
        if (byArray == null || zLan2 == null || zLan2.in == null) {
            return true;
        }
        zLan zLan3 = zLan2;
        synchronized (zLan3) {
            long l = System.currentTimeMillis() + 10000L;
            while (zLan2.rlen == 0) {
                long l2 = l - System.currentTimeMillis();
                if (l2 <= 0L || self != zLan2) {
                    return true;
                }
                try {
                    zLan2.wait(l2);
                }
                catch (InterruptedException interruptedException) {}
            }
            if (zLan2.rlen < 0) {
                return true;
            }
            int n = zLan2.rlen;
            if (n > byArray.length) {
                n = byArray.length;
            }
            System.arraycopy(zLan2.rbuf, 0, byArray, 0, n);
            zLan2.rlen = 0;
            zLan2.notifyAll();
            return false;
        }
    }

    static boolean ready() {
        zLan zLan2 = self;
        return zLan2 != null && zLan2.rlen != 0;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    static void close() {
        zLan zLan2 = self;
        if (zLan2 == null) {
            return;
        }
        self = null;
        zLan2.closeAll();
        zLan zLan3 = zLan2;
        synchronized (zLan3) {
            zLan2.notifyAll();
        }
    }

    static String[] names() {
        zLan zLan2 = self;
        return zLan2 == null ? null : zLan2.names;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void run() {
        boolean bl;
        boolean bl2 = bl = this.role == 0 ? this.hostGame() : this.joinGame();
        if (!bl) {
            while (self == this && !this.receiveOne()) {
            }
        }
        if (self == this) {
            this.state = 0;
        }
        zLan zLan2 = this;
        synchronized (zLan2) {
            if (this.rlen == 0) {
                this.rlen = -1;
            }
            this.notifyAll();
        }
    }

    private boolean hostGame() {
        this.state = 2;
        try {
            this.loadConfig();
            this.server = (ServerSocketConnection)Connector.open((String)this.url("", null));
            while (self == this) {
                StreamConnection streamConnection = this.server.acceptAndOpen();
                InputStream inputStream = null;
                OutputStream outputStream = null;
                try {
                    zLan.nodelay(streamConnection);
                    inputStream = streamConnection.openInputStream();
                    outputStream = streamConnection.openOutputStream();
                    byte[] byArray = zLan.readFrame(inputStream);
                    if (this.validHello(byArray)) {
                        this.sessionSprintMode = b.zzSprintLocal() == 0 ? 0 : 1;
                        byte[] byArray2 = new byte[]{1, (byte)this.sessionSprintMode};
                        zLan.writeFrame(outputStream, byArray2);
                        this.conn = streamConnection;
                        this.in = inputStream;
                        this.out = outputStream;
                        zLan.close((Connection)this.server);
                        this.server = null;
                        this.state = 6;
                        return false;
                    }
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
                zLan.close(inputStream);
                zLan.close(outputStream);
                zLan.close((Connection)streamConnection);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return true;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private boolean joinGame() {
        this.loadConfig();
        int n = 0;
        int n2 = this.hostList.size() - 1;
        if (this.role == 2) {
            String[] stringArray = new String[this.hostList.size()];
            for (int j = 0; j < stringArray.length; ++j) {
                stringArray[j] = (String)this.hostList.elementAt(j);
            }
            this.names = stringArray;
            zLan zLan2 = this;
            synchronized (zLan2) {
                this.state = 7;
                while (this.state == 7 && self == this) {
                    try {
                        this.wait(1000L);
                    }
                    catch (InterruptedException interruptedException) {}
                }
            }
            if (self != this) {
                return true;
            }
            n = this.sel;
            n2 = this.sel;
        }
        this.state = 5;
        for (int j = n; j <= n2 && self == this; ++j) {
            if (!this.connect((String)this.hostList.elementAt(j))) continue;
            return false;
        }
        return true;
    }

    private boolean connect(String string) {
        StreamConnection streamConnection = null;
        InputStream inputStream = null;
        OutputStream outputStream = null;
        try {
            streamConnection = (StreamConnection)Connector.open((String)this.url(string, string));
            zLan.nodelay(streamConnection);
            inputStream = streamConnection.openInputStream();
            outputStream = streamConnection.openOutputStream();
            zLan.writeFrame(outputStream, this.helloPacket());
            byte[] byArray = zLan.readFrame(inputStream);
            if (byArray != null && byArray.length == 2 && byArray[0] == 1 && (byArray[1] == 0 || byArray[1] == 1) && self == this) {
                this.sessionSprintMode = byArray[1];
                this.conn = streamConnection;
                this.in = inputStream;
                this.out = outputStream;
                this.state = 8;
                return true;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        zLan.close(inputStream);
        zLan.close(outputStream);
        zLan.close((Connection)streamConnection);
        return false;
    }

    private byte[] helloPacket() {
        byte[] byArray = this.uuid.getBytes();
        byte[] byArray2 = new byte[byArray.length + 6];
        byArray2[0] = 80;
        byArray2[1] = 49;
        byArray2[2] = 54;
        byArray2[3] = 83;
        byArray2[4] = 2;
        byArray2[5] = (byte)(b.zzSprintLocal() != 0 ? 1 : 0);
        System.arraycopy(byArray, 0, byArray2, 6, byArray.length);
        return byArray2;
    }

    private boolean validHello(byte[] byArray) {
        if (byArray == null || byArray.length < 6) {
            return false;
        }
        if ((byArray[0] & 0xFF) != 80 || (byArray[1] & 0xFF) != 49 || (byArray[2] & 0xFF) != 54 || (byArray[3] & 0xFF) != 83 || (byArray[4] & 0xFF) != 2 || byArray[5] != 0 && byArray[5] != 1) {
            return false;
        }
        byte[] byArray2 = this.uuid.getBytes();
        if (byArray.length != byArray2.length + 6) {
            return false;
        }
        for (int j = 0; j < byArray2.length; ++j) {
            if (byArray[j + 6] == byArray2[j]) continue;
            return false;
        }
        return true;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private boolean receiveOne() {
        try {
            int n;
            int n2 = this.in.read();
            if (n2 < 0) {
                return true;
            }
            zLan zLan2 = this;
            synchronized (zLan2) {
                while (this.rlen != 0) {
                    if (self != this) {
                        return true;
                    }
                    try {
                        this.wait(2000L);
                    }
                    catch (InterruptedException interruptedException) {}
                }
            }
            for (int j = 0; j < n2; j += n) {
                n = this.in.read(this.rbuf, j, n2 - j);
                if (n >= 0) continue;
                return true;
            }
            if (n2 > 0) {
                zLan zLan3 = this;
                synchronized (zLan3) {
                    this.rlen = n2;
                    this.notifyAll();
                }
            }
            return false;
        }
        catch (Throwable throwable) {
            return true;
        }
    }

    private String url(String string, String string2) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("socket://");
        stringBuffer.append(string);
        if (string2 == null || string.indexOf(58) < 0) {
            stringBuffer.append(':');
            stringBuffer.append(this.port);
        }
        return stringBuffer.toString();
    }

    private void loadConfig() {
        if (this.hostList != null) {
            this.hostList = zLanEditor.configureHosts(this.hostList);
            this.port = zLanEditor.configurePort(this.port);
            return;
        }
        this.hostList = new Vector();
        InputStream inputStream = null;
        try {
            inputStream = this.getClass().getResourceAsStream("/lan.txt");
            if (inputStream != null) {
                int n;
                StringBuffer stringBuffer = new StringBuffer();
                while ((n = inputStream.read()) != -1) {
                    stringBuffer.append((char)n);
                }
                String string = stringBuffer.toString();
                int n2 = 0;
                for (int j = 0; j <= string.length(); ++j) {
                    if (j != string.length() && string.charAt(j) != '\n' && string.charAt(j) != '\r') continue;
                    String string2 = string.substring(n2, j).trim();
                    n2 = j + 1;
                    if (string2.length() == 0 || string2.charAt(0) == '#') continue;
                    if (string2.startsWith("port=")) {
                        try {
                            this.port = Integer.parseInt(string2.substring(5).trim());
                        }
                        catch (NumberFormatException numberFormatException) {}
                        continue;
                    }
                    if (string2.startsWith("host=")) {
                        this.addHost(string2.substring(5).trim());
                        continue;
                    }
                    if (string2.indexOf(61) >= 0) continue;
                    this.addHost(string2);
                }
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        zLan.close(inputStream);
        if (this.hostList.size() == 0) {
            this.hostList.addElement("127.0.0.1");
        }
        this.hostList = zLanEditor.configureHosts(this.hostList);
        this.port = zLanEditor.configurePort(this.port);
    }

    private void addHost(String string) {
        if (string != null && string.length() > 0) {
            this.hostList.addElement(string);
        }
    }

    private static void nodelay(StreamConnection streamConnection) {
        try {
            ((SocketConnection)streamConnection).setSocketOption((byte)0, 0);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void writeFrame(OutputStream outputStream, byte[] byArray) throws IOException {
        byte[] byArray2 = new byte[byArray.length + 1];
        byArray2[0] = (byte)byArray.length;
        System.arraycopy(byArray, 0, byArray2, 1, byArray.length);
        outputStream.write(byArray2, 0, byArray2.length);
        outputStream.flush();
    }

    private static byte[] readFrame(InputStream inputStream) throws IOException {
        int n;
        int n2 = inputStream.read();
        if (n2 < 0) {
            return null;
        }
        byte[] byArray = new byte[n2];
        for (int j = 0; j < n2; j += n) {
            n = inputStream.read(byArray, j, n2 - j);
            if (n >= 0) continue;
            return null;
        }
        return byArray;
    }

    private static void close(Connection connection) {
        if (connection != null) {
            try {
                connection.close();
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }

    private static void close(InputStream inputStream) {
        if (inputStream != null) {
            try {
                inputStream.close();
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }

    private static void close(OutputStream outputStream) {
        if (outputStream != null) {
            try {
                outputStream.close();
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }

    private void closeAll() {
        zLan.close(this.in);
        zLan.close(this.out);
        zLan.close((Connection)this.conn);
        zLan.close((Connection)this.server);
        this.in = null;
        this.out = null;
        this.conn = null;
        this.server = null;
    }
}


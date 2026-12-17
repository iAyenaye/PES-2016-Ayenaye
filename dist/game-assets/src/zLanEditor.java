/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Alert
 *  javax.microedition.lcdui.AlertType
 *  javax.microedition.lcdui.Canvas
 *  javax.microedition.lcdui.Command
 *  javax.microedition.lcdui.CommandListener
 *  javax.microedition.lcdui.Display
 *  javax.microedition.lcdui.Displayable
 *  javax.microedition.lcdui.Form
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Item
 *  javax.microedition.lcdui.StringItem
 *  javax.microedition.lcdui.TextField
 *  javax.microedition.rms.RecordStore
 */
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Vector;
import javax.microedition.lcdui.Alert;
import javax.microedition.lcdui.AlertType;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Item;
import javax.microedition.lcdui.StringItem;
import javax.microedition.lcdui.TextField;
import javax.microedition.rms.RecordStore;

public final class zLanEditor
implements CommandListener {
    private static final String STORE = "PES_LAN_EDITOR_V1";
    private static boolean loaded;
    private static boolean active;
    private static String defaultHost;
    private static String host;
    private static int defaultPort;
    private static int port;
    private static zLanEditor opened;
    private final Canvas caller;
    private final Display display;
    private final Form form;
    private final TextField address;
    private final TextField portField;
    private final StringItem message;
    private final Command save = new Command("Save", 4, 1);
    private final Command cancel = new Command("Cancel", 2, 2);
    private final Command defaults = new Command("Defaults", 1, 3);

    private zLanEditor(Canvas canvas) {
        zLanEditor.load();
        this.caller = canvas;
        this.display = b.zzLanDisplay();
        this.form = new Form("LAN / VPN Setup");
        this.form.append((Item)new StringItem("Controls", "Press * on any LAN option to edit. Scroll down for help. Save, then use 5/Confirm on the menu to continue. Save does not connect."));
        this.form.append((Item)new StringItem("Build defaults", defaultHost + " : " + defaultPort));
        this.address = new TextField("Host IP (JOIN only)", host, 253, 0);
        this.portField = new TextField("TCP port (both players)", String.valueOf(port), 5, 2);
        this.form.append((Item)this.address);
        this.form.append((Item)this.portField);
        this.form.append((Item)new StringItem("Options & connection help", "LAN HOST: Start a game and wait for the other player. Only the TCP port is used; the Host IP box is ignored.\n\nJOIN AUTOMATIC: Try the saved host address(es). This does not search the Wi-Fi network.\n\nJOIN MANUAL: Choose a saved host address, then connect. After saving here, both JOIN options use the one IP you entered.\n\nLOCAL LAN: Connect both devices to the same Wi-Fi/router. The joining player enters the host's local IPv4 address, for example 192.168.1.10.\n\nZEROTIER: Both players join the same ZeroTier network and must be authorized. The joining player enters the host's ZeroTier IPv4 address.\n\nRADMIN VPN: Both players join the same Radmin VPN network on Windows PCs. The joining player enters the host PC's Radmin VPN IPv4 address. Use an emulator with network access.\n\nVPN apps run outside this Java game on supported devices, not inside it.\n\nBOTH PLAYERS: Use the same TCP port (normally 5555). Start HOST before JOIN. Allow the game/emulator through the host firewall. Enter the host's IP, not your own; 127.0.0.1 only reaches the same device."));
        this.message = new StringItem("", "Save keeps your IP and port. Cancel keeps the old settings. Defaults fills the original values; press Save to apply.");
        this.form.append((Item)this.message);
        this.form.addCommand(this.save);
        this.form.addCommand(this.cancel);
        this.form.addCommand(this.defaults);
        this.form.setCommandListener((CommandListener)this);
    }

    public static boolean openIfLan(int n, Canvas canvas) {
        if (opened != null) {
            return true;
        }
        if (n != 42 || !b.zzLanEditable()) {
            return false;
        }
        zLanEditor zLanEditor2 = new zLanEditor(canvas);
        zLanEditor.clearKeys();
        opened = zLanEditor2;
        zLanEditor2.display.setCurrent((Displayable)zLanEditor2.form);
        return true;
    }

    private static void clearKeys() {
        b.zzLanReset();
        int[] nArray = b.zzLanKeys();
        for (int j = 0; j < nArray.length; ++j) {
            nArray[j] = 0;
        }
    }

    public void commandAction(Command command, Displayable displayable) {
        if (displayable != this.form) {
            return;
        }
        if (command == this.cancel) {
            this.finish(true);
        } else if (command == this.defaults) {
            this.address.setString(defaultHost);
            this.portField.setString(String.valueOf(defaultPort));
            this.message.setText("Defaults filled. Save to apply, or Cancel to keep your previous settings.");
        } else if (command == this.save) {
            int n;
            String string = this.address.getString().trim();
            try {
                n = zLanEditor.parsePort(this.portField.getString());
                zLanEditor.validateHost(string);
            }
            catch (IllegalArgumentException illegalArgumentException) {
                this.message.setText(illegalArgumentException.getMessage());
                return;
            }
            boolean bl = zLanEditor.saveSettings(string, n);
            this.finish(bl);
        }
    }

    private void finish(boolean bl) {
        zLanEditor.clearKeys();
        opened = null;
        if (bl) {
            this.display.setCurrent((Displayable)this.caller);
        } else {
            Alert alert = new Alert("LAN settings", "Applied for this session, but device storage was unavailable. You may need to enter the settings again after restarting.", null, AlertType.WARNING);
            alert.setTimeout(-2);
            this.display.setCurrent(alert, (Displayable)this.caller);
        }
        this.caller.repaint();
    }

    public static synchronized Vector configureHosts(Vector vector) {
        zLanEditor.load();
        if (!active) {
            return vector;
        }
        Vector<String> vector2 = new Vector<String>();
        vector2.addElement(host);
        return vector2;
    }

    public static synchronized int configurePort(int n) {
        zLanEditor.load();
        return active ? port : n;
    }

    static int parsePort(String string) {
        if (string == null || string.length() == 0 || string.length() > 5) {
            throw new IllegalArgumentException("Enter a TCP port from 1 to 65535.");
        }
        int n = 0;
        for (int j = 0; j < string.length(); ++j) {
            char c2 = string.charAt(j);
            if (c2 < '0' || c2 > '9') {
                throw new IllegalArgumentException("Port must contain digits only (1-65535).");
            }
            n = n * 10 + c2 - 48;
        }
        if (n < 1 || n > 65535) {
            throw new IllegalArgumentException("Port must be from 1 to 65535.");
        }
        return n;
    }

    static void validateHost(String string) {
        int n;
        int n2;
        if (string == null || string.length() == 0 || string.length() > 253) {
            throw new IllegalArgumentException("Enter the host's IPv4 address or hostname.");
        }
        boolean bl = true;
        for (n2 = 0; n2 < string.length(); ++n2) {
            n = string.charAt(n2);
            if (n >= 48 && n <= 57 || n == 46) continue;
            bl = false;
        }
        if (bl) {
            n2 = 0;
            n = 0;
            for (int j = 0; j <= string.length(); ++j) {
                if (j != string.length() && string.charAt(j) != '.') continue;
                if (j == n || j - n > 3) {
                    throw new IllegalArgumentException("IPv4 must have four numbers, each from 0 to 255.");
                }
                int n3 = Integer.parseInt(string.substring(n, j));
                if (n3 > 255) {
                    throw new IllegalArgumentException("IPv4 numbers must be from 0 to 255.");
                }
                ++n2;
                n = j + 1;
            }
            if (n2 != 4) {
                throw new IllegalArgumentException("IPv4 must have four numbers, for example 10.147.17.20.");
            }
        } else {
            n2 = 0;
            for (n = 0; n <= string.length(); ++n) {
                if (n == string.length() || string.charAt(n) == '.') {
                    if (n == n2 || n - n2 > 63 || string.charAt(n2) == '-' || string.charAt(n - 1) == '-') {
                        throw new IllegalArgumentException("Enter an IPv4 address or valid hostname, without a URL or port.");
                    }
                    n2 = n + 1;
                    continue;
                }
                char c2 = string.charAt(n);
                if (c2 >= 'a' && c2 <= 'z' || c2 >= 'A' && c2 <= 'Z' || c2 >= '0' && c2 <= '9' || c2 == '-') continue;
                throw new IllegalArgumentException("IP/address only: no spaces, URL prefix, slash, or port. Use the TCP port field.");
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static synchronized void load() {
        int n;
        String string;
        StringBuffer stringBuffer;
        if (loaded) {
            return;
        }
        InputStream inputStream = null;
        try {
            inputStream = Class.forName("zLanEditor").getResourceAsStream("/lan.txt");
            if (inputStream != null) {
                int n2;
                int n3;
                stringBuffer = new StringBuffer();
                while ((n3 = inputStream.read()) != -1) {
                    stringBuffer.append((char)n3);
                }
                string = stringBuffer.toString();
                n = 1;
                int n4 = 0;
                for (n2 = 0; n2 <= string.length(); ++n2) {
                    if (n2 != string.length() && string.charAt(n2) != '\n' && string.charAt(n2) != '\r') continue;
                    String string2 = string.substring(n4, n2).trim();
                    n4 = n2 + 1;
                    if (string2.startsWith("port=")) {
                        defaultPort = zLanEditor.parsePort(string2.substring(5).trim());
                        continue;
                    }
                    if (n == 0 || string2.length() <= 0 || string2.charAt(0) == '#' || !string2.startsWith("host=") && string2.indexOf(61) >= 0) continue;
                    defaultHost = string2.startsWith("host=") ? string2.substring(5).trim() : string2;
                    n = 0;
                }
                n2 = defaultHost.indexOf(58);
                if (n2 >= 0) {
                    defaultPort = zLanEditor.parsePort(defaultHost.substring(n2 + 1));
                    defaultHost = defaultHost.substring(0, n2);
                }
                zLanEditor.validateHost(defaultHost);
            }
        }
        catch (Exception exception) {
            defaultHost = "127.0.0.1";
            defaultPort = 5555;
        }
        finally {
            if (inputStream != null) {
                try {
                    inputStream.close();
                }
                catch (IOException iOException) {}
            }
        }
        host = defaultHost;
        port = defaultPort;
        stringBuffer = null;
        try {
            stringBuffer = RecordStore.openRecordStore((String)STORE, (boolean)false);
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(stringBuffer.getRecord(1)));
            if (dataInputStream.readUnsignedByte() == 1) {
                string = dataInputStream.readUTF();
                n = dataInputStream.readUnsignedShort();
                zLanEditor.validateHost(string);
                zLanEditor.parsePort(String.valueOf(n));
                host = string;
                port = n;
                active = true;
            }
        }
        catch (Exception exception) {
        }
        finally {
            if (stringBuffer != null) {
                try {
                    stringBuffer.closeRecordStore();
                }
                catch (Exception exception) {}
            }
        }
        loaded = true;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    static synchronized boolean saveSettings(String string, int n) {
        zLanEditor.validateHost(string);
        zLanEditor.parsePort(String.valueOf(n));
        zLanEditor.load();
        host = string;
        port = n;
        active = true;
        RecordStore recordStore = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeByte(1);
            dataOutputStream.writeUTF(host);
            dataOutputStream.writeShort(port);
            dataOutputStream.flush();
            byte[] byArray = byteArrayOutputStream.toByteArray();
            recordStore = RecordStore.openRecordStore((String)STORE, (boolean)true);
            if (recordStore.getNumRecords() == 0) {
                recordStore.addRecord(byArray, 0, byArray.length);
            } else {
                recordStore.setRecord(1, byArray, 0, byArray.length);
            }
            boolean bl = true;
            return bl;
        }
        catch (Exception exception) {
            boolean bl = false;
            return bl;
        }
        finally {
            if (recordStore != null) {
                try {
                    recordStore.closeRecordStore();
                }
                catch (Exception exception) {}
            }
        }
    }

    public static void drawHint(Graphics graphics, Canvas canvas) {
        if (opened != null || !b.zzLanEditable()) {
            return;
        }
        int n = graphics.getClipX();
        int n2 = graphics.getClipY();
        int n3 = graphics.getClipWidth();
        int n4 = graphics.getClipHeight();
        graphics.setClip(0, 0, canvas.getWidth(), canvas.getHeight());
        b.zzLanHint();
        graphics.setClip(n, n2, n3, n4);
    }

    static {
        defaultHost = "127.0.0.1";
        host = "127.0.0.1";
        defaultPort = 5555;
        port = 5555;
    }
}


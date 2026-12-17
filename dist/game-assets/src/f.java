/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.bluetooth.BluetoothStateException
 *  javax.bluetooth.DeviceClass
 *  javax.bluetooth.DiscoveryAgent
 *  javax.bluetooth.DiscoveryListener
 *  javax.bluetooth.L2CAPConnection
 *  javax.bluetooth.L2CAPConnectionNotifier
 *  javax.bluetooth.LocalDevice
 *  javax.bluetooth.RemoteDevice
 *  javax.bluetooth.ServiceRecord
 *  javax.bluetooth.UUID
 *  javax.microedition.io.Connector
 */
import java.io.IOException;
import java.util.Vector;
import javax.bluetooth.BluetoothStateException;
import javax.bluetooth.DeviceClass;
import javax.bluetooth.DiscoveryAgent;
import javax.bluetooth.DiscoveryListener;
import javax.bluetooth.L2CAPConnection;
import javax.bluetooth.L2CAPConnectionNotifier;
import javax.bluetooth.LocalDevice;
import javax.bluetooth.RemoteDevice;
import javax.bluetooth.ServiceRecord;
import javax.bluetooth.UUID;
import javax.microedition.io.Connector;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class f
extends Thread
implements DiscoveryListener {
    static f a;
    private final String a;
    private final int a;
    private volatile int b;
    private final boolean a;
    private final int c;
    private DiscoveryAgent a;
    private int d;
    private Vector a;
    String[] a;
    private volatile boolean b;
    private volatile boolean c;
    private Vector b;
    private int e;
    private volatile boolean d;
    private volatile boolean e;
    private L2CAPConnectionNotifier a;
    private L2CAPConnection a;
    private final byte[] a;
    private volatile int f;

    private f(String string, int n, int n2) {
        this.a = string;
        this.a = n;
        this.b = 1;
        this.a = true;
        this.c = n2;
        this.e = -1;
        if (this.a) {
            this.a = new byte[48];
            return;
        }
        this.a = null;
    }

    private final boolean b() {
        try {
            LocalDevice localDevice = LocalDevice.getLocalDevice();
            localDevice.setDiscoverable(10390323);
            this.b = 2;
            this.a = (L2CAPConnectionNotifier)Connector.open((String)("btl2cap://localhost:" + this.a + ";name=KONAMI;master=false;authenticate=false;authorize=false;encrypt=false;ReceiveMTU=" + 48 + ";TransmitMTU=" + 48));
            this.a = this.a.acceptAndOpen();
            this.a.close();
            this.a = null;
            localDevice.setDiscoverable(0);
            this.b = 6;
            return false;
        }
        catch (BluetoothStateException bluetoothStateException) {
            return true;
        }
        catch (SecurityException securityException) {
            return true;
        }
        catch (IOException iOException) {
            return true;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private final boolean c() {
        Object object;
        try {
            object = LocalDevice.getLocalDevice();
            object.setDiscoverable(0);
            this.a = object.getDiscoveryAgent();
            this.d = object.getDeviceClass().getMajorDeviceClass();
            this.a = new Vector();
            this.b = false;
            this.a.startInquiry(10390323, (DiscoveryListener)this);
        }
        catch (BluetoothStateException bluetoothStateException) {
            return true;
        }
        while (!this.b) {
            object = this;
            synchronized (object) {
                try {
                    this.wait();
                }
                catch (InterruptedException interruptedException) {}
            }
        }
        return this.c;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private final boolean a(UUID[] object, RemoteDevice remoteDevice) {
        this.b = new Vector();
        this.d = false;
        try {
            this.e = this.a.searchServices(null, object, remoteDevice, (DiscoveryListener)this);
        }
        catch (BluetoothStateException bluetoothStateException) {
            return true;
        }
        while (!this.d) {
            object = this;
            synchronized (object) {
                try {
                    this.wait();
                }
                catch (InterruptedException interruptedException) {}
            }
        }
        return this.e;
    }

    private final boolean a(ServiceRecord serviceRecord) {
        try {
            this.a = (L2CAPConnection)Connector.open((String)serviceRecord.getConnectionURL(0, false));
            return false;
        }
        catch (SecurityException securityException) {
            return true;
        }
        catch (IOException iOException) {
            return true;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private final boolean d() {
        this.b = 3;
        if (this.c()) {
            return true;
        }
        if (this.a == 2) {
            this.a = new String[this.a.size()];
            int n = this.a.length;
            while (n-- > 0) {
                RemoteDevice remoteDevice = (RemoteDevice)this.a.elementAt(n);
                try {
                    this.a[n] = remoteDevice.getFriendlyName(false);
                }
                catch (IOException iOException) {
                    this.a[n] = remoteDevice.getBluetoothAddress();
                }
            }
            this.b = 7;
            while (this.b != 1) {
                f f2 = this;
                synchronized (f2) {
                    try {
                        this.wait(2000L);
                    }
                    catch (InterruptedException interruptedException) {
                        // empty catch block
                    }
                }
                if (a != null) continue;
                return true;
            }
        }
        UUID[] uUIDArray = new UUID[2];
        UUID[] uUIDArray2 = uUIDArray;
        uUIDArray[0] = new UUID(256L);
        uUIDArray2[1] = new UUID(this.a, false);
        int n = this.a.size();
        while (n-- > 0) {
            this.b = 4;
            if (this.a(uUIDArray2, (RemoteDevice)this.a.elementAt(n))) {
                return true;
            }
            this.b = 5;
            int n2 = this.b.size();
            while (n2-- > 0) {
                if (this.a((ServiceRecord)this.b.elementAt(n2))) continue;
                this.b = 8;
                this.a = null;
                this.a = null;
                this.a = null;
                this.b = null;
                return false;
            }
        }
        return true;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static final boolean a(int n) {
        f f2;
        if (a == null || f.a.b != 7) {
            return true;
        }
        try {
            f2 = (RemoteDevice)f.a.a.elementAt(n);
            f.a.a.removeAllElements();
            f.a.a.addElement(f2);
        }
        catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
            // empty catch block
        }
        f2 = a;
        synchronized (f2) {
            f.a.b = 1;
            a.notify();
        }
        return false;
    }

    public static final boolean a(String string, int n, boolean bl) {
        int n2;
        if (a != null || string == null || n < 0 || n > 2) {
            return true;
        }
        try {
            new UUID(string, false);
        }
        catch (NumberFormatException numberFormatException) {
            return true;
        }
        catch (IllegalArgumentException illegalArgumentException) {
            return true;
        }
        try {
            n2 = LocalDevice.getLocalDevice().getDiscoverable();
        }
        catch (BluetoothStateException bluetoothStateException) {
            return true;
        }
        if (n2 == 0) {
            return true;
        }
        a = new f(string, n, n2);
        a.start();
        return false;
    }

    public static final int a() {
        if (a == null) {
            return 0;
        }
        return f.a.b;
    }

    public static final boolean a(byte[] byArray) {
        if (byArray == null || a == null || f.a.a == null) {
            return true;
        }
        try {
            f.a.a.send(byArray);
            return false;
        }
        catch (IOException iOException) {
            return true;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private final boolean e() {
        boolean bl;
        while (this.f != 0) {
            f f2 = this;
            synchronized (f2) {
                try {
                    this.wait(2000L);
                }
                catch (InterruptedException interruptedException) {
                    // empty catch block
                }
            }
            if (a != null) continue;
            return true;
        }
        try {
            this.f = this.a.receive(this.a);
            bl = false;
        }
        catch (IOException iOException) {
            this.f = -1;
            bl = true;
        }
        f f3 = this;
        synchronized (f3) {
            this.notify();
        }
        return bl;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private final boolean a(byte[] byArray, boolean bl) {
        while (this.f <= 0) {
            f f2 = this;
            synchronized (f2) {
                try {
                    this.wait(2000L);
                }
                catch (InterruptedException interruptedException) {}
            }
            if (this.f >= 0 && this.f != 0) continue;
            return true;
        }
        f f3 = this;
        synchronized (f3) {
            System.arraycopy(this.a, 0, byArray, 0, this.f);
            this.f = 0;
            this.notify();
        }
        return false;
    }

    public static final boolean b(byte[] byArray) {
        if (byArray == null || a == null || f.a.a == null) {
            return true;
        }
        if (f.a.a) {
            return a.a(byArray, true);
        }
        try {
            f.a.a.receive(byArray);
            return false;
        }
        catch (IOException iOException) {
            return true;
        }
    }

    public static final boolean a() {
        if (f.a.a) {
            return a != null && f.a.f != 0;
        }
        try {
            return a != null && f.a.a != null && f.a.a.ready();
        }
        catch (IOException iOException) {
            return false;
        }
    }

    public static final void a() {
        if (a == null) {
            return;
        }
        if (f.a.a != null) {
            if (f.a.e == -1) {
                f.a.a.cancelInquiry((DiscoveryListener)a);
            } else {
                f.a.a.cancelServiceSearch(f.a.e);
            }
        }
        try {
            if (f.a.a != null) {
                f.a.a.close();
            }
            if (f.a.a != null) {
                f.a.a.close();
            }
        }
        catch (IOException iOException) {}
        try {
            LocalDevice.getLocalDevice().setDiscoverable(f.a.c);
        }
        catch (BluetoothStateException bluetoothStateException) {}
        a = null;
    }

    public final void deviceDiscovered(RemoteDevice remoteDevice, DeviceClass deviceClass) {
        if (deviceClass.getMajorDeviceClass() == this.d && !this.a.contains(remoteDevice)) {
            this.a.addElement(remoteDevice);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final void inquiryCompleted(int n) {
        this.b = true;
        this.c = n == 5;
        f f2 = this;
        synchronized (f2) {
            this.notify();
            return;
        }
    }

    public final void servicesDiscovered(int n, ServiceRecord[] serviceRecordArray) {
        if (n == this.e) {
            n = serviceRecordArray.length;
            while (n-- > 0) {
                this.b.addElement(serviceRecordArray[n]);
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final void serviceSearchCompleted(int n, int n2) {
        this.e = -1;
        this.d = true;
        this.e = n2 == 2;
        f f2 = this;
        synchronized (f2) {
            this.notify();
            return;
        }
    }

    public final void run() {
        boolean bl = this.a == 0 ? this.b() : this.d();
        if (this.a) {
            while (!bl) {
                bl = this.e();
            }
        }
        if (bl) {
            this.b = 0;
        }
    }
}


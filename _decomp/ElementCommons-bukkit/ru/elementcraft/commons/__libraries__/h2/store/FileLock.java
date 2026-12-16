// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.store;

import java.net.ConnectException;
import java.net.BindException;
import java.net.UnknownHostException;
import java.net.InetAddress;
import ru.elementcraft.commons.__libraries__.h2.Driver;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.util.MathUtils;
import ru.elementcraft.commons.__libraries__.h2.util.SortedProperties;
import java.net.Socket;
import ru.elementcraft.commons.__libraries__.h2.engine.Session;
import ru.elementcraft.commons.__libraries__.h2.value.Transfer;
import ru.elementcraft.commons.__libraries__.h2.util.NetUtils;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.file.Paths;
import java.io.OutputStream;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.h2.store.fs.FileUtils;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.message.TraceSystem;
import java.util.Properties;
import ru.elementcraft.commons.__libraries__.h2.message.Trace;
import java.net.ServerSocket;

public class FileLock implements Runnable
{
    private static final String MAGIC = "FileLock";
    private static final String FILE = "file";
    private static final String SOCKET = "socket";
    private static final int RANDOM_BYTES = 16;
    private static final int SLEEP_GAP = 25;
    private static final int TIME_GRANULARITY = 2000;
    private volatile String fileName;
    private volatile ServerSocket serverSocket;
    private volatile boolean locked;
    private final int sleep;
    private final Trace trace;
    private long lastWrite;
    private String method;
    private Properties properties;
    private String uniqueId;
    private Thread watchdog;
    
    public FileLock(final TraceSystem traceSystem, final String fileName, final int sleep) {
        this.trace = ((traceSystem == null) ? null : traceSystem.getTrace(4));
        this.fileName = fileName;
        this.sleep = sleep;
    }
    
    public synchronized void lock(final FileLockMethod fileLockMethod) {
        this.checkServer();
        if (this.locked) {
            throw DbException.getInternalError("already locked");
        }
        switch (fileLockMethod) {
            case FILE: {
                this.lockFile();
                break;
            }
            case SOCKET: {
                this.lockSocket();
                break;
            }
        }
        this.locked = true;
    }
    
    public synchronized void unlock() {
        if (!this.locked) {
            return;
        }
        this.locked = false;
        try {
            if (this.watchdog != null) {
                this.watchdog.interrupt();
            }
        }
        catch (final Exception ex) {
            this.trace.debug(ex, "unlock");
        }
        try {
            if (this.fileName != null && this.load().equals(this.properties)) {
                FileUtils.delete(this.fileName);
            }
            if (this.serverSocket != null) {
                this.serverSocket.close();
            }
        }
        catch (final Exception ex2) {
            this.trace.debug(ex2, "unlock");
        }
        finally {
            this.fileName = null;
            this.serverSocket = null;
        }
        try {
            if (this.watchdog != null) {
                this.watchdog.join();
            }
        }
        catch (final Exception ex3) {
            this.trace.debug(ex3, "unlock");
        }
        finally {
            this.watchdog = null;
        }
    }
    
    public void setProperty(final String s, final String value) {
        if (value == null) {
            this.properties.remove(s);
        }
        else {
            this.properties.put(s, value);
        }
    }
    
    public Properties save() {
        try {
            try (final OutputStream outputStream = FileUtils.newOutputStream(this.fileName, false)) {
                this.properties.store(outputStream, "FileLock");
            }
            this.lastWrite = aggressiveLastModified(this.fileName);
            if (this.trace.isDebugEnabled()) {
                this.trace.debug("save " + this.properties);
            }
            return this.properties;
        }
        catch (final IOException ex) {
            throw getExceptionFatal("Could not save properties " + this.fileName, ex);
        }
    }
    
    private static long aggressiveLastModified(final String first) {
        try (final FileChannel open = FileChannel.open(Paths.get(first, new String[0]), FileUtils.RWS, FileUtils.NO_ATTRIBUTES)) {
            open.read(ByteBuffer.wrap(new byte[1]));
        }
        catch (final IOException ex) {}
        return FileUtils.lastModified(first);
    }
    
    private void checkServer() {
        final Properties load = this.load();
        final String property = load.getProperty("server");
        if (property == null) {
            return;
        }
        boolean b = false;
        final String property2 = load.getProperty("id");
        try {
            final Socket socket = NetUtils.createSocket(property, 9092, false);
            final Transfer transfer = new Transfer(null, socket);
            transfer.init();
            transfer.writeInt(17);
            transfer.writeInt(20);
            transfer.writeString(null);
            transfer.writeString(null);
            transfer.writeString(property2);
            transfer.writeInt(14);
            transfer.flush();
            if (transfer.readInt() == 1) {
                b = true;
            }
            transfer.close();
            socket.close();
        }
        catch (final IOException ex) {
            return;
        }
        if (b) {
            throw DbException.get(90020, "Server is running").addSQL(property + "/" + property2);
        }
    }
    
    public Properties load() {
        Throwable t = null;
        int i = 0;
        while (i < 5) {
            try {
                final SortedProperties loadProperties = SortedProperties.loadProperties(this.fileName);
                if (this.trace.isDebugEnabled()) {
                    this.trace.debug("load " + loadProperties);
                }
                return loadProperties;
            }
            catch (final IOException ex) {
                t = ex;
                ++i;
                continue;
            }
            break;
        }
        throw getExceptionFatal("Could not load properties " + this.fileName, t);
    }
    
    private void waitUntilOld() {
        for (int i = 0; i < 160; ++i) {
            final long n = System.currentTimeMillis() - aggressiveLastModified(this.fileName);
            if (n < -2000L) {
                try {
                    Thread.sleep(2L * this.sleep);
                }
                catch (final Exception ex) {
                    this.trace.debug(ex, "sleep");
                }
                return;
            }
            if (n > 2000L) {
                return;
            }
            try {
                Thread.sleep(25L);
            }
            catch (final Exception ex2) {
                this.trace.debug(ex2, "sleep");
            }
        }
        throw getExceptionFatal("Lock file recently modified", null);
    }
    
    private void setUniqueId() {
        this.uniqueId = Long.toHexString(System.currentTimeMillis()) + StringUtils.convertBytesToHex(MathUtils.secureRandomBytes(16));
        this.properties.setProperty("id", this.uniqueId);
    }
    
    private void lockFile() {
        this.method = "file";
        (this.properties = new SortedProperties()).setProperty("method", String.valueOf(this.method));
        this.setUniqueId();
        FileUtils.createDirectories(FileUtils.getParent(this.fileName));
        if (!FileUtils.createFile(this.fileName)) {
            this.waitUntilOld();
            final String property = this.load().getProperty("method", "file");
            if (!property.equals("file")) {
                throw getExceptionFatal("Unsupported lock method " + property, null);
            }
            this.save();
            sleep(2 * this.sleep);
            if (!this.load().equals(this.properties)) {
                throw this.getExceptionAlreadyInUse("Locked by another process: " + this.fileName);
            }
            FileUtils.delete(this.fileName);
            if (!FileUtils.createFile(this.fileName)) {
                throw getExceptionFatal("Another process was faster", null);
            }
        }
        this.save();
        sleep(25);
        if (!this.load().equals(this.properties)) {
            this.fileName = null;
            throw getExceptionFatal("Concurrent update", null);
        }
        this.locked = true;
        Driver.setThreadContextClassLoader(this.watchdog = new Thread(this, "H2 File Lock Watchdog " + this.fileName));
        this.watchdog.setDaemon(true);
        this.watchdog.setPriority(9);
        this.watchdog.start();
    }
    
    private void lockSocket() {
        this.method = "socket";
        (this.properties = new SortedProperties()).setProperty("method", String.valueOf(this.method));
        this.setUniqueId();
        final String localAddress = NetUtils.getLocalAddress();
        FileUtils.createDirectories(FileUtils.getParent(this.fileName));
        if (!FileUtils.createFile(this.fileName)) {
            this.waitUntilOld();
            final long aggressiveLastModified = aggressiveLastModified(this.fileName);
            final Properties load = this.load();
            final String property = load.getProperty("method", "socket");
            if (property.equals("file")) {
                this.lockFile();
                return;
            }
            if (!property.equals("socket")) {
                throw getExceptionFatal("Unsupported lock method " + property, null);
            }
            final String property2 = load.getProperty("ipAddress", localAddress);
            if (!localAddress.equals(property2)) {
                throw this.getExceptionAlreadyInUse("Locked by another computer: " + property2);
            }
            final String property3 = load.getProperty("port", "0");
            final int int1 = Integer.parseInt(property3);
            InetAddress byName;
            try {
                byName = InetAddress.getByName(property2);
            }
            catch (final UnknownHostException ex) {
                throw getExceptionFatal("Unknown host " + property2, ex);
            }
            for (int i = 0; i < 3; ++i) {
                try {
                    new Socket(byName, int1).close();
                    throw this.getExceptionAlreadyInUse("Locked by another process");
                }
                catch (final BindException ex2) {
                    throw getExceptionFatal("Bind Exception", null);
                }
                catch (final ConnectException ex3) {
                    this.trace.debug(ex3, "socket not connected to port " + property3);
                }
                catch (final IOException ex4) {
                    throw getExceptionFatal("IOException", null);
                }
            }
            if (aggressiveLastModified != aggressiveLastModified(this.fileName)) {
                throw getExceptionFatal("Concurrent update", null);
            }
            FileUtils.delete(this.fileName);
            if (!FileUtils.createFile(this.fileName)) {
                throw getExceptionFatal("Another process was faster", null);
            }
        }
        try {
            this.serverSocket = NetUtils.createServerSocket(0, false);
            final int localPort = this.serverSocket.getLocalPort();
            this.properties.setProperty("ipAddress", localAddress);
            this.properties.setProperty("port", Integer.toString(localPort));
        }
        catch (final Exception ex5) {
            this.trace.debug(ex5, "lock");
            this.serverSocket = null;
            this.lockFile();
            return;
        }
        this.save();
        this.locked = true;
        (this.watchdog = new Thread(this, "H2 File Lock Watchdog (Socket) " + this.fileName)).setDaemon(true);
        this.watchdog.start();
    }
    
    private static void sleep(final int n) {
        try {
            Thread.sleep(n);
        }
        catch (final InterruptedException ex) {
            throw getExceptionFatal("Sleep interrupted", ex);
        }
    }
    
    private static DbException getExceptionFatal(final String s, final Throwable t) {
        return DbException.get(8000, t, s);
    }
    
    private DbException getExceptionAlreadyInUse(final String s) {
        DbException ex = DbException.get(90020, s);
        if (this.fileName != null) {
            try {
                final Properties load = this.load();
                final String property = load.getProperty("server");
                if (property != null) {
                    ex = ex.addSQL(property + "/" + load.getProperty("id"));
                }
            }
            catch (final DbException ex2) {}
        }
        return ex;
    }
    
    public static FileLockMethod getFileLockMethod(final String s) {
        if (s == null || s.equalsIgnoreCase("FILE")) {
            return FileLockMethod.FILE;
        }
        if (s.equalsIgnoreCase("NO")) {
            return FileLockMethod.NO;
        }
        if (s.equalsIgnoreCase("SOCKET")) {
            return FileLockMethod.SOCKET;
        }
        if (s.equalsIgnoreCase("FS")) {
            return FileLockMethod.FS;
        }
        throw DbException.get(90060, s);
    }
    
    public String getUniqueId() {
        return this.uniqueId;
    }
    
    @Override
    public void run() {
        try {
            while (this.locked && this.fileName != null) {
                try {
                    if (!FileUtils.exists(this.fileName) || aggressiveLastModified(this.fileName) != this.lastWrite) {
                        this.save();
                    }
                    Thread.sleep(this.sleep);
                }
                catch (final OutOfMemoryError | NullPointerException | InterruptedException ex) {}
                catch (final Exception ex2) {
                    this.trace.debug(ex2, "watchdog");
                }
            }
            while (true) {
                final ServerSocket serverSocket = this.serverSocket;
                if (serverSocket == null) {
                    break;
                }
                try {
                    this.trace.debug("watchdog accept");
                    serverSocket.accept().close();
                }
                catch (final Exception ex3) {
                    this.trace.debug(ex3, "watchdog");
                }
            }
        }
        catch (final Exception ex4) {
            this.trace.debug(ex4, "watchdog");
        }
        this.trace.debug("watchdog end");
    }
}

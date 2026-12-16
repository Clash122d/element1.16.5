// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.server.pg;

import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import java.util.Iterator;
import java.util.Collection;
import java.util.ArrayList;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.h2.util.Utils10;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.net.UnknownHostException;
import java.net.Socket;
import ru.elementcraft.commons.__libraries__.h2.util.NetUtils;
import ru.elementcraft.commons.__libraries__.h2.util.Tool;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.Set;
import java.net.ServerSocket;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.h2.server.Service;

public class PgServer implements Service
{
    public static final int DEFAULT_PORT = 5435;
    public static final int PG_TYPE_VARCHAR = 1043;
    public static final int PG_TYPE_BOOL = 16;
    public static final int PG_TYPE_BYTEA = 17;
    public static final int PG_TYPE_BPCHAR = 1042;
    public static final int PG_TYPE_INT8 = 20;
    public static final int PG_TYPE_INT2 = 21;
    public static final int PG_TYPE_INT4 = 23;
    public static final int PG_TYPE_TEXT = 25;
    public static final int PG_TYPE_FLOAT4 = 700;
    public static final int PG_TYPE_FLOAT8 = 701;
    public static final int PG_TYPE_UNKNOWN = 705;
    public static final int PG_TYPE_INT2_ARRAY = 1005;
    public static final int PG_TYPE_INT4_ARRAY = 1007;
    public static final int PG_TYPE_VARCHAR_ARRAY = 1015;
    public static final int PG_TYPE_DATE = 1082;
    public static final int PG_TYPE_TIME = 1083;
    public static final int PG_TYPE_TIMETZ = 1266;
    public static final int PG_TYPE_TIMESTAMP = 1114;
    public static final int PG_TYPE_TIMESTAMPTZ = 1184;
    public static final int PG_TYPE_NUMERIC = 1700;
    private final HashSet<Integer> typeSet;
    private int port;
    private boolean portIsSet;
    private boolean stop;
    private boolean trace;
    private ServerSocket serverSocket;
    private final Set<PgServerThread> running;
    private final AtomicInteger pid;
    private String baseDir;
    private boolean allowOthers;
    private boolean isDaemon;
    private boolean ifExists;
    private String key;
    private String keyDatabase;
    
    public PgServer() {
        this.typeSet = new HashSet<Integer>();
        this.port = 5435;
        this.running = Collections.synchronizedSet(new HashSet<PgServerThread>());
        this.pid = new AtomicInteger();
        this.ifExists = true;
    }
    
    @Override
    public void init(final String... array) {
        this.port = 5435;
        for (int n = 0; array != null && n < array.length; ++n) {
            final String s = array[n];
            if (Tool.isOption(s, "-trace")) {
                this.trace = true;
            }
            else if (Tool.isOption(s, "-pgPort")) {
                this.port = Integer.decode(array[++n]);
                this.portIsSet = true;
            }
            else if (Tool.isOption(s, "-baseDir")) {
                this.baseDir = array[++n];
            }
            else if (Tool.isOption(s, "-pgAllowOthers")) {
                this.allowOthers = true;
            }
            else if (Tool.isOption(s, "-pgDaemon")) {
                this.isDaemon = true;
            }
            else if (Tool.isOption(s, "-ifExists")) {
                this.ifExists = true;
            }
            else if (Tool.isOption(s, "-ifNotExists")) {
                this.ifExists = false;
            }
            else if (Tool.isOption(s, "-key")) {
                this.key = array[++n];
                this.keyDatabase = array[++n];
            }
        }
    }
    
    boolean getTrace() {
        return this.trace;
    }
    
    void trace(final String x) {
        if (this.trace) {
            System.out.println(x);
        }
    }
    
    synchronized void remove(final PgServerThread pgServerThread) {
        this.running.remove(pgServerThread);
    }
    
    void traceError(final Exception ex) {
        if (this.trace) {
            ex.printStackTrace();
        }
    }
    
    @Override
    public String getURL() {
        return "pg://" + NetUtils.getLocalAddress() + ":" + this.port;
    }
    
    @Override
    public int getPort() {
        return this.port;
    }
    
    private boolean allow(final Socket socket) {
        if (this.allowOthers) {
            return true;
        }
        try {
            return NetUtils.isLocalAddress(socket);
        }
        catch (final UnknownHostException ex) {
            this.traceError(ex);
            return false;
        }
    }
    
    @Override
    public void start() {
        this.stop = false;
        try {
            this.serverSocket = NetUtils.createServerSocket(this.port, false);
        }
        catch (final DbException ex) {
            if (this.portIsSet) {
                throw ex;
            }
            this.serverSocket = NetUtils.createServerSocket(0, false);
        }
        this.port = this.serverSocket.getLocalPort();
    }
    
    @Override
    public void listen() {
        final String name = Thread.currentThread().getName();
        try {
            while (!this.stop) {
                final Socket accept = this.serverSocket.accept();
                if (!this.allow(accept)) {
                    this.trace("Connection not allowed");
                    accept.close();
                }
                else {
                    Utils10.setTcpQuickack(accept, true);
                    final PgServerThread task = new PgServerThread(accept, this);
                    this.running.add(task);
                    final int incrementAndGet = this.pid.incrementAndGet();
                    task.setProcessId(incrementAndGet);
                    final Thread thread = new Thread(task, name + " thread-" + incrementAndGet);
                    thread.setDaemon(this.isDaemon);
                    task.setThread(thread);
                    thread.start();
                }
            }
        }
        catch (final Exception ex) {
            if (!this.stop) {
                ex.printStackTrace();
            }
        }
    }
    
    @Override
    public void stop() {
        if (!this.stop) {
            this.stop = true;
            if (this.serverSocket != null) {
                try {
                    this.serverSocket.close();
                }
                catch (final IOException ex) {
                    ex.printStackTrace();
                }
                this.serverSocket = null;
            }
        }
        for (final PgServerThread pgServerThread : new ArrayList(this.running)) {
            pgServerThread.close();
            try {
                final Thread thread = pgServerThread.getThread();
                if (thread == null) {
                    continue;
                }
                thread.join(100L);
            }
            catch (final Exception ex2) {
                ex2.printStackTrace();
            }
        }
    }
    
    @Override
    public boolean isRunning(final boolean b) {
        if (this.serverSocket == null) {
            return false;
        }
        try {
            NetUtils.createLoopbackSocket(this.serverSocket.getLocalPort(), false).close();
            return true;
        }
        catch (final Exception ex) {
            if (b) {
                this.traceError(ex);
            }
            return false;
        }
    }
    
    PgServerThread getThread(final int n) {
        for (final PgServerThread pgServerThread : new ArrayList(this.running)) {
            if (pgServerThread.getProcessId() == n) {
                return pgServerThread;
            }
        }
        return null;
    }
    
    String getBaseDir() {
        return this.baseDir;
    }
    
    @Override
    public boolean getAllowOthers() {
        return this.allowOthers;
    }
    
    @Override
    public String getType() {
        return "PG";
    }
    
    @Override
    public String getName() {
        return "H2 PG Server";
    }
    
    boolean getIfExists() {
        return this.ifExists;
    }
    
    public static String formatType(final int n) {
        int n2 = 0;
        switch (n) {
            case 0: {
                return "-";
            }
            case 16: {
                n2 = 8;
                break;
            }
            case 17: {
                n2 = 6;
                break;
            }
            case 18: {
                return "char";
            }
            case 19: {
                return "name";
            }
            case 20: {
                n2 = 12;
                break;
            }
            case 21: {
                n2 = 10;
                break;
            }
            case 22: {
                return "int2vector";
            }
            case 23: {
                n2 = 11;
                break;
            }
            case 24: {
                return "regproc";
            }
            case 25: {
                n2 = 3;
                break;
            }
            case 700: {
                n2 = 14;
                break;
            }
            case 701: {
                n2 = 15;
                break;
            }
            case 1005: {
                return "smallint[]";
            }
            case 1007: {
                return "integer[]";
            }
            case 1015: {
                return "character varying[]";
            }
            case 1042: {
                n2 = 1;
                break;
            }
            case 1043: {
                n2 = 2;
                break;
            }
            case 1082: {
                n2 = 17;
                break;
            }
            case 1083: {
                n2 = 18;
                break;
            }
            case 1266: {
                n2 = 19;
                break;
            }
            case 1114: {
                n2 = 20;
                break;
            }
            case 1184: {
                n2 = 21;
                break;
            }
            case 1700: {
                n2 = 13;
                break;
            }
            case 2205: {
                return "regclass";
            }
            default: {
                return "???";
            }
        }
        return Value.getTypeName(n2);
    }
    
    public static int convertType(TypeInfo typeInfo) {
        switch (typeInfo.getValueType()) {
            case 8: {
                return 16;
            }
            case 2: {
                return 1043;
            }
            case 0:
            case 3: {
                return 25;
            }
            case 1: {
                return 1042;
            }
            case 10: {
                return 21;
            }
            case 11: {
                return 23;
            }
            case 12: {
                return 20;
            }
            case 13:
            case 16: {
                return 1700;
            }
            case 14: {
                return 700;
            }
            case 15: {
                return 701;
            }
            case 18: {
                return 1083;
            }
            case 19: {
                return 1266;
            }
            case 17: {
                return 1082;
            }
            case 20: {
                return 1114;
            }
            case 21: {
                return 1184;
            }
            case 5:
            case 6: {
                return 17;
            }
            case 40: {
                typeInfo = (TypeInfo)typeInfo.getExtTypeInfo();
                switch (typeInfo.getValueType()) {
                    case 10: {
                        return 1005;
                    }
                    case 11: {
                        return 1007;
                    }
                    case 2: {
                        return 1015;
                    }
                    default: {
                        return 1015;
                    }
                }
                break;
            }
            default: {
                return 705;
            }
        }
    }
    
    HashSet<Integer> getTypeSet() {
        return this.typeSet;
    }
    
    void checkType(final int n) {
        if (!this.typeSet.contains(n)) {
            this.trace("Unsupported type: " + n);
        }
    }
    
    public String checkKeyAndGetDatabaseName(final String anObject) {
        if (this.key == null) {
            return anObject;
        }
        if (this.key.equals(anObject)) {
            return this.keyDatabase;
        }
        throw DbException.get(28000);
    }
    
    @Override
    public boolean isDaemon() {
        return this.isDaemon;
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.server;

import java.util.Iterator;
import java.util.Collection;
import java.util.ArrayList;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.h2.util.Utils10;
import java.net.UnknownHostException;
import java.net.Socket;
import ru.elementcraft.commons.__libraries__.h2.util.NetUtils;
import ru.elementcraft.commons.__libraries__.h2.util.Tool;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.util.MathUtils;
import java.util.Collections;
import java.util.HashSet;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.h2.jdbc.JdbcConnection;
import java.util.Set;
import java.net.ServerSocket;
import java.util.concurrent.ConcurrentHashMap;

public class TcpServer implements Service
{
    private static final int SHUTDOWN_NORMAL = 0;
    private static final int SHUTDOWN_FORCE = 1;
    private static final String MANAGEMENT_DB_PREFIX = "management_db_";
    private static final ConcurrentHashMap<Integer, TcpServer> SERVERS;
    private int port;
    private boolean portIsSet;
    private boolean trace;
    private boolean ssl;
    private boolean stop;
    private ShutdownHandler shutdownHandler;
    private ServerSocket serverSocket;
    private final Set<TcpServerThread> running;
    private String baseDir;
    private boolean allowOthers;
    private boolean isDaemon;
    private boolean ifExists;
    private JdbcConnection managementDb;
    private PreparedStatement managementDbAdd;
    private PreparedStatement managementDbRemove;
    private String managementPassword;
    private Thread listenerThread;
    private int nextThreadId;
    private String key;
    private String keyDatabase;
    
    public TcpServer() {
        this.running = Collections.synchronizedSet(new HashSet<TcpServerThread>());
        this.ifExists = true;
        this.managementPassword = "";
    }
    
    public static String getManagementDbName(final int i) {
        return "mem:management_db_" + i;
    }
    
    private void initManagementDb() throws SQLException {
        if (this.managementPassword.isEmpty()) {
            this.managementPassword = StringUtils.convertBytesToHex(MathUtils.secureRandomBytes(32));
        }
        final JdbcConnection managementDb = new JdbcConnection("jdbc:h2:" + getManagementDbName(this.port), null, "", this.managementPassword, false);
        this.managementDb = managementDb;
        try (final Statement statement = managementDb.createStatement()) {
            statement.execute("CREATE ALIAS IF NOT EXISTS STOP_SERVER FOR '" + TcpServer.class.getName() + ".stopServer'");
            statement.execute("CREATE TABLE IF NOT EXISTS SESSIONS(ID INT PRIMARY KEY, URL VARCHAR, `USER` VARCHAR, CONNECTED TIMESTAMP(9) WITH TIME ZONE)");
            this.managementDbAdd = managementDb.prepareStatement("INSERT INTO SESSIONS VALUES(?, ?, ?, CURRENT_TIMESTAMP(9))");
            this.managementDbRemove = managementDb.prepareStatement("DELETE FROM SESSIONS WHERE ID=?");
        }
        TcpServer.SERVERS.put(this.port, this);
    }
    
    void shutdown() {
        if (this.shutdownHandler != null) {
            this.shutdownHandler.shutdown();
        }
    }
    
    public void setShutdownHandler(final ShutdownHandler shutdownHandler) {
        this.shutdownHandler = shutdownHandler;
    }
    
    synchronized void addConnection(final int n, final String s, final String s2) {
        try {
            this.managementDbAdd.setInt(1, n);
            this.managementDbAdd.setString(2, s);
            this.managementDbAdd.setString(3, s2);
            this.managementDbAdd.execute();
        }
        catch (final SQLException ex) {
            DbException.traceThrowable(ex);
        }
    }
    
    synchronized void removeConnection(final int n) {
        try {
            this.managementDbRemove.setInt(1, n);
            this.managementDbRemove.execute();
        }
        catch (final SQLException ex) {
            DbException.traceThrowable(ex);
        }
    }
    
    private synchronized void stopManagementDb() {
        if (this.managementDb != null) {
            try {
                this.managementDb.close();
            }
            catch (final SQLException ex) {
                DbException.traceThrowable(ex);
            }
            this.managementDb = null;
        }
    }
    
    @Override
    public void init(final String... array) {
        this.port = 9092;
        for (int n = 0; array != null && n < array.length; ++n) {
            final String s = array[n];
            if (Tool.isOption(s, "-trace")) {
                this.trace = true;
            }
            else if (Tool.isOption(s, "-tcpSSL")) {
                this.ssl = true;
            }
            else if (Tool.isOption(s, "-tcpPort")) {
                this.port = Integer.decode(array[++n]);
                this.portIsSet = true;
            }
            else if (Tool.isOption(s, "-tcpPassword")) {
                this.managementPassword = array[++n];
            }
            else if (Tool.isOption(s, "-baseDir")) {
                this.baseDir = array[++n];
            }
            else if (Tool.isOption(s, "-key")) {
                this.key = array[++n];
                this.keyDatabase = array[++n];
            }
            else if (Tool.isOption(s, "-tcpAllowOthers")) {
                this.allowOthers = true;
            }
            else if (Tool.isOption(s, "-tcpDaemon")) {
                this.isDaemon = true;
            }
            else if (Tool.isOption(s, "-ifExists")) {
                this.ifExists = true;
            }
            else if (Tool.isOption(s, "-ifNotExists")) {
                this.ifExists = false;
            }
        }
    }
    
    @Override
    public String getURL() {
        return (this.ssl ? "ssl" : "tcp") + "://" + NetUtils.getLocalAddress() + ":" + this.port;
    }
    
    @Override
    public int getPort() {
        return this.port;
    }
    
    public boolean getSSL() {
        return this.ssl;
    }
    
    boolean allow(final Socket socket) {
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
    public synchronized void start() throws SQLException {
        this.stop = false;
        try {
            this.serverSocket = NetUtils.createServerSocket(this.port, this.ssl);
        }
        catch (final DbException ex) {
            if (this.portIsSet) {
                throw ex;
            }
            this.serverSocket = NetUtils.createServerSocket(0, this.ssl);
        }
        this.port = this.serverSocket.getLocalPort();
        this.initManagementDb();
    }
    
    @Override
    public void listen() {
        this.listenerThread = Thread.currentThread();
        final String name = this.listenerThread.getName();
        try {
            while (!this.stop) {
                final Socket accept = this.serverSocket.accept();
                Utils10.setTcpQuickack(accept, true);
                final int i = this.nextThreadId++;
                final TcpServerThread task = new TcpServerThread(accept, this, i);
                this.running.add(task);
                final Thread thread = new Thread(task, name + " thread-" + i);
                thread.setDaemon(this.isDaemon);
                task.setThread(thread);
                thread.start();
            }
            this.serverSocket = NetUtils.closeSilently(this.serverSocket);
        }
        catch (final Exception ex) {
            if (!this.stop) {
                DbException.traceThrowable(ex);
            }
        }
        this.stopManagementDb();
    }
    
    @Override
    public synchronized boolean isRunning(final boolean b) {
        if (this.serverSocket == null) {
            return false;
        }
        try {
            NetUtils.createLoopbackSocket(this.port, this.ssl).close();
            return true;
        }
        catch (final Exception ex) {
            if (b) {
                this.traceError(ex);
            }
            return false;
        }
    }
    
    @Override
    public void stop() {
        TcpServer.SERVERS.remove(this.port);
        if (!this.stop) {
            this.stopManagementDb();
            this.stop = true;
            if (this.serverSocket != null) {
                try {
                    this.serverSocket.close();
                }
                catch (final IOException ex) {
                    DbException.traceThrowable(ex);
                }
                catch (final NullPointerException ex2) {}
                this.serverSocket = null;
            }
            if (this.listenerThread != null) {
                try {
                    this.listenerThread.join(1000L);
                }
                catch (final InterruptedException ex3) {
                    DbException.traceThrowable(ex3);
                }
            }
        }
        for (final TcpServerThread tcpServerThread : new ArrayList(this.running)) {
            if (tcpServerThread != null) {
                tcpServerThread.close();
                try {
                    tcpServerThread.getThread().join(100L);
                }
                catch (final Exception ex4) {
                    DbException.traceThrowable(ex4);
                }
            }
        }
    }
    
    public static void stopServer(final int i, final String anObject, final int n) {
        if (i == 0) {
            for (final int intValue : TcpServer.SERVERS.keySet().toArray(new Integer[0])) {
                if (intValue != 0) {
                    stopServer(intValue, anObject, n);
                }
            }
            return;
        }
        final TcpServer tcpServer = TcpServer.SERVERS.get(i);
        if (tcpServer == null) {
            return;
        }
        if (!tcpServer.managementPassword.equals(anObject)) {
            return;
        }
        if (n == 0) {
            tcpServer.stopManagementDb();
            tcpServer.stop = true;
            try {
                NetUtils.createLoopbackSocket(i, false).close();
            }
            catch (final Exception ex) {}
        }
        else if (n == 1) {
            tcpServer.stop();
        }
        tcpServer.shutdown();
    }
    
    void remove(final TcpServerThread tcpServerThread) {
        this.running.remove(tcpServerThread);
    }
    
    String getBaseDir() {
        return this.baseDir;
    }
    
    void trace(final String x) {
        if (this.trace) {
            System.out.println(x);
        }
    }
    
    void traceError(final Throwable t) {
        if (this.trace) {
            t.printStackTrace();
        }
    }
    
    @Override
    public boolean getAllowOthers() {
        return this.allowOthers;
    }
    
    @Override
    public String getType() {
        return "TCP";
    }
    
    @Override
    public String getName() {
        return "H2 TCP Server";
    }
    
    boolean getIfExists() {
        return this.ifExists;
    }
    
    public static synchronized void shutdown(final String str, final String s, final boolean b, final boolean b2) throws SQLException {
        try {
            int intValue = 9092;
            final int lastIndex = str.lastIndexOf(58);
            if (lastIndex >= 0) {
                final String substring = str.substring(lastIndex + 1);
                if (StringUtils.isNumber(substring)) {
                    intValue = Integer.decode(substring);
                }
            }
            final String managementDbName = getManagementDbName(intValue);
            int i = 0;
            while (i < 2) {
                try (final JdbcConnection jdbcConnection = new JdbcConnection("jdbc:h2:" + str + '/' + managementDbName, null, "", s, true)) {
                    final PreparedStatement prepareStatement = jdbcConnection.prepareStatement("CALL STOP_SERVER(?, ?, ?)");
                    prepareStatement.setInt(1, b2 ? 0 : intValue);
                    prepareStatement.setString(2, s);
                    prepareStatement.setInt(3, b ? 1 : 0);
                    try {
                        prepareStatement.execute();
                    }
                    catch (final SQLException ex) {
                        if (!b) {
                            if (ex.getErrorCode() != 90067) {
                                throw ex;
                            }
                        }
                    }
                }
                catch (final SQLException ex2) {
                    if (i == 1) {
                        throw ex2;
                    }
                    ++i;
                    continue;
                }
                break;
            }
        }
        catch (final Exception ex3) {
            throw DbException.toSQLException(ex3);
        }
    }
    
    void cancelStatement(final String s, final int n) {
        for (final TcpServerThread tcpServerThread : new ArrayList(this.running)) {
            if (tcpServerThread != null) {
                tcpServerThread.cancelStatement(s, n);
            }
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
    
    static {
        SERVERS = new ConcurrentHashMap<Integer, TcpServer>();
    }
}

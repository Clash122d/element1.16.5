// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.jdbc;

import java.util.HashSet;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.logger.LoggerFactory;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.misc.IOUtils;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.logger.Level;
import java.sql.Savepoint;
import java.util.Iterator;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.db.DatabaseType;
import java.util.HashMap;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseConnection;
import java.util.Map;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.logger.Logger;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.ConnectionSource;

public class JdbcPooledConnectionSource extends JdbcConnectionSource implements ConnectionSource
{
    private static Logger logger;
    private static final int DEFAULT_MAX_CONNECTIONS_FREE = 5;
    private static final int DEFAULT_MAX_CONNECTION_AGE_MILLIS = 3600000;
    private static final int CHECK_CONNECTIONS_EVERY_MILLIS = 30000;
    private int maxConnectionsFree;
    private long maxConnectionAgeMillis;
    private List<ConnectionMetaData> connFreeList;
    protected final Map<DatabaseConnection, ConnectionMetaData> connectionMap;
    private final Object lock;
    private ConnectionTester tester;
    private String pingStatment;
    private int openCount;
    private int releaseCount;
    private int closeCount;
    private int maxEverUsed;
    private int testLoopCount;
    private long checkConnectionsEveryMillis;
    private boolean testBeforeGetFromPool;
    private volatile boolean isOpen;
    
    public JdbcPooledConnectionSource() {
        this.maxConnectionsFree = 5;
        this.maxConnectionAgeMillis = 3600000L;
        this.connFreeList = new ArrayList<ConnectionMetaData>();
        this.connectionMap = new HashMap<DatabaseConnection, ConnectionMetaData>();
        this.lock = new Object();
        this.tester = null;
        this.openCount = 0;
        this.releaseCount = 0;
        this.closeCount = 0;
        this.maxEverUsed = 0;
        this.testLoopCount = 0;
        this.checkConnectionsEveryMillis = 30000L;
        this.testBeforeGetFromPool = false;
        this.isOpen = true;
    }
    
    public JdbcPooledConnectionSource(final String url) throws SQLException {
        this(url, null, null, null);
    }
    
    public JdbcPooledConnectionSource(final String url, final DatabaseType databaseType) throws SQLException {
        this(url, null, null, databaseType);
    }
    
    public JdbcPooledConnectionSource(final String url, final String username, final String password) throws SQLException {
        this(url, username, password, null);
    }
    
    public JdbcPooledConnectionSource(final String url, final String username, final String password, final DatabaseType databaseType) throws SQLException {
        super(url, username, password, databaseType);
        this.maxConnectionsFree = 5;
        this.maxConnectionAgeMillis = 3600000L;
        this.connFreeList = new ArrayList<ConnectionMetaData>();
        this.connectionMap = new HashMap<DatabaseConnection, ConnectionMetaData>();
        this.lock = new Object();
        this.tester = null;
        this.openCount = 0;
        this.releaseCount = 0;
        this.closeCount = 0;
        this.maxEverUsed = 0;
        this.testLoopCount = 0;
        this.checkConnectionsEveryMillis = 30000L;
        this.testBeforeGetFromPool = false;
        this.isOpen = true;
    }
    
    @Override
    public void initialize() throws SQLException {
        super.initialize();
        this.pingStatment = this.databaseType.getPingStatement();
    }
    
    @Override
    public void close() throws Exception {
        if (!this.initialized) {
            throw new SQLException(this.getClass().getSimpleName() + " was not initialized properly");
        }
        JdbcPooledConnectionSource.logger.debug("closing");
        synchronized (this.lock) {
            for (final ConnectionMetaData connMetaData : this.connFreeList) {
                this.closeConnectionQuietly(connMetaData);
            }
            this.connFreeList.clear();
            this.connFreeList = null;
            this.connectionMap.clear();
            this.isOpen = false;
        }
    }
    
    @Override
    public DatabaseConnection getReadOnlyConnection(final String tableName) throws SQLException {
        return this.getReadWriteConnection(tableName);
    }
    
    @Override
    public DatabaseConnection getReadWriteConnection(final String tableName) throws SQLException {
        this.checkInitializedSqlException();
        final DatabaseConnection conn = this.getSavedConnection();
        if (conn != null) {
            return conn;
        }
        synchronized (this.lock) {
            while (this.connFreeList.size() > 0) {
                final ConnectionMetaData connMetaData = this.getFreeConnection();
                if (connMetaData == null) {
                    continue;
                }
                if (!this.testBeforeGetFromPool || this.testConnection(connMetaData)) {
                    JdbcPooledConnectionSource.logger.debug("reusing connection {}", connMetaData);
                    return connMetaData.connection;
                }
                this.closeConnectionQuietly(connMetaData);
            }
            final DatabaseConnection connection = this.makeConnection(JdbcPooledConnectionSource.logger);
            ++this.openCount;
            this.connectionMap.put(connection, new ConnectionMetaData(connection, this.maxConnectionAgeMillis));
            final int maxInUse = this.connectionMap.size();
            if (maxInUse > this.maxEverUsed) {
                this.maxEverUsed = maxInUse;
            }
            return connection;
        }
    }
    
    @Override
    public void releaseConnection(final DatabaseConnection connection) throws SQLException {
        this.checkInitializedSqlException();
        if (this.isSavedConnection(connection)) {
            return;
        }
        final boolean isClosed = connection.isClosed();
        if (!isClosed && !connection.isAutoCommit()) {
            connection.rollback(null);
            connection.setAutoCommit(true);
        }
        synchronized (this.lock) {
            ++this.releaseCount;
            if (isClosed) {
                final ConnectionMetaData meta = this.connectionMap.remove(connection);
                if (meta == null) {
                    JdbcPooledConnectionSource.logger.debug("dropping already closed unknown connection {}", connection);
                }
                else {
                    JdbcPooledConnectionSource.logger.debug("dropping already closed connection {}", meta);
                }
                return;
            }
            if (this.connFreeList == null) {
                this.closeConnection(connection);
                return;
            }
            ConnectionMetaData meta = this.connectionMap.get(connection);
            if (meta == null) {
                JdbcPooledConnectionSource.logger.error("should have found connection {} in the map", connection);
                this.closeConnection(connection);
            }
            else {
                meta.noteUsed();
                this.connFreeList.add(meta);
                JdbcPooledConnectionSource.logger.debug("cache released connection {}", meta);
                if (this.connFreeList.size() > this.maxConnectionsFree) {
                    meta = this.connFreeList.remove(0);
                    JdbcPooledConnectionSource.logger.debug("cache too full, closing connection {}", meta);
                    this.closeConnection(meta.connection);
                }
                if (this.checkConnectionsEveryMillis > 0L && this.tester == null) {
                    (this.tester = new ConnectionTester()).setName(this.getClass().getSimpleName() + " connection tester");
                    this.tester.setDaemon(true);
                    this.tester.start();
                }
            }
        }
    }
    
    @Override
    public boolean saveSpecialConnection(final DatabaseConnection connection) throws SQLException {
        this.checkInitializedIllegalStateException();
        final boolean saved = this.saveSpecial(connection);
        if (JdbcPooledConnectionSource.logger.isLevelEnabled(Level.DEBUG)) {
            final ConnectionMetaData meta = this.connectionMap.get(connection);
            JdbcPooledConnectionSource.logger.debug("saved special connection {}", meta);
        }
        return saved;
    }
    
    @Override
    public void clearSpecialConnection(final DatabaseConnection connection) {
        this.checkInitializedIllegalStateException();
        final boolean cleared = this.clearSpecial(connection, JdbcPooledConnectionSource.logger);
        if (JdbcPooledConnectionSource.logger.isLevelEnabled(Level.DEBUG)) {
            final ConnectionMetaData meta = this.connectionMap.get(connection);
            if (cleared) {
                JdbcPooledConnectionSource.logger.debug("cleared special connection {}", meta);
            }
            else {
                JdbcPooledConnectionSource.logger.debug("special connection {} not saved", meta);
            }
        }
    }
    
    @Override
    public boolean isOpen(final String tableName) {
        return this.isOpen;
    }
    
    @Override
    public boolean isSingleConnection(final String tableName) {
        return false;
    }
    
    public void setMaxConnectionsFree(final int maxConnectionsFree) {
        this.maxConnectionsFree = maxConnectionsFree;
    }
    
    public void setMaxConnectionAgeMillis(final long maxConnectionAgeMillis) {
        this.maxConnectionAgeMillis = maxConnectionAgeMillis;
    }
    
    public int getOpenCount() {
        return this.openCount;
    }
    
    public int getReleaseCount() {
        return this.releaseCount;
    }
    
    public int getCloseCount() {
        return this.closeCount;
    }
    
    public int getMaxConnectionsEverUsed() {
        return this.maxEverUsed;
    }
    
    public int getCurrentConnectionsFree() {
        synchronized (this.lock) {
            return this.connFreeList.size();
        }
    }
    
    public int getCurrentConnectionsManaged() {
        synchronized (this.lock) {
            return this.connectionMap.size();
        }
    }
    
    public void setCheckConnectionsEveryMillis(final long checkConnectionsEveryMillis) {
        this.checkConnectionsEveryMillis = checkConnectionsEveryMillis;
    }
    
    public void setTestBeforeGet(final boolean testBeforeGetFromPool) {
        this.testBeforeGetFromPool = testBeforeGetFromPool;
    }
    
    public int getTestLoopCount() {
        return this.testLoopCount;
    }
    
    protected void closeConnection(final DatabaseConnection connection) throws SQLException {
        final ConnectionMetaData meta = this.connectionMap.remove(connection);
        IOUtils.closeThrowSqlException(connection, "SQL connection");
        JdbcPooledConnectionSource.logger.debug("closed connection {}", meta);
        ++this.closeCount;
    }
    
    protected void closeConnectionQuietly(final ConnectionMetaData connMetaData) {
        try {
            this.closeConnection(connMetaData.connection);
        }
        catch (final SQLException ex) {}
    }
    
    protected boolean testConnection(final ConnectionMetaData connMetaData) {
        try {
            final long result = connMetaData.connection.queryForLong(this.pingStatment);
            JdbcPooledConnectionSource.logger.trace("tested connection {}, got {}", connMetaData, result);
            return true;
        }
        catch (final Exception e) {
            JdbcPooledConnectionSource.logger.debug(e, "testing connection {} threw exception", connMetaData);
            return false;
        }
    }
    
    private ConnectionMetaData getFreeConnection() {
        synchronized (this.lock) {
            final long now = System.currentTimeMillis();
            while (this.connFreeList.size() > 0) {
                final ConnectionMetaData connMetaData = this.connFreeList.remove(0);
                if (!connMetaData.isExpired(now)) {
                    connMetaData.noteUsed();
                    return connMetaData;
                }
                this.closeConnectionQuietly(connMetaData);
            }
        }
        return null;
    }
    
    private void checkInitializedSqlException() throws SQLException {
        if (!this.initialized) {
            throw new SQLException(this.getClass().getSimpleName() + " was not initialized properly");
        }
    }
    
    private void checkInitializedIllegalStateException() {
        if (!this.initialized) {
            throw new IllegalStateException(this.getClass().getSimpleName() + " was not initialized properly");
        }
    }
    
    static {
        JdbcPooledConnectionSource.logger = LoggerFactory.getLogger(JdbcPooledConnectionSource.class);
    }
    
    protected static class ConnectionMetaData
    {
        public final DatabaseConnection connection;
        private final long expiresMillis;
        private long lastUsed;
        
        public ConnectionMetaData(final DatabaseConnection connection, final long maxConnectionAgeMillis) {
            this.connection = connection;
            final long now = System.currentTimeMillis();
            if (maxConnectionAgeMillis > Long.MAX_VALUE - now) {
                this.expiresMillis = Long.MAX_VALUE;
            }
            else {
                this.expiresMillis = now + maxConnectionAgeMillis;
            }
            this.lastUsed = now;
        }
        
        public boolean isExpired(final long now) {
            return this.expiresMillis <= now;
        }
        
        public long getLastUsed() {
            return this.lastUsed;
        }
        
        public void noteUsed() {
            this.lastUsed = System.currentTimeMillis();
        }
        
        @Override
        public String toString() {
            return "#" + this.hashCode();
        }
    }
    
    private class ConnectionTester extends Thread
    {
        private Set<ConnectionMetaData> testedSet;
        
        private ConnectionTester() {
            this.testedSet = new HashSet<ConnectionMetaData>();
        }
        
        @Override
        public void run() {
            while (JdbcPooledConnectionSource.this.checkConnectionsEveryMillis > 0L) {
                try {
                    Thread.sleep(JdbcPooledConnectionSource.this.checkConnectionsEveryMillis);
                    if (!this.testConnections()) {
                        return;
                    }
                    continue;
                }
                catch (final InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
                break;
            }
        }
        
        private boolean testConnections() {
            this.testedSet.clear();
            final long now = System.currentTimeMillis();
            ConnectionMetaData connMetaData = null;
            boolean closeLast = false;
            while (true) {
                JdbcPooledConnectionSource.this.testLoopCount++;
                synchronized (JdbcPooledConnectionSource.this.lock) {
                    if (closeLast) {
                        if (connMetaData != null) {
                            JdbcPooledConnectionSource.this.closeConnectionQuietly(connMetaData);
                            connMetaData = null;
                        }
                        closeLast = false;
                    }
                    if (JdbcPooledConnectionSource.this.connFreeList == null) {
                        return false;
                    }
                    if (connMetaData != null) {
                        JdbcPooledConnectionSource.this.connFreeList.add(connMetaData);
                    }
                    if (JdbcPooledConnectionSource.this.connFreeList.isEmpty()) {
                        return true;
                    }
                    connMetaData = JdbcPooledConnectionSource.this.connFreeList.get(0);
                    if (this.testedSet.contains(connMetaData)) {
                        return true;
                    }
                    connMetaData = JdbcPooledConnectionSource.this.connFreeList.remove(0);
                    if (connMetaData.isExpired(now)) {
                        JdbcPooledConnectionSource.this.closeConnectionQuietly(connMetaData);
                        connMetaData = null;
                        continue;
                    }
                }
                if (JdbcPooledConnectionSource.this.testConnection(connMetaData)) {
                    this.testedSet.add(connMetaData);
                }
                else {
                    closeLast = true;
                }
            }
        }
    }
}

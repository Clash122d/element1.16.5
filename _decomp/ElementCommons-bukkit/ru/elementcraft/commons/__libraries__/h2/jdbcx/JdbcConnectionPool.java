// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.jdbcx;

import java.util.logging.Logger;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import javax.sql.ConnectionEvent;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.io.PrintWriter;
import javax.sql.PooledConnection;
import java.util.Queue;
import javax.sql.ConnectionPoolDataSource;
import javax.sql.ConnectionEventListener;
import javax.sql.DataSource;

public final class JdbcConnectionPool implements DataSource, ConnectionEventListener, JdbcConnectionPoolBackwardsCompat
{
    private static final int DEFAULT_TIMEOUT = 30;
    private static final int DEFAULT_MAX_CONNECTIONS = 10;
    private final ConnectionPoolDataSource dataSource;
    private final Queue<PooledConnection> recycledConnections;
    private PrintWriter logWriter;
    private volatile int maxConnections;
    private volatile int timeout;
    private AtomicInteger activeConnections;
    private AtomicBoolean isDisposed;
    
    private JdbcConnectionPool(final ConnectionPoolDataSource dataSource) {
        this.recycledConnections = new ConcurrentLinkedQueue<PooledConnection>();
        this.maxConnections = 10;
        this.timeout = 30;
        this.activeConnections = new AtomicInteger();
        this.isDisposed = new AtomicBoolean();
        this.dataSource = dataSource;
        if (dataSource != null) {
            try {
                this.logWriter = dataSource.getLogWriter();
            }
            catch (final SQLException ex) {}
        }
    }
    
    public static JdbcConnectionPool create(final ConnectionPoolDataSource connectionPoolDataSource) {
        return new JdbcConnectionPool(connectionPoolDataSource);
    }
    
    public static JdbcConnectionPool create(final String url, final String user, final String password) {
        final JdbcDataSource jdbcDataSource = new JdbcDataSource();
        jdbcDataSource.setURL(url);
        jdbcDataSource.setUser(user);
        jdbcDataSource.setPassword(password);
        return new JdbcConnectionPool(jdbcDataSource);
    }
    
    public void setMaxConnections(final int n) {
        if (n < 1) {
            throw new IllegalArgumentException("Invalid maxConnections value: " + n);
        }
        this.maxConnections = n;
    }
    
    public int getMaxConnections() {
        return this.maxConnections;
    }
    
    @Override
    public int getLoginTimeout() {
        return this.timeout;
    }
    
    @Override
    public void setLoginTimeout(int timeout) {
        if (timeout == 0) {
            timeout = 30;
        }
        this.timeout = timeout;
    }
    
    public void dispose() {
        this.isDisposed.set(true);
        PooledConnection pooledConnection;
        while ((pooledConnection = this.recycledConnections.poll()) != null) {
            this.closeConnection(pooledConnection);
        }
    }
    
    @Override
    public Connection getConnection() throws SQLException {
        final long n = System.nanoTime() + this.timeout * 1000000000L;
        int n2 = 0;
        do {
            if (this.activeConnections.incrementAndGet() <= this.maxConnections) {
                try {
                    return this.getConnectionNow();
                }
                catch (final Throwable t) {
                    this.activeConnections.decrementAndGet();
                    throw t;
                }
            }
            this.activeConnections.decrementAndGet();
            if (--n2 >= 0) {
                continue;
            }
            try {
                n2 = 3;
                Thread.sleep(1L);
            }
            catch (final InterruptedException ex) {
                Thread.currentThread().interrupt();
            }
        } while (System.nanoTime() - n <= 0L);
        throw new SQLException("Login timeout", "08001", 8001);
    }
    
    @Override
    public Connection getConnection(final String s, final String s2) {
        throw new UnsupportedOperationException();
    }
    
    private Connection getConnectionNow() throws SQLException {
        if (this.isDisposed.get()) {
            throw new IllegalStateException("Connection pool has been disposed.");
        }
        PooledConnection pooledConnection = this.recycledConnections.poll();
        if (pooledConnection == null) {
            pooledConnection = this.dataSource.getPooledConnection();
        }
        final Connection connection = pooledConnection.getConnection();
        pooledConnection.addConnectionEventListener(this);
        return connection;
    }
    
    private void recycleConnection(final PooledConnection pooledConnection) {
        final int decrementAndGet = this.activeConnections.decrementAndGet();
        if (decrementAndGet < 0) {
            this.activeConnections.incrementAndGet();
            throw new AssertionError();
        }
        if (!this.isDisposed.get() && decrementAndGet < this.maxConnections) {
            this.recycledConnections.add(pooledConnection);
            if (this.isDisposed.get()) {
                this.dispose();
            }
        }
        else {
            this.closeConnection(pooledConnection);
        }
    }
    
    private void closeConnection(final PooledConnection pooledConnection) {
        try {
            pooledConnection.close();
        }
        catch (final SQLException ex) {
            if (this.logWriter != null) {
                ex.printStackTrace(this.logWriter);
            }
        }
    }
    
    @Override
    public void connectionClosed(final ConnectionEvent connectionEvent) {
        final PooledConnection pooledConnection = (PooledConnection)connectionEvent.getSource();
        pooledConnection.removeConnectionEventListener(this);
        this.recycleConnection(pooledConnection);
    }
    
    @Override
    public void connectionErrorOccurred(final ConnectionEvent connectionEvent) {
    }
    
    public int getActiveConnections() {
        return this.activeConnections.get();
    }
    
    @Override
    public PrintWriter getLogWriter() {
        return this.logWriter;
    }
    
    @Override
    public void setLogWriter(final PrintWriter logWriter) {
        this.logWriter = logWriter;
    }
    
    @Override
    public <T> T unwrap(final Class<T> clazz) throws SQLException {
        try {
            if (this.isWrapperFor(clazz)) {
                return (T)this;
            }
            throw DbException.getInvalidValueException("iface", clazz);
        }
        catch (final Exception ex) {
            throw DbException.toSQLException(ex);
        }
    }
    
    @Override
    public boolean isWrapperFor(final Class<?> clazz) throws SQLException {
        return clazz != null && clazz.isAssignableFrom(this.getClass());
    }
    
    @Override
    public Logger getParentLogger() {
        return null;
    }
}

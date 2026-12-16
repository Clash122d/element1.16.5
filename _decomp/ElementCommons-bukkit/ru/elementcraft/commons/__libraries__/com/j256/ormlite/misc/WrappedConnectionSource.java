// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.misc;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.logger.LoggerFactory;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.db.DatabaseType;
import java.util.Iterator;
import java.sql.SQLException;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseConnection;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.logger.Logger;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.ConnectionSource;

public class WrappedConnectionSource implements ConnectionSource
{
    protected static final Logger logger;
    private final AtomicInteger connectionCount;
    protected final ConnectionSource cs;
    private final Map<DatabaseConnection, WrappedDatabaseConnection> wrappedConnections;
    protected boolean nextForceOkay;
    
    public WrappedConnectionSource(final ConnectionSource cs) {
        this.connectionCount = new AtomicInteger(0);
        this.wrappedConnections = new HashMap<DatabaseConnection, WrappedDatabaseConnection>();
        this.cs = cs;
    }
    
    @Override
    public DatabaseConnection getReadOnlyConnection(final String tableName) throws SQLException {
        final DatabaseConnection connection = this.cs.getReadOnlyConnection(tableName);
        this.connectionCount.incrementAndGet();
        final WrappedDatabaseConnection wrapped = new WrappedDatabaseConnection(connection);
        final DatabaseConnection proxy = wrapped.getDatabaseConnectionProxy();
        this.wrappedConnections.put(proxy, wrapped);
        WrappedConnectionSource.logger.trace("{}: got wrapped read-only DatabaseConnection '{}', count = {}", this, wrapped, this.connectionCount);
        return proxy;
    }
    
    @Override
    public DatabaseConnection getReadWriteConnection(final String tableName) throws SQLException {
        final DatabaseConnection connection = this.cs.getReadWriteConnection(tableName);
        this.connectionCount.incrementAndGet();
        final WrappedDatabaseConnection wrapped = new WrappedDatabaseConnection(connection);
        final DatabaseConnection proxy = wrapped.getDatabaseConnectionProxy();
        this.wrappedConnections.put(proxy, wrapped);
        WrappedConnectionSource.logger.trace("{}: got wrapped read-write DatabaseConnection '{}', count = {}", this, wrapped, this.connectionCount);
        return proxy;
    }
    
    @Override
    public void releaseConnection(final DatabaseConnection proxy) throws SQLException {
        final WrappedDatabaseConnection wrapped = this.wrappedConnections.remove(proxy);
        if (wrapped == null) {
            if (this.nextForceOkay) {
                return;
            }
            throw new SQLException("Tried to release unknown connection: " + proxy);
        }
        else {
            if (!wrapped.isAllStatementsClosed()) {
                throw new SQLException("Wrapped connection had open statements when released: " + wrapped);
            }
            this.cs.releaseConnection(wrapped.getDatabaseConnection());
            wrapped.close();
            this.connectionCount.decrementAndGet();
            WrappedConnectionSource.logger.trace("{}: released wrapped DatabaseConnection '{}', count = {}", this, wrapped, this.connectionCount);
        }
    }
    
    @Override
    public void close() throws Exception {
        this.cs.close();
        if (!this.isEverythingClosed()) {
            throw new SQLException("Wrapped connections were not fully closed when connection-source closed");
        }
        for (final WrappedDatabaseConnection wrapped : this.wrappedConnections.values()) {
            wrapped.close();
        }
        this.wrappedConnections.clear();
    }
    
    @Override
    public void closeQuietly() {
        IOUtils.closeQuietly(this);
    }
    
    public void forceOkay() {
        this.nextForceOkay = true;
    }
    
    public boolean isEverythingClosed() {
        if (this.nextForceOkay) {
            this.nextForceOkay = false;
            return true;
        }
        if (this.connectionCount.get() != 0) {
            WrappedConnectionSource.logger.error("{}: ConnectionSource has {} open connections", this, this.connectionCount);
            for (final WrappedDatabaseConnection wrapped : this.wrappedConnections.values()) {
                WrappedConnectionSource.logger.error("{}: still has wrapped DatabaseConnection '{}'", this, wrapped);
            }
            return false;
        }
        for (final WrappedDatabaseConnection wrapped : this.wrappedConnections.values()) {
            if (!wrapped.isAllStatementsClosed()) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public boolean saveSpecialConnection(final DatabaseConnection connection) throws SQLException {
        return this.cs.saveSpecialConnection(connection);
    }
    
    @Override
    public void clearSpecialConnection(final DatabaseConnection connection) {
        this.cs.clearSpecialConnection(connection);
    }
    
    @Override
    public DatabaseConnection getSpecialConnection(final String tableName) {
        return this.cs.getSpecialConnection(tableName);
    }
    
    @Override
    public DatabaseType getDatabaseType() {
        return this.cs.getDatabaseType();
    }
    
    @Override
    public boolean isOpen(final String tableName) {
        return this.cs.isOpen(tableName);
    }
    
    @Override
    public boolean isSingleConnection(final String tableName) {
        return this.cs.isSingleConnection(tableName);
    }
    
    public void setDatabaseType(final DatabaseType databaseType) {
        try {
            final Method method = this.cs.getClass().getMethod("setDatabaseType", DatabaseType.class);
            method.invoke(this.cs, databaseType);
        }
        catch (final Exception e) {
            throw new RuntimeException("Could not set database type", e);
        }
    }
    
    public int getConnectionCount() {
        return this.connectionCount.get();
    }
    
    static {
        logger = LoggerFactory.getLogger(WrappedConnectionSource.class);
    }
}

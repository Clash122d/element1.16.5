// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.jdbc;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.logger.LoggerFactory;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.misc.IOUtils;
import java.sql.DriverManager;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.jdbc.db.DatabaseTypeUtils;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseConnectionProxyFactory;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.db.DatabaseType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseConnection;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.logger.Logger;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.ConnectionSource;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.BaseConnectionSource;

public abstract class BaseJdbcConnectionSource extends BaseConnectionSource implements ConnectionSource
{
    protected static Logger logger;
    protected String url;
    protected DatabaseConnection connection;
    protected DatabaseType databaseType;
    protected boolean initialized;
    private static DatabaseConnectionProxyFactory connectionProxyFactory;
    
    public BaseJdbcConnectionSource() {
        this.initialized = false;
    }
    
    public BaseJdbcConnectionSource(final String url) throws SQLException {
        this(url, null, true);
    }
    
    public BaseJdbcConnectionSource(final String url, final DatabaseType databaseType) throws SQLException {
        this(url, databaseType, true);
    }
    
    protected BaseJdbcConnectionSource(final String url, final DatabaseType databaseType, final boolean initialize) throws SQLException {
        this.initialized = false;
        this.url = url;
        this.databaseType = databaseType;
        if (initialize) {
            this.initialize();
        }
    }
    
    protected abstract DatabaseConnection makeConnection(final Logger p0) throws SQLException;
    
    public void initialize() throws SQLException {
        if (this.initialized) {
            return;
        }
        if (this.url == null) {
            throw new SQLException("url was never set on " + this.getClass().getSimpleName());
        }
        if (this.databaseType == null) {
            this.databaseType = DatabaseTypeUtils.createDatabaseType(this.url);
        }
        this.databaseType.loadDriver();
        this.databaseType.setDriver(DriverManager.getDriver(this.url));
        this.initialized = true;
    }
    
    @Override
    public void close() throws Exception {
        if (!this.initialized) {
            throw new SQLException(this.getClass().getSimpleName() + " was not initialized properly");
        }
        if (this.connection != null) {
            this.connection.close();
            BaseJdbcConnectionSource.logger.debug("closed connection #{}", this.connection.hashCode());
            this.connection = null;
        }
    }
    
    @Override
    public void closeQuietly() {
        IOUtils.closeQuietly(this);
    }
    
    public String getUrl() {
        return this.url;
    }
    
    public void setUrl(final String url) {
        this.url = url;
    }
    
    @Override
    public DatabaseConnection getReadOnlyConnection(final String tableName) throws SQLException {
        if (!this.initialized) {
            throw new SQLException(this.getClass().getSimpleName() + " was not initialized properly");
        }
        return this.getReadWriteConnection(tableName);
    }
    
    @Override
    public DatabaseConnection getReadWriteConnection(final String tableName) throws SQLException {
        if (!this.initialized) {
            throw new SQLException(this.getClass().getSimpleName() + " was not initialized properly");
        }
        if (this.connection == null) {
            this.connection = this.makeConnection(BaseJdbcConnectionSource.logger);
            if (BaseJdbcConnectionSource.connectionProxyFactory != null) {
                this.connection = BaseJdbcConnectionSource.connectionProxyFactory.createProxy(this.connection);
            }
            return this.connection;
        }
        if (this.connection.isClosed()) {
            throw new SQLException("Connection has already been closed");
        }
        return this.connection;
    }
    
    @Override
    public void releaseConnection(final DatabaseConnection connection) throws SQLException {
        if (!this.initialized) {
            throw new SQLException(this.getClass().getSimpleName() + " was not initialized properly");
        }
    }
    
    @Override
    public boolean saveSpecialConnection(final DatabaseConnection connection) throws SQLException {
        return true;
    }
    
    @Override
    public void clearSpecialConnection(final DatabaseConnection connection) {
    }
    
    @Override
    public DatabaseType getDatabaseType() {
        if (!this.initialized) {
            throw new IllegalStateException(this.getClass().getSimpleName() + " was not initialized properly");
        }
        return this.databaseType;
    }
    
    @Override
    public boolean isOpen(final String tableName) {
        return this.connection != null;
    }
    
    @Override
    public boolean isSingleConnection(final String tableName) {
        return true;
    }
    
    public void setDatabaseType(final DatabaseType databaseType) {
        this.databaseType = databaseType;
    }
    
    public static void setDatabaseConnectionProxyFactory(final DatabaseConnectionProxyFactory connectionProxyFactory) {
        BaseJdbcConnectionSource.connectionProxyFactory = connectionProxyFactory;
    }
    
    static {
        BaseJdbcConnectionSource.logger = LoggerFactory.getLogger(BaseJdbcConnectionSource.class);
    }
}

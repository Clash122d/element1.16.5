// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.jdbc;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.logger.LoggerFactory;
import java.sql.Connection;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseConnection;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.misc.IOUtils;
import java.sql.DriverManager;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.jdbc.db.DatabaseTypeUtils;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.db.DatabaseType;
import javax.sql.DataSource;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.logger.Logger;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.ConnectionSource;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.BaseConnectionSource;

public class DataSourceConnectionSource extends BaseConnectionSource implements ConnectionSource
{
    private static Logger logger;
    private DataSource dataSource;
    private DatabaseType databaseType;
    private String databaseUrl;
    private boolean initialized;
    private boolean isSingleConnection;
    
    public DataSourceConnectionSource() {
    }
    
    public DataSourceConnectionSource(final DataSource dataSource, final String databaseUrl) throws SQLException {
        this.dataSource = dataSource;
        this.databaseUrl = databaseUrl;
        this.initialize();
    }
    
    public DataSourceConnectionSource(final DataSource dataSource, final DatabaseType databaseType) throws SQLException {
        this.dataSource = dataSource;
        this.databaseType = databaseType;
        this.initialize();
    }
    
    public void initialize() throws SQLException {
        if (this.initialized) {
            return;
        }
        if (this.dataSource == null) {
            throw new IllegalStateException("dataSource was never set on " + this.getClass().getSimpleName());
        }
        if (this.databaseType == null) {
            if (this.databaseUrl == null) {
                throw new IllegalStateException("either the databaseUri or the databaseType must be set on " + this.getClass().getSimpleName());
            }
            this.databaseType = DatabaseTypeUtils.createDatabaseType(this.databaseUrl);
        }
        this.databaseType.loadDriver();
        if (this.databaseUrl != null) {
            this.databaseType.setDriver(DriverManager.getDriver(this.databaseUrl));
        }
        DatabaseConnection jdbcConn1 = null;
        DatabaseConnection jdbcConn2 = null;
        try {
            final Connection conn1 = this.dataSource.getConnection();
            final Connection conn2 = this.dataSource.getConnection();
            if (conn1 == null || conn2 == null) {
                this.isSingleConnection = true;
            }
            else {
                jdbcConn1 = new JdbcDatabaseConnection(conn1);
                jdbcConn2 = new JdbcDatabaseConnection(conn2);
                this.isSingleConnection = this.isSingleConnection(jdbcConn1, jdbcConn2);
            }
        }
        finally {
            IOUtils.closeQuietly(jdbcConn1);
            IOUtils.closeQuietly(jdbcConn2);
        }
        this.initialized = true;
    }
    
    @Override
    public DatabaseConnection getReadOnlyConnection(final String tableName) throws SQLException {
        if (!this.initialized) {
            throw new SQLException(this.getClass().getSimpleName() + ".initialize() was not called");
        }
        return this.getReadWriteConnection(tableName);
    }
    
    public DatabaseConnection getReadOnlyConnection(final String tableName, final String username, final String password) throws SQLException {
        if (!this.initialized) {
            throw new SQLException(this.getClass().getSimpleName() + ".initialize() was not called");
        }
        return this.getReadWriteConnection(tableName, username, password);
    }
    
    @Override
    public DatabaseConnection getReadWriteConnection(final String tableName) throws SQLException {
        if (!this.initialized) {
            throw new SQLException(this.getClass().getSimpleName() + ".initialize() was not called");
        }
        final DatabaseConnection saved = this.getSavedConnection();
        if (saved != null) {
            return saved;
        }
        return new JdbcDatabaseConnection(this.dataSource.getConnection());
    }
    
    @Override
    public void releaseConnection(final DatabaseConnection connection) throws SQLException {
        if (!this.initialized) {
            throw new SQLException(this.getClass().getSimpleName() + ".initialize() was not called");
        }
        if (!this.isSavedConnection(connection)) {
            IOUtils.closeThrowSqlException(connection, "SQL connection");
        }
    }
    
    public DatabaseConnection getReadWriteConnection(final String tableName, final String username, final String password) throws SQLException {
        if (!this.initialized) {
            throw new SQLException(this.getClass().getSimpleName() + ".initialize() was not called");
        }
        final DatabaseConnection saved = this.getSavedConnection();
        if (saved != null) {
            return saved;
        }
        return new JdbcDatabaseConnection(this.dataSource.getConnection(username, password));
    }
    
    @Override
    public boolean saveSpecialConnection(final DatabaseConnection connection) throws SQLException {
        return this.saveSpecial(connection);
    }
    
    @Override
    public void clearSpecialConnection(final DatabaseConnection connection) {
        this.clearSpecial(connection, DataSourceConnectionSource.logger);
    }
    
    @Override
    public void close() throws Exception {
        if (!this.initialized) {
            throw new SQLException(this.getClass().getSimpleName() + ".initialize() was not called");
        }
    }
    
    @Override
    public void closeQuietly() {
        IOUtils.closeQuietly(this);
    }
    
    @Override
    public DatabaseType getDatabaseType() {
        if (!this.initialized) {
            throw new IllegalStateException(this.getClass().getSimpleName() + ".initialize() was not called");
        }
        return this.databaseType;
    }
    
    @Override
    public boolean isOpen(final String tableName) {
        return true;
    }
    
    @Override
    public boolean isSingleConnection(final String tableName) {
        return this.isSingleConnection;
    }
    
    public void setDataSource(final DataSource dataSource) {
        this.dataSource = dataSource;
    }
    
    public void setDatabaseType(final DatabaseType databaseType) {
        this.databaseType = databaseType;
    }
    
    public void setDatabaseUrl(final String databaseUrl) {
        this.databaseUrl = databaseUrl;
    }
    
    static {
        DataSourceConnectionSource.logger = LoggerFactory.getLogger(DataSourceConnectionSource.class);
    }
}

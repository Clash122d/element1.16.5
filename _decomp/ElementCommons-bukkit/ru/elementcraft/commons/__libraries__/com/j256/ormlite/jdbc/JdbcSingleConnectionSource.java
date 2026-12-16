// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.jdbc;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseConnection;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.logger.Logger;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.db.DatabaseType;
import java.sql.Connection;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.ConnectionSource;

public class JdbcSingleConnectionSource extends BaseJdbcConnectionSource implements ConnectionSource
{
    private Connection sqlConnection;
    
    public JdbcSingleConnectionSource() {
    }
    
    public JdbcSingleConnectionSource(final String url, final Connection sqlConnection) throws SQLException {
        this(url, null, sqlConnection);
    }
    
    public JdbcSingleConnectionSource(final String url, final DatabaseType databaseType, final Connection sqlConnection) throws SQLException {
        super(url, databaseType, false);
        this.sqlConnection = sqlConnection;
        this.initialize();
    }
    
    @Override
    public void close() {
    }
    
    @Override
    public void closeQuietly() {
    }
    
    public void setSqlConnection(final Connection sqlConnection) {
        this.sqlConnection = sqlConnection;
    }
    
    @Override
    protected DatabaseConnection makeConnection(final Logger logger) {
        return new JdbcDatabaseConnection(this.sqlConnection);
    }
}

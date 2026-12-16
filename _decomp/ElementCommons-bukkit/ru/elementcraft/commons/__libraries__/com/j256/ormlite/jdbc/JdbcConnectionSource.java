// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.jdbc;

import java.sql.DriverManager;
import java.util.Properties;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseConnection;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.logger.Logger;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.db.DatabaseType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.ConnectionSource;

public class JdbcConnectionSource extends BaseJdbcConnectionSource implements ConnectionSource
{
    private String username;
    private String password;
    private Integer loginTimeoutSecs;
    
    public JdbcConnectionSource() {
    }
    
    public JdbcConnectionSource(final String url) throws SQLException {
        this(url, null, null, null);
    }
    
    public JdbcConnectionSource(final String url, final DatabaseType databaseType) throws SQLException {
        this(url, null, null, databaseType);
    }
    
    public JdbcConnectionSource(final String url, final String username, final String password) throws SQLException {
        this(url, username, password, null);
    }
    
    public JdbcConnectionSource(final String url, final String username, final String password, final DatabaseType databaseType) throws SQLException {
        super(url, databaseType, false);
        this.username = username;
        this.password = password;
        this.initialize();
    }
    
    public void setUsername(final String username) {
        this.username = username;
    }
    
    public void setPassword(final String password) {
        this.password = password;
    }
    
    public void setLoginTimeoutSecs(final Integer loginTimeoutSecs) {
        this.loginTimeoutSecs = loginTimeoutSecs;
    }
    
    @Override
    protected DatabaseConnection makeConnection(final Logger logger) throws SQLException {
        final Properties properties = new Properties();
        if (this.username != null) {
            properties.setProperty("user", this.username);
        }
        if (this.password != null) {
            properties.setProperty("password", this.password);
        }
        if (this.loginTimeoutSecs != null) {
            DriverManager.setLoginTimeout(this.loginTimeoutSecs);
        }
        final DatabaseConnection connection = new JdbcDatabaseConnection(DriverManager.getConnection(this.url, properties));
        connection.setAutoCommit(true);
        logger.debug("opened connection to {} got #{}", this.url, connection.hashCode());
        return connection;
    }
}

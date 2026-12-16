// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc;

import javax.sql.XAConnection;
import javax.sql.ConnectionEvent;
import javax.sql.ConnectionEventListener;
import javax.sql.PooledConnection;
import java.util.logging.Logger;
import java.sql.DriverManager;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.SQLException;
import javax.sql.XADataSource;
import javax.sql.ConnectionPoolDataSource;
import javax.sql.DataSource;

public class MariaDbDataSource implements DataSource, ConnectionPoolDataSource, XADataSource
{
    private Configuration conf;
    private String url;
    private String user;
    private String password;
    private Integer loginTimeout;
    
    public MariaDbDataSource() {
        this.conf = null;
        this.url = null;
        this.user = null;
        this.password = null;
        this.loginTimeout = null;
    }
    
    public MariaDbDataSource(final String url) throws SQLException {
        this.conf = null;
        this.url = null;
        this.user = null;
        this.password = null;
        this.loginTimeout = null;
        if (Configuration.acceptsUrl(url)) {
            this.url = url;
            return;
        }
        throw new SQLException(String.format("Wrong mariaDB url: %s", url));
    }
    
    private void config() throws SQLException {
        if (this.url == null) {
            throw new SQLException("url not set");
        }
        this.conf = Configuration.parse(this.url);
        if (this.loginTimeout != null) {
            this.conf.connectTimeout(this.loginTimeout * 1000);
        }
        if (this.user != null || this.password != null) {
            this.conf = this.conf.clone(this.user, this.password);
        }
        if (this.user != null) {
            this.user = this.conf.user();
        }
        if (this.password != null) {
            this.password = this.conf.password();
        }
    }
    
    @Override
    public Connection getConnection() throws SQLException {
        if (this.conf == null) {
            this.config();
        }
        return Driver.connect(this.conf);
    }
    
    @Override
    public Connection getConnection(final String username, final String password) throws SQLException {
        if (this.conf == null) {
            this.config();
        }
        final Configuration conf = this.conf.clone(username, password);
        return Driver.connect(conf);
    }
    
    @Override
    public <T> T unwrap(final Class<T> iface) throws SQLException {
        if (this.isWrapperFor(iface)) {
            return iface.cast(this);
        }
        throw new SQLException("Datasource is not a wrapper for " + iface.getName());
    }
    
    @Override
    public boolean isWrapperFor(final Class<?> iface) {
        return iface.isInstance(this);
    }
    
    @Override
    public PrintWriter getLogWriter() {
        return null;
    }
    
    @Override
    public void setLogWriter(final PrintWriter out) {
    }
    
    @Override
    public int getLoginTimeout() {
        if (this.loginTimeout != null) {
            return this.loginTimeout;
        }
        if (this.conf != null) {
            return this.conf.connectTimeout() / 1000;
        }
        return (DriverManager.getLoginTimeout() > 0) ? DriverManager.getLoginTimeout() : 30;
    }
    
    @Override
    public void setLoginTimeout(final int seconds) throws SQLException {
        this.loginTimeout = seconds;
        if (this.conf != null) {
            this.config();
        }
    }
    
    @Override
    public Logger getParentLogger() {
        return null;
    }
    
    @Override
    public PooledConnection getPooledConnection() throws SQLException {
        if (this.conf == null) {
            this.config();
        }
        final ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.Connection conn = Driver.connect(this.conf);
        final MariaDbPoolConnection poolConnection = this.conf.pinGlobalTxToPhysicalConnection() ? new MariaDbPoolPinnedConnection(conn) : new MariaDbPoolConnection(conn);
        this.setConnectionCloseListener(poolConnection);
        return poolConnection;
    }
    
    @Override
    public PooledConnection getPooledConnection(final String username, final String password) throws SQLException {
        if (this.conf == null) {
            this.config();
        }
        final Configuration conf = this.conf.clone(username, password);
        final ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.Connection conn = Driver.connect(conf);
        final MariaDbPoolConnection poolConnection = conf.pinGlobalTxToPhysicalConnection() ? new MariaDbPoolPinnedConnection(conn) : new MariaDbPoolConnection(conn);
        this.setConnectionCloseListener(poolConnection);
        return poolConnection;
    }
    
    private void setConnectionCloseListener(final MariaDbPoolConnection mariaDbPoolConnection) {
        mariaDbPoolConnection.addConnectionEventListener(new ConnectionEventListener() {
            @Override
            public void connectionClosed(final ConnectionEvent event) {
                try {
                    mariaDbPoolConnection.realClose();
                }
                catch (final SQLException e) {
                    throw new RuntimeException(e);
                }
            }
            
            @Override
            public void connectionErrorOccurred(final ConnectionEvent event) {
            }
        });
    }
    
    @Override
    public XAConnection getXAConnection() throws SQLException {
        return (MariaDbPoolConnection)this.getPooledConnection();
    }
    
    @Override
    public XAConnection getXAConnection(final String username, final String password) throws SQLException {
        return (MariaDbPoolConnection)this.getPooledConnection(username, password);
    }
    
    public String getUrl() {
        if (this.conf == null) {
            return this.url;
        }
        return this.conf.initialUrl();
    }
    
    public void setUrl(final String url) throws SQLException {
        if (Configuration.acceptsUrl(url)) {
            this.url = url;
            this.config();
            return;
        }
        throw new SQLException(String.format("Wrong mariaDB url: %s", url));
    }
    
    public String getUser() {
        return this.user;
    }
    
    public void setUser(final String user) throws SQLException {
        this.user = user;
        if (this.conf != null) {
            this.config();
        }
    }
    
    public void setPassword(final String password) throws SQLException {
        this.password = password;
        if (this.conf != null) {
            this.config();
        }
    }
}

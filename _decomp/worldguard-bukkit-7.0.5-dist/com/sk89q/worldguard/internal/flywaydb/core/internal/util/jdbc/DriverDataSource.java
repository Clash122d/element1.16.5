// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.internal.flywaydb.core.internal.util.jdbc;

import java.lang.reflect.Method;
import java.util.logging.Logger;
import java.io.PrintWriter;
import java.lang.reflect.InvocationHandler;
import java.sql.Statement;
import java.lang.reflect.Proxy;
import java.util.Properties;
import java.sql.SQLException;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.FeatureDetector;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.ClassUtils;
import com.sk89q.worldguard.internal.flywaydb.core.api.FlywayException;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.StringUtils;
import java.sql.Connection;
import java.sql.Driver;
import javax.sql.DataSource;

public class DriverDataSource implements DataSource
{
    private final Driver driver;
    private final String url;
    private final String user;
    private final String password;
    private final String[] initSqls;
    private final ClassLoader classLoader;
    private boolean singleConnectionMode;
    private Connection singleConnection;
    
    public DriverDataSource(final ClassLoader classLoader, String driverClass, final String url, final String user, final String password, final String... initSqls) throws FlywayException {
        if (!StringUtils.hasText(url)) {
            throw new FlywayException("Missing required JDBC URL. Unable to create DataSource!");
        }
        if (!url.toLowerCase().startsWith("jdbc:")) {
            throw new FlywayException("Invalid JDBC URL (should start with jdbc:) : " + url);
        }
        this.classLoader = classLoader;
        this.url = url;
        if (!StringUtils.hasLength(driverClass)) {
            driverClass = this.detectDriverForUrl(url);
            if (!StringUtils.hasLength(driverClass)) {
                throw new FlywayException("Unable to autodetect Jdbc driver for url: " + url);
            }
        }
        try {
            this.driver = ClassUtils.instantiate(driverClass, classLoader);
        }
        catch (final Exception e) {
            throw new FlywayException("Unable to instantiate jdbc driver: " + driverClass, e);
        }
        this.user = user;
        this.password = password;
        this.initSqls = initSqls;
    }
    
    private String detectDriverForUrl(final String url) {
        if (url.startsWith("jdbc:db2:")) {
            return "com.ibm.db2.jcc.DB2Driver";
        }
        if (url.startsWith("jdbc:derby:")) {
            return "org.apache.derby.jdbc.EmbeddedDriver";
        }
        if (url.startsWith("jdbc:h2:")) {
            return "org.h2.Driver";
        }
        if (url.startsWith("jdbc:hsqldb:")) {
            return "org.hsqldb.jdbcDriver";
        }
        if (url.startsWith("jdbc:sqlite:")) {
            this.singleConnectionMode = true;
            if (new FeatureDetector(this.classLoader).isAndroidAvailable()) {
                return "org.sqldroid.SQLDroidDriver";
            }
            return "org.sqlite.JDBC";
        }
        else {
            if (url.startsWith("jdbc:sqldroid:")) {
                return "org.sqldroid.SQLDroidDriver";
            }
            if (url.startsWith("jdbc:mysql:")) {
                return "com.mysql.jdbc.Driver";
            }
            if (url.startsWith("jdbc:mariadb:")) {
                return "org.mariadb.jdbc.Driver";
            }
            if (url.startsWith("jdbc:google:")) {
                return "com.google.appengine.api.rdbms.AppEngineDriver";
            }
            if (url.startsWith("jdbc:oracle:")) {
                return "oracle.jdbc.OracleDriver";
            }
            if (url.startsWith("jdbc:postgresql:")) {
                return "org.postgresql.Driver";
            }
            if (url.startsWith("jdbc:jtds:")) {
                return "net.sourceforge.jtds.jdbc.Driver";
            }
            if (url.startsWith("jdbc:sqlserver:")) {
                return "com.microsoft.sqlserver.jdbc.SQLServerDriver";
            }
            return null;
        }
    }
    
    public Driver getDriver() {
        return this.driver;
    }
    
    public String getUrl() {
        return this.url;
    }
    
    public String getUser() {
        return this.user;
    }
    
    public String getPassword() {
        return this.password;
    }
    
    public String[] getInitSqls() {
        return this.initSqls;
    }
    
    @Override
    public Connection getConnection() throws SQLException {
        return this.getConnectionFromDriver(this.getUser(), this.getPassword());
    }
    
    @Override
    public Connection getConnection(final String username, final String password) throws SQLException {
        return this.getConnectionFromDriver(username, password);
    }
    
    protected Connection getConnectionFromDriver(final String username, final String password) throws SQLException {
        if (this.singleConnectionMode && this.singleConnection != null) {
            return this.singleConnection;
        }
        final Properties props = new Properties();
        if (username != null) {
            props.setProperty("user", username);
        }
        if (password != null) {
            props.setProperty("password", password);
        }
        Connection connection;
        try {
            connection = this.driver.connect(this.url, props);
        }
        catch (final SQLException e) {
            throw new FlywayException("Unable to obtain Jdbc connection from DataSource (" + this.url + ") for user '" + this.user + "'", e);
        }
        for (final String initSql : this.initSqls) {
            Statement statement = null;
            try {
                statement = connection.createStatement();
                statement.execute(initSql);
            }
            finally {
                JdbcUtils.closeStatement(statement);
            }
        }
        if (this.singleConnectionMode) {
            final InvocationHandler suppressCloseHandler = new SuppressCloseHandler(connection);
            this.singleConnection = (Connection)Proxy.newProxyInstance(this.classLoader, new Class[] { Connection.class }, suppressCloseHandler);
        }
        return connection;
    }
    
    @Override
    public int getLoginTimeout() throws SQLException {
        return 0;
    }
    
    @Override
    public void setLoginTimeout(final int timeout) throws SQLException {
        throw new UnsupportedOperationException("setLoginTimeout");
    }
    
    @Override
    public PrintWriter getLogWriter() {
        throw new UnsupportedOperationException("getLogWriter");
    }
    
    @Override
    public void setLogWriter(final PrintWriter pw) throws SQLException {
        throw new UnsupportedOperationException("setLogWriter");
    }
    
    @Override
    public <T> T unwrap(final Class<T> iface) throws SQLException {
        throw new UnsupportedOperationException("unwrap");
    }
    
    @Override
    public boolean isWrapperFor(final Class<?> iface) throws SQLException {
        return DataSource.class.equals(iface);
    }
    
    @Override
    public Logger getParentLogger() {
        throw new UnsupportedOperationException("getParentLogger");
    }
    
    public void close() {
        JdbcUtils.closeConnection(this.singleConnection);
        this.singleConnection = null;
    }
    
    private static class SuppressCloseHandler implements InvocationHandler
    {
        private final Connection connection;
        
        public SuppressCloseHandler(final Connection connection) {
            this.connection = connection;
        }
        
        @Override
        public Object invoke(final Object proxy, final Method method, final Object[] args) throws Throwable {
            if (!"close".equals(method.getName())) {
                return method.invoke(this.connection, args);
            }
            return null;
        }
    }
}

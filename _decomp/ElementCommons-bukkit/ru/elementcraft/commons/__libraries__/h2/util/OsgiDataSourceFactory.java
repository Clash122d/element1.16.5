// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.util;

import java.util.Dictionary;
import ru.elementcraft.commons.__libraries__.h2.engine.Constants;
import java.util.Hashtable;
import ru.elementcraft.commons.__libraries__.org.osgi.framework.BundleContext;
import java.util.Iterator;
import java.sql.SQLFeatureNotSupportedException;
import javax.sql.XADataSource;
import javax.sql.ConnectionPoolDataSource;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.h2.jdbcx.JdbcDataSource;
import java.util.Map;
import javax.sql.DataSource;
import java.util.Properties;
import ru.elementcraft.commons.__libraries__.h2.Driver;
import ru.elementcraft.commons.__libraries__.org.osgi.service.jdbc.DataSourceFactory;

public class OsgiDataSourceFactory implements DataSourceFactory
{
    private final Driver driver;
    
    public OsgiDataSourceFactory(final Driver driver) {
        this.driver = driver;
    }
    
    public DataSource createDataSource(final Properties t) throws SQLException {
        final Properties properties = new Properties();
        if (t != null) {
            properties.putAll(t);
        }
        rejectUnsupportedOptions(properties);
        rejectPoolingOptions(properties);
        final JdbcDataSource jdbcDataSource = new JdbcDataSource();
        setupH2DataSource(jdbcDataSource, properties);
        return jdbcDataSource;
    }
    
    public ConnectionPoolDataSource createConnectionPoolDataSource(final Properties t) throws SQLException {
        final Properties properties = new Properties();
        if (t != null) {
            properties.putAll(t);
        }
        rejectUnsupportedOptions(properties);
        rejectPoolingOptions(properties);
        final JdbcDataSource jdbcDataSource = new JdbcDataSource();
        setupH2DataSource(jdbcDataSource, properties);
        return jdbcDataSource;
    }
    
    public XADataSource createXADataSource(final Properties t) throws SQLException {
        final Properties properties = new Properties();
        if (t != null) {
            properties.putAll(t);
        }
        rejectUnsupportedOptions(properties);
        rejectPoolingOptions(properties);
        final JdbcDataSource jdbcDataSource = new JdbcDataSource();
        setupH2DataSource(jdbcDataSource, properties);
        return jdbcDataSource;
    }
    
    public java.sql.Driver createDriver(final Properties properties) throws SQLException {
        if (properties != null && !properties.isEmpty()) {
            throw new SQLException();
        }
        return this.driver;
    }
    
    private static void rejectUnsupportedOptions(final Properties properties) throws SQLFeatureNotSupportedException {
        if (properties.containsKey("roleName")) {
            throw new SQLFeatureNotSupportedException("The roleName property is not supported by H2");
        }
        if (properties.containsKey("dataSourceName")) {
            throw new SQLFeatureNotSupportedException("The dataSourceName property is not supported by H2");
        }
    }
    
    private static void setupH2DataSource(final JdbcDataSource jdbcDataSource, final Properties properties) {
        if (properties.containsKey("user")) {
            jdbcDataSource.setUser((String)properties.remove("user"));
        }
        if (properties.containsKey("password")) {
            jdbcDataSource.setPassword((String)properties.remove("password"));
        }
        if (properties.containsKey("description")) {
            jdbcDataSource.setDescription((String)properties.remove("description"));
        }
        final StringBuilder sb = new StringBuilder();
        if (properties.containsKey("url")) {
            sb.append(properties.remove("url"));
            properties.remove("networkProtocol");
            properties.remove("serverName");
            properties.remove("portNumber");
            properties.remove("databaseName");
        }
        else {
            sb.append("jdbc:h2:");
            String str = "";
            if (properties.containsKey("networkProtocol")) {
                str = (String)properties.remove("networkProtocol");
                sb.append(str).append(":");
            }
            if (properties.containsKey("serverName")) {
                sb.append("//").append(properties.remove("serverName"));
                if (properties.containsKey("portNumber")) {
                    sb.append(":").append(properties.remove("portNumber"));
                }
                sb.append("/");
            }
            else if (properties.containsKey("portNumber")) {
                sb.append("//localhost:").append(properties.remove("portNumber")).append("/");
            }
            else if (str.equals("tcp") || str.equals("ssl")) {
                sb.append("//localhost/");
            }
            if (properties.containsKey("databaseName")) {
                sb.append(properties.remove("databaseName"));
            }
        }
        for (final Object next : properties.keySet()) {
            sb.append(";").append(next).append("=").append(properties.get(next));
        }
        if (sb.length() > "jdbc:h2:".length()) {
            jdbcDataSource.setURL(sb.toString());
        }
    }
    
    private static void rejectPoolingOptions(final Properties properties) throws SQLFeatureNotSupportedException {
        if (properties.containsKey("initialPoolSize") || properties.containsKey("maxIdleTime") || properties.containsKey("maxPoolSize") || properties.containsKey("maxStatements") || properties.containsKey("minPoolSize") || properties.containsKey("propertyCycle")) {
            throw new SQLFeatureNotSupportedException("Pooling properties are not supported by H2");
        }
    }
    
    static void registerService(final BundleContext bundleContext, final Driver driver) {
        final Hashtable hashtable = new Hashtable();
        hashtable.put("osgi.jdbc.driver.class", Driver.class.getName());
        hashtable.put("osgi.jdbc.driver.name", "H2 JDBC Driver");
        hashtable.put("osgi.jdbc.driver.version", Constants.FULL_VERSION);
        bundleContext.registerService(DataSourceFactory.class.getName(), (Object)new OsgiDataSourceFactory(driver), (Dictionary)hashtable);
    }
}

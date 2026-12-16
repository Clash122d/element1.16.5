// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb;

import java.sql.DriverManager;
import java.sql.SQLFeatureNotSupportedException;
import java.util.logging.Logger;
import net.skinsrestorer.shadow.mariadb.util.VersionFactory;
import java.lang.reflect.Field;
import java.util.List;
import java.io.InputStream;
import java.util.ArrayList;
import java.io.IOException;
import java.sql.DriverPropertyInfo;
import net.skinsrestorer.shadow.mariadb.pool.Pools;
import java.util.Properties;
import java.util.Iterator;
import java.sql.SQLException;
import net.skinsrestorer.shadow.mariadb.client.Client;
import net.skinsrestorer.shadow.mariadb.client.impl.StandardClient;
import net.skinsrestorer.shadow.mariadb.client.impl.ReplayClient;
import net.skinsrestorer.shadow.mariadb.client.impl.MultiPrimaryReplicaClient;
import net.skinsrestorer.shadow.mariadb.client.impl.MultiPrimaryClient;
import java.util.concurrent.locks.ReentrantLock;

public final class Driver implements java.sql.Driver
{
    public static Connection connect(final Configuration configuration) throws SQLException {
        final ReentrantLock lock = new ReentrantLock();
        Client client = null;
        switch (configuration.haMode()) {
            case LOADBALANCE:
            case SEQUENTIAL: {
                client = new MultiPrimaryClient(configuration, lock);
                break;
            }
            case REPLICATION: {
                client = new MultiPrimaryReplicaClient(configuration, lock);
                break;
            }
            default: {
                final ClientInstance<Configuration, HostAddress, ReentrantLock, Boolean, Client> clientInstance = (ClientInstance<Configuration, HostAddress, ReentrantLock, Boolean, Client>)(configuration.transactionReplay() ? ReplayClient::new : StandardClient::new);
                if (configuration.addresses().isEmpty()) {
                    client = clientInstance.apply(configuration, null, lock, false);
                    break;
                }
                SQLException lastException = null;
                for (final HostAddress host : configuration.addresses()) {
                    try {
                        client = clientInstance.apply(configuration, host, lock, false);
                        return new Connection(configuration, lock, client);
                    }
                    catch (final SQLException e) {
                        lastException = e;
                        continue;
                    }
                    break;
                }
                throw lastException;
            }
        }
        return new Connection(configuration, lock, client);
    }
    
    @Override
    public Connection connect(final String url, final Properties props) throws SQLException {
        final Configuration configuration = Configuration.parse(url, props);
        if (configuration == null) {
            return null;
        }
        if (configuration.pool()) {
            return Pools.retrievePool(configuration).getPoolConnection().getConnection();
        }
        return connect(configuration);
    }
    
    @Override
    public boolean acceptsURL(final String url) {
        return Configuration.acceptsUrl(url);
    }
    
    @Override
    public DriverPropertyInfo[] getPropertyInfo(final String url, final Properties info) throws SQLException {
        final Configuration conf = Configuration.parse(url, info);
        if (conf == null) {
            return new DriverPropertyInfo[0];
        }
        final Properties propDesc = new Properties();
        try (final InputStream inputStream = Driver.class.getClassLoader().getResourceAsStream("driver.properties")) {
            propDesc.load(inputStream);
        }
        catch (final IOException ex) {}
        final List<DriverPropertyInfo> props = new ArrayList<DriverPropertyInfo>();
        for (final Field field : Configuration.Builder.class.getDeclaredFields()) {
            if (!field.getName().startsWith("_")) {
                try {
                    final Field fieldConf = Configuration.class.getDeclaredField(field.getName());
                    fieldConf.setAccessible(true);
                    final Object obj = fieldConf.get(conf);
                    final String value = (obj == null) ? null : obj.toString();
                    final DriverPropertyInfo propertyInfo = new DriverPropertyInfo(field.getName(), value);
                    propertyInfo.description = (String)((value == null) ? "" : propDesc.get(field.getName()));
                    propertyInfo.required = false;
                    props.add(propertyInfo);
                }
                catch (final IllegalAccessException | NoSuchFieldException ex2) {}
            }
        }
        return props.toArray(new DriverPropertyInfo[0]);
    }
    
    @Override
    public int getMajorVersion() {
        return VersionFactory.getInstance().getMajorVersion();
    }
    
    @Override
    public int getMinorVersion() {
        return VersionFactory.getInstance().getMinorVersion();
    }
    
    @Override
    public boolean jdbcCompliant() {
        return true;
    }
    
    @Override
    public Logger getParentLogger() throws SQLFeatureNotSupportedException {
        throw new SQLFeatureNotSupportedException("Use logging parameters for enabling logging.");
    }
    
    static {
        try {
            DriverManager.registerDriver(new Driver());
        }
        catch (final SQLException ex) {}
    }
    
    @FunctionalInterface
    private interface ClientInstance<T, U, V, W, R>
    {
        R apply(final T p0, final U p1, final V p2, final W p3) throws SQLException;
    }
}

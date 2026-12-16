// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc;

import java.sql.DriverManager;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.sql.SQLFeatureNotSupportedException;
import java.util.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.util.VersionFactory;
import java.lang.reflect.Method;
import java.lang.reflect.Field;
import java.util.List;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.io.IOException;
import java.sql.DriverPropertyInfo;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.pool.Pools;
import java.util.Properties;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Client;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.impl.StandardClient;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.impl.ReplayClient;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.impl.MultiPrimaryReplicaClient;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.impl.MultiPrimaryClient;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.export.HaMode;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.util.ClosableLock;
import java.util.Map;
import java.util.regex.Pattern;

public final class Driver implements java.sql.Driver
{
    private static final Pattern identifierPattern;
    private static final Pattern escapePattern;
    private static final Map<String, String> mapper;
    
    public static Connection connect(final Configuration configuration) throws SQLException {
        final ClosableLock lock = new ClosableLock();
        if (configuration.haMode() != HaMode.NONE) {
            final Client client = configuration.havePrimaryHostOnly() ? new MultiPrimaryClient(configuration, lock) : new MultiPrimaryReplicaClient(configuration, lock);
            return new Connection(configuration, lock, client);
        }
        final ClientInstance<Configuration, HostAddress, ClosableLock, Boolean, Client> clientInstance = (ClientInstance<Configuration, HostAddress, ClosableLock, Boolean, Client>)(configuration.transactionReplay() ? ReplayClient::new : StandardClient::new);
        if (configuration.addresses().isEmpty()) {
            throw new SQLException("host, pipe or local socket must be set to connect socket");
        }
        SQLException lastException = null;
        for (final HostAddress host : configuration.addresses()) {
            try {
                final Client client2 = clientInstance.apply(configuration, host, lock, false);
                return new Connection(configuration, lock, client2);
            }
            catch (final SQLException e) {
                lastException = e;
                continue;
            }
            break;
        }
        throw lastException;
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
                    final Method getterMethod = Configuration.class.getDeclaredMethod(field.getName(), (Class<?>[])new Class[0]);
                    final Object obj = getterMethod.invoke(conf, new Object[0]);
                    final String value = (obj == null) ? null : obj.toString();
                    final DriverPropertyInfo propertyInfo = new DriverPropertyInfo(field.getName(), value);
                    propertyInfo.description = (String)((value == null) ? "" : propDesc.get(field.getName()));
                    propertyInfo.required = false;
                    props.add(propertyInfo);
                }
                catch (final IllegalAccessException | InvocationTargetException | NoSuchMethodException ex2) {}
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
    
    public static String enquoteIdentifier(String identifier, final boolean alwaysQuote) throws SQLException {
        final int len = identifier.length();
        if (isSimpleIdentifier(identifier)) {
            if (len < 1 || len > 64) {
                throw new SQLException("Invalid identifier length");
            }
            if (alwaysQuote) {
                return "`" + identifier + "`";
            }
            for (int i = 0; i < identifier.length(); ++i) {
                if (!Character.isDigit(identifier.charAt(i))) {
                    return identifier;
                }
            }
            return "`" + identifier + "`";
        }
        else {
            if (identifier.contains("\u0000")) {
                throw new SQLException("Invalid name - containing u0000 character", "42000");
            }
            if (identifier.matches("^`.+`$")) {
                identifier = identifier.substring(1, identifier.length() - 1);
            }
            if (len < 1 || len > 64) {
                throw new SQLException("Invalid identifier length");
            }
            return "`" + identifier.replace("`", "``") + "`";
        }
    }
    
    public static String enquoteLiteral(final String val) {
        final Matcher matcher = Driver.escapePattern.matcher(val);
        final StringBuffer escapedVal = new StringBuffer("'");
        while (matcher.find()) {
            matcher.appendReplacement(escapedVal, Driver.mapper.get(matcher.group()));
        }
        matcher.appendTail(escapedVal);
        escapedVal.append("'");
        return escapedVal.toString();
    }
    
    public static boolean isSimpleIdentifier(final String identifier) {
        return identifier != null && !identifier.isEmpty() && Driver.identifierPattern.matcher(identifier).matches();
    }
    
    static {
        identifierPattern = Pattern.compile("[0-9a-zA-Z$_\\u0080-\\uFFFF]*", 64);
        escapePattern = Pattern.compile("[\u0000'\"\b\n\r\t\u001a\\\\]");
        mapper = new HashMap<String, String>();
        try {
            DriverManager.registerDriver(new Driver());
        }
        catch (final SQLException ex) {}
        Driver.mapper.put("\u0000", "\\0");
        Driver.mapper.put("'", "\\\\'");
        Driver.mapper.put("\"", "\\\\\"");
        Driver.mapper.put("\b", "\\\\b");
        Driver.mapper.put("\n", "\\\\n");
        Driver.mapper.put("\r", "\\\\r");
        Driver.mapper.put("\t", "\\\\t");
        Driver.mapper.put("\u001a", "\\\\Z");
        Driver.mapper.put("\\", "\\\\");
    }
    
    @FunctionalInterface
    private interface ClientInstance<T, U, V, W, R>
    {
        R apply(final T p0, final U p1, final V p2, final W p3) throws SQLException;
    }
}

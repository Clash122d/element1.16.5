// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2;

import java.sql.DriverManager;
import java.util.logging.Logger;
import java.sql.DriverPropertyInfo;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.h2.jdbc.JdbcConnection;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.util.Properties;
import java.sql.Connection;

public class Driver implements java.sql.Driver, JdbcDriverBackwardsCompat
{
    private static final Driver INSTANCE;
    private static final String DEFAULT_URL = "jdbc:default:connection";
    private static final ThreadLocal<Connection> DEFAULT_CONNECTION;
    private static boolean registered;
    
    @Override
    public Connection connect(final String s, final Properties properties) throws SQLException {
        if (s == null) {
            throw DbException.getJdbcSQLException(90046, null, "jdbc:h2:{ {.|mem:}[name] | [file:]fileName | {tcp|ssl}:[//]server[:port][,server2[:port]]/name }[;key=value...]", null);
        }
        if (s.startsWith("jdbc:h2:")) {
            return new JdbcConnection(s, properties, null, null, false);
        }
        if (s.equals("jdbc:default:connection")) {
            return Driver.DEFAULT_CONNECTION.get();
        }
        return null;
    }
    
    @Override
    public boolean acceptsURL(final String s) throws SQLException {
        if (s == null) {
            throw DbException.getJdbcSQLException(90046, null, "jdbc:h2:{ {.|mem:}[name] | [file:]fileName | {tcp|ssl}:[//]server[:port][,server2[:port]]/name }[;key=value...]", null);
        }
        return s.startsWith("jdbc:h2:") || (s.equals("jdbc:default:connection") && Driver.DEFAULT_CONNECTION.get() != null);
    }
    
    @Override
    public int getMajorVersion() {
        return 2;
    }
    
    @Override
    public int getMinorVersion() {
        return 1;
    }
    
    @Override
    public DriverPropertyInfo[] getPropertyInfo(final String s, final Properties properties) {
        return new DriverPropertyInfo[0];
    }
    
    @Override
    public boolean jdbcCompliant() {
        return true;
    }
    
    @Override
    public Logger getParentLogger() {
        return null;
    }
    
    public static synchronized Driver load() {
        try {
            if (!Driver.registered) {
                Driver.registered = true;
                DriverManager.registerDriver(Driver.INSTANCE);
            }
        }
        catch (final SQLException ex) {
            DbException.traceThrowable(ex);
        }
        return Driver.INSTANCE;
    }
    
    public static synchronized void unload() {
        try {
            if (Driver.registered) {
                Driver.registered = false;
                DriverManager.deregisterDriver(Driver.INSTANCE);
            }
        }
        catch (final SQLException ex) {
            DbException.traceThrowable(ex);
        }
    }
    
    public static void setDefaultConnection(final Connection value) {
        if (value == null) {
            Driver.DEFAULT_CONNECTION.remove();
        }
        else {
            Driver.DEFAULT_CONNECTION.set(value);
        }
    }
    
    public static void setThreadContextClassLoader(final Thread thread) {
        try {
            thread.setContextClassLoader(Driver.class.getClassLoader());
        }
        catch (final Throwable t) {}
    }
    
    static {
        INSTANCE = new Driver();
        DEFAULT_CONNECTION = new ThreadLocal<Connection>();
        load();
    }
}

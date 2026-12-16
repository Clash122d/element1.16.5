// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.jdbcx;

import java.util.logging.Logger;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import javax.sql.PooledConnection;
import javax.sql.XAConnection;
import javax.naming.RefAddr;
import javax.naming.StringRefAddr;
import javax.naming.Reference;
import java.sql.SQLException;
import java.util.Properties;
import ru.elementcraft.commons.__libraries__.h2.jdbc.JdbcConnection;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import java.sql.Connection;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.PrintWriter;
import javax.naming.Referenceable;
import java.io.Serializable;
import javax.sql.ConnectionPoolDataSource;
import javax.sql.DataSource;
import javax.sql.XADataSource;
import ru.elementcraft.commons.__libraries__.h2.message.TraceObject;

public final class JdbcDataSource extends TraceObject implements XADataSource, DataSource, ConnectionPoolDataSource, Serializable, Referenceable, JdbcDataSourceBackwardsCompat
{
    private static final long serialVersionUID = 1288136338451857771L;
    private transient JdbcDataSourceFactory factory;
    private transient PrintWriter logWriter;
    private int loginTimeout;
    private String userName;
    private char[] passwordChars;
    private String url;
    private String description;
    
    public JdbcDataSource() {
        this.userName = "";
        this.passwordChars = new char[0];
        this.url = "";
        this.initFactory();
        this.setTrace(this.factory.getTrace(), 12, TraceObject.getNextId(12));
    }
    
    private void readObject(final ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        this.initFactory();
        objectInputStream.defaultReadObject();
    }
    
    private void initFactory() {
        this.factory = new JdbcDataSourceFactory();
    }
    
    @Override
    public int getLoginTimeout() {
        this.debugCodeCall("getLoginTimeout");
        return this.loginTimeout;
    }
    
    @Override
    public void setLoginTimeout(final int loginTimeout) {
        this.debugCodeCall("setLoginTimeout", loginTimeout);
        this.loginTimeout = loginTimeout;
    }
    
    @Override
    public PrintWriter getLogWriter() {
        this.debugCodeCall("getLogWriter");
        return this.logWriter;
    }
    
    @Override
    public void setLogWriter(final PrintWriter logWriter) {
        this.debugCodeCall("setLogWriter(out)");
        this.logWriter = logWriter;
    }
    
    @Override
    public Connection getConnection() throws SQLException {
        this.debugCodeCall("getConnection");
        return new JdbcConnection(this.url, null, this.userName, StringUtils.cloneCharArray(this.passwordChars), false);
    }
    
    @Override
    public Connection getConnection(final String s, final String s2) throws SQLException {
        if (this.isDebugEnabled()) {
            this.debugCode("getConnection(" + TraceObject.quote(s) + ", \"\")");
        }
        return new JdbcConnection(this.url, null, s, s2, false);
    }
    
    public String getURL() {
        this.debugCodeCall("getURL");
        return this.url;
    }
    
    public void setURL(final String url) {
        this.debugCodeCall("setURL", url);
        this.url = url;
    }
    
    public String getUrl() {
        this.debugCodeCall("getUrl");
        return this.url;
    }
    
    public void setUrl(final String url) {
        this.debugCodeCall("setUrl", url);
        this.url = url;
    }
    
    public void setPassword(final String s) {
        this.debugCodeCall("setPassword", "");
        this.passwordChars = (char[])((s == null) ? null : s.toCharArray());
    }
    
    public void setPasswordChars(final char[] passwordChars) {
        if (this.isDebugEnabled()) {
            this.debugCode("setPasswordChars(new char[0])");
        }
        this.passwordChars = passwordChars;
    }
    
    private static String convertToString(final char[] value) {
        return (value == null) ? null : new String(value);
    }
    
    public String getPassword() {
        this.debugCodeCall("getPassword");
        return convertToString(this.passwordChars);
    }
    
    public String getUser() {
        this.debugCodeCall("getUser");
        return this.userName;
    }
    
    public void setUser(final String userName) {
        this.debugCodeCall("setUser", userName);
        this.userName = userName;
    }
    
    public String getDescription() {
        this.debugCodeCall("getDescription");
        return this.description;
    }
    
    public void setDescription(final String description) {
        this.debugCodeCall("getDescription", description);
        this.description = description;
    }
    
    @Override
    public Reference getReference() {
        this.debugCodeCall("getReference");
        final Reference reference = new Reference(this.getClass().getName(), JdbcDataSourceFactory.class.getName(), null);
        reference.add(new StringRefAddr("url", this.url));
        reference.add(new StringRefAddr("user", this.userName));
        reference.add(new StringRefAddr("password", convertToString(this.passwordChars)));
        reference.add(new StringRefAddr("loginTimeout", Integer.toString(this.loginTimeout)));
        reference.add(new StringRefAddr("description", this.description));
        return reference;
    }
    
    @Override
    public XAConnection getXAConnection() throws SQLException {
        this.debugCodeCall("getXAConnection");
        return new JdbcXAConnection(this.factory, TraceObject.getNextId(13), new JdbcConnection(this.url, null, this.userName, StringUtils.cloneCharArray(this.passwordChars), false));
    }
    
    @Override
    public XAConnection getXAConnection(final String s, final String s2) throws SQLException {
        if (this.isDebugEnabled()) {
            this.debugCode("getXAConnection(" + TraceObject.quote(s) + ", \"\")");
        }
        return new JdbcXAConnection(this.factory, TraceObject.getNextId(13), new JdbcConnection(this.url, null, s, s2, false));
    }
    
    @Override
    public PooledConnection getPooledConnection() throws SQLException {
        this.debugCodeCall("getPooledConnection");
        return this.getXAConnection();
    }
    
    @Override
    public PooledConnection getPooledConnection(final String s, final String s2) throws SQLException {
        if (this.isDebugEnabled()) {
            this.debugCode("getPooledConnection(" + TraceObject.quote(s) + ", \"\")");
        }
        return this.getXAConnection(s, s2);
    }
    
    @Override
    public <T> T unwrap(final Class<T> clazz) throws SQLException {
        try {
            if (this.isWrapperFor(clazz)) {
                return (T)this;
            }
            throw DbException.getInvalidValueException("iface", clazz);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public boolean isWrapperFor(final Class<?> clazz) throws SQLException {
        return clazz != null && clazz.isAssignableFrom(this.getClass());
    }
    
    @Override
    public Logger getParentLogger() {
        return null;
    }
    
    @Override
    public String toString() {
        return this.getTraceObjectName() + ": url=" + this.url + " user=" + this.userName;
    }
}

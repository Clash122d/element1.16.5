// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xalan.lib.sql;

import java.util.Properties;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import java.sql.SQLException;
import java.sql.Connection;
import java.lang.reflect.Method;

public class JNDIConnectionPool implements ConnectionPool
{
    protected Object jdbcSource;
    private Method getConnectionWithArgs;
    private Method getConnection;
    protected String jndiPath;
    protected String user;
    protected String pwd;
    
    public JNDIConnectionPool() {
        this.jdbcSource = null;
        this.getConnectionWithArgs = null;
        this.getConnection = null;
        this.jndiPath = null;
        this.user = null;
        this.pwd = null;
    }
    
    public JNDIConnectionPool(final String jndiDatasourcePath) {
        this.jdbcSource = null;
        this.getConnectionWithArgs = null;
        this.getConnection = null;
        this.jndiPath = null;
        this.user = null;
        this.pwd = null;
        this.jndiPath = jndiDatasourcePath.trim();
    }
    
    public void setJndiPath(final String jndiPath) {
        this.jndiPath = jndiPath;
    }
    
    public String getJndiPath() {
        return this.jndiPath;
    }
    
    public boolean isEnabled() {
        return true;
    }
    
    public void setDriver(final String d) {
        throw new Error("This method is not supported. All connection information is handled by the JDBC datasource provider");
    }
    
    public void setURL(final String url) {
        throw new Error("This method is not supported. All connection information is handled by the JDBC datasource provider");
    }
    
    public void freeUnused() {
    }
    
    public boolean hasActiveConnections() {
        return false;
    }
    
    public void setPassword(String p) {
        if (p != null) {
            p = p.trim();
        }
        if (p != null && p.length() == 0) {
            p = null;
        }
        this.pwd = p;
    }
    
    public void setUser(String u) {
        if (u != null) {
            u = u.trim();
        }
        if (u != null && u.length() == 0) {
            u = null;
        }
        this.user = u;
    }
    
    public Connection getConnection() throws SQLException {
        if (this.jdbcSource == null) {
            try {
                this.findDatasource();
            }
            catch (final NamingException ne) {
                throw new SQLException("Could not create jndi context for " + this.jndiPath + " - " + ne.getLocalizedMessage());
            }
        }
        try {
            if (this.user != null || this.pwd != null) {
                final Object[] arglist = { this.user, this.pwd };
                return (Connection)this.getConnectionWithArgs.invoke(this.jdbcSource, arglist);
            }
            final Object[] arglist = new Object[0];
            return (Connection)this.getConnection.invoke(this.jdbcSource, arglist);
        }
        catch (final Exception e) {
            throw new SQLException("Could not create jndi connection for " + this.jndiPath + " - " + e.getLocalizedMessage());
        }
    }
    
    protected void findDatasource() throws NamingException {
        try {
            final InitialContext context = new InitialContext();
            this.jdbcSource = context.lookup(this.jndiPath);
            final Class[] withArgs = { String.class, String.class };
            this.getConnectionWithArgs = this.jdbcSource.getClass().getDeclaredMethod("getConnection", (Class<?>[])withArgs);
            final Class[] noArgs = new Class[0];
            this.getConnection = this.jdbcSource.getClass().getDeclaredMethod("getConnection", (Class<?>[])noArgs);
        }
        catch (final NamingException e) {
            throw e;
        }
        catch (final NoSuchMethodException e2) {
            throw new NamingException("Unable to resolve JNDI DataSource - " + e2);
        }
    }
    
    public void releaseConnection(final Connection con) throws SQLException {
        con.close();
    }
    
    public void releaseConnectionOnError(final Connection con) throws SQLException {
        con.close();
    }
    
    public void setPoolEnabled(final boolean flag) {
        if (!flag) {
            this.jdbcSource = null;
        }
    }
    
    public void setProtocol(final Properties p) {
    }
    
    public void setMinConnections(final int n) {
    }
    
    public boolean testConnection() {
        if (this.jdbcSource == null) {
            try {
                this.findDatasource();
            }
            catch (final NamingException ne) {
                return false;
            }
        }
        return true;
    }
}

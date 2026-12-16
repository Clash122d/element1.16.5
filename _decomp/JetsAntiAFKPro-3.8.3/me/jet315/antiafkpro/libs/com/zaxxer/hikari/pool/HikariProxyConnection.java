// 
// Decompiled by Procyon v0.6.0
// 

package me.jet315.antiafkpro.libs.com.zaxxer.hikari.pool;

import me.jet315.antiafkpro.libs.com.zaxxer.hikari.util.FastList;
import java.util.concurrent.Executor;
import java.sql.Struct;
import java.sql.Array;
import java.util.Properties;
import java.sql.SQLXML;
import java.sql.NClob;
import java.sql.Blob;
import java.sql.Clob;
import java.sql.Savepoint;
import java.util.Map;
import java.sql.SQLWarning;
import java.sql.DatabaseMetaData;
import java.sql.CallableStatement;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Connection;
import java.sql.Wrapper;

public final class HikariProxyConnection extends ProxyConnection implements Wrapper, AutoCloseable, Connection
{
    @Override
    public Statement createStatement() {
        try {
            return super.createStatement();
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public PreparedStatement prepareStatement(final String s) {
        try {
            return super.prepareStatement(s);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public CallableStatement prepareCall(final String s) {
        try {
            return super.prepareCall(s);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public String nativeSQL(final String s) {
        try {
            return super.delegate.nativeSQL(s);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void setAutoCommit(final boolean autoCommit) {
        try {
            super.setAutoCommit(autoCommit);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public boolean getAutoCommit() {
        try {
            return super.delegate.getAutoCommit();
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void commit() {
        try {
            super.commit();
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void rollback() {
        try {
            super.rollback();
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public boolean isClosed() {
        try {
            return super.isClosed();
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public DatabaseMetaData getMetaData() {
        try {
            return super.getMetaData();
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void setReadOnly(final boolean readOnly) {
        try {
            super.setReadOnly(readOnly);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public boolean isReadOnly() {
        try {
            return super.delegate.isReadOnly();
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void setCatalog(final String catalog) {
        try {
            super.setCatalog(catalog);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public String getCatalog() {
        try {
            return super.delegate.getCatalog();
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void setTransactionIsolation(final int transactionIsolation) {
        try {
            super.setTransactionIsolation(transactionIsolation);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public int getTransactionIsolation() {
        try {
            return super.delegate.getTransactionIsolation();
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public SQLWarning getWarnings() {
        try {
            return super.delegate.getWarnings();
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void clearWarnings() {
        try {
            super.delegate.clearWarnings();
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public Statement createStatement(final int n, final int n2) {
        try {
            return super.createStatement(n, n2);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public PreparedStatement prepareStatement(final String s, final int n, final int n2) {
        try {
            return super.prepareStatement(s, n, n2);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public CallableStatement prepareCall(final String s, final int n, final int n2) {
        try {
            return super.prepareCall(s, n, n2);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public Map getTypeMap() {
        try {
            return super.delegate.getTypeMap();
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void setTypeMap(final Map typeMap) {
        try {
            super.delegate.setTypeMap(typeMap);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void setHoldability(final int holdability) {
        try {
            super.delegate.setHoldability(holdability);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public int getHoldability() {
        try {
            return super.delegate.getHoldability();
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public Savepoint setSavepoint() {
        try {
            return super.delegate.setSavepoint();
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public Savepoint setSavepoint(final String savepoint) {
        try {
            return super.delegate.setSavepoint(savepoint);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void rollback(final Savepoint savepoint) {
        try {
            super.rollback(savepoint);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void releaseSavepoint(final Savepoint savepoint) {
        try {
            super.delegate.releaseSavepoint(savepoint);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public Statement createStatement(final int n, final int n2, final int n3) {
        try {
            return super.createStatement(n, n2, n3);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public PreparedStatement prepareStatement(final String s, final int n, final int n2, final int n3) {
        try {
            return super.prepareStatement(s, n, n2, n3);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public CallableStatement prepareCall(final String s, final int n, final int n2, final int n3) {
        try {
            return super.prepareCall(s, n, n2, n3);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public PreparedStatement prepareStatement(final String s, final int n) {
        try {
            return super.prepareStatement(s, n);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public PreparedStatement prepareStatement(final String s, final int[] array) {
        try {
            return super.prepareStatement(s, array);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public PreparedStatement prepareStatement(final String s, final String[] array) {
        try {
            return super.prepareStatement(s, array);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public Clob createClob() {
        try {
            return super.delegate.createClob();
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public Blob createBlob() {
        try {
            return super.delegate.createBlob();
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public NClob createNClob() {
        try {
            return super.delegate.createNClob();
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public SQLXML createSQLXML() {
        try {
            return super.delegate.createSQLXML();
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public boolean isValid(final int n) {
        try {
            return super.delegate.isValid(n);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void setClientInfo(final String s, final String s2) {
        super.delegate.setClientInfo(s, s2);
    }
    
    @Override
    public void setClientInfo(final Properties clientInfo) {
        super.delegate.setClientInfo(clientInfo);
    }
    
    @Override
    public String getClientInfo(final String s) {
        try {
            return super.delegate.getClientInfo(s);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public Properties getClientInfo() {
        try {
            return super.delegate.getClientInfo();
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public Array createArrayOf(final String s, final Object[] array) {
        try {
            return super.delegate.createArrayOf(s, array);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public Struct createStruct(final String s, final Object[] array) {
        try {
            return super.delegate.createStruct(s, array);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void setSchema(final String schema) {
        try {
            super.setSchema(schema);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public String getSchema() {
        try {
            return super.delegate.getSchema();
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void abort(final Executor executor) {
        try {
            super.delegate.abort(executor);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void setNetworkTimeout(final Executor executor, final int n) {
        try {
            super.setNetworkTimeout(executor, n);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public int getNetworkTimeout() {
        try {
            return super.delegate.getNetworkTimeout();
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    protected HikariProxyConnection(final PoolEntry poolEntry, final Connection connection, final FastList list, final ProxyLeakTask proxyLeakTask, final long n, final boolean b, final boolean b2) {
        super(poolEntry, connection, list, proxyLeakTask, n, b, b2);
    }
}

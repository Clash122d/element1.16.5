// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.utils;

import java.util.concurrent.Executor;
import java.sql.Struct;
import java.sql.Array;
import java.util.Properties;
import java.sql.SQLClientInfoException;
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
import java.sql.Statement;
import java.sql.SQLException;
import java.sql.Connection;

public class UnClosableConnection implements Connection
{
    private final Connection handle;
    
    public UnClosableConnection(final Connection handle) {
        this.handle = handle;
    }
    
    @Override
    public void close() throws SQLException {
    }
    
    public void shutdown() throws SQLException {
        this.handle.close();
    }
    
    @Override
    public Statement createStatement() throws SQLException {
        return this.handle.createStatement();
    }
    
    @Override
    public PreparedStatement prepareStatement(final String sql) throws SQLException {
        return this.handle.prepareStatement(sql);
    }
    
    @Override
    public CallableStatement prepareCall(final String sql) throws SQLException {
        return this.handle.prepareCall(sql);
    }
    
    @Override
    public String nativeSQL(final String sql) throws SQLException {
        return this.handle.nativeSQL(sql);
    }
    
    @Override
    public void setAutoCommit(final boolean autoCommit) throws SQLException {
        this.handle.setAutoCommit(autoCommit);
    }
    
    @Override
    public boolean getAutoCommit() throws SQLException {
        return this.handle.getAutoCommit();
    }
    
    @Override
    public void commit() throws SQLException {
        this.handle.commit();
    }
    
    @Override
    public void rollback() throws SQLException {
        this.handle.rollback();
    }
    
    @Override
    public boolean isClosed() throws SQLException {
        return this.handle.isClosed();
    }
    
    @Override
    public DatabaseMetaData getMetaData() throws SQLException {
        return this.handle.getMetaData();
    }
    
    @Override
    public void setReadOnly(final boolean readOnly) throws SQLException {
        this.handle.setReadOnly(readOnly);
    }
    
    @Override
    public boolean isReadOnly() throws SQLException {
        return this.handle.isReadOnly();
    }
    
    @Override
    public void setCatalog(final String catalog) throws SQLException {
        this.handle.setCatalog(catalog);
    }
    
    @Override
    public String getCatalog() throws SQLException {
        return this.handle.getCatalog();
    }
    
    @Override
    public void setTransactionIsolation(final int level) throws SQLException {
        this.handle.setTransactionIsolation(level);
    }
    
    @Override
    public int getTransactionIsolation() throws SQLException {
        return this.handle.getTransactionIsolation();
    }
    
    @Override
    public SQLWarning getWarnings() throws SQLException {
        return this.handle.getWarnings();
    }
    
    @Override
    public void clearWarnings() throws SQLException {
        this.handle.clearWarnings();
    }
    
    @Override
    public Statement createStatement(final int resultSetType, final int resultSetConcurrency) throws SQLException {
        return this.handle.createStatement(resultSetType, resultSetConcurrency);
    }
    
    @Override
    public PreparedStatement prepareStatement(final String sql, final int resultSetType, final int resultSetConcurrency) throws SQLException {
        return this.handle.prepareStatement(sql, resultSetType, resultSetConcurrency);
    }
    
    @Override
    public CallableStatement prepareCall(final String sql, final int resultSetType, final int resultSetConcurrency) throws SQLException {
        return this.handle.prepareCall(sql, resultSetType, resultSetConcurrency);
    }
    
    @Override
    public Map<String, Class<?>> getTypeMap() throws SQLException {
        return this.handle.getTypeMap();
    }
    
    @Override
    public void setTypeMap(final Map<String, Class<?>> map) throws SQLException {
        this.handle.setTypeMap(map);
    }
    
    @Override
    public void setHoldability(final int holdability) throws SQLException {
        this.handle.setHoldability(holdability);
    }
    
    @Override
    public int getHoldability() throws SQLException {
        return this.handle.getHoldability();
    }
    
    @Override
    public Savepoint setSavepoint() throws SQLException {
        return this.handle.setSavepoint();
    }
    
    @Override
    public Savepoint setSavepoint(final String name) throws SQLException {
        return this.handle.setSavepoint(name);
    }
    
    @Override
    public void rollback(final Savepoint savepoint) throws SQLException {
        this.handle.rollback(savepoint);
    }
    
    @Override
    public void releaseSavepoint(final Savepoint savepoint) throws SQLException {
        this.handle.releaseSavepoint(savepoint);
    }
    
    @Override
    public Statement createStatement(final int resultSetType, final int resultSetConcurrency, final int resultSetHoldability) throws SQLException {
        return this.handle.createStatement(resultSetType, resultSetConcurrency, resultSetHoldability);
    }
    
    @Override
    public PreparedStatement prepareStatement(final String sql, final int resultSetType, final int resultSetConcurrency, final int resultSetHoldability) throws SQLException {
        return this.handle.prepareStatement(sql, resultSetType, resultSetConcurrency, resultSetHoldability);
    }
    
    @Override
    public CallableStatement prepareCall(final String sql, final int resultSetType, final int resultSetConcurrency, final int resultSetHoldability) throws SQLException {
        return this.handle.prepareCall(sql, resultSetType, resultSetConcurrency, resultSetHoldability);
    }
    
    @Override
    public PreparedStatement prepareStatement(final String sql, final int autoGeneratedKeys) throws SQLException {
        return this.handle.prepareStatement(sql, autoGeneratedKeys);
    }
    
    @Override
    public PreparedStatement prepareStatement(final String sql, final int[] columnIndexes) throws SQLException {
        return this.handle.prepareStatement(sql, columnIndexes);
    }
    
    @Override
    public PreparedStatement prepareStatement(final String sql, final String[] columnNames) throws SQLException {
        return this.handle.prepareStatement(sql, columnNames);
    }
    
    @Override
    public Clob createClob() throws SQLException {
        return this.handle.createClob();
    }
    
    @Override
    public Blob createBlob() throws SQLException {
        return this.handle.createBlob();
    }
    
    @Override
    public NClob createNClob() throws SQLException {
        return this.handle.createNClob();
    }
    
    @Override
    public SQLXML createSQLXML() throws SQLException {
        return this.handle.createSQLXML();
    }
    
    @Override
    public boolean isValid(final int timeout) throws SQLException {
        return this.handle.isValid(timeout);
    }
    
    @Override
    public void setClientInfo(final String name, final String value) throws SQLClientInfoException {
        this.handle.setClientInfo(name, value);
    }
    
    @Override
    public void setClientInfo(final Properties properties) throws SQLClientInfoException {
        this.handle.setClientInfo(properties);
    }
    
    @Override
    public String getClientInfo(final String name) throws SQLException {
        return this.handle.getClientInfo(name);
    }
    
    @Override
    public Properties getClientInfo() throws SQLException {
        return this.handle.getClientInfo();
    }
    
    @Override
    public Array createArrayOf(final String typeName, final Object[] elements) throws SQLException {
        return this.handle.createArrayOf(typeName, elements);
    }
    
    @Override
    public Struct createStruct(final String typeName, final Object[] attributes) throws SQLException {
        return this.handle.createStruct(typeName, attributes);
    }
    
    @Override
    public void setSchema(final String schema) throws SQLException {
        this.handle.setSchema(schema);
    }
    
    @Override
    public String getSchema() throws SQLException {
        return this.getSchema();
    }
    
    @Override
    public void abort(final Executor executor) throws SQLException {
        this.handle.abort(executor);
    }
    
    @Override
    public void setNetworkTimeout(final Executor executor, final int milliseconds) throws SQLException {
        this.handle.setNetworkTimeout(executor, milliseconds);
    }
    
    @Override
    public int getNetworkTimeout() throws SQLException {
        return this.handle.getNetworkTimeout();
    }
    
    @Override
    public <T> T unwrap(final Class<T> iface) throws SQLException {
        return this.handle.unwrap(iface);
    }
    
    @Override
    public boolean isWrapperFor(final Class<?> iface) throws SQLException {
        return this.handle.isWrapperFor(iface);
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package me.jet315.antiafkpro.libs.com.zaxxer.hikari.pool;

import java.sql.Connection;
import java.sql.SQLWarning;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Wrapper;

public final class HikariProxyStatement extends ProxyStatement implements Wrapper, AutoCloseable, Statement
{
    @Override
    public boolean isWrapperFor(final Class clazz) {
        try {
            return super.delegate.isWrapperFor(clazz);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public ResultSet executeQuery(final String s) {
        try {
            return super.executeQuery(s);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public int executeUpdate(final String s) {
        try {
            return super.executeUpdate(s);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public int getMaxFieldSize() {
        try {
            return super.delegate.getMaxFieldSize();
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void setMaxFieldSize(final int maxFieldSize) {
        try {
            super.delegate.setMaxFieldSize(maxFieldSize);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public int getMaxRows() {
        try {
            return super.delegate.getMaxRows();
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void setMaxRows(final int maxRows) {
        try {
            super.delegate.setMaxRows(maxRows);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void setEscapeProcessing(final boolean escapeProcessing) {
        try {
            super.delegate.setEscapeProcessing(escapeProcessing);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public int getQueryTimeout() {
        try {
            return super.delegate.getQueryTimeout();
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void setQueryTimeout(final int queryTimeout) {
        try {
            super.delegate.setQueryTimeout(queryTimeout);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void cancel() {
        try {
            super.delegate.cancel();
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
    public void setCursorName(final String cursorName) {
        try {
            super.delegate.setCursorName(cursorName);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public boolean execute(final String s) {
        try {
            return super.execute(s);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public ResultSet getResultSet() {
        try {
            return super.getResultSet();
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public int getUpdateCount() {
        try {
            return super.delegate.getUpdateCount();
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public boolean getMoreResults() {
        try {
            return super.delegate.getMoreResults();
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void setFetchDirection(final int fetchDirection) {
        try {
            super.delegate.setFetchDirection(fetchDirection);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public int getFetchDirection() {
        try {
            return super.delegate.getFetchDirection();
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void setFetchSize(final int fetchSize) {
        try {
            super.delegate.setFetchSize(fetchSize);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public int getFetchSize() {
        try {
            return super.delegate.getFetchSize();
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public int getResultSetConcurrency() {
        try {
            return super.delegate.getResultSetConcurrency();
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public int getResultSetType() {
        try {
            return super.delegate.getResultSetType();
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void addBatch(final String s) {
        try {
            super.delegate.addBatch(s);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void clearBatch() {
        try {
            super.delegate.clearBatch();
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public int[] executeBatch() {
        try {
            return super.executeBatch();
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public Connection getConnection() {
        try {
            return super.getConnection();
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public boolean getMoreResults(final int n) {
        try {
            return super.delegate.getMoreResults(n);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public ResultSet getGeneratedKeys() {
        try {
            return super.getGeneratedKeys();
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public int executeUpdate(final String s, final int n) {
        try {
            return super.executeUpdate(s, n);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public int executeUpdate(final String s, final int[] array) {
        try {
            return super.executeUpdate(s, array);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public int executeUpdate(final String s, final String[] array) {
        try {
            return super.executeUpdate(s, array);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public boolean execute(final String s, final int n) {
        try {
            return super.execute(s, n);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public boolean execute(final String s, final int[] array) {
        try {
            return super.execute(s, array);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public boolean execute(final String s, final String[] array) {
        try {
            return super.execute(s, array);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public int getResultSetHoldability() {
        try {
            return super.delegate.getResultSetHoldability();
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public boolean isClosed() {
        try {
            return super.delegate.isClosed();
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void setPoolable(final boolean poolable) {
        try {
            super.delegate.setPoolable(poolable);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public boolean isPoolable() {
        try {
            return super.delegate.isPoolable();
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void closeOnCompletion() {
        try {
            super.delegate.closeOnCompletion();
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public boolean isCloseOnCompletion() {
        try {
            return super.delegate.isCloseOnCompletion();
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public long getLargeUpdateCount() {
        try {
            return super.delegate.getLargeUpdateCount();
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void setLargeMaxRows(final long largeMaxRows) {
        try {
            super.delegate.setLargeMaxRows(largeMaxRows);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public long getLargeMaxRows() {
        try {
            return super.delegate.getLargeMaxRows();
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public long[] executeLargeBatch() {
        try {
            return super.delegate.executeLargeBatch();
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public long executeLargeUpdate(final String sql) {
        try {
            return super.delegate.executeLargeUpdate(sql);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public long executeLargeUpdate(final String sql, final int autoGeneratedKeys) {
        try {
            return super.delegate.executeLargeUpdate(sql, autoGeneratedKeys);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public long executeLargeUpdate(final String sql, final int[] columnIndexes) {
        try {
            return super.delegate.executeLargeUpdate(sql, columnIndexes);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public long executeLargeUpdate(final String sql, final String[] columnNames) {
        try {
            return super.delegate.executeLargeUpdate(sql, columnNames);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    HikariProxyStatement(final ProxyConnection proxyConnection, final Statement statement) {
        super(proxyConnection, statement);
    }
}

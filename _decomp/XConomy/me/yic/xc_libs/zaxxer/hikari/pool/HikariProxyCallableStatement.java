// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.zaxxer.hikari.pool;

import java.util.Map;
import java.sql.SQLType;
import java.sql.SQLXML;
import java.sql.NClob;
import java.sql.RowId;
import java.sql.ParameterMetaData;
import java.net.URL;
import java.util.Calendar;
import java.sql.ResultSetMetaData;
import java.sql.Array;
import java.sql.Clob;
import java.sql.Blob;
import java.sql.Ref;
import java.io.Reader;
import java.io.InputStream;
import java.sql.Timestamp;
import java.sql.Time;
import java.sql.Date;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLWarning;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.CallableStatement;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.Wrapper;

public final class HikariProxyCallableStatement extends ProxyCallableStatement implements Wrapper, AutoCloseable, Statement, PreparedStatement, CallableStatement
{
    @Override
    public boolean isWrapperFor(final Class clazz) throws SQLException {
        try {
            return super.delegate.isWrapperFor(clazz);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public ResultSet executeQuery(final String sql) throws SQLException {
        try {
            return super.executeQuery(sql);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public int executeUpdate(final String sql) throws SQLException {
        try {
            return super.executeUpdate(sql);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public int getMaxFieldSize() throws SQLException {
        try {
            return super.delegate.getMaxFieldSize();
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setMaxFieldSize(final int maxFieldSize) throws SQLException {
        try {
            super.delegate.setMaxFieldSize(maxFieldSize);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public int getMaxRows() throws SQLException {
        try {
            return super.delegate.getMaxRows();
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setMaxRows(final int maxRows) throws SQLException {
        try {
            super.delegate.setMaxRows(maxRows);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setEscapeProcessing(final boolean escapeProcessing) throws SQLException {
        try {
            super.delegate.setEscapeProcessing(escapeProcessing);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public int getQueryTimeout() throws SQLException {
        try {
            return super.delegate.getQueryTimeout();
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setQueryTimeout(final int queryTimeout) throws SQLException {
        try {
            super.delegate.setQueryTimeout(queryTimeout);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void cancel() throws SQLException {
        try {
            super.delegate.cancel();
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public SQLWarning getWarnings() throws SQLException {
        try {
            return super.delegate.getWarnings();
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void clearWarnings() throws SQLException {
        try {
            super.delegate.clearWarnings();
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setCursorName(final String cursorName) throws SQLException {
        try {
            super.delegate.setCursorName(cursorName);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public boolean execute(final String sql) throws SQLException {
        try {
            return super.execute(sql);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public ResultSet getResultSet() throws SQLException {
        try {
            return super.getResultSet();
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public int getUpdateCount() throws SQLException {
        try {
            return super.delegate.getUpdateCount();
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public boolean getMoreResults() throws SQLException {
        try {
            return super.delegate.getMoreResults();
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setFetchDirection(final int fetchDirection) throws SQLException {
        try {
            super.delegate.setFetchDirection(fetchDirection);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public int getFetchDirection() throws SQLException {
        try {
            return super.delegate.getFetchDirection();
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setFetchSize(final int fetchSize) throws SQLException {
        try {
            super.delegate.setFetchSize(fetchSize);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public int getFetchSize() throws SQLException {
        try {
            return super.delegate.getFetchSize();
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public int getResultSetConcurrency() throws SQLException {
        try {
            return super.delegate.getResultSetConcurrency();
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public int getResultSetType() throws SQLException {
        try {
            return super.delegate.getResultSetType();
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void addBatch(final String s) throws SQLException {
        try {
            super.delegate.addBatch(s);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void clearBatch() throws SQLException {
        try {
            super.delegate.clearBatch();
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public int[] executeBatch() throws SQLException {
        try {
            return super.executeBatch();
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public Connection getConnection() throws SQLException {
        try {
            return super.getConnection();
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public boolean getMoreResults(final int n) throws SQLException {
        try {
            return super.delegate.getMoreResults(n);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public ResultSet getGeneratedKeys() throws SQLException {
        try {
            return super.getGeneratedKeys();
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public int executeUpdate(final String sql, final int autoGeneratedKeys) throws SQLException {
        try {
            return super.executeUpdate(sql, autoGeneratedKeys);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public int executeUpdate(final String sql, final int[] columnIndexes) throws SQLException {
        try {
            return super.executeUpdate(sql, columnIndexes);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public int executeUpdate(final String sql, final String[] columnNames) throws SQLException {
        try {
            return super.executeUpdate(sql, columnNames);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public boolean execute(final String sql, final int autoGeneratedKeys) throws SQLException {
        try {
            return super.execute(sql, autoGeneratedKeys);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public boolean execute(final String sql, final int[] columnIndexes) throws SQLException {
        try {
            return super.execute(sql, columnIndexes);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public boolean execute(final String sql, final String[] columnNames) throws SQLException {
        try {
            return super.execute(sql, columnNames);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public int getResultSetHoldability() throws SQLException {
        try {
            return super.delegate.getResultSetHoldability();
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public boolean isClosed() throws SQLException {
        try {
            return super.delegate.isClosed();
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setPoolable(final boolean poolable) throws SQLException {
        try {
            super.delegate.setPoolable(poolable);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public boolean isPoolable() throws SQLException {
        try {
            return super.delegate.isPoolable();
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void closeOnCompletion() throws SQLException {
        try {
            super.delegate.closeOnCompletion();
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public boolean isCloseOnCompletion() throws SQLException {
        try {
            return super.delegate.isCloseOnCompletion();
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public long getLargeUpdateCount() throws SQLException {
        try {
            return super.delegate.getLargeUpdateCount();
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setLargeMaxRows(final long largeMaxRows) throws SQLException {
        try {
            super.delegate.setLargeMaxRows(largeMaxRows);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public long getLargeMaxRows() throws SQLException {
        try {
            return super.delegate.getLargeMaxRows();
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public long[] executeLargeBatch() throws SQLException {
        try {
            return super.delegate.executeLargeBatch();
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public long executeLargeUpdate(final String sql) throws SQLException {
        try {
            return super.delegate.executeLargeUpdate(sql);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public long executeLargeUpdate(final String sql, final int autoGeneratedKeys) throws SQLException {
        try {
            return super.delegate.executeLargeUpdate(sql, autoGeneratedKeys);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public long executeLargeUpdate(final String sql, final int[] columnIndexes) throws SQLException {
        try {
            return super.delegate.executeLargeUpdate(sql, columnIndexes);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public long executeLargeUpdate(final String sql, final String[] columnNames) throws SQLException {
        try {
            return super.delegate.executeLargeUpdate(sql, columnNames);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public String enquoteLiteral(final String val) throws SQLException {
        try {
            return super.delegate.enquoteLiteral(val);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public String enquoteIdentifier(final String identifier, final boolean alwaysQuote) throws SQLException {
        try {
            return super.delegate.enquoteIdentifier(identifier, alwaysQuote);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public boolean isSimpleIdentifier(final String identifier) throws SQLException {
        try {
            return super.delegate.isSimpleIdentifier(identifier);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public String enquoteNCharLiteral(final String val) throws SQLException {
        try {
            return super.delegate.enquoteNCharLiteral(val);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public ResultSet executeQuery() throws SQLException {
        try {
            return super.executeQuery();
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public int executeUpdate() throws SQLException {
        try {
            return super.executeUpdate();
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setNull(final int n, final int n2) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setNull(n, n2);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setBoolean(final int n, final boolean b) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setBoolean(n, b);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setByte(final int n, final byte b) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setByte(n, b);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setShort(final int n, final short n2) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setShort(n, n2);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setInt(final int n, final int n2) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setInt(n, n2);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setLong(final int n, final long n2) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setLong(n, n2);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setFloat(final int n, final float n2) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setFloat(n, n2);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setDouble(final int n, final double n2) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setDouble(n, n2);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setBigDecimal(final int n, final BigDecimal bigDecimal) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setBigDecimal(n, bigDecimal);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setString(final int n, final String s) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setString(n, s);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setBytes(final int n, final byte[] array) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setBytes(n, array);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setDate(final int n, final Date date) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setDate(n, date);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setTime(final int n, final Time time) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setTime(n, time);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setTimestamp(final int n, final Timestamp timestamp) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setTimestamp(n, timestamp);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setAsciiStream(final int n, final InputStream inputStream, final int n2) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setAsciiStream(n, inputStream, n2);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setUnicodeStream(final int n, final InputStream inputStream, final int n2) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setUnicodeStream(n, inputStream, n2);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setBinaryStream(final int n, final InputStream inputStream, final int n2) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setBinaryStream(n, inputStream, n2);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void clearParameters() throws SQLException {
        try {
            ((CallableStatement)super.delegate).clearParameters();
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setObject(final int n, final Object o, final int n2) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setObject(n, o, n2);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setObject(final int n, final Object o) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setObject(n, o);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public boolean execute() throws SQLException {
        try {
            return super.execute();
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void addBatch() throws SQLException {
        try {
            ((CallableStatement)super.delegate).addBatch();
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setCharacterStream(final int n, final Reader reader, final int n2) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setCharacterStream(n, reader, n2);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setRef(final int n, final Ref ref) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setRef(n, ref);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setBlob(final int n, final Blob blob) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setBlob(n, blob);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setClob(final int n, final Clob clob) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setClob(n, clob);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setArray(final int n, final Array array) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setArray(n, array);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public ResultSetMetaData getMetaData() throws SQLException {
        try {
            return ((CallableStatement)super.delegate).getMetaData();
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setDate(final int n, final Date date, final Calendar calendar) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setDate(n, date, calendar);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setTime(final int n, final Time time, final Calendar calendar) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setTime(n, time, calendar);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setTimestamp(final int n, final Timestamp timestamp, final Calendar calendar) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setTimestamp(n, timestamp, calendar);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setNull(final int n, final int n2, final String s) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setNull(n, n2, s);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setURL(final int n, final URL url) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setURL(n, url);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public ParameterMetaData getParameterMetaData() throws SQLException {
        try {
            return ((CallableStatement)super.delegate).getParameterMetaData();
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setRowId(final int n, final RowId rowId) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setRowId(n, rowId);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setNString(final int n, final String s) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setNString(n, s);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setNCharacterStream(final int n, final Reader reader, final long n2) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setNCharacterStream(n, reader, n2);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setNClob(final int n, final NClob nClob) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setNClob(n, nClob);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setClob(final int n, final Reader reader, final long n2) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setClob(n, reader, n2);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setBlob(final int n, final InputStream inputStream, final long n2) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setBlob(n, inputStream, n2);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setNClob(final int n, final Reader reader, final long n2) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setNClob(n, reader, n2);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setSQLXML(final int n, final SQLXML sqlxml) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setSQLXML(n, sqlxml);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setObject(final int n, final Object o, final int n2, final int n3) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setObject(n, o, n2, n3);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setAsciiStream(final int n, final InputStream inputStream, final long n2) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setAsciiStream(n, inputStream, n2);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setBinaryStream(final int n, final InputStream inputStream, final long n2) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setBinaryStream(n, inputStream, n2);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setCharacterStream(final int n, final Reader reader, final long n2) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setCharacterStream(n, reader, n2);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setAsciiStream(final int n, final InputStream inputStream) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setAsciiStream(n, inputStream);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setBinaryStream(final int n, final InputStream inputStream) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setBinaryStream(n, inputStream);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setCharacterStream(final int n, final Reader reader) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setCharacterStream(n, reader);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setNCharacterStream(final int n, final Reader reader) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setNCharacterStream(n, reader);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setClob(final int n, final Reader reader) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setClob(n, reader);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setBlob(final int n, final InputStream inputStream) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setBlob(n, inputStream);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setNClob(final int n, final Reader reader) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setNClob(n, reader);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setObject(final int parameterIndex, final Object x, final SQLType targetSqlType, final int scaleOrLength) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setObject(parameterIndex, x, targetSqlType, scaleOrLength);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setObject(final int parameterIndex, final Object x, final SQLType targetSqlType) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setObject(parameterIndex, x, targetSqlType);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public long executeLargeUpdate() throws SQLException {
        try {
            return ((CallableStatement)super.delegate).executeLargeUpdate();
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void registerOutParameter(final int n, final int n2) throws SQLException {
        try {
            ((CallableStatement)super.delegate).registerOutParameter(n, n2);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void registerOutParameter(final int n, final int n2, final int n3) throws SQLException {
        try {
            ((CallableStatement)super.delegate).registerOutParameter(n, n2, n3);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public boolean wasNull() throws SQLException {
        try {
            return ((CallableStatement)super.delegate).wasNull();
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public String getString(final int n) throws SQLException {
        try {
            return ((CallableStatement)super.delegate).getString(n);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public boolean getBoolean(final int n) throws SQLException {
        try {
            return ((CallableStatement)super.delegate).getBoolean(n);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public byte getByte(final int n) throws SQLException {
        try {
            return ((CallableStatement)super.delegate).getByte(n);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public short getShort(final int n) throws SQLException {
        try {
            return ((CallableStatement)super.delegate).getShort(n);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public int getInt(final int n) throws SQLException {
        try {
            return ((CallableStatement)super.delegate).getInt(n);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public long getLong(final int n) throws SQLException {
        try {
            return ((CallableStatement)super.delegate).getLong(n);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public float getFloat(final int n) throws SQLException {
        try {
            return ((CallableStatement)super.delegate).getFloat(n);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public double getDouble(final int n) throws SQLException {
        try {
            return ((CallableStatement)super.delegate).getDouble(n);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public BigDecimal getBigDecimal(final int n, final int n2) throws SQLException {
        try {
            return ((CallableStatement)super.delegate).getBigDecimal(n, n2);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public byte[] getBytes(final int n) throws SQLException {
        try {
            return ((CallableStatement)super.delegate).getBytes(n);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public Date getDate(final int n) throws SQLException {
        try {
            return ((CallableStatement)super.delegate).getDate(n);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public Time getTime(final int n) throws SQLException {
        try {
            return ((CallableStatement)super.delegate).getTime(n);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public Timestamp getTimestamp(final int n) throws SQLException {
        try {
            return ((CallableStatement)super.delegate).getTimestamp(n);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public Object getObject(final int n) throws SQLException {
        try {
            return ((CallableStatement)super.delegate).getObject(n);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public BigDecimal getBigDecimal(final int n) throws SQLException {
        try {
            return ((CallableStatement)super.delegate).getBigDecimal(n);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public Object getObject(final int n, final Map map) throws SQLException {
        try {
            return ((CallableStatement)super.delegate).getObject(n, map);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public Ref getRef(final int n) throws SQLException {
        try {
            return ((CallableStatement)super.delegate).getRef(n);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public Blob getBlob(final int n) throws SQLException {
        try {
            return ((CallableStatement)super.delegate).getBlob(n);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public Clob getClob(final int n) throws SQLException {
        try {
            return ((CallableStatement)super.delegate).getClob(n);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public Array getArray(final int n) throws SQLException {
        try {
            return ((CallableStatement)super.delegate).getArray(n);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public Date getDate(final int n, final Calendar calendar) throws SQLException {
        try {
            return ((CallableStatement)super.delegate).getDate(n, calendar);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public Time getTime(final int n, final Calendar calendar) throws SQLException {
        try {
            return ((CallableStatement)super.delegate).getTime(n, calendar);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public Timestamp getTimestamp(final int n, final Calendar calendar) throws SQLException {
        try {
            return ((CallableStatement)super.delegate).getTimestamp(n, calendar);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void registerOutParameter(final int n, final int n2, final String s) throws SQLException {
        try {
            ((CallableStatement)super.delegate).registerOutParameter(n, n2, s);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void registerOutParameter(final String s, final int n) throws SQLException {
        try {
            ((CallableStatement)super.delegate).registerOutParameter(s, n);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void registerOutParameter(final String s, final int n, final int n2) throws SQLException {
        try {
            ((CallableStatement)super.delegate).registerOutParameter(s, n, n2);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void registerOutParameter(final String s, final int n, final String s2) throws SQLException {
        try {
            ((CallableStatement)super.delegate).registerOutParameter(s, n, s2);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public URL getURL(final int n) throws SQLException {
        try {
            return ((CallableStatement)super.delegate).getURL(n);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setURL(final String s, final URL url) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setURL(s, url);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setNull(final String s, final int n) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setNull(s, n);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setBoolean(final String s, final boolean b) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setBoolean(s, b);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setByte(final String s, final byte b) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setByte(s, b);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setShort(final String s, final short n) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setShort(s, n);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setInt(final String s, final int n) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setInt(s, n);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setLong(final String s, final long n) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setLong(s, n);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setFloat(final String s, final float n) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setFloat(s, n);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setDouble(final String s, final double n) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setDouble(s, n);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setBigDecimal(final String s, final BigDecimal bigDecimal) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setBigDecimal(s, bigDecimal);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setString(final String s, final String s2) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setString(s, s2);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setBytes(final String s, final byte[] array) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setBytes(s, array);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setDate(final String s, final Date date) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setDate(s, date);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setTime(final String s, final Time time) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setTime(s, time);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setTimestamp(final String s, final Timestamp timestamp) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setTimestamp(s, timestamp);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setAsciiStream(final String s, final InputStream inputStream, final int n) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setAsciiStream(s, inputStream, n);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setBinaryStream(final String s, final InputStream inputStream, final int n) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setBinaryStream(s, inputStream, n);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setObject(final String s, final Object o, final int n, final int n2) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setObject(s, o, n, n2);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setObject(final String s, final Object o, final int n) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setObject(s, o, n);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setObject(final String s, final Object o) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setObject(s, o);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setCharacterStream(final String s, final Reader reader, final int n) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setCharacterStream(s, reader, n);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setDate(final String s, final Date date, final Calendar calendar) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setDate(s, date, calendar);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setTime(final String s, final Time time, final Calendar calendar) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setTime(s, time, calendar);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setTimestamp(final String s, final Timestamp timestamp, final Calendar calendar) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setTimestamp(s, timestamp, calendar);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setNull(final String s, final int n, final String s2) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setNull(s, n, s2);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public String getString(final String s) throws SQLException {
        try {
            return ((CallableStatement)super.delegate).getString(s);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public boolean getBoolean(final String s) throws SQLException {
        try {
            return ((CallableStatement)super.delegate).getBoolean(s);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public byte getByte(final String s) throws SQLException {
        try {
            return ((CallableStatement)super.delegate).getByte(s);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public short getShort(final String s) throws SQLException {
        try {
            return ((CallableStatement)super.delegate).getShort(s);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public int getInt(final String s) throws SQLException {
        try {
            return ((CallableStatement)super.delegate).getInt(s);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public long getLong(final String s) throws SQLException {
        try {
            return ((CallableStatement)super.delegate).getLong(s);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public float getFloat(final String s) throws SQLException {
        try {
            return ((CallableStatement)super.delegate).getFloat(s);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public double getDouble(final String s) throws SQLException {
        try {
            return ((CallableStatement)super.delegate).getDouble(s);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public byte[] getBytes(final String s) throws SQLException {
        try {
            return ((CallableStatement)super.delegate).getBytes(s);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public Date getDate(final String s) throws SQLException {
        try {
            return ((CallableStatement)super.delegate).getDate(s);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public Time getTime(final String s) throws SQLException {
        try {
            return ((CallableStatement)super.delegate).getTime(s);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public Timestamp getTimestamp(final String s) throws SQLException {
        try {
            return ((CallableStatement)super.delegate).getTimestamp(s);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public Object getObject(final String s) throws SQLException {
        try {
            return ((CallableStatement)super.delegate).getObject(s);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public BigDecimal getBigDecimal(final String s) throws SQLException {
        try {
            return ((CallableStatement)super.delegate).getBigDecimal(s);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public Object getObject(final String s, final Map map) throws SQLException {
        try {
            return ((CallableStatement)super.delegate).getObject(s, map);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public Ref getRef(final String s) throws SQLException {
        try {
            return ((CallableStatement)super.delegate).getRef(s);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public Blob getBlob(final String s) throws SQLException {
        try {
            return ((CallableStatement)super.delegate).getBlob(s);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public Clob getClob(final String s) throws SQLException {
        try {
            return ((CallableStatement)super.delegate).getClob(s);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public Array getArray(final String s) throws SQLException {
        try {
            return ((CallableStatement)super.delegate).getArray(s);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public Date getDate(final String s, final Calendar calendar) throws SQLException {
        try {
            return ((CallableStatement)super.delegate).getDate(s, calendar);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public Time getTime(final String s, final Calendar calendar) throws SQLException {
        try {
            return ((CallableStatement)super.delegate).getTime(s, calendar);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public Timestamp getTimestamp(final String s, final Calendar calendar) throws SQLException {
        try {
            return ((CallableStatement)super.delegate).getTimestamp(s, calendar);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public URL getURL(final String s) throws SQLException {
        try {
            return ((CallableStatement)super.delegate).getURL(s);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public RowId getRowId(final int n) throws SQLException {
        try {
            return ((CallableStatement)super.delegate).getRowId(n);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public RowId getRowId(final String s) throws SQLException {
        try {
            return ((CallableStatement)super.delegate).getRowId(s);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setRowId(final String s, final RowId rowId) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setRowId(s, rowId);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setNString(final String s, final String s2) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setNString(s, s2);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setNCharacterStream(final String s, final Reader reader, final long n) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setNCharacterStream(s, reader, n);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setNClob(final String s, final NClob nClob) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setNClob(s, nClob);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setClob(final String s, final Reader reader, final long n) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setClob(s, reader, n);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setBlob(final String s, final InputStream inputStream, final long n) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setBlob(s, inputStream, n);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setNClob(final String s, final Reader reader, final long n) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setNClob(s, reader, n);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public NClob getNClob(final int n) throws SQLException {
        try {
            return ((CallableStatement)super.delegate).getNClob(n);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public NClob getNClob(final String s) throws SQLException {
        try {
            return ((CallableStatement)super.delegate).getNClob(s);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setSQLXML(final String s, final SQLXML sqlxml) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setSQLXML(s, sqlxml);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public SQLXML getSQLXML(final int n) throws SQLException {
        try {
            return ((CallableStatement)super.delegate).getSQLXML(n);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public SQLXML getSQLXML(final String s) throws SQLException {
        try {
            return ((CallableStatement)super.delegate).getSQLXML(s);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public String getNString(final int n) throws SQLException {
        try {
            return ((CallableStatement)super.delegate).getNString(n);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public String getNString(final String s) throws SQLException {
        try {
            return ((CallableStatement)super.delegate).getNString(s);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public Reader getNCharacterStream(final int n) throws SQLException {
        try {
            return ((CallableStatement)super.delegate).getNCharacterStream(n);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public Reader getNCharacterStream(final String s) throws SQLException {
        try {
            return ((CallableStatement)super.delegate).getNCharacterStream(s);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public Reader getCharacterStream(final int n) throws SQLException {
        try {
            return ((CallableStatement)super.delegate).getCharacterStream(n);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public Reader getCharacterStream(final String s) throws SQLException {
        try {
            return ((CallableStatement)super.delegate).getCharacterStream(s);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setBlob(final String s, final Blob blob) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setBlob(s, blob);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setClob(final String s, final Clob clob) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setClob(s, clob);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setAsciiStream(final String s, final InputStream inputStream, final long n) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setAsciiStream(s, inputStream, n);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setBinaryStream(final String s, final InputStream inputStream, final long n) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setBinaryStream(s, inputStream, n);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setCharacterStream(final String s, final Reader reader, final long n) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setCharacterStream(s, reader, n);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setAsciiStream(final String s, final InputStream inputStream) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setAsciiStream(s, inputStream);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setBinaryStream(final String s, final InputStream inputStream) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setBinaryStream(s, inputStream);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setCharacterStream(final String s, final Reader reader) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setCharacterStream(s, reader);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setNCharacterStream(final String s, final Reader reader) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setNCharacterStream(s, reader);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setClob(final String s, final Reader reader) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setClob(s, reader);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setBlob(final String s, final InputStream inputStream) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setBlob(s, inputStream);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setNClob(final String s, final Reader reader) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setNClob(s, reader);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public Object getObject(final int n, final Class clazz) throws SQLException {
        try {
            return ((CallableStatement)super.delegate).getObject(n, (Class<Object>)clazz);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public Object getObject(final String s, final Class clazz) throws SQLException {
        try {
            return ((CallableStatement)super.delegate).getObject(s, (Class<Object>)clazz);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setObject(final String parameterName, final Object x, final SQLType targetSqlType, final int scaleOrLength) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setObject(parameterName, x, targetSqlType, scaleOrLength);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void setObject(final String parameterName, final Object x, final SQLType targetSqlType) throws SQLException {
        try {
            ((CallableStatement)super.delegate).setObject(parameterName, x, targetSqlType);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void registerOutParameter(final int parameterIndex, final SQLType sqlType) throws SQLException {
        try {
            ((CallableStatement)super.delegate).registerOutParameter(parameterIndex, sqlType);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void registerOutParameter(final int parameterIndex, final SQLType sqlType, final int scale) throws SQLException {
        try {
            ((CallableStatement)super.delegate).registerOutParameter(parameterIndex, sqlType, scale);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void registerOutParameter(final int parameterIndex, final SQLType sqlType, final String typeName) throws SQLException {
        try {
            ((CallableStatement)super.delegate).registerOutParameter(parameterIndex, sqlType, typeName);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void registerOutParameter(final String parameterName, final SQLType sqlType) throws SQLException {
        try {
            ((CallableStatement)super.delegate).registerOutParameter(parameterName, sqlType);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void registerOutParameter(final String parameterName, final SQLType sqlType, final int scale) throws SQLException {
        try {
            ((CallableStatement)super.delegate).registerOutParameter(parameterName, sqlType, scale);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    @Override
    public void registerOutParameter(final String parameterName, final SQLType sqlType, final String typeName) throws SQLException {
        try {
            ((CallableStatement)super.delegate).registerOutParameter(parameterName, sqlType, typeName);
        }
        catch (final SQLException e) {
            throw this.checkException(e);
        }
    }
    
    protected HikariProxyCallableStatement(final ProxyConnection connection, final CallableStatement statement) {
        super(connection, statement);
    }
}

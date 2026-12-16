// 
// Decompiled by Procyon v0.6.0
// 

package me.jet315.antiafkpro.libs.com.zaxxer.hikari.pool;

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
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.Wrapper;

public final class HikariProxyPreparedStatement extends ProxyPreparedStatement implements Wrapper, AutoCloseable, Statement, PreparedStatement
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
    
    @Override
    public ResultSet executeQuery() {
        try {
            return super.executeQuery();
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public int executeUpdate() {
        try {
            return super.executeUpdate();
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void setNull(final int n, final int n2) {
        try {
            ((PreparedStatement)super.delegate).setNull(n, n2);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void setBoolean(final int n, final boolean b) {
        try {
            ((PreparedStatement)super.delegate).setBoolean(n, b);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void setByte(final int n, final byte b) {
        try {
            ((PreparedStatement)super.delegate).setByte(n, b);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void setShort(final int n, final short n2) {
        try {
            ((PreparedStatement)super.delegate).setShort(n, n2);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void setInt(final int n, final int n2) {
        try {
            ((PreparedStatement)super.delegate).setInt(n, n2);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void setLong(final int n, final long n2) {
        try {
            ((PreparedStatement)super.delegate).setLong(n, n2);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void setFloat(final int n, final float n2) {
        try {
            ((PreparedStatement)super.delegate).setFloat(n, n2);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void setDouble(final int n, final double n2) {
        try {
            ((PreparedStatement)super.delegate).setDouble(n, n2);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void setBigDecimal(final int n, final BigDecimal bigDecimal) {
        try {
            ((PreparedStatement)super.delegate).setBigDecimal(n, bigDecimal);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void setString(final int n, final String s) {
        try {
            ((PreparedStatement)super.delegate).setString(n, s);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void setBytes(final int n, final byte[] array) {
        try {
            ((PreparedStatement)super.delegate).setBytes(n, array);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void setDate(final int n, final Date date) {
        try {
            ((PreparedStatement)super.delegate).setDate(n, date);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void setTime(final int n, final Time time) {
        try {
            ((PreparedStatement)super.delegate).setTime(n, time);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void setTimestamp(final int n, final Timestamp timestamp) {
        try {
            ((PreparedStatement)super.delegate).setTimestamp(n, timestamp);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void setAsciiStream(final int n, final InputStream inputStream, final int n2) {
        try {
            ((PreparedStatement)super.delegate).setAsciiStream(n, inputStream, n2);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void setUnicodeStream(final int n, final InputStream inputStream, final int n2) {
        try {
            ((PreparedStatement)super.delegate).setUnicodeStream(n, inputStream, n2);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void setBinaryStream(final int n, final InputStream inputStream, final int n2) {
        try {
            ((PreparedStatement)super.delegate).setBinaryStream(n, inputStream, n2);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void clearParameters() {
        try {
            ((PreparedStatement)super.delegate).clearParameters();
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void setObject(final int n, final Object o, final int n2) {
        try {
            ((PreparedStatement)super.delegate).setObject(n, o, n2);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void setObject(final int n, final Object o) {
        try {
            ((PreparedStatement)super.delegate).setObject(n, o);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public boolean execute() {
        try {
            return super.execute();
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void addBatch() {
        try {
            ((PreparedStatement)super.delegate).addBatch();
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void setCharacterStream(final int n, final Reader reader, final int n2) {
        try {
            ((PreparedStatement)super.delegate).setCharacterStream(n, reader, n2);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void setRef(final int n, final Ref ref) {
        try {
            ((PreparedStatement)super.delegate).setRef(n, ref);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void setBlob(final int n, final Blob blob) {
        try {
            ((PreparedStatement)super.delegate).setBlob(n, blob);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void setClob(final int n, final Clob clob) {
        try {
            ((PreparedStatement)super.delegate).setClob(n, clob);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void setArray(final int n, final Array array) {
        try {
            ((PreparedStatement)super.delegate).setArray(n, array);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public ResultSetMetaData getMetaData() {
        try {
            return ((PreparedStatement)super.delegate).getMetaData();
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void setDate(final int n, final Date date, final Calendar calendar) {
        try {
            ((PreparedStatement)super.delegate).setDate(n, date, calendar);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void setTime(final int n, final Time time, final Calendar calendar) {
        try {
            ((PreparedStatement)super.delegate).setTime(n, time, calendar);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void setTimestamp(final int n, final Timestamp timestamp, final Calendar calendar) {
        try {
            ((PreparedStatement)super.delegate).setTimestamp(n, timestamp, calendar);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void setNull(final int n, final int n2, final String s) {
        try {
            ((PreparedStatement)super.delegate).setNull(n, n2, s);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void setURL(final int n, final URL url) {
        try {
            ((PreparedStatement)super.delegate).setURL(n, url);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public ParameterMetaData getParameterMetaData() {
        try {
            return ((PreparedStatement)super.delegate).getParameterMetaData();
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void setRowId(final int n, final RowId rowId) {
        try {
            ((PreparedStatement)super.delegate).setRowId(n, rowId);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void setNString(final int n, final String s) {
        try {
            ((PreparedStatement)super.delegate).setNString(n, s);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void setNCharacterStream(final int n, final Reader reader, final long n2) {
        try {
            ((PreparedStatement)super.delegate).setNCharacterStream(n, reader, n2);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void setNClob(final int n, final NClob nClob) {
        try {
            ((PreparedStatement)super.delegate).setNClob(n, nClob);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void setClob(final int n, final Reader reader, final long n2) {
        try {
            ((PreparedStatement)super.delegate).setClob(n, reader, n2);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void setBlob(final int n, final InputStream inputStream, final long n2) {
        try {
            ((PreparedStatement)super.delegate).setBlob(n, inputStream, n2);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void setNClob(final int n, final Reader reader, final long n2) {
        try {
            ((PreparedStatement)super.delegate).setNClob(n, reader, n2);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void setSQLXML(final int n, final SQLXML sqlxml) {
        try {
            ((PreparedStatement)super.delegate).setSQLXML(n, sqlxml);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void setObject(final int n, final Object o, final int n2, final int n3) {
        try {
            ((PreparedStatement)super.delegate).setObject(n, o, n2, n3);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void setAsciiStream(final int n, final InputStream inputStream, final long n2) {
        try {
            ((PreparedStatement)super.delegate).setAsciiStream(n, inputStream, n2);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void setBinaryStream(final int n, final InputStream inputStream, final long n2) {
        try {
            ((PreparedStatement)super.delegate).setBinaryStream(n, inputStream, n2);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void setCharacterStream(final int n, final Reader reader, final long n2) {
        try {
            ((PreparedStatement)super.delegate).setCharacterStream(n, reader, n2);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void setAsciiStream(final int n, final InputStream inputStream) {
        try {
            ((PreparedStatement)super.delegate).setAsciiStream(n, inputStream);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void setBinaryStream(final int n, final InputStream inputStream) {
        try {
            ((PreparedStatement)super.delegate).setBinaryStream(n, inputStream);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void setCharacterStream(final int n, final Reader reader) {
        try {
            ((PreparedStatement)super.delegate).setCharacterStream(n, reader);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void setNCharacterStream(final int n, final Reader reader) {
        try {
            ((PreparedStatement)super.delegate).setNCharacterStream(n, reader);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void setClob(final int n, final Reader reader) {
        try {
            ((PreparedStatement)super.delegate).setClob(n, reader);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void setBlob(final int n, final InputStream inputStream) {
        try {
            ((PreparedStatement)super.delegate).setBlob(n, inputStream);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void setNClob(final int n, final Reader reader) {
        try {
            ((PreparedStatement)super.delegate).setNClob(n, reader);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void setObject(final int parameterIndex, final Object x, final SQLType targetSqlType, final int scaleOrLength) {
        try {
            ((PreparedStatement)super.delegate).setObject(parameterIndex, x, targetSqlType, scaleOrLength);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public void setObject(final int parameterIndex, final Object x, final SQLType targetSqlType) {
        try {
            ((PreparedStatement)super.delegate).setObject(parameterIndex, x, targetSqlType);
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    @Override
    public long executeLargeUpdate() {
        try {
            return ((PreparedStatement)super.delegate).executeLargeUpdate();
        }
        catch (final SQLException ex) {
            throw this.checkException(ex);
        }
    }
    
    HikariProxyPreparedStatement(final ProxyConnection proxyConnection, final PreparedStatement preparedStatement) {
        super(proxyConnection, preparedStatement);
    }
}

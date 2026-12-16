// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.jdbc;

import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.expression.ParameterInterface;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.sql.ResultSetMetaData;
import java.io.InputStream;
import java.sql.SQLType;
import java.io.Reader;
import java.sql.SQLXML;
import java.sql.NClob;
import java.sql.RowId;
import java.util.Calendar;
import java.sql.Array;
import java.sql.Clob;
import java.sql.Blob;
import java.sql.Ref;
import java.util.Map;
import java.sql.Timestamp;
import java.sql.Time;
import java.sql.Date;
import java.math.BigDecimal;
import java.net.URL;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.BitSet;
import java.sql.CallableStatement;

public final class JdbcCallableStatement extends JdbcPreparedStatement implements CallableStatement
{
    private BitSet outParameters;
    private int maxOutParameters;
    private HashMap<String, Integer> namedParameters;
    
    JdbcCallableStatement(final JdbcConnection jdbcConnection, final String s, final int n, final int n2, final int n3) {
        super(jdbcConnection, s, n, n2, n3, null);
        this.setTrace(this.session.getTrace(), 0, n);
    }
    
    @Override
    public int executeUpdate() throws SQLException {
        try {
            this.checkClosed();
            if (this.command.isQuery()) {
                super.executeQuery();
                return 0;
            }
            return super.executeUpdate();
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public long executeLargeUpdate() throws SQLException {
        try {
            this.checkClosed();
            if (this.command.isQuery()) {
                super.executeQuery();
                return 0L;
            }
            return super.executeLargeUpdate();
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void registerOutParameter(final int n, final int n2) throws SQLException {
        this.registerOutParameter(n);
    }
    
    @Override
    public void registerOutParameter(final int n, final int n2, final String s) throws SQLException {
        this.registerOutParameter(n);
    }
    
    @Override
    public void registerOutParameter(final int n, final int n2, final int n3) throws SQLException {
        this.registerOutParameter(n);
    }
    
    @Override
    public void registerOutParameter(final String s, final int n, final String s2) throws SQLException {
        this.registerOutParameter(this.getIndexForName(s), n, s2);
    }
    
    @Override
    public void registerOutParameter(final String s, final int n, final int n2) throws SQLException {
        this.registerOutParameter(this.getIndexForName(s), n, n2);
    }
    
    @Override
    public void registerOutParameter(final String s, final int n) throws SQLException {
        this.registerOutParameter(this.getIndexForName(s), n);
    }
    
    @Override
    public boolean wasNull() throws SQLException {
        return this.getOpenResultSet().wasNull();
    }
    
    @Override
    public URL getURL(final int n) throws SQLException {
        throw this.unsupported("url");
    }
    
    @Override
    public String getString(final int n) throws SQLException {
        this.checkRegistered(n);
        return this.getOpenResultSet().getString(n);
    }
    
    @Override
    public boolean getBoolean(final int n) throws SQLException {
        this.checkRegistered(n);
        return this.getOpenResultSet().getBoolean(n);
    }
    
    @Override
    public byte getByte(final int n) throws SQLException {
        this.checkRegistered(n);
        return this.getOpenResultSet().getByte(n);
    }
    
    @Override
    public short getShort(final int n) throws SQLException {
        this.checkRegistered(n);
        return this.getOpenResultSet().getShort(n);
    }
    
    @Override
    public int getInt(final int n) throws SQLException {
        this.checkRegistered(n);
        return this.getOpenResultSet().getInt(n);
    }
    
    @Override
    public long getLong(final int n) throws SQLException {
        this.checkRegistered(n);
        return this.getOpenResultSet().getLong(n);
    }
    
    @Override
    public float getFloat(final int n) throws SQLException {
        this.checkRegistered(n);
        return this.getOpenResultSet().getFloat(n);
    }
    
    @Override
    public double getDouble(final int n) throws SQLException {
        this.checkRegistered(n);
        return this.getOpenResultSet().getDouble(n);
    }
    
    @Deprecated
    @Override
    public BigDecimal getBigDecimal(final int n, final int n2) throws SQLException {
        this.checkRegistered(n);
        return this.getOpenResultSet().getBigDecimal(n, n2);
    }
    
    @Override
    public byte[] getBytes(final int n) throws SQLException {
        this.checkRegistered(n);
        return this.getOpenResultSet().getBytes(n);
    }
    
    @Override
    public Date getDate(final int n) throws SQLException {
        this.checkRegistered(n);
        return this.getOpenResultSet().getDate(n);
    }
    
    @Override
    public Time getTime(final int n) throws SQLException {
        this.checkRegistered(n);
        return this.getOpenResultSet().getTime(n);
    }
    
    @Override
    public Timestamp getTimestamp(final int n) throws SQLException {
        this.checkRegistered(n);
        return this.getOpenResultSet().getTimestamp(n);
    }
    
    @Override
    public Object getObject(final int n) throws SQLException {
        this.checkRegistered(n);
        return this.getOpenResultSet().getObject(n);
    }
    
    @Override
    public BigDecimal getBigDecimal(final int n) throws SQLException {
        this.checkRegistered(n);
        return this.getOpenResultSet().getBigDecimal(n);
    }
    
    @Override
    public Object getObject(final int n, final Map<String, Class<?>> map) throws SQLException {
        throw this.unsupported("map");
    }
    
    @Override
    public Ref getRef(final int n) throws SQLException {
        throw this.unsupported("ref");
    }
    
    @Override
    public Blob getBlob(final int n) throws SQLException {
        this.checkRegistered(n);
        return this.getOpenResultSet().getBlob(n);
    }
    
    @Override
    public Clob getClob(final int n) throws SQLException {
        this.checkRegistered(n);
        return this.getOpenResultSet().getClob(n);
    }
    
    @Override
    public Array getArray(final int n) throws SQLException {
        this.checkRegistered(n);
        return this.getOpenResultSet().getArray(n);
    }
    
    @Override
    public Date getDate(final int n, final Calendar calendar) throws SQLException {
        this.checkRegistered(n);
        return this.getOpenResultSet().getDate(n, calendar);
    }
    
    @Override
    public Time getTime(final int n, final Calendar calendar) throws SQLException {
        this.checkRegistered(n);
        return this.getOpenResultSet().getTime(n, calendar);
    }
    
    @Override
    public Timestamp getTimestamp(final int n, final Calendar calendar) throws SQLException {
        this.checkRegistered(n);
        return this.getOpenResultSet().getTimestamp(n, calendar);
    }
    
    @Override
    public URL getURL(final String s) throws SQLException {
        throw this.unsupported("url");
    }
    
    @Override
    public Timestamp getTimestamp(final String s, final Calendar calendar) throws SQLException {
        return this.getTimestamp(this.getIndexForName(s), calendar);
    }
    
    @Override
    public Time getTime(final String s, final Calendar calendar) throws SQLException {
        return this.getTime(this.getIndexForName(s), calendar);
    }
    
    @Override
    public Date getDate(final String s, final Calendar calendar) throws SQLException {
        return this.getDate(this.getIndexForName(s), calendar);
    }
    
    @Override
    public Array getArray(final String s) throws SQLException {
        return this.getArray(this.getIndexForName(s));
    }
    
    @Override
    public Clob getClob(final String s) throws SQLException {
        return this.getClob(this.getIndexForName(s));
    }
    
    @Override
    public Blob getBlob(final String s) throws SQLException {
        return this.getBlob(this.getIndexForName(s));
    }
    
    @Override
    public Ref getRef(final String s) throws SQLException {
        throw this.unsupported("ref");
    }
    
    @Override
    public Object getObject(final String s, final Map<String, Class<?>> map) throws SQLException {
        throw this.unsupported("map");
    }
    
    @Override
    public BigDecimal getBigDecimal(final String s) throws SQLException {
        return this.getBigDecimal(this.getIndexForName(s));
    }
    
    @Override
    public Object getObject(final String s) throws SQLException {
        return this.getObject(this.getIndexForName(s));
    }
    
    @Override
    public Timestamp getTimestamp(final String s) throws SQLException {
        return this.getTimestamp(this.getIndexForName(s));
    }
    
    @Override
    public Time getTime(final String s) throws SQLException {
        return this.getTime(this.getIndexForName(s));
    }
    
    @Override
    public Date getDate(final String s) throws SQLException {
        return this.getDate(this.getIndexForName(s));
    }
    
    @Override
    public byte[] getBytes(final String s) throws SQLException {
        return this.getBytes(this.getIndexForName(s));
    }
    
    @Override
    public double getDouble(final String s) throws SQLException {
        return this.getDouble(this.getIndexForName(s));
    }
    
    @Override
    public float getFloat(final String s) throws SQLException {
        return this.getFloat(this.getIndexForName(s));
    }
    
    @Override
    public long getLong(final String s) throws SQLException {
        return this.getLong(this.getIndexForName(s));
    }
    
    @Override
    public int getInt(final String s) throws SQLException {
        return this.getInt(this.getIndexForName(s));
    }
    
    @Override
    public short getShort(final String s) throws SQLException {
        return this.getShort(this.getIndexForName(s));
    }
    
    @Override
    public byte getByte(final String s) throws SQLException {
        return this.getByte(this.getIndexForName(s));
    }
    
    @Override
    public boolean getBoolean(final String s) throws SQLException {
        return this.getBoolean(this.getIndexForName(s));
    }
    
    @Override
    public String getString(final String s) throws SQLException {
        return this.getString(this.getIndexForName(s));
    }
    
    @Override
    public RowId getRowId(final int n) throws SQLException {
        throw this.unsupported("rowId");
    }
    
    @Override
    public RowId getRowId(final String s) throws SQLException {
        throw this.unsupported("rowId");
    }
    
    @Override
    public NClob getNClob(final int n) throws SQLException {
        this.checkRegistered(n);
        return this.getOpenResultSet().getNClob(n);
    }
    
    @Override
    public NClob getNClob(final String s) throws SQLException {
        return this.getNClob(this.getIndexForName(s));
    }
    
    @Override
    public SQLXML getSQLXML(final int n) throws SQLException {
        this.checkRegistered(n);
        return this.getOpenResultSet().getSQLXML(n);
    }
    
    @Override
    public SQLXML getSQLXML(final String s) throws SQLException {
        return this.getSQLXML(this.getIndexForName(s));
    }
    
    @Override
    public String getNString(final int n) throws SQLException {
        this.checkRegistered(n);
        return this.getOpenResultSet().getNString(n);
    }
    
    @Override
    public String getNString(final String s) throws SQLException {
        return this.getNString(this.getIndexForName(s));
    }
    
    @Override
    public Reader getNCharacterStream(final int n) throws SQLException {
        this.checkRegistered(n);
        return this.getOpenResultSet().getNCharacterStream(n);
    }
    
    @Override
    public Reader getNCharacterStream(final String s) throws SQLException {
        return this.getNCharacterStream(this.getIndexForName(s));
    }
    
    @Override
    public Reader getCharacterStream(final int n) throws SQLException {
        this.checkRegistered(n);
        return this.getOpenResultSet().getCharacterStream(n);
    }
    
    @Override
    public Reader getCharacterStream(final String s) throws SQLException {
        return this.getCharacterStream(this.getIndexForName(s));
    }
    
    @Override
    public void setNull(final String s, final int n, final String s2) throws SQLException {
        this.setNull(this.getIndexForName(s), n, s2);
    }
    
    @Override
    public void setNull(final String s, final int n) throws SQLException {
        this.setNull(this.getIndexForName(s), n);
    }
    
    @Override
    public void setTimestamp(final String s, final Timestamp timestamp, final Calendar calendar) throws SQLException {
        this.setTimestamp(this.getIndexForName(s), timestamp, calendar);
    }
    
    @Override
    public void setTime(final String s, final Time time, final Calendar calendar) throws SQLException {
        this.setTime(this.getIndexForName(s), time, calendar);
    }
    
    @Override
    public void setDate(final String s, final Date date, final Calendar calendar) throws SQLException {
        this.setDate(this.getIndexForName(s), date, calendar);
    }
    
    @Override
    public void setCharacterStream(final String s, final Reader reader, final int n) throws SQLException {
        this.setCharacterStream(this.getIndexForName(s), reader, n);
    }
    
    @Override
    public void setObject(final String s, final Object o) throws SQLException {
        this.setObject(this.getIndexForName(s), o);
    }
    
    @Override
    public void setObject(final String s, final Object o, final int n) throws SQLException {
        this.setObject(this.getIndexForName(s), o, n);
    }
    
    @Override
    public void setObject(final String s, final Object o, final int n, final int n2) throws SQLException {
        this.setObject(this.getIndexForName(s), o, n, n2);
    }
    
    @Override
    public void setObject(final String s, final Object o, final SQLType sqlType) throws SQLException {
        this.setObject(this.getIndexForName(s), o, sqlType);
    }
    
    @Override
    public void setObject(final String s, final Object o, final SQLType sqlType, final int n) throws SQLException {
        this.setObject(this.getIndexForName(s), o, sqlType, n);
    }
    
    @Override
    public void setBinaryStream(final String s, final InputStream inputStream, final int n) throws SQLException {
        this.setBinaryStream(this.getIndexForName(s), inputStream, n);
    }
    
    @Override
    public void setAsciiStream(final String s, final InputStream inputStream, final long n) throws SQLException {
        this.setAsciiStream(this.getIndexForName(s), inputStream, n);
    }
    
    @Override
    public void setTimestamp(final String s, final Timestamp timestamp) throws SQLException {
        this.setTimestamp(this.getIndexForName(s), timestamp);
    }
    
    @Override
    public void setTime(final String s, final Time time) throws SQLException {
        this.setTime(this.getIndexForName(s), time);
    }
    
    @Override
    public void setDate(final String s, final Date date) throws SQLException {
        this.setDate(this.getIndexForName(s), date);
    }
    
    @Override
    public void setBytes(final String s, final byte[] array) throws SQLException {
        this.setBytes(this.getIndexForName(s), array);
    }
    
    @Override
    public void setString(final String s, final String s2) throws SQLException {
        this.setString(this.getIndexForName(s), s2);
    }
    
    @Override
    public void setBigDecimal(final String s, final BigDecimal bigDecimal) throws SQLException {
        this.setBigDecimal(this.getIndexForName(s), bigDecimal);
    }
    
    @Override
    public void setDouble(final String s, final double n) throws SQLException {
        this.setDouble(this.getIndexForName(s), n);
    }
    
    @Override
    public void setFloat(final String s, final float n) throws SQLException {
        this.setFloat(this.getIndexForName(s), n);
    }
    
    @Override
    public void setLong(final String s, final long n) throws SQLException {
        this.setLong(this.getIndexForName(s), n);
    }
    
    @Override
    public void setInt(final String s, final int n) throws SQLException {
        this.setInt(this.getIndexForName(s), n);
    }
    
    @Override
    public void setShort(final String s, final short n) throws SQLException {
        this.setShort(this.getIndexForName(s), n);
    }
    
    @Override
    public void setByte(final String s, final byte b) throws SQLException {
        this.setByte(this.getIndexForName(s), b);
    }
    
    @Override
    public void setBoolean(final String s, final boolean b) throws SQLException {
        this.setBoolean(this.getIndexForName(s), b);
    }
    
    @Override
    public void setURL(final String s, final URL url) throws SQLException {
        throw this.unsupported("url");
    }
    
    @Override
    public void setRowId(final String s, final RowId rowId) throws SQLException {
        throw this.unsupported("rowId");
    }
    
    @Override
    public void setNString(final String s, final String s2) throws SQLException {
        this.setNString(this.getIndexForName(s), s2);
    }
    
    @Override
    public void setNCharacterStream(final String s, final Reader reader, final long n) throws SQLException {
        this.setNCharacterStream(this.getIndexForName(s), reader, n);
    }
    
    @Override
    public void setNClob(final String s, final NClob nClob) throws SQLException {
        this.setNClob(this.getIndexForName(s), nClob);
    }
    
    @Override
    public void setClob(final String s, final Reader reader, final long n) throws SQLException {
        this.setClob(this.getIndexForName(s), reader, n);
    }
    
    @Override
    public void setBlob(final String s, final InputStream inputStream, final long n) throws SQLException {
        this.setBlob(this.getIndexForName(s), inputStream, n);
    }
    
    @Override
    public void setNClob(final String s, final Reader reader, final long n) throws SQLException {
        this.setNClob(this.getIndexForName(s), reader, n);
    }
    
    @Override
    public void setBlob(final String s, final Blob blob) throws SQLException {
        this.setBlob(this.getIndexForName(s), blob);
    }
    
    @Override
    public void setClob(final String s, final Clob clob) throws SQLException {
        this.setClob(this.getIndexForName(s), clob);
    }
    
    @Override
    public void setAsciiStream(final String s, final InputStream inputStream) throws SQLException {
        this.setAsciiStream(this.getIndexForName(s), inputStream);
    }
    
    @Override
    public void setAsciiStream(final String s, final InputStream inputStream, final int n) throws SQLException {
        this.setAsciiStream(this.getIndexForName(s), inputStream, n);
    }
    
    @Override
    public void setBinaryStream(final String s, final InputStream inputStream) throws SQLException {
        this.setBinaryStream(this.getIndexForName(s), inputStream);
    }
    
    @Override
    public void setBinaryStream(final String s, final InputStream inputStream, final long n) throws SQLException {
        this.setBinaryStream(this.getIndexForName(s), inputStream, n);
    }
    
    @Override
    public void setBlob(final String s, final InputStream inputStream) throws SQLException {
        this.setBlob(this.getIndexForName(s), inputStream);
    }
    
    @Override
    public void setCharacterStream(final String s, final Reader reader) throws SQLException {
        this.setCharacterStream(this.getIndexForName(s), reader);
    }
    
    @Override
    public void setCharacterStream(final String s, final Reader reader, final long n) throws SQLException {
        this.setCharacterStream(this.getIndexForName(s), reader, n);
    }
    
    @Override
    public void setClob(final String s, final Reader reader) throws SQLException {
        this.setClob(this.getIndexForName(s), reader);
    }
    
    @Override
    public void setNCharacterStream(final String s, final Reader reader) throws SQLException {
        this.setNCharacterStream(this.getIndexForName(s), reader);
    }
    
    @Override
    public void setNClob(final String s, final Reader reader) throws SQLException {
        this.setNClob(this.getIndexForName(s), reader);
    }
    
    @Override
    public void setSQLXML(final String s, final SQLXML sqlxml) throws SQLException {
        this.setSQLXML(this.getIndexForName(s), sqlxml);
    }
    
    @Override
    public <T> T getObject(final int n, final Class<T> clazz) throws SQLException {
        return this.getOpenResultSet().getObject(n, clazz);
    }
    
    @Override
    public <T> T getObject(final String s, final Class<T> clazz) throws SQLException {
        return this.getObject(this.getIndexForName(s), clazz);
    }
    
    private ResultSetMetaData getCheckedMetaData() throws SQLException {
        final ResultSetMetaData metaData = this.getMetaData();
        if (metaData == null) {
            throw DbException.getUnsupportedException("Supported only for calling stored procedures");
        }
        return metaData;
    }
    
    private void checkIndexBounds(final int i) {
        this.checkClosed();
        if (i < 1 || i > this.maxOutParameters) {
            throw DbException.getInvalidValueException("parameterIndex", i);
        }
    }
    
    private void registerOutParameter(int bitIndex) throws SQLException {
        try {
            this.checkClosed();
            if (this.outParameters == null) {
                this.maxOutParameters = Math.min(this.getParameterMetaData().getParameterCount(), this.getCheckedMetaData().getColumnCount());
                this.outParameters = new BitSet();
            }
            this.checkIndexBounds(bitIndex);
            final ParameterInterface parameterInterface = (ParameterInterface)this.command.getParameters().get(--bitIndex);
            if (!parameterInterface.isValueSet()) {
                parameterInterface.setValue(ValueNull.INSTANCE, false);
            }
            this.outParameters.set(bitIndex);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    private void checkRegistered(final int i) throws SQLException {
        try {
            this.checkIndexBounds(i);
            if (!this.outParameters.get(i - 1)) {
                throw DbException.getInvalidValueException("parameterIndex", i);
            }
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    private int getIndexForName(final String key) throws SQLException {
        try {
            this.checkClosed();
            if (this.namedParameters == null) {
                final ResultSetMetaData checkedMetaData = this.getCheckedMetaData();
                final int columnCount = checkedMetaData.getColumnCount();
                final HashMap namedParameters = new HashMap();
                for (int i = 1; i <= columnCount; ++i) {
                    namedParameters.put(checkedMetaData.getColumnLabel(i), i);
                }
                this.namedParameters = namedParameters;
            }
            final Integer n = this.namedParameters.get(key);
            if (n == null) {
                throw DbException.getInvalidValueException("parameterName", key);
            }
            return n;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    private JdbcResultSet getOpenResultSet() throws SQLException {
        try {
            this.checkClosed();
            if (this.resultSet == null) {
                throw DbException.get(2000);
            }
            if (this.resultSet.isBeforeFirst()) {
                this.resultSet.next();
            }
            return this.resultSet;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
}

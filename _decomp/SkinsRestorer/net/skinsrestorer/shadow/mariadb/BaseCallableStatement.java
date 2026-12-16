// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb;

import java.sql.ParameterMetaData;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.sql.SQLType;
import java.sql.Statement;
import net.skinsrestorer.shadow.mariadb.export.ExceptionFactory;
import java.sql.SQLXML;
import java.sql.NClob;
import java.sql.RowId;
import java.io.Reader;
import java.io.InputStream;
import java.net.URL;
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
import net.skinsrestorer.shadow.mariadb.util.ParameterList;
import net.skinsrestorer.shadow.mariadb.codec.Parameter;
import java.sql.SQLException;
import java.util.HashSet;
import java.util.concurrent.locks.ReentrantLock;
import net.skinsrestorer.shadow.mariadb.client.result.Result;
import java.util.Set;
import java.sql.CallableStatement;

public abstract class BaseCallableStatement extends ServerPreparedStatement implements CallableStatement
{
    protected final String databaseName;
    protected final String procedureName;
    protected final Set<Integer> outputParameters;
    protected CallableParameterMetaData parameterMetaData;
    private Result outputResult;
    
    public BaseCallableStatement(final String sql, final Connection con, final ReentrantLock lock, final String databaseName, final String procedureName, final boolean canUseServerTimeout, final boolean canUseServerMaxRows, final boolean canCachePrepStmts, final int resultSetType, final int resultSetConcurrency, final int defaultFetchSize) throws SQLException {
        super(sql, con, lock, canUseServerTimeout, canUseServerMaxRows, canCachePrepStmts, 1, resultSetType, resultSetConcurrency, defaultFetchSize);
        this.outputParameters = new HashSet<Integer>();
        this.parameterMetaData = null;
        this.outputResult = null;
        this.databaseName = databaseName;
        this.procedureName = procedureName;
    }
    
    public abstract boolean isFunction();
    
    protected void outputResultFromRes(final int i) throws SQLException {
        (this.outputResult = this.results.remove(this.results.size() - i)).next();
    }
    
    @Override
    public void registerOutParameter(final int parameterIndex, final int sqlType) throws SQLException {
        this.checkIndex(parameterIndex);
        this.outputParameters.add(parameterIndex);
        if (!this.parameters.containsKey(parameterIndex - 1)) {
            this.parameters.set(parameterIndex - 1, Parameter.NULL_PARAMETER);
        }
    }
    
    private void checkIndex(final int index) throws SQLException {
        if (index <= 0 || (this.prepareResult != null && index > this.prepareResult.getParameters().length + (this.isFunction() ? 1 : 0)) || (this.prepareResult == null && this.parameterMetaData != null && index > this.parameterMetaData.getParameterCount())) {
            throw this.exceptionFactory().create(String.format("wrong parameter index %s", index));
        }
    }
    
    @Override
    public void registerOutParameter(final int parameterIndex, final int sqlType, final int scale) throws SQLException {
        this.registerOutParameter(parameterIndex, sqlType);
    }
    
    @Override
    public void clearParameters() throws SQLException {
        this.checkNotClosed();
        this.parameters = new ParameterList();
        this.outputParameters.stream().forEach(index -> this.parameters.set(index - 1, Parameter.NULL_PARAMETER));
    }
    
    @Override
    public boolean wasNull() throws SQLException {
        this.checkNotClosed();
        this.checkOutputResult();
        return this.outputResult.wasNull();
    }
    
    private int idxToOutIdx(final int idx) throws SQLException {
        int outputIndex = 1;
        if (idx < 1) {
            throw this.exceptionFactory().create(String.format("wrong index %s", idx));
        }
        if (!this.outputParameters.contains(idx)) {
            throw this.exceptionFactory().create(String.format("index %s not declared as output", idx));
        }
        for (int i = 1; i < idx; ++i) {
            if (this.outputParameters.contains(i)) {
                ++outputIndex;
            }
        }
        return outputIndex;
    }
    
    protected void checkOutputResult() throws SQLException {
        if (this.outputResult == null) {
            throw this.exceptionFactory().create("No output result");
        }
    }
    
    @Override
    public String getString(final int parameterIndex) throws SQLException {
        this.checkNotClosed();
        this.checkOutputResult();
        return this.outputResult.getString(this.idxToOutIdx(parameterIndex));
    }
    
    @Override
    public boolean getBoolean(final int parameterIndex) throws SQLException {
        this.checkNotClosed();
        this.checkOutputResult();
        return this.outputResult.getBoolean(this.idxToOutIdx(parameterIndex));
    }
    
    @Override
    public byte getByte(final int parameterIndex) throws SQLException {
        this.checkNotClosed();
        this.checkOutputResult();
        return this.outputResult.getByte(this.idxToOutIdx(parameterIndex));
    }
    
    @Override
    public short getShort(final int parameterIndex) throws SQLException {
        this.checkNotClosed();
        this.checkOutputResult();
        return this.outputResult.getShort(this.idxToOutIdx(parameterIndex));
    }
    
    @Override
    public int getInt(final int parameterIndex) throws SQLException {
        this.checkNotClosed();
        this.checkOutputResult();
        return this.outputResult.getInt(this.idxToOutIdx(parameterIndex));
    }
    
    @Override
    public long getLong(final int parameterIndex) throws SQLException {
        this.checkNotClosed();
        this.checkOutputResult();
        return this.outputResult.getLong(this.idxToOutIdx(parameterIndex));
    }
    
    @Override
    public float getFloat(final int parameterIndex) throws SQLException {
        this.checkNotClosed();
        this.checkOutputResult();
        return this.outputResult.getFloat(this.idxToOutIdx(parameterIndex));
    }
    
    @Override
    public double getDouble(final int parameterIndex) throws SQLException {
        this.checkNotClosed();
        this.checkOutputResult();
        return this.outputResult.getDouble(this.idxToOutIdx(parameterIndex));
    }
    
    @Deprecated
    @Override
    public BigDecimal getBigDecimal(final int parameterIndex, final int scale) throws SQLException {
        this.checkNotClosed();
        this.checkOutputResult();
        return this.outputResult.getBigDecimal(this.idxToOutIdx(parameterIndex), scale);
    }
    
    @Override
    public byte[] getBytes(final int parameterIndex) throws SQLException {
        this.checkNotClosed();
        this.checkOutputResult();
        return this.outputResult.getBytes(this.idxToOutIdx(parameterIndex));
    }
    
    @Override
    public Date getDate(final int parameterIndex) throws SQLException {
        this.checkNotClosed();
        this.checkOutputResult();
        return this.outputResult.getDate(this.idxToOutIdx(parameterIndex));
    }
    
    @Override
    public Time getTime(final int parameterIndex) throws SQLException {
        this.checkNotClosed();
        this.checkOutputResult();
        return this.outputResult.getTime(this.idxToOutIdx(parameterIndex));
    }
    
    @Override
    public Timestamp getTimestamp(final int parameterIndex) throws SQLException {
        this.checkNotClosed();
        this.checkOutputResult();
        return this.outputResult.getTimestamp(this.idxToOutIdx(parameterIndex));
    }
    
    @Override
    public Object getObject(final int parameterIndex) throws SQLException {
        this.checkNotClosed();
        this.checkOutputResult();
        return this.outputResult.getObject(this.idxToOutIdx(parameterIndex));
    }
    
    @Override
    public BigDecimal getBigDecimal(final int parameterIndex) throws SQLException {
        this.checkNotClosed();
        this.checkOutputResult();
        return this.outputResult.getBigDecimal(this.idxToOutIdx(parameterIndex));
    }
    
    @Override
    public Object getObject(final int parameterIndex, final Map<String, Class<?>> map) throws SQLException {
        this.checkNotClosed();
        this.checkOutputResult();
        return this.outputResult.getObject(this.idxToOutIdx(parameterIndex), map);
    }
    
    @Override
    public Ref getRef(final int parameterIndex) throws SQLException {
        throw this.exceptionFactory().notSupported("Method ResultSet.getRef not supported");
    }
    
    @Override
    public Blob getBlob(final int parameterIndex) throws SQLException {
        this.checkNotClosed();
        this.checkOutputResult();
        return this.outputResult.getBlob(this.idxToOutIdx(parameterIndex));
    }
    
    @Override
    public Clob getClob(final int parameterIndex) throws SQLException {
        this.checkNotClosed();
        this.checkOutputResult();
        return this.outputResult.getClob(this.idxToOutIdx(parameterIndex));
    }
    
    @Override
    public Array getArray(final int parameterIndex) throws SQLException {
        this.checkNotClosed();
        this.checkOutputResult();
        throw this.exceptionFactory().notSupported("Method ResultSet.getArray not supported");
    }
    
    @Override
    public Date getDate(final int parameterIndex, final Calendar cal) throws SQLException {
        this.checkNotClosed();
        this.checkOutputResult();
        return this.outputResult.getDate(this.idxToOutIdx(parameterIndex));
    }
    
    @Override
    public Time getTime(final int parameterIndex, final Calendar cal) throws SQLException {
        this.checkNotClosed();
        this.checkOutputResult();
        return this.outputResult.getTime(this.idxToOutIdx(parameterIndex));
    }
    
    @Override
    public Timestamp getTimestamp(final int parameterIndex, final Calendar cal) throws SQLException {
        this.checkNotClosed();
        this.checkOutputResult();
        return this.outputResult.getTimestamp(this.idxToOutIdx(parameterIndex));
    }
    
    @Override
    public void registerOutParameter(final int parameterIndex, final int sqlType, final String typeName) throws SQLException {
        this.registerOutParameter(parameterIndex, sqlType);
    }
    
    @Override
    public void registerOutParameter(final String parameterName, final int sqlType) throws SQLException {
        this.checkNotClosed();
        this.registerOutParameter(this.nameToIndex(parameterName), sqlType);
    }
    
    private int nameToIndex(final String parameterName) throws SQLException {
        if (parameterName == null) {
            throw this.exceptionFactory().create("parameter name cannot be null");
        }
        if (this.parameterMetaData == null) {
            this.parameterMetaData = this.getParameterMetaData();
        }
        for (int count = this.parameterMetaData.getParameterCount(), i = 1; i <= count; ++i) {
            final String name = this.parameterMetaData.getParameterName(i);
            if (name != null && name.equalsIgnoreCase(parameterName)) {
                return i;
            }
        }
        throw this.exceptionFactory().create(String.format("parameter name %s not found", parameterName));
    }
    
    @Override
    public void registerOutParameter(final String parameterName, final int sqlType, final int scale) throws SQLException {
        this.registerOutParameter(parameterName, sqlType);
    }
    
    @Override
    public void registerOutParameter(final String parameterName, final int sqlType, final String typeName) throws SQLException {
        this.registerOutParameter(parameterName, sqlType);
    }
    
    @Override
    public URL getURL(final int parameterIndex) throws SQLException {
        this.checkNotClosed();
        this.checkOutputResult();
        return this.outputResult.getURL(this.idxToOutIdx(parameterIndex));
    }
    
    @Override
    public void setURL(final String parameterName, final URL val) throws SQLException {
        this.setURL(this.nameToIndex(parameterName), val);
    }
    
    @Override
    public void setNull(final String parameterName, final int sqlType) throws SQLException {
        this.setNull(this.nameToIndex(parameterName), sqlType);
    }
    
    @Override
    public void setBoolean(final String parameterName, final boolean x) throws SQLException {
        this.setBoolean(this.nameToIndex(parameterName), x);
    }
    
    @Override
    public void setByte(final String parameterName, final byte x) throws SQLException {
        this.setByte(this.nameToIndex(parameterName), x);
    }
    
    @Override
    public void setShort(final String parameterName, final short x) throws SQLException {
        this.setShort(this.nameToIndex(parameterName), x);
    }
    
    @Override
    public void setInt(final String parameterName, final int x) throws SQLException {
        this.setInt(this.nameToIndex(parameterName), x);
    }
    
    @Override
    public void setLong(final String parameterName, final long x) throws SQLException {
        this.setLong(this.nameToIndex(parameterName), x);
    }
    
    @Override
    public void setFloat(final String parameterName, final float x) throws SQLException {
        this.setFloat(this.nameToIndex(parameterName), x);
    }
    
    @Override
    public void setDouble(final String parameterName, final double x) throws SQLException {
        this.setDouble(this.nameToIndex(parameterName), x);
    }
    
    @Override
    public void setBigDecimal(final String parameterName, final BigDecimal x) throws SQLException {
        this.setBigDecimal(this.nameToIndex(parameterName), x);
    }
    
    @Override
    public void setString(final String parameterName, final String x) throws SQLException {
        this.setString(this.nameToIndex(parameterName), x);
    }
    
    @Override
    public void setBytes(final String parameterName, final byte[] x) throws SQLException {
        this.setBytes(this.nameToIndex(parameterName), x);
    }
    
    @Override
    public void setDate(final String parameterName, final Date x) throws SQLException {
        this.setDate(this.nameToIndex(parameterName), x);
    }
    
    @Override
    public void setTime(final String parameterName, final Time x) throws SQLException {
        this.setTime(this.nameToIndex(parameterName), x);
    }
    
    @Override
    public void setTimestamp(final String parameterName, final Timestamp x) throws SQLException {
        this.setTimestamp(this.nameToIndex(parameterName), x);
    }
    
    @Override
    public void setAsciiStream(final String parameterName, final InputStream x, final int length) throws SQLException {
        this.setAsciiStream(this.nameToIndex(parameterName), x);
    }
    
    @Override
    public void setBinaryStream(final String parameterName, final InputStream x, final int length) throws SQLException {
        this.setBinaryStream(this.nameToIndex(parameterName), x, length);
    }
    
    @Override
    public void setObject(final String parameterName, final Object x, final int targetSqlType, final int scale) throws SQLException {
        this.setObject(this.nameToIndex(parameterName), x);
    }
    
    @Override
    public void setObject(final String parameterName, final Object x, final int targetSqlType) throws SQLException {
        this.setObject(this.nameToIndex(parameterName), x);
    }
    
    @Override
    public void setObject(final String parameterName, final Object x) throws SQLException {
        this.setObject(this.nameToIndex(parameterName), x);
    }
    
    @Override
    public void setCharacterStream(final String parameterName, final Reader reader, final int length) throws SQLException {
        this.setCharacterStream(this.nameToIndex(parameterName), reader, length);
    }
    
    @Override
    public void setDate(final String parameterName, final Date x, final Calendar cal) throws SQLException {
        this.setDate(this.nameToIndex(parameterName), x, cal);
    }
    
    @Override
    public void setTime(final String parameterName, final Time x, final Calendar cal) throws SQLException {
        this.setTime(this.nameToIndex(parameterName), x, cal);
    }
    
    @Override
    public void setTimestamp(final String parameterName, final Timestamp x, final Calendar cal) throws SQLException {
        this.setTimestamp(this.nameToIndex(parameterName), x, cal);
    }
    
    @Override
    public void setNull(final String parameterName, final int sqlType, final String typeName) throws SQLException {
        this.setNull(this.nameToIndex(parameterName), sqlType, typeName);
    }
    
    @Override
    public String getString(final String parameterName) throws SQLException {
        return this.outputResult.getString(this.idxToOutIdx(this.nameToIndex(parameterName)));
    }
    
    @Override
    public boolean getBoolean(final String parameterName) throws SQLException {
        return this.outputResult.getBoolean(this.idxToOutIdx(this.nameToIndex(parameterName)));
    }
    
    @Override
    public byte getByte(final String parameterName) throws SQLException {
        return this.outputResult.getByte(this.idxToOutIdx(this.nameToIndex(parameterName)));
    }
    
    @Override
    public short getShort(final String parameterName) throws SQLException {
        return this.outputResult.getShort(this.idxToOutIdx(this.nameToIndex(parameterName)));
    }
    
    @Override
    public int getInt(final String parameterName) throws SQLException {
        return this.outputResult.getInt(this.idxToOutIdx(this.nameToIndex(parameterName)));
    }
    
    @Override
    public long getLong(final String parameterName) throws SQLException {
        return this.outputResult.getLong(this.idxToOutIdx(this.nameToIndex(parameterName)));
    }
    
    @Override
    public float getFloat(final String parameterName) throws SQLException {
        return this.outputResult.getFloat(this.idxToOutIdx(this.nameToIndex(parameterName)));
    }
    
    @Override
    public double getDouble(final String parameterName) throws SQLException {
        return this.outputResult.getDouble(this.idxToOutIdx(this.nameToIndex(parameterName)));
    }
    
    @Override
    public byte[] getBytes(final String parameterName) throws SQLException {
        return this.outputResult.getBytes(this.idxToOutIdx(this.nameToIndex(parameterName)));
    }
    
    @Override
    public Date getDate(final String parameterName) throws SQLException {
        return this.outputResult.getDate(this.idxToOutIdx(this.nameToIndex(parameterName)));
    }
    
    @Override
    public Time getTime(final String parameterName) throws SQLException {
        return this.outputResult.getTime(this.idxToOutIdx(this.nameToIndex(parameterName)));
    }
    
    @Override
    public Timestamp getTimestamp(final String parameterName) throws SQLException {
        return this.outputResult.getTimestamp(this.idxToOutIdx(this.nameToIndex(parameterName)));
    }
    
    @Override
    public Object getObject(final String parameterName) throws SQLException {
        return this.outputResult.getObject(this.idxToOutIdx(this.nameToIndex(parameterName)));
    }
    
    @Override
    public BigDecimal getBigDecimal(final String parameterName) throws SQLException {
        return this.outputResult.getBigDecimal(this.idxToOutIdx(this.nameToIndex(parameterName)));
    }
    
    @Override
    public Object getObject(final String parameterName, final Map<String, Class<?>> map) throws SQLException {
        return this.outputResult.getObject(this.idxToOutIdx(this.nameToIndex(parameterName)), map);
    }
    
    @Override
    public Ref getRef(final String parameterName) throws SQLException {
        throw this.exceptionFactory().notSupported("Method ResultSet.getRef not supported");
    }
    
    @Override
    public Blob getBlob(final String parameterName) throws SQLException {
        return this.outputResult.getBlob(this.idxToOutIdx(this.nameToIndex(parameterName)));
    }
    
    @Override
    public Clob getClob(final String parameterName) throws SQLException {
        return this.outputResult.getClob(this.idxToOutIdx(this.nameToIndex(parameterName)));
    }
    
    @Override
    public Array getArray(final String parameterName) throws SQLException {
        throw this.exceptionFactory().notSupported("Method ResultSet.getArray not supported");
    }
    
    @Override
    public Date getDate(final String parameterName, final Calendar cal) throws SQLException {
        return this.outputResult.getDate(this.idxToOutIdx(this.nameToIndex(parameterName)), cal);
    }
    
    @Override
    public Time getTime(final String parameterName, final Calendar cal) throws SQLException {
        return this.outputResult.getTime(this.idxToOutIdx(this.nameToIndex(parameterName)), cal);
    }
    
    @Override
    public Timestamp getTimestamp(final String parameterName, final Calendar cal) throws SQLException {
        return this.outputResult.getTimestamp(this.idxToOutIdx(this.nameToIndex(parameterName)), cal);
    }
    
    @Override
    public URL getURL(final String parameterName) throws SQLException {
        return this.outputResult.getURL(this.idxToOutIdx(this.nameToIndex(parameterName)));
    }
    
    @Override
    public RowId getRowId(final int parameterIndex) throws SQLException {
        throw this.exceptionFactory().notSupported("RowId are not supported");
    }
    
    @Override
    public RowId getRowId(final String parameterName) throws SQLException {
        throw this.exceptionFactory().notSupported("RowId are not supported");
    }
    
    @Override
    public void setRowId(final String parameterName, final RowId x) throws SQLException {
        throw this.exceptionFactory().notSupported("RowId parameter are not supported");
    }
    
    @Override
    public void setNString(final String parameterName, final String value) throws SQLException {
        this.setNString(this.nameToIndex(parameterName), value);
    }
    
    @Override
    public void setNCharacterStream(final String parameterName, final Reader value, final long length) throws SQLException {
        this.setNCharacterStream(this.nameToIndex(parameterName), value, length);
    }
    
    @Override
    public void setNClob(final String parameterName, final NClob value) throws SQLException {
        this.setNClob(this.nameToIndex(parameterName), value);
    }
    
    @Override
    public void setClob(final String parameterName, final Reader reader, final long length) throws SQLException {
        this.setClob(this.nameToIndex(parameterName), reader, length);
    }
    
    @Override
    public void setBlob(final String parameterName, final InputStream inputStream, final long length) throws SQLException {
        this.setBlob(this.nameToIndex(parameterName), inputStream, length);
    }
    
    @Override
    public void setNClob(final String parameterName, final Reader reader, final long length) throws SQLException {
        this.setNClob(this.nameToIndex(parameterName), reader, length);
    }
    
    @Override
    public NClob getNClob(final int parameterIndex) throws SQLException {
        this.checkNotClosed();
        this.checkOutputResult();
        return this.outputResult.getNClob(this.idxToOutIdx(parameterIndex));
    }
    
    @Override
    public NClob getNClob(final String parameterName) throws SQLException {
        return this.getNClob(this.nameToIndex(parameterName));
    }
    
    @Override
    public void setSQLXML(final String parameterName, final SQLXML xmlObject) throws SQLException {
        throw this.exceptionFactory().notSupported("SQLXML parameter are not supported");
    }
    
    @Override
    public SQLXML getSQLXML(final int parameterIndex) throws SQLException {
        throw this.exceptionFactory().notSupported("SQLXML are not supported");
    }
    
    @Override
    public SQLXML getSQLXML(final String parameterName) throws SQLException {
        throw this.exceptionFactory().notSupported("SQLXML are not supported");
    }
    
    private ExceptionFactory exceptionFactory() {
        return this.con.getExceptionFactory().of(this);
    }
    
    @Override
    public String getNString(final int parameterIndex) throws SQLException {
        this.checkNotClosed();
        this.checkOutputResult();
        return this.outputResult.getNString(this.idxToOutIdx(parameterIndex));
    }
    
    @Override
    public String getNString(final String parameterName) throws SQLException {
        return this.getNString(this.nameToIndex(parameterName));
    }
    
    @Override
    public Reader getNCharacterStream(final int parameterIndex) throws SQLException {
        this.checkNotClosed();
        this.checkOutputResult();
        return this.outputResult.getNCharacterStream(this.idxToOutIdx(parameterIndex));
    }
    
    @Override
    public Reader getNCharacterStream(final String parameterName) throws SQLException {
        return this.getNCharacterStream(this.nameToIndex(parameterName));
    }
    
    @Override
    public Reader getCharacterStream(final int parameterIndex) throws SQLException {
        this.checkNotClosed();
        this.checkOutputResult();
        return this.outputResult.getCharacterStream(this.idxToOutIdx(parameterIndex));
    }
    
    @Override
    public Reader getCharacterStream(final String parameterName) throws SQLException {
        return this.getNCharacterStream(this.nameToIndex(parameterName));
    }
    
    @Override
    public void setBlob(final String parameterName, final Blob x) throws SQLException {
        this.setBlob(this.nameToIndex(parameterName), x);
    }
    
    @Override
    public void setClob(final String parameterName, final Clob x) throws SQLException {
        this.setClob(this.nameToIndex(parameterName), x);
    }
    
    @Override
    public void setAsciiStream(final String parameterName, final InputStream x, final long length) throws SQLException {
        this.setAsciiStream(this.nameToIndex(parameterName), x, length);
    }
    
    @Override
    public void setBinaryStream(final String parameterName, final InputStream x, final long length) throws SQLException {
        this.setBinaryStream(this.nameToIndex(parameterName), x, length);
    }
    
    @Override
    public void setCharacterStream(final String parameterName, final Reader reader, final long length) throws SQLException {
        this.setCharacterStream(this.nameToIndex(parameterName), reader, length);
    }
    
    @Override
    public void setAsciiStream(final String parameterName, final InputStream x) throws SQLException {
        this.setAsciiStream(this.nameToIndex(parameterName), x);
    }
    
    @Override
    public void setBinaryStream(final String parameterName, final InputStream x) throws SQLException {
        this.setBinaryStream(this.nameToIndex(parameterName), x);
    }
    
    @Override
    public void setCharacterStream(final String parameterName, final Reader reader) throws SQLException {
        this.setCharacterStream(this.nameToIndex(parameterName), reader);
    }
    
    @Override
    public void setNCharacterStream(final String parameterName, final Reader value) throws SQLException {
        this.setNCharacterStream(this.nameToIndex(parameterName), value);
    }
    
    @Override
    public void setClob(final String parameterName, final Reader reader) throws SQLException {
        this.setClob(this.nameToIndex(parameterName), reader);
    }
    
    @Override
    public void setBlob(final String parameterName, final InputStream inputStream) throws SQLException {
        this.setBlob(this.nameToIndex(parameterName), inputStream);
    }
    
    @Override
    public void setNClob(final String parameterName, final Reader reader) throws SQLException {
        this.setNClob(this.nameToIndex(parameterName), reader);
    }
    
    @Override
    public <T> T getObject(final int parameterIndex, final Class<T> type) throws SQLException {
        this.checkNotClosed();
        this.checkOutputResult();
        return this.outputResult.getObject(this.idxToOutIdx(parameterIndex), type);
    }
    
    @Override
    public <T> T getObject(final String parameterName, final Class<T> type) throws SQLException {
        return this.getObject(this.nameToIndex(parameterName), type);
    }
    
    @Override
    public void setObject(final String parameterName, final Object x, final SQLType targetSqlType, final int scaleOrLength) throws SQLException {
        this.setObject(this.nameToIndex(parameterName), x, targetSqlType, scaleOrLength);
    }
    
    @Override
    public void setObject(final String parameterName, final Object x, final SQLType targetSqlType) throws SQLException {
        this.setObject(this.nameToIndex(parameterName), x, targetSqlType);
    }
    
    @Override
    public void registerOutParameter(final int parameterIndex, final SQLType sqlType) throws SQLException {
        this.registerOutParameter(parameterIndex, 0);
    }
    
    @Override
    public void registerOutParameter(final int parameterIndex, final SQLType sqlType, final int scale) throws SQLException {
        this.registerOutParameter(parameterIndex, sqlType);
    }
    
    @Override
    public void registerOutParameter(final int parameterIndex, final SQLType sqlType, final String typeName) throws SQLException {
        this.registerOutParameter(parameterIndex, sqlType);
    }
    
    @Override
    public void registerOutParameter(final String parameterName, final SQLType sqlType) throws SQLException {
        this.registerOutParameter(this.nameToIndex(parameterName), sqlType);
    }
    
    @Override
    public void registerOutParameter(final String parameterName, final SQLType sqlType, final int scale) throws SQLException {
        this.registerOutParameter(this.nameToIndex(parameterName), sqlType);
    }
    
    @Override
    public void registerOutParameter(final String parameterName, final SQLType sqlType, final String typeName) throws SQLException {
        this.registerOutParameter(this.nameToIndex(parameterName), sqlType);
    }
    
    @Override
    public CallableParameterMetaData getParameterMetaData() throws SQLException {
        final PreparedStatement prep = new ClientPreparedStatement("SELECT * from information_schema.PARAMETERS WHERE SPECIFIC_NAME = ? AND SPECIFIC_SCHEMA = ? ORDER BY ORDINAL_POSITION", this.con, this.lock, false, false, 2, 1003, 1007, 0);
        prep.setString(1, this.procedureName);
        prep.setString(2, this.databaseName);
        final ResultSet rs = prep.executeQuery();
        return this.parameterMetaData = new CallableParameterMetaData(rs, this.isFunction());
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.jdbc;

import java.sql.SQLXML;
import java.sql.NClob;
import java.sql.RowId;
import java.sql.ParameterMetaData;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import java.sql.ResultSetMetaData;
import java.net.URL;
import ru.elementcraft.commons.__libraries__.h2.util.IOUtils;
import ru.elementcraft.commons.__libraries__.h2.value.ValueVarbinary;
import java.sql.Array;
import java.io.Reader;
import java.sql.Clob;
import java.sql.Blob;
import java.io.InputStream;
import java.util.Calendar;
import java.sql.Ref;
import ru.elementcraft.commons.__libraries__.h2.value.ValueDouble;
import ru.elementcraft.commons.__libraries__.h2.value.ValueReal;
import ru.elementcraft.commons.__libraries__.h2.value.ValueBigint;
import ru.elementcraft.commons.__libraries__.h2.value.ValueSmallint;
import ru.elementcraft.commons.__libraries__.h2.value.ValueTinyint;
import ru.elementcraft.commons.__libraries__.h2.value.ValueBoolean;
import java.sql.SQLType;
import ru.elementcraft.commons.__libraries__.h2.value.DataType;
import ru.elementcraft.commons.__libraries__.h2.value.ValueToObjectConverter;
import java.sql.Timestamp;
import java.sql.Time;
import java.util.TimeZone;
import ru.elementcraft.commons.__libraries__.h2.util.LegacyDateTimeUtils;
import java.sql.Date;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNumeric;
import java.math.BigDecimal;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.value.ValueVarchar;
import ru.elementcraft.commons.__libraries__.h2.value.ValueInteger;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.expression.ParameterInterface;
import ru.elementcraft.commons.__libraries__.h2.result.ResultWithGeneratedKeys;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.h2.result.ResultInterface;
import ru.elementcraft.commons.__libraries__.h2.message.TraceObject;
import java.sql.ResultSet;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.h2.result.MergedResult;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.command.CommandInterface;
import java.sql.PreparedStatement;

public class JdbcPreparedStatement extends JdbcStatement implements PreparedStatement
{
    protected CommandInterface command;
    private ArrayList<Value[]> batchParameters;
    private MergedResult batchIdentities;
    private HashMap<String, Integer> cachedColumnLabelMap;
    private final Object generatedKeysRequest;
    
    JdbcPreparedStatement(final JdbcConnection jdbcConnection, final String s, final int n, final int n2, final int n3, final Object generatedKeysRequest) {
        super(jdbcConnection, n, n2, n3);
        this.generatedKeysRequest = generatedKeysRequest;
        this.setTrace(this.session.getTrace(), 3, n);
        this.command = jdbcConnection.prepareCommand(s, this.fetchSize);
    }
    
    void setCachedColumnLabelMap(final HashMap<String, Integer> cachedColumnLabelMap) {
        this.cachedColumnLabelMap = cachedColumnLabelMap;
    }
    
    @Override
    public ResultSet executeQuery() throws SQLException {
        try {
            final int nextId = TraceObject.getNextId(4);
            this.debugCodeAssign("ResultSet", 4, nextId, "executeQuery()");
            this.batchIdentities = null;
            synchronized (this.session) {
                this.checkClosed();
                this.closeOldResultSet();
                boolean lazy = false;
                final boolean b = this.resultSetType != 1003;
                final boolean b2 = this.resultSetConcurrency == 1008;
                ResultInterface executeQuery;
                try {
                    this.setExecutingStatement(this.command);
                    executeQuery = this.command.executeQuery(this.maxRows, b);
                    lazy = executeQuery.isLazy();
                }
                finally {
                    if (!lazy) {
                        this.setExecutingStatement(null);
                    }
                }
                this.resultSet = new JdbcResultSet(this.conn, this, this.command, executeQuery, nextId, b, b2, this.cachedColumnLabelMap);
            }
            return this.resultSet;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public int executeUpdate() throws SQLException {
        try {
            this.debugCodeCall("executeUpdate");
            this.checkClosed();
            this.batchIdentities = null;
            final long executeUpdateInternal = this.executeUpdateInternal();
            return (executeUpdateInternal <= 2147483647L) ? ((int)executeUpdateInternal) : -2;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public long executeLargeUpdate() throws SQLException {
        try {
            this.debugCodeCall("executeLargeUpdate");
            this.checkClosed();
            this.batchIdentities = null;
            return this.executeUpdateInternal();
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    private long executeUpdateInternal() {
        this.closeOldResultSet();
        synchronized (this.session) {
            try {
                this.setExecutingStatement(this.command);
                final ResultWithGeneratedKeys executeUpdate = this.command.executeUpdate(this.generatedKeysRequest);
                this.updateCount = executeUpdate.getUpdateCount();
                final ResultInterface generatedKeys = executeUpdate.getGeneratedKeys();
                if (generatedKeys != null) {
                    this.generatedKeys = new JdbcResultSet(this.conn, this, this.command, generatedKeys, TraceObject.getNextId(4), true, false, false);
                }
            }
            finally {
                this.setExecutingStatement(null);
            }
        }
        return this.updateCount;
    }
    
    @Override
    public boolean execute() throws SQLException {
        try {
            final int nextId = TraceObject.getNextId(4);
            this.debugCodeCall("execute");
            this.checkClosed();
            boolean b;
            synchronized (this.session) {
                this.closeOldResultSet();
                boolean lazy = false;
                try {
                    this.setExecutingStatement(this.command);
                    if (this.command.isQuery()) {
                        b = true;
                        final boolean b2 = this.resultSetType != 1003;
                        final boolean b3 = this.resultSetConcurrency == 1008;
                        final ResultInterface executeQuery = this.command.executeQuery(this.maxRows, b2);
                        lazy = executeQuery.isLazy();
                        this.resultSet = new JdbcResultSet(this.conn, this, this.command, executeQuery, nextId, b2, b3, this.cachedColumnLabelMap);
                    }
                    else {
                        b = false;
                        final ResultWithGeneratedKeys executeUpdate = this.command.executeUpdate(this.generatedKeysRequest);
                        this.updateCount = executeUpdate.getUpdateCount();
                        final ResultInterface generatedKeys = executeUpdate.getGeneratedKeys();
                        if (generatedKeys != null) {
                            this.generatedKeys = new JdbcResultSet(this.conn, this, this.command, generatedKeys, nextId, true, false, false);
                        }
                    }
                }
                finally {
                    if (!lazy) {
                        this.setExecutingStatement(null);
                    }
                }
            }
            return b;
        }
        catch (final Throwable t) {
            throw this.logAndConvert(t);
        }
    }
    
    @Override
    public void clearParameters() throws SQLException {
        try {
            this.debugCodeCall("clearParameters");
            this.checkClosed();
            final Iterator<? extends ParameterInterface> iterator = this.command.getParameters().iterator();
            while (iterator.hasNext()) {
                ((ParameterInterface)iterator.next()).setValue(null, this.batchParameters == null);
            }
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public ResultSet executeQuery(final String s) throws SQLException {
        try {
            this.debugCodeCall("executeQuery", s);
            throw DbException.get(90130);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void addBatch(final String s) throws SQLException {
        try {
            this.debugCodeCall("addBatch", s);
            throw DbException.get(90130);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void setNull(final int i, final int j) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("setNull(" + i + ", " + j + ')');
            }
            this.setParameter(i, ValueNull.INSTANCE);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void setInt(final int i, final int j) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("setInt(" + i + ", " + j + ')');
            }
            this.setParameter(i, ValueInteger.get(j));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void setString(final int i, final String s) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("setString(" + i + ", " + TraceObject.quote(s) + ')');
            }
            this.setParameter(i, (s == null) ? ValueNull.INSTANCE : ValueVarchar.get(s, this.conn));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void setBigDecimal(final int i, final BigDecimal bigDecimal) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("setBigDecimal(" + i + ", " + TraceObject.quoteBigDecimal(bigDecimal) + ')');
            }
            this.setParameter(i, (bigDecimal == null) ? ValueNull.INSTANCE : ValueNumeric.getAnyScale(bigDecimal));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void setDate(final int i, final Date date) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("setDate(" + i + ", " + TraceObject.quoteDate(date) + ')');
            }
            this.setParameter(i, (date == null) ? ValueNull.INSTANCE : LegacyDateTimeUtils.fromDate(this.conn, null, date));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void setTime(final int i, final Time time) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("setTime(" + i + ", " + TraceObject.quoteTime(time) + ')');
            }
            this.setParameter(i, (time == null) ? ValueNull.INSTANCE : LegacyDateTimeUtils.fromTime(this.conn, null, time));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void setTimestamp(final int i, final Timestamp timestamp) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("setTimestamp(" + i + ", " + TraceObject.quoteTimestamp(timestamp) + ')');
            }
            this.setParameter(i, (timestamp == null) ? ValueNull.INSTANCE : LegacyDateTimeUtils.fromTimestamp(this.conn, null, timestamp));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void setObject(final int i, final Object o) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("setObject(" + i + ", x)");
            }
            if (o == null) {
                this.setParameter(i, ValueNull.INSTANCE);
            }
            else {
                this.setParameter(i, ValueToObjectConverter.objectToValue(this.session, o, -1));
            }
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void setObject(final int i, final Object o, final int j) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("setObject(" + i + ", x, " + j + ')');
            }
            this.setObjectWithType(i, o, DataType.convertSQLTypeToValueType(j));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void setObject(final int i, final Object o, final int j, final int k) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("setObject(" + i + ", x, " + j + ", " + k + ')');
            }
            this.setObjectWithType(i, o, DataType.convertSQLTypeToValueType(j));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void setObject(final int i, final Object o, final SQLType sqlType) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("setObject(" + i + ", x, " + DataType.sqlTypeToString(sqlType) + ')');
            }
            this.setObjectWithType(i, o, DataType.convertSQLTypeToValueType(sqlType));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void setObject(final int i, final Object o, final SQLType sqlType, final int j) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("setObject(" + i + ", x, " + DataType.sqlTypeToString(sqlType) + ", " + j + ')');
            }
            this.setObjectWithType(i, o, DataType.convertSQLTypeToValueType(sqlType));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    private void setObjectWithType(final int n, final Object o, final int n2) {
        if (o == null) {
            this.setParameter(n, ValueNull.INSTANCE);
        }
        else {
            Value value = ValueToObjectConverter.objectToValue(this.conn.getSession(), o, n2);
            if (n2 != -1) {
                value = value.convertTo(n2, this.conn);
            }
            this.setParameter(n, value);
        }
    }
    
    @Override
    public void setBoolean(final int i, final boolean b) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("setBoolean(" + i + ", " + b + ')');
            }
            this.setParameter(i, ValueBoolean.get(b));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void setByte(final int i, final byte j) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("setByte(" + i + ", " + j + ')');
            }
            this.setParameter(i, ValueTinyint.get(j));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void setShort(final int i, final short j) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("setShort(" + i + ", (short) " + j + ')');
            }
            this.setParameter(i, ValueSmallint.get(j));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void setLong(final int i, final long lng) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("setLong(" + i + ", " + lng + "L)");
            }
            this.setParameter(i, ValueBigint.get(lng));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void setFloat(final int i, final float f) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("setFloat(" + i + ", " + f + "f)");
            }
            this.setParameter(i, ValueReal.get(f));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void setDouble(final int i, final double d) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("setDouble(" + i + ", " + d + "d)");
            }
            this.setParameter(i, ValueDouble.get(d));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void setRef(final int n, final Ref ref) throws SQLException {
        throw this.unsupported("ref");
    }
    
    @Override
    public void setDate(final int i, final Date date, final Calendar calendar) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("setDate(" + i + ", " + TraceObject.quoteDate(date) + ", calendar)");
            }
            if (date == null) {
                this.setParameter(i, ValueNull.INSTANCE);
            }
            else {
                this.setParameter(i, LegacyDateTimeUtils.fromDate(this.conn, (calendar != null) ? calendar.getTimeZone() : null, date));
            }
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void setTime(final int i, final Time time, final Calendar calendar) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("setTime(" + i + ", " + TraceObject.quoteTime(time) + ", calendar)");
            }
            if (time == null) {
                this.setParameter(i, ValueNull.INSTANCE);
            }
            else {
                this.setParameter(i, LegacyDateTimeUtils.fromTime(this.conn, (calendar != null) ? calendar.getTimeZone() : null, time));
            }
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void setTimestamp(final int i, final Timestamp timestamp, final Calendar calendar) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("setTimestamp(" + i + ", " + TraceObject.quoteTimestamp(timestamp) + ", calendar)");
            }
            if (timestamp == null) {
                this.setParameter(i, ValueNull.INSTANCE);
            }
            else {
                this.setParameter(i, LegacyDateTimeUtils.fromTimestamp(this.conn, (calendar != null) ? calendar.getTimeZone() : null, timestamp));
            }
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Deprecated
    @Override
    public void setUnicodeStream(final int n, final InputStream inputStream, final int n2) throws SQLException {
        throw this.unsupported("unicodeStream");
    }
    
    @Override
    public void setNull(final int i, final int j, final String s) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("setNull(" + i + ", " + j + ", " + TraceObject.quote(s) + ')');
            }
            this.setNull(i, j);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void setBlob(final int i, final Blob blob) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("setBlob(" + i + ", x)");
            }
            this.checkClosed();
            Value value;
            if (blob == null) {
                value = ValueNull.INSTANCE;
            }
            else {
                value = this.conn.createBlob(blob.getBinaryStream(), -1L);
            }
            this.setParameter(i, value);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void setBlob(final int i, final InputStream inputStream) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("setBlob(" + i + ", x)");
            }
            this.checkClosed();
            this.setParameter(i, this.conn.createBlob(inputStream, -1L));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void setClob(final int i, final Clob clob) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("setClob(" + i + ", x)");
            }
            this.checkClosed();
            Value value;
            if (clob == null) {
                value = ValueNull.INSTANCE;
            }
            else {
                value = this.conn.createClob(clob.getCharacterStream(), -1L);
            }
            this.setParameter(i, value);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void setClob(final int i, final Reader reader) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("setClob(" + i + ", x)");
            }
            this.checkClosed();
            Value value;
            if (reader == null) {
                value = ValueNull.INSTANCE;
            }
            else {
                value = this.conn.createClob(reader, -1L);
            }
            this.setParameter(i, value);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void setArray(final int i, final Array array) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("setArray(" + i + ", x)");
            }
            this.checkClosed();
            Value value;
            if (array == null) {
                value = ValueNull.INSTANCE;
            }
            else {
                value = ValueToObjectConverter.objectToValue(this.session, array.getArray(), 40);
            }
            this.setParameter(i, value);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void setBytes(final int i, final byte[] array) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("setBytes(" + i + ", " + TraceObject.quoteBytes(array) + ')');
            }
            this.setParameter(i, (array == null) ? ValueNull.INSTANCE : ValueVarbinary.get(array));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void setBinaryStream(final int i, final InputStream inputStream, final long lng) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("setBinaryStream(" + i + ", x, " + lng + "L)");
            }
            this.checkClosed();
            this.setParameter(i, this.conn.createBlob(inputStream, lng));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void setBinaryStream(final int n, final InputStream inputStream, final int n2) throws SQLException {
        this.setBinaryStream(n, inputStream, (long)n2);
    }
    
    @Override
    public void setBinaryStream(final int n, final InputStream inputStream) throws SQLException {
        this.setBinaryStream(n, inputStream, -1);
    }
    
    @Override
    public void setAsciiStream(final int n, final InputStream inputStream, final int n2) throws SQLException {
        this.setAsciiStream(n, inputStream, (long)n2);
    }
    
    @Override
    public void setAsciiStream(final int i, final InputStream inputStream, final long lng) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("setAsciiStream(" + i + ", x, " + lng + "L)");
            }
            this.checkClosed();
            this.setParameter(i, this.conn.createClob(IOUtils.getAsciiReader(inputStream), lng));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void setAsciiStream(final int n, final InputStream inputStream) throws SQLException {
        this.setAsciiStream(n, inputStream, -1);
    }
    
    @Override
    public void setCharacterStream(final int n, final Reader reader, final int n2) throws SQLException {
        this.setCharacterStream(n, reader, (long)n2);
    }
    
    @Override
    public void setCharacterStream(final int n, final Reader reader) throws SQLException {
        this.setCharacterStream(n, reader, -1);
    }
    
    @Override
    public void setCharacterStream(final int i, final Reader reader, final long lng) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("setCharacterStream(" + i + ", x, " + lng + "L)");
            }
            this.checkClosed();
            this.setParameter(i, this.conn.createClob(reader, lng));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void setURL(final int n, final URL url) throws SQLException {
        throw this.unsupported("url");
    }
    
    @Override
    public ResultSetMetaData getMetaData() throws SQLException {
        try {
            this.debugCodeCall("getMetaData");
            this.checkClosed();
            final ResultInterface metaData = this.command.getMetaData();
            if (metaData == null) {
                return null;
            }
            final int nextId = TraceObject.getNextId(5);
            this.debugCodeAssign("ResultSetMetaData", 5, nextId, "getMetaData()");
            return new JdbcResultSetMetaData(null, this, metaData, this.conn.getCatalog(), this.session.getTrace(), nextId);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void clearBatch() throws SQLException {
        try {
            this.debugCodeCall("clearBatch");
            this.checkClosed();
            this.batchParameters = null;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void close() throws SQLException {
        try {
            super.close();
            this.batchParameters = null;
            this.batchIdentities = null;
            if (this.command != null) {
                this.command.close();
                this.command = null;
            }
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public int[] executeBatch() throws SQLException {
        try {
            this.debugCodeCall("executeBatch");
            if (this.batchParameters == null) {
                this.batchParameters = new ArrayList<Value[]>();
            }
            this.batchIdentities = new MergedResult();
            final int size = this.batchParameters.size();
            final int[] array = new int[size];
            final SQLException ex = new SQLException();
            this.checkClosed();
            for (int i = 0; i < size; ++i) {
                final long executeBatchElement = this.executeBatchElement(this.batchParameters.get(i), ex);
                array[i] = ((executeBatchElement <= 2147483647L) ? ((int)executeBatchElement) : -2);
            }
            this.batchParameters = null;
            final SQLException nextException = ex.getNextException();
            if (nextException != null) {
                throw new JdbcBatchUpdateException(nextException, array);
            }
            return array;
        }
        catch (final Exception ex2) {
            throw this.logAndConvert(ex2);
        }
    }
    
    @Override
    public long[] executeLargeBatch() throws SQLException {
        try {
            this.debugCodeCall("executeLargeBatch");
            if (this.batchParameters == null) {
                this.batchParameters = new ArrayList<Value[]>();
            }
            this.batchIdentities = new MergedResult();
            final int size = this.batchParameters.size();
            final long[] array = new long[size];
            final SQLException ex = new SQLException();
            this.checkClosed();
            for (int i = 0; i < size; ++i) {
                array[i] = this.executeBatchElement(this.batchParameters.get(i), ex);
            }
            this.batchParameters = null;
            final SQLException nextException = ex.getNextException();
            if (nextException != null) {
                throw new JdbcBatchUpdateException(nextException, array);
            }
            return array;
        }
        catch (final Exception ex2) {
            throw this.logAndConvert(ex2);
        }
    }
    
    private long executeBatchElement(final Value[] array, final SQLException ex) {
        final ArrayList<? extends ParameterInterface> parameters = this.command.getParameters();
        for (int i = 0; i < array.length; ++i) {
            ((ParameterInterface)parameters.get(i)).setValue(array[i], false);
        }
        long executeUpdateInternal;
        try {
            executeUpdateInternal = this.executeUpdateInternal();
            this.batchIdentities.add(((JdbcResultSet)super.getGeneratedKeys()).result);
        }
        catch (final Exception ex2) {
            ex.setNextException(this.logAndConvert(ex2));
            executeUpdateInternal = -3L;
        }
        return executeUpdateInternal;
    }
    
    @Override
    public ResultSet getGeneratedKeys() throws SQLException {
        if (this.batchIdentities != null) {
            try {
                final int nextId = TraceObject.getNextId(4);
                this.debugCodeAssign("ResultSet", 4, nextId, "getGeneratedKeys()");
                this.checkClosed();
                this.generatedKeys = new JdbcResultSet(this.conn, this, null, this.batchIdentities.getResult(), nextId, true, false, false);
            }
            catch (final Exception ex) {
                throw this.logAndConvert(ex);
            }
        }
        return super.getGeneratedKeys();
    }
    
    @Override
    public void addBatch() throws SQLException {
        try {
            this.debugCodeCall("addBatch");
            this.checkClosed();
            final ArrayList<? extends ParameterInterface> parameters = this.command.getParameters();
            final int size = parameters.size();
            final Value[] e = new Value[size];
            for (int i = 0; i < size; ++i) {
                final ParameterInterface parameterInterface = parameters.get(i);
                parameterInterface.checkSet();
                e[i] = parameterInterface.getParamValue();
            }
            if (this.batchParameters == null) {
                this.batchParameters = Utils.newSmallArrayList();
            }
            this.batchParameters.add(e);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public ParameterMetaData getParameterMetaData() throws SQLException {
        try {
            final int nextId = TraceObject.getNextId(11);
            this.debugCodeAssign("ParameterMetaData", 11, nextId, "getParameterMetaData()");
            this.checkClosed();
            return new JdbcParameterMetaData(this.session.getTrace(), this, this.command, nextId);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    private void setParameter(int index, final Value value) {
        this.checkClosed();
        --index;
        final ArrayList<? extends ParameterInterface> parameters = this.command.getParameters();
        if (index < 0 || index >= parameters.size()) {
            throw DbException.getInvalidValueException("parameterIndex", index + 1);
        }
        ((ParameterInterface)parameters.get(index)).setValue(value, this.batchParameters == null);
    }
    
    @Override
    public void setRowId(final int n, final RowId rowId) throws SQLException {
        throw this.unsupported("rowId");
    }
    
    @Override
    public void setNString(final int i, final String s) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("setNString(" + i + ", " + TraceObject.quote(s) + ')');
            }
            this.setParameter(i, (s == null) ? ValueNull.INSTANCE : ValueVarchar.get(s, this.conn));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void setNCharacterStream(final int i, final Reader reader, final long lng) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("setNCharacterStream(" + i + ", x, " + lng + "L)");
            }
            this.checkClosed();
            this.setParameter(i, this.conn.createClob(reader, lng));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void setNCharacterStream(final int n, final Reader reader) throws SQLException {
        this.setNCharacterStream(n, reader, -1L);
    }
    
    @Override
    public void setNClob(final int i, final NClob nClob) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("setNClob(" + i + ", x)");
            }
            this.checkClosed();
            Value value;
            if (nClob == null) {
                value = ValueNull.INSTANCE;
            }
            else {
                value = this.conn.createClob(nClob.getCharacterStream(), -1L);
            }
            this.setParameter(i, value);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void setNClob(final int i, final Reader reader) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("setNClob(" + i + ", x)");
            }
            this.checkClosed();
            this.setParameter(i, this.conn.createClob(reader, -1L));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void setClob(final int i, final Reader reader, final long lng) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("setClob(" + i + ", x, " + lng + "L)");
            }
            this.checkClosed();
            this.setParameter(i, this.conn.createClob(reader, lng));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void setBlob(final int i, final InputStream inputStream, final long lng) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("setBlob(" + i + ", x, " + lng + "L)");
            }
            this.checkClosed();
            this.setParameter(i, this.conn.createBlob(inputStream, lng));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void setNClob(final int i, final Reader reader, final long lng) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("setNClob(" + i + ", x, " + lng + "L)");
            }
            this.checkClosed();
            this.setParameter(i, this.conn.createClob(reader, lng));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void setSQLXML(final int i, final SQLXML sqlxml) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("setSQLXML(" + i + ", x)");
            }
            this.checkClosed();
            Value value;
            if (sqlxml == null) {
                value = ValueNull.INSTANCE;
            }
            else {
                value = this.conn.createClob(sqlxml.getCharacterStream(), -1L);
            }
            this.setParameter(i, value);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public String toString() {
        return this.getTraceObjectName() + ": " + this.command;
    }
}

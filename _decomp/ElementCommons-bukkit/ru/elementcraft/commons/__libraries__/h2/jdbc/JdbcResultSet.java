// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.jdbc;

import ru.elementcraft.commons.__libraries__.h2.value.CompareMode;
import java.sql.SQLXML;
import java.sql.NClob;
import java.sql.RowId;
import ru.elementcraft.commons.__libraries__.h2.engine.Session;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.engine.SysProperties;
import ru.elementcraft.commons.__libraries__.h2.result.UpdatableRow;
import ru.elementcraft.commons.__libraries__.h2.value.DataType;
import java.sql.SQLType;
import ru.elementcraft.commons.__libraries__.h2.value.ValueVarchar;
import ru.elementcraft.commons.__libraries__.h2.value.ValueDouble;
import ru.elementcraft.commons.__libraries__.h2.value.ValueReal;
import ru.elementcraft.commons.__libraries__.h2.value.ValueBigint;
import ru.elementcraft.commons.__libraries__.h2.value.ValueInteger;
import ru.elementcraft.commons.__libraries__.h2.value.ValueSmallint;
import ru.elementcraft.commons.__libraries__.h2.value.ValueVarbinary;
import ru.elementcraft.commons.__libraries__.h2.value.ValueTinyint;
import ru.elementcraft.commons.__libraries__.h2.value.ValueBoolean;
import java.net.URL;
import java.io.Reader;
import ru.elementcraft.commons.__libraries__.h2.util.IOUtils;
import java.sql.Array;
import java.sql.Clob;
import java.sql.Blob;
import java.util.Calendar;
import java.sql.Ref;
import java.util.Map;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNumeric;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.value.ValueToObjectConverter;
import java.sql.Timestamp;
import java.sql.Time;
import java.util.TimeZone;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.util.LegacyDateTimeUtils;
import java.sql.Date;
import java.math.BigDecimal;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import java.sql.SQLWarning;
import java.sql.Statement;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.h2.command.CommandInterface;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.result.ResultInterface;
import java.sql.ResultSet;
import ru.elementcraft.commons.__libraries__.h2.message.TraceObject;

public final class JdbcResultSet extends TraceObject implements ResultSet
{
    private final boolean scrollable;
    private final boolean updatable;
    private final boolean triggerUpdatable;
    ResultInterface result;
    private JdbcConnection conn;
    private JdbcStatement stat;
    private int columnCount;
    private boolean wasNull;
    private Value[] insertRow;
    private Value[] updateRow;
    private HashMap<String, Integer> columnLabelMap;
    private HashMap<Long, Value[]> patchedRows;
    private JdbcPreparedStatement preparedStatement;
    private final CommandInterface command;
    
    public JdbcResultSet(final JdbcConnection conn, final JdbcStatement stat, final CommandInterface command, final ResultInterface result, final int n, final boolean scrollable, final boolean updatable, final boolean triggerUpdatable) {
        this.setTrace(conn.getSession().getTrace(), 4, n);
        this.conn = conn;
        this.stat = stat;
        this.command = command;
        this.result = result;
        this.columnCount = result.getVisibleColumnCount();
        this.scrollable = scrollable;
        this.updatable = updatable;
        this.triggerUpdatable = triggerUpdatable;
    }
    
    JdbcResultSet(final JdbcConnection jdbcConnection, final JdbcPreparedStatement preparedStatement, final CommandInterface commandInterface, final ResultInterface resultInterface, final int n, final boolean b, final boolean b2, final HashMap<String, Integer> columnLabelMap) {
        this(jdbcConnection, preparedStatement, commandInterface, resultInterface, n, b, b2, false);
        this.columnLabelMap = columnLabelMap;
        this.preparedStatement = preparedStatement;
    }
    
    @Override
    public boolean next() throws SQLException {
        try {
            this.debugCodeCall("next");
            this.checkClosed();
            return this.nextRow();
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public ResultSetMetaData getMetaData() throws SQLException {
        try {
            final int nextId = TraceObject.getNextId(5);
            this.debugCodeAssign("ResultSetMetaData", 5, nextId, "getMetaData()");
            this.checkClosed();
            return new JdbcResultSetMetaData(this, null, this.result, this.conn.getCatalog(), this.conn.getSession().getTrace(), nextId);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public boolean wasNull() throws SQLException {
        try {
            this.debugCodeCall("wasNull");
            this.checkClosed();
            return this.wasNull;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public int findColumn(final String s) throws SQLException {
        try {
            this.debugCodeCall("findColumn", s);
            return this.getColumnIndex(s);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void close() throws SQLException {
        try {
            this.debugCodeCall("close");
            this.closeInternal(false);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    void closeInternal(final boolean b) {
        if (this.result != null) {
            try {
                if (this.result.isLazy()) {
                    this.stat.onLazyResultSetClose(this.command, this.preparedStatement == null);
                }
                this.result.close();
            }
            finally {
                final JdbcStatement stat = this.stat;
                this.columnCount = 0;
                this.result = null;
                this.stat = null;
                this.conn = null;
                this.insertRow = null;
                this.updateRow = null;
                if (!b && stat != null) {
                    stat.closeIfCloseOnCompletion();
                }
            }
        }
    }
    
    @Override
    public Statement getStatement() throws SQLException {
        try {
            this.debugCodeCall("getStatement");
            this.checkClosed();
            return this.stat;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public SQLWarning getWarnings() throws SQLException {
        try {
            this.debugCodeCall("getWarnings");
            this.checkClosed();
            return null;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void clearWarnings() throws SQLException {
        try {
            this.debugCodeCall("clearWarnings");
            this.checkClosed();
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public String getString(final int n) throws SQLException {
        try {
            this.debugCodeCall("getString", n);
            return this.get(this.checkColumnIndex(n)).getString();
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public String getString(final String s) throws SQLException {
        try {
            this.debugCodeCall("getString", s);
            return this.get(this.getColumnIndex(s)).getString();
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public int getInt(final int n) throws SQLException {
        try {
            this.debugCodeCall("getInt", n);
            return this.getIntInternal(this.checkColumnIndex(n));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public int getInt(final String s) throws SQLException {
        try {
            this.debugCodeCall("getInt", s);
            return this.getIntInternal(this.getColumnIndex(s));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    private int getIntInternal(final int n) {
        final Value internal = this.getInternal(n);
        int int1;
        if (internal != ValueNull.INSTANCE) {
            this.wasNull = false;
            int1 = internal.getInt();
        }
        else {
            this.wasNull = true;
            int1 = 0;
        }
        return int1;
    }
    
    @Override
    public BigDecimal getBigDecimal(final int n) throws SQLException {
        try {
            this.debugCodeCall("getBigDecimal", n);
            return this.get(this.checkColumnIndex(n)).getBigDecimal();
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public Date getDate(final int n) throws SQLException {
        try {
            this.debugCodeCall("getDate", n);
            return LegacyDateTimeUtils.toDate(this.conn, null, this.get(this.checkColumnIndex(n)));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public Time getTime(final int n) throws SQLException {
        try {
            this.debugCodeCall("getTime", n);
            return LegacyDateTimeUtils.toTime(this.conn, null, this.get(this.checkColumnIndex(n)));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public Timestamp getTimestamp(final int n) throws SQLException {
        try {
            this.debugCodeCall("getTimestamp", n);
            return LegacyDateTimeUtils.toTimestamp(this.conn, null, this.get(this.checkColumnIndex(n)));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public BigDecimal getBigDecimal(final String s) throws SQLException {
        try {
            this.debugCodeCall("getBigDecimal", s);
            return this.get(this.getColumnIndex(s)).getBigDecimal();
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public Date getDate(final String s) throws SQLException {
        try {
            this.debugCodeCall("getDate", s);
            return LegacyDateTimeUtils.toDate(this.conn, null, this.get(this.getColumnIndex(s)));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public Time getTime(final String s) throws SQLException {
        try {
            this.debugCodeCall("getTime", s);
            return LegacyDateTimeUtils.toTime(this.conn, null, this.get(this.getColumnIndex(s)));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public Timestamp getTimestamp(final String s) throws SQLException {
        try {
            this.debugCodeCall("getTimestamp", s);
            return LegacyDateTimeUtils.toTimestamp(this.conn, null, this.get(this.getColumnIndex(s)));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public Object getObject(final int n) throws SQLException {
        try {
            this.debugCodeCall("getObject", n);
            return ValueToObjectConverter.valueToDefaultObject(this.get(this.checkColumnIndex(n)), this.conn, true);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public Object getObject(final String s) throws SQLException {
        try {
            this.debugCodeCall("getObject", s);
            return ValueToObjectConverter.valueToDefaultObject(this.get(this.getColumnIndex(s)), this.conn, true);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public boolean getBoolean(final int n) throws SQLException {
        try {
            this.debugCodeCall("getBoolean", n);
            return this.getBooleanInternal(this.checkColumnIndex(n));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public boolean getBoolean(final String s) throws SQLException {
        try {
            this.debugCodeCall("getBoolean", s);
            return this.getBooleanInternal(this.getColumnIndex(s));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    private boolean getBooleanInternal(final int n) {
        final Value internal = this.getInternal(n);
        boolean boolean1;
        if (internal != ValueNull.INSTANCE) {
            this.wasNull = false;
            boolean1 = internal.getBoolean();
        }
        else {
            this.wasNull = true;
            boolean1 = false;
        }
        return boolean1;
    }
    
    @Override
    public byte getByte(final int n) throws SQLException {
        try {
            this.debugCodeCall("getByte", n);
            return this.getByteInternal(this.checkColumnIndex(n));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public byte getByte(final String s) throws SQLException {
        try {
            this.debugCodeCall("getByte", s);
            return this.getByteInternal(this.getColumnIndex(s));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    private byte getByteInternal(final int n) {
        final Value internal = this.getInternal(n);
        byte byte1;
        if (internal != ValueNull.INSTANCE) {
            this.wasNull = false;
            byte1 = internal.getByte();
        }
        else {
            this.wasNull = true;
            byte1 = 0;
        }
        return byte1;
    }
    
    @Override
    public short getShort(final int n) throws SQLException {
        try {
            this.debugCodeCall("getShort", n);
            return this.getShortInternal(this.checkColumnIndex(n));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public short getShort(final String s) throws SQLException {
        try {
            this.debugCodeCall("getShort", s);
            return this.getShortInternal(this.getColumnIndex(s));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    private short getShortInternal(final int n) {
        final Value internal = this.getInternal(n);
        short short1;
        if (internal != ValueNull.INSTANCE) {
            this.wasNull = false;
            short1 = internal.getShort();
        }
        else {
            this.wasNull = true;
            short1 = 0;
        }
        return short1;
    }
    
    @Override
    public long getLong(final int n) throws SQLException {
        try {
            this.debugCodeCall("getLong", n);
            return this.getLongInternal(this.checkColumnIndex(n));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public long getLong(final String s) throws SQLException {
        try {
            this.debugCodeCall("getLong", s);
            return this.getLongInternal(this.getColumnIndex(s));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    private long getLongInternal(final int n) {
        final Value internal = this.getInternal(n);
        long long1;
        if (internal != ValueNull.INSTANCE) {
            this.wasNull = false;
            long1 = internal.getLong();
        }
        else {
            this.wasNull = true;
            long1 = 0L;
        }
        return long1;
    }
    
    @Override
    public float getFloat(final int n) throws SQLException {
        try {
            this.debugCodeCall("getFloat", n);
            return this.getFloatInternal(this.checkColumnIndex(n));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public float getFloat(final String s) throws SQLException {
        try {
            this.debugCodeCall("getFloat", s);
            return this.getFloatInternal(this.getColumnIndex(s));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    private float getFloatInternal(final int n) {
        final Value internal = this.getInternal(n);
        float float1;
        if (internal != ValueNull.INSTANCE) {
            this.wasNull = false;
            float1 = internal.getFloat();
        }
        else {
            this.wasNull = true;
            float1 = 0.0f;
        }
        return float1;
    }
    
    @Override
    public double getDouble(final int n) throws SQLException {
        try {
            this.debugCodeCall("getDouble", n);
            return this.getDoubleInternal(this.checkColumnIndex(n));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public double getDouble(final String s) throws SQLException {
        try {
            this.debugCodeCall("getDouble", s);
            return this.getDoubleInternal(this.getColumnIndex(s));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    private double getDoubleInternal(final int n) {
        final Value internal = this.getInternal(n);
        double double1;
        if (internal != ValueNull.INSTANCE) {
            this.wasNull = false;
            double1 = internal.getDouble();
        }
        else {
            this.wasNull = true;
            double1 = 0.0;
        }
        return double1;
    }
    
    @Deprecated
    @Override
    public BigDecimal getBigDecimal(final String s, final int n) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("getBigDecimal(" + TraceObject.quote(s) + ", " + n + ')');
            }
            if (n < 0) {
                throw DbException.getInvalidValueException("scale", n);
            }
            final BigDecimal bigDecimal = this.get(this.getColumnIndex(s)).getBigDecimal();
            return (bigDecimal == null) ? null : ValueNumeric.setScale(bigDecimal, n);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Deprecated
    @Override
    public BigDecimal getBigDecimal(final int i, final int n) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("getBigDecimal(" + i + ", " + n + ')');
            }
            if (n < 0) {
                throw DbException.getInvalidValueException("scale", n);
            }
            final BigDecimal bigDecimal = this.get(this.checkColumnIndex(i)).getBigDecimal();
            return (bigDecimal == null) ? null : ValueNumeric.setScale(bigDecimal, n);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Deprecated
    @Override
    public InputStream getUnicodeStream(final int n) throws SQLException {
        throw this.unsupported("unicodeStream");
    }
    
    @Deprecated
    @Override
    public InputStream getUnicodeStream(final String s) throws SQLException {
        throw this.unsupported("unicodeStream");
    }
    
    @Override
    public Object getObject(final int n, final Map<String, Class<?>> map) throws SQLException {
        throw this.unsupported("map");
    }
    
    @Override
    public Object getObject(final String s, final Map<String, Class<?>> map) throws SQLException {
        throw this.unsupported("map");
    }
    
    @Override
    public Ref getRef(final int n) throws SQLException {
        throw this.unsupported("ref");
    }
    
    @Override
    public Ref getRef(final String s) throws SQLException {
        throw this.unsupported("ref");
    }
    
    @Override
    public Date getDate(final int i, final Calendar calendar) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("getDate(" + i + ", calendar)");
            }
            return LegacyDateTimeUtils.toDate(this.conn, (calendar != null) ? calendar.getTimeZone() : null, this.get(this.checkColumnIndex(i)));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public Date getDate(final String s, final Calendar calendar) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("getDate(" + TraceObject.quote(s) + ", calendar)");
            }
            return LegacyDateTimeUtils.toDate(this.conn, (calendar != null) ? calendar.getTimeZone() : null, this.get(this.getColumnIndex(s)));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public Time getTime(final int i, final Calendar calendar) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("getTime(" + i + ", calendar)");
            }
            return LegacyDateTimeUtils.toTime(this.conn, (calendar != null) ? calendar.getTimeZone() : null, this.get(this.checkColumnIndex(i)));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public Time getTime(final String s, final Calendar calendar) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("getTime(" + TraceObject.quote(s) + ", calendar)");
            }
            return LegacyDateTimeUtils.toTime(this.conn, (calendar != null) ? calendar.getTimeZone() : null, this.get(this.getColumnIndex(s)));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public Timestamp getTimestamp(final int i, final Calendar calendar) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("getTimestamp(" + i + ", calendar)");
            }
            return LegacyDateTimeUtils.toTimestamp(this.conn, (calendar != null) ? calendar.getTimeZone() : null, this.get(this.checkColumnIndex(i)));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public Timestamp getTimestamp(final String s, final Calendar calendar) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("getTimestamp(" + TraceObject.quote(s) + ", calendar)");
            }
            return LegacyDateTimeUtils.toTimestamp(this.conn, (calendar != null) ? calendar.getTimeZone() : null, this.get(this.getColumnIndex(s)));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public Blob getBlob(final int i) throws SQLException {
        try {
            final int nextId = TraceObject.getNextId(9);
            if (this.isDebugEnabled()) {
                this.debugCodeAssign("Blob", 9, nextId, "getBlob(" + i + ')');
            }
            return this.getBlob(nextId, this.checkColumnIndex(i));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public Blob getBlob(final String s) throws SQLException {
        try {
            final int nextId = TraceObject.getNextId(9);
            if (this.isDebugEnabled()) {
                this.debugCodeAssign("Blob", 9, nextId, "getBlob(" + TraceObject.quote(s) + ')');
            }
            return this.getBlob(nextId, this.getColumnIndex(s));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    private JdbcBlob getBlob(final int n, final int n2) {
        final Value internal = this.getInternal(n2);
        JdbcBlob jdbcBlob;
        if (internal != ValueNull.INSTANCE) {
            this.wasNull = false;
            jdbcBlob = new JdbcBlob(this.conn, internal, JdbcLob.State.WITH_VALUE, n);
        }
        else {
            this.wasNull = true;
            jdbcBlob = null;
        }
        return jdbcBlob;
    }
    
    @Override
    public byte[] getBytes(final int n) throws SQLException {
        try {
            this.debugCodeCall("getBytes", n);
            return this.get(this.checkColumnIndex(n)).getBytes();
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public byte[] getBytes(final String s) throws SQLException {
        try {
            this.debugCodeCall("getBytes", s);
            return this.get(this.getColumnIndex(s)).getBytes();
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public InputStream getBinaryStream(final int n) throws SQLException {
        try {
            this.debugCodeCall("getBinaryStream", n);
            return this.get(this.checkColumnIndex(n)).getInputStream();
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public InputStream getBinaryStream(final String s) throws SQLException {
        try {
            this.debugCodeCall("getBinaryStream", s);
            return this.get(this.getColumnIndex(s)).getInputStream();
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public Clob getClob(final int i) throws SQLException {
        try {
            final int nextId = TraceObject.getNextId(10);
            if (this.isDebugEnabled()) {
                this.debugCodeAssign("Clob", 10, nextId, "getClob(" + i + ')');
            }
            return this.getClob(nextId, this.checkColumnIndex(i));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public Clob getClob(final String s) throws SQLException {
        try {
            final int nextId = TraceObject.getNextId(10);
            if (this.isDebugEnabled()) {
                this.debugCodeAssign("Clob", 10, nextId, "getClob(" + TraceObject.quote(s) + ')');
            }
            return this.getClob(nextId, this.getColumnIndex(s));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public Array getArray(final int i) throws SQLException {
        try {
            final int nextId = TraceObject.getNextId(16);
            if (this.isDebugEnabled()) {
                this.debugCodeAssign("Array", 16, nextId, "getArray(" + i + ')');
            }
            return this.getArray(nextId, this.checkColumnIndex(i));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public Array getArray(final String s) throws SQLException {
        try {
            final int nextId = TraceObject.getNextId(16);
            if (this.isDebugEnabled()) {
                this.debugCodeAssign("Array", 16, nextId, "getArray(" + TraceObject.quote(s) + ')');
            }
            return this.getArray(nextId, this.getColumnIndex(s));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    private Array getArray(final int n, final int n2) {
        final Value internal = this.getInternal(n2);
        JdbcArray jdbcArray;
        if (internal != ValueNull.INSTANCE) {
            this.wasNull = false;
            jdbcArray = new JdbcArray(this.conn, internal, n);
        }
        else {
            this.wasNull = true;
            jdbcArray = null;
        }
        return jdbcArray;
    }
    
    @Override
    public InputStream getAsciiStream(final int n) throws SQLException {
        try {
            this.debugCodeCall("getAsciiStream", n);
            final String string = this.get(this.checkColumnIndex(n)).getString();
            return (string == null) ? null : IOUtils.getInputStreamFromString(string);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public InputStream getAsciiStream(final String s) throws SQLException {
        try {
            this.debugCodeCall("getAsciiStream", s);
            return IOUtils.getInputStreamFromString(this.get(this.getColumnIndex(s)).getString());
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public Reader getCharacterStream(final int n) throws SQLException {
        try {
            this.debugCodeCall("getCharacterStream", n);
            return this.get(this.checkColumnIndex(n)).getReader();
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public Reader getCharacterStream(final String s) throws SQLException {
        try {
            this.debugCodeCall("getCharacterStream", s);
            return this.get(this.getColumnIndex(s)).getReader();
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public URL getURL(final int n) throws SQLException {
        throw this.unsupported("url");
    }
    
    @Override
    public URL getURL(final String s) throws SQLException {
        throw this.unsupported("url");
    }
    
    @Override
    public void updateNull(final int n) throws SQLException {
        try {
            this.debugCodeCall("updateNull", n);
            this.update(this.checkColumnIndex(n), ValueNull.INSTANCE);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateNull(final String s) throws SQLException {
        try {
            this.debugCodeCall("updateNull", s);
            this.update(this.getColumnIndex(s), ValueNull.INSTANCE);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateBoolean(final int i, final boolean b) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateBoolean(" + i + ", " + b + ')');
            }
            this.update(this.checkColumnIndex(i), ValueBoolean.get(b));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateBoolean(final String s, final boolean b) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateBoolean(" + TraceObject.quote(s) + ", " + b + ')');
            }
            this.update(this.getColumnIndex(s), ValueBoolean.get(b));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateByte(final int i, final byte j) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateByte(" + i + ", " + j + ')');
            }
            this.update(this.checkColumnIndex(i), ValueTinyint.get(j));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateByte(final String s, final byte i) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateByte(" + TraceObject.quote(s) + ", " + i + ')');
            }
            this.update(this.getColumnIndex(s), ValueTinyint.get(i));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateBytes(final int i, final byte[] array) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateBytes(" + i + ", x)");
            }
            this.update(this.checkColumnIndex(i), (array == null) ? ValueNull.INSTANCE : ValueVarbinary.get(array));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateBytes(final String s, final byte[] array) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateBytes(" + TraceObject.quote(s) + ", x)");
            }
            this.update(this.getColumnIndex(s), (array == null) ? ValueNull.INSTANCE : ValueVarbinary.get(array));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateShort(final int i, final short j) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateShort(" + i + ", (short) " + j + ')');
            }
            this.update(this.checkColumnIndex(i), ValueSmallint.get(j));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateShort(final String s, final short i) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateShort(" + TraceObject.quote(s) + ", (short) " + i + ')');
            }
            this.update(this.getColumnIndex(s), ValueSmallint.get(i));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateInt(final int i, final int j) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateInt(" + i + ", " + j + ')');
            }
            this.update(this.checkColumnIndex(i), ValueInteger.get(j));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateInt(final String s, final int i) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateInt(" + TraceObject.quote(s) + ", " + i + ')');
            }
            this.update(this.getColumnIndex(s), ValueInteger.get(i));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateLong(final int i, final long lng) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateLong(" + i + ", " + lng + "L)");
            }
            this.update(this.checkColumnIndex(i), ValueBigint.get(lng));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateLong(final String s, final long lng) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateLong(" + TraceObject.quote(s) + ", " + lng + "L)");
            }
            this.update(this.getColumnIndex(s), ValueBigint.get(lng));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateFloat(final int i, final float f) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateFloat(" + i + ", " + f + "f)");
            }
            this.update(this.checkColumnIndex(i), ValueReal.get(f));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateFloat(final String s, final float f) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateFloat(" + TraceObject.quote(s) + ", " + f + "f)");
            }
            this.update(this.getColumnIndex(s), ValueReal.get(f));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateDouble(final int i, final double d) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateDouble(" + i + ", " + d + "d)");
            }
            this.update(this.checkColumnIndex(i), ValueDouble.get(d));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateDouble(final String s, final double d) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateDouble(" + TraceObject.quote(s) + ", " + d + "d)");
            }
            this.update(this.getColumnIndex(s), ValueDouble.get(d));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateBigDecimal(final int i, final BigDecimal bigDecimal) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateBigDecimal(" + i + ", " + TraceObject.quoteBigDecimal(bigDecimal) + ')');
            }
            this.update(this.checkColumnIndex(i), (bigDecimal == null) ? ValueNull.INSTANCE : ValueNumeric.getAnyScale(bigDecimal));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateBigDecimal(final String s, final BigDecimal bigDecimal) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateBigDecimal(" + TraceObject.quote(s) + ", " + TraceObject.quoteBigDecimal(bigDecimal) + ')');
            }
            this.update(this.getColumnIndex(s), (bigDecimal == null) ? ValueNull.INSTANCE : ValueNumeric.getAnyScale(bigDecimal));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateString(final int i, final String s) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateString(" + i + ", " + TraceObject.quote(s) + ')');
            }
            this.update(this.checkColumnIndex(i), (s == null) ? ValueNull.INSTANCE : ValueVarchar.get(s, this.conn));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateString(final String s, final String s2) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateString(" + TraceObject.quote(s) + ", " + TraceObject.quote(s2) + ')');
            }
            this.update(this.getColumnIndex(s), (s2 == null) ? ValueNull.INSTANCE : ValueVarchar.get(s2, this.conn));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateDate(final int i, final Date date) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateDate(" + i + ", " + TraceObject.quoteDate(date) + ')');
            }
            this.update(this.checkColumnIndex(i), (date == null) ? ValueNull.INSTANCE : LegacyDateTimeUtils.fromDate(this.conn, null, date));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateDate(final String s, final Date date) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateDate(" + TraceObject.quote(s) + ", " + TraceObject.quoteDate(date) + ')');
            }
            this.update(this.getColumnIndex(s), (date == null) ? ValueNull.INSTANCE : LegacyDateTimeUtils.fromDate(this.conn, null, date));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateTime(final int i, final Time time) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateTime(" + i + ", " + TraceObject.quoteTime(time) + ')');
            }
            this.update(this.checkColumnIndex(i), (time == null) ? ValueNull.INSTANCE : LegacyDateTimeUtils.fromTime(this.conn, null, time));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateTime(final String s, final Time time) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateTime(" + TraceObject.quote(s) + ", " + TraceObject.quoteTime(time) + ')');
            }
            this.update(this.getColumnIndex(s), (time == null) ? ValueNull.INSTANCE : LegacyDateTimeUtils.fromTime(this.conn, null, time));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateTimestamp(final int i, final Timestamp timestamp) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateTimestamp(" + i + ", " + TraceObject.quoteTimestamp(timestamp) + ')');
            }
            this.update(this.checkColumnIndex(i), (timestamp == null) ? ValueNull.INSTANCE : LegacyDateTimeUtils.fromTimestamp(this.conn, null, timestamp));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateTimestamp(final String s, final Timestamp timestamp) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateTimestamp(" + TraceObject.quote(s) + ", " + TraceObject.quoteTimestamp(timestamp) + ')');
            }
            this.update(this.getColumnIndex(s), (timestamp == null) ? ValueNull.INSTANCE : LegacyDateTimeUtils.fromTimestamp(this.conn, null, timestamp));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateAsciiStream(final int i, final InputStream inputStream, final int j) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateAsciiStream(" + i + ", x, " + j + ')');
            }
            this.updateAscii(this.checkColumnIndex(i), inputStream, j);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateAsciiStream(final int i, final InputStream inputStream) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateAsciiStream(" + i + ", x)");
            }
            this.updateAscii(this.checkColumnIndex(i), inputStream, -1L);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateAsciiStream(final int i, final InputStream inputStream, final long lng) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateAsciiStream(" + i + ", x, " + lng + "L)");
            }
            this.updateAscii(this.checkColumnIndex(i), inputStream, lng);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateAsciiStream(final String s, final InputStream inputStream, final int i) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateAsciiStream(" + TraceObject.quote(s) + ", x, " + i + ')');
            }
            this.updateAscii(this.getColumnIndex(s), inputStream, i);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateAsciiStream(final String s, final InputStream inputStream) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateAsciiStream(" + TraceObject.quote(s) + ", x)");
            }
            this.updateAscii(this.getColumnIndex(s), inputStream, -1L);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateAsciiStream(final String s, final InputStream inputStream, final long lng) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateAsciiStream(" + TraceObject.quote(s) + ", x, " + lng + "L)");
            }
            this.updateAscii(this.getColumnIndex(s), inputStream, lng);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    private void updateAscii(final int n, final InputStream inputStream, final long n2) {
        this.update(n, this.conn.createClob(IOUtils.getAsciiReader(inputStream), n2));
    }
    
    @Override
    public void updateBinaryStream(final int i, final InputStream inputStream, final int j) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateBinaryStream(" + i + ", x, " + j + ')');
            }
            this.updateBlobImpl(this.checkColumnIndex(i), inputStream, j);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateBinaryStream(final int i, final InputStream inputStream) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateBinaryStream(" + i + ", x)");
            }
            this.updateBlobImpl(this.checkColumnIndex(i), inputStream, -1L);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateBinaryStream(final int i, final InputStream inputStream, final long lng) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateBinaryStream(" + i + ", x, " + lng + "L)");
            }
            this.updateBlobImpl(this.checkColumnIndex(i), inputStream, lng);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateBinaryStream(final String s, final InputStream inputStream) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateBinaryStream(" + TraceObject.quote(s) + ", x)");
            }
            this.updateBlobImpl(this.getColumnIndex(s), inputStream, -1L);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateBinaryStream(final String s, final InputStream inputStream, final int i) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateBinaryStream(" + TraceObject.quote(s) + ", x, " + i + ')');
            }
            this.updateBlobImpl(this.getColumnIndex(s), inputStream, i);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateBinaryStream(final String s, final InputStream inputStream, final long lng) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateBinaryStream(" + TraceObject.quote(s) + ", x, " + lng + "L)");
            }
            this.updateBlobImpl(this.getColumnIndex(s), inputStream, lng);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateCharacterStream(final int i, final Reader reader, final long lng) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateCharacterStream(" + i + ", x, " + lng + "L)");
            }
            this.updateClobImpl(this.checkColumnIndex(i), reader, lng);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateCharacterStream(final int i, final Reader reader, final int j) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateCharacterStream(" + i + ", x, " + j + ')');
            }
            this.updateClobImpl(this.checkColumnIndex(i), reader, j);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateCharacterStream(final int i, final Reader reader) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateCharacterStream(" + i + ", x)");
            }
            this.updateClobImpl(this.checkColumnIndex(i), reader, -1L);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateCharacterStream(final String s, final Reader reader, final int i) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateCharacterStream(" + TraceObject.quote(s) + ", x, " + i + ')');
            }
            this.updateClobImpl(this.getColumnIndex(s), reader, i);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateCharacterStream(final String s, final Reader reader) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateCharacterStream(" + TraceObject.quote(s) + ", x)");
            }
            this.updateClobImpl(this.getColumnIndex(s), reader, -1L);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateCharacterStream(final String s, final Reader reader, final long lng) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateCharacterStream(" + TraceObject.quote(s) + ", x, " + lng + "L)");
            }
            this.updateClobImpl(this.getColumnIndex(s), reader, lng);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateObject(final int i, final Object o, final int j) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateObject(" + i + ", x, " + j + ')');
            }
            this.update(this.checkColumnIndex(i), this.convertToUnknownValue(o));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateObject(final String s, final Object o, final int i) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateObject(" + TraceObject.quote(s) + ", x, " + i + ')');
            }
            this.update(this.getColumnIndex(s), this.convertToUnknownValue(o));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateObject(final int i, final Object o) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateObject(" + i + ", x)");
            }
            this.update(this.checkColumnIndex(i), this.convertToUnknownValue(o));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateObject(final String s, final Object o) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateObject(" + TraceObject.quote(s) + ", x)");
            }
            this.update(this.getColumnIndex(s), this.convertToUnknownValue(o));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateObject(final int i, final Object o, final SQLType sqlType) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateObject(" + i + ", x, " + DataType.sqlTypeToString(sqlType) + ')');
            }
            this.update(this.checkColumnIndex(i), this.convertToValue(o, sqlType));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateObject(final int i, final Object o, final SQLType sqlType, final int j) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateObject(" + i + ", x, " + DataType.sqlTypeToString(sqlType) + ", " + j + ')');
            }
            this.update(this.checkColumnIndex(i), this.convertToValue(o, sqlType));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateObject(final String s, final Object o, final SQLType sqlType) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateObject(" + TraceObject.quote(s) + ", x, " + DataType.sqlTypeToString(sqlType) + ')');
            }
            this.update(this.getColumnIndex(s), this.convertToValue(o, sqlType));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateObject(final String s, final Object o, final SQLType sqlType, final int i) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateObject(" + TraceObject.quote(s) + ", x, " + DataType.sqlTypeToString(sqlType) + ", " + i + ')');
            }
            this.update(this.getColumnIndex(s), this.convertToValue(o, sqlType));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateRef(final int n, final Ref ref) throws SQLException {
        throw this.unsupported("ref");
    }
    
    @Override
    public void updateRef(final String s, final Ref ref) throws SQLException {
        throw this.unsupported("ref");
    }
    
    @Override
    public void updateBlob(final int i, final InputStream inputStream) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateBlob(" + i + ", (InputStream) x)");
            }
            this.updateBlobImpl(this.checkColumnIndex(i), inputStream, -1L);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateBlob(final int i, final InputStream inputStream, final long lng) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateBlob(" + i + ", (InputStream) x, " + lng + "L)");
            }
            this.updateBlobImpl(this.checkColumnIndex(i), inputStream, lng);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateBlob(final int i, final Blob blob) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateBlob(" + i + ", (Blob) x)");
            }
            this.updateBlobImpl(this.checkColumnIndex(i), blob, -1L);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateBlob(final String s, final Blob blob) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateBlob(" + TraceObject.quote(s) + ", (Blob) x)");
            }
            this.updateBlobImpl(this.getColumnIndex(s), blob, -1L);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    private void updateBlobImpl(final int n, final Blob blob, final long n2) throws SQLException {
        this.update(n, (blob == null) ? ValueNull.INSTANCE : this.conn.createBlob(blob.getBinaryStream(), n2));
    }
    
    @Override
    public void updateBlob(final String s, final InputStream inputStream) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateBlob(" + TraceObject.quote(s) + ", (InputStream) x)");
            }
            this.updateBlobImpl(this.getColumnIndex(s), inputStream, -1L);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateBlob(final String s, final InputStream inputStream, final long lng) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateBlob(" + TraceObject.quote(s) + ", (InputStream) x, " + lng + "L)");
            }
            this.updateBlobImpl(this.getColumnIndex(s), inputStream, lng);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    private void updateBlobImpl(final int n, final InputStream inputStream, final long n2) {
        this.update(n, this.conn.createBlob(inputStream, n2));
    }
    
    @Override
    public void updateClob(final int i, final Clob clob) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateClob(" + i + ", (Clob) x)");
            }
            this.updateClobImpl(this.checkColumnIndex(i), clob);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateClob(final int i, final Reader reader) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateClob(" + i + ", (Reader) x)");
            }
            this.updateClobImpl(this.checkColumnIndex(i), reader, -1L);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateClob(final int i, final Reader reader, final long lng) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateClob(" + i + ", (Reader) x, " + lng + "L)");
            }
            this.updateClobImpl(this.checkColumnIndex(i), reader, lng);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateClob(final String s, final Clob clob) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateClob(" + TraceObject.quote(s) + ", (Clob) x)");
            }
            this.updateClobImpl(this.getColumnIndex(s), clob);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateClob(final String s, final Reader reader) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateClob(" + TraceObject.quote(s) + ", (Reader) x)");
            }
            this.updateClobImpl(this.getColumnIndex(s), reader, -1L);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateClob(final String s, final Reader reader, final long lng) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateClob(" + TraceObject.quote(s) + ", (Reader) x, " + lng + "L)");
            }
            this.updateClobImpl(this.getColumnIndex(s), reader, lng);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateArray(final int i, final Array array) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateArray(" + i + ", x)");
            }
            this.updateArrayImpl(this.checkColumnIndex(i), array);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateArray(final String s, final Array array) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateArray(" + TraceObject.quote(s) + ", x)");
            }
            this.updateArrayImpl(this.getColumnIndex(s), array);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    private void updateArrayImpl(final int n, final Array array) throws SQLException {
        this.update(n, (array == null) ? ValueNull.INSTANCE : ValueToObjectConverter.objectToValue(this.stat.session, array.getArray(), 40));
    }
    
    @Override
    public String getCursorName() throws SQLException {
        throw this.unsupported("cursorName");
    }
    
    @Override
    public int getRow() throws SQLException {
        try {
            this.debugCodeCall("getRow");
            this.checkClosed();
            if (this.result.isAfterLast()) {
                return 0;
            }
            final long n = this.result.getRowId() + 1L;
            return (n <= 2147483647L) ? ((int)n) : -2;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public int getConcurrency() throws SQLException {
        try {
            this.debugCodeCall("getConcurrency");
            this.checkClosed();
            if (!this.updatable) {
                return 1007;
            }
            return new UpdatableRow(this.conn, this.result).isUpdatable() ? 1008 : 1007;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public int getFetchDirection() throws SQLException {
        try {
            this.debugCodeCall("getFetchDirection");
            this.checkClosed();
            return 1000;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public int getFetchSize() throws SQLException {
        try {
            this.debugCodeCall("getFetchSize");
            this.checkClosed();
            return this.result.getFetchSize();
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void setFetchSize(int server_RESULT_SET_FETCH_SIZE) throws SQLException {
        try {
            this.debugCodeCall("setFetchSize", server_RESULT_SET_FETCH_SIZE);
            this.checkClosed();
            if (server_RESULT_SET_FETCH_SIZE < 0) {
                throw DbException.getInvalidValueException("rows", server_RESULT_SET_FETCH_SIZE);
            }
            if (server_RESULT_SET_FETCH_SIZE > 0) {
                if (this.stat != null) {
                    final int maxRows = this.stat.getMaxRows();
                    if (maxRows > 0 && server_RESULT_SET_FETCH_SIZE > maxRows) {
                        throw DbException.getInvalidValueException("rows", server_RESULT_SET_FETCH_SIZE);
                    }
                }
            }
            else {
                server_RESULT_SET_FETCH_SIZE = SysProperties.SERVER_RESULT_SET_FETCH_SIZE;
            }
            this.result.setFetchSize(server_RESULT_SET_FETCH_SIZE);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void setFetchDirection(final int n) throws SQLException {
        this.debugCodeCall("setFetchDirection", n);
        if (n != 1000) {
            throw this.unsupported("setFetchDirection");
        }
    }
    
    @Override
    public int getType() throws SQLException {
        try {
            this.debugCodeCall("getType");
            this.checkClosed();
            return (this.stat == null) ? 1003 : this.stat.resultSetType;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public boolean isBeforeFirst() throws SQLException {
        try {
            this.debugCodeCall("isBeforeFirst");
            this.checkClosed();
            return this.result.getRowId() < 0L && this.result.hasNext();
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public boolean isAfterLast() throws SQLException {
        try {
            this.debugCodeCall("isAfterLast");
            this.checkClosed();
            return this.result.getRowId() > 0L && this.result.isAfterLast();
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public boolean isFirst() throws SQLException {
        try {
            this.debugCodeCall("isFirst");
            this.checkClosed();
            return this.result.getRowId() == 0L && !this.result.isAfterLast();
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public boolean isLast() throws SQLException {
        try {
            this.debugCodeCall("isLast");
            this.checkClosed();
            return this.result.getRowId() >= 0L && !this.result.isAfterLast() && !this.result.hasNext();
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void beforeFirst() throws SQLException {
        try {
            this.debugCodeCall("beforeFirst");
            this.checkClosed();
            if (this.result.getRowId() >= 0L) {
                this.resetResult();
            }
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void afterLast() throws SQLException {
        try {
            this.debugCodeCall("afterLast");
            this.checkClosed();
            while (this.nextRow()) {}
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public boolean first() throws SQLException {
        try {
            this.debugCodeCall("first");
            this.checkClosed();
            if (this.result.getRowId() >= 0L) {
                this.resetResult();
            }
            return this.nextRow();
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public boolean last() throws SQLException {
        try {
            this.debugCodeCall("last");
            this.checkClosed();
            if (this.result.isAfterLast()) {
                this.resetResult();
            }
            while (this.result.hasNext()) {
                this.nextRow();
            }
            return this.isOnValidRow();
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public boolean absolute(final int n) throws SQLException {
        try {
            this.debugCodeCall("absolute", n);
            this.checkClosed();
            final long n2;
            if ((n2 = ((n >= 0) ? n : (this.result.getRowCount() + n + 1L)) - 1L) < this.result.getRowId()) {
                this.resetResult();
            }
            while (this.result.getRowId() < n2) {
                if (!this.nextRow()) {
                    return false;
                }
            }
            return this.isOnValidRow();
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public boolean relative(final int n) throws SQLException {
        try {
            this.debugCodeCall("relative", n);
            this.checkClosed();
            long n2;
            if (n < 0) {
                n2 = this.result.getRowId() + n + 1L;
                this.resetResult();
            }
            else {
                n2 = n;
            }
            while (n2-- > 0L) {
                if (!this.nextRow()) {
                    return false;
                }
            }
            return this.isOnValidRow();
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public boolean previous() throws SQLException {
        try {
            this.debugCodeCall("previous");
            this.checkClosed();
            return this.relative(-1);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void moveToInsertRow() throws SQLException {
        try {
            this.debugCodeCall("moveToInsertRow");
            this.checkUpdatable();
            this.insertRow = new Value[this.columnCount];
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void moveToCurrentRow() throws SQLException {
        try {
            this.debugCodeCall("moveToCurrentRow");
            this.checkUpdatable();
            this.insertRow = null;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public boolean rowUpdated() throws SQLException {
        try {
            this.debugCodeCall("rowUpdated");
            return false;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public boolean rowInserted() throws SQLException {
        try {
            this.debugCodeCall("rowInserted");
            return false;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public boolean rowDeleted() throws SQLException {
        try {
            this.debugCodeCall("rowDeleted");
            return false;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void insertRow() throws SQLException {
        try {
            this.debugCodeCall("insertRow");
            this.checkUpdatable();
            if (this.insertRow == null) {
                throw DbException.get(90029);
            }
            this.getUpdatableRow().insertRow(this.insertRow);
            this.insertRow = null;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateRow() throws SQLException {
        try {
            this.debugCodeCall("updateRow");
            this.checkUpdatable();
            if (this.insertRow != null) {
                throw DbException.get(90029);
            }
            this.checkOnValidRow();
            if (this.updateRow != null) {
                final UpdatableRow updatableRow = this.getUpdatableRow();
                final Value[] array = new Value[this.columnCount];
                for (int i = 0; i < this.updateRow.length; ++i) {
                    array[i] = this.getInternal(this.checkColumnIndex(i + 1));
                }
                updatableRow.updateRow(array, this.updateRow);
                for (int j = 0; j < this.updateRow.length; ++j) {
                    if (this.updateRow[j] == null) {
                        this.updateRow[j] = array[j];
                    }
                }
                this.patchCurrentRow(updatableRow.readRow(this.updateRow));
                this.updateRow = null;
            }
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void deleteRow() throws SQLException {
        try {
            this.debugCodeCall("deleteRow");
            this.checkUpdatable();
            if (this.insertRow != null) {
                throw DbException.get(90029);
            }
            this.checkOnValidRow();
            this.getUpdatableRow().deleteRow(this.result.currentRow());
            this.updateRow = null;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void refreshRow() throws SQLException {
        try {
            this.debugCodeCall("refreshRow");
            this.checkClosed();
            if (this.insertRow != null) {
                throw DbException.get(2000);
            }
            this.checkOnValidRow();
            this.patchCurrentRow(this.getUpdatableRow().readRow(this.result.currentRow()));
            this.updateRow = null;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void cancelRowUpdates() throws SQLException {
        try {
            this.debugCodeCall("cancelRowUpdates");
            this.checkClosed();
            if (this.insertRow != null) {
                throw DbException.get(2000);
            }
            this.updateRow = null;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    private UpdatableRow getUpdatableRow() throws SQLException {
        final UpdatableRow updatableRow = new UpdatableRow(this.conn, this.result);
        if (!updatableRow.isUpdatable()) {
            throw DbException.get(90127);
        }
        return updatableRow;
    }
    
    private int getColumnIndex(final String s) {
        this.checkClosed();
        if (s == null) {
            throw DbException.getInvalidValueException("columnLabel", null);
        }
        if (this.columnCount < 3) {
            for (int i = 0; i < this.columnCount; ++i) {
                if (s.equalsIgnoreCase(this.result.getAlias(i))) {
                    return i + 1;
                }
            }
            final int index = s.indexOf(46);
            if (index > 0) {
                final String substring = s.substring(0, index);
                final String substring2 = s.substring(index + 1);
                for (int j = 0; j < this.columnCount; ++j) {
                    if (substring.equalsIgnoreCase(this.result.getTableName(j)) && substring2.equalsIgnoreCase(this.result.getColumnName(j))) {
                        return j + 1;
                    }
                }
            }
            else {
                for (int k = 0; k < this.columnCount; ++k) {
                    if (s.equalsIgnoreCase(this.result.getColumnName(k))) {
                        return k + 1;
                    }
                }
            }
            throw DbException.get(42122, s);
        }
        if (this.columnLabelMap == null) {
            final HashMap columnLabelMap = new HashMap();
            for (int l = 0; l < this.columnCount; ++l) {
                columnLabelMap.putIfAbsent(StringUtils.toUpperEnglish(this.result.getAlias(l)), l);
            }
            for (int n = 0; n < this.columnCount; ++n) {
                final String columnName = this.result.getColumnName(n);
                if (columnName != null) {
                    final String upperEnglish = StringUtils.toUpperEnglish(columnName);
                    columnLabelMap.putIfAbsent(upperEnglish, n);
                    final String tableName = this.result.getTableName(n);
                    if (tableName != null) {
                        columnLabelMap.putIfAbsent(StringUtils.toUpperEnglish(tableName) + '.' + upperEnglish, n);
                    }
                }
            }
            this.columnLabelMap = columnLabelMap;
            if (this.preparedStatement != null) {
                this.preparedStatement.setCachedColumnLabelMap(this.columnLabelMap);
            }
        }
        final Integer n2 = this.columnLabelMap.get(StringUtils.toUpperEnglish(s));
        if (n2 == null) {
            throw DbException.get(42122, s);
        }
        return n2 + 1;
    }
    
    private int checkColumnIndex(final int i) {
        this.checkClosed();
        if (i < 1 || i > this.columnCount) {
            throw DbException.getInvalidValueException("columnIndex", i);
        }
        return i;
    }
    
    void checkClosed() {
        if (this.result == null) {
            throw DbException.get(90007);
        }
        if (this.stat != null) {
            this.stat.checkClosed();
        }
        if (this.conn != null) {
            this.conn.checkClosed();
        }
    }
    
    private boolean isOnValidRow() {
        return this.result.getRowId() >= 0L && !this.result.isAfterLast();
    }
    
    private void checkOnValidRow() {
        if (!this.isOnValidRow()) {
            throw DbException.get(2000);
        }
    }
    
    private Value get(final int n) {
        final Value internal = this.getInternal(n);
        this.wasNull = (internal == ValueNull.INSTANCE);
        return internal;
    }
    
    public Value getInternal(final int n) {
        this.checkOnValidRow();
        Value[] currentRow;
        if (this.patchedRows == null || (currentRow = this.patchedRows.get(this.result.getRowId())) == null) {
            currentRow = this.result.currentRow();
        }
        return currentRow[n - 1];
    }
    
    private void update(final int n, final Value value) {
        if (!this.triggerUpdatable) {
            this.checkUpdatable();
        }
        if (this.insertRow != null) {
            this.insertRow[n - 1] = value;
        }
        else {
            if (this.updateRow == null) {
                this.updateRow = new Value[this.columnCount];
            }
            this.updateRow[n - 1] = value;
        }
    }
    
    private boolean nextRow() {
        final boolean b = this.result.isLazy() ? this.nextLazyRow() : this.result.next();
        if (!b && !this.scrollable) {
            this.result.close();
        }
        return b;
    }
    
    private boolean nextLazyRow() {
        final Session session;
        if (this.stat.isCancelled() || this.conn == null || (session = this.conn.getSession()) == null) {
            throw DbException.get(57014);
        }
        final Session setThreadLocalSession = session.setThreadLocalSession();
        boolean next;
        try {
            next = this.result.next();
        }
        finally {
            session.resetThreadLocalSession(setThreadLocalSession);
        }
        return next;
    }
    
    private void resetResult() {
        if (!this.scrollable) {
            throw DbException.get(90128);
        }
        this.result.reset();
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
    public void updateRowId(final int n, final RowId rowId) throws SQLException {
        throw this.unsupported("rowId");
    }
    
    @Override
    public void updateRowId(final String s, final RowId rowId) throws SQLException {
        throw this.unsupported("rowId");
    }
    
    @Override
    public int getHoldability() throws SQLException {
        try {
            this.debugCodeCall("getHoldability");
            this.checkClosed();
            return this.conn.getHoldability();
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public boolean isClosed() throws SQLException {
        try {
            this.debugCodeCall("isClosed");
            return this.result == null;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateNString(final int i, final String s) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateNString(" + i + ", " + TraceObject.quote(s) + ')');
            }
            this.update(this.checkColumnIndex(i), (s == null) ? ValueNull.INSTANCE : ValueVarchar.get(s, this.conn));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateNString(final String s, final String s2) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateNString(" + TraceObject.quote(s) + ", " + TraceObject.quote(s2) + ')');
            }
            this.update(this.getColumnIndex(s), (s2 == null) ? ValueNull.INSTANCE : ValueVarchar.get(s2, this.conn));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateNClob(final int i, final NClob nClob) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateNClob(" + i + ", (NClob) x)");
            }
            this.updateClobImpl(this.checkColumnIndex(i), nClob);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateNClob(final int i, final Reader reader) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateNClob(" + i + ", (Reader) x)");
            }
            this.updateClobImpl(this.checkColumnIndex(i), reader, -1L);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateNClob(final int i, final Reader reader, final long lng) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateNClob(" + i + ", (Reader) x, " + lng + "L)");
            }
            this.updateClobImpl(this.checkColumnIndex(i), reader, lng);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateNClob(final String s, final Reader reader) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateNClob(" + TraceObject.quote(s) + ", (Reader) x)");
            }
            this.updateClobImpl(this.getColumnIndex(s), reader, -1L);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateNClob(final String s, final Reader reader, final long lng) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateNClob(" + TraceObject.quote(s) + ", (Reader) x, " + lng + "L)");
            }
            this.updateClobImpl(this.getColumnIndex(s), reader, lng);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateNClob(final String s, final NClob nClob) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateNClob(" + TraceObject.quote(s) + ", (NClob) x)");
            }
            this.updateClobImpl(this.getColumnIndex(s), nClob);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    private void updateClobImpl(final int n, final Clob clob) throws SQLException {
        this.update(n, (clob == null) ? ValueNull.INSTANCE : this.conn.createClob(clob.getCharacterStream(), -1L));
    }
    
    @Override
    public NClob getNClob(final int i) throws SQLException {
        try {
            final int nextId = TraceObject.getNextId(10);
            if (this.isDebugEnabled()) {
                this.debugCodeAssign("NClob", 10, nextId, "getNClob(" + i + ')');
            }
            return this.getClob(nextId, this.checkColumnIndex(i));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public NClob getNClob(final String s) throws SQLException {
        try {
            final int nextId = TraceObject.getNextId(10);
            if (this.isDebugEnabled()) {
                this.debugCodeAssign("NClob", 10, nextId, "getNClob(" + TraceObject.quote(s) + ')');
            }
            return this.getClob(nextId, this.getColumnIndex(s));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    private JdbcClob getClob(final int n, final int n2) {
        final Value internal = this.getInternal(n2);
        JdbcClob jdbcClob;
        if (internal != ValueNull.INSTANCE) {
            this.wasNull = false;
            jdbcClob = new JdbcClob(this.conn, internal, JdbcLob.State.WITH_VALUE, n);
        }
        else {
            this.wasNull = true;
            jdbcClob = null;
        }
        return jdbcClob;
    }
    
    @Override
    public SQLXML getSQLXML(final int i) throws SQLException {
        try {
            final int nextId = TraceObject.getNextId(17);
            if (this.isDebugEnabled()) {
                this.debugCodeAssign("SQLXML", 17, nextId, "getSQLXML(" + i + ')');
            }
            final Value value = this.get(this.checkColumnIndex(i));
            return (value == ValueNull.INSTANCE) ? null : new JdbcSQLXML(this.conn, value, JdbcLob.State.WITH_VALUE, nextId);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public SQLXML getSQLXML(final String s) throws SQLException {
        try {
            final int nextId = TraceObject.getNextId(17);
            if (this.isDebugEnabled()) {
                this.debugCodeAssign("SQLXML", 17, nextId, "getSQLXML(" + TraceObject.quote(s) + ')');
            }
            final Value value = this.get(this.getColumnIndex(s));
            return (value == ValueNull.INSTANCE) ? null : new JdbcSQLXML(this.conn, value, JdbcLob.State.WITH_VALUE, nextId);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateSQLXML(final int i, final SQLXML sqlxml) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateSQLXML(" + i + ", x)");
            }
            this.updateSQLXMLImpl(this.checkColumnIndex(i), sqlxml);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateSQLXML(final String s, final SQLXML sqlxml) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateSQLXML(" + TraceObject.quote(s) + ", x)");
            }
            this.updateSQLXMLImpl(this.getColumnIndex(s), sqlxml);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    private void updateSQLXMLImpl(final int n, final SQLXML sqlxml) throws SQLException {
        this.update(n, (sqlxml == null) ? ValueNull.INSTANCE : this.conn.createClob(sqlxml.getCharacterStream(), -1L));
    }
    
    @Override
    public String getNString(final int n) throws SQLException {
        try {
            this.debugCodeCall("getNString", n);
            return this.get(this.checkColumnIndex(n)).getString();
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public String getNString(final String s) throws SQLException {
        try {
            this.debugCodeCall("getNString", s);
            return this.get(this.getColumnIndex(s)).getString();
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public Reader getNCharacterStream(final int n) throws SQLException {
        try {
            this.debugCodeCall("getNCharacterStream", n);
            return this.get(this.checkColumnIndex(n)).getReader();
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public Reader getNCharacterStream(final String s) throws SQLException {
        try {
            this.debugCodeCall("getNCharacterStream", s);
            return this.get(this.getColumnIndex(s)).getReader();
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateNCharacterStream(final int i, final Reader reader) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateNCharacterStream(" + i + ", x)");
            }
            this.updateClobImpl(this.checkColumnIndex(i), reader, -1L);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateNCharacterStream(final int i, final Reader reader, final long lng) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateNCharacterStream(" + i + ", x, " + lng + "L)");
            }
            this.updateClobImpl(this.checkColumnIndex(i), reader, lng);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateNCharacterStream(final String s, final Reader reader) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateNCharacterStream(" + TraceObject.quote(s) + ", x)");
            }
            this.updateClobImpl(this.getColumnIndex(s), reader, -1L);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void updateNCharacterStream(final String s, final Reader reader, final long lng) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("updateNCharacterStream(" + TraceObject.quote(s) + ", x, " + lng + "L)");
            }
            this.updateClobImpl(this.getColumnIndex(s), reader, lng);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    private void updateClobImpl(final int n, final Reader reader, final long n2) {
        this.update(n, this.conn.createClob(reader, n2));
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
    public <T> T getObject(final int n, final Class<T> clazz) throws SQLException {
        try {
            if (clazz == null) {
                throw DbException.getInvalidValueException("type", clazz);
            }
            this.debugCodeCall("getObject", n);
            return ValueToObjectConverter.valueToObject(clazz, this.get(this.checkColumnIndex(n)), this.conn);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public <T> T getObject(final String s, final Class<T> clazz) throws SQLException {
        try {
            if (clazz == null) {
                throw DbException.getInvalidValueException("type", clazz);
            }
            this.debugCodeCall("getObject", s);
            return ValueToObjectConverter.valueToObject(clazz, this.get(this.getColumnIndex(s)), this.conn);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public String toString() {
        return this.getTraceObjectName() + ": " + this.result;
    }
    
    private void patchCurrentRow(final Value[] value) {
        boolean b = false;
        final Value[] currentRow = this.result.currentRow();
        final CompareMode compareMode = this.conn.getCompareMode();
        for (int i = 0; i < value.length; ++i) {
            if (value[i].compareTo(currentRow[i], this.conn, compareMode) != 0) {
                b = true;
                break;
            }
        }
        if (this.patchedRows == null) {
            this.patchedRows = new HashMap<Long, Value[]>();
        }
        final Long value2 = this.result.getRowId();
        if (!b) {
            this.patchedRows.remove(value2);
        }
        else {
            this.patchedRows.put(value2, value);
        }
    }
    
    private Value convertToValue(final Object o, final SQLType sqlType) {
        if (o == null) {
            return ValueNull.INSTANCE;
        }
        final int convertSQLTypeToValueType = DataType.convertSQLTypeToValueType(sqlType);
        return ValueToObjectConverter.objectToValue(this.conn.getSession(), o, convertSQLTypeToValueType).convertTo(convertSQLTypeToValueType, this.conn);
    }
    
    private Value convertToUnknownValue(final Object o) {
        return ValueToObjectConverter.objectToValue(this.conn.getSession(), o, -1);
    }
    
    private void checkUpdatable() {
        this.checkClosed();
        if (!this.updatable) {
            throw DbException.get(90140);
        }
    }
    
    public Value[] getUpdateRow() {
        return this.updateRow;
    }
    
    public ResultInterface getResult() {
        return this.result;
    }
}

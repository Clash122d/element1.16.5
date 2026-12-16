// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.tools;

import ru.elementcraft.commons.__libraries__.h2.value.ValueToObjectConverter;
import java.net.URL;
import ru.elementcraft.commons.__libraries__.h2.util.MathUtils;
import java.sql.SQLXML;
import java.sql.RowId;
import java.sql.Ref;
import java.util.Map;
import java.sql.Timestamp;
import java.sql.Time;
import java.sql.NClob;
import java.util.Calendar;
import java.sql.Date;
import java.sql.Clob;
import java.io.Reader;
import ru.elementcraft.commons.__libraries__.h2.api.JavaObjectSerializer;
import ru.elementcraft.commons.__libraries__.h2.util.JdbcUtils;
import ru.elementcraft.commons.__libraries__.h2.util.Bits;
import java.util.UUID;
import java.math.BigInteger;
import java.sql.Blob;
import java.math.BigDecimal;
import java.io.InputStream;
import java.sql.Array;
import java.sql.Statement;
import java.sql.SQLWarning;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.value.DataType;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import ru.elementcraft.commons.__libraries__.h2.util.SimpleColumnInfo;
import java.util.ArrayList;
import java.sql.ResultSetMetaData;
import java.sql.ResultSet;

public class SimpleResultSet implements ResultSet, ResultSetMetaData
{
    private ArrayList<Object[]> rows;
    private Object[] currentRow;
    private int rowId;
    private boolean wasNull;
    private SimpleRowSource source;
    private ArrayList<SimpleColumnInfo> columns;
    private boolean autoClose;
    
    public SimpleResultSet() {
        this.rowId = -1;
        this.columns = Utils.newSmallArrayList();
        this.autoClose = true;
        this.rows = Utils.newSmallArrayList();
    }
    
    public SimpleResultSet(final SimpleRowSource source) {
        this.rowId = -1;
        this.columns = Utils.newSmallArrayList();
        this.autoClose = true;
        this.source = source;
    }
    
    public void addColumn(final String s, final int n, final int n2, final int n3) {
        this.addColumn(s, n, Value.getTypeName(DataType.convertSQLTypeToValueType(n)), n2, n3);
    }
    
    public void addColumn(String string, final int n, final String s, final int n2, final int n3) {
        if (this.rows != null && !this.rows.isEmpty()) {
            throw new IllegalStateException("Cannot add a column after adding rows");
        }
        if (string == null) {
            string = "C" + (this.columns.size() + 1);
        }
        this.columns.add(new SimpleColumnInfo(string, n, s, n2, n3));
    }
    
    public void addRow(final Object... e) {
        if (this.rows == null) {
            throw new IllegalStateException("Cannot add a row when using RowSource");
        }
        this.rows.add(e);
    }
    
    @Override
    public int getConcurrency() {
        return 1007;
    }
    
    @Override
    public int getFetchDirection() {
        return 1000;
    }
    
    @Override
    public int getFetchSize() {
        return 0;
    }
    
    @Override
    public int getRow() {
        return (this.currentRow == null) ? 0 : (this.rowId + 1);
    }
    
    @Override
    public int getType() {
        if (this.autoClose) {
            return 1003;
        }
        return 1004;
    }
    
    @Override
    public void close() {
        this.currentRow = null;
        this.rows = null;
        this.columns = null;
        this.rowId = -1;
        if (this.source != null) {
            this.source.close();
            this.source = null;
        }
    }
    
    @Override
    public boolean next() throws SQLException {
        if (this.source != null) {
            ++this.rowId;
            this.currentRow = this.source.readRow();
            if (this.currentRow != null) {
                return true;
            }
        }
        else if (this.rows != null && this.rowId < this.rows.size()) {
            ++this.rowId;
            if (this.rowId < this.rows.size()) {
                this.currentRow = this.rows.get(this.rowId);
                return true;
            }
            this.currentRow = null;
        }
        if (this.autoClose) {
            this.close();
        }
        return false;
    }
    
    @Override
    public void beforeFirst() throws SQLException {
        if (this.autoClose) {
            throw DbException.getJdbcSQLException(90128);
        }
        this.rowId = -1;
        if (this.source != null) {
            this.source.reset();
        }
    }
    
    @Override
    public boolean wasNull() {
        return this.wasNull;
    }
    
    @Override
    public int findColumn(final String s) throws SQLException {
        if (s != null && this.columns != null) {
            for (int i = 0; i < this.columns.size(); ++i) {
                if (s.equalsIgnoreCase(this.getColumn(i).name)) {
                    return i + 1;
                }
            }
        }
        throw DbException.getJdbcSQLException(42122, s);
    }
    
    @Override
    public ResultSetMetaData getMetaData() {
        return this;
    }
    
    @Override
    public SQLWarning getWarnings() {
        return null;
    }
    
    @Override
    public Statement getStatement() {
        return null;
    }
    
    @Override
    public void clearWarnings() {
    }
    
    @Override
    public Array getArray(final int n) throws SQLException {
        final Object[] array = (Object[])this.get(n);
        return (array == null) ? null : new SimpleArray(array);
    }
    
    @Override
    public Array getArray(final String s) throws SQLException {
        return this.getArray(this.findColumn(s));
    }
    
    @Override
    public InputStream getAsciiStream(final int n) throws SQLException {
        throw getUnsupportedException();
    }
    
    @Override
    public InputStream getAsciiStream(final String s) throws SQLException {
        throw getUnsupportedException();
    }
    
    @Override
    public BigDecimal getBigDecimal(final int n) throws SQLException {
        Object value = this.get(n);
        if (value != null && !(value instanceof BigDecimal)) {
            value = new BigDecimal(value.toString());
        }
        return (BigDecimal)value;
    }
    
    @Override
    public BigDecimal getBigDecimal(final String s) throws SQLException {
        return this.getBigDecimal(this.findColumn(s));
    }
    
    @Deprecated
    @Override
    public BigDecimal getBigDecimal(final int n, final int n2) throws SQLException {
        throw getUnsupportedException();
    }
    
    @Deprecated
    @Override
    public BigDecimal getBigDecimal(final String s, final int n) throws SQLException {
        throw getUnsupportedException();
    }
    
    @Override
    public InputStream getBinaryStream(final int n) throws SQLException {
        return asInputStream(this.get(n));
    }
    
    private static InputStream asInputStream(final Object o) throws SQLException {
        if (o == null) {
            return null;
        }
        if (o instanceof Blob) {
            return ((Blob)o).getBinaryStream();
        }
        return (InputStream)o;
    }
    
    @Override
    public InputStream getBinaryStream(final String s) throws SQLException {
        return this.getBinaryStream(this.findColumn(s));
    }
    
    @Override
    public Blob getBlob(final int n) throws SQLException {
        return (Blob)this.get(n);
    }
    
    @Override
    public Blob getBlob(final String s) throws SQLException {
        return this.getBlob(this.findColumn(s));
    }
    
    @Override
    public boolean getBoolean(final int n) throws SQLException {
        final Object value = this.get(n);
        if (value == null) {
            return false;
        }
        if (value instanceof Boolean) {
            return (boolean)value;
        }
        if (!(value instanceof Number)) {
            return Utils.parseBoolean(value.toString(), false, true);
        }
        final Number n2 = (Number)value;
        if (n2 instanceof Double || n2 instanceof Float) {
            return n2.doubleValue() != 0.0;
        }
        if (n2 instanceof BigDecimal) {
            return ((BigDecimal)n2).signum() != 0;
        }
        if (n2 instanceof BigInteger) {
            return ((BigInteger)n2).signum() != 0;
        }
        return n2.longValue() != 0L;
    }
    
    @Override
    public boolean getBoolean(final String s) throws SQLException {
        return this.getBoolean(this.findColumn(s));
    }
    
    @Override
    public byte getByte(final int n) throws SQLException {
        Object o = this.get(n);
        if (o != null && !(o instanceof Number)) {
            o = Byte.decode(o.toString());
        }
        return (byte)((o == null) ? 0 : ((Number)o).byteValue());
    }
    
    @Override
    public byte getByte(final String s) throws SQLException {
        return this.getByte(this.findColumn(s));
    }
    
    @Override
    public byte[] getBytes(final int n) throws SQLException {
        final Object value = this.get(n);
        if (value == null || value instanceof byte[]) {
            return (byte[])value;
        }
        if (value instanceof UUID) {
            return Bits.uuidToBytes((UUID)value);
        }
        return JdbcUtils.serialize(value, null);
    }
    
    @Override
    public byte[] getBytes(final String s) throws SQLException {
        return this.getBytes(this.findColumn(s));
    }
    
    @Override
    public Reader getCharacterStream(final int n) throws SQLException {
        return asReader(this.get(n));
    }
    
    private static Reader asReader(final Object o) throws SQLException {
        if (o == null) {
            return null;
        }
        if (o instanceof Clob) {
            return ((Clob)o).getCharacterStream();
        }
        return (Reader)o;
    }
    
    @Override
    public Reader getCharacterStream(final String s) throws SQLException {
        return this.getCharacterStream(this.findColumn(s));
    }
    
    @Override
    public Clob getClob(final int n) throws SQLException {
        return (Clob)this.get(n);
    }
    
    @Override
    public Clob getClob(final String s) throws SQLException {
        return this.getClob(this.findColumn(s));
    }
    
    @Override
    public Date getDate(final int n) throws SQLException {
        return (Date)this.get(n);
    }
    
    @Override
    public Date getDate(final String s) throws SQLException {
        return this.getDate(this.findColumn(s));
    }
    
    @Override
    public Date getDate(final int n, final Calendar calendar) throws SQLException {
        throw getUnsupportedException();
    }
    
    @Override
    public Date getDate(final String s, final Calendar calendar) throws SQLException {
        throw getUnsupportedException();
    }
    
    @Override
    public double getDouble(final int n) throws SQLException {
        final Object value = this.get(n);
        if (value != null && !(value instanceof Number)) {
            return Double.parseDouble(value.toString());
        }
        return (value == null) ? 0.0 : ((Number)value).doubleValue();
    }
    
    @Override
    public double getDouble(final String s) throws SQLException {
        return this.getDouble(this.findColumn(s));
    }
    
    @Override
    public float getFloat(final int n) throws SQLException {
        final Object value = this.get(n);
        if (value != null && !(value instanceof Number)) {
            return Float.parseFloat(value.toString());
        }
        return (value == null) ? 0.0f : ((Number)value).floatValue();
    }
    
    @Override
    public float getFloat(final String s) throws SQLException {
        return this.getFloat(this.findColumn(s));
    }
    
    @Override
    public int getInt(final int n) throws SQLException {
        Object o = this.get(n);
        if (o != null && !(o instanceof Number)) {
            o = Integer.decode(o.toString());
        }
        return (o == null) ? 0 : ((Number)o).intValue();
    }
    
    @Override
    public int getInt(final String s) throws SQLException {
        return this.getInt(this.findColumn(s));
    }
    
    @Override
    public long getLong(final int n) throws SQLException {
        Object o = this.get(n);
        if (o != null && !(o instanceof Number)) {
            o = Long.decode(o.toString());
        }
        return (o == null) ? 0L : ((Number)o).longValue();
    }
    
    @Override
    public long getLong(final String s) throws SQLException {
        return this.getLong(this.findColumn(s));
    }
    
    @Override
    public Reader getNCharacterStream(final int n) throws SQLException {
        throw getUnsupportedException();
    }
    
    @Override
    public Reader getNCharacterStream(final String s) throws SQLException {
        throw getUnsupportedException();
    }
    
    @Override
    public NClob getNClob(final int n) throws SQLException {
        throw getUnsupportedException();
    }
    
    @Override
    public NClob getNClob(final String s) throws SQLException {
        throw getUnsupportedException();
    }
    
    @Override
    public String getNString(final int n) throws SQLException {
        return this.getString(n);
    }
    
    @Override
    public String getNString(final String s) throws SQLException {
        return this.getString(s);
    }
    
    @Override
    public Object getObject(final int n) throws SQLException {
        return this.get(n);
    }
    
    @Override
    public Object getObject(final String s) throws SQLException {
        return this.getObject(this.findColumn(s));
    }
    
    @Override
    public <T> T getObject(final int n, final Class<T> clazz) throws SQLException {
        if (this.get(n) == null) {
            return null;
        }
        if (clazz == BigDecimal.class) {
            return (T)this.getBigDecimal(n);
        }
        if (clazz == BigInteger.class) {
            return (T)this.getBigDecimal(n).toBigInteger();
        }
        if (clazz == String.class) {
            return (T)this.getString(n);
        }
        if (clazz == Boolean.class) {
            return (T)Boolean.valueOf(this.getBoolean(n));
        }
        if (clazz == Byte.class) {
            return (T)Byte.valueOf(this.getByte(n));
        }
        if (clazz == Short.class) {
            return (T)Short.valueOf(this.getShort(n));
        }
        if (clazz == Integer.class) {
            return (T)Integer.valueOf(this.getInt(n));
        }
        if (clazz == Long.class) {
            return (T)Long.valueOf(this.getLong(n));
        }
        if (clazz == Float.class) {
            return (T)Float.valueOf(this.getFloat(n));
        }
        if (clazz == Double.class) {
            return (T)Double.valueOf(this.getDouble(n));
        }
        if (clazz == Date.class) {
            return (T)this.getDate(n);
        }
        if (clazz == Time.class) {
            return (T)this.getTime(n);
        }
        if (clazz == Timestamp.class) {
            return (T)this.getTimestamp(n);
        }
        if (clazz == UUID.class) {
            return (T)this.getObject(n);
        }
        if (clazz == byte[].class) {
            return (T)(Object)this.getBytes(n);
        }
        if (clazz == Array.class) {
            return (T)this.getArray(n);
        }
        if (clazz == Blob.class) {
            return (T)this.getBlob(n);
        }
        if (clazz == Clob.class) {
            return (T)this.getClob(n);
        }
        throw getUnsupportedException();
    }
    
    @Override
    public <T> T getObject(final String s, final Class<T> clazz) throws SQLException {
        return this.getObject(this.findColumn(s), clazz);
    }
    
    @Override
    public Object getObject(final int n, final Map<String, Class<?>> map) throws SQLException {
        throw getUnsupportedException();
    }
    
    @Override
    public Object getObject(final String s, final Map<String, Class<?>> map) throws SQLException {
        throw getUnsupportedException();
    }
    
    @Override
    public Ref getRef(final int n) throws SQLException {
        throw getUnsupportedException();
    }
    
    @Override
    public Ref getRef(final String s) throws SQLException {
        throw getUnsupportedException();
    }
    
    @Override
    public RowId getRowId(final int n) throws SQLException {
        throw getUnsupportedException();
    }
    
    @Override
    public RowId getRowId(final String s) throws SQLException {
        throw getUnsupportedException();
    }
    
    @Override
    public short getShort(final int n) throws SQLException {
        Object o = this.get(n);
        if (o != null && !(o instanceof Number)) {
            o = Short.decode(o.toString());
        }
        return (short)((o == null) ? 0 : ((Number)o).shortValue());
    }
    
    @Override
    public short getShort(final String s) throws SQLException {
        return this.getShort(this.findColumn(s));
    }
    
    @Override
    public SQLXML getSQLXML(final int n) throws SQLException {
        throw getUnsupportedException();
    }
    
    @Override
    public SQLXML getSQLXML(final String s) throws SQLException {
        throw getUnsupportedException();
    }
    
    @Override
    public String getString(final int n) throws SQLException {
        final Object value = this.get(n);
        if (value == null) {
            return null;
        }
        switch (this.columns.get(n - 1).type) {
            case 2005: {
                final Clob clob = (Clob)value;
                return clob.getSubString(1L, MathUtils.convertLongToInt(clob.length()));
            }
            default: {
                return value.toString();
            }
        }
    }
    
    @Override
    public String getString(final String s) throws SQLException {
        return this.getString(this.findColumn(s));
    }
    
    @Override
    public Time getTime(final int n) throws SQLException {
        return (Time)this.get(n);
    }
    
    @Override
    public Time getTime(final String s) throws SQLException {
        return this.getTime(this.findColumn(s));
    }
    
    @Override
    public Time getTime(final int n, final Calendar calendar) throws SQLException {
        throw getUnsupportedException();
    }
    
    @Override
    public Time getTime(final String s, final Calendar calendar) throws SQLException {
        throw getUnsupportedException();
    }
    
    @Override
    public Timestamp getTimestamp(final int n) throws SQLException {
        return (Timestamp)this.get(n);
    }
    
    @Override
    public Timestamp getTimestamp(final String s) throws SQLException {
        return this.getTimestamp(this.findColumn(s));
    }
    
    @Override
    public Timestamp getTimestamp(final int n, final Calendar calendar) throws SQLException {
        throw getUnsupportedException();
    }
    
    @Override
    public Timestamp getTimestamp(final String s, final Calendar calendar) throws SQLException {
        throw getUnsupportedException();
    }
    
    @Deprecated
    @Override
    public InputStream getUnicodeStream(final int n) throws SQLException {
        throw getUnsupportedException();
    }
    
    @Deprecated
    @Override
    public InputStream getUnicodeStream(final String s) throws SQLException {
        throw getUnsupportedException();
    }
    
    @Override
    public URL getURL(final int n) throws SQLException {
        throw getUnsupportedException();
    }
    
    @Override
    public URL getURL(final String s) throws SQLException {
        throw getUnsupportedException();
    }
    
    @Override
    public void updateArray(final int n, final Array array) throws SQLException {
        this.update(n, array);
    }
    
    @Override
    public void updateArray(final String s, final Array array) throws SQLException {
        this.update(s, array);
    }
    
    @Override
    public void updateAsciiStream(final int n, final InputStream inputStream) throws SQLException {
        this.update(n, inputStream);
    }
    
    @Override
    public void updateAsciiStream(final String s, final InputStream inputStream) throws SQLException {
        this.update(s, inputStream);
    }
    
    @Override
    public void updateAsciiStream(final int n, final InputStream inputStream, final int n2) throws SQLException {
        this.update(n, inputStream);
    }
    
    @Override
    public void updateAsciiStream(final String s, final InputStream inputStream, final int n) throws SQLException {
        this.update(s, inputStream);
    }
    
    @Override
    public void updateAsciiStream(final int n, final InputStream inputStream, final long n2) throws SQLException {
        this.update(n, inputStream);
    }
    
    @Override
    public void updateAsciiStream(final String s, final InputStream inputStream, final long n) throws SQLException {
        this.update(s, inputStream);
    }
    
    @Override
    public void updateBigDecimal(final int n, final BigDecimal bigDecimal) throws SQLException {
        this.update(n, bigDecimal);
    }
    
    @Override
    public void updateBigDecimal(final String s, final BigDecimal bigDecimal) throws SQLException {
        this.update(s, bigDecimal);
    }
    
    @Override
    public void updateBinaryStream(final int n, final InputStream inputStream) throws SQLException {
        this.update(n, inputStream);
    }
    
    @Override
    public void updateBinaryStream(final String s, final InputStream inputStream) throws SQLException {
        this.update(s, inputStream);
    }
    
    @Override
    public void updateBinaryStream(final int n, final InputStream inputStream, final int n2) throws SQLException {
        this.update(n, inputStream);
    }
    
    @Override
    public void updateBinaryStream(final String s, final InputStream inputStream, final int n) throws SQLException {
        this.update(s, inputStream);
    }
    
    @Override
    public void updateBinaryStream(final int n, final InputStream inputStream, final long n2) throws SQLException {
        this.update(n, inputStream);
    }
    
    @Override
    public void updateBinaryStream(final String s, final InputStream inputStream, final long n) throws SQLException {
        this.update(s, inputStream);
    }
    
    @Override
    public void updateBlob(final int n, final Blob blob) throws SQLException {
        this.update(n, blob);
    }
    
    @Override
    public void updateBlob(final String s, final Blob blob) throws SQLException {
        this.update(s, blob);
    }
    
    @Override
    public void updateBlob(final int n, final InputStream inputStream) throws SQLException {
        this.update(n, inputStream);
    }
    
    @Override
    public void updateBlob(final String s, final InputStream inputStream) throws SQLException {
        this.update(s, inputStream);
    }
    
    @Override
    public void updateBlob(final int n, final InputStream inputStream, final long n2) throws SQLException {
        this.update(n, inputStream);
    }
    
    @Override
    public void updateBlob(final String s, final InputStream inputStream, final long n) throws SQLException {
        this.update(s, inputStream);
    }
    
    @Override
    public void updateBoolean(final int n, final boolean b) throws SQLException {
        this.update(n, b);
    }
    
    @Override
    public void updateBoolean(final String s, final boolean b) throws SQLException {
        this.update(s, b);
    }
    
    @Override
    public void updateByte(final int n, final byte b) throws SQLException {
        this.update(n, b);
    }
    
    @Override
    public void updateByte(final String s, final byte b) throws SQLException {
        this.update(s, b);
    }
    
    @Override
    public void updateBytes(final int n, final byte[] array) throws SQLException {
        this.update(n, array);
    }
    
    @Override
    public void updateBytes(final String s, final byte[] array) throws SQLException {
        this.update(s, array);
    }
    
    @Override
    public void updateCharacterStream(final int n, final Reader reader) throws SQLException {
        this.update(n, reader);
    }
    
    @Override
    public void updateCharacterStream(final String s, final Reader reader) throws SQLException {
        this.update(s, reader);
    }
    
    @Override
    public void updateCharacterStream(final int n, final Reader reader, final int n2) throws SQLException {
        this.update(n, reader);
    }
    
    @Override
    public void updateCharacterStream(final String s, final Reader reader, final int n) throws SQLException {
        this.update(s, reader);
    }
    
    @Override
    public void updateCharacterStream(final int n, final Reader reader, final long n2) throws SQLException {
        this.update(n, reader);
    }
    
    @Override
    public void updateCharacterStream(final String s, final Reader reader, final long n) throws SQLException {
        this.update(s, reader);
    }
    
    @Override
    public void updateClob(final int n, final Clob clob) throws SQLException {
        this.update(n, clob);
    }
    
    @Override
    public void updateClob(final String s, final Clob clob) throws SQLException {
        this.update(s, clob);
    }
    
    @Override
    public void updateClob(final int n, final Reader reader) throws SQLException {
        this.update(n, reader);
    }
    
    @Override
    public void updateClob(final String s, final Reader reader) throws SQLException {
        this.update(s, reader);
    }
    
    @Override
    public void updateClob(final int n, final Reader reader, final long n2) throws SQLException {
        this.update(n, reader);
    }
    
    @Override
    public void updateClob(final String s, final Reader reader, final long n) throws SQLException {
        this.update(s, reader);
    }
    
    @Override
    public void updateDate(final int n, final Date date) throws SQLException {
        this.update(n, date);
    }
    
    @Override
    public void updateDate(final String s, final Date date) throws SQLException {
        this.update(s, date);
    }
    
    @Override
    public void updateDouble(final int n, final double d) throws SQLException {
        this.update(n, d);
    }
    
    @Override
    public void updateDouble(final String s, final double d) throws SQLException {
        this.update(s, d);
    }
    
    @Override
    public void updateFloat(final int n, final float f) throws SQLException {
        this.update(n, f);
    }
    
    @Override
    public void updateFloat(final String s, final float f) throws SQLException {
        this.update(s, f);
    }
    
    @Override
    public void updateInt(final int n, final int i) throws SQLException {
        this.update(n, i);
    }
    
    @Override
    public void updateInt(final String s, final int i) throws SQLException {
        this.update(s, i);
    }
    
    @Override
    public void updateLong(final int n, final long l) throws SQLException {
        this.update(n, l);
    }
    
    @Override
    public void updateLong(final String s, final long l) throws SQLException {
        this.update(s, l);
    }
    
    @Override
    public void updateNCharacterStream(final int n, final Reader reader) throws SQLException {
        this.update(n, reader);
    }
    
    @Override
    public void updateNCharacterStream(final String s, final Reader reader) throws SQLException {
        this.update(s, reader);
    }
    
    @Override
    public void updateNCharacterStream(final int n, final Reader reader, final long n2) throws SQLException {
        this.update(n, reader);
    }
    
    @Override
    public void updateNCharacterStream(final String s, final Reader reader, final long n) throws SQLException {
        this.update(s, reader);
    }
    
    @Override
    public void updateNClob(final int n, final NClob nClob) throws SQLException {
        this.update(n, nClob);
    }
    
    @Override
    public void updateNClob(final String s, final NClob nClob) throws SQLException {
        this.update(s, nClob);
    }
    
    @Override
    public void updateNClob(final int n, final Reader reader) throws SQLException {
        this.update(n, reader);
    }
    
    @Override
    public void updateNClob(final String s, final Reader reader) throws SQLException {
        this.update(s, reader);
    }
    
    @Override
    public void updateNClob(final int n, final Reader reader, final long n2) throws SQLException {
        this.update(n, reader);
    }
    
    @Override
    public void updateNClob(final String s, final Reader reader, final long n) throws SQLException {
        this.update(s, reader);
    }
    
    @Override
    public void updateNString(final int n, final String s) throws SQLException {
        this.update(n, s);
    }
    
    @Override
    public void updateNString(final String s, final String s2) throws SQLException {
        this.update(s, s2);
    }
    
    @Override
    public void updateNull(final int n) throws SQLException {
        this.update(n, null);
    }
    
    @Override
    public void updateNull(final String s) throws SQLException {
        this.update(s, null);
    }
    
    @Override
    public void updateObject(final int n, final Object o) throws SQLException {
        this.update(n, o);
    }
    
    @Override
    public void updateObject(final String s, final Object o) throws SQLException {
        this.update(s, o);
    }
    
    @Override
    public void updateObject(final int n, final Object o, final int n2) throws SQLException {
        this.update(n, o);
    }
    
    @Override
    public void updateObject(final String s, final Object o, final int n) throws SQLException {
        this.update(s, o);
    }
    
    @Override
    public void updateRef(final int n, final Ref ref) throws SQLException {
        this.update(n, ref);
    }
    
    @Override
    public void updateRef(final String s, final Ref ref) throws SQLException {
        this.update(s, ref);
    }
    
    @Override
    public void updateRowId(final int n, final RowId rowId) throws SQLException {
        this.update(n, rowId);
    }
    
    @Override
    public void updateRowId(final String s, final RowId rowId) throws SQLException {
        this.update(s, rowId);
    }
    
    @Override
    public void updateShort(final int n, final short s) throws SQLException {
        this.update(n, s);
    }
    
    @Override
    public void updateShort(final String s, final short s2) throws SQLException {
        this.update(s, s2);
    }
    
    @Override
    public void updateSQLXML(final int n, final SQLXML sqlxml) throws SQLException {
        this.update(n, sqlxml);
    }
    
    @Override
    public void updateSQLXML(final String s, final SQLXML sqlxml) throws SQLException {
        this.update(s, sqlxml);
    }
    
    @Override
    public void updateString(final int n, final String s) throws SQLException {
        this.update(n, s);
    }
    
    @Override
    public void updateString(final String s, final String s2) throws SQLException {
        this.update(s, s2);
    }
    
    @Override
    public void updateTime(final int n, final Time time) throws SQLException {
        this.update(n, time);
    }
    
    @Override
    public void updateTime(final String s, final Time time) throws SQLException {
        this.update(s, time);
    }
    
    @Override
    public void updateTimestamp(final int n, final Timestamp timestamp) throws SQLException {
        this.update(n, timestamp);
    }
    
    @Override
    public void updateTimestamp(final String s, final Timestamp timestamp) throws SQLException {
        this.update(s, timestamp);
    }
    
    @Override
    public int getColumnCount() {
        return this.columns.size();
    }
    
    @Override
    public int getColumnDisplaySize(final int n) {
        return 15;
    }
    
    @Override
    public int getColumnType(final int n) throws SQLException {
        return this.getColumn(n - 1).type;
    }
    
    @Override
    public int getPrecision(final int n) throws SQLException {
        return this.getColumn(n - 1).precision;
    }
    
    @Override
    public int getScale(final int n) throws SQLException {
        return this.getColumn(n - 1).scale;
    }
    
    @Override
    public int isNullable(final int n) {
        return 2;
    }
    
    @Override
    public boolean isAutoIncrement(final int n) {
        return false;
    }
    
    @Override
    public boolean isCaseSensitive(final int n) {
        return true;
    }
    
    @Override
    public boolean isCurrency(final int n) {
        return false;
    }
    
    @Override
    public boolean isDefinitelyWritable(final int n) {
        return false;
    }
    
    @Override
    public boolean isReadOnly(final int n) {
        return true;
    }
    
    @Override
    public boolean isSearchable(final int n) {
        return true;
    }
    
    @Override
    public boolean isSigned(final int n) {
        return true;
    }
    
    @Override
    public boolean isWritable(final int n) {
        return false;
    }
    
    @Override
    public String getCatalogName(final int n) {
        return "";
    }
    
    @Override
    public String getColumnClassName(final int n) throws SQLException {
        return ValueToObjectConverter.getDefaultClass(DataType.getValueTypeFromResultSet(this, n), true).getName();
    }
    
    @Override
    public String getColumnLabel(final int n) throws SQLException {
        return this.getColumn(n - 1).name;
    }
    
    @Override
    public String getColumnName(final int n) throws SQLException {
        return this.getColumnLabel(n);
    }
    
    @Override
    public String getColumnTypeName(final int n) throws SQLException {
        return this.getColumn(n - 1).typeName;
    }
    
    @Override
    public String getSchemaName(final int n) {
        return "";
    }
    
    @Override
    public String getTableName(final int n) {
        return "";
    }
    
    @Override
    public void afterLast() throws SQLException {
        throw getUnsupportedException();
    }
    
    @Override
    public void cancelRowUpdates() throws SQLException {
        throw getUnsupportedException();
    }
    
    @Override
    public void deleteRow() throws SQLException {
        throw getUnsupportedException();
    }
    
    @Override
    public void insertRow() throws SQLException {
        throw getUnsupportedException();
    }
    
    @Override
    public void moveToCurrentRow() throws SQLException {
        throw getUnsupportedException();
    }
    
    @Override
    public void moveToInsertRow() throws SQLException {
        throw getUnsupportedException();
    }
    
    @Override
    public void refreshRow() throws SQLException {
        throw getUnsupportedException();
    }
    
    @Override
    public void updateRow() throws SQLException {
        throw getUnsupportedException();
    }
    
    @Override
    public boolean first() throws SQLException {
        throw getUnsupportedException();
    }
    
    @Override
    public boolean isAfterLast() throws SQLException {
        throw getUnsupportedException();
    }
    
    @Override
    public boolean isBeforeFirst() throws SQLException {
        throw getUnsupportedException();
    }
    
    @Override
    public boolean isFirst() throws SQLException {
        throw getUnsupportedException();
    }
    
    @Override
    public boolean isLast() throws SQLException {
        throw getUnsupportedException();
    }
    
    @Override
    public boolean last() throws SQLException {
        throw getUnsupportedException();
    }
    
    @Override
    public boolean previous() throws SQLException {
        throw getUnsupportedException();
    }
    
    @Override
    public boolean rowDeleted() throws SQLException {
        throw getUnsupportedException();
    }
    
    @Override
    public boolean rowInserted() throws SQLException {
        throw getUnsupportedException();
    }
    
    @Override
    public boolean rowUpdated() throws SQLException {
        return true;
    }
    
    @Override
    public void setFetchDirection(final int n) throws SQLException {
        throw getUnsupportedException();
    }
    
    @Override
    public void setFetchSize(final int n) throws SQLException {
        throw getUnsupportedException();
    }
    
    @Override
    public boolean absolute(final int n) throws SQLException {
        throw getUnsupportedException();
    }
    
    @Override
    public boolean relative(final int n) throws SQLException {
        throw getUnsupportedException();
    }
    
    @Override
    public String getCursorName() throws SQLException {
        throw getUnsupportedException();
    }
    
    private void update(final int n, final Object o) throws SQLException {
        this.checkClosed();
        this.checkColumnIndex(n);
        this.currentRow[n - 1] = o;
    }
    
    private void update(final String s, final Object o) throws SQLException {
        this.currentRow[this.findColumn(s) - 1] = o;
    }
    
    static SQLException getUnsupportedException() {
        return DbException.getJdbcSQLException(50100);
    }
    
    private void checkClosed() throws SQLException {
        if (this.columns == null) {
            throw DbException.getJdbcSQLException(90007);
        }
    }
    
    private void checkColumnIndex(final int i) throws SQLException {
        if (i < 1 || i > this.columns.size()) {
            throw DbException.getInvalidValueException("columnIndex", i).getSQLException();
        }
    }
    
    private Object get(int n) throws SQLException {
        if (this.currentRow == null) {
            throw DbException.getJdbcSQLException(2000);
        }
        this.checkColumnIndex(n);
        final Object o = (--n < this.currentRow.length) ? this.currentRow[n] : null;
        this.wasNull = (o == null);
        return o;
    }
    
    private SimpleColumnInfo getColumn(final int index) throws SQLException {
        this.checkColumnIndex(index + 1);
        return this.columns.get(index);
    }
    
    @Override
    public int getHoldability() {
        return 1;
    }
    
    @Override
    public boolean isClosed() {
        return this.rows == null && this.source == null;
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
            throw DbException.toSQLException(ex);
        }
    }
    
    @Override
    public boolean isWrapperFor(final Class<?> clazz) throws SQLException {
        return clazz != null && clazz.isAssignableFrom(this.getClass());
    }
    
    public void setAutoClose(final boolean autoClose) {
        this.autoClose = autoClose;
    }
    
    public boolean getAutoClose() {
        return this.autoClose;
    }
    
    public static class SimpleArray implements Array
    {
        private final Object[] value;
        
        SimpleArray(final Object[] value) {
            this.value = value;
        }
        
        @Override
        public Object getArray() {
            return this.value;
        }
        
        @Override
        public Object getArray(final Map<String, Class<?>> map) throws SQLException {
            throw SimpleResultSet.getUnsupportedException();
        }
        
        @Override
        public Object getArray(final long n, final int n2) throws SQLException {
            throw SimpleResultSet.getUnsupportedException();
        }
        
        @Override
        public Object getArray(final long n, final int n2, final Map<String, Class<?>> map) throws SQLException {
            throw SimpleResultSet.getUnsupportedException();
        }
        
        @Override
        public int getBaseType() {
            return 0;
        }
        
        @Override
        public String getBaseTypeName() {
            return "NULL";
        }
        
        @Override
        public ResultSet getResultSet() throws SQLException {
            throw SimpleResultSet.getUnsupportedException();
        }
        
        @Override
        public ResultSet getResultSet(final Map<String, Class<?>> map) throws SQLException {
            throw SimpleResultSet.getUnsupportedException();
        }
        
        @Override
        public ResultSet getResultSet(final long n, final int n2) throws SQLException {
            throw SimpleResultSet.getUnsupportedException();
        }
        
        @Override
        public ResultSet getResultSet(final long n, final int n2, final Map<String, Class<?>> map) throws SQLException {
            throw SimpleResultSet.getUnsupportedException();
        }
        
        @Override
        public void free() {
        }
    }
}

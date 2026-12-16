// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.array;

import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.result.CompleteResult;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.DataType;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ColumnDecoder;
import java.nio.charset.StandardCharsets;
import java.sql.ResultSet;
import java.util.Arrays;
import java.sql.SQLFeatureNotSupportedException;
import java.util.Map;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Context;
import java.sql.Array;

public class FloatArray implements Array
{
    private final float[] val;
    private Context context;
    
    public FloatArray(final float[] val, final Context context) {
        this.val = val;
        this.context = context;
    }
    
    @Override
    public String getBaseTypeName() throws SQLException {
        return "float[]";
    }
    
    @Override
    public int getBaseType() throws SQLException {
        return 6;
    }
    
    @Override
    public Object getArray() throws SQLException {
        return this.val;
    }
    
    @Override
    public Object getArray(final Map<String, Class<?>> map) throws SQLException {
        throw new SQLFeatureNotSupportedException("getArray(Map<String, Class<?>> map) is not supported");
    }
    
    @Override
    public Object getArray(final long index, final int count) throws SQLException {
        if (index < 1L || index > this.val.length) {
            throw new SQLException(String.format("Wrong index position. Is %s but must be in 1-%s range", index, this.val.length));
        }
        if (count < 0 || index - 1L + count > this.val.length) {
            throw new SQLException(String.format("Count value is too big. Count is %s but cannot be > to %s", count, this.val.length - (index - 1L)));
        }
        return Arrays.copyOfRange(this.val, (int)index - 1, (int)(index - 1L) + count);
    }
    
    @Override
    public Object getArray(final long index, final int count, final Map<String, Class<?>> map) throws SQLException {
        throw new SQLFeatureNotSupportedException("getArray(long index, int count, Map<String, Class<?>> map) is not supported");
    }
    
    @Override
    public ResultSet getResultSet() throws SQLException {
        return this.getResultSet(1L, this.val.length);
    }
    
    @Override
    public ResultSet getResultSet(final Map<String, Class<?>> map) throws SQLException {
        throw new SQLFeatureNotSupportedException("getResultSet(Map<String, Class<?>> map) is not supported");
    }
    
    @Override
    public ResultSet getResultSet(final long index, final int count) throws SQLException {
        final byte[][] rows = new byte[count][];
        for (int i = 0; i < count; ++i) {
            final byte[] val = Float.toString(this.val[(int)index - 1 + i]).getBytes(StandardCharsets.US_ASCII);
            (rows[i] = new byte[val.length + 1])[0] = (byte)val.length;
            System.arraycopy(val, 0, rows[i], 1, val.length);
        }
        return new CompleteResult(new ColumnDecoder[] { ColumnDecoder.create("Array", DataType.FLOAT, 1) }, rows, this.context, 1004);
    }
    
    @Override
    public ResultSet getResultSet(final long index, final int count, final Map<String, Class<?>> map) throws SQLException {
        throw new SQLFeatureNotSupportedException("getResultSet(long index, int count, Map<String, Class<?>> map) is not supported");
    }
    
    @Override
    public void free() {
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final FloatArray that = (FloatArray)o;
        return Arrays.equals(this.val, that.val);
    }
    
    @Override
    public int hashCode() {
        return Arrays.hashCode(this.val);
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.codec;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.Writer;
import java.sql.SQLDataException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Context;
import java.util.Calendar;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.util.MutableInt;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ReadableByteBuf;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ColumnDecoder;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.DataType;
import java.util.EnumSet;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.Codec;

public class FloatCodec implements Codec<Float>
{
    public static final FloatCodec INSTANCE;
    private static final EnumSet<DataType> COMPATIBLE_TYPES;
    
    @Override
    public String className() {
        return Float.class.getName();
    }
    
    @Override
    public boolean canDecode(final ColumnDecoder column, final Class<?> type) {
        return FloatCodec.COMPATIBLE_TYPES.contains(column.getType()) && ((type.isPrimitive() && type == Float.TYPE) || type.isAssignableFrom(Float.class));
    }
    
    @Override
    public boolean canEncode(final Object value) {
        return value instanceof Float;
    }
    
    @Override
    public Float decodeText(final ReadableByteBuf buf, final MutableInt length, final ColumnDecoder column, final Calendar cal, final Context context) throws SQLDataException {
        return column.decodeFloatText(buf, length);
    }
    
    @Override
    public Float decodeBinary(final ReadableByteBuf buf, final MutableInt length, final ColumnDecoder column, final Calendar cal, final Context context) throws SQLDataException {
        return column.decodeFloatBinary(buf, length);
    }
    
    @Override
    public void encodeText(final Writer encoder, final Context context, final Object value, final Calendar cal, final Long maxLen) throws IOException {
        encoder.writeAscii(value.toString());
    }
    
    @Override
    public void encodeBinary(final Writer encoder, final Context context, final Object value, final Calendar cal, final Long maxLength) throws IOException {
        encoder.writeFloat((float)value);
    }
    
    @Override
    public int getBinaryEncodeType() {
        return DataType.FLOAT.get();
    }
    
    static {
        INSTANCE = new FloatCodec();
        COMPATIBLE_TYPES = EnumSet.of(DataType.TINYINT, DataType.SMALLINT, DataType.MEDIUMINT, DataType.INTEGER, DataType.FLOAT, DataType.BIGINT, DataType.OLDDECIMAL, DataType.DECIMAL, DataType.YEAR, DataType.DOUBLE, DataType.VARCHAR, DataType.VARSTRING, DataType.STRING, DataType.BLOB, DataType.TINYBLOB, DataType.MEDIUMBLOB, DataType.LONGBLOB);
    }
}

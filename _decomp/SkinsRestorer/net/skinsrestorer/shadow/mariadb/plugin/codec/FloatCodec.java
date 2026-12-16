// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.plugin.codec;

import java.io.IOException;
import net.skinsrestorer.shadow.mariadb.client.Context;
import net.skinsrestorer.shadow.mariadb.client.socket.Writer;
import java.sql.SQLDataException;
import java.util.Calendar;
import net.skinsrestorer.shadow.mariadb.client.util.MutableInt;
import net.skinsrestorer.shadow.mariadb.client.ReadableByteBuf;
import net.skinsrestorer.shadow.mariadb.client.ColumnDecoder;
import net.skinsrestorer.shadow.mariadb.client.DataType;
import java.util.EnumSet;
import net.skinsrestorer.shadow.mariadb.plugin.Codec;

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
    public Float decodeText(final ReadableByteBuf buffer, final MutableInt length, final ColumnDecoder column, final Calendar cal) throws SQLDataException {
        return column.decodeFloatText(buffer, length);
    }
    
    @Override
    public Float decodeBinary(final ReadableByteBuf buffer, final MutableInt length, final ColumnDecoder column, final Calendar cal) throws SQLDataException {
        return column.decodeFloatBinary(buffer, length);
    }
    
    @Override
    public void encodeText(final Writer encoder, final Context context, final Object value, final Calendar cal, final Long maxLen) throws IOException {
        encoder.writeAscii(value.toString());
    }
    
    @Override
    public void encodeBinary(final Writer encoder, final Object value, final Calendar cal, final Long maxLength) throws IOException {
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

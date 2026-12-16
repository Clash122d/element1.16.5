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

public class LongCodec implements Codec<Long>
{
    public static final LongCodec INSTANCE;
    private static final EnumSet<DataType> COMPATIBLE_TYPES;
    
    @Override
    public String className() {
        return Long.class.getName();
    }
    
    @Override
    public boolean canDecode(final ColumnDecoder column, final Class<?> type) {
        return LongCodec.COMPATIBLE_TYPES.contains(column.getType()) && ((type.isPrimitive() && type == Integer.TYPE) || type.isAssignableFrom(Long.class));
    }
    
    @Override
    public boolean canEncode(final Object value) {
        return value instanceof Long;
    }
    
    @Override
    public Long decodeText(final ReadableByteBuf buffer, final MutableInt length, final ColumnDecoder column, final Calendar cal) throws SQLDataException {
        return column.decodeLongText(buffer, length);
    }
    
    @Override
    public Long decodeBinary(final ReadableByteBuf buffer, final MutableInt length, final ColumnDecoder column, final Calendar cal) throws SQLDataException {
        return column.decodeLongBinary(buffer, length);
    }
    
    @Override
    public void encodeText(final Writer encoder, final Context context, final Object value, final Calendar cal, final Long maxLen) throws IOException {
        encoder.writeAscii(value.toString());
    }
    
    @Override
    public void encodeBinary(final Writer encoder, final Object value, final Calendar cal, final Long maxLength) throws IOException {
        encoder.writeLong((long)value);
    }
    
    @Override
    public int getBinaryEncodeType() {
        return DataType.BIGINT.get();
    }
    
    static {
        INSTANCE = new LongCodec();
        COMPATIBLE_TYPES = EnumSet.of(DataType.FLOAT, DataType.DOUBLE, DataType.OLDDECIMAL, DataType.VARCHAR, DataType.DECIMAL, DataType.ENUM, DataType.VARSTRING, DataType.STRING, DataType.TINYINT, DataType.SMALLINT, DataType.MEDIUMINT, DataType.INTEGER, DataType.BIGINT, DataType.BIT, DataType.YEAR, DataType.BLOB, DataType.TINYBLOB, DataType.MEDIUMBLOB, DataType.LONGBLOB);
    }
}

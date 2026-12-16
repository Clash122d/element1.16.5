// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.plugin.codec;

import java.io.IOException;
import net.skinsrestorer.shadow.mariadb.client.Context;
import net.skinsrestorer.shadow.mariadb.client.socket.Writer;
import java.sql.SQLDataException;
import java.util.Calendar;
import net.skinsrestorer.shadow.mariadb.client.ColumnDecoder;
import net.skinsrestorer.shadow.mariadb.client.util.MutableInt;
import net.skinsrestorer.shadow.mariadb.client.ReadableByteBuf;
import net.skinsrestorer.shadow.mariadb.client.DataType;
import java.util.EnumSet;
import net.skinsrestorer.shadow.mariadb.plugin.Codec;

public class ByteCodec implements Codec<Byte>
{
    public static final ByteCodec INSTANCE;
    private static final EnumSet<DataType> COMPATIBLE_TYPES;
    
    public static long parseBit(final ReadableByteBuf buf, final MutableInt length) {
        if (length.get() == 1) {
            return buf.readUnsignedByte();
        }
        long val = 0L;
        int idx = 0;
        do {
            val += (long)buf.readUnsignedByte() << 8 * length.get();
        } while (++idx < length.get());
        return val;
    }
    
    @Override
    public String className() {
        return Byte.class.getName();
    }
    
    @Override
    public boolean canDecode(final ColumnDecoder column, final Class<?> type) {
        return ByteCodec.COMPATIBLE_TYPES.contains(column.getType()) && ((type.isPrimitive() && type == Byte.TYPE) || type.isAssignableFrom(Byte.class));
    }
    
    @Override
    public boolean canEncode(final Object value) {
        return value instanceof Byte;
    }
    
    @Override
    public Byte decodeText(final ReadableByteBuf buffer, final MutableInt length, final ColumnDecoder column, final Calendar cal) throws SQLDataException {
        return column.decodeByteText(buffer, length);
    }
    
    @Override
    public Byte decodeBinary(final ReadableByteBuf buffer, final MutableInt length, final ColumnDecoder column, final Calendar cal) throws SQLDataException {
        return column.decodeByteBinary(buffer, length);
    }
    
    @Override
    public void encodeText(final Writer encoder, final Context context, final Object value, final Calendar cal, final Long maxLength) throws IOException {
        encoder.writeAscii(Integer.toString((byte)value));
    }
    
    @Override
    public void encodeBinary(final Writer encoder, final Object value, final Calendar cal, final Long maxLength) throws IOException {
        encoder.writeByte((byte)value);
    }
    
    @Override
    public int getBinaryEncodeType() {
        return DataType.TINYINT.get();
    }
    
    static {
        INSTANCE = new ByteCodec();
        COMPATIBLE_TYPES = EnumSet.of(DataType.TINYINT, DataType.SMALLINT, DataType.MEDIUMINT, DataType.INTEGER, DataType.BIGINT, DataType.YEAR, DataType.BIT, DataType.FLOAT, DataType.DOUBLE, DataType.OLDDECIMAL, DataType.BLOB, DataType.TINYBLOB, DataType.MEDIUMBLOB, DataType.LONGBLOB, DataType.DECIMAL, DataType.ENUM, DataType.VARSTRING, DataType.STRING, DataType.VARCHAR);
    }
}

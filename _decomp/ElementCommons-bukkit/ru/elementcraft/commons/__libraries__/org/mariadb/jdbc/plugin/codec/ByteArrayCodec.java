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

public class ByteArrayCodec implements Codec<byte[]>
{
    public static final byte[] BINARY_PREFIX;
    public static final ByteArrayCodec INSTANCE;
    private static final EnumSet<DataType> COMPATIBLE_TYPES;
    
    @Override
    public String className() {
        return "byte[]";
    }
    
    @Override
    public boolean canDecode(final ColumnDecoder column, final Class<?> type) {
        return ByteArrayCodec.COMPATIBLE_TYPES.contains(column.getType()) && ((type.isPrimitive() && type == Byte.TYPE && type.isArray()) || type.isAssignableFrom(byte[].class));
    }
    
    @Override
    public boolean canEncode(final Object value) {
        return value instanceof byte[];
    }
    
    @Override
    public byte[] decodeText(final ReadableByteBuf buf, final MutableInt length, final ColumnDecoder column, final Calendar cal, final Context context) throws SQLDataException {
        return this.getBytes(buf, length, column);
    }
    
    private byte[] getBytes(final ReadableByteBuf buf, final MutableInt length, final ColumnDecoder column) throws SQLDataException {
        switch (column.getType()) {
            case BIT:
            case BLOB:
            case TINYBLOB:
            case MEDIUMBLOB:
            case LONGBLOB:
            case STRING:
            case VARSTRING:
            case VARCHAR:
            case GEOMETRY: {
                final byte[] arr = new byte[length.get()];
                buf.readBytes(arr);
                return arr;
            }
            default: {
                buf.skip(length.get());
                throw new SQLDataException(String.format("Data type %s cannot be decoded as byte[]", column.getType()));
            }
        }
    }
    
    @Override
    public byte[] decodeBinary(final ReadableByteBuf buf, final MutableInt length, final ColumnDecoder column, final Calendar cal, final Context context) throws SQLDataException {
        return this.getBytes(buf, length, column);
    }
    
    @Override
    public void encodeText(final Writer encoder, final Context context, final Object value, final Calendar cal, final Long maxLength) throws IOException {
        final int length = ((byte[])value).length;
        encoder.writeBytes(ByteArrayCodec.BINARY_PREFIX);
        encoder.writeBytesEscaped((byte[])value, (maxLength == null) ? length : Math.min(length, maxLength.intValue()), (context.getServerStatus() & 0x200) != 0x0);
        encoder.writeByte(39);
    }
    
    @Override
    public void encodeBinary(final Writer encoder, final Context context, final Object value, final Calendar cal, final Long maxLength) throws IOException {
        int length = ((byte[])value).length;
        if (maxLength != null) {
            length = Math.min(length, maxLength.intValue());
        }
        encoder.writeLength(length);
        encoder.writeBytes((byte[])value, 0, length);
    }
    
    @Override
    public int getBinaryEncodeType() {
        return DataType.BLOB.get();
    }
    
    static {
        BINARY_PREFIX = new byte[] { 95, 98, 105, 110, 97, 114, 121, 32, 39 };
        INSTANCE = new ByteArrayCodec();
        COMPATIBLE_TYPES = EnumSet.of(DataType.BLOB, new DataType[] { DataType.TINYBLOB, DataType.MEDIUMBLOB, DataType.LONGBLOB, DataType.BIT, DataType.GEOMETRY, DataType.VARSTRING, DataType.VARCHAR, DataType.STRING });
    }
}

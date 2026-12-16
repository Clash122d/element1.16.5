// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.codec;

import java.lang.reflect.Array;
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

public class FloatObjectArrayCodec implements Codec<Float[]>
{
    public static final FloatObjectArrayCodec INSTANCE;
    private static Class<?> floatArrayClass;
    private static final EnumSet<DataType> COMPATIBLE_TYPES;
    static final int BYTES_IN_FLOAT = 4;
    
    @Override
    public String className() {
        return float[].class.getName();
    }
    
    @Override
    public boolean canDecode(final ColumnDecoder column, final Class<?> type) {
        return FloatObjectArrayCodec.COMPATIBLE_TYPES.contains(column.getType()) && !type.isPrimitive() && type == FloatObjectArrayCodec.floatArrayClass && type.isArray();
    }
    
    @Override
    public boolean canEncode(final Object value) {
        return value instanceof Float[];
    }
    
    @Override
    public Float[] decodeText(final ReadableByteBuf buf, final MutableInt length, final ColumnDecoder column, final Calendar cal, final Context context) throws SQLDataException {
        return toFloatArray(this.getBytes(buf, length, column));
    }
    
    @Override
    public Float[] decodeBinary(final ReadableByteBuf buf, final MutableInt length, final ColumnDecoder column, final Calendar cal, final Context context) throws SQLDataException {
        return toFloatArray(this.getBytes(buf, length, column));
    }
    
    public static byte[] toByteArray(final Float[] floatArray) {
        final byte[] buf = new byte[floatArray.length * 4];
        int pos = 0;
        for (final Float f : floatArray) {
            final int value = Float.floatToIntBits(f);
            buf[pos] = (byte)value;
            buf[pos + 1] = (byte)(value >> 8);
            buf[pos + 2] = (byte)(value >> 16);
            buf[pos + 3] = (byte)(value >> 24);
            pos += 4;
        }
        return buf;
    }
    
    public static Float[] toFloatArray(final byte[] byteArray) {
        final int len = (int)Math.ceil(byteArray.length / 4.0);
        final Float[] res = new Float[len];
        int value;
        for (int pos = 0; pos < len; res[pos++] = Float.intBitsToFloat(value)) {
            if (pos + 1 <= len) {
                value = (byteArray[pos * 4] & 0xFF) + ((byteArray[pos * 4 + 1] & 0xFF) << 8) + ((byteArray[pos * 4 + 2] & 0xFF) << 16) + ((byteArray[pos * 4 + 3] & 0xFF) << 24);
            }
            else {
                value = (byteArray[pos * 4] & 0xFF);
                if (pos + 1 < byteArray.length) {
                    value += (byteArray[pos * 4 + 1] & 0xFF) << 8;
                }
                if (pos + 2 < byteArray.length) {
                    value += (byteArray[pos * 4 + 2] & 0xFF) << 16;
                }
            }
        }
        return res;
    }
    
    private byte[] getBytes(final ReadableByteBuf buf, final MutableInt length, final ColumnDecoder column) throws SQLDataException {
        switch (column.getType()) {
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
                throw new SQLDataException(String.format("Data type %s cannot be decoded as float[]", column.getType()));
            }
        }
    }
    
    @Override
    public void encodeText(final Writer encoder, final Context context, final Object value, final Calendar cal, final Long maxLen) throws IOException {
        final byte[] encoded = toByteArray((Float[])value);
        encoder.writeBytes(ByteArrayCodec.BINARY_PREFIX);
        encoder.writeBytesEscaped(encoded, encoded.length, (context.getServerStatus() & 0x200) != 0x0);
        encoder.writeByte(39);
    }
    
    @Override
    public void encodeBinary(final Writer encoder, final Context context, final Object value, final Calendar cal, final Long maxLength) throws IOException {
        final byte[] arr = toByteArray((Float[])value);
        encoder.writeLength(arr.length);
        encoder.writeBytes(arr);
    }
    
    @Override
    public int getBinaryEncodeType() {
        return DataType.BLOB.get();
    }
    
    static {
        INSTANCE = new FloatObjectArrayCodec();
        FloatObjectArrayCodec.floatArrayClass = Array.newInstance(Float.class, 0).getClass();
        COMPATIBLE_TYPES = EnumSet.of(DataType.BLOB, new DataType[] { DataType.TINYBLOB, DataType.MEDIUMBLOB, DataType.LONGBLOB, DataType.VARSTRING, DataType.VARCHAR, DataType.STRING });
    }
}

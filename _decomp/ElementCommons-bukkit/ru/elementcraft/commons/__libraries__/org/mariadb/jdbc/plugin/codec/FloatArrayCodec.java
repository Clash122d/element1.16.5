// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.codec;

import java.lang.reflect.Array;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.Writer;
import java.nio.ByteOrder;
import java.nio.ByteBuffer;
import java.sql.SQLDataException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Context;
import java.util.Calendar;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.util.MutableInt;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ReadableByteBuf;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ColumnDecoder;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.DataType;
import java.util.EnumSet;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.Codec;

public class FloatArrayCodec implements Codec<float[]>
{
    public static final FloatArrayCodec INSTANCE;
    private static Class<?> floatArrayClass;
    private static final EnumSet<DataType> COMPATIBLE_TYPES;
    static final int BYTES_IN_FLOAT = 4;
    
    @Override
    public String className() {
        return float[].class.getName();
    }
    
    @Override
    public boolean canDecode(final ColumnDecoder column, final Class<?> type) {
        return FloatArrayCodec.COMPATIBLE_TYPES.contains(column.getType()) && !type.isPrimitive() && type == FloatArrayCodec.floatArrayClass && type.isArray();
    }
    
    @Override
    public boolean canEncode(final Object value) {
        return value instanceof float[];
    }
    
    @Override
    public float[] decodeText(final ReadableByteBuf buf, final MutableInt length, final ColumnDecoder column, final Calendar cal, final Context context) throws SQLDataException {
        return toFloatArray(this.getBytes(buf, length, column));
    }
    
    @Override
    public float[] decodeBinary(final ReadableByteBuf buf, final MutableInt length, final ColumnDecoder column, final Calendar cal, final Context context) throws SQLDataException {
        return toFloatArray(this.getBytes(buf, length, column));
    }
    
    public static byte[] toByteArray(final float[] floatArray) {
        final ByteBuffer buffer = ByteBuffer.allocate(floatArray.length * 4);
        buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.asFloatBuffer().put(floatArray);
        return buffer.array();
    }
    
    public static float[] toFloatArray(final byte[] byteArray) {
        final float[] result = new float[byteArray.length / 4];
        ByteBuffer.wrap(byteArray).order(ByteOrder.LITTLE_ENDIAN).asFloatBuffer().get(result, 0, result.length);
        return result;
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
        final byte[] encoded = toByteArray((float[])value);
        encoder.writeBytes(ByteArrayCodec.BINARY_PREFIX);
        encoder.writeBytesEscaped(encoded, encoded.length, (context.getServerStatus() & 0x200) != 0x0);
        encoder.writeByte(39);
    }
    
    @Override
    public void encodeBinary(final Writer encoder, final Context context, final Object value, final Calendar cal, final Long maxLength) throws IOException {
        final byte[] arr = toByteArray((float[])value);
        encoder.writeLength(arr.length);
        encoder.writeBytes(arr);
    }
    
    @Override
    public int getBinaryEncodeType() {
        return DataType.BLOB.get();
    }
    
    static {
        INSTANCE = new FloatArrayCodec();
        FloatArrayCodec.floatArrayClass = Array.newInstance(Float.TYPE, 0).getClass();
        COMPATIBLE_TYPES = EnumSet.of(DataType.BLOB, new DataType[] { DataType.TINYBLOB, DataType.MEDIUMBLOB, DataType.LONGBLOB, DataType.VARSTRING, DataType.VARCHAR, DataType.STRING });
    }
}

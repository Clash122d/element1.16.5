// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.codec;

import java.sql.SQLDataException;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.Writer;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Context;
import java.util.Calendar;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.DataType;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ColumnDecoder;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.util.MutableInt;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ReadableByteBuf;
import java.util.BitSet;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.Codec;

public class BitSetCodec implements Codec<BitSet>
{
    public static final BitSetCodec INSTANCE;
    
    public static BitSet parseBit(final ReadableByteBuf buf, final MutableInt length) {
        final byte[] arr = new byte[length.get()];
        buf.readBytes(arr);
        revertOrder(arr);
        return BitSet.valueOf(arr);
    }
    
    public static void revertOrder(final byte[] array) {
        for (int i = 0, j = array.length - 1; j > i; --j, ++i) {
            final byte tmp = array[j];
            array[j] = array[i];
            array[i] = tmp;
        }
    }
    
    @Override
    public String className() {
        return BitSet.class.getName();
    }
    
    @Override
    public boolean canDecode(final ColumnDecoder column, final Class<?> type) {
        return column.getType() == DataType.BIT && type.isAssignableFrom(BitSet.class);
    }
    
    @Override
    public BitSet decodeText(final ReadableByteBuf buf, final MutableInt length, final ColumnDecoder column, final Calendar cal, final Context context) {
        return parseBit(buf, length);
    }
    
    @Override
    public BitSet decodeBinary(final ReadableByteBuf buf, final MutableInt length, final ColumnDecoder column, final Calendar cal, final Context context) {
        return parseBit(buf, length);
    }
    
    @Override
    public boolean canEncode(final Object value) {
        return value instanceof BitSet;
    }
    
    @Override
    public void encodeText(final Writer encoder, final Context context, final Object value, final Calendar cal, final Long length) throws IOException {
        final byte[] bytes = ((BitSet)value).toByteArray();
        revertOrder(bytes);
        final StringBuilder sb = new StringBuilder(bytes.length * 8 + 3);
        sb.append("b'");
        for (int i = 0; i < 8 * bytes.length; ++i) {
            sb.append(((bytes[i / 8] << i % 8 & 0x80) == 0x0) ? '0' : '1');
        }
        sb.append("'");
        encoder.writeAscii(sb.toString());
    }
    
    @Override
    public void encodeBinary(final Writer encoder, final Context context, final Object value, final Calendar cal, final Long maxLength) throws IOException {
        final byte[] bytes = ((BitSet)value).toByteArray();
        revertOrder(bytes);
        encoder.writeLength(bytes.length);
        encoder.writeBytes(bytes);
    }
    
    @Override
    public int getBinaryEncodeType() {
        return DataType.BLOB.get();
    }
    
    static {
        INSTANCE = new BitSetCodec();
    }
}

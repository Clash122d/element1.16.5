// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.codec;

import java.nio.charset.StandardCharsets;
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

public class StringCodec implements Codec<String>
{
    public static final StringCodec INSTANCE;
    private static final EnumSet<DataType> COMPATIBLE_TYPES;
    
    @Override
    public String className() {
        return String.class.getName();
    }
    
    @Override
    public boolean canDecode(final ColumnDecoder column, final Class<?> type) {
        return StringCodec.COMPATIBLE_TYPES.contains(column.getType()) && type.isAssignableFrom(String.class);
    }
    
    @Override
    public boolean canEncode(final Object value) {
        return value instanceof String;
    }
    
    @Override
    public String decodeText(final ReadableByteBuf buf, final MutableInt length, final ColumnDecoder column, final Calendar cal, final Context context) throws SQLDataException {
        return column.decodeStringText(buf, length, cal, context);
    }
    
    @Override
    public String decodeBinary(final ReadableByteBuf buf, final MutableInt length, final ColumnDecoder column, final Calendar cal, final Context context) throws SQLDataException {
        return column.decodeStringBinary(buf, length, cal, context);
    }
    
    @Override
    public void encodeText(final Writer encoder, final Context context, final Object value, final Calendar cal, final Long maxLen) throws IOException {
        encoder.writeByte(39);
        encoder.writeStringEscaped((maxLen == null) ? value.toString() : value.toString().substring(0, maxLen.intValue()), (context.getServerStatus() & 0x200) != 0x0);
        encoder.writeByte(39);
    }
    
    @Override
    public void encodeBinary(final Writer writer, final Context context, final Object value, final Calendar cal, final Long maxLength) throws IOException {
        final byte[] b = value.toString().getBytes(StandardCharsets.UTF_8);
        final int len = (maxLength != null) ? Math.min(maxLength.intValue(), b.length) : b.length;
        writer.writeLength(len);
        writer.writeBytes(b, 0, len);
    }
    
    @Override
    public int getBinaryEncodeType() {
        return DataType.VARSTRING.get();
    }
    
    static {
        INSTANCE = new StringCodec();
        COMPATIBLE_TYPES = EnumSet.of(DataType.BIT, DataType.OLDDECIMAL, DataType.TINYINT, DataType.SMALLINT, DataType.INTEGER, DataType.FLOAT, DataType.DOUBLE, DataType.TIMESTAMP, DataType.BIGINT, DataType.MEDIUMINT, DataType.DATE, DataType.TIME, DataType.DATETIME, DataType.YEAR, DataType.NEWDATE, DataType.JSON, DataType.DECIMAL, DataType.ENUM, DataType.SET, DataType.VARCHAR, DataType.VARSTRING, DataType.STRING, DataType.BLOB, DataType.TINYBLOB, DataType.MEDIUMBLOB, DataType.LONGBLOB);
    }
}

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
import java.util.UUID;
import net.skinsrestorer.shadow.mariadb.plugin.Codec;

public class UuidCodec implements Codec<UUID>
{
    public static final UuidCodec INSTANCE;
    private static final EnumSet<DataType> COMPATIBLE_TYPES;
    
    @Override
    public String className() {
        return UUID.class.getName();
    }
    
    @Override
    public boolean canDecode(final ColumnDecoder column, final Class<?> type) {
        return UuidCodec.COMPATIBLE_TYPES.contains(column.getType()) && type.isAssignableFrom(UUID.class);
    }
    
    @Override
    public boolean canEncode(final Object value) {
        return value instanceof UUID;
    }
    
    @Override
    public UUID decodeText(final ReadableByteBuf buf, final MutableInt length, final ColumnDecoder column, final Calendar cal) throws SQLDataException {
        return UUID.fromString(column.decodeStringText(buf, length, cal));
    }
    
    @Override
    public UUID decodeBinary(final ReadableByteBuf buf, final MutableInt length, final ColumnDecoder column, final Calendar cal) throws SQLDataException {
        return UUID.fromString(column.decodeStringBinary(buf, length, cal));
    }
    
    @Override
    public void encodeText(final Writer encoder, final Context context, final Object value, final Calendar cal, final Long maxLen) throws IOException {
        encoder.writeByte(39);
        encoder.writeAscii(value.toString());
        encoder.writeByte(39);
    }
    
    @Override
    public void encodeBinary(final Writer writer, final Object value, final Calendar cal, final Long maxLength) throws IOException {
        final String valueSt = value.toString();
        writer.writeLength(valueSt.length());
        writer.writeAscii(valueSt);
    }
    
    @Override
    public int getBinaryEncodeType() {
        return DataType.VARSTRING.get();
    }
    
    static {
        INSTANCE = new UuidCodec();
        COMPATIBLE_TYPES = EnumSet.of(DataType.VARCHAR, DataType.VARSTRING, DataType.STRING);
    }
}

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

public class BooleanCodec implements Codec<Boolean>
{
    public static final BooleanCodec INSTANCE;
    private static final EnumSet<DataType> COMPATIBLE_TYPES;
    
    @Override
    public String className() {
        return Boolean.class.getName();
    }
    
    @Override
    public boolean canDecode(final ColumnDecoder column, final Class<?> type) {
        return BooleanCodec.COMPATIBLE_TYPES.contains(column.getType()) && ((type.isPrimitive() && type == Boolean.TYPE) || type.isAssignableFrom(Boolean.class));
    }
    
    @Override
    public boolean canEncode(final Object value) {
        return value instanceof Boolean;
    }
    
    @Override
    public Boolean decodeText(final ReadableByteBuf buffer, final MutableInt length, final ColumnDecoder column, final Calendar cal) throws SQLDataException {
        return column.decodeBooleanText(buffer, length);
    }
    
    @Override
    public Boolean decodeBinary(final ReadableByteBuf buffer, final MutableInt length, final ColumnDecoder column, final Calendar cal) throws SQLDataException {
        return column.decodeBooleanBinary(buffer, length);
    }
    
    @Override
    public void encodeText(final Writer encoder, final Context context, final Object value, final Calendar cal, final Long maxLength) throws IOException {
        encoder.writeAscii(((boolean)value) ? "1" : "0");
    }
    
    @Override
    public void encodeBinary(final Writer encoder, final Object value, final Calendar cal, final Long maxLength) throws IOException {
        encoder.writeByte(((boolean)value) ? 1 : 0);
    }
    
    @Override
    public int getBinaryEncodeType() {
        return DataType.TINYINT.get();
    }
    
    static {
        INSTANCE = new BooleanCodec();
        COMPATIBLE_TYPES = EnumSet.of(DataType.VARCHAR, DataType.VARSTRING, DataType.STRING, DataType.BIGINT, DataType.INTEGER, DataType.MEDIUMINT, DataType.SMALLINT, DataType.YEAR, DataType.TINYINT, DataType.DECIMAL, DataType.OLDDECIMAL, DataType.FLOAT, DataType.DOUBLE, DataType.BIT, DataType.BLOB, DataType.TINYBLOB, DataType.MEDIUMBLOB, DataType.LONGBLOB);
    }
}

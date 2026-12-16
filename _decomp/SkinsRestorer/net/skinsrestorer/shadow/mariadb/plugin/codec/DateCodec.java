// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.plugin.codec;

import java.io.IOException;
import java.text.SimpleDateFormat;
import net.skinsrestorer.shadow.mariadb.client.Context;
import net.skinsrestorer.shadow.mariadb.client.socket.Writer;
import java.sql.SQLDataException;
import java.util.Calendar;
import net.skinsrestorer.shadow.mariadb.client.util.MutableInt;
import net.skinsrestorer.shadow.mariadb.client.ReadableByteBuf;
import net.skinsrestorer.shadow.mariadb.client.ColumnDecoder;
import net.skinsrestorer.shadow.mariadb.client.DataType;
import java.util.EnumSet;
import java.sql.Date;
import net.skinsrestorer.shadow.mariadb.plugin.Codec;

public class DateCodec implements Codec<Date>
{
    public static final DateCodec INSTANCE;
    private static final EnumSet<DataType> COMPATIBLE_TYPES;
    
    @Override
    public String className() {
        return Date.class.getName();
    }
    
    @Override
    public boolean canDecode(final ColumnDecoder column, final Class<?> type) {
        return DateCodec.COMPATIBLE_TYPES.contains(column.getType()) && type.isAssignableFrom(Date.class);
    }
    
    @Override
    public boolean canEncode(final Object value) {
        return value instanceof Date || java.util.Date.class.equals(value.getClass());
    }
    
    @Override
    public Date decodeText(final ReadableByteBuf buf, final MutableInt length, final ColumnDecoder column, final Calendar cal) throws SQLDataException {
        return column.decodeDateText(buf, length, cal);
    }
    
    @Override
    public Date decodeBinary(final ReadableByteBuf buf, final MutableInt length, final ColumnDecoder column, final Calendar cal) throws SQLDataException {
        return column.decodeDateBinary(buf, length, cal);
    }
    
    @Override
    public void encodeText(final Writer encoder, final Context context, final Object val, final Calendar providedCal, final Long maxLen) throws IOException {
        final Calendar cal = (providedCal == null) ? Calendar.getInstance() : providedCal;
        final SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        sdf.setTimeZone(cal.getTimeZone());
        final String dateString = sdf.format(val);
        encoder.writeByte(39);
        encoder.writeAscii(dateString);
        encoder.writeByte(39);
    }
    
    @Override
    public void encodeBinary(final Writer encoder, final Object value, final Calendar providedCal, final Long maxLength) throws IOException {
        if (providedCal == null) {
            final Calendar cal = Calendar.getInstance();
            cal.clear();
            cal.setTimeInMillis(((java.util.Date)value).getTime());
            encoder.writeByte(4);
            encoder.writeShort((short)cal.get(1));
            encoder.writeByte(cal.get(2) + 1 & 0xFF);
            encoder.writeByte(cal.get(5) & 0xFF);
        }
        else {
            synchronized (providedCal) {
                providedCal.clear();
                providedCal.setTimeInMillis(((java.util.Date)value).getTime());
                encoder.writeByte(4);
                encoder.writeShort((short)providedCal.get(1));
                encoder.writeByte(providedCal.get(2) + 1 & 0xFF);
                encoder.writeByte(providedCal.get(5) & 0xFF);
            }
        }
    }
    
    @Override
    public int getBinaryEncodeType() {
        return DataType.DATE.get();
    }
    
    static {
        INSTANCE = new DateCodec();
        COMPATIBLE_TYPES = EnumSet.of(DataType.DATE, DataType.NEWDATE, DataType.DATETIME, DataType.TIMESTAMP, DataType.YEAR, DataType.VARSTRING, DataType.VARCHAR, DataType.STRING, DataType.BLOB, DataType.TINYBLOB, DataType.MEDIUMBLOB, DataType.LONGBLOB);
    }
}

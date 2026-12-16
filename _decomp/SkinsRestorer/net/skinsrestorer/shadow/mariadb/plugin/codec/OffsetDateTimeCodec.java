// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.plugin.codec;

import java.time.ZonedDateTime;
import java.io.IOException;
import net.skinsrestorer.shadow.mariadb.client.Context;
import net.skinsrestorer.shadow.mariadb.client.socket.Writer;
import java.time.LocalDateTime;
import java.sql.SQLDataException;
import java.util.Calendar;
import net.skinsrestorer.shadow.mariadb.client.util.MutableInt;
import net.skinsrestorer.shadow.mariadb.client.ReadableByteBuf;
import net.skinsrestorer.shadow.mariadb.client.ColumnDecoder;
import net.skinsrestorer.shadow.mariadb.client.DataType;
import java.util.EnumSet;
import java.time.OffsetDateTime;
import net.skinsrestorer.shadow.mariadb.plugin.Codec;

public class OffsetDateTimeCodec implements Codec<OffsetDateTime>
{
    public static final OffsetDateTimeCodec INSTANCE;
    private static final EnumSet<DataType> COMPATIBLE_TYPES;
    
    @Override
    public String className() {
        return OffsetDateTime.class.getName();
    }
    
    @Override
    public boolean canDecode(final ColumnDecoder column, final Class<?> type) {
        return OffsetDateTimeCodec.COMPATIBLE_TYPES.contains(column.getType()) && type.isAssignableFrom(OffsetDateTime.class);
    }
    
    @Override
    public boolean canEncode(final Object value) {
        return value instanceof OffsetDateTime;
    }
    
    @Override
    public OffsetDateTime decodeText(final ReadableByteBuf buf, final MutableInt length, final ColumnDecoder column, final Calendar calParam) throws SQLDataException {
        switch (column.getType()) {
            case DATETIME:
            case TIMESTAMP: {
                final LocalDateTime localDateTime = LocalDateTimeCodec.INSTANCE.decodeText(buf, length, column, calParam);
                if (localDateTime == null) {
                    return null;
                }
                final Calendar cal = (calParam == null) ? Calendar.getInstance() : calParam;
                return localDateTime.atZone(cal.getTimeZone().toZoneId()).toOffsetDateTime();
            }
            case STRING:
            case VARCHAR:
            case VARSTRING: {
                final String val = buf.readString(length.get());
                try {
                    return OffsetDateTime.parse(val);
                }
                catch (final Throwable t) {
                    throw new SQLDataException(String.format("value '%s' (%s) cannot be decoded as OffsetDateTime", val, column.getType()));
                }
                break;
            }
        }
        buf.skip(length.get());
        throw new SQLDataException(String.format("value of type %s cannot be decoded as OffsetDateTime", column.getType()));
    }
    
    @Override
    public OffsetDateTime decodeBinary(final ReadableByteBuf buf, final MutableInt length, final ColumnDecoder column, final Calendar calParam) throws SQLDataException {
        switch (column.getType()) {
            case DATETIME:
            case TIMESTAMP: {
                final LocalDateTime localDateTime = LocalDateTimeCodec.INSTANCE.decodeBinary(buf, length, column, calParam);
                if (localDateTime == null) {
                    return null;
                }
                final Calendar cal = (calParam == null) ? Calendar.getInstance() : calParam;
                return localDateTime.atZone(cal.getTimeZone().toZoneId()).toOffsetDateTime();
            }
            case STRING:
            case VARCHAR:
            case VARSTRING: {
                final String val = buf.readString(length.get());
                try {
                    return OffsetDateTime.parse(val);
                }
                catch (final Throwable t) {
                    throw new SQLDataException(String.format("value '%s' (%s) cannot be decoded as OffsetDateTime", val, column.getType()));
                }
                break;
            }
        }
        buf.skip(length.get());
        throw new SQLDataException(String.format("value of type %s cannot be decoded as OffsetDateTime", column.getType()));
    }
    
    @Override
    public void encodeText(final Writer encoder, final Context context, final Object val, final Calendar calParam, final Long maxLen) throws IOException {
        final OffsetDateTime zdt = (OffsetDateTime)val;
        final Calendar cal = (calParam == null) ? Calendar.getInstance() : calParam;
        encoder.writeByte(39);
        encoder.writeAscii(zdt.atZoneSameInstant(cal.getTimeZone().toZoneId()).format((zdt.getNano() != 0) ? LocalDateTimeCodec.TIMESTAMP_FORMAT : LocalDateTimeCodec.TIMESTAMP_FORMAT_NO_FRACTIONAL));
        encoder.writeByte(39);
    }
    
    @Override
    public void encodeBinary(final Writer encoder, final Object value, final Calendar calParam, final Long maxLength) throws IOException {
        final OffsetDateTime zdt = (OffsetDateTime)value;
        final Calendar cal = (calParam == null) ? Calendar.getInstance() : calParam;
        final ZonedDateTime convertedZdt = zdt.atZoneSameInstant(cal.getTimeZone().toZoneId());
        final int nano = convertedZdt.getNano();
        if (nano > 0) {
            encoder.writeByte(11);
            encoder.writeShort((short)convertedZdt.getYear());
            encoder.writeByte(convertedZdt.getMonthValue());
            encoder.writeByte(convertedZdt.getDayOfMonth());
            encoder.writeByte(convertedZdt.getHour());
            encoder.writeByte(convertedZdt.getMinute());
            encoder.writeByte(convertedZdt.getSecond());
            encoder.writeInt(nano / 1000);
        }
        else {
            encoder.writeByte(7);
            encoder.writeShort((short)convertedZdt.getYear());
            encoder.writeByte(convertedZdt.getMonthValue());
            encoder.writeByte(convertedZdt.getDayOfMonth());
            encoder.writeByte(convertedZdt.getHour());
            encoder.writeByte(convertedZdt.getMinute());
            encoder.writeByte(convertedZdt.getSecond());
        }
    }
    
    @Override
    public int getBinaryEncodeType() {
        return DataType.DATETIME.get();
    }
    
    static {
        INSTANCE = new OffsetDateTimeCodec();
        COMPATIBLE_TYPES = EnumSet.of(DataType.DATETIME, DataType.DATE, DataType.YEAR, DataType.TIMESTAMP, DataType.VARSTRING, DataType.VARCHAR, DataType.STRING, DataType.TIME, DataType.BLOB, DataType.TINYBLOB, DataType.MEDIUMBLOB, DataType.LONGBLOB);
    }
}

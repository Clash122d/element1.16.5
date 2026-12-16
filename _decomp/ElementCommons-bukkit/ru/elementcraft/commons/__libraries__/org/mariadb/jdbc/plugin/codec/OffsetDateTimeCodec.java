// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.codec;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.Writer;
import java.time.ZonedDateTime;
import java.sql.SQLDataException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.column.TimestampColumn;
import java.time.LocalDateTime;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Context;
import java.util.Calendar;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.util.MutableInt;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ReadableByteBuf;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ColumnDecoder;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.DataType;
import java.util.EnumSet;
import java.time.OffsetDateTime;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.Codec;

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
    public OffsetDateTime decodeText(final ReadableByteBuf buf, final MutableInt length, final ColumnDecoder column, final Calendar calParam, final Context context) throws SQLDataException {
        switch (column.getType()) {
            case DATETIME:
            case TIMESTAMP: {
                final ZonedDateTime zdt = ZonedDateTimeCodec.INSTANCE.decodeText(buf, length, column, calParam, context);
                if (zdt == null) {
                    return null;
                }
                return zdt.toOffsetDateTime();
            }
            case STRING:
            case VARCHAR:
            case VARSTRING: {
                try {
                    final int[] parts = LocalDateTimeCodec.parseTextTimestamp(buf, length);
                    if (LocalDateTimeCodec.isZeroTimestamp(parts)) {
                        length.set(-1);
                        return null;
                    }
                    return TimestampColumn.localDateTimeToZoneDateTime(LocalDateTime.of(parts[0], parts[1], parts[2], parts[3], parts[4], parts[5]).plusNanos(parts[6]), calParam, context).toOffsetDateTime();
                }
                catch (final Throwable e) {
                    final String val = buf.readString(length.get());
                    try {
                        return OffsetDateTime.parse(val);
                    }
                    catch (final Throwable t) {
                        throw new SQLDataException(String.format("value '%s' (%s) cannot be decoded as OffsetDateTime", val, column.getType()));
                    }
                }
                break;
            }
        }
        buf.skip(length.get());
        throw new SQLDataException(String.format("value of type %s cannot be decoded as OffsetDateTime", column.getType()));
    }
    
    @Override
    public OffsetDateTime decodeBinary(final ReadableByteBuf buf, final MutableInt length, final ColumnDecoder column, final Calendar calParam, final Context context) throws SQLDataException {
        switch (column.getType()) {
            case DATETIME:
            case TIMESTAMP: {
                final ZonedDateTime zdt = ZonedDateTimeCodec.INSTANCE.decodeBinary(buf, length, column, calParam, context);
                if (zdt == null) {
                    return null;
                }
                return zdt.toOffsetDateTime();
            }
            case STRING:
            case VARCHAR:
            case VARSTRING: {
                try {
                    final int[] parts = LocalDateTimeCodec.parseTextTimestamp(buf, length);
                    if (LocalDateTimeCodec.isZeroTimestamp(parts)) {
                        length.set(-1);
                        return null;
                    }
                    return TimestampColumn.localDateTimeToZoneDateTime(LocalDateTime.of(parts[0], parts[1], parts[2], parts[3], parts[4], parts[5]).plusNanos(parts[6]), calParam, context).toOffsetDateTime();
                }
                catch (final Throwable e) {
                    final String val = buf.readString(length.get());
                    try {
                        return OffsetDateTime.parse(val);
                    }
                    catch (final Throwable t) {
                        throw new SQLDataException(String.format("value '%s' (%s) cannot be decoded as OffsetDateTime", val, column.getType()));
                    }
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
        final Calendar cal = (calParam == null) ? context.getDefaultCalendar() : calParam;
        encoder.writeByte(39);
        encoder.writeAscii(zdt.atZoneSameInstant(cal.getTimeZone().toZoneId()).format((zdt.getNano() != 0) ? LocalDateTimeCodec.TIMESTAMP_FORMAT : LocalDateTimeCodec.TIMESTAMP_FORMAT_NO_FRACTIONAL));
        encoder.writeByte(39);
    }
    
    @Override
    public void encodeBinary(final Writer encoder, final Context context, final Object value, final Calendar calParam, final Long maxLength) throws IOException {
        final OffsetDateTime zdt = (OffsetDateTime)value;
        final Calendar cal = (calParam == null) ? context.getDefaultCalendar() : calParam;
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

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.codec;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.Writer;
import java.util.TimeZone;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.column.TimestampColumn;
import java.time.LocalDateTime;
import java.sql.SQLDataException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Context;
import java.util.Calendar;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.util.MutableInt;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ReadableByteBuf;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ColumnDecoder;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.DataType;
import java.util.EnumSet;
import java.time.ZonedDateTime;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.Codec;

public class ZonedDateTimeCodec implements Codec<ZonedDateTime>
{
    public static final ZonedDateTimeCodec INSTANCE;
    private static final EnumSet<DataType> COMPATIBLE_TYPES;
    
    @Override
    public String className() {
        return ZonedDateTime.class.getName();
    }
    
    @Override
    public boolean canDecode(final ColumnDecoder column, final Class<?> type) {
        return ZonedDateTimeCodec.COMPATIBLE_TYPES.contains(column.getType()) && type.isAssignableFrom(ZonedDateTime.class);
    }
    
    @Override
    public boolean canEncode(final Object value) {
        return value instanceof ZonedDateTime;
    }
    
    @Override
    public ZonedDateTime decodeText(final ReadableByteBuf buf, final MutableInt length, final ColumnDecoder column, final Calendar calParam, final Context context) throws SQLDataException {
        Label_0121: {
            switch (column.getType()) {
                case BLOB:
                case TINYBLOB:
                case MEDIUMBLOB:
                case LONGBLOB: {
                    if (column.isBinary()) {
                        buf.skip(length.get());
                        throw new SQLDataException(String.format("Data type %s cannot be decoded as ZoneDateTime", column.getType()));
                    }
                    break Label_0121;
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
                        return TimestampColumn.localDateTimeToZoneDateTime(LocalDateTime.of(parts[0], parts[1], parts[2], parts[3], parts[4], parts[5]).plusNanos(parts[6]), calParam, context);
                    }
                    catch (final Throwable dte) {
                        final String val = buf.readString(length.get());
                        throw new SQLDataException(String.format("value '%s' (%s) cannot be decoded as ZoneDateTime", val, column.getType()));
                    }
                }
                case DATE: {
                    final int[] parts = LocalDateCodec.parseDate(buf, length);
                    if (parts == null) {
                        length.set(-1);
                        return null;
                    }
                    final TimeZone tz = (calParam == null) ? TimeZone.getDefault() : calParam.getTimeZone();
                    return LocalDateTime.of(parts[0], parts[1], parts[2], 0, 0, 0).atZone(tz.toZoneId());
                }
                case DATETIME:
                case TIMESTAMP: {
                    final int[] parts = LocalDateTimeCodec.parseTextTimestamp(buf, length);
                    if (LocalDateTimeCodec.isZeroTimestamp(parts)) {
                        length.set(-1);
                        return null;
                    }
                    final LocalDateTime ldt = LocalDateTime.of(parts[0], parts[1], parts[2], parts[3], parts[4], parts[5]).plusNanos(parts[6]);
                    return TimestampColumn.localDateTimeToZoneDateTime(ldt, calParam, context);
                }
                case TIME: {
                    final int[] parts = LocalTimeCodec.parseTime(buf, length, column);
                    final TimeZone tzTime = (calParam == null) ? TimeZone.getDefault() : calParam.getTimeZone();
                    if (parts[0] == -1) {
                        return LocalDateTime.of(1970, 1, 1, 0, 0).minusHours(parts[1] % 24).minusMinutes(parts[2]).minusSeconds(parts[3]).minusNanos(parts[4]).atZone(tzTime.toZoneId());
                    }
                    return LocalDateTime.of(1970, 1, 1, parts[1] % 24, parts[2], parts[3]).plusNanos(parts[4]).atZone(tzTime.toZoneId());
                }
                case YEAR: {
                    int year = Integer.parseInt(buf.readAscii(length.get()));
                    if (column.getColumnLength() <= 2L) {
                        year += ((year >= 70) ? 1900 : 2000);
                    }
                    final TimeZone tzYear = (calParam == null) ? TimeZone.getDefault() : calParam.getTimeZone();
                    return LocalDateTime.of(year, 1, 1, 0, 0).atZone(tzYear.toZoneId());
                }
                default: {
                    buf.skip(length.get());
                    throw new SQLDataException(String.format("Data type %s cannot be decoded as ZoneDateTime", column.getType()));
                }
            }
        }
    }
    
    @Override
    public ZonedDateTime decodeBinary(final ReadableByteBuf buf, final MutableInt length, final ColumnDecoder column, final Calendar calParam, final Context context) throws SQLDataException {
        int year = 1970;
        int month = 1;
        long dayOfMonth = 1L;
        int hour = 0;
        int minutes = 0;
        int seconds = 0;
        long microseconds = 0L;
        Label_0327: {
            switch (column.getType()) {
                case TIME: {
                    final TimeZone tzTime = (calParam == null) ? TimeZone.getDefault() : calParam.getTimeZone();
                    if (length.get() > 0) {
                        final boolean negate = buf.readByte() == 1;
                        final int day = buf.readInt();
                        hour = buf.readByte();
                        minutes = buf.readByte();
                        seconds = buf.readByte();
                        if (length.get() > 8) {
                            microseconds = buf.readUnsignedInt();
                        }
                        if (negate) {
                            return LocalDateTime.of(1970, 1, 1, 0, 0).minusDays(day).minusHours(hour).minusMinutes(minutes).minusSeconds(seconds).minusNanos(microseconds * 1000L).atZone(tzTime.toZoneId());
                        }
                    }
                    return LocalDateTime.of(year, month, (int)dayOfMonth, hour, minutes, seconds).plusNanos(microseconds * 1000L).atZone(tzTime.toZoneId());
                }
                case BLOB:
                case TINYBLOB:
                case MEDIUMBLOB:
                case LONGBLOB: {
                    if (column.isBinary()) {
                        buf.skip(length.get());
                        throw new SQLDataException(String.format("Data type %s cannot be decoded as ZoneDateTime", column.getType()));
                    }
                    break Label_0327;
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
                        return TimestampColumn.localDateTimeToZoneDateTime(LocalDateTime.of(parts[0], parts[1], parts[2], parts[3], parts[4], parts[5]).plusNanos(parts[6]), calParam, context);
                    }
                    catch (final Throwable dte) {
                        final String val = buf.readString(length.get());
                        throw new SQLDataException(String.format("value '%s' (%s) cannot be decoded as ZoneDateTime", val, column.getType()));
                    }
                }
                case DATE: {
                    if (length.get() == 0) {
                        length.set(-1);
                        return null;
                    }
                    year = buf.readUnsignedShort();
                    month = buf.readByte();
                    dayOfMonth = buf.readByte();
                    if (year == 0 && month == 0 && dayOfMonth == 0L) {
                        length.set(-1);
                        return null;
                    }
                    final TimeZone tz = (calParam == null) ? TimeZone.getDefault() : calParam.getTimeZone();
                    return LocalDateTime.of(year, month, (int)dayOfMonth, 0, 0, 0).atZone(tz.toZoneId());
                }
                case DATETIME:
                case TIMESTAMP: {
                    if (length.get() == 0) {
                        length.set(-1);
                        return null;
                    }
                    year = buf.readUnsignedShort();
                    month = buf.readByte();
                    dayOfMonth = buf.readByte();
                    if (length.get() > 4) {
                        hour = buf.readByte();
                        minutes = buf.readByte();
                        seconds = buf.readByte();
                        if (length.get() > 7) {
                            microseconds = buf.readUnsignedInt();
                        }
                    }
                    if (year == 0 && month == 0 && dayOfMonth == 0L && hour == 0 && minutes == 0 && seconds == 0) {
                        length.set(-1);
                        return null;
                    }
                    final LocalDateTime ldt = LocalDateTime.of(year, month, (int)dayOfMonth, hour, minutes, seconds).plusNanos(microseconds * 1000L);
                    return TimestampColumn.localDateTimeToZoneDateTime(ldt, calParam, context);
                }
                case YEAR: {
                    year = buf.readUnsignedShort();
                    if (column.getColumnLength() <= 2L) {
                        year += ((year >= 70) ? 1900 : 2000);
                    }
                    final TimeZone tzYear = (calParam == null) ? TimeZone.getDefault() : calParam.getTimeZone();
                    return LocalDateTime.of(year, 1, 1, 0, 0).atZone(tzYear.toZoneId());
                }
                default: {
                    buf.skip(length.get());
                    throw new SQLDataException(String.format("Data type %s cannot be decoded as LocalDateTime", column.getType()));
                }
            }
        }
    }
    
    @Override
    public void encodeText(final Writer encoder, final Context context, final Object val, final Calendar calParam, final Long maxLen) throws IOException {
        final ZonedDateTime zdt = (ZonedDateTime)val;
        final Calendar cal = (calParam == null) ? context.getDefaultCalendar() : calParam;
        encoder.writeByte(39);
        encoder.writeAscii(zdt.withZoneSameInstant(cal.getTimeZone().toZoneId()).format((zdt.getNano() != 0) ? LocalDateTimeCodec.TIMESTAMP_FORMAT : LocalDateTimeCodec.TIMESTAMP_FORMAT_NO_FRACTIONAL));
        encoder.writeByte(39);
    }
    
    @Override
    public void encodeBinary(final Writer encoder, final Context context, final Object value, final Calendar calParam, final Long maxLength) throws IOException {
        final ZonedDateTime zdt = (ZonedDateTime)value;
        final Calendar cal = (calParam == null) ? context.getDefaultCalendar() : calParam;
        final ZonedDateTime convertedZdt = zdt.withZoneSameInstant(cal.getTimeZone().toZoneId());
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
        INSTANCE = new ZonedDateTimeCodec();
        COMPATIBLE_TYPES = EnumSet.of(DataType.DATETIME, DataType.DATE, DataType.YEAR, DataType.TIMESTAMP, DataType.VARSTRING, DataType.VARCHAR, DataType.STRING, DataType.TIME, DataType.BLOB, DataType.TINYBLOB, DataType.MEDIUMBLOB, DataType.LONGBLOB);
    }
}

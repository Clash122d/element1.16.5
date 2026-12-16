// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.plugin.codec;

import java.time.format.DateTimeFormatterBuilder;
import java.io.IOException;
import net.skinsrestorer.shadow.mariadb.client.Context;
import net.skinsrestorer.shadow.mariadb.client.socket.Writer;
import java.sql.SQLDataException;
import java.util.Calendar;
import net.skinsrestorer.shadow.mariadb.client.util.MutableInt;
import net.skinsrestorer.shadow.mariadb.client.ReadableByteBuf;
import net.skinsrestorer.shadow.mariadb.client.ColumnDecoder;
import java.time.DateTimeException;
import net.skinsrestorer.shadow.mariadb.client.DataType;
import java.util.EnumSet;
import java.time.format.DateTimeFormatter;
import java.time.LocalDateTime;
import net.skinsrestorer.shadow.mariadb.plugin.Codec;

public class LocalDateTimeCodec implements Codec<LocalDateTime>
{
    public static final LocalDateTimeCodec INSTANCE;
    public static final DateTimeFormatter TIMESTAMP_FORMAT;
    public static final DateTimeFormatter TIMESTAMP_FORMAT_NO_FRACTIONAL;
    public static final DateTimeFormatter MARIADB_LOCAL_DATE_TIME;
    private static final EnumSet<DataType> COMPATIBLE_TYPES;
    
    public static int[] parseTimestamp(final String raw) throws DateTimeException {
        int nanoLen = -1;
        final int[] timestampsPart = { 0, 0, 0, 0, 0, 0, 0 };
        int partIdx = 0;
        for (int idx = 0; idx < raw.length(); ++idx) {
            final char b = raw.charAt(idx);
            if (b == '-' || b == ' ' || b == ':') {
                ++partIdx;
            }
            else if (b == '.') {
                ++partIdx;
                nanoLen = 0;
            }
            else {
                if (nanoLen >= 0) {
                    ++nanoLen;
                }
                timestampsPart[partIdx] = timestampsPart[partIdx] * 10 + b - 48;
            }
        }
        if (partIdx < 2) {
            throw new DateTimeException("Wrong timestamp format");
        }
        if (timestampsPart[0] == 0 && timestampsPart[1] == 0 && timestampsPart[2] == 0) {
            if (timestampsPart[3] == 0 && timestampsPart[4] == 0 && timestampsPart[5] == 0 && timestampsPart[6] == 0) {
                return null;
            }
            timestampsPart[2] = (timestampsPart[1] = 1);
        }
        if (nanoLen >= 0) {
            for (int begin = 0; begin < 6 - nanoLen; ++begin) {
                timestampsPart[6] *= 10;
            }
            timestampsPart[6] *= 1000;
        }
        return timestampsPart;
    }
    
    @Override
    public String className() {
        return LocalDateTime.class.getName();
    }
    
    @Override
    public boolean canDecode(final ColumnDecoder column, final Class<?> type) {
        return LocalDateTimeCodec.COMPATIBLE_TYPES.contains(column.getType()) && type.isAssignableFrom(LocalDateTime.class);
    }
    
    @Override
    public boolean canEncode(final Object value) {
        return value instanceof LocalDateTime;
    }
    
    @Override
    public LocalDateTime decodeText(final ReadableByteBuf buf, final MutableInt length, final ColumnDecoder column, final Calendar cal) throws SQLDataException {
        switch (column.getType()) {
            case BLOB:
            case TINYBLOB:
            case MEDIUMBLOB:
            case LONGBLOB: {
                if (column.isBinary()) {
                    buf.skip(length.get());
                    throw new SQLDataException(String.format("Data type %s cannot be decoded as LocalDateTime", column.getType()));
                }
            }
            case STRING:
            case VARCHAR:
            case VARSTRING: {
                final String val = buf.readString(length.get());
                try {
                    final int[] parts = parseTimestamp(val);
                    if (parts == null) {
                        length.set(-1);
                        return null;
                    }
                    return LocalDateTime.of(parts[0], parts[1], parts[2], parts[3], parts[4], parts[5]).plusNanos(parts[6]);
                }
                catch (final DateTimeException dte) {
                    throw new SQLDataException(String.format("value '%s' (%s) cannot be decoded as LocalDateTime", val, column.getType()));
                }
            }
            case DATE: {
                final int[] parts = LocalDateCodec.parseDate(buf, length);
                if (parts == null) {
                    length.set(-1);
                    return null;
                }
                return LocalDateTime.of(parts[0], parts[1], parts[2], 0, 0, 0);
            }
            case DATETIME:
            case TIMESTAMP: {
                final int[] parts = parseTimestamp(buf.readAscii(length.get()));
                if (parts == null) {
                    length.set(-1);
                    return null;
                }
                return LocalDateTime.of(parts[0], parts[1], parts[2], parts[3], parts[4], parts[5]).plusNanos(parts[6]);
            }
            case TIME: {
                final int[] parts = LocalTimeCodec.parseTime(buf, length, column);
                if (parts[0] == -1) {
                    return LocalDateTime.of(1970, 1, 1, 0, 0).minusHours(parts[1] % 24).minusMinutes(parts[2]).minusSeconds(parts[3]).minusNanos(parts[4]);
                }
                return LocalDateTime.of(1970, 1, 1, parts[1] % 24, parts[2], parts[3]).plusNanos(parts[4]);
            }
            case YEAR: {
                int year = Integer.parseInt(buf.readAscii(length.get()));
                if (column.getColumnLength() <= 2L) {
                    year += ((year >= 70) ? 1900 : 2000);
                }
                return LocalDateTime.of(year, 1, 1, 0, 0);
            }
            default: {
                buf.skip(length.get());
                throw new SQLDataException(String.format("Data type %s cannot be decoded as LocalDateTime", column.getType()));
            }
        }
    }
    
    @Override
    public LocalDateTime decodeBinary(final ReadableByteBuf buf, final MutableInt length, final ColumnDecoder column, final Calendar cal) throws SQLDataException {
        int year = 1970;
        int month = 1;
        long dayOfMonth = 1L;
        int hour = 0;
        int minutes = 0;
        int seconds = 0;
        long microseconds = 0L;
        switch (column.getType()) {
            case TIME: {
                if (length.get() <= 0) {
                    break;
                }
                final boolean negate = buf.readByte() == 1;
                final int day = buf.readInt();
                hour = buf.readByte();
                minutes = buf.readByte();
                seconds = buf.readByte();
                if (length.get() > 8) {
                    microseconds = buf.readUnsignedInt();
                }
                if (negate) {
                    return LocalDateTime.of(1970, 1, 1, 0, 0).minusDays(day).minusHours(hour).minusMinutes(minutes).minusSeconds(seconds).minusNanos(microseconds * 1000L);
                }
                break;
            }
            case BLOB:
            case TINYBLOB:
            case MEDIUMBLOB:
            case LONGBLOB: {
                if (column.isBinary()) {
                    buf.skip(length.get());
                    throw new SQLDataException(String.format("Data type %s cannot be decoded as LocalDateTime", column.getType()));
                }
            }
            case STRING:
            case VARCHAR:
            case VARSTRING: {
                final String val = buf.readString(length.get());
                try {
                    final int[] parts = parseTimestamp(val);
                    if (parts == null) {
                        length.set(-1);
                        return null;
                    }
                    return LocalDateTime.of(parts[0], parts[1], parts[2], parts[3], parts[4], parts[5]).plusNanos(parts[6]);
                }
                catch (final DateTimeException dte) {
                    throw new SQLDataException(String.format("value '%s' (%s) cannot be decoded as LocalDateTime", val, column.getType()));
                }
            }
            case DATE:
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
                break;
            }
            case YEAR: {
                year = buf.readUnsignedShort();
                if (column.getColumnLength() <= 2L) {
                    year += ((year >= 70) ? 1900 : 2000);
                    break;
                }
                break;
            }
            default: {
                buf.skip(length.get());
                throw new SQLDataException(String.format("Data type %s cannot be decoded as LocalDateTime", column.getType()));
            }
        }
        return LocalDateTime.of(year, month, (int)dayOfMonth, hour, minutes, seconds).plusNanos(microseconds * 1000L);
    }
    
    @Override
    public void encodeText(final Writer encoder, final Context context, final Object value, final Calendar cal, final Long maxLen) throws IOException {
        final LocalDateTime val = (LocalDateTime)value;
        encoder.writeByte(39);
        encoder.writeAscii(val.format((val.getNano() != 0) ? LocalDateTimeCodec.TIMESTAMP_FORMAT : LocalDateTimeCodec.TIMESTAMP_FORMAT_NO_FRACTIONAL));
        encoder.writeByte(39);
    }
    
    @Override
    public void encodeBinary(final Writer encoder, final Object value, final Calendar cal, final Long maxLength) throws IOException {
        final LocalDateTime val = (LocalDateTime)value;
        final int nano = val.getNano();
        if (nano > 0) {
            encoder.writeByte(11);
            encoder.writeShort((short)val.getYear());
            encoder.writeByte(val.getMonthValue());
            encoder.writeByte(val.getDayOfMonth());
            encoder.writeByte(val.getHour());
            encoder.writeByte(val.getMinute());
            encoder.writeByte(val.getSecond());
            encoder.writeInt(nano / 1000);
        }
        else {
            encoder.writeByte(7);
            encoder.writeShort((short)val.getYear());
            encoder.writeByte(val.getMonthValue());
            encoder.writeByte(val.getDayOfMonth());
            encoder.writeByte(val.getHour());
            encoder.writeByte(val.getMinute());
            encoder.writeByte(val.getSecond());
        }
    }
    
    @Override
    public int getBinaryEncodeType() {
        return DataType.DATETIME.get();
    }
    
    static {
        INSTANCE = new LocalDateTimeCodec();
        TIMESTAMP_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSSSSS");
        TIMESTAMP_FORMAT_NO_FRACTIONAL = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        COMPATIBLE_TYPES = EnumSet.of(DataType.DATETIME, DataType.TIMESTAMP, DataType.VARSTRING, DataType.VARCHAR, DataType.STRING, DataType.TIME, DataType.YEAR, DataType.DATE, DataType.BLOB, DataType.TINYBLOB, DataType.MEDIUMBLOB, DataType.LONGBLOB);
        MARIADB_LOCAL_DATE_TIME = new DateTimeFormatterBuilder().parseCaseInsensitive().append(DateTimeFormatter.ISO_LOCAL_DATE).appendLiteral(' ').append(DateTimeFormatter.ISO_LOCAL_TIME).toFormatter();
    }
}

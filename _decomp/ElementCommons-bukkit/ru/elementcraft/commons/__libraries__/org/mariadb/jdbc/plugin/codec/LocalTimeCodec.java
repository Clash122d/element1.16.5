// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.codec;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.Writer;
import java.time.ZoneId;
import java.time.format.DateTimeParseException;
import java.time.LocalDateTime;
import java.util.TimeZone;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Context;
import java.util.Calendar;
import java.sql.SQLDataException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ColumnDecoder;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.util.MutableInt;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ReadableByteBuf;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.DataType;
import java.util.EnumSet;
import java.time.LocalTime;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.Codec;

public class LocalTimeCodec implements Codec<LocalTime>
{
    public static final LocalTimeCodec INSTANCE;
    private static final EnumSet<DataType> COMPATIBLE_TYPES;
    
    public static int[] parseTime(final ReadableByteBuf buf, final MutableInt length, final ColumnDecoder column) throws SQLDataException {
        final int initialPos = buf.pos();
        final int[] parts = new int[5];
        parts[0] = 1;
        int idx = 1;
        int partLength = 0;
        int i = 0;
        if (length.get() > 0 && buf.getByte() == 45) {
            buf.skip();
            ++i;
            parts[0] = -1;
        }
        while (i < length.get()) {
            final byte b = buf.readByte();
            if (b == 58 || b == 46) {
                ++idx;
                partLength = 0;
            }
            else {
                if (b < 48 || b > 57) {
                    buf.pos(initialPos);
                    final String val = buf.readString(length.get());
                    throw new SQLDataException(String.format("%s value '%s' cannot be decoded as Time", column.getType(), val));
                }
                ++partLength;
                parts[idx] = parts[idx] * 10 + (b - 48);
            }
            ++i;
        }
        if (idx < 2) {
            buf.pos(initialPos);
            final String val = buf.readString(length.get());
            throw new SQLDataException(String.format("%s value '%s' cannot be decoded as Time", column.getType(), val));
        }
        if (idx == 4) {
            for (i = 0; i < 9 - partLength; ++i) {
                parts[4] *= 10;
            }
        }
        return parts;
    }
    
    @Override
    public String className() {
        return LocalTime.class.getName();
    }
    
    @Override
    public boolean canDecode(final ColumnDecoder column, final Class<?> type) {
        return LocalTimeCodec.COMPATIBLE_TYPES.contains(column.getType()) && type.isAssignableFrom(LocalTime.class);
    }
    
    @Override
    public boolean canEncode(final Object value) {
        return value instanceof LocalTime;
    }
    
    @Override
    public LocalTime decodeText(final ReadableByteBuf buf, final MutableInt length, final ColumnDecoder column, final Calendar cal, final Context context) throws SQLDataException {
        switch (column.getType()) {
            case TIMESTAMP:
            case DATETIME: {
                final int[] parts = LocalDateTimeCodec.parseTextTimestamp(buf, length);
                if (LocalDateTimeCodec.isZeroTimestamp(parts)) {
                    length.set(-1);
                    return null;
                }
                return LocalTime.of(parts[3], parts[4], parts[5], parts[6]);
            }
            case TIME: {
                final int[] parts = parseTime(buf, length, column);
                parts[1] %= 24;
                if (parts[0] == -1) {
                    final long seconds = 86400L - (parts[1] * 3600 + parts[2] * 60L + parts[3]);
                    return LocalTime.ofNanoOfDay(seconds * 1000000000L - parts[4]);
                }
                return LocalTime.of(parts[1] % 24, parts[2], parts[3], parts[4]);
            }
            case BLOB:
            case TINYBLOB:
            case MEDIUMBLOB:
            case LONGBLOB: {
                if (column.isBinary()) {
                    buf.skip(length.get());
                    throw new SQLDataException(String.format("Data type %s cannot be decoded as LocalTime", column.getType()));
                }
            }
            case VARSTRING:
            case VARCHAR:
            case STRING: {
                final String val = buf.readString(length.get());
                try {
                    if (val.contains(" ")) {
                        final ZoneId tz = (cal != null) ? cal.getTimeZone().toZoneId() : TimeZone.getDefault().toZoneId();
                        return LocalDateTime.parse(val, LocalDateTimeCodec.MARIADB_LOCAL_DATE_TIME.withZone(tz)).toLocalTime();
                    }
                    return LocalTime.parse(val);
                }
                catch (final DateTimeParseException e) {
                    throw new SQLDataException(String.format("value '%s' (%s) cannot be decoded as LocalTime", val, column.getType()));
                }
                break;
            }
        }
        buf.skip(length.get());
        throw new SQLDataException(String.format("Data type %s cannot be decoded as LocalTime", column.getType()));
    }
    
    @Override
    public LocalTime decodeBinary(final ReadableByteBuf buf, final MutableInt length, final ColumnDecoder column, final Calendar cal, final Context context) throws SQLDataException {
        int hour = 0;
        int minutes = 0;
        int seconds = 0;
        long microseconds = 0L;
        switch (column.getType()) {
            case TIMESTAMP:
            case DATETIME: {
                if (length.get() == 0) {
                    length.set(-1);
                    return null;
                }
                final int year = buf.readUnsignedShort();
                final int month = buf.readByte();
                final int dayOfMonth = buf.readByte();
                if (length.get() > 4) {
                    hour = buf.readByte();
                    minutes = buf.readByte();
                    seconds = buf.readByte();
                    if (length.get() > 7) {
                        microseconds = buf.readInt();
                    }
                }
                if (year == 0 && month == 0 && dayOfMonth == 0 && hour == 0 && minutes == 0 && seconds == 0) {
                    length.set(-1);
                    return null;
                }
                return LocalTime.of(hour, minutes, seconds).plusNanos(microseconds * 1000L);
            }
            case TIME: {
                if (length.get() > 0) {
                    final boolean negate = buf.readByte() == 1;
                    if (length.get() > 4) {
                        buf.skip(4);
                        if (length.get() > 7) {
                            hour = buf.readByte();
                            minutes = buf.readByte();
                            seconds = buf.readByte();
                            if (length.get() > 8) {
                                microseconds = buf.readInt();
                            }
                        }
                    }
                    if (negate) {
                        final long nanos = 86400 - (hour * 3600 + minutes * 60 + seconds);
                        return LocalTime.ofNanoOfDay(nanos * 1000000000L - microseconds * 1000L);
                    }
                }
                return LocalTime.of(hour % 24, minutes, seconds, (int)microseconds * 1000);
            }
            case BLOB:
            case TINYBLOB:
            case MEDIUMBLOB:
            case LONGBLOB: {
                if (column.isBinary()) {
                    buf.skip(length.get());
                    throw new SQLDataException(String.format("Data type %s cannot be decoded as LocalTime", column.getType()));
                }
            }
            case VARSTRING:
            case VARCHAR:
            case STRING: {
                final String val = buf.readString(length.get());
                try {
                    if (val.contains(" ")) {
                        final ZoneId tz = (cal != null) ? cal.getTimeZone().toZoneId() : TimeZone.getDefault().toZoneId();
                        return LocalDateTime.parse(val, LocalDateTimeCodec.MARIADB_LOCAL_DATE_TIME.withZone(tz)).toLocalTime();
                    }
                    return LocalTime.parse(val);
                }
                catch (final DateTimeParseException e) {
                    throw new SQLDataException(String.format("value '%s' (%s) cannot be decoded as LocalTime", val, column.getType()));
                }
                break;
            }
        }
        buf.skip(length.get());
        throw new SQLDataException(String.format("Data type %s cannot be decoded as LocalTime", column.getType()));
    }
    
    @Override
    public void encodeText(final Writer encoder, final Context context, final Object value, final Calendar cal, final Long maxLen) throws IOException {
        final LocalTime val = (LocalTime)value;
        final StringBuilder dateString = new StringBuilder(15);
        dateString.append((val.getHour() < 10) ? "0" : "").append(val.getHour()).append((val.getMinute() < 10) ? ":0" : ":").append(val.getMinute()).append((val.getSecond() < 10) ? ":0" : ":").append(val.getSecond());
        final int microseconds = val.getNano() / 1000;
        if (microseconds > 0) {
            dateString.append(".");
            if (microseconds % 1000 == 0) {
                dateString.append(Integer.toString(microseconds / 1000 + 1000).substring(1));
            }
            else {
                dateString.append(Integer.toString(microseconds + 1000000).substring(1));
            }
        }
        encoder.writeByte(39);
        encoder.writeAscii(dateString.toString());
        encoder.writeByte(39);
    }
    
    @Override
    public void encodeBinary(final Writer encoder, final Context context, final Object value, final Calendar cal, final Long maxLength) throws IOException {
        final LocalTime val = (LocalTime)value;
        final int nano = val.getNano();
        if (nano > 0) {
            encoder.writeByte(12);
            encoder.writeByte(0);
            encoder.writeInt(0);
            encoder.writeByte((byte)val.getHour());
            encoder.writeByte((byte)val.getMinute());
            encoder.writeByte((byte)val.getSecond());
            encoder.writeInt(nano / 1000);
        }
        else {
            encoder.writeByte(8);
            encoder.writeByte(0);
            encoder.writeInt(0);
            encoder.writeByte((byte)val.getHour());
            encoder.writeByte((byte)val.getMinute());
            encoder.writeByte((byte)val.getSecond());
        }
    }
    
    @Override
    public int getBinaryEncodeType() {
        return DataType.TIME.get();
    }
    
    static {
        INSTANCE = new LocalTimeCodec();
        COMPATIBLE_TYPES = EnumSet.of(DataType.TIME, new DataType[] { DataType.DATETIME, DataType.TIMESTAMP, DataType.VARSTRING, DataType.VARCHAR, DataType.STRING, DataType.BLOB, DataType.TINYBLOB, DataType.MEDIUMBLOB, DataType.LONGBLOB });
    }
}

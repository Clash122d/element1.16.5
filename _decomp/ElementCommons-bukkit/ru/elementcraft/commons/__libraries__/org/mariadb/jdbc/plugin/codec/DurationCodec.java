// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.codec;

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
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.Codec;

public class DurationCodec implements Codec<Duration>
{
    public static final DurationCodec INSTANCE;
    private static final EnumSet<DataType> COMPATIBLE_TYPES;
    
    @Override
    public String className() {
        return Duration.class.getName();
    }
    
    @Override
    public boolean canDecode(final ColumnDecoder column, final Class<?> type) {
        return DurationCodec.COMPATIBLE_TYPES.contains(column.getType()) && type.isAssignableFrom(Duration.class);
    }
    
    @Override
    public boolean canEncode(final Object value) {
        return value instanceof Duration;
    }
    
    @Override
    public Duration decodeText(final ReadableByteBuf buf, final MutableInt length, final ColumnDecoder column, final Calendar cal, final Context context) throws SQLDataException {
        switch (column.getType()) {
            case TIMESTAMP:
            case DATETIME: {
                final int[] parts = LocalDateTimeCodec.parseTextTimestamp(buf, length);
                if (LocalDateTimeCodec.isZeroTimestamp(parts)) {
                    length.set(-1);
                    return null;
                }
                return Duration.ZERO.plusDays(parts[2] - 1).plusHours(parts[3]).plusMinutes(parts[4]).plusSeconds(parts[5]).plusNanos(parts[6]);
            }
            case BLOB:
            case TINYBLOB:
            case MEDIUMBLOB:
            case LONGBLOB: {
                if (column.isBinary()) {
                    buf.skip(length.get());
                    throw new SQLDataException(String.format("Data type %s cannot be decoded as Duration", column.getType()));
                }
            }
            case TIME:
            case VARCHAR:
            case VARSTRING:
            case STRING: {
                final int[] parts = LocalTimeCodec.parseTime(buf, length, column);
                final Duration d = Duration.ZERO.plusHours(parts[1]).plusMinutes(parts[2]).plusSeconds(parts[3]).plusNanos(parts[4]);
                if (parts[0] == -1) {
                    return d.negated();
                }
                return d;
            }
            default: {
                buf.skip(length.get());
                throw new SQLDataException(String.format("Data type %s cannot be decoded as Duration", column.getType()));
            }
        }
    }
    
    @Override
    public Duration decodeBinary(final ReadableByteBuf buf, final MutableInt length, final ColumnDecoder column, final Calendar cal, final Context context) throws SQLDataException {
        long days = 0L;
        int hours = 0;
        int minutes = 0;
        int seconds = 0;
        long microseconds = 0L;
        switch (column.getType()) {
            case TIME: {
                boolean negate = false;
                if (length.get() > 0) {
                    negate = (buf.readUnsignedByte() == 1);
                    if (length.get() > 4) {
                        days = buf.readUnsignedInt();
                        if (length.get() > 7) {
                            hours = buf.readByte();
                            minutes = buf.readByte();
                            seconds = buf.readByte();
                            if (length.get() > 8) {
                                microseconds = buf.readInt();
                            }
                        }
                    }
                }
                final Duration duration = Duration.ZERO.plusDays(days).plusHours(hours).plusMinutes(minutes).plusSeconds(seconds).plusNanos(microseconds * 1000L);
                if (negate) {
                    return duration.negated();
                }
                return duration;
            }
            case TIMESTAMP:
            case DATETIME: {
                if (length.get() == 0) {
                    length.set(-1);
                    return null;
                }
                final int year = buf.readUnsignedShort();
                final int month = buf.readByte();
                days = buf.readByte();
                if (length.get() > 4) {
                    hours = buf.readByte();
                    minutes = buf.readByte();
                    seconds = buf.readByte();
                    if (length.get() > 7) {
                        microseconds = buf.readUnsignedInt();
                    }
                }
                if (year == 0 && month == 0 && days == 0L && hours == 0 && minutes == 0 && seconds == 0) {
                    length.set(-1);
                    return null;
                }
                return Duration.ZERO.plusDays(days - 1L).plusHours(hours).plusMinutes(minutes).plusSeconds(seconds).plusNanos(microseconds * 1000L);
            }
            case VARCHAR:
            case VARSTRING:
            case STRING: {
                final int[] parts = LocalTimeCodec.parseTime(buf, length, column);
                final Duration d = Duration.ZERO.plusHours(parts[1]).plusMinutes(parts[2]).plusSeconds(parts[3]).plusNanos(parts[4]);
                if (parts[0] == -1) {
                    return d.negated();
                }
                return d;
            }
            default: {
                buf.skip(length.get());
                throw new SQLDataException(String.format("Data type %s cannot be decoded as Duration", column.getType()));
            }
        }
    }
    
    @Override
    public void encodeText(final Writer encoder, final Context context, final Object val, final Calendar cal, final Long maxLen) throws IOException {
        final long s = ((Duration)val).getSeconds();
        final long microSecond = ((Duration)val).getNano() / 1000;
        encoder.writeByte(39);
        if (microSecond != 0L) {
            encoder.writeAscii(String.format("%d:%02d:%02d.%06d", s / 3600L, s % 3600L / 60L, s % 60L, microSecond));
        }
        else {
            encoder.writeAscii(String.format("%d:%02d:%02d", s / 3600L, s % 3600L / 60L, s % 60L));
        }
        encoder.writeByte(39);
    }
    
    @Override
    public void encodeBinary(final Writer encoder, final Context context, final Object val, final Calendar cal, final Long maxLength) throws IOException {
        final int nano = ((Duration)val).getNano();
        if (nano > 0) {
            encoder.writeByte(12);
            this.encodeDuration(encoder, (Duration)val);
            encoder.writeInt(nano / 1000);
        }
        else {
            encoder.writeByte(8);
            this.encodeDuration(encoder, (Duration)val);
        }
    }
    
    private void encodeDuration(final Writer encoder, final Duration value) throws IOException {
        encoder.writeByte((byte)(byte)(value.isNegative() ? 1 : 0));
        encoder.writeInt((int)value.toDays());
        encoder.writeByte((byte)(value.toHours() - 24L * value.toDays()));
        encoder.writeByte((byte)(value.toMinutes() - 60L * value.toHours()));
        encoder.writeByte((byte)(value.getSeconds() - 60L * value.toMinutes()));
    }
    
    @Override
    public int getBinaryEncodeType() {
        return DataType.TIME.get();
    }
    
    static {
        INSTANCE = new DurationCodec();
        COMPATIBLE_TYPES = EnumSet.of(DataType.TIME, new DataType[] { DataType.DATETIME, DataType.TIMESTAMP, DataType.VARSTRING, DataType.VARCHAR, DataType.STRING, DataType.BLOB, DataType.TINYBLOB, DataType.MEDIUMBLOB, DataType.LONGBLOB });
    }
}

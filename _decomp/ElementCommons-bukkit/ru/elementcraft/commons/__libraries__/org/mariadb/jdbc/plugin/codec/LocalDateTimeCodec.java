// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.codec;

import java.time.format.DateTimeFormatterBuilder;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.Writer;
import java.sql.SQLDataException;
import java.time.ZonedDateTime;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Context;
import java.util.Calendar;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ColumnDecoder;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.util.MutableInt;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ReadableByteBuf;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.DataType;
import java.util.EnumSet;
import java.time.format.DateTimeFormatter;
import java.time.LocalDateTime;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.Codec;

public class LocalDateTimeCodec implements Codec<LocalDateTime>
{
    public static final LocalDateTimeCodec INSTANCE;
    public static final DateTimeFormatter TIMESTAMP_FORMAT;
    public static final DateTimeFormatter TIMESTAMP_FORMAT_NO_FRACTIONAL;
    public static final DateTimeFormatter MARIADB_LOCAL_DATE_TIME;
    private static final EnumSet<DataType> COMPATIBLE_TYPES;
    
    public static int[] parseTextTimestamp(final ReadableByteBuf buf, final MutableInt length) {
        final int pos = buf.pos();
        int nanoBegin = -1;
        final int[] parts = new int[7];
        int partIdx = 0;
        for (int begin = 0; begin < length.get(); ++begin) {
            final byte b = buf.readByte();
            if (isDelimiter(b)) {
                ++partIdx;
                if (b == 46) {
                    nanoBegin = begin;
                }
            }
            else {
                if (!isDigit(b)) {
                    buf.pos(pos);
                    throw new IllegalArgumentException("Invalid character in timestamp");
                }
                parts[partIdx] = parts[partIdx] * 10 + (b - 48);
            }
        }
        if (nanoBegin > 0) {
            adjustNanoPrecision(parts, length.get() - nanoBegin - 1);
        }
        if (partIdx < 2) {
            buf.pos(pos);
            throw new IllegalArgumentException("Wrong timestamp format");
        }
        return parts;
    }
    
    private static boolean isDelimiter(final byte b) {
        return b == 45 || b == 32 || b == 58 || b == 46;
    }
    
    private static boolean isDigit(final byte b) {
        return b >= 48 && b <= 57;
    }
    
    private static void adjustNanoPrecision(final int[] parts, final int nanoLength) {
        for (int i = 0; i < 9 - nanoLength; ++i) {
            final int n = 6;
            parts[n] *= 10;
        }
    }
    
    public static boolean isZeroTimestamp(final int[] parts) {
        for (final int part : parts) {
            if (part != 0) {
                return false;
            }
        }
        return true;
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
    public LocalDateTime decodeText(final ReadableByteBuf buf, final MutableInt length, final ColumnDecoder column, final Calendar cal, final Context context) throws SQLDataException {
        final ZonedDateTime zdt = ZonedDateTimeCodec.INSTANCE.decodeText(buf, length, column, cal, context);
        if (zdt == null) {
            return null;
        }
        return zdt.toLocalDateTime();
    }
    
    @Override
    public LocalDateTime decodeBinary(final ReadableByteBuf buf, final MutableInt length, final ColumnDecoder column, final Calendar cal, final Context context) throws SQLDataException {
        final ZonedDateTime zdt = ZonedDateTimeCodec.INSTANCE.decodeBinary(buf, length, column, cal, context);
        if (zdt == null) {
            return null;
        }
        return zdt.toLocalDateTime();
    }
    
    @Override
    public void encodeText(final Writer encoder, final Context context, final Object value, final Calendar cal, final Long maxLen) throws IOException {
        final LocalDateTime val = (LocalDateTime)value;
        encoder.writeByte(39);
        encoder.writeAscii(val.format((val.getNano() != 0) ? LocalDateTimeCodec.TIMESTAMP_FORMAT : LocalDateTimeCodec.TIMESTAMP_FORMAT_NO_FRACTIONAL));
        encoder.writeByte(39);
    }
    
    @Override
    public void encodeBinary(final Writer encoder, final Context context, final Object value, final Calendar cal, final Long maxLength) throws IOException {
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

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.codec;

import java.io.IOException;
import java.time.ZonedDateTime;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.Writer;
import java.sql.SQLDataException;
import java.time.LocalDateTime;
import java.time.ZoneId;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Context;
import java.util.Calendar;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.util.MutableInt;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ReadableByteBuf;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ColumnDecoder;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.DataType;
import java.util.EnumSet;
import java.time.Instant;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.Codec;

public class InstantCodec implements Codec<Instant>
{
    public static final InstantCodec INSTANCE;
    private static final EnumSet<DataType> COMPATIBLE_TYPES;
    
    @Override
    public String className() {
        return Instant.class.getName();
    }
    
    @Override
    public boolean canDecode(final ColumnDecoder column, final Class<?> type) {
        return InstantCodec.COMPATIBLE_TYPES.contains(column.getType()) && type.isAssignableFrom(Instant.class);
    }
    
    @Override
    public boolean canEncode(final Object value) {
        return value instanceof Instant;
    }
    
    @Override
    public Instant decodeText(final ReadableByteBuf buf, final MutableInt length, final ColumnDecoder column, final Calendar calParam, final Context context) throws SQLDataException {
        final LocalDateTime localDateTime = LocalDateTimeCodec.INSTANCE.decodeText(buf, length, column, calParam, context);
        if (localDateTime == null) {
            return null;
        }
        return localDateTime.atZone(ZoneId.systemDefault()).toInstant();
    }
    
    @Override
    public Instant decodeBinary(final ReadableByteBuf buf, final MutableInt length, final ColumnDecoder column, final Calendar calParam, final Context context) throws SQLDataException {
        final LocalDateTime localDateTime = LocalDateTimeCodec.INSTANCE.decodeBinary(buf, length, column, calParam, context);
        if (localDateTime == null) {
            return null;
        }
        return localDateTime.atZone(ZoneId.systemDefault()).toInstant();
    }
    
    @Override
    public void encodeText(final Writer encoder, final Context context, final Object val, final Calendar calParam, final Long maxLen) throws IOException {
        final Instant instant = (Instant)val;
        encoder.writeByte(39);
        if (calParam == null && "UTC".equals(ZoneId.systemDefault().getId())) {
            encoder.writeAscii(instant.toString().replace('T', ' '));
            encoder.pos(encoder.pos() - 1);
        }
        else {
            ZonedDateTime zonedDateTime = ZonedDateTime.ofInstant(instant, ZoneId.systemDefault());
            if (calParam != null) {
                zonedDateTime = zonedDateTime.withZoneSameInstant(calParam.getTimeZone().toZoneId());
            }
            encoder.writeAscii(zonedDateTime.format((instant.getNano() != 0) ? LocalDateTimeCodec.TIMESTAMP_FORMAT : LocalDateTimeCodec.TIMESTAMP_FORMAT_NO_FRACTIONAL));
        }
        encoder.writeByte(39);
    }
    
    @Override
    public void encodeBinary(final Writer encoder, final Context context, final Object value, final Calendar calParam, final Long maxLength) throws IOException {
        final Instant instant = (Instant)value;
        ZonedDateTime zonedDateTime = ZonedDateTime.ofInstant(instant, ZoneId.systemDefault());
        if (calParam != null) {
            zonedDateTime = zonedDateTime.withZoneSameInstant(calParam.getTimeZone().toZoneId());
        }
        final int nano = zonedDateTime.getNano();
        if (nano > 0) {
            encoder.writeByte(11);
            encoder.writeShort((short)zonedDateTime.getYear());
            encoder.writeByte(zonedDateTime.getMonth().getValue());
            encoder.writeByte(zonedDateTime.getDayOfMonth());
            encoder.writeByte(zonedDateTime.getHour());
            encoder.writeByte(zonedDateTime.getMinute());
            encoder.writeByte(zonedDateTime.getSecond());
            encoder.writeInt(nano / 1000);
        }
        else {
            encoder.writeByte(7);
            encoder.writeShort((short)zonedDateTime.getYear());
            encoder.writeByte(zonedDateTime.getMonthValue());
            encoder.writeByte(zonedDateTime.getDayOfMonth());
            encoder.writeByte(zonedDateTime.getHour());
            encoder.writeByte(zonedDateTime.getMinute());
            encoder.writeByte(zonedDateTime.getSecond());
        }
    }
    
    @Override
    public int getBinaryEncodeType() {
        return DataType.DATETIME.get();
    }
    
    static {
        INSTANCE = new InstantCodec();
        COMPATIBLE_TYPES = EnumSet.of(DataType.DATETIME, DataType.DATE, DataType.YEAR, DataType.TIMESTAMP, DataType.VARSTRING, DataType.VARCHAR, DataType.STRING, DataType.TIME, DataType.BLOB, DataType.TINYBLOB, DataType.MEDIUMBLOB, DataType.LONGBLOB);
    }
}

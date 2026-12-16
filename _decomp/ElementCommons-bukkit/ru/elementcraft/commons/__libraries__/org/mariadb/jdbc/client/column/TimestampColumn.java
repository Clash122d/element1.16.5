// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.column;

import java.util.TimeZone;
import java.time.ZonedDateTime;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.codec.LocalDateTimeCodec;
import java.sql.Time;
import java.sql.Date;
import java.time.LocalDateTime;
import java.util.Locale;
import java.time.temporal.TemporalAccessor;
import java.sql.SQLDataException;
import java.util.Calendar;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Context;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.util.MutableInt;
import java.sql.Timestamp;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.Configuration;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.DataType;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ReadableByteBuf;
import java.time.format.DateTimeFormatter;
import java.text.SimpleDateFormat;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ColumnDecoder;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.server.ColumnDefinitionPacket;

public class TimestampColumn extends ColumnDefinitionPacket implements ColumnDecoder
{
    private static final SimpleDateFormat sdf;
    private static final DateTimeFormatter dateTimeFormatter;
    
    public TimestampColumn(final ReadableByteBuf buf, final int charset, final long length, final DataType dataType, final byte decimals, final int flags, final int[] stringPos, final String extTypeName, final String extTypeFormat) {
        super(buf, charset, length, dataType, decimals, flags, stringPos, extTypeName, extTypeFormat, false);
    }
    
    protected TimestampColumn(final TimestampColumn prev) {
        super(prev, true);
    }
    
    @Override
    public TimestampColumn useAliasAsName() {
        return new TimestampColumn(this);
    }
    
    @Override
    public String defaultClassname(final Configuration conf) {
        return Timestamp.class.getName();
    }
    
    @Override
    public int getColumnType(final Configuration conf) {
        return 93;
    }
    
    @Override
    public String getColumnTypeName(final Configuration conf) {
        return this.dataType.name();
    }
    
    @Override
    public Object getDefaultText(final ReadableByteBuf buf, final MutableInt length, final Context context) throws SQLDataException {
        return this.decodeTimestampText(buf, length, null, context);
    }
    
    @Override
    public Object getDefaultBinary(final ReadableByteBuf buf, final MutableInt length, final Context context) throws SQLDataException {
        return this.decodeTimestampBinary(buf, length, null, context);
    }
    
    @Override
    public boolean decodeBooleanText(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        buf.skip(length.get());
        throw new SQLDataException(String.format("Data type %s cannot be decoded as Boolean", this.dataType));
    }
    
    @Override
    public boolean decodeBooleanBinary(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        buf.skip(length.get());
        throw new SQLDataException(String.format("Data type %s cannot be decoded as Boolean", this.dataType));
    }
    
    @Override
    public byte decodeByteText(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        buf.skip(length.get());
        throw new SQLDataException(String.format("Data type %s cannot be decoded as Byte", this.dataType));
    }
    
    @Override
    public byte decodeByteBinary(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        buf.skip(length.get());
        throw new SQLDataException(String.format("Data type %s cannot be decoded as Byte", this.dataType));
    }
    
    @Override
    public String decodeStringText(final ReadableByteBuf buf, final MutableInt length, final Calendar providedCal, final Context context) throws SQLDataException {
        if (length.get() == 0) {
            return this.buildZeroDate();
        }
        final int initialLength = length.get();
        final LocalDateTime ldt = this.parseText(buf, length);
        if (ldt == null) {
            if (initialLength > 0) {
                return this.buildZeroDate();
            }
            return null;
        }
        else {
            final LocalDateTime modifiedLdt = localDateTimeToZoneDateTime(ldt, providedCal, context).toLocalDateTime();
            if (this.decimals > 0) {
                return TimestampColumn.dateTimeFormatter.format(modifiedLdt) + "." + String.format(Locale.US, "%0" + this.decimals + "d", modifiedLdt.getNano() / 1000);
            }
            return TimestampColumn.dateTimeFormatter.format(modifiedLdt);
        }
    }
    
    private String buildZeroDate() {
        final StringBuilder zeroValue = new StringBuilder("0000-00-00 00:00:00");
        if (this.decimals > 0) {
            zeroValue.append(".");
            for (int i = 0; i < this.decimals; ++i) {
                zeroValue.append("0");
            }
        }
        return zeroValue.toString();
    }
    
    @Override
    public String decodeStringBinary(final ReadableByteBuf buf, final MutableInt length, final Calendar providedCal, final Context context) throws SQLDataException {
        if (length.get() == 0) {
            return this.buildZeroDate();
        }
        final int initialLength = length.get();
        final LocalDateTime ldt = this.parseBinary(buf, length);
        if (ldt == null) {
            if (initialLength > 0) {
                return this.buildZeroDate();
            }
            return null;
        }
        else {
            final LocalDateTime modifiedLdt = localDateTimeToZoneDateTime(ldt, providedCal, context).toLocalDateTime();
            if (this.decimals > 0) {
                return TimestampColumn.dateTimeFormatter.format(modifiedLdt) + "." + String.format(Locale.US, "%0" + this.decimals + "d", modifiedLdt.getNano() / 1000);
            }
            return TimestampColumn.dateTimeFormatter.format(modifiedLdt);
        }
    }
    
    @Override
    public short decodeShortText(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        buf.skip(length.get());
        throw new SQLDataException(String.format("Data type %s cannot be decoded as Short", this.dataType));
    }
    
    @Override
    public short decodeShortBinary(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        buf.skip(length.get());
        throw new SQLDataException(String.format("Data type %s cannot be decoded as Short", this.dataType));
    }
    
    @Override
    public int decodeIntText(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        buf.skip(length.get());
        throw new SQLDataException(String.format("Data type %s cannot be decoded as Integer", this.dataType));
    }
    
    @Override
    public int decodeIntBinary(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        buf.skip(length.get());
        throw new SQLDataException(String.format("Data type %s cannot be decoded as Integer", this.dataType));
    }
    
    @Override
    public long decodeLongText(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        buf.skip(length.get());
        throw new SQLDataException(String.format("Data type %s cannot be decoded as Long", this.dataType));
    }
    
    @Override
    public long decodeLongBinary(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        buf.skip(length.get());
        throw new SQLDataException(String.format("Data type %s cannot be decoded as Long", this.dataType));
    }
    
    @Override
    public float decodeFloatText(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        buf.skip(length.get());
        throw new SQLDataException(String.format("Data type %s cannot be decoded as Float", this.dataType));
    }
    
    @Override
    public float decodeFloatBinary(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        buf.skip(length.get());
        throw new SQLDataException(String.format("Data type %s cannot be decoded as Float", this.dataType));
    }
    
    @Override
    public double decodeDoubleText(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        buf.skip(length.get());
        throw new SQLDataException(String.format("Data type %s cannot be decoded as Double", this.dataType));
    }
    
    @Override
    public double decodeDoubleBinary(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        buf.skip(length.get());
        throw new SQLDataException(String.format("Data type %s cannot be decoded as Double", this.dataType));
    }
    
    @Override
    public Date decodeDateText(final ReadableByteBuf buf, final MutableInt length, final Calendar calParam, final Context context) throws SQLDataException {
        final LocalDateTime ldt = this.parseText(buf, length);
        if (ldt == null) {
            return null;
        }
        return new Date(localDateTimeToInstant(ldt, calParam, context) + ldt.getNano() / 1000000);
    }
    
    @Override
    public Date decodeDateBinary(final ReadableByteBuf buf, final MutableInt length, final Calendar calParam, final Context context) throws SQLDataException {
        final LocalDateTime ldt = this.parseBinary(buf, length);
        if (ldt == null) {
            return null;
        }
        return new Date(localDateTimeToInstant(ldt, calParam, context) + ldt.getNano() / 1000000);
    }
    
    @Override
    public Time decodeTimeText(final ReadableByteBuf buf, final MutableInt length, final Calendar calParam, final Context context) throws SQLDataException {
        final LocalDateTime ldt = this.parseText(buf, length);
        if (ldt == null) {
            return null;
        }
        return new Time(localDateTimeToInstant(ldt.withYear(1970).withMonth(1).withDayOfMonth(1), calParam, context) + ldt.getNano() / 1000000);
    }
    
    @Override
    public Time decodeTimeBinary(final ReadableByteBuf buf, final MutableInt length, final Calendar calParam, final Context context) throws SQLDataException {
        final LocalDateTime ldt = this.parseBinary(buf, length);
        if (ldt == null) {
            return null;
        }
        return new Time(localDateTimeToInstant(ldt.withYear(1970).withMonth(1).withDayOfMonth(1), calParam, context) + ldt.getNano() / 1000000);
    }
    
    @Override
    public Timestamp decodeTimestampText(final ReadableByteBuf buf, final MutableInt length, final Calendar calParam, final Context context) throws SQLDataException {
        final LocalDateTime ldt = this.parseText(buf, length);
        if (ldt == null) {
            return null;
        }
        final Timestamp res = new Timestamp(localDateTimeToInstant(ldt, calParam, context));
        res.setNanos(ldt.getNano());
        return res;
    }
    
    @Override
    public Timestamp decodeTimestampBinary(final ReadableByteBuf buf, final MutableInt length, final Calendar calParam, final Context context) throws SQLDataException {
        final LocalDateTime ldt = this.parseBinary(buf, length);
        if (ldt == null) {
            return null;
        }
        final Timestamp res = new Timestamp(localDateTimeToInstant(ldt, calParam, context));
        res.setNanos(ldt.getNano());
        return res;
    }
    
    private LocalDateTime parseText(final ReadableByteBuf buf, final MutableInt length) {
        final int[] parts = LocalDateTimeCodec.parseTextTimestamp(buf, length);
        if (LocalDateTimeCodec.isZeroTimestamp(parts)) {
            length.set(-1);
            return null;
        }
        return LocalDateTime.of(parts[0], parts[1], parts[2], parts[3], parts[4], parts[5]).plusNanos(parts[6]);
    }
    
    private LocalDateTime parseBinary(final ReadableByteBuf buf, final MutableInt length) {
        if (length.get() == 0) {
            length.set(-1);
            return null;
        }
        final int year = buf.readUnsignedShort();
        final int month = buf.readByte();
        final int dayOfMonth = buf.readByte();
        int hour = 0;
        int minutes = 0;
        int seconds = 0;
        long microseconds = 0L;
        if (length.get() > 4) {
            hour = buf.readByte();
            minutes = buf.readByte();
            seconds = buf.readByte();
            if (length.get() > 7) {
                microseconds = buf.readUnsignedInt();
            }
        }
        if (year == 0 && month == 0 && dayOfMonth == 0 && hour == 0 && minutes == 0 && seconds == 0 && microseconds == 0L) {
            length.set(-1);
            return null;
        }
        return LocalDateTime.of(year, month, dayOfMonth, hour, minutes, seconds).plusNanos(microseconds * 1000L);
    }
    
    public static long localDateTimeToInstant(final LocalDateTime ldt, final Calendar calParam, final Context context) {
        if (calParam == null) {
            final Calendar cal = context.getDefaultCalendar();
            cal.set(ldt.getYear(), ldt.getMonthValue() - 1, ldt.getDayOfMonth(), ldt.getHour(), ldt.getMinute(), ldt.getSecond());
            cal.set(14, 0);
            return cal.getTimeInMillis();
        }
        synchronized (calParam) {
            calParam.clear();
            calParam.set(ldt.getYear(), ldt.getMonthValue() - 1, ldt.getDayOfMonth(), ldt.getHour(), ldt.getMinute(), ldt.getSecond());
            return calParam.getTimeInMillis();
        }
    }
    
    public static ZonedDateTime localDateTimeToZoneDateTime(final LocalDateTime ldt, final Calendar calParam, final Context context) {
        if (calParam != null) {
            return ldt.atZone(calParam.getTimeZone().toZoneId());
        }
        if (context.getConf().preserveInstants()) {
            return ldt.atZone(context.getConnectionTimeZone().toZoneId()).withZoneSameInstant(TimeZone.getDefault().toZoneId());
        }
        return ldt.atZone(TimeZone.getDefault().toZoneId());
    }
    
    static {
        sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    }
}

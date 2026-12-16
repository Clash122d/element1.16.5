// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.column;

import java.sql.Timestamp;
import java.sql.Date;
import java.sql.SQLDataException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.codec.LocalTimeCodec;
import java.util.Calendar;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Context;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.util.MutableInt;
import java.sql.Time;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.Configuration;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.DataType;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ReadableByteBuf;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ColumnDecoder;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.server.ColumnDefinitionPacket;

public class TimeColumn extends ColumnDefinitionPacket implements ColumnDecoder
{
    public TimeColumn(final ReadableByteBuf buf, final int charset, final long length, final DataType dataType, final byte decimals, final int flags, final int[] stringPos, final String extTypeName, final String extTypeFormat) {
        super(buf, charset, length, dataType, decimals, flags, stringPos, extTypeName, extTypeFormat, false);
    }
    
    protected TimeColumn(final TimeColumn prev) {
        super(prev, true);
    }
    
    @Override
    public TimeColumn useAliasAsName() {
        return new TimeColumn(this);
    }
    
    @Override
    public String defaultClassname(final Configuration conf) {
        return Time.class.getName();
    }
    
    @Override
    public int getColumnType(final Configuration conf) {
        return 92;
    }
    
    @Override
    public String getColumnTypeName(final Configuration conf) {
        return "TIME";
    }
    
    @Override
    public Object getDefaultText(final ReadableByteBuf buf, final MutableInt length, final Context context) throws SQLDataException {
        final Calendar c = Calendar.getInstance();
        final int offset = c.getTimeZone().getOffset(0L);
        final int[] parts = LocalTimeCodec.parseTime(buf, length, this);
        final long timeInMillis = (parts[1] * 3600000L + parts[2] * 60000L + parts[3] * 1000L + parts[4] / 1000000) * parts[0] - offset;
        return new Time(timeInMillis);
    }
    
    @Override
    public Object getDefaultBinary(final ReadableByteBuf buf, final MutableInt length, final Context context) throws SQLDataException {
        boolean negate = false;
        final Calendar cal = Calendar.getInstance();
        long dayOfMonth = 0L;
        int hour = 0;
        int minutes = 0;
        int seconds = 0;
        long microseconds = 0L;
        if (length.get() > 0) {
            negate = (buf.readByte() == 1);
            dayOfMonth = buf.readUnsignedInt();
            hour = buf.readByte();
            minutes = buf.readByte();
            seconds = buf.readByte();
            if (length.get() > 8) {
                microseconds = buf.readUnsignedInt();
            }
        }
        final int offset = cal.getTimeZone().getOffset(0L);
        final long timeInMillis = ((24L * dayOfMonth + hour) * 3600000L + minutes * 60000 + seconds * 1000 + microseconds / 1000L) * (negate ? -1 : 1) - offset;
        return new Time(timeInMillis);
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
    public String decodeStringText(final ReadableByteBuf buf, final MutableInt length, final Calendar cal, final Context context) throws SQLDataException {
        return buf.readString(length.get());
    }
    
    @Override
    public String decodeStringBinary(final ReadableByteBuf buf, final MutableInt length, final Calendar cal, final Context context) throws SQLDataException {
        if (length.get() == 0) {
            return this.createZeroTimeString();
        }
        final boolean negate = buf.readByte() == 1;
        long days = 0L;
        int hours = 0;
        int minutes = 0;
        int seconds = 0;
        long microseconds = 0L;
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
        final String timeString = this.formatBasicTimeString(negate, days, hours, minutes, seconds);
        return this.formatWithMicroseconds(timeString, microseconds);
    }
    
    private String createZeroTimeString() {
        final StringBuilder zeroValue = new StringBuilder("00:00:00");
        if (this.getDecimals() > 0) {
            zeroValue.append(".");
            for (int i = 0; i < this.getDecimals(); ++i) {
                zeroValue.append("0");
            }
        }
        return zeroValue.toString();
    }
    
    private String formatBasicTimeString(final boolean negate, final long days, final int hours, final int minutes, final int seconds) {
        final int totalHours = (int)(days * 24L + hours);
        return String.format("%s%02d:%02d:%02d", negate ? "-" : "", totalHours, minutes, seconds);
    }
    
    private String formatWithMicroseconds(final String timeString, final long microseconds) {
        if (this.getDecimals() != 0) {
            return timeString + "." + this.padZeros(microseconds, this.getDecimals());
        }
        if (microseconds == 0L) {
            return timeString;
        }
        return timeString + "." + this.padZeros(microseconds, 6);
    }
    
    private String padZeros(final long number, final int targetLength) {
        final StringBuilder result = new StringBuilder(String.valueOf(number));
        while (result.length() < targetLength) {
            result.insert(0, "0");
        }
        return result.toString();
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
    public Date decodeDateText(final ReadableByteBuf buf, final MutableInt length, final Calendar cal, final Context context) throws SQLDataException {
        buf.skip(length.get());
        throw new SQLDataException(String.format("Data type %s cannot be decoded as Date", this.dataType));
    }
    
    @Override
    public Date decodeDateBinary(final ReadableByteBuf buf, final MutableInt length, final Calendar cal, final Context context) throws SQLDataException {
        buf.skip(length.get());
        throw new SQLDataException(String.format("Data type %s cannot be decoded as Date", this.dataType));
    }
    
    @Override
    public Time decodeTimeText(final ReadableByteBuf buf, final MutableInt length, final Calendar cal, final Context context) throws SQLDataException {
        final Calendar c = (cal == null) ? Calendar.getInstance() : cal;
        final int offset = c.getTimeZone().getOffset(0L);
        final int[] parts = LocalTimeCodec.parseTime(buf, length, this);
        final long timeInMillis = (parts[1] * 3600000L + parts[2] * 60000L + parts[3] * 1000L + parts[4] / 1000000) * parts[0] - offset;
        return new Time(timeInMillis);
    }
    
    @Override
    public Time decodeTimeBinary(final ReadableByteBuf buf, final MutableInt length, final Calendar calParam, final Context context) throws SQLDataException {
        final Calendar cal = (calParam == null) ? Calendar.getInstance() : calParam;
        long dayOfMonth = 0L;
        int hour = 0;
        int minutes = 0;
        int seconds = 0;
        long microseconds = 0L;
        boolean negate = false;
        if (length.get() > 0) {
            negate = (buf.readByte() == 1);
            dayOfMonth = buf.readUnsignedInt();
            hour = buf.readByte();
            minutes = buf.readByte();
            seconds = buf.readByte();
            if (length.get() > 8) {
                microseconds = buf.readUnsignedInt();
            }
        }
        final int offset = cal.getTimeZone().getOffset(0L);
        final long timeInMillis = ((24L * dayOfMonth + hour) * 3600000L + minutes * 60000 + seconds * 1000 + microseconds / 1000L) * (negate ? -1 : 1) - offset;
        return new Time(timeInMillis);
    }
    
    @Override
    public Timestamp decodeTimestampText(final ReadableByteBuf buf, final MutableInt length, final Calendar calParam, final Context context) throws SQLDataException {
        final int[] parts = LocalTimeCodec.parseTime(buf, length, this);
        Timestamp t;
        if (calParam == null) {
            final Calendar cal = Calendar.getInstance();
            cal.clear();
            cal.setLenient(true);
            if (parts[0] == -1) {
                cal.set(1970, 0, 1, parts[0] * parts[1], parts[0] * parts[2], parts[0] * parts[3] - 1);
                t = new Timestamp(cal.getTimeInMillis());
                t.setNanos(1000000000 - parts[4]);
            }
            else {
                cal.set(1970, 0, 1, parts[1], parts[2], parts[3]);
                t = new Timestamp(cal.getTimeInMillis());
                t.setNanos(parts[4]);
            }
        }
        else {
            synchronized (calParam) {
                calParam.clear();
                calParam.setLenient(true);
                if (parts[0] == -1) {
                    calParam.set(1970, 0, 1, parts[0] * parts[1], parts[0] * parts[2], parts[0] * parts[3] - 1);
                    t = new Timestamp(calParam.getTimeInMillis());
                    t.setNanos(1000000000 - parts[4]);
                }
                else {
                    calParam.set(1970, 0, 1, parts[1], parts[2], parts[3]);
                    t = new Timestamp(calParam.getTimeInMillis());
                    t.setNanos(parts[4]);
                }
            }
        }
        return t;
    }
    
    @Override
    public Timestamp decodeTimestampBinary(final ReadableByteBuf buf, final MutableInt length, final Calendar calParam, final Context context) throws SQLDataException {
        final Calendar cal = (calParam == null) ? Calendar.getInstance() : calParam;
        long microseconds = 0L;
        final boolean negate = buf.readByte() == 1;
        final long dayOfMonth = buf.readUnsignedInt();
        final int hour = buf.readByte();
        final int minutes = buf.readByte();
        final int seconds = buf.readByte();
        if (length.get() > 8) {
            microseconds = buf.readUnsignedInt();
        }
        final int offset = cal.getTimeZone().getOffset(0L);
        final long timeInMillis = ((24L * dayOfMonth + hour) * 3600000L + minutes * 60000 + seconds * 1000 + microseconds / 1000L) * (negate ? -1 : 1) - offset;
        return new Timestamp(timeInMillis);
    }
}

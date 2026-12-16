// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.client.column;

import java.time.ZonedDateTime;
import net.skinsrestorer.shadow.mariadb.plugin.codec.TimeCodec;
import net.skinsrestorer.shadow.mariadb.plugin.codec.LocalDateTimeCodec;
import java.sql.Time;
import java.sql.Date;
import java.time.format.DateTimeFormatter;
import java.time.LocalDateTime;
import java.sql.SQLDataException;
import java.util.Calendar;
import net.skinsrestorer.shadow.mariadb.client.util.MutableInt;
import java.sql.Timestamp;
import net.skinsrestorer.shadow.mariadb.Configuration;
import net.skinsrestorer.shadow.mariadb.client.DataType;
import net.skinsrestorer.shadow.mariadb.client.ReadableByteBuf;
import net.skinsrestorer.shadow.mariadb.client.ColumnDecoder;
import net.skinsrestorer.shadow.mariadb.message.server.ColumnDefinitionPacket;

public class TimestampColumn extends ColumnDefinitionPacket implements ColumnDecoder
{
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
    public Object getDefaultText(final Configuration conf, final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        return this.decodeTimestampText(buf, length, null);
    }
    
    @Override
    public Object getDefaultBinary(final Configuration conf, final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        return this.decodeTimestampBinary(buf, length, null);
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
    public String decodeStringText(final ReadableByteBuf buf, final MutableInt length, final Calendar cal) throws SQLDataException {
        return buf.readString(length.get());
    }
    
    @Override
    public String decodeStringBinary(final ReadableByteBuf buf, final MutableInt length, final Calendar cal) throws SQLDataException {
        if (length.get() == 0) {
            final StringBuilder zeroValue = new StringBuilder("0000-00-00 00:00:00");
            if (this.getDecimals() > 0) {
                zeroValue.append(".");
                for (int i = 0; i < this.getDecimals(); ++i) {
                    zeroValue.append("0");
                }
            }
            return zeroValue.toString();
        }
        final int year = buf.readUnsignedShort();
        final int month = buf.readByte();
        final int day = buf.readByte();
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
        if (year == 0 && month == 0 && day == 0) {
            return "0000-00-00 00:00:00";
        }
        final LocalDateTime dateTime = LocalDateTime.of(year, month, day, hour, minutes, seconds).plusNanos(microseconds * 1000L);
        final StringBuilder microSecPattern = new StringBuilder();
        if (this.getDecimals() > 0 || microseconds > 0L) {
            int decimal = this.getDecimals() & 0xFF;
            if (decimal == 0) {
                decimal = 6;
            }
            microSecPattern.append(".");
            for (int j = 0; j < decimal; ++j) {
                microSecPattern.append("S");
            }
        }
        final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss" + (Object)microSecPattern);
        return dateTime.toLocalDate().toString() + ' ' + dateTime.toLocalTime().format(formatter);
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
    public Date decodeDateText(final ReadableByteBuf buf, final MutableInt length, final Calendar cal) throws SQLDataException {
        final int pos = buf.pos();
        int nanoBegin = -1;
        final int[] timestampsPart = { 0, 0, 0, 0, 0, 0, 0 };
        int partIdx = 0;
        for (int begin = 0; begin < length.get(); ++begin) {
            final byte b = buf.readByte();
            if (b == 45 || b == 32 || b == 58) {
                ++partIdx;
            }
            else if (b == 46) {
                ++partIdx;
                nanoBegin = begin;
            }
            else {
                if (b < 48 || b > 57) {
                    buf.pos(pos);
                    throw new SQLDataException(String.format("value '%s' (%s) cannot be decoded as Timestamp", buf.readString(length.get()), this.dataType));
                }
                timestampsPart[partIdx] = timestampsPart[partIdx] * 10 + b - 48;
            }
        }
        if (timestampsPart[0] == 0 && timestampsPart[1] == 0 && timestampsPart[2] == 0 && timestampsPart[3] == 0 && timestampsPart[4] == 0 && timestampsPart[5] == 0 && timestampsPart[6] == 0) {
            length.set(-1);
            return null;
        }
        if (nanoBegin > 0) {
            for (int begin = 0; begin < 6 - (length.get() - nanoBegin - 1); ++begin) {
                timestampsPart[6] *= 10;
            }
        }
        Timestamp timestamp;
        if (cal == null) {
            final Calendar c = Calendar.getInstance();
            c.set(timestampsPart[0], timestampsPart[1] - 1, timestampsPart[2], timestampsPart[3], timestampsPart[4], timestampsPart[5]);
            timestamp = new Timestamp(c.getTime().getTime());
            timestamp.setNanos(timestampsPart[6] * 1000);
        }
        else {
            synchronized (cal) {
                cal.clear();
                cal.set(timestampsPart[0], timestampsPart[1] - 1, timestampsPart[2], timestampsPart[3], timestampsPart[4], timestampsPart[5]);
                timestamp = new Timestamp(cal.getTime().getTime());
                timestamp.setNanos(timestampsPart[6] * 1000);
            }
        }
        final String st = timestamp.toString();
        return Date.valueOf(st.substring(0, 10));
    }
    
    @Override
    public Date decodeDateBinary(final ReadableByteBuf buf, final MutableInt length, final Calendar calParam) throws SQLDataException {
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
        Timestamp timestamp;
        if (calParam == null) {
            final Calendar cal = Calendar.getInstance();
            cal.clear();
            cal.set(year, month - 1, dayOfMonth, hour, minutes, seconds);
            timestamp = new Timestamp(cal.getTimeInMillis());
        }
        else {
            synchronized (calParam) {
                calParam.clear();
                calParam.set(year, month - 1, dayOfMonth, hour, minutes, seconds);
                timestamp = new Timestamp(calParam.getTimeInMillis());
            }
        }
        timestamp.setNanos((int)(microseconds * 1000L));
        final String st = timestamp.toString();
        return Date.valueOf(st.substring(0, 10));
    }
    
    @Override
    public Time decodeTimeText(final ReadableByteBuf buf, final MutableInt length, final Calendar cal) throws SQLDataException {
        final LocalDateTime lt = LocalDateTimeCodec.INSTANCE.decodeText(buf, length, (ColumnDecoder)this, cal);
        if (lt == null) {
            return null;
        }
        final Calendar cc = (cal == null) ? Calendar.getInstance() : cal;
        final ZonedDateTime d = TimeCodec.EPOCH_DATE.atTime(lt.toLocalTime()).atZone(cc.getTimeZone().toZoneId());
        return new Time(d.toEpochSecond() * 1000L + d.getNano() / 1000000);
    }
    
    @Override
    public Time decodeTimeBinary(final ReadableByteBuf buf, final MutableInt length, final Calendar calParam) throws SQLDataException {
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
        if (year == 0 && month == 0 && dayOfMonth == 0 && hour == 0 && minutes == 0 && seconds == 0) {
            length.set(-1);
            return null;
        }
        if (calParam == null) {
            final Calendar cal = Calendar.getInstance();
            cal.clear();
            cal.set(1970, 0, 1, hour, minutes, seconds);
            return new Time(cal.getTimeInMillis() + microseconds / 1000L);
        }
        synchronized (calParam) {
            calParam.clear();
            calParam.set(1970, 0, 1, hour, minutes, seconds);
            return new Time(calParam.getTimeInMillis() + microseconds / 1000L);
        }
    }
    
    @Override
    public Timestamp decodeTimestampText(final ReadableByteBuf buf, final MutableInt length, final Calendar calParam) throws SQLDataException {
        final int pos = buf.pos();
        int nanoBegin = -1;
        final int[] timestampsPart = { 0, 0, 0, 0, 0, 0, 0 };
        int partIdx = 0;
        for (int begin = 0; begin < length.get(); ++begin) {
            final byte b = buf.readByte();
            if (b == 45 || b == 32 || b == 58) {
                ++partIdx;
            }
            else if (b == 46) {
                ++partIdx;
                nanoBegin = begin;
            }
            else {
                if (b < 48 || b > 57) {
                    buf.pos(pos);
                    throw new SQLDataException(String.format("value '%s' (%s) cannot be decoded as Timestamp", buf.readString(length.get()), this.dataType));
                }
                timestampsPart[partIdx] = timestampsPart[partIdx] * 10 + b - 48;
            }
        }
        if (timestampsPart[0] == 0 && timestampsPart[1] == 0 && timestampsPart[2] == 0 && timestampsPart[3] == 0 && timestampsPart[4] == 0 && timestampsPart[5] == 0 && timestampsPart[6] == 0) {
            length.set(-1);
            return null;
        }
        if (nanoBegin > 0) {
            for (int begin = 0; begin < 6 - (length.get() - nanoBegin - 1); ++begin) {
                timestampsPart[6] *= 10;
            }
        }
        Timestamp timestamp;
        if (calParam == null) {
            final Calendar c = Calendar.getInstance();
            c.set(timestampsPart[0], timestampsPart[1] - 1, timestampsPart[2], timestampsPart[3], timestampsPart[4], timestampsPart[5]);
            timestamp = new Timestamp(c.getTime().getTime());
            timestamp.setNanos(timestampsPart[6] * 1000);
        }
        else {
            synchronized (calParam) {
                calParam.clear();
                calParam.set(timestampsPart[0], timestampsPart[1] - 1, timestampsPart[2], timestampsPart[3], timestampsPart[4], timestampsPart[5]);
                timestamp = new Timestamp(calParam.getTime().getTime());
                timestamp.setNanos(timestampsPart[6] * 1000);
            }
        }
        return timestamp;
    }
    
    @Override
    public Timestamp decodeTimestampBinary(final ReadableByteBuf buf, final MutableInt length, final Calendar calParam) throws SQLDataException {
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
        Timestamp timestamp;
        if (calParam == null) {
            final Calendar cal = Calendar.getInstance();
            cal.clear();
            cal.set(year, month - 1, dayOfMonth, hour, minutes, seconds);
            timestamp = new Timestamp(cal.getTimeInMillis());
        }
        else {
            synchronized (calParam) {
                calParam.clear();
                calParam.set(year, month - 1, dayOfMonth, hour, minutes, seconds);
                timestamp = new Timestamp(calParam.getTimeInMillis());
            }
        }
        timestamp.setNanos((int)(microseconds * 1000L));
        return timestamp;
    }
}

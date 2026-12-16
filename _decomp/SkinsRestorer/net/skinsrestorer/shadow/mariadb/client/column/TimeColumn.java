// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.client.column;

import java.sql.Timestamp;
import java.sql.Date;
import java.sql.SQLDataException;
import net.skinsrestorer.shadow.mariadb.plugin.codec.LocalTimeCodec;
import java.util.Calendar;
import net.skinsrestorer.shadow.mariadb.client.util.MutableInt;
import java.sql.Time;
import net.skinsrestorer.shadow.mariadb.Configuration;
import net.skinsrestorer.shadow.mariadb.client.DataType;
import net.skinsrestorer.shadow.mariadb.client.ReadableByteBuf;
import net.skinsrestorer.shadow.mariadb.client.ColumnDecoder;
import net.skinsrestorer.shadow.mariadb.message.server.ColumnDefinitionPacket;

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
    public Object getDefaultText(final Configuration conf, final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        final Calendar c = Calendar.getInstance();
        final int offset = c.getTimeZone().getOffset(0L);
        final int[] parts = LocalTimeCodec.parseTime(buf, length, this);
        final long timeInMillis = (parts[1] * 3600000L + parts[2] * 60000L + parts[3] * 1000L + parts[4] / 1000000) * parts[0] - offset;
        return new Time(timeInMillis);
    }
    
    @Override
    public Object getDefaultBinary(final Configuration conf, final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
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
    public String decodeStringText(final ReadableByteBuf buf, final MutableInt length, final Calendar cal) throws SQLDataException {
        return buf.readString(length.get());
    }
    
    @Override
    public String decodeStringBinary(final ReadableByteBuf buf, final MutableInt length, final Calendar cal) throws SQLDataException {
        long tDays = 0L;
        int tHours = 0;
        int tMinutes = 0;
        int tSeconds = 0;
        long tMicroseconds = 0L;
        if (length.get() == 0) {
            final StringBuilder zeroValue = new StringBuilder("00:00:00");
            if (this.getDecimals() > 0) {
                zeroValue.append(".");
                for (int i = 0; i < this.getDecimals(); ++i) {
                    zeroValue.append("0");
                }
            }
            return zeroValue.toString();
        }
        final boolean negate = buf.readByte() == 1;
        if (length.get() > 4) {
            tDays = buf.readUnsignedInt();
            if (length.get() > 7) {
                tHours = buf.readByte();
                tMinutes = buf.readByte();
                tSeconds = buf.readByte();
                if (length.get() > 8) {
                    tMicroseconds = buf.readInt();
                }
            }
        }
        final int totalHour = (int)(tDays * 24L + tHours);
        final String stTime = (negate ? "-" : "") + ((totalHour < 10) ? "0" : "") + totalHour + ":" + ((tMinutes < 10) ? "0" : "") + tMinutes + ":" + ((tSeconds < 10) ? "0" : "") + tSeconds;
        if (this.getDecimals() != 0) {
            final StringBuilder stMicro = new StringBuilder(String.valueOf(tMicroseconds));
            while (stMicro.length() < this.getDecimals()) {
                stMicro.insert(0, "0");
            }
            return stTime + "." + (Object)stMicro;
        }
        if (tMicroseconds == 0L) {
            return stTime;
        }
        final StringBuilder stMicro = new StringBuilder(String.valueOf(tMicroseconds));
        while (stMicro.length() < 6) {
            stMicro.insert(0, "0");
        }
        return stTime + "." + (Object)stMicro;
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
        buf.skip(length.get());
        throw new SQLDataException(String.format("Data type %s cannot be decoded as Date", this.dataType));
    }
    
    @Override
    public Date decodeDateBinary(final ReadableByteBuf buf, final MutableInt length, final Calendar cal) throws SQLDataException {
        buf.skip(length.get());
        throw new SQLDataException(String.format("Data type %s cannot be decoded as Date", this.dataType));
    }
    
    @Override
    public Time decodeTimeText(final ReadableByteBuf buf, final MutableInt length, final Calendar cal) throws SQLDataException {
        final Calendar c = (cal == null) ? Calendar.getInstance() : cal;
        final int offset = c.getTimeZone().getOffset(0L);
        final int[] parts = LocalTimeCodec.parseTime(buf, length, this);
        final long timeInMillis = (parts[1] * 3600000L + parts[2] * 60000L + parts[3] * 1000L + parts[4] / 1000000) * parts[0] - offset;
        return new Time(timeInMillis);
    }
    
    @Override
    public Time decodeTimeBinary(final ReadableByteBuf buf, final MutableInt length, final Calendar calParam) throws SQLDataException {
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
    public Timestamp decodeTimestampText(final ReadableByteBuf buf, final MutableInt length, final Calendar calParam) throws SQLDataException {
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
    public Timestamp decodeTimestampBinary(final ReadableByteBuf buf, final MutableInt length, final Calendar calParam) throws SQLDataException {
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

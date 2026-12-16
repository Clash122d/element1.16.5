// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.column;

import java.util.TimeZone;
import java.sql.Timestamp;
import java.sql.Time;
import java.time.LocalDate;
import java.sql.SQLDataException;
import java.util.Calendar;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Context;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.util.MutableInt;
import java.sql.Date;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.Configuration;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.DataType;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ReadableByteBuf;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ColumnDecoder;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.server.ColumnDefinitionPacket;

public class DateColumn extends ColumnDefinitionPacket implements ColumnDecoder
{
    public DateColumn(final ReadableByteBuf buf, final int charset, final long length, final DataType dataType, final byte decimals, final int flags, final int[] stringPos, final String extTypeName, final String extTypeFormat) {
        super(buf, charset, length, dataType, decimals, flags, stringPos, extTypeName, extTypeFormat, false);
    }
    
    protected DateColumn(final DateColumn prev) {
        super(prev, true);
    }
    
    @Override
    public DateColumn useAliasAsName() {
        return new DateColumn(this);
    }
    
    @Override
    public String defaultClassname(final Configuration conf) {
        return Date.class.getName();
    }
    
    @Override
    public int getColumnType(final Configuration conf) {
        return 91;
    }
    
    @Override
    public String getColumnTypeName(final Configuration conf) {
        return "DATE";
    }
    
    @Override
    public Object getDefaultText(final ReadableByteBuf buf, final MutableInt length, final Context context) throws SQLDataException {
        return this.decodeDateText(buf, length, null, context);
    }
    
    @Override
    public Object getDefaultBinary(final ReadableByteBuf buf, final MutableInt length, final Context context) throws SQLDataException {
        return this.decodeDateBinary(buf, length, null, context);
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
    public String decodeStringText(final ReadableByteBuf buf, final MutableInt length, final Calendar cal, final Context context) throws SQLDataException {
        return buf.readString(length.get());
    }
    
    @Override
    public String decodeStringBinary(final ReadableByteBuf buf, final MutableInt length, final Calendar cal, final Context context) throws SQLDataException {
        if (length.get() == 0) {
            return "0000-00-00";
        }
        final int dateYear = buf.readUnsignedShort();
        final int dateMonth = buf.readByte();
        final int dateDay = buf.readByte();
        return LocalDate.of(dateYear, dateMonth, dateDay).toString();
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
        final int year = (int)buf.atoull(4);
        buf.skip(1);
        final int month = (int)buf.atoull(2);
        buf.skip(1);
        final int dayOfMonth = (int)buf.atoull(2);
        if (year == 0 && month == 0 && dayOfMonth == 0) {
            length.set(-1);
            return null;
        }
        if (cal == null) {
            final Calendar c = Calendar.getInstance();
            c.clear();
            c.set(1, year);
            c.set(2, month - 1);
            c.set(5, dayOfMonth);
            return new Date(c.getTimeInMillis());
        }
        synchronized (cal) {
            cal.clear();
            cal.set(1, year);
            cal.set(2, month - 1);
            cal.set(5, dayOfMonth);
            return new Date(cal.getTimeInMillis());
        }
    }
    
    @Override
    public Date decodeDateBinary(final ReadableByteBuf buf, final MutableInt length, final Calendar cal, final Context context) throws SQLDataException {
        if (length.get() == 0) {
            length.set(-1);
            return null;
        }
        if (cal == null) {
            final Calendar c = Calendar.getInstance();
            c.clear();
            c.set(1, buf.readShort());
            c.set(2, buf.readByte() - 1);
            c.set(5, buf.readByte());
            return new Date(c.getTimeInMillis());
        }
        synchronized (cal) {
            cal.clear();
            cal.set(1, buf.readShort());
            cal.set(2, buf.readByte() - 1);
            cal.set(5, buf.readByte());
            return new Date(cal.getTimeInMillis());
        }
    }
    
    @Override
    public Time decodeTimeText(final ReadableByteBuf buf, final MutableInt length, final Calendar cal, final Context context) throws SQLDataException {
        buf.skip(length.get());
        throw new SQLDataException(String.format("Data type %s cannot be decoded as Time", this.dataType));
    }
    
    @Override
    public Time decodeTimeBinary(final ReadableByteBuf buf, final MutableInt length, final Calendar cal, final Context context) throws SQLDataException {
        buf.skip(length.get());
        throw new SQLDataException(String.format("Data type %s cannot be decoded as Time", this.dataType));
    }
    
    @Override
    public Timestamp decodeTimestampText(final ReadableByteBuf buf, final MutableInt length, final Calendar calParam, final Context context) throws SQLDataException {
        if (calParam == null || calParam.getTimeZone().equals(TimeZone.getDefault())) {
            final String s = buf.readAscii(length.get());
            if ("0000-00-00".equals(s)) {
                length.set(-1);
                return null;
            }
            return new Timestamp(Date.valueOf(s).getTime());
        }
        else {
            final String[] datePart = buf.readAscii(length.get()).split("-");
            synchronized (calParam) {
                calParam.clear();
                calParam.set(Integer.parseInt(datePart[0]), Integer.parseInt(datePart[1]) - 1, Integer.parseInt(datePart[2]));
                return new Timestamp(calParam.getTimeInMillis());
            }
        }
    }
    
    @Override
    public Timestamp decodeTimestampBinary(final ReadableByteBuf buf, final MutableInt length, final Calendar calParam, final Context context) throws SQLDataException {
        if (length.get() == 0) {
            length.set(-1);
            return null;
        }
        final int year = buf.readUnsignedShort();
        final int month = buf.readByte();
        final long dayOfMonth = buf.readByte();
        if (year == 0 && month == 0 && dayOfMonth == 0L) {
            length.set(-1);
            return null;
        }
        Timestamp timestamp;
        if (calParam == null) {
            final Calendar cal = Calendar.getInstance();
            cal.clear();
            cal.set(year, month - 1, (int)dayOfMonth, 0, 0, 0);
            timestamp = new Timestamp(cal.getTimeInMillis());
        }
        else {
            synchronized (calParam) {
                calParam.clear();
                calParam.set(year, month - 1, (int)dayOfMonth, 0, 0, 0);
                timestamp = new Timestamp(calParam.getTimeInMillis());
            }
        }
        timestamp.setNanos(0);
        return timestamp;
    }
}

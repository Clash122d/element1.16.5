// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.client.column;

import java.time.DateTimeException;
import net.skinsrestorer.shadow.mariadb.plugin.codec.LocalDateTimeCodec;
import java.sql.Timestamp;
import net.skinsrestorer.shadow.mariadb.plugin.codec.LocalTimeCodec;
import java.sql.Time;
import java.sql.Date;
import java.math.BigInteger;
import java.util.Calendar;
import java.math.RoundingMode;
import java.math.BigDecimal;
import java.sql.SQLDataException;
import net.skinsrestorer.shadow.mariadb.client.util.MutableInt;
import net.skinsrestorer.shadow.mariadb.util.CharsetEncodingLength;
import net.skinsrestorer.shadow.mariadb.Configuration;
import net.skinsrestorer.shadow.mariadb.client.DataType;
import net.skinsrestorer.shadow.mariadb.client.ReadableByteBuf;
import net.skinsrestorer.shadow.mariadb.client.ColumnDecoder;
import net.skinsrestorer.shadow.mariadb.message.server.ColumnDefinitionPacket;

public class StringColumn extends ColumnDefinitionPacket implements ColumnDecoder
{
    public StringColumn(final ReadableByteBuf buf, final int charset, final long length, final DataType dataType, final byte decimals, final int flags, final int[] stringPos, final String extTypeName, final String extTypeFormat) {
        super(buf, charset, length, dataType, decimals, flags, stringPos, extTypeName, extTypeFormat, false);
    }
    
    protected StringColumn(final StringColumn prev) {
        super(prev, true);
    }
    
    @Override
    public StringColumn useAliasAsName() {
        return new StringColumn(this);
    }
    
    @Override
    public String defaultClassname(final Configuration conf) {
        return this.isBinary() ? "byte[]" : String.class.getName();
    }
    
    @Override
    public int getColumnType(final Configuration conf) {
        if (this.dataType == DataType.NULL) {
            return 0;
        }
        if (this.dataType == DataType.STRING) {
            return this.isBinary() ? -3 : 1;
        }
        if (this.columnLength <= 0L || this.getDisplaySize() > 16777215) {
            return this.isBinary() ? -4 : -1;
        }
        return this.isBinary() ? -3 : 12;
    }
    
    @Override
    public String getColumnTypeName(final Configuration conf) {
        switch (this.dataType) {
            case STRING: {
                if (this.isBinary()) {
                    return "BINARY";
                }
                return "CHAR";
            }
            case VARSTRING:
            case VARCHAR: {
                if (this.isBinary()) {
                    return "VARBINARY";
                }
                if (this.columnLength < 0L) {
                    return "LONGTEXT";
                }
                if (this.getDisplaySize() <= 65532) {
                    return "VARCHAR";
                }
                if (this.getDisplaySize() <= 65535) {
                    return "TEXT";
                }
                if (this.getDisplaySize() <= 16777215) {
                    return "MEDIUMTEXT";
                }
                return "LONGTEXT";
            }
            default: {
                return this.dataType.name();
            }
        }
    }
    
    @Override
    public int getPrecision() {
        final Integer maxWidth = CharsetEncodingLength.maxCharlen.get(this.charset);
        if (maxWidth == null) {
            return (int)this.columnLength / 4;
        }
        return (int)(this.columnLength / maxWidth);
    }
    
    @Override
    public Object getDefaultText(final Configuration conf, final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        if (this.isBinary()) {
            final byte[] arr = new byte[length.get()];
            buf.readBytes(arr);
            return arr;
        }
        return buf.readString(length.get());
    }
    
    @Override
    public Object getDefaultBinary(final Configuration conf, final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        if (this.isBinary()) {
            final byte[] arr = new byte[length.get()];
            buf.readBytes(arr);
            return arr;
        }
        return buf.readString(length.get());
    }
    
    @Override
    public boolean decodeBooleanText(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        return !"0".equals(buf.readAscii(length.get()));
    }
    
    @Override
    public boolean decodeBooleanBinary(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        return !"0".equals(buf.readAscii(length.get()));
    }
    
    @Override
    public byte decodeByteText(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        if (this.isBinary()) {
            final byte b = buf.readByte();
            if (length.get() > 1) {
                buf.skip(length.get() - 1);
            }
            return b;
        }
        final String str = buf.readString(length.get());
        long result;
        try {
            result = new BigDecimal(str).setScale(0, RoundingMode.DOWN).longValue();
        }
        catch (final NumberFormatException nfe) {
            throw new SQLDataException(String.format("value '%s' (%s) cannot be decoded as Byte", str, this.dataType));
        }
        if ((byte)result != result || (result < 0L && !this.isSigned())) {
            throw new SQLDataException("byte overflow");
        }
        return (byte)result;
    }
    
    @Override
    public byte decodeByteBinary(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        return this.decodeByteText(buf, length);
    }
    
    @Override
    public String decodeStringText(final ReadableByteBuf buf, final MutableInt length, final Calendar cal) throws SQLDataException {
        return buf.readString(length.get());
    }
    
    @Override
    public String decodeStringBinary(final ReadableByteBuf buf, final MutableInt length, final Calendar cal) throws SQLDataException {
        return buf.readString(length.get());
    }
    
    @Override
    public short decodeShortText(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        final String str = buf.readString(length.get());
        try {
            return new BigDecimal(str).setScale(0, RoundingMode.DOWN).shortValueExact();
        }
        catch (final NumberFormatException | ArithmeticException nfe) {
            throw new SQLDataException(String.format("value '%s' cannot be decoded as Short", str));
        }
    }
    
    @Override
    public short decodeShortBinary(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        return this.decodeShortText(buf, length);
    }
    
    @Override
    public int decodeIntText(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        final String str = buf.readString(length.get());
        try {
            return new BigDecimal(str).setScale(0, RoundingMode.DOWN).intValueExact();
        }
        catch (final NumberFormatException | ArithmeticException nfe) {
            throw new SQLDataException(String.format("value '%s' cannot be decoded as Integer", str));
        }
    }
    
    @Override
    public int decodeIntBinary(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        return this.decodeIntText(buf, length);
    }
    
    @Override
    public long decodeLongText(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        final String str = buf.readString(length.get());
        try {
            return new BigInteger(str).longValueExact();
        }
        catch (final NumberFormatException nfe) {
            throw new SQLDataException(String.format("value '%s' cannot be decoded as Long", str));
        }
    }
    
    @Override
    public long decodeLongBinary(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        return this.decodeLongText(buf, length);
    }
    
    @Override
    public float decodeFloatText(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        final String val = buf.readString(length.get());
        try {
            return Float.parseFloat(val);
        }
        catch (final NumberFormatException nfe) {
            throw new SQLDataException(String.format("value '%s' cannot be decoded as Float", val));
        }
    }
    
    @Override
    public float decodeFloatBinary(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        return this.decodeFloatText(buf, length);
    }
    
    @Override
    public double decodeDoubleText(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        final String str2 = buf.readString(length.get());
        try {
            return Double.parseDouble(str2);
        }
        catch (final NumberFormatException nfe) {
            throw new SQLDataException(String.format("value '%s' cannot be decoded as Double", str2));
        }
    }
    
    @Override
    public double decodeDoubleBinary(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        return this.decodeDoubleText(buf, length);
    }
    
    @Override
    public Date decodeDateText(final ReadableByteBuf buf, final MutableInt length, final Calendar cal) throws SQLDataException {
        final String val = buf.readString(length.get());
        if ("0000-00-00".equals(val)) {
            return null;
        }
        final String[] stDatePart = val.split("[- ]");
        if (stDatePart.length < 3) {
            throw new SQLDataException(String.format("value '%s' (%s) cannot be decoded as Date", val, this.dataType));
        }
        try {
            final int year = Integer.parseInt(stDatePart[0]);
            final int month = Integer.parseInt(stDatePart[1]);
            final int dayOfMonth = Integer.parseInt(stDatePart[2]);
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
        catch (final NumberFormatException nfe) {
            throw new SQLDataException(String.format("value '%s' (%s) cannot be decoded as Date", val, this.dataType));
        }
    }
    
    @Override
    public Date decodeDateBinary(final ReadableByteBuf buf, final MutableInt length, final Calendar cal) throws SQLDataException {
        return this.decodeDateText(buf, length, cal);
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
        final int[] parts = LocalTimeCodec.parseTime(buf, length, this);
        Time t;
        if (calParam == null) {
            final Calendar cal = Calendar.getInstance();
            cal.clear();
            cal.setLenient(true);
            if (parts[0] == -1) {
                cal.set(1970, 0, 1, parts[0] * parts[1], parts[0] * parts[2], parts[0] * parts[3] - 1);
                t = new Time(cal.getTimeInMillis() + (1000 - parts[4]));
            }
            else {
                cal.set(1970, 0, 1, parts[1], parts[2], parts[3]);
                t = new Time(cal.getTimeInMillis() + parts[4] / 1000000);
            }
        }
        else {
            synchronized (calParam) {
                calParam.clear();
                calParam.setLenient(true);
                if (parts[0] == -1) {
                    calParam.set(1970, 0, 1, parts[0] * parts[1], parts[0] * parts[2], parts[0] * parts[3] - 1);
                    t = new Time(calParam.getTimeInMillis() + (1000 - parts[4]));
                }
                else {
                    calParam.set(1970, 0, 1, parts[1], parts[2], parts[3]);
                    t = new Time(calParam.getTimeInMillis() + parts[4] / 1000000);
                }
            }
        }
        return t;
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
        }
        else {
            synchronized (calParam) {
                calParam.clear();
                calParam.set(timestampsPart[0], timestampsPart[1] - 1, timestampsPart[2], timestampsPart[3], timestampsPart[4], timestampsPart[5]);
                timestamp = new Timestamp(calParam.getTime().getTime());
            }
        }
        timestamp.setNanos(timestampsPart[6] * 1000);
        return timestamp;
    }
    
    @Override
    public Timestamp decodeTimestampBinary(final ReadableByteBuf buf, final MutableInt length, final Calendar calParam) throws SQLDataException {
        final String val = buf.readString(length.get());
        try {
            final int[] parts = LocalDateTimeCodec.parseTimestamp(val);
            if (parts == null) {
                length.set(-1);
                return null;
            }
            final int year = parts[0];
            final int month = parts[1];
            final int dayOfMonth = parts[2];
            final int hour = parts[3];
            final int minutes = parts[4];
            final int seconds = parts[5];
            final int microseconds = parts[6] / 1000;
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
            timestamp.setNanos(microseconds * 1000);
            return timestamp;
        }
        catch (final DateTimeException dte) {
            throw new SQLDataException(String.format("value '%s' (%s) cannot be decoded as Timestamp", val, this.dataType));
        }
    }
}

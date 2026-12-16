// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.column;

import java.sql.Timestamp;
import java.sql.Time;
import java.sql.Date;
import java.util.Calendar;
import java.math.RoundingMode;
import java.math.BigDecimal;
import java.sql.SQLDataException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Context;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.util.MutableInt;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.Configuration;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.DataType;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ReadableByteBuf;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ColumnDecoder;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.server.ColumnDefinitionPacket;

public class DoubleColumn extends ColumnDefinitionPacket implements ColumnDecoder
{
    public DoubleColumn(final ReadableByteBuf buf, final int charset, final long length, final DataType dataType, final byte decimals, final int flags, final int[] stringPos, final String extTypeName, final String extTypeFormat) {
        super(buf, charset, length, dataType, decimals, flags, stringPos, extTypeName, extTypeFormat, false);
    }
    
    protected DoubleColumn(final DoubleColumn prev) {
        super(prev, true);
    }
    
    @Override
    public DoubleColumn useAliasAsName() {
        return new DoubleColumn(this);
    }
    
    @Override
    public String defaultClassname(final Configuration conf) {
        return Double.class.getName();
    }
    
    @Override
    public int getColumnType(final Configuration conf) {
        return 8;
    }
    
    @Override
    public String getColumnTypeName(final Configuration conf) {
        if (this.isSigned()) {
            return "DOUBLE";
        }
        return "DOUBLE UNSIGNED";
    }
    
    @Override
    public Object getDefaultText(final ReadableByteBuf buf, final MutableInt length, final Context context) throws SQLDataException {
        return Double.parseDouble(buf.readAscii(length.get()));
    }
    
    @Override
    public Object getDefaultBinary(final ReadableByteBuf buf, final MutableInt length, final Context context) throws SQLDataException {
        return buf.readDouble();
    }
    
    @Override
    public boolean decodeBooleanText(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        final String s = buf.readAscii(length.get());
        return !"0".equals(s);
    }
    
    @Override
    public boolean decodeBooleanBinary(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        return (int)buf.readDouble() != 0;
    }
    
    @Override
    public byte decodeByteText(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        final String str = buf.readString(length.get());
        long result;
        try {
            result = new BigDecimal(str).setScale(0, RoundingMode.DOWN).byteValueExact();
        }
        catch (final NumberFormatException | ArithmeticException nfe) {
            throw new SQLDataException(String.format("value '%s' (%s) cannot be decoded as Byte", str, this.dataType));
        }
        if ((byte)result != result || (result < 0L && !this.isSigned())) {
            throw new SQLDataException("byte overflow");
        }
        return (byte)result;
    }
    
    @Override
    public byte decodeByteBinary(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        final long result = (long)buf.readDouble();
        if ((byte)result != result) {
            throw new SQLDataException("byte overflow");
        }
        return (byte)result;
    }
    
    @Override
    public String decodeStringText(final ReadableByteBuf buf, final MutableInt length, final Calendar cal, final Context context) throws SQLDataException {
        return buf.readString(length.get());
    }
    
    @Override
    public String decodeStringBinary(final ReadableByteBuf buf, final MutableInt length, final Calendar cal, final Context context) throws SQLDataException {
        return String.valueOf(buf.readDouble());
    }
    
    @Override
    public short decodeShortText(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        final String str = buf.readString(length.get());
        long result;
        try {
            result = new BigDecimal(str).setScale(0, RoundingMode.DOWN).longValueExact();
        }
        catch (final NumberFormatException | ArithmeticException nfe) {
            throw new SQLDataException(String.format("value '%s' cannot be decoded as Short", str));
        }
        if ((short)result != result || (result < 0L && !this.isSigned())) {
            throw new SQLDataException("Short overflow");
        }
        return (short)result;
    }
    
    @Override
    public short decodeShortBinary(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        final long result = (long)buf.readDouble();
        if ((short)result != result || (result < 0L && !this.isSigned())) {
            throw new SQLDataException("Short overflow");
        }
        return (short)result;
    }
    
    @Override
    public int decodeIntText(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        final String str = buf.readString(length.get());
        long result;
        try {
            result = new BigDecimal(str).setScale(0, RoundingMode.DOWN).longValueExact();
        }
        catch (final NumberFormatException | ArithmeticException nfe) {
            throw new SQLDataException(String.format("value '%s' cannot be decoded as Integer", str));
        }
        final int res = (int)result;
        if (res != result || (result < 0L && !this.isSigned())) {
            throw new SQLDataException("integer overflow");
        }
        return res;
    }
    
    @Override
    public int decodeIntBinary(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        final long result = (long)buf.readDouble();
        final int res = (int)result;
        if (res != result) {
            throw new SQLDataException("integer overflow");
        }
        return res;
    }
    
    @Override
    public long decodeLongText(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        final String str2 = buf.readAscii(length.get());
        try {
            return new BigDecimal(str2).setScale(0, RoundingMode.DOWN).longValueExact();
        }
        catch (final NumberFormatException | ArithmeticException nfe) {
            throw new SQLDataException(String.format("value '%s' cannot be decoded as Long", str2));
        }
    }
    
    @Override
    public long decodeLongBinary(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        return (long)buf.readDouble();
    }
    
    @Override
    public float decodeFloatText(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        return Float.parseFloat(buf.readAscii(length.get()));
    }
    
    @Override
    public float decodeFloatBinary(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        return (float)buf.readDouble();
    }
    
    @Override
    public double decodeDoubleText(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        return Double.parseDouble(buf.readAscii(length.get()));
    }
    
    @Override
    public double decodeDoubleBinary(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        return buf.readDouble();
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
        buf.skip(length.get());
        throw new SQLDataException(String.format("Data type %s cannot be decoded as Time", this.dataType));
    }
    
    @Override
    public Time decodeTimeBinary(final ReadableByteBuf buf, final MutableInt length, final Calendar cal, final Context context) throws SQLDataException {
        buf.skip(length.get());
        throw new SQLDataException(String.format("Data type %s cannot be decoded as Time", this.dataType));
    }
    
    @Override
    public Timestamp decodeTimestampText(final ReadableByteBuf buf, final MutableInt length, final Calendar cal, final Context context) throws SQLDataException {
        buf.skip(length.get());
        throw new SQLDataException(String.format("Data type %s cannot be decoded as Timestamp", this.dataType));
    }
    
    @Override
    public Timestamp decodeTimestampBinary(final ReadableByteBuf buf, final MutableInt length, final Calendar cal, final Context context) throws SQLDataException {
        buf.skip(length.get());
        throw new SQLDataException(String.format("Data type %s cannot be decoded as Timestamp", this.dataType));
    }
}

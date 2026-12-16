// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.column;

import java.sql.Timestamp;
import java.sql.Time;
import java.sql.Date;
import java.util.Calendar;
import java.sql.SQLDataException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Context;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.util.MutableInt;
import java.math.BigInteger;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.Configuration;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.DataType;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ReadableByteBuf;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ColumnDecoder;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.server.ColumnDefinitionPacket;

public class UnsignedBigIntColumn extends ColumnDefinitionPacket implements ColumnDecoder
{
    public UnsignedBigIntColumn(final ReadableByteBuf buf, final int charset, final long length, final DataType dataType, final byte decimals, final int flags, final int[] stringPos, final String extTypeName, final String extTypeFormat) {
        super(buf, charset, length, dataType, decimals, flags, stringPos, extTypeName, extTypeFormat, false);
    }
    
    protected UnsignedBigIntColumn(final UnsignedBigIntColumn prev) {
        super(prev, true);
    }
    
    @Override
    public UnsignedBigIntColumn useAliasAsName() {
        return new UnsignedBigIntColumn(this);
    }
    
    @Override
    public String defaultClassname(final Configuration conf) {
        return BigInteger.class.getName();
    }
    
    @Override
    public int getColumnType(final Configuration conf) {
        return -5;
    }
    
    @Override
    public String getColumnTypeName(final Configuration conf) {
        return "BIGINT UNSIGNED";
    }
    
    @Override
    public Object getDefaultText(final ReadableByteBuf buf, final MutableInt length, final Context context) throws SQLDataException {
        return new BigInteger(buf.readAscii(length.get()));
    }
    
    @Override
    public Object getDefaultBinary(final ReadableByteBuf buf, final MutableInt length, final Context context) throws SQLDataException {
        final byte[] bb = new byte[8];
        for (int i = 7; i >= 0; --i) {
            bb[i] = buf.readByte();
        }
        return new BigInteger(1, bb);
    }
    
    @Override
    public boolean decodeBooleanText(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        final String s = buf.readAscii(length.get());
        return !"0".equals(s);
    }
    
    @Override
    public boolean decodeBooleanBinary(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        return buf.readLong() != 0L;
    }
    
    @Override
    public byte decodeByteText(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        final long result = buf.atoull(length.get());
        if ((byte)result != result || result < 0L) {
            throw new SQLDataException("byte overflow");
        }
        return (byte)result;
    }
    
    @Override
    public byte decodeByteBinary(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        final byte[] bb = new byte[8];
        for (int i = 7; i >= 0; --i) {
            bb[i] = buf.readByte();
        }
        final BigInteger val = new BigInteger(1, bb);
        try {
            return val.byteValueExact();
        }
        catch (final NumberFormatException | ArithmeticException nfe) {
            throw new SQLDataException(String.format("value '%s' (%s) cannot be decoded as Byte", val, this.dataType));
        }
    }
    
    @Override
    public String decodeStringText(final ReadableByteBuf buf, final MutableInt length, final Calendar cal, final Context context) throws SQLDataException {
        return buf.readString(length.get());
    }
    
    @Override
    public String decodeStringBinary(final ReadableByteBuf buf, final MutableInt length, final Calendar cal, final Context context) throws SQLDataException {
        final byte[] bb = new byte[8];
        for (int i = 7; i >= 0; --i) {
            bb[i] = buf.readByte();
        }
        return new BigInteger(1, bb).toString();
    }
    
    @Override
    public short decodeShortText(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        final long result = buf.atoull(length.get());
        if ((short)result != result || result < 0L) {
            throw new SQLDataException("Short overflow");
        }
        return (short)result;
    }
    
    @Override
    public short decodeShortBinary(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        final long result = buf.readLong();
        if ((short)result != result || result < 0L) {
            throw new SQLDataException("Short overflow");
        }
        return (short)result;
    }
    
    @Override
    public int decodeIntText(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        final long result = buf.atoull(length.get());
        final int res = (int)result;
        if (res != result || result < 0L) {
            throw new SQLDataException("integer overflow");
        }
        return res;
    }
    
    @Override
    public int decodeIntBinary(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        final byte[] bb = new byte[8];
        for (int i = 7; i >= 0; --i) {
            bb[i] = buf.readByte();
        }
        final BigInteger val = new BigInteger(1, bb);
        try {
            return val.intValueExact();
        }
        catch (final ArithmeticException ae) {
            throw new SQLDataException(String.format("value '%s' cannot be decoded as Integer", val));
        }
    }
    
    @Override
    public long decodeLongText(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        if (length.get() < 10) {
            return buf.atoull(length.get());
        }
        final BigInteger val = new BigInteger(buf.readAscii(length.get()));
        try {
            return val.longValueExact();
        }
        catch (final ArithmeticException ae) {
            throw new SQLDataException(String.format("value '%s' cannot be decoded as Long", val));
        }
    }
    
    @Override
    public long decodeLongBinary(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        if ((buf.getByte(buf.pos() + 7) & 0x80) == 0x0) {
            return buf.readLong();
        }
        final byte[] bb = new byte[8];
        for (int i = 7; i >= 0; --i) {
            bb[i] = buf.readByte();
        }
        final BigInteger val = new BigInteger(1, bb);
        try {
            return val.longValueExact();
        }
        catch (final ArithmeticException ae) {
            throw new SQLDataException(String.format("value '%s' cannot be decoded as Long", val));
        }
    }
    
    @Override
    public float decodeFloatText(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        return Float.parseFloat(buf.readAscii(length.get()));
    }
    
    @Override
    public float decodeFloatBinary(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        final byte[] bb = new byte[8];
        for (int i = 7; i >= 0; --i) {
            bb[i] = buf.readByte();
        }
        return new BigInteger(1, bb).floatValue();
    }
    
    @Override
    public double decodeDoubleText(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        return Double.parseDouble(buf.readAscii(length.get()));
    }
    
    @Override
    public double decodeDoubleBinary(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        final byte[] bb = new byte[8];
        for (int i = 7; i >= 0; --i) {
            bb[i] = buf.readByte();
        }
        return new BigInteger(1, bb).doubleValue();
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

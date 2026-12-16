// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.column;

import java.sql.Timestamp;
import java.sql.Time;
import java.sql.Date;
import java.util.Calendar;
import java.sql.SQLDataException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.codec.ByteCodec;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Context;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.util.MutableInt;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.Configuration;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.DataType;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ReadableByteBuf;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ColumnDecoder;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.server.ColumnDefinitionPacket;

public class BitColumn extends ColumnDefinitionPacket implements ColumnDecoder
{
    public BitColumn(final ReadableByteBuf buf, final int charset, final long length, final DataType dataType, final byte decimals, final int flags, final int[] stringPos, final String extTypeName, final String extTypeFormat) {
        super(buf, charset, length, dataType, decimals, flags, stringPos, extTypeName, extTypeFormat, false);
    }
    
    protected BitColumn(final BitColumn prev) {
        super(prev, true);
    }
    
    @Override
    public BitColumn useAliasAsName() {
        return new BitColumn(this);
    }
    
    @Override
    public String defaultClassname(final Configuration conf) {
        return (this.columnLength == 1L && conf.transformedBitIsBoolean()) ? Boolean.class.getName() : "byte[]";
    }
    
    @Override
    public int getColumnType(final Configuration conf) {
        return (this.columnLength == 1L && conf.transformedBitIsBoolean()) ? 16 : -7;
    }
    
    @Override
    public String getColumnTypeName(final Configuration conf) {
        return "BIT";
    }
    
    @Override
    public int getPrecision() {
        return (int)this.columnLength;
    }
    
    @Override
    public Object getDefaultText(final ReadableByteBuf buf, final MutableInt length, final Context context) throws SQLDataException {
        if (this.columnLength == 1L && context.getConf().transformedBitIsBoolean()) {
            return ByteCodec.parseBit(buf, length) != 0L;
        }
        final byte[] arr = new byte[length.get()];
        buf.readBytes(arr);
        return arr;
    }
    
    @Override
    public Object getDefaultBinary(final ReadableByteBuf buf, final MutableInt length, final Context context) throws SQLDataException {
        return this.getDefaultText(buf, length, context);
    }
    
    @Override
    public boolean decodeBooleanText(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        return ByteCodec.parseBit(buf, length) != 0L;
    }
    
    @Override
    public boolean decodeBooleanBinary(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        return ByteCodec.parseBit(buf, length) != 0L;
    }
    
    @Override
    public byte decodeByteText(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        final byte val = buf.readByte();
        if (length.get() > 1) {
            buf.skip(length.get() - 1);
        }
        return val;
    }
    
    @Override
    public byte decodeByteBinary(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        return this.decodeByteText(buf, length);
    }
    
    @Override
    public String decodeStringText(final ReadableByteBuf buf, final MutableInt length, final Calendar cal, final Context context) throws SQLDataException {
        final byte[] bytes = new byte[length.get()];
        buf.readBytes(bytes);
        final StringBuilder sb = new StringBuilder(bytes.length * 8 + 3);
        sb.append("b'");
        boolean firstByteNonZero = false;
        for (int i = 0; i < 8 * bytes.length; ++i) {
            final boolean b = (bytes[i / 8] & 1 << 7 - i % 8) > 0;
            if (b) {
                sb.append('1');
                firstByteNonZero = true;
            }
            else if (firstByteNonZero) {
                sb.append('0');
            }
        }
        sb.append("'");
        return sb.toString();
    }
    
    @Override
    public String decodeStringBinary(final ReadableByteBuf buf, final MutableInt length, final Calendar cal, final Context context) throws SQLDataException {
        final byte[] bytes = new byte[length.get()];
        buf.readBytes(bytes);
        final StringBuilder sb = new StringBuilder(bytes.length * 8 + 3);
        sb.append("b'");
        boolean firstByteNonZero = false;
        for (int i = 0; i < 8 * bytes.length; ++i) {
            final boolean b = (bytes[i / 8] & 1 << 7 - i % 8) > 0;
            if (b) {
                sb.append('1');
                firstByteNonZero = true;
            }
            else if (firstByteNonZero) {
                sb.append('0');
            }
        }
        sb.append("'");
        return sb.toString();
    }
    
    @Override
    public short decodeShortText(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        long result = 0L;
        for (int i = 0; i < length.get(); ++i) {
            final byte b = buf.readByte();
            result = (result << 8) + (b & 0xFF);
        }
        if ((short)result != result || (result < 0L && !this.isSigned())) {
            throw new SQLDataException("Short overflow");
        }
        return (short)result;
    }
    
    @Override
    public short decodeShortBinary(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        return this.decodeShortText(buf, length);
    }
    
    @Override
    public int decodeIntText(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        long result = 0L;
        for (int i = 0; i < length.get(); ++i) {
            final byte b = buf.readByte();
            result = (result << 8) + (b & 0xFF);
        }
        final int res = (int)result;
        if (res != result || (result < 0L && !this.isSigned())) {
            throw new SQLDataException("integer overflow");
        }
        return res;
    }
    
    @Override
    public int decodeIntBinary(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        long result = 0L;
        for (int i = 0; i < length.get(); ++i) {
            final byte b = buf.readByte();
            result = (result << 8) + (b & 0xFF);
        }
        final int res = (int)result;
        if (res != result) {
            throw new SQLDataException("integer overflow");
        }
        return res;
    }
    
    @Override
    public long decodeLongText(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        long result = 0L;
        for (int i = 0; i < length.get(); ++i) {
            final byte b = buf.readByte();
            result = (result << 8) + (b & 0xFF);
        }
        return result;
    }
    
    @Override
    public long decodeLongBinary(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        return this.decodeLongText(buf, length);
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

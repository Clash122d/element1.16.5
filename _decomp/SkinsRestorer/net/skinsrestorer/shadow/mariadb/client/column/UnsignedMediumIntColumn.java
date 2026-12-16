// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.client.column;

import java.sql.Timestamp;
import java.sql.Time;
import java.sql.Date;
import java.util.Calendar;
import java.sql.SQLDataException;
import net.skinsrestorer.shadow.mariadb.client.util.MutableInt;
import net.skinsrestorer.shadow.mariadb.Configuration;
import net.skinsrestorer.shadow.mariadb.client.DataType;
import net.skinsrestorer.shadow.mariadb.client.ReadableByteBuf;
import net.skinsrestorer.shadow.mariadb.client.ColumnDecoder;
import net.skinsrestorer.shadow.mariadb.message.server.ColumnDefinitionPacket;

public class UnsignedMediumIntColumn extends ColumnDefinitionPacket implements ColumnDecoder
{
    public UnsignedMediumIntColumn(final ReadableByteBuf buf, final int charset, final long length, final DataType dataType, final byte decimals, final int flags, final int[] stringPos, final String extTypeName, final String extTypeFormat) {
        super(buf, charset, length, dataType, decimals, flags, stringPos, extTypeName, extTypeFormat, false);
    }
    
    protected UnsignedMediumIntColumn(final UnsignedMediumIntColumn prev) {
        super(prev, true);
    }
    
    @Override
    public UnsignedMediumIntColumn useAliasAsName() {
        return new UnsignedMediumIntColumn(this);
    }
    
    @Override
    public String defaultClassname(final Configuration conf) {
        return Integer.class.getName();
    }
    
    @Override
    public int getColumnType(final Configuration conf) {
        return 4;
    }
    
    @Override
    public String getColumnTypeName(final Configuration conf) {
        return "MEDIUMINT UNSIGNED";
    }
    
    @Override
    public Object getDefaultText(final Configuration conf, final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        return this.decodeIntText(buf, length);
    }
    
    @Override
    public Object getDefaultBinary(final Configuration conf, final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        return this.decodeIntBinary(buf, length);
    }
    
    @Override
    public boolean decodeBooleanText(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        final String s = buf.readAscii(length.get());
        return !"0".equals(s);
    }
    
    @Override
    public boolean decodeBooleanBinary(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        return buf.readInt() != 0;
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
        final long result = buf.readUnsignedMedium();
        buf.skip();
        if ((byte)result != result) {
            throw new SQLDataException("byte overflow");
        }
        return (byte)result;
    }
    
    @Override
    public String decodeStringText(final ReadableByteBuf buf, final MutableInt length, final Calendar cal) throws SQLDataException {
        return buf.readString(length.get());
    }
    
    @Override
    public String decodeStringBinary(final ReadableByteBuf buf, final MutableInt length, final Calendar cal) throws SQLDataException {
        final String mediumStr = String.valueOf(buf.readUnsignedMedium());
        buf.skip();
        return mediumStr;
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
        final long result = buf.readUnsignedMedium();
        buf.skip();
        if ((short)result != result || result < 0L) {
            throw new SQLDataException("Short overflow");
        }
        return (short)result;
    }
    
    @Override
    public int decodeIntText(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        return (int)buf.atoll(length.get());
    }
    
    @Override
    public int decodeIntBinary(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        final int res = buf.readUnsignedMedium();
        buf.skip();
        return res;
    }
    
    @Override
    public long decodeLongText(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        return buf.atoull(length.get());
    }
    
    @Override
    public long decodeLongBinary(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        final long l = buf.readUnsignedMedium();
        buf.skip();
        return l;
    }
    
    @Override
    public float decodeFloatText(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        return Float.parseFloat(buf.readAscii(length.get()));
    }
    
    @Override
    public float decodeFloatBinary(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        final float f = (float)buf.readUnsignedMedium();
        buf.skip();
        return f;
    }
    
    @Override
    public double decodeDoubleText(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        return Double.parseDouble(buf.readAscii(length.get()));
    }
    
    @Override
    public double decodeDoubleBinary(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        final double f = buf.readUnsignedMedium();
        buf.skip();
        return f;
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
        buf.skip(length.get());
        throw new SQLDataException(String.format("Data type %s cannot be decoded as Time", this.dataType));
    }
    
    @Override
    public Time decodeTimeBinary(final ReadableByteBuf buf, final MutableInt length, final Calendar cal) throws SQLDataException {
        buf.skip(length.get());
        throw new SQLDataException(String.format("Data type %s cannot be decoded as Time", this.dataType));
    }
    
    @Override
    public Timestamp decodeTimestampText(final ReadableByteBuf buf, final MutableInt length, final Calendar cal) throws SQLDataException {
        buf.skip(length.get());
        throw new SQLDataException(String.format("Data type %s cannot be decoded as Timestamp", this.dataType));
    }
    
    @Override
    public Timestamp decodeTimestampBinary(final ReadableByteBuf buf, final MutableInt length, final Calendar cal) throws SQLDataException {
        buf.skip(length.get());
        throw new SQLDataException(String.format("Data type %s cannot be decoded as Timestamp", this.dataType));
    }
}

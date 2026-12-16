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
import net.skinsrestorer.shadow.mariadb.util.CharsetEncodingLength;
import java.util.UUID;
import net.skinsrestorer.shadow.mariadb.Configuration;
import net.skinsrestorer.shadow.mariadb.client.DataType;
import net.skinsrestorer.shadow.mariadb.client.ReadableByteBuf;
import net.skinsrestorer.shadow.mariadb.client.ColumnDecoder;
import net.skinsrestorer.shadow.mariadb.message.server.ColumnDefinitionPacket;

public class UuidColumn extends ColumnDefinitionPacket implements ColumnDecoder
{
    public UuidColumn(final ReadableByteBuf buf, final int charset, final long length, final DataType dataType, final byte decimals, final int flags, final int[] stringPos, final String extTypeName, final String extTypeFormat) {
        super(buf, charset, length, dataType, decimals, flags, stringPos, extTypeName, extTypeFormat, false);
    }
    
    protected UuidColumn(final UuidColumn prev) {
        super(prev, true);
    }
    
    @Override
    public UuidColumn useAliasAsName() {
        return new UuidColumn(this);
    }
    
    @Override
    public String defaultClassname(final Configuration conf) {
        return conf.uuidAsString() ? String.class.getName() : UUID.class.getName();
    }
    
    @Override
    public int getColumnType(final Configuration conf) {
        return conf.uuidAsString() ? 1 : 1111;
    }
    
    @Override
    public String getColumnTypeName(final Configuration conf) {
        return "uuid";
    }
    
    @Override
    public int getPrecision() {
        final Integer maxWidth = CharsetEncodingLength.maxCharlen.get(this.charset);
        if (maxWidth == null) {
            return (int)this.columnLength;
        }
        return (int)(this.columnLength / maxWidth);
    }
    
    @Override
    public Object getDefaultText(final Configuration conf, final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        return conf.uuidAsString() ? buf.readString(length.get()) : UUID.fromString(buf.readAscii(length.get()));
    }
    
    @Override
    public Object getDefaultBinary(final Configuration conf, final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        return conf.uuidAsString() ? buf.readString(length.get()) : UUID.fromString(buf.readAscii(length.get()));
    }
    
    @Override
    public boolean decodeBooleanText(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        buf.skip(length.get());
        throw new SQLDataException("Data type UUID cannot be decoded as Boolean");
    }
    
    @Override
    public boolean decodeBooleanBinary(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        buf.skip(length.get());
        throw new SQLDataException("Data type UUID cannot be decoded as Boolean");
    }
    
    @Override
    public byte decodeByteText(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        buf.skip(length.get());
        throw new SQLDataException("Data type UUID cannot be decoded as byte");
    }
    
    @Override
    public byte decodeByteBinary(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        buf.skip(length.get());
        throw new SQLDataException("Data type UUID cannot be decoded as byte");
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
        buf.skip(length.get());
        throw new SQLDataException("Data type UUID cannot be decoded as Short");
    }
    
    @Override
    public short decodeShortBinary(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        buf.skip(length.get());
        throw new SQLDataException("Data type UUID cannot be decoded as Short");
    }
    
    @Override
    public int decodeIntText(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        buf.skip(length.get());
        throw new SQLDataException("Data type UUID cannot be decoded as Integer");
    }
    
    @Override
    public int decodeIntBinary(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        buf.skip(length.get());
        throw new SQLDataException("Data type UUID cannot be decoded as Integer");
    }
    
    @Override
    public long decodeLongText(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        buf.skip(length.get());
        throw new SQLDataException("Data type UUID cannot be decoded as Long");
    }
    
    @Override
    public long decodeLongBinary(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        buf.skip(length.get());
        throw new SQLDataException("Data type UUID cannot be decoded as Long");
    }
    
    @Override
    public float decodeFloatText(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        buf.skip(length.get());
        throw new SQLDataException("Data type UUID cannot be decoded as Float");
    }
    
    @Override
    public float decodeFloatBinary(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        buf.skip(length.get());
        throw new SQLDataException("Data type UUID cannot be decoded as Float");
    }
    
    @Override
    public double decodeDoubleText(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        buf.skip(length.get());
        throw new SQLDataException("Data type UUID cannot be decoded as Double");
    }
    
    @Override
    public double decodeDoubleBinary(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        buf.skip(length.get());
        throw new SQLDataException("Data type UUID cannot be decoded as Double");
    }
    
    @Override
    public Date decodeDateText(final ReadableByteBuf buf, final MutableInt length, final Calendar cal) throws SQLDataException {
        buf.skip(length.get());
        throw new SQLDataException("Data type UUID cannot be decoded as Date");
    }
    
    @Override
    public Date decodeDateBinary(final ReadableByteBuf buf, final MutableInt length, final Calendar cal) throws SQLDataException {
        buf.skip(length.get());
        throw new SQLDataException("Data type UUID cannot be decoded as Date");
    }
    
    @Override
    public Time decodeTimeText(final ReadableByteBuf buf, final MutableInt length, final Calendar cal) throws SQLDataException {
        buf.skip(length.get());
        throw new SQLDataException("Data type UUID cannot be decoded as Time");
    }
    
    @Override
    public Time decodeTimeBinary(final ReadableByteBuf buf, final MutableInt length, final Calendar calParam) throws SQLDataException {
        buf.skip(length.get());
        throw new SQLDataException("Data type UUID cannot be decoded as Time");
    }
    
    @Override
    public Timestamp decodeTimestampText(final ReadableByteBuf buf, final MutableInt length, final Calendar calParam) throws SQLDataException {
        buf.skip(length.get());
        throw new SQLDataException("Data type UUID cannot be decoded as Timestamp");
    }
    
    @Override
    public Timestamp decodeTimestampBinary(final ReadableByteBuf buf, final MutableInt length, final Calendar calParam) throws SQLDataException {
        buf.skip(length.get());
        throw new SQLDataException("Data type UUID cannot be decoded as Timestamp");
    }
}

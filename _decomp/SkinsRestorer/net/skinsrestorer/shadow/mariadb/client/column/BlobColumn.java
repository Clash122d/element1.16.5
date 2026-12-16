// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.client.column;

import java.sql.Timestamp;
import java.sql.Time;
import java.sql.Date;
import java.util.Calendar;
import java.math.RoundingMode;
import java.math.BigDecimal;
import java.sql.SQLDataException;
import net.skinsrestorer.shadow.mariadb.client.util.MutableInt;
import net.skinsrestorer.shadow.mariadb.util.CharsetEncodingLength;
import java.util.Locale;
import java.sql.Blob;
import net.skinsrestorer.shadow.mariadb.Configuration;
import net.skinsrestorer.shadow.mariadb.client.DataType;
import net.skinsrestorer.shadow.mariadb.client.ReadableByteBuf;
import net.skinsrestorer.shadow.mariadb.client.ColumnDecoder;

public class BlobColumn extends StringColumn implements ColumnDecoder
{
    public BlobColumn(final ReadableByteBuf buf, final int charset, final long length, final DataType dataType, final byte decimals, final int flags, final int[] stringPos, final String extTypeName, final String extTypeFormat) {
        super(buf, charset, length, dataType, decimals, flags, stringPos, extTypeName, extTypeFormat);
    }
    
    protected BlobColumn(final BlobColumn prev) {
        super(prev);
    }
    
    @Override
    public BlobColumn useAliasAsName() {
        return new BlobColumn(this);
    }
    
    @Override
    public String defaultClassname(final Configuration conf) {
        return this.isBinary() ? Blob.class.getName() : String.class.getName();
    }
    
    @Override
    public int getColumnType(final Configuration conf) {
        if (this.columnLength <= 0L || this.getDisplaySize() > 16777215) {
            return this.isBinary() ? -4 : -1;
        }
        if (this.dataType == DataType.TINYBLOB || this.dataType == DataType.BLOB) {
            return this.isBinary() ? -3 : 12;
        }
        return this.isBinary() ? -4 : -1;
    }
    
    @Override
    public String getColumnTypeName(final Configuration conf) {
        if (this.extTypeFormat != null) {
            return this.extTypeFormat.toUpperCase(Locale.ROOT);
        }
        if (this.isBinary()) {
            if (this.columnLength < 0L) {
                return "LONGBLOB";
            }
            if (this.columnLength <= 255L) {
                return "TINYBLOB";
            }
            if (this.columnLength <= 65535L) {
                return "BLOB";
            }
            if (this.columnLength <= 16777215L) {
                return "MEDIUMBLOB";
            }
            return "LONGBLOB";
        }
        else {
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
    }
    
    @Override
    public int getPrecision() {
        if (this.isBinary()) {
            return (int)this.columnLength;
        }
        final Integer maxWidth2 = CharsetEncodingLength.maxCharlen.get(this.charset);
        if (maxWidth2 != null) {
            return (int)(this.columnLength / maxWidth2);
        }
        return (int)this.columnLength / 4;
    }
    
    @Override
    public Object getDefaultText(final Configuration conf, final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        if (this.isBinary()) {
            return buf.readBlob(length.get());
        }
        return buf.readString(length.get());
    }
    
    @Override
    public Object getDefaultBinary(final Configuration conf, final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        return this.getDefaultText(conf, buf, length);
    }
    
    @Override
    public boolean decodeBooleanText(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        if (this.isBinary()) {
            buf.skip(length.get());
            throw new SQLDataException(String.format("Data type %s cannot be decoded as Boolean", this.dataType));
        }
        final String s = buf.readAscii(length.get());
        return !"0".equals(s);
    }
    
    @Override
    public boolean decodeBooleanBinary(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        return this.decodeBooleanText(buf, length);
    }
    
    @Override
    public byte decodeByteText(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        if (!this.isBinary()) {
            final String str2 = buf.readString(length.get());
            long result;
            try {
                result = new BigDecimal(str2).setScale(0, RoundingMode.DOWN).longValue();
            }
            catch (final NumberFormatException nfe) {
                throw new SQLDataException(String.format("value '%s' (%s) cannot be decoded as Byte", str2, this.dataType));
            }
            if ((byte)result != result) {
                throw new SQLDataException("byte overflow");
            }
            return (byte)result;
        }
        else {
            if (length.get() > 0) {
                final byte b = buf.readByte();
                buf.skip(length.get() - 1);
                return b;
            }
            throw new SQLDataException("empty String value cannot be decoded as Byte");
        }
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
        if (this.isBinary()) {
            buf.skip(length.get());
            throw new SQLDataException(String.format("Data type %s cannot be decoded as Short", this.dataType));
        }
        return super.decodeShortText(buf, length);
    }
    
    @Override
    public short decodeShortBinary(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        if (this.isBinary()) {
            buf.skip(length.get());
            throw new SQLDataException(String.format("Data type %s cannot be decoded as Short", this.dataType));
        }
        return super.decodeShortBinary(buf, length);
    }
    
    @Override
    public int decodeIntText(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        if (this.isBinary()) {
            buf.skip(length.get());
            throw new SQLDataException(String.format("Data type %s cannot be decoded as Integer", this.dataType));
        }
        return super.decodeIntText(buf, length);
    }
    
    @Override
    public int decodeIntBinary(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        if (this.isBinary()) {
            buf.skip(length.get());
            throw new SQLDataException(String.format("Data type %s cannot be decoded as Integer", this.dataType));
        }
        return super.decodeIntBinary(buf, length);
    }
    
    @Override
    public long decodeLongText(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        if (this.isBinary()) {
            buf.skip(length.get());
            throw new SQLDataException(String.format("Data type %s cannot be decoded as Long", this.dataType));
        }
        return super.decodeLongText(buf, length);
    }
    
    @Override
    public long decodeLongBinary(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        if (this.isBinary()) {
            buf.skip(length.get());
            throw new SQLDataException(String.format("Data type %s cannot be decoded as Long", this.dataType));
        }
        return super.decodeLongBinary(buf, length);
    }
    
    @Override
    public float decodeFloatText(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        if (this.isBinary()) {
            buf.skip(length.get());
            throw new SQLDataException(String.format("Data type %s cannot be decoded as Float", this.dataType));
        }
        return super.decodeFloatText(buf, length);
    }
    
    @Override
    public float decodeFloatBinary(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        if (this.isBinary()) {
            buf.skip(length.get());
            throw new SQLDataException(String.format("Data type %s cannot be decoded as Float", this.dataType));
        }
        return super.decodeFloatText(buf, length);
    }
    
    @Override
    public double decodeDoubleText(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        if (this.isBinary()) {
            buf.skip(length.get());
            throw new SQLDataException(String.format("Data type %s cannot be decoded as Double", this.dataType));
        }
        return super.decodeDoubleText(buf, length);
    }
    
    @Override
    public double decodeDoubleBinary(final ReadableByteBuf buf, final MutableInt length) throws SQLDataException {
        if (this.isBinary()) {
            buf.skip(length.get());
            throw new SQLDataException(String.format("Data type %s cannot be decoded as Double", this.dataType));
        }
        return super.decodeDoubleBinary(buf, length);
    }
    
    @Override
    public Date decodeDateText(final ReadableByteBuf buf, final MutableInt length, final Calendar cal) throws SQLDataException {
        if (this.isBinary()) {
            buf.skip(length.get());
            throw new SQLDataException(String.format("Data type %s cannot be decoded as Date", this.dataType));
        }
        return super.decodeDateText(buf, length, cal);
    }
    
    @Override
    public Date decodeDateBinary(final ReadableByteBuf buf, final MutableInt length, final Calendar cal) throws SQLDataException {
        if (this.isBinary()) {
            buf.skip(length.get());
            throw new SQLDataException(String.format("Data type %s cannot be decoded as Date", this.dataType));
        }
        return super.decodeDateBinary(buf, length, cal);
    }
    
    @Override
    public Time decodeTimeText(final ReadableByteBuf buf, final MutableInt length, final Calendar cal) throws SQLDataException {
        if (this.isBinary()) {
            buf.skip(length.get());
            throw new SQLDataException(String.format("Data type %s cannot be decoded as Time", this.dataType));
        }
        return super.decodeTimeText(buf, length, cal);
    }
    
    @Override
    public Time decodeTimeBinary(final ReadableByteBuf buf, final MutableInt length, final Calendar cal) throws SQLDataException {
        if (this.isBinary()) {
            buf.skip(length.get());
            throw new SQLDataException(String.format("Data type %s cannot be decoded as Time", this.dataType));
        }
        return super.decodeTimeBinary(buf, length, cal);
    }
    
    @Override
    public Timestamp decodeTimestampText(final ReadableByteBuf buf, final MutableInt length, final Calendar cal) throws SQLDataException {
        if (this.isBinary()) {
            buf.skip(length.get());
            throw new SQLDataException(String.format("Data type %s cannot be decoded as Timestamp", this.dataType));
        }
        return super.decodeTimestampText(buf, length, cal);
    }
    
    @Override
    public Timestamp decodeTimestampBinary(final ReadableByteBuf buf, final MutableInt length, final Calendar cal) throws SQLDataException {
        if (this.isBinary()) {
            buf.skip(length.get());
            throw new SQLDataException(String.format("Data type %s cannot be decoded as Timestamp", this.dataType));
        }
        return super.decodeTimestampBinary(buf, length, cal);
    }
}

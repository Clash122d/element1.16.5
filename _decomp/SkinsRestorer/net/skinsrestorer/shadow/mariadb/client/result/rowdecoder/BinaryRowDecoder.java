// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.client.result.rowdecoder;

import java.sql.Timestamp;
import java.sql.Time;
import java.sql.Date;
import net.skinsrestorer.shadow.mariadb.Configuration;
import java.sql.SQLException;
import net.skinsrestorer.shadow.mariadb.client.ReadableByteBuf;
import net.skinsrestorer.shadow.mariadb.client.ColumnDecoder;
import net.skinsrestorer.shadow.mariadb.client.util.MutableInt;
import net.skinsrestorer.shadow.mariadb.client.impl.StandardReadableByteBuf;
import java.util.Calendar;
import net.skinsrestorer.shadow.mariadb.plugin.Codec;

public class BinaryRowDecoder implements RowDecoder
{
    @Override
    public <T> T decode(final Codec<T> codec, final Calendar cal, final StandardReadableByteBuf rowBuf, final MutableInt fieldLength, final ColumnDecoder[] metadataList, final MutableInt fieldIndex) throws SQLException {
        return codec.decodeBinary(rowBuf, fieldLength, metadataList[fieldIndex.get()], cal);
    }
    
    @Override
    public Object defaultDecode(final Configuration conf, final ColumnDecoder[] metadataList, final MutableInt fieldIndex, final StandardReadableByteBuf rowBuf, final MutableInt fieldLength) throws SQLException {
        return metadataList[fieldIndex.get()].getDefaultBinary(conf, rowBuf, fieldLength);
    }
    
    @Override
    public String decodeString(final ColumnDecoder[] metadataList, final MutableInt fieldIndex, final StandardReadableByteBuf rowBuf, final MutableInt fieldLength) throws SQLException {
        return metadataList[fieldIndex.get()].decodeStringBinary(rowBuf, fieldLength, null);
    }
    
    @Override
    public byte decodeByte(final ColumnDecoder[] metadataList, final MutableInt fieldIndex, final StandardReadableByteBuf rowBuf, final MutableInt fieldLength) throws SQLException {
        return metadataList[fieldIndex.get()].decodeByteBinary(rowBuf, fieldLength);
    }
    
    @Override
    public boolean decodeBoolean(final ColumnDecoder[] metadataList, final MutableInt fieldIndex, final StandardReadableByteBuf rowBuf, final MutableInt fieldLength) throws SQLException {
        return metadataList[fieldIndex.get()].decodeBooleanBinary(rowBuf, fieldLength);
    }
    
    @Override
    public Date decodeDate(final ColumnDecoder[] metadataList, final MutableInt fieldIndex, final StandardReadableByteBuf rowBuf, final MutableInt fieldLength, final Calendar cal) throws SQLException {
        return metadataList[fieldIndex.get()].decodeDateBinary(rowBuf, fieldLength, cal);
    }
    
    @Override
    public Time decodeTime(final ColumnDecoder[] metadataList, final MutableInt fieldIndex, final StandardReadableByteBuf rowBuf, final MutableInt fieldLength, final Calendar cal) throws SQLException {
        return metadataList[fieldIndex.get()].decodeTimeBinary(rowBuf, fieldLength, cal);
    }
    
    @Override
    public Timestamp decodeTimestamp(final ColumnDecoder[] metadataList, final MutableInt fieldIndex, final StandardReadableByteBuf rowBuf, final MutableInt fieldLength, final Calendar cal) throws SQLException {
        return metadataList[fieldIndex.get()].decodeTimestampBinary(rowBuf, fieldLength, cal);
    }
    
    @Override
    public short decodeShort(final ColumnDecoder[] metadataList, final MutableInt fieldIndex, final StandardReadableByteBuf rowBuf, final MutableInt fieldLength) throws SQLException {
        return metadataList[fieldIndex.get()].decodeShortBinary(rowBuf, fieldLength);
    }
    
    @Override
    public int decodeInt(final ColumnDecoder[] metadataList, final MutableInt fieldIndex, final StandardReadableByteBuf rowBuf, final MutableInt fieldLength) throws SQLException {
        return metadataList[fieldIndex.get()].decodeIntBinary(rowBuf, fieldLength);
    }
    
    @Override
    public long decodeLong(final ColumnDecoder[] metadataList, final MutableInt fieldIndex, final StandardReadableByteBuf rowBuf, final MutableInt fieldLength) throws SQLException {
        return metadataList[fieldIndex.get()].decodeLongBinary(rowBuf, fieldLength);
    }
    
    @Override
    public float decodeFloat(final ColumnDecoder[] metadataList, final MutableInt fieldIndex, final StandardReadableByteBuf rowBuf, final MutableInt fieldLength) throws SQLException {
        return metadataList[fieldIndex.get()].decodeFloatBinary(rowBuf, fieldLength);
    }
    
    @Override
    public double decodeDouble(final ColumnDecoder[] metadataList, final MutableInt fieldIndex, final StandardReadableByteBuf rowBuf, final MutableInt fieldLength) throws SQLException {
        return metadataList[fieldIndex.get()].decodeDoubleBinary(rowBuf, fieldLength);
    }
    
    @Override
    public boolean wasNull(final byte[] nullBitmap, final MutableInt fieldIndex, final MutableInt fieldLength) {
        return (nullBitmap[(fieldIndex.get() + 2) / 8] & 1 << (fieldIndex.get() + 2) % 8) > 0 || fieldLength.get() == -1;
    }
    
    @Override
    public int setPosition(final int newIndex, final MutableInt fieldIndex, final int maxIndex, final StandardReadableByteBuf rowBuf, final byte[] nullBitmap, final ColumnDecoder[] metadataList) {
        if (fieldIndex.get() >= newIndex) {
            fieldIndex.set(0);
            rowBuf.pos(1);
            rowBuf.readBytes(nullBitmap);
        }
        else {
            fieldIndex.incrementAndGet();
            if (fieldIndex.get() == 0) {
                rowBuf.pos(1);
                rowBuf.readBytes(nullBitmap);
            }
        }
        while (fieldIndex.get() < newIndex) {
            if ((nullBitmap[(fieldIndex.get() + 2) / 8] & 1 << (fieldIndex.get() + 2) % 8) == 0x0) {
                switch (metadataList[fieldIndex.get()].getType()) {
                    case BIGINT:
                    case DOUBLE: {
                        rowBuf.skip(8);
                        break;
                    }
                    case INTEGER:
                    case MEDIUMINT:
                    case FLOAT: {
                        rowBuf.skip(4);
                        break;
                    }
                    case SMALLINT:
                    case YEAR: {
                        rowBuf.skip(2);
                        break;
                    }
                    case TINYINT: {
                        rowBuf.skip(1);
                        break;
                    }
                    default: {
                        rowBuf.skipLengthEncoded();
                        break;
                    }
                }
            }
            fieldIndex.incrementAndGet();
        }
        if ((nullBitmap[(fieldIndex.get() + 2) / 8] & 1 << (fieldIndex.get() + 2) % 8) > 0) {
            return -1;
        }
        switch (metadataList[fieldIndex.get()].getType()) {
            case BIGINT:
            case DOUBLE: {
                return 8;
            }
            case INTEGER:
            case MEDIUMINT:
            case FLOAT: {
                return 4;
            }
            case SMALLINT:
            case YEAR: {
                return 2;
            }
            case TINYINT: {
                return 1;
            }
            default: {
                final byte len = rowBuf.readByte();
                switch (len) {
                    case -4: {
                        return rowBuf.readUnsignedShort();
                    }
                    case -3: {
                        return rowBuf.readUnsignedMedium();
                    }
                    case -2: {
                        return (int)rowBuf.readLong();
                    }
                    default: {
                        return len & 0xFF;
                    }
                }
                break;
            }
        }
    }
}

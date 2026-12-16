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

public class TextRowDecoder implements RowDecoder
{
    @Override
    public <T> T decode(final Codec<T> codec, final Calendar cal, final StandardReadableByteBuf rowBuf, final MutableInt fieldLength, final ColumnDecoder[] metadataList, final MutableInt fieldIndex) throws SQLException {
        return codec.decodeText(rowBuf, fieldLength, metadataList[fieldIndex.get()], cal);
    }
    
    @Override
    public Object defaultDecode(final Configuration conf, final ColumnDecoder[] metadataList, final MutableInt fieldIndex, final StandardReadableByteBuf rowBuf, final MutableInt fieldLength) throws SQLException {
        return metadataList[fieldIndex.get()].getDefaultText(conf, rowBuf, fieldLength);
    }
    
    @Override
    public String decodeString(final ColumnDecoder[] metadataList, final MutableInt fieldIndex, final StandardReadableByteBuf rowBuf, final MutableInt fieldLength) throws SQLException {
        return metadataList[fieldIndex.get()].decodeStringText(rowBuf, fieldLength, null);
    }
    
    @Override
    public byte decodeByte(final ColumnDecoder[] metadataList, final MutableInt fieldIndex, final StandardReadableByteBuf rowBuf, final MutableInt fieldLength) throws SQLException {
        return metadataList[fieldIndex.get()].decodeByteText(rowBuf, fieldLength);
    }
    
    @Override
    public boolean decodeBoolean(final ColumnDecoder[] metadataList, final MutableInt fieldIndex, final StandardReadableByteBuf rowBuf, final MutableInt fieldLength) throws SQLException {
        return metadataList[fieldIndex.get()].decodeBooleanText(rowBuf, fieldLength);
    }
    
    @Override
    public Date decodeDate(final ColumnDecoder[] metadataList, final MutableInt fieldIndex, final StandardReadableByteBuf rowBuf, final MutableInt fieldLength, final Calendar cal) throws SQLException {
        return metadataList[fieldIndex.get()].decodeDateText(rowBuf, fieldLength, cal);
    }
    
    @Override
    public Time decodeTime(final ColumnDecoder[] metadataList, final MutableInt fieldIndex, final StandardReadableByteBuf rowBuf, final MutableInt fieldLength, final Calendar cal) throws SQLException {
        return metadataList[fieldIndex.get()].decodeTimeText(rowBuf, fieldLength, cal);
    }
    
    @Override
    public Timestamp decodeTimestamp(final ColumnDecoder[] metadataList, final MutableInt fieldIndex, final StandardReadableByteBuf rowBuf, final MutableInt fieldLength, final Calendar cal) throws SQLException {
        return metadataList[fieldIndex.get()].decodeTimestampText(rowBuf, fieldLength, cal);
    }
    
    @Override
    public short decodeShort(final ColumnDecoder[] metadataList, final MutableInt fieldIndex, final StandardReadableByteBuf rowBuf, final MutableInt fieldLength) throws SQLException {
        return metadataList[fieldIndex.get()].decodeShortText(rowBuf, fieldLength);
    }
    
    @Override
    public int decodeInt(final ColumnDecoder[] metadataList, final MutableInt fieldIndex, final StandardReadableByteBuf rowBuf, final MutableInt fieldLength) throws SQLException {
        return metadataList[fieldIndex.get()].decodeIntText(rowBuf, fieldLength);
    }
    
    @Override
    public long decodeLong(final ColumnDecoder[] metadataList, final MutableInt fieldIndex, final StandardReadableByteBuf rowBuf, final MutableInt fieldLength) throws SQLException {
        return metadataList[fieldIndex.get()].decodeLongText(rowBuf, fieldLength);
    }
    
    @Override
    public float decodeFloat(final ColumnDecoder[] metadataList, final MutableInt fieldIndex, final StandardReadableByteBuf rowBuf, final MutableInt fieldLength) throws SQLException {
        return metadataList[fieldIndex.get()].decodeFloatText(rowBuf, fieldLength);
    }
    
    @Override
    public double decodeDouble(final ColumnDecoder[] metadataList, final MutableInt fieldIndex, final StandardReadableByteBuf rowBuf, final MutableInt fieldLength) throws SQLException {
        return metadataList[fieldIndex.get()].decodeDoubleText(rowBuf, fieldLength);
    }
    
    @Override
    public boolean wasNull(final byte[] nullBitmap, final MutableInt fieldIndex, final MutableInt fieldLength) {
        return fieldLength.get() == -1;
    }
    
    @Override
    public int setPosition(final int newIndex, final MutableInt fieldIndex, final int maxIndex, final StandardReadableByteBuf rowBuf, final byte[] nullBitmap, final ColumnDecoder[] metadataList) {
        if (fieldIndex.get() >= newIndex) {
            fieldIndex.set(0);
            rowBuf.pos(0);
        }
        else {
            fieldIndex.incrementAndGet();
        }
        while (fieldIndex.get() < newIndex) {
            rowBuf.skipLengthEncoded();
            fieldIndex.incrementAndGet();
        }
        final byte len = rowBuf.buf[rowBuf.pos++];
        switch (len) {
            case -5: {
                return -1;
            }
            case -4: {
                return rowBuf.readUnsignedShort();
            }
            case -3: {
                return rowBuf.readUnsignedMedium();
            }
            case -2: {
                final int fieldLength = (int)rowBuf.readUnsignedInt();
                rowBuf.skip(4);
                return fieldLength;
            }
            default: {
                return len & 0xFF;
            }
        }
    }
}

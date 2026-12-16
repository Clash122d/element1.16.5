// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client;

import java.sql.Timestamp;
import java.sql.Time;
import java.sql.Date;
import java.util.Calendar;
import java.sql.SQLDataException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.util.MutableInt;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.Configuration;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.impl.StandardReadableByteBuf;
import java.nio.charset.StandardCharsets;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.column.UuidColumn;

public interface ColumnDecoder extends Column
{
    default ColumnDecoder decodeStd(final ReadableByteBuf buf) {
        final int[] stringPos = { buf.skipIdentifier(), buf.skipIdentifier(), buf.skipIdentifier(), buf.skipIdentifier(), buf.skipIdentifier() };
        buf.skipIdentifier();
        buf.skip();
        final short charset = buf.readShort();
        final int length = buf.readInt();
        final DataType dataType = DataType.of(buf.readUnsignedByte());
        final int flags = buf.readUnsignedShort();
        final byte decimals = buf.readByte();
        final DataType.ColumnConstructor constructor = ((flags & 0x20) == 0x0) ? dataType.getColumnConstructor() : dataType.getUnsignedColumnConstructor();
        return constructor.create(buf, charset, length, dataType, decimals, flags, stringPos, null, null);
    }
    
    default ColumnDecoder decode(final ReadableByteBuf buf) {
        final int[] stringPos = { buf.skipIdentifier(), buf.skipIdentifier(), buf.skipIdentifier(), buf.skipIdentifier(), buf.skipIdentifier() };
        buf.skipIdentifier();
        String extTypeName = null;
        String extTypeFormat = null;
        if (buf.readByte() != 0) {
            buf.pos(buf.pos() - 1);
            final ReadableByteBuf subPacket = buf.readLengthBuffer();
            while (subPacket.readableBytes() > 0) {
                switch (subPacket.readByte()) {
                    case 0: {
                        extTypeName = subPacket.readAscii(subPacket.readLength());
                        continue;
                    }
                    case 1: {
                        extTypeFormat = subPacket.readAscii(subPacket.readLength());
                        continue;
                    }
                    default: {
                        subPacket.skip(subPacket.readLength());
                        continue;
                    }
                }
            }
        }
        buf.skip();
        final short charset = buf.readShort();
        final int length = buf.readInt();
        final DataType dataType = DataType.of(buf.readUnsignedByte());
        final int flags = buf.readUnsignedShort();
        final byte decimals = buf.readByte();
        final DataType.ColumnConstructor constructor = (extTypeName != null && extTypeName.equals("uuid")) ? UuidColumn::new : (((flags & 0x20) == 0x0) ? dataType.getColumnConstructor() : dataType.getUnsignedColumnConstructor());
        return constructor.create(buf, charset, length, dataType, decimals, flags, stringPos, extTypeName, extTypeFormat);
    }
    
    default ColumnDecoder create(final String name, final DataType type, final int flags) {
        final byte[] nameBytes = name.getBytes(StandardCharsets.UTF_8);
        final byte[] arr = new byte[9 + 2 * nameBytes.length];
        arr[0] = 3;
        arr[1] = 68;
        arr[2] = 69;
        arr[3] = 70;
        final int[] stringPos = { 4, 5, 6, 0, 0 };
        int pos = 7;
        for (int i = 0; i < 2; ++i) {
            stringPos[i + 3] = pos;
            arr[pos++] = (byte)nameBytes.length;
            System.arraycopy(nameBytes, 0, arr, pos, nameBytes.length);
            pos += nameBytes.length;
        }
        int len = 0;
        switch (type) {
            case VARCHAR:
            case VARSTRING: {
                len = 192;
                break;
            }
            case SMALLINT: {
                len = 5;
                break;
            }
            case NULL: {
                len = 0;
                break;
            }
            default: {
                len = 1;
                break;
            }
        }
        final DataType.ColumnConstructor constructor = ((flags & 0x20) == 0x0) ? type.getColumnConstructor() : type.getUnsignedColumnConstructor();
        return constructor.create(new StandardReadableByteBuf(arr, arr.length), 33, len, type, (byte)0, flags, stringPos, null, null);
    }
    
    String defaultClassname(final Configuration p0);
    
    int getColumnType(final Configuration p0);
    
    String getColumnTypeName(final Configuration p0);
    
    default int getPrecision() {
        return (int)this.getColumnLength();
    }
    
    Object getDefaultText(final ReadableByteBuf p0, final MutableInt p1, final Context p2) throws SQLDataException;
    
    Object getDefaultBinary(final ReadableByteBuf p0, final MutableInt p1, final Context p2) throws SQLDataException;
    
    String decodeStringText(final ReadableByteBuf p0, final MutableInt p1, final Calendar p2, final Context p3) throws SQLDataException;
    
    String decodeStringBinary(final ReadableByteBuf p0, final MutableInt p1, final Calendar p2, final Context p3) throws SQLDataException;
    
    byte decodeByteText(final ReadableByteBuf p0, final MutableInt p1) throws SQLDataException;
    
    byte decodeByteBinary(final ReadableByteBuf p0, final MutableInt p1) throws SQLDataException;
    
    Date decodeDateText(final ReadableByteBuf p0, final MutableInt p1, final Calendar p2, final Context p3) throws SQLDataException;
    
    Date decodeDateBinary(final ReadableByteBuf p0, final MutableInt p1, final Calendar p2, final Context p3) throws SQLDataException;
    
    Time decodeTimeText(final ReadableByteBuf p0, final MutableInt p1, final Calendar p2, final Context p3) throws SQLDataException;
    
    Time decodeTimeBinary(final ReadableByteBuf p0, final MutableInt p1, final Calendar p2, final Context p3) throws SQLDataException;
    
    Timestamp decodeTimestampText(final ReadableByteBuf p0, final MutableInt p1, final Calendar p2, final Context p3) throws SQLDataException;
    
    Timestamp decodeTimestampBinary(final ReadableByteBuf p0, final MutableInt p1, final Calendar p2, final Context p3) throws SQLDataException;
    
    boolean decodeBooleanText(final ReadableByteBuf p0, final MutableInt p1) throws SQLDataException;
    
    boolean decodeBooleanBinary(final ReadableByteBuf p0, final MutableInt p1) throws SQLDataException;
    
    short decodeShortText(final ReadableByteBuf p0, final MutableInt p1) throws SQLDataException;
    
    short decodeShortBinary(final ReadableByteBuf p0, final MutableInt p1) throws SQLDataException;
    
    int decodeIntText(final ReadableByteBuf p0, final MutableInt p1) throws SQLDataException;
    
    int decodeIntBinary(final ReadableByteBuf p0, final MutableInt p1) throws SQLDataException;
    
    long decodeLongText(final ReadableByteBuf p0, final MutableInt p1) throws SQLDataException;
    
    long decodeLongBinary(final ReadableByteBuf p0, final MutableInt p1) throws SQLDataException;
    
    float decodeFloatText(final ReadableByteBuf p0, final MutableInt p1) throws SQLDataException;
    
    float decodeFloatBinary(final ReadableByteBuf p0, final MutableInt p1) throws SQLDataException;
    
    double decodeDoubleText(final ReadableByteBuf p0, final MutableInt p1) throws SQLDataException;
    
    double decodeDoubleBinary(final ReadableByteBuf p0, final MutableInt p1) throws SQLDataException;
    
    ColumnDecoder useAliasAsName();
}

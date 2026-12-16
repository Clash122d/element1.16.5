// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.codec;

import java.sql.SQLException;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.Writer;
import java.sql.SQLDataException;
import java.io.ByteArrayInputStream;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Context;
import java.util.Calendar;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.util.MutableInt;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ReadableByteBuf;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ColumnDecoder;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.DataType;
import java.util.EnumSet;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.Codec;

public class StreamCodec implements Codec<InputStream>
{
    public static final StreamCodec INSTANCE;
    private static final EnumSet<DataType> COMPATIBLE_TYPES;
    
    @Override
    public String className() {
        return InputStream.class.getName();
    }
    
    @Override
    public boolean canDecode(final ColumnDecoder column, final Class<?> type) {
        return StreamCodec.COMPATIBLE_TYPES.contains(column.getType()) && type.isAssignableFrom(InputStream.class);
    }
    
    @Override
    public InputStream decodeText(final ReadableByteBuf buf, final MutableInt length, final ColumnDecoder column, final Calendar cal, final Context context) throws SQLDataException {
        switch (column.getType()) {
            case STRING:
            case VARCHAR:
            case VARSTRING:
            case BLOB:
            case TINYBLOB:
            case MEDIUMBLOB:
            case LONGBLOB: {
                final ByteArrayInputStream is = new ByteArrayInputStream(buf.buf(), buf.pos(), length.get());
                buf.skip(length.get());
                return is;
            }
            default: {
                buf.skip(length.get());
                throw new SQLDataException(String.format("Data type %s cannot be decoded as Stream", column.getType()));
            }
        }
    }
    
    @Override
    public InputStream decodeBinary(final ReadableByteBuf buf, final MutableInt length, final ColumnDecoder column, final Calendar cal, final Context context) throws SQLDataException {
        switch (column.getType()) {
            case STRING:
            case VARCHAR:
            case VARSTRING:
            case BLOB:
            case TINYBLOB:
            case MEDIUMBLOB:
            case LONGBLOB: {
                final ByteArrayInputStream is = new ByteArrayInputStream(buf.buf(), buf.pos(), length.get());
                buf.skip(length.get());
                return is;
            }
            default: {
                buf.skip(length.get());
                throw new SQLDataException(String.format("Data type %s cannot be decoded as Stream", column.getType()));
            }
        }
    }
    
    @Override
    public boolean canEncode(final Object value) {
        return value instanceof InputStream;
    }
    
    @Override
    public void encodeText(final Writer encoder, final Context context, final Object value, final Calendar cal, Long maxLen) throws IOException {
        encoder.writeBytes(ByteArrayCodec.BINARY_PREFIX);
        final byte[] array = new byte[4096];
        final InputStream stream = (InputStream)value;
        if (maxLen == null) {
            int len;
            while ((len = stream.read(array)) > 0) {
                encoder.writeBytesEscaped(array, len, (context.getServerStatus() & 0x200) != 0x0);
            }
        }
        else {
            int len;
            while ((len = stream.read(array)) > 0 && maxLen > 0L) {
                encoder.writeBytesEscaped(array, Math.min(len, maxLen.intValue()), (context.getServerStatus() & 0x200) != 0x0);
                maxLen -= (Long)len;
            }
        }
        encoder.writeByte(39);
    }
    
    @Override
    public void encodeBinary(final Writer encoder, final Context context, final Object value, final Calendar cal, final Long maxLength) throws IOException {
        byte[] blobBytes = new byte[4096];
        int pos = 0;
        final byte[] array = new byte[4096];
        final InputStream stream = (InputStream)value;
        if (maxLength == null) {
            int len;
            while ((len = stream.read(array)) > 0) {
                if (blobBytes.length - pos < len) {
                    final byte[] newBlobBytes = new byte[blobBytes.length + 65536];
                    System.arraycopy(blobBytes, 0, newBlobBytes, 0, blobBytes.length);
                    blobBytes = newBlobBytes;
                }
                System.arraycopy(array, 0, blobBytes, pos, len);
                pos += len;
            }
        }
        else {
            int len;
            for (long remainingLen = maxLength; (len = stream.read(array)) > 0 && remainingLen > 0L; remainingLen -= len) {
                len = Math.min((int)remainingLen, len);
                if (blobBytes.length - pos < len) {
                    final byte[] newBlobBytes2 = new byte[blobBytes.length + 65536];
                    System.arraycopy(blobBytes, 0, newBlobBytes2, 0, blobBytes.length);
                    blobBytes = newBlobBytes2;
                }
                System.arraycopy(array, 0, blobBytes, pos, len);
                pos += len;
            }
        }
        encoder.writeLength(pos);
        encoder.writeBytes(blobBytes, 0, pos);
    }
    
    @Override
    public void encodeLongData(final Writer encoder, final InputStream value, final Long maxLength) throws IOException {
        final byte[] array = new byte[4096];
        if (maxLength == null) {
            int len;
            while ((len = value.read(array)) > 0) {
                encoder.writeBytes(array, 0, len);
            }
        }
        else {
            int len;
            for (long maxLen = maxLength; (len = value.read(array)) > 0 && maxLen > 0L; maxLen -= len) {
                encoder.writeBytes(array, 0, Math.min(len, (int)maxLen));
            }
        }
    }
    
    @Override
    public byte[] encodeData(final InputStream value, final Long maxLength) throws IOException {
        final ByteArrayOutputStream bb = new ByteArrayOutputStream();
        final byte[] array = new byte[4096];
        if (maxLength == null) {
            int len;
            while ((len = value.read(array)) > 0) {
                bb.write(array, 0, len);
            }
        }
        else {
            int len;
            for (long maxLen = maxLength; (len = value.read(array)) > 0 && maxLen > 0L; maxLen -= len) {
                bb.write(array, 0, Math.min(len, (int)maxLen));
            }
        }
        return bb.toByteArray();
    }
    
    @Override
    public int getBinaryEncodeType() {
        return DataType.BLOB.get();
    }
    
    @Override
    public boolean canEncodeLongData() {
        return true;
    }
    
    static {
        INSTANCE = new StreamCodec();
        COMPATIBLE_TYPES = EnumSet.of(DataType.VARCHAR, new DataType[] { DataType.VARSTRING, DataType.STRING, DataType.BLOB, DataType.TINYBLOB, DataType.MEDIUMBLOB, DataType.LONGBLOB });
    }
}

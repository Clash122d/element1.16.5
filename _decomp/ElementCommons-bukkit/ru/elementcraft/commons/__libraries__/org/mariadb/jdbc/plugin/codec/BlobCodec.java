// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.codec;

import java.io.ByteArrayOutputStream;
import java.sql.SQLException;
import java.io.IOException;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.Writer;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.MariaDbBlob;
import java.sql.SQLDataException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Context;
import java.util.Calendar;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.util.MutableInt;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ReadableByteBuf;
import java.sql.Clob;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ColumnDecoder;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.DataType;
import java.util.EnumSet;
import java.sql.Blob;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.Codec;

public class BlobCodec implements Codec<Blob>
{
    public static final BlobCodec INSTANCE;
    private static final EnumSet<DataType> COMPATIBLE_TYPES;
    
    @Override
    public String className() {
        return Blob.class.getName();
    }
    
    @Override
    public boolean canDecode(final ColumnDecoder column, final Class<?> type) {
        return BlobCodec.COMPATIBLE_TYPES.contains(column.getType()) && type.isAssignableFrom(Blob.class);
    }
    
    @Override
    public boolean canEncode(final Object value) {
        return value instanceof Blob && !(value instanceof Clob);
    }
    
    @Override
    public Blob decodeText(final ReadableByteBuf buf, final MutableInt length, final ColumnDecoder column, final Calendar cal, final Context context) throws SQLDataException {
        switch (column.getType()) {
            case STRING:
            case VARCHAR:
            case VARSTRING:
            case BIT:
            case TINYBLOB:
            case MEDIUMBLOB:
            case LONGBLOB:
            case BLOB:
            case GEOMETRY: {
                return buf.readBlob(length.get());
            }
            default: {
                buf.skip(length.get());
                throw new SQLDataException(String.format("Data type %s cannot be decoded as Blob", column.getType()));
            }
        }
    }
    
    @Override
    public Blob decodeBinary(final ReadableByteBuf buf, final MutableInt length, final ColumnDecoder column, final Calendar cal, final Context context) throws SQLDataException {
        switch (column.getType()) {
            case STRING:
            case VARCHAR:
            case VARSTRING:
            case BIT:
            case TINYBLOB:
            case MEDIUMBLOB:
            case LONGBLOB:
            case BLOB:
            case GEOMETRY: {
                buf.skip(length.get());
                return new MariaDbBlob(buf.buf(), buf.pos() - length.get(), length.get());
            }
            default: {
                buf.skip(length.get());
                throw new SQLDataException(String.format("Data type %s cannot be decoded as Blob", column.getType()));
            }
        }
    }
    
    @Override
    public void encodeText(final Writer encoder, final Context context, final Object value, final Calendar cal, final Long maxLength) throws IOException, SQLException {
        encoder.writeBytes(ByteArrayCodec.BINARY_PREFIX);
        final byte[] array = new byte[4096];
        final InputStream is = ((Blob)value).getBinaryStream();
        if (maxLength == null) {
            int len;
            while ((len = is.read(array)) > 0) {
                encoder.writeBytesEscaped(array, len, (context.getServerStatus() & 0x200) != 0x0);
            }
        }
        else {
            int len;
            for (long maxLen = maxLength; maxLen > 0L && (len = is.read(array)) > 0; maxLen -= len) {
                encoder.writeBytesEscaped(array, Math.min(len, (int)maxLen), (context.getServerStatus() & 0x200) != 0x0);
            }
        }
        encoder.writeByte(39);
    }
    
    @Override
    public void encodeBinary(final Writer encoder, final Context context, final Object value, final Calendar cal, final Long maxLength) throws IOException, SQLException {
        final InputStream is = ((Blob)value).getBinaryStream();
        try {
            long length = ((Blob)value).length();
            if (maxLength != null) {
                length = Math.min(maxLength, length);
            }
            encoder.writeLength(length);
            final byte[] array = new byte[4096];
            long remainingLen = length;
            int len;
            while ((len = is.read(array)) > 0) {
                encoder.writeBytes(array, 0, Math.min((int)remainingLen, len));
                remainingLen -= len;
                if (remainingLen < 0L) {
                    break;
                }
            }
        }
        catch (final SQLException sqle) {
            final byte[] val = this.encode(is, maxLength);
            encoder.writeLength(val.length);
            encoder.writeBytes(val, 0, val.length);
        }
    }
    
    @Override
    public void encodeLongData(final Writer encoder, final Blob value, final Long maxLength) throws IOException, SQLException {
        final byte[] array = new byte[4096];
        final InputStream is = value.getBinaryStream();
        if (maxLength == null) {
            int len;
            while ((len = is.read(array)) > 0) {
                encoder.writeBytes(array, 0, len);
            }
        }
        else {
            int len2;
            for (long maxLen = maxLength; maxLen > 0L && (len2 = is.read(array)) > 0; maxLen -= len2) {
                encoder.writeBytes(array, 0, Math.min(len2, (int)maxLen));
            }
        }
    }
    
    @Override
    public byte[] encodeData(final Blob value, final Long maxLength) throws IOException, SQLException {
        return this.encode(value.getBinaryStream(), maxLength);
    }
    
    private byte[] encode(final InputStream is, final Long maxLength) throws IOException {
        final ByteArrayOutputStream bb = new ByteArrayOutputStream();
        final byte[] array = new byte[4096];
        if (maxLength == null) {
            int len;
            while ((len = is.read(array)) > 0) {
                bb.write(array, 0, len);
            }
        }
        else {
            int len2;
            for (long maxLen = maxLength; maxLen > 0L && (len2 = is.read(array)) > 0; maxLen -= len2) {
                bb.write(array, 0, Math.min(len2, (int)maxLen));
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
        INSTANCE = new BlobCodec();
        COMPATIBLE_TYPES = EnumSet.of(DataType.BIT, new DataType[] { DataType.BLOB, DataType.TINYBLOB, DataType.MEDIUMBLOB, DataType.LONGBLOB, DataType.STRING, DataType.VARSTRING, DataType.VARCHAR });
    }
}

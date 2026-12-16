// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.codec;

import java.sql.SQLException;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.Writer;
import java.io.StringReader;
import java.sql.SQLDataException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Context;
import java.util.Calendar;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.util.MutableInt;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ReadableByteBuf;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ColumnDecoder;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.DataType;
import java.util.EnumSet;
import java.io.Reader;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.Codec;

public class ReaderCodec implements Codec<Reader>
{
    public static final ReaderCodec INSTANCE;
    private static final EnumSet<DataType> COMPATIBLE_TYPES;
    
    @Override
    public boolean canDecode(final ColumnDecoder column, final Class<?> type) {
        return ReaderCodec.COMPATIBLE_TYPES.contains(column.getType()) && type.isAssignableFrom(Reader.class);
    }
    
    @Override
    public String className() {
        return Reader.class.getName();
    }
    
    @Override
    public Reader decodeText(final ReadableByteBuf buf, final MutableInt length, final ColumnDecoder column, final Calendar cal, final Context context) throws SQLDataException {
        switch (column.getType()) {
            case BLOB:
            case TINYBLOB:
            case MEDIUMBLOB:
            case LONGBLOB: {
                if (column.isBinary()) {
                    buf.skip(length.get());
                    throw new SQLDataException(String.format("Data type %s cannot be decoded as Reader", column.getType()));
                }
                return new StringReader(buf.readString(length.get()));
            }
            case STRING:
            case VARCHAR:
            case VARSTRING: {
                return new StringReader(buf.readString(length.get()));
            }
            default: {
                buf.skip(length.get());
                throw new SQLDataException(String.format("Data type %s cannot be decoded as Reader", column.getType()));
            }
        }
    }
    
    @Override
    public Reader decodeBinary(final ReadableByteBuf buf, final MutableInt length, final ColumnDecoder column, final Calendar cal, final Context context) throws SQLDataException {
        return this.decodeText(buf, length, column, cal, context);
    }
    
    @Override
    public boolean canEncode(final Object value) {
        return value instanceof Reader;
    }
    
    @Override
    public void encodeText(final Writer encoder, final Context context, final Object val, final Calendar cal, Long maxLen) throws IOException {
        final Reader reader = (Reader)val;
        encoder.writeByte(39);
        final char[] buf = new char[4096];
        if (maxLen == null) {
            int len;
            while ((len = reader.read(buf)) >= 0) {
                final byte[] data = new String(buf, 0, len).getBytes(StandardCharsets.UTF_8);
                encoder.writeBytesEscaped(data, data.length, (context.getServerStatus() & 0x200) != 0x0);
            }
        }
        else {
            int len;
            while ((len = reader.read(buf)) >= 0) {
                final byte[] data = new String(buf, 0, Math.min(len, maxLen.intValue())).getBytes(StandardCharsets.UTF_8);
                maxLen -= (Long)len;
                encoder.writeBytesEscaped(data, data.length, (context.getServerStatus() & 0x200) != 0x0);
            }
        }
        encoder.writeByte(39);
    }
    
    @Override
    public void encodeBinary(final Writer encoder, final Context context, final Object val, final Calendar cal, final Long maxLength) throws IOException {
        byte[] clobBytes = new byte[4096];
        int pos = 0;
        final char[] buf = new char[4096];
        final Reader reader = (Reader)val;
        int len;
        for (long maxLen = (maxLength != null) ? maxLength : Long.MAX_VALUE; maxLen > 0L && (len = reader.read(buf)) > 0; maxLen -= len) {
            final byte[] data = new String(buf, 0, (int)Math.min(len, maxLen)).getBytes(StandardCharsets.UTF_8);
            if (clobBytes.length - pos < data.length) {
                final byte[] newBlobBytes = new byte[clobBytes.length + 65536];
                System.arraycopy(clobBytes, 0, newBlobBytes, 0, pos);
                clobBytes = newBlobBytes;
            }
            System.arraycopy(data, 0, clobBytes, pos, data.length);
            pos += data.length;
        }
        encoder.writeLength(pos);
        encoder.writeBytes(clobBytes, 0, pos);
    }
    
    @Override
    public void encodeLongData(final Writer encoder, final Reader reader, final Long maxLength) throws IOException {
        final char[] buf = new char[4096];
        int len;
        for (long maxLen = (maxLength != null) ? maxLength : Long.MAX_VALUE; maxLen > 0L && (len = reader.read(buf)) >= 0; maxLen -= len) {
            final byte[] data = new String(buf, 0, (int)Math.min(len, maxLen)).getBytes(StandardCharsets.UTF_8);
            encoder.writeBytes(data, 0, data.length);
        }
    }
    
    @Override
    public byte[] encodeData(final Reader reader, final Long maxLength) throws IOException {
        final ByteArrayOutputStream bb = new ByteArrayOutputStream();
        final char[] buf = new char[4096];
        int len;
        for (long maxLen = (maxLength != null) ? maxLength : Long.MAX_VALUE; maxLen > 0L && (len = reader.read(buf)) >= 0; maxLen -= len) {
            final byte[] data = new String(buf, 0, (int)Math.min(len, maxLen)).getBytes(StandardCharsets.UTF_8);
            bb.write(data, 0, data.length);
        }
        return bb.toByteArray();
    }
    
    @Override
    public int getBinaryEncodeType() {
        return DataType.VARSTRING.get();
    }
    
    @Override
    public boolean canEncodeLongData() {
        return true;
    }
    
    static {
        INSTANCE = new ReaderCodec();
        COMPATIBLE_TYPES = EnumSet.of(DataType.STRING, new DataType[] { DataType.VARCHAR, DataType.VARSTRING, DataType.BLOB, DataType.TINYBLOB, DataType.MEDIUMBLOB, DataType.LONGBLOB });
    }
}

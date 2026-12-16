// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.codec;

import java.io.ByteArrayOutputStream;
import java.sql.SQLException;
import java.io.IOException;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.Writer;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.MariaDbClob;
import java.sql.SQLDataException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Context;
import java.util.Calendar;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.util.MutableInt;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ReadableByteBuf;
import java.sql.NClob;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ColumnDecoder;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.DataType;
import java.util.EnumSet;
import java.sql.Clob;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.Codec;

public class ClobCodec implements Codec<Clob>
{
    public static final ClobCodec INSTANCE;
    private static final EnumSet<DataType> COMPATIBLE_TYPES;
    
    @Override
    public String className() {
        return Clob.class.getName();
    }
    
    @Override
    public boolean canDecode(final ColumnDecoder column, final Class<?> type) {
        return ClobCodec.COMPATIBLE_TYPES.contains(column.getType()) && (type.isAssignableFrom(Clob.class) || type.isAssignableFrom(NClob.class));
    }
    
    @Override
    public boolean canEncode(final Object value) {
        return value instanceof Clob;
    }
    
    @Override
    public Clob decodeText(final ReadableByteBuf buf, final MutableInt length, final ColumnDecoder column, final Calendar cal, final Context context) throws SQLDataException {
        return this.getClob(buf, length, column);
    }
    
    private Clob getClob(final ReadableByteBuf buf, final MutableInt length, final ColumnDecoder column) throws SQLDataException {
        switch (column.getType()) {
            case BLOB:
            case TINYBLOB:
            case MEDIUMBLOB:
            case LONGBLOB: {
                if (column.isBinary()) {
                    buf.skip(length.get());
                    throw new SQLDataException(String.format("Data type %s cannot be decoded as Clob", column.getType()));
                }
            }
            case STRING:
            case VARCHAR:
            case VARSTRING: {
                final Clob clob = new MariaDbClob(buf.buf(), buf.pos(), length.get());
                buf.skip(length.get());
                return clob;
            }
            default: {
                buf.skip(length.get());
                throw new SQLDataException(String.format("Data type %s cannot be decoded as Clob", column.getType()));
            }
        }
    }
    
    @Override
    public Clob decodeBinary(final ReadableByteBuf buf, final MutableInt length, final ColumnDecoder column, final Calendar cal, final Context context) throws SQLDataException {
        return this.getClob(buf, length, column);
    }
    
    @Override
    public void encodeText(final Writer encoder, final Context context, final Object value, final Calendar cal, final Long maxLength) throws IOException, SQLException {
        final Reader reader = ((Clob)value).getCharacterStream();
        final char[] buf = new char[4096];
        long remainingLen = (maxLength == null) ? Long.MAX_VALUE : maxLength;
        encoder.writeByte(39);
        int len;
        while (remainingLen > 0L && (len = reader.read(buf)) >= 0) {
            final byte[] data = new String(buf, 0, (int)Math.min(len, remainingLen)).getBytes(StandardCharsets.UTF_8);
            encoder.writeBytesEscaped(data, data.length, (context.getServerStatus() & 0x200) != 0x0);
            remainingLen -= len;
        }
        encoder.writeByte(39);
    }
    
    @Override
    public void encodeBinary(final Writer encoder, final Context context, final Object value, final Calendar cal, final Long maxLength) throws IOException, SQLException {
        final Reader reader = ((Clob)value).getCharacterStream();
        byte[] clobBytes = new byte[4096];
        int pos = 0;
        final char[] buf = new char[4096];
        int len;
        for (long remainingLen = (maxLength == null) ? Long.MAX_VALUE : maxLength; remainingLen > 0L && (len = reader.read(buf)) > 0; remainingLen -= len) {
            final byte[] data = new String(buf, 0, (int)Math.min(len, remainingLen)).getBytes(StandardCharsets.UTF_8);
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
    public void encodeLongData(final Writer encoder, final Clob value, final Long maxLength) throws IOException, SQLException {
        final Reader reader = value.getCharacterStream();
        final char[] buf = new char[4096];
        int len;
        for (long remainingLen = (maxLength == null) ? Long.MAX_VALUE : maxLength; remainingLen > 0L && (len = reader.read(buf)) > 0; remainingLen -= len) {
            final byte[] data = new String(buf, 0, (int)Math.min(len, remainingLen)).getBytes(StandardCharsets.UTF_8);
            encoder.writeBytes(data, 0, data.length);
        }
    }
    
    @Override
    public byte[] encodeData(final Clob value, final Long maxLength) throws IOException, SQLException {
        final ByteArrayOutputStream bb = new ByteArrayOutputStream();
        final Reader reader = value.getCharacterStream();
        final char[] buf = new char[4096];
        int len;
        for (long remainingLen = (maxLength == null) ? Long.MAX_VALUE : maxLength; remainingLen > 0L && (len = reader.read(buf)) > 0; remainingLen -= len) {
            final byte[] data = new String(buf, 0, (int)Math.min(len, remainingLen)).getBytes(StandardCharsets.UTF_8);
            bb.write(data, 0, data.length);
        }
        return bb.toByteArray();
    }
    
    @Override
    public boolean canEncodeLongData() {
        return true;
    }
    
    @Override
    public int getBinaryEncodeType() {
        return DataType.VARSTRING.get();
    }
    
    static {
        INSTANCE = new ClobCodec();
        COMPATIBLE_TYPES = EnumSet.of(DataType.VARCHAR, new DataType[] { DataType.VARSTRING, DataType.STRING, DataType.BLOB, DataType.TINYBLOB, DataType.MEDIUMBLOB, DataType.LONGBLOB });
    }
}

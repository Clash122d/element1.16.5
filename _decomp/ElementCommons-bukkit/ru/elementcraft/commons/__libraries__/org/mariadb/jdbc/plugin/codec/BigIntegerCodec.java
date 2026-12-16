// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.codec;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.Writer;
import java.sql.SQLDataException;
import java.math.BigDecimal;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Context;
import java.util.Calendar;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.util.MutableInt;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ReadableByteBuf;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ColumnDecoder;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.DataType;
import java.util.EnumSet;
import java.math.BigInteger;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.Codec;

public class BigIntegerCodec implements Codec<BigInteger>
{
    public static final BigIntegerCodec INSTANCE;
    private static final EnumSet<DataType> COMPATIBLE_TYPES;
    
    @Override
    public String className() {
        return BigInteger.class.getName();
    }
    
    @Override
    public boolean canDecode(final ColumnDecoder column, final Class<?> type) {
        return BigIntegerCodec.COMPATIBLE_TYPES.contains(column.getType()) && type.isAssignableFrom(BigInteger.class);
    }
    
    @Override
    public boolean canEncode(final Object value) {
        return value instanceof BigInteger;
    }
    
    @Override
    public BigInteger decodeText(final ReadableByteBuf buf, final MutableInt length, final ColumnDecoder column, final Calendar cal, final Context context) throws SQLDataException {
        switch (column.getType()) {
            case FLOAT:
            case DOUBLE:
            case DECIMAL:
            case OLDDECIMAL: {
                return new BigDecimal(buf.readAscii(length.get())).toBigInteger();
            }
            case BLOB:
            case TINYBLOB:
            case MEDIUMBLOB:
            case LONGBLOB: {
                if (column.isBinary()) {
                    buf.skip(length.get());
                    throw new SQLDataException(String.format("Data type %s cannot be decoded as BigInteger", column.getType()));
                }
            }
            case VARCHAR:
            case VARSTRING:
            case STRING: {
                final String str2 = buf.readString(length.get());
                try {
                    return new BigDecimal(str2).toBigInteger();
                }
                catch (final NumberFormatException nfe) {
                    throw new SQLDataException(String.format("value '%s' cannot be decoded as BigInteger", str2));
                }
            }
            case BIT: {
                long result = 0L;
                for (int i = 0; i < length.get(); ++i) {
                    final byte b = buf.readByte();
                    result = (result << 8) + (b & 0xFF);
                }
                return BigInteger.valueOf(result);
            }
            case TINYINT:
            case SMALLINT:
            case MEDIUMINT:
            case INTEGER:
            case BIGINT:
            case YEAR: {
                return new BigInteger(buf.readAscii(length.get()));
            }
            default: {
                buf.skip(length.get());
                throw new SQLDataException(String.format("Data type %s cannot be decoded as BigInteger", column.getType()));
            }
        }
    }
    
    @Override
    public BigInteger decodeBinary(final ReadableByteBuf buf, final MutableInt length, final ColumnDecoder column, final Calendar cal, final Context context) throws SQLDataException {
        switch (column.getType()) {
            case BIT: {
                long result = 0L;
                for (int i = 0; i < length.get(); ++i) {
                    final byte b = buf.readByte();
                    result = (result << 8) + (b & 0xFF);
                }
                return BigInteger.valueOf(result);
            }
            case TINYINT: {
                if (!column.isSigned()) {
                    return BigInteger.valueOf(buf.readUnsignedByte());
                }
                return BigInteger.valueOf(buf.readByte());
            }
            case SMALLINT:
            case YEAR: {
                if (!column.isSigned()) {
                    return BigInteger.valueOf(buf.readUnsignedShort());
                }
                return BigInteger.valueOf(buf.readShort());
            }
            case MEDIUMINT: {
                if (!column.isSigned()) {
                    final int val = buf.readUnsignedMedium();
                    buf.skip();
                    return BigInteger.valueOf(val);
                }
                return BigInteger.valueOf(buf.readInt());
            }
            case INTEGER: {
                if (!column.isSigned()) {
                    return BigInteger.valueOf(buf.readUnsignedInt());
                }
                return BigInteger.valueOf(buf.readInt());
            }
            case FLOAT: {
                return BigDecimal.valueOf(buf.readFloat()).toBigInteger();
            }
            case DOUBLE: {
                return BigDecimal.valueOf(buf.readDouble()).toBigInteger();
            }
            case DECIMAL: {
                return new BigDecimal(buf.readAscii(length.get())).toBigInteger();
            }
            case BIGINT: {
                if (column.isSigned()) {
                    return BigInteger.valueOf(buf.readLong());
                }
                final byte[] bb = new byte[8];
                for (int j = 7; j >= 0; --j) {
                    bb[j] = buf.readByte();
                }
                return new BigInteger(1, bb);
            }
            case BLOB:
            case TINYBLOB:
            case MEDIUMBLOB:
            case LONGBLOB: {
                if (column.isBinary()) {
                    buf.skip(length.get());
                    throw new SQLDataException(String.format("Data type %s cannot be decoded as BigInteger", column.getType()));
                }
            }
            case VARCHAR:
            case VARSTRING:
            case STRING: {
                final String str = buf.readString(length.get());
                try {
                    return new BigInteger(str);
                }
                catch (final NumberFormatException nfe) {
                    throw new SQLDataException(String.format("value '%s' cannot be decoded as BigInteger", str));
                }
                break;
            }
        }
        buf.skip(length.get());
        throw new SQLDataException(String.format("Data type %s cannot be decoded as BigInteger", column.getType()));
    }
    
    @Override
    public void encodeText(final Writer encoder, final Context context, final Object value, final Calendar cal, final Long length) throws IOException {
        encoder.writeAscii(value.toString());
    }
    
    @Override
    public void encodeBinary(final Writer encoder, final Context context, final Object value, final Calendar cal, final Long maxLength) throws IOException {
        final String asciiFormat = value.toString();
        encoder.writeLength(asciiFormat.length());
        encoder.writeAscii(asciiFormat);
    }
    
    @Override
    public int getBinaryEncodeType() {
        return DataType.DECIMAL.get();
    }
    
    static {
        INSTANCE = new BigIntegerCodec();
        COMPATIBLE_TYPES = EnumSet.of(DataType.TINYINT, DataType.SMALLINT, DataType.MEDIUMINT, DataType.INTEGER, DataType.BIGINT, DataType.YEAR, DataType.DOUBLE, DataType.DECIMAL, DataType.OLDDECIMAL, DataType.FLOAT, DataType.BIT, DataType.VARCHAR, DataType.VARSTRING, DataType.STRING, DataType.BLOB, DataType.TINYBLOB, DataType.MEDIUMBLOB, DataType.LONGBLOB);
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.codec;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.Writer;
import java.math.RoundingMode;
import java.sql.SQLDataException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Context;
import java.util.Calendar;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.util.MutableInt;
import java.math.BigInteger;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ColumnDecoder;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ReadableByteBuf;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.DataType;
import java.util.EnumSet;
import java.math.BigDecimal;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.Codec;

public class BigDecimalCodec implements Codec<BigDecimal>
{
    public static final BigDecimalCodec INSTANCE;
    private static final EnumSet<DataType> COMPATIBLE_TYPES;
    
    static BigInteger getBigInteger(final ReadableByteBuf buf, final ColumnDecoder column) {
        BigInteger val;
        if (column.isSigned()) {
            val = BigInteger.valueOf(buf.readLong());
        }
        else {
            final byte[] bb = new byte[8];
            for (int i = 7; i >= 0; --i) {
                bb[i] = buf.readByte();
            }
            val = new BigInteger(1, bb);
        }
        return val;
    }
    
    @Override
    public String className() {
        return BigDecimal.class.getName();
    }
    
    @Override
    public boolean canDecode(final ColumnDecoder column, final Class<?> type) {
        return BigDecimalCodec.COMPATIBLE_TYPES.contains(column.getType()) && type.isAssignableFrom(BigDecimal.class);
    }
    
    @Override
    public boolean canEncode(final Object value) {
        return value instanceof BigDecimal;
    }
    
    @Override
    public BigDecimal decodeText(final ReadableByteBuf buf, final MutableInt length, final ColumnDecoder column, final Calendar cal, final Context context) throws SQLDataException {
        switch (column.getType()) {
            case TINYINT:
            case SMALLINT:
            case MEDIUMINT:
            case INTEGER:
            case BIGINT:
            case FLOAT:
            case DOUBLE:
            case DECIMAL:
            case OLDDECIMAL:
            case YEAR: {
                return new BigDecimal(buf.readAscii(length.get()));
            }
            case BLOB:
            case TINYBLOB:
            case MEDIUMBLOB:
            case LONGBLOB: {
                if (column.isBinary()) {
                    buf.skip(length.get());
                    throw new SQLDataException(String.format("Data type %s cannot be decoded as BigDecimal", column.getType()));
                }
            }
            case VARCHAR:
            case VARSTRING:
            case STRING: {
                final String str = buf.readString(length.get());
                try {
                    return new BigDecimal(str);
                }
                catch (final NumberFormatException nfe) {
                    throw new SQLDataException(String.format("value '%s' cannot be decoded as BigDecimal", str));
                }
            }
            case BIT: {
                long result = 0L;
                for (int i = 0; i < length.get(); ++i) {
                    final byte b = buf.readByte();
                    result = (result << 8) + (b & 0xFF);
                }
                return BigDecimal.valueOf(result);
            }
            default: {
                buf.skip(length.get());
                throw new SQLDataException(String.format("Data type %s cannot be decoded as BigDecimal", column.getType()));
            }
        }
    }
    
    @Override
    public BigDecimal decodeBinary(final ReadableByteBuf buf, final MutableInt length, final ColumnDecoder column, final Calendar cal, final Context context) throws SQLDataException {
        switch (column.getType()) {
            case TINYINT: {
                if (!column.isSigned()) {
                    return BigDecimal.valueOf(buf.readUnsignedByte());
                }
                return BigDecimal.valueOf(buf.readByte());
            }
            case SMALLINT:
            case YEAR: {
                if (!column.isSigned()) {
                    return BigDecimal.valueOf(buf.readUnsignedShort());
                }
                return BigDecimal.valueOf(buf.readShort());
            }
            case MEDIUMINT: {
                if (!column.isSigned()) {
                    final int val = buf.readUnsignedMedium();
                    buf.skip();
                    return BigDecimal.valueOf(val);
                }
                return BigDecimal.valueOf(buf.readInt());
            }
            case INTEGER: {
                if (!column.isSigned()) {
                    return BigDecimal.valueOf(buf.readUnsignedInt());
                }
                return BigDecimal.valueOf(buf.readInt());
            }
            case BIGINT: {
                final BigInteger val2 = getBigInteger(buf, column);
                return new BigDecimal(String.valueOf(val2)).setScale(column.getDecimals(), RoundingMode.CEILING);
            }
            case FLOAT: {
                return BigDecimal.valueOf(buf.readFloat());
            }
            case DOUBLE: {
                return BigDecimal.valueOf(buf.readDouble());
            }
            case BIT: {
                long result = 0L;
                for (int i = 0; i < length.get(); ++i) {
                    final byte b = buf.readByte();
                    result = (result << 8) + (b & 0xFF);
                }
                return BigDecimal.valueOf(result);
            }
            case BLOB:
            case TINYBLOB:
            case MEDIUMBLOB:
            case LONGBLOB: {
                if (column.isBinary()) {
                    buf.skip(length.get());
                    throw new SQLDataException(String.format("Data type %s cannot be decoded as BigDecimal", column.getType()));
                }
            }
            case DECIMAL:
            case OLDDECIMAL:
            case VARCHAR:
            case VARSTRING:
            case STRING: {
                final String str = buf.readString(length.get());
                try {
                    return new BigDecimal(str);
                }
                catch (final NumberFormatException nfe) {
                    throw new SQLDataException(String.format("value '%s' cannot be decoded as BigDecimal", str));
                }
                break;
            }
        }
        buf.skip(length.get());
        throw new SQLDataException(String.format("Data type %s cannot be decoded as BigDecimal", column.getType()));
    }
    
    @Override
    public void encodeText(final Writer encoder, final Context context, final Object value, final Calendar cal, final Long length) throws IOException {
        encoder.writeAscii(((BigDecimal)value).toPlainString());
    }
    
    @Override
    public void encodeBinary(final Writer encoder, final Context context, final Object value, final Calendar cal, final Long maxLength) throws IOException {
        final String asciiFormat = ((BigDecimal)value).toPlainString();
        encoder.writeLength(asciiFormat.length());
        encoder.writeAscii(asciiFormat);
    }
    
    @Override
    public int getBinaryEncodeType() {
        return DataType.DECIMAL.get();
    }
    
    static {
        INSTANCE = new BigDecimalCodec();
        COMPATIBLE_TYPES = EnumSet.of(DataType.TINYINT, DataType.SMALLINT, DataType.MEDIUMINT, DataType.INTEGER, DataType.FLOAT, DataType.DOUBLE, DataType.BIGINT, DataType.BIT, DataType.DECIMAL, DataType.OLDDECIMAL, DataType.YEAR, DataType.VARCHAR, DataType.VARSTRING, DataType.STRING, DataType.BLOB, DataType.TINYBLOB, DataType.MEDIUMBLOB, DataType.LONGBLOB);
    }
}

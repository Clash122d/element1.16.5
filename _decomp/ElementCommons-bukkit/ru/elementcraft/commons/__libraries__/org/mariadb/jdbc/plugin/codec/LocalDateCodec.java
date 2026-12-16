// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.codec;

import java.io.IOException;
import java.time.format.DateTimeFormatter;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.Writer;
import java.sql.SQLDataException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Context;
import java.util.Calendar;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ColumnDecoder;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.util.MutableInt;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ReadableByteBuf;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.DataType;
import java.util.EnumSet;
import java.time.LocalDate;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.Codec;

public class LocalDateCodec implements Codec<LocalDate>
{
    public static final LocalDateCodec INSTANCE;
    private static final EnumSet<DataType> COMPATIBLE_TYPES;
    
    public static int[] parseDate(final ReadableByteBuf buf, final MutableInt length) {
        final int[] datePart = { 0, 0, 0 };
        int partIdx = 0;
        int idx = 0;
        while (idx++ < length.get()) {
            final byte b = buf.readByte();
            if (b == 45) {
                ++partIdx;
            }
            else {
                datePart[partIdx] = datePart[partIdx] * 10 + b - 48;
            }
        }
        if (datePart[0] == 0 && datePart[1] == 0 && datePart[2] == 0) {
            length.set(-1);
            return null;
        }
        return datePart;
    }
    
    @Override
    public String className() {
        return LocalDate.class.getName();
    }
    
    @Override
    public boolean canDecode(final ColumnDecoder column, final Class<?> type) {
        return LocalDateCodec.COMPATIBLE_TYPES.contains(column.getType()) && type.isAssignableFrom(LocalDate.class);
    }
    
    @Override
    public boolean canEncode(final Object value) {
        return value instanceof LocalDate;
    }
    
    @Override
    public LocalDate decodeText(final ReadableByteBuf buf, final MutableInt length, final ColumnDecoder column, final Calendar cal, final Context context) throws SQLDataException {
        int[] parts = null;
        Label_0411: {
            switch (column.getType()) {
                case YEAR: {
                    short y = (short)buf.atoull(length.get());
                    if (length.get() == 2 && column.getColumnLength() == 2L) {
                        if (y <= 69) {
                            y += 2000;
                        }
                        else {
                            y += 1900;
                        }
                    }
                    return LocalDate.of(y, 1, 1);
                }
                case NEWDATE:
                case DATE: {
                    parts = parseDate(buf, length);
                    break Label_0411;
                }
                case TIMESTAMP:
                case DATETIME: {
                    parts = LocalDateTimeCodec.parseTextTimestamp(buf, length);
                    if (LocalDateTimeCodec.isZeroTimestamp(parts)) {
                        length.set(-1);
                        return null;
                    }
                    break Label_0411;
                }
                case BLOB:
                case TINYBLOB:
                case MEDIUMBLOB:
                case LONGBLOB: {
                    if (column.isBinary()) {
                        buf.skip(length.get());
                        throw new SQLDataException(String.format("Data type %s cannot be decoded as Date", column.getType()));
                    }
                }
                case VARSTRING:
                case VARCHAR:
                case STRING: {
                    final String val = buf.readString(length.get());
                    final String[] stDatePart = val.split("[- ]");
                    if (stDatePart.length < 3) {
                        throw new SQLDataException(String.format("value '%s' (%s) cannot be decoded as Date", val, column.getType()));
                    }
                    try {
                        final int year = Integer.parseInt(stDatePart[0]);
                        final int month = Integer.parseInt(stDatePart[1]);
                        final int dayOfMonth = Integer.parseInt(stDatePart[2]);
                        if (year == 0 && month == 0 && dayOfMonth == 0) {
                            length.set(-1);
                            return null;
                        }
                        return LocalDate.of(year, month, dayOfMonth);
                    }
                    catch (final NumberFormatException nfe) {
                        throw new SQLDataException(String.format("value '%s' (%s) cannot be decoded as Date", val, column.getType()));
                    }
                    break;
                }
            }
            buf.skip(length.get());
            throw new SQLDataException(String.format("Data type %s cannot be decoded as Date", column.getType()));
        }
        if (parts == null) {
            length.set(-1);
            return null;
        }
        return LocalDate.of(parts[0], parts[1], parts[2]);
    }
    
    @Override
    public LocalDate decodeBinary(final ReadableByteBuf buf, final MutableInt length, final ColumnDecoder column, final Calendar cal, final Context context) throws SQLDataException {
        int month = 1;
        int dayOfMonth = 1;
        switch (column.getType()) {
            case TIMESTAMP:
            case DATETIME: {
                if (length.get() == 0) {
                    length.set(-1);
                    return null;
                }
                final int year = buf.readUnsignedShort();
                month = buf.readByte();
                dayOfMonth = buf.readByte();
                if (length.get() > 4) {
                    buf.skip(length.get() - 4);
                }
                if (year == 0 && month == 0 && dayOfMonth == 0) {
                    length.set(-1);
                    return null;
                }
                return LocalDate.of(year, month, dayOfMonth);
            }
            case BLOB:
            case TINYBLOB:
            case MEDIUMBLOB:
            case LONGBLOB: {
                if (column.isBinary()) {
                    buf.skip(length.get());
                    throw new SQLDataException(String.format("Data type %s cannot be decoded as Date", column.getType()));
                }
            }
            case VARSTRING:
            case VARCHAR:
            case STRING: {
                final String val = buf.readString(length.get());
                final String[] stDatePart = val.split("[- ]");
                if (stDatePart.length < 3) {
                    throw new SQLDataException(String.format("value '%s' (%s) cannot be decoded as Date", val, column.getType()));
                }
                try {
                    final int year = Integer.parseInt(stDatePart[0]);
                    month = Integer.parseInt(stDatePart[1]);
                    dayOfMonth = Integer.parseInt(stDatePart[2]);
                    if (year == 0 && month == 0 && dayOfMonth == 0) {
                        length.set(-1);
                        return null;
                    }
                    return LocalDate.of(year, month, dayOfMonth);
                }
                catch (final NumberFormatException nfe) {
                    throw new SQLDataException(String.format("value '%s' (%s) cannot be decoded as Date", val, column.getType()));
                }
            }
            case YEAR:
            case DATE: {
                if (length.get() == 0) {
                    length.set(-1);
                    return null;
                }
                int year = buf.readUnsignedShort();
                if (column.getColumnLength() == 2L) {
                    if (year <= 69) {
                        year += 2000;
                    }
                    else {
                        year += 1900;
                    }
                }
                if (length.get() >= 4) {
                    month = buf.readByte();
                    dayOfMonth = buf.readByte();
                }
                if (year == 0 && month == 0 && dayOfMonth == 0) {
                    length.set(-1);
                    return null;
                }
                return LocalDate.of(year, month, dayOfMonth);
            }
            default: {
                buf.skip(length.get());
                throw new SQLDataException(String.format("Data type %s cannot be decoded as Date", column.getType()));
            }
        }
    }
    
    @Override
    public void encodeText(final Writer encoder, final Context context, final Object val, final Calendar cal, final Long maxLen) throws IOException {
        encoder.writeByte(39);
        encoder.writeAscii(((LocalDate)val).format(DateTimeFormatter.ISO_LOCAL_DATE));
        encoder.writeByte(39);
    }
    
    @Override
    public void encodeBinary(final Writer encoder, final Context context, final Object value, final Calendar providedCal, final Long maxLength) throws IOException {
        final LocalDate val = (LocalDate)value;
        encoder.writeByte(7);
        encoder.writeShort((short)val.getYear());
        encoder.writeByte(val.getMonthValue());
        encoder.writeByte(val.getDayOfMonth());
        encoder.writeBytes(new byte[] { 0, 0, 0 });
    }
    
    @Override
    public int getBinaryEncodeType() {
        return DataType.DATE.get();
    }
    
    static {
        INSTANCE = new LocalDateCodec();
        COMPATIBLE_TYPES = EnumSet.of(DataType.DATE, DataType.NEWDATE, DataType.DATETIME, DataType.TIMESTAMP, DataType.YEAR, DataType.VARSTRING, DataType.VARCHAR, DataType.STRING, DataType.BLOB, DataType.TINYBLOB, DataType.MEDIUMBLOB, DataType.LONGBLOB);
    }
}

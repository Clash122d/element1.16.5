// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.codec;

import java.io.IOException;
import java.text.SimpleDateFormat;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.Writer;
import java.sql.SQLDataException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Context;
import java.util.Calendar;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.util.MutableInt;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ReadableByteBuf;
import java.util.Date;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ColumnDecoder;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.DataType;
import java.util.EnumSet;
import java.time.LocalDate;
import java.sql.Time;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.Codec;

public class TimeCodec implements Codec<Time>
{
    public static final TimeCodec INSTANCE;
    public static final LocalDate EPOCH_DATE;
    private static final EnumSet<DataType> COMPATIBLE_TYPES;
    
    @Override
    public String className() {
        return Time.class.getName();
    }
    
    @Override
    public boolean canDecode(final ColumnDecoder column, final Class<?> type) {
        return TimeCodec.COMPATIBLE_TYPES.contains(column.getType()) && type.isAssignableFrom(Time.class) && !type.equals(Date.class);
    }
    
    @Override
    public boolean canEncode(final Object value) {
        return value instanceof Time;
    }
    
    @Override
    public Time decodeText(final ReadableByteBuf buf, final MutableInt length, final ColumnDecoder column, final Calendar cal, final Context context) throws SQLDataException {
        return column.decodeTimeText(buf, length, cal, context);
    }
    
    @Override
    public Time decodeBinary(final ReadableByteBuf buf, final MutableInt length, final ColumnDecoder column, final Calendar calParam, final Context context) throws SQLDataException {
        return column.decodeTimeBinary(buf, length, calParam, context);
    }
    
    @Override
    public void encodeText(final Writer encoder, final Context context, final Object val, final Calendar providedCal, final Long maxLen) throws IOException {
        final Calendar cal = (providedCal == null) ? Calendar.getInstance() : providedCal;
        final SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss.SSS");
        sdf.setTimeZone(cal.getTimeZone());
        final String dateString = sdf.format(val);
        encoder.writeByte(39);
        encoder.writeAscii(dateString);
        encoder.writeByte(39);
    }
    
    @Override
    public void encodeBinary(final Writer encoder, final Context context, final Object value, final Calendar providedCal, final Long maxLength) throws IOException {
        if (providedCal == null) {
            final Calendar cal = Calendar.getInstance();
            cal.clear();
            cal.setTime((Date)value);
            cal.set(5, 1);
            if (cal.get(14) > 0) {
                encoder.writeByte(12);
                encoder.writeByte(0);
                encoder.writeInt(0);
                encoder.writeByte((byte)cal.get(11));
                encoder.writeByte((byte)cal.get(12));
                encoder.writeByte((byte)cal.get(13));
                encoder.writeInt(cal.get(14) * 1000);
            }
            else {
                encoder.writeByte(8);
                encoder.writeByte(0);
                encoder.writeInt(0);
                encoder.writeByte((byte)cal.get(11));
                encoder.writeByte((byte)cal.get(12));
                encoder.writeByte((byte)cal.get(13));
            }
        }
        else {
            synchronized (providedCal) {
                providedCal.clear();
                providedCal.setTime((Date)value);
                providedCal.set(5, 1);
                if (providedCal.get(14) > 0) {
                    encoder.writeByte(12);
                    encoder.writeByte(0);
                    encoder.writeInt(0);
                    encoder.writeByte((byte)providedCal.get(11));
                    encoder.writeByte((byte)providedCal.get(12));
                    encoder.writeByte((byte)providedCal.get(13));
                    encoder.writeInt(providedCal.get(14) * 1000);
                }
                else {
                    encoder.writeByte(8);
                    encoder.writeByte(0);
                    encoder.writeInt(0);
                    encoder.writeByte((byte)providedCal.get(11));
                    encoder.writeByte((byte)providedCal.get(12));
                    encoder.writeByte((byte)providedCal.get(13));
                }
            }
        }
    }
    
    @Override
    public int getBinaryEncodeType() {
        return DataType.TIME.get();
    }
    
    static {
        INSTANCE = new TimeCodec();
        EPOCH_DATE = LocalDate.of(1970, 1, 1);
        COMPATIBLE_TYPES = EnumSet.of(DataType.TIME, new DataType[] { DataType.DATETIME, DataType.TIMESTAMP, DataType.VARSTRING, DataType.VARCHAR, DataType.STRING, DataType.BLOB, DataType.TINYBLOB, DataType.MEDIUMBLOB, DataType.LONGBLOB });
    }
}

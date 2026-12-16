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
import java.sql.Timestamp;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.Codec;

public class TimestampCodec implements Codec<Timestamp>
{
    public static final TimestampCodec INSTANCE;
    private static final EnumSet<DataType> COMPATIBLE_TYPES;
    
    @Override
    public String className() {
        return Timestamp.class.getName();
    }
    
    @Override
    public boolean canDecode(final ColumnDecoder column, final Class<?> type) {
        return TimestampCodec.COMPATIBLE_TYPES.contains(column.getType()) && type.isAssignableFrom(Timestamp.class);
    }
    
    @Override
    public boolean canEncode(final Object value) {
        return value instanceof Timestamp || Date.class.equals(value.getClass());
    }
    
    @Override
    public Timestamp decodeText(final ReadableByteBuf buf, final MutableInt length, final ColumnDecoder column, final Calendar cal, final Context context) throws SQLDataException {
        return column.decodeTimestampText(buf, length, cal, context);
    }
    
    @Override
    public Timestamp decodeBinary(final ReadableByteBuf buf, final MutableInt length, final ColumnDecoder column, final Calendar cal, final Context context) throws SQLDataException {
        return column.decodeTimestampBinary(buf, length, cal, context);
    }
    
    @Override
    public void encodeText(final Writer encoder, final Context context, final Object val, final Calendar providedCal, final Long maxLen) throws IOException {
        final Calendar cal = (providedCal == null) ? context.getDefaultCalendar() : providedCal;
        final SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        sdf.setTimeZone(cal.getTimeZone());
        final String dateString = sdf.format(val);
        encoder.writeByte(39);
        encoder.writeAscii(dateString);
        int microseconds = 0;
        if (val instanceof Timestamp) {
            microseconds = ((Timestamp)val).getNanos() / 1000;
        }
        else if (val instanceof Date) {
            microseconds = (int)(((Date)val).getTime() % 1000L * 1000L);
        }
        if (microseconds > 0) {
            if (microseconds % 1000 == 0) {
                encoder.writeAscii("." + Integer.toString(microseconds / 1000 + 1000).substring(1));
            }
            else {
                encoder.writeAscii("." + Integer.toString(microseconds + 1000000).substring(1));
            }
        }
        encoder.writeByte(39);
    }
    
    @Override
    public void encodeBinary(final Writer encoder, final Context context, final Object value, final Calendar providedCal, final Long maxLength) throws IOException {
        int microseconds = 0;
        long timeInMillis = 0L;
        if (value instanceof Timestamp) {
            final Timestamp ts = (Timestamp)value;
            microseconds = ts.getNanos() / 1000;
            timeInMillis = ts.getTime();
        }
        else if (value instanceof Date) {
            final Date dt = (Date)value;
            timeInMillis = dt.getTime();
            microseconds = (int)(timeInMillis % 1000L * 1000L);
        }
        if (providedCal == null) {
            final Calendar cal = context.getDefaultCalendar();
            cal.clear();
            cal.setTimeInMillis(timeInMillis);
            if (microseconds == 0) {
                encoder.writeByte(7);
                encoder.writeShort((short)cal.get(1));
                encoder.writeByte(cal.get(2) + 1);
                encoder.writeByte(cal.get(5));
                encoder.writeByte(cal.get(11));
                encoder.writeByte(cal.get(12));
                encoder.writeByte(cal.get(13));
            }
            else {
                encoder.writeByte(11);
                encoder.writeShort((short)cal.get(1));
                encoder.writeByte(cal.get(2) + 1);
                encoder.writeByte(cal.get(5));
                encoder.writeByte(cal.get(11));
                encoder.writeByte(cal.get(12));
                encoder.writeByte(cal.get(13));
                encoder.writeInt(microseconds);
            }
        }
        else {
            synchronized (providedCal) {
                providedCal.clear();
                providedCal.setTimeInMillis(timeInMillis);
                if (microseconds == 0) {
                    encoder.writeByte(7);
                    encoder.writeShort((short)providedCal.get(1));
                    encoder.writeByte(providedCal.get(2) + 1);
                    encoder.writeByte(providedCal.get(5));
                    encoder.writeByte(providedCal.get(11));
                    encoder.writeByte(providedCal.get(12));
                    encoder.writeByte(providedCal.get(13));
                }
                else {
                    encoder.writeByte(11);
                    encoder.writeShort((short)providedCal.get(1));
                    encoder.writeByte(providedCal.get(2) + 1);
                    encoder.writeByte(providedCal.get(5));
                    encoder.writeByte(providedCal.get(11));
                    encoder.writeByte(providedCal.get(12));
                    encoder.writeByte(providedCal.get(13));
                    encoder.writeInt(microseconds);
                }
            }
        }
    }
    
    @Override
    public int getBinaryEncodeType() {
        return DataType.DATETIME.get();
    }
    
    static {
        INSTANCE = new TimestampCodec();
        COMPATIBLE_TYPES = EnumSet.of(DataType.DATE, DataType.NEWDATE, DataType.DATETIME, DataType.TIMESTAMP, DataType.YEAR, DataType.VARSTRING, DataType.VARCHAR, DataType.STRING, DataType.TIME, DataType.BLOB, DataType.TINYBLOB, DataType.MEDIUMBLOB, DataType.LONGBLOB);
    }
}

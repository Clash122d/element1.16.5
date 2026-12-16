// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.plugin.codec;

import java.io.IOException;
import java.util.Date;
import java.text.SimpleDateFormat;
import net.skinsrestorer.shadow.mariadb.client.Context;
import net.skinsrestorer.shadow.mariadb.client.socket.Writer;
import java.sql.SQLDataException;
import java.util.Calendar;
import net.skinsrestorer.shadow.mariadb.client.util.MutableInt;
import net.skinsrestorer.shadow.mariadb.client.ReadableByteBuf;
import net.skinsrestorer.shadow.mariadb.client.ColumnDecoder;
import net.skinsrestorer.shadow.mariadb.client.DataType;
import java.util.EnumSet;
import java.sql.Timestamp;
import net.skinsrestorer.shadow.mariadb.plugin.Codec;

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
        return value instanceof Timestamp;
    }
    
    @Override
    public Timestamp decodeText(final ReadableByteBuf buf, final MutableInt length, final ColumnDecoder column, final Calendar cal) throws SQLDataException {
        return column.decodeTimestampText(buf, length, cal);
    }
    
    @Override
    public Timestamp decodeBinary(final ReadableByteBuf buf, final MutableInt length, final ColumnDecoder column, final Calendar cal) throws SQLDataException {
        return column.decodeTimestampBinary(buf, length, cal);
    }
    
    @Override
    public void encodeText(final Writer encoder, final Context context, final Object val, final Calendar providedCal, final Long maxLen) throws IOException {
        final Timestamp ts = (Timestamp)val;
        final Calendar cal = (providedCal == null) ? Calendar.getInstance() : providedCal;
        final SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        sdf.setTimeZone(cal.getTimeZone());
        final String dateString = sdf.format(ts);
        encoder.writeByte(39);
        encoder.writeAscii(dateString);
        final int microseconds = ts.getNanos() / 1000;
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
    public void encodeBinary(final Writer encoder, final Object value, final Calendar providedCal, final Long maxLength) throws IOException {
        final Timestamp ts = (Timestamp)value;
        if (providedCal == null) {
            final Calendar cal = Calendar.getInstance();
            cal.clear();
            cal.setTimeInMillis(ts.getTime());
            if (ts.getNanos() == 0) {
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
                encoder.writeInt(ts.getNanos() / 1000);
            }
        }
        else {
            synchronized (providedCal) {
                providedCal.clear();
                providedCal.setTimeInMillis(ts.getTime());
                if (ts.getNanos() == 0) {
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
                    encoder.writeInt(ts.getNanos() / 1000);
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

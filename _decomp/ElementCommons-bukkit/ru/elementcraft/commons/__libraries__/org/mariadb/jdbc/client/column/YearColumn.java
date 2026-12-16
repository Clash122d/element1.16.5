// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.column;

import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ColumnDecoder;
import java.sql.Timestamp;
import java.util.Calendar;
import java.sql.SQLDataException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Context;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.util.MutableInt;
import java.sql.Date;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.Configuration;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.DataType;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ReadableByteBuf;

public class YearColumn extends UnsignedSmallIntColumn
{
    public YearColumn(final ReadableByteBuf buf, final int charset, final long length, final DataType dataType, final byte decimals, final int flags, final int[] stringPos, final String extTypeName, final String extTypeFormat) {
        super(buf, charset, length, dataType, decimals, flags, stringPos, extTypeName, extTypeFormat);
    }
    
    protected YearColumn(final YearColumn prev) {
        super(prev);
    }
    
    @Override
    public YearColumn useAliasAsName() {
        return new YearColumn(this);
    }
    
    @Override
    public String defaultClassname(final Configuration conf) {
        return conf.yearIsDateType() ? Date.class.getName() : Short.class.getName();
    }
    
    @Override
    public int getColumnType(final Configuration conf) {
        return conf.yearIsDateType() ? 91 : 5;
    }
    
    @Override
    public String getColumnTypeName(final Configuration conf) {
        return "YEAR";
    }
    
    @Override
    public Object getDefaultText(final ReadableByteBuf buf, final MutableInt length, final Context context) throws SQLDataException {
        if (context.getConf().yearIsDateType()) {
            short y = (short)buf.atoull(length.get());
            if (this.columnLength == 2L) {
                if (y <= 69) {
                    y += 2000;
                }
                else {
                    y += 1900;
                }
            }
            return Date.valueOf(y + "-01-01");
        }
        return this.decodeShortText(buf, length);
    }
    
    @Override
    public Object getDefaultBinary(final ReadableByteBuf buf, final MutableInt length, final Context context) throws SQLDataException {
        if (context.getConf().yearIsDateType()) {
            int v = buf.readShort();
            if (this.columnLength == 2L) {
                if (v <= 69) {
                    v += 2000;
                }
                else {
                    v += 1900;
                }
            }
            return Date.valueOf(v + "-01-01");
        }
        return this.decodeShortText(buf, length);
    }
    
    @Override
    public Date decodeDateText(final ReadableByteBuf buf, final MutableInt length, final Calendar cal, final Context context) throws SQLDataException {
        short y = (short)buf.atoll(length.get());
        if (this.columnLength == 2L) {
            if (y <= 69) {
                y += 2000;
            }
            else {
                y += 1900;
            }
        }
        return Date.valueOf(y + "-01-01");
    }
    
    @Override
    public Date decodeDateBinary(final ReadableByteBuf buf, final MutableInt length, final Calendar cal, final Context context) throws SQLDataException {
        int v = buf.readShort();
        if (this.columnLength == 2L) {
            if (v <= 69) {
                v += 2000;
            }
            else {
                v += 1900;
            }
        }
        return Date.valueOf(v + "-01-01");
    }
    
    @Override
    public Timestamp decodeTimestampText(final ReadableByteBuf buf, final MutableInt length, final Calendar calParam, final Context context) throws SQLDataException {
        int year = Integer.parseInt(buf.readAscii(length.get()));
        if (this.columnLength <= 2L) {
            year += ((year >= 70) ? 1900 : 2000);
        }
        if (calParam == null) {
            final Calendar cal1 = context.getDefaultCalendar();
            cal1.clear();
            cal1.set(year, 0, 1);
            return new Timestamp(cal1.getTimeInMillis());
        }
        synchronized (calParam) {
            calParam.clear();
            calParam.set(year, 0, 1);
            return new Timestamp(calParam.getTimeInMillis());
        }
    }
    
    @Override
    public Timestamp decodeTimestampBinary(final ReadableByteBuf buf, final MutableInt length, final Calendar calParam, final Context context) throws SQLDataException {
        int year = buf.readUnsignedShort();
        if (this.columnLength <= 2L) {
            year += ((year >= 70) ? 1900 : 2000);
        }
        Timestamp timestamp;
        if (calParam == null) {
            final Calendar cal = context.getDefaultCalendar();
            cal.clear();
            cal.set(year, 0, 1, 0, 0, 0);
            timestamp = new Timestamp(cal.getTimeInMillis());
        }
        else {
            synchronized (calParam) {
                calParam.clear();
                calParam.set(year, 0, 1, 0, 0, 0);
                timestamp = new Timestamp(calParam.getTimeInMillis());
            }
        }
        timestamp.setNanos(0);
        return timestamp;
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseResults;
import java.text.ParseException;
import java.sql.SQLException;
import java.sql.Timestamp;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import java.util.Date;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.SqlType;

public class DateType extends BaseDateType
{
    private static final DateType singleTon;
    
    public static DateType getSingleton() {
        return DateType.singleTon;
    }
    
    private DateType() {
        super(SqlType.DATE, new Class[] { Date.class });
    }
    
    protected DateType(final SqlType sqlType, final Class<?>[] classes) {
        super(sqlType, classes);
    }
    
    @Override
    public Object parseDefaultString(final FieldType fieldType, final String defaultStr) throws SQLException {
        final DateStringFormatConfig dateFormatConfig = BaseDateType.convertDateStringConfig(fieldType, this.getDefaultDateFormatConfig());
        try {
            return new Timestamp(BaseDateType.parseDateString(dateFormatConfig, defaultStr).getTime());
        }
        catch (final ParseException e) {
            throw new SQLException("Problems parsing default date string '" + defaultStr + "' using '" + dateFormatConfig + '\'', e);
        }
    }
    
    @Override
    public Object resultToSqlArg(final FieldType fieldType, final DatabaseResults results, final int columnPos) throws SQLException {
        return results.getTimestamp(columnPos);
    }
    
    @Override
    public Object sqlArgToJava(final FieldType fieldType, final Object sqlArg, final int columnPos) {
        final Timestamp value = (Timestamp)sqlArg;
        return new Date(value.getTime());
    }
    
    @Override
    public Object javaToSqlArg(final FieldType fieldType, final Object javaObject) {
        final Date date = (Date)javaObject;
        return new Timestamp(date.getTime());
    }
    
    @Override
    public boolean isArgumentHolderRequired() {
        return true;
    }
    
    static {
        singleTon = new DateType();
    }
}

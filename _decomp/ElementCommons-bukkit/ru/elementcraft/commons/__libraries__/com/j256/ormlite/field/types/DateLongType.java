// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types;

import java.util.Date;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseResults;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.SqlType;

public class DateLongType extends BaseDateType
{
    private static final DateLongType singleTon;
    
    public static DateLongType getSingleton() {
        return DateLongType.singleTon;
    }
    
    private DateLongType() {
        super(SqlType.LONG);
    }
    
    protected DateLongType(final SqlType sqlType, final Class<?>[] classes) {
        super(sqlType, classes);
    }
    
    @Override
    public Object parseDefaultString(final FieldType fieldType, final String defaultStr) throws SQLException {
        try {
            return Long.parseLong(defaultStr);
        }
        catch (final NumberFormatException e) {
            throw new SQLException("Problems with field " + fieldType + " parsing default date-long value: " + defaultStr, e);
        }
    }
    
    @Override
    public Object resultToSqlArg(final FieldType fieldType, final DatabaseResults results, final int columnPos) throws SQLException {
        return results.getLong(columnPos);
    }
    
    @Override
    public Object sqlArgToJava(final FieldType fieldType, final Object sqlArg, final int columnPos) {
        return new Date((long)sqlArg);
    }
    
    @Override
    public Object javaToSqlArg(final FieldType fieldType, final Object obj) {
        final Date date = (Date)obj;
        return date.getTime();
    }
    
    @Override
    public boolean isEscapedValue() {
        return false;
    }
    
    @Override
    public Class<?> getPrimaryClass() {
        return Date.class;
    }
    
    static {
        singleTon = new DateLongType();
    }
}

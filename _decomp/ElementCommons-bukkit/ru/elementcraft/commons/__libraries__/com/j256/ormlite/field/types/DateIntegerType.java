// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types;

import java.util.Date;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseResults;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.SqlType;

public class DateIntegerType extends BaseDateType
{
    private static final DateIntegerType singleTon;
    
    public static DateIntegerType getSingleton() {
        return DateIntegerType.singleTon;
    }
    
    private DateIntegerType() {
        super(SqlType.INTEGER);
    }
    
    protected DateIntegerType(final SqlType sqlType, final Class<?>[] classes) {
        super(sqlType, classes);
    }
    
    @Override
    public Object parseDefaultString(final FieldType fieldType, final String defaultStr) throws SQLException {
        try {
            return Integer.parseInt(defaultStr);
        }
        catch (final NumberFormatException e) {
            throw new SQLException("Problems with field " + fieldType + " parsing default date-integer value: " + defaultStr, e);
        }
    }
    
    @Override
    public Object resultToSqlArg(final FieldType fieldType, final DatabaseResults results, final int columnPos) throws SQLException {
        return results.getInt(columnPos);
    }
    
    @Override
    public Object sqlArgToJava(final FieldType fieldType, final Object sqlArg, final int columnPos) {
        return new Date((int)sqlArg * 1000L);
    }
    
    @Override
    public Object javaToSqlArg(final FieldType fieldType, final Object obj) {
        final Date date = (Date)obj;
        return (int)(date.getTime() / 1000L);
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
        singleTon = new DateIntegerType();
    }
}

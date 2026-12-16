// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types;

import java.lang.reflect.Field;
import java.sql.Timestamp;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import java.sql.Date;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.SqlType;

public class SqlDateType extends DateType
{
    private static final SqlDateType singleTon;
    private static final DateStringFormatConfig sqlDateFormatConfig;
    
    public static SqlDateType getSingleton() {
        return SqlDateType.singleTon;
    }
    
    private SqlDateType() {
        super(SqlType.DATE, new Class[] { Date.class });
    }
    
    protected SqlDateType(final SqlType sqlType, final Class<?>[] classes) {
        super(sqlType, classes);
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
    protected DateStringFormatConfig getDefaultDateFormatConfig() {
        return SqlDateType.sqlDateFormatConfig;
    }
    
    @Override
    public boolean isValidForField(final Field field) {
        return field.getType() == Date.class;
    }
    
    static {
        singleTon = new SqlDateType();
        sqlDateFormatConfig = new DateStringFormatConfig("yyyy-MM-dd");
    }
}

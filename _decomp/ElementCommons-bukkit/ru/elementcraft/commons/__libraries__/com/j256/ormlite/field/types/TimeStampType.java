// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types;

import java.lang.reflect.Field;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import java.sql.Timestamp;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.SqlType;

public class TimeStampType extends DateType
{
    private static final TimeStampType singleTon;
    
    public static TimeStampType getSingleton() {
        return TimeStampType.singleTon;
    }
    
    private TimeStampType() {
        super(SqlType.DATE, new Class[] { Timestamp.class });
    }
    
    protected TimeStampType(final SqlType sqlType, final Class<?>[] classes) {
        super(sqlType, classes);
    }
    
    @Override
    public Object sqlArgToJava(final FieldType fieldType, final Object sqlArg, final int columnPos) {
        return sqlArg;
    }
    
    @Override
    public Object javaToSqlArg(final FieldType fieldType, final Object javaObject) {
        return javaObject;
    }
    
    @Override
    public boolean isValidForField(final Field field) {
        return field.getType() == Timestamp.class;
    }
    
    @Override
    public Object moveToNextValue(final Object currentValue) {
        final long newVal = System.currentTimeMillis();
        if (currentValue == null) {
            return new Timestamp(newVal);
        }
        if (newVal == ((Timestamp)currentValue).getTime()) {
            return new Timestamp(newVal + 1L);
        }
        return new Timestamp(newVal);
    }
    
    static {
        singleTon = new TimeStampType();
    }
}

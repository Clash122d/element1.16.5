// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types;

import java.lang.reflect.Field;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Date;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.SqlType;

public class TimeStampStringType extends DateStringType
{
    private static final TimeStampStringType singleTon;
    
    public static TimeStampStringType getSingleton() {
        return TimeStampStringType.singleTon;
    }
    
    private TimeStampStringType() {
        super(SqlType.STRING);
    }
    
    protected TimeStampStringType(final SqlType sqlType, final Class<?>[] classes) {
        super(sqlType, classes);
    }
    
    @Override
    public Object sqlArgToJava(final FieldType fieldType, final Object sqlArg, final int columnPos) throws SQLException {
        final Date date = (Date)super.sqlArgToJava(fieldType, sqlArg, columnPos);
        return new Timestamp(date.getTime());
    }
    
    @Override
    public Object javaToSqlArg(final FieldType fieldType, final Object javaObject) {
        final Timestamp timeStamp = (Timestamp)javaObject;
        return super.javaToSqlArg(fieldType, new Date(timeStamp.getTime()));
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
        singleTon = new TimeStampStringType();
    }
}

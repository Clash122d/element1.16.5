// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseResults;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.SqlType;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

public class DateTimeType extends BaseDataType
{
    private static final DateTimeType singleTon;
    private static Class<?> dateTimeClass;
    private static Method getMillisMethod;
    private static Constructor<?> millisConstructor;
    private static final String[] associatedClassNames;
    
    private DateTimeType() {
        super(SqlType.LONG);
    }
    
    protected DateTimeType(final SqlType sqlType, final Class<?>[] classes) {
        super(sqlType, classes);
    }
    
    public static DateTimeType getSingleton() {
        return DateTimeType.singleTon;
    }
    
    @Override
    public String[] getAssociatedClassNames() {
        return DateTimeType.associatedClassNames;
    }
    
    @Override
    public Object javaToSqlArg(final FieldType fieldType, final Object javaObject) throws SQLException {
        return this.extractMillis(javaObject);
    }
    
    @Override
    public Object parseDefaultString(final FieldType fieldType, final String defaultStr) throws SQLException {
        try {
            return Long.parseLong(defaultStr);
        }
        catch (final NumberFormatException e) {
            throw new SQLException("Problems with field " + fieldType + " parsing default DateTime value: " + defaultStr, e);
        }
    }
    
    @Override
    public Object resultToSqlArg(final FieldType fieldType, final DatabaseResults results, final int columnPos) throws SQLException {
        return results.getLong(columnPos);
    }
    
    @Override
    public Object sqlArgToJava(final FieldType fieldType, final Object sqlArg, final int columnPos) throws SQLException {
        return this.createInstance((Long)sqlArg);
    }
    
    @Override
    public boolean isEscapedValue() {
        return false;
    }
    
    @Override
    public boolean isAppropriateId() {
        return false;
    }
    
    @Override
    public Class<?> getPrimaryClass() {
        try {
            return this.getDateTimeClass();
        }
        catch (final ClassNotFoundException e) {
            return null;
        }
    }
    
    @Override
    public boolean isValidForVersion() {
        return true;
    }
    
    @Override
    public Object moveToNextValue(final Object currentValue) throws SQLException {
        final long newVal = System.currentTimeMillis();
        if (currentValue == null) {
            return this.createInstance(newVal);
        }
        final Long currentVal = this.extractMillis(currentValue);
        if (newVal == currentVal) {
            return this.createInstance(newVal + 1L);
        }
        return this.createInstance(newVal);
    }
    
    private Object createInstance(final Long sqlArg) throws SQLException {
        try {
            if (DateTimeType.millisConstructor == null) {
                final Class<?> clazz = this.getDateTimeClass();
                DateTimeType.millisConstructor = clazz.getConstructor(Long.TYPE);
            }
            return DateTimeType.millisConstructor.newInstance(sqlArg);
        }
        catch (final Exception e) {
            throw new SQLException("Could not use reflection to construct a Joda DateTime", e);
        }
    }
    
    private Long extractMillis(final Object javaObject) throws SQLException {
        try {
            if (DateTimeType.getMillisMethod == null) {
                final Class<?> clazz = this.getDateTimeClass();
                DateTimeType.getMillisMethod = clazz.getMethod("getMillis", (Class<?>[])new Class[0]);
            }
            if (javaObject == null) {
                return null;
            }
            return (Long)DateTimeType.getMillisMethod.invoke(javaObject, new Object[0]);
        }
        catch (final Exception e) {
            throw new SQLException("Could not use reflection to get millis from Joda DateTime: " + javaObject, e);
        }
    }
    
    private Class<?> getDateTimeClass() throws ClassNotFoundException {
        if (DateTimeType.dateTimeClass == null) {
            DateTimeType.dateTimeClass = Class.forName("org.joda.time.DateTime");
        }
        return DateTimeType.dateTimeClass;
    }
    
    static {
        singleTon = new DateTimeType();
        DateTimeType.dateTimeClass = null;
        DateTimeType.getMillisMethod = null;
        DateTimeType.millisConstructor = null;
        associatedClassNames = new String[] { "org.joda.time.DateTime" };
    }
}

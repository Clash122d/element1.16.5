// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types;

import java.lang.reflect.Field;
import java.sql.SQLException;
import java.util.Date;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.SqlType;

public class SqlDateStringType extends DateStringType
{
    private static final SqlDateStringType singleTon;
    
    public static SqlDateStringType getSingleton() {
        return SqlDateStringType.singleTon;
    }
    
    private SqlDateStringType() {
        super(SqlType.STRING);
    }
    
    protected SqlDateStringType(final SqlType sqlType, final Class<?>[] classes) {
        super(sqlType, classes);
    }
    
    @Override
    public Object sqlArgToJava(final FieldType fieldType, final Object sqlArg, final int columnPos) throws SQLException {
        final Date date = (Date)super.sqlArgToJava(fieldType, sqlArg, columnPos);
        return new java.sql.Date(date.getTime());
    }
    
    @Override
    public Object javaToSqlArg(final FieldType fieldType, final Object javaObject) {
        final java.sql.Date date = (java.sql.Date)javaObject;
        return super.javaToSqlArg(fieldType, new Date(date.getTime()));
    }
    
    @Override
    public boolean isValidForField(final Field field) {
        return field.getType() == java.sql.Date.class;
    }
    
    static {
        singleTon = new SqlDateStringType();
    }
}

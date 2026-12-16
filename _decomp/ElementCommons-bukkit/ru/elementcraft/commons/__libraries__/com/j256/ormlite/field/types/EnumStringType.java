// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types;

import java.util.HashMap;
import java.util.Map;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseResults;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.SqlType;

public class EnumStringType extends BaseEnumType
{
    public static int DEFAULT_WIDTH;
    private static final EnumStringType singleTon;
    
    public static EnumStringType getSingleton() {
        return EnumStringType.singleTon;
    }
    
    private EnumStringType() {
        super(SqlType.STRING, new Class[] { Enum.class });
    }
    
    protected EnumStringType(final SqlType sqlType, final Class<?>[] classes) {
        super(sqlType, classes);
    }
    
    @Override
    public Object resultToSqlArg(final FieldType fieldType, final DatabaseResults results, final int columnPos) throws SQLException {
        return results.getString(columnPos);
    }
    
    @Override
    public Object sqlArgToJava(final FieldType fieldType, final Object sqlArg, final int columnPos) throws SQLException {
        if (fieldType == null) {
            return sqlArg;
        }
        final String value = (String)sqlArg;
        final Map<String, Enum<?>> enumStringMap = (Map<String, Enum<?>>)fieldType.getDataTypeConfigObj();
        if (enumStringMap == null) {
            return BaseEnumType.enumVal(fieldType, value, null, fieldType.getUnknownEnumVal());
        }
        return BaseEnumType.enumVal(fieldType, value, enumStringMap.get(value), fieldType.getUnknownEnumVal());
    }
    
    @Override
    public Object parseDefaultString(final FieldType fieldType, final String defaultStr) {
        return defaultStr;
    }
    
    @Override
    public Object javaToSqlArg(final FieldType fieldType, final Object obj) {
        final Enum<?> enumVal = (Enum<?>)obj;
        return this.getEnumName(enumVal);
    }
    
    @Override
    public Object makeConfigObject(final FieldType fieldType) throws SQLException {
        final Map<String, Enum<?>> enumStringMap = new HashMap<String, Enum<?>>();
        final Enum<?>[] constants = (Enum<?>[])fieldType.getType().getEnumConstants();
        if (constants == null) {
            throw new SQLException("Could not get enum-constants for field " + fieldType + ", not an enum or maybe generic?");
        }
        for (final Enum<?> enumVal : constants) {
            enumStringMap.put(this.getEnumName(enumVal), enumVal);
        }
        return enumStringMap;
    }
    
    @Override
    public int getDefaultWidth() {
        return EnumStringType.DEFAULT_WIDTH;
    }
    
    protected String getEnumName(final Enum<?> enumVal) {
        return enumVal.name();
    }
    
    static {
        EnumStringType.DEFAULT_WIDTH = 100;
        singleTon = new EnumStringType();
    }
}

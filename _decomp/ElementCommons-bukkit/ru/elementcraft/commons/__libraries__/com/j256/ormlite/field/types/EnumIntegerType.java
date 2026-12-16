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

public class EnumIntegerType extends BaseEnumType
{
    private static final EnumIntegerType singleTon;
    
    public static EnumIntegerType getSingleton() {
        return EnumIntegerType.singleTon;
    }
    
    private EnumIntegerType() {
        super(SqlType.INTEGER);
    }
    
    protected EnumIntegerType(final SqlType sqlType, final Class<?>[] classes) {
        super(sqlType, classes);
    }
    
    @Override
    public Object parseDefaultString(final FieldType fieldType, final String defaultStr) {
        return Integer.parseInt(defaultStr);
    }
    
    @Override
    public Object resultToSqlArg(final FieldType fieldType, final DatabaseResults results, final int columnPos) throws SQLException {
        return results.getInt(columnPos);
    }
    
    @Override
    public Object sqlArgToJava(final FieldType fieldType, final Object sqlArg, final int columnPos) throws SQLException {
        if (fieldType == null) {
            return sqlArg;
        }
        final Integer valInteger = (Integer)sqlArg;
        final Map<Integer, Enum<?>> enumIntMap = (Map<Integer, Enum<?>>)fieldType.getDataTypeConfigObj();
        if (enumIntMap == null) {
            return BaseEnumType.enumVal(fieldType, valInteger, null, fieldType.getUnknownEnumVal());
        }
        return BaseEnumType.enumVal(fieldType, valInteger, enumIntMap.get(valInteger), fieldType.getUnknownEnumVal());
    }
    
    @Override
    public Object javaToSqlArg(final FieldType fieldType, final Object obj) {
        final Enum<?> enumVal = (Enum<?>)obj;
        return enumVal.ordinal();
    }
    
    @Override
    public boolean isEscapedValue() {
        return false;
    }
    
    @Override
    public Object makeConfigObject(final FieldType fieldType) throws SQLException {
        final Map<Integer, Enum<?>> enumIntMap = new HashMap<Integer, Enum<?>>();
        final Enum<?>[] constants = (Enum<?>[])fieldType.getType().getEnumConstants();
        if (constants == null) {
            throw new SQLException("Could not get enum-constants for field " + fieldType);
        }
        for (final Enum<?> enumVal : constants) {
            enumIntMap.put(enumVal.ordinal(), enumVal);
        }
        return enumIntMap;
    }
    
    @Override
    public Class<?> getPrimaryClass() {
        return Integer.TYPE;
    }
    
    static {
        singleTon = new EnumIntegerType();
    }
}

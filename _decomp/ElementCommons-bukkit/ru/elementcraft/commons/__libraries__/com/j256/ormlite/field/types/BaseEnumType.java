// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types;

import java.lang.reflect.Field;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.SqlType;

public abstract class BaseEnumType extends BaseDataType
{
    protected BaseEnumType(final SqlType sqlType, final Class<?>[] classes) {
        super(sqlType, classes);
    }
    
    protected BaseEnumType(final SqlType sqlType) {
        super(sqlType);
    }
    
    protected static Enum<?> enumVal(final FieldType fieldType, final Object val, final Enum<?> enumVal, final Enum<?> unknownEnumVal) throws SQLException {
        if (enumVal != null) {
            return enumVal;
        }
        if (unknownEnumVal == null) {
            throw new SQLException("Cannot get enum value of '" + val + "' for field " + fieldType);
        }
        return unknownEnumVal;
    }
    
    @Override
    public boolean isValidForField(final Field field) {
        return field.getType().isEnum();
    }
}

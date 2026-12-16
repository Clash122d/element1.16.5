// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types;

import java.lang.reflect.Field;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseResults;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.SqlType;

public class VoidType extends BaseDataType
{
    VoidType() {
        super(null, new Class[0]);
    }
    
    @Override
    public Object parseDefaultString(final FieldType fieldType, final String defaultStr) {
        return null;
    }
    
    @Override
    public Object resultToSqlArg(final FieldType fieldType, final DatabaseResults results, final int columnPos) {
        return null;
    }
    
    @Override
    public boolean isValidForField(final Field field) {
        return false;
    }
}

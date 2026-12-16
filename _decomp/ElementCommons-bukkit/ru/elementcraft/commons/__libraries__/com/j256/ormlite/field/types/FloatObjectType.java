// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types;

import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseResults;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.SqlType;

public class FloatObjectType extends BaseDataType
{
    private static final FloatObjectType singleTon;
    
    public static FloatObjectType getSingleton() {
        return FloatObjectType.singleTon;
    }
    
    private FloatObjectType() {
        super(SqlType.FLOAT, new Class[] { Float.class });
    }
    
    protected FloatObjectType(final SqlType sqlType, final Class<?>[] classes) {
        super(sqlType, classes);
    }
    
    @Override
    public Object resultToSqlArg(final FieldType fieldType, final DatabaseResults results, final int columnPos) throws SQLException {
        return results.getFloat(columnPos);
    }
    
    @Override
    public Object parseDefaultString(final FieldType fieldType, final String defaultStr) {
        return Float.parseFloat(defaultStr);
    }
    
    @Override
    public boolean isEscapedValue() {
        return false;
    }
    
    static {
        singleTon = new FloatObjectType();
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types;

import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseResults;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.SqlType;

public class DoubleObjectType extends BaseDataType
{
    private static final DoubleObjectType singleTon;
    
    public static DoubleObjectType getSingleton() {
        return DoubleObjectType.singleTon;
    }
    
    private DoubleObjectType() {
        super(SqlType.DOUBLE, new Class[] { Double.class });
    }
    
    protected DoubleObjectType(final SqlType sqlType, final Class<?>[] classes) {
        super(sqlType, classes);
    }
    
    @Override
    public Object parseDefaultString(final FieldType fieldType, final String defaultStr) {
        return Double.parseDouble(defaultStr);
    }
    
    @Override
    public Object resultToSqlArg(final FieldType fieldType, final DatabaseResults results, final int columnPos) throws SQLException {
        return results.getDouble(columnPos);
    }
    
    @Override
    public boolean isEscapedValue() {
        return false;
    }
    
    static {
        singleTon = new DoubleObjectType();
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types;

import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseResults;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.SqlType;

public class ShortObjectType extends BaseDataType
{
    private static final ShortObjectType singleTon;
    
    public static ShortObjectType getSingleton() {
        return ShortObjectType.singleTon;
    }
    
    private ShortObjectType() {
        super(SqlType.SHORT, new Class[] { Short.class });
    }
    
    protected ShortObjectType(final SqlType sqlType, final Class<?>[] classes) {
        super(sqlType, classes);
    }
    
    @Override
    public Object parseDefaultString(final FieldType fieldType, final String defaultStr) {
        return Short.parseShort(defaultStr);
    }
    
    @Override
    public Object resultToSqlArg(final FieldType fieldType, final DatabaseResults results, final int columnPos) throws SQLException {
        return results.getShort(columnPos);
    }
    
    @Override
    public Object convertIdNumber(final Number number) {
        return number.shortValue();
    }
    
    @Override
    public boolean isEscapedValue() {
        return false;
    }
    
    @Override
    public boolean isValidForVersion() {
        return true;
    }
    
    @Override
    public Object moveToNextValue(final Object currentValue) {
        if (currentValue == null) {
            return 1;
        }
        return (short)((short)currentValue + 1);
    }
    
    static {
        singleTon = new ShortObjectType();
    }
}

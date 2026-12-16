// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types;

import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseResults;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.SqlType;

public class IntegerObjectType extends BaseDataType
{
    private static final IntegerObjectType singleTon;
    
    public static IntegerObjectType getSingleton() {
        return IntegerObjectType.singleTon;
    }
    
    private IntegerObjectType() {
        super(SqlType.INTEGER, new Class[] { Integer.class });
    }
    
    protected IntegerObjectType(final SqlType sqlType, final Class<?>[] classes) {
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
    public Object convertIdNumber(final Number number) {
        return number.intValue();
    }
    
    @Override
    public boolean isEscapedValue() {
        return false;
    }
    
    @Override
    public boolean isValidGeneratedType() {
        return true;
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
        return (int)currentValue + 1;
    }
    
    static {
        singleTon = new IntegerObjectType();
    }
}

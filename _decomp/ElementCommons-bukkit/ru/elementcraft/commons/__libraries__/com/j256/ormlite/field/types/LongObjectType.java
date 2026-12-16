// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types;

import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseResults;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.SqlType;

public class LongObjectType extends BaseDataType
{
    private static final LongObjectType singleTon;
    
    public static LongObjectType getSingleton() {
        return LongObjectType.singleTon;
    }
    
    private LongObjectType() {
        super(SqlType.LONG, new Class[] { Long.class });
    }
    
    protected LongObjectType(final SqlType sqlType, final Class<?>[] classes) {
        super(sqlType, classes);
    }
    
    @Override
    public Object parseDefaultString(final FieldType fieldType, final String defaultStr) {
        return Long.parseLong(defaultStr);
    }
    
    @Override
    public Object resultToSqlArg(final FieldType fieldType, final DatabaseResults results, final int columnPos) throws SQLException {
        return results.getLong(columnPos);
    }
    
    @Override
    public Object convertIdNumber(final Number number) {
        return number.longValue();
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
            return 1L;
        }
        return (long)currentValue + 1L;
    }
    
    static {
        singleTon = new LongObjectType();
    }
}

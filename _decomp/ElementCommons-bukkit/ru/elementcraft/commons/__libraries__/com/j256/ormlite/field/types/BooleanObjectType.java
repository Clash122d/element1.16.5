// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types;

import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseResults;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.SqlType;

public class BooleanObjectType extends BaseDataType
{
    private static final BooleanObjectType singleTon;
    
    public static BooleanObjectType getSingleton() {
        return BooleanObjectType.singleTon;
    }
    
    private BooleanObjectType() {
        super(SqlType.BOOLEAN, new Class[] { Boolean.class });
    }
    
    protected BooleanObjectType(final SqlType sqlType, final Class<?>[] classes) {
        super(sqlType, classes);
    }
    
    protected BooleanObjectType(final SqlType sqlType) {
        super(sqlType);
    }
    
    @Override
    public Object parseDefaultString(final FieldType fieldType, final String defaultStr) {
        return Boolean.parseBoolean(defaultStr);
    }
    
    @Override
    public Object resultToSqlArg(final FieldType fieldType, final DatabaseResults results, final int columnPos) throws SQLException {
        return results.getBoolean(columnPos);
    }
    
    @Override
    public boolean isEscapedValue() {
        return false;
    }
    
    @Override
    public boolean isAppropriateId() {
        return false;
    }
    
    static {
        singleTon = new BooleanObjectType();
    }
}

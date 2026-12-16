// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types;

import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseResults;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.SqlType;

public class StringType extends BaseDataType
{
    public static int DEFAULT_WIDTH;
    private static final StringType singleTon;
    
    public static StringType getSingleton() {
        return StringType.singleTon;
    }
    
    private StringType() {
        super(SqlType.STRING, new Class[] { String.class });
    }
    
    protected StringType(final SqlType sqlType, final Class<?>[] classes) {
        super(sqlType, classes);
    }
    
    protected StringType(final SqlType sqlType) {
        super(sqlType);
    }
    
    @Override
    public Object parseDefaultString(final FieldType fieldType, final String defaultStr) {
        return defaultStr;
    }
    
    @Override
    public Object resultToSqlArg(final FieldType fieldType, final DatabaseResults results, final int columnPos) throws SQLException {
        return results.getString(columnPos);
    }
    
    @Override
    public int getDefaultWidth() {
        return StringType.DEFAULT_WIDTH;
    }
    
    static {
        StringType.DEFAULT_WIDTH = 255;
        singleTon = new StringType();
    }
}

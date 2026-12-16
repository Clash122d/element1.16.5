// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types;

import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseResults;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import java.util.UUID;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.SqlType;

public class UuidType extends BaseDataType
{
    public static int DEFAULT_WIDTH;
    private static final UuidType singleTon;
    
    public static UuidType getSingleton() {
        return UuidType.singleTon;
    }
    
    private UuidType() {
        super(SqlType.STRING, new Class[] { UUID.class });
    }
    
    protected UuidType(final SqlType sqlType) {
        super(sqlType);
    }
    
    protected UuidType(final SqlType sqlType, final Class<?>[] classes) {
        super(sqlType, classes);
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
    public Object sqlArgToJava(final FieldType fieldType, final Object sqlArg, final int columnPos) throws SQLException {
        final String uuidStr = (String)sqlArg;
        try {
            return UUID.fromString(uuidStr);
        }
        catch (final IllegalArgumentException e) {
            throw new SQLException("Problems with column " + columnPos + " parsing UUID-string '" + uuidStr + "'", e);
        }
    }
    
    @Override
    public Object javaToSqlArg(final FieldType fieldType, final Object obj) {
        final UUID uuid = (UUID)obj;
        return uuid.toString();
    }
    
    @Override
    public boolean isValidGeneratedType() {
        return true;
    }
    
    @Override
    public boolean isSelfGeneratedId() {
        return true;
    }
    
    @Override
    public Object generateId() {
        return UUID.randomUUID();
    }
    
    @Override
    public int getDefaultWidth() {
        return UuidType.DEFAULT_WIDTH;
    }
    
    static {
        UuidType.DEFAULT_WIDTH = 48;
        singleTon = new UuidType();
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.field;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseResults;
import java.sql.SQLException;

public abstract class BaseFieldConverter implements FieldConverter
{
    @Override
    public Object javaToSqlArg(final FieldType fieldType, final Object javaObject) throws SQLException {
        return javaObject;
    }
    
    @Override
    public Object resultToJava(final FieldType fieldType, final DatabaseResults results, final int columnPos) throws SQLException {
        final Object value = this.resultToSqlArg(fieldType, results, columnPos);
        if (value == null) {
            return null;
        }
        return this.sqlArgToJava(fieldType, value, columnPos);
    }
    
    @Override
    public Object sqlArgToJava(final FieldType fieldType, final Object sqlArg, final int columnPos) throws SQLException {
        return sqlArg;
    }
    
    @Override
    public boolean isStreamType() {
        return false;
    }
    
    @Override
    public Object makeConfigObject(final FieldType fieldType) throws SQLException {
        return null;
    }
}

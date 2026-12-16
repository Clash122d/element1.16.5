// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.field;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseResults;
import java.sql.SQLException;

public interface FieldConverter
{
    Object parseDefaultString(final FieldType p0, final String p1) throws SQLException;
    
    Object javaToSqlArg(final FieldType p0, final Object p1) throws SQLException;
    
    Object resultToSqlArg(final FieldType p0, final DatabaseResults p1, final int p2) throws SQLException;
    
    Object resultToJava(final FieldType p0, final DatabaseResults p1, final int p2) throws SQLException;
    
    Object sqlArgToJava(final FieldType p0, final Object p1, final int p2) throws SQLException;
    
    SqlType getSqlType();
    
    boolean isStreamType();
    
    Object resultStringToJava(final FieldType p0, final String p1, final int p2) throws SQLException;
    
    Object makeConfigObject(final FieldType p0) throws SQLException;
}

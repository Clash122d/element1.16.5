// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.support;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.SqlType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.ObjectCache;
import java.sql.SQLException;

public interface CompiledStatement extends AutoCloseable
{
    int getColumnCount() throws SQLException;
    
    String getColumnName(final int p0) throws SQLException;
    
    int runUpdate() throws SQLException;
    
    DatabaseResults runQuery(final ObjectCache p0) throws SQLException;
    
    int runExecute() throws SQLException;
    
    void closeQuietly();
    
    void cancel() throws SQLException;
    
    void setObject(final int p0, final Object p1, final SqlType p2) throws SQLException;
    
    void setMaxRows(final int p0) throws SQLException;
    
    void setQueryTimeout(final long p0) throws SQLException;
    
    String getStatement();
}

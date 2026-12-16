// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.support;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.db.DatabaseType;
import java.sql.SQLException;

public interface ConnectionSource extends AutoCloseable
{
    DatabaseConnection getReadOnlyConnection(final String p0) throws SQLException;
    
    DatabaseConnection getReadWriteConnection(final String p0) throws SQLException;
    
    void releaseConnection(final DatabaseConnection p0) throws SQLException;
    
    boolean saveSpecialConnection(final DatabaseConnection p0) throws SQLException;
    
    void clearSpecialConnection(final DatabaseConnection p0);
    
    DatabaseConnection getSpecialConnection(final String p0);
    
    void closeQuietly();
    
    DatabaseType getDatabaseType();
    
    boolean isOpen(final String p0);
    
    boolean isSingleConnection(final String p0);
}

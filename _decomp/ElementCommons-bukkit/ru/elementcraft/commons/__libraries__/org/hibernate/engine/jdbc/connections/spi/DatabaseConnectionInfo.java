// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.DatabaseVersion;

public interface DatabaseConnectionInfo
{
    String getJdbcUrl();
    
    String getJdbcDriver();
    
    DatabaseVersion getDialectVersion();
    
    String getAutoCommitMode();
    
    String getIsolationLevel();
    
    Integer getPoolMinSize();
    
    Integer getPoolMaxSize();
    
    String toInfoString();
}

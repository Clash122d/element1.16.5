// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.spi;

import java.sql.SQLException;
import java.sql.Connection;
import java.io.Serializable;

public interface JdbcConnectionAccess extends Serializable
{
    Connection obtainConnection() throws SQLException;
    
    void releaseConnection(final Connection p0) throws SQLException;
    
    boolean supportsAggressiveRelease();
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.internal.DatabaseConnectionInfoImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import java.sql.SQLException;
import java.sql.Connection;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.Wrapped;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;

public interface MultiTenantConnectionProvider<T> extends Service, Wrapped
{
    Connection getAnyConnection() throws SQLException;
    
    void releaseAnyConnection(final Connection p0) throws SQLException;
    
    Connection getConnection(final T p0) throws SQLException;
    
    void releaseConnection(final T p0, final Connection p1) throws SQLException;
    
    boolean supportsAggressiveRelease();
    
    default DatabaseConnectionInfo getDatabaseConnectionInfo(final Dialect dialect) {
        return new DatabaseConnectionInfoImpl(dialect);
    }
}

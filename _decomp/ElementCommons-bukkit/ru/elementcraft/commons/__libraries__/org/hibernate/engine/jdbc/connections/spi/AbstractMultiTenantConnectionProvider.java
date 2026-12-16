// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.service.UnknownUnwrapTypeException;
import java.sql.SQLException;
import java.sql.Connection;

public abstract class AbstractMultiTenantConnectionProvider<T> implements MultiTenantConnectionProvider<T>
{
    protected abstract ConnectionProvider getAnyConnectionProvider();
    
    protected abstract ConnectionProvider selectConnectionProvider(final T p0);
    
    @Override
    public Connection getAnyConnection() throws SQLException {
        return this.getAnyConnectionProvider().getConnection();
    }
    
    @Override
    public void releaseAnyConnection(final Connection connection) throws SQLException {
        this.getAnyConnectionProvider().closeConnection(connection);
    }
    
    @Override
    public Connection getConnection(final T tenantIdentifier) throws SQLException {
        return this.selectConnectionProvider(tenantIdentifier).getConnection();
    }
    
    @Override
    public void releaseConnection(final T tenantIdentifier, final Connection connection) throws SQLException {
        this.selectConnectionProvider(tenantIdentifier).closeConnection(connection);
    }
    
    @Override
    public boolean supportsAggressiveRelease() {
        return this.getAnyConnectionProvider().supportsAggressiveRelease();
    }
    
    @Override
    public boolean isUnwrappableAs(final Class<?> unwrapType) {
        return ConnectionProvider.class.isAssignableFrom(unwrapType) || MultiTenantConnectionProvider.class.isAssignableFrom(unwrapType);
    }
    
    @Override
    public <T> T unwrap(final Class<T> unwrapType) {
        if (MultiTenantConnectionProvider.class.isAssignableFrom(unwrapType)) {
            return (T)this;
        }
        if (ConnectionProvider.class.isAssignableFrom(unwrapType)) {
            return (T)this.getAnyConnectionProvider();
        }
        throw new UnknownUnwrapTypeException(unwrapType);
    }
}

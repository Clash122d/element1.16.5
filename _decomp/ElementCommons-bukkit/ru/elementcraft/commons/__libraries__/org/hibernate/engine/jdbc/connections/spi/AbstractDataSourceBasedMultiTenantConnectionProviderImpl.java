// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.service.UnknownUnwrapTypeException;
import java.sql.SQLException;
import java.sql.Connection;
import javax.sql.DataSource;

public abstract class AbstractDataSourceBasedMultiTenantConnectionProviderImpl<T> implements MultiTenantConnectionProvider<T>
{
    protected abstract DataSource selectAnyDataSource();
    
    protected abstract DataSource selectDataSource(final T p0);
    
    @Override
    public Connection getAnyConnection() throws SQLException {
        return this.selectAnyDataSource().getConnection();
    }
    
    @Override
    public void releaseAnyConnection(final Connection connection) throws SQLException {
        connection.close();
    }
    
    @Override
    public Connection getConnection(final T tenantIdentifier) throws SQLException {
        return this.selectDataSource(tenantIdentifier).getConnection();
    }
    
    @Override
    public void releaseConnection(final T tenantIdentifier, final Connection connection) throws SQLException {
        connection.close();
    }
    
    @Override
    public boolean supportsAggressiveRelease() {
        return true;
    }
    
    @Override
    public boolean isUnwrappableAs(final Class<?> unwrapType) {
        return DataSource.class.isAssignableFrom(unwrapType) || MultiTenantConnectionProvider.class.isAssignableFrom(unwrapType);
    }
    
    @Override
    public <T> T unwrap(final Class<T> unwrapType) {
        if (MultiTenantConnectionProvider.class.isAssignableFrom(unwrapType)) {
            return (T)this;
        }
        if (DataSource.class.isAssignableFrom(unwrapType)) {
            return (T)this.selectAnyDataSource();
        }
        throw new UnknownUnwrapTypeException(unwrapType);
    }
}

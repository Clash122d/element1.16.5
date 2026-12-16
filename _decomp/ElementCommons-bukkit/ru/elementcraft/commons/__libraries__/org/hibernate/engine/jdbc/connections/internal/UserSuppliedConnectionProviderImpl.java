// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.internal;

import java.sql.SQLException;
import java.sql.Connection;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.UnknownUnwrapTypeException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.spi.ConnectionProvider;

public class UserSuppliedConnectionProviderImpl implements ConnectionProvider
{
    @Override
    public boolean isUnwrappableAs(final Class<?> unwrapType) {
        return ConnectionProvider.class.equals(unwrapType) || UserSuppliedConnectionProviderImpl.class.isAssignableFrom(unwrapType);
    }
    
    @Override
    public <T> T unwrap(final Class<T> unwrapType) {
        if (ConnectionProvider.class.equals(unwrapType) || UserSuppliedConnectionProviderImpl.class.isAssignableFrom(unwrapType)) {
            return (T)this;
        }
        throw new UnknownUnwrapTypeException(unwrapType);
    }
    
    @Override
    public Connection getConnection() throws SQLException {
        throw new UnsupportedOperationException("The application must supply JDBC connections");
    }
    
    @Override
    public void closeConnection(final Connection connection) throws SQLException {
        throw new UnsupportedOperationException("The application must supply JDBC connections");
    }
    
    @Override
    public boolean supportsAggressiveRelease() {
        return false;
    }
}

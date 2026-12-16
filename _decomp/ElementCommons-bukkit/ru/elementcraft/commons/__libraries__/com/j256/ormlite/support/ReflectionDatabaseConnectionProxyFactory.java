// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.support;

import java.sql.SQLException;
import java.lang.reflect.Constructor;

public class ReflectionDatabaseConnectionProxyFactory implements DatabaseConnectionProxyFactory
{
    private final Class<? extends DatabaseConnection> proxyClass;
    private final Constructor<? extends DatabaseConnection> constructor;
    
    public ReflectionDatabaseConnectionProxyFactory(final Class<? extends DatabaseConnection> proxyClass) throws IllegalArgumentException {
        this.proxyClass = proxyClass;
        try {
            this.constructor = proxyClass.getConstructor(DatabaseConnection.class);
        }
        catch (final Exception e) {
            throw new IllegalArgumentException("Could not find constructor with DatabaseConnection argument in " + proxyClass);
        }
    }
    
    @Override
    public DatabaseConnection createProxy(final DatabaseConnection realConnection) throws SQLException {
        try {
            return (DatabaseConnection)this.constructor.newInstance(realConnection);
        }
        catch (final Exception e) {
            throw new SQLException("Could not create a new instance of " + this.proxyClass, e);
        }
    }
}

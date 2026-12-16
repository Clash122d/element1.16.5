// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.internal;

import java.sql.ResultSet;
import java.sql.Statement;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import java.lang.reflect.Method;
import java.sql.Connection;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.SchemaNameResolver;

public class DefaultSchemaNameResolver implements SchemaNameResolver
{
    private static final Logger log;
    public static final DefaultSchemaNameResolver INSTANCE;
    
    private DefaultSchemaNameResolver() {
    }
    
    private SchemaNameResolver determineAppropriateResolverDelegate(final Connection connection) {
        try {
            final Class<? extends Connection> jdbcConnectionClass = connection.getClass();
            final Method getSchemaMethod = jdbcConnectionClass.getMethod("getSchema", (Class<?>[])new Class[0]);
            if (getSchemaMethod.getReturnType().equals(String.class)) {
                try {
                    connection.getSchema();
                    return new SchemaNameResolverJava17Delegate();
                }
                catch (final AbstractMethodError e) {
                    DefaultSchemaNameResolver.log.debugf("Unable to use Java 1.7 Connection#getSchema", new Object[0]);
                    return SchemaNameResolverFallbackDelegate.INSTANCE;
                }
            }
            DefaultSchemaNameResolver.log.debugf("Unable to use Java 1.7 Connection#getSchema", new Object[0]);
            return SchemaNameResolverFallbackDelegate.INSTANCE;
        }
        catch (final Exception e2) {
            DefaultSchemaNameResolver.log.debugf("Unable to use Java 1.7 Connection#getSchema : An error occurred trying to resolve the connection default schema resolver: %s", e2.getMessage());
            return SchemaNameResolverFallbackDelegate.INSTANCE;
        }
    }
    
    @Override
    public String resolveSchemaName(final Connection connection, final Dialect dialect) throws SQLException {
        final SchemaNameResolver delegate = this.determineAppropriateResolverDelegate(connection);
        return delegate.resolveSchemaName(connection, dialect);
    }
    
    static {
        log = Logger.getLogger(DefaultSchemaNameResolver.class);
        INSTANCE = new DefaultSchemaNameResolver();
    }
    
    public static class SchemaNameResolverJava17Delegate implements SchemaNameResolver
    {
        @Override
        public String resolveSchemaName(final Connection connection, final Dialect dialect) throws SQLException {
            return connection.getSchema();
        }
    }
    
    public static class SchemaNameResolverFallbackDelegate implements SchemaNameResolver
    {
        public static final SchemaNameResolverFallbackDelegate INSTANCE;
        
        @Override
        public String resolveSchemaName(final Connection connection, final Dialect dialect) throws SQLException {
            final String command = dialect.getCurrentSchemaCommand();
            if (command == null) {
                throw new HibernateException("Use of DefaultSchemaNameResolver requires Dialect to provide the proper SQL statement/command but provided Dialect [" + dialect.getClass().getName() + "] did not return anything from Dialect#getCurrentSchemaCommand");
            }
            try (final Statement statement = connection.createStatement();
                 final ResultSet resultSet = statement.executeQuery(dialect.getCurrentSchemaCommand())) {
                return resultSet.next() ? resultSet.getString(1) : null;
            }
        }
        
        static {
            INSTANCE = new SchemaNameResolverFallbackDelegate();
        }
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.internal;

import java.sql.SQLException;
import java.sql.DriverManager;
import java.sql.Connection;
import java.util.Properties;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;

public class DriverManagerConnectionCreator extends BasicConnectionCreator
{
    public DriverManagerConnectionCreator(final ServiceRegistryImplementor serviceRegistry, final String url, final Properties connectionProps, final Boolean autocommit, final Integer isolation, final String initSql) {
        super(serviceRegistry, url, connectionProps, autocommit, isolation, initSql);
    }
    
    @Override
    protected Connection makeConnection(final String url, final Properties connectionProps) {
        try {
            return DriverManager.getConnection(url, connectionProps);
        }
        catch (final SQLException e) {
            throw this.convertSqlException("Error calling DriverManager.getConnection()", e);
        }
    }
}

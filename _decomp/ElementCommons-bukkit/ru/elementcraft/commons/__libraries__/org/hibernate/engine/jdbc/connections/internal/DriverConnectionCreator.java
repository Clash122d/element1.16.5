// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.internal;

import java.sql.SQLException;
import java.sql.Connection;
import java.util.Properties;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;
import java.sql.Driver;

public class DriverConnectionCreator extends BasicConnectionCreator
{
    private final Driver driver;
    
    public DriverConnectionCreator(final Driver driver, final ServiceRegistryImplementor serviceRegistry, final String url, final Properties connectionProps, final Boolean autocommit, final Integer isolation, final String initSql) {
        super(serviceRegistry, url, connectionProps, autocommit, isolation, initSql);
        this.driver = driver;
    }
    
    @Override
    protected Connection makeConnection(final String url, final Properties connectionProps) {
        try {
            return this.driver.connect(url, connectionProps);
        }
        catch (final SQLException e) {
            throw this.convertSqlException("Error calling Driver.connect()", e);
        }
    }
}

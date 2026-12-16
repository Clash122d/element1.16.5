// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.internal;

import java.util.Map;
import java.util.Properties;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;
import java.sql.Driver;

public class ConnectionCreatorFactoryImpl implements ConnectionCreatorFactory
{
    public static final ConnectionCreatorFactory INSTANCE;
    
    private ConnectionCreatorFactoryImpl() {
    }
    
    @Override
    public ConnectionCreator create(final Driver driver, final ServiceRegistryImplementor serviceRegistry, final String url, final Properties connectionProps, final Boolean autoCommit, final Integer isolation, final String initSql, final Map<String, Object> configurationValues) {
        if (driver == null) {
            return new DriverManagerConnectionCreator(serviceRegistry, url, connectionProps, autoCommit, isolation, initSql);
        }
        return new DriverConnectionCreator(driver, serviceRegistry, url, connectionProps, autoCommit, isolation, initSql);
    }
    
    static {
        INSTANCE = new ConnectionCreatorFactoryImpl();
    }
}

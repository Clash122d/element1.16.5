// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoadingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.spi.DataSourceBasedMultiTenantConnectionProviderImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.spi.MultiTenantConnectionProvider;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.StandardServiceInitiator;

public class MultiTenantConnectionProviderInitiator implements StandardServiceInitiator<MultiTenantConnectionProvider<?>>
{
    private static final Logger log;
    public static final MultiTenantConnectionProviderInitiator INSTANCE;
    
    @Override
    public Class<MultiTenantConnectionProvider<?>> getServiceInitiated() {
        return (Class<MultiTenantConnectionProvider<?>>)MultiTenantConnectionProvider.class;
    }
    
    @Override
    public MultiTenantConnectionProvider<?> initiateService(final Map<String, Object> configurationValues, final ServiceRegistryImplementor registry) {
        if (!configurationValues.containsKey("hibernate.multi_tenant_connection_provider")) {
            return null;
        }
        final Object configValue = configurationValues.get("hibernate.multi_tenant_connection_provider");
        if (configValue == null) {
            final Object dataSourceConfigValue = configurationValues.get("hibernate.connection.datasource");
            if (dataSourceConfigValue instanceof String) {
                return new DataSourceBasedMultiTenantConnectionProviderImpl<Object>();
            }
            return null;
        }
        else {
            if (configValue instanceof MultiTenantConnectionProvider) {
                return (MultiTenantConnectionProvider)configValue;
            }
            Class<MultiTenantConnectionProvider<?>> implClass;
            if (configValue instanceof Class) {
                final Class<MultiTenantConnectionProvider<?>> clazz = implClass = (Class)configValue;
            }
            else {
                final String className = configValue.toString();
                final ClassLoaderService classLoaderService = registry.requireService(ClassLoaderService.class);
                try {
                    implClass = classLoaderService.classForName(className);
                }
                catch (final ClassLoadingException cle) {
                    MultiTenantConnectionProviderInitiator.log.warn("Unable to locate specified class [" + className, (Throwable)cle);
                    throw new ServiceException("Unable to locate specified multi-tenant connection provider [" + className);
                }
            }
            try {
                return implClass.newInstance();
            }
            catch (final Exception e) {
                MultiTenantConnectionProviderInitiator.log.warn("Unable to instantiate specified class [" + implClass.getName(), (Throwable)e);
                throw new ServiceException("Unable to instantiate specified multi-tenant connection provider [" + implClass.getName());
            }
        }
    }
    
    static {
        log = Logger.getLogger(MultiTenantConnectionProviderInitiator.class);
        INSTANCE = new MultiTenantConnectionProviderInitiator();
    }
}

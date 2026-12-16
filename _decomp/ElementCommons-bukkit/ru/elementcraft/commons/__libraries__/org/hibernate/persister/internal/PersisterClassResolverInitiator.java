// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceException;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.spi.PersisterClassResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.StandardServiceInitiator;

public class PersisterClassResolverInitiator implements StandardServiceInitiator<PersisterClassResolver>
{
    public static final PersisterClassResolverInitiator INSTANCE;
    public static final String IMPL_NAME = "hibernate.persister.resolver";
    
    @Override
    public Class<PersisterClassResolver> getServiceInitiated() {
        return PersisterClassResolver.class;
    }
    
    @Override
    public PersisterClassResolver initiateService(final Map<String, Object> configurationValues, final ServiceRegistryImplementor registry) {
        final Object customImpl = configurationValues.get("hibernate.persister.resolver");
        if (customImpl == null) {
            return new StandardPersisterClassResolver();
        }
        if (customImpl instanceof PersisterClassResolver) {
            return (PersisterClassResolver)customImpl;
        }
        final Class<? extends PersisterClassResolver> customImplClass = (customImpl instanceof Class) ? ((Class)customImpl) : this.locate(registry, customImpl.toString());
        try {
            return (PersisterClassResolver)customImplClass.newInstance();
        }
        catch (final Exception e) {
            throw new ServiceException("Could not initialize custom PersisterClassResolver impl [" + customImplClass.getName(), (Throwable)e);
        }
    }
    
    private Class<? extends PersisterClassResolver> locate(final ServiceRegistryImplementor registry, final String className) {
        return registry.requireService(ClassLoaderService.class).classForName(className);
    }
    
    static {
        INSTANCE = new PersisterClassResolverInitiator();
    }
}

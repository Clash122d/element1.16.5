// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.service.internal;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.SessionFactoryServiceRegistryBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.SessionFactoryServiceContributor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.SessionFactoryServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.SessionFactoryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.SessionFactoryServiceRegistryFactory;

public class SessionFactoryServiceRegistryFactoryImpl implements SessionFactoryServiceRegistryFactory
{
    private final ServiceRegistryImplementor theBasicServiceRegistry;
    
    public SessionFactoryServiceRegistryFactoryImpl(final ServiceRegistryImplementor theBasicServiceRegistry) {
        this.theBasicServiceRegistry = theBasicServiceRegistry;
    }
    
    @Override
    public SessionFactoryServiceRegistry buildServiceRegistry(final SessionFactoryImplementor sessionFactory, final SessionFactoryOptions options) {
        final ClassLoaderService cls = options.getServiceRegistry().requireService(ClassLoaderService.class);
        final SessionFactoryServiceRegistryBuilderImpl builder = new SessionFactoryServiceRegistryBuilderImpl(this.theBasicServiceRegistry);
        for (final SessionFactoryServiceContributor contributor : cls.loadJavaServices(SessionFactoryServiceContributor.class)) {
            contributor.contribute(builder);
        }
        return builder.buildSessionFactoryServiceRegistry(sessionFactory, options);
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.service.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.SessionFactoryServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.SessionFactoryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.SessionFactoryServiceInitiator;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.SessionFactoryServiceRegistryBuilder;

public class SessionFactoryServiceRegistryBuilderImpl implements SessionFactoryServiceRegistryBuilder
{
    private final ServiceRegistryImplementor parent;
    private final List<SessionFactoryServiceInitiator<?>> initiators;
    private final List<ProvidedService<?>> providedServices;
    
    public SessionFactoryServiceRegistryBuilderImpl(final ServiceRegistryImplementor parent) {
        this.initiators = StandardSessionFactoryServiceInitiators.buildStandardServiceInitiatorList();
        this.providedServices = new ArrayList<ProvidedService<?>>();
        this.parent = parent;
    }
    
    @Override
    public SessionFactoryServiceRegistryBuilder addInitiator(final SessionFactoryServiceInitiator<?> initiator) {
        this.initiators.add(initiator);
        return this;
    }
    
    @Override
    public <R extends Service> SessionFactoryServiceRegistryBuilder addService(final Class<R> serviceRole, final R service) {
        this.providedServices.add(new ProvidedService<Object>((Class<Object>)serviceRole, service));
        return this;
    }
    
    public SessionFactoryServiceRegistry buildSessionFactoryServiceRegistry(final SessionFactoryImplementor sessionFactory, final SessionFactoryOptions options) {
        return SessionFactoryServiceRegistryImpl.create(this.parent, this.initiators, this.providedServices, sessionFactory, options);
    }
}

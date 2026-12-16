// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.service.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.event.service.spi.EventListenerRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.config.spi.ConfigurationService;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.Configurable;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceBinding;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceInitiator;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.SessionFactoryServiceInitiator;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.SessionFactoryOptions;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.SessionFactoryServiceInitiatorContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.SessionFactoryServiceRegistry;

public class SessionFactoryServiceRegistryImpl extends AbstractServiceRegistryImpl implements SessionFactoryServiceRegistry, SessionFactoryServiceInitiatorContext
{
    private static final Logger log;
    private final SessionFactoryOptions sessionFactoryOptions;
    private final SessionFactoryImplementor sessionFactory;
    
    private SessionFactoryServiceRegistryImpl(final ServiceRegistryImplementor parent, final SessionFactoryImplementor sessionFactory, final SessionFactoryOptions sessionFactoryOptions) {
        super(parent);
        this.sessionFactory = sessionFactory;
        this.sessionFactoryOptions = sessionFactoryOptions;
    }
    
    public static SessionFactoryServiceRegistryImpl create(final ServiceRegistryImplementor parent, final List<SessionFactoryServiceInitiator<?>> initiators, final List<ProvidedService<?>> providedServices, final SessionFactoryImplementor sessionFactory, final SessionFactoryOptions sessionFactoryOptions) {
        final SessionFactoryServiceRegistryImpl instance = new SessionFactoryServiceRegistryImpl(parent, sessionFactory, sessionFactoryOptions);
        instance.initialize(initiators, providedServices);
        return instance;
    }
    
    protected void initialize(final List<SessionFactoryServiceInitiator<?>> initiators, final List<ProvidedService<?>> providedServices) {
        super.initialize();
        for (final SessionFactoryServiceInitiator<?> initiator : initiators) {
            this.createServiceBinding(initiator);
        }
        for (final ProvidedService providedService : providedServices) {
            this.createServiceBinding((ProvidedService<Service>)providedService);
        }
    }
    
    @Override
    public <R extends Service> R initiateService(final ServiceInitiator<R> serviceInitiator) {
        final SessionFactoryServiceInitiator<R> sessionFactoryServiceInitiator = (SessionFactoryServiceInitiator)serviceInitiator;
        return sessionFactoryServiceInitiator.initiateService(this);
    }
    
    @Override
    public <R extends Service> void configureService(final ServiceBinding<R> serviceBinding) {
        if (serviceBinding.getService() instanceof Configurable) {
            ((Configurable)serviceBinding.getService()).configure(this.requireService(ConfigurationService.class).getSettings());
        }
    }
    
    @Override
    public SessionFactoryImplementor getSessionFactory() {
        return this.sessionFactory;
    }
    
    @Override
    public SessionFactoryOptions getSessionFactoryOptions() {
        return this.sessionFactoryOptions;
    }
    
    @Override
    public ServiceRegistryImplementor getServiceRegistry() {
        return this;
    }
    
    @Override
    public <R extends Service> R getService(final Class<R> serviceRole) {
        if (serviceRole.equals(EventListenerRegistry.class)) {
            SessionFactoryServiceRegistryImpl.log.debug("EventListenerRegistry access via ServiceRegistry is deprecated.  Use `sessionFactory.getEventEngine().getListenerRegistry()` instead");
            return (R)this.sessionFactory.getEventEngine().getListenerRegistry();
        }
        return super.getService(serviceRole);
    }
    
    static {
        log = Logger.getLogger(SessionFactoryServiceRegistryImpl.class);
    }
}

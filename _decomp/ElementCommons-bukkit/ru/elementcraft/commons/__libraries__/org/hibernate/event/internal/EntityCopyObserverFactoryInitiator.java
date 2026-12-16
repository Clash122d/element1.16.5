// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.selector.spi.StrategySelector;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EntityCopyObserver;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EntityCopyObserverFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.StandardServiceInitiator;

public class EntityCopyObserverFactoryInitiator implements StandardServiceInitiator<EntityCopyObserverFactory>
{
    public static final EntityCopyObserverFactoryInitiator INSTANCE;
    private static final CoreMessageLogger LOG;
    
    @Override
    public EntityCopyObserverFactory initiateService(final Map<String, Object> configurationValues, final ServiceRegistryImplementor registry) {
        final Object value = this.getConfigurationValue(configurationValues);
        if (value.equals("disallow") || value.equals(EntityCopyNotAllowedObserver.class.getName())) {
            EntityCopyObserverFactoryInitiator.LOG.debugf("Configured EntityCopyObserver strategy: %s", "disallow");
            return EntityCopyNotAllowedObserver.FACTORY_OF_SELF;
        }
        if (value.equals("allow") || value.equals(EntityCopyAllowedObserver.class.getName())) {
            EntityCopyObserverFactoryInitiator.LOG.debugf("Configured EntityCopyObserver strategy: %s", "allow");
            return EntityCopyAllowedObserver.FACTORY_OF_SELF;
        }
        if (value.equals("log") || value.equals(EntityCopyAllowedLoggedObserver.class.getName())) {
            EntityCopyObserverFactoryInitiator.LOG.debugf("Configured EntityCopyObserver strategy: %s", "log");
            return EntityCopyAllowedLoggedObserver.FACTORY_OF_SELF;
        }
        final EntityCopyObserver exampleInstance = registry.requireService(StrategySelector.class).resolveStrategy(EntityCopyObserver.class, value);
        final Class<?> observerType = exampleInstance.getClass();
        EntityCopyObserverFactoryInitiator.LOG.debugf("Configured EntityCopyObserver is a custom implementation of type %s", observerType.getName());
        return new EntityObserversFactoryFromClass(observerType);
    }
    
    private Object getConfigurationValue(final Map<?, ?> configurationValues) {
        final Object value = configurationValues.get("hibernate.event.merge.entity_copy_observer");
        if (value == null) {
            return "disallow";
        }
        if (value instanceof String) {
            return value.toString().trim();
        }
        return value;
    }
    
    @Override
    public Class<EntityCopyObserverFactory> getServiceInitiated() {
        return EntityCopyObserverFactory.class;
    }
    
    static {
        INSTANCE = new EntityCopyObserverFactoryInitiator();
        LOG = CoreLogging.messageLogger(EntityCopyObserverFactoryInitiator.class);
    }
    
    private static class EntityObserversFactoryFromClass implements EntityCopyObserverFactory
    {
        private final Class<?> value;
        
        public EntityObserversFactoryFromClass(final Class<?> value) {
            this.value = value;
        }
        
        @Override
        public EntityCopyObserver createEntityCopyObserver() {
            try {
                return (EntityCopyObserver)this.value.newInstance();
            }
            catch (final Exception e) {
                throw new HibernateException("Could not instantiate class of type " + this.value.getName());
            }
        }
    }
}

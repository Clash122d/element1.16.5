// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.Stoppable;
import java.util.Iterator;
import java.util.Collections;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.service.spi.EventListenerGroup;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.service.internal.EventListenerRegistryImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.event.internal.CallbacksFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.event.spi.CallbackRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.service.spi.EventListenerRegistry;
import java.util.Map;

public class EventEngine
{
    private final Map<String, EventType<?>> registeredEventTypes;
    private final EventListenerRegistry listenerRegistry;
    private final CallbackRegistry callbackRegistry;
    
    public EventEngine(final MetadataImplementor mappings, final SessionFactoryImplementor sessionFactory) {
        this.callbackRegistry = CallbacksFactory.buildCallbackRegistry(sessionFactory.getSessionFactoryOptions(), sessionFactory.getServiceRegistry(), mappings.getEntityBindings());
        final EventListenerRegistryImpl.Builder listenerRegistryBuilder = new EventListenerRegistryImpl.Builder(this.callbackRegistry, sessionFactory.getSessionFactoryOptions().isJpaBootstrap());
        final Map<String, EventType<?>> eventTypes = new HashMap<String, EventType<?>>();
        EventType.registerStandardTypes(eventTypes);
        final EventEngineContributions contributionManager = new EventEngineContributions() {
            @Override
            public <T> EventType<T> findEventType(final String name) {
                return eventTypes.get(name);
            }
            
            @Override
            public <T> EventType<T> contributeEventType(final String name, final Class<T> listenerRole) {
                final EventType<T> eventType = (EventType<T>)this.registerEventType(name, (Class<Object>)listenerRole);
                listenerRegistryBuilder.prepareListeners(eventType);
                return eventType;
            }
            
            private <T> EventType<T> registerEventType(final String name, final Class<T> listenerRole) {
                if (name == null) {
                    throw new HibernateException("Custom event-type name must be non-null.");
                }
                if (listenerRole == null) {
                    throw new HibernateException("Custom event-type listener role must be non-null.");
                }
                if (eventTypes.containsKey(name)) {
                    final EventType<?> existing = eventTypes.get(name);
                    throw new HibernateException("Custom event-type already registered: " + name + " => " + existing);
                }
                final EventType<T> eventType = EventType.create(name, listenerRole, eventTypes.size());
                eventTypes.put(name, eventType);
                return eventType;
            }
            
            @SafeVarargs
            @Override
            public final <T> EventType<T> contributeEventType(final String name, final Class<T> listenerRole, final T... defaultListeners) {
                final EventType<T> eventType = this.contributeEventType(name, listenerRole);
                if (defaultListeners != null) {
                    listenerRegistryBuilder.getListenerGroup(eventType).appendListeners(defaultListeners);
                }
                return eventType;
            }
            
            @Override
            public <T> void configureListeners(final EventType<T> eventType, final Consumer<EventListenerGroup<T>> action) {
                if (!eventTypes.containsValue(eventType)) {
                    throw new HibernateException("EventType [" + eventType + "] not registered");
                }
                action.accept(listenerRegistryBuilder.getListenerGroup(eventType));
            }
        };
        final Collection<EventEngineContributor> discoveredContributors = sessionFactory.getServiceRegistry().requireService(ClassLoaderService.class).loadJavaServices(EventEngineContributor.class);
        if (CollectionHelper.isNotEmpty(discoveredContributors)) {
            for (final EventEngineContributor contributor : discoveredContributors) {
                contributor.contribute(contributionManager);
            }
        }
        this.registeredEventTypes = Collections.unmodifiableMap((Map<? extends String, ? extends EventType<?>>)eventTypes);
        this.listenerRegistry = listenerRegistryBuilder.buildRegistry(this.registeredEventTypes);
    }
    
    public Collection<EventType<?>> getRegisteredEventTypes() {
        return this.registeredEventTypes.values();
    }
    
    public <T> EventType<T> findRegisteredEventType(final String name) {
        return (EventType)this.registeredEventTypes.get(name);
    }
    
    public EventListenerRegistry getListenerRegistry() {
        return this.listenerRegistry;
    }
    
    public CallbackRegistry getCallbackRegistry() {
        return this.callbackRegistry;
    }
    
    public void stop() {
        if (this.listenerRegistry instanceof Stoppable) {
            ((Stoppable)this.listenerRegistry).stop();
        }
        this.callbackRegistry.release();
    }
}

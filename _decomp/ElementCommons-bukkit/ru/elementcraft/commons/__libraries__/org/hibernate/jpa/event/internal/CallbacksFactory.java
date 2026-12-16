// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.jpa.event.internal;

import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.event.spi.Callback;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.event.spi.CallbackDefinition;
import java.util.List;
import java.util.Iterator;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.ManagedBeanRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.event.spi.CallbackRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.SessionFactoryOptions;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;

public final class CallbacksFactory
{
    private static final Logger log;
    
    public static CallbackRegistry buildCallbackRegistry(final SessionFactoryOptions options, final ServiceRegistry serviceRegistry, final Collection<PersistentClass> entityBindings) {
        if (!jpaCallBacksEnabled(options)) {
            return new EmptyCallbackRegistryImpl();
        }
        final ManagedBeanRegistry beanRegistry = serviceRegistry.getService(ManagedBeanRegistry.class);
        final CallbackRegistryImpl.Builder registryBuilder = new CallbackRegistryImpl.Builder();
        final Set<Class<?>> entityClasses = new HashSet<Class<?>>();
        for (final PersistentClass persistentClass : entityBindings) {
            if (persistentClass.getClassName() == null) {
                continue;
            }
            final Class<?> entityClass = persistentClass.getMappedClass();
            if (!entityClasses.add(entityClass)) {
                if (!CallbacksFactory.log.isDebugEnabled()) {
                    continue;
                }
                CallbacksFactory.log.debugf("Class [%s] already has callbacks registered; assuming this means the class was mapped twice (using hbm.xml entity-name support) - skipping subsequent registrationsto avoid duplicates", entityClass.getName());
            }
            else {
                registryBuilder.registerCallbacks(persistentClass.getMappedClass(), buildCallbacks(persistentClass.getCallbackDefinitions(), beanRegistry));
                for (final Property property : persistentClass.getDeclaredProperties()) {
                    registryBuilder.registerCallbacks(persistentClass.getMappedClass(), buildCallbacks(property.getCallbackDefinitions(), beanRegistry));
                }
            }
        }
        return registryBuilder.build();
    }
    
    private static Callback[] buildCallbacks(final List<CallbackDefinition> callbackDefinitions, final ManagedBeanRegistry beanRegistry) {
        if (callbackDefinitions == null || callbackDefinitions.isEmpty()) {
            return null;
        }
        final List<Callback> callbacks = new ArrayList<Callback>();
        for (final CallbackDefinition definition : callbackDefinitions) {
            callbacks.add(definition.createCallback(beanRegistry));
        }
        return callbacks.toArray(new Callback[0]);
    }
    
    private static boolean jpaCallBacksEnabled(final SessionFactoryOptions options) {
        return options.areJPACallbacksEnabled();
    }
    
    static {
        log = Logger.getLogger(CallbacksFactory.class);
    }
}

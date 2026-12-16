// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.selector.internal;

import java.util.HashSet;
import java.util.Collections;
import java.util.Collection;
import java.util.concurrent.Callable;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoadingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.selector.spi.StrategySelectionException;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.util.concurrent.ConcurrentHashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.selector.spi.StrategyCreator;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.selector.spi.StrategySelector;

public class StrategySelectorImpl implements StrategySelector
{
    private static final Logger log;
    private static final StrategyCreator STANDARD_STRATEGY_CREATOR;
    private final Map<Class, Map<String, Class>> namedStrategyImplementorByStrategyMap;
    private final Map<Class, LazyServiceResolver> lazyStrategyImplementorByStrategyMap;
    private final ClassLoaderService classLoaderService;
    
    public StrategySelectorImpl(final ClassLoaderService classLoaderService) {
        this.namedStrategyImplementorByStrategyMap = new ConcurrentHashMap<Class, Map<String, Class>>();
        this.lazyStrategyImplementorByStrategyMap = new ConcurrentHashMap<Class, LazyServiceResolver>();
        this.classLoaderService = classLoaderService;
    }
    
    public <T> void registerStrategyLazily(final Class<T> strategy, final LazyServiceResolver<T> resolver) {
        final LazyServiceResolver previous = this.lazyStrategyImplementorByStrategyMap.put(strategy, resolver);
        if (previous != null) {
            throw new HibernateException("Detected a second LazyServiceResolver replacing an existing LazyServiceResolver implementation for strategy " + strategy.getName());
        }
    }
    
    @Override
    public <T> void registerStrategyImplementor(final Class<T> strategy, final String name, final Class<? extends T> implementation) {
        final Map<String, Class> namedStrategyImplementorMap = this.namedStrategyImplementorByStrategyMap.computeIfAbsent(strategy, aClass -> new ConcurrentHashMap());
        final Class old = namedStrategyImplementorMap.put(name, implementation);
        if (old == null) {
            if (StrategySelectorImpl.log.isTraceEnabled()) {
                StrategySelectorImpl.log.trace(String.format("Registering named strategy selector [%s] : [%s] -> [%s]", strategy.getName(), name, implementation.getName()));
            }
        }
        else if (StrategySelectorImpl.log.isDebugEnabled()) {
            StrategySelectorImpl.log.debug(String.format("Registering named strategy selector [%s] : [%s] -> [%s] (replacing [%s])", strategy.getName(), name, implementation.getName(), old.getName()));
        }
    }
    
    @Override
    public <T> void unRegisterStrategyImplementor(final Class<T> strategy, final Class<? extends T> implementation) {
        final Map<String, Class> namedStrategyImplementorMap = this.namedStrategyImplementorByStrategyMap.get(strategy);
        if (namedStrategyImplementorMap == null) {
            StrategySelectorImpl.log.debug("Named strategy map did not exist on call to un-register");
            return;
        }
        final Iterator itr = namedStrategyImplementorMap.values().iterator();
        while (itr.hasNext()) {
            final Class registered = itr.next();
            if (registered.equals(implementation)) {
                itr.remove();
            }
        }
        if (namedStrategyImplementorMap.isEmpty()) {
            this.namedStrategyImplementorByStrategyMap.remove(strategy);
        }
    }
    
    @Override
    public <T> Class<? extends T> selectStrategyImplementor(final Class<T> strategy, final String name) {
        final Map<String, Class> namedStrategyImplementorMap = this.namedStrategyImplementorByStrategyMap.get(strategy);
        if (namedStrategyImplementorMap != null) {
            final Class registered = namedStrategyImplementorMap.get(name);
            if (registered != null) {
                return registered;
            }
        }
        final LazyServiceResolver lazyServiceResolver = this.lazyStrategyImplementorByStrategyMap.get(strategy);
        if (lazyServiceResolver != null) {
            final Class resolve = lazyServiceResolver.resolve(name);
            if (resolve != null) {
                return resolve;
            }
        }
        try {
            return this.classLoaderService.classForName(name);
        }
        catch (final ClassLoadingException e) {
            throw new StrategySelectionException("Unable to resolve name [" + name + "] as strategy [" + strategy.getName(), (Throwable)e);
        }
    }
    
    @Override
    public <T> T resolveStrategy(final Class<T> strategy, final Object strategyReference) {
        return this.resolveDefaultableStrategy(strategy, strategyReference, (T)null);
    }
    
    @Override
    public <T> T resolveDefaultableStrategy(final Class<T> strategy, final Object strategyReference, final T defaultValue) {
        return this.resolveDefaultableStrategy(strategy, strategyReference, () -> defaultValue);
    }
    
    @Override
    public <T> T resolveDefaultableStrategy(final Class<T> strategy, final Object strategyReference, final Callable<T> defaultResolver) {
        return this.resolveStrategy(strategy, strategyReference, defaultResolver, StrategySelectorImpl.STANDARD_STRATEGY_CREATOR);
    }
    
    @Override
    public <T> T resolveStrategy(final Class<T> strategy, final Object strategyReference, final T defaultValue, final StrategyCreator<T> creator) {
        return this.resolveStrategy(strategy, strategyReference, () -> defaultValue, creator);
    }
    
    @Override
    public Collection getRegisteredStrategyImplementors(final Class strategy) {
        final LazyServiceResolver lazyServiceResolver = this.lazyStrategyImplementorByStrategyMap.get(strategy);
        if (lazyServiceResolver != null) {
            throw new StrategySelectionException("Can't use this method on for strategy types which are embedded in the core library");
        }
        final Map<String, Class> registrations = this.namedStrategyImplementorByStrategyMap.get(strategy);
        if (registrations == null) {
            return Collections.emptySet();
        }
        return new HashSet(registrations.values());
    }
    
    @Override
    public <T> T resolveStrategy(final Class<T> strategy, final Object strategyReference, final Callable<T> defaultResolver, final StrategyCreator<T> creator) {
        if (strategyReference == null) {
            try {
                return defaultResolver.call();
            }
            catch (final Exception e) {
                throw new StrategySelectionException("Default-resolver threw exception", e);
            }
        }
        if (strategy.isInstance(strategyReference)) {
            return strategy.cast(strategyReference);
        }
        Class<? extends T> implementationClass;
        if (strategyReference instanceof Class) {
            implementationClass = (Class)strategyReference;
        }
        else {
            implementationClass = this.selectStrategyImplementor(strategy, strategyReference.toString());
        }
        try {
            return creator.create(implementationClass);
        }
        catch (final Exception e2) {
            throw new StrategySelectionException(String.format("Could not instantiate named strategy class [%s]", implementationClass.getName()), e2);
        }
    }
    
    static {
        log = Logger.getLogger(StrategySelectorImpl.class);
        STANDARD_STRATEGY_CREATOR = (strategyClass -> {
            try {
                return strategyClass.newInstance();
            }
            catch (final Exception e) {
                new StrategySelectionException(String.format("Could not instantiate named strategy class [%s]", strategyClass.getName()), e);
                throw;
            }
        });
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry;

import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.integrator.spi.IntegratorService;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.internal.BootstrapServiceRegistryImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.integrator.internal.IntegratorServiceImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.internal.ClassLoaderServiceImpl;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.selector.StrategyRegistration;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.selector.StrategyRegistrationProvider;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.internal.TcclLookupPrecedence;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.selector.internal.StrategySelectorBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.integrator.spi.Integrator;
import java.util.LinkedHashSet;

public class BootstrapServiceRegistryBuilder
{
    private final LinkedHashSet<Integrator> providedIntegrators;
    private List<ClassLoader> providedClassLoaders;
    private ClassLoaderService providedClassLoaderService;
    private final StrategySelectorBuilder strategySelectorBuilder;
    private TcclLookupPrecedence tcclLookupPrecedence;
    private boolean autoCloseRegistry;
    
    public BootstrapServiceRegistryBuilder() {
        this.providedIntegrators = new LinkedHashSet<Integrator>();
        this.strategySelectorBuilder = new StrategySelectorBuilder();
        this.tcclLookupPrecedence = TcclLookupPrecedence.AFTER;
        this.autoCloseRegistry = true;
    }
    
    public BootstrapServiceRegistryBuilder applyIntegrator(final Integrator integrator) {
        this.providedIntegrators.add(integrator);
        return this;
    }
    
    public BootstrapServiceRegistryBuilder applyClassLoader(final ClassLoader classLoader) {
        if (this.providedClassLoaders == null) {
            this.providedClassLoaders = new ArrayList<ClassLoader>();
        }
        this.providedClassLoaders.add(classLoader);
        return this;
    }
    
    public void applyTcclLookupPrecedence(final TcclLookupPrecedence precedence) {
        this.tcclLookupPrecedence = precedence;
    }
    
    public BootstrapServiceRegistryBuilder applyClassLoaderService(final ClassLoaderService classLoaderService) {
        this.providedClassLoaderService = classLoaderService;
        return this;
    }
    
    public <T> BootstrapServiceRegistryBuilder applyStrategySelector(final Class<T> strategy, final String name, final Class<? extends T> implementation) {
        this.strategySelectorBuilder.addExplicitStrategyRegistration(strategy, implementation, name);
        return this;
    }
    
    public BootstrapServiceRegistryBuilder applyStrategySelectors(final StrategyRegistrationProvider strategyRegistrationProvider) {
        for (final StrategyRegistration<?> strategyRegistration : strategyRegistrationProvider.getStrategyRegistrations()) {
            this.strategySelectorBuilder.addExplicitStrategyRegistration(strategyRegistration);
        }
        return this;
    }
    
    public BootstrapServiceRegistryBuilder disableAutoClose() {
        this.autoCloseRegistry = false;
        return this;
    }
    
    public BootstrapServiceRegistryBuilder enableAutoClose() {
        this.autoCloseRegistry = true;
        return this;
    }
    
    public BootstrapServiceRegistry build() {
        ClassLoaderService classLoaderService;
        if (this.providedClassLoaderService == null) {
            final Set<ClassLoader> classLoaders = new HashSet<ClassLoader>();
            if (this.providedClassLoaders != null) {
                classLoaders.addAll(this.providedClassLoaders);
            }
            classLoaderService = new ClassLoaderServiceImpl(classLoaders, this.tcclLookupPrecedence);
        }
        else {
            classLoaderService = this.providedClassLoaderService;
        }
        final IntegratorServiceImpl integratorService = IntegratorServiceImpl.create(this.providedIntegrators, classLoaderService);
        return new BootstrapServiceRegistryImpl(this.autoCloseRegistry, classLoaderService, this.strategySelectorBuilder.buildSelector(classLoaderService), integratorService);
    }
    
    public static void destroy(final ServiceRegistry serviceRegistry) {
        if (serviceRegistry == null) {
            return;
        }
        ((BootstrapServiceRegistryImpl)serviceRegistry).destroy();
    }
}

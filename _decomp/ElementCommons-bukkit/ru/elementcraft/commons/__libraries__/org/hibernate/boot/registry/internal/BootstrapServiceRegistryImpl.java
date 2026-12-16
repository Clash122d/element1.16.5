// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.internal.AbstractServiceRegistryImpl;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.Stoppable;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceException;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceInitiator;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;
import ru.elementcraft.commons.__libraries__.org.hibernate.integrator.internal.IntegratorServiceImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.selector.internal.StrategySelectorImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.internal.ClassLoaderServiceImpl;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.integrator.spi.IntegratorService;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.selector.spi.StrategySelector;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.org.hibernate.integrator.spi.Integrator;
import java.util.LinkedHashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceBinding;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.BootstrapServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;

public class BootstrapServiceRegistryImpl implements ServiceRegistryImplementor, BootstrapServiceRegistry, ServiceBinding.ServiceLifecycleOwner
{
    private static final CoreMessageLogger LOG;
    private final boolean autoCloseRegistry;
    private boolean active;
    private static final LinkedHashSet<Integrator> NO_INTEGRATORS;
    private final ServiceBinding<ClassLoaderService> classLoaderServiceBinding;
    private final ServiceBinding<StrategySelector> strategySelectorBinding;
    private final ServiceBinding<IntegratorService> integratorServiceBinding;
    private Set<ServiceRegistryImplementor> childRegistries;
    
    public BootstrapServiceRegistryImpl() {
        this(new ClassLoaderServiceImpl(), BootstrapServiceRegistryImpl.NO_INTEGRATORS);
    }
    
    public BootstrapServiceRegistryImpl(final ClassLoaderService classLoaderService, final LinkedHashSet<Integrator> providedIntegrators) {
        this(true, classLoaderService, providedIntegrators);
    }
    
    public BootstrapServiceRegistryImpl(final boolean autoCloseRegistry, final ClassLoaderService classLoaderService, final LinkedHashSet<Integrator> providedIntegrators) {
        this.active = true;
        this.autoCloseRegistry = autoCloseRegistry;
        this.classLoaderServiceBinding = new ServiceBinding<ClassLoaderService>(this, ClassLoaderService.class, classLoaderService);
        final StrategySelectorImpl strategySelector = new StrategySelectorImpl(classLoaderService);
        this.strategySelectorBinding = new ServiceBinding<StrategySelector>(this, StrategySelector.class, strategySelector);
        this.integratorServiceBinding = new ServiceBinding<IntegratorService>(this, IntegratorService.class, IntegratorServiceImpl.create(providedIntegrators, classLoaderService));
    }
    
    public BootstrapServiceRegistryImpl(final ClassLoaderService classLoaderService, final StrategySelector strategySelector, final IntegratorService integratorService) {
        this(true, classLoaderService, strategySelector, integratorService);
    }
    
    public BootstrapServiceRegistryImpl(final boolean autoCloseRegistry, final ClassLoaderService classLoaderService, final StrategySelector strategySelector, final IntegratorService integratorService) {
        this.active = true;
        this.autoCloseRegistry = autoCloseRegistry;
        this.classLoaderServiceBinding = new ServiceBinding<ClassLoaderService>(this, ClassLoaderService.class, classLoaderService);
        this.strategySelectorBinding = new ServiceBinding<StrategySelector>(this, StrategySelector.class, strategySelector);
        this.integratorServiceBinding = new ServiceBinding<IntegratorService>(this, IntegratorService.class, integratorService);
    }
    
    @Override
    public <R extends Service> R getService(final Class<R> serviceRole) {
        final ServiceBinding<R> binding = this.locateServiceBinding(serviceRole);
        return (R)((binding == null) ? null : binding.getService());
    }
    
    @Override
    public <R extends Service> ServiceBinding<R> locateServiceBinding(final Class<R> serviceRole) {
        if (ClassLoaderService.class.equals(serviceRole)) {
            return (ServiceBinding<R>)this.classLoaderServiceBinding;
        }
        if (StrategySelector.class.equals(serviceRole)) {
            return (ServiceBinding<R>)this.strategySelectorBinding;
        }
        if (IntegratorService.class.equals(serviceRole)) {
            return (ServiceBinding<R>)this.integratorServiceBinding;
        }
        return null;
    }
    
    @Override
    public synchronized void destroy() {
        if (!this.active) {
            return;
        }
        this.active = false;
        this.destroy(this.classLoaderServiceBinding);
        this.destroy(this.strategySelectorBinding);
        this.destroy(this.integratorServiceBinding);
        if (this.childRegistries != null) {
            for (final ServiceRegistry serviceRegistry : this.childRegistries) {
                if (serviceRegistry instanceof ServiceRegistryImplementor) {
                    final ServiceRegistryImplementor serviceRegistryImplementor = (ServiceRegistryImplementor)serviceRegistry;
                    serviceRegistryImplementor.destroy();
                }
            }
        }
    }
    
    private synchronized void destroy(final ServiceBinding serviceBinding) {
        serviceBinding.getLifecycleOwner().stopService((ServiceBinding<Service>)serviceBinding);
    }
    
    public boolean isActive() {
        return this.active;
    }
    
    @Override
    public ServiceRegistry getParentServiceRegistry() {
        return null;
    }
    
    @Override
    public <R extends Service> R initiateService(final ServiceInitiator<R> serviceInitiator) {
        throw new ServiceException("Boot-strap registry should only contain provided services");
    }
    
    @Override
    public <R extends Service> void configureService(final ServiceBinding<R> binding) {
        throw new ServiceException("Boot-strap registry should only contain provided services");
    }
    
    @Override
    public <R extends Service> void injectDependencies(final ServiceBinding<R> binding) {
        throw new ServiceException("Boot-strap registry should only contain provided services");
    }
    
    @Override
    public <R extends Service> void startService(final ServiceBinding<R> binding) {
        throw new ServiceException("Boot-strap registry should only contain provided services");
    }
    
    @Override
    public synchronized <R extends Service> void stopService(final ServiceBinding<R> binding) {
        final Service service = binding.getService();
        if (service instanceof Stoppable) {
            try {
                ((Stoppable)service).stop();
            }
            catch (final Exception e) {
                BootstrapServiceRegistryImpl.LOG.unableToStopService(service.getClass(), e);
            }
        }
    }
    
    @Override
    public synchronized void registerChild(final ServiceRegistryImplementor child) {
        if (this.childRegistries == null) {
            this.childRegistries = new HashSet<ServiceRegistryImplementor>();
        }
        if (!this.childRegistries.add(child)) {
            BootstrapServiceRegistryImpl.LOG.warnf("Child ServiceRegistry [%s] was already registered; this will end badly later...", child);
        }
    }
    
    @Override
    public synchronized void deRegisterChild(final ServiceRegistryImplementor child) {
        if (this.childRegistries == null) {
            throw new IllegalStateException("No child ServiceRegistry registrations found");
        }
        this.childRegistries.remove(child);
        if (this.childRegistries.isEmpty()) {
            if (this.autoCloseRegistry) {
                BootstrapServiceRegistryImpl.LOG.debug("Implicitly destroying Boot-strap registry on de-registration of all child ServiceRegistries");
                this.destroy();
            }
            else {
                BootstrapServiceRegistryImpl.LOG.debug("Skipping implicitly destroying Boot-strap registry on de-registration of all child ServiceRegistries");
            }
        }
    }
    
    @Override
    public <T extends Service> T fromRegistryOrChildren(final Class<T> serviceRole) {
        return AbstractServiceRegistryImpl.fromRegistryOrChildren(serviceRole, this, this.childRegistries);
    }
    
    static {
        LOG = CoreLogging.messageLogger(BootstrapServiceRegistryImpl.class);
        NO_INTEGRATORS = new LinkedHashSet<Integrator>();
    }
}

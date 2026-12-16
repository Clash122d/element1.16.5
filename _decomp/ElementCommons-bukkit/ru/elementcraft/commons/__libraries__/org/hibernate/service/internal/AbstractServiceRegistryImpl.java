// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.service.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.Stoppable;
import java.util.ListIterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.Startable;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.InjectService;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryAwareService;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceException;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.UnknownServiceException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceInitiator;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.BootstrapServiceRegistry;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.config.ConfigurationHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.cfg.Environment;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.Set;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;
import java.util.concurrent.ConcurrentMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceBinding;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;

public abstract class AbstractServiceRegistryImpl implements ServiceRegistryImplementor, ServiceBinding.ServiceLifecycleOwner
{
    private static final CoreMessageLogger log;
    public static final String ALLOW_CRAWLING = "hibernate.service.allow_crawling";
    private volatile ServiceRegistryImplementor parent;
    private final boolean allowCrawling;
    private final ConcurrentMap<Class<?>, ServiceBinding<?>> serviceBindingMap;
    private final ConcurrentMap<Class<?>, Class<?>> roleXref;
    private final ConcurrentMap<Class<?>, Service> initializedServiceByRole;
    private final List<ServiceBinding<?>> serviceBindingList;
    private final boolean autoCloseRegistry;
    private Set<ServiceRegistryImplementor> childRegistries;
    private final AtomicBoolean active;
    
    protected AbstractServiceRegistryImpl(final ServiceRegistryImplementor parent) {
        this(parent, true);
    }
    
    protected AbstractServiceRegistryImpl(final ServiceRegistryImplementor parent, final boolean autoCloseRegistry) {
        this.serviceBindingMap = new ConcurrentHashMap<Class<?>, ServiceBinding<?>>();
        this.roleXref = new ConcurrentHashMap<Class<?>, Class<?>>();
        this.initializedServiceByRole = new ConcurrentHashMap<Class<?>, Service>();
        this.serviceBindingList = (List<ServiceBinding<?>>)CollectionHelper.arrayList(20);
        this.active = new AtomicBoolean(true);
        this.parent = parent;
        this.allowCrawling = ConfigurationHelper.getBoolean("hibernate.service.allow_crawling", Environment.getProperties(), true);
        this.autoCloseRegistry = autoCloseRegistry;
    }
    
    public AbstractServiceRegistryImpl(final BootstrapServiceRegistry bootstrapServiceRegistry) {
        this(bootstrapServiceRegistry, true);
    }
    
    public AbstractServiceRegistryImpl(final BootstrapServiceRegistry bootstrapServiceRegistry, final boolean autoCloseRegistry) {
        this.serviceBindingMap = new ConcurrentHashMap<Class<?>, ServiceBinding<?>>();
        this.roleXref = new ConcurrentHashMap<Class<?>, Class<?>>();
        this.initializedServiceByRole = new ConcurrentHashMap<Class<?>, Service>();
        this.serviceBindingList = (List<ServiceBinding<?>>)CollectionHelper.arrayList(20);
        this.active = new AtomicBoolean(true);
        if (!(bootstrapServiceRegistry instanceof ServiceRegistryImplementor)) {
            throw new IllegalArgumentException("ServiceRegistry parent needs to implement ServiceRegistryImplementor");
        }
        this.parent = (ServiceRegistryImplementor)bootstrapServiceRegistry;
        this.allowCrawling = ConfigurationHelper.getBoolean("hibernate.service.allow_crawling", Environment.getProperties(), true);
        this.autoCloseRegistry = autoCloseRegistry;
    }
    
    protected void initialize() {
        if (this.parent != null) {
            this.parent.registerChild(this);
        }
    }
    
    protected <R extends Service> void createServiceBinding(final ServiceInitiator<R> initiator) {
        final ServiceBinding<?> serviceBinding = new ServiceBinding<Object>(this, initiator);
        this.serviceBindingMap.put(initiator.getServiceInitiated(), serviceBinding);
    }
    
    protected <R extends Service> void createServiceBinding(final ProvidedService<R> providedService) {
        ServiceBinding<R> binding = this.locateServiceBinding(providedService.getServiceRole(), false);
        if (binding == null) {
            binding = new ServiceBinding<R>(this, providedService.getServiceRole(), providedService.getService());
            this.serviceBindingMap.put(providedService.getServiceRole(), binding);
        }
        this.registerService(binding, providedService.getService());
    }
    
    protected void visitServiceBindings(final Consumer<ServiceBinding<?>> action) {
        this.serviceBindingList.forEach(action);
    }
    
    @Override
    public ServiceRegistry getParentServiceRegistry() {
        return this.parent;
    }
    
    @Override
    public <R extends Service> ServiceBinding<R> locateServiceBinding(final Class<R> serviceRole) {
        return this.locateServiceBinding(serviceRole, true);
    }
    
    protected <R extends Service> ServiceBinding<R> locateServiceBinding(final Class<R> serviceRole, final boolean checkParent) {
        ServiceBinding<R> serviceBinding = (ServiceBinding<R>)this.serviceBindingMap.get(serviceRole);
        if (serviceBinding == null && checkParent && this.parent != null) {
            serviceBinding = this.parent.locateServiceBinding(serviceRole);
        }
        if (serviceBinding != null) {
            return serviceBinding;
        }
        if (!this.allowCrawling) {
            return null;
        }
        final Class<?> alternative = this.roleXref.get(serviceRole);
        if (alternative != null) {
            return (ServiceBinding)this.serviceBindingMap.get(alternative);
        }
        for (final ServiceBinding<?> binding : this.serviceBindingMap.values()) {
            if (serviceRole.isAssignableFrom(binding.getServiceRole())) {
                AbstractServiceRegistryImpl.log.alternateServiceRole(serviceRole.getName(), binding.getServiceRole().getName());
                this.registerAlternate(serviceRole, binding.getServiceRole());
                return (ServiceBinding<R>)binding;
            }
            if (binding.getService() != null && serviceRole.isInstance(binding.getService())) {
                AbstractServiceRegistryImpl.log.alternateServiceRole(serviceRole.getName(), binding.getServiceRole().getName());
                this.registerAlternate(serviceRole, binding.getServiceRole());
                return (ServiceBinding<R>)binding;
            }
        }
        return null;
    }
    
    private void registerAlternate(final Class<?> alternate, final Class<?> target) {
        this.roleXref.put(alternate, target);
    }
    
    @Override
    public <R extends Service> R getService(final Class<R> serviceRole) {
        if (ClassLoaderService.class == serviceRole && this.parent != null) {
            return this.parent.getService(serviceRole);
        }
        R service = serviceRole.cast(this.initializedServiceByRole.get(serviceRole));
        if (service != null) {
            return service;
        }
        synchronized (this) {
            service = serviceRole.cast(this.initializedServiceByRole.get(serviceRole));
            if (service != null) {
                return service;
            }
            final ServiceBinding<R> serviceBinding = this.locateServiceBinding(serviceRole);
            if (serviceBinding == null) {
                throw new UnknownServiceException(serviceRole);
            }
            service = serviceBinding.getService();
            if (service == null) {
                service = this.initializeService(serviceBinding);
            }
            if (service != null) {
                this.initializedServiceByRole.put((Class<?>)serviceRole, (Object)service);
            }
            return service;
        }
    }
    
    protected <R extends Service> void registerService(final ServiceBinding<R> serviceBinding, final R service) {
        serviceBinding.setService(service);
        synchronized (this.serviceBindingList) {
            this.serviceBindingList.add(serviceBinding);
        }
    }
    
    private <R extends Service> R initializeService(final ServiceBinding<R> serviceBinding) {
        if (AbstractServiceRegistryImpl.log.isTraceEnabled()) {
            AbstractServiceRegistryImpl.log.tracev("Initializing service [role={0}]", serviceBinding.getServiceRole().getName());
        }
        final R service = (R)this.createService((ServiceBinding<Service>)serviceBinding);
        if (service == null) {
            return null;
        }
        serviceBinding.getLifecycleOwner().injectDependencies(serviceBinding);
        serviceBinding.getLifecycleOwner().configureService(serviceBinding);
        serviceBinding.getLifecycleOwner().startService(serviceBinding);
        return service;
    }
    
    protected <R extends Service> R createService(final ServiceBinding<R> serviceBinding) {
        final ServiceInitiator<R> serviceInitiator = serviceBinding.getServiceInitiator();
        if (serviceInitiator == null) {
            throw new UnknownServiceException(serviceBinding.getServiceRole());
        }
        try {
            final R service = serviceBinding.getLifecycleOwner().initiateService(serviceInitiator);
            if (service != null) {
                this.registerService(serviceBinding, service);
            }
            return service;
        }
        catch (final ServiceException e) {
            throw e;
        }
        catch (final Exception e2) {
            throw new ServiceException("Unable to create requested service [" + serviceBinding.getServiceRole().getName() + "] due to: " + e2.getMessage(), (Throwable)e2);
        }
    }
    
    @Override
    public <R extends Service> void injectDependencies(final ServiceBinding<R> serviceBinding) {
        final R service = serviceBinding.getService();
        this.applyInjections(service);
        if (service instanceof ServiceRegistryAwareService) {
            ((ServiceRegistryAwareService)service).injectServices(this);
        }
    }
    
    private <R extends Service> void applyInjections(final R service) {
        try {
            for (final Method method : service.getClass().getMethods()) {
                final InjectService injectService = method.getAnnotation(InjectService.class);
                if (injectService != null) {
                    this.processInjection(service, method, injectService);
                }
            }
        }
        catch (final NullPointerException e) {
            AbstractServiceRegistryImpl.log.error("NPE injecting service deps : " + service.getClass().getName());
        }
    }
    
    private <T extends Service> void processInjection(final T service, final Method injectionMethod, final InjectService injectService) {
        final Class<?>[] parameterTypes = injectionMethod.getParameterTypes();
        if (injectionMethod.getParameterCount() != 1) {
            throw new ServiceDependencyException("Encountered @InjectService on method with unexpected number of parameters");
        }
        Class dependentServiceRole = injectService.serviceRole();
        if (dependentServiceRole == null || dependentServiceRole.equals(Void.class)) {
            dependentServiceRole = parameterTypes[0];
        }
        final Service dependantService = this.getService((Class<Service>)dependentServiceRole);
        if (dependantService == null) {
            if (injectService.required()) {
                throw new ServiceDependencyException("Dependency [" + dependentServiceRole + "] declared by service [" + service + "] not found");
            }
        }
        else {
            try {
                injectionMethod.invoke(service, dependantService);
            }
            catch (final Exception e) {
                throw new ServiceDependencyException("Cannot inject dependency service", e);
            }
        }
    }
    
    @Override
    public <R extends Service> void startService(final ServiceBinding<R> serviceBinding) {
        if (serviceBinding.getService() instanceof Startable) {
            ((Startable)serviceBinding.getService()).start();
        }
    }
    
    public boolean isActive() {
        return this.active.get();
    }
    
    @Override
    public synchronized void destroy() {
        if (this.active.compareAndSet(true, false)) {
            try {
                this.initializedServiceByRole.clear();
                synchronized (this.serviceBindingList) {
                    final ListIterator<ServiceBinding<?>> serviceBindingsIterator = this.serviceBindingList.listIterator(this.serviceBindingList.size());
                    while (serviceBindingsIterator.hasPrevious()) {
                        final ServiceBinding<?> serviceBinding = serviceBindingsIterator.previous();
                        serviceBinding.getLifecycleOwner().stopService(serviceBinding);
                    }
                    this.serviceBindingList.clear();
                }
                this.serviceBindingMap.clear();
            }
            finally {
                if (this.parent != null) {
                    this.parent.deRegisterChild(this);
                }
            }
        }
    }
    
    @Override
    public synchronized <R extends Service> void stopService(final ServiceBinding<R> binding) {
        final Service service = binding.getService();
        if (service instanceof Stoppable) {
            try {
                ((Stoppable)service).stop();
            }
            catch (final Exception e) {
                AbstractServiceRegistryImpl.log.unableToStopService(service.getClass(), e);
            }
        }
    }
    
    @Override
    public synchronized void registerChild(final ServiceRegistryImplementor child) {
        if (this.childRegistries == null) {
            this.childRegistries = new HashSet<ServiceRegistryImplementor>();
        }
        if (!this.childRegistries.add(child)) {
            AbstractServiceRegistryImpl.log.warnf("Child ServiceRegistry [%s] was already registered; this will end badly later...", child);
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
                AbstractServiceRegistryImpl.log.debug("Implicitly destroying ServiceRegistry on de-registration of all child ServiceRegistries");
                this.destroy();
            }
            else {
                AbstractServiceRegistryImpl.log.debug("Skipping implicitly destroying ServiceRegistry on de-registration of all child ServiceRegistries");
            }
        }
    }
    
    public synchronized void resetParent(final BootstrapServiceRegistry newParent) {
        if (this.parent != null) {
            this.parent.deRegisterChild(this);
        }
        if (newParent != null) {
            if (!(newParent instanceof ServiceRegistryImplementor)) {
                throw new IllegalArgumentException("ServiceRegistry parent needs to implement ServiceRegistryImplementor");
            }
            (this.parent = (ServiceRegistryImplementor)newParent).registerChild(this);
        }
        else {
            this.parent = null;
        }
    }
    
    @Override
    public <T extends Service> T fromRegistryOrChildren(final Class<T> serviceRole) {
        return fromRegistryOrChildren(serviceRole, this, this.childRegistries);
    }
    
    public static <T extends Service> T fromRegistryOrChildren(final Class<T> serviceRole, final ServiceRegistryImplementor serviceRegistry, final Set<ServiceRegistryImplementor> childRegistries) {
        final T localService = serviceRegistry.getService(serviceRole);
        if (localService != null) {
            return localService;
        }
        if (childRegistries != null) {
            for (final ServiceRegistryImplementor childRegistry : childRegistries) {
                final T extracted = childRegistry.getService(serviceRole);
                if (extracted != null) {
                    return extracted;
                }
            }
        }
        return null;
    }
    
    public synchronized void reactivate() {
        if (!this.active.compareAndSet(false, true)) {
            throw new IllegalStateException("Was not inactive, could not reactivate");
        }
    }
    
    static {
        log = CoreLogging.messageLogger(AbstractServiceRegistryImpl.class);
    }
}

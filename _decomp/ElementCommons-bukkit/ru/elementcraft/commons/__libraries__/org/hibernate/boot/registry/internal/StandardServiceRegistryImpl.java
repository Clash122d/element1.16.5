// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.Configurable;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;
import java.util.HashMap;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceBinding;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceInitiator;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.internal.ProvidedService;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.StandardServiceInitiator;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.BootstrapServiceRegistry;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.StandardServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.internal.AbstractServiceRegistryImpl;

public class StandardServiceRegistryImpl extends AbstractServiceRegistryImpl implements StandardServiceRegistry
{
    private Map<String, Object> configurationValues;
    
    protected StandardServiceRegistryImpl(final boolean autoCloseRegistry, final BootstrapServiceRegistry bootstrapServiceRegistry, final Map<String, Object> configurationValues) {
        super(bootstrapServiceRegistry, autoCloseRegistry);
        this.configurationValues = normalize(configurationValues);
    }
    
    public static StandardServiceRegistryImpl create(final BootstrapServiceRegistry bootstrapServiceRegistry, final List<StandardServiceInitiator<?>> serviceInitiators, final List<ProvidedService<?>> providedServices, final Map<String, Object> configurationValues) {
        return create(true, bootstrapServiceRegistry, serviceInitiators, providedServices, configurationValues);
    }
    
    public static StandardServiceRegistryImpl create(final boolean autoCloseRegistry, final BootstrapServiceRegistry bootstrapServiceRegistry, final List<StandardServiceInitiator<?>> serviceInitiators, final List<ProvidedService<?>> providedServices, final Map<String, Object> configurationValues) {
        final StandardServiceRegistryImpl instance = new StandardServiceRegistryImpl(autoCloseRegistry, bootstrapServiceRegistry, configurationValues);
        instance.initialize();
        instance.applyServiceRegistrations(serviceInitiators, providedServices);
        return instance;
    }
    
    protected void applyServiceRegistrations(final List<StandardServiceInitiator<?>> serviceInitiators, final List<ProvidedService<?>> providedServices) {
        try {
            for (final ServiceInitiator<?> initiator : serviceInitiators) {
                this.createServiceBinding(initiator);
            }
            for (final ProvidedService providedService : providedServices) {
                this.createServiceBinding((ProvidedService<Service>)providedService);
            }
        }
        catch (final RuntimeException e) {
            this.visitServiceBindings(binding -> binding.getLifecycleOwner().stopService((ServiceBinding<Service>)binding));
            throw e;
        }
    }
    
    public synchronized void resetAndReactivate(final BootstrapServiceRegistry bootstrapServiceRegistry, final List<StandardServiceInitiator<?>> serviceInitiators, final List<ProvidedService<?>> providedServices, final Map<?, ?> configurationValues) {
        if (super.isActive()) {
            throw new IllegalStateException("Can't reactivate an active registry");
        }
        super.resetParent(bootstrapServiceRegistry);
        this.configurationValues = new HashMap<String, Object>((Map<? extends String, ?>)configurationValues);
        super.reactivate();
        this.applyServiceRegistrations(serviceInitiators, providedServices);
    }
    
    @Override
    public synchronized <R extends Service> R initiateService(final ServiceInitiator<R> serviceInitiator) {
        return ((StandardServiceInitiator)serviceInitiator).initiateService(this.configurationValues, this);
    }
    
    @Override
    public synchronized <R extends Service> void configureService(final ServiceBinding<R> serviceBinding) {
        if (serviceBinding.getService() instanceof Configurable) {
            ((Configurable)serviceBinding.getService()).configure(this.configurationValues);
        }
    }
    
    @Override
    public synchronized void destroy() {
        super.destroy();
        this.configurationValues = null;
    }
    
    private static Map<String, Object> normalize(final Map<String, Object> configurationValues) {
        final Object jdbcUrl = configurationValues.get("ru.elementcraft.commons.__libraries__.jakarta.persistence.jdbc.url");
        if (jdbcUrl != null) {
            configurationValues.putIfAbsent("hibernate.connection.url", jdbcUrl);
        }
        final Object username = configurationValues.get("ru.elementcraft.commons.__libraries__.jakarta.persistence.jdbc.user");
        if (username != null) {
            configurationValues.putIfAbsent("hibernate.connection.username", username);
        }
        final Object password = configurationValues.get("ru.elementcraft.commons.__libraries__.jakarta.persistence.jdbc.password");
        if (password != null) {
            configurationValues.putIfAbsent("hibernate.connection.password", password);
        }
        final Object driver = configurationValues.get("ru.elementcraft.commons.__libraries__.jakarta.persistence.jdbc.driver");
        if (driver != null) {
            configurationValues.putIfAbsent("hibernate.connection.driver_class", driver);
        }
        final Object nonJtaDatasource = configurationValues.get("ru.elementcraft.commons.__libraries__.jakarta.persistence.nonJtaDataSource");
        if (nonJtaDatasource != null) {
            configurationValues.putIfAbsent("hibernate.connection.datasource", nonJtaDatasource);
        }
        final Object jtaDatasource = configurationValues.get("ru.elementcraft.commons.__libraries__.jakarta.persistence.jtaDataSource");
        if (jtaDatasource != null) {
            configurationValues.putIfAbsent("hibernate.connection.datasource", jtaDatasource);
        }
        return configurationValues;
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.integrator.internal;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.internal.CollectionCacheInvalidator;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.beanvalidation.BeanValidationIntegrator;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.org.hibernate.integrator.spi.Integrator;
import java.util.LinkedHashSet;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.integrator.spi.IntegratorService;

public class IntegratorServiceImpl implements IntegratorService
{
    private static final Logger LOG;
    private final LinkedHashSet<Integrator> integrators;
    
    private IntegratorServiceImpl() {
        this.integrators = new LinkedHashSet<Integrator>();
    }
    
    public static IntegratorServiceImpl create(final LinkedHashSet<Integrator> providedIntegrators, final ClassLoaderService classLoaderService) {
        final IntegratorServiceImpl instance = new IntegratorServiceImpl();
        instance.addIntegrator(new BeanValidationIntegrator());
        instance.addIntegrator(new CollectionCacheInvalidator());
        for (final Integrator integrator : providedIntegrators) {
            instance.addIntegrator(integrator);
        }
        for (final Integrator integrator : classLoaderService.loadJavaServices(Integrator.class)) {
            instance.addIntegrator(integrator);
        }
        return instance;
    }
    
    private void addIntegrator(final Integrator integrator) {
        if (IntegratorServiceImpl.LOG.isDebugEnabled()) {
            IntegratorServiceImpl.LOG.debugf("Adding Integrator [%s].", integrator.getClass().getName());
        }
        this.integrators.add(integrator);
    }
    
    @Override
    public Iterable<Integrator> getIntegrators() {
        return this.integrators;
    }
    
    static {
        LOG = Logger.getLogger(IntegratorServiceImpl.class.getName());
    }
}

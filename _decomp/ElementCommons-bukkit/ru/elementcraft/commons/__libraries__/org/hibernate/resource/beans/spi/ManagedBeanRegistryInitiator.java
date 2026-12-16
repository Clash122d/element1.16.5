// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoadingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.InstantiationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.selector.spi.StrategySelector;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.container.internal.CdiBeanContainerBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.internal.BeansMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.config.spi.ConfigurationService;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.container.spi.BeanContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.internal.ManagedBeanRegistryImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.StandardServiceInitiator;

public class ManagedBeanRegistryInitiator implements StandardServiceInitiator<ManagedBeanRegistry>
{
    public static final ManagedBeanRegistryInitiator INSTANCE;
    
    @Override
    public Class<ManagedBeanRegistry> getServiceInitiated() {
        return ManagedBeanRegistry.class;
    }
    
    @Override
    public ManagedBeanRegistry initiateService(final Map<String, Object> configurationValues, final ServiceRegistryImplementor serviceRegistry) {
        return new ManagedBeanRegistryImpl(this.resolveBeanContainer(configurationValues, serviceRegistry));
    }
    
    private BeanContainer resolveBeanContainer(final Map<?, ?> configurationValues, final ServiceRegistryImplementor serviceRegistry) {
        final ClassLoaderService classLoaderService = serviceRegistry.requireService(ClassLoaderService.class);
        final ConfigurationService cfgSvc = serviceRegistry.requireService(ConfigurationService.class);
        final Object explicitBeanContainer = configurationValues.get("hibernate.resource.beans.container");
        if (explicitBeanContainer != null) {
            return this.interpretExplicitBeanContainer(explicitBeanContainer, classLoaderService, serviceRegistry);
        }
        final boolean isCdiAvailable = isCdiAvailable(classLoaderService);
        Object beanManagerRef = cfgSvc.getSettings().get("javax.persistence.bean.manager");
        if (beanManagerRef == null) {
            beanManagerRef = cfgSvc.getSettings().get("ru.elementcraft.commons.__libraries__.jakarta.persistence.bean.manager");
        }
        if (beanManagerRef != null) {
            if (!isCdiAvailable) {
                BeansMessageLogger.BEANS_MSG_LOGGER.beanManagerButCdiNotAvailable(beanManagerRef);
            }
            return CdiBeanContainerBuilder.fromBeanManagerReference(beanManagerRef, serviceRegistry);
        }
        if (isCdiAvailable) {
            BeansMessageLogger.BEANS_MSG_LOGGER.noBeanManagerButCdiAvailable();
        }
        return null;
    }
    
    private BeanContainer interpretExplicitBeanContainer(final Object explicitSetting, final ClassLoaderService classLoaderService, final ServiceRegistryImplementor serviceRegistry) {
        if (explicitSetting == null) {
            return null;
        }
        if (explicitSetting instanceof BeanContainer) {
            return (BeanContainer)explicitSetting;
        }
        Class<?> containerClass;
        if (explicitSetting instanceof Class) {
            containerClass = (Class)explicitSetting;
        }
        else {
            final String name = explicitSetting.toString();
            final Class<?> selected = serviceRegistry.requireService(StrategySelector.class).selectStrategyImplementor(BeanContainer.class, name);
            if (selected != null) {
                containerClass = selected;
            }
            else {
                containerClass = classLoaderService.classForName(name);
            }
        }
        try {
            return (BeanContainer)containerClass.newInstance();
        }
        catch (final Exception e) {
            throw new InstantiationException("Unable to instantiate specified BeanContainer", containerClass, e);
        }
    }
    
    private static boolean isCdiAvailable(final ClassLoaderService classLoaderService) {
        try {
            cdiBeanManagerClass(classLoaderService);
            return true;
        }
        catch (final ClassLoadingException e) {
            return false;
        }
    }
    
    public static Class<?> cdiBeanManagerClass(final ClassLoaderService classLoaderService) throws ClassLoadingException {
        try {
            return classLoaderService.classForName("jakarta.enterprise.inject.spi.BeanManager");
        }
        catch (final ClassLoadingException e) {
            return classLoaderService.classForName("jakarta.enterprise.inject.spi.BeanManager");
        }
    }
    
    static {
        INSTANCE = new ManagedBeanRegistryInitiator();
    }
}

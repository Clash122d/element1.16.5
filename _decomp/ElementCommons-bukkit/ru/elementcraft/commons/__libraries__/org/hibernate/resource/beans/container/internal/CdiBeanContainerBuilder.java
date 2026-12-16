// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.container.internal;

import java.lang.reflect.Constructor;
import java.util.Locale;
import java.lang.reflect.InvocationTargetException;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.lang.reflect.AccessibleObject;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ReflectHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.config.spi.StandardConverters;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.config.spi.ConfigurationService;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.ManagedBeanRegistryInitiator;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.container.spi.BeanContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;

public class CdiBeanContainerBuilder
{
    private static final String CONTAINER_FQN_IMMEDIATE = "ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.container.internal.CdiBeanContainerImmediateAccessImpl";
    private static final String CONTAINER_FQN_DELAYED = "ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.container.internal.CdiBeanContainerDelayedAccessImpl";
    private static final String CONTAINER_FQN_EXTENDED = "ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.container.internal.CdiBeanContainerExtendedAccessImpl";
    private static final String BEAN_MANAGER_EXTENSION_FQN = "ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.container.spi.ExtendedBeanManager";
    
    public static BeanContainer fromBeanManagerReference(final Object beanManagerRef, final ServiceRegistry serviceRegistry) {
        final ClassLoaderService classLoaderService = serviceRegistry.requireService(ClassLoaderService.class);
        final Class<?> beanManagerClass = ManagedBeanRegistryInitiator.cdiBeanManagerClass(classLoaderService);
        final Class<?> extendedBeanManagerClass = getHibernateClass("ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.container.spi.ExtendedBeanManager");
        Class<? extends BeanContainer> containerClass;
        Class<?> ctorArgType;
        if (extendedBeanManagerClass.isInstance(beanManagerRef)) {
            containerClass = getHibernateClass("ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.container.internal.CdiBeanContainerExtendedAccessImpl");
            ctorArgType = extendedBeanManagerClass;
        }
        else {
            ctorArgType = beanManagerClass;
            final ConfigurationService cfgService = serviceRegistry.requireService(ConfigurationService.class);
            final boolean delayAccessToCdi = cfgService.getSetting("hibernate.delay_cdi_access", StandardConverters.BOOLEAN, false);
            if (delayAccessToCdi) {
                containerClass = getHibernateClass("ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.container.internal.CdiBeanContainerDelayedAccessImpl");
            }
            else {
                containerClass = getHibernateClass("ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.container.internal.CdiBeanContainerImmediateAccessImpl");
            }
        }
        try {
            final Constructor<? extends BeanContainer> ctor = containerClass.getDeclaredConstructor(ctorArgType);
            try {
                ReflectHelper.ensureAccessibility(ctor);
                return (BeanContainer)ctor.newInstance(ctorArgType.cast(beanManagerRef));
            }
            catch (final InvocationTargetException e) {
                throw new HibernateException("Problem building " + containerClass.getName(), e.getCause());
            }
            catch (final Exception e2) {
                throw new HibernateException("Problem building " + containerClass.getName(), (Throwable)e2);
            }
        }
        catch (final NoSuchMethodException e3) {
            throw new HibernateException(String.format(Locale.ENGLISH, "Could not locate proper %s constructor", containerClass.getName()), e3);
        }
    }
    
    private static <T> Class<T> getHibernateClass(final String fqn) {
        try {
            return (Class<T>)Class.forName(fqn, true, CdiBeanContainerBuilder.class.getClassLoader());
        }
        catch (final ClassNotFoundException e) {
            throw new HibernateException("Unable to locate Hibernate class by name via reflection : " + fqn, (Throwable)e);
        }
    }
}

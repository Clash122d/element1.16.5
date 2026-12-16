// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.container.internal.ContainerManagedLifecycleStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.container.internal.JpaCompliantLifecycleStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.container.spi.BeanLifecycleStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.config.spi.StandardConverters;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.config.spi.ConfigurationService;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;

public final class Helper
{
    private Helper() {
    }
    
    public static String determineBeanCacheKey(final Class<?> beanType) {
        return beanType.getName();
    }
    
    public static String determineBeanCacheKey(final String name, final Class<?> beanType) {
        return beanType.getName() + ":" + name;
    }
    
    public static boolean allowExtensionsInCdi(final ServiceRegistry serviceRegistry) {
        return serviceRegistry.requireService(ConfigurationService.class).getSetting("hibernate.cdi.extensions", StandardConverters.BOOLEAN, false);
    }
    
    public static BeanLifecycleStrategy getLifecycleStrategy(final boolean shouldRegistryManageLifecycle) {
        return shouldRegistryManageLifecycle ? JpaCompliantLifecycleStrategy.INSTANCE : ContainerManagedLifecycleStrategy.INSTANCE;
    }
}

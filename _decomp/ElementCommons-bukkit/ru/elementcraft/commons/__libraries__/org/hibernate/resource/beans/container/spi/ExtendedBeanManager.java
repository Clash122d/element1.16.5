// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.container.spi;

import jakarta.enterprise.inject.spi.BeanManager;

public interface ExtendedBeanManager
{
    void registerLifecycleListener(final LifecycleListener p0);
    
    public interface LifecycleListener
    {
        void beanManagerInitialized(final BeanManager p0);
        
        void beforeBeanManagerDestroyed(final BeanManager p0);
    }
}

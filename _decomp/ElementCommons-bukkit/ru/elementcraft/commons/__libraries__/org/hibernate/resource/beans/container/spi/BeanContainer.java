// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.container.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.BeanInstanceProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.Stoppable;

public interface BeanContainer extends Stoppable
{
     <B> ContainedBean<B> getBean(final Class<B> p0, final LifecycleOptions p1, final BeanInstanceProducer p2);
    
     <B> ContainedBean<B> getBean(final String p0, final Class<B> p1, final LifecycleOptions p2, final BeanInstanceProducer p3);
    
    public interface LifecycleOptions
    {
        boolean canUseCachedReferences();
        
        boolean useJpaCompliantCreation();
    }
}

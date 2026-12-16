// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.container.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.BeanInstanceProducer;

public interface BeanLifecycleStrategy
{
     <B> ContainedBeanImplementor<B> createBean(final Class<B> p0, final BeanInstanceProducer p1, final BeanContainer p2);
    
     <B> ContainedBeanImplementor<B> createBean(final String p0, final Class<B> p1, final BeanInstanceProducer p2, final BeanContainer p3);
}

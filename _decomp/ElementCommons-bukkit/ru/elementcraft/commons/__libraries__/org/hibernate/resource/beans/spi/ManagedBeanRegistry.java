// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.container.spi.BeanContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;

public interface ManagedBeanRegistry extends Service
{
     <T> ManagedBean<T> getBean(final Class<T> p0);
    
     <T> ManagedBean<T> getBean(final String p0, final Class<T> p1);
    
     <T> ManagedBean<T> getBean(final Class<T> p0, final BeanInstanceProducer p1);
    
     <T> ManagedBean<T> getBean(final String p0, final Class<T> p1, final BeanInstanceProducer p2);
    
    BeanContainer getBeanContainer();
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.service.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;

public interface ServiceRegistryImplementor extends ServiceRegistry
{
     <R extends Service> ServiceBinding<R> locateServiceBinding(final Class<R> p0);
    
    default void close() {
        this.destroy();
    }
    
    void destroy();
    
    void registerChild(final ServiceRegistryImplementor p0);
    
    void deRegisterChild(final ServiceRegistryImplementor p0);
    
     <T extends Service> T fromRegistryOrChildren(final Class<T> p0);
}

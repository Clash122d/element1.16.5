// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.service;

public interface ServiceRegistry extends AutoCloseable
{
    ServiceRegistry getParentServiceRegistry();
    
     <R extends Service> R getService(final Class<R> p0);
    
    default <R extends Service> R requireService(final Class<R> serviceRole) {
        final R service = (R)this.getService((Class<Service>)serviceRole);
        if (service == null) {
            throw new NullServiceException(serviceRole);
        }
        return service;
    }
    
    void close();
}

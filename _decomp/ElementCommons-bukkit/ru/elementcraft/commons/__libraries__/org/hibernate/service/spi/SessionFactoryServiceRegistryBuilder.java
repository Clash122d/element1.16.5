// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.service.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;

public interface SessionFactoryServiceRegistryBuilder
{
    SessionFactoryServiceRegistryBuilder addInitiator(final SessionFactoryServiceInitiator<?> p0);
    
     <R extends Service> SessionFactoryServiceRegistryBuilder addService(final Class<R> p0, final R p1);
}

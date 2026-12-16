// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.service.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.SessionFactoryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;

public interface SessionFactoryServiceRegistryFactory extends Service
{
    SessionFactoryServiceRegistry buildServiceRegistry(final SessionFactoryImplementor p0, final SessionFactoryOptions p1);
}

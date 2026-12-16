// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.service.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.SessionFactoryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;

public interface SessionFactoryServiceInitiatorContext
{
    SessionFactoryImplementor getSessionFactory();
    
    SessionFactoryOptions getSessionFactoryOptions();
    
    ServiceRegistryImplementor getServiceRegistry();
}

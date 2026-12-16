// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.service.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.SessionFactoryServiceRegistryFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.StandardServiceInitiator;

public class SessionFactoryServiceRegistryFactoryInitiator implements StandardServiceInitiator<SessionFactoryServiceRegistryFactory>
{
    public static final SessionFactoryServiceRegistryFactoryInitiator INSTANCE;
    
    @Override
    public Class<SessionFactoryServiceRegistryFactory> getServiceInitiated() {
        return SessionFactoryServiceRegistryFactory.class;
    }
    
    @Override
    public SessionFactoryServiceRegistryFactoryImpl initiateService(final Map<String, Object> configurationValues, final ServiceRegistryImplementor registry) {
        return new SessionFactoryServiceRegistryFactoryImpl(registry);
    }
    
    static {
        INSTANCE = new SessionFactoryServiceRegistryFactoryInitiator();
    }
}

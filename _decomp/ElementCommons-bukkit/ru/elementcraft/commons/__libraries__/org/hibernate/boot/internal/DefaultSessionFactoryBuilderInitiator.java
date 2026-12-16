// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.SessionFactoryBuilderService;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.StandardServiceInitiator;

public final class DefaultSessionFactoryBuilderInitiator implements StandardServiceInitiator<SessionFactoryBuilderService>
{
    public static final DefaultSessionFactoryBuilderInitiator INSTANCE;
    
    private DefaultSessionFactoryBuilderInitiator() {
    }
    
    @Override
    public SessionFactoryBuilderService initiateService(final Map<String, Object> configurationValues, final ServiceRegistryImplementor registry) {
        return DefaultSessionFactoryBuilderService.INSTANCE;
    }
    
    @Override
    public Class<SessionFactoryBuilderService> getServiceInitiated() {
        return SessionFactoryBuilderService.class;
    }
    
    static {
        INSTANCE = new DefaultSessionFactoryBuilderInitiator();
    }
}

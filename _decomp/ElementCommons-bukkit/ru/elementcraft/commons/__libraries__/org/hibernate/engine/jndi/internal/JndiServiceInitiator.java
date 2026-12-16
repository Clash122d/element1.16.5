// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jndi.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jndi.spi.JndiService;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.StandardServiceInitiator;

public final class JndiServiceInitiator implements StandardServiceInitiator<JndiService>
{
    public static final JndiServiceInitiator INSTANCE;
    
    @Override
    public Class<JndiService> getServiceInitiated() {
        return JndiService.class;
    }
    
    @Override
    public JndiService initiateService(final Map<String, Object> configurationValues, final ServiceRegistryImplementor registry) {
        return new JndiServiceImpl(configurationValues);
    }
    
    static {
        INSTANCE = new JndiServiceInitiator();
    }
}

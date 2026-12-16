// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcServices;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.StandardServiceInitiator;

public class JdbcServicesInitiator implements StandardServiceInitiator<JdbcServices>
{
    public static final JdbcServicesInitiator INSTANCE;
    
    @Override
    public Class<JdbcServices> getServiceInitiated() {
        return JdbcServices.class;
    }
    
    @Override
    public JdbcServices initiateService(final Map<String, Object> configurationValues, final ServiceRegistryImplementor registry) {
        return new JdbcServicesImpl();
    }
    
    static {
        INSTANCE = new JdbcServicesInitiator();
    }
}

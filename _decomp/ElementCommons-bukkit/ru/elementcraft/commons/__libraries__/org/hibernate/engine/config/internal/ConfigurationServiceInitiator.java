// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.config.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.config.spi.ConfigurationService;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.StandardServiceInitiator;

public class ConfigurationServiceInitiator implements StandardServiceInitiator<ConfigurationService>
{
    public static final ConfigurationServiceInitiator INSTANCE;
    
    @Override
    public ConfigurationService initiateService(final Map<String, Object> configurationValues, final ServiceRegistryImplementor registry) {
        return new ConfigurationServiceImpl(configurationValues);
    }
    
    @Override
    public Class<ConfigurationService> getServiceInitiated() {
        return ConfigurationService.class;
    }
    
    static {
        INSTANCE = new ConfigurationServiceInitiator();
    }
}

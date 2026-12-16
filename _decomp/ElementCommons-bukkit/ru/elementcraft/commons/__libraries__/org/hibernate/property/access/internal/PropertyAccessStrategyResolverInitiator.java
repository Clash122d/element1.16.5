// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.property.access.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccessStrategyResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.StandardServiceInitiator;

public class PropertyAccessStrategyResolverInitiator implements StandardServiceInitiator<PropertyAccessStrategyResolver>
{
    public static final PropertyAccessStrategyResolverInitiator INSTANCE;
    
    @Override
    public Class<PropertyAccessStrategyResolver> getServiceInitiated() {
        return PropertyAccessStrategyResolver.class;
    }
    
    @Override
    public PropertyAccessStrategyResolver initiateService(final Map<String, Object> configurationValues, final ServiceRegistryImplementor registry) {
        return new PropertyAccessStrategyResolverStandardImpl(registry);
    }
    
    static {
        INSTANCE = new PropertyAccessStrategyResolverInitiator();
    }
}

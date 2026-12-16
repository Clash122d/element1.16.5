// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.BatchLoaderFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.StandardServiceInitiator;

public class BatchLoaderFactoryInitiator implements StandardServiceInitiator<BatchLoaderFactory>
{
    public static final BatchLoaderFactoryInitiator INSTANCE;
    
    @Override
    public BatchLoaderFactory initiateService(final Map<String, Object> configurationValues, final ServiceRegistryImplementor registry) {
        return new StandardBatchLoaderFactory(configurationValues, registry);
    }
    
    @Override
    public Class<BatchLoaderFactory> getServiceInitiated() {
        return BatchLoaderFactory.class;
    }
    
    static {
        INSTANCE = new BatchLoaderFactoryInitiator();
    }
}

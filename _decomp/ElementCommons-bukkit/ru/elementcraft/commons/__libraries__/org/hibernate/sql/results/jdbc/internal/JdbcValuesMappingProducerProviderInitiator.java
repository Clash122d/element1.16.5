// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMappingProducerProvider;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.StandardServiceInitiator;

public class JdbcValuesMappingProducerProviderInitiator implements StandardServiceInitiator<JdbcValuesMappingProducerProvider>
{
    public static final JdbcValuesMappingProducerProviderInitiator INSTANCE;
    
    @Override
    public JdbcValuesMappingProducerProvider initiateService(final Map<String, Object> configurationValues, final ServiceRegistryImplementor registry) {
        return JdbcValuesMappingProducerProviderStandard.INSTANCE;
    }
    
    @Override
    public Class<JdbcValuesMappingProducerProvider> getServiceInitiated() {
        return JdbcValuesMappingProducerProvider.class;
    }
    
    static {
        INSTANCE = new JdbcValuesMappingProducerProviderInitiator();
    }
}

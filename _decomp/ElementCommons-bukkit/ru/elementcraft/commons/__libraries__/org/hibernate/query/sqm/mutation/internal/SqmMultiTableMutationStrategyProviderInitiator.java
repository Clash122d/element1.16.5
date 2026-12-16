// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.spi.SqmMultiTableMutationStrategyProvider;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.StandardServiceInitiator;

public class SqmMultiTableMutationStrategyProviderInitiator implements StandardServiceInitiator<SqmMultiTableMutationStrategyProvider>
{
    public static final SqmMultiTableMutationStrategyProviderInitiator INSTANCE;
    
    @Override
    public SqmMultiTableMutationStrategyProvider initiateService(final Map<String, Object> configurationValues, final ServiceRegistryImplementor registry) {
        return new SqmMultiTableMutationStrategyProviderStandard();
    }
    
    @Override
    public Class<SqmMultiTableMutationStrategyProvider> getServiceInitiated() {
        return SqmMultiTableMutationStrategyProvider.class;
    }
    
    static {
        INSTANCE = new SqmMultiTableMutationStrategyProviderInitiator();
    }
}

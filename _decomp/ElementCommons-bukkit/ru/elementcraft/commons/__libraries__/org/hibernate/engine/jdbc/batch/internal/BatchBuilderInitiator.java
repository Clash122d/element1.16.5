// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.batch.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.config.ConfigurationHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.batch.spi.BatchBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.StandardServiceInitiator;

public class BatchBuilderInitiator implements StandardServiceInitiator<BatchBuilder>
{
    public static final BatchBuilderInitiator INSTANCE;
    
    @Override
    public Class<BatchBuilder> getServiceInitiated() {
        return BatchBuilder.class;
    }
    
    @Override
    public BatchBuilder initiateService(final Map<String, Object> configurationValues, final ServiceRegistryImplementor registry) {
        Object builder = configurationValues.get("hibernate.jdbc.batch.builder");
        if (builder == null) {
            builder = configurationValues.get("hibernate.jdbc.factory_class");
        }
        if (builder == null) {
            return new BatchBuilderImpl(ConfigurationHelper.getInt("hibernate.jdbc.batch_size", configurationValues, 1));
        }
        if (builder instanceof BatchBuilder) {
            return (BatchBuilder)builder;
        }
        final String builderClassName = builder.toString();
        try {
            return registry.requireService(ClassLoaderService.class).classForName(builderClassName).getConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
        }
        catch (final Exception e) {
            throw new ServiceException("Could not build explicit BatchBuilder [" + builderClassName, (Throwable)e);
        }
    }
    
    static {
        INSTANCE = new BatchBuilderInitiator();
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.spi.MutationExecutorService;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.StandardServiceInitiator;

public class MutationExecutorServiceInitiator implements StandardServiceInitiator<MutationExecutorService>
{
    public static final MutationExecutorServiceInitiator INSTANCE;
    public static final String EXECUTOR_KEY = "hibernate.jdbc.mutation.executor";
    
    @Override
    public Class<MutationExecutorService> getServiceInitiated() {
        return MutationExecutorService.class;
    }
    
    @Override
    public MutationExecutorService initiateService(final Map<String, Object> configurationValues, final ServiceRegistryImplementor registry) {
        final Object custom = configurationValues.get("hibernate.jdbc.mutation.executor");
        if (custom == null) {
            return this.createStandardService(configurationValues, registry);
        }
        if (custom instanceof MutationExecutorService) {
            return (MutationExecutorService)custom;
        }
        Class<? extends MutationExecutorService> customImplClass;
        if (custom instanceof Class) {
            customImplClass = (Class)custom;
        }
        else {
            final ClassLoaderService classLoaderService = registry.requireService(ClassLoaderService.class);
            customImplClass = classLoaderService.classForName(custom.toString());
        }
        try {
            return (MutationExecutorService)customImplClass.getConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
        }
        catch (final NoSuchMethodException e) {
            throw new HibernateException("Could not locate appropriate MutationExecutorService constructor : " + customImplClass.getName(), (Throwable)e);
        }
        catch (final Exception e2) {
            throw new HibernateException("Unable to instantiate custom MutationExecutorService : " + customImplClass.getName(), (Throwable)e2);
        }
    }
    
    private MutationExecutorService createStandardService(final Map<String, Object> configurationValues, final ServiceRegistryImplementor registry) {
        return new StandardMutationExecutorService(configurationValues);
    }
    
    static {
        INSTANCE = new MutationExecutorServiceInitiator();
    }
}

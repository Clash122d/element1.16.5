// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.internal.none.BytecodeProviderImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import java.util.ServiceLoader;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.spi.BytecodeProvider;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.StandardServiceInitiator;

public final class BytecodeProviderInitiator implements StandardServiceInitiator<BytecodeProvider>
{
    @Deprecated(forRemoval = true)
    public static final String BYTECODE_PROVIDER_NAME_BYTEBUDDY = "bytebuddy";
    @Deprecated(forRemoval = true)
    public static final String BYTECODE_PROVIDER_NAME_NONE = "none";
    @Deprecated(forRemoval = true)
    public static final String BYTECODE_PROVIDER_NAME_DEFAULT = "bytebuddy";
    public static final StandardServiceInitiator<BytecodeProvider> INSTANCE;
    
    @Override
    public BytecodeProvider initiateService(final Map<String, Object> configurationValues, final ServiceRegistryImplementor registry) {
        final Collection<BytecodeProvider> bytecodeProviders = registry.requireService(ClassLoaderService.class).loadJavaServices(BytecodeProvider.class);
        return getBytecodeProvider(bytecodeProviders);
    }
    
    @Override
    public Class<BytecodeProvider> getServiceInitiated() {
        return BytecodeProvider.class;
    }
    
    @Internal
    public static BytecodeProvider buildDefaultBytecodeProvider() {
        return getBytecodeProvider(ServiceLoader.load(BytecodeProvider.class, BytecodeProvider.class.getClassLoader()));
    }
    
    @Internal
    public static BytecodeProvider getBytecodeProvider(final Iterable<BytecodeProvider> bytecodeProviders) {
        final Iterator<BytecodeProvider> iterator = bytecodeProviders.iterator();
        if (!iterator.hasNext()) {
            return new BytecodeProviderImpl();
        }
        final BytecodeProvider provider = iterator.next();
        if (iterator.hasNext()) {
            throw new IllegalStateException("Found multiple BytecodeProvider service registrations, cannot determine which one to use");
        }
        return provider;
    }
    
    static {
        INSTANCE = new BytecodeProviderInitiator();
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.spi.BytecodeProvider;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.spi.ProxyFactoryFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.StandardServiceInitiator;

public final class ProxyFactoryFactoryInitiator implements StandardServiceInitiator<ProxyFactoryFactory>
{
    public static final StandardServiceInitiator<ProxyFactoryFactory> INSTANCE;
    
    @Override
    public ProxyFactoryFactory initiateService(final Map<String, Object> configurationValues, final ServiceRegistryImplementor registry) {
        return registry.requireService(BytecodeProvider.class).getProxyFactoryFactory();
    }
    
    @Override
    public Class<ProxyFactoryFactory> getServiceInitiated() {
        return ProxyFactoryFactory.class;
    }
    
    static {
        INSTANCE = new ProxyFactoryFactoryInitiator();
    }
}

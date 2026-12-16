// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.dialect.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.dialect.spi.DialectFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.StandardServiceInitiator;

public class DialectFactoryInitiator implements StandardServiceInitiator<DialectFactory>
{
    public static final DialectFactoryInitiator INSTANCE;
    
    @Override
    public Class<DialectFactory> getServiceInitiated() {
        return DialectFactory.class;
    }
    
    @Override
    public DialectFactory initiateService(final Map<String, Object> configurationValues, final ServiceRegistryImplementor registry) {
        return new DialectFactoryImpl();
    }
    
    static {
        INSTANCE = new DialectFactoryInitiator();
    }
}

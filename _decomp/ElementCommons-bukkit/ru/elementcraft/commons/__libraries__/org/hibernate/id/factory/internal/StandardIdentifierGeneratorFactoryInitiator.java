// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id.factory.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.factory.IdentifierGeneratorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.StandardServiceInitiator;

public class StandardIdentifierGeneratorFactoryInitiator implements StandardServiceInitiator<IdentifierGeneratorFactory>
{
    public static final StandardIdentifierGeneratorFactoryInitiator INSTANCE;
    
    @Override
    public Class<IdentifierGeneratorFactory> getServiceInitiated() {
        return IdentifierGeneratorFactory.class;
    }
    
    @Override
    public IdentifierGeneratorFactory initiateService(final Map configurationValues, final ServiceRegistryImplementor registry) {
        return new StandardIdentifierGeneratorFactory(registry);
    }
    
    static {
        INSTANCE = new StandardIdentifierGeneratorFactoryInitiator();
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.cfgxml.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.cfgxml.spi.CfgXmlAccessService;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.StandardServiceInitiator;

public class CfgXmlAccessServiceInitiator implements StandardServiceInitiator<CfgXmlAccessService>
{
    public static final CfgXmlAccessServiceInitiator INSTANCE;
    
    @Override
    public CfgXmlAccessService initiateService(final Map<String, Object> configurationValues, final ServiceRegistryImplementor registry) {
        return new CfgXmlAccessServiceImpl(configurationValues);
    }
    
    @Override
    public Class<CfgXmlAccessService> getServiceInitiated() {
        return CfgXmlAccessService.class;
    }
    
    static {
        INSTANCE = new CfgXmlAccessServiceInitiator();
    }
}

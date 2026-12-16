// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.cfgxml.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;

public interface CfgXmlAccessService extends Service
{
    public static final String LOADED_CONFIG_KEY = "hibernate.boot.CfgXmlAccessService.key";
    
    LoadedConfig getAggregatedConfig();
}

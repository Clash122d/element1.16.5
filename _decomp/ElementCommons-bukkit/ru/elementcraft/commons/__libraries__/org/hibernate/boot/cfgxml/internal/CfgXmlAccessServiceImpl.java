// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.cfgxml.internal;

import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.cfgxml.spi.LoadedConfig;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.cfgxml.spi.CfgXmlAccessService;

public class CfgXmlAccessServiceImpl implements CfgXmlAccessService
{
    private final LoadedConfig aggregatedCfgXml;
    
    public CfgXmlAccessServiceImpl(final Map<?, ?> configurationValues) {
        this.aggregatedCfgXml = (LoadedConfig)configurationValues.get("hibernate.boot.CfgXmlAccessService.key");
    }
    
    @Override
    public LoadedConfig getAggregatedConfig() {
        return this.aggregatedCfgXml;
    }
}

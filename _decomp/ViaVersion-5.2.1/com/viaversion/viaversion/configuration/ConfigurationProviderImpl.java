// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.configuration;

import java.util.Iterator;
import java.util.Collections;
import java.util.Collection;
import java.util.ArrayList;
import com.viaversion.viaversion.api.configuration.Config;
import java.util.List;
import com.viaversion.viaversion.api.configuration.ConfigurationProvider;

public class ConfigurationProviderImpl implements ConfigurationProvider
{
    private final List<Config> configs;
    
    public ConfigurationProviderImpl() {
        this.configs = new ArrayList<Config>();
    }
    
    @Override
    public void register(final Config config) {
        this.configs.add(config);
    }
    
    @Override
    public Collection<Config> configs() {
        return Collections.unmodifiableCollection((Collection<? extends Config>)this.configs);
    }
    
    @Override
    public void reloadConfigs() {
        for (final Config config : this.configs) {
            config.reload();
        }
    }
}

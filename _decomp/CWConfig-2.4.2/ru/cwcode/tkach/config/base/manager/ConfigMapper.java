// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.base.manager;

import java.util.Optional;
import ru.cwcode.tkach.config.base.ConfigPersistOptions;
import ru.cwcode.tkach.config.base.Config;

public abstract class ConfigMapper<C extends Config<C>>
{
    protected ConfigManager<C> configManager;
    
    public void setConfigManager(final ConfigManager<C> configManager) {
        this.configManager = configManager;
    }
    
    public abstract <V extends C> Optional<V> map(final String p0, final Class<V> p1, final ConfigPersistOptions p2);
    
    public abstract Optional<String> map(final C p0, final ConfigPersistOptions p1);
}

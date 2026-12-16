// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.jackson;

import ru.cwcode.tkach.config.base.manager.ConfigCreator;
import ru.cwcode.tkach.config.base.manager.ConfigMapper;
import ru.cwcode.tkach.config.base.manager.ConfigPersister;
import ru.cwcode.tkach.config.base.manager.ConfigLoader;
import ru.cwcode.tkach.config.base.ConfigPlatform;
import ru.cwcode.tkach.config.base.manager.ConfigManager;
import ru.cwcode.tkach.config.base.Config;

public abstract class JacksonConfigManager<C extends Config<C>> extends ConfigManager<C>
{
    public JacksonConfigManager(final ConfigPlatform configPlatform, final ConfigLoader<C> loader, final ConfigPersister<C> persister, final ConfigMapper<C> mapper, final ConfigCreator<C> creator) {
        super(configPlatform, loader, persister, mapper, creator);
    }
    
    public JacksonConfigManager(final ConfigPlatform configPlatform, final ConfigPersister<C> persister, final ConfigMapper<C> mapper) {
        super(configPlatform, new ConfigLoader<C>(), persister, mapper, new ConfigCreator<C>());
    }
}

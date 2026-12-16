// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.base.manager;

import ru.cwcode.tkach.config.Utils;
import ru.cwcode.tkach.config.server.ServerPlatform;
import java.util.Optional;
import ru.cwcode.tkach.config.base.ConfigPersistOptions;
import ru.cwcode.tkach.config.base.Config;

public class ConfigCreator<C extends Config<C>>
{
    ConfigManager<C> configManager;
    
    public void setConfigManager(final ConfigManager<C> configManager) {
        this.configManager = configManager;
    }
    
    public <V extends C> Optional<V> create(final String name, final Class<V> configClass, final ConfigPersistOptions persistOptions) {
        if (!persistOptions.isSilent()) {
            this.configManager.platform.info(ServerPlatform.l10n.get("config.creator.creating", new Object[] { name }));
        }
        final Optional<V> instance = this.createInstance(configClass);
        if (!persistOptions.isSilent()) {
            instance.ifPresentOrElse(__ -> this.configManager.platform.info(ServerPlatform.l10n.get("config.creator.created", new Object[] { name })), () -> this.configManager.platform.info(ServerPlatform.l10n.get("config.creator.cantCreate", new Object[] { name })));
        }
        return instance;
    }
    
    protected <V extends Config<C>> Optional<V> createInstance(final Class<V> configClass) {
        return Utils.getNewInstance(configClass);
    }
}

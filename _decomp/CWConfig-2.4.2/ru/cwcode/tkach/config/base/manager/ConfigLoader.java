// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.base.manager;

import java.nio.file.Path;
import ru.cwcode.tkach.config.Utils;
import ru.cwcode.tkach.config.server.ServerPlatform;
import java.util.Optional;
import ru.cwcode.tkach.config.base.ConfigPersistOptions;
import ru.cwcode.tkach.config.base.Config;

public class ConfigLoader<C extends Config<C>>
{
    ConfigManager<? extends C> configManager;
    
    public void setConfigManager(final ConfigManager<? extends C> configManager) {
        this.configManager = configManager;
    }
    
    public Optional<String> load(final String name, final ConfigPersistOptions options) {
        if (!options.isSilent()) {
            this.configManager.platform.info(ServerPlatform.l10n.get("config.loader.loading", new Object[] { name }));
        }
        final Path path = this.configManager.getPath(name);
        final String str = Utils.readString(path);
        if (str.isEmpty()) {
            if (!options.isSilent()) {
                this.configManager.platform.info(ServerPlatform.l10n.get("config.loader.cantLoad", new Object[] { name }));
            }
            return Optional.empty();
        }
        if (!options.isSilent()) {
            this.configManager.platform.info(ServerPlatform.l10n.get("config.loader.loaded", new Object[] { name }));
        }
        return Optional.of(str);
    }
}

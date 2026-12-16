// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.base.manager;

import ru.cwcode.tkach.config.Utils;
import ru.cwcode.tkach.config.server.ServerPlatform;
import ru.cwcode.tkach.config.base.ConfigPersistOptions;
import java.nio.file.Path;
import ru.cwcode.tkach.config.base.Config;

public class ConfigPersister<C extends Config<C>>
{
    ConfigManager<C> configManager;
    Preprocessor<C> preprocessor;
    
    public ConfigPersister() {
        this.preprocessor = new Preprocessor<C>();
    }
    
    public void setConfigManager(final ConfigManager<C> configManager) {
        this.configManager = configManager;
    }
    
    public void persist(final C config, String data, final Path path, final ConfigPersistOptions options) {
        if (!options.isSilent()) {
            this.configManager.platform.info(ServerPlatform.l10n.get("config.persister.persisting", new Object[] { config.name() }));
        }
        data = this.preprocessor.preprocess(config, data);
        if (Utils.writeString(path, data)) {
            if (!options.isSilent()) {
                this.configManager.platform.info(ServerPlatform.l10n.get("config.persister.persisted", new Object[] { config.name() }));
            }
        }
        else if (!options.isSilent()) {
            this.configManager.platform.warning(ServerPlatform.l10n.get("config.persister.cantPersist", new Object[] { config.name() }));
        }
    }
    
    public void setPreprocessor(final Preprocessor<C> preprocessor) {
        this.preprocessor = preprocessor;
    }
    
    public static class Preprocessor<C extends Config<C>>
    {
        public String preprocess(final C config, final String data) {
            return data;
        }
    }
}

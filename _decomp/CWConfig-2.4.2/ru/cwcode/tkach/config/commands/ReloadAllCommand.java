// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.commands;

import java.util.function.Consumer;
import ru.cwcode.tkach.config.base.manager.ConfigManager;
import ru.cwcode.commands.executor.CommonExecutor;
import ru.cwcode.tkach.config.base.Config;

public class ReloadAllCommand<C extends Config<C>> extends CommonExecutor
{
    ConfigManager<C> configManager;
    Consumer<C> onReload;
    
    public ReloadAllCommand(final ConfigManager<C> configManager) {
        this.onReload = (c -> {});
        this.configManager = configManager;
    }
    
    public ReloadAllCommand(final ConfigManager<C> configManager, final Consumer<C> onReload) {
        this(configManager);
        this.onReload = onReload;
    }
    
    public void executeForPlayer() {
        this.configManager.reloadAll(this.sender).forEach(this.onReload);
    }
}

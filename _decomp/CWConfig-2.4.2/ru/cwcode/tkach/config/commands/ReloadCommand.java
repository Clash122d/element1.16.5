// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.commands;

import java.util.function.Consumer;
import ru.cwcode.tkach.config.base.manager.ConfigManager;
import ru.cwcode.commands.executor.CommonExecutor;
import ru.cwcode.tkach.config.base.Config;

public class ReloadCommand<C extends Config<C>> extends CommonExecutor
{
    ConfigManager<C> configManager;
    Consumer<C> onReload;
    
    public ReloadCommand(final ConfigManager<C> configManager) {
        this.onReload = (c -> {});
        this.configManager = configManager;
    }
    
    public ReloadCommand(final ConfigManager<C> configManager, final Consumer<C> onReload) {
        this(configManager);
        this.onReload = onReload;
    }
    
    public void executeForPlayer() {
        this.configManager.findConfig(this.argS(0)).ifPresent(config -> {
            if (this.configManager.reload(this.sender, (C)config)) {
                this.configManager.findConfig(this.argS(0)).ifPresent(this.onReload);
            }
        });
    }
}

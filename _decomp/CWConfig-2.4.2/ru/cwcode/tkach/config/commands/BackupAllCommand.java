// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.commands;

import ru.cwcode.tkach.config.base.ConfigPersistOptions;
import ru.cwcode.tkach.config.server.ServerPlatform;
import ru.cwcode.tkach.config.base.manager.ConfigManager;
import ru.cwcode.commands.executor.CommonExecutor;
import ru.cwcode.tkach.config.base.Config;

public class BackupAllCommand<C extends Config<C>> extends CommonExecutor
{
    ConfigManager<C> configManager;
    
    public BackupAllCommand(final ConfigManager<C> configManager) {
        this.configManager = configManager;
    }
    
    public void executeForPlayer() {
        this.configManager.getConfigNames(x -> true).forEach(x -> this.configManager.backupConfigFile(x, z -> {}));
        this.sender.sendMessage(ServerPlatform.l10n.get("config.command.executed", new Object[0]));
    }
}

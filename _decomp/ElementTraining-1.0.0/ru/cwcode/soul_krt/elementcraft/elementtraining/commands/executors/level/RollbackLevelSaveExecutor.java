// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementtraining.commands.executors.level;

import ru.cwcode.soul_krt.elementcraft.elementtraining.service.levelconfiguration.LevelConfigurationService;
import ru.cwcode.soul_krt.elementcraft.elementtraining.service.levelconfiguration.ConfigurationServiceProvider;
import ru.cwcode.commands.paperplatform.executor.AutowiredExecutor;

public class RollbackLevelSaveExecutor extends AutowiredExecutor
{
    private static ConfigurationServiceProvider configurationServiceProvider;
    
    public void onExecute(final Integer levelNumber) {
        RollbackLevelSaveExecutor.configurationServiceProvider.getLevelConfigurationService(levelNumber).ifPresent(levelConfiguration -> levelConfiguration.rollback(this.player()));
    }
}

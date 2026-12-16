// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementtraining.commands.executors.level;

import ru.cwcode.soul_krt.elementcraft.elementtraining.service.levelconfiguration.LevelConfigurationService;
import ru.cwcode.soul_krt.elementcraft.elementtraining.service.levelconfiguration.ConfigurationServiceProvider;
import ru.cwcode.commands.paperplatform.executor.AutowiredExecutor;

public class SetupLevelExecutor extends AutowiredExecutor
{
    private static ConfigurationServiceProvider configurationServiceProvider;
    
    public void onExecute(final Integer levelNumber, final String worldName, final String schematicNameString) {
        final String schematicName = schematicNameString.endsWith(".schem") ? schematicNameString : (schematicNameString + ".schem");
        SetupLevelExecutor.configurationServiceProvider.getLevelConfigurationService(levelNumber).ifPresent(levelConfigurationService -> levelConfigurationService.configureLevel(this.player(), worldName, schematicName));
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementtraining.commands.executors.level;

import ru.cwcode.soul_krt.elementcraft.elementtraining.data.arena.ArenaSession;
import ru.cwcode.soul_krt.elementcraft.elementtraining.data.level.Level;
import ru.cwcode.soul_krt.elementcraft.elementtraining.service.levelconfiguration.LevelConfigurationService;
import net.kyori.adventure.text.Component;
import ru.cwcode.soul_krt.elementcraft.elementtraining.service.levelconfiguration.ConfigurationServiceProvider;
import ru.cwcode.commands.paperplatform.executor.AutowiredExecutor;

public class SetPropertyLevelLocationPortalPos1Executor extends AutowiredExecutor
{
    private static ConfigurationServiceProvider configurationServiceProvider;
    
    public void onExecute(final Integer levelNumber) {
        SetPropertyLevelLocationPortalPos1Executor.configurationServiceProvider.getLevelConfigurationService(levelNumber).ifPresentOrElse(levelConfiguration -> levelConfiguration.getConfiguringLevel().ifPresent(level -> levelConfiguration.getConfiguringArenaSession().ifPresent(session -> {
            level.setLocationPortalPos1(session, this.player().getLocation());
            this.player().sendMessage("\u0423\u0441\u043f\u0435\u0448\u043d\u043e \u0437\u0430\u0434\u0430\u043d\u043e");
        })), () -> this.player().sendMessage((Component)Component.text("\u042d\u0442\u043e\u0442 \u0443\u0440\u043e\u0432\u0435\u043d\u044c \u043d\u0435 \u043d\u0430\u0441\u0442\u0440\u0430\u0438\u0432\u0430\u0435\u0442\u0441\u044f")));
    }
}

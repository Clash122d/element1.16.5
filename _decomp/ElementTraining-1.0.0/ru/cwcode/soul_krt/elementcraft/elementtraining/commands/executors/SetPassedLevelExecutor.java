// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementtraining.commands.executors;

import net.kyori.adventure.text.Component;
import ru.cwcode.soul_krt.elementcraft.elementtraining.service.LevelDataService;
import ru.cwcode.commands.paperplatform.executor.AutowiredExecutor;

public class SetPassedLevelExecutor extends AutowiredExecutor
{
    private static LevelDataService levelDataService;
    
    public void onExecute(final String player, final Integer level) {
        SetPassedLevelExecutor.levelDataService.setMaxPassedLevel(player, level).thenAccept(isUpdated -> {
            if (!isUpdated) {
                this.sender().sendMessage((Component)Component.text("\u041d\u0435 \u0443\u0434\u0430\u043b\u043e\u0441\u044c \u0438\u0437\u043c\u0435\u043d\u0438\u0442\u044c \u043c\u0430\u043a\u0441\u0438\u043c\u0430\u043b\u044c\u043d\u044b\u0439 \u0443\u0440\u043e\u0432\u0435\u043d\u044c \u0438\u0433\u0440\u043e\u043a\u0430"));
            }
            else {
                this.sender().sendMessage((Component)Component.text("\u041c\u0430\u043a\u0441\u0438\u043c\u0430\u043b\u044c\u043d\u044b\u0439 \u0443\u0440\u043e\u0432\u0435\u043d\u044c \u0438\u0433\u0440\u043e\u043a\u0430 \u0443\u0441\u043f\u0435\u0448\u043d\u043e \u0438\u0437\u043c\u0435\u043d\u0451\u043d"));
            }
        });
    }
}

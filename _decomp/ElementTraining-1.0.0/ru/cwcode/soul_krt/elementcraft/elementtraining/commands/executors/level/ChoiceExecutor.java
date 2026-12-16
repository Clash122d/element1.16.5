// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementtraining.commands.executors.level;

import ru.cwcode.soul_krt.elementcraft.elementtraining.data.level.LevelRunner;
import ru.cwcode.soul_krt.elementcraft.elementtraining.service.LevelRunnerFactory;
import ru.cwcode.commands.paperplatform.executor.AutowiredExecutor;

public class ChoiceExecutor extends AutowiredExecutor
{
    private static LevelRunnerFactory levelRunnerFactory;
    
    public void onExecute(final Integer levelNumber) {
        ChoiceExecutor.levelRunnerFactory.create(this.player(), levelNumber).ifPresentOrElse(LevelRunner::register, () -> this.player().sendMessage("\u042d\u0442\u043e\u0442 \u0443\u0440\u043e\u0432\u0435\u043d\u044c \u0412\u0430\u043c \u043f\u043e\u043a\u0430 \u043d\u0435\u0434\u043e\u0441\u0442\u0443\u043f\u0435\u043d"));
    }
}

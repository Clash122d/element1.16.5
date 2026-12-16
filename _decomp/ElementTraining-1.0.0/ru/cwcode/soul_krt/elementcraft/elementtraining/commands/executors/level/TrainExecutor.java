// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementtraining.commands.executors.level;

import net.kyori.adventure.text.Component;
import ru.cwcode.soul_krt.elementcraft.elementtraining.data.level.LevelRunner;
import ru.cwcode.soul_krt.elementcraft.elementtraining.service.LevelRunnerFactory;
import ru.cwcode.commands.paperplatform.executor.AutowiredExecutor;

public class TrainExecutor extends AutowiredExecutor
{
    private static LevelRunnerFactory levelRunnerFactory;
    
    public void onExecute() {
        TrainExecutor.levelRunnerFactory.getAvailable(this.player()).ifPresentOrElse(LevelRunner::register, () -> this.player().sendMessage((Component)Component.text("\u041d\u0435\u0442 \u043d\u0438 \u043e\u0434\u043d\u043e\u0433\u043e \u0434\u043e\u0441\u0442\u0443\u043f\u043d\u043e\u0433\u043e \u0443\u0440\u043e\u0432\u043d\u044f")));
    }
}

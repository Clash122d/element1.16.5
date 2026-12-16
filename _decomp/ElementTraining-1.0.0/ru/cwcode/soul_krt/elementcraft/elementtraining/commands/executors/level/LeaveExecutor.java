// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementtraining.commands.executors.level;

import ru.cwcode.soul_krt.elementcraft.elementtraining.service.LevelRunnerService;
import ru.cwcode.commands.paperplatform.executor.AutowiredExecutor;

public class LeaveExecutor extends AutowiredExecutor
{
    private static LevelRunnerService levelRunnerService;
    
    public void onExecute() {
        LeaveExecutor.levelRunnerService.leave(this.player());
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.scheduler;

import org.bukkit.scheduler.BukkitScheduler;

public class DefaultTask implements Task
{
    private final int taskId;
    private final BukkitScheduler scheduler;
    
    public DefaultTask(final BukkitScheduler scheduler, final int taskId) {
        this.taskId = taskId;
        this.scheduler = scheduler;
    }
    
    @Override
    public void cancel() {
        this.scheduler.cancelTask(this.taskId);
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.scheduler;

import org.bukkit.scheduler.BukkitScheduler;
import org.bukkit.plugin.Plugin;

public class DefaultScheduler implements ProtocolScheduler
{
    private final Plugin plugin;
    private final BukkitScheduler scheduler;
    
    public DefaultScheduler(final Plugin plugin) {
        this.plugin = plugin;
        this.scheduler = plugin.getServer().getScheduler();
    }
    
    @Override
    public Task scheduleSyncRepeatingTask(final Runnable task, final long delay, final long period) {
        final int taskId = this.scheduler.scheduleSyncRepeatingTask(this.plugin, task, delay, period);
        return (taskId >= 0) ? new DefaultTask(this.scheduler, taskId) : null;
    }
    
    @Override
    public Task runTask(final Runnable task) {
        final int taskId = this.scheduler.runTask(this.plugin, task).getTaskId();
        return (taskId >= 0) ? new DefaultTask(this.scheduler, taskId) : null;
    }
    
    @Override
    public Task scheduleSyncDelayedTask(final Runnable task, final long delay) {
        final int taskId = this.scheduler.scheduleSyncDelayedTask(this.plugin, task, delay);
        return (taskId >= 0) ? new DefaultTask(this.scheduler, taskId) : null;
    }
    
    @Override
    public Task runTaskAsync(final Runnable task) {
        final int taskId = this.scheduler.runTaskAsynchronously(this.plugin, task).getTaskId();
        return (taskId >= 0) ? new DefaultTask(this.scheduler, taskId) : null;
    }
}

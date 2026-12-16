// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.bukkit.util;

import org.bukkit.Bukkit;
import javax.annotation.Nonnull;
import org.bukkit.plugin.Plugin;
import com.fastasyncworldedit.core.util.TaskManager;

public class BukkitTaskManager extends TaskManager
{
    private final Plugin plugin;
    
    public BukkitTaskManager(final Plugin plugin) {
        this.plugin = plugin;
    }
    
    @Override
    public int repeat(@Nonnull final Runnable runnable, final int interval) {
        return this.plugin.getServer().getScheduler().scheduleSyncRepeatingTask(this.plugin, runnable, (long)interval, (long)interval);
    }
    
    @Override
    public int repeatAsync(@Nonnull final Runnable runnable, final int interval) {
        return this.plugin.getServer().getScheduler().scheduleAsyncRepeatingTask(this.plugin, runnable, (long)interval, (long)interval);
    }
    
    @Override
    public void async(@Nonnull final Runnable runnable) {
        this.plugin.getServer().getScheduler().runTaskAsynchronously(this.plugin, runnable).getTaskId();
    }
    
    @Override
    public void task(@Nonnull final Runnable runnable) {
        this.plugin.getServer().getScheduler().runTask(this.plugin, runnable).getTaskId();
    }
    
    @Override
    public void later(@Nonnull final Runnable runnable, final int delay) {
        this.plugin.getServer().getScheduler().runTaskLater(this.plugin, runnable, (long)delay).getTaskId();
    }
    
    @Override
    public void laterAsync(@Nonnull final Runnable runnable, final int delay) {
        this.plugin.getServer().getScheduler().runTaskLaterAsynchronously(this.plugin, runnable, (long)delay);
    }
    
    @Override
    public void cancel(final int task) {
        if (task != -1) {
            Bukkit.getScheduler().cancelTask(task);
        }
    }
}

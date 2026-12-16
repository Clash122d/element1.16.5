// 
// Decompiled by Procyon v0.6.0
// 

package io.github.gonalez.znpcs.utility;

import org.bukkit.Bukkit;
import org.bukkit.scheduler.BukkitTask;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.plugin.Plugin;

public class SchedulerUtils
{
    private final Plugin plugin;
    
    public SchedulerUtils(final Plugin plugin) {
        this.plugin = plugin;
    }
    
    public BukkitTask runTaskTimer(final BukkitRunnable bukkitRunnable, final int delay) {
        return this.runTaskTimer(bukkitRunnable, delay, delay);
    }
    
    public BukkitTask runTaskTimer(final BukkitRunnable bukkitRunnable, final int delay, final int continuousDelay) {
        return bukkitRunnable.runTaskTimer(this.plugin, (long)delay, (long)continuousDelay);
    }
    
    public BukkitTask runTaskTimerAsynchronously(final Runnable runnable, final int delay, final int continuousDelay) {
        return Bukkit.getScheduler().runTaskTimerAsynchronously(this.plugin, runnable, (long)delay, (long)continuousDelay);
    }
    
    public void scheduleSyncDelayedTask(final Runnable runnable, final int delay) {
        Bukkit.getScheduler().scheduleSyncDelayedTask(this.plugin, runnable, (long)delay);
    }
    
    public BukkitTask runTask(final Runnable runnable) {
        return Bukkit.getScheduler().runTask(this.plugin, runnable);
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.bukkit;

import org.bukkit.scheduler.BukkitTask;
import org.bukkit.plugin.Plugin;
import me.lucko.spark.common.tick.TickHook;
import me.lucko.spark.common.tick.AbstractTickHook;

public class BukkitTickHook extends AbstractTickHook implements TickHook, Runnable
{
    private final Plugin plugin;
    private BukkitTask task;
    
    public BukkitTickHook(final Plugin plugin) {
        this.plugin = plugin;
    }
    
    @Override
    public void run() {
        this.onTick();
    }
    
    @Override
    public void start() {
        this.task = this.plugin.getServer().getScheduler().runTaskTimer(this.plugin, (Runnable)this, 1L, 1L);
    }
    
    @Override
    public void close() {
        this.task.cancel();
    }
}

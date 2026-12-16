// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.bukkit.utils;

import net.skinsrestorer.shadow.javax.inject.Inject;
import java.util.concurrent.TimeUnit;
import org.bukkit.entity.Entity;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.Server;

public class BukkitSchedulerProvider implements SchedulerProvider
{
    private final Server server;
    private final JavaPlugin plugin;
    
    @Override
    public void runAsync(final Runnable runnable) {
        this.server.getScheduler().runTaskAsynchronously((Plugin)this.plugin, runnable);
    }
    
    @Override
    public void runSync(final Runnable runnable) {
        this.server.getScheduler().runTask((Plugin)this.plugin, runnable);
    }
    
    @Override
    public void runSyncDelayed(final Runnable runnable, final long ticks) {
        this.server.getScheduler().runTaskLater((Plugin)this.plugin, runnable, ticks);
    }
    
    @Override
    public void runSyncToEntity(final Entity entity, final Runnable runnable) {
        this.runSync(runnable);
    }
    
    @Override
    public void runSyncToEntityDelayed(final Entity entity, final Runnable runnable, final long ticks) {
        this.runSyncDelayed(runnable, ticks);
    }
    
    @Override
    public void runRepeatAsync(final Runnable runnable, final int delay, final int interval, final TimeUnit timeUnit) {
        this.server.getScheduler().runTaskTimerAsynchronously((Plugin)this.plugin, runnable, timeUnit.toSeconds(delay) * 20L, timeUnit.toSeconds(interval) * 20L);
    }
    
    @Override
    public void unregisterTasks() {
        this.server.getScheduler().cancelTasks((Plugin)this.plugin);
    }
    
    @Inject
    public BukkitSchedulerProvider(final Server server, final JavaPlugin plugin) {
        this.server = server;
        this.plugin = plugin;
    }
}

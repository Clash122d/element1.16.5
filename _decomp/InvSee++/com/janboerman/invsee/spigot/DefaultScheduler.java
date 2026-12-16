// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot;

import org.bukkit.plugin.Plugin;
import org.bukkit.entity.HumanEntity;
import java.util.UUID;
import com.janboerman.invsee.spigot.api.Scheduler;

public class DefaultScheduler implements Scheduler
{
    private final InvseePlusPlus plugin;
    
    public DefaultScheduler(final InvseePlusPlus plugin) {
        this.plugin = plugin;
    }
    
    @Override
    public void executeSyncPlayer(final UUID playerId, final Runnable task, final Runnable retired) {
        this.executeSync(task);
    }
    
    public void executeSyncPlayer(final HumanEntity player, final Runnable task, final Runnable retired) {
        this.executeSync(task);
    }
    
    @Override
    public void executeSyncGlobal(final Runnable task) {
        this.executeSync(task);
    }
    
    @Override
    public void executeSyncGlobalRepeatedly(final Runnable task, final long ticksInitialDelay, final long ticksPeriod) {
        this.plugin.getServer().getScheduler().runTaskTimer((Plugin)this.plugin, task, ticksInitialDelay, ticksPeriod);
    }
    
    private void executeSync(final Runnable task) {
        if (this.plugin.getServer().isPrimaryThread()) {
            task.run();
        }
        else {
            this.plugin.getServer().getScheduler().runTask((Plugin)this.plugin, task);
        }
    }
    
    @Override
    public void executeAsync(final Runnable task) {
        if (!this.plugin.getServer().isPrimaryThread()) {
            task.run();
        }
        else {
            this.plugin.getServer().getScheduler().runTaskAsynchronously((Plugin)this.plugin, task);
        }
    }
    
    @Override
    public void executeLaterGlobal(final Runnable task, final long delayTicks) {
        this.plugin.getServer().getScheduler().runTaskLater((Plugin)this.plugin, task, delayTicks);
    }
    
    @Override
    public void executeLaterAsync(final Runnable task, final long delayTicks) {
        this.plugin.getServer().getScheduler().runTaskLaterAsynchronously((Plugin)this.plugin, task, delayTicks);
    }
}

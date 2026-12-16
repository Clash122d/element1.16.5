// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.folia;

import io.papermc.paper.threadedregions.scheduler.ScheduledTask;
import java.util.concurrent.TimeUnit;
import org.bukkit.entity.HumanEntity;
import io.papermc.paper.threadedregions.scheduler.EntityScheduler;
import org.bukkit.entity.Player;
import org.bukkit.Server;
import org.bukkit.plugin.Plugin;
import java.util.UUID;
import com.janboerman.invsee.spigot.InvseePlusPlus;
import com.janboerman.invsee.spigot.api.Scheduler;

public class FoliaScheduler implements Scheduler
{
    private InvseePlusPlus plugin;
    
    public FoliaScheduler(final InvseePlusPlus plugin) {
        this.plugin = plugin;
    }
    
    @Override
    public void executeSyncPlayer(final UUID playerId, final Runnable task, final Runnable retired) {
        final Server server = this.plugin.getServer();
        final Player player = server.getPlayer(playerId);
        if (player != null) {
            final EntityScheduler scheduler = player.getScheduler();
            scheduler.run((Plugin)this.plugin, scheduledTask -> task.run(), retired);
        }
        else {
            this.executeSyncGlobal(task);
        }
    }
    
    public void executeSyncPlayer(final HumanEntity player, final Runnable task, final Runnable retired) {
        player.getScheduler().run((Plugin)this.plugin, scheduledTask -> task.run(), retired);
    }
    
    @Override
    public void executeSyncGlobal(final Runnable task) {
        this.plugin.getServer().getGlobalRegionScheduler().execute((Plugin)this.plugin, task);
    }
    
    @Override
    public void executeSyncGlobalRepeatedly(final Runnable task, final long ticksInitialDelay, final long ticksPeriod) {
        this.plugin.getServer().getGlobalRegionScheduler().runAtFixedRate((Plugin)this.plugin, scheduledTask -> task.run(), ticksInitialDelay, ticksPeriod);
    }
    
    @Override
    public void executeAsync(final Runnable task) {
        this.plugin.getServer().getAsyncScheduler().runNow((Plugin)this.plugin, scheduledTask -> task.run());
    }
    
    @Override
    public void executeLaterGlobal(final Runnable task, final long delayTicks) {
        this.plugin.getServer().getGlobalRegionScheduler().runDelayed((Plugin)this.plugin, scheduledTask -> task.run(), delayTicks);
    }
    
    @Override
    public void executeLaterAsync(final Runnable task, final long delayTicks) {
        this.plugin.getServer().getAsyncScheduler().runDelayed((Plugin)this.plugin, scheduledTask -> task.run(), delayTicks * 50L, TimeUnit.MILLISECONDS);
    }
}

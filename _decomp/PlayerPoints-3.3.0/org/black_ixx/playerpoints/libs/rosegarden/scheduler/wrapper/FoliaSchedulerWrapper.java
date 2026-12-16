// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.libs.rosegarden.scheduler.wrapper;

import org.black_ixx.playerpoints.libs.rosegarden.scheduler.task.FoliaScheduledTask;
import org.black_ixx.playerpoints.libs.rosegarden.utils.RoseGardenUtils;
import java.util.concurrent.TimeUnit;
import org.bukkit.plugin.Plugin;
import org.black_ixx.playerpoints.libs.rosegarden.scheduler.task.ScheduledTask;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.Bukkit;
import io.papermc.paper.threadedregions.scheduler.AsyncScheduler;
import io.papermc.paper.threadedregions.scheduler.GlobalRegionScheduler;
import io.papermc.paper.threadedregions.scheduler.RegionScheduler;
import org.black_ixx.playerpoints.libs.rosegarden.RosePlugin;

public class FoliaSchedulerWrapper implements SchedulerWrapper
{
    private final RosePlugin rosePlugin;
    private final RegionScheduler regionScheduler;
    private final GlobalRegionScheduler globalRegionScheduler;
    private final AsyncScheduler asyncScheduler;
    
    public FoliaSchedulerWrapper(final RosePlugin rosePlugin) {
        this.rosePlugin = rosePlugin;
        this.regionScheduler = Bukkit.getRegionScheduler();
        this.globalRegionScheduler = Bukkit.getGlobalRegionScheduler();
        this.asyncScheduler = Bukkit.getAsyncScheduler();
    }
    
    @Override
    public boolean isEntityThread(final Entity entity) {
        return Bukkit.isOwnedByCurrentRegion(entity);
    }
    
    @Override
    public boolean isLocationThread(final Location location) {
        return Bukkit.isOwnedByCurrentRegion(location);
    }
    
    @Override
    public ScheduledTask runTask(final Runnable runnable) {
        return wrap(this.globalRegionScheduler.run((Plugin)this.rosePlugin, task -> runnable.run()));
    }
    
    @Override
    public ScheduledTask runTaskAsync(final Runnable runnable) {
        return wrap(this.asyncScheduler.runNow((Plugin)this.rosePlugin, task -> runnable.run()));
    }
    
    @Override
    public ScheduledTask runTaskLater(final Runnable runnable, final long delay) {
        return wrap(this.globalRegionScheduler.runDelayed((Plugin)this.rosePlugin, task -> runnable.run(), fix(delay)));
    }
    
    @Override
    public ScheduledTask runTaskLater(final Runnable runnable, final long delay, final TimeUnit timeUnit) {
        return wrap(this.globalRegionScheduler.runDelayed((Plugin)this.rosePlugin, task -> runnable.run(), fix(delay)));
    }
    
    @Override
    public ScheduledTask runTaskLaterAsync(final Runnable runnable, final long delay) {
        return wrap(this.asyncScheduler.runDelayed((Plugin)this.rosePlugin, task -> runnable.run(), fix(ticksToMillis(delay)), TimeUnit.MILLISECONDS));
    }
    
    @Override
    public ScheduledTask runTaskLaterAsync(final Runnable runnable, final long delay, final TimeUnit timeUnit) {
        return wrap(this.asyncScheduler.runDelayed((Plugin)this.rosePlugin, task -> runnable.run(), fix(delay), timeUnit));
    }
    
    @Override
    public ScheduledTask runTaskTimer(final Runnable runnable, final long delay, final long period) {
        return wrap(this.globalRegionScheduler.runAtFixedRate((Plugin)this.rosePlugin, task -> runnable.run(), fix(delay), fix(period)));
    }
    
    @Override
    public ScheduledTask runTaskTimer(final Runnable runnable, final long delay, final long period, final TimeUnit timeUnit) {
        return wrap(this.globalRegionScheduler.runAtFixedRate((Plugin)this.rosePlugin, task -> runnable.run(), fix(RoseGardenUtils.timeUnitToTicks(delay, timeUnit)), fix(RoseGardenUtils.timeUnitToTicks(period, timeUnit))));
    }
    
    @Override
    public ScheduledTask runTaskTimerAsync(final Runnable runnable, final long delay, final long period) {
        return wrap(this.asyncScheduler.runAtFixedRate((Plugin)this.rosePlugin, task -> runnable.run(), fix(ticksToMillis(delay)), fix(ticksToMillis(period)), TimeUnit.MILLISECONDS));
    }
    
    @Override
    public ScheduledTask runTaskTimerAsync(final Runnable runnable, final long delay, final long period, final TimeUnit timeUnit) {
        return wrap(this.asyncScheduler.runAtFixedRate((Plugin)this.rosePlugin, task -> runnable.run(), fix(delay), fix(period), timeUnit));
    }
    
    @Override
    public ScheduledTask runTaskAtLocation(final Location location, final Runnable runnable) {
        return wrap(this.regionScheduler.run((Plugin)this.rosePlugin, location, task -> runnable.run()));
    }
    
    @Override
    public ScheduledTask runTaskAtLocationLater(final Location location, final Runnable runnable, final long delay) {
        return wrap(this.regionScheduler.runDelayed((Plugin)this.rosePlugin, location, task -> runnable.run(), fix(delay)));
    }
    
    @Override
    public ScheduledTask runTaskAtLocationLater(final Location location, final Runnable runnable, final long delay, final TimeUnit timeUnit) {
        return wrap(this.regionScheduler.runDelayed((Plugin)this.rosePlugin, location, task -> runnable.run(), fix(RoseGardenUtils.timeUnitToTicks(delay, timeUnit))));
    }
    
    @Override
    public ScheduledTask runTaskTimerAtLocation(final Location location, final Runnable runnable, final long delay, final long period) {
        return wrap(this.regionScheduler.runAtFixedRate((Plugin)this.rosePlugin, location, task -> runnable.run(), fix(delay), fix(period)));
    }
    
    @Override
    public ScheduledTask runTaskTimerAtLocation(final Location location, final Runnable runnable, final long delay, final long period, final TimeUnit timeUnit) {
        return wrap(this.regionScheduler.runAtFixedRate((Plugin)this.rosePlugin, location, task -> runnable.run(), fix(RoseGardenUtils.timeUnitToTicks(delay, timeUnit)), fix(RoseGardenUtils.timeUnitToTicks(period, timeUnit))));
    }
    
    @Override
    public ScheduledTask runTaskAtEntity(final Entity entity, final Runnable runnable) {
        return wrap(entity.getScheduler().run((Plugin)this.rosePlugin, task -> runnable.run(), (Runnable)null));
    }
    
    @Override
    public ScheduledTask runTaskAtEntityLater(final Entity entity, final Runnable runnable, final long delay) {
        return wrap(entity.getScheduler().runDelayed((Plugin)this.rosePlugin, task -> runnable.run(), (Runnable)null, fix(delay)));
    }
    
    @Override
    public ScheduledTask runTaskAtEntityLater(final Entity entity, final Runnable runnable, final long delay, final TimeUnit timeUnit) {
        return wrap(entity.getScheduler().runDelayed((Plugin)this.rosePlugin, task -> runnable.run(), (Runnable)null, fix(RoseGardenUtils.timeUnitToTicks(delay, timeUnit))));
    }
    
    @Override
    public ScheduledTask runTaskTimerAtEntity(final Entity entity, final Runnable runnable, final long delay, final long period) {
        return wrap(entity.getScheduler().runAtFixedRate((Plugin)this.rosePlugin, task -> runnable.run(), (Runnable)null, fix(delay), fix(period)));
    }
    
    @Override
    public ScheduledTask runTaskTimerAtEntity(final Entity entity, final Runnable runnable, final long delay, final long period, final TimeUnit timeUnit) {
        return wrap(entity.getScheduler().runAtFixedRate((Plugin)this.rosePlugin, task -> runnable.run(), (Runnable)null, fix(RoseGardenUtils.timeUnitToTicks(delay, timeUnit)), fix(RoseGardenUtils.timeUnitToTicks(period, timeUnit))));
    }
    
    @Override
    public void cancelAllTasks() {
        this.globalRegionScheduler.cancelTasks((Plugin)this.rosePlugin);
        this.asyncScheduler.cancelTasks((Plugin)this.rosePlugin);
    }
    
    private static ScheduledTask wrap(final io.papermc.paper.threadedregions.scheduler.ScheduledTask foliaTask) {
        return new FoliaScheduledTask(foliaTask);
    }
    
    private static long fix(final long delay) {
        return (delay > 0L) ? delay : 1L;
    }
    
    private static long ticksToMillis(final long ticks) {
        return ticks * 50L;
    }
}

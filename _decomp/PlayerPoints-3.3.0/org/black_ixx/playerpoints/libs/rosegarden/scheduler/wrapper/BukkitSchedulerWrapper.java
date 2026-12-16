// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.libs.rosegarden.scheduler.wrapper;

import org.black_ixx.playerpoints.libs.rosegarden.scheduler.task.BukkitScheduledTask;
import org.bukkit.scheduler.BukkitTask;
import org.black_ixx.playerpoints.libs.rosegarden.utils.RoseGardenUtils;
import java.util.concurrent.TimeUnit;
import org.bukkit.plugin.Plugin;
import org.black_ixx.playerpoints.libs.rosegarden.scheduler.task.ScheduledTask;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.Bukkit;
import org.bukkit.scheduler.BukkitScheduler;
import org.black_ixx.playerpoints.libs.rosegarden.RosePlugin;

public class BukkitSchedulerWrapper implements SchedulerWrapper
{
    private final RosePlugin rosePlugin;
    private final BukkitScheduler scheduler;
    
    public BukkitSchedulerWrapper(final RosePlugin rosePlugin) {
        this.rosePlugin = rosePlugin;
        this.scheduler = Bukkit.getScheduler();
    }
    
    @Override
    public boolean isEntityThread(final Entity entity) {
        return Bukkit.isPrimaryThread();
    }
    
    @Override
    public boolean isLocationThread(final Location location) {
        return Bukkit.isPrimaryThread();
    }
    
    @Override
    public ScheduledTask runTask(final Runnable runnable) {
        return wrap(this.scheduler.runTask((Plugin)this.rosePlugin, runnable));
    }
    
    @Override
    public ScheduledTask runTaskAsync(final Runnable runnable) {
        return wrap(this.scheduler.runTaskAsynchronously((Plugin)this.rosePlugin, runnable));
    }
    
    @Override
    public ScheduledTask runTaskLater(final Runnable runnable, final long delay) {
        return wrap(this.scheduler.runTaskLater((Plugin)this.rosePlugin, runnable, delay));
    }
    
    @Override
    public ScheduledTask runTaskLater(final Runnable runnable, final long delay, final TimeUnit timeUnit) {
        return wrap(this.scheduler.runTaskLater((Plugin)this.rosePlugin, runnable, RoseGardenUtils.timeUnitToTicks(delay, timeUnit)));
    }
    
    @Override
    public ScheduledTask runTaskLaterAsync(final Runnable runnable, final long delay) {
        return wrap(this.scheduler.runTaskLaterAsynchronously((Plugin)this.rosePlugin, runnable, delay));
    }
    
    @Override
    public ScheduledTask runTaskLaterAsync(final Runnable runnable, final long delay, final TimeUnit timeUnit) {
        return wrap(this.scheduler.runTaskLaterAsynchronously((Plugin)this.rosePlugin, runnable, RoseGardenUtils.timeUnitToTicks(delay, timeUnit)));
    }
    
    @Override
    public ScheduledTask runTaskTimer(final Runnable runnable, final long delay, final long period) {
        return wrapRepeating(this.scheduler.runTaskTimer((Plugin)this.rosePlugin, runnable, delay, period));
    }
    
    @Override
    public ScheduledTask runTaskTimer(final Runnable runnable, final long delay, final long period, final TimeUnit timeUnit) {
        return wrapRepeating(this.scheduler.runTaskTimer((Plugin)this.rosePlugin, runnable, RoseGardenUtils.timeUnitToTicks(delay, timeUnit), RoseGardenUtils.timeUnitToTicks(period, timeUnit)));
    }
    
    @Override
    public ScheduledTask runTaskTimerAsync(final Runnable runnable, final long delay, final long period) {
        return wrapRepeating(this.scheduler.runTaskTimerAsynchronously((Plugin)this.rosePlugin, runnable, delay, period));
    }
    
    @Override
    public ScheduledTask runTaskTimerAsync(final Runnable runnable, final long delay, final long period, final TimeUnit timeUnit) {
        return wrapRepeating(this.scheduler.runTaskTimerAsynchronously((Plugin)this.rosePlugin, runnable, RoseGardenUtils.timeUnitToTicks(delay, timeUnit), RoseGardenUtils.timeUnitToTicks(period, timeUnit)));
    }
    
    @Override
    public ScheduledTask runTaskAtLocation(final Location location, final Runnable runnable) {
        return this.runTask(runnable);
    }
    
    @Override
    public ScheduledTask runTaskAtLocationLater(final Location location, final Runnable runnable, final long delay) {
        return this.runTaskLater(runnable, delay);
    }
    
    @Override
    public ScheduledTask runTaskAtLocationLater(final Location location, final Runnable runnable, final long delay, final TimeUnit timeUnit) {
        return this.runTaskLater(runnable, delay, timeUnit);
    }
    
    @Override
    public ScheduledTask runTaskTimerAtLocation(final Location location, final Runnable runnable, final long delay, final long period) {
        return this.runTaskTimer(runnable, delay, period);
    }
    
    @Override
    public ScheduledTask runTaskTimerAtLocation(final Location location, final Runnable runnable, final long delay, final long period, final TimeUnit timeUnit) {
        return this.runTaskTimer(runnable, delay, period, timeUnit);
    }
    
    @Override
    public ScheduledTask runTaskAtEntity(final Entity entity, final Runnable runnable) {
        return this.runTask(runnable);
    }
    
    @Override
    public ScheduledTask runTaskAtEntityLater(final Entity entity, final Runnable runnable, final long delay) {
        return this.runTaskLater(runnable, delay);
    }
    
    @Override
    public ScheduledTask runTaskAtEntityLater(final Entity entity, final Runnable runnable, final long delay, final TimeUnit timeUnit) {
        return this.runTaskLater(runnable, delay, timeUnit);
    }
    
    @Override
    public ScheduledTask runTaskTimerAtEntity(final Entity entity, final Runnable runnable, final long delay, final long period) {
        return this.runTaskTimer(runnable, delay, period);
    }
    
    @Override
    public ScheduledTask runTaskTimerAtEntity(final Entity entity, final Runnable runnable, final long delay, final long period, final TimeUnit timeUnit) {
        return this.runTaskTimer(runnable, delay, period, timeUnit);
    }
    
    @Override
    public void cancelAllTasks() {
        this.scheduler.cancelTasks((Plugin)this.rosePlugin);
    }
    
    private static ScheduledTask wrap(final BukkitTask task) {
        return new BukkitScheduledTask(task, false);
    }
    
    private static ScheduledTask wrapRepeating(final BukkitTask task) {
        return new BukkitScheduledTask(task, true);
    }
}

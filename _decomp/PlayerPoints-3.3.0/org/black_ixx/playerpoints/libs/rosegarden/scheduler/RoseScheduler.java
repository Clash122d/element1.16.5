// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.libs.rosegarden.scheduler;

import java.util.concurrent.TimeUnit;
import org.black_ixx.playerpoints.libs.rosegarden.scheduler.task.ScheduledTask;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.black_ixx.playerpoints.libs.rosegarden.scheduler.wrapper.BukkitSchedulerWrapper;
import org.black_ixx.playerpoints.libs.rosegarden.scheduler.wrapper.FoliaSchedulerWrapper;
import org.black_ixx.playerpoints.libs.rosegarden.utils.NMSUtil;
import org.black_ixx.playerpoints.libs.rosegarden.RosePlugin;
import java.util.concurrent.atomic.AtomicInteger;
import org.black_ixx.playerpoints.libs.rosegarden.scheduler.wrapper.SchedulerWrapper;

public class RoseScheduler implements SchedulerWrapper
{
    private static RoseScheduler instance;
    private final AtomicInteger runningTasks;
    private final SchedulerWrapper scheduler;
    
    private RoseScheduler(final RosePlugin rosePlugin) {
        if (RoseScheduler.instance != null) {
            throw new IllegalStateException("An instance of RoseScheduler already exists");
        }
        RoseScheduler.instance = this;
        this.runningTasks = new AtomicInteger();
        if (NMSUtil.isFolia()) {
            this.scheduler = new FoliaSchedulerWrapper(rosePlugin);
        }
        else {
            this.scheduler = new BukkitSchedulerWrapper(rosePlugin);
        }
    }
    
    @Override
    public boolean isEntityThread(final Entity entity) {
        return this.scheduler.isEntityThread(entity);
    }
    
    @Override
    public boolean isLocationThread(final Location location) {
        return this.scheduler.isLocationThread(location);
    }
    
    @Override
    public ScheduledTask runTask(final Runnable runnable) {
        return this.scheduler.runTask(this.wrap(runnable));
    }
    
    @Override
    public ScheduledTask runTaskAsync(final Runnable runnable) {
        return this.scheduler.runTaskAsync(this.wrap(runnable));
    }
    
    @Override
    public ScheduledTask runTaskLater(final Runnable runnable, final long delay) {
        return this.scheduler.runTaskLater(this.wrap(runnable), delay);
    }
    
    @Override
    public ScheduledTask runTaskLater(final Runnable runnable, final long delay, final TimeUnit timeUnit) {
        return this.scheduler.runTaskLater(this.wrap(runnable), delay, timeUnit);
    }
    
    @Override
    public ScheduledTask runTaskLaterAsync(final Runnable runnable, final long delay) {
        return this.scheduler.runTaskLaterAsync(this.wrap(runnable), delay);
    }
    
    @Override
    public ScheduledTask runTaskLaterAsync(final Runnable runnable, final long delay, final TimeUnit timeUnit) {
        return this.scheduler.runTaskLaterAsync(this.wrap(runnable), delay, timeUnit);
    }
    
    @Override
    public ScheduledTask runTaskTimer(final Runnable runnable, final long delay, final long period) {
        return this.scheduler.runTaskTimer(this.wrap(runnable), delay, period);
    }
    
    @Override
    public ScheduledTask runTaskTimer(final Runnable runnable, final long delay, final long period, final TimeUnit timeUnit) {
        return this.scheduler.runTaskTimer(this.wrap(runnable), delay, period, timeUnit);
    }
    
    @Override
    public ScheduledTask runTaskTimerAsync(final Runnable runnable, final long delay, final long period) {
        return this.scheduler.runTaskTimerAsync(this.wrap(runnable), delay, period);
    }
    
    @Override
    public ScheduledTask runTaskTimerAsync(final Runnable runnable, final long delay, final long period, final TimeUnit timeUnit) {
        return this.scheduler.runTaskTimerAsync(this.wrap(runnable), delay, period, timeUnit);
    }
    
    @Override
    public ScheduledTask runTaskAtLocation(final Location location, final Runnable runnable) {
        return this.scheduler.runTaskAtLocation(location, this.wrap(runnable));
    }
    
    @Override
    public ScheduledTask runTaskAtLocationLater(final Location location, final Runnable runnable, final long delay) {
        return this.scheduler.runTaskAtLocationLater(location, this.wrap(runnable), delay);
    }
    
    @Override
    public ScheduledTask runTaskAtLocationLater(final Location location, final Runnable runnable, final long delay, final TimeUnit timeUnit) {
        return this.scheduler.runTaskAtLocationLater(location, this.wrap(runnable), delay, timeUnit);
    }
    
    @Override
    public ScheduledTask runTaskTimerAtLocation(final Location location, final Runnable runnable, final long delay, final long period) {
        return this.scheduler.runTaskTimerAtLocation(location, this.wrap(runnable), delay, period);
    }
    
    @Override
    public ScheduledTask runTaskTimerAtLocation(final Location location, final Runnable runnable, final long delay, final long period, final TimeUnit timeUnit) {
        return this.scheduler.runTaskTimerAtLocation(location, this.wrap(runnable), delay, period, timeUnit);
    }
    
    @Override
    public ScheduledTask runTaskAtEntity(final Entity entity, final Runnable runnable) {
        return this.scheduler.runTaskAtEntity(entity, this.wrap(runnable));
    }
    
    @Override
    public ScheduledTask runTaskAtEntityLater(final Entity entity, final Runnable runnable, final long delay) {
        return this.scheduler.runTaskAtEntityLater(entity, this.wrap(runnable), delay);
    }
    
    @Override
    public ScheduledTask runTaskAtEntityLater(final Entity entity, final Runnable runnable, final long delay, final TimeUnit timeUnit) {
        return this.scheduler.runTaskAtEntityLater(entity, this.wrap(runnable), delay, timeUnit);
    }
    
    @Override
    public ScheduledTask runTaskTimerAtEntity(final Entity entity, final Runnable runnable, final long delay, final long period) {
        return this.scheduler.runTaskTimerAtEntity(entity, this.wrap(runnable), delay, period);
    }
    
    @Override
    public ScheduledTask runTaskTimerAtEntity(final Entity entity, final Runnable runnable, final long delay, final long period, final TimeUnit timeUnit) {
        return this.scheduler.runTaskTimerAtEntity(entity, this.wrap(runnable), delay, period, timeUnit);
    }
    
    @Override
    public void cancelAllTasks() {
        this.scheduler.cancelAllTasks();
    }
    
    public int getRunningTaskCount() {
        return this.runningTasks.get();
    }
    
    private Runnable wrap(final Runnable runnable) {
        return () -> {
            this.runningTasks.incrementAndGet();
            try {
                runnable.run();
            }
            finally {
                this.runningTasks.decrementAndGet();
            }
        };
    }
    
    public static RoseScheduler getInstance(final RosePlugin rosePlugin) {
        if (RoseScheduler.instance == null) {
            RoseScheduler.instance = new RoseScheduler(rosePlugin);
        }
        return RoseScheduler.instance;
    }
}

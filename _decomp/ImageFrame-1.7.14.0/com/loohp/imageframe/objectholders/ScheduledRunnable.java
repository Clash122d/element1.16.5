// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.objectholders;

import java.util.concurrent.TimeUnit;
import org.bukkit.Location;
import org.bukkit.Bukkit;
import org.bukkit.entity.Entity;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitTask;
import io.papermc.paper.threadedregions.scheduler.ScheduledTask;

public abstract class ScheduledRunnable implements Runnable
{
    private Object task;
    
    public synchronized boolean isCancelled() {
        this.checkScheduled();
        if (Scheduler.FOLIA) {
            return ((ScheduledTask)this.task).isCancelled();
        }
        return ((BukkitTask)this.task).isCancelled();
    }
    
    public synchronized void cancel() {
        this.checkScheduled();
        if (Scheduler.FOLIA) {
            ((ScheduledTask)this.task).cancel();
        }
        else {
            ((BukkitTask)this.task).cancel();
        }
    }
    
    public synchronized Scheduler.ScheduledTask runTask(final Plugin plugin, final Entity entity) {
        this.checkNotYetScheduled();
        if (Scheduler.FOLIA) {
            return this.setupTask(entity.getScheduler().run(plugin, st -> this.run(), (Runnable)null));
        }
        return this.setupTask(Bukkit.getScheduler().runTask(plugin, (Runnable)this));
    }
    
    public synchronized Scheduler.ScheduledTask runTaskLater(final Plugin plugin, final long delay, final Entity entity) {
        this.checkNotYetScheduled();
        if (Scheduler.FOLIA) {
            return this.setupTask(entity.getScheduler().runDelayed(plugin, st -> this.run(), (Runnable)null, delay));
        }
        return this.setupTask(Bukkit.getScheduler().runTaskLater(plugin, (Runnable)this, delay));
    }
    
    public synchronized Scheduler.ScheduledTask runTaskTimer(final Plugin plugin, final long delay, final long period, final Entity entity) {
        this.checkNotYetScheduled();
        if (Scheduler.FOLIA) {
            return this.setupTask(entity.getScheduler().runAtFixedRate(plugin, st -> this.run(), (Runnable)null, delay, period));
        }
        return this.setupTask(Bukkit.getScheduler().runTaskTimer(plugin, (Runnable)this, delay, period));
    }
    
    public synchronized Scheduler.ScheduledTask runTask(final Plugin plugin, final Location location) {
        this.checkNotYetScheduled();
        if (Scheduler.FOLIA) {
            return this.setupTask(Bukkit.getRegionScheduler().run(plugin, location, st -> this.run()));
        }
        return this.setupTask(Bukkit.getScheduler().runTask(plugin, (Runnable)this));
    }
    
    public synchronized Scheduler.ScheduledTask runTaskLater(final Plugin plugin, final long delay, final Location location) {
        this.checkNotYetScheduled();
        if (Scheduler.FOLIA) {
            return this.setupTask(Bukkit.getRegionScheduler().runDelayed(plugin, location, st -> this.run(), delay));
        }
        return this.setupTask(Bukkit.getScheduler().runTaskLater(plugin, (Runnable)this, delay));
    }
    
    public synchronized Scheduler.ScheduledTask runTaskTimer(final Plugin plugin, final long delay, final long period, final Location location) {
        this.checkNotYetScheduled();
        if (Scheduler.FOLIA) {
            return this.setupTask(Bukkit.getRegionScheduler().runAtFixedRate(plugin, location, st -> this.run(), delay, period));
        }
        return this.setupTask(Bukkit.getScheduler().runTaskTimer(plugin, (Runnable)this, delay, period));
    }
    
    public synchronized Scheduler.ScheduledTask runTask(final Plugin plugin) {
        this.checkNotYetScheduled();
        if (Scheduler.FOLIA) {
            return this.setupTask(Bukkit.getGlobalRegionScheduler().run(plugin, st -> this.run()));
        }
        return this.setupTask(Bukkit.getScheduler().runTask(plugin, (Runnable)this));
    }
    
    public synchronized Scheduler.ScheduledTask runTaskLater(final Plugin plugin, final long delay) {
        this.checkNotYetScheduled();
        if (Scheduler.FOLIA) {
            return this.setupTask(Bukkit.getGlobalRegionScheduler().runDelayed(plugin, st -> this.run(), delay));
        }
        return this.setupTask(Bukkit.getScheduler().runTaskLater(plugin, (Runnable)this, delay));
    }
    
    public synchronized Scheduler.ScheduledTask runTaskTimer(final Plugin plugin, final long delay, final long period) {
        this.checkNotYetScheduled();
        if (Scheduler.FOLIA) {
            return this.setupTask(Bukkit.getGlobalRegionScheduler().runAtFixedRate(plugin, st -> this.run(), delay, period));
        }
        return this.setupTask(Bukkit.getScheduler().runTaskTimer(plugin, (Runnable)this, delay, period));
    }
    
    public synchronized Scheduler.ScheduledTask runTaskAsynchronously(final Plugin plugin) {
        this.checkNotYetScheduled();
        if (Scheduler.FOLIA) {
            return this.setupTask(Bukkit.getAsyncScheduler().runNow(plugin, st -> this.run()));
        }
        return this.setupTask(Bukkit.getScheduler().runTaskAsynchronously(plugin, (Runnable)this));
    }
    
    public synchronized Scheduler.ScheduledTask runTaskLaterAsynchronously(final Plugin plugin, final long delay) {
        this.checkNotYetScheduled();
        if (Scheduler.FOLIA) {
            return this.setupTask(Bukkit.getAsyncScheduler().runDelayed(plugin, st -> this.run(), delay * 50L, TimeUnit.MILLISECONDS));
        }
        return this.setupTask(Bukkit.getScheduler().runTaskLaterAsynchronously(plugin, (Runnable)this, delay));
    }
    
    public synchronized Scheduler.ScheduledTask runTaskTimerAsynchronously(final Plugin plugin, final long delay, final long period) {
        this.checkNotYetScheduled();
        if (Scheduler.FOLIA) {
            return this.setupTask(Bukkit.getAsyncScheduler().runAtFixedRate(plugin, st -> this.run(), Math.max(1L, delay * 50L), period * 50L, TimeUnit.MILLISECONDS));
        }
        return this.setupTask(Bukkit.getScheduler().runTaskTimerAsynchronously(plugin, (Runnable)this, delay, period));
    }
    
    private void checkScheduled() {
        if (this.task == null) {
            throw new IllegalStateException("Not scheduled yet");
        }
    }
    
    private void checkNotYetScheduled() {
        if (this.task != null) {
            throw new IllegalStateException("Already scheduled as " + this.task);
        }
    }
    
    private Scheduler.ScheduledTask setupTask(final Object task) {
        this.task = task;
        return new Scheduler.ScheduledTask(task);
    }
}

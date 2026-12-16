// 
// Decompiled by Procyon v0.6.0
// 

package dev.geco.gsit.service;

import java.util.concurrent.TimeUnit;
import io.papermc.paper.threadedregions.scheduler.ScheduledTask;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.HashMap;
import dev.geco.gsit.GSitMain;

public class TaskService
{
    private final GSitMain gSitMain;
    private final HashMap<UUID, Object> tasks;
    
    public TaskService(final GSitMain gSitMain) {
        this.tasks = new HashMap<UUID, Object>();
        this.gSitMain = gSitMain;
    }
    
    public List<UUID> getTasks() {
        return new ArrayList<UUID>(this.tasks.keySet());
    }
    
    public UUID run(final Runnable runnable) {
        return this.run(runnable, true, null, null);
    }
    
    public UUID run(final Runnable runnable, final boolean sync) {
        return this.run(runnable, sync, null, null);
    }
    
    public UUID run(final Runnable runnable, final Entity entity) {
        return this.run(runnable, true, entity, null);
    }
    
    public UUID run(final Runnable runnable, final boolean sync, final Entity entity) {
        return this.run(runnable, sync, entity, null);
    }
    
    public UUID run(final Runnable runnable, final Location location) {
        return this.run(runnable, true, null, location);
    }
    
    public UUID run(final Runnable runnable, final boolean sync, final Location location) {
        return this.run(runnable, sync, null, location);
    }
    
    private UUID run(final Runnable runnable, final boolean sync, final Entity entity, final Location location) {
        final UUID taskId = UUID.randomUUID();
        if (!this.gSitMain.isEnabled()) {
            return taskId;
        }
        if (this.gSitMain.supportsTaskFeature()) {
            if (entity != null) {
                this.tasks.put(taskId, entity.getScheduler().run((Plugin)this.gSitMain, scheduledTask -> {
                    runnable.run();
                    this.tasks.remove(taskId);
                    return;
                }, (Runnable)null));
                return taskId;
            }
            ScheduledTask task;
            if (location != null) {
                task = Bukkit.getRegionScheduler().run((Plugin)this.gSitMain, location, scheduledTask -> {
                    runnable.run();
                    this.tasks.remove(taskId);
                    return;
                });
            }
            else if (sync) {
                task = Bukkit.getGlobalRegionScheduler().run((Plugin)this.gSitMain, scheduledTask -> {
                    runnable.run();
                    this.tasks.remove(taskId);
                    return;
                });
            }
            else {
                task = Bukkit.getAsyncScheduler().runNow((Plugin)this.gSitMain, scheduledTask -> {
                    runnable.run();
                    this.tasks.remove(taskId);
                    return;
                });
            }
            this.tasks.put(taskId, task);
        }
        else {
            final BukkitRunnable task2 = new BukkitRunnable() {
                public void run() {
                    runnable.run();
                    TaskService.this.tasks.remove(taskId);
                }
            };
            this.tasks.put(taskId, task2);
            if (sync) {
                task2.runTask((Plugin)this.gSitMain);
            }
            else {
                task2.runTaskAsynchronously((Plugin)this.gSitMain);
            }
        }
        return taskId;
    }
    
    public UUID runDelayed(final Runnable runnable, final long ticks) {
        return this.runDelayed(runnable, true, null, null, ticks);
    }
    
    public UUID runDelayed(final Runnable runnable, final boolean sync, final long ticks) {
        return this.runDelayed(runnable, sync, null, null, ticks);
    }
    
    public UUID runDelayed(final Runnable runnable, final Entity entity, final long ticks) {
        return this.runDelayed(runnable, true, entity, null, ticks);
    }
    
    public UUID runDelayed(final Runnable runnable, final boolean sync, final Entity entity, final long ticks) {
        return this.runDelayed(runnable, sync, entity, null, ticks);
    }
    
    public UUID runDelayed(final Runnable runnable, final Location location, final long ticks) {
        return this.runDelayed(runnable, true, null, location, ticks);
    }
    
    public UUID runDelayed(final Runnable runnable, final boolean sync, final Location location, final long ticks) {
        return this.runDelayed(runnable, sync, null, location, ticks);
    }
    
    private UUID runDelayed(final Runnable runnable, final boolean sync, final Entity entity, final Location location, final long ticks) {
        final UUID taskId = UUID.randomUUID();
        if (!this.gSitMain.isEnabled()) {
            return taskId;
        }
        if (this.gSitMain.supportsTaskFeature()) {
            if (ticks <= 0L) {
                return this.run(runnable, sync, entity);
            }
            if (entity != null) {
                this.tasks.put(taskId, entity.getScheduler().runDelayed((Plugin)this.gSitMain, scheduledTask -> {
                    runnable.run();
                    this.tasks.remove(taskId);
                    return;
                }, (Runnable)null, ticks));
                return taskId;
            }
            ScheduledTask task;
            if (location != null) {
                task = Bukkit.getRegionScheduler().runDelayed((Plugin)this.gSitMain, location, scheduledTask -> {
                    runnable.run();
                    this.tasks.remove(taskId);
                    return;
                }, ticks);
            }
            else if (sync) {
                task = Bukkit.getGlobalRegionScheduler().runDelayed((Plugin)this.gSitMain, scheduledTask -> {
                    runnable.run();
                    this.tasks.remove(taskId);
                    return;
                }, ticks);
            }
            else {
                task = Bukkit.getAsyncScheduler().runDelayed((Plugin)this.gSitMain, scheduledTask -> {
                    runnable.run();
                    this.tasks.remove(taskId);
                    return;
                }, ticks * 50L, TimeUnit.MILLISECONDS);
            }
            this.tasks.put(taskId, task);
        }
        else {
            final BukkitRunnable task2 = new BukkitRunnable() {
                public void run() {
                    runnable.run();
                    TaskService.this.tasks.remove(taskId);
                }
            };
            this.tasks.put(taskId, task2);
            if (sync) {
                task2.runTaskLater((Plugin)this.gSitMain, ticks);
            }
            else {
                task2.runTaskLaterAsynchronously((Plugin)this.gSitMain, ticks);
            }
        }
        return taskId;
    }
    
    public UUID runAtFixedRate(final Runnable runnable, final long delayTicks, final long ticks) {
        return this.runAtFixedRate(runnable, true, null, null, delayTicks, ticks);
    }
    
    public UUID runAtFixedRate(final Runnable runnable, final boolean sync, final long delayTicks, final long ticks) {
        return this.runAtFixedRate(runnable, sync, null, null, delayTicks, ticks);
    }
    
    public UUID runAtFixedRate(final Runnable runnable, final Entity entity, final long delayTicks, final long ticks) {
        return this.runAtFixedRate(runnable, true, entity, null, delayTicks, ticks);
    }
    
    public UUID runAtFixedRate(final Runnable runnable, final boolean sync, final Entity entity, final long delayTicks, final long ticks) {
        return this.runAtFixedRate(runnable, sync, entity, null, delayTicks, ticks);
    }
    
    public UUID runAtFixedRate(final Runnable runnable, final Location location, final long delayTicks, final long ticks) {
        return this.runAtFixedRate(runnable, true, null, location, delayTicks, ticks);
    }
    
    public UUID runAtFixedRate(final Runnable runnable, final boolean sync, final Location location, final long delayTicks, final long ticks) {
        return this.runAtFixedRate(runnable, sync, null, location, delayTicks, ticks);
    }
    
    private UUID runAtFixedRate(final Runnable runnable, final boolean sync, final Entity entity, final Location location, final long delayTicks, final long ticks) {
        final UUID taskId = UUID.randomUUID();
        if (!this.gSitMain.isEnabled()) {
            return taskId;
        }
        if (this.gSitMain.supportsTaskFeature()) {
            if (entity != null) {
                this.tasks.put(taskId, entity.getScheduler().runAtFixedRate((Plugin)this.gSitMain, scheduledTask -> runnable.run(), (Runnable)null, (delayTicks <= 0L) ? 1L : delayTicks, (ticks <= 0L) ? 1L : ticks));
                return taskId;
            }
            ScheduledTask task;
            if (location != null) {
                task = Bukkit.getRegionScheduler().runAtFixedRate((Plugin)this.gSitMain, location, scheduledTask -> runnable.run(), (delayTicks <= 0L) ? 1L : delayTicks, (ticks <= 0L) ? 1L : ticks);
            }
            else if (sync) {
                task = Bukkit.getGlobalRegionScheduler().runAtFixedRate((Plugin)this.gSitMain, scheduledTask -> runnable.run(), (delayTicks <= 0L) ? 1L : delayTicks, (ticks <= 0L) ? 1L : ticks);
            }
            else {
                task = Bukkit.getAsyncScheduler().runAtFixedRate((Plugin)this.gSitMain, scheduledTask -> runnable.run(), (delayTicks <= 0L) ? 1L : (delayTicks * 50L), ((ticks <= 0L) ? 1L : ticks) * 50L, TimeUnit.MILLISECONDS);
            }
            this.tasks.put(taskId, task);
        }
        else {
            final BukkitRunnable task2 = new BukkitRunnable() {
                public void run() {
                    runnable.run();
                }
            };
            this.tasks.put(taskId, task2);
            if (sync) {
                task2.runTaskTimer((Plugin)this.gSitMain, delayTicks, ticks);
            }
            else {
                task2.runTaskTimerAsynchronously((Plugin)this.gSitMain, delayTicks, ticks);
            }
        }
        return taskId;
    }
    
    public void cancel(final UUID taskId) {
        if (!this.tasks.containsKey(taskId)) {
            return;
        }
        final Object task = this.tasks.get(taskId);
        if (task instanceof final BukkitRunnable bukkitRunnable) {
            bukkitRunnable.cancel();
        }
        else {
            ((ScheduledTask)task).cancel();
        }
        this.tasks.remove(taskId);
    }
}

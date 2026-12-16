// 
// Decompiled by Procyon v0.6.0
// 

package main.java.me.dniym.utils;

import org.bukkit.scheduler.BukkitTask;
import io.papermc.paper.threadedregions.scheduler.ScheduledTask;
import java.util.concurrent.TimeUnit;
import org.bukkit.Location;
import org.bukkit.scheduler.BukkitScheduler;
import java.util.concurrent.Callable;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Future;
import java.util.function.Supplier;
import org.bukkit.Bukkit;
import org.bukkit.entity.Entity;
import org.bukkit.plugin.Plugin;

public class Scheduler
{
    public static final boolean FOLIA;
    
    public static void executeOrScheduleSync(final Plugin plugin, final Runnable task, final Entity entity) {
        if (Scheduler.FOLIA) {
            if (Bukkit.isOwnedByCurrentRegion(entity)) {
                task.run();
            }
            else {
                entity.getScheduler().run(plugin, st -> task.run(), (Runnable)null);
            }
        }
        else if (Bukkit.isPrimaryThread()) {
            task.run();
        }
        else {
            Bukkit.getScheduler().runTask(plugin, task);
        }
    }
    
    public static <T> Future<T> executeOrScheduleSync(final Plugin plugin, final Supplier<T> task, final Entity entity) {
        if (Scheduler.FOLIA) {
            if (Bukkit.isOwnedByCurrentRegion(entity)) {
                return CompletableFuture.completedFuture(task.get());
            }
            final CompletableFuture<T> future = new CompletableFuture<T>();
            entity.getScheduler().run(plugin, st -> {
                if (!future.isCancelled()) {
                    future.complete(task.get());
                }
                return;
            }, (Runnable)null);
            return future;
        }
        else {
            if (Bukkit.isPrimaryThread()) {
                return CompletableFuture.completedFuture(task.get());
            }
            final BukkitScheduler scheduler = Bukkit.getScheduler();
            Objects.requireNonNull(task);
            return scheduler.callSyncMethod(plugin, (Callable)task::get);
        }
    }
    
    public static <T> Future<T> executeOrScheduleSync(final Plugin plugin, final Supplier<T> task, final Location location) {
        if (Scheduler.FOLIA) {
            if (Bukkit.isOwnedByCurrentRegion(location)) {
                return CompletableFuture.completedFuture(task.get());
            }
            final CompletableFuture<T> future = new CompletableFuture<T>();
            Bukkit.getRegionScheduler().execute(plugin, location, () -> {
                if (!future.isCancelled()) {
                    future.complete(task.get());
                }
                return;
            });
            return future;
        }
        else {
            if (Bukkit.isPrimaryThread()) {
                return CompletableFuture.completedFuture(task.get());
            }
            final BukkitScheduler scheduler = Bukkit.getScheduler();
            Objects.requireNonNull(task);
            return scheduler.callSyncMethod(plugin, (Callable)task::get);
        }
    }
    
    public static void executeOrScheduleSync(final Plugin plugin, final Runnable task, final Location location) {
        if (Scheduler.FOLIA) {
            if (Bukkit.isOwnedByCurrentRegion(location)) {
                task.run();
            }
            else {
                Bukkit.getRegionScheduler().execute(plugin, location, task);
            }
        }
        else if (Bukkit.isPrimaryThread()) {
            task.run();
        }
        else {
            Bukkit.getScheduler().runTask(plugin, task);
        }
    }
    
    public static ScheduledTask runTask(final Plugin plugin, final Runnable task, final Entity entity) {
        if (Scheduler.FOLIA) {
            return new ScheduledTask(entity.getScheduler().run(plugin, st -> task.run(), (Runnable)null));
        }
        return new ScheduledTask(Bukkit.getScheduler().runTask(plugin, task));
    }
    
    public static ScheduledTask runTaskLater(final Plugin plugin, final Runnable task, final long delay, final Entity entity) {
        if (Scheduler.FOLIA) {
            return new ScheduledTask(entity.getScheduler().runDelayed(plugin, st -> task.run(), (Runnable)null, delay));
        }
        return new ScheduledTask(Bukkit.getScheduler().runTaskLater(plugin, task, delay));
    }
    
    public static ScheduledTask runTaskTimer(final Plugin plugin, final Runnable task, final long delay, final long period, final Entity entity) {
        if (Scheduler.FOLIA) {
            return new ScheduledTask(entity.getScheduler().runAtFixedRate(plugin, st -> task.run(), (Runnable)null, Math.max(1L, delay), period));
        }
        return new ScheduledTask(Bukkit.getScheduler().runTaskTimer(plugin, task, delay, period));
    }
    
    public static ScheduledTask runTask(final Plugin plugin, final Runnable task, final Location location) {
        if (Scheduler.FOLIA) {
            return new ScheduledTask(Bukkit.getRegionScheduler().run(plugin, location, st -> task.run()));
        }
        return new ScheduledTask(Bukkit.getScheduler().runTask(plugin, task));
    }
    
    public static ScheduledTask runTaskLater(final Plugin plugin, final Runnable task, final long delay, final Location location) {
        if (Scheduler.FOLIA) {
            return new ScheduledTask(Bukkit.getRegionScheduler().runDelayed(plugin, location, st -> task.run(), delay));
        }
        return new ScheduledTask(Bukkit.getScheduler().runTaskLater(plugin, task, delay));
    }
    
    public static ScheduledTask runTaskTimer(final Plugin plugin, final Runnable task, final long delay, final long period, final Location location) {
        if (Scheduler.FOLIA) {
            return new ScheduledTask(Bukkit.getRegionScheduler().runAtFixedRate(plugin, location, st -> task.run(), Math.max(1L, delay), period));
        }
        return new ScheduledTask(Bukkit.getScheduler().runTaskTimer(plugin, task, delay, period));
    }
    
    public static ScheduledTask runTask(final Plugin plugin, final Runnable task) {
        if (Scheduler.FOLIA) {
            return new ScheduledTask(Bukkit.getGlobalRegionScheduler().run(plugin, st -> task.run()));
        }
        return new ScheduledTask(Bukkit.getScheduler().runTask(plugin, task));
    }
    
    public static ScheduledTask runTaskLater(final Plugin plugin, final Runnable task, final long delay) {
        if (Scheduler.FOLIA) {
            return new ScheduledTask(Bukkit.getGlobalRegionScheduler().runDelayed(plugin, st -> task.run(), delay));
        }
        return new ScheduledTask(Bukkit.getScheduler().runTaskLater(plugin, task, delay));
    }
    
    public static ScheduledTask runTaskTimer(final Plugin plugin, final Runnable task, final long delay, final long period) {
        if (Scheduler.FOLIA) {
            return new ScheduledTask(Bukkit.getGlobalRegionScheduler().runAtFixedRate(plugin, st -> task.run(), Math.max(1L, delay), period));
        }
        return new ScheduledTask(Bukkit.getScheduler().runTaskTimer(plugin, task, delay, period));
    }
    
    public static ScheduledTask runTaskAsynchronously(final Plugin plugin, final Runnable task) {
        if (Scheduler.FOLIA) {
            return new ScheduledTask(Bukkit.getAsyncScheduler().runNow(plugin, st -> task.run()));
        }
        return new ScheduledTask(Bukkit.getScheduler().runTaskAsynchronously(plugin, task));
    }
    
    public static ScheduledTask runTaskLaterAsynchronously(final Plugin plugin, final Runnable task, final long delay) {
        if (Scheduler.FOLIA) {
            return new ScheduledTask(Bukkit.getAsyncScheduler().runDelayed(plugin, st -> task.run(), delay * 50L, TimeUnit.MILLISECONDS));
        }
        return new ScheduledTask(Bukkit.getScheduler().runTaskLaterAsynchronously(plugin, task, delay));
    }
    
    public static ScheduledTask runTaskTimerAsynchronously(final Plugin plugin, final Runnable task, final long delay, final long period) {
        if (Scheduler.FOLIA) {
            return new ScheduledTask(Bukkit.getAsyncScheduler().runAtFixedRate(plugin, st -> task.run(), Math.max(1L, delay * 50L), period * 50L, TimeUnit.MILLISECONDS));
        }
        return new ScheduledTask(Bukkit.getScheduler().runTaskTimerAsynchronously(plugin, task, delay, period));
    }
    
    static {
        boolean folia;
        try {
            Class.forName("io.papermc.paper.threadedregions.scheduler.AsyncScheduler");
            folia = true;
        }
        catch (final ClassNotFoundException e) {
            folia = false;
        }
        FOLIA = folia;
    }
    
    public static class ScheduledTask
    {
        private final Object task;
        
        public ScheduledTask(final Object task) {
            this.task = task;
        }
        
        public boolean isCancelled() {
            if (Scheduler.FOLIA) {
                return ((io.papermc.paper.threadedregions.scheduler.ScheduledTask)this.task).isCancelled();
            }
            return ((BukkitTask)this.task).isCancelled();
        }
        
        public void cancel() {
            if (Scheduler.FOLIA) {
                ((io.papermc.paper.threadedregions.scheduler.ScheduledTask)this.task).cancel();
            }
            else {
                ((BukkitTask)this.task).cancel();
            }
        }
        
        public Plugin getOwner() {
            if (Scheduler.FOLIA) {
                return ((io.papermc.paper.threadedregions.scheduler.ScheduledTask)this.task).getOwningPlugin();
            }
            return ((BukkitTask)this.task).getOwner();
        }
    }
}

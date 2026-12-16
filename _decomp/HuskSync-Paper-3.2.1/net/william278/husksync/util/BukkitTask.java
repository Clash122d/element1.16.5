// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync.util;

import net.william278.husksync.libraries.paperlib.scheduling.AsynchronousScheduler;
import java.time.temporal.TemporalUnit;
import java.time.Duration;
import java.time.temporal.ChronoUnit;
import net.william278.husksync.libraries.paperlib.scheduling.RegionalScheduler;
import net.william278.husksync.libraries.annotations.NotNull;
import net.william278.husksync.HuskSync;
import net.william278.husksync.libraries.paperlib.scheduling.ScheduledTask;
import net.william278.husksync.BukkitHuskSync;

public interface BukkitTask extends Task
{
    default boolean isPluginDisabled() {
        return !((BukkitHuskSync)this.getPlugin()).isEnabled();
    }
    
    public static class Sync extends Task.Sync implements BukkitTask
    {
        private ScheduledTask task;
        
        protected Sync(@NotNull final HuskSync plugin, @NotNull final Runnable runnable, final long delayTicks) {
            super(plugin, runnable, delayTicks);
        }
        
        @Override
        public void cancel() {
            if (this.task != null && !this.cancelled) {
                this.task.cancel();
            }
            super.cancel();
        }
        
        @Override
        public void run() {
            if (this.isPluginDisabled()) {
                this.runnable.run();
                return;
            }
            if (this.cancelled) {
                return;
            }
            final RegionalScheduler scheduler = ((BukkitHuskSync)this.getPlugin()).getRegionalScheduler();
            if (this.delayTicks > 0L) {
                this.task = scheduler.runDelayed(this.runnable, this.delayTicks);
            }
            else {
                this.task = scheduler.run(this.runnable);
            }
        }
    }
    
    public static class Async extends Task.Async implements BukkitTask
    {
        private ScheduledTask task;
        
        protected Async(@NotNull final HuskSync plugin, @NotNull final Runnable runnable, final long delayTicks) {
            super(plugin, runnable, delayTicks);
        }
        
        @Override
        public void cancel() {
            if (this.task != null && !this.cancelled) {
                this.task.cancel();
            }
            super.cancel();
        }
        
        @Override
        public void run() {
            if (this.isPluginDisabled()) {
                this.runnable.run();
                return;
            }
            if (this.cancelled) {
                return;
            }
            final AsynchronousScheduler scheduler = ((BukkitHuskSync)this.getPlugin()).getAsyncScheduler();
            if (this.delayTicks > 0L) {
                this.plugin.debug("Running async task with delay of " + this.delayTicks + " ticks", new Throwable[0]);
                this.task = scheduler.runDelayed(this.runnable, Duration.of(this.delayTicks * 50L, ChronoUnit.MILLIS));
            }
            else {
                this.task = scheduler.run(this.runnable);
            }
        }
    }
    
    public static class Repeating extends Task.Repeating implements BukkitTask
    {
        private ScheduledTask task;
        
        protected Repeating(@NotNull final HuskSync plugin, @NotNull final Runnable runnable, final long repeatingTicks) {
            super(plugin, runnable, repeatingTicks);
        }
        
        @Override
        public void cancel() {
            if (this.task != null && !this.cancelled) {
                this.task.cancel();
            }
            super.cancel();
        }
        
        @Override
        public void run() {
            if (this.isPluginDisabled()) {
                return;
            }
            if (!this.cancelled) {
                final AsynchronousScheduler scheduler = ((BukkitHuskSync)this.getPlugin()).getAsyncScheduler();
                this.task = scheduler.runAtFixedRate(this.runnable, Duration.ZERO, Duration.of(this.repeatingTicks * 50L, ChronoUnit.MILLIS));
            }
        }
    }
    
    public interface Supplier extends Task.Supplier
    {
        @NotNull
        default Task.Sync getSyncTask(@NotNull final Runnable runnable, final long delayTicks) {
            return new BukkitTask.Sync(this.getPlugin(), runnable, delayTicks);
        }
        
        @NotNull
        default Task.Async getAsyncTask(@NotNull final Runnable runnable, final long delayTicks) {
            return new BukkitTask.Async(this.getPlugin(), runnable, delayTicks);
        }
        
        @NotNull
        default Task.Repeating getRepeatingTask(@NotNull final Runnable runnable, final long repeatingTicks) {
            return new BukkitTask.Repeating(this.getPlugin(), runnable, repeatingTicks);
        }
        
        default void cancelTasks() {
            ((BukkitHuskSync)this.getPlugin()).getScheduler().cancelGlobalTasks();
        }
    }
}

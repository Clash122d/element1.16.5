// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync.util;

import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;
import net.william278.husksync.libraries.annotations.NotNull;
import net.william278.husksync.HuskSync;

public interface Task extends Runnable
{
    @NotNull
    HuskSync getPlugin();
    
    public abstract static class Base implements Task
    {
        protected final HuskSync plugin;
        protected final Runnable runnable;
        protected boolean cancelled;
        
        protected Base(@NotNull final HuskSync plugin, @NotNull final Runnable runnable) {
            this.cancelled = false;
            this.plugin = plugin;
            this.runnable = runnable;
        }
        
        public void cancel() {
            this.cancelled = true;
        }
        
        @NotNull
        @Override
        public HuskSync getPlugin() {
            return this.plugin;
        }
    }
    
    public abstract static class Async extends Base
    {
        protected long delayTicks;
        
        protected Async(@NotNull final HuskSync plugin, @NotNull final Runnable runnable, final long delayTicks) {
            super(plugin, runnable);
            this.delayTicks = delayTicks;
        }
    }
    
    public abstract static class Sync extends Base
    {
        protected long delayTicks;
        
        protected Sync(@NotNull final HuskSync plugin, @NotNull final Runnable runnable, final long delayTicks) {
            super(plugin, runnable);
            this.delayTicks = delayTicks;
        }
    }
    
    public abstract static class Repeating extends Base
    {
        protected final long repeatingTicks;
        
        protected Repeating(@NotNull final HuskSync plugin, @NotNull final Runnable runnable, final long repeatingTicks) {
            super(plugin, runnable);
            this.repeatingTicks = repeatingTicks;
        }
    }
    
    public interface Supplier
    {
        @NotNull
        Sync getSyncTask(@NotNull final Runnable p0, final long p1);
        
        @NotNull
        Async getAsyncTask(@NotNull final Runnable p0, final long p1);
        
        @NotNull
        Repeating getRepeatingTask(@NotNull final Runnable p0, final long p1);
        
        @NotNull
        default Sync runSyncDelayed(@NotNull final Runnable runnable, final long delayTicks) {
            final Sync task = this.getSyncTask(runnable, delayTicks);
            task.run();
            return task;
        }
        
        default Async runAsyncDelayed(@NotNull final Runnable runnable, final long delayTicks) {
            final Async task = this.getAsyncTask(runnable, delayTicks);
            task.run();
            return task;
        }
        
        @NotNull
        default Sync runSync(@NotNull final Runnable runnable) {
            return this.runSyncDelayed(runnable, 0L);
        }
        
        @NotNull
        default Async runAsync(@NotNull final Runnable runnable) {
            final Async task = this.getAsyncTask(runnable, 0L);
            task.run();
            return task;
        }
        
        default <T> CompletableFuture<T> supplyAsync(@NotNull final java.util.function.Supplier<T> supplier) {
            final CompletableFuture<T> future = new CompletableFuture<T>();
            this.runAsync(() -> {
                try {
                    future.complete(supplier.get());
                }
                catch (final Throwable throwable) {
                    future.completeExceptionally(throwable);
                }
                return;
            });
            return future;
        }
        
        void cancelTasks();
        
        @NotNull
        HuskSync getPlugin();
    }
}

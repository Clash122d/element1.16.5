// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper;

import java.util.concurrent.ScheduledFuture;
import me.lucko.helper.internal.exception.HelperExceptions;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import me.lucko.helper.interfaces.Delegate;
import org.bukkit.scheduler.BukkitRunnable;
import me.lucko.helper.scheduler.Ticks;
import java.util.concurrent.TimeUnit;
import org.bukkit.plugin.Plugin;
import me.lucko.helper.internal.LoaderUtils;
import java.util.Objects;
import me.lucko.helper.scheduler.Task;
import java.util.function.Consumer;
import javax.annotation.Nonnull;
import me.lucko.helper.scheduler.HelperExecutors;
import me.lucko.helper.scheduler.builder.TaskBuilder;
import org.bukkit.scheduler.BukkitScheduler;
import me.lucko.helper.promise.ThreadContext;
import me.lucko.helper.scheduler.Scheduler;
import me.lucko.helper.utils.annotation.NonnullByDefault;

@NonnullByDefault
public final class Schedulers
{
    private static final Scheduler SYNC_SCHEDULER;
    private static final Scheduler ASYNC_SCHEDULER;
    
    public static Scheduler get(final ThreadContext context) {
        switch (context) {
            case SYNC: {
                return sync();
            }
            case ASYNC: {
                return async();
            }
            default: {
                throw new AssertionError();
            }
        }
    }
    
    public static Scheduler sync() {
        return Schedulers.SYNC_SCHEDULER;
    }
    
    public static Scheduler async() {
        return Schedulers.ASYNC_SCHEDULER;
    }
    
    public static BukkitScheduler bukkit() {
        return Helper.bukkitScheduler();
    }
    
    public static TaskBuilder builder() {
        return TaskBuilder.newBuilder();
    }
    
    private Schedulers() {
        throw new UnsupportedOperationException("This class cannot be instantiated");
    }
    
    static {
        SYNC_SCHEDULER = new SyncScheduler();
        ASYNC_SCHEDULER = new AsyncScheduler();
    }
    
    private static final class SyncScheduler implements Scheduler
    {
        @Override
        public void execute(final Runnable runnable) {
            HelperExecutors.sync().execute(runnable);
        }
        
        @Nonnull
        @Override
        public ThreadContext getContext() {
            return ThreadContext.SYNC;
        }
        
        @Nonnull
        @Override
        public Task runRepeating(@Nonnull final Consumer<Task> consumer, final long delayTicks, final long intervalTicks) {
            Objects.requireNonNull(consumer, "consumer");
            final HelperTask task = new HelperTask((Consumer)consumer);
            task.runTaskTimer((Plugin)LoaderUtils.getPlugin(), delayTicks, intervalTicks);
            return task;
        }
        
        @Nonnull
        @Override
        public Task runRepeating(@Nonnull final Consumer<Task> consumer, final long delay, @Nonnull final TimeUnit delayUnit, final long interval, @Nonnull final TimeUnit intervalUnit) {
            return this.runRepeating(consumer, Ticks.from(delay, delayUnit), Ticks.from(interval, intervalUnit));
        }
    }
    
    private static final class AsyncScheduler implements Scheduler
    {
        @Override
        public void execute(final Runnable runnable) {
            HelperExecutors.asyncHelper().execute(runnable);
        }
        
        @Nonnull
        @Override
        public ThreadContext getContext() {
            return ThreadContext.ASYNC;
        }
        
        @Nonnull
        @Override
        public Task runRepeating(@Nonnull final Consumer<Task> consumer, final long delayTicks, final long intervalTicks) {
            Objects.requireNonNull(consumer, "consumer");
            final HelperTask task = new HelperTask((Consumer)consumer);
            task.runTaskTimerAsynchronously((Plugin)LoaderUtils.getPlugin(), delayTicks, intervalTicks);
            return task;
        }
        
        @Nonnull
        @Override
        public Task runRepeating(@Nonnull final Consumer<Task> consumer, final long delay, @Nonnull final TimeUnit delayUnit, final long interval, @Nonnull final TimeUnit intervalUnit) {
            Objects.requireNonNull(consumer, "consumer");
            return new HelperAsyncTask((Consumer)consumer, delay, delayUnit, interval, intervalUnit);
        }
    }
    
    private static class HelperTask extends BukkitRunnable implements Task, Delegate<Consumer<Task>>
    {
        private final Consumer<Task> backingTask;
        private final AtomicInteger counter;
        private final AtomicBoolean cancelled;
        
        private HelperTask(final Consumer<Task> backingTask) {
            this.counter = new AtomicInteger(0);
            this.cancelled = new AtomicBoolean(false);
            this.backingTask = backingTask;
        }
        
        public void run() {
            if (this.cancelled.get()) {
                this.cancel();
                return;
            }
            try {
                this.backingTask.accept(this);
                this.counter.incrementAndGet();
            }
            catch (final Throwable e) {
                HelperExceptions.reportScheduler(e);
            }
            if (this.cancelled.get()) {
                this.cancel();
            }
        }
        
        public int getTimesRan() {
            return this.counter.get();
        }
        
        public boolean stop() {
            return !this.cancelled.getAndSet(true);
        }
        
        public int getBukkitId() {
            return this.getTaskId();
        }
        
        public boolean isClosed() {
            return this.cancelled.get();
        }
        
        public Consumer<Task> getDelegate() {
            return this.backingTask;
        }
    }
    
    private static class HelperAsyncTask implements Runnable, Task, Delegate<Consumer<Task>>
    {
        private final Consumer<Task> backingTask;
        private final ScheduledFuture<?> future;
        private final AtomicInteger counter;
        private final AtomicBoolean cancelled;
        
        private HelperAsyncTask(final Consumer<Task> backingTask, final long delay, final TimeUnit delayUnit, final long interval, final TimeUnit intervalUnit) {
            this.counter = new AtomicInteger(0);
            this.cancelled = new AtomicBoolean(false);
            this.backingTask = backingTask;
            this.future = HelperExecutors.asyncHelper().scheduleAtFixedRate(this, delayUnit.toNanos(delay), intervalUnit.toNanos(interval), TimeUnit.NANOSECONDS);
        }
        
        @Override
        public void run() {
            if (this.cancelled.get()) {
                return;
            }
            try {
                this.backingTask.accept(this);
                this.counter.incrementAndGet();
            }
            catch (final Throwable e) {
                HelperExceptions.reportScheduler(e);
            }
        }
        
        @Override
        public int getTimesRan() {
            return this.counter.get();
        }
        
        @Override
        public boolean stop() {
            if (!this.cancelled.getAndSet(true)) {
                this.future.cancel(false);
                return true;
            }
            return false;
        }
        
        @Override
        public int getBukkitId() {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public boolean isClosed() {
            return this.cancelled.get();
        }
        
        @Override
        public Consumer<Task> getDelegate() {
            return this.backingTask;
        }
    }
}

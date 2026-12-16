// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.scheduler.builder;

import me.lucko.helper.scheduler.Task;
import java.util.function.Consumer;
import java.util.concurrent.Callable;
import me.lucko.helper.Schedulers;
import me.lucko.helper.promise.Promise;
import java.util.function.Supplier;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nonnull;
import me.lucko.helper.promise.ThreadContext;

class TaskBuilderImpl implements TaskBuilder
{
    static final TaskBuilder INSTANCE;
    private final ThreadContextual sync;
    private final ThreadContextual async;
    
    private TaskBuilderImpl() {
        this.sync = new ThreadContextualBuilder(ThreadContext.SYNC);
        this.async = new ThreadContextualBuilder(ThreadContext.ASYNC);
    }
    
    @Nonnull
    @Override
    public ThreadContextual sync() {
        return this.sync;
    }
    
    @Nonnull
    @Override
    public ThreadContextual async() {
        return this.async;
    }
    
    static {
        INSTANCE = new TaskBuilderImpl();
    }
    
    private static final class ThreadContextualBuilder implements ThreadContextual
    {
        private final ThreadContext context;
        private final ContextualPromiseBuilder instant;
        
        ThreadContextualBuilder(final ThreadContext context) {
            this.context = context;
            this.instant = new ContextualPromiseBuilderImpl(context);
        }
        
        @Nonnull
        @Override
        public ContextualPromiseBuilder now() {
            return this.instant;
        }
        
        @Nonnull
        @Override
        public DelayedTick after(final long ticks) {
            return new DelayedTickBuilder(this.context, ticks);
        }
        
        @Nonnull
        @Override
        public DelayedTime after(final long duration, @Nonnull final TimeUnit unit) {
            return new DelayedTimeBuilder(this.context, duration, unit);
        }
        
        @Nonnull
        @Override
        public ContextualTaskBuilder afterAndEvery(final long ticks) {
            return new ContextualTaskBuilderTickImpl(this.context, ticks, ticks);
        }
        
        @Nonnull
        @Override
        public ContextualTaskBuilder afterAndEvery(final long duration, @Nonnull final TimeUnit unit) {
            return new ContextualTaskBuilderTimeImpl(this.context, duration, unit, duration, unit);
        }
        
        @Nonnull
        @Override
        public ContextualTaskBuilder every(final long ticks) {
            return new ContextualTaskBuilderTickImpl(this.context, 0L, ticks);
        }
        
        @Nonnull
        @Override
        public ContextualTaskBuilder every(final long duration, @Nonnull final TimeUnit unit) {
            return new ContextualTaskBuilderTimeImpl(this.context, 0L, TimeUnit.NANOSECONDS, duration, unit);
        }
    }
    
    private static final class DelayedTickBuilder implements DelayedTick
    {
        private final ThreadContext context;
        private final long delay;
        
        DelayedTickBuilder(final ThreadContext context, final long delay) {
            this.context = context;
            this.delay = delay;
        }
        
        @Nonnull
        @Override
        public <T> Promise<T> supply(@Nonnull final Supplier<T> supplier) {
            return Schedulers.get(this.context).supplyLater(supplier, this.delay);
        }
        
        @Nonnull
        @Override
        public <T> Promise<T> call(@Nonnull final Callable<T> callable) {
            return Schedulers.get(this.context).callLater(callable, this.delay);
        }
        
        @Nonnull
        @Override
        public Promise<Void> run(@Nonnull final Runnable runnable) {
            return Schedulers.get(this.context).runLater(runnable, this.delay);
        }
        
        @Nonnull
        @Override
        public ContextualTaskBuilder every(final long ticks) {
            return new ContextualTaskBuilderTickImpl(this.context, this.delay, ticks);
        }
    }
    
    private static final class DelayedTimeBuilder implements DelayedTime
    {
        private final ThreadContext context;
        private final long delay;
        private final TimeUnit delayUnit;
        
        DelayedTimeBuilder(final ThreadContext context, final long delay, final TimeUnit delayUnit) {
            this.context = context;
            this.delay = delay;
            this.delayUnit = delayUnit;
        }
        
        @Nonnull
        @Override
        public <T> Promise<T> supply(@Nonnull final Supplier<T> supplier) {
            return Schedulers.get(this.context).supplyLater(supplier, this.delay, this.delayUnit);
        }
        
        @Nonnull
        @Override
        public <T> Promise<T> call(@Nonnull final Callable<T> callable) {
            return Schedulers.get(this.context).callLater(callable, this.delay, this.delayUnit);
        }
        
        @Nonnull
        @Override
        public Promise<Void> run(@Nonnull final Runnable runnable) {
            return Schedulers.get(this.context).runLater(runnable, this.delay, this.delayUnit);
        }
        
        @Nonnull
        @Override
        public ContextualTaskBuilder every(final long duration, final TimeUnit unit) {
            return new ContextualTaskBuilderTimeImpl(this.context, this.delay, this.delayUnit, duration, unit);
        }
    }
    
    private static class ContextualPromiseBuilderImpl implements ContextualPromiseBuilder
    {
        private final ThreadContext context;
        
        ContextualPromiseBuilderImpl(final ThreadContext context) {
            this.context = context;
        }
        
        @Nonnull
        @Override
        public <T> Promise<T> supply(@Nonnull final Supplier<T> supplier) {
            return Schedulers.get(this.context).supply(supplier);
        }
        
        @Nonnull
        @Override
        public <T> Promise<T> call(@Nonnull final Callable<T> callable) {
            return Schedulers.get(this.context).call(callable);
        }
        
        @Nonnull
        @Override
        public Promise<Void> run(@Nonnull final Runnable runnable) {
            return Schedulers.get(this.context).run(runnable);
        }
    }
    
    private static class ContextualTaskBuilderTickImpl implements ContextualTaskBuilder
    {
        private final ThreadContext context;
        private final long delay;
        private final long interval;
        
        ContextualTaskBuilderTickImpl(final ThreadContext context, final long delay, final long interval) {
            this.context = context;
            this.delay = delay;
            this.interval = interval;
        }
        
        @Nonnull
        @Override
        public Task consume(@Nonnull final Consumer<Task> consumer) {
            return Schedulers.get(this.context).runRepeating(consumer, this.delay, this.interval);
        }
        
        @Nonnull
        @Override
        public Task run(@Nonnull final Runnable runnable) {
            return Schedulers.get(this.context).runRepeating(runnable, this.delay, this.interval);
        }
    }
    
    private static class ContextualTaskBuilderTimeImpl implements ContextualTaskBuilder
    {
        private final ThreadContext context;
        private final long delay;
        private final TimeUnit delayUnit;
        private final long interval;
        private final TimeUnit intervalUnit;
        
        ContextualTaskBuilderTimeImpl(final ThreadContext context, final long delay, final TimeUnit delayUnit, final long interval, final TimeUnit intervalUnit) {
            this.context = context;
            this.delay = delay;
            this.delayUnit = delayUnit;
            this.interval = interval;
            this.intervalUnit = intervalUnit;
        }
        
        @Nonnull
        @Override
        public Task consume(@Nonnull final Consumer<Task> consumer) {
            return Schedulers.get(this.context).runRepeating(consumer, this.delay, this.delayUnit, this.interval, this.intervalUnit);
        }
        
        @Nonnull
        @Override
        public Task run(@Nonnull final Runnable runnable) {
            return Schedulers.get(this.context).runRepeating(runnable, this.delay, this.delayUnit, this.interval, this.intervalUnit);
        }
    }
}

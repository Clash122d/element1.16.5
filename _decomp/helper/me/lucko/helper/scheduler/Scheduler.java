// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.scheduler;

import java.util.function.Consumer;
import java.util.concurrent.TimeUnit;
import me.lucko.helper.utils.Delegates;
import java.util.concurrent.Callable;
import java.util.Objects;
import me.lucko.helper.promise.Promise;
import java.util.function.Supplier;
import javax.annotation.Nonnull;
import me.lucko.helper.promise.ThreadContext;
import java.util.concurrent.Executor;

public interface Scheduler extends Executor
{
    @Nonnull
    ThreadContext getContext();
    
    @Nonnull
    default <T> Promise<T> supply(@Nonnull final Supplier<T> supplier) {
        Objects.requireNonNull(supplier, "supplier");
        return Promise.supplying(this.getContext(), supplier);
    }
    
    @Nonnull
    default <T> Promise<T> call(@Nonnull final Callable<T> callable) {
        Objects.requireNonNull(callable, "callable");
        return Promise.supplying(this.getContext(), (Supplier<T>)Delegates.callableToSupplier((Callable<U>)callable));
    }
    
    @Nonnull
    default Promise<Void> run(@Nonnull final Runnable runnable) {
        Objects.requireNonNull(runnable, "runnable");
        return Promise.supplying(this.getContext(), Delegates.runnableToSupplier(runnable));
    }
    
    @Nonnull
    default <T> Promise<T> supplyLater(@Nonnull final Supplier<T> supplier, final long delayTicks) {
        Objects.requireNonNull(supplier, "supplier");
        return Promise.supplyingDelayed(this.getContext(), supplier, delayTicks);
    }
    
    @Nonnull
    default <T> Promise<T> supplyLater(@Nonnull final Supplier<T> supplier, final long delay, @Nonnull final TimeUnit unit) {
        Objects.requireNonNull(supplier, "supplier");
        return Promise.supplyingDelayed(this.getContext(), supplier, delay, unit);
    }
    
    @Nonnull
    default <T> Promise<T> callLater(@Nonnull final Callable<T> callable, final long delayTicks) {
        Objects.requireNonNull(callable, "callable");
        return Promise.supplyingDelayed(this.getContext(), (Supplier<T>)Delegates.callableToSupplier((Callable<U>)callable), delayTicks);
    }
    
    @Nonnull
    default <T> Promise<T> callLater(@Nonnull final Callable<T> callable, final long delay, @Nonnull final TimeUnit unit) {
        Objects.requireNonNull(callable, "callable");
        return Promise.supplyingDelayed(this.getContext(), (Supplier<T>)Delegates.callableToSupplier((Callable<U>)callable), delay, unit);
    }
    
    @Nonnull
    default Promise<Void> runLater(@Nonnull final Runnable runnable, final long delayTicks) {
        Objects.requireNonNull(runnable, "runnable");
        return Promise.supplyingDelayed(this.getContext(), Delegates.runnableToSupplier(runnable), delayTicks);
    }
    
    @Nonnull
    default Promise<Void> runLater(@Nonnull final Runnable runnable, final long delay, @Nonnull final TimeUnit unit) {
        Objects.requireNonNull(runnable, "runnable");
        return Promise.supplyingDelayed(this.getContext(), Delegates.runnableToSupplier(runnable), delay, unit);
    }
    
    @Nonnull
    Task runRepeating(@Nonnull final Consumer<Task> p0, final long p1, final long p2);
    
    @Nonnull
    Task runRepeating(@Nonnull final Consumer<Task> p0, final long p1, @Nonnull final TimeUnit p2, final long p3, @Nonnull final TimeUnit p4);
    
    @Nonnull
    default Task runRepeating(@Nonnull final Runnable runnable, final long delayTicks, final long intervalTicks) {
        return this.runRepeating(Delegates.runnableToConsumer(runnable), delayTicks, intervalTicks);
    }
    
    @Nonnull
    default Task runRepeating(@Nonnull final Runnable runnable, final long delay, @Nonnull final TimeUnit delayUnit, final long interval, @Nonnull final TimeUnit intervalUnit) {
        return this.runRepeating(Delegates.runnableToConsumer(runnable), delay, delayUnit, interval, intervalUnit);
    }
}

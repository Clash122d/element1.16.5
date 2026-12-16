// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.promise;

import java.util.concurrent.CompletableFuture;
import me.lucko.helper.utils.Delegates;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.function.Supplier;
import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import me.lucko.helper.terminable.Terminable;
import java.util.concurrent.Future;

public interface Promise<V> extends Future<V>, Terminable
{
    @Nonnull
    default <U> Promise<U> empty() {
        return (Promise<U>)HelperPromise.empty();
    }
    
    @Nonnull
    default Promise<Void> start() {
        return (Promise<Void>)HelperPromise.completed((Object)null);
    }
    
    @Nonnull
    default <U> Promise<U> completed(@Nullable final U value) {
        return HelperPromise.completed(value);
    }
    
    @Nonnull
    default <U> Promise<U> exceptionally(@Nonnull final Throwable exception) {
        return (Promise<U>)HelperPromise.exceptionally(exception);
    }
    
    @Nonnull
    default <U> Promise<U> wrapFuture(@Nonnull final Future<U> future) {
        return HelperPromise.wrapFuture(future);
    }
    
    @Nonnull
    default <U> Promise<U> supplying(@Nonnull final ThreadContext context, @Nonnull final Supplier<U> supplier) {
        final Promise<U> p = empty();
        return p.supply(context, supplier);
    }
    
    @Nonnull
    default <U> Promise<U> supplyingSync(@Nonnull final Supplier<U> supplier) {
        final Promise<U> p = empty();
        return p.supplySync(supplier);
    }
    
    @Nonnull
    default <U> Promise<U> supplyingAsync(@Nonnull final Supplier<U> supplier) {
        final Promise<U> p = empty();
        return p.supplyAsync(supplier);
    }
    
    @Nonnull
    default <U> Promise<U> supplyingDelayed(@Nonnull final ThreadContext context, @Nonnull final Supplier<U> supplier, final long delayTicks) {
        final Promise<U> p = empty();
        return p.supplyDelayed(context, supplier, delayTicks);
    }
    
    @Nonnull
    default <U> Promise<U> supplyingDelayed(@Nonnull final ThreadContext context, @Nonnull final Supplier<U> supplier, final long delay, @Nonnull final TimeUnit unit) {
        final Promise<U> p = empty();
        return p.supplyDelayed(context, supplier, delay, unit);
    }
    
    @Nonnull
    default <U> Promise<U> supplyingDelayedSync(@Nonnull final Supplier<U> supplier, final long delayTicks) {
        final Promise<U> p = empty();
        return p.supplyDelayedSync(supplier, delayTicks);
    }
    
    @Nonnull
    default <U> Promise<U> supplyingDelayedSync(@Nonnull final Supplier<U> supplier, final long delay, @Nonnull final TimeUnit unit) {
        final Promise<U> p = empty();
        return p.supplyDelayedSync(supplier, delay, unit);
    }
    
    @Nonnull
    default <U> Promise<U> supplyingDelayedAsync(@Nonnull final Supplier<U> supplier, final long delayTicks) {
        final Promise<U> p = empty();
        return p.supplyDelayedAsync(supplier, delayTicks);
    }
    
    @Nonnull
    default <U> Promise<U> supplyingDelayedAsync(@Nonnull final Supplier<U> supplier, final long delay, @Nonnull final TimeUnit unit) {
        final Promise<U> p = empty();
        return p.supplyDelayedAsync(supplier, delay, unit);
    }
    
    @Nonnull
    default <U> Promise<U> supplyingExceptionally(@Nonnull final ThreadContext context, @Nonnull final Callable<U> callable) {
        final Promise<U> p = empty();
        return p.supplyExceptionally(context, callable);
    }
    
    @Nonnull
    default <U> Promise<U> supplyingExceptionallySync(@Nonnull final Callable<U> callable) {
        final Promise<U> p = empty();
        return p.supplyExceptionallySync(callable);
    }
    
    @Nonnull
    default <U> Promise<U> supplyingExceptionallyAsync(@Nonnull final Callable<U> callable) {
        final Promise<U> p = empty();
        return p.supplyExceptionallyAsync(callable);
    }
    
    @Nonnull
    default <U> Promise<U> supplyingExceptionallyDelayed(@Nonnull final ThreadContext context, @Nonnull final Callable<U> callable, final long delayTicks) {
        final Promise<U> p = empty();
        return p.supplyExceptionallyDelayed(context, callable, delayTicks);
    }
    
    @Nonnull
    default <U> Promise<U> supplyingExceptionallyDelayed(@Nonnull final ThreadContext context, @Nonnull final Callable<U> callable, final long delay, @Nonnull final TimeUnit unit) {
        final Promise<U> p = empty();
        return p.supplyExceptionallyDelayed(context, callable, delay, unit);
    }
    
    @Nonnull
    default <U> Promise<U> supplyingExceptionallyDelayedSync(@Nonnull final Callable<U> callable, final long delayTicks) {
        final Promise<U> p = empty();
        return p.supplyExceptionallyDelayedSync(callable, delayTicks);
    }
    
    @Nonnull
    default <U> Promise<U> supplyingExceptionallyDelayedSync(@Nonnull final Callable<U> callable, final long delay, @Nonnull final TimeUnit unit) {
        final Promise<U> p = empty();
        return p.supplyExceptionallyDelayedSync(callable, delay, unit);
    }
    
    @Nonnull
    default <U> Promise<U> supplyingExceptionallyDelayedAsync(@Nonnull final Callable<U> callable, final long delayTicks) {
        final Promise<U> p = empty();
        return p.supplyExceptionallyDelayedAsync(callable, delayTicks);
    }
    
    @Nonnull
    default <U> Promise<U> supplyingExceptionallyDelayedAsync(@Nonnull final Callable<U> callable, final long delay, @Nonnull final TimeUnit unit) {
        final Promise<U> p = empty();
        return p.supplyExceptionallyDelayedAsync(callable, delay, unit);
    }
    
    default boolean cancel() {
        return this.cancel(true);
    }
    
    V join();
    
    V getNow(final V p0);
    
    @Nonnull
    Promise<V> supply(@Nullable final V p0);
    
    @Nonnull
    Promise<V> supplyException(@Nonnull final Throwable p0);
    
    @Nonnull
    default Promise<V> supply(@Nonnull final ThreadContext context, @Nonnull final Supplier<V> supplier) {
        switch (context) {
            case SYNC: {
                return this.supplySync(supplier);
            }
            case ASYNC: {
                return this.supplyAsync(supplier);
            }
            default: {
                throw new AssertionError();
            }
        }
    }
    
    @Nonnull
    Promise<V> supplySync(@Nonnull final Supplier<V> p0);
    
    @Nonnull
    Promise<V> supplyAsync(@Nonnull final Supplier<V> p0);
    
    @Nonnull
    default Promise<V> supplyDelayed(@Nonnull final ThreadContext context, @Nonnull final Supplier<V> supplier, final long delayTicks) {
        switch (context) {
            case SYNC: {
                return this.supplyDelayedSync(supplier, delayTicks);
            }
            case ASYNC: {
                return this.supplyDelayedAsync(supplier, delayTicks);
            }
            default: {
                throw new AssertionError();
            }
        }
    }
    
    @Nonnull
    default Promise<V> supplyDelayed(@Nonnull final ThreadContext context, @Nonnull final Supplier<V> supplier, final long delay, @Nonnull final TimeUnit unit) {
        switch (context) {
            case SYNC: {
                return this.supplyDelayedSync(supplier, delay, unit);
            }
            case ASYNC: {
                return this.supplyDelayedAsync(supplier, delay, unit);
            }
            default: {
                throw new AssertionError();
            }
        }
    }
    
    @Nonnull
    Promise<V> supplyDelayedSync(@Nonnull final Supplier<V> p0, final long p1);
    
    @Nonnull
    Promise<V> supplyDelayedSync(@Nonnull final Supplier<V> p0, final long p1, @Nonnull final TimeUnit p2);
    
    @Nonnull
    Promise<V> supplyDelayedAsync(@Nonnull final Supplier<V> p0, final long p1);
    
    @Nonnull
    Promise<V> supplyDelayedAsync(@Nonnull final Supplier<V> p0, final long p1, @Nonnull final TimeUnit p2);
    
    @Nonnull
    default Promise<V> supplyExceptionally(@Nonnull final ThreadContext context, @Nonnull final Callable<V> callable) {
        switch (context) {
            case SYNC: {
                return this.supplyExceptionallySync(callable);
            }
            case ASYNC: {
                return this.supplyExceptionallyAsync(callable);
            }
            default: {
                throw new AssertionError();
            }
        }
    }
    
    @Nonnull
    Promise<V> supplyExceptionallySync(@Nonnull final Callable<V> p0);
    
    @Nonnull
    Promise<V> supplyExceptionallyAsync(@Nonnull final Callable<V> p0);
    
    @Nonnull
    default Promise<V> supplyExceptionallyDelayed(@Nonnull final ThreadContext context, @Nonnull final Callable<V> callable, final long delayTicks) {
        switch (context) {
            case SYNC: {
                return this.supplyExceptionallyDelayedSync(callable, delayTicks);
            }
            case ASYNC: {
                return this.supplyExceptionallyDelayedAsync(callable, delayTicks);
            }
            default: {
                throw new AssertionError();
            }
        }
    }
    
    @Nonnull
    default Promise<V> supplyExceptionallyDelayed(@Nonnull final ThreadContext context, @Nonnull final Callable<V> callable, final long delay, @Nonnull final TimeUnit unit) {
        switch (context) {
            case SYNC: {
                return this.supplyExceptionallyDelayedSync(callable, delay, unit);
            }
            case ASYNC: {
                return this.supplyExceptionallyDelayedAsync(callable, delay, unit);
            }
            default: {
                throw new AssertionError();
            }
        }
    }
    
    @Nonnull
    Promise<V> supplyExceptionallyDelayedSync(@Nonnull final Callable<V> p0, final long p1);
    
    @Nonnull
    Promise<V> supplyExceptionallyDelayedSync(@Nonnull final Callable<V> p0, final long p1, @Nonnull final TimeUnit p2);
    
    @Nonnull
    Promise<V> supplyExceptionallyDelayedAsync(@Nonnull final Callable<V> p0, final long p1);
    
    @Nonnull
    Promise<V> supplyExceptionallyDelayedAsync(@Nonnull final Callable<V> p0, final long p1, @Nonnull final TimeUnit p2);
    
    @Nonnull
    default <U> Promise<U> thenApply(@Nonnull final ThreadContext context, @Nonnull final Function<? super V, ? extends U> fn) {
        switch (context) {
            case SYNC: {
                return this.thenApplySync(fn);
            }
            case ASYNC: {
                return this.thenApplyAsync(fn);
            }
            default: {
                throw new AssertionError();
            }
        }
    }
    
    @Nonnull
     <U> Promise<U> thenApplySync(@Nonnull final Function<? super V, ? extends U> p0);
    
    @Nonnull
     <U> Promise<U> thenApplyAsync(@Nonnull final Function<? super V, ? extends U> p0);
    
    @Nonnull
    default <U> Promise<U> thenApplyDelayed(@Nonnull final ThreadContext context, @Nonnull final Function<? super V, ? extends U> fn, final long delayTicks) {
        switch (context) {
            case SYNC: {
                return this.thenApplyDelayedSync(fn, delayTicks);
            }
            case ASYNC: {
                return this.thenApplyDelayedAsync(fn, delayTicks);
            }
            default: {
                throw new AssertionError();
            }
        }
    }
    
    @Nonnull
    default <U> Promise<U> thenApplyDelayed(@Nonnull final ThreadContext context, @Nonnull final Function<? super V, ? extends U> fn, final long delay, @Nonnull final TimeUnit unit) {
        switch (context) {
            case SYNC: {
                return this.thenApplyDelayedSync(fn, delay, unit);
            }
            case ASYNC: {
                return this.thenApplyDelayedAsync(fn, delay, unit);
            }
            default: {
                throw new AssertionError();
            }
        }
    }
    
    @Nonnull
     <U> Promise<U> thenApplyDelayedSync(@Nonnull final Function<? super V, ? extends U> p0, final long p1);
    
    @Nonnull
     <U> Promise<U> thenApplyDelayedSync(@Nonnull final Function<? super V, ? extends U> p0, final long p1, @Nonnull final TimeUnit p2);
    
    @Nonnull
     <U> Promise<U> thenApplyDelayedAsync(@Nonnull final Function<? super V, ? extends U> p0, final long p1);
    
    @Nonnull
     <U> Promise<U> thenApplyDelayedAsync(@Nonnull final Function<? super V, ? extends U> p0, final long p1, @Nonnull final TimeUnit p2);
    
    @Nonnull
    default Promise<Void> thenAccept(@Nonnull final ThreadContext context, @Nonnull final Consumer<? super V> action) {
        switch (context) {
            case SYNC: {
                return this.thenAcceptSync(action);
            }
            case ASYNC: {
                return this.thenAcceptAsync(action);
            }
            default: {
                throw new AssertionError();
            }
        }
    }
    
    @Nonnull
    default Promise<Void> thenAcceptSync(@Nonnull final Consumer<? super V> action) {
        return this.thenApplySync(Delegates.consumerToFunction(action));
    }
    
    @Nonnull
    default Promise<Void> thenAcceptAsync(@Nonnull final Consumer<? super V> action) {
        return this.thenApplyAsync(Delegates.consumerToFunction(action));
    }
    
    @Nonnull
    default Promise<Void> thenAcceptDelayed(@Nonnull final ThreadContext context, @Nonnull final Consumer<? super V> action, final long delayTicks) {
        switch (context) {
            case SYNC: {
                return this.thenAcceptDelayedSync(action, delayTicks);
            }
            case ASYNC: {
                return this.thenAcceptDelayedAsync(action, delayTicks);
            }
            default: {
                throw new AssertionError();
            }
        }
    }
    
    @Nonnull
    default Promise<Void> thenAcceptDelayed(@Nonnull final ThreadContext context, @Nonnull final Consumer<? super V> action, final long delay, @Nonnull final TimeUnit unit) {
        switch (context) {
            case SYNC: {
                return this.thenAcceptDelayedSync(action, delay, unit);
            }
            case ASYNC: {
                return this.thenAcceptDelayedAsync(action, delay, unit);
            }
            default: {
                throw new AssertionError();
            }
        }
    }
    
    @Nonnull
    default Promise<Void> thenAcceptDelayedSync(@Nonnull final Consumer<? super V> action, final long delayTicks) {
        return this.thenApplyDelayedSync(Delegates.consumerToFunction(action), delayTicks);
    }
    
    @Nonnull
    default Promise<Void> thenAcceptDelayedSync(@Nonnull final Consumer<? super V> action, final long delay, @Nonnull final TimeUnit unit) {
        return this.thenApplyDelayedSync(Delegates.consumerToFunction(action), delay, unit);
    }
    
    @Nonnull
    default Promise<Void> thenAcceptDelayedAsync(@Nonnull final Consumer<? super V> action, final long delayTicks) {
        return this.thenApplyDelayedAsync(Delegates.consumerToFunction(action), delayTicks);
    }
    
    @Nonnull
    default Promise<Void> thenAcceptDelayedAsync(@Nonnull final Consumer<? super V> action, final long delay, @Nonnull final TimeUnit unit) {
        return this.thenApplyDelayedAsync(Delegates.consumerToFunction(action), delay, unit);
    }
    
    @Nonnull
    default Promise<Void> thenRun(@Nonnull final ThreadContext context, @Nonnull final Runnable action) {
        switch (context) {
            case SYNC: {
                return this.thenRunSync(action);
            }
            case ASYNC: {
                return this.thenRunAsync(action);
            }
            default: {
                throw new AssertionError();
            }
        }
    }
    
    @Nonnull
    default Promise<Void> thenRunSync(@Nonnull final Runnable action) {
        return this.thenApplySync(Delegates.runnableToFunction(action));
    }
    
    @Nonnull
    default Promise<Void> thenRunAsync(@Nonnull final Runnable action) {
        return this.thenApplyAsync(Delegates.runnableToFunction(action));
    }
    
    @Nonnull
    default Promise<Void> thenRunDelayed(@Nonnull final ThreadContext context, @Nonnull final Runnable action, final long delayTicks) {
        switch (context) {
            case SYNC: {
                return this.thenRunDelayedSync(action, delayTicks);
            }
            case ASYNC: {
                return this.thenRunDelayedAsync(action, delayTicks);
            }
            default: {
                throw new AssertionError();
            }
        }
    }
    
    @Nonnull
    default Promise<Void> thenRunDelayed(@Nonnull final ThreadContext context, @Nonnull final Runnable action, final long delay, @Nonnull final TimeUnit unit) {
        switch (context) {
            case SYNC: {
                return this.thenRunDelayedSync(action, delay, unit);
            }
            case ASYNC: {
                return this.thenRunDelayedAsync(action, delay, unit);
            }
            default: {
                throw new AssertionError();
            }
        }
    }
    
    @Nonnull
    default Promise<Void> thenRunDelayedSync(@Nonnull final Runnable action, final long delayTicks) {
        return this.thenApplyDelayedSync(Delegates.runnableToFunction(action), delayTicks);
    }
    
    @Nonnull
    default Promise<Void> thenRunDelayedSync(@Nonnull final Runnable action, final long delay, @Nonnull final TimeUnit unit) {
        return this.thenApplyDelayedSync(Delegates.runnableToFunction(action), delay, unit);
    }
    
    @Nonnull
    default Promise<Void> thenRunDelayedAsync(@Nonnull final Runnable action, final long delayTicks) {
        return this.thenApplyDelayedAsync(Delegates.runnableToFunction(action), delayTicks);
    }
    
    @Nonnull
    default Promise<Void> thenRunDelayedAsync(@Nonnull final Runnable action, final long delay, @Nonnull final TimeUnit unit) {
        return this.thenApplyDelayedAsync(Delegates.runnableToFunction(action), delay, unit);
    }
    
    @Nonnull
    default <U> Promise<U> thenCompose(@Nonnull final ThreadContext context, @Nonnull final Function<? super V, ? extends Promise<U>> fn) {
        switch (context) {
            case SYNC: {
                return this.thenComposeSync(fn);
            }
            case ASYNC: {
                return this.thenComposeAsync(fn);
            }
            default: {
                throw new AssertionError();
            }
        }
    }
    
    @Nonnull
     <U> Promise<U> thenComposeSync(@Nonnull final Function<? super V, ? extends Promise<U>> p0);
    
    @Nonnull
     <U> Promise<U> thenComposeAsync(@Nonnull final Function<? super V, ? extends Promise<U>> p0);
    
    @Nonnull
    default <U> Promise<U> thenComposeDelayedSync(@Nonnull final ThreadContext context, @Nonnull final Function<? super V, ? extends Promise<U>> fn, final long delayTicks) {
        switch (context) {
            case SYNC: {
                return this.thenComposeDelayedSync(fn, delayTicks);
            }
            case ASYNC: {
                return this.thenComposeDelayedAsync(fn, delayTicks);
            }
            default: {
                throw new AssertionError();
            }
        }
    }
    
    @Nonnull
    default <U> Promise<U> thenComposeDelayedSync(@Nonnull final ThreadContext context, @Nonnull final Function<? super V, ? extends Promise<U>> fn, final long delay, @Nonnull final TimeUnit unit) {
        switch (context) {
            case SYNC: {
                return this.thenComposeDelayedSync(fn, delay, unit);
            }
            case ASYNC: {
                return this.thenComposeDelayedAsync(fn, delay, unit);
            }
            default: {
                throw new AssertionError();
            }
        }
    }
    
    @Nonnull
     <U> Promise<U> thenComposeDelayedSync(@Nonnull final Function<? super V, ? extends Promise<U>> p0, final long p1);
    
    @Nonnull
     <U> Promise<U> thenComposeDelayedSync(@Nonnull final Function<? super V, ? extends Promise<U>> p0, final long p1, @Nonnull final TimeUnit p2);
    
    @Nonnull
     <U> Promise<U> thenComposeDelayedAsync(@Nonnull final Function<? super V, ? extends Promise<U>> p0, final long p1);
    
    @Nonnull
     <U> Promise<U> thenComposeDelayedAsync(@Nonnull final Function<? super V, ? extends Promise<U>> p0, final long p1, @Nonnull final TimeUnit p2);
    
    @Nonnull
    default Promise<V> exceptionally(@Nonnull final ThreadContext context, @Nonnull final Function<Throwable, ? extends V> fn) {
        switch (context) {
            case SYNC: {
                return this.exceptionallySync(fn);
            }
            case ASYNC: {
                return this.exceptionallyAsync(fn);
            }
            default: {
                throw new AssertionError();
            }
        }
    }
    
    @Nonnull
    Promise<V> exceptionallySync(@Nonnull final Function<Throwable, ? extends V> p0);
    
    @Nonnull
    Promise<V> exceptionallyAsync(@Nonnull final Function<Throwable, ? extends V> p0);
    
    @Nonnull
    default Promise<V> exceptionallyDelayed(@Nonnull final ThreadContext context, @Nonnull final Function<Throwable, ? extends V> fn, final long delayTicks) {
        switch (context) {
            case SYNC: {
                return this.exceptionallyDelayedSync(fn, delayTicks);
            }
            case ASYNC: {
                return this.exceptionallyDelayedAsync(fn, delayTicks);
            }
            default: {
                throw new AssertionError();
            }
        }
    }
    
    @Nonnull
    default Promise<V> exceptionallyDelayed(@Nonnull final ThreadContext context, @Nonnull final Function<Throwable, ? extends V> fn, final long delay, @Nonnull final TimeUnit unit) {
        switch (context) {
            case SYNC: {
                return this.exceptionallyDelayedSync(fn, delay, unit);
            }
            case ASYNC: {
                return this.exceptionallyDelayedAsync(fn, delay, unit);
            }
            default: {
                throw new AssertionError();
            }
        }
    }
    
    @Nonnull
    Promise<V> exceptionallyDelayedSync(@Nonnull final Function<Throwable, ? extends V> p0, final long p1);
    
    @Nonnull
    Promise<V> exceptionallyDelayedSync(@Nonnull final Function<Throwable, ? extends V> p0, final long p1, @Nonnull final TimeUnit p2);
    
    @Nonnull
    Promise<V> exceptionallyDelayedAsync(@Nonnull final Function<Throwable, ? extends V> p0, final long p1);
    
    @Nonnull
    Promise<V> exceptionallyDelayedAsync(@Nonnull final Function<Throwable, ? extends V> p0, final long p1, @Nonnull final TimeUnit p2);
    
    CompletableFuture<V> toCompletableFuture();
}

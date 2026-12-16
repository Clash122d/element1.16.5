// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.promise;

import me.lucko.helper.interfaces.Delegate;
import java.util.concurrent.Callable;
import java.util.function.Supplier;
import java.util.concurrent.TimeoutException;
import me.lucko.helper.scheduler.Ticks;
import java.util.concurrent.TimeUnit;
import org.bukkit.plugin.Plugin;
import me.lucko.helper.internal.LoaderUtils;
import org.bukkit.Bukkit;
import me.lucko.helper.scheduler.HelperExecutors;
import me.lucko.helper.internal.exception.HelperExceptions;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.CompletionStage;
import java.util.function.Function;
import java.util.concurrent.Future;
import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicBoolean;

final class HelperPromise<V> implements Promise<V>
{
    private final AtomicBoolean supplied;
    private final AtomicBoolean cancelled;
    @Nonnull
    private final CompletableFuture<V> fut;
    
    @Nonnull
    static <U> HelperPromise<U> empty() {
        return new HelperPromise<U>();
    }
    
    @Nonnull
    static <U> HelperPromise<U> completed(@Nullable final U value) {
        return new HelperPromise<U>(value);
    }
    
    @Nonnull
    static <U> HelperPromise<U> exceptionally(@Nonnull final Throwable t) {
        return new HelperPromise<U>(t);
    }
    
    @Nonnull
    static <U> Promise<U> wrapFuture(@Nonnull final Future<U> future) {
        if (future instanceof CompletableFuture) {
            return new HelperPromise<U>(((CompletableFuture)future).thenApply((Function<? super Object, ? extends U>)Function.identity()));
        }
        if (future instanceof CompletionStage) {
            final CompletionStage<U> fut = (CompletionStage)future;
            return new HelperPromise<U>(fut.toCompletableFuture().thenApply((Function<? super U, ? extends U>)Function.identity()));
        }
        if (future instanceof ListenableFuture) {
            final ListenableFuture<U> fut2 = (ListenableFuture<U>)future;
            final HelperPromise<U> promise = empty();
            promise.supplied.set(true);
            Futures.addCallback((ListenableFuture)fut2, (FutureCallback)new FutureCallback<U>() {
                public void onSuccess(@Nullable final U result) {
                    HelperPromise.this.complete(result);
                }
                
                public void onFailure(@Nonnull final Throwable t) {
                    HelperPromise.this.completeExceptionally(t);
                }
            });
            return promise;
        }
        if (future.isDone()) {
            try {
                return completed(future.get());
            }
            catch (final ExecutionException e) {
                return (Promise<U>)exceptionally((Throwable)e);
            }
            catch (final InterruptedException e2) {
                throw new RuntimeException(e2);
            }
        }
        Objects.requireNonNull(future);
        return Promise.supplyingExceptionallyAsync(future::get);
    }
    
    private HelperPromise() {
        this.supplied = new AtomicBoolean(false);
        this.cancelled = new AtomicBoolean(false);
        this.fut = new CompletableFuture<V>();
    }
    
    private HelperPromise(@Nullable final V v) {
        this.supplied = new AtomicBoolean(false);
        this.cancelled = new AtomicBoolean(false);
        this.fut = CompletableFuture.completedFuture(v);
        this.supplied.set(true);
    }
    
    private HelperPromise(@Nonnull final Throwable t) {
        this.supplied = new AtomicBoolean(false);
        this.cancelled = new AtomicBoolean(false);
        (this.fut = new CompletableFuture<V>()).completeExceptionally(t);
        this.supplied.set(true);
    }
    
    private HelperPromise(@Nonnull final CompletableFuture<V> fut) {
        this.supplied = new AtomicBoolean(false);
        this.cancelled = new AtomicBoolean(false);
        this.fut = Objects.requireNonNull(fut, "future");
        this.supplied.set(true);
        this.cancelled.set(fut.isCancelled());
    }
    
    private void executeSync(@Nonnull final Runnable runnable) {
        if (ThreadContext.forCurrentThread() == ThreadContext.SYNC) {
            HelperExceptions.wrapSchedulerTask(runnable).run();
        }
        else {
            HelperExecutors.sync().execute(runnable);
        }
    }
    
    private void executeAsync(@Nonnull final Runnable runnable) {
        HelperExecutors.asyncHelper().execute(runnable);
    }
    
    private void executeDelayedSync(@Nonnull final Runnable runnable, final long delayTicks) {
        if (delayTicks <= 0L) {
            this.executeSync(runnable);
        }
        else {
            Bukkit.getScheduler().runTaskLater((Plugin)LoaderUtils.getPlugin(), HelperExceptions.wrapSchedulerTask(runnable), delayTicks);
        }
    }
    
    private void executeDelayedAsync(@Nonnull final Runnable runnable, final long delayTicks) {
        if (delayTicks <= 0L) {
            this.executeAsync(runnable);
        }
        else {
            Bukkit.getScheduler().runTaskLaterAsynchronously((Plugin)LoaderUtils.getPlugin(), HelperExceptions.wrapSchedulerTask(runnable), delayTicks);
        }
    }
    
    private void executeDelayedSync(@Nonnull final Runnable runnable, final long delay, final TimeUnit unit) {
        if (delay <= 0L) {
            this.executeSync(runnable);
        }
        else {
            Bukkit.getScheduler().runTaskLater((Plugin)LoaderUtils.getPlugin(), HelperExceptions.wrapSchedulerTask(runnable), Ticks.from(delay, unit));
        }
    }
    
    private void executeDelayedAsync(@Nonnull final Runnable runnable, final long delay, final TimeUnit unit) {
        if (delay <= 0L) {
            this.executeAsync(runnable);
        }
        else {
            HelperExecutors.asyncHelper().schedule(HelperExceptions.wrapSchedulerTask(runnable), delay, unit);
        }
    }
    
    private boolean complete(final V value) {
        return !this.cancelled.get() && this.fut.complete(value);
    }
    
    private boolean completeExceptionally(@Nonnull final Throwable t) {
        return !this.cancelled.get() && this.fut.completeExceptionally(t);
    }
    
    private void markAsSupplied() {
        if (!this.supplied.compareAndSet(false, true)) {
            throw new IllegalStateException("Promise is already being supplied.");
        }
    }
    
    @Override
    public boolean cancel(final boolean mayInterruptIfRunning) {
        this.cancelled.set(true);
        return this.fut.cancel(mayInterruptIfRunning);
    }
    
    @Override
    public boolean isCancelled() {
        return this.fut.isCancelled();
    }
    
    @Override
    public boolean isDone() {
        return this.fut.isDone();
    }
    
    @Override
    public V get() throws InterruptedException, ExecutionException {
        return this.fut.get();
    }
    
    @Override
    public V get(final long timeout, @Nonnull final TimeUnit unit) throws InterruptedException, ExecutionException, TimeoutException {
        return this.fut.get(timeout, unit);
    }
    
    @Override
    public V join() {
        return this.fut.join();
    }
    
    @Override
    public V getNow(final V valueIfAbsent) {
        return this.fut.getNow(valueIfAbsent);
    }
    
    @Override
    public CompletableFuture<V> toCompletableFuture() {
        return this.fut.thenApply((Function<? super V, ? extends V>)Function.identity());
    }
    
    @Override
    public void close() {
        this.cancel();
    }
    
    @Override
    public boolean isClosed() {
        return this.isCancelled();
    }
    
    @Nonnull
    @Override
    public Promise<V> supply(@Nullable final V value) {
        this.markAsSupplied();
        this.complete(value);
        return this;
    }
    
    @Nonnull
    @Override
    public Promise<V> supplyException(@Nonnull final Throwable exception) {
        this.markAsSupplied();
        this.completeExceptionally(exception);
        return this;
    }
    
    @Nonnull
    @Override
    public Promise<V> supplySync(@Nonnull final Supplier<V> supplier) {
        this.markAsSupplied();
        this.executeSync(new SupplyRunnable((Supplier)supplier));
        return this;
    }
    
    @Nonnull
    @Override
    public Promise<V> supplyAsync(@Nonnull final Supplier<V> supplier) {
        this.markAsSupplied();
        this.executeAsync(new SupplyRunnable((Supplier)supplier));
        return this;
    }
    
    @Nonnull
    @Override
    public Promise<V> supplyDelayedSync(@Nonnull final Supplier<V> supplier, final long delayTicks) {
        this.markAsSupplied();
        this.executeDelayedSync(new SupplyRunnable((Supplier)supplier), delayTicks);
        return this;
    }
    
    @Nonnull
    @Override
    public Promise<V> supplyDelayedSync(@Nonnull final Supplier<V> supplier, final long delay, @Nonnull final TimeUnit unit) {
        this.markAsSupplied();
        this.executeDelayedSync(new SupplyRunnable((Supplier)supplier), delay, unit);
        return this;
    }
    
    @Nonnull
    @Override
    public Promise<V> supplyDelayedAsync(@Nonnull final Supplier<V> supplier, final long delayTicks) {
        this.markAsSupplied();
        this.executeDelayedAsync(new SupplyRunnable((Supplier)supplier), delayTicks);
        return this;
    }
    
    @Nonnull
    @Override
    public Promise<V> supplyDelayedAsync(@Nonnull final Supplier<V> supplier, final long delay, @Nonnull final TimeUnit unit) {
        this.markAsSupplied();
        this.executeDelayedAsync(new SupplyRunnable((Supplier)supplier), delay, unit);
        return this;
    }
    
    @Nonnull
    @Override
    public Promise<V> supplyExceptionallySync(@Nonnull final Callable<V> callable) {
        this.markAsSupplied();
        this.executeSync(new ThrowingSupplyRunnable((Callable)callable));
        return this;
    }
    
    @Nonnull
    @Override
    public Promise<V> supplyExceptionallyAsync(@Nonnull final Callable<V> callable) {
        this.markAsSupplied();
        this.executeAsync(new ThrowingSupplyRunnable((Callable)callable));
        return this;
    }
    
    @Nonnull
    @Override
    public Promise<V> supplyExceptionallyDelayedSync(@Nonnull final Callable<V> callable, final long delayTicks) {
        this.markAsSupplied();
        this.executeDelayedSync(new ThrowingSupplyRunnable((Callable)callable), delayTicks);
        return this;
    }
    
    @Nonnull
    @Override
    public Promise<V> supplyExceptionallyDelayedSync(@Nonnull final Callable<V> callable, final long delay, @Nonnull final TimeUnit unit) {
        this.markAsSupplied();
        this.executeDelayedSync(new ThrowingSupplyRunnable((Callable)callable), delay, unit);
        return this;
    }
    
    @Nonnull
    @Override
    public Promise<V> supplyExceptionallyDelayedAsync(@Nonnull final Callable<V> callable, final long delayTicks) {
        this.markAsSupplied();
        this.executeDelayedAsync(new ThrowingSupplyRunnable((Callable)callable), delayTicks);
        return this;
    }
    
    @Nonnull
    @Override
    public Promise<V> supplyExceptionallyDelayedAsync(@Nonnull final Callable<V> callable, final long delay, @Nonnull final TimeUnit unit) {
        this.markAsSupplied();
        this.executeDelayedAsync(new ThrowingSupplyRunnable((Callable)callable), delay, unit);
        return this;
    }
    
    @Nonnull
    @Override
    public <U> Promise<U> thenApplySync(@Nonnull final Function<? super V, ? extends U> fn) {
        final HelperPromise<U> promise = empty();
        this.fut.whenComplete((value, t) -> {
            if (t != null) {
                promise.completeExceptionally(t);
            }
            else {
                this.executeSync(promise.new ApplyRunnable(fn, value));
            }
            return;
        });
        return promise;
    }
    
    @Nonnull
    @Override
    public <U> Promise<U> thenApplyAsync(@Nonnull final Function<? super V, ? extends U> fn) {
        final HelperPromise<U> promise = empty();
        this.fut.whenComplete((value, t) -> {
            if (t != null) {
                promise.completeExceptionally(t);
            }
            else {
                this.executeAsync(promise.new ApplyRunnable(fn, value));
            }
            return;
        });
        return promise;
    }
    
    @Nonnull
    @Override
    public <U> Promise<U> thenApplyDelayedSync(@Nonnull final Function<? super V, ? extends U> fn, final long delayTicks) {
        final HelperPromise<U> promise = empty();
        this.fut.whenComplete((value, t) -> {
            if (t != null) {
                promise.completeExceptionally(t);
            }
            else {
                this.executeDelayedSync(promise.new ApplyRunnable(fn, value), delayTicks);
            }
            return;
        });
        return promise;
    }
    
    @Nonnull
    @Override
    public <U> Promise<U> thenApplyDelayedSync(@Nonnull final Function<? super V, ? extends U> fn, final long delay, @Nonnull final TimeUnit unit) {
        final HelperPromise<U> promise = empty();
        this.fut.whenComplete((value, t) -> {
            if (t != null) {
                promise.completeExceptionally(t);
            }
            else {
                this.executeDelayedSync(promise.new ApplyRunnable(fn, value), delay, unit);
            }
            return;
        });
        return promise;
    }
    
    @Nonnull
    @Override
    public <U> Promise<U> thenApplyDelayedAsync(@Nonnull final Function<? super V, ? extends U> fn, final long delayTicks) {
        final HelperPromise<U> promise = empty();
        this.fut.whenComplete((value, t) -> {
            if (t != null) {
                promise.completeExceptionally(t);
            }
            else {
                this.executeDelayedAsync(promise.new ApplyRunnable(fn, value), delayTicks);
            }
            return;
        });
        return promise;
    }
    
    @Nonnull
    @Override
    public <U> Promise<U> thenApplyDelayedAsync(@Nonnull final Function<? super V, ? extends U> fn, final long delay, @Nonnull final TimeUnit unit) {
        final HelperPromise<U> promise = empty();
        this.fut.whenComplete((value, t) -> {
            if (t != null) {
                promise.completeExceptionally(t);
            }
            else {
                this.executeDelayedAsync(promise.new ApplyRunnable(fn, value), delay, unit);
            }
            return;
        });
        return promise;
    }
    
    @Nonnull
    @Override
    public <U> Promise<U> thenComposeSync(@Nonnull final Function<? super V, ? extends Promise<U>> fn) {
        final HelperPromise<U> promise = empty();
        this.fut.whenComplete((value, t) -> {
            if (t != null) {
                promise.completeExceptionally(t);
            }
            else {
                this.executeSync(promise.new ComposeRunnable(fn, value, true));
            }
            return;
        });
        return promise;
    }
    
    @Nonnull
    @Override
    public <U> Promise<U> thenComposeAsync(@Nonnull final Function<? super V, ? extends Promise<U>> fn) {
        final HelperPromise<U> promise = empty();
        this.fut.whenComplete((value, t) -> {
            if (t != null) {
                promise.completeExceptionally(t);
            }
            else {
                this.executeAsync(promise.new ComposeRunnable(fn, value, false));
            }
            return;
        });
        return promise;
    }
    
    @Nonnull
    @Override
    public <U> Promise<U> thenComposeDelayedSync(@Nonnull final Function<? super V, ? extends Promise<U>> fn, final long delayTicks) {
        final HelperPromise<U> promise = empty();
        this.fut.whenComplete((value, t) -> {
            if (t != null) {
                promise.completeExceptionally(t);
            }
            else {
                this.executeDelayedSync(promise.new ComposeRunnable(fn, value, true), delayTicks);
            }
            return;
        });
        return promise;
    }
    
    @Nonnull
    @Override
    public <U> Promise<U> thenComposeDelayedSync(@Nonnull final Function<? super V, ? extends Promise<U>> fn, final long delay, @Nonnull final TimeUnit unit) {
        final HelperPromise<U> promise = empty();
        this.fut.whenComplete((value, t) -> {
            if (t != null) {
                promise.completeExceptionally(t);
            }
            else {
                this.executeDelayedSync(promise.new ComposeRunnable(fn, value, true), delay, unit);
            }
            return;
        });
        return promise;
    }
    
    @Nonnull
    @Override
    public <U> Promise<U> thenComposeDelayedAsync(@Nonnull final Function<? super V, ? extends Promise<U>> fn, final long delayTicks) {
        final HelperPromise<U> promise = empty();
        this.fut.whenComplete((value, t) -> {
            if (t != null) {
                promise.completeExceptionally(t);
            }
            else {
                this.executeDelayedAsync(promise.new ComposeRunnable(fn, value, false), delayTicks);
            }
            return;
        });
        return promise;
    }
    
    @Nonnull
    @Override
    public <U> Promise<U> thenComposeDelayedAsync(@Nonnull final Function<? super V, ? extends Promise<U>> fn, final long delay, @Nonnull final TimeUnit unit) {
        final HelperPromise<U> promise = empty();
        this.fut.whenComplete((value, t) -> {
            if (t != null) {
                promise.completeExceptionally(t);
            }
            else {
                this.executeDelayedAsync(promise.new ComposeRunnable(fn, value, false), delay, unit);
            }
            return;
        });
        return promise;
    }
    
    @Nonnull
    @Override
    public Promise<V> exceptionallySync(@Nonnull final Function<Throwable, ? extends V> fn) {
        final HelperPromise<V> promise = empty();
        this.fut.whenComplete((value, t) -> {
            if (t == null) {
                promise.complete(value);
            }
            else {
                this.executeSync(promise.new ExceptionallyRunnable(fn, t));
            }
            return;
        });
        return promise;
    }
    
    @Nonnull
    @Override
    public Promise<V> exceptionallyAsync(@Nonnull final Function<Throwable, ? extends V> fn) {
        final HelperPromise<V> promise = empty();
        this.fut.whenComplete((value, t) -> {
            if (t == null) {
                promise.complete(value);
            }
            else {
                this.executeAsync(promise.new ExceptionallyRunnable(fn, t));
            }
            return;
        });
        return promise;
    }
    
    @Nonnull
    @Override
    public Promise<V> exceptionallyDelayedSync(@Nonnull final Function<Throwable, ? extends V> fn, final long delayTicks) {
        final HelperPromise<V> promise = empty();
        this.fut.whenComplete((value, t) -> {
            if (t == null) {
                promise.complete(value);
            }
            else {
                this.executeDelayedSync(promise.new ExceptionallyRunnable(fn, t), delayTicks);
            }
            return;
        });
        return promise;
    }
    
    @Nonnull
    @Override
    public Promise<V> exceptionallyDelayedSync(@Nonnull final Function<Throwable, ? extends V> fn, final long delay, @Nonnull final TimeUnit unit) {
        final HelperPromise<V> promise = empty();
        this.fut.whenComplete((value, t) -> {
            if (t == null) {
                promise.complete(value);
            }
            else {
                this.executeDelayedSync(promise.new ExceptionallyRunnable(fn, t), delay, unit);
            }
            return;
        });
        return promise;
    }
    
    @Nonnull
    @Override
    public Promise<V> exceptionallyDelayedAsync(@Nonnull final Function<Throwable, ? extends V> fn, final long delayTicks) {
        final HelperPromise<V> promise = empty();
        this.fut.whenComplete((value, t) -> {
            if (t == null) {
                promise.complete(value);
            }
            else {
                this.executeDelayedAsync(promise.new ExceptionallyRunnable(fn, t), delayTicks);
            }
            return;
        });
        return promise;
    }
    
    @Nonnull
    @Override
    public Promise<V> exceptionallyDelayedAsync(@Nonnull final Function<Throwable, ? extends V> fn, final long delay, @Nonnull final TimeUnit unit) {
        final HelperPromise<V> promise = empty();
        this.fut.whenComplete((value, t) -> {
            if (t == null) {
                promise.complete(value);
            }
            else {
                this.executeDelayedAsync(promise.new ExceptionallyRunnable(fn, t), delay, unit);
            }
            return;
        });
        return promise;
    }
    
    private final class ThrowingSupplyRunnable implements Runnable, Delegate<Callable<V>>
    {
        private final Callable<V> supplier;
        
        private ThrowingSupplyRunnable(final Callable<V> supplier) {
            this.supplier = supplier;
        }
        
        @Override
        public Callable<V> getDelegate() {
            return this.supplier;
        }
        
        @Override
        public void run() {
            if (HelperPromise.this.cancelled.get()) {
                return;
            }
            try {
                HelperPromise.this.fut.complete(this.supplier.call());
            }
            catch (final Throwable t) {
                HelperExceptions.reportPromise(t);
                HelperPromise.this.fut.completeExceptionally(t);
            }
        }
    }
    
    private final class SupplyRunnable implements Runnable, Delegate<Supplier<V>>
    {
        private final Supplier<V> supplier;
        
        private SupplyRunnable(final Supplier<V> supplier) {
            this.supplier = supplier;
        }
        
        @Override
        public Supplier<V> getDelegate() {
            return this.supplier;
        }
        
        @Override
        public void run() {
            if (HelperPromise.this.cancelled.get()) {
                return;
            }
            try {
                HelperPromise.this.fut.complete(this.supplier.get());
            }
            catch (final Throwable t) {
                HelperExceptions.reportPromise(t);
                HelperPromise.this.fut.completeExceptionally(t);
            }
        }
    }
    
    private final class ApplyRunnable<U> implements Runnable, Delegate<Function>
    {
        private final HelperPromise<U> promise;
        private final Function<? super V, ? extends U> function;
        private final V value;
        
        private ApplyRunnable(final HelperPromise<U> promise, final Function<? super V, ? extends U> function, final V value) {
            this.promise = promise;
            this.function = function;
            this.value = value;
        }
        
        @Override
        public Function getDelegate() {
            return this.function;
        }
        
        @Override
        public void run() {
            if (HelperPromise.this.cancelled.get()) {
                return;
            }
            try {
                this.promise.complete(this.function.apply(this.value));
            }
            catch (final Throwable t) {
                HelperExceptions.reportPromise(t);
                this.promise.completeExceptionally(t);
            }
        }
    }
    
    private final class ComposeRunnable<U> implements Runnable, Delegate<Function>
    {
        private final HelperPromise<U> promise;
        private final Function<? super V, ? extends Promise<U>> function;
        private final V value;
        private final boolean sync;
        
        private ComposeRunnable(final HelperPromise<U> promise, final Function<? super V, ? extends Promise<U>> function, final V value, final boolean sync) {
            this.promise = promise;
            this.function = function;
            this.value = value;
            this.sync = sync;
        }
        
        @Override
        public Function getDelegate() {
            return this.function;
        }
        
        @Override
        public void run() {
            if (HelperPromise.this.cancelled.get()) {
                return;
            }
            try {
                final Promise<U> p = (Promise<U>)this.function.apply(this.value);
                if (p == null) {
                    this.promise.complete(null);
                }
                else if (this.sync) {
                    final Promise<U> promise = p;
                    Objects.requireNonNull(this.promise);
                    promise.thenAcceptSync(x$0 -> rec$.complete(x$0));
                }
                else {
                    final Promise<U> promise2 = p;
                    Objects.requireNonNull(this.promise);
                    promise2.thenAcceptAsync(x$0 -> rec$.complete(x$0));
                }
            }
            catch (final Throwable t) {
                HelperExceptions.reportPromise(t);
                this.promise.completeExceptionally(t);
            }
        }
    }
    
    private final class ExceptionallyRunnable<U> implements Runnable, Delegate<Function>
    {
        private final HelperPromise<U> promise;
        private final Function<Throwable, ? extends U> function;
        private final Throwable t;
        
        private ExceptionallyRunnable(final HelperPromise<U> promise, final Function<Throwable, ? extends U> function, final Throwable t) {
            this.promise = promise;
            this.function = function;
            this.t = t;
        }
        
        @Override
        public Function getDelegate() {
            return this.function;
        }
        
        @Override
        public void run() {
            if (HelperPromise.this.cancelled.get()) {
                return;
            }
            try {
                this.promise.complete(this.function.apply(this.t));
            }
            catch (final Throwable t) {
                HelperExceptions.reportPromise(t);
                this.promise.completeExceptionally(t);
            }
        }
    }
}

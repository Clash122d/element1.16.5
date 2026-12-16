// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.misc;

import java.util.concurrent.CancellationException;
import java.util.concurrent.CompletionException;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.ExecutionException;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.concurrent.Executor;
import java.util.function.Function;
import java.util.List;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;

public class CompletableFutureWrapper<V> implements RFuture<V>
{
    private final CompletableFuture<V> future;
    private CompletableFuture<V> lastFuture;
    
    public CompletableFutureWrapper(final V value) {
        this(CompletableFuture.completedFuture(value));
    }
    
    public CompletableFutureWrapper(final Throwable ex) {
        this((CompletableFuture)new CompletableFuture());
        this.future.completeExceptionally(ex);
    }
    
    public CompletableFutureWrapper(final CompletionStage<V> stage) {
        this.future = stage.toCompletableFuture();
        this.lastFuture = this.future;
    }
    
    public CompletableFutureWrapper(final CompletableFuture<V> future) {
        this.future = future;
        this.lastFuture = future;
    }
    
    public CompletableFutureWrapper(final List<CompletableFuture<?>> futures) {
        this.future = (CompletableFuture<V>)CompletableFuture.allOf((CompletableFuture<?>[])futures.toArray(new CompletableFuture[0]));
        this.lastFuture = this.future;
    }
    
    @Override
    public <U> CompletionStage<U> thenApply(final Function<? super V, ? extends U> fn) {
        return (CompletionStage<U>)this.future.thenApply((Function<? super V, ?>)fn);
    }
    
    @Override
    public <U> CompletionStage<U> thenApplyAsync(final Function<? super V, ? extends U> fn) {
        return (CompletionStage<U>)this.future.thenApplyAsync((Function<? super V, ?>)fn);
    }
    
    @Override
    public <U> CompletionStage<U> thenApplyAsync(final Function<? super V, ? extends U> fn, final Executor executor) {
        return (CompletionStage<U>)this.future.thenApplyAsync((Function<? super V, ?>)fn, executor);
    }
    
    @Override
    public CompletionStage<Void> thenAccept(final Consumer<? super V> action) {
        return this.future.thenAccept(action);
    }
    
    @Override
    public CompletionStage<Void> thenAcceptAsync(final Consumer<? super V> action) {
        return this.future.thenAcceptAsync(action);
    }
    
    @Override
    public CompletionStage<Void> thenAcceptAsync(final Consumer<? super V> action, final Executor executor) {
        return this.future.thenAcceptAsync(action, executor);
    }
    
    @Override
    public CompletionStage<Void> thenRun(final Runnable action) {
        return this.future.thenRun(action);
    }
    
    @Override
    public CompletionStage<Void> thenRunAsync(final Runnable action) {
        return this.future.thenRunAsync(action);
    }
    
    @Override
    public CompletionStage<Void> thenRunAsync(final Runnable action, final Executor executor) {
        return this.future.thenRunAsync(action, executor);
    }
    
    @Override
    public <U, V1> CompletionStage<V1> thenCombine(final CompletionStage<? extends U> other, final BiFunction<? super V, ? super U, ? extends V1> fn) {
        return (CompletionStage<V1>)this.future.thenCombine((CompletionStage<?>)other, (BiFunction<? super V, ? super Object, ?>)fn);
    }
    
    @Override
    public <U, V1> CompletionStage<V1> thenCombineAsync(final CompletionStage<? extends U> other, final BiFunction<? super V, ? super U, ? extends V1> fn) {
        return (CompletionStage<V1>)this.future.thenCombineAsync((CompletionStage<?>)other, (BiFunction<? super V, ? super Object, ?>)fn);
    }
    
    @Override
    public <U, V1> CompletionStage<V1> thenCombineAsync(final CompletionStage<? extends U> other, final BiFunction<? super V, ? super U, ? extends V1> fn, final Executor executor) {
        return (CompletionStage<V1>)this.future.thenCombineAsync((CompletionStage<?>)other, (BiFunction<? super V, ? super Object, ?>)fn, executor);
    }
    
    @Override
    public <U> CompletionStage<Void> thenAcceptBoth(final CompletionStage<? extends U> other, final BiConsumer<? super V, ? super U> action) {
        return this.future.thenAcceptBoth((CompletionStage<?>)other, (BiConsumer<? super V, ? super Object>)action);
    }
    
    @Override
    public <U> CompletionStage<Void> thenAcceptBothAsync(final CompletionStage<? extends U> other, final BiConsumer<? super V, ? super U> action) {
        return this.future.thenAcceptBothAsync((CompletionStage<?>)other, (BiConsumer<? super V, ? super Object>)action);
    }
    
    @Override
    public <U> CompletionStage<Void> thenAcceptBothAsync(final CompletionStage<? extends U> other, final BiConsumer<? super V, ? super U> action, final Executor executor) {
        return this.future.thenAcceptBothAsync((CompletionStage<?>)other, (BiConsumer<? super V, ? super Object>)action, executor);
    }
    
    @Override
    public CompletionStage<Void> runAfterBoth(final CompletionStage<?> other, final Runnable action) {
        return this.future.runAfterBoth(other, action);
    }
    
    @Override
    public CompletionStage<Void> runAfterBothAsync(final CompletionStage<?> other, final Runnable action) {
        return this.future.runAfterBothAsync(other, action);
    }
    
    @Override
    public CompletionStage<Void> runAfterBothAsync(final CompletionStage<?> other, final Runnable action, final Executor executor) {
        return this.future.runAfterBothAsync(other, action, executor);
    }
    
    @Override
    public <U> CompletionStage<U> applyToEither(final CompletionStage<? extends V> other, final Function<? super V, U> fn) {
        return this.future.applyToEither(other, fn);
    }
    
    @Override
    public <U> CompletionStage<U> applyToEitherAsync(final CompletionStage<? extends V> other, final Function<? super V, U> fn) {
        return this.future.applyToEitherAsync(other, fn);
    }
    
    @Override
    public <U> CompletionStage<U> applyToEitherAsync(final CompletionStage<? extends V> other, final Function<? super V, U> fn, final Executor executor) {
        return this.future.applyToEitherAsync(other, fn, executor);
    }
    
    @Override
    public CompletionStage<Void> acceptEither(final CompletionStage<? extends V> other, final Consumer<? super V> action) {
        return this.future.acceptEither(other, action);
    }
    
    @Override
    public CompletionStage<Void> acceptEitherAsync(final CompletionStage<? extends V> other, final Consumer<? super V> action) {
        return this.future.acceptEitherAsync(other, action);
    }
    
    @Override
    public CompletionStage<Void> acceptEitherAsync(final CompletionStage<? extends V> other, final Consumer<? super V> action, final Executor executor) {
        return this.future.acceptEitherAsync(other, action, executor);
    }
    
    @Override
    public CompletionStage<Void> runAfterEither(final CompletionStage<?> other, final Runnable action) {
        return this.future.runAfterEither(other, action);
    }
    
    @Override
    public CompletionStage<Void> runAfterEitherAsync(final CompletionStage<?> other, final Runnable action) {
        return this.future.runAfterEitherAsync(other, action);
    }
    
    @Override
    public CompletionStage<Void> runAfterEitherAsync(final CompletionStage<?> other, final Runnable action, final Executor executor) {
        return this.future.runAfterEitherAsync(other, action, executor);
    }
    
    @Override
    public <U> CompletionStage<U> thenCompose(final Function<? super V, ? extends CompletionStage<U>> fn) {
        return (CompletionStage<U>)this.future.thenCompose((Function<? super V, ? extends CompletionStage<Object>>)fn);
    }
    
    @Override
    public <U> CompletionStage<U> thenComposeAsync(final Function<? super V, ? extends CompletionStage<U>> fn) {
        return (CompletionStage<U>)this.future.thenComposeAsync((Function<? super V, ? extends CompletionStage<Object>>)fn);
    }
    
    @Override
    public <U> CompletionStage<U> thenComposeAsync(final Function<? super V, ? extends CompletionStage<U>> fn, final Executor executor) {
        return (CompletionStage<U>)this.future.thenComposeAsync((Function<? super V, ? extends CompletionStage<Object>>)fn, executor);
    }
    
    @Override
    public <U> CompletionStage<U> handle(final BiFunction<? super V, Throwable, ? extends U> fn) {
        return (CompletionStage<U>)this.future.handle((BiFunction<? super V, Throwable, ?>)fn);
    }
    
    @Override
    public <U> CompletionStage<U> handleAsync(final BiFunction<? super V, Throwable, ? extends U> fn) {
        return (CompletionStage<U>)this.future.handleAsync((BiFunction<? super V, Throwable, ?>)fn);
    }
    
    @Override
    public <U> CompletionStage<U> handleAsync(final BiFunction<? super V, Throwable, ? extends U> fn, final Executor executor) {
        return (CompletionStage<U>)this.future.handleAsync((BiFunction<? super V, Throwable, ?>)fn, executor);
    }
    
    @Override
    public CompletionStage<V> whenComplete(final BiConsumer<? super V, ? super Throwable> action) {
        return this.future.whenComplete(action);
    }
    
    @Override
    public CompletionStage<V> whenCompleteAsync(final BiConsumer<? super V, ? super Throwable> action) {
        return this.future.whenCompleteAsync(action);
    }
    
    @Override
    public CompletionStage<V> whenCompleteAsync(final BiConsumer<? super V, ? super Throwable> action, final Executor executor) {
        return this.future.whenCompleteAsync(action, executor);
    }
    
    @Override
    public CompletionStage<V> exceptionally(final Function<Throwable, ? extends V> fn) {
        return this.future.exceptionally(fn);
    }
    
    @Override
    public CompletableFuture<V> toCompletableFuture() {
        return this.future;
    }
    
    public V getNow(final V valueIfAbsent) {
        return this.future.getNow(valueIfAbsent);
    }
    
    public boolean complete(final V value) {
        return this.future.complete(value);
    }
    
    @Override
    public boolean cancel(final boolean mayInterruptIfRunning) {
        return this.future.cancel(mayInterruptIfRunning);
    }
    
    @Override
    public boolean isCancelled() {
        return this.future.isCancelled();
    }
    
    @Override
    public boolean isDone() {
        return this.future.isDone();
    }
    
    @Override
    public V get() throws InterruptedException, ExecutionException {
        return this.future.get();
    }
    
    @Override
    public V get(final long timeout, final TimeUnit unit) throws InterruptedException, ExecutionException, TimeoutException {
        return this.future.get(timeout, unit);
    }
    
    @Override
    public boolean isSuccess() {
        return this.future.isDone() && !this.future.isCompletedExceptionally();
    }
    
    @Override
    public Throwable cause() {
        if (this.future.isDone()) {
            try {
                this.future.getNow(null);
            }
            catch (final CompletionException e) {
                return e.getCause();
            }
            catch (final CancellationException e2) {
                return e2;
            }
        }
        return null;
    }
    
    @Override
    public V getNow() {
        return this.future.getNow(null);
    }
    
    @Override
    public V join() {
        return this.future.join();
    }
    
    @Override
    public boolean await(final long timeout, final TimeUnit unit) throws InterruptedException {
        try {
            this.future.get(timeout, unit);
        }
        catch (final ExecutionException ex) {}
        catch (final TimeoutException e) {
            return false;
        }
        return true;
    }
    
    @Override
    public boolean await(final long timeoutMillis) throws InterruptedException {
        return this.await(timeoutMillis, TimeUnit.MILLISECONDS);
    }
    
    @Override
    public RFuture<V> sync() throws InterruptedException {
        try {
            this.future.get();
            return this;
        }
        catch (final ExecutionException e) {
            throw (RuntimeException)e.getCause();
        }
    }
    
    @Override
    public RFuture<V> syncUninterruptibly() {
        try {
            this.future.join();
            return this;
        }
        catch (final CompletionException e) {
            throw (RuntimeException)e.getCause();
        }
    }
    
    @Override
    public RFuture<V> await() throws InterruptedException {
        try {
            this.future.get();
        }
        catch (final ExecutionException ex) {}
        return this;
    }
    
    @Override
    public RFuture<V> awaitUninterruptibly() {
        try {
            this.future.join();
        }
        catch (final Exception ex) {}
        return this;
    }
    
    @Override
    public boolean awaitUninterruptibly(final long timeout, final TimeUnit unit) {
        try {
            this.future.get(timeout, unit);
        }
        catch (final ExecutionException | TimeoutException ex) {}
        catch (final InterruptedException e) {
            this.awaitUninterruptibly(timeout, unit);
        }
        return this.future.isDone();
    }
    
    @Override
    public boolean awaitUninterruptibly(final long timeoutMillis) {
        return this.awaitUninterruptibly(timeoutMillis, TimeUnit.MILLISECONDS);
    }
    
    @Override
    public void onComplete(final BiConsumer<? super V, ? super Throwable> action) {
        this.lastFuture = this.lastFuture.whenComplete(action);
    }
}

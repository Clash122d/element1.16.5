// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.guava.util.concurrent;

import com.sekwah.advancedportals.shadowed.errorprone.annotations.ForOverride;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import com.sekwah.advancedportals.shadowed.guava.util.concurrent.internal.InternalFutures;
import com.sekwah.advancedportals.shadowed.guava.util.concurrent.internal.InternalFutureFailureAccess;
import com.sekwah.advancedportals.shadowed.guava.base.Preconditions;
import java.util.concurrent.Executor;
import com.sekwah.advancedportals.shadowed.guava.base.Function;
import com.sekwah.advancedportals.shadowed.errorprone.annotations.concurrent.LazyInit;
import com.sekwah.advancedportals.shadowed.javax.annotation.CheckForNull;
import com.sekwah.advancedportals.shadowed.guava.annotations.GwtCompatible;

@ElementTypesAreNonnullByDefault
@GwtCompatible
abstract class AbstractCatchingFuture<V, X extends Throwable, F, T> extends TrustedFuture<V> implements Runnable
{
    @CheckForNull
    @LazyInit
    ListenableFuture<? extends V> inputFuture;
    @CheckForNull
    @LazyInit
    Class<X> exceptionType;
    @CheckForNull
    @LazyInit
    F fallback;
    
    static <V, X extends Throwable> ListenableFuture<V> create(final ListenableFuture<? extends V> input, final Class<X> exceptionType, final Function<? super X, ? extends V> fallback, final Executor executor) {
        final CatchingFuture<V, X> future = new CatchingFuture<V, X>(input, exceptionType, fallback);
        input.addListener(future, MoreExecutors.rejectionPropagatingExecutor(executor, future));
        return (ListenableFuture<V>)future;
    }
    
    static <X extends Throwable, V> ListenableFuture<V> create(final ListenableFuture<? extends V> input, final Class<X> exceptionType, final AsyncFunction<? super X, ? extends V> fallback, final Executor executor) {
        final AsyncCatchingFuture<V, X> future = new AsyncCatchingFuture<V, X>(input, exceptionType, fallback);
        input.addListener(future, MoreExecutors.rejectionPropagatingExecutor(executor, future));
        return (ListenableFuture<V>)future;
    }
    
    AbstractCatchingFuture(final ListenableFuture<? extends V> inputFuture, final Class<X> exceptionType, final F fallback) {
        this.inputFuture = Preconditions.checkNotNull(inputFuture);
        this.exceptionType = Preconditions.checkNotNull(exceptionType);
        this.fallback = Preconditions.checkNotNull(fallback);
    }
    
    @Override
    public final void run() {
        final ListenableFuture<? extends V> localInputFuture = this.inputFuture;
        final Class<X> localExceptionType = this.exceptionType;
        final F localFallback = this.fallback;
        if ((localInputFuture == null | localExceptionType == null | localFallback == null) || this.isCancelled()) {
            return;
        }
        this.inputFuture = null;
        V sourceResult = null;
        Throwable throwable = null;
        try {
            if (localInputFuture instanceof InternalFutureFailureAccess) {
                throwable = InternalFutures.tryInternalFastPathGetFailure((InternalFutureFailureAccess)localInputFuture);
            }
            if (throwable == null) {
                sourceResult = Futures.getDone((Future<V>)localInputFuture);
            }
        }
        catch (final ExecutionException e) {
            throwable = e.getCause();
            if (throwable == null) {
                throwable = new NullPointerException("Future type " + localInputFuture.getClass() + " threw " + e.getClass() + " without a cause");
            }
        }
        catch (final Throwable t) {
            throwable = t;
        }
        if (throwable == null) {
            this.set(NullnessCasts.uncheckedCastNullableTToT(sourceResult));
            return;
        }
        if (!Platform.isInstanceOfThrowableClass(throwable, localExceptionType)) {
            this.setFuture(localInputFuture);
            return;
        }
        final X castThrowable = (X)throwable;
        T fallbackResult;
        try {
            fallbackResult = this.doFallback(localFallback, castThrowable);
        }
        catch (final Throwable t2) {
            Platform.restoreInterruptIfIsInterruptedException(t2);
            this.setException(t2);
            return;
        }
        finally {
            this.exceptionType = null;
            this.fallback = null;
        }
        this.setResult(fallbackResult);
    }
    
    @CheckForNull
    @Override
    protected String pendingToString() {
        final ListenableFuture<? extends V> localInputFuture = this.inputFuture;
        final Class<X> localExceptionType = this.exceptionType;
        final F localFallback = this.fallback;
        final String superString = super.pendingToString();
        String resultString = "";
        if (localInputFuture != null) {
            resultString = "inputFuture=[" + localInputFuture + "], ";
        }
        if (localExceptionType != null && localFallback != null) {
            return resultString + "exceptionType=[" + localExceptionType + "], fallback=[" + localFallback + "]";
        }
        if (superString != null) {
            return resultString + superString;
        }
        return null;
    }
    
    @ParametricNullness
    @ForOverride
    abstract T doFallback(final F fallback, final X throwable) throws Exception;
    
    @ForOverride
    abstract void setResult(@ParametricNullness final T result);
    
    @Override
    protected final void afterDone() {
        this.maybePropagateCancellationTo(this.inputFuture);
        this.inputFuture = null;
        this.exceptionType = null;
        this.fallback = null;
    }
    
    private static final class AsyncCatchingFuture<V, X extends Throwable> extends AbstractCatchingFuture<V, X, AsyncFunction<? super X, ? extends V>, ListenableFuture<? extends V>>
    {
        AsyncCatchingFuture(final ListenableFuture<? extends V> input, final Class<X> exceptionType, final AsyncFunction<? super X, ? extends V> fallback) {
            super(input, exceptionType, fallback);
        }
        
        @Override
        ListenableFuture<? extends V> doFallback(final AsyncFunction<? super X, ? extends V> fallback, final X cause) throws Exception {
            final ListenableFuture<? extends V> replacement = fallback.apply(cause);
            Preconditions.checkNotNull(replacement, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", fallback);
            return replacement;
        }
        
        @Override
        void setResult(final ListenableFuture<? extends V> result) {
            this.setFuture((ListenableFuture<? extends V>)result);
        }
    }
    
    private static final class CatchingFuture<V, X extends Throwable> extends AbstractCatchingFuture<V, X, Function<? super X, ? extends V>, V>
    {
        CatchingFuture(final ListenableFuture<? extends V> input, final Class<X> exceptionType, final Function<? super X, ? extends V> fallback) {
            super(input, exceptionType, fallback);
        }
        
        @ParametricNullness
        @Override
        V doFallback(final Function<? super X, ? extends V> fallback, final X cause) throws Exception {
            return (V)fallback.apply(cause);
        }
        
        @Override
        void setResult(@ParametricNullness final V result) {
            this.set((V)result);
        }
    }
}

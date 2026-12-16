// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.guava.util.concurrent;

import com.sekwah.advancedportals.shadowed.errorprone.annotations.ForOverride;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Future;
import com.sekwah.advancedportals.shadowed.guava.base.Function;
import com.sekwah.advancedportals.shadowed.guava.base.Preconditions;
import java.util.concurrent.Executor;
import com.sekwah.advancedportals.shadowed.errorprone.annotations.concurrent.LazyInit;
import com.sekwah.advancedportals.shadowed.javax.annotation.CheckForNull;
import com.sekwah.advancedportals.shadowed.guava.annotations.GwtCompatible;

@ElementTypesAreNonnullByDefault
@GwtCompatible
abstract class AbstractTransformFuture<I, O, F, T> extends TrustedFuture<O> implements Runnable
{
    @CheckForNull
    @LazyInit
    ListenableFuture<? extends I> inputFuture;
    @CheckForNull
    @LazyInit
    F function;
    
    static <I, O> ListenableFuture<O> create(final ListenableFuture<I> input, final AsyncFunction<? super I, ? extends O> function, final Executor executor) {
        Preconditions.checkNotNull(executor);
        final AsyncTransformFuture<I, O> output = new AsyncTransformFuture<I, O>((ListenableFuture<? extends I>)input, function);
        input.addListener(output, MoreExecutors.rejectionPropagatingExecutor(executor, output));
        return (ListenableFuture<O>)output;
    }
    
    static <I, O> ListenableFuture<O> create(final ListenableFuture<I> input, final Function<? super I, ? extends O> function, final Executor executor) {
        Preconditions.checkNotNull(function);
        final TransformFuture<I, O> output = new TransformFuture<I, O>((ListenableFuture<? extends I>)input, function);
        input.addListener(output, MoreExecutors.rejectionPropagatingExecutor(executor, output));
        return (ListenableFuture<O>)output;
    }
    
    AbstractTransformFuture(final ListenableFuture<? extends I> inputFuture, final F function) {
        this.inputFuture = Preconditions.checkNotNull(inputFuture);
        this.function = Preconditions.checkNotNull(function);
    }
    
    @Override
    public final void run() {
        final ListenableFuture<? extends I> localInputFuture = this.inputFuture;
        final F localFunction = this.function;
        if (this.isCancelled() | localInputFuture == null | localFunction == null) {
            return;
        }
        this.inputFuture = null;
        if (localInputFuture.isCancelled()) {
            final boolean unused = this.setFuture((ListenableFuture<? extends O>)localInputFuture);
            return;
        }
        I sourceResult;
        try {
            sourceResult = Futures.getDone((Future<I>)localInputFuture);
        }
        catch (final CancellationException e) {
            this.cancel(false);
            return;
        }
        catch (final ExecutionException e2) {
            this.setException(e2.getCause());
            return;
        }
        catch (final Exception e3) {
            this.setException(e3);
            return;
        }
        catch (final Error e4) {
            this.setException(e4);
            return;
        }
        T transformResult;
        try {
            transformResult = this.doTransform(localFunction, sourceResult);
        }
        catch (final Throwable t) {
            Platform.restoreInterruptIfIsInterruptedException(t);
            this.setException(t);
            return;
        }
        finally {
            this.function = null;
        }
        this.setResult(transformResult);
    }
    
    @ParametricNullness
    @ForOverride
    abstract T doTransform(final F function, @ParametricNullness final I result) throws Exception;
    
    @ForOverride
    abstract void setResult(@ParametricNullness final T result);
    
    @Override
    protected final void afterDone() {
        this.maybePropagateCancellationTo(this.inputFuture);
        this.inputFuture = null;
        this.function = null;
    }
    
    @CheckForNull
    @Override
    protected String pendingToString() {
        final ListenableFuture<? extends I> localInputFuture = this.inputFuture;
        final F localFunction = this.function;
        final String superString = super.pendingToString();
        String resultString = "";
        if (localInputFuture != null) {
            resultString = "inputFuture=[" + localInputFuture + "], ";
        }
        if (localFunction != null) {
            return resultString + "function=[" + localFunction + "]";
        }
        if (superString != null) {
            return resultString + superString;
        }
        return null;
    }
    
    private static final class AsyncTransformFuture<I, O> extends AbstractTransformFuture<I, O, AsyncFunction<? super I, ? extends O>, ListenableFuture<? extends O>>
    {
        AsyncTransformFuture(final ListenableFuture<? extends I> inputFuture, final AsyncFunction<? super I, ? extends O> function) {
            super(inputFuture, function);
        }
        
        @Override
        ListenableFuture<? extends O> doTransform(final AsyncFunction<? super I, ? extends O> function, @ParametricNullness final I input) throws Exception {
            final ListenableFuture<? extends O> outputFuture = function.apply(input);
            Preconditions.checkNotNull(outputFuture, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", function);
            return outputFuture;
        }
        
        @Override
        void setResult(final ListenableFuture<? extends O> result) {
            this.setFuture((ListenableFuture<? extends O>)result);
        }
    }
    
    private static final class TransformFuture<I, O> extends AbstractTransformFuture<I, O, Function<? super I, ? extends O>, O>
    {
        TransformFuture(final ListenableFuture<? extends I> inputFuture, final Function<? super I, ? extends O> function) {
            super(inputFuture, function);
        }
        
        @ParametricNullness
        @Override
        O doTransform(final Function<? super I, ? extends O> function, @ParametricNullness final I input) {
            return (O)function.apply(input);
        }
        
        @Override
        void setResult(@ParametricNullness final O result) {
            this.set((O)result);
        }
    }
}

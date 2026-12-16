// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.guava.util.concurrent;

import com.sekwah.advancedportals.shadowed.guava.base.Preconditions;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.ExecutionException;
import com.sekwah.advancedportals.shadowed.errorprone.annotations.CanIgnoreReturnValue;
import com.sekwah.advancedportals.shadowed.guava.annotations.GwtCompatible;
import java.util.concurrent.Future;
import com.sekwah.advancedportals.shadowed.guava.collect.ForwardingObject;

@ElementTypesAreNonnullByDefault
@GwtCompatible
public abstract class ForwardingFuture<V> extends ForwardingObject implements Future<V>
{
    protected ForwardingFuture() {
    }
    
    @Override
    protected abstract Future<? extends V> delegate();
    
    @CanIgnoreReturnValue
    @Override
    public boolean cancel(final boolean mayInterruptIfRunning) {
        return this.delegate().cancel(mayInterruptIfRunning);
    }
    
    @Override
    public boolean isCancelled() {
        return this.delegate().isCancelled();
    }
    
    @Override
    public boolean isDone() {
        return this.delegate().isDone();
    }
    
    @ParametricNullness
    @CanIgnoreReturnValue
    @Override
    public V get() throws InterruptedException, ExecutionException {
        return (V)this.delegate().get();
    }
    
    @ParametricNullness
    @CanIgnoreReturnValue
    @Override
    public V get(final long timeout, final TimeUnit unit) throws InterruptedException, ExecutionException, TimeoutException {
        return (V)this.delegate().get(timeout, unit);
    }
    
    public abstract static class SimpleForwardingFuture<V> extends ForwardingFuture<V>
    {
        private final Future<V> delegate;
        
        protected SimpleForwardingFuture(final Future<V> delegate) {
            this.delegate = Preconditions.checkNotNull(delegate);
        }
        
        @Override
        protected final Future<V> delegate() {
            return this.delegate;
        }
    }
}

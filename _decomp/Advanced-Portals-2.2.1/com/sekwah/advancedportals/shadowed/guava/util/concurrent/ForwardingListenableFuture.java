// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.guava.util.concurrent;

import com.sekwah.advancedportals.shadowed.guava.base.Preconditions;
import java.util.concurrent.Future;
import java.util.concurrent.Executor;
import com.sekwah.advancedportals.shadowed.guava.annotations.GwtCompatible;

@ElementTypesAreNonnullByDefault
@GwtCompatible
public abstract class ForwardingListenableFuture<V> extends ForwardingFuture<V> implements ListenableFuture<V>
{
    protected ForwardingListenableFuture() {
    }
    
    @Override
    protected abstract ListenableFuture<? extends V> delegate();
    
    @Override
    public void addListener(final Runnable listener, final Executor exec) {
        this.delegate().addListener(listener, exec);
    }
    
    public abstract static class SimpleForwardingListenableFuture<V> extends ForwardingListenableFuture<V>
    {
        private final ListenableFuture<V> delegate;
        
        protected SimpleForwardingListenableFuture(final ListenableFuture<V> delegate) {
            this.delegate = Preconditions.checkNotNull(delegate);
        }
        
        @Override
        protected final ListenableFuture<V> delegate() {
            return this.delegate;
        }
    }
}

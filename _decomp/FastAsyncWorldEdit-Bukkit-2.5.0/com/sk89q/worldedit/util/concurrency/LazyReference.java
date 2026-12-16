// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.concurrency;

import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.Lock;
import java.util.function.Supplier;

public class LazyReference<T>
{
    private Object value;
    
    public static <T> LazyReference<T> from(final Supplier<T> valueComputation) {
        return new LazyReference<T>(valueComputation);
    }
    
    public static <T> LazyReference<T> computed(final T value) {
        return new LazyReference<T>(value);
    }
    
    private LazyReference(final Supplier<T> valueComputation) {
        this.value = new RefInfo((Supplier<Object>)valueComputation);
    }
    
    private LazyReference(final T value) {
        this.value = value;
    }
    
    public T getValue() {
        Object v = this.value;
        if (!(v instanceof RefInfo)) {
            return (T)v;
        }
        final RefInfo<T> refInfo = (RefInfo<T>)v;
        refInfo.lock.lock();
        try {
            v = this.value;
            if (!(v instanceof RefInfo)) {
                return (T)v;
            }
            v = (this.value = refInfo.valueComputation.get());
            return (T)v;
        }
        finally {
            refInfo.lock.unlock();
        }
    }
    
    private static final class RefInfo<T>
    {
        private final Lock lock;
        private final Supplier<T> valueComputation;
        
        private RefInfo(final Supplier<T> valueComputation) {
            this.lock = new ReentrantLock();
            this.valueComputation = valueComputation;
        }
    }
}

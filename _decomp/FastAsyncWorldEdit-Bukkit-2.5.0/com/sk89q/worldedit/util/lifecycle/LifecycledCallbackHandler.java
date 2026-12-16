// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.lifecycle;

import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.BiConsumer;
import java.util.Map;
import java.util.concurrent.locks.Lock;

public class LifecycledCallbackHandler<T> implements Lifecycled.Events<T>
{
    private final Lifecycled<T> lifecycled;
    private final Lock lock;
    private final Map<Object, BiConsumer<?, ? super Lifecycled<T>>> onInvalidatedCallbacks;
    private final Map<Object, BiConsumer<?, ? super Lifecycled<T>>> onNewValueCallbacks;
    
    public LifecycledCallbackHandler(final Lifecycled<T> lifecycled) {
        this.lock = new ReentrantLock();
        this.onInvalidatedCallbacks = new WeakHashMap<Object, BiConsumer<?, ? super Lifecycled<T>>>();
        this.onNewValueCallbacks = new WeakHashMap<Object, BiConsumer<?, ? super Lifecycled<T>>>();
        this.lifecycled = lifecycled;
    }
    
    @Override
    public <O> void onInvalidated(final O owner, final BiConsumer<O, ? super Lifecycled<T>> callback) {
        this.lock.lock();
        try {
            this.onInvalidatedCallbacks.put(owner, callback);
            if (!this.lifecycled.isValid()) {
                callback.accept(owner, this.lifecycled);
            }
        }
        finally {
            this.lock.unlock();
        }
    }
    
    @Override
    public <O> void onNewValue(final O owner, final BiConsumer<O, ? super Lifecycled<T>> callback) {
        this.lock.lock();
        try {
            this.onNewValueCallbacks.put(owner, callback);
            if (this.lifecycled.isValid()) {
                callback.accept(owner, this.lifecycled);
            }
        }
        finally {
            this.lock.unlock();
        }
    }
    
    public void fireInvalidated() {
        this.lock.lock();
        try {
            for (final Map.Entry<Object, BiConsumer<?, ? super Lifecycled<T>>> callback : this.onInvalidatedCallbacks.entrySet()) {
                final Object owner = callback.getKey();
                if (owner == null) {
                    continue;
                }
                final BiConsumer<Object, ? super Lifecycled<T>> cast = callback.getValue();
                cast.accept(owner, this.lifecycled);
            }
        }
        finally {
            this.lock.unlock();
        }
    }
    
    public void fireOnNewValue() {
        this.lock.lock();
        try {
            for (final Map.Entry<Object, BiConsumer<?, ? super Lifecycled<T>>> callback : this.onNewValueCallbacks.entrySet()) {
                final Object owner = callback.getKey();
                if (owner == null) {
                    continue;
                }
                final BiConsumer<Object, ? super Lifecycled<T>> cast = callback.getValue();
                cast.accept(owner, this.lifecycled);
            }
        }
        finally {
            this.lock.unlock();
        }
    }
}

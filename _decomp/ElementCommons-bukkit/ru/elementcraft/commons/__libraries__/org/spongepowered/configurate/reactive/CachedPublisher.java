// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.reactive;

import java.util.concurrent.Executor;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Set;

class CachedPublisher<V> implements Publisher.Cached<V>, AutoCloseable
{
    private final Publisher<V> parent;
    private final Set<Subscriber<? super V>> subscribers;
    private volatile V value;
    private final Disposable closer;
    
    CachedPublisher(final Publisher<V> parent, final V initialValue) {
        this.subscribers = (Set<Subscriber<? super V>>)ConcurrentHashMap.newKeySet();
        this.parent = parent;
        if (initialValue != null) {
            this.value = initialValue;
        }
        this.closer = this.parent.subscribe(next -> this.value = (V)next);
    }
    
    @Override
    public Disposable subscribe(final Subscriber<? super V> subscriber) {
        final Disposable disp = this.parent.subscribe(subscriber);
        if (disp != NoOpDisposable.INSTANCE) {
            this.subscribers.add(subscriber);
            final V value = this.value;
            if (value != null) {
                subscriber.submit(value);
            }
            return () -> {
                this.subscribers.remove(subscriber);
                disp.dispose();
                return;
            };
        }
        return disp;
    }
    
    @Override
    public boolean hasSubscribers() {
        return !this.subscribers.isEmpty();
    }
    
    @Override
    public Publisher.Cached<V> cache() {
        return this;
    }
    
    @Override
    public Publisher.Cached<V> cache(final V initialValue) {
        if (this.value == null && initialValue != null) {
            this.value = initialValue;
        }
        return this;
    }
    
    @Override
    public Executor executor() {
        return this.parent.executor();
    }
    
    @Override
    public V get() {
        return this.value;
    }
    
    @Override
    public void submit(final V value) {
        this.value = value;
        this.subscribers.forEach(it -> it.submit(value));
    }
    
    @Override
    public void close() {
        this.closer.dispose();
    }
}

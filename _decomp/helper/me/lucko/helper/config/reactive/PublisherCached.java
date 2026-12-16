// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.reactive;

import java.util.concurrent.Executor;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Set;

class PublisherCached<V> implements Publisher.Cached<V>, AutoCloseable
{
    private final Publisher<V> parent;
    private final Set<Subscriber<? super V>> subscribers;
    private volatile V value;
    private final Disposable closer;
    
    public PublisherCached(final Publisher<V> parent, final V initialValue) {
        this.subscribers = (Set<Subscriber<? super V>>)ConcurrentHashMap.newKeySet();
        this.parent = parent;
        this.value = initialValue;
        this.closer = this.parent.subscribe(value -> this.value = (V)value);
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
        if (this.value == null) {
            this.value = initialValue;
        }
        return this;
    }
    
    @Override
    public Executor getExecutor() {
        return this.parent.getExecutor();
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

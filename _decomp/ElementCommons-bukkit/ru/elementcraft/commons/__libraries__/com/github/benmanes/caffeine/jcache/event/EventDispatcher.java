// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.jcache.event;

import ru.elementcraft.commons.__libraries__.javax.cache.event.CacheEntryListenerException;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.javax.cache.event.CacheEntryEvent;
import java.util.Map;
import java.util.concurrent.CompletionException;
import ru.elementcraft.commons.__libraries__.javax.cache.event.EventType;
import ru.elementcraft.commons.__libraries__.javax.cache.Cache;
import ru.elementcraft.commons.__libraries__.javax.cache.event.CacheEntryEventFilter;
import ru.elementcraft.commons.__libraries__.javax.cache.event.CacheEntryListener;
import ru.elementcraft.commons.__libraries__.javax.cache.configuration.CacheEntryListenerConfiguration;
import java.util.Collections;
import java.util.Set;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Supplier;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentMap;

public final class EventDispatcher<K, V>
{
    static final System.Logger logger;
    final ConcurrentMap<Registration<K, V>, ConcurrentMap<K, CompletableFuture<Void>>> dispatchQueues;
    final ThreadLocal<List<CompletableFuture<Void>>> pending;
    final Executor executor;
    
    public EventDispatcher(final Executor executor) {
        this.pending = ThreadLocal.withInitial((Supplier<? extends List<CompletableFuture<Void>>>)ArrayList::new);
        this.dispatchQueues = new ConcurrentHashMap<Registration<K, V>, ConcurrentMap<K, CompletableFuture<Void>>>();
        this.executor = Objects.requireNonNull(executor);
    }
    
    public Set<Registration<K, V>> registrations() {
        return Collections.unmodifiableSet(this.dispatchQueues.keySet());
    }
    
    public void register(final CacheEntryListenerConfiguration<K, V> configuration) {
        if (configuration.getCacheEntryListenerFactory() == null) {
            return;
        }
        final EventTypeAwareListener<K, V> listener = new EventTypeAwareListener<K, V>(configuration.getCacheEntryListenerFactory().create());
        CacheEntryEventFilter<K, V> filter = event -> true;
        if (configuration.getCacheEntryEventFilterFactory() != null) {
            filter = new EventTypeFilter<K, V>(listener, configuration.getCacheEntryEventFilterFactory().create());
        }
        final Registration<K, V> registration = new Registration<K, V>(configuration, filter, listener);
        this.dispatchQueues.putIfAbsent(registration, new ConcurrentHashMap<K, CompletableFuture<Void>>());
    }
    
    public void deregister(final CacheEntryListenerConfiguration<K, V> configuration) {
        Objects.requireNonNull(configuration);
        this.dispatchQueues.keySet().removeIf(registration -> configuration.equals(registration.getConfiguration()));
    }
    
    public void publishCreated(final Cache<K, V> cache, final K key, final V value) {
        this.publish(cache, EventType.CREATED, key, false, null, value, false);
    }
    
    public void publishUpdated(final Cache<K, V> cache, final K key, final V oldValue, final V newValue) {
        this.publish(cache, EventType.UPDATED, key, true, oldValue, newValue, false);
    }
    
    public void publishRemoved(final Cache<K, V> cache, final K key, final V value) {
        this.publish(cache, EventType.REMOVED, key, true, value, value, false);
    }
    
    public void publishRemovedQuietly(final Cache<K, V> cache, final K key, final V value) {
        this.publish(cache, EventType.REMOVED, key, true, value, value, true);
    }
    
    public void publishExpired(final Cache<K, V> cache, final K key, final V value) {
        this.publish(cache, EventType.EXPIRED, key, true, value, value, false);
    }
    
    public void publishExpiredQuietly(final Cache<K, V> cache, final K key, final V value) {
        this.publish(cache, EventType.EXPIRED, key, true, value, value, true);
    }
    
    public void awaitSynchronous() {
        final List<CompletableFuture<Void>> futures = this.pending.get();
        if (futures.isEmpty()) {
            return;
        }
        try {
            CompletableFuture.allOf((CompletableFuture<?>[])futures.toArray(CompletableFuture[]::new)).join();
        }
        catch (final CompletionException e) {
            EventDispatcher.logger.log(System.Logger.Level.WARNING, "", e);
        }
        finally {
            futures.clear();
        }
    }
    
    public void ignoreSynchronous() {
        this.pending.get().clear();
    }
    
    private void publish(final Cache<K, V> cache, final EventType eventType, final K key, final boolean hasOldValue, final V oldValue, final V newValue, final boolean quiet) {
        if (this.dispatchQueues.isEmpty()) {
            return;
        }
        JCacheEntryEvent<K, V> event = null;
        for (final Map.Entry<Registration<K, V>, ConcurrentMap<K, CompletableFuture<Void>>> entry : this.dispatchQueues.entrySet()) {
            final Registration<K, V> registration = entry.getKey();
            if (!registration.getCacheEntryListener().isCompatible(eventType)) {
                continue;
            }
            if (event == null) {
                event = new JCacheEntryEvent<K, V>(cache, eventType, key, hasOldValue, oldValue, newValue);
            }
            if (!registration.getCacheEntryFilter().evaluate((CacheEntryEvent<? extends K, ? extends V>)event)) {
                continue;
            }
            final JCacheEntryEvent<K, V> e = event;
            final ConcurrentMap<K, CompletableFuture<Void>> dispatchQueue = entry.getValue();
            final CompletableFuture<Void> future = dispatchQueue.compute(key, (k, queue) -> {
                final Runnable action = () -> registration.getCacheEntryListener().dispatch(e);
                return (queue == null) ? CompletableFuture.runAsync(action, this.executor) : queue.thenRunAsync(action, this.executor);
            });
            future.whenComplete((result, error) -> {
                if (dispatchQueue.get(key) == future) {
                    dispatchQueue.remove(key, future);
                }
                return;
            });
            if (!registration.isSynchronous() || quiet) {
                continue;
            }
            this.pending.get().add(future);
        }
    }
    
    static {
        logger = System.getLogger(EventDispatcher.class.getName());
    }
}

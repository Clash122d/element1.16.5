// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.eventbus;

import com.google.common.reflect.TypeToken;
import java.util.Iterator;
import java.util.Comparator;
import java.util.Collection;
import java.util.ArrayList;
import com.google.common.collect.Multimap;
import com.google.common.collect.ImmutableSetMultimap;
import java.util.function.Predicate;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.CacheBuilder;
import com.google.common.collect.HashMultimap;
import java.util.List;
import com.google.common.collect.SetMultimap;
import java.util.Set;
import com.google.common.cache.LoadingCache;

final class SubscriberRegistry<E>
{
    private static final LoadingCache<Class<?>, Set<Class<?>>> CLASS_HIERARCHY;
    private final SetMultimap<Class<?>, EventSubscriber<?>> subscribers;
    private final LoadingCache<Class<?>, List<EventSubscriber<?>>> cache;
    private final Object lock;
    
    SubscriberRegistry() {
        this.subscribers = (SetMultimap<Class<?>, EventSubscriber<?>>)HashMultimap.create();
        this.cache = (LoadingCache<Class<?>, List<EventSubscriber<?>>>)CacheBuilder.newBuilder().initialCapacity(85).build(CacheLoader.from(eventClass -> {
            final List<EventSubscriber<?>> subscribers = new ArrayList<EventSubscriber<?>>();
            final Set<? extends Class<?>> types = (Set<? extends Class<?>>)SubscriberRegistry.CLASS_HIERARCHY.getUnchecked((Object)eventClass);
            assert types != null;
            synchronized (this.lock) {
                for (final Class<?> type : types) {
                    subscribers.addAll(this.subscribers.get((Object)type));
                }
            }
            subscribers.sort(Comparator.comparingInt(EventSubscriber::postOrder));
            return subscribers;
        }));
        this.lock = new Object();
    }
    
     <T extends E> void register(final Class<T> clazz, final EventSubscriber<? super T> subscriber) {
        synchronized (this.lock) {
            this.subscribers.put((Object)clazz, (Object)subscriber);
            this.cache.invalidateAll();
        }
    }
    
    void unregister(final EventSubscriber<?> subscriber) {
        this.unregisterMatching(h -> h.equals(subscriber));
    }
    
    void unregisterMatching(final Predicate<EventSubscriber<?>> predicate) {
        synchronized (this.lock) {
            final boolean dirty = this.subscribers.values().removeIf(predicate);
            if (dirty) {
                this.cache.invalidateAll();
            }
        }
    }
    
    void unregisterAll() {
        synchronized (this.lock) {
            this.subscribers.clear();
            this.cache.invalidateAll();
        }
    }
    
    SetMultimap<Class<?>, EventSubscriber<?>> subscribers() {
        synchronized (this.lock) {
            return (SetMultimap<Class<?>, EventSubscriber<?>>)ImmutableSetMultimap.copyOf((Multimap)this.subscribers);
        }
    }
    
    List<EventSubscriber<?>> subscribers(final Class<?> clazz) {
        return (List)this.cache.getUnchecked((Object)clazz);
    }
    
    static {
        CLASS_HIERARCHY = CacheBuilder.newBuilder().weakKeys().build(CacheLoader.from(key -> TypeToken.of(key).getTypes().rawTypes()));
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.util.collection;

import java.util.concurrent.ScheduledFuture;
import java.util.function.Function;
import java.util.ConcurrentModificationException;
import java.util.function.BiFunction;
import org.by1337.blib.util.Pair;
import java.util.HashSet;
import java.util.List;
import java.util.Collections;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.function.Supplier;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import java.util.function.BiConsumer;
import java.util.concurrent.ScheduledExecutorService;
import java.util.Map;

public class ExpiringSynchronizedMap<K, V> implements Map<K, V>
{
    private final Object lock;
    private final Map<K, TimedValue> source;
    private final ScheduledExecutorService scheduler;
    private final long expiryDuration;
    private BiConsumer<K, V> onExpired;
    
    public ExpiringSynchronizedMap(final long expiryDuration, final TimeUnit timeUnit) {
        this(expiryDuration, timeUnit, (Supplier)HashMap::new);
    }
    
    public ExpiringSynchronizedMap(final long expiryDuration, final TimeUnit timeUnit, final Supplier<Map<K, ?>> mapSupplier) {
        this.lock = new Object();
        this.expiryDuration = timeUnit.toMillis(expiryDuration);
        this.scheduler = Executors.newScheduledThreadPool(1);
        final Map<K, ?> map = mapSupplier.get();
        if (!map.isEmpty()) {
            throw new IllegalArgumentException("map must be empty");
        }
        this.source = (Map<K, TimedValue>)map;
    }
    
    private void expired(final TimedValue value) {
        this.remove(value.key);
        if (this.onExpired != null) {
            this.onExpired.accept(value.key, value.value);
        }
    }
    
    public void onExpired(final BiConsumer<K, V> consumer) {
        this.onExpired = consumer;
    }
    
    public void shutdown() {
        this.scheduler.shutdown();
    }
    
    @Override
    public int size() {
        synchronized (this.lock) {
            return this.source.size();
        }
    }
    
    @Override
    public boolean isEmpty() {
        synchronized (this.lock) {
            return this.source.isEmpty();
        }
    }
    
    @Override
    public boolean containsKey(final Object key) {
        synchronized (this.lock) {
            return this.source.containsKey(key);
        }
    }
    
    @Override
    public boolean containsValue(final Object value) {
        synchronized (this.lock) {
            for (final TimedValue v : this.source.values()) {
                if (Objects.equals(value, v.value)) {
                    return true;
                }
            }
            return false;
        }
    }
    
    @Override
    public V get(final Object key) {
        final TimedValue value;
        synchronized (this.lock) {
            value = this.source.get(key);
        }
        if (value == null) {
            return null;
        }
        value.updateLastAccessTime();
        value.updateRemoveTask();
        return value.value;
    }
    
    @Nullable
    @Override
    public V put(final K key, final V value) {
        final TimedValue timedValue = new TimedValue(key, value);
        final TimedValue old;
        synchronized (this.lock) {
            old = this.source.put(key, timedValue);
        }
        if (old != null) {
            old.close();
            return old.value;
        }
        return null;
    }
    
    @Override
    public V remove(final Object key) {
        final TimedValue timedValue;
        synchronized (this.lock) {
            timedValue = this.source.remove(key);
        }
        if (timedValue != null) {
            timedValue.close();
            return timedValue.value;
        }
        return null;
    }
    
    @Override
    public void putAll(@NotNull final Map<? extends K, ? extends V> m) {
        for (final Entry<? extends K, ? extends V> entry : m.entrySet()) {
            this.put(entry.getKey(), entry.getValue());
        }
    }
    
    @Override
    public void clear() {
        synchronized (this.lock) {
            this.source.values().forEach(TimedValue::close);
            this.source.clear();
        }
    }
    
    @NotNull
    @Override
    public Set<K> keySet() {
        synchronized (this.lock) {
            return this.source.keySet();
        }
    }
    
    @NotNull
    @Override
    public Collection<V> values() {
        synchronized (this.lock) {
            final List<V> list = new ArrayList<V>(this.size());
            for (final TimedValue value : this.source.values()) {
                list.add(value.value);
            }
            return Collections.unmodifiableCollection((Collection<? extends V>)list);
        }
    }
    
    @NotNull
    @Override
    public Set<Entry<K, V>> entrySet() {
        synchronized (this.lock) {
            final Set<Entry<K, V>> set = new HashSet<Entry<K, V>>();
            for (final Entry<K, TimedValue> entry : this.source.entrySet()) {
                set.add(Pair.of(entry.getKey(), entry.getValue().value));
            }
            return Collections.unmodifiableSet((Set<? extends Entry<K, V>>)set);
        }
    }
    
    @Override
    public void forEach(final BiConsumer<? super K, ? super V> action) {
        synchronized (this.lock) {
            for (final Entry<K, TimedValue> entry : this.source.entrySet()) {
                action.accept((Object)entry.getKey(), (Object)entry.getValue().value);
            }
        }
    }
    
    @Override
    public V getOrDefault(final Object key, final V defaultValue) {
        return super.getOrDefault(key, defaultValue);
    }
    
    @Override
    public void replaceAll(final BiFunction<? super K, ? super V, ? extends V> function) {
        Objects.requireNonNull(function);
        for (final Entry<K, TimedValue> entry : this.source.entrySet()) {
            K k;
            TimedValue v;
            try {
                k = entry.getKey();
                v = entry.getValue();
            }
            catch (final IllegalStateException ise) {
                throw new ConcurrentModificationException(ise);
            }
            final V result = (V)function.apply((Object)k, (Object)v.value);
            v.close();
            try {
                entry.setValue(new TimedValue(k, result));
            }
            catch (final IllegalStateException ise2) {
                throw new ConcurrentModificationException(ise2);
            }
        }
    }
    
    @Nullable
    @Override
    public V putIfAbsent(final K key, final V value) {
        return super.putIfAbsent(key, value);
    }
    
    @Override
    public boolean remove(final Object key, final Object value) {
        return super.remove(key, value);
    }
    
    @Override
    public boolean replace(final K key, final V oldValue, final V newValue) {
        return super.replace(key, oldValue, newValue);
    }
    
    @Nullable
    @Override
    public V replace(final K key, final V value) {
        return super.replace(key, value);
    }
    
    @Override
    public V computeIfAbsent(final K key, @NotNull final Function<? super K, ? extends V> mappingFunction) {
        return super.computeIfAbsent(key, mappingFunction);
    }
    
    @Override
    public V computeIfPresent(final K key, @NotNull final BiFunction<? super K, ? super V, ? extends V> remappingFunction) {
        return super.computeIfPresent(key, remappingFunction);
    }
    
    @Override
    public V compute(final K key, @NotNull final BiFunction<? super K, ? super V, ? extends V> remappingFunction) {
        return super.compute(key, remappingFunction);
    }
    
    @Override
    public V merge(final K key, @NotNull final V value, @NotNull final BiFunction<? super V, ? super V, ? extends V> remappingFunction) {
        return super.merge(key, value, remappingFunction);
    }
    
    private class TimedValue
    {
        private final K key;
        private V value;
        private long lastAccessTime;
        private ScheduledFuture<?> task;
        
        TimedValue(final K key, final V value) {
            this.key = key;
            this.value = value;
            this.updateLastAccessTime();
            this.updateRemoveTask();
        }
        
        void updateLastAccessTime() {
            synchronized (this) {
                this.lastAccessTime = System.currentTimeMillis();
            }
        }
        
        void updateRemoveTask() {
            synchronized (this) {
                if (this.task != null) {
                    this.task.cancel(false);
                }
                this.task = ExpiringSynchronizedMap.this.scheduler.schedule(this::expired, ExpiringSynchronizedMap.this.expiryDuration, TimeUnit.MILLISECONDS);
            }
        }
        
        void expired() {
            synchronized (this) {
                if (System.currentTimeMillis() - this.lastAccessTime > ExpiringSynchronizedMap.this.expiryDuration) {
                    ExpiringSynchronizedMap.this.expired(this);
                }
            }
        }
        
        void close() {
            synchronized (this) {
                if (this.task != null) {
                    this.task.cancel(false);
                }
                this.task = null;
            }
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            final TimedValue that = (TimedValue)o;
            return Objects.equals(this.value, that.value);
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(this.value);
        }
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.util;

import java.util.Collection;
import com.google.common.collect.ImmutableSet;
import java.util.Set;
import java.util.Map;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.Objects;
import java.util.Comparator;

public final class MapFactories
{
    private MapFactories() {
    }
    
    public static MapFactory unordered() {
        return DefaultFactory.UNORDERED;
    }
    
    public static MapFactory sorted(final Comparator<Object> comparator) {
        return new SortedMapFactory((Comparator)Objects.requireNonNull(comparator, "comparator"));
    }
    
    public static MapFactory sortedNatural() {
        return DefaultFactory.SORTED_NATURAL;
    }
    
    public static MapFactory insertionOrdered() {
        return DefaultFactory.INSERTION_ORDERED;
    }
    
    private enum DefaultFactory implements MapFactory
    {
        UNORDERED {
            @Override
            public <K, V> ConcurrentMap<K, V> create() {
                return new ConcurrentHashMap<K, V>();
            }
        }, 
        SORTED_NATURAL {
            @Override
            public <K, V> ConcurrentMap<K, V> create() {
                return new ConcurrentSkipListMap<K, V>();
            }
        }, 
        INSERTION_ORDERED {
            @Override
            public <K, V> ConcurrentMap<K, V> create() {
                return new SynchronizedWrapper<K, V>((Map)new LinkedHashMap());
            }
        };
    }
    
    private static final class SortedMapFactory implements MapFactory
    {
        private final Comparator<Object> comparator;
        
        private SortedMapFactory(final Comparator<Object> comparator) {
            this.comparator = comparator;
        }
        
        @Override
        public <K, V> ConcurrentMap<K, V> create() {
            return new ConcurrentSkipListMap<K, V>(this.comparator);
        }
        
        @Override
        public boolean equals(final Object obj) {
            return obj instanceof SortedMapFactory && this.comparator.equals(((SortedMapFactory)obj).comparator);
        }
        
        @Override
        public int hashCode() {
            return this.comparator.hashCode();
        }
        
        @Override
        public String toString() {
            return "SortedMapFactory{comparator=" + this.comparator + '}';
        }
    }
    
    private static class SynchronizedWrapper<K, V> implements ConcurrentMap<K, V>
    {
        private final Map<K, V> wrapped;
        
        private SynchronizedWrapper(final Map<K, V> wrapped) {
            this.wrapped = wrapped;
        }
        
        @Override
        public V putIfAbsent(final K k, final V v) {
            synchronized (this.wrapped) {
                if (this.wrapped.containsKey(k)) {
                    return this.wrapped.get(k);
                }
                this.wrapped.put(k, v);
            }
            return null;
        }
        
        @Override
        public boolean remove(final Object key, final Object expected) {
            synchronized (this.wrapped) {
                if (Objects.equals(expected, this.wrapped.get(key))) {
                    return this.wrapped.remove(key) != null;
                }
            }
            return false;
        }
        
        @Override
        public boolean replace(final K key, final V old, final V replace) {
            synchronized (this.wrapped) {
                if (Objects.equals(old, this.wrapped.get(key))) {
                    this.wrapped.put(key, replace);
                    return true;
                }
            }
            return false;
        }
        
        @Override
        public V replace(final K k, final V v) {
            synchronized (this.wrapped) {
                if (this.wrapped.containsKey(k)) {
                    return this.wrapped.put(k, v);
                }
            }
            return null;
        }
        
        @Override
        public int size() {
            synchronized (this.wrapped) {
                return this.wrapped.size();
            }
        }
        
        @Override
        public boolean isEmpty() {
            synchronized (this.wrapped) {
                return this.wrapped.isEmpty();
            }
        }
        
        @Override
        public boolean containsKey(final Object o) {
            synchronized (this.wrapped) {
                return this.wrapped.containsKey(o);
            }
        }
        
        @Override
        public boolean containsValue(final Object o) {
            synchronized (this.wrapped) {
                return this.wrapped.containsKey(o);
            }
        }
        
        @Override
        public V get(final Object o) {
            synchronized (this.wrapped) {
                return this.wrapped.get(o);
            }
        }
        
        @Override
        public V put(final K k, final V v) {
            synchronized (this.wrapped) {
                return this.wrapped.put(k, v);
            }
        }
        
        @Override
        public V remove(final Object o) {
            synchronized (this.wrapped) {
                return this.wrapped.remove(o);
            }
        }
        
        @Override
        public void putAll(final Map<? extends K, ? extends V> map) {
            synchronized (this.wrapped) {
                this.wrapped.putAll(map);
            }
        }
        
        @Override
        public void clear() {
            synchronized (this.wrapped) {
                this.wrapped.clear();
            }
        }
        
        @Override
        public Set<K> keySet() {
            synchronized (this.wrapped) {
                return (Set<K>)ImmutableSet.copyOf((Collection)this.wrapped.keySet());
            }
        }
        
        @Override
        public Collection<V> values() {
            synchronized (this.wrapped) {
                return (Collection<V>)ImmutableSet.copyOf((Collection)this.wrapped.values());
            }
        }
        
        @Override
        public Set<Map.Entry<K, V>> entrySet() {
            synchronized (this.wrapped) {
                return (Set<Map.Entry<K, V>>)ImmutableSet.copyOf((Collection)this.wrapped.entrySet());
            }
        }
        
        @Override
        public boolean equals(final Object obj) {
            if (obj == this) {
                return true;
            }
            synchronized (this.wrapped) {
                return this.wrapped.equals(obj);
            }
        }
        
        @Override
        public int hashCode() {
            synchronized (this.wrapped) {
                return this.wrapped.hashCode();
            }
        }
        
        @Override
        public String toString() {
            synchronized (this.wrapped) {
                return "SynchronizedWrapper{backing=" + this.wrapped.toString() + '}';
            }
        }
    }
}

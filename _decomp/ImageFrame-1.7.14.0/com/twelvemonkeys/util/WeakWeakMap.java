// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.util;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.AbstractSet;
import java.util.Set;
import java.util.Iterator;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.WeakHashMap;

public class WeakWeakMap<K, V> extends WeakHashMap<K, V>
{
    public WeakWeakMap() {
    }
    
    public WeakWeakMap(final int initialCapacity) {
        super(initialCapacity);
    }
    
    public WeakWeakMap(final int initialCapacity, final float loadFactor) {
        super(initialCapacity, loadFactor);
    }
    
    public WeakWeakMap(final Map<? extends K, ? extends V> m) {
        super(m);
    }
    
    @Override
    public V put(final K key, final V referent) {
        return super.put(key, (V)new WeakReference((T)referent));
    }
    
    @Override
    public V get(final Object key) {
        final WeakReference weakReference = super.get(key);
        return (V)((weakReference != null) ? weakReference.get() : null);
    }
    
    @Override
    public V remove(final Object key) {
        final WeakReference weakReference = super.remove(key);
        return (V)((weakReference != null) ? weakReference.get() : null);
    }
    
    @Override
    public boolean containsValue(final Object obj) {
        for (final V next : this.values()) {
            if (obj == next || (next != null && next.equals(obj))) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public void putAll(final Map<? extends K, ? extends V> map) {
        for (final Map.Entry entry : map.entrySet()) {
            this.put(entry.getKey(), entry.getValue());
        }
    }
    
    @Override
    public Set<Map.Entry<K, V>> entrySet() {
        return new AbstractSet<Map.Entry<K, V>>() {
            @Override
            public Iterator<Map.Entry<K, V>> iterator() {
                return new Iterator<Map.Entry<K, V>>() {
                    final Iterator<Map.Entry<K, WeakReference<V>>> iterator = WeakHashMap.this.entrySet().iterator();
                    
                    @Override
                    public boolean hasNext() {
                        return this.iterator.hasNext();
                    }
                    
                    @Override
                    public Map.Entry<K, V> next() {
                        return new Map.Entry<K, V>() {
                            final Map.Entry<K, WeakReference<V>> entry = Iterator.this.iterator.next();
                            
                            @Override
                            public K getKey() {
                                return this.entry.getKey();
                            }
                            
                            @Override
                            public V getValue() {
                                return this.entry.getValue().get();
                            }
                            
                            @Override
                            public V setValue(final V referent) {
                                final WeakReference<V> weakReference = this.entry.setValue(new WeakReference<V>(referent));
                                return (V)((weakReference != null) ? weakReference.get() : null);
                            }
                            
                            @Override
                            public boolean equals(final Object o) {
                                return this.entry.equals(o);
                            }
                            
                            @Override
                            public int hashCode() {
                                return this.entry.hashCode();
                            }
                            
                            @Override
                            public String toString() {
                                return this.entry.toString();
                            }
                        };
                    }
                    
                    @Override
                    public void remove() {
                        this.iterator.remove();
                    }
                };
            }
            
            @Override
            public int size() {
                return WeakWeakMap.this.size();
            }
        };
    }
    
    @Override
    public Collection<V> values() {
        return new AbstractCollection<V>() {
            @Override
            public Iterator<V> iterator() {
                return new Iterator<V>() {
                    Iterator<WeakReference<V>> iterator = WeakHashMap.this.values().iterator();
                    
                    @Override
                    public boolean hasNext() {
                        return this.iterator.hasNext();
                    }
                    
                    @Override
                    public V next() {
                        return this.iterator.next().get();
                    }
                    
                    @Override
                    public void remove() {
                        this.iterator.remove();
                    }
                };
            }
            
            @Override
            public int size() {
                return WeakWeakMap.this.size();
            }
        };
    }
}

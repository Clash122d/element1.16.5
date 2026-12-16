// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections;

import java.io.Serializable;
import java.util.Collection;
import java.util.Set;
import java.util.Iterator;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.LinkedHashMap;
import java.util.Map;

public final class IdentityMap<K, V> implements Map<K, V>
{
    private final LinkedHashMap<IdentityKey<K>, V> map;
    private transient Entry<K, V>[] entryArray;
    
    public static <K, V> IdentityMap<K, V> instantiateSequenced(final int size) {
        return new IdentityMap<K, V>(new LinkedHashMap<IdentityKey<K>, V>(size << 1, 0.6f));
    }
    
    private IdentityMap(final LinkedHashMap<IdentityKey<K>, V> underlyingMap) {
        this.entryArray = null;
        this.map = underlyingMap;
    }
    
    public static <K, V> Entry<K, V>[] concurrentEntries(final Map<K, V> map) {
        return ((IdentityMap)map).entryArray();
    }
    
    public static <K, V> void onEachKey(final Map<K, V> map, final Consumer<K> consumer) {
        final IdentityMap<K, V> identityMap = (IdentityMap)map;
        identityMap.map.forEach((kIdentityKey, v) -> consumer.accept(kIdentityKey.key));
    }
    
    @Override
    public void forEach(final BiConsumer<? super K, ? super V> action) {
        this.map.forEach((k, v) -> action.accept(k.key, v));
    }
    
    public Iterator<K> keyIterator() {
        return new KeyIterator<K>(this.map.keySet().iterator());
    }
    
    @Override
    public int size() {
        return this.map.size();
    }
    
    @Override
    public boolean isEmpty() {
        return this.map.isEmpty();
    }
    
    @Override
    public boolean containsKey(final Object key) {
        return this.map.containsKey(new IdentityKey(key));
    }
    
    @Override
    public boolean containsValue(final Object val) {
        throw new UnsupportedOperationException("Avoid this operation: does not perform well");
    }
    
    @Override
    public V get(final Object key) {
        return this.map.get(new IdentityKey(key));
    }
    
    @Override
    public V put(final K key, final V value) {
        this.entryArray = null;
        return this.map.put(new IdentityKey<K>(key), value);
    }
    
    @Override
    public V remove(final Object key) {
        this.entryArray = null;
        return this.map.remove(new IdentityKey(key));
    }
    
    @Override
    public void putAll(final Map<? extends K, ? extends V> otherMap) {
        for (final Entry<? extends K, ? extends V> entry : otherMap.entrySet()) {
            this.put(entry.getKey(), entry.getValue());
        }
    }
    
    @Override
    public void clear() {
        this.entryArray = null;
        this.map.clear();
    }
    
    @Override
    public Set<K> keySet() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public Collection<V> values() {
        return this.map.values();
    }
    
    @Override
    public Set<Entry<K, V>> entrySet() {
        final Set<Entry<K, V>> set = (Set<Entry<K, V>>)CollectionHelper.setOfSize(this.map.size());
        for (final Entry<IdentityKey<K>, V> entry : this.map.entrySet()) {
            set.add(new IdentityMapEntry<K, V>((K)entry.getKey().key, entry.getValue()));
        }
        return set;
    }
    
    public Entry<K, V>[] entryArray() {
        if (this.entryArray == null) {
            this.entryArray = new Entry[this.map.size()];
            final Iterator<Entry<IdentityKey<K>, V>> itr = this.map.entrySet().iterator();
            int i = 0;
            while (itr.hasNext()) {
                final Entry<IdentityKey<K>, V> me = itr.next();
                this.entryArray[i++] = new IdentityMapEntry<K, V>((K)me.getKey().key, me.getValue());
            }
        }
        return this.entryArray;
    }
    
    @Override
    public String toString() {
        return this.map.toString();
    }
    
    private static final class KeyIterator<K> implements Iterator<K>
    {
        private final Iterator<IdentityKey<K>> identityKeyIterator;
        
        private KeyIterator(final Iterator<IdentityKey<K>> iterator) {
            this.identityKeyIterator = iterator;
        }
        
        @Override
        public boolean hasNext() {
            return this.identityKeyIterator.hasNext();
        }
        
        @Override
        public K next() {
            return (K)this.identityKeyIterator.next().key;
        }
        
        @Override
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }
    
    private static final class IdentityMapEntry<K, V> implements Entry<K, V>
    {
        private final K key;
        private final V value;
        
        IdentityMapEntry(final K key, final V value) {
            this.key = key;
            this.value = value;
        }
        
        @Override
        public K getKey() {
            return this.key;
        }
        
        @Override
        public V getValue() {
            return this.value;
        }
        
        @Override
        public V setValue(final V value) {
            throw new UnsupportedOperationException();
        }
    }
    
    private static final class IdentityKey<K> implements Serializable
    {
        private final K key;
        
        IdentityKey(final K key) {
            this.key = key;
        }
        
        @Override
        public boolean equals(final Object other) {
            return other != null && this.key == ((IdentityKey)other).key;
        }
        
        @Override
        public int hashCode() {
            return System.identityHashCode(this.key);
        }
        
        @Override
        public String toString() {
            return this.key.toString();
        }
    }
}

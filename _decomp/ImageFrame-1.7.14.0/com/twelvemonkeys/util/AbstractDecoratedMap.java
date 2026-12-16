// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.util;

import java.util.AbstractSet;
import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.HashMap;
import java.util.Collection;
import java.util.Set;
import java.io.Serializable;
import java.util.Map;
import java.util.AbstractMap;

abstract class AbstractDecoratedMap<K, V> extends AbstractMap<K, V> implements Map<K, V>, Serializable, Cloneable
{
    protected Map<K, Entry<K, V>> entries;
    protected transient volatile int modCount;
    private transient volatile Set<Entry<K, V>> entrySet;
    private transient volatile Set<K> keySet;
    private transient volatile Collection<V> values;
    
    public AbstractDecoratedMap() {
        this((Map)new HashMap(), null);
    }
    
    public AbstractDecoratedMap(final Map<? extends K, ? extends V> map) {
        this((Map)new HashMap(), map);
    }
    
    public AbstractDecoratedMap(final Map<K, Entry<K, V>> entries, Map<? extends K, ? extends V> m) {
        this.entrySet = null;
        this.keySet = null;
        this.values = null;
        if (entries == null) {
            throw new IllegalArgumentException("backing == null");
        }
        Entry[] array = null;
        if (entries == m) {
            final Set<Entry<? extends K, ? extends V>> entrySet = m.entrySet();
            array = entrySet.toArray(new Entry[entrySet.size()]);
            m = null;
            entries.clear();
        }
        else if (!entries.isEmpty()) {
            throw new IllegalArgumentException("backing must be empty");
        }
        this.entries = entries;
        this.init();
        if (m != null) {
            this.putAll(m);
        }
        else if (array != null) {
            for (final Entry entry : array) {
                this.put((K)entry.getKey(), (V)entry.getValue());
            }
        }
    }
    
    protected void init() {
    }
    
    @Override
    public int size() {
        return this.entries.size();
    }
    
    @Override
    public void clear() {
        this.entries.clear();
        ++this.modCount;
        this.init();
    }
    
    @Override
    public boolean isEmpty() {
        return this.entries.isEmpty();
    }
    
    @Override
    public boolean containsKey(final Object o) {
        return this.entries.containsKey(o);
    }
    
    @Override
    public boolean containsValue(final Object obj) {
        for (final V next : this.values()) {
            if (next == obj || (next != null && next.equals(obj))) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public Collection<V> values() {
        final Collection<V> values = this.values;
        return (values != null) ? values : (this.values = new Values());
    }
    
    @Override
    public Set<Entry<K, V>> entrySet() {
        final Set<Entry<K, V>> entrySet = this.entrySet;
        return (entrySet != null) ? entrySet : (this.entrySet = new EntrySet());
    }
    
    @Override
    public Set<K> keySet() {
        final Set<K> keySet = this.keySet;
        return (keySet != null) ? keySet : (this.keySet = new KeySet());
    }
    
    @Override
    protected Object clone() throws CloneNotSupportedException {
        final AbstractDecoratedMap abstractDecoratedMap = (AbstractDecoratedMap)super.clone();
        abstractDecoratedMap.values = null;
        abstractDecoratedMap.entrySet = null;
        abstractDecoratedMap.keySet = null;
        return abstractDecoratedMap;
    }
    
    protected abstract Iterator<K> newKeyIterator();
    
    protected abstract Iterator<V> newValueIterator();
    
    protected abstract Iterator<Entry<K, V>> newEntryIterator();
    
    @Override
    public abstract V get(final Object p0);
    
    @Override
    public abstract V remove(final Object p0);
    
    @Override
    public abstract V put(final K p0, final V p1);
    
    Entry<K, V> createEntry(final K k, final V v) {
        return new BasicEntry<K, V>(k, v);
    }
    
    Entry<K, V> getEntry(final K k) {
        return this.entries.get(k);
    }
    
    protected Entry<K, V> removeEntry(final Entry<K, V> entry) {
        if (entry == null) {
            return null;
        }
        final Entry<K, V> entry2 = this.getEntry(entry.getKey());
        if (entry2 == entry || (entry2 != null && entry2.equals(entry))) {
            this.remove(entry.getKey());
            return entry;
        }
        return null;
    }
    
    protected class Values extends AbstractCollection<V>
    {
        @Override
        public Iterator<V> iterator() {
            return AbstractDecoratedMap.this.newValueIterator();
        }
        
        @Override
        public int size() {
            return AbstractDecoratedMap.this.size();
        }
        
        @Override
        public boolean contains(final Object o) {
            return AbstractDecoratedMap.this.containsValue(o);
        }
        
        @Override
        public void clear() {
            AbstractDecoratedMap.this.clear();
        }
    }
    
    protected class EntrySet extends AbstractSet<Entry<K, V>>
    {
        @Override
        public Iterator<Entry<K, V>> iterator() {
            return AbstractDecoratedMap.this.newEntryIterator();
        }
        
        @Override
        public boolean contains(final Object o) {
            if (!(o instanceof Entry)) {
                return false;
            }
            final Entry entry = (Entry)o;
            final Entry entry2 = AbstractDecoratedMap.this.entries.get(entry.getKey());
            return entry2 != null && entry2.equals(entry);
        }
        
        @Override
        public boolean remove(final Object o) {
            return o instanceof Entry && AbstractDecoratedMap.this.removeEntry((Entry<K, V>)o) != null;
        }
        
        @Override
        public int size() {
            return AbstractDecoratedMap.this.size();
        }
        
        @Override
        public void clear() {
            AbstractDecoratedMap.this.clear();
        }
    }
    
    protected class KeySet extends AbstractSet<K>
    {
        @Override
        public Iterator<K> iterator() {
            return AbstractDecoratedMap.this.newKeyIterator();
        }
        
        @Override
        public int size() {
            return AbstractDecoratedMap.this.size();
        }
        
        @Override
        public boolean contains(final Object o) {
            return AbstractDecoratedMap.this.containsKey(o);
        }
        
        @Override
        public boolean remove(final Object o) {
            return AbstractDecoratedMap.this.remove(o) != null;
        }
        
        @Override
        public void clear() {
            AbstractDecoratedMap.this.clear();
        }
    }
    
    static class BasicEntry<K, V> implements Entry<K, V>, Serializable
    {
        K mKey;
        V mValue;
        
        BasicEntry(final K mKey, final V mValue) {
            this.mKey = mKey;
            this.mValue = mValue;
        }
        
        protected void recordAccess(final Map<K, V> map) {
        }
        
        protected void recordRemoval(final Map<K, V> map) {
        }
        
        @Override
        public V getValue() {
            return this.mValue;
        }
        
        @Override
        public V setValue(final V mValue) {
            final V mValue2 = this.mValue;
            this.mValue = mValue;
            return mValue2;
        }
        
        @Override
        public K getKey() {
            return this.mKey;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (!(o instanceof Entry)) {
                return false;
            }
            final Entry entry = (Entry)o;
            final K mKey = this.mKey;
            final K key = entry.getKey();
            if (mKey == key || (mKey != null && mKey.equals(key))) {
                final V mValue = this.mValue;
                final V value = entry.getValue();
                if (mValue == value || (mValue != null && mValue.equals(value))) {
                    return true;
                }
            }
            return false;
        }
        
        @Override
        public int hashCode() {
            return ((this.mKey == null) ? 0 : this.mKey.hashCode()) ^ ((this.mValue == null) ? 0 : this.mValue.hashCode());
        }
        
        @Override
        public String toString() {
            return this.getKey() + "=" + this.getValue();
        }
    }
}

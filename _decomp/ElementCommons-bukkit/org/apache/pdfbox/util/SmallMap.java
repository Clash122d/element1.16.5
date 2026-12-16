// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.util;

import java.util.List;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Collections;
import java.util.Set;
import java.util.Iterator;
import java.util.Map;

public class SmallMap<K, V> implements Map<K, V>
{
    private Object[] mapArr;
    
    public SmallMap() {
    }
    
    public SmallMap(final Map<? extends K, ? extends V> initMap) {
        this.putAll(initMap);
    }
    
    private int findKey(final Object key) {
        if (this.isEmpty() || key == null) {
            return -1;
        }
        for (int aIdx = 0; aIdx < this.mapArr.length; aIdx += 2) {
            if (key.equals(this.mapArr[aIdx])) {
                return aIdx;
            }
        }
        return -1;
    }
    
    private int findValue(final Object value) {
        if (this.isEmpty() || value == null) {
            return -1;
        }
        for (int aIdx = 1; aIdx < this.mapArr.length; aIdx += 2) {
            if (value.equals(this.mapArr[aIdx])) {
                return aIdx;
            }
        }
        return -1;
    }
    
    @Override
    public int size() {
        return (this.mapArr == null) ? 0 : (this.mapArr.length >> 1);
    }
    
    @Override
    public boolean isEmpty() {
        return this.mapArr == null || this.mapArr.length == 0;
    }
    
    @Override
    public boolean containsKey(final Object key) {
        return this.findKey(key) >= 0;
    }
    
    @Override
    public boolean containsValue(final Object value) {
        return this.findValue(value) >= 0;
    }
    
    @Override
    public V get(final Object key) {
        final int kIdx = this.findKey(key);
        return (V)((kIdx < 0) ? null : this.mapArr[kIdx + 1]);
    }
    
    @Override
    public V put(final K key, final V value) {
        if (key == null || value == null) {
            throw new NullPointerException("Key or value must not be null.");
        }
        if (this.mapArr == null) {
            this.mapArr = new Object[] { key, value };
            return null;
        }
        final int kIdx = this.findKey(key);
        if (kIdx < 0) {
            final int oldLen = this.mapArr.length;
            final Object[] newMapArr = new Object[oldLen + 2];
            System.arraycopy(this.mapArr, 0, newMapArr, 0, oldLen);
            newMapArr[oldLen] = key;
            newMapArr[oldLen + 1] = value;
            this.mapArr = newMapArr;
            return null;
        }
        final V oldValue = (V)this.mapArr[kIdx + 1];
        this.mapArr[kIdx + 1] = value;
        return oldValue;
    }
    
    @Override
    public V remove(final Object key) {
        final int kIdx = this.findKey(key);
        if (kIdx < 0) {
            return null;
        }
        final V oldValue = (V)this.mapArr[kIdx + 1];
        final int oldLen = this.mapArr.length;
        if (oldLen == 2) {
            this.mapArr = null;
        }
        else {
            final Object[] newMapArr = new Object[oldLen - 2];
            System.arraycopy(this.mapArr, 0, newMapArr, 0, kIdx);
            System.arraycopy(this.mapArr, kIdx + 2, newMapArr, kIdx, oldLen - kIdx - 2);
            this.mapArr = newMapArr;
        }
        return oldValue;
    }
    
    @Override
    public final void putAll(final Map<? extends K, ? extends V> otherMap) {
        if (this.mapArr == null || this.mapArr.length == 0) {
            this.mapArr = new Object[otherMap.size() << 1];
            int aIdx = 0;
            for (final Entry<? extends K, ? extends V> entry : otherMap.entrySet()) {
                if (entry.getKey() == null || entry.getValue() == null) {
                    throw new NullPointerException("Key or value must not be null.");
                }
                this.mapArr[aIdx++] = entry.getKey();
                this.mapArr[aIdx++] = entry.getValue();
            }
        }
        else {
            final int oldLen = this.mapArr.length;
            Object[] newMapArr = new Object[oldLen + (otherMap.size() << 1)];
            System.arraycopy(this.mapArr, 0, newMapArr, 0, oldLen);
            int newIdx = oldLen;
            for (final Entry<? extends K, ? extends V> entry2 : otherMap.entrySet()) {
                if (entry2.getKey() == null || entry2.getValue() == null) {
                    throw new NullPointerException("Key or value must not be null.");
                }
                final int existKeyIdx = this.findKey(entry2.getKey());
                if (existKeyIdx >= 0) {
                    newMapArr[existKeyIdx + 1] = entry2.getValue();
                }
                else {
                    newMapArr[newIdx++] = entry2.getKey();
                    newMapArr[newIdx++] = entry2.getValue();
                }
            }
            if (newIdx < newMapArr.length) {
                final Object[] reducedMapArr = new Object[newIdx];
                System.arraycopy(newMapArr, 0, reducedMapArr, 0, newIdx);
                newMapArr = reducedMapArr;
            }
            this.mapArr = newMapArr;
        }
    }
    
    @Override
    public void clear() {
        this.mapArr = null;
    }
    
    @Override
    public Set<K> keySet() {
        if (this.isEmpty()) {
            return Collections.emptySet();
        }
        final Set<K> keys = new LinkedHashSet<K>();
        for (int kIdx = 0; kIdx < this.mapArr.length; kIdx += 2) {
            keys.add((K)this.mapArr[kIdx]);
        }
        return Collections.unmodifiableSet((Set<? extends K>)keys);
    }
    
    @Override
    public Collection<V> values() {
        if (this.isEmpty()) {
            return (Collection<V>)Collections.emptySet();
        }
        final List<V> values = new ArrayList<V>(this.mapArr.length >> 1);
        for (int vIdx = 1; vIdx < this.mapArr.length; vIdx += 2) {
            values.add((V)this.mapArr[vIdx]);
        }
        return (Collection<V>)Collections.unmodifiableList((List<?>)values);
    }
    
    @Override
    public Set<Entry<K, V>> entrySet() {
        if (this.isEmpty()) {
            return Collections.emptySet();
        }
        final Set<Entry<K, V>> entries = new LinkedHashSet<Entry<K, V>>();
        for (int kIdx = 0; kIdx < this.mapArr.length; kIdx += 2) {
            entries.add(new SmallMapEntry(kIdx));
        }
        return Collections.unmodifiableSet((Set<? extends Entry<K, V>>)entries);
    }
    
    private class SmallMapEntry implements Entry<K, V>
    {
        private final int keyIdx;
        
        SmallMapEntry(final int keyInMapIdx) {
            this.keyIdx = keyInMapIdx;
        }
        
        @Override
        public K getKey() {
            return (K)SmallMap.this.mapArr[this.keyIdx];
        }
        
        @Override
        public V getValue() {
            return (V)SmallMap.this.mapArr[this.keyIdx + 1];
        }
        
        @Override
        public V setValue(final V value) {
            if (value == null) {
                throw new NullPointerException("Key or value must not be null.");
            }
            final V oldValue = this.getValue();
            SmallMap.this.mapArr[this.keyIdx + 1] = value;
            return oldValue;
        }
        
        @Override
        public int hashCode() {
            return this.getKey().hashCode();
        }
        
        @Override
        public boolean equals(final Object obj) {
            if (!(obj instanceof SmallMapEntry)) {
                return false;
            }
            final SmallMapEntry other = (SmallMapEntry)obj;
            return this.getKey().equals(other.getKey()) && this.getValue().equals(other.getValue());
        }
    }
}

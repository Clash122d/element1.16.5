// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.util;

import java.util.List;
import java.util.ArrayList;
import java.util.NoSuchElementException;
import java.util.Iterator;
import java.util.Arrays;

public class ObjectMap<K, V> implements Iterable<Entry<K, V>>
{
    static final Object dummy;
    public int size;
    K[] keyTable;
    V[] valueTable;
    float loadFactor;
    int threshold;
    protected int shift;
    protected int mask;
    
    public ObjectMap() {
        this(51, 0.8f);
    }
    
    public ObjectMap(final int initialCapacity) {
        this(initialCapacity, 0.8f);
    }
    
    public ObjectMap(final int initialCapacity, final float loadFactor) {
        if (loadFactor <= 0.0f || loadFactor >= 1.0f) {
            throw new IllegalArgumentException("loadFactor must be > 0 and < 1: " + loadFactor);
        }
        this.loadFactor = loadFactor;
        final int tableSize = tableSize(initialCapacity, loadFactor);
        this.threshold = (int)(tableSize * loadFactor);
        this.mask = tableSize - 1;
        this.shift = Long.numberOfLeadingZeros(this.mask);
        this.keyTable = (K[])new Object[tableSize];
        this.valueTable = (V[])new Object[tableSize];
    }
    
    public ObjectMap(final ObjectMap<? extends K, ? extends V> map) {
        this((int)(map.keyTable.length * map.loadFactor), map.loadFactor);
        System.arraycopy(map.keyTable, 0, this.keyTable, 0, map.keyTable.length);
        System.arraycopy(map.valueTable, 0, this.valueTable, 0, map.valueTable.length);
        this.size = map.size;
    }
    
    protected int place(final K item) {
        return (int)(item.hashCode() * -7046029254386353131L >>> this.shift);
    }
    
    int locateKey(final K key) {
        if (key == null) {
            throw new IllegalArgumentException("key cannot be null.");
        }
        final K[] keyTable = this.keyTable;
        int i = this.place(key);
        while (true) {
            final K other = keyTable[i];
            if (other == null) {
                return -(i + 1);
            }
            if (other.equals(key)) {
                return i;
            }
            i = (i + 1 & this.mask);
        }
    }
    
    @Null
    public V put(final K key, @Null final V value) {
        int i = this.locateKey(key);
        if (i >= 0) {
            final V oldValue = this.valueTable[i];
            this.valueTable[i] = value;
            return oldValue;
        }
        i = -(i + 1);
        this.keyTable[i] = key;
        this.valueTable[i] = value;
        if (++this.size >= this.threshold) {
            this.resize(this.keyTable.length << 1);
        }
        return null;
    }
    
    public void putAll(final ObjectMap<? extends K, ? extends V> map) {
        this.ensureCapacity(map.size);
        final K[] keyTable = (K[])map.keyTable;
        final V[] valueTable = (V[])map.valueTable;
        for (int i = 0, n = keyTable.length; i < n; ++i) {
            final K key = keyTable[i];
            if (key != null) {
                this.put(key, valueTable[i]);
            }
        }
    }
    
    private void putResize(final K key, @Null final V value) {
        K[] keyTable;
        int i;
        for (keyTable = this.keyTable, i = this.place(key); keyTable[i] != null; i = (i + 1 & this.mask)) {}
        keyTable[i] = key;
        this.valueTable[i] = value;
    }
    
    @Null
    public <T extends K> V get(final T key) {
        int i = this.place(key);
        while (true) {
            final K other = this.keyTable[i];
            if (other == null) {
                return null;
            }
            if (other.equals(key)) {
                return this.valueTable[i];
            }
            i = (i + 1 & this.mask);
        }
    }
    
    public V get(final K key, @Null final V defaultValue) {
        int i = this.place(key);
        while (true) {
            final K other = this.keyTable[i];
            if (other == null) {
                return defaultValue;
            }
            if (other.equals(key)) {
                return this.valueTable[i];
            }
            i = (i + 1 & this.mask);
        }
    }
    
    @Null
    public V remove(K key) {
        int i = this.locateKey(key);
        if (i < 0) {
            return null;
        }
        final K[] keyTable = this.keyTable;
        final V[] valueTable = this.valueTable;
        final V oldValue = valueTable[i];
        for (int mask = this.mask, next = i + 1 & mask; (key = keyTable[next]) != null; next = (next + 1 & mask)) {
            final int placement = this.place(key);
            if ((next - placement & mask) > (i - placement & mask)) {
                keyTable[i] = key;
                valueTable[i] = valueTable[next];
                i = next;
            }
        }
        keyTable[i] = null;
        valueTable[i] = null;
        --this.size;
        return oldValue;
    }
    
    public boolean notEmpty() {
        return this.size > 0;
    }
    
    public boolean isEmpty() {
        return this.size == 0;
    }
    
    public void shrink(final int maximumCapacity) {
        if (maximumCapacity < 0) {
            throw new IllegalArgumentException("maximumCapacity must be >= 0: " + maximumCapacity);
        }
        final int tableSize = tableSize(maximumCapacity, this.loadFactor);
        if (this.keyTable.length > tableSize) {
            this.resize(tableSize);
        }
    }
    
    public void clear(final int maximumCapacity) {
        final int tableSize = tableSize(maximumCapacity, this.loadFactor);
        if (this.keyTable.length <= tableSize) {
            this.clear();
            return;
        }
        this.size = 0;
        this.resize(tableSize);
    }
    
    public void clear() {
        if (this.size == 0) {
            return;
        }
        this.size = 0;
        Arrays.fill(this.keyTable, null);
        Arrays.fill(this.valueTable, null);
    }
    
    public boolean containsValue(@Null final Object value, final boolean identity) {
        final V[] valueTable = this.valueTable;
        if (value == null) {
            final K[] keyTable = this.keyTable;
            for (int i = valueTable.length - 1; i >= 0; --i) {
                if (keyTable[i] != null && valueTable[i] == null) {
                    return true;
                }
            }
        }
        else if (identity) {
            for (int j = valueTable.length - 1; j >= 0; --j) {
                if (valueTable[j] == value) {
                    return true;
                }
            }
        }
        else {
            for (int j = valueTable.length - 1; j >= 0; --j) {
                if (value.equals(valueTable[j])) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public boolean containsKey(final K key) {
        return this.locateKey(key) >= 0;
    }
    
    @Null
    public K findKey(@Null final Object value, final boolean identity) {
        final V[] valueTable = this.valueTable;
        if (value == null) {
            final K[] keyTable = this.keyTable;
            for (int i = valueTable.length - 1; i >= 0; --i) {
                if (keyTable[i] != null && valueTable[i] == null) {
                    return keyTable[i];
                }
            }
        }
        else if (identity) {
            for (int j = valueTable.length - 1; j >= 0; --j) {
                if (valueTable[j] == value) {
                    return this.keyTable[j];
                }
            }
        }
        else {
            for (int j = valueTable.length - 1; j >= 0; --j) {
                if (value.equals(valueTable[j])) {
                    return this.keyTable[j];
                }
            }
        }
        return null;
    }
    
    public void ensureCapacity(final int additionalCapacity) {
        final int tableSize = tableSize(this.size + additionalCapacity, this.loadFactor);
        if (this.keyTable.length < tableSize) {
            this.resize(tableSize);
        }
    }
    
    final void resize(final int newSize) {
        final int oldCapacity = this.keyTable.length;
        this.threshold = (int)(newSize * this.loadFactor);
        this.mask = newSize - 1;
        this.shift = Long.numberOfLeadingZeros(this.mask);
        final K[] oldKeyTable = this.keyTable;
        final V[] oldValueTable = this.valueTable;
        this.keyTable = (K[])new Object[newSize];
        this.valueTable = (V[])new Object[newSize];
        if (this.size > 0) {
            for (int i = 0; i < oldCapacity; ++i) {
                final K key = oldKeyTable[i];
                if (key != null) {
                    this.putResize(key, oldValueTable[i]);
                }
            }
        }
    }
    
    @Override
    public int hashCode() {
        int h = this.size;
        final K[] keyTable = this.keyTable;
        final V[] valueTable = this.valueTable;
        for (int i = 0, n = keyTable.length; i < n; ++i) {
            final K key = keyTable[i];
            if (key != null) {
                h += key.hashCode();
                final V value = valueTable[i];
                if (value != null) {
                    h += value.hashCode();
                }
            }
        }
        return h;
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ObjectMap)) {
            return false;
        }
        final ObjectMap other = (ObjectMap)obj;
        if (other.size != this.size) {
            return false;
        }
        final K[] keyTable = this.keyTable;
        final V[] valueTable = this.valueTable;
        for (int i = 0, n = keyTable.length; i < n; ++i) {
            final K key = keyTable[i];
            if (key != null) {
                final V value = valueTable[i];
                if (value == null) {
                    if (other.get(key, ObjectMap.dummy) != null) {
                        return false;
                    }
                }
                else if (!value.equals(other.get(key))) {
                    return false;
                }
            }
        }
        return true;
    }
    
    public boolean equalsIdentity(@Null final Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ObjectMap)) {
            return false;
        }
        final ObjectMap other = (ObjectMap)obj;
        if (other.size != this.size) {
            return false;
        }
        final K[] keyTable = this.keyTable;
        final V[] valueTable = this.valueTable;
        for (int i = 0, n = keyTable.length; i < n; ++i) {
            final K key = keyTable[i];
            if (key != null && valueTable[i] != other.get(key, ObjectMap.dummy)) {
                return false;
            }
        }
        return true;
    }
    
    public String toString(final String separator) {
        return this.toString(separator, false);
    }
    
    @Override
    public String toString() {
        return this.toString(", ", true);
    }
    
    private String toString(final String separator, final boolean braces) {
        if (this.size == 0) {
            return braces ? "{}" : "";
        }
        final StringBuilder buffer = new StringBuilder(32);
        if (braces) {
            buffer.append('{');
        }
        final K[] keyTable = this.keyTable;
        final V[] valueTable = this.valueTable;
        int i = keyTable.length;
        while (i-- > 0) {
            final K key = keyTable[i];
            if (key == null) {
                continue;
            }
            buffer.append((key == this) ? "(this)" : key);
            buffer.append('=');
            final V value = valueTable[i];
            buffer.append((value == this) ? "(this)" : value);
            break;
        }
        while (i-- > 0) {
            final K key = keyTable[i];
            if (key == null) {
                continue;
            }
            buffer.append(separator);
            buffer.append((key == this) ? "(this)" : key);
            buffer.append('=');
            final V value = valueTable[i];
            buffer.append((value == this) ? "(this)" : value);
        }
        if (braces) {
            buffer.append('}');
        }
        return buffer.toString();
    }
    
    @Override
    public Entries<K, V> iterator() {
        return this.entries();
    }
    
    public Entries<K, V> entries() {
        return new Entries<K, V>(this);
    }
    
    public Values<V> values() {
        return new Values<V>(this);
    }
    
    public Keys<K> keys() {
        return new Keys<K>(this);
    }
    
    public static int tableSize(final int capacity, final float loadFactor) {
        if (capacity < 0) {
            throw new IllegalArgumentException("capacity must be >= 0: " + capacity);
        }
        final int tableSize = nextPowerOfTwo(Math.max(2, (int)Math.ceil(capacity / loadFactor)));
        if (tableSize > 1073741824) {
            throw new IllegalArgumentException("The required capacity is too large: " + capacity);
        }
        return tableSize;
    }
    
    public static int nextPowerOfTwo(int value) {
        if (value == 0) {
            return 1;
        }
        value = (--value | value >> 1);
        value |= value >> 2;
        value |= value >> 4;
        value |= value >> 8;
        value |= value >> 16;
        return value + 1;
    }
    
    static {
        dummy = new Object();
    }
    
    public static class Entry<K, V>
    {
        public K key;
        @Null
        public V value;
        
        @Override
        public String toString() {
            return this.key + "=" + this.value;
        }
    }
    
    private abstract static class MapIterator<K, V, I> implements Iterable<I>, Iterator<I>
    {
        public boolean hasNext;
        final ObjectMap<K, V> map;
        int nextIndex;
        int currentIndex;
        boolean valid;
        
        public MapIterator(final ObjectMap<K, V> map) {
            this.valid = true;
            this.map = map;
            this.reset();
        }
        
        public void reset() {
            this.currentIndex = -1;
            this.nextIndex = -1;
            this.findNextIndex();
        }
        
        void findNextIndex() {
            final K[] keyTable = this.map.keyTable;
            final int n = keyTable.length;
            while (++this.nextIndex < n) {
                if (keyTable[this.nextIndex] != null) {
                    this.hasNext = true;
                    return;
                }
            }
            this.hasNext = false;
        }
        
        @Override
        public void remove() {
            int i = this.currentIndex;
            if (i < 0) {
                throw new IllegalStateException("next must be called before remove.");
            }
            final K[] keyTable = this.map.keyTable;
            final V[] valueTable = this.map.valueTable;
            K key;
            for (int mask = this.map.mask, next = i + 1 & mask; (key = keyTable[next]) != null; next = (next + 1 & mask)) {
                final int placement = this.map.place(key);
                if ((next - placement & mask) > (i - placement & mask)) {
                    keyTable[i] = key;
                    valueTable[i] = valueTable[next];
                    i = next;
                }
            }
            keyTable[i] = null;
            valueTable[i] = null;
            final ObjectMap<K, V> map = this.map;
            --map.size;
            if (i != this.currentIndex) {
                --this.nextIndex;
            }
            this.currentIndex = -1;
        }
    }
    
    public static class Entries<K, V> extends MapIterator<K, V, Entry<K, V>>
    {
        Entry<K, V> entry;
        
        public Entries(final ObjectMap<K, V> map) {
            super(map);
            this.entry = new Entry<K, V>();
        }
        
        @Override
        public Entry<K, V> next() {
            if (!this.hasNext) {
                throw new NoSuchElementException();
            }
            final K[] keyTable = (K[])this.map.keyTable;
            this.entry.key = keyTable[this.nextIndex];
            this.entry.value = (V)this.map.valueTable[this.nextIndex];
            this.currentIndex = this.nextIndex;
            this.findNextIndex();
            return this.entry;
        }
        
        @Override
        public boolean hasNext() {
            return this.hasNext;
        }
        
        @Override
        public Entries<K, V> iterator() {
            return this;
        }
    }
    
    public static class Values<V> extends MapIterator<Object, V, V>
    {
        public Values(final ObjectMap<?, V> map) {
            super(map);
        }
        
        @Override
        public boolean hasNext() {
            return this.hasNext;
        }
        
        @Null
        @Override
        public V next() {
            if (!this.hasNext) {
                throw new NoSuchElementException();
            }
            final V value = (V)this.map.valueTable[this.nextIndex];
            this.currentIndex = this.nextIndex;
            this.findNextIndex();
            return value;
        }
        
        @Override
        public Values<V> iterator() {
            return this;
        }
        
        public ArrayList<V> toList() {
            return this.toList(new ArrayList<V>(this.map.size));
        }
        
        public <T extends List<V>> T toList(final T array) {
            while (this.hasNext) {
                array.add(this.next());
            }
            return array;
        }
    }
    
    public static class Keys<K> extends MapIterator<K, Object, K>
    {
        public Keys(final ObjectMap<K, ?> map) {
            super(map);
        }
        
        @Override
        public boolean hasNext() {
            return this.hasNext;
        }
        
        @Override
        public K next() {
            if (!this.hasNext) {
                throw new NoSuchElementException();
            }
            final K key = (K)this.map.keyTable[this.nextIndex];
            this.currentIndex = this.nextIndex;
            this.findNextIndex();
            return key;
        }
        
        @Override
        public Keys<K> iterator() {
            return this;
        }
        
        public ArrayList<K> toList() {
            return this.toList(new ArrayList<K>(this.map.size));
        }
        
        public <T extends List<K>> T toList(final T array) {
            while (this.hasNext) {
                array.add(this.next());
            }
            return array;
        }
    }
}

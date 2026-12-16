// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.util;

import java.util.List;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.KryoException;
import java.util.NoSuchElementException;
import java.util.Iterator;
import java.util.Arrays;

public class ObjectIntMap<K> implements Iterable<Entry<K>>
{
    public int size;
    K[] keyTable;
    int[] valueTable;
    float loadFactor;
    int threshold;
    protected int shift;
    protected int mask;
    
    public ObjectIntMap() {
        this(51, 0.8f);
    }
    
    public ObjectIntMap(final int initialCapacity) {
        this(initialCapacity, 0.8f);
    }
    
    public ObjectIntMap(final int initialCapacity, final float loadFactor) {
        if (loadFactor <= 0.0f || loadFactor >= 1.0f) {
            throw new IllegalArgumentException("loadFactor must be > 0 and < 1: " + loadFactor);
        }
        this.loadFactor = loadFactor;
        final int tableSize = ObjectMap.tableSize(initialCapacity, loadFactor);
        this.threshold = (int)(tableSize * loadFactor);
        this.mask = tableSize - 1;
        this.shift = Long.numberOfLeadingZeros(this.mask);
        this.keyTable = (K[])new Object[tableSize];
        this.valueTable = new int[tableSize];
    }
    
    public ObjectIntMap(final ObjectIntMap<? extends K> map) {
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
    
    public void put(final K key, final int value) {
        int i = this.locateKey(key);
        if (i >= 0) {
            this.valueTable[i] = value;
            return;
        }
        i = -(i + 1);
        this.keyTable[i] = key;
        this.valueTable[i] = value;
        if (++this.size >= this.threshold) {
            this.resize(this.keyTable.length << 1);
        }
    }
    
    public void putAll(final ObjectIntMap<? extends K> map) {
        this.ensureCapacity(map.size);
        final K[] keyTable = (K[])map.keyTable;
        final int[] valueTable = map.valueTable;
        for (int i = 0, n = keyTable.length; i < n; ++i) {
            final K key = keyTable[i];
            if (key != null) {
                this.put(key, valueTable[i]);
            }
        }
    }
    
    private void putResize(final K key, final int value) {
        K[] keyTable;
        int i;
        for (keyTable = this.keyTable, i = this.place(key); keyTable[i] != null; i = (i + 1 & this.mask)) {}
        keyTable[i] = key;
        this.valueTable[i] = value;
    }
    
    public int get(final K key, final int defaultValue) {
        final int i = this.locateKey(key);
        return (i < 0) ? defaultValue : this.valueTable[i];
    }
    
    public int getAndIncrement(final K key, final int defaultValue, final int increment) {
        int i = this.locateKey(key);
        if (i >= 0) {
            final int oldValue = this.valueTable[i];
            final int[] valueTable = this.valueTable;
            final int n = i;
            valueTable[n] += increment;
            return oldValue;
        }
        i = -(i + 1);
        this.keyTable[i] = key;
        this.valueTable[i] = defaultValue + increment;
        if (++this.size >= this.threshold) {
            this.resize(this.keyTable.length << 1);
        }
        return defaultValue;
    }
    
    public int remove(K key, final int defaultValue) {
        int i = this.locateKey(key);
        if (i < 0) {
            return defaultValue;
        }
        final K[] keyTable = this.keyTable;
        final int[] valueTable = this.valueTable;
        final int oldValue = valueTable[i];
        for (int mask = this.mask, next = i + 1 & mask; (key = keyTable[next]) != null; next = (next + 1 & mask)) {
            final int placement = this.place(key);
            if ((next - placement & mask) > (i - placement & mask)) {
                keyTable[i] = key;
                valueTable[i] = valueTable[next];
                i = next;
            }
        }
        keyTable[i] = null;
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
        final int tableSize = ObjectMap.tableSize(maximumCapacity, this.loadFactor);
        if (this.keyTable.length > tableSize) {
            this.resize(tableSize);
        }
    }
    
    public void clear(final int maximumCapacity) {
        final int tableSize = ObjectMap.tableSize(maximumCapacity, this.loadFactor);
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
    }
    
    public boolean containsValue(final int value) {
        final K[] keyTable = this.keyTable;
        final int[] valueTable = this.valueTable;
        for (int i = valueTable.length - 1; i >= 0; --i) {
            if (keyTable[i] != null && valueTable[i] == value) {
                return true;
            }
        }
        return false;
    }
    
    public boolean containsKey(final K key) {
        return this.locateKey(key) >= 0;
    }
    
    @Null
    public K findKey(final int value) {
        final K[] keyTable = this.keyTable;
        final int[] valueTable = this.valueTable;
        for (int i = valueTable.length - 1; i >= 0; --i) {
            final K key = keyTable[i];
            if (key != null && valueTable[i] == value) {
                return key;
            }
        }
        return null;
    }
    
    public void ensureCapacity(final int additionalCapacity) {
        final int tableSize = ObjectMap.tableSize(this.size + additionalCapacity, this.loadFactor);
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
        final int[] oldValueTable = this.valueTable;
        this.keyTable = (K[])new Object[newSize];
        this.valueTable = new int[newSize];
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
        final int[] valueTable = this.valueTable;
        for (int i = 0, n = keyTable.length; i < n; ++i) {
            final K key = keyTable[i];
            if (key != null) {
                h += key.hashCode() + valueTable[i];
            }
        }
        return h;
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ObjectIntMap)) {
            return false;
        }
        final ObjectIntMap other = (ObjectIntMap)obj;
        if (other.size != this.size) {
            return false;
        }
        final K[] keyTable = this.keyTable;
        final int[] valueTable = this.valueTable;
        for (int i = 0, n = keyTable.length; i < n; ++i) {
            final K key = keyTable[i];
            if (key != null) {
                final int otherValue = other.get(key, 0);
                if (otherValue == 0 && !other.containsKey(key)) {
                    return false;
                }
                if (otherValue != valueTable[i]) {
                    return false;
                }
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
        final int[] valueTable = this.valueTable;
        int i = keyTable.length;
        while (i-- > 0) {
            final K key = keyTable[i];
            if (key == null) {
                continue;
            }
            buffer.append(key);
            buffer.append('=');
            buffer.append(valueTable[i]);
            break;
        }
        while (i-- > 0) {
            final K key = keyTable[i];
            if (key == null) {
                continue;
            }
            buffer.append(separator);
            buffer.append(key);
            buffer.append('=');
            buffer.append(valueTable[i]);
        }
        if (braces) {
            buffer.append('}');
        }
        return buffer.toString();
    }
    
    @Override
    public Entries<K> iterator() {
        return this.entries();
    }
    
    public Entries<K> entries() {
        return new Entries<K>(this);
    }
    
    public Values values() {
        return new Values(this);
    }
    
    public Keys<K> keys() {
        return new Keys<K>(this);
    }
    
    public static class Entry<K>
    {
        public K key;
        public int value;
        
        @Override
        public String toString() {
            return this.key + "=" + this.value;
        }
    }
    
    private static class MapIterator<K>
    {
        public boolean hasNext;
        final ObjectIntMap<K> map;
        int nextIndex;
        int currentIndex;
        boolean valid;
        
        public MapIterator(final ObjectIntMap<K> map) {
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
        
        public void remove() {
            int i = this.currentIndex;
            if (i < 0) {
                throw new IllegalStateException("next must be called before remove.");
            }
            final K[] keyTable = this.map.keyTable;
            final int[] valueTable = this.map.valueTable;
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
            final ObjectIntMap<K> map = this.map;
            --map.size;
            if (i != this.currentIndex) {
                --this.nextIndex;
            }
            this.currentIndex = -1;
        }
    }
    
    public static class Entries<K> extends MapIterator<K> implements Iterable<Entry<K>>, Iterator<Entry<K>>
    {
        Entry<K> entry;
        
        public Entries(final ObjectIntMap<K> map) {
            super(map);
            this.entry = new Entry<K>();
        }
        
        @Override
        public Entry<K> next() {
            if (!this.hasNext) {
                throw new NoSuchElementException();
            }
            if (!this.valid) {
                throw new KryoException("#iterator() cannot be used nested.");
            }
            final K[] keyTable = this.map.keyTable;
            this.entry.key = keyTable[this.nextIndex];
            this.entry.value = this.map.valueTable[this.nextIndex];
            this.currentIndex = this.nextIndex;
            this.findNextIndex();
            return this.entry;
        }
        
        @Override
        public boolean hasNext() {
            if (!this.valid) {
                throw new KryoException("#iterator() cannot be used nested.");
            }
            return this.hasNext;
        }
        
        @Override
        public Entries<K> iterator() {
            return this;
        }
    }
    
    public static class Values extends MapIterator<Object>
    {
        public Values(final ObjectIntMap<?> map) {
            super(map);
        }
        
        public boolean hasNext() {
            if (!this.valid) {
                throw new KryoException("#iterator() cannot be used nested.");
            }
            return this.hasNext;
        }
        
        public int next() {
            if (!this.hasNext) {
                throw new NoSuchElementException();
            }
            if (!this.valid) {
                throw new KryoException("#iterator() cannot be used nested.");
            }
            final int value = this.map.valueTable[this.nextIndex];
            this.currentIndex = this.nextIndex;
            this.findNextIndex();
            return value;
        }
        
        public Values iterator() {
            return this;
        }
        
        public IntArray toArray() {
            final IntArray array = new IntArray(true, this.map.size);
            while (this.hasNext) {
                array.add(this.next());
            }
            return array;
        }
        
        public IntArray toArray(final IntArray array) {
            while (this.hasNext) {
                array.add(this.next());
            }
            return array;
        }
    }
    
    public static class Keys<K> extends MapIterator<K> implements Iterable<K>, Iterator<K>
    {
        public Keys(final ObjectIntMap<K> map) {
            super(map);
        }
        
        @Override
        public boolean hasNext() {
            if (!this.valid) {
                throw new KryoException("#iterator() cannot be used nested.");
            }
            return this.hasNext;
        }
        
        @Override
        public K next() {
            if (!this.hasNext) {
                throw new NoSuchElementException();
            }
            if (!this.valid) {
                throw new KryoException("#iterator() cannot be used nested.");
            }
            final K key = this.map.keyTable[this.nextIndex];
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

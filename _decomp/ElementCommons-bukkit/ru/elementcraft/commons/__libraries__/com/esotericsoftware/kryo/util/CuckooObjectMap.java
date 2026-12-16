// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.util;

import java.util.ArrayList;
import java.util.NoSuchElementException;
import java.util.Iterator;
import java.util.Random;

@Deprecated
public class CuckooObjectMap<K, V>
{
    private static final int PRIME2 = -1105259343;
    private static final int PRIME3 = -1262997959;
    private static final int PRIME4 = -825114047;
    static Random random;
    public int size;
    K[] keyTable;
    V[] valueTable;
    int capacity;
    int stashSize;
    private float loadFactor;
    private int hashShift;
    private int mask;
    private int threshold;
    private int stashCapacity;
    private int pushIterations;
    private boolean isBigTable;
    
    public CuckooObjectMap() {
        this(32, 0.8f);
    }
    
    public CuckooObjectMap(final int initialCapacity) {
        this(initialCapacity, 0.8f);
    }
    
    public CuckooObjectMap(final int initialCapacity, final float loadFactor) {
        if (initialCapacity < 0) {
            throw new IllegalArgumentException("initialCapacity must be >= 0: " + initialCapacity);
        }
        if (initialCapacity > 1073741824) {
            throw new IllegalArgumentException("initialCapacity is too large: " + initialCapacity);
        }
        this.capacity = nextPowerOfTwo(initialCapacity);
        if (loadFactor <= 0.0f) {
            throw new IllegalArgumentException("loadFactor must be > 0: " + loadFactor);
        }
        this.loadFactor = loadFactor;
        this.isBigTable = (this.capacity >>> 16 != 0);
        this.threshold = (int)(this.capacity * loadFactor);
        this.mask = this.capacity - 1;
        this.hashShift = 31 - Integer.numberOfTrailingZeros(this.capacity);
        this.stashCapacity = Math.max(3, (int)Math.ceil(Math.log(this.capacity)) * 2);
        this.pushIterations = Math.max(Math.min(this.capacity, 8), (int)Math.sqrt(this.capacity) / 8);
        this.keyTable = (K[])new Object[this.capacity + this.stashCapacity];
        this.valueTable = (V[])new Object[this.keyTable.length];
    }
    
    public CuckooObjectMap(final CuckooObjectMap<? extends K, ? extends V> map) {
        this(map.capacity, map.loadFactor);
        this.stashSize = map.stashSize;
        System.arraycopy(map.keyTable, 0, this.keyTable, 0, map.keyTable.length);
        System.arraycopy(map.valueTable, 0, this.valueTable, 0, map.valueTable.length);
        this.size = map.size;
    }
    
    public V put(final K key, final V value) {
        if (key == null) {
            throw new IllegalArgumentException("key cannot be null.");
        }
        return this.put_internal(key, value);
    }
    
    private V put_internal(final K key, final V value) {
        final K[] keyTable = this.keyTable;
        final int mask = this.mask;
        final boolean isBigTable = this.isBigTable;
        final int hashCode = key.hashCode();
        final int index1 = hashCode & mask;
        final K key2 = keyTable[index1];
        if (key.equals(key2)) {
            final V oldValue = this.valueTable[index1];
            this.valueTable[index1] = value;
            return oldValue;
        }
        final int index2 = this.hash2(hashCode);
        final K key3 = keyTable[index2];
        if (key.equals(key3)) {
            final V oldValue2 = this.valueTable[index2];
            this.valueTable[index2] = value;
            return oldValue2;
        }
        final int index3 = this.hash3(hashCode);
        final K key4 = keyTable[index3];
        if (key.equals(key4)) {
            final V oldValue3 = this.valueTable[index3];
            this.valueTable[index3] = value;
            return oldValue3;
        }
        int index4 = -1;
        K key5 = null;
        if (isBigTable) {
            index4 = this.hash4(hashCode);
            key5 = keyTable[index4];
            if (key.equals(key5)) {
                final V oldValue4 = this.valueTable[index4];
                this.valueTable[index4] = value;
                return oldValue4;
            }
        }
        for (int i = this.capacity, n = i + this.stashSize; i < n; ++i) {
            if (key.equals(keyTable[i])) {
                final V oldValue5 = this.valueTable[i];
                this.valueTable[i] = value;
                return oldValue5;
            }
        }
        if (key2 == null) {
            keyTable[index1] = key;
            this.valueTable[index1] = value;
            if (this.size++ >= this.threshold) {
                this.resize(this.capacity << 1);
            }
            return null;
        }
        if (key3 == null) {
            keyTable[index2] = key;
            this.valueTable[index2] = value;
            if (this.size++ >= this.threshold) {
                this.resize(this.capacity << 1);
            }
            return null;
        }
        if (key4 == null) {
            keyTable[index3] = key;
            this.valueTable[index3] = value;
            if (this.size++ >= this.threshold) {
                this.resize(this.capacity << 1);
            }
            return null;
        }
        if (isBigTable && key5 == null) {
            keyTable[index4] = key;
            this.valueTable[index4] = value;
            if (this.size++ >= this.threshold) {
                this.resize(this.capacity << 1);
            }
            return null;
        }
        this.push(key, value, index1, key2, index2, key3, index3, key4, index4, key5);
        return null;
    }
    
    public void putAll(final CuckooObjectMap<K, V> map) {
        this.ensureCapacity(map.size);
        for (final Entry<K, V> entry : map.entries()) {
            this.put(entry.key, entry.value);
        }
    }
    
    private void putResize(final K key, final V value) {
        final int hashCode = key.hashCode();
        final int index1 = hashCode & this.mask;
        final K key2 = this.keyTable[index1];
        if (key2 == null) {
            this.keyTable[index1] = key;
            this.valueTable[index1] = value;
            if (this.size++ >= this.threshold) {
                this.resize(this.capacity << 1);
            }
            return;
        }
        final int index2 = this.hash2(hashCode);
        final K key3 = this.keyTable[index2];
        if (key3 == null) {
            this.keyTable[index2] = key;
            this.valueTable[index2] = value;
            if (this.size++ >= this.threshold) {
                this.resize(this.capacity << 1);
            }
            return;
        }
        final int index3 = this.hash3(hashCode);
        final K key4 = this.keyTable[index3];
        if (key4 == null) {
            this.keyTable[index3] = key;
            this.valueTable[index3] = value;
            if (this.size++ >= this.threshold) {
                this.resize(this.capacity << 1);
            }
            return;
        }
        int index4 = -1;
        K key5 = null;
        if (this.isBigTable) {
            index4 = this.hash4(hashCode);
            key5 = this.keyTable[index4];
            if (key5 == null) {
                this.keyTable[index4] = key;
                this.valueTable[index4] = value;
                if (this.size++ >= this.threshold) {
                    this.resize(this.capacity << 1);
                }
                return;
            }
        }
        this.push(key, value, index1, key2, index2, key3, index3, key4, index4, key5);
    }
    
    private void push(K insertKey, V insertValue, int index1, K key1, int index2, K key2, int index3, K key3, int index4, K key4) {
        final K[] keyTable = this.keyTable;
        final V[] valueTable = this.valueTable;
        final int mask = this.mask;
        final boolean isBigTable = this.isBigTable;
        int i = 0;
        final int pushIterations = this.pushIterations;
        final int n = isBigTable ? 4 : 3;
        while (true) {
            K evictedKey = null;
            V evictedValue = null;
            switch (CuckooObjectMap.random.nextInt(n)) {
                case 0: {
                    evictedKey = key1;
                    evictedValue = valueTable[index1];
                    keyTable[index1] = insertKey;
                    valueTable[index1] = insertValue;
                    break;
                }
                case 1: {
                    evictedKey = key2;
                    evictedValue = valueTable[index2];
                    keyTable[index2] = insertKey;
                    valueTable[index2] = insertValue;
                    break;
                }
                case 2: {
                    evictedKey = key3;
                    evictedValue = valueTable[index3];
                    keyTable[index3] = insertKey;
                    valueTable[index3] = insertValue;
                    break;
                }
                default: {
                    evictedKey = key4;
                    evictedValue = valueTable[index4];
                    keyTable[index4] = insertKey;
                    valueTable[index4] = insertValue;
                    break;
                }
            }
            final int hashCode = evictedKey.hashCode();
            index1 = (hashCode & mask);
            key1 = keyTable[index1];
            if (key1 == null) {
                keyTable[index1] = evictedKey;
                valueTable[index1] = evictedValue;
                if (this.size++ >= this.threshold) {
                    this.resize(this.capacity << 1);
                }
                return;
            }
            index2 = this.hash2(hashCode);
            key2 = keyTable[index2];
            if (key2 == null) {
                keyTable[index2] = evictedKey;
                valueTable[index2] = evictedValue;
                if (this.size++ >= this.threshold) {
                    this.resize(this.capacity << 1);
                }
                return;
            }
            index3 = this.hash3(hashCode);
            key3 = keyTable[index3];
            if (key3 == null) {
                keyTable[index3] = evictedKey;
                valueTable[index3] = evictedValue;
                if (this.size++ >= this.threshold) {
                    this.resize(this.capacity << 1);
                }
                return;
            }
            if (isBigTable) {
                index4 = this.hash4(hashCode);
                key4 = keyTable[index4];
                if (key4 == null) {
                    keyTable[index4] = evictedKey;
                    valueTable[index4] = evictedValue;
                    if (this.size++ >= this.threshold) {
                        this.resize(this.capacity << 1);
                    }
                    return;
                }
            }
            if (++i == pushIterations) {
                this.putStash(evictedKey, evictedValue);
                return;
            }
            insertKey = evictedKey;
            insertValue = evictedValue;
        }
    }
    
    private void putStash(final K key, final V value) {
        if (this.stashSize == this.stashCapacity) {
            this.resize(this.capacity << 1);
            this.put_internal(key, value);
            return;
        }
        final int index = this.capacity + this.stashSize;
        this.keyTable[index] = key;
        this.valueTable[index] = value;
        ++this.stashSize;
        ++this.size;
    }
    
    public V get(final K key) {
        final int hashCode = key.hashCode();
        int index = hashCode & this.mask;
        if (!key.equals(this.keyTable[index])) {
            index = this.hash2(hashCode);
            if (!key.equals(this.keyTable[index])) {
                index = this.hash3(hashCode);
                if (!key.equals(this.keyTable[index])) {
                    if (!this.isBigTable) {
                        return this.getStash(key);
                    }
                    index = this.hash4(hashCode);
                    if (!key.equals(this.keyTable[index])) {
                        return this.getStash(key);
                    }
                }
            }
        }
        return this.valueTable[index];
    }
    
    private V getStash(final K key) {
        final K[] keyTable = this.keyTable;
        for (int i = this.capacity, n = i + this.stashSize; i < n; ++i) {
            if (key.equals(keyTable[i])) {
                return this.valueTable[i];
            }
        }
        return null;
    }
    
    public V get(final K key, final V defaultValue) {
        final int hashCode = key.hashCode();
        int index = hashCode & this.mask;
        if (!key.equals(this.keyTable[index])) {
            index = this.hash2(hashCode);
            if (!key.equals(this.keyTable[index])) {
                index = this.hash3(hashCode);
                if (!key.equals(this.keyTable[index])) {
                    if (!this.isBigTable) {
                        return this.getStash(key, defaultValue);
                    }
                    index = this.hash4(hashCode);
                    if (!key.equals(this.keyTable[index])) {
                        return this.getStash(key, defaultValue);
                    }
                }
            }
        }
        return this.valueTable[index];
    }
    
    private V getStash(final K key, final V defaultValue) {
        final K[] keyTable = this.keyTable;
        for (int i = this.capacity, n = i + this.stashSize; i < n; ++i) {
            if (key.equals(keyTable[i])) {
                return this.valueTable[i];
            }
        }
        return defaultValue;
    }
    
    public V remove(final K key) {
        final int hashCode = key.hashCode();
        int index = hashCode & this.mask;
        if (key.equals(this.keyTable[index])) {
            this.keyTable[index] = null;
            final V oldValue = this.valueTable[index];
            this.valueTable[index] = null;
            --this.size;
            return oldValue;
        }
        index = this.hash2(hashCode);
        if (key.equals(this.keyTable[index])) {
            this.keyTable[index] = null;
            final V oldValue = this.valueTable[index];
            this.valueTable[index] = null;
            --this.size;
            return oldValue;
        }
        index = this.hash3(hashCode);
        if (key.equals(this.keyTable[index])) {
            this.keyTable[index] = null;
            final V oldValue = this.valueTable[index];
            this.valueTable[index] = null;
            --this.size;
            return oldValue;
        }
        if (this.isBigTable) {
            index = this.hash4(hashCode);
            if (key.equals(this.keyTable[index])) {
                this.keyTable[index] = null;
                final V oldValue = this.valueTable[index];
                this.valueTable[index] = null;
                --this.size;
                return oldValue;
            }
        }
        return this.removeStash(key);
    }
    
    V removeStash(final K key) {
        final K[] keyTable = this.keyTable;
        for (int i = this.capacity, n = i + this.stashSize; i < n; ++i) {
            if (key.equals(keyTable[i])) {
                final V oldValue = this.valueTable[i];
                this.removeStashIndex(i);
                --this.size;
                return oldValue;
            }
        }
        return null;
    }
    
    void removeStashIndex(final int index) {
        --this.stashSize;
        final int lastIndex = this.capacity + this.stashSize;
        if (index < lastIndex) {
            this.keyTable[index] = this.keyTable[lastIndex];
            this.valueTable[index] = this.valueTable[lastIndex];
            this.valueTable[lastIndex] = null;
        }
        else {
            this.valueTable[index] = null;
        }
    }
    
    public void shrink(int maximumCapacity) {
        if (maximumCapacity < 0) {
            throw new IllegalArgumentException("maximumCapacity must be >= 0: " + maximumCapacity);
        }
        if (this.size > maximumCapacity) {
            maximumCapacity = this.size;
        }
        if (this.capacity <= maximumCapacity) {
            return;
        }
        maximumCapacity = nextPowerOfTwo(maximumCapacity);
        this.resize(maximumCapacity);
    }
    
    public void clear(final int maximumCapacity) {
        if (this.capacity <= maximumCapacity) {
            this.clear();
            return;
        }
        this.size = 0;
        this.resize(maximumCapacity);
    }
    
    public void clear() {
        final K[] keyTable = this.keyTable;
        final V[] valueTable = this.valueTable;
        int i = this.capacity + this.stashSize;
        while (i-- > 0) {
            keyTable[i] = null;
            valueTable[i] = null;
        }
        this.size = 0;
        this.stashSize = 0;
    }
    
    public boolean containsValue(final Object value, final boolean identity) {
        final V[] valueTable = this.valueTable;
        if (value == null) {
            final K[] keyTable = this.keyTable;
            int i = this.capacity + this.stashSize;
            while (i-- > 0) {
                if (keyTable[i] != null && valueTable[i] == null) {
                    return true;
                }
            }
        }
        else if (identity) {
            int j = this.capacity + this.stashSize;
            while (j-- > 0) {
                if (valueTable[j] == value) {
                    return true;
                }
            }
        }
        else {
            int j = this.capacity + this.stashSize;
            while (j-- > 0) {
                if (value.equals(valueTable[j])) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public boolean containsKey(final K key) {
        final int hashCode = key.hashCode();
        int index = hashCode & this.mask;
        if (!key.equals(this.keyTable[index])) {
            index = this.hash2(hashCode);
            if (!key.equals(this.keyTable[index])) {
                index = this.hash3(hashCode);
                if (!key.equals(this.keyTable[index])) {
                    if (!this.isBigTable) {
                        return this.containsKeyStash(key);
                    }
                    index = this.hash4(hashCode);
                    if (!key.equals(this.keyTable[index])) {
                        return this.containsKeyStash(key);
                    }
                }
            }
        }
        return true;
    }
    
    private boolean containsKeyStash(final K key) {
        final K[] keyTable = this.keyTable;
        for (int i = this.capacity, n = i + this.stashSize; i < n; ++i) {
            if (key.equals(keyTable[i])) {
                return true;
            }
        }
        return false;
    }
    
    public K findKey(final Object value, final boolean identity) {
        final V[] valueTable = this.valueTable;
        if (value == null) {
            final K[] keyTable = this.keyTable;
            int i = this.capacity + this.stashSize;
            while (i-- > 0) {
                if (keyTable[i] != null && valueTable[i] == null) {
                    return keyTable[i];
                }
            }
        }
        else if (identity) {
            int j = this.capacity + this.stashSize;
            while (j-- > 0) {
                if (valueTable[j] == value) {
                    return this.keyTable[j];
                }
            }
        }
        else {
            int j = this.capacity + this.stashSize;
            while (j-- > 0) {
                if (value.equals(valueTable[j])) {
                    return this.keyTable[j];
                }
            }
        }
        return null;
    }
    
    public void ensureCapacity(final int additionalCapacity) {
        final int sizeNeeded = this.size + additionalCapacity;
        if (sizeNeeded >= this.threshold) {
            this.resize(nextPowerOfTwo((int)(sizeNeeded / this.loadFactor)));
        }
    }
    
    private void resize(final int newSize) {
        final int oldEndIndex = this.capacity + this.stashSize;
        this.capacity = newSize;
        this.threshold = (int)(newSize * this.loadFactor);
        this.mask = newSize - 1;
        this.hashShift = 31 - Integer.numberOfTrailingZeros(newSize);
        this.stashCapacity = Math.max(3, (int)Math.ceil(Math.log(newSize)) * 2);
        this.pushIterations = Math.max(Math.min(newSize, 8), (int)Math.sqrt(newSize) / 8);
        this.isBigTable = (this.capacity >>> 16 != 0);
        final K[] oldKeyTable = this.keyTable;
        final V[] oldValueTable = this.valueTable;
        this.keyTable = (K[])new Object[newSize + this.stashCapacity];
        this.valueTable = (V[])new Object[newSize + this.stashCapacity];
        final int oldSize = this.size;
        this.size = 0;
        this.stashSize = 0;
        if (oldSize > 0) {
            for (int i = 0; i < oldEndIndex; ++i) {
                final K key = oldKeyTable[i];
                if (key != null) {
                    this.putResize(key, oldValueTable[i]);
                }
            }
        }
    }
    
    private int hash2(int h) {
        h *= -1105259343;
        return (h ^ h >>> this.hashShift) & this.mask;
    }
    
    private int hash3(int h) {
        h *= -1262997959;
        return (h ^ h >>> this.hashShift) & this.mask;
    }
    
    private int hash4(int h) {
        h *= -825114047;
        return (h ^ h >>> this.hashShift) & this.mask;
    }
    
    @Override
    public String toString() {
        if (this.size == 0) {
            return "{}";
        }
        final StringBuilder buffer = new StringBuilder(32);
        buffer.append('{');
        final K[] keyTable = this.keyTable;
        final V[] valueTable = this.valueTable;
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
            buffer.append(", ");
            buffer.append(key);
            buffer.append('=');
            buffer.append(valueTable[i]);
        }
        buffer.append('}');
        return buffer.toString();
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
        CuckooObjectMap.random = new Random();
    }
    
    public static class Entry<K, V>
    {
        public K key;
        public V value;
        
        @Override
        public String toString() {
            return this.key + "=" + this.value;
        }
    }
    
    private static class MapIterator<K, V>
    {
        public boolean hasNext;
        final CuckooObjectMap<K, V> map;
        int nextIndex;
        int currentIndex;
        
        public MapIterator(final CuckooObjectMap<K, V> map) {
            this.map = map;
            this.reset();
        }
        
        public void reset() {
            this.currentIndex = -1;
            this.nextIndex = -1;
            this.advance();
        }
        
        void advance() {
            this.hasNext = false;
            final K[] keyTable = this.map.keyTable;
            final int n = this.map.capacity + this.map.stashSize;
            while (++this.nextIndex < n) {
                if (keyTable[this.nextIndex] != null) {
                    this.hasNext = true;
                    break;
                }
            }
        }
        
        public void remove() {
            if (this.currentIndex < 0) {
                throw new IllegalStateException("next must be called before remove.");
            }
            if (this.currentIndex >= this.map.capacity) {
                this.map.removeStashIndex(this.currentIndex);
                this.nextIndex = this.currentIndex - 1;
                this.advance();
            }
            else {
                this.map.keyTable[this.currentIndex] = null;
                this.map.valueTable[this.currentIndex] = null;
            }
            this.currentIndex = -1;
            final CuckooObjectMap<K, V> map = this.map;
            --map.size;
        }
    }
    
    public static class Entries<K, V> extends MapIterator<K, V> implements Iterable<Entry<K, V>>, Iterator<Entry<K, V>>
    {
        Entry<K, V> entry;
        
        public Entries(final CuckooObjectMap<K, V> map) {
            super(map);
            this.entry = new Entry<K, V>();
        }
        
        @Override
        public Entry<K, V> next() {
            if (!this.hasNext) {
                throw new NoSuchElementException();
            }
            final K[] keyTable = this.map.keyTable;
            this.entry.key = keyTable[this.nextIndex];
            this.entry.value = this.map.valueTable[this.nextIndex];
            this.currentIndex = this.nextIndex;
            this.advance();
            return this.entry;
        }
        
        @Override
        public boolean hasNext() {
            return this.hasNext;
        }
        
        @Override
        public Iterator<Entry<K, V>> iterator() {
            return this;
        }
    }
    
    public static class Values<V> extends MapIterator<Object, V> implements Iterable<V>, Iterator<V>
    {
        public Values(final CuckooObjectMap<?, V> map) {
            super(map);
        }
        
        @Override
        public boolean hasNext() {
            return this.hasNext;
        }
        
        @Override
        public V next() {
            if (!this.hasNext) {
                throw new NoSuchElementException();
            }
            final V value = (V)this.map.valueTable[this.nextIndex];
            this.currentIndex = this.nextIndex;
            this.advance();
            return value;
        }
        
        @Override
        public Iterator<V> iterator() {
            return this;
        }
        
        public ArrayList<V> toArray() {
            final ArrayList array = new ArrayList(this.map.size);
            while (this.hasNext) {
                array.add(this.next());
            }
            return array;
        }
        
        public void toArray(final ArrayList<V> array) {
            while (this.hasNext) {
                array.add(this.next());
            }
        }
    }
    
    public static class Keys<K> extends MapIterator<K, Object> implements Iterable<K>, Iterator<K>
    {
        public Keys(final CuckooObjectMap<K, ?> map) {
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
            this.advance();
            return key;
        }
        
        @Override
        public Iterator<K> iterator() {
            return this;
        }
        
        public ArrayList<K> toArray() {
            final ArrayList array = new ArrayList(this.map.size);
            while (this.hasNext) {
                array.add(this.next());
            }
            return array;
        }
    }
}

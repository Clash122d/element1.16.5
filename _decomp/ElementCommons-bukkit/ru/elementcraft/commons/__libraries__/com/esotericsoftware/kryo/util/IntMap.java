// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.util;

import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.KryoException;
import java.util.NoSuchElementException;
import java.util.Iterator;
import java.util.Arrays;

public class IntMap<V> implements Iterable<Entry<V>>
{
    public int size;
    int[] keyTable;
    V[] valueTable;
    V zeroValue;
    boolean hasZeroValue;
    private final float loadFactor;
    private int threshold;
    protected int shift;
    protected int mask;
    
    public IntMap() {
        this(51, 0.8f);
    }
    
    public IntMap(final int initialCapacity) {
        this(initialCapacity, 0.8f);
    }
    
    public IntMap(final int initialCapacity, final float loadFactor) {
        if (loadFactor <= 0.0f || loadFactor >= 1.0f) {
            throw new IllegalArgumentException("loadFactor must be > 0 and < 1: " + loadFactor);
        }
        this.loadFactor = loadFactor;
        final int tableSize = ObjectMap.tableSize(initialCapacity, loadFactor);
        this.threshold = (int)(tableSize * loadFactor);
        this.mask = tableSize - 1;
        this.shift = Long.numberOfLeadingZeros(this.mask);
        this.keyTable = new int[tableSize];
        this.valueTable = (V[])new Object[tableSize];
    }
    
    public IntMap(final IntMap<? extends V> map) {
        this((int)(map.keyTable.length * map.loadFactor), map.loadFactor);
        System.arraycopy(map.keyTable, 0, this.keyTable, 0, map.keyTable.length);
        System.arraycopy(map.valueTable, 0, this.valueTable, 0, map.valueTable.length);
        this.size = map.size;
        this.zeroValue = (V)map.zeroValue;
        this.hasZeroValue = map.hasZeroValue;
    }
    
    protected int place(final int item) {
        return (int)(item * -7046029254386353131L >>> this.shift);
    }
    
    private int locateKey(final int key) {
        final int[] keyTable = this.keyTable;
        int i = this.place(key);
        while (true) {
            final int other = keyTable[i];
            if (other == 0) {
                return -(i + 1);
            }
            if (other == key) {
                return i;
            }
            i = (i + 1 & this.mask);
        }
    }
    
    @Null
    public V put(final int key, @Null final V value) {
        if (key == 0) {
            final V oldValue = this.zeroValue;
            this.zeroValue = value;
            if (!this.hasZeroValue) {
                this.hasZeroValue = true;
                ++this.size;
            }
            return oldValue;
        }
        int i = this.locateKey(key);
        if (i >= 0) {
            final V oldValue2 = this.valueTable[i];
            this.valueTable[i] = value;
            return oldValue2;
        }
        i = -(i + 1);
        this.keyTable[i] = key;
        this.valueTable[i] = value;
        if (++this.size >= this.threshold) {
            this.resize(this.keyTable.length << 1);
        }
        return null;
    }
    
    public void putAll(final IntMap<? extends V> map) {
        this.ensureCapacity(map.size);
        if (map.hasZeroValue) {
            this.put(0, map.zeroValue);
        }
        final int[] keyTable = map.keyTable;
        final V[] valueTable = (V[])map.valueTable;
        for (int i = 0, n = keyTable.length; i < n; ++i) {
            final int key = keyTable[i];
            if (key != 0) {
                this.put(key, valueTable[i]);
            }
        }
    }
    
    private void putResize(final int key, @Null final V value) {
        int[] keyTable;
        int i;
        for (keyTable = this.keyTable, i = this.place(key); keyTable[i] != 0; i = (i + 1 & this.mask)) {}
        keyTable[i] = key;
        this.valueTable[i] = value;
    }
    
    public V get(final int key) {
        if (key == 0) {
            return this.hasZeroValue ? this.zeroValue : null;
        }
        int i = this.place(key);
        while (true) {
            final int other = this.keyTable[i];
            if (other == 0) {
                return null;
            }
            if (other == key) {
                return this.valueTable[i];
            }
            i = (i + 1 & this.mask);
        }
    }
    
    public V get(final int key, @Null final V defaultValue) {
        if (key == 0) {
            return this.hasZeroValue ? this.zeroValue : null;
        }
        int i = this.place(key);
        while (true) {
            final int other = this.keyTable[i];
            if (other == 0) {
                return defaultValue;
            }
            if (other == key) {
                return this.valueTable[i];
            }
            i = (i + 1 & this.mask);
        }
    }
    
    @Null
    public V remove(int key) {
        if (key == 0) {
            if (!this.hasZeroValue) {
                return null;
            }
            this.hasZeroValue = false;
            final V oldValue = this.zeroValue;
            this.zeroValue = null;
            --this.size;
            return oldValue;
        }
        else {
            int i = this.locateKey(key);
            if (i < 0) {
                return null;
            }
            final int[] keyTable = this.keyTable;
            final V[] valueTable = this.valueTable;
            final V oldValue2 = valueTable[i];
            for (int mask = this.mask, next = i + 1 & mask; (key = keyTable[next]) != 0; next = (next + 1 & mask)) {
                final int placement = this.place(key);
                if ((next - placement & mask) > (i - placement & mask)) {
                    keyTable[i] = key;
                    valueTable[i] = valueTable[next];
                    i = next;
                }
            }
            keyTable[i] = 0;
            --this.size;
            return oldValue2;
        }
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
        this.hasZeroValue = false;
        this.zeroValue = null;
        this.resize(tableSize);
    }
    
    public void clear() {
        if (this.size == 0) {
            return;
        }
        this.size = 0;
        Arrays.fill(this.keyTable, 0);
        Arrays.fill(this.valueTable, null);
        this.zeroValue = null;
        this.hasZeroValue = false;
    }
    
    public boolean containsValue(@Null final Object value, final boolean identity) {
        final V[] valueTable = this.valueTable;
        if (value == null) {
            if (this.hasZeroValue && this.zeroValue == null) {
                return true;
            }
            final int[] keyTable = this.keyTable;
            for (int i = valueTable.length - 1; i >= 0; --i) {
                if (keyTable[i] != 0 && valueTable[i] == null) {
                    return true;
                }
            }
        }
        else if (identity) {
            if (value == this.zeroValue) {
                return true;
            }
            for (int j = valueTable.length - 1; j >= 0; --j) {
                if (valueTable[j] == value) {
                    return true;
                }
            }
        }
        else {
            if (this.hasZeroValue && value.equals(this.zeroValue)) {
                return true;
            }
            for (int j = valueTable.length - 1; j >= 0; --j) {
                if (value.equals(valueTable[j])) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public boolean containsKey(final int key) {
        if (key == 0) {
            return this.hasZeroValue;
        }
        return this.locateKey(key) >= 0;
    }
    
    public int findKey(@Null final Object value, final boolean identity, final int notFound) {
        final V[] valueTable = this.valueTable;
        if (value == null) {
            if (this.hasZeroValue && this.zeroValue == null) {
                return 0;
            }
            final int[] keyTable = this.keyTable;
            for (int i = valueTable.length - 1; i >= 0; --i) {
                if (keyTable[i] != 0 && valueTable[i] == null) {
                    return keyTable[i];
                }
            }
        }
        else if (identity) {
            if (value == this.zeroValue) {
                return 0;
            }
            for (int j = valueTable.length - 1; j >= 0; --j) {
                if (valueTable[j] == value) {
                    return this.keyTable[j];
                }
            }
        }
        else {
            if (this.hasZeroValue && value.equals(this.zeroValue)) {
                return 0;
            }
            for (int j = valueTable.length - 1; j >= 0; --j) {
                if (value.equals(valueTable[j])) {
                    return this.keyTable[j];
                }
            }
        }
        return notFound;
    }
    
    public void ensureCapacity(final int additionalCapacity) {
        final int tableSize = ObjectMap.tableSize(this.size + additionalCapacity, this.loadFactor);
        if (this.keyTable.length < tableSize) {
            this.resize(tableSize);
        }
    }
    
    private void resize(final int newSize) {
        final int oldCapacity = this.keyTable.length;
        this.threshold = (int)(newSize * this.loadFactor);
        this.mask = newSize - 1;
        this.shift = Long.numberOfLeadingZeros(this.mask);
        final int[] oldKeyTable = this.keyTable;
        final V[] oldValueTable = this.valueTable;
        this.keyTable = new int[newSize];
        this.valueTable = (V[])new Object[newSize];
        if (this.size > 0) {
            for (int i = 0; i < oldCapacity; ++i) {
                final int key = oldKeyTable[i];
                if (key != 0) {
                    this.putResize(key, oldValueTable[i]);
                }
            }
        }
    }
    
    @Override
    public int hashCode() {
        int h = this.size;
        if (this.hasZeroValue && this.zeroValue != null) {
            h += this.zeroValue.hashCode();
        }
        final int[] keyTable = this.keyTable;
        final V[] valueTable = this.valueTable;
        for (int i = 0, n = keyTable.length; i < n; ++i) {
            final int key = keyTable[i];
            if (key != 0) {
                h += key * 31;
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
        if (!(obj instanceof IntMap)) {
            return false;
        }
        final IntMap other = (IntMap)obj;
        if (other.size != this.size) {
            return false;
        }
        if (other.hasZeroValue != this.hasZeroValue) {
            return false;
        }
        if (this.hasZeroValue) {
            if (other.zeroValue == null) {
                if (this.zeroValue != null) {
                    return false;
                }
            }
            else if (!other.zeroValue.equals(this.zeroValue)) {
                return false;
            }
        }
        final int[] keyTable = this.keyTable;
        final V[] valueTable = this.valueTable;
        for (int i = 0, n = keyTable.length; i < n; ++i) {
            final int key = keyTable[i];
            if (key != 0) {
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
        if (!(obj instanceof IntMap)) {
            return false;
        }
        final IntMap other = (IntMap)obj;
        if (other.size != this.size) {
            return false;
        }
        if (other.hasZeroValue != this.hasZeroValue) {
            return false;
        }
        if (this.hasZeroValue && this.zeroValue != other.zeroValue) {
            return false;
        }
        final int[] keyTable = this.keyTable;
        final V[] valueTable = this.valueTable;
        for (int i = 0, n = keyTable.length; i < n; ++i) {
            final int key = keyTable[i];
            if (key != 0 && valueTable[i] != other.get(key, ObjectMap.dummy)) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public String toString() {
        if (this.size == 0) {
            return "[]";
        }
        final StringBuilder buffer = new StringBuilder(32);
        buffer.append('[');
        final int[] keyTable = this.keyTable;
        final V[] valueTable = this.valueTable;
        int i = keyTable.length;
        if (this.hasZeroValue) {
            buffer.append("0=");
            buffer.append(this.zeroValue);
        }
        else {
            while (i-- > 0) {
                final int key = keyTable[i];
                if (key == 0) {
                    continue;
                }
                buffer.append(key);
                buffer.append('=');
                buffer.append(valueTable[i]);
                break;
            }
        }
        while (i-- > 0) {
            final int key = keyTable[i];
            if (key == 0) {
                continue;
            }
            buffer.append(", ");
            buffer.append(key);
            buffer.append('=');
            buffer.append(valueTable[i]);
        }
        buffer.append(']');
        return buffer.toString();
    }
    
    @Override
    public Iterator<Entry<V>> iterator() {
        return this.entries();
    }
    
    public Entries<V> entries() {
        return new Entries<V>(this);
    }
    
    public Values<V> values() {
        return new Values<V>(this);
    }
    
    public Keys keys() {
        return new Keys(this);
    }
    
    public static class Entry<V>
    {
        public int key;
        @Null
        public V value;
        
        @Override
        public String toString() {
            return this.key + "=" + this.value;
        }
    }
    
    private static class MapIterator<V>
    {
        private static final int INDEX_ILLEGAL = -2;
        static final int INDEX_ZERO = -1;
        public boolean hasNext;
        final IntMap<V> map;
        int nextIndex;
        int currentIndex;
        boolean valid;
        
        public MapIterator(final IntMap<V> map) {
            this.valid = true;
            this.map = map;
            this.reset();
        }
        
        public void reset() {
            this.currentIndex = -2;
            this.nextIndex = -1;
            if (this.map.hasZeroValue) {
                this.hasNext = true;
            }
            else {
                this.findNextIndex();
            }
        }
        
        void findNextIndex() {
            final int[] keyTable = this.map.keyTable;
            final int n = keyTable.length;
            while (++this.nextIndex < n) {
                if (keyTable[this.nextIndex] != 0) {
                    this.hasNext = true;
                    return;
                }
            }
            this.hasNext = false;
        }
        
        public void remove() {
            int i = this.currentIndex;
            if (i == -1 && this.map.hasZeroValue) {
                this.map.hasZeroValue = false;
            }
            else {
                if (i < 0) {
                    throw new IllegalStateException("next must be called before remove.");
                }
                final int[] keyTable = this.map.keyTable;
                final V[] valueTable = this.map.valueTable;
                int key;
                for (int mask = this.map.mask, next = i + 1 & mask; (key = keyTable[next]) != 0; next = (next + 1 & mask)) {
                    final int placement = this.map.place(key);
                    if ((next - placement & mask) > (i - placement & mask)) {
                        keyTable[i] = key;
                        valueTable[i] = valueTable[next];
                        i = next;
                    }
                }
                keyTable[i] = 0;
                if (i != this.currentIndex) {
                    --this.nextIndex;
                }
            }
            this.currentIndex = -2;
            final IntMap<V> map = this.map;
            --map.size;
        }
    }
    
    public static class Entries<V> extends MapIterator<V> implements Iterable<Entry<V>>, Iterator<Entry<V>>
    {
        private final Entry<V> entry;
        
        public Entries(final IntMap map) {
            super(map);
            this.entry = new Entry<V>();
        }
        
        @Override
        public Entry<V> next() {
            if (!this.hasNext) {
                throw new NoSuchElementException();
            }
            if (!this.valid) {
                throw new KryoException("#iterator() cannot be used nested.");
            }
            final int[] keyTable = this.map.keyTable;
            if (this.nextIndex == -1) {
                this.entry.key = 0;
                this.entry.value = this.map.zeroValue;
            }
            else {
                this.entry.key = keyTable[this.nextIndex];
                this.entry.value = this.map.valueTable[this.nextIndex];
            }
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
        public Iterator<Entry<V>> iterator() {
            return this;
        }
    }
    
    public static class Values<V> extends MapIterator<V> implements Iterable<V>, Iterator<V>
    {
        public Values(final IntMap<V> map) {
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
            V value;
            if (this.nextIndex == -1) {
                value = this.map.zeroValue;
            }
            else {
                value = this.map.valueTable[this.nextIndex];
            }
            this.currentIndex = this.nextIndex;
            this.findNextIndex();
            return value;
        }
        
        @Override
        public Iterator<V> iterator() {
            return this;
        }
        
        public ArrayList<V> toList() {
            final ArrayList array = new ArrayList(this.map.size);
            while (this.hasNext) {
                array.add(this.next());
            }
            return array;
        }
    }
    
    public static class Keys extends MapIterator
    {
        public Keys(final IntMap map) {
            super(map);
        }
        
        public int next() {
            if (!this.hasNext) {
                throw new NoSuchElementException();
            }
            final int key = (this.nextIndex == -1) ? 0 : this.map.keyTable[this.nextIndex];
            this.currentIndex = this.nextIndex;
            this.findNextIndex();
            return key;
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
}

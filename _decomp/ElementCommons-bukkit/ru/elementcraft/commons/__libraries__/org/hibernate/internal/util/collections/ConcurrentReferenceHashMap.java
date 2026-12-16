// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections;

import java.util.AbstractCollection;
import java.util.AbstractSet;
import java.util.NoSuchElementException;
import java.util.Arrays;
import java.util.concurrent.locks.ReentrantLock;
import java.lang.ref.Reference;
import java.lang.ref.SoftReference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.io.ObjectInputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.EnumSet;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.io.Serializable;
import java.util.concurrent.ConcurrentMap;
import java.util.AbstractMap;

public class ConcurrentReferenceHashMap<K, V> extends AbstractMap<K, V> implements ConcurrentMap<K, V>, Serializable
{
    private static final long serialVersionUID = 7249069246763182397L;
    static final ReferenceType DEFAULT_KEY_TYPE;
    static final ReferenceType DEFAULT_VALUE_TYPE;
    static final int DEFAULT_INITIAL_CAPACITY = 16;
    static final float DEFAULT_LOAD_FACTOR = 0.75f;
    static final int DEFAULT_CONCURRENCY_LEVEL = 16;
    static final int MAXIMUM_CAPACITY = 1073741824;
    static final int MAX_SEGMENTS = 65536;
    static final int RETRIES_BEFORE_LOCK = 2;
    final int segmentMask;
    final int segmentShift;
    final Segment<K, V>[] segments;
    boolean identityComparisons;
    transient Set<K> keySet;
    transient Set<Map.Entry<K, V>> entrySet;
    transient Collection<V> values;
    
    private static int hash(int h) {
        h += (h << 15 ^ 0xFFFFCD7D);
        h ^= h >>> 10;
        h += h << 3;
        h ^= h >>> 6;
        h += (h << 2) + (h << 14);
        return h ^ h >>> 16;
    }
    
    final Segment<K, V> segmentFor(final int hash) {
        return this.segments[hash >>> this.segmentShift & this.segmentMask];
    }
    
    private int hashOf(final Object key) {
        return hash(this.identityComparisons ? System.identityHashCode(key) : key.hashCode());
    }
    
    public ConcurrentReferenceHashMap(int initialCapacity, final float loadFactor, int concurrencyLevel, final ReferenceType keyType, final ReferenceType valueType, final EnumSet<Option> options) {
        if (loadFactor <= 0.0f || initialCapacity < 0 || concurrencyLevel <= 0) {
            throw new IllegalArgumentException();
        }
        if (concurrencyLevel > 65536) {
            concurrencyLevel = 65536;
        }
        int sshift = 0;
        int ssize;
        for (ssize = 1; ssize < concurrencyLevel; ssize <<= 1) {
            ++sshift;
        }
        this.segmentShift = 32 - sshift;
        this.segmentMask = ssize - 1;
        this.segments = Segment.newArray(ssize);
        if (initialCapacity > 1073741824) {
            initialCapacity = 1073741824;
        }
        int c = initialCapacity / ssize;
        if (c * ssize < initialCapacity) {
            ++c;
        }
        int cap;
        for (cap = 1; cap < c; cap <<= 1) {}
        this.identityComparisons = (options != null && options.contains(Option.IDENTITY_COMPARISONS));
        for (int i = 0; i < this.segments.length; ++i) {
            this.segments[i] = new Segment<K, V>(cap, loadFactor, keyType, valueType, this.identityComparisons);
        }
    }
    
    public ConcurrentReferenceHashMap(final int initialCapacity, final float loadFactor, final int concurrencyLevel) {
        this(initialCapacity, loadFactor, concurrencyLevel, ConcurrentReferenceHashMap.DEFAULT_KEY_TYPE, ConcurrentReferenceHashMap.DEFAULT_VALUE_TYPE, null);
    }
    
    public ConcurrentReferenceHashMap(final int initialCapacity, final float loadFactor) {
        this(initialCapacity, loadFactor, 16);
    }
    
    public ConcurrentReferenceHashMap(final int initialCapacity, final ReferenceType keyType, final ReferenceType valueType) {
        this(initialCapacity, 0.75f, 16, keyType, valueType, null);
    }
    
    public ConcurrentReferenceHashMap(final int initialCapacity) {
        this(initialCapacity, 0.75f, 16);
    }
    
    public ConcurrentReferenceHashMap() {
        this(16, 0.75f, 16);
    }
    
    public ConcurrentReferenceHashMap(final Map<? extends K, ? extends V> m) {
        this(Math.max((int)(m.size() / 0.75f) + 1, 16), 0.75f, 16);
        this.putAll(m);
    }
    
    @Override
    public boolean isEmpty() {
        final Segment<K, V>[] segments = this.segments;
        final int[] mc = new int[segments.length];
        int mcsum = 0;
        for (int i = 0; i < segments.length; ++i) {
            if (segments[i].count != 0) {
                return false;
            }
            final int n = mcsum;
            final int[] array = mc;
            final int n2 = i;
            final int modCount = segments[i].modCount;
            array[n2] = modCount;
            mcsum = n + modCount;
        }
        if (mcsum != 0) {
            for (int i = 0; i < segments.length; ++i) {
                if (segments[i].count != 0 || mc[i] != segments[i].modCount) {
                    return false;
                }
            }
        }
        return true;
    }
    
    @Override
    public int size() {
        final Segment<K, V>[] segments = this.segments;
        long sum = 0L;
        long check = 0L;
        final int[] mc = new int[segments.length];
        for (int k = 0; k < 2; ++k) {
            check = 0L;
            sum = 0L;
            int mcsum = 0;
            for (int i = 0; i < segments.length; ++i) {
                sum += segments[i].count;
                final int n = mcsum;
                final int[] array = mc;
                final int n2 = i;
                final int modCount = segments[i].modCount;
                array[n2] = modCount;
                mcsum = n + modCount;
            }
            if (mcsum != 0) {
                for (int i = 0; i < segments.length; ++i) {
                    check += segments[i].count;
                    if (mc[i] != segments[i].modCount) {
                        check = -1L;
                        break;
                    }
                }
            }
            if (check == sum) {
                break;
            }
        }
        if (check != sum) {
            sum = 0L;
            for (int j = 0; j < segments.length; ++j) {
                segments[j].lock();
            }
            for (int j = 0; j < segments.length; ++j) {
                sum += segments[j].count;
            }
            for (int j = 0; j < segments.length; ++j) {
                segments[j].unlock();
            }
        }
        if (sum > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int)sum;
    }
    
    @Override
    public V get(final Object key) {
        if (key == null) {
            return null;
        }
        final int hash = this.hashOf(key);
        return this.segmentFor(hash).get(key, hash);
    }
    
    @Override
    public boolean containsKey(final Object key) {
        if (key == null) {
            return false;
        }
        final int hash = this.hashOf(key);
        return this.segmentFor(hash).containsKey(key, hash);
    }
    
    @Override
    public boolean containsValue(final Object value) {
        if (value == null) {
            return false;
        }
        final Segment<K, V>[] segments = this.segments;
        final int[] mc = new int[segments.length];
        for (int k = 0; k < 2; ++k) {
            final int sum = 0;
            int mcsum = 0;
            for (int i = 0; i < segments.length; ++i) {
                final int c = segments[i].count;
                final int n = mcsum;
                final int[] array = mc;
                final int n2 = i;
                final int modCount = segments[i].modCount;
                array[n2] = modCount;
                mcsum = n + modCount;
                if (segments[i].containsValue(value)) {
                    return true;
                }
            }
            boolean cleanSweep = true;
            if (mcsum != 0) {
                for (int j = 0; j < segments.length; ++j) {
                    final int c2 = segments[j].count;
                    if (mc[j] != segments[j].modCount) {
                        cleanSweep = false;
                        break;
                    }
                }
            }
            if (cleanSweep) {
                return false;
            }
        }
        for (int l = 0; l < segments.length; ++l) {
            segments[l].lock();
        }
        boolean found = false;
        try {
            for (int m = 0; m < segments.length; ++m) {
                if (segments[m].containsValue(value)) {
                    found = true;
                    break;
                }
            }
        }
        finally {
            for (int i2 = 0; i2 < segments.length; ++i2) {
                segments[i2].unlock();
            }
        }
        return found;
    }
    
    public boolean contains(final Object value) {
        return this.containsValue(value);
    }
    
    @Override
    public V put(final K key, final V value) {
        if (key == null || value == null) {
            return null;
        }
        final int hash = this.hashOf(key);
        return this.segmentFor(hash).put(key, hash, value, false);
    }
    
    @Override
    public V putIfAbsent(final K key, final V value) {
        if (key == null || value == null) {
            return null;
        }
        final int hash = this.hashOf(key);
        return this.segmentFor(hash).put(key, hash, value, true);
    }
    
    @Override
    public void putAll(final Map<? extends K, ? extends V> m) {
        for (final Map.Entry<? extends K, ? extends V> e : m.entrySet()) {
            this.put(e.getKey(), e.getValue());
        }
    }
    
    @Override
    public V remove(final Object key) {
        if (key == null) {
            return null;
        }
        final int hash = this.hashOf(key);
        return this.segmentFor(hash).remove(key, hash, null, false);
    }
    
    @Override
    public boolean remove(final Object key, final Object value) {
        if (key == null || value == null) {
            return false;
        }
        final int hash = this.hashOf(key);
        return this.segmentFor(hash).remove(key, hash, value, false) != null;
    }
    
    @Override
    public boolean replace(final K key, final V oldValue, final V newValue) {
        if (key == null || oldValue == null || newValue == null) {
            throw new NullPointerException();
        }
        final int hash = this.hashOf(key);
        return this.segmentFor(hash).replace(key, hash, oldValue, newValue);
    }
    
    @Override
    public V replace(final K key, final V value) {
        if (key == null || value == null) {
            return null;
        }
        final int hash = this.hashOf(key);
        return this.segmentFor(hash).replace(key, hash, value);
    }
    
    @Override
    public void clear() {
        for (int i = 0; i < this.segments.length; ++i) {
            this.segments[i].clear();
        }
    }
    
    public void purgeStaleEntries() {
        for (int i = 0; i < this.segments.length; ++i) {
            this.segments[i].removeStale();
        }
    }
    
    @Override
    public Set<K> keySet() {
        final Set<K> ks = this.keySet;
        return (ks != null) ? ks : (this.keySet = new KeySet());
    }
    
    @Override
    public Collection<V> values() {
        final Collection<V> vs = this.values;
        return (vs != null) ? vs : (this.values = new Values());
    }
    
    @Override
    public Set<Map.Entry<K, V>> entrySet() {
        final Set<Map.Entry<K, V>> es = this.entrySet;
        return (es != null) ? es : (this.entrySet = new EntrySet());
    }
    
    public Enumeration<K> keys() {
        return new KeyIterator();
    }
    
    public Enumeration<V> elements() {
        return new ValueIterator();
    }
    
    private void writeObject(final ObjectOutputStream s) throws IOException {
        s.defaultWriteObject();
        for (int k = 0; k < this.segments.length; ++k) {
            final Segment<K, V> seg = this.segments[k];
            seg.lock();
            try {
                final HashEntry<K, V>[] tab = seg.table;
                for (int i = 0; i < tab.length; ++i) {
                    for (HashEntry<K, V> e = tab[i]; e != null; e = e.next) {
                        final K key = e.key();
                        if (key != null) {
                            s.writeObject(key);
                            s.writeObject(e.value());
                        }
                    }
                }
            }
            finally {
                seg.unlock();
            }
        }
        s.writeObject(null);
        s.writeObject(null);
    }
    
    private void readObject(final ObjectInputStream s) throws IOException, ClassNotFoundException {
        s.defaultReadObject();
        for (int i = 0; i < this.segments.length; ++i) {
            this.segments[i].setTable(new HashEntry[1]);
        }
        while (true) {
            final K key = (K)s.readObject();
            final V value = (V)s.readObject();
            if (key == null) {
                break;
            }
            this.put(key, value);
        }
    }
    
    static {
        DEFAULT_KEY_TYPE = ReferenceType.WEAK;
        DEFAULT_VALUE_TYPE = ReferenceType.STRONG;
    }
    
    public enum ReferenceType
    {
        STRONG, 
        WEAK, 
        SOFT;
    }
    
    public enum Option
    {
        IDENTITY_COMPARISONS;
    }
    
    static final class WeakKeyReference<K> extends WeakReference<K> implements KeyReference
    {
        final int hash;
        
        WeakKeyReference(final K key, final int hash, final ReferenceQueue<Object> refQueue) {
            super(key, refQueue);
            this.hash = hash;
        }
        
        @Override
        public final int keyHash() {
            return this.hash;
        }
        
        @Override
        public final Object keyRef() {
            return this;
        }
    }
    
    static final class SoftKeyReference<K> extends SoftReference<K> implements KeyReference
    {
        final int hash;
        
        SoftKeyReference(final K key, final int hash, final ReferenceQueue<Object> refQueue) {
            super(key, refQueue);
            this.hash = hash;
        }
        
        @Override
        public final int keyHash() {
            return this.hash;
        }
        
        @Override
        public final Object keyRef() {
            return this;
        }
    }
    
    static final class WeakValueReference<V> extends WeakReference<V> implements KeyReference
    {
        final Object keyRef;
        final int hash;
        
        WeakValueReference(final V value, final Object keyRef, final int hash, final ReferenceQueue<Object> refQueue) {
            super(value, refQueue);
            this.keyRef = keyRef;
            this.hash = hash;
        }
        
        @Override
        public final int keyHash() {
            return this.hash;
        }
        
        @Override
        public final Object keyRef() {
            return this.keyRef;
        }
    }
    
    static final class SoftValueReference<V> extends SoftReference<V> implements KeyReference
    {
        final Object keyRef;
        final int hash;
        
        SoftValueReference(final V value, final Object keyRef, final int hash, final ReferenceQueue<Object> refQueue) {
            super(value, refQueue);
            this.keyRef = keyRef;
            this.hash = hash;
        }
        
        @Override
        public final int keyHash() {
            return this.hash;
        }
        
        @Override
        public final Object keyRef() {
            return this.keyRef;
        }
    }
    
    static final class HashEntry<K, V>
    {
        final Object keyRef;
        final int hash;
        volatile Object valueRef;
        final HashEntry<K, V> next;
        
        HashEntry(final K key, final int hash, final HashEntry<K, V> next, final V value, final ReferenceType keyType, final ReferenceType valueType, final ReferenceQueue<Object> refQueue) {
            this.hash = hash;
            this.next = next;
            this.keyRef = this.newKeyReference(key, keyType, refQueue);
            this.valueRef = this.newValueReference(value, valueType, refQueue);
        }
        
        final Object newKeyReference(final K key, final ReferenceType keyType, final ReferenceQueue<Object> refQueue) {
            if (keyType == ReferenceType.WEAK) {
                return new WeakKeyReference(key, this.hash, refQueue);
            }
            if (keyType == ReferenceType.SOFT) {
                return new SoftKeyReference(key, this.hash, refQueue);
            }
            return key;
        }
        
        final Object newValueReference(final V value, final ReferenceType valueType, final ReferenceQueue<Object> refQueue) {
            if (valueType == ReferenceType.WEAK) {
                return new WeakValueReference(value, this.keyRef, this.hash, refQueue);
            }
            if (valueType == ReferenceType.SOFT) {
                return new SoftValueReference(value, this.keyRef, this.hash, refQueue);
            }
            return value;
        }
        
        final K key() {
            if (this.keyRef instanceof KeyReference) {
                return ((Reference)this.keyRef).get();
            }
            return (K)this.keyRef;
        }
        
        final V value() {
            return this.dereferenceValue(this.valueRef);
        }
        
        final V dereferenceValue(final Object value) {
            if (value instanceof KeyReference) {
                return ((Reference)value).get();
            }
            return (V)value;
        }
        
        final void setValue(final V value, final ReferenceType valueType, final ReferenceQueue<Object> refQueue) {
            this.valueRef = this.newValueReference(value, valueType, refQueue);
        }
        
        static final <K, V> HashEntry<K, V>[] newArray(final int i) {
            return new HashEntry[i];
        }
    }
    
    static final class Segment<K, V> extends ReentrantLock implements Serializable
    {
        private static final long serialVersionUID = 2249069246763182397L;
        transient volatile int count;
        transient int modCount;
        transient int threshold;
        transient volatile HashEntry<K, V>[] table;
        final float loadFactor;
        transient volatile ReferenceQueue<Object> refQueue;
        final ReferenceType keyType;
        final ReferenceType valueType;
        final boolean identityComparisons;
        
        Segment(final int initialCapacity, final float lf, final ReferenceType keyType, final ReferenceType valueType, final boolean identityComparisons) {
            this.loadFactor = lf;
            this.keyType = keyType;
            this.valueType = valueType;
            this.identityComparisons = identityComparisons;
            this.setTable(HashEntry.newArray(initialCapacity));
        }
        
        static final <K, V> Segment<K, V>[] newArray(final int i) {
            return new Segment[i];
        }
        
        private boolean keyEq(final Object src, final Object dest) {
            return this.identityComparisons ? (src == dest) : src.equals(dest);
        }
        
        void setTable(final HashEntry<K, V>[] newTable) {
            this.threshold = (int)(newTable.length * this.loadFactor);
            this.table = newTable;
            this.refQueue = new ReferenceQueue<Object>();
        }
        
        HashEntry<K, V> getFirst(final int hash) {
            final HashEntry<K, V>[] tab = this.table;
            return tab[hash & tab.length - 1];
        }
        
        HashEntry<K, V> newHashEntry(final K key, final int hash, final HashEntry<K, V> next, final V value) {
            return new HashEntry<K, V>(key, hash, next, value, this.keyType, this.valueType, this.refQueue);
        }
        
        V readValueUnderLock(final HashEntry<K, V> e) {
            this.lock();
            try {
                this.removeStale();
                return e.value();
            }
            finally {
                this.unlock();
            }
        }
        
        V get(final Object key, final int hash) {
            if (this.count != 0) {
                HashEntry<K, V> e = this.getFirst(hash);
                while (e != null) {
                    if (e.hash == hash && this.keyEq(key, e.key())) {
                        final Object opaque = e.valueRef;
                        if (opaque != null) {
                            return e.dereferenceValue(opaque);
                        }
                        return this.readValueUnderLock(e);
                    }
                    else {
                        e = e.next;
                    }
                }
            }
            return null;
        }
        
        boolean containsKey(final Object key, final int hash) {
            if (this.count != 0) {
                for (HashEntry<K, V> e = this.getFirst(hash); e != null; e = e.next) {
                    if (e.hash == hash && this.keyEq(key, e.key())) {
                        return true;
                    }
                }
            }
            return false;
        }
        
        boolean containsValue(final Object value) {
            if (this.count != 0) {
                for (HashEntry<K, V> e : this.table) {
                    while (e != null) {
                        final Object opaque = e.valueRef;
                        V v;
                        if (opaque == null) {
                            v = this.readValueUnderLock(e);
                        }
                        else {
                            v = e.dereferenceValue(opaque);
                        }
                        if (value.equals(v)) {
                            return true;
                        }
                        e = e.next;
                    }
                }
            }
            return false;
        }
        
        boolean replace(final K key, final int hash, final V oldValue, final V newValue) {
            this.lock();
            try {
                this.removeStale();
                HashEntry<K, V> e;
                for (e = this.getFirst(hash); e != null && (e.hash != hash || !this.keyEq(key, e.key())); e = e.next) {}
                boolean replaced = false;
                if (e != null && oldValue.equals(e.value())) {
                    replaced = true;
                    e.setValue(newValue, this.valueType, this.refQueue);
                }
                return replaced;
            }
            finally {
                this.unlock();
            }
        }
        
        V replace(final K key, final int hash, final V newValue) {
            this.lock();
            try {
                this.removeStale();
                HashEntry<K, V> e;
                for (e = this.getFirst(hash); e != null && (e.hash != hash || !this.keyEq(key, e.key())); e = e.next) {}
                V oldValue = null;
                if (e != null) {
                    oldValue = e.value();
                    e.setValue(newValue, this.valueType, this.refQueue);
                }
                return oldValue;
            }
            finally {
                this.unlock();
            }
        }
        
        V put(final K key, final int hash, final V value, final boolean onlyIfAbsent) {
            this.lock();
            try {
                this.removeStale();
                int c = this.count;
                if (c++ > this.threshold) {
                    final int reduced = this.rehash();
                    if (reduced > 0) {
                        this.count = (c -= reduced) - 1;
                    }
                }
                final HashEntry<K, V>[] tab = this.table;
                final int index = hash & tab.length - 1;
                HashEntry<K, V> e;
                HashEntry<K, V> first;
                for (first = (e = tab[index]); e != null && (e.hash != hash || !this.keyEq(key, e.key())); e = e.next) {}
                V oldValue;
                if (e != null) {
                    oldValue = e.value();
                    if (!onlyIfAbsent) {
                        e.setValue(value, this.valueType, this.refQueue);
                    }
                }
                else {
                    oldValue = null;
                    ++this.modCount;
                    tab[index] = this.newHashEntry(key, hash, first, value);
                    this.count = c;
                }
                return oldValue;
            }
            finally {
                this.unlock();
            }
        }
        
        int rehash() {
            final HashEntry<K, V>[] oldTable = this.table;
            final int oldCapacity = oldTable.length;
            if (oldCapacity >= 1073741824) {
                return 0;
            }
            final HashEntry<K, V>[] newTable = HashEntry.newArray(oldCapacity << 1);
            this.threshold = (int)(newTable.length * this.loadFactor);
            final int sizeMask = newTable.length - 1;
            int reduce = 0;
            for (final HashEntry<K, V> e : oldTable) {
                if (e != null) {
                    final HashEntry<K, V> next = e.next;
                    final int idx = e.hash & sizeMask;
                    if (next == null) {
                        newTable[idx] = e;
                    }
                    else {
                        HashEntry<K, V> lastRun = e;
                        int lastIdx = idx;
                        for (HashEntry<K, V> last = next; last != null; last = last.next) {
                            final int k = last.hash & sizeMask;
                            if (k != lastIdx) {
                                lastIdx = k;
                                lastRun = last;
                            }
                        }
                        newTable[lastIdx] = lastRun;
                        for (HashEntry<K, V> p = e; p != lastRun; p = p.next) {
                            final K key = p.key();
                            if (key == null) {
                                ++reduce;
                            }
                            else {
                                final int j = p.hash & sizeMask;
                                final HashEntry<K, V> n = newTable[j];
                                newTable[j] = this.newHashEntry(key, p.hash, n, p.value());
                            }
                        }
                    }
                }
            }
            this.table = newTable;
            return reduce;
        }
        
        V remove(final Object key, final int hash, final Object value, final boolean refRemove) {
            this.lock();
            try {
                if (!refRemove) {
                    this.removeStale();
                }
                int c = this.count - 1;
                final HashEntry<K, V>[] tab = this.table;
                final int index = hash & tab.length - 1;
                HashEntry<K, V> e;
                HashEntry<K, V> first;
                for (first = (e = tab[index]); e != null && key != e.keyRef && (refRemove || hash != e.hash || !this.keyEq(key, e.key())); e = e.next) {}
                V oldValue = null;
                if (e != null) {
                    final V v = e.value();
                    if (value == null || value.equals(v)) {
                        oldValue = v;
                        ++this.modCount;
                        HashEntry<K, V> newFirst = e.next;
                        for (HashEntry<K, V> p = first; p != e; p = p.next) {
                            final K pKey = p.key();
                            if (pKey == null) {
                                --c;
                            }
                            else {
                                newFirst = this.newHashEntry(pKey, p.hash, newFirst, p.value());
                            }
                        }
                        tab[index] = newFirst;
                        this.count = c;
                    }
                }
                return oldValue;
            }
            finally {
                this.unlock();
            }
        }
        
        final void removeStale() {
            KeyReference ref;
            while ((ref = (KeyReference)this.refQueue.poll()) != null) {
                this.remove(ref.keyRef(), ref.keyHash(), null, true);
            }
        }
        
        void clear() {
            if (this.count != 0) {
                this.lock();
                try {
                    final HashEntry<K, V>[] tab = this.table;
                    Arrays.fill(tab, null);
                    ++this.modCount;
                    this.refQueue = new ReferenceQueue<Object>();
                    this.count = 0;
                }
                finally {
                    this.unlock();
                }
            }
        }
    }
    
    abstract class HashIterator
    {
        int nextSegmentIndex;
        int nextTableIndex;
        HashEntry<K, V>[] currentTable;
        HashEntry<K, V> nextEntry;
        HashEntry<K, V> lastReturned;
        K currentKey;
        
        HashIterator() {
            this.nextSegmentIndex = ConcurrentReferenceHashMap.this.segments.length - 1;
            this.nextTableIndex = -1;
            this.advance();
        }
        
        public boolean hasMoreElements() {
            return this.hasNext();
        }
        
        final void advance() {
            if (this.nextEntry != null && (this.nextEntry = this.nextEntry.next) != null) {
                return;
            }
            while (this.nextTableIndex >= 0) {
                if ((this.nextEntry = this.currentTable[this.nextTableIndex--]) != null) {
                    return;
                }
            }
            while (this.nextSegmentIndex >= 0) {
                final Segment<K, V> seg = ConcurrentReferenceHashMap.this.segments[this.nextSegmentIndex--];
                if (seg.count != 0) {
                    this.currentTable = seg.table;
                    for (int j = this.currentTable.length - 1; j >= 0; --j) {
                        if ((this.nextEntry = this.currentTable[j]) != null) {
                            this.nextTableIndex = j - 1;
                            return;
                        }
                    }
                }
            }
        }
        
        public boolean hasNext() {
            while (this.nextEntry != null) {
                if (this.nextEntry.key() != null) {
                    return true;
                }
                this.advance();
            }
            return false;
        }
        
        HashEntry<K, V> nextEntry() {
            while (this.nextEntry != null) {
                this.lastReturned = this.nextEntry;
                this.currentKey = this.lastReturned.key();
                this.advance();
                if (this.currentKey != null) {
                    return this.lastReturned;
                }
            }
            throw new NoSuchElementException();
        }
        
        public void remove() {
            if (this.lastReturned == null) {
                throw new IllegalStateException();
            }
            ConcurrentReferenceHashMap.this.remove(this.currentKey);
            this.lastReturned = null;
        }
    }
    
    final class KeyIterator extends HashIterator implements Iterator<K>, Enumeration<K>
    {
        @Override
        public K next() {
            return super.nextEntry().key();
        }
        
        @Override
        public K nextElement() {
            return super.nextEntry().key();
        }
    }
    
    final class ValueIterator extends HashIterator implements Iterator<V>, Enumeration<V>
    {
        @Override
        public V next() {
            return super.nextEntry().value();
        }
        
        @Override
        public V nextElement() {
            return super.nextEntry().value();
        }
    }
    
    static class SimpleEntry<K, V> implements Map.Entry<K, V>, Serializable
    {
        private static final long serialVersionUID = -8499721149061103585L;
        private final K key;
        private V value;
        
        public SimpleEntry(final K key, final V value) {
            this.key = key;
            this.value = value;
        }
        
        public SimpleEntry(final Map.Entry<? extends K, ? extends V> entry) {
            this.key = (K)entry.getKey();
            this.value = (V)entry.getValue();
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
            final V oldValue = this.value;
            this.value = value;
            return oldValue;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (!(o instanceof Map.Entry)) {
                return false;
            }
            final Map.Entry e = (Map.Entry)o;
            return eq(this.key, e.getKey()) && eq(this.value, e.getValue());
        }
        
        @Override
        public int hashCode() {
            return ((this.key == null) ? 0 : this.key.hashCode()) ^ ((this.value == null) ? 0 : this.value.hashCode());
        }
        
        @Override
        public String toString() {
            return this.key + "=" + this.value;
        }
        
        private static boolean eq(final Object o1, final Object o2) {
            return (o1 == null) ? (o2 == null) : o1.equals(o2);
        }
    }
    
    final class WriteThroughEntry extends SimpleEntry<K, V>
    {
        private static final long serialVersionUID = -7900634345345313646L;
        
        WriteThroughEntry(final K k, final V v) {
            super(k, v);
        }
        
        @Override
        public V setValue(final V value) {
            if (value == null) {
                throw new NullPointerException();
            }
            final V v = super.setValue(value);
            ConcurrentReferenceHashMap.this.put(((SimpleEntry<K, V>)this).getKey(), value);
            return v;
        }
    }
    
    final class EntryIterator extends HashIterator implements Iterator<Map.Entry<K, V>>
    {
        @Override
        public Map.Entry<K, V> next() {
            final HashEntry<K, V> e = super.nextEntry();
            return new WriteThroughEntry(e.key(), e.value());
        }
    }
    
    final class KeySet extends AbstractSet<K>
    {
        @Override
        public Iterator<K> iterator() {
            return new KeyIterator();
        }
        
        @Override
        public int size() {
            return ConcurrentReferenceHashMap.this.size();
        }
        
        @Override
        public boolean isEmpty() {
            return ConcurrentReferenceHashMap.this.isEmpty();
        }
        
        @Override
        public boolean contains(final Object o) {
            return ConcurrentReferenceHashMap.this.containsKey(o);
        }
        
        @Override
        public boolean remove(final Object o) {
            return ConcurrentReferenceHashMap.this.remove(o) != null;
        }
        
        @Override
        public void clear() {
            ConcurrentReferenceHashMap.this.clear();
        }
    }
    
    final class Values extends AbstractCollection<V>
    {
        @Override
        public Iterator<V> iterator() {
            return new ValueIterator();
        }
        
        @Override
        public int size() {
            return ConcurrentReferenceHashMap.this.size();
        }
        
        @Override
        public boolean isEmpty() {
            return ConcurrentReferenceHashMap.this.isEmpty();
        }
        
        @Override
        public boolean contains(final Object o) {
            return ConcurrentReferenceHashMap.this.containsValue(o);
        }
        
        @Override
        public void clear() {
            ConcurrentReferenceHashMap.this.clear();
        }
    }
    
    final class EntrySet extends AbstractSet<Map.Entry<K, V>>
    {
        @Override
        public Iterator<Map.Entry<K, V>> iterator() {
            return new EntryIterator();
        }
        
        @Override
        public boolean contains(final Object o) {
            if (!(o instanceof Map.Entry)) {
                return false;
            }
            final Map.Entry<?, ?> e = (Map.Entry<?, ?>)o;
            final V v = ConcurrentReferenceHashMap.this.get(e.getKey());
            return v != null && v.equals(e.getValue());
        }
        
        @Override
        public boolean remove(final Object o) {
            if (!(o instanceof Map.Entry)) {
                return false;
            }
            final Map.Entry<?, ?> e = (Map.Entry<?, ?>)o;
            return ConcurrentReferenceHashMap.this.remove(e.getKey(), e.getValue());
        }
        
        @Override
        public int size() {
            return ConcurrentReferenceHashMap.this.size();
        }
        
        @Override
        public boolean isEmpty() {
            return ConcurrentReferenceHashMap.this.isEmpty();
        }
        
        @Override
        public void clear() {
            ConcurrentReferenceHashMap.this.clear();
        }
    }
    
    interface KeyReference
    {
        int keyHash();
        
        Object keyRef();
    }
}

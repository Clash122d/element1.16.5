// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections;

import java.util.AbstractCollection;
import java.util.AbstractSet;
import java.util.Enumeration;
import java.util.NoSuchElementException;
import java.util.Arrays;
import java.util.concurrent.locks.ReentrantLock;
import java.util.Collections;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.LinkedHashMap;
import java.io.ObjectInputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.Iterator;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.io.Serializable;
import java.util.concurrent.ConcurrentMap;
import java.util.AbstractMap;

public class BoundedConcurrentHashMap<K, V> extends AbstractMap<K, V> implements ConcurrentMap<K, V>, Serializable
{
    static final float DEFAULT_LOAD_FACTOR = 0.75f;
    static final int MAXIMUM_CAPACITY = 1073741824;
    static final int MAX_SEGMENTS = 65536;
    static final int RETRIES_BEFORE_LOCK = 2;
    final int segmentMask;
    final int segmentShift;
    final Segment<K, V>[] segments;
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
    
    public BoundedConcurrentHashMap(int capacity, int concurrencyLevel, final Eviction evictionStrategy) {
        if (capacity < 0 || concurrencyLevel <= 0) {
            throw new IllegalArgumentException();
        }
        concurrencyLevel = Math.min(capacity / 2, concurrencyLevel);
        concurrencyLevel = Math.max(concurrencyLevel, 1);
        if (capacity < concurrencyLevel << 1 && capacity != 1) {
            throw new IllegalArgumentException("Maximum capacity has to be at least twice the concurrencyLevel");
        }
        if (evictionStrategy == null) {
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
        if (capacity > 1073741824) {
            capacity = 1073741824;
        }
        int c;
        int cap;
        for (c = capacity / ssize, cap = 1; cap < c; cap <<= 1) {}
        for (int i = 0; i < this.segments.length; ++i) {
            this.segments[i] = new Segment<K, V>(cap, c, 0.75f, evictionStrategy);
        }
    }
    
    public BoundedConcurrentHashMap(final int capacity, final int concurrencyLevel) {
        this(capacity, concurrencyLevel, Eviction.LRU);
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
            try {
                for (int j = 0; j < segments.length; ++j) {
                    sum += segments[j].count;
                }
            }
            finally {
                for (int l = 0; l < segments.length; ++l) {
                    segments[l].unlock();
                }
            }
        }
        if (sum > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int)sum;
    }
    
    @Override
    public V get(final Object key) {
        final int hash = hash(key.hashCode());
        return this.segmentFor(hash).get(key, hash);
    }
    
    @Override
    public boolean containsKey(final Object key) {
        final int hash = hash(key.hashCode());
        return this.segmentFor(hash).containsKey(key, hash);
    }
    
    @Override
    public boolean containsValue(final Object value) {
        if (value == null) {
            throw new NullPointerException();
        }
        final Segment<K, V>[] segments = this.segments;
        final int[] mc = new int[segments.length];
        for (int k = 0; k < 2; ++k) {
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
        if (value == null) {
            throw new NullPointerException();
        }
        final int hash = hash(key.hashCode());
        return this.segmentFor(hash).put(key, hash, value, false);
    }
    
    @Override
    public V putIfAbsent(final K key, final V value) {
        if (value == null) {
            throw new NullPointerException();
        }
        final int hash = hash(key.hashCode());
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
        final int hash = hash(key.hashCode());
        return this.segmentFor(hash).remove(key, hash, null);
    }
    
    @Override
    public boolean remove(final Object key, final Object value) {
        final int hash = hash(key.hashCode());
        return value != null && this.segmentFor(hash).remove(key, hash, value) != null;
    }
    
    @Override
    public boolean replace(final K key, final V oldValue, final V newValue) {
        if (oldValue == null || newValue == null) {
            throw new NullPointerException();
        }
        final int hash = hash(key.hashCode());
        return this.segmentFor(hash).replace(key, hash, oldValue, newValue);
    }
    
    @Override
    public V replace(final K key, final V value) {
        if (value == null) {
            throw new NullPointerException();
        }
        final int hash = hash(key.hashCode());
        return this.segmentFor(hash).replace(key, hash, value);
    }
    
    @Override
    public void clear() {
        for (int i = 0; i < this.segments.length; ++i) {
            this.segments[i].clear();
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
    
    private void writeObject(final ObjectOutputStream s) throws IOException {
        s.defaultWriteObject();
        for (int k = 0; k < this.segments.length; ++k) {
            final Segment<K, V> seg = this.segments[k];
            seg.lock();
            try {
                final HashEntry<K, V>[] tab = seg.table;
                for (int i = 0; i < tab.length; ++i) {
                    for (HashEntry<K, V> e = tab[i]; e != null; e = e.next) {
                        s.writeObject(e.key);
                        s.writeObject(e.value);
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
    
    private static class HashEntry<K, V>
    {
        final K key;
        final int hash;
        volatile V value;
        final HashEntry<K, V> next;
        
        HashEntry(final K key, final int hash, final HashEntry<K, V> next, final V value) {
            this.key = key;
            this.hash = hash;
            this.next = next;
            this.value = value;
        }
        
        @Override
        public int hashCode() {
            int result = 17;
            result = result * 31 + this.hash;
            result = result * 31 + this.key.hashCode();
            return result;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null) {
                return false;
            }
            final HashEntry<?, ?> other = (HashEntry<?, ?>)o;
            return this.hash == other.hash && this.key.equals(other.key);
        }
        
        static <K, V> HashEntry<K, V>[] newArray(final int i) {
            return new HashEntry[i];
        }
    }
    
    private enum Recency
    {
        HIR_RESIDENT, 
        LIR_RESIDENT, 
        HIR_NONRESIDENT;
    }
    
    public enum Eviction
    {
        LRU {
            public <K, V> EvictionPolicy<K, V> make(final Segment<K, V> s, final int capacity, final float lf) {
                return new LRU<K, V>(s, capacity, lf, capacity * 10, lf);
            }
        }, 
        LIRS {
            public <K, V> EvictionPolicy<K, V> make(final Segment<K, V> s, final int capacity, final float lf) {
                return new LIRS<K, V>(s, capacity, capacity * 10, lf);
            }
        };
        
        abstract <K, V> EvictionPolicy<K, V> make(final Segment<K, V> p0, final int p1, final float p2);
    }
    
    static final class LRU<K, V> extends LinkedHashMap<HashEntry<K, V>, V> implements EvictionPolicy<K, V>
    {
        private final ConcurrentLinkedQueue<HashEntry<K, V>> accessQueue;
        private final AtomicInteger accessQueueSize;
        private final Segment<K, V> segment;
        private final int maxBatchQueueSize;
        private final int trimDownSize;
        private final float batchThresholdFactor;
        private final Set<HashEntry<K, V>> evicted;
        
        LRU(final Segment<K, V> s, final int capacity, final float lf, final int maxBatchSize, final float batchThresholdFactor) {
            super(capacity, lf, true);
            this.segment = s;
            this.trimDownSize = capacity;
            this.maxBatchQueueSize = Math.min(maxBatchSize, 64);
            this.batchThresholdFactor = batchThresholdFactor;
            this.accessQueue = new ConcurrentLinkedQueue<HashEntry<K, V>>();
            this.evicted = new HashSet<HashEntry<K, V>>();
            this.accessQueueSize = new AtomicInteger();
        }
        
        @Override
        public void execute() {
            assert this.segment.isHeldByCurrentThread();
            int removed = 0;
            try {
                HashEntry<K, V> e;
                while ((e = this.accessQueue.poll()) != null) {
                    ++removed;
                    this.put(e, e.value);
                }
            }
            finally {
                this.accessQueueSize.addAndGet(-removed);
            }
        }
        
        @Override
        public void onEntryMiss(final HashEntry<K, V> e) {
            assert this.segment.isHeldByCurrentThread();
            this.put(e, e.value);
            if (!this.evicted.isEmpty()) {
                this.evicted.clear();
            }
        }
        
        @Override
        public boolean onEntryHit(final HashEntry<K, V> e) {
            this.accessQueue.add(e);
            final int size = this.accessQueueSize.incrementAndGet();
            return size >= this.maxBatchQueueSize * this.batchThresholdFactor;
        }
        
        @Override
        public boolean thresholdExpired() {
            return this.accessQueueSize.get() >= this.maxBatchQueueSize;
        }
        
        @Override
        public void onEntryRemove(final HashEntry<K, V> e) {
            assert this.segment.isHeldByCurrentThread();
            this.remove(e);
            int removed = 0;
            while (this.accessQueue.remove(e)) {
                --removed;
            }
            this.accessQueueSize.addAndGet(-removed);
        }
        
        @Override
        public void clear() {
            assert this.segment.isHeldByCurrentThread();
            super.clear();
            int removed = 0;
            while (this.accessQueue.poll() != null) {
                ++removed;
            }
            this.accessQueueSize.addAndGet(-removed);
        }
        
        @Override
        public Eviction strategy() {
            return Eviction.LRU;
        }
        
        private boolean isAboveThreshold() {
            return this.size() > this.trimDownSize;
        }
        
        @Override
        protected boolean removeEldestEntry(final Map.Entry<HashEntry<K, V>, V> eldest) {
            assert this.segment.isHeldByCurrentThread();
            final boolean aboveThreshold = this.isAboveThreshold();
            if (aboveThreshold) {
                final HashEntry<K, V> evictedEntry = eldest.getKey();
                this.segment.remove(evictedEntry.key, evictedEntry.hash, null);
                this.evicted.add(evictedEntry);
            }
            return aboveThreshold;
        }
        
        @Override
        public HashEntry<K, V> createNewEntry(final K key, final int hash, final HashEntry<K, V> next, final V value) {
            return new HashEntry<K, V>(key, hash, next, value);
        }
    }
    
    private static final class LIRSHashEntry<K, V> extends HashEntry<K, V>
    {
        private LIRSHashEntry<K, V> previousInStack;
        private LIRSHashEntry<K, V> nextInStack;
        private LIRSHashEntry<K, V> previousInQueue;
        private LIRSHashEntry<K, V> nextInQueue;
        volatile Recency state;
        LIRS<K, V> owner;
        
        LIRSHashEntry(final LIRS<K, V> owner, final K key, final int hash, final HashEntry<K, V> next, final V value) {
            super(key, hash, next, value);
            this.owner = owner;
            this.state = Recency.HIR_RESIDENT;
            this.previousInStack = this;
            this.nextInStack = this;
            this.previousInQueue = this;
            this.nextInQueue = this;
        }
        
        @Override
        public int hashCode() {
            int result = 17;
            result = result * 31 + this.hash;
            result = result * 31 + this.key.hashCode();
            return result;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null) {
                return false;
            }
            final HashEntry<?, ?> other = (HashEntry<?, ?>)o;
            return this.hash == other.hash && this.key.equals(other.key);
        }
        
        public boolean inStack() {
            return this.nextInStack != null;
        }
        
        public boolean inQueue() {
            return this.nextInQueue != null;
        }
        
        public void hit(final Set<HashEntry<K, V>> evicted) {
            switch (this.state) {
                case LIR_RESIDENT: {
                    this.hotHit(evicted);
                    break;
                }
                case HIR_RESIDENT: {
                    this.coldHit(evicted);
                    break;
                }
                case HIR_NONRESIDENT: {
                    throw new IllegalStateException("Can't hit a non-resident entry");
                }
                default: {
                    throw new AssertionError("Hit with unknown status: " + this.state);
                }
            }
        }
        
        private void hotHit(final Set<HashEntry<K, V>> evicted) {
            final boolean onBottom = this.owner.stackBottom() == this;
            this.moveToStackTop();
            if (onBottom) {
                this.owner.pruneStack(evicted);
            }
        }
        
        private void coldHit(final Set<HashEntry<K, V>> evicted) {
            final boolean inStack = this.inStack();
            this.moveToStackTop();
            if (inStack) {
                this.hot();
                this.removeFromQueue();
                this.owner.stackBottom().migrateToQueue();
                this.owner.pruneStack(evicted);
            }
            else {
                this.moveToQueueEnd();
            }
        }
        
        private Set<HashEntry<K, V>> miss() {
            Set<HashEntry<K, V>> evicted = Collections.emptySet();
            if (this.owner.hotSize < this.owner.maximumHotSize) {
                this.warmupMiss();
            }
            else {
                evicted = new HashSet<HashEntry<K, V>>();
                this.fullMiss(evicted);
            }
            final LIRS<K, V> owner = this.owner;
            ++owner.size;
            return evicted;
        }
        
        private void warmupMiss() {
            this.hot();
            this.moveToStackTop();
        }
        
        private void fullMiss(final Set<HashEntry<K, V>> evicted) {
            if (this.owner.size >= this.owner.maximumSize) {
                final LIRSHashEntry<K, V> evictedNode = this.owner.queueFront();
                evicted.add(evictedNode);
            }
            final boolean inStack = this.inStack();
            this.moveToStackTop();
            if (inStack) {
                this.hot();
                this.owner.stackBottom().migrateToQueue();
                this.owner.pruneStack(evicted);
            }
            else {
                this.cold();
            }
        }
        
        private void hot() {
            if (this.state != Recency.LIR_RESIDENT) {
                final LIRS<K, V> owner = this.owner;
                ++owner.hotSize;
            }
            this.state = Recency.LIR_RESIDENT;
        }
        
        private void cold() {
            if (this.state == Recency.LIR_RESIDENT) {
                final LIRS<K, V> owner = this.owner;
                --owner.hotSize;
            }
            this.state = Recency.HIR_RESIDENT;
            this.moveToQueueEnd();
        }
        
        private void nonResident() {
            switch (this.state) {
                case LIR_RESIDENT: {
                    final LIRS<K, V> owner = this.owner;
                    --owner.hotSize;
                }
                case HIR_RESIDENT: {
                    final LIRS<K, V> owner2 = this.owner;
                    --owner2.size;
                    break;
                }
            }
            this.state = Recency.HIR_NONRESIDENT;
        }
        
        public boolean isResident() {
            return this.state != Recency.HIR_NONRESIDENT;
        }
        
        private void tempRemoveFromStack() {
            if (this.inStack()) {
                this.previousInStack.nextInStack = this.nextInStack;
                this.nextInStack.previousInStack = this.previousInStack;
            }
        }
        
        private void removeFromStack() {
            this.tempRemoveFromStack();
            this.previousInStack = null;
            this.nextInStack = null;
        }
        
        private void addToStackBefore(final LIRSHashEntry<K, V> existingEntry) {
            this.previousInStack = existingEntry.previousInStack;
            this.nextInStack = existingEntry;
            this.previousInStack.nextInStack = this;
            this.nextInStack.previousInStack = this;
        }
        
        private void moveToStackTop() {
            this.tempRemoveFromStack();
            this.addToStackBefore(this.owner.header.nextInStack);
        }
        
        private void moveToStackBottom() {
            this.tempRemoveFromStack();
            this.addToStackBefore(this.owner.header);
        }
        
        private void tempRemoveFromQueue() {
            if (this.inQueue()) {
                this.previousInQueue.nextInQueue = this.nextInQueue;
                this.nextInQueue.previousInQueue = this.previousInQueue;
            }
        }
        
        private void removeFromQueue() {
            this.tempRemoveFromQueue();
            this.previousInQueue = null;
            this.nextInQueue = null;
        }
        
        private void addToQueueBefore(final LIRSHashEntry<K, V> existingEntry) {
            this.previousInQueue = existingEntry.previousInQueue;
            this.nextInQueue = existingEntry;
            this.previousInQueue.nextInQueue = this;
            this.nextInQueue.previousInQueue = this;
        }
        
        private void moveToQueueEnd() {
            this.tempRemoveFromQueue();
            this.addToQueueBefore(this.owner.header);
        }
        
        private void migrateToQueue() {
            this.removeFromStack();
            this.cold();
        }
        
        private void migrateToStack() {
            this.removeFromQueue();
            if (!this.inStack()) {
                this.moveToStackBottom();
            }
            this.hot();
        }
        
        private void evict() {
            this.removeFromQueue();
            this.removeFromStack();
            this.nonResident();
            this.owner = null;
        }
        
        private void remove() {
            final boolean wasHot = this.state == Recency.LIR_RESIDENT;
            final LIRSHashEntry<K, V> end = (this.owner != null) ? this.owner.queueEnd() : null;
            this.evict();
            if (wasHot && end != null) {
                end.migrateToStack();
            }
        }
    }
    
    static final class LIRS<K, V> implements EvictionPolicy<K, V>
    {
        private static final float L_LIRS = 0.95f;
        private final Segment<K, V> segment;
        private final ConcurrentLinkedQueue<LIRSHashEntry<K, V>> accessQueue;
        private final AtomicInteger accessQueueSize;
        private final int maxBatchQueueSize;
        private int size;
        private final float batchThresholdFactor;
        private final LIRSHashEntry<K, V> header;
        private final int maximumHotSize;
        private final int maximumSize;
        private int hotSize;
        
        LIRS(final Segment<K, V> s, final int capacity, final int maxBatchSize, final float batchThresholdFactor) {
            this.header = new LIRSHashEntry<K, V>(null, null, 0, null, null);
            this.segment = s;
            this.maximumSize = capacity;
            this.maximumHotSize = calculateLIRSize(capacity);
            this.maxBatchQueueSize = Math.min(maxBatchSize, 64);
            this.batchThresholdFactor = batchThresholdFactor;
            this.accessQueue = new ConcurrentLinkedQueue<LIRSHashEntry<K, V>>();
            this.accessQueueSize = new AtomicInteger();
        }
        
        private static int calculateLIRSize(final int maximumSize) {
            final int result = (int)(0.95f * maximumSize);
            return (result == maximumSize) ? (maximumSize - 1) : result;
        }
        
        @Override
        public void execute() {
            assert this.segment.isHeldByCurrentThread();
            final Set<HashEntry<K, V>> evicted = new HashSet<HashEntry<K, V>>();
            int removed = 0;
            try {
                LIRSHashEntry<K, V> e;
                while ((e = this.accessQueue.poll()) != null) {
                    ++removed;
                    if (e.isResident()) {
                        e.hit(evicted);
                    }
                }
                this.removeFromSegment(evicted);
            }
            finally {
                this.accessQueueSize.addAndGet(-removed);
            }
        }
        
        private void pruneStack(final Set<HashEntry<K, V>> evicted) {
            for (LIRSHashEntry<K, V> bottom = this.stackBottom(); bottom != null && bottom.state != Recency.LIR_RESIDENT; bottom = this.stackBottom()) {
                bottom.removeFromStack();
                if (bottom.state == Recency.HIR_NONRESIDENT) {
                    evicted.add(bottom);
                }
            }
        }
        
        @Override
        public void onEntryMiss(final HashEntry<K, V> en) {
            final LIRSHashEntry<K, V> e = (LIRSHashEntry)en;
            final Set<HashEntry<K, V>> evicted = e.miss();
            this.removeFromSegment(evicted);
        }
        
        private void removeFromSegment(final Set<HashEntry<K, V>> evicted) {
            for (final HashEntry<K, V> e : evicted) {
                ((LIRSHashEntry)e).evict();
                this.segment.remove(e.key, e.hash, null);
            }
        }
        
        @Override
        public boolean onEntryHit(final HashEntry<K, V> e) {
            this.accessQueue.add((LIRSHashEntry)e);
            final int size = this.accessQueueSize.incrementAndGet();
            return size >= this.maxBatchQueueSize * this.batchThresholdFactor;
        }
        
        @Override
        public boolean thresholdExpired() {
            return this.accessQueueSize.get() >= this.maxBatchQueueSize;
        }
        
        @Override
        public void onEntryRemove(final HashEntry<K, V> e) {
            assert this.segment.isHeldByCurrentThread();
            ((LIRSHashEntry)e).remove();
            int removed = 0;
            while (this.accessQueue.remove(e)) {
                ++removed;
            }
            this.accessQueueSize.addAndGet(-removed);
        }
        
        @Override
        public void clear() {
            assert this.segment.isHeldByCurrentThread();
            int removed = 0;
            while (this.accessQueue.poll() != null) {
                ++removed;
            }
            this.accessQueueSize.addAndGet(-removed);
        }
        
        @Override
        public Eviction strategy() {
            return Eviction.LIRS;
        }
        
        private LIRSHashEntry<K, V> stackBottom() {
            final LIRSHashEntry<K, V> bottom = this.header.previousInStack;
            return (bottom == this.header) ? null : bottom;
        }
        
        private LIRSHashEntry<K, V> queueFront() {
            final LIRSHashEntry<K, V> front = this.header.nextInQueue;
            return (front == this.header) ? null : front;
        }
        
        private LIRSHashEntry<K, V> queueEnd() {
            final LIRSHashEntry<K, V> end = this.header.previousInQueue;
            return (end == this.header) ? null : end;
        }
        
        @Override
        public HashEntry<K, V> createNewEntry(final K key, final int hash, final HashEntry<K, V> next, final V value) {
            return new LIRSHashEntry<K, V>(this, key, hash, next, value);
        }
    }
    
    static final class Segment<K, V> extends ReentrantLock
    {
        private static final long serialVersionUID = 2249069246763182397L;
        transient volatile int count;
        transient int modCount;
        transient int threshold;
        transient volatile HashEntry<K, V>[] table;
        final float loadFactor;
        final int evictCap;
        final transient EvictionPolicy<K, V> eviction;
        
        Segment(final int cap, final int evictCap, final float lf, final Eviction es) {
            this.loadFactor = lf;
            this.evictCap = evictCap;
            this.eviction = es.make(this, evictCap, lf);
            this.setTable(HashEntry.newArray(cap));
        }
        
        private static <K, V> Segment<K, V>[] newArray(final int i) {
            return new Segment[i];
        }
        
        void setTable(final HashEntry<K, V>[] newTable) {
            this.threshold = (int)(newTable.length * this.loadFactor);
            this.table = newTable;
        }
        
        HashEntry<K, V> getFirst(final int hash) {
            final HashEntry<K, V>[] tab = this.table;
            return tab[hash & tab.length - 1];
        }
        
        V readValueUnderLock(final HashEntry<K, V> e) {
            this.lock();
            try {
                return e.value;
            }
            finally {
                this.unlock();
            }
        }
        
        V get(final Object key, final int hash) {
            final int c = this.count;
            if (c != 0) {
                V result = null;
                HashEntry<K, V> e = this.getFirst(hash);
                while (e != null) {
                    if (e.hash == hash && key.equals(e.key)) {
                        final V v = e.value;
                        if (v != null) {
                            result = v;
                            break;
                        }
                        result = this.readValueUnderLock(e);
                        break;
                    }
                    else {
                        e = e.next;
                    }
                }
                if (result != null && this.eviction.onEntryHit(e)) {
                    this.attemptEviction(false);
                }
                return result;
            }
            return null;
        }
        
        boolean containsKey(final Object key, final int hash) {
            if (this.count != 0) {
                for (HashEntry<K, V> e = this.getFirst(hash); e != null; e = e.next) {
                    if (e.hash == hash && key.equals(e.key)) {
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
                        V v = e.value;
                        if (v == null) {
                            v = this.readValueUnderLock(e);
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
                HashEntry<K, V> e;
                for (e = this.getFirst(hash); e != null && (e.hash != hash || !key.equals(e.key)); e = e.next) {}
                boolean replaced = false;
                if (e != null && oldValue.equals(e.value)) {
                    replaced = true;
                    e.value = newValue;
                    if (this.eviction.onEntryHit(e)) {
                        this.attemptEviction(true);
                    }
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
                HashEntry<K, V> e;
                for (e = this.getFirst(hash); e != null && (e.hash != hash || !key.equals(e.key)); e = e.next) {}
                V oldValue = null;
                if (e != null) {
                    oldValue = e.value;
                    e.value = newValue;
                    if (this.eviction.onEntryHit(e)) {
                        this.attemptEviction(true);
                    }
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
                int c = this.count;
                ++c;
                final HashEntry<K, V>[] tab = this.table;
                final int index = hash & tab.length - 1;
                HashEntry<K, V> e;
                HashEntry<K, V> first;
                for (first = (e = tab[index]); e != null && (e.hash != hash || !key.equals(e.key)); e = e.next) {}
                V oldValue;
                if (e != null) {
                    oldValue = e.value;
                    if (!onlyIfAbsent) {
                        e.value = value;
                        this.eviction.onEntryHit(e);
                    }
                }
                else {
                    oldValue = null;
                    ++this.modCount;
                    if ((this.count = c) > this.evictCap) {
                        this.eviction.execute();
                        first = tab[index];
                    }
                    tab[index] = this.eviction.createNewEntry(key, hash, first, value);
                    this.eviction.onEntryMiss(tab[index]);
                }
                return oldValue;
            }
            finally {
                this.unlock();
            }
        }
        
        V remove(final Object key, final int hash, final Object value) {
            this.lock();
            try {
                final int c = this.count - 1;
                final HashEntry<K, V>[] tab = this.table;
                final int index = hash & tab.length - 1;
                HashEntry<K, V> e;
                HashEntry<K, V> first;
                for (first = (e = tab[index]); e != null && (e.hash != hash || !key.equals(e.key)); e = e.next) {}
                V oldValue = null;
                if (e != null) {
                    final V v = e.value;
                    if (value == null || value.equals(v)) {
                        oldValue = v;
                        ++this.modCount;
                        this.eviction.onEntryRemove(e);
                        HashEntry<K, V> newFirst = e.next;
                        for (HashEntry<K, V> p = first; p != e; p = p.next) {
                            this.eviction.onEntryRemove(p);
                            newFirst = this.eviction.createNewEntry(p.key, p.hash, newFirst, p.value);
                            this.eviction.onEntryMiss(newFirst);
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
        
        void clear() {
            if (this.count != 0) {
                this.lock();
                try {
                    final HashEntry<K, V>[] tab = this.table;
                    Arrays.fill(tab, null);
                    ++this.modCount;
                    this.eviction.clear();
                    this.count = 0;
                }
                finally {
                    this.unlock();
                }
            }
        }
        
        private void attemptEviction(final boolean lockedAlready) {
            boolean obtainedLock = lockedAlready || this.tryLock();
            if (!obtainedLock && this.eviction.thresholdExpired()) {
                this.lock();
                obtainedLock = true;
            }
            if (obtainedLock) {
                try {
                    if (this.eviction.thresholdExpired()) {
                        this.eviction.execute();
                    }
                }
                finally {
                    if (!lockedAlready) {
                        this.unlock();
                    }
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
        
        HashIterator() {
            this.nextSegmentIndex = BoundedConcurrentHashMap.this.segments.length - 1;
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
                final Segment<K, V> seg = BoundedConcurrentHashMap.this.segments[this.nextSegmentIndex--];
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
            return this.nextEntry != null;
        }
        
        HashEntry<K, V> nextEntry() {
            if (this.nextEntry == null) {
                throw new NoSuchElementException();
            }
            this.lastReturned = this.nextEntry;
            this.advance();
            return this.lastReturned;
        }
        
        public void remove() {
            if (this.lastReturned == null) {
                throw new IllegalStateException();
            }
            BoundedConcurrentHashMap.this.remove(this.lastReturned.key);
            this.lastReturned = null;
        }
    }
    
    final class KeyIterator extends HashIterator implements Iterator<K>, Enumeration<K>
    {
        @Override
        public K next() {
            return super.nextEntry().key;
        }
        
        @Override
        public K nextElement() {
            return super.nextEntry().key;
        }
    }
    
    final class ValueIterator extends HashIterator implements Iterator<V>, Enumeration<V>
    {
        @Override
        public V next() {
            return super.nextEntry().value;
        }
        
        @Override
        public V nextElement() {
            return super.nextEntry().value;
        }
    }
    
    final class WriteThroughEntry extends SimpleEntry<K, V>
    {
        private static final long serialVersionUID = -7041346694785573824L;
        
        WriteThroughEntry(final K k, final V v) {
            super(k, v);
        }
        
        @Override
        public V setValue(final V value) {
            if (value == null) {
                throw new NullPointerException();
            }
            final V v = super.setValue(value);
            BoundedConcurrentHashMap.this.put(((SimpleEntry<K, V>)this).getKey(), value);
            return v;
        }
    }
    
    final class EntryIterator extends HashIterator implements Iterator<Map.Entry<K, V>>
    {
        @Override
        public Map.Entry<K, V> next() {
            final HashEntry<K, V> e = super.nextEntry();
            return new WriteThroughEntry(e.key, e.value);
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
            return BoundedConcurrentHashMap.this.size();
        }
        
        @Override
        public boolean isEmpty() {
            return BoundedConcurrentHashMap.this.isEmpty();
        }
        
        @Override
        public boolean contains(final Object o) {
            return BoundedConcurrentHashMap.this.containsKey(o);
        }
        
        @Override
        public boolean remove(final Object o) {
            return BoundedConcurrentHashMap.this.remove(o) != null;
        }
        
        @Override
        public void clear() {
            BoundedConcurrentHashMap.this.clear();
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
            return BoundedConcurrentHashMap.this.size();
        }
        
        @Override
        public boolean isEmpty() {
            return BoundedConcurrentHashMap.this.isEmpty();
        }
        
        @Override
        public boolean contains(final Object o) {
            return BoundedConcurrentHashMap.this.containsValue(o);
        }
        
        @Override
        public void clear() {
            BoundedConcurrentHashMap.this.clear();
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
            final V v = BoundedConcurrentHashMap.this.get(e.getKey());
            return v != null && v.equals(e.getValue());
        }
        
        @Override
        public boolean remove(final Object o) {
            if (!(o instanceof Map.Entry)) {
                return false;
            }
            final Map.Entry<?, ?> e = (Map.Entry<?, ?>)o;
            return BoundedConcurrentHashMap.this.remove(e.getKey(), e.getValue());
        }
        
        @Override
        public int size() {
            return BoundedConcurrentHashMap.this.size();
        }
        
        @Override
        public boolean isEmpty() {
            return BoundedConcurrentHashMap.this.isEmpty();
        }
        
        @Override
        public void clear() {
            BoundedConcurrentHashMap.this.clear();
        }
    }
    
    public interface EvictionPolicy<K, V>
    {
        public static final int MAX_BATCH_SIZE = 64;
        
        HashEntry<K, V> createNewEntry(final K p0, final int p1, final HashEntry<K, V> p2, final V p3);
        
        void execute();
        
        void onEntryMiss(final HashEntry<K, V> p0);
        
        boolean onEntryHit(final HashEntry<K, V> p0);
        
        void onEntryRemove(final HashEntry<K, V> p0);
        
        void clear();
        
        Eviction strategy();
        
        boolean thresholdExpired();
    }
}

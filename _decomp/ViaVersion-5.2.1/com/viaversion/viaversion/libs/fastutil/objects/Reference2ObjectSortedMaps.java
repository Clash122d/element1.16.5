// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.fastutil.objects;

import java.util.SortedMap;
import java.util.Set;
import java.util.NoSuchElementException;
import java.io.Serializable;
import java.util.Objects;
import java.util.Map;
import java.util.Comparator;

public final class Reference2ObjectSortedMaps
{
    public static final EmptySortedMap EMPTY_MAP;
    
    private Reference2ObjectSortedMaps() {
    }
    
    public static <K> Comparator<? super Map.Entry<K, ?>> entryComparator(final Comparator<? super K> comparator) {
        return (x, y) -> comparator.compare(x.getKey(), y.getKey());
    }
    
    public static <K, V> ObjectBidirectionalIterator<Reference2ObjectMap.Entry<K, V>> fastIterator(final Reference2ObjectSortedMap<K, V> map) {
        final ObjectSortedSet<Reference2ObjectMap.Entry<K, V>> entries = map.reference2ObjectEntrySet();
        return (entries instanceof Reference2ObjectSortedMap.FastSortedEntrySet) ? ((Reference2ObjectSortedMap.FastSortedEntrySet)entries).fastIterator() : entries.iterator();
    }
    
    public static <K, V> ObjectBidirectionalIterable<Reference2ObjectMap.Entry<K, V>> fastIterable(final Reference2ObjectSortedMap<K, V> map) {
        final ObjectSortedSet<Reference2ObjectMap.Entry<K, V>> entries = map.reference2ObjectEntrySet();
        ObjectBidirectionalIterable<Reference2ObjectMap.Entry<K, V>> objectBidirectionalIterable;
        if (entries instanceof Reference2ObjectSortedMap.FastSortedEntrySet) {
            final Reference2ObjectSortedMap.FastSortedEntrySet obj = (Reference2ObjectSortedMap.FastSortedEntrySet)entries;
            Objects.requireNonNull(obj);
            objectBidirectionalIterable = obj::fastIterator;
        }
        else {
            objectBidirectionalIterable = entries;
        }
        return objectBidirectionalIterable;
    }
    
    public static <K, V> Reference2ObjectSortedMap<K, V> emptyMap() {
        return Reference2ObjectSortedMaps.EMPTY_MAP;
    }
    
    public static <K, V> Reference2ObjectSortedMap<K, V> singleton(final K key, final V value) {
        return new Singleton<K, V>(key, value);
    }
    
    public static <K, V> Reference2ObjectSortedMap<K, V> singleton(final K key, final V value, final Comparator<? super K> comparator) {
        return new Singleton<K, V>(key, value, comparator);
    }
    
    public static <K, V> Reference2ObjectSortedMap<K, V> synchronize(final Reference2ObjectSortedMap<K, V> m) {
        return (Reference2ObjectSortedMap<K, V>)new Reference2ObjectSortedMaps.SynchronizedSortedMap((Reference2ObjectSortedMap)m);
    }
    
    public static <K, V> Reference2ObjectSortedMap<K, V> synchronize(final Reference2ObjectSortedMap<K, V> m, final Object sync) {
        return (Reference2ObjectSortedMap<K, V>)new Reference2ObjectSortedMaps.SynchronizedSortedMap((Reference2ObjectSortedMap)m, sync);
    }
    
    public static <K, V> Reference2ObjectSortedMap<K, V> unmodifiable(final Reference2ObjectSortedMap<K, ? extends V> m) {
        return (Reference2ObjectSortedMap<K, V>)new Reference2ObjectSortedMaps.UnmodifiableSortedMap((Reference2ObjectSortedMap)m);
    }
    
    static {
        EMPTY_MAP = new EmptySortedMap();
    }
    
    public static class EmptySortedMap<K, V> extends Reference2ObjectMaps.EmptyMap<K, V> implements Reference2ObjectSortedMap<K, V>, Serializable, Cloneable
    {
        private static final long serialVersionUID = -7046029254386353129L;
        
        protected EmptySortedMap() {
        }
        
        @Override
        public Comparator<? super K> comparator() {
            return null;
        }
        
        @Override
        public ObjectSortedSet<Reference2ObjectMap.Entry<K, V>> reference2ObjectEntrySet() {
            return ObjectSortedSets.EMPTY_SET;
        }
        
        @Override
        public ObjectSortedSet<Map.Entry<K, V>> entrySet() {
            return ObjectSortedSets.EMPTY_SET;
        }
        
        @Override
        public ReferenceSortedSet<K> keySet() {
            return ReferenceSortedSets.EMPTY_SET;
        }
        
        @Override
        public Reference2ObjectSortedMap<K, V> subMap(final K from, final K to) {
            return Reference2ObjectSortedMaps.EMPTY_MAP;
        }
        
        @Override
        public Reference2ObjectSortedMap<K, V> headMap(final K to) {
            return Reference2ObjectSortedMaps.EMPTY_MAP;
        }
        
        @Override
        public Reference2ObjectSortedMap<K, V> tailMap(final K from) {
            return Reference2ObjectSortedMaps.EMPTY_MAP;
        }
        
        @Override
        public K firstKey() {
            throw new NoSuchElementException();
        }
        
        @Override
        public K lastKey() {
            throw new NoSuchElementException();
        }
    }
    
    public static class Singleton<K, V> extends Reference2ObjectMaps.Singleton<K, V> implements Reference2ObjectSortedMap<K, V>, Serializable, Cloneable
    {
        private static final long serialVersionUID = -7046029254386353129L;
        protected final Comparator<? super K> comparator;
        
        protected Singleton(final K key, final V value, final Comparator<? super K> comparator) {
            super(key, value);
            this.comparator = comparator;
        }
        
        protected Singleton(final K key, final V value) {
            this(key, value, null);
        }
        
        final int compare(final K k1, final K k2) {
            return (this.comparator == null) ? ((Comparable)k1).compareTo(k2) : this.comparator.compare((Object)k1, (Object)k2);
        }
        
        @Override
        public Comparator<? super K> comparator() {
            return this.comparator;
        }
        
        @Override
        public ObjectSortedSet<Reference2ObjectMap.Entry<K, V>> reference2ObjectEntrySet() {
            if (this.entries == null) {
                this.entries = (ObjectSet<Reference2ObjectMap.Entry<K, V>>)ObjectSortedSets.singleton(new AbstractReference2ObjectMap.BasicEntry(this.key, this.value), (Comparator<? super AbstractReference2ObjectMap.BasicEntry>)Reference2ObjectSortedMaps.entryComparator((Comparator<? super Object>)this.comparator));
            }
            return (ObjectSortedSet)this.entries;
        }
        
        @Override
        public ObjectSortedSet<Map.Entry<K, V>> entrySet() {
            return (ObjectSortedSet<Map.Entry<K, V>>)this.reference2ObjectEntrySet();
        }
        
        @Override
        public ReferenceSortedSet<K> keySet() {
            if (this.keys == null) {
                this.keys = ReferenceSortedSets.singleton(this.key, this.comparator);
            }
            return (ReferenceSortedSet)this.keys;
        }
        
        @Override
        public Reference2ObjectSortedMap<K, V> subMap(final K from, final K to) {
            if (this.compare(from, this.key) <= 0 && this.compare(this.key, to) < 0) {
                return this;
            }
            return Reference2ObjectSortedMaps.EMPTY_MAP;
        }
        
        @Override
        public Reference2ObjectSortedMap<K, V> headMap(final K to) {
            if (this.compare(this.key, to) < 0) {
                return this;
            }
            return Reference2ObjectSortedMaps.EMPTY_MAP;
        }
        
        @Override
        public Reference2ObjectSortedMap<K, V> tailMap(final K from) {
            if (this.compare(from, this.key) <= 0) {
                return this;
            }
            return Reference2ObjectSortedMaps.EMPTY_MAP;
        }
        
        @Override
        public K firstKey() {
            return this.key;
        }
        
        @Override
        public K lastKey() {
            return this.key;
        }
    }
}

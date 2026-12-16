// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi;

import java.util.Collection;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.util.Iterator;
import java.util.TreeMap;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.BasicCollectionPersister;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import java.util.SortedMap;

@Incubating
public class PersistentSortedMap<K, E> extends PersistentMap<K, E> implements SortedMap<K, E>
{
    protected Comparator<? super K> comparator;
    
    public PersistentSortedMap() {
    }
    
    public PersistentSortedMap(final SharedSessionContractImplementor session, final Comparator<K> comparator) {
        super(session);
        this.comparator = comparator;
    }
    
    public PersistentSortedMap(final SharedSessionContractImplementor session, final SortedMap<K, E> map) {
        super(session, map);
        this.comparator = map.comparator();
    }
    
    protected Serializable snapshot(final BasicCollectionPersister persister) throws HibernateException {
        final TreeMap<K, E> clonedMap = new TreeMap<K, E>(this.comparator);
        for (final Map.Entry<K, E> e : this.map.entrySet()) {
            clonedMap.put(e.getKey(), (E)persister.getElementType().deepCopy(e.getValue(), persister.getFactory()));
        }
        return clonedMap;
    }
    
    public void setComparator(final Comparator<? super K> comparator) {
        this.comparator = comparator;
    }
    
    @Override
    public Comparator<? super K> comparator() {
        return this.comparator;
    }
    
    @Override
    public SortedMap<K, E> subMap(final K fromKey, final K toKey) {
        this.read();
        final SortedMap<K, E> subMap = ((SortedMap)this.map).subMap(fromKey, toKey);
        return new SortedSubMap(subMap);
    }
    
    @Override
    public SortedMap<K, E> headMap(final K toKey) {
        this.read();
        final SortedMap<K, E> headMap = ((SortedMap)this.map).headMap(toKey);
        return new SortedSubMap(headMap);
    }
    
    @Override
    public SortedMap<K, E> tailMap(final K fromKey) {
        this.read();
        final SortedMap<K, E> tailMap = ((SortedMap)this.map).tailMap(fromKey);
        return new SortedSubMap(tailMap);
    }
    
    @Override
    public K firstKey() {
        this.read();
        return ((SortedMap)this.map).firstKey();
    }
    
    @Override
    public K lastKey() {
        this.read();
        return ((SortedMap)this.map).lastKey();
    }
    
    class SortedSubMap implements SortedMap<K, E>
    {
        SortedMap<K, E> subMap;
        
        SortedSubMap(final SortedMap<K, E> subMap) {
            this.subMap = subMap;
        }
        
        @Override
        public int size() {
            return this.subMap.size();
        }
        
        @Override
        public boolean isEmpty() {
            return this.subMap.isEmpty();
        }
        
        @Override
        public boolean containsKey(final Object key) {
            return this.subMap.containsKey(key);
        }
        
        @Override
        public boolean containsValue(final Object key) {
            return this.subMap.containsValue(key);
        }
        
        @Override
        public E get(final Object key) {
            return this.subMap.get(key);
        }
        
        @Override
        public E put(final K key, final E value) {
            PersistentSortedMap.this.write();
            return this.subMap.put(key, value);
        }
        
        @Override
        public E remove(final Object key) {
            PersistentSortedMap.this.write();
            return this.subMap.remove(key);
        }
        
        @Override
        public void putAll(final Map<? extends K, ? extends E> other) {
            PersistentSortedMap.this.write();
            this.subMap.putAll((Map<?, ?>)other);
        }
        
        @Override
        public void clear() {
            PersistentSortedMap.this.write();
            this.subMap.clear();
        }
        
        @Override
        public Set<K> keySet() {
            return new SetProxy<K>(this.subMap.keySet());
        }
        
        @Override
        public Collection<E> values() {
            return new SetProxy<E>(this.subMap.values());
        }
        
        @Override
        public Set<Map.Entry<K, E>> entrySet() {
            return (Set<Map.Entry<K, E>>)new EntrySetProxy((Set<Map.Entry<K, E>>)this.subMap.entrySet());
        }
        
        @Override
        public Comparator<? super K> comparator() {
            return this.subMap.comparator();
        }
        
        @Override
        public SortedMap<K, E> subMap(final K fromKey, final K toKey) {
            final SortedMap<K, E> subMap = this.subMap.subMap(fromKey, toKey);
            return new SortedSubMap(subMap);
        }
        
        @Override
        public SortedMap<K, E> headMap(final K toKey) {
            final SortedMap<K, E> headMap = this.subMap.headMap(toKey);
            return new SortedSubMap(headMap);
        }
        
        @Override
        public SortedMap<K, E> tailMap(final K fromKey) {
            final SortedMap<K, E> tailMap = this.subMap.tailMap(fromKey);
            return new SortedSubMap(tailMap);
        }
        
        @Override
        public K firstKey() {
            return this.subMap.firstKey();
        }
        
        @Override
        public K lastKey() {
            return this.subMap.lastKey();
        }
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi;

import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.util.Iterator;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import java.util.Map;

@Incubating
public class PersistentMap<K, E> extends AbstractPersistentCollection<E> implements Map<K, E>
{
    protected Map<K, E> map;
    
    public PersistentMap() {
    }
    
    public PersistentMap(final SharedSessionContractImplementor session) {
        super(session);
    }
    
    public PersistentMap(final SharedSessionContractImplementor session, final Map<K, E> map) {
        super(session);
        this.map = map;
        this.setInitialized();
        this.setDirectlyAccessible(true);
    }
    
    @Override
    public Serializable getSnapshot(final CollectionPersister persister) throws HibernateException {
        final HashMap<K, E> clonedMap = CollectionHelper.mapOfSize(this.map.size());
        for (final Entry<K, E> e : this.map.entrySet()) {
            final E copy = (E)persister.getElementType().deepCopy(e.getValue(), persister.getFactory());
            clonedMap.put(e.getKey(), copy);
        }
        return clonedMap;
    }
    
    @Override
    public Collection<E> getOrphans(final Serializable snapshot, final String entityName) throws HibernateException {
        final Map<K, E> sn = (Map<K, E>)snapshot;
        return AbstractPersistentCollection.getOrphans(sn.values(), this.map.values(), entityName, this.getSession());
    }
    
    @Override
    public void initializeEmptyCollection(final CollectionPersister persister) {
        assert this.map == null;
        this.map = (Map)persister.getCollectionSemantics().instantiateRaw(0, persister);
        this.endRead();
    }
    
    @Override
    public boolean equalsSnapshot(final CollectionPersister persister) throws HibernateException {
        final Type elementType = persister.getElementType();
        final Map<?, ?> snapshotMap = (Map<?, ?>)this.getSnapshot();
        if (snapshotMap.size() != this.map.size()) {
            return false;
        }
        for (final Entry<?, ?> entry : this.map.entrySet()) {
            if (elementType.isDirty(entry.getValue(), snapshotMap.get(entry.getKey()), this.getSession())) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public boolean isSnapshotEmpty(final Serializable snapshot) {
        return ((Map)snapshot).isEmpty();
    }
    
    @Override
    public boolean isWrapper(final Object collection) {
        return this.map == collection;
    }
    
    @Override
    public int size() {
        return this.readSize() ? this.getCachedSize() : this.map.size();
    }
    
    @Override
    public boolean isEmpty() {
        return this.readSize() ? (this.getCachedSize() == 0) : this.map.isEmpty();
    }
    
    @Override
    public boolean containsKey(final Object key) {
        final Boolean exists = this.readIndexExistence(key);
        return (exists == null) ? this.map.containsKey(key) : exists;
    }
    
    @Override
    public boolean containsValue(final Object value) {
        final Boolean exists = this.readElementExistence(value);
        return (exists == null) ? this.map.containsValue(value) : exists;
    }
    
    @Override
    public E get(final Object key) {
        final Object result = this.readElementByIndex(key);
        return (E)((result == PersistentMap.UNKNOWN) ? this.map.get(key) : result);
    }
    
    @Override
    public E put(final K key, final E value) {
        if (this.isPutQueueEnabled()) {
            final Object old = this.readElementByIndex(key);
            if (old != PersistentMap.UNKNOWN) {
                this.queueOperation((DelayedOperation<E>)new Put(key, value, (E)old));
                return (E)old;
            }
        }
        this.initialize(true);
        final E old2 = this.map.put(key, value);
        if (value != old2) {
            this.dirty();
        }
        return old2;
    }
    
    @Override
    public E remove(final Object key) {
        if (this.isPutQueueEnabled()) {
            final Object old = this.readElementByIndex(key);
            if (old != PersistentMap.UNKNOWN) {
                this.elementRemoved = true;
                this.queueOperation((DelayedOperation<E>)new Remove((K)key, (E)old));
                return (E)old;
            }
        }
        this.initialize(true);
        if (this.map.containsKey(key)) {
            this.elementRemoved = true;
            this.dirty();
        }
        return this.map.remove(key);
    }
    
    @Override
    public void putAll(final Map<? extends K, ? extends E> puts) {
        if (puts.size() > 0) {
            this.initialize(true);
            for (final Entry<? extends K, ? extends E> entry : puts.entrySet()) {
                this.put(entry.getKey(), entry.getValue());
            }
        }
    }
    
    @Override
    public void clear() {
        if (this.isClearQueueEnabled()) {
            this.queueOperation(new Clear());
        }
        else {
            this.initialize(true);
            if (!this.map.isEmpty()) {
                this.dirty();
                this.map.clear();
            }
        }
    }
    
    @Override
    public Set<K> keySet() {
        this.read();
        return new SetProxy<K>(this.map.keySet());
    }
    
    @Override
    public Collection<E> values() {
        this.read();
        return new SetProxy<E>(this.map.values());
    }
    
    @Override
    public Set<Entry<K, E>> entrySet() {
        this.read();
        return new EntrySetProxy(this.map.entrySet());
    }
    
    @Override
    public boolean empty() {
        return this.map.isEmpty();
    }
    
    @Override
    public String toString() {
        this.read();
        return this.map.toString();
    }
    
    @Override
    public Iterator<Entry<K, E>> entries(final CollectionPersister persister) {
        return this.map.entrySet().iterator();
    }
    
    @Override
    public void injectLoadedState(final PluralAttributeMapping attributeMapping, final List<?> loadingState) {
        assert this.isInitializing();
        assert this.map == null;
        final CollectionPersister collectionDescriptor = attributeMapping.getCollectionDescriptor();
        this.map = (Map)collectionDescriptor.getCollectionSemantics().instantiateRaw(loadingState.size(), collectionDescriptor);
        for (int i = 0; i < loadingState.size(); ++i) {
            final Object[] keyVal = (Object)loadingState.get(i);
            this.map.put((K)keyVal[0], (E)keyVal[1]);
        }
    }
    
    @Override
    public void initializeFromCache(final CollectionPersister persister, final Object disassembled, final Object owner) throws HibernateException {
        final Serializable[] array = (Serializable[])disassembled;
        final int size = array.length;
        this.map = (Map)persister.getCollectionSemantics().instantiateRaw(size, persister);
        for (int i = 0; i < size; i += 2) {
            this.map.put((K)persister.getIndexType().assemble(array[i], this.getSession(), owner), (E)persister.getElementType().assemble(array[i + 1], this.getSession(), owner));
        }
    }
    
    @Override
    public Object disassemble(final CollectionPersister persister) throws HibernateException {
        final Serializable[] result = new Serializable[this.map.size() * 2];
        final Iterator<Entry<K, E>> itr = this.map.entrySet().iterator();
        int i = 0;
        while (itr.hasNext()) {
            final Entry<K, E> e = itr.next();
            result[i++] = persister.getIndexType().disassemble(e.getKey(), this.getSession(), null);
            result[i++] = persister.getElementType().disassemble(e.getValue(), this.getSession(), null);
        }
        return result;
    }
    
    @Override
    public Iterator<?> getDeletes(final CollectionPersister persister, final boolean indexIsFormula) throws HibernateException {
        final List<Object> deletes = new ArrayList<Object>();
        for (final Entry<?, ?> e : ((Map)this.getSnapshot()).entrySet()) {
            final Object key = e.getKey();
            if (e.getValue() != null && this.map.get(key) == null) {
                deletes.add(indexIsFormula ? e.getValue() : key);
            }
        }
        return deletes.iterator();
    }
    
    @Override
    public boolean needsInserting(final Object entry, final int i, final Type elemType) throws HibernateException {
        final Map<?, ?> sn = (Map<?, ?>)this.getSnapshot();
        final Entry<?, ?> e = (Entry<?, ?>)entry;
        return e.getValue() != null && sn.get(e.getKey()) == null;
    }
    
    @Override
    public boolean needsUpdating(final Object entry, final int i, final Type elemType) throws HibernateException {
        final Map<?, ?> sn = (Map<?, ?>)this.getSnapshot();
        final Entry<?, ?> e = (Entry<?, ?>)entry;
        final Object snValue = sn.get(e.getKey());
        return e.getValue() != null && snValue != null && elemType.isDirty(snValue, e.getValue(), this.getSession());
    }
    
    @Override
    public Object getIndex(final Object entry, final int i, final CollectionPersister persister) {
        return ((Entry)entry).getKey();
    }
    
    @Override
    public Object getElement(final Object entry) {
        return ((Entry)entry).getValue();
    }
    
    @Override
    public Object getSnapshotElement(final Object entry, final int i) {
        final Map<?, ?> sn = (Map<?, ?>)this.getSnapshot();
        return sn.get(((Entry)entry).getKey());
    }
    
    @Override
    public boolean equals(final Object other) {
        this.read();
        return this.map.equals(other);
    }
    
    @Override
    public int hashCode() {
        this.read();
        return this.map.hashCode();
    }
    
    @Override
    public boolean entryExists(final Object entry, final int i) {
        return ((Entry)entry).getValue() != null;
    }
    
    class EntrySetProxy implements Set<Entry<K, E>>
    {
        private final Set<Entry<K, E>> set;
        
        EntrySetProxy(final Set<Entry<K, E>> set) {
            this.set = set;
        }
        
        @Override
        public boolean add(final Entry<K, E> entry) {
            return this.set.add(entry);
        }
        
        @Override
        public boolean addAll(final Collection<? extends Entry<K, E>> entries) {
            return this.set.addAll(entries);
        }
        
        @Override
        public void clear() {
            PersistentMap.this.write();
            this.set.clear();
        }
        
        @Override
        public boolean contains(final Object entry) {
            return this.set.contains(entry);
        }
        
        @Override
        public boolean containsAll(final Collection<?> entries) {
            return this.set.containsAll(entries);
        }
        
        @Override
        public boolean isEmpty() {
            return this.set.isEmpty();
        }
        
        @Override
        public Iterator<Entry<K, E>> iterator() {
            return new EntryIteratorProxy(this.set.iterator());
        }
        
        @Override
        public boolean remove(final Object entry) {
            PersistentMap.this.write();
            return this.set.remove(entry);
        }
        
        @Override
        public boolean removeAll(final Collection<?> entries) {
            PersistentMap.this.write();
            return this.set.removeAll(entries);
        }
        
        @Override
        public boolean retainAll(final Collection<?> entries) {
            PersistentMap.this.write();
            return this.set.retainAll(entries);
        }
        
        @Override
        public int size() {
            return this.set.size();
        }
        
        @Override
        public Object[] toArray() {
            return this.set.toArray();
        }
        
        @Override
        public <A> A[] toArray(final A[] array) {
            return this.set.toArray(array);
        }
    }
    
    final class EntryIteratorProxy implements Iterator<Entry<K, E>>
    {
        private final Iterator<Entry<K, E>> iter;
        
        EntryIteratorProxy(final Iterator<Entry<K, E>> iter) {
            this.iter = iter;
        }
        
        @Override
        public boolean hasNext() {
            return this.iter.hasNext();
        }
        
        @Override
        public Entry<K, E> next() {
            return new MapEntryProxy(this.iter.next());
        }
        
        @Override
        public void remove() {
            PersistentMap.this.write();
            this.iter.remove();
        }
    }
    
    final class MapEntryProxy implements Entry<K, E>
    {
        private final Entry<K, E> me;
        
        MapEntryProxy(final Entry<K, E> me) {
            this.me = me;
        }
        
        @Override
        public K getKey() {
            return this.me.getKey();
        }
        
        @Override
        public E getValue() {
            return this.me.getValue();
        }
        
        @Override
        public boolean equals(final Object o) {
            return this.me.equals(o);
        }
        
        @Override
        public int hashCode() {
            return this.me.hashCode();
        }
        
        @Override
        public E setValue(final E value) {
            PersistentMap.this.write();
            return this.me.setValue(value);
        }
    }
    
    final class Clear implements DelayedOperation<E>
    {
        @Override
        public void operate() {
            PersistentMap.this.map.clear();
        }
        
        @Override
        public E getAddedInstance() {
            return null;
        }
        
        @Override
        public E getOrphan() {
            throw new UnsupportedOperationException("queued clear cannot be used with orphan delete");
        }
    }
    
    abstract class AbstractMapValueDelayedOperation extends AbstractValueDelayedOperation
    {
        private final K index;
        
        protected AbstractMapValueDelayedOperation(final K index, final E addedValue, final E orphan) {
            PersistentMap.this.super(addedValue, orphan);
            this.index = index;
        }
        
        protected final K getIndex() {
            return this.index;
        }
    }
    
    final class Put extends AbstractMapValueDelayedOperation
    {
        public Put(final K index, final E addedValue, final E orphan) {
            super(index, addedValue, orphan);
        }
        
        @Override
        public void operate() {
            PersistentMap.this.map.put(this.getIndex(), this.getAddedInstance());
        }
    }
    
    final class Remove extends AbstractMapValueDelayedOperation
    {
        public Remove(final K index, final E orphan) {
            super(index, null, orphan);
        }
        
        @Override
        public void operate() {
            PersistentMap.this.map.remove(this.getIndex());
        }
    }
}

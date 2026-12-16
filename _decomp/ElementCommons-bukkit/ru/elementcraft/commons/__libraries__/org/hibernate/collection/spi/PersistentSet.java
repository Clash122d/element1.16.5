// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi;

import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import java.util.Map;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.util.Iterator;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import java.util.Set;

@Incubating
public class PersistentSet<E> extends AbstractPersistentCollection<E> implements Set<E>
{
    protected Set<E> set;
    
    public PersistentSet() {
    }
    
    public PersistentSet(final SharedSessionContractImplementor session) {
        super(session);
    }
    
    public PersistentSet(final SharedSessionContractImplementor session, final Set<E> set) {
        super(session);
        this.set = set;
        this.setInitialized();
        this.setDirectlyAccessible(true);
    }
    
    @Override
    public Serializable getSnapshot(final CollectionPersister persister) throws HibernateException {
        final HashMap<E, E> clonedSet = CollectionHelper.mapOfSize(this.set.size());
        for (final E aSet : this.set) {
            final E copied = (E)persister.getElementType().deepCopy(aSet, persister.getFactory());
            clonedSet.put(copied, copied);
        }
        return clonedSet;
    }
    
    @Override
    public Collection<E> getOrphans(final Serializable snapshot, final String entityName) throws HibernateException {
        final Map<E, E> sn = (Map<E, E>)snapshot;
        return AbstractPersistentCollection.getOrphans(sn.keySet(), this.set, entityName, this.getSession());
    }
    
    @Override
    public void initializeEmptyCollection(final CollectionPersister persister) {
        assert this.set == null;
        this.set = (Set)persister.getCollectionSemantics().instantiateRaw(0, persister);
        this.endRead();
    }
    
    @Override
    public boolean equalsSnapshot(final CollectionPersister persister) throws HibernateException {
        final Type elementType = persister.getElementType();
        final Map<?, ?> sn = (Map<?, ?>)this.getSnapshot();
        if (sn.size() != this.set.size()) {
            return false;
        }
        for (final Object test : this.set) {
            final Object oldValue = sn.get(test);
            if (oldValue == null || elementType.isDirty(oldValue, test, this.getSession())) {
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
    public void initializeFromCache(final CollectionPersister persister, final Object disassembled, final Object owner) throws HibernateException {
        final Serializable[] array = (Serializable[])disassembled;
        final int size = array.length;
        this.set = (Set)persister.getCollectionSemantics().instantiateRaw(size, persister);
        for (final Serializable arrayElement : array) {
            final Object assembledArrayElement = persister.getElementType().assemble(arrayElement, this.getSession(), owner);
            if (assembledArrayElement != null) {
                this.set.add((E)assembledArrayElement);
            }
        }
    }
    
    @Override
    public boolean empty() {
        return this.set.isEmpty();
    }
    
    @Override
    public int size() {
        return this.readSize() ? this.getCachedSize() : this.set.size();
    }
    
    @Override
    public boolean isEmpty() {
        return this.readSize() ? (this.getCachedSize() == 0) : this.set.isEmpty();
    }
    
    @Override
    public boolean contains(final Object object) {
        final Boolean exists = this.readElementExistence(object);
        return (exists == null) ? this.set.contains(object) : exists;
    }
    
    @Override
    public Iterator<E> iterator() {
        this.read();
        return new IteratorProxy<E>(this.set.iterator());
    }
    
    @Override
    public Object[] toArray() {
        this.read();
        return this.set.toArray();
    }
    
    @Override
    public <A> A[] toArray(final A[] array) {
        this.read();
        return this.set.toArray(array);
    }
    
    @Override
    public boolean add(final E value) {
        final Boolean exists = this.isOperationQueueEnabled() ? this.readElementExistence(value) : null;
        if (exists == null) {
            this.initialize(true);
            if (this.set.add(value)) {
                this.dirty();
                return true;
            }
            return false;
        }
        else {
            if (exists) {
                return false;
            }
            this.queueOperation((DelayedOperation<E>)new SimpleAdd(value));
            return true;
        }
    }
    
    @Override
    public boolean remove(final Object value) {
        final Boolean exists = this.isPutQueueEnabled() ? this.readElementExistence(value) : null;
        if (exists == null) {
            this.initialize(true);
            if (this.set.remove(value)) {
                this.elementRemoved = true;
                this.dirty();
                return true;
            }
            return false;
        }
        else {
            if (exists) {
                this.elementRemoved = true;
                this.queueOperation((DelayedOperation<E>)new SimpleRemove((E)value));
                return true;
            }
            return false;
        }
    }
    
    @Override
    public boolean containsAll(final Collection<?> coll) {
        this.read();
        return this.set.containsAll(coll);
    }
    
    @Override
    public boolean addAll(final Collection<? extends E> coll) {
        if (coll.size() <= 0) {
            return false;
        }
        this.initialize(true);
        if (this.set.addAll(coll)) {
            this.dirty();
            return true;
        }
        return false;
    }
    
    @Override
    public boolean retainAll(final Collection<?> coll) {
        this.initialize(true);
        if (this.set.retainAll(coll)) {
            this.dirty();
            return true;
        }
        return false;
    }
    
    @Override
    public boolean removeAll(final Collection<?> coll) {
        if (coll.size() <= 0) {
            return false;
        }
        this.initialize(true);
        if (this.set.removeAll(coll)) {
            this.elementRemoved = true;
            this.dirty();
            return true;
        }
        return false;
    }
    
    @Override
    public void clear() {
        if (this.isClearQueueEnabled()) {
            this.queueOperation(new Clear());
        }
        else {
            this.initialize(true);
            if (!this.set.isEmpty()) {
                this.set.clear();
                this.dirty();
            }
        }
    }
    
    @Override
    public String toString() {
        this.read();
        return this.set.toString();
    }
    
    @Override
    public void injectLoadedState(final PluralAttributeMapping attributeMapping, final List<?> loadingStateList) {
        final CollectionPersister collectionDescriptor = attributeMapping.getCollectionDescriptor();
        if (loadingStateList != null) {
            (this.set = (Set)attributeMapping.getCollectionDescriptor().getCollectionSemantics().instantiateRaw(loadingStateList.size(), collectionDescriptor)).addAll((Collection<? extends E>)loadingStateList);
        }
        else {
            this.set = (Set)attributeMapping.getCollectionDescriptor().getCollectionSemantics().instantiateRaw(0, collectionDescriptor);
        }
    }
    
    @Override
    public Iterator<E> entries(final CollectionPersister persister) {
        return this.set.iterator();
    }
    
    @Override
    public Object disassemble(final CollectionPersister persister) throws HibernateException {
        final Serializable[] result = new Serializable[this.set.size()];
        final Iterator<E> itr = this.set.iterator();
        int i = 0;
        while (itr.hasNext()) {
            result[i++] = persister.getElementType().disassemble(itr.next(), this.getSession(), null);
        }
        return result;
    }
    
    @Override
    public Iterator<?> getDeletes(final CollectionPersister persister, final boolean indexIsFormula) throws HibernateException {
        final Type elementType = persister.getElementType();
        final Map<?, ?> sn = (Map<?, ?>)this.getSnapshot();
        final ArrayList<Object> deletes = new ArrayList<Object>(sn.size());
        for (final Object test : sn.keySet()) {
            if (!this.set.contains(test)) {
                deletes.add(test);
            }
        }
        for (final Object test : this.set) {
            final Object oldValue = sn.get(test);
            if (oldValue != null && elementType.isDirty(test, oldValue, this.getSession())) {
                deletes.add(oldValue);
            }
        }
        return deletes.iterator();
    }
    
    @Override
    public boolean needsInserting(final Object entry, final int i, final Type elemType) throws HibernateException {
        final Object oldValue = ((Map)this.getSnapshot()).get(entry);
        return (oldValue == null && entry != null) || elemType.isDirty(oldValue, entry, this.getSession());
    }
    
    @Override
    public boolean needsUpdating(final Object entry, final int i, final Type elemType) {
        return false;
    }
    
    @Override
    public boolean isRowUpdatePossible() {
        return false;
    }
    
    @Override
    public Object getIndex(final Object entry, final int i, final CollectionPersister persister) {
        throw new UnsupportedOperationException("Sets don't have indexes");
    }
    
    @Override
    public Object getElement(final Object entry) {
        return entry;
    }
    
    @Override
    public Object getSnapshotElement(final Object entry, final int i) {
        throw new UnsupportedOperationException("Sets don't support updating by element");
    }
    
    @Override
    public boolean equals(final Object other) {
        this.read();
        return this.set.equals(other);
    }
    
    @Override
    public int hashCode() {
        this.read();
        return this.set.hashCode();
    }
    
    @Override
    public boolean entryExists(final Object key, final int i) {
        return key != null;
    }
    
    @Override
    public boolean isWrapper(final Object collection) {
        return this.set == collection;
    }
    
    final class Clear implements DelayedOperation<E>
    {
        @Override
        public void operate() {
            PersistentSet.this.set.clear();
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
    
    final class SimpleAdd extends AbstractValueDelayedOperation
    {
        public SimpleAdd(final E addedValue) {
            PersistentSet.this.super(addedValue, (E)null);
        }
        
        @Override
        public void operate() {
            PersistentSet.this.set.add(this.getAddedInstance());
        }
    }
    
    final class SimpleRemove extends AbstractValueDelayedOperation
    {
        public SimpleRemove(final E orphan) {
            PersistentSet.this.super((E)null, orphan);
        }
        
        @Override
        public void operate() {
            PersistentSet.this.set.remove(this.getOrphan());
        }
    }
}

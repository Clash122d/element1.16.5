// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi;

import java.util.ListIterator;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import java.util.List;

@Incubating
public class PersistentBag<E> extends AbstractPersistentCollection<E> implements List<E>
{
    protected List<E> bag;
    private Collection<E> providedCollection;
    
    public PersistentBag() {
    }
    
    public PersistentBag(final SharedSessionContractImplementor session) {
        super(session);
    }
    
    public PersistentBag(final SharedSessionContractImplementor session, final Collection<E> coll) {
        super(session);
        this.providedCollection = coll;
        if (coll instanceof List) {
            this.bag = (List)coll;
        }
        else {
            this.bag = new ArrayList<E>((Collection<? extends E>)coll);
        }
        this.setInitialized();
        this.setDirectlyAccessible(true);
    }
    
    @Override
    public boolean isWrapper(final Object collection) {
        return this.bag == collection;
    }
    
    @Override
    public boolean isDirectlyProvidedCollection(final Object collection) {
        return this.isDirectlyAccessible() && this.providedCollection == collection;
    }
    
    @Override
    public boolean empty() {
        return this.bag.isEmpty();
    }
    
    @Override
    public Iterator<E> entries(final CollectionPersister persister) {
        return this.bag.iterator();
    }
    
    @Override
    public void injectLoadedState(final PluralAttributeMapping attributeMapping, final List<?> loadingState) {
        assert this.bag == null;
        final CollectionPersister collectionDescriptor = attributeMapping.getCollectionDescriptor();
        final CollectionSemantics<?, ?> collectionSemantics = collectionDescriptor.getCollectionSemantics();
        final int elementCount = (loadingState == null) ? 0 : loadingState.size();
        this.bag = (List)collectionSemantics.instantiateRaw(elementCount, collectionDescriptor);
        if (loadingState != null) {
            for (int i = 0; i < elementCount; ++i) {
                this.bag.add((E)loadingState.get(i));
            }
        }
    }
    
    @Override
    public boolean equalsSnapshot(final CollectionPersister persister) throws HibernateException {
        final Type elementType = persister.getElementType();
        final List<?> sn = (List<?>)this.getSnapshot();
        if (sn.size() != this.bag.size()) {
            return false;
        }
        final Map<Integer, List<Object>> hashToInstancesBag = this.groupByEqualityHash(this.bag, elementType);
        final Map<Integer, List<Object>> hashToInstancesSn = this.groupByEqualityHash(sn, elementType);
        if (hashToInstancesBag.size() != hashToInstancesSn.size()) {
            return false;
        }
        for (final Map.Entry<Integer, List<Object>> hashToInstancesBagEntry : hashToInstancesBag.entrySet()) {
            final Integer hash = hashToInstancesBagEntry.getKey();
            final List<Object> instancesBag = hashToInstancesBagEntry.getValue();
            final List<Object> instancesSn = hashToInstancesSn.get(hash);
            if (instancesSn == null || instancesBag.size() != instancesSn.size()) {
                return false;
            }
        }
        for (final Map.Entry<Integer, List<Object>> hashToInstancesBagEntry : hashToInstancesBag.entrySet()) {
            final Integer hash = hashToInstancesBagEntry.getKey();
            final List<Object> instancesBag = hashToInstancesBagEntry.getValue();
            final List<Object> instancesSn = hashToInstancesSn.get(hash);
            for (final Object instance : instancesBag) {
                if (!this.expectOccurrences(instance, instancesBag, elementType, this.countOccurrences(instance, instancesSn, elementType))) {
                    return false;
                }
            }
        }
        return true;
    }
    
    private Map<Integer, List<Object>> groupByEqualityHash(final List<?> searchedBag, final Type elementType) {
        if (searchedBag.isEmpty()) {
            return Collections.emptyMap();
        }
        final Map<Integer, List<Object>> map = new HashMap<Integer, List<Object>>();
        for (final Object o : searchedBag) {
            map.computeIfAbsent(this.nullableHashCode(o, elementType), k -> new ArrayList()).add(o);
        }
        return map;
    }
    
    private Integer nullableHashCode(final Object o, final Type elementType) {
        if (o == null) {
            return null;
        }
        return elementType.getHashCode(o);
    }
    
    @Override
    public boolean isSnapshotEmpty(final Serializable snapshot) {
        return ((Collection)snapshot).isEmpty();
    }
    
    private int countOccurrences(final Object element, final List<Object> list, final Type elementType) {
        int result = 0;
        for (final Object listElement : list) {
            if (elementType.isSame(element, listElement)) {
                ++result;
            }
        }
        return result;
    }
    
    private boolean expectOccurrences(final Object element, final List<Object> list, final Type elementType, final int expected) {
        int result = 0;
        for (final Object listElement : list) {
            if (elementType.isSame(element, listElement) && result++ > expected) {
                return false;
            }
        }
        return result == expected;
    }
    
    @Override
    public Serializable getSnapshot(final CollectionPersister persister) throws HibernateException {
        final ArrayList<E> clonedList = new ArrayList<E>(this.bag.size());
        for (final E item : this.bag) {
            clonedList.add((E)persister.getElementType().deepCopy(item, persister.getFactory()));
        }
        return clonedList;
    }
    
    @Override
    public Collection<E> getOrphans(final Serializable snapshot, final String entityName) throws HibernateException {
        final List<E> sn = (List<E>)snapshot;
        return AbstractPersistentCollection.getOrphans(sn, this.bag, entityName, this.getSession());
    }
    
    @Override
    public void initializeEmptyCollection(final CollectionPersister persister) {
        assert this.bag == null;
        this.bag = (List)persister.getCollectionSemantics().instantiateRaw(0, persister);
        this.endRead();
    }
    
    @Override
    public Object disassemble(final CollectionPersister persister) {
        final int length = this.bag.size();
        final Serializable[] result = new Serializable[length];
        for (int i = 0; i < length; ++i) {
            result[i] = persister.getElementType().disassemble(this.bag.get(i), this.getSession(), null);
        }
        return result;
    }
    
    @Override
    public void initializeFromCache(final CollectionPersister collectionDescriptor, final Object disassembled, final Object owner) throws HibernateException {
        assert this.bag == null;
        final Serializable[] array = (Serializable[])disassembled;
        final int size = array.length;
        this.bag = (List)collectionDescriptor.getCollectionSemantics().instantiateRaw(size, collectionDescriptor);
        for (final Serializable item : array) {
            final Object element = collectionDescriptor.getElementType().assemble(item, this.getSession(), owner);
            if (element != null) {
                this.bag.add((E)element);
            }
        }
    }
    
    @Override
    public boolean needsRecreate(final CollectionPersister persister) {
        return !persister.isOneToMany();
    }
    
    @Override
    public Iterator<?> getDeletes(final CollectionPersister persister, final boolean indexIsFormula) throws HibernateException {
        final Type elementType = persister.getElementType();
        final ArrayList<Object> deletes = new ArrayList<Object>();
        final List<?> sn = (List<?>)this.getSnapshot();
        final Iterator<?> olditer = sn.iterator();
        int i = 0;
        while (olditer.hasNext()) {
            final Object old = olditer.next();
            final Iterator<E> newiter = this.bag.iterator();
            boolean found = false;
            if (this.bag.size() > i && elementType.isSame(old, this.bag.get(i++))) {
                found = true;
            }
            else {
                while (newiter.hasNext()) {
                    if (elementType.isSame(old, newiter.next())) {
                        found = true;
                        break;
                    }
                }
            }
            if (!found) {
                deletes.add(old);
            }
        }
        return deletes.iterator();
    }
    
    @Override
    public boolean needsInserting(final Object entry, final int i, final Type elemType) throws HibernateException {
        final List<?> sn = (List<?>)this.getSnapshot();
        if (sn.size() > i && elemType.isSame(sn.get(i), entry)) {
            return false;
        }
        for (final Object old : sn) {
            if (elemType.isSame(old, entry)) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public boolean isRowUpdatePossible() {
        return false;
    }
    
    @Override
    public boolean needsUpdating(final Object entry, final int i, final Type elemType) {
        return false;
    }
    
    @Override
    public int size() {
        return this.readSize() ? this.getCachedSize() : this.bag.size();
    }
    
    @Override
    public boolean isEmpty() {
        return this.readSize() ? (this.getCachedSize() == 0) : this.bag.isEmpty();
    }
    
    @Override
    public boolean contains(final Object object) {
        final Boolean exists = this.readElementExistence(object);
        return (exists == null) ? this.bag.contains(object) : exists;
    }
    
    @Override
    public Iterator<E> iterator() {
        this.read();
        return new IteratorProxy<E>(this.bag.iterator());
    }
    
    @Override
    public Object[] toArray() {
        this.read();
        return this.bag.toArray();
    }
    
    @Override
    public <A> A[] toArray(final A[] a) {
        this.read();
        return this.bag.toArray(a);
    }
    
    @Override
    public boolean add(final E object) {
        if (!this.isOperationQueueEnabled()) {
            this.write();
            return this.bag.add(object);
        }
        this.queueOperation((DelayedOperation<E>)new SimpleAdd(object));
        return true;
    }
    
    @Override
    public boolean remove(final Object o) {
        this.initialize(true);
        if (this.bag.remove(o)) {
            this.elementRemoved = true;
            this.dirty();
            return true;
        }
        return false;
    }
    
    @Override
    public boolean containsAll(final Collection<?> c) {
        this.read();
        return this.bag.containsAll(c);
    }
    
    @Override
    public boolean addAll(final Collection<? extends E> values) {
        if (values.size() == 0) {
            return false;
        }
        if (!this.isOperationQueueEnabled()) {
            this.write();
            return this.bag.addAll(values);
        }
        for (final E value : values) {
            this.queueOperation((DelayedOperation<E>)new SimpleAdd(value));
        }
        return values.size() > 0;
    }
    
    @Override
    public boolean removeAll(final Collection<?> c) {
        if (c.size() <= 0) {
            return false;
        }
        this.initialize(true);
        if (this.bag.removeAll(c)) {
            this.elementRemoved = true;
            this.dirty();
            return true;
        }
        return false;
    }
    
    @Override
    public boolean retainAll(final Collection<?> c) {
        this.initialize(true);
        if (this.bag.retainAll(c)) {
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
            if (!this.bag.isEmpty()) {
                this.bag.clear();
                this.dirty();
            }
        }
    }
    
    @Override
    public Object getIndex(final Object entry, final int i, final CollectionPersister persister) {
        throw new UnsupportedOperationException("Bags don't have indexes : " + persister.getRole());
    }
    
    @Override
    public Object getElement(final Object entry) {
        return entry;
    }
    
    @Override
    public Object getSnapshotElement(final Object entry, final int i) {
        final List<?> sn = (List<?>)this.getSnapshot();
        return sn.get(i);
    }
    
    public int occurrences(final Object o) {
        this.read();
        final Iterator<E> itr = this.bag.iterator();
        int result = 0;
        while (itr.hasNext()) {
            if (o.equals(itr.next())) {
                ++result;
            }
        }
        return result;
    }
    
    @Override
    public void add(final int i, final E o) {
        this.write();
        this.bag.add(i, o);
    }
    
    @Override
    public boolean addAll(final int i, final Collection<? extends E> c) {
        if (c.size() > 0) {
            this.write();
            return this.bag.addAll(i, c);
        }
        return false;
    }
    
    @Override
    public E get(final int i) {
        this.read();
        return this.bag.get(i);
    }
    
    @Override
    public int indexOf(final Object o) {
        this.read();
        return this.bag.indexOf(o);
    }
    
    @Override
    public int lastIndexOf(final Object o) {
        this.read();
        return this.bag.lastIndexOf(o);
    }
    
    @Override
    public ListIterator<E> listIterator() {
        this.read();
        return (ListIterator<E>)new ListIteratorProxy((ListIterator<E>)this.bag.listIterator());
    }
    
    @Override
    public ListIterator<E> listIterator(final int i) {
        this.read();
        return (ListIterator<E>)new ListIteratorProxy((ListIterator<E>)this.bag.listIterator(i));
    }
    
    @Override
    public E remove(final int i) {
        this.write();
        return this.bag.remove(i);
    }
    
    @Override
    public E set(final int i, final E o) {
        this.write();
        return this.bag.set(i, o);
    }
    
    @Override
    public List<E> subList(final int start, final int end) {
        this.read();
        return (List<E>)new ListProxy((List<E>)this.bag.subList(start, end));
    }
    
    @Override
    public boolean entryExists(final Object entry, final int i) {
        return entry != null;
    }
    
    @Override
    public String toString() {
        this.read();
        return this.bag.toString();
    }
    
    @Override
    public boolean equals(final Object obj) {
        return super.equals(obj);
    }
    
    @Override
    public int hashCode() {
        return super.hashCode();
    }
    
    final class Clear implements DelayedOperation<E>
    {
        @Override
        public void operate() {
            PersistentBag.this.bag.clear();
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
            PersistentBag.this.super(addedValue, (E)null);
        }
        
        @Override
        public void operate() {
            if (!PersistentBag.this.bag.contains(this.getAddedInstance())) {
                PersistentBag.this.bag.add(this.getAddedInstance());
            }
        }
    }
    
    final class SimpleRemove extends AbstractValueDelayedOperation
    {
        public SimpleRemove(final E orphan) {
            PersistentBag.this.super((E)null, orphan);
        }
        
        @Override
        public void operate() {
            PersistentBag.this.bag.remove(this.getOrphan());
        }
    }
}

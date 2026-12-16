// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi;

import java.util.ListIterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.util.Iterator;
import java.util.ArrayList;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import java.util.List;

@Incubating
public class PersistentList<E> extends AbstractPersistentCollection<E> implements List<E>
{
    protected List<E> list;
    
    public PersistentList() {
    }
    
    public PersistentList(final SharedSessionContractImplementor session) {
        super(session);
    }
    
    public PersistentList(final SharedSessionContractImplementor session, final List<E> list) {
        super(session);
        this.list = list;
        this.setInitialized();
        this.setDirectlyAccessible(true);
    }
    
    protected List<E> getRawList() {
        return this.list;
    }
    
    @Override
    public Serializable getSnapshot(final CollectionPersister persister) throws HibernateException {
        final ArrayList<Object> clonedList = new ArrayList<Object>(this.list.size());
        for (final Object element : this.list) {
            final Object deepCopy = persister.getElementType().deepCopy(element, persister.getFactory());
            clonedList.add(deepCopy);
        }
        return clonedList;
    }
    
    @Override
    public Collection<E> getOrphans(final Serializable snapshot, final String entityName) throws HibernateException {
        return AbstractPersistentCollection.getOrphans((Collection<E>)snapshot, this.list, entityName, this.getSession());
    }
    
    @Override
    public void initializeEmptyCollection(final CollectionPersister persister) {
        assert this.list == null;
        this.list = (List)persister.getCollectionSemantics().instantiateRaw(0, persister);
        this.endRead();
    }
    
    @Override
    public boolean equalsSnapshot(final CollectionPersister persister) throws HibernateException {
        final Type elementType = persister.getElementType();
        final List<?> sn = (List<?>)this.getSnapshot();
        if (sn.size() != this.list.size()) {
            return false;
        }
        final Iterator<?> itr = this.list.iterator();
        final Iterator<?> snapshotItr = sn.iterator();
        while (itr.hasNext()) {
            if (elementType.isDirty(itr.next(), snapshotItr.next(), this.getSession())) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public boolean isSnapshotEmpty(final Serializable snapshot) {
        return ((Collection)snapshot).isEmpty();
    }
    
    @Override
    public void initializeFromCache(final CollectionPersister persister, final Object disassembled, final Object owner) throws HibernateException {
        final Serializable[] array = (Serializable[])disassembled;
        final int size = array.length;
        assert this.list == null;
        this.list = (List)persister.getCollectionSemantics().instantiateRaw(size, persister);
        for (final Serializable arrayElement : array) {
            this.list.add((E)persister.getElementType().assemble(arrayElement, this.getSession(), owner));
        }
    }
    
    @Override
    public void injectLoadedState(final PluralAttributeMapping attributeMapping, final List<?> loadingStateList) {
        assert this.isInitializing();
        assert this.list == null;
        final CollectionPersister collectionDescriptor = attributeMapping.getCollectionDescriptor();
        (this.list = (List)collectionDescriptor.getCollectionSemantics().instantiateRaw(loadingStateList.size(), collectionDescriptor)).addAll((Collection<? extends E>)loadingStateList);
    }
    
    @Override
    public boolean isWrapper(final Object collection) {
        return this.list == collection;
    }
    
    @Override
    public int size() {
        return this.readSize() ? this.getCachedSize() : this.list.size();
    }
    
    @Override
    public boolean isEmpty() {
        return this.readSize() ? (this.getCachedSize() == 0) : this.list.isEmpty();
    }
    
    @Override
    public boolean contains(final Object object) {
        final Boolean exists = this.readElementExistence(object);
        return (exists == null) ? this.list.contains(object) : exists;
    }
    
    @Override
    public Iterator<E> iterator() {
        this.read();
        return new IteratorProxy<E>(this.list.iterator());
    }
    
    @Override
    public Object[] toArray() {
        this.read();
        return this.list.toArray();
    }
    
    @Override
    public <A> A[] toArray(final A[] array) {
        this.read();
        return this.list.toArray(array);
    }
    
    @Override
    public boolean add(final E object) {
        if (!this.isOperationQueueEnabled()) {
            this.write();
            return this.list.add(object);
        }
        this.queueOperation((DelayedOperation<E>)new SimpleAdd(object));
        return true;
    }
    
    @Override
    public boolean remove(final Object value) {
        final Boolean exists = this.isPutQueueEnabled() ? this.readElementExistence(value) : null;
        if (exists == null) {
            this.initialize(true);
            if (this.list.remove(value)) {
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
        return this.list.containsAll(coll);
    }
    
    @Override
    public boolean addAll(final Collection<? extends E> values) {
        if (values.size() == 0) {
            return false;
        }
        if (!this.isOperationQueueEnabled()) {
            this.write();
            return this.list.addAll(values);
        }
        for (final E value : values) {
            this.queueOperation((DelayedOperation<E>)new SimpleAdd(value));
        }
        return values.size() > 0;
    }
    
    @Override
    public boolean addAll(final int index, final Collection<? extends E> coll) {
        if (coll.size() > 0) {
            this.write();
            return this.list.addAll(index, coll);
        }
        return false;
    }
    
    @Override
    public boolean removeAll(final Collection<?> coll) {
        if (coll.size() <= 0) {
            return false;
        }
        this.initialize(true);
        if (this.list.removeAll(coll)) {
            this.elementRemoved = true;
            this.dirty();
            return true;
        }
        return false;
    }
    
    @Override
    public boolean retainAll(final Collection<?> coll) {
        this.initialize(true);
        if (this.list.retainAll(coll)) {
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
            if (!this.list.isEmpty()) {
                this.list.clear();
                this.dirty();
            }
        }
    }
    
    @Override
    public E get(final int index) {
        if (index < 0) {
            throw new ArrayIndexOutOfBoundsException("negative index");
        }
        final Object result = this.readElementByIndex(index);
        return (E)((result == PersistentList.UNKNOWN) ? this.list.get(index) : result);
    }
    
    @Override
    public E set(final int index, final E value) {
        if (index < 0) {
            throw new ArrayIndexOutOfBoundsException("negative index");
        }
        final Object old = this.isPutQueueEnabled() ? this.readElementByIndex(index) : PersistentList.UNKNOWN;
        if (old == PersistentList.UNKNOWN) {
            this.write();
            return this.list.set(index, value);
        }
        this.queueOperation((DelayedOperation<E>)new Set(index, value, (E)old));
        return (E)old;
    }
    
    @Override
    public E remove(final int index) {
        if (index < 0) {
            throw new ArrayIndexOutOfBoundsException("negative index");
        }
        final Object old = this.isPutQueueEnabled() ? this.readElementByIndex(index) : PersistentList.UNKNOWN;
        this.elementRemoved = true;
        if (old == PersistentList.UNKNOWN) {
            this.write();
            this.dirty();
            return this.list.remove(index);
        }
        this.queueOperation((DelayedOperation<E>)new Remove(index, (E)old));
        return (E)old;
    }
    
    @Override
    public void add(final int index, final E value) {
        if (index < 0) {
            throw new ArrayIndexOutOfBoundsException("negative index");
        }
        this.write();
        this.list.add(index, value);
    }
    
    @Override
    public int indexOf(final Object value) {
        this.read();
        return this.list.indexOf(value);
    }
    
    @Override
    public int lastIndexOf(final Object value) {
        this.read();
        return this.list.lastIndexOf(value);
    }
    
    @Override
    public ListIterator<E> listIterator() {
        this.read();
        return (ListIterator<E>)new ListIteratorProxy((ListIterator<E>)this.list.listIterator());
    }
    
    @Override
    public ListIterator<E> listIterator(final int index) {
        this.read();
        return (ListIterator<E>)new ListIteratorProxy((ListIterator<E>)this.list.listIterator(index));
    }
    
    @Override
    public List<E> subList(final int from, final int to) {
        this.read();
        return (List<E>)new ListProxy((List<E>)this.list.subList(from, to));
    }
    
    @Override
    public boolean empty() {
        return this.list.isEmpty();
    }
    
    @Override
    public String toString() {
        this.read();
        return this.list.toString();
    }
    
    @Override
    public Iterator<E> entries(final CollectionPersister persister) {
        return this.list.iterator();
    }
    
    @Override
    public Object disassemble(final CollectionPersister persister) throws HibernateException {
        final int length = this.list.size();
        final Serializable[] result = new Serializable[length];
        for (int i = 0; i < length; ++i) {
            result[i] = persister.getElementType().disassemble(this.list.get(i), this.getSession(), null);
        }
        return result;
    }
    
    @Override
    public Iterator<?> getDeletes(final CollectionPersister persister, final boolean indexIsFormula) throws HibernateException {
        final List<Object> deletes = new ArrayList<Object>();
        final List<?> sn = (List<?>)this.getSnapshot();
        int end;
        if (sn.size() > this.list.size()) {
            for (int i = this.list.size(); i < sn.size(); ++i) {
                deletes.add(indexIsFormula ? sn.get(i) : Integer.valueOf(i));
            }
            end = this.list.size();
        }
        else {
            end = sn.size();
        }
        for (int i = 0; i < end; ++i) {
            final Object item = this.list.get(i);
            final Object snapshotItem = sn.get(i);
            if (item == null && snapshotItem != null) {
                deletes.add(indexIsFormula ? snapshotItem : Integer.valueOf(i));
            }
        }
        return deletes.iterator();
    }
    
    @Override
    public boolean needsInserting(final Object entry, final int i, final Type elemType) throws HibernateException {
        final List<?> sn = (List<?>)this.getSnapshot();
        return this.list.get(i) != null && (i >= sn.size() || sn.get(i) == null);
    }
    
    @Override
    public boolean needsUpdating(final Object entry, final int i, final Type elemType) throws HibernateException {
        final List<?> sn = (List<?>)this.getSnapshot();
        return i < sn.size() && sn.get(i) != null && this.list.get(i) != null && elemType.isDirty(this.list.get(i), sn.get(i), this.getSession());
    }
    
    @Override
    public Object getIndex(final Object entry, final int i, final CollectionPersister persister) {
        return i;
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
    
    @Override
    public boolean equals(final Object other) {
        this.read();
        return this.list.equals(other);
    }
    
    @Override
    public int hashCode() {
        this.read();
        return this.list.hashCode();
    }
    
    @Override
    public boolean entryExists(final Object entry, final int i) {
        return entry != null;
    }
    
    final class Clear implements DelayedOperation<E>
    {
        @Override
        public void operate() {
            PersistentList.this.list.clear();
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
    
    protected final class SimpleAdd extends AbstractValueDelayedOperation
    {
        public SimpleAdd(final E addedValue) {
            PersistentList.this.super(addedValue, (E)null);
        }
        
        @Override
        public void operate() {
            PersistentList.this.list.add(this.getAddedInstance());
        }
    }
    
    abstract class AbstractListValueDelayedOperation extends AbstractValueDelayedOperation
    {
        private final int index;
        
        AbstractListValueDelayedOperation(final Integer index, final E addedValue, final E orphan) {
            PersistentList.this.super(addedValue, orphan);
            this.index = index;
        }
        
        protected final int getIndex() {
            return this.index;
        }
    }
    
    final class Add extends AbstractListValueDelayedOperation
    {
        public Add(final int index, final E addedValue) {
            super(index, addedValue, null);
        }
        
        @Override
        public void operate() {
            PersistentList.this.list.add(this.getIndex(), this.getAddedInstance());
        }
    }
    
    final class Set extends AbstractListValueDelayedOperation
    {
        public Set(final int index, final E addedValue, final E orphan) {
            super(index, addedValue, orphan);
        }
        
        @Override
        public void operate() {
            PersistentList.this.list.set(this.getIndex(), this.getAddedInstance());
        }
    }
    
    final class Remove extends AbstractListValueDelayedOperation
    {
        public Remove(final int index, final E orphan) {
            super(index, null, orphan);
        }
        
        @Override
        public void operate() {
            PersistentList.this.list.remove(this.getIndex());
        }
    }
    
    final class SimpleRemove extends AbstractValueDelayedOperation
    {
        public SimpleRemove(final E orphan) {
            PersistentList.this.super((E)null, orphan);
        }
        
        @Override
        public void operate() {
            PersistentList.this.list.remove(this.getOrphan());
        }
    }
}

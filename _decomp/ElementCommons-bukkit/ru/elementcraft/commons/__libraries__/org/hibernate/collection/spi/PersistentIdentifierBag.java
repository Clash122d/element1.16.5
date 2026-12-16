// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import java.util.ListIterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.EventType;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import java.util.HashMap;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.util.Collection;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import java.util.List;

@Incubating
public class PersistentIdentifierBag<E> extends AbstractPersistentCollection<E> implements List<E>
{
    protected List<E> values;
    protected Map<Integer, Object> identifiers;
    private Collection<E> providedValues;
    
    public PersistentIdentifierBag() {
    }
    
    public PersistentIdentifierBag(final SharedSessionContractImplementor session) {
        super(session);
    }
    
    public PersistentIdentifierBag(final SharedSessionContractImplementor session, final Collection<E> coll) {
        super(session);
        this.providedValues = coll;
        if (coll instanceof List) {
            this.values = (List)coll;
        }
        else {
            this.values = new ArrayList<E>((Collection<? extends E>)coll);
        }
        this.setInitialized();
        this.setDirectlyAccessible(true);
        this.identifiers = new HashMap<Integer, Object>();
    }
    
    @Override
    public void initializeFromCache(final CollectionPersister persister, final Object disassembled, final Object owner) throws HibernateException {
        final Serializable[] array = (Serializable[])disassembled;
        final int size = array.length;
        assert this.identifiers == null;
        assert this.values == null;
        this.identifiers = new HashMap<Integer, Object>();
        this.values = ((size <= 0) ? new ArrayList<E>() : new ArrayList<E>(size));
        for (int i = 0; i < size; i += 2) {
            this.identifiers.put(i / 2, persister.getIdentifierType().assemble(array[i], this.getSession(), owner));
            this.values.add((E)persister.getElementType().assemble(array[i + 1], this.getSession(), owner));
        }
    }
    
    @Override
    public Object getIdentifier(final Object entry, final int i) {
        return this.identifiers.get(i);
    }
    
    @Override
    public boolean isWrapper(final Object collection) {
        return this.values == collection;
    }
    
    @Override
    public boolean isDirectlyProvidedCollection(final Object collection) {
        return this.isDirectlyAccessible() && this.providedValues == collection;
    }
    
    @Override
    public boolean add(final E o) {
        this.write();
        this.values.add(o);
        return true;
    }
    
    @Override
    public void clear() {
        this.initialize(true);
        if (!this.values.isEmpty() || !this.identifiers.isEmpty()) {
            this.values.clear();
            this.identifiers.clear();
            this.dirty();
        }
    }
    
    @Override
    public boolean contains(final Object o) {
        this.read();
        return this.values.contains(o);
    }
    
    @Override
    public boolean containsAll(final Collection<?> c) {
        this.read();
        return this.values.containsAll(c);
    }
    
    @Override
    public boolean isEmpty() {
        return this.readSize() ? (this.getCachedSize() == 0) : this.values.isEmpty();
    }
    
    @Override
    public Iterator<E> iterator() {
        this.read();
        return new IteratorProxy<E>(this.values.iterator());
    }
    
    @Override
    public boolean remove(final Object o) {
        this.initialize(true);
        final int index = this.values.indexOf(o);
        if (index >= 0) {
            this.beforeRemove(index);
            this.values.remove(index);
            this.elementRemoved = true;
            this.dirty();
            return true;
        }
        return false;
    }
    
    @Override
    public boolean removeAll(final Collection c) {
        if (c.size() > 0) {
            boolean result = false;
            for (final Object element : c) {
                if (this.remove(element)) {
                    result = true;
                }
            }
            return result;
        }
        return false;
    }
    
    @Override
    public boolean retainAll(final Collection<?> c) {
        this.initialize(true);
        if (this.values.retainAll(c)) {
            this.dirty();
            return true;
        }
        return false;
    }
    
    @Override
    public int size() {
        return this.readSize() ? this.getCachedSize() : this.values.size();
    }
    
    @Override
    public Object[] toArray() {
        this.read();
        return this.values.toArray();
    }
    
    @Override
    public <A> A[] toArray(final A[] a) {
        this.read();
        return this.values.toArray(a);
    }
    
    @Override
    public Object disassemble(final CollectionPersister persister) {
        final Serializable[] result = new Serializable[this.values.size() * 2];
        int i = 0;
        for (int j = 0; j < this.values.size(); ++j) {
            final Object value = this.values.get(j);
            result[i++] = persister.getIdentifierType().disassemble(this.identifiers.get(j), this.getSession(), null);
            result[i++] = persister.getElementType().disassemble(value, this.getSession(), null);
        }
        return result;
    }
    
    @Override
    public boolean empty() {
        return this.values.isEmpty();
    }
    
    @Override
    public Iterator<E> entries(final CollectionPersister persister) {
        return this.values.iterator();
    }
    
    @Override
    public boolean entryExists(final Object entry, final int i) {
        return entry != null;
    }
    
    @Override
    public boolean equalsSnapshot(final CollectionPersister persister) throws HibernateException {
        final Type elementType = persister.getElementType();
        final Map<?, ?> snap = (Map<?, ?>)this.getSnapshot();
        if (snap.size() != this.values.size()) {
            return false;
        }
        for (int i = 0; i < this.values.size(); ++i) {
            final Object value = this.values.get(i);
            final Object id = this.identifiers.get(i);
            if (id == null) {
                return false;
            }
            final Object old = snap.get(id);
            if (elementType.isDirty(old, value, this.getSession())) {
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
    public Iterator<?> getDeletes(final CollectionPersister persister, final boolean indexIsFormula) throws HibernateException {
        final Map<?, ?> snap = (Map<?, ?>)this.getSnapshot();
        final List<Object> deletes = new ArrayList<Object>(snap.keySet());
        for (int i = 0; i < this.values.size(); ++i) {
            if (this.values.get(i) != null) {
                deletes.remove(this.identifiers.get(i));
            }
        }
        return deletes.iterator();
    }
    
    @Override
    public Object getIndex(final Object entry, final int i, final CollectionPersister persister) {
        throw new UnsupportedOperationException("Bags don't have indexes");
    }
    
    @Override
    public Object getElement(final Object entry) {
        return entry;
    }
    
    @Override
    public Object getSnapshotElement(final Object entry, final int i) {
        final Map<?, ?> snap = (Map<?, ?>)this.getSnapshot();
        final Object id = this.identifiers.get(i);
        return snap.get(id);
    }
    
    @Override
    public boolean needsInserting(final Object entry, final int i, final Type elemType) throws HibernateException {
        final Map<?, ?> snap = (Map<?, ?>)this.getSnapshot();
        final Object id = this.identifiers.get(i);
        return entry != null && (id == null || snap.get(id) == null);
    }
    
    @Override
    public boolean needsUpdating(final Object entry, final int i, final Type elemType) throws HibernateException {
        if (entry == null) {
            return false;
        }
        final Map<?, ?> snap = (Map<?, ?>)this.getSnapshot();
        final Object id = this.identifiers.get(i);
        if (id == null) {
            return false;
        }
        final Object old = snap.get(id);
        return old != null && elemType.isDirty(old, entry, this.getSession());
    }
    
    @Override
    public Serializable getSnapshot(final CollectionPersister persister) throws HibernateException {
        final HashMap<Object, E> map = CollectionHelper.mapOfSize(this.values.size());
        final Iterator<E> iter = this.values.iterator();
        int i = 0;
        while (iter.hasNext()) {
            final Object value = iter.next();
            map.put(this.identifiers.get(i++), (E)persister.getElementType().deepCopy(value, persister.getFactory()));
        }
        return map;
    }
    
    @Override
    public Collection<E> getOrphans(final Serializable snapshot, final String entityName) throws HibernateException {
        final Map<Object, E> sn = (Map<Object, E>)snapshot;
        return AbstractPersistentCollection.getOrphans(sn.values(), this.values, entityName, this.getSession());
    }
    
    @Override
    public void initializeEmptyCollection(final CollectionPersister persister) {
        assert this.identifiers == null;
        this.identifiers = new HashMap<Integer, Object>();
        this.values = new ArrayList<E>();
        this.endRead();
    }
    
    @Override
    public void preInsert(final CollectionPersister persister) throws HibernateException {
        final Iterator<E> itr = this.values.iterator();
        int i = 0;
        while (itr.hasNext()) {
            final E entry = itr.next();
            final Integer loc = i++;
            if (!this.identifiers.containsKey(loc)) {
                final Object id = persister.getGenerator().generate(this.getSession(), entry, null, EventType.INSERT);
                this.identifiers.put(loc, id);
            }
        }
    }
    
    @Override
    public void add(final int index, final E element) {
        this.write();
        this.beforeAdd(index);
        this.values.add(index, element);
    }
    
    @Override
    public boolean addAll(int index, final Collection<? extends E> c) {
        if (c.size() > 0) {
            for (final E element : c) {
                this.add(index++, element);
            }
            return true;
        }
        return false;
    }
    
    @Override
    public E get(final int index) {
        this.read();
        return this.values.get(index);
    }
    
    @Override
    public int indexOf(final Object o) {
        this.read();
        return this.values.indexOf(o);
    }
    
    @Override
    public int lastIndexOf(final Object o) {
        this.read();
        return this.values.lastIndexOf(o);
    }
    
    @Override
    public ListIterator<E> listIterator() {
        this.read();
        return (ListIterator<E>)new ListIteratorProxy((ListIterator<E>)this.values.listIterator());
    }
    
    @Override
    public ListIterator<E> listIterator(final int index) {
        this.read();
        return (ListIterator<E>)new ListIteratorProxy((ListIterator<E>)this.values.listIterator(index));
    }
    
    private void beforeRemove(final int index) {
        final Object removedId = this.identifiers.get(index);
        final int last = this.values.size() - 1;
        for (int i = index; i < last; ++i) {
            final Object id = this.identifiers.get(i + 1);
            if (id == null) {
                this.identifiers.remove(i);
            }
            else {
                this.identifiers.put(i, id);
            }
        }
        this.identifiers.put(last, removedId);
    }
    
    private void beforeAdd(final int index) {
        for (int i = index; i < this.values.size(); ++i) {
            this.identifiers.put(i + 1, this.identifiers.get(i));
        }
        this.identifiers.remove(index);
    }
    
    @Override
    public E remove(final int index) {
        this.write();
        this.beforeRemove(index);
        return this.values.remove(index);
    }
    
    @Override
    public E set(final int index, final E element) {
        this.write();
        return this.values.set(index, element);
    }
    
    @Override
    public List<E> subList(final int fromIndex, final int toIndex) {
        this.read();
        return (List<E>)new ListProxy((List<E>)this.values.subList(fromIndex, toIndex));
    }
    
    @Override
    public boolean addAll(final Collection<? extends E> c) {
        if (c.size() > 0) {
            this.write();
            return this.values.addAll(c);
        }
        return false;
    }
    
    @Override
    public void afterRowInsert(final CollectionPersister persister, final Object entry, final int i) throws HibernateException {
    }
    
    @Override
    public void injectLoadedState(final PluralAttributeMapping attributeMapping, final List<?> loadingState) {
        assert this.identifiers == null;
        assert this.values == null;
        this.identifiers = new HashMap<Integer, Object>();
        this.values = new ArrayList<E>(loadingState.size());
        for (int i = 0; i < loadingState.size(); ++i) {
            final Object[] row = (Object)loadingState.get(i);
            final Object identifier = row[0];
            final E element = (E)row[1];
            final Object old = this.identifiers.put(this.values.size(), identifier);
            if (old == null) {
                this.values.add(element);
            }
        }
    }
}

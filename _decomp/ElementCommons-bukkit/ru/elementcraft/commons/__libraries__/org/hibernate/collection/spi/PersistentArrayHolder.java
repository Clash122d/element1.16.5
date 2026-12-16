// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import java.util.Collections;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.lang.reflect.Array;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public class PersistentArrayHolder<E> extends AbstractPersistentCollection<E>
{
    private static final CoreMessageLogger LOG;
    protected Object array;
    private transient Class<?> elementClass;
    
    public PersistentArrayHolder(final SharedSessionContractImplementor session, final Object array) {
        super(session);
        this.array = array;
        this.setInitialized();
    }
    
    public PersistentArrayHolder(final SharedSessionContractImplementor session, final CollectionPersister persister) {
        super(session);
        this.elementClass = persister.getElementClass();
    }
    
    @Override
    public Serializable getSnapshot(final CollectionPersister persister) throws HibernateException {
        final int length = Array.getLength(this.array);
        final Serializable result = (Serializable)Array.newInstance(persister.getElementClass(), length);
        for (int i = 0; i < length; ++i) {
            final Object elt = Array.get(this.array, i);
            try {
                Array.set(result, i, persister.getElementType().deepCopy(elt, persister.getFactory()));
            }
            catch (final IllegalArgumentException iae) {
                PersistentArrayHolder.LOG.invalidArrayElementType(iae.getMessage());
                throw new HibernateException("Array element type error", iae);
            }
        }
        return result;
    }
    
    @Override
    public boolean isSnapshotEmpty(final Serializable snapshot) {
        return Array.getLength(snapshot) == 0;
    }
    
    @Override
    public Collection getOrphans(final Serializable snapshot, final String entityName) throws HibernateException {
        final Object[] sn = (Object)snapshot;
        final Object[] arr = (Object[])this.array;
        if (arr.length == 0) {
            return Arrays.asList(sn);
        }
        final ArrayList result = new ArrayList();
        Collections.addAll(result, sn);
        for (int i = 0; i < sn.length; ++i) {
            AbstractPersistentCollection.identityRemove(result, arr[i], entityName, this.getSession());
        }
        return result;
    }
    
    @Override
    public void initializeEmptyCollection(final CollectionPersister persister) {
        assert this.array == null;
        this.array = Array.newInstance(persister.getElementClass(), 0);
        persister.getAttributeMapping().getPropertyAccess().getSetter().set(this.getOwner(), this.array);
        this.endRead();
    }
    
    @Override
    public void injectLoadedState(final PluralAttributeMapping attributeMapping, final List loadingState) {
        assert this.isInitializing();
        if (loadingState == null) {
            this.array = Array.newInstance(this.elementClass, 0);
        }
        else {
            this.array = Array.newInstance(this.elementClass, loadingState.size());
            for (int i = 0; i < loadingState.size(); ++i) {
                Array.set(this.array, i, loadingState.get(i));
            }
        }
        attributeMapping.getPropertyAccess().getSetter().set(this.getOwner(), this.array);
    }
    
    public Object getArray() {
        return this.array;
    }
    
    @Override
    public boolean isWrapper(final Object collection) {
        return this.array == collection;
    }
    
    @Override
    public boolean equalsSnapshot(final CollectionPersister persister) throws HibernateException {
        final Type elementType = persister.getElementType();
        final Serializable snapshot = this.getSnapshot();
        final int xlen = Array.getLength(snapshot);
        if (xlen != Array.getLength(this.array)) {
            return false;
        }
        for (int i = 0; i < xlen; ++i) {
            if (elementType.isDirty(Array.get(snapshot, i), Array.get(this.array, i), this.getSession())) {
                return false;
            }
        }
        return true;
    }
    
    public Iterator elements() {
        final int length = Array.getLength(this.array);
        final List list = new ArrayList(length);
        for (int i = 0; i < length; ++i) {
            list.add(Array.get(this.array, i));
        }
        return list.iterator();
    }
    
    @Override
    public boolean empty() {
        return false;
    }
    
    @Override
    public Iterator entries(final CollectionPersister persister) {
        return this.elements();
    }
    
    @Override
    public boolean endRead() {
        this.setInitialized();
        return true;
    }
    
    @Override
    public boolean isDirectlyAccessible() {
        return true;
    }
    
    @Override
    public void initializeFromCache(final CollectionPersister persister, final Object disassembled, final Object owner) throws HibernateException {
        final Serializable[] cached = (Serializable[])disassembled;
        this.array = Array.newInstance(persister.getElementClass(), cached.length);
        for (int i = 0; i < cached.length; ++i) {
            Array.set(this.array, i, persister.getElementType().assemble(cached[i], this.getSession(), owner));
        }
    }
    
    @Override
    public Object disassemble(final CollectionPersister persister) throws HibernateException {
        final int length = Array.getLength(this.array);
        final Serializable[] result = new Serializable[length];
        for (int i = 0; i < length; ++i) {
            result[i] = persister.getElementType().disassemble(Array.get(this.array, i), this.getSession(), null);
        }
        return result;
    }
    
    @Override
    public Object getValue() {
        return this.array;
    }
    
    @Override
    public Iterator getDeletes(final CollectionPersister persister, final boolean indexIsFormula) throws HibernateException {
        final List<Integer> deletes = new ArrayList<Integer>();
        final Serializable sn = this.getSnapshot();
        final int snSize = Array.getLength(sn);
        final int arraySize = Array.getLength(this.array);
        int end;
        if (snSize > arraySize) {
            for (int i = arraySize; i < snSize; ++i) {
                deletes.add(i);
            }
            end = arraySize;
        }
        else {
            end = snSize;
        }
        for (int i = 0; i < end; ++i) {
            if (Array.get(this.array, i) == null && Array.get(sn, i) != null) {
                deletes.add(i);
            }
        }
        return deletes.iterator();
    }
    
    @Override
    public boolean needsInserting(final Object entry, final int i, final Type elemType) throws HibernateException {
        final Serializable sn = this.getSnapshot();
        return Array.get(this.array, i) != null && (i >= Array.getLength(sn) || Array.get(sn, i) == null);
    }
    
    @Override
    public boolean needsUpdating(final Object entry, final int i, final Type elemType) throws HibernateException {
        final Serializable sn = this.getSnapshot();
        return i < Array.getLength(sn) && Array.get(sn, i) != null && Array.get(this.array, i) != null && elemType.isDirty(Array.get(this.array, i), Array.get(sn, i), this.getSession());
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
        final Serializable sn = this.getSnapshot();
        return Array.get(sn, i);
    }
    
    @Override
    public boolean entryExists(final Object entry, final int i) {
        return entry != null;
    }
    
    static {
        LOG = CoreLogging.messageLogger(PersistentArrayHolder.class);
    }
}

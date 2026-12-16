// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.collection.internal;

import java.util.Set;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentSortedSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.util.Comparator;
import java.util.TreeSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.CollectionClassification;
import java.util.SortedSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.AbstractSetSemantics;

public class StandardSortedSetSemantics<E> extends AbstractSetSemantics<SortedSet<E>, E>
{
    public static final StandardSortedSetSemantics<?> INSTANCE;
    
    private StandardSortedSetSemantics() {
    }
    
    @Override
    public CollectionClassification getCollectionClassification() {
        return CollectionClassification.SORTED_SET;
    }
    
    @Override
    public Class<SortedSet> getCollectionJavaType() {
        return SortedSet.class;
    }
    
    @Override
    public SortedSet<E> instantiateRaw(final int anticipatedSize, final CollectionPersister collectionDescriptor) {
        return new TreeSet<E>((Comparator<? super E>)((collectionDescriptor == null) ? null : collectionDescriptor.getSortingComparator()));
    }
    
    @Override
    public PersistentCollection<E> instantiateWrapper(final Object key, final CollectionPersister collectionDescriptor, final SharedSessionContractImplementor session) {
        return new PersistentSortedSet<E>(session, (Comparator<E>)collectionDescriptor.getSortingComparator());
    }
    
    @Override
    public PersistentCollection<E> wrap(final SortedSet<E> rawCollection, final CollectionPersister collectionDescriptor, final SharedSessionContractImplementor session) {
        return new PersistentSortedSet<E>(session, rawCollection);
    }
    
    @Override
    public Iterator<E> getElementIterator(final SortedSet<E> rawCollection) {
        return rawCollection.iterator();
    }
    
    static {
        INSTANCE = new StandardSortedSetSemantics<Object>();
    }
}

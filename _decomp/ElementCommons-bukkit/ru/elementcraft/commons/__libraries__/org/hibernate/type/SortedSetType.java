// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type;

import java.util.TreeSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentSortedSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.util.SortedSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.CollectionClassification;
import java.util.Comparator;

public class SortedSetType extends SetType
{
    private final Comparator<?> comparator;
    
    public SortedSetType(final String role, final String propertyRef, final Comparator<?> comparator) {
        super(role, propertyRef);
        this.comparator = comparator;
    }
    
    @Override
    public CollectionClassification getCollectionClassification() {
        return CollectionClassification.SORTED_SET;
    }
    
    @Override
    public Class<?> getReturnedClass() {
        return SortedSet.class;
    }
    
    @Override
    public PersistentCollection<?> instantiate(final SharedSessionContractImplementor session, final CollectionPersister persister, final Object key) {
        return new PersistentSortedSet<Object>(session, this.comparator);
    }
    
    @Override
    public Object instantiate(final int anticipatedSize) {
        return new TreeSet((Comparator<? super Object>)this.comparator);
    }
    
    @Override
    public PersistentCollection<?> wrap(final SharedSessionContractImplementor session, final Object collection) {
        return new PersistentSortedSet<Object>(session, (SortedSet<?>)collection);
    }
}

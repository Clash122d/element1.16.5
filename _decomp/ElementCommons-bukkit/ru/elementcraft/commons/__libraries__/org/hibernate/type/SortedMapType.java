// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type;

import java.util.TreeMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentSortedMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.util.SortedMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.CollectionClassification;
import java.util.Comparator;

public class SortedMapType extends MapType
{
    private final Comparator<?> comparator;
    
    public SortedMapType(final String role, final String propertyRef, final Comparator<?> comparator) {
        super(role, propertyRef);
        this.comparator = comparator;
    }
    
    @Override
    public CollectionClassification getCollectionClassification() {
        return CollectionClassification.SORTED_MAP;
    }
    
    @Override
    public Class<?> getReturnedClass() {
        return SortedMap.class;
    }
    
    @Override
    public PersistentCollection<?> instantiate(final SharedSessionContractImplementor session, final CollectionPersister persister, final Object key) {
        return new PersistentSortedMap<Object, Object>(session, this.comparator);
    }
    
    @Override
    public Object instantiate(final int anticipatedSize) {
        return new TreeMap((Comparator<? super Object>)this.comparator);
    }
    
    @Override
    public PersistentCollection<?> wrap(final SharedSessionContractImplementor session, final Object collection) {
        return new PersistentSortedMap<Object, Object>(session, (SortedMap<?, ?>)collection);
    }
}

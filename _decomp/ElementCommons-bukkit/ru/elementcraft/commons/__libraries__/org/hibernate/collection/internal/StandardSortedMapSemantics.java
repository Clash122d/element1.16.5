// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.collection.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentSortedMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.util.Comparator;
import java.util.TreeMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.CollectionClassification;
import java.util.SortedMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.AbstractMapSemantics;

public class StandardSortedMapSemantics<K, V> extends AbstractMapSemantics<SortedMap<K, V>, K, V>
{
    public static final StandardSortedMapSemantics<?, ?> INSTANCE;
    
    private StandardSortedMapSemantics() {
    }
    
    @Override
    public CollectionClassification getCollectionClassification() {
        return CollectionClassification.SORTED_MAP;
    }
    
    @Override
    public Class<SortedMap> getCollectionJavaType() {
        return SortedMap.class;
    }
    
    @Override
    public TreeMap<K, V> instantiateRaw(final int anticipatedSize, final CollectionPersister collectionDescriptor) {
        return new TreeMap<K, V>((Comparator<? super K>)((collectionDescriptor == null) ? null : collectionDescriptor.getSortingComparator()));
    }
    
    @Override
    public PersistentCollection<V> instantiateWrapper(final Object key, final CollectionPersister collectionDescriptor, final SharedSessionContractImplementor session) {
        return (PersistentCollection<V>)new PersistentSortedMap(session, (Comparator<Object>)collectionDescriptor.getSortingComparator());
    }
    
    @Override
    public PersistentCollection<V> wrap(final SortedMap<K, V> rawCollection, final CollectionPersister collectionDescriptor, final SharedSessionContractImplementor session) {
        return (PersistentCollection<V>)new PersistentSortedMap(session, (SortedMap<Object, Object>)rawCollection);
    }
    
    static {
        INSTANCE = new StandardSortedMapSemantics<Object, Object>();
    }
}

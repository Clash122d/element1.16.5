// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.collection.internal;

import java.util.Iterator;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.CollectionClassification;
import java.util.LinkedHashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.AbstractMapSemantics;

public class StandardOrderedMapSemantics<K, V> extends AbstractMapSemantics<LinkedHashMap<K, V>, K, V>
{
    public static final StandardOrderedMapSemantics<?, ?> INSTANCE;
    
    private StandardOrderedMapSemantics() {
    }
    
    @Override
    public CollectionClassification getCollectionClassification() {
        return CollectionClassification.ORDERED_MAP;
    }
    
    @Override
    public LinkedHashMap<K, V> instantiateRaw(final int anticipatedSize, final CollectionPersister collectionDescriptor) {
        return (anticipatedSize < 1) ? CollectionHelper.linkedMap() : CollectionHelper.linkedMapOfSize(anticipatedSize);
    }
    
    @Override
    public PersistentCollection<V> instantiateWrapper(final Object key, final CollectionPersister collectionDescriptor, final SharedSessionContractImplementor session) {
        return (PersistentCollection<V>)new PersistentMap(session);
    }
    
    @Override
    public PersistentCollection<V> wrap(final LinkedHashMap<K, V> rawCollection, final CollectionPersister collectionDescriptor, final SharedSessionContractImplementor session) {
        return (PersistentCollection<V>)new PersistentMap(session, (Map<Object, Object>)rawCollection);
    }
    
    @Override
    public Iterator<V> getElementIterator(final LinkedHashMap<K, V> rawCollection) {
        return rawCollection.values().iterator();
    }
    
    static {
        INSTANCE = new StandardOrderedMapSemantics<Object, Object>();
    }
}

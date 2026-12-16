// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.collection.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.CollectionClassification;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.AbstractMapSemantics;

public class StandardMapSemantics<K, V> extends AbstractMapSemantics<Map<K, V>, K, V>
{
    public static final StandardMapSemantics<?, ?> INSTANCE;
    
    private StandardMapSemantics() {
    }
    
    @Override
    public CollectionClassification getCollectionClassification() {
        return CollectionClassification.MAP;
    }
    
    @Override
    public Map<K, V> instantiateRaw(final int anticipatedSize, final CollectionPersister collectionDescriptor) {
        return (Map<K, V>)CollectionHelper.mapOfSize(anticipatedSize);
    }
    
    @Override
    public PersistentCollection<V> instantiateWrapper(final Object key, final CollectionPersister collectionDescriptor, final SharedSessionContractImplementor session) {
        return (PersistentCollection<V>)new PersistentMap(session);
    }
    
    @Override
    public PersistentCollection<V> wrap(final Map<K, V> rawCollection, final CollectionPersister collectionDescriptor, final SharedSessionContractImplementor session) {
        return (PersistentCollection<V>)new PersistentMap(session, (Map<Object, Object>)rawCollection);
    }
    
    static {
        INSTANCE = new StandardMapSemantics<Object, Object>();
    }
}

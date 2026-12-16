// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.collection.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.CollectionClassification;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.AbstractSetSemantics;

public class StandardSetSemantics<E> extends AbstractSetSemantics<Set<E>, E>
{
    public static final StandardSetSemantics<?> INSTANCE;
    
    private StandardSetSemantics() {
    }
    
    @Override
    public CollectionClassification getCollectionClassification() {
        return CollectionClassification.SET;
    }
    
    @Override
    public Set<E> instantiateRaw(final int anticipatedSize, final CollectionPersister collectionDescriptor) {
        return (Set<E>)((anticipatedSize < 1) ? new HashSet<Object>() : CollectionHelper.setOfSize(anticipatedSize));
    }
    
    @Override
    public PersistentSet<E> instantiateWrapper(final Object key, final CollectionPersister collectionDescriptor, final SharedSessionContractImplementor session) {
        return new PersistentSet<E>(session);
    }
    
    @Override
    public PersistentSet<E> wrap(final Set<E> rawCollection, final CollectionPersister collectionDescriptor, final SharedSessionContractImplementor session) {
        return new PersistentSet<E>(session, rawCollection);
    }
    
    static {
        INSTANCE = new StandardSetSemantics<Object>();
    }
}

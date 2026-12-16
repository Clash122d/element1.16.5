// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.collection.internal;

import java.util.Iterator;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.CollectionClassification;
import java.util.LinkedHashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.AbstractSetSemantics;

public class StandardOrderedSetSemantics<E> extends AbstractSetSemantics<LinkedHashSet<E>, E>
{
    public static final StandardOrderedSetSemantics<?> INSTANCE;
    
    private StandardOrderedSetSemantics() {
    }
    
    @Override
    public CollectionClassification getCollectionClassification() {
        return CollectionClassification.ORDERED_SET;
    }
    
    @Override
    public LinkedHashSet<E> instantiateRaw(final int anticipatedSize, final CollectionPersister collectionDescriptor) {
        return (anticipatedSize < 1) ? CollectionHelper.linkedSet() : CollectionHelper.linkedSetOfSize(anticipatedSize);
    }
    
    @Override
    public PersistentCollection<E> instantiateWrapper(final Object key, final CollectionPersister collectionDescriptor, final SharedSessionContractImplementor session) {
        return new PersistentSet<E>(session);
    }
    
    @Override
    public PersistentCollection<E> wrap(final LinkedHashSet<E> rawCollection, final CollectionPersister collectionDescriptor, final SharedSessionContractImplementor session) {
        return new PersistentSet<E>(session, rawCollection);
    }
    
    @Override
    public Iterator<E> getElementIterator(final LinkedHashSet<E> rawCollection) {
        return rawCollection.iterator();
    }
    
    static {
        INSTANCE = new StandardOrderedSetSemantics<Object>();
    }
}

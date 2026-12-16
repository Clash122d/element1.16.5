// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.collection.internal;

import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentBag;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.CollectionClassification;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.AbstractBagSemantics;

public class StandardBagSemantics<E> extends AbstractBagSemantics<E>
{
    public static final StandardBagSemantics<?> INSTANCE;
    
    private StandardBagSemantics() {
    }
    
    @Override
    public CollectionClassification getCollectionClassification() {
        return CollectionClassification.BAG;
    }
    
    @Override
    public PersistentCollection<E> instantiateWrapper(final Object key, final CollectionPersister collectionDescriptor, final SharedSessionContractImplementor session) {
        return new PersistentBag<E>(session);
    }
    
    @Override
    public PersistentCollection<E> wrap(final Collection<E> rawCollection, final CollectionPersister collectionDescriptor, final SharedSessionContractImplementor session) {
        return new PersistentBag<E>(session, rawCollection);
    }
    
    static {
        INSTANCE = new StandardBagSemantics<Object>();
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.collection.internal;

import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentIdentifierBag;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.CollectionClassification;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.AbstractBagSemantics;

public class StandardIdentifierBagSemantics<E> extends AbstractBagSemantics<E>
{
    public static final StandardIdentifierBagSemantics<?> INSTANCE;
    
    private StandardIdentifierBagSemantics() {
    }
    
    @Override
    public CollectionClassification getCollectionClassification() {
        return CollectionClassification.ID_BAG;
    }
    
    @Override
    public PersistentCollection<E> instantiateWrapper(final Object key, final CollectionPersister collectionDescriptor, final SharedSessionContractImplementor session) {
        return new PersistentIdentifierBag<E>(session);
    }
    
    @Override
    public PersistentCollection<E> wrap(final Collection<E> rawCollection, final CollectionPersister collectionDescriptor, final SharedSessionContractImplementor session) {
        return new PersistentIdentifierBag<E>(session, rawCollection);
    }
    
    static {
        INSTANCE = new StandardIdentifierBagSemantics<Object>();
    }
}

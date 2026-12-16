// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type;

import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentBag;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.CollectionClassification;

public class BagType extends CollectionType
{
    public BagType(final String role, final String propertyRef) {
        super(role, propertyRef);
    }
    
    @Override
    public CollectionClassification getCollectionClassification() {
        return CollectionClassification.BAG;
    }
    
    @Override
    public Class<?> getReturnedClass() {
        return Collection.class;
    }
    
    @Override
    public PersistentCollection<?> instantiate(final SharedSessionContractImplementor session, final CollectionPersister persister, final Object key) throws HibernateException {
        return new PersistentBag<Object>(session);
    }
    
    @Override
    public PersistentCollection<?> wrap(final SharedSessionContractImplementor session, final Object collection) {
        return new PersistentBag<Object>(session, (Collection<?>)collection);
    }
    
    @Override
    public Object instantiate(final int anticipatedSize) {
        return (anticipatedSize <= 0) ? new ArrayList() : new ArrayList(anticipatedSize + 1);
    }
}

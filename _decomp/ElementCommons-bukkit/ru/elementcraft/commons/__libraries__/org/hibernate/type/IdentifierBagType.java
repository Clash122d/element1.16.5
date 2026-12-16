// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type;

import java.util.Collection;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentIdentifierBag;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.CollectionClassification;

public class IdentifierBagType extends CollectionType
{
    public IdentifierBagType(final String role, final String propertyRef) {
        super(role, propertyRef);
    }
    
    @Override
    public CollectionClassification getCollectionClassification() {
        return CollectionClassification.ID_BAG;
    }
    
    @Override
    public PersistentCollection<?> instantiate(final SharedSessionContractImplementor session, final CollectionPersister persister, final Object key) throws HibernateException {
        return new PersistentIdentifierBag<Object>(session);
    }
    
    @Override
    public Object instantiate(final int anticipatedSize) {
        return (anticipatedSize <= 0) ? new ArrayList() : new ArrayList(anticipatedSize + 1);
    }
    
    @Override
    public Class<?> getReturnedClass() {
        return Collection.class;
    }
    
    @Override
    public PersistentCollection<?> wrap(final SharedSessionContractImplementor session, final Object collection) {
        return new PersistentIdentifierBag<Object>(session, (Collection<?>)collection);
    }
}

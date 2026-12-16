// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.CollectionClassification;

public class SetType extends CollectionType
{
    public SetType(final String role, final String propertyRef) {
        super(role, propertyRef);
    }
    
    @Override
    public CollectionClassification getCollectionClassification() {
        return CollectionClassification.SET;
    }
    
    @Override
    public Class<?> getReturnedClass() {
        return Set.class;
    }
    
    @Override
    public PersistentCollection<?> instantiate(final SharedSessionContractImplementor session, final CollectionPersister persister, final Object key) {
        return new PersistentSet<Object>(session);
    }
    
    @Override
    public PersistentCollection<?> wrap(final SharedSessionContractImplementor session, final Object collection) {
        return new PersistentSet<Object>(session, (Set<?>)collection);
    }
    
    @Override
    public Object instantiate(final int anticipatedSize) {
        return (anticipatedSize <= 0) ? CollectionHelper.set() : CollectionHelper.setOfSize(anticipatedSize);
    }
}

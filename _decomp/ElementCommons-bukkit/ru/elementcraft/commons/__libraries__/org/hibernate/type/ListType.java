// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type;

import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentList;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.CollectionClassification;

public class ListType extends CollectionType
{
    public ListType(final String role, final String propertyRef) {
        super(role, propertyRef);
    }
    
    @Override
    public CollectionClassification getCollectionClassification() {
        return CollectionClassification.LIST;
    }
    
    @Override
    public PersistentCollection<?> instantiate(final SharedSessionContractImplementor session, final CollectionPersister persister, final Object key) {
        return new PersistentList<Object>(session);
    }
    
    @Override
    public Class<?> getReturnedClass() {
        return List.class;
    }
    
    @Override
    public PersistentCollection<?> wrap(final SharedSessionContractImplementor session, final Object collection) {
        return new PersistentList<Object>(session, (List<?>)collection);
    }
    
    @Override
    public Object instantiate(final int anticipatedSize) {
        return (anticipatedSize <= 0) ? new ArrayList() : new ArrayList(anticipatedSize + 1);
    }
    
    @Override
    public Object indexOf(final Object collection, final Object element) {
        final List<?> list = (List<?>)collection;
        for (int i = 0; i < list.size(); ++i) {
            if (list.get(i) == element) {
                return i;
            }
        }
        return null;
    }
}

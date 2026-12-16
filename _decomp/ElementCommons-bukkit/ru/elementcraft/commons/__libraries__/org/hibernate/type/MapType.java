// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.CollectionClassification;

public class MapType extends CollectionType
{
    public MapType(final String role, final String propertyRef) {
        super(role, propertyRef);
    }
    
    @Override
    public CollectionClassification getCollectionClassification() {
        return CollectionClassification.MAP;
    }
    
    @Override
    public PersistentCollection<?> instantiate(final SharedSessionContractImplementor session, final CollectionPersister persister, final Object key) {
        return new PersistentMap<Object, Object>(session);
    }
    
    @Override
    public Class<?> getReturnedClass() {
        return Map.class;
    }
    
    @Override
    public Iterator<?> getElementsIterator(final Object collection) {
        return ((Map)collection).values().iterator();
    }
    
    @Override
    public PersistentCollection<?> wrap(final SharedSessionContractImplementor session, final Object collection) {
        return new PersistentMap<Object, Object>(session, (Map<?, ?>)collection);
    }
    
    @Override
    public Object instantiate(final int anticipatedSize) {
        return (anticipatedSize <= 0) ? new HashMap() : new HashMap(anticipatedSize + (int)(anticipatedSize * 0.75f), 0.75f);
    }
    
    @Override
    public Object replaceElements(final Object original, final Object target, final Object owner, final Map copyCache, final SharedSessionContractImplementor session) throws HibernateException {
        final CollectionPersister cp = session.getFactory().getRuntimeMetamodels().getMappingMetamodel().getCollectionDescriptor(this.getRole());
        final Map result = (Map)target;
        result.clear();
        for (final Object o : ((Map)original).entrySet()) {
            final Map.Entry me = (Map.Entry)o;
            final Object key = cp.getIndexType().replace(me.getKey(), null, session, owner, copyCache);
            final Object value = cp.getElementType().replace(me.getValue(), null, session, owner, copyCache);
            result.put(key, value);
        }
        return result;
    }
    
    @Override
    public Object indexOf(final Object collection, final Object element) {
        for (final Object o : ((Map)collection).entrySet()) {
            final Map.Entry me = (Map.Entry)o;
            if (me.getValue() == element) {
                return me.getKey();
            }
        }
        return null;
    }
}

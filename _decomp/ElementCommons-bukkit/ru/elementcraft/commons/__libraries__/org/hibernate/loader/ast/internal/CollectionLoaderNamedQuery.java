// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.Loadable;
import java.util.Iterator;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.QueryTypeMismatchException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CollectionKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.FlushMode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Parameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.NamedQueryMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.CollectionLoader;

public class CollectionLoaderNamedQuery implements CollectionLoader
{
    private final CollectionPersister persister;
    private final NamedQueryMemento namedQueryMemento;
    
    public CollectionLoaderNamedQuery(final CollectionPersister persister, final NamedQueryMemento namedQueryMemento) {
        this.persister = persister;
        this.namedQueryMemento = namedQueryMemento;
    }
    
    @Override
    public PluralAttributeMapping getLoadable() {
        return this.persister.getAttributeMapping();
    }
    
    @Override
    public PersistentCollection<?> load(final Object key, final SharedSessionContractImplementor session) {
        final QueryImplementor<?> query = this.namedQueryMemento.toQuery(session);
        query.setParameter((Parameter<Object>)query.getParameters().iterator().next(), key);
        query.setHibernateFlushMode(FlushMode.MANUAL);
        final List<?> resultList = query.getResultList();
        if (!resultList.isEmpty() && resultList.get(0) instanceof PersistentCollection) {
            return (PersistentCollection)resultList.get(0);
        }
        final CollectionKey collectionKey = new CollectionKey(this.persister, key);
        final PersistentCollection<?> collection = session.getPersistenceContextInternal().getCollection(collectionKey);
        for (final Object element : resultList) {
            if (element != null && !this.persister.getElementType().getReturnedClass().isInstance(element)) {
                throw new QueryTypeMismatchException("Collection loader for '" + this.persister.getRole() + "' returned an instance of '" + element.getClass().getName());
            }
        }
        collection.beforeInitialize(this.persister, resultList.size());
        collection.injectLoadedState(this.getLoadable(), resultList);
        collection.afterInitialize();
        session.getPersistenceContextInternal().getCollectionEntry(collection).postInitialize(collection, session);
        return collection;
    }
}

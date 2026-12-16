// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;

public class OnLockVisitor extends ReattachVisitor
{
    public OnLockVisitor(final EventSource session, final Object key, final Object owner) {
        super(session, key, owner);
    }
    
    public Object processCollection(final Object collection, final CollectionType type) throws HibernateException {
        if (collection == null) {
            return null;
        }
        final SessionImplementor session = this.getSession();
        final CollectionPersister persister = session.getFactory().getRuntimeMetamodels().getMappingMetamodel().getCollectionDescriptor(type.getRole());
        if (!(collection instanceof PersistentCollection)) {
            throw new HibernateException("re-associated object has dirty collection reference (or an array)");
        }
        final PersistentCollection<?> persistentCollection = (PersistentCollection<?>)collection;
        if (!persistentCollection.setCurrentSession(session)) {
            throw new HibernateException("re-associated object has dirty collection reference");
        }
        if (!ProxyVisitor.isOwnerUnchanged(persister, this.extractCollectionKeyFromOwner(persister), persistentCollection)) {
            throw new HibernateException("re-associated object has dirty collection reference");
        }
        if (persistentCollection.isDirty()) {
            throw new HibernateException("re-associated object has dirty collection");
        }
        this.reattachCollection(persistentCollection, type);
        return null;
    }
}

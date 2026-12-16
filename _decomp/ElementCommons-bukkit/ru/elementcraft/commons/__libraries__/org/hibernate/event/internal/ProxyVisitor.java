// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.CollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.EntityType;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;

public abstract class ProxyVisitor extends AbstractVisitor
{
    public ProxyVisitor(final EventSource session) {
        super(session);
    }
    
    @Override
    Object processEntity(final Object value, final EntityType entityType) throws HibernateException {
        if (value != null) {
            this.getSession().getPersistenceContext().reassociateIfUninitializedProxy(value);
        }
        return null;
    }
    
    protected static boolean isOwnerUnchanged(final CollectionPersister persister, final Object id, final PersistentCollection<?> snapshot) {
        return isCollectionSnapshotValid(snapshot) && persister.getRole().equals(snapshot.getRole()) && id.equals(snapshot.getKey());
    }
    
    private static boolean isCollectionSnapshotValid(final PersistentCollection<?> snapshot) {
        return snapshot != null && snapshot.getRole() != null && snapshot.getKey() != null;
    }
    
    protected void reattachCollection(final PersistentCollection<?> collection, final CollectionType type) throws HibernateException {
        final EventSource session = this.getSession();
        if (collection.wasInitialized()) {
            final CollectionPersister persister = session.getFactory().getRuntimeMetamodels().getMappingMetamodel().getCollectionDescriptor(type.getRole());
            session.getPersistenceContext().addInitializedDetachedCollection(persister, collection);
        }
        else {
            if (!isCollectionSnapshotValid(collection)) {
                throw new HibernateException("could not re-associate uninitialized transient collection");
            }
            final CollectionPersister persister = session.getFactory().getRuntimeMetamodels().getMappingMetamodel().getCollectionDescriptor(collection.getRole());
            session.getPersistenceContext().addUninitializedDetachedCollection(persister, collection);
        }
    }
}

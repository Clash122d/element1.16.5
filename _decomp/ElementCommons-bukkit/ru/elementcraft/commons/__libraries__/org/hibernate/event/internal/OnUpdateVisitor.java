// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;

public class OnUpdateVisitor extends ReattachVisitor
{
    public OnUpdateVisitor(final EventSource session, final Object key, final Object owner) {
        super(session, key, owner);
    }
    
    @Override
    Object processCollection(final Object collection, final CollectionType type) throws HibernateException {
        if (collection == CollectionType.UNFETCHED_COLLECTION) {
            return null;
        }
        final EventSource session = this.getSession();
        final CollectionPersister persister = session.getFactory().getRuntimeMetamodels().getMappingMetamodel().getCollectionDescriptor(type.getRole());
        final Object collectionKey = this.extractCollectionKeyFromOwner(persister);
        if (collection instanceof PersistentCollection) {
            final PersistentCollection<?> wrapper = (PersistentCollection<?>)collection;
            if (wrapper.setCurrentSession(session)) {
                if (!ProxyVisitor.isOwnerUnchanged(persister, collectionKey, wrapper)) {
                    this.removeCollection(persister, collectionKey, session);
                }
                this.reattachCollection(wrapper, type);
            }
            else {
                this.removeCollection(persister, collectionKey, session);
            }
        }
        else {
            this.removeCollection(persister, collectionKey, session);
        }
        return null;
    }
}

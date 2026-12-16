// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.LazyPropertyInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;

public class FlushVisitor extends AbstractVisitor
{
    private final Object owner;
    
    public FlushVisitor(final EventSource session, final Object owner) {
        super(session);
        this.owner = owner;
    }
    
    @Override
    Object processCollection(final Object collection, final CollectionType type) throws HibernateException {
        if (collection == CollectionType.UNFETCHED_COLLECTION) {
            return null;
        }
        if (collection != null) {
            final EventSource session = this.getSession();
            PersistentCollection<?> coll;
            if (type.hasHolder()) {
                coll = session.getPersistenceContextInternal().getCollectionHolder(collection);
            }
            else if (collection == LazyPropertyInitializer.UNFETCHED_PROPERTY) {
                final Object keyOfOwner = type.getKeyOfOwner(this.owner, session);
                coll = (PersistentCollection)type.getCollection(keyOfOwner, session, this.owner, Boolean.FALSE);
            }
            else {
                if (!(collection instanceof PersistentCollection)) {
                    return null;
                }
                coll = (PersistentCollection)collection;
            }
            Collections.processReachableCollection(coll, type, this.owner, session);
        }
        return null;
    }
    
    @Override
    boolean includeEntityProperty(final Object[] values, final int i) {
        return true;
    }
}

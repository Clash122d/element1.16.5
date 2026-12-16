// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CollectionEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CollectionKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.pretty.MessageHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.LazyPropertyInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

public class EvictVisitor extends AbstractVisitor
{
    private static final CoreMessageLogger LOG;
    private final Object owner;
    
    public EvictVisitor(final EventSource session, final Object owner) {
        super(session);
        this.owner = owner;
    }
    
    @Override
    Object processCollection(final Object collection, final CollectionType type) throws HibernateException {
        if (collection != null) {
            this.evictCollection(collection, type);
        }
        return null;
    }
    
    public void evictCollection(final Object value, final CollectionType type) {
        final EventSource session = this.getSession();
        PersistentCollection<?> collection;
        if (type.hasHolder()) {
            collection = session.getPersistenceContextInternal().removeCollectionHolder(value);
        }
        else if (value instanceof PersistentCollection) {
            collection = (PersistentCollection)value;
        }
        else {
            if (value != LazyPropertyInitializer.UNFETCHED_PROPERTY) {
                return;
            }
            final Object keyOfOwner = type.getKeyOfOwner(this.owner, session);
            collection = (PersistentCollection)type.getCollection(keyOfOwner, session, this.owner, false);
        }
        if (collection != null && collection.unsetSession(session)) {
            this.evictCollection(collection);
        }
    }
    
    private void evictCollection(final PersistentCollection<?> collection) {
        final EventSource session = this.getSession();
        final PersistenceContext persistenceContext = session.getPersistenceContextInternal();
        final CollectionEntry ce = persistenceContext.removeCollectionEntry(collection);
        final CollectionPersister persister = ce.getLoadedPersister();
        final Object loadedKey = ce.getLoadedKey();
        if (EvictVisitor.LOG.isDebugEnabled()) {
            EvictVisitor.LOG.debugf("Evicting collection: %s", MessageHelper.collectionInfoString(persister, collection, loadedKey, session));
        }
        if (persister != null) {
            if (session.getLoadQueryInfluencers().effectivelyBatchLoadable(persister)) {
                persistenceContext.getBatchFetchQueue().removeBatchLoadableCollection(ce);
            }
            if (loadedKey != null) {
                persistenceContext.removeCollectionByKey(new CollectionKey(persister, loadedKey));
            }
        }
    }
    
    @Override
    boolean includeEntityProperty(final Object[] values, final int i) {
        return true;
    }
    
    static {
        LOG = CoreLogging.messageLogger(EvictVisitor.class);
    }
}

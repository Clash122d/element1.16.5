// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.action.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PostCollectionRemoveEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PostCollectionRemoveEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PreCollectionRemoveEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PreCollectionRemoveEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.stat.spi.StatisticsImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;

public final class CollectionRemoveAction extends CollectionAction
{
    private final Object affectedOwner;
    private final boolean emptySnapshot;
    
    public CollectionRemoveAction(final PersistentCollection<?> collection, final CollectionPersister persister, final Object id, final boolean emptySnapshot, final EventSource session) {
        super(persister, collection, id, session);
        if (collection == null) {
            throw new AssertionFailure("collection == null");
        }
        this.emptySnapshot = emptySnapshot;
        this.affectedOwner = session.getPersistenceContextInternal().getLoadedCollectionOwnerOrNull(collection);
    }
    
    public CollectionRemoveAction(final Object affectedOwner, final CollectionPersister persister, final Object id, final boolean emptySnapshot, final EventSource session) {
        super(persister, null, id, session);
        if (affectedOwner == null) {
            throw new AssertionFailure("affectedOwner == null");
        }
        this.emptySnapshot = emptySnapshot;
        this.affectedOwner = affectedOwner;
    }
    
    public CollectionRemoveAction(final CollectionPersister persister, final Object id, final EventSource session) {
        super(persister, null, id, session);
        this.emptySnapshot = false;
        this.affectedOwner = null;
    }
    
    @Override
    public void execute() throws HibernateException {
        this.preRemove();
        final SharedSessionContractImplementor session = this.getSession();
        if (!this.emptySnapshot) {
            this.getPersister().remove(this.getKey(), session);
        }
        final PersistentCollection<?> collection = this.getCollection();
        if (collection != null) {
            session.getPersistenceContextInternal().getCollectionEntry(collection).afterAction(collection);
        }
        this.evict();
        this.postRemove();
        final StatisticsImplementor statistics = session.getFactory().getStatistics();
        if (statistics.isStatisticsEnabled()) {
            statistics.removeCollection(this.getPersister().getRole());
        }
    }
    
    private void preRemove() {
        this.getFastSessionServices().eventListenerGroup_PRE_COLLECTION_REMOVE.fireLazyEventOnEachListener(this::newPreCollectionRemoveEvent, PreCollectionRemoveEventListener::onPreRemoveCollection);
    }
    
    private PreCollectionRemoveEvent newPreCollectionRemoveEvent() {
        return new PreCollectionRemoveEvent(this.getPersister(), this.getCollection(), this.eventSource(), this.affectedOwner);
    }
    
    private void postRemove() {
        this.getFastSessionServices().eventListenerGroup_POST_COLLECTION_REMOVE.fireLazyEventOnEachListener(this::newPostCollectionRemoveEvent, PostCollectionRemoveEventListener::onPostRemoveCollection);
    }
    
    private PostCollectionRemoveEvent newPostCollectionRemoveEvent() {
        return new PostCollectionRemoveEvent(this.getPersister(), this.getCollection(), this.eventSource(), this.affectedOwner);
    }
    
    public Object getAffectedOwner() {
        return this.affectedOwner;
    }
}

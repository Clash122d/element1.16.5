// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.action.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PostCollectionRecreateEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PostCollectionRecreateEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PreCollectionRecreateEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PreCollectionRecreateEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.stat.spi.StatisticsImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;

public final class CollectionRecreateAction extends CollectionAction
{
    public CollectionRecreateAction(final PersistentCollection<?> collection, final CollectionPersister persister, final Object id, final EventSource session) {
        super(persister, collection, id, session);
    }
    
    @Override
    public void execute() throws HibernateException {
        final PersistentCollection<?> collection = this.getCollection();
        this.preRecreate();
        final SharedSessionContractImplementor session = this.getSession();
        this.getPersister().recreate(collection, this.getKey(), session);
        session.getPersistenceContextInternal().getCollectionEntry(collection).afterAction(collection);
        this.evict();
        this.postRecreate();
        final StatisticsImplementor statistics = session.getFactory().getStatistics();
        if (statistics.isStatisticsEnabled()) {
            statistics.recreateCollection(this.getPersister().getRole());
        }
    }
    
    private void preRecreate() {
        this.getFastSessionServices().eventListenerGroup_PRE_COLLECTION_RECREATE.fireLazyEventOnEachListener(this::newPreCollectionRecreateEvent, PreCollectionRecreateEventListener::onPreRecreateCollection);
    }
    
    private PreCollectionRecreateEvent newPreCollectionRecreateEvent() {
        return new PreCollectionRecreateEvent(this.getPersister(), this.getCollection(), this.eventSource());
    }
    
    private void postRecreate() {
        this.getFastSessionServices().eventListenerGroup_POST_COLLECTION_RECREATE.fireLazyEventOnEachListener(this::newPostCollectionRecreateEvent, PostCollectionRecreateEventListener::onPostRecreateCollection);
    }
    
    private PostCollectionRecreateEvent newPostCollectionRecreateEvent() {
        return new PostCollectionRecreateEvent(this.getPersister(), this.getCollection(), this.eventSource());
    }
}

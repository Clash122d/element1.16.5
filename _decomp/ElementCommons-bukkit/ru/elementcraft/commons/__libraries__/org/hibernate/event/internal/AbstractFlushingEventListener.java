// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.internal;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CollectionKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcCoordinator;
import ru.elementcraft.commons.__libraries__.org.hibernate.Interceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.action.internal.QueuedOperationCollectionAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.action.internal.CollectionUpdateAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.action.internal.CollectionRemoveAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.action.internal.CollectionRecreateAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.FlushEntityEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.service.spi.EventListenerGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.FlushEntityEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CollectionEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.IdentityMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CascadingAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Status;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PersistContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.Cascade;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.CascadePoint;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CascadingActions;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.ActionQueue;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityHolder;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityKey;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.EntityPrinter;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.FlushEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.service.spi.JpaBootstrapSensitive;

public abstract class AbstractFlushingEventListener implements JpaBootstrapSensitive
{
    private static final CoreMessageLogger LOG;
    private boolean jpaBootstrap;
    
    @Override
    public void wasJpaBootstrap(final boolean wasJpaBootstrap) {
        this.jpaBootstrap = wasJpaBootstrap;
    }
    
    protected void flushEverythingToExecutions(final FlushEvent event) throws HibernateException {
        AbstractFlushingEventListener.LOG.trace("Flushing session");
        final EventSource session = event.getSession();
        final PersistenceContext persistenceContext = session.getPersistenceContextInternal();
        this.preFlush(session, persistenceContext);
        this.flushEverythingToExecutions(event, persistenceContext, session);
    }
    
    protected void flushEverythingToExecutions(final FlushEvent event, final PersistenceContext persistenceContext, final EventSource session) {
        persistenceContext.setFlushing(true);
        try {
            final int entityCount = this.flushEntities(event, persistenceContext);
            final int collectionCount = this.flushCollections(session, persistenceContext);
            event.setNumberOfEntitiesProcessed(entityCount);
            event.setNumberOfCollectionsProcessed(collectionCount);
        }
        finally {
            persistenceContext.setFlushing(false);
        }
        this.logFlushResults(event);
    }
    
    protected void preFlush(final EventSource session, final PersistenceContext persistenceContext) {
        session.getInterceptor().preFlush(persistenceContext.managedEntitiesIterator());
        this.prepareEntityFlushes(session, persistenceContext);
        this.prepareCollectionFlushes(persistenceContext);
    }
    
    protected void logFlushResults(final FlushEvent event) {
        if (!AbstractFlushingEventListener.LOG.isDebugEnabled()) {
            return;
        }
        final EventSource session = event.getSession();
        final PersistenceContext persistenceContext = session.getPersistenceContextInternal();
        final ActionQueue actionQueue = session.getActionQueue();
        AbstractFlushingEventListener.LOG.debugf("Flushed: %s insertions, %s updates, %s deletions to %s objects", actionQueue.numberOfInsertions(), actionQueue.numberOfUpdates(), actionQueue.numberOfDeletions(), persistenceContext.getNumberOfManagedEntities());
        AbstractFlushingEventListener.LOG.debugf("Flushed: %s (re)creations, %s updates, %s removals to %s collections", actionQueue.numberOfCollectionCreations(), actionQueue.numberOfCollectionUpdates(), actionQueue.numberOfCollectionRemovals(), persistenceContext.getCollectionEntriesSize());
        new EntityPrinter(session.getFactory()).toString(persistenceContext.getEntityHoldersByKey().entrySet());
    }
    
    private void prepareEntityFlushes(final EventSource session, final PersistenceContext persistenceContext) throws HibernateException {
        AbstractFlushingEventListener.LOG.debug("Processing flush-time cascades");
        final PersistContext context = this.getContext(session);
        for (final Map.Entry<Object, EntityEntry> me : persistenceContext.reentrantSafeEntityEntries()) {
            final EntityEntry entry = me.getValue();
            if (flushable(entry)) {
                this.cascadeOnFlush(session, entry.getPersister(), me.getKey(), context);
            }
        }
        for (final Map.Entry<Object, EntityEntry> me : persistenceContext.reentrantSafeEntityEntries()) {
            final EntityEntry entry = me.getValue();
            if (flushable(entry)) {
                Cascade.cascade(CascadingActions.CHECK_ON_FLUSH, CascadePoint.BEFORE_FLUSH, session, entry.getPersister(), me.getKey(), null);
            }
        }
    }
    
    private static boolean flushable(final EntityEntry entry) {
        final Status status = entry.getStatus();
        return status == Status.MANAGED || status == Status.SAVING || status == Status.READ_ONLY;
    }
    
    private void cascadeOnFlush(final EventSource session, final EntityPersister persister, final Object object, final PersistContext anything) throws HibernateException {
        final PersistenceContext persistenceContext = session.getPersistenceContextInternal();
        persistenceContext.incrementCascadeLevel();
        try {
            Cascade.cascade(this.getCascadingAction(session), CascadePoint.BEFORE_FLUSH, session, persister, object, anything);
        }
        finally {
            persistenceContext.decrementCascadeLevel();
        }
    }
    
    protected PersistContext getContext(final EventSource session) {
        return (this.jpaBootstrap || isJpaCascadeComplianceEnabled(session)) ? PersistContext.create() : null;
    }
    
    protected CascadingAction<PersistContext> getCascadingAction(final EventSource session) {
        return (this.jpaBootstrap || isJpaCascadeComplianceEnabled(session)) ? CascadingActions.PERSIST_ON_FLUSH : CascadingActions.SAVE_UPDATE;
    }
    
    private static boolean isJpaCascadeComplianceEnabled(final EventSource session) {
        return session.getSessionFactory().getSessionFactoryOptions().getJpaCompliance().isJpaCascadeComplianceEnabled();
    }
    
    private void prepareCollectionFlushes(final PersistenceContext persistenceContext) throws HibernateException {
        AbstractFlushingEventListener.LOG.debug("Dirty checking collections");
        final Map<PersistentCollection<?>, CollectionEntry> collectionEntries = persistenceContext.getCollectionEntries();
        if (collectionEntries != null) {
            for (final Map.Entry<PersistentCollection<?>, CollectionEntry> entry : ((IdentityMap)collectionEntries).entryArray()) {
                entry.getValue().preFlush(entry.getKey());
            }
        }
    }
    
    private int flushEntities(final FlushEvent event, final PersistenceContext persistenceContext) throws HibernateException {
        AbstractFlushingEventListener.LOG.trace("Flushing entities and processing referenced collections");
        final EventSource source = event.getSession();
        final EventListenerGroup<FlushEntityEventListener> flushListeners = event.getFactory().getFastSessionServices().eventListenerGroup_FLUSH_ENTITY;
        final Map.Entry<Object, EntityEntry>[] entityEntries = persistenceContext.reentrantSafeEntityEntries();
        final int count = entityEntries.length;
        FlushEntityEvent entityEvent = null;
        int eventGenerationId = 0;
        for (final Map.Entry<Object, EntityEntry> me : entityEntries) {
            final EntityEntry entry = me.getValue();
            final Status status = entry.getStatus();
            if (status != Status.LOADING && status != Status.GONE) {
                entityEvent = this.createOrReuseEventInstance(entityEvent, source, me.getKey(), entry);
                entityEvent.setInstanceGenerationId(++eventGenerationId);
                flushListeners.fireEventOnEachListener(entityEvent, FlushEntityEventListener::onFlushEntity);
                entityEvent.setAllowedToReuse(true);
                assert entityEvent.getInstanceGenerationId() == eventGenerationId;
            }
        }
        source.getActionQueue().sortActions();
        return count;
    }
    
    private FlushEntityEvent createOrReuseEventInstance(final FlushEntityEvent possiblyValidExistingInstance, final EventSource source, final Object key, final EntityEntry entry) {
        final FlushEntityEvent entityEvent = possiblyValidExistingInstance;
        if (entityEvent == null || !entityEvent.isAllowedToReuse()) {
            return new FlushEntityEvent(source, key, entry);
        }
        entityEvent.resetAndReuseEventInstance(key, entry);
        return entityEvent;
    }
    
    private int flushCollections(final EventSource session, final PersistenceContext persistenceContext) throws HibernateException {
        AbstractFlushingEventListener.LOG.trace("Processing unreferenced collections");
        final Map<PersistentCollection<?>, CollectionEntry> collectionEntries = persistenceContext.getCollectionEntries();
        int count;
        CollectionEntry ce = null;
        if (collectionEntries == null) {
            count = 0;
        }
        else {
            count = collectionEntries.size();
            for (final Map.Entry<PersistentCollection<?>, CollectionEntry> me : ((IdentityMap)collectionEntries).entryArray()) {
                ce = me.getValue();
                if (!ce.isReached() && !ce.isIgnore()) {
                    Collections.processUnreachableCollection(me.getKey(), session);
                }
            }
        }
        AbstractFlushingEventListener.LOG.trace("Scheduling collection removes/(re)creates/updates");
        final ActionQueue actionQueue = session.getActionQueue();
        final Interceptor interceptor = session.getInterceptor();
        persistenceContext.forEachCollectionEntry((coll, ce) -> {
            if (ce.isDorecreate()) {
                interceptor.onCollectionRecreate(coll, ce.getCurrentKey());
                actionQueue.addAction(new CollectionRecreateAction(coll, ce.getCurrentPersister(), ce.getCurrentKey(), session));
            }
            if (ce.isDoremove()) {
                interceptor.onCollectionRemove(coll, ce.getLoadedKey());
                if (!Collections.skipRemoval(session, ce.getLoadedPersister(), ce.getLoadedKey())) {
                    actionQueue.addAction(new CollectionRemoveAction(coll, ce.getLoadedPersister(), ce.getLoadedKey(), ce.isSnapshotEmpty(coll), session));
                }
            }
            if (ce.isDoupdate()) {
                interceptor.onCollectionUpdate(coll, ce.getLoadedKey());
                actionQueue.addAction(new CollectionUpdateAction(coll, ce.getLoadedPersister(), ce.getLoadedKey(), ce.isSnapshotEmpty(coll), session));
            }
            if (!coll.wasInitialized() && coll.hasQueuedOperations()) {
                actionQueue.addAction(new QueuedOperationCollectionAction(coll, ce.getLoadedPersister(), ce.getLoadedKey(), session));
            }
            return;
        }, true);
        actionQueue.sortCollectionActions();
        return count;
    }
    
    protected void performExecutions(final EventSource session) {
        AbstractFlushingEventListener.LOG.trace("Executing flush");
        final PersistenceContext persistenceContext = session.getPersistenceContextInternal();
        final JdbcCoordinator jdbcCoordinator = session.getJdbcCoordinator();
        try {
            jdbcCoordinator.flushBeginning();
            persistenceContext.setFlushing(true);
            final ActionQueue actionQueue = session.getActionQueue();
            actionQueue.prepareActions();
            actionQueue.executeActions();
        }
        finally {
            persistenceContext.setFlushing(false);
            jdbcCoordinator.flushEnding();
        }
    }
    
    protected void postFlush(final SessionImplementor session) throws HibernateException {
        AbstractFlushingEventListener.LOG.trace("Post flush");
        final PersistenceContext persistenceContext = session.getPersistenceContextInternal();
        persistenceContext.clearCollectionsByKey();
        persistenceContext.getBatchFetchQueue().clear();
        persistenceContext.forEachCollectionEntry((persistentCollection, collectionEntry) -> {
            collectionEntry.postFlush(persistentCollection);
            final Object key;
            if (collectionEntry.getLoadedPersister() == null || (key = collectionEntry.getLoadedKey()) == null) {
                persistentCollection.unsetSession(session);
                persistenceContext.removeCollectionEntry(persistentCollection);
            }
            else {
                final CollectionKey collectionKey = new CollectionKey(collectionEntry.getLoadedPersister(), key);
                persistenceContext.addCollectionByKey(collectionKey, persistentCollection);
            }
        }, true);
    }
    
    protected void postPostFlush(final SessionImplementor session) {
        session.getInterceptor().postFlush(session.getPersistenceContextInternal().managedEntitiesIterator());
    }
    
    static {
        LOG = Logger.getMessageLogger(CoreMessageLogger.class, AbstractFlushingEventListener.class.getName());
    }
}

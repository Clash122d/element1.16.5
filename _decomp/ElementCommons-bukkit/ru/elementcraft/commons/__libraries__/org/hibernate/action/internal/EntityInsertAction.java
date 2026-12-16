// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.action.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionEventListenerManager;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.service.spi.EventListenerGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PreInsertEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PreInsertEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PostCommitInsertEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PostInsertEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PostInsertEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.HibernateMonitoringEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.CachedDomainDataAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventManager;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.EntityDataAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.entry.CacheEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.stat.internal.StatsHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.Versioning;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.stat.spi.StatisticsImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.values.GeneratedValues;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;

public class EntityInsertAction extends AbstractEntityInsertAction
{
    private Object version;
    private Object cacheEntry;
    
    public EntityInsertAction(final Object id, final Object[] state, final Object instance, final Object version, final EntityPersister persister, final boolean isVersionIncrementDisabled, final EventSource session) {
        super(id, state, instance, isVersionIncrementDisabled, persister, session);
        this.version = version;
    }
    
    public Object getVersion() {
        return this.version;
    }
    
    public void setVersion(final Object version) {
        this.version = version;
    }
    
    protected Object getCacheEntry() {
        return this.cacheEntry;
    }
    
    protected void setCacheEntry(final Object cacheEntry) {
        this.cacheEntry = cacheEntry;
    }
    
    @Override
    public boolean isEarlyInsert() {
        return false;
    }
    
    @Override
    protected Object getRowId() {
        return null;
    }
    
    @Override
    protected EntityKey getEntityKey() {
        return this.getSession().generateEntityKey(this.getId(), this.getPersister());
    }
    
    @Override
    public void execute() throws HibernateException {
        this.nullifyTransientReferencesIfNotAlready();
        final SharedSessionContractImplementor session = this.getSession();
        final Object id = this.getId();
        final boolean veto = this.preInsert();
        if (!veto) {
            final EntityPersister persister = this.getPersister();
            final Object instance = this.getInstance();
            final GeneratedValues generatedValues = persister.getInsertCoordinator().insert(instance, id, this.getState(), session);
            final PersistenceContext persistenceContext = session.getPersistenceContextInternal();
            final EntityEntry entry = persistenceContext.getEntry(instance);
            if (entry == null) {
                throw new AssertionFailure("possible non-threadsafe access to session");
            }
            entry.postInsert(this.getState());
            this.handleGeneratedProperties(entry, generatedValues, persistenceContext);
            persistenceContext.registerInsertedKey(persister, this.getId());
            this.addCollectionsByKeyToPersistenceContext(persistenceContext, this.getState());
        }
        this.putCacheIfNecessary();
        this.handleNaturalIdPostSaveNotifications(id);
        this.postInsert();
        final StatisticsImplementor statistics = session.getFactory().getStatistics();
        if (statistics.isStatisticsEnabled() && !veto) {
            statistics.insertEntity(this.getPersister().getEntityName());
        }
        this.markExecuted();
    }
    
    private void handleGeneratedProperties(final EntityEntry entry, final GeneratedValues generatedValues, final PersistenceContext persistenceContext) {
        final EntityPersister persister = this.getPersister();
        if (persister.hasInsertGeneratedProperties()) {
            final Object instance = this.getInstance();
            persister.processInsertGeneratedProperties(this.getId(), instance, this.getState(), generatedValues, this.getSession());
            if (persister.isVersionPropertyGenerated()) {
                this.version = Versioning.getVersion(this.getState(), persister);
            }
            entry.postUpdate(instance, this.getState(), this.version);
        }
        else if (persister.isVersionPropertyGenerated()) {
            entry.postInsert(this.version = Versioning.getVersion(this.getState(), persister));
        }
        if (generatedValues != null && persister.getRowIdMapping() != null) {
            final Object rowId = generatedValues.getGeneratedValue(persister.getRowIdMapping());
            if (rowId != null) {
                persistenceContext.replaceEntityEntryRowId(this.getInstance(), rowId);
            }
        }
    }
    
    protected void putCacheIfNecessary() {
        final EntityPersister persister = this.getPersister();
        final SharedSessionContractImplementor session = this.getSession();
        if (this.isCachePutEnabled(persister, session)) {
            final SessionFactoryImplementor factory = session.getFactory();
            final CacheEntry ce = persister.buildCacheEntry(this.getInstance(), this.getState(), this.version, session);
            this.cacheEntry = persister.getCacheEntryStructure().structure(ce);
            final EntityDataAccess cache = persister.getCacheAccessStrategy();
            final Object ck = cache.generateCacheKey(this.getId(), persister, factory, session.getTenantIdentifier());
            final boolean put = this.cacheInsert(persister, ck);
            final StatisticsImplementor statistics = factory.getStatistics();
            if (put && statistics.isStatisticsEnabled()) {
                statistics.entityCachePut(StatsHelper.INSTANCE.getRootEntityRole(persister), cache.getRegion().getName());
            }
        }
    }
    
    protected boolean cacheInsert(final EntityPersister persister, final Object ck) {
        final SharedSessionContractImplementor session = this.getSession();
        final EventManager eventManager = session.getEventManager();
        final HibernateMonitoringEvent cachePutEvent = eventManager.beginCachePutEvent();
        final EntityDataAccess cacheAccessStrategy = persister.getCacheAccessStrategy();
        boolean insert = false;
        try {
            session.getEventListenerManager().cachePutStart();
            insert = cacheAccessStrategy.insert(session, ck, this.cacheEntry, this.version);
            return insert;
        }
        finally {
            eventManager.completeCachePutEvent(cachePutEvent, session, cacheAccessStrategy, this.getPersister(), insert, EventManager.CacheActionDescription.ENTITY_INSERT);
            session.getEventListenerManager().cachePutEnd();
        }
    }
    
    protected void postInsert() {
        this.getFastSessionServices().eventListenerGroup_POST_INSERT.fireLazyEventOnEachListener(this::newPostInsertEvent, PostInsertEventListener::onPostInsert);
    }
    
    private PostInsertEvent newPostInsertEvent() {
        return new PostInsertEvent(this.getInstance(), this.getId(), this.getState(), this.getPersister(), this.eventSource());
    }
    
    protected void postCommitInsert(final boolean success) {
        this.getFastSessionServices().eventListenerGroup_POST_COMMIT_INSERT.fireLazyEventOnEachListener(this::newPostInsertEvent, success ? PostInsertEventListener::onPostInsert : this::postCommitOnFailure);
    }
    
    private void postCommitOnFailure(final PostInsertEventListener listener, final PostInsertEvent event) {
        if (listener instanceof PostCommitInsertEventListener) {
            ((PostCommitInsertEventListener)listener).onPostInsertCommitFailed(event);
        }
        else {
            listener.onPostInsert(event);
        }
    }
    
    protected boolean preInsert() {
        final EventListenerGroup<PreInsertEventListener> listenerGroup = this.getFastSessionServices().eventListenerGroup_PRE_INSERT;
        if (listenerGroup.isEmpty()) {
            return false;
        }
        boolean veto = false;
        final PreInsertEvent event = new PreInsertEvent(this.getInstance(), this.getId(), this.getState(), this.getPersister(), this.eventSource());
        for (final PreInsertEventListener listener : listenerGroup.listeners()) {
            veto |= listener.onPreInsert(event);
        }
        return veto;
    }
    
    @Override
    public void doAfterTransactionCompletion(final boolean success, final SharedSessionContractImplementor session) throws HibernateException {
        final EntityPersister persister = this.getPersister();
        if (success && this.isCachePutEnabled(persister, this.getSession())) {
            final EntityDataAccess cache = persister.getCacheAccessStrategy();
            final SessionFactoryImplementor factory = session.getFactory();
            final Object ck = cache.generateCacheKey(this.getId(), persister, factory, session.getTenantIdentifier());
            final boolean put = this.cacheAfterInsert(cache, ck);
            final StatisticsImplementor statistics = factory.getStatistics();
            if (put && statistics.isStatisticsEnabled()) {
                statistics.entityCachePut(StatsHelper.INSTANCE.getRootEntityRole(persister), cache.getRegion().getName());
            }
        }
        this.postCommitInsert(success);
    }
    
    protected boolean cacheAfterInsert(final EntityDataAccess cache, final Object ck) {
        final SharedSessionContractImplementor session = this.getSession();
        final SessionEventListenerManager eventListenerManager = session.getEventListenerManager();
        final EventManager eventManager = session.getEventManager();
        final HibernateMonitoringEvent cachePutEvent = eventManager.beginCachePutEvent();
        boolean afterInsert = false;
        try {
            eventListenerManager.cachePutStart();
            afterInsert = cache.afterInsert(session, ck, this.cacheEntry, this.version);
            return afterInsert;
        }
        finally {
            eventManager.completeCachePutEvent(cachePutEvent, session, cache, this.getPersister(), afterInsert, EventManager.CacheActionDescription.ENTITY_AFTER_INSERT);
            eventListenerManager.cachePutEnd();
        }
    }
    
    @Override
    protected boolean hasPostCommitEventListeners() {
        final EventListenerGroup<PostInsertEventListener> group = this.getFastSessionServices().eventListenerGroup_POST_COMMIT_INSERT;
        for (final PostInsertEventListener listener : group.listeners()) {
            if (listener.requiresPostCommitHandling(this.getPersister())) {
                return true;
            }
        }
        return false;
    }
    
    protected boolean isCachePutEnabled(final EntityPersister persister, final SharedSessionContractImplementor session) {
        return persister.canWriteToCache() && !persister.isCacheInvalidationRequired() && session.getCacheMode().isPutEnabled();
    }
}

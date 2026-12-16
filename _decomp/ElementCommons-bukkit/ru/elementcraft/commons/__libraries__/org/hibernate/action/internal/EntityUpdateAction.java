// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.action.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionEventListenerManager;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.CacheException;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PostCommitUpdateEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PostUpdateEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PostUpdateEventListener;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.service.spi.EventListenerGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PreUpdateEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PreUpdateEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.HibernateMonitoringEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.CachedDomainDataAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventManager;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.EntityDataAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.tuple.entity.EntityMetamodel;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ImmutableBitSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.Versioning;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.TypeHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.CacheMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.entry.CacheEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.stat.internal.StatsHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Status;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.stat.spi.StatisticsImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.values.GeneratedValues;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CachedNaturalIdValueSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.SoftLock;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.NaturalIdMapping;

public class EntityUpdateAction extends EntityAction
{
    private final Object[] state;
    private final Object[] previousState;
    private final Object previousVersion;
    private final int[] dirtyFields;
    private final boolean hasDirtyCollection;
    private final Object rowId;
    private final NaturalIdMapping naturalIdMapping;
    private final Object previousNaturalIdValues;
    private Object nextVersion;
    private Object cacheEntry;
    private SoftLock lock;
    
    public EntityUpdateAction(final Object id, final Object[] state, final int[] dirtyProperties, final boolean hasDirtyCollection, final Object[] previousState, final Object previousVersion, final Object nextVersion, final Object instance, final Object rowId, final EntityPersister persister, final EventSource session) {
        super(session, id, instance, persister);
        this.state = state;
        this.previousState = previousState;
        this.previousVersion = previousVersion;
        this.nextVersion = nextVersion;
        this.dirtyFields = dirtyProperties;
        this.hasDirtyCollection = hasDirtyCollection;
        this.rowId = rowId;
        this.naturalIdMapping = persister.getNaturalIdMapping();
        if (this.naturalIdMapping == null) {
            this.previousNaturalIdValues = null;
        }
        else {
            this.previousNaturalIdValues = determinePreviousNaturalIdValues(persister, this.naturalIdMapping, id, previousState, session);
            session.getPersistenceContextInternal().getNaturalIdResolutions().manageLocalResolution(id, this.naturalIdMapping.extractNaturalIdFromEntityState(state), persister, CachedNaturalIdValueSource.UPDATE);
        }
    }
    
    private static Object determinePreviousNaturalIdValues(final EntityPersister persister, final NaturalIdMapping naturalIdMapping, final Object id, final Object[] previousState, final SharedSessionContractImplementor session) {
        return (previousState == null) ? session.getPersistenceContextInternal().getNaturalIdSnapshot(id, persister) : naturalIdMapping.extractNaturalIdFromEntityState(previousState);
    }
    
    protected Object[] getState() {
        return this.state;
    }
    
    protected Object[] getPreviousState() {
        return this.previousState;
    }
    
    protected Object getNextVersion() {
        return this.nextVersion;
    }
    
    protected int[] getDirtyFields() {
        return this.dirtyFields;
    }
    
    protected boolean hasDirtyCollection() {
        return this.hasDirtyCollection;
    }
    
    protected NaturalIdMapping getNaturalIdMapping() {
        return this.naturalIdMapping;
    }
    
    protected Object getPreviousNaturalIdValues() {
        return this.previousNaturalIdValues;
    }
    
    public Object getRowId() {
        return this.rowId;
    }
    
    protected void setLock(final SoftLock lock) {
        this.lock = lock;
    }
    
    protected void setCacheEntry(final Object cacheEntry) {
        this.cacheEntry = cacheEntry;
    }
    
    @Override
    public void execute() throws HibernateException {
        if (!this.preUpdate()) {
            final EntityPersister persister = this.getPersister();
            final SharedSessionContractImplementor session = this.getSession();
            final Object id = this.getId();
            final Object instance = this.getInstance();
            final Object previousVersion = this.getPreviousVersion();
            final Object ck = this.lockCacheItem(previousVersion);
            final GeneratedValues generatedValues = persister.getUpdateCoordinator().update(instance, id, this.rowId, this.state, previousVersion, this.previousState, this.dirtyFields, this.hasDirtyCollection, session);
            final EntityEntry entry = session.getPersistenceContextInternal().getEntry(instance);
            if (entry == null) {
                throw new AssertionFailure("possible non thread safe access to session");
            }
            this.handleGeneratedProperties(entry, generatedValues);
            this.handleDeleted(entry);
            this.updateCacheItem(previousVersion, ck, entry);
            this.handleNaturalIdResolutions(persister, session, id);
            this.postUpdate();
            final StatisticsImplementor statistics = session.getFactory().getStatistics();
            if (statistics.isStatisticsEnabled()) {
                statistics.updateEntity(this.getPersister().getEntityName());
            }
        }
    }
    
    protected void handleNaturalIdResolutions(final EntityPersister persister, final SharedSessionContractImplementor session, final Object id) {
        if (this.naturalIdMapping != null) {
            session.getPersistenceContextInternal().getNaturalIdResolutions().manageSharedResolution(id, this.naturalIdMapping.extractNaturalIdFromEntityState(this.state), this.previousNaturalIdValues, persister, CachedNaturalIdValueSource.UPDATE);
        }
    }
    
    protected void updateCacheItem(final Object previousVersion, final Object ck, final EntityEntry entry) {
        final EntityPersister persister = this.getPersister();
        if (persister.canWriteToCache()) {
            final SharedSessionContractImplementor session = this.getSession();
            if (isCacheInvalidationRequired(persister, session) || entry.getStatus() != Status.MANAGED) {
                persister.getCacheAccessStrategy().remove(session, ck);
            }
            else if (session.getCacheMode().isPutEnabled()) {
                final CacheEntry ce = persister.buildCacheEntry(this.getInstance(), this.state, this.nextVersion, this.getSession());
                this.cacheEntry = persister.getCacheEntryStructure().structure(ce);
                final boolean put = this.updateCache(persister, previousVersion, ck);
                final StatisticsImplementor statistics = session.getFactory().getStatistics();
                if (put && statistics.isStatisticsEnabled()) {
                    statistics.entityCachePut(StatsHelper.INSTANCE.getRootEntityRole(persister), this.getPersister().getCacheAccessStrategy().getRegion().getName());
                }
            }
        }
    }
    
    private static boolean isCacheInvalidationRequired(final EntityPersister persister, final SharedSessionContractImplementor session) {
        return persister.isCacheInvalidationRequired() || session.getCacheMode() == CacheMode.GET || session.getCacheMode() == CacheMode.IGNORE;
    }
    
    private void handleGeneratedProperties(final EntityEntry entry, final GeneratedValues generatedValues) {
        final EntityPersister persister = this.getPersister();
        if (entry.getStatus() == Status.MANAGED || persister.isVersionPropertyGenerated()) {
            final SharedSessionContractImplementor session = this.getSession();
            final Object instance = this.getInstance();
            final Object id = this.getId();
            TypeHelper.deepCopy(this.state, persister.getPropertyTypes(), persister.getPropertyCheckability(), this.state, session);
            if (persister.hasUpdateGeneratedProperties()) {
                persister.processUpdateGeneratedProperties(id, instance, this.state, generatedValues, session);
            }
            if (persister.isVersionPropertyGenerated()) {
                this.nextVersion = Versioning.getVersion(this.state, persister);
            }
            entry.postUpdate(instance, this.state, this.nextVersion);
            entry.setMaybeLazySet(null);
        }
    }
    
    protected void handleDeleted(final EntityEntry entry) {
        if (entry.getStatus() == Status.DELETED) {
            final EntityMetamodel entityMetamodel = this.getPersister().getEntityMetamodel();
            final boolean isImpliedOptimisticLocking = !entityMetamodel.isVersioned() && entityMetamodel.getOptimisticLockStyle().isAllOrDirty();
            if (isImpliedOptimisticLocking && entry.getLoadedState() != null) {
                entry.postUpdate(this.getInstance(), this.state, this.nextVersion);
            }
        }
    }
    
    protected Object getPreviousVersion() {
        final EntityPersister persister = this.getPersister();
        if (persister.isVersionPropertyGenerated()) {
            return persister.getVersion(this.getInstance());
        }
        return this.previousVersion;
    }
    
    protected Object lockCacheItem(final Object previousVersion) {
        final EntityPersister persister = this.getPersister();
        if (persister.canWriteToCache()) {
            final SharedSessionContractImplementor session = this.getSession();
            final EntityDataAccess cache = persister.getCacheAccessStrategy();
            final Object ck = cache.generateCacheKey(this.getId(), persister, session.getFactory(), session.getTenantIdentifier());
            this.lock = cache.lockItem(session, ck, previousVersion);
            return ck;
        }
        return null;
    }
    
    protected boolean updateCache(final EntityPersister persister, final Object previousVersion, final Object ck) {
        final SharedSessionContractImplementor session = this.getSession();
        final EventManager eventManager = session.getEventManager();
        final HibernateMonitoringEvent cachePutEvent = eventManager.beginCachePutEvent();
        final EntityDataAccess cacheAccessStrategy = persister.getCacheAccessStrategy();
        boolean update = false;
        try {
            session.getEventListenerManager().cachePutStart();
            update = cacheAccessStrategy.update(session, ck, this.cacheEntry, this.nextVersion, previousVersion);
            return update;
        }
        finally {
            eventManager.completeCachePutEvent(cachePutEvent, session, cacheAccessStrategy, this.getPersister(), update, EventManager.CacheActionDescription.ENTITY_UPDATE);
            session.getEventListenerManager().cachePutEnd();
        }
    }
    
    protected boolean preUpdate() {
        final EventListenerGroup<PreUpdateEventListener> listenerGroup = this.getFastSessionServices().eventListenerGroup_PRE_UPDATE;
        if (listenerGroup.isEmpty()) {
            return false;
        }
        final PreUpdateEvent event = new PreUpdateEvent(this.getInstance(), this.getId(), this.state, this.previousState, this.getPersister(), this.eventSource());
        boolean veto = false;
        for (final PreUpdateEventListener listener : listenerGroup.listeners()) {
            veto |= listener.onPreUpdate(event);
        }
        return veto;
    }
    
    protected void postUpdate() {
        this.getFastSessionServices().eventListenerGroup_POST_UPDATE.fireLazyEventOnEachListener(this::newPostUpdateEvent, PostUpdateEventListener::onPostUpdate);
    }
    
    private PostUpdateEvent newPostUpdateEvent() {
        return new PostUpdateEvent(this.getInstance(), this.getId(), this.state, this.previousState, this.dirtyFields, this.getPersister(), this.eventSource());
    }
    
    protected void postCommitUpdate(final boolean success) {
        this.getFastSessionServices().eventListenerGroup_POST_COMMIT_UPDATE.fireLazyEventOnEachListener(this::newPostUpdateEvent, success ? PostUpdateEventListener::onPostUpdate : this::onPostCommitFailure);
    }
    
    private void onPostCommitFailure(final PostUpdateEventListener listener, final PostUpdateEvent event) {
        if (listener instanceof PostCommitUpdateEventListener) {
            ((PostCommitUpdateEventListener)listener).onPostUpdateCommitFailed(event);
        }
        else {
            listener.onPostUpdate(event);
        }
    }
    
    @Override
    protected boolean hasPostCommitEventListeners() {
        final EventListenerGroup<PostUpdateEventListener> group = this.getFastSessionServices().eventListenerGroup_POST_COMMIT_UPDATE;
        for (final PostUpdateEventListener listener : group.listeners()) {
            if (listener.requiresPostCommitHandling(this.getPersister())) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public void doAfterTransactionCompletion(final boolean success, final SharedSessionContractImplementor session) throws CacheException {
        this.updateCacheIfNecessary(success, session);
        this.postCommitUpdate(success);
    }
    
    private void updateCacheIfNecessary(final boolean success, final SharedSessionContractImplementor session) {
        final EntityPersister persister = this.getPersister();
        if (persister.canWriteToCache()) {
            final EntityDataAccess cache = persister.getCacheAccessStrategy();
            final SessionFactoryImplementor factory = session.getFactory();
            final Object ck = cache.generateCacheKey(this.getId(), persister, factory, session.getTenantIdentifier());
            if (this.cacheUpdateRequired(success, persister, session)) {
                this.cacheAfterUpdate(cache, ck, session);
            }
            else {
                cache.unlockItem(session, ck, this.lock);
            }
        }
    }
    
    private boolean cacheUpdateRequired(final boolean success, final EntityPersister persister, final SharedSessionContractImplementor session) {
        return success && this.cacheEntry != null && !persister.isCacheInvalidationRequired() && session.getCacheMode().isPutEnabled();
    }
    
    protected void cacheAfterUpdate(final EntityDataAccess cache, final Object ck, final SharedSessionContractImplementor session) {
        final SessionEventListenerManager eventListenerManager = session.getEventListenerManager();
        final EventManager eventManager = session.getEventManager();
        final HibernateMonitoringEvent cachePutEvent = eventManager.beginCachePutEvent();
        boolean put = false;
        try {
            eventListenerManager.cachePutStart();
            put = cache.afterUpdate(session, ck, this.cacheEntry, this.nextVersion, this.previousVersion, this.lock);
        }
        finally {
            eventManager.completeCachePutEvent(cachePutEvent, session, cache, this.getPersister(), put, EventManager.CacheActionDescription.ENTITY_AFTER_UPDATE);
            final StatisticsImplementor statistics = session.getFactory().getStatistics();
            if (put && statistics.isStatisticsEnabled()) {
                statistics.entityCachePut(StatsHelper.INSTANCE.getRootEntityRole(this.getPersister()), cache.getRegion().getName());
            }
            eventListenerManager.cachePutEnd();
        }
    }
}

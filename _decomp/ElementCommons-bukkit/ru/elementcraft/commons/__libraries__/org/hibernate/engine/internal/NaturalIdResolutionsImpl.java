// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import java.util.Collections;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.stat.internal.StatsHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.LoadingLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.SoftLock;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.HibernateMonitoringEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.stat.spi.StatisticsImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventManager;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.CachedDomainDataAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.NaturalIdDataAccess;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Resolution;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.NaturalIdMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CachedNaturalIdValueSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.NaturalIdLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import java.util.concurrent.ConcurrentHashMap;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.NaturalIdResolutions;

public class NaturalIdResolutionsImpl implements NaturalIdResolutions, Serializable
{
    private static final Logger LOG;
    private final StatefulPersistenceContext persistenceContext;
    private final ConcurrentHashMap<EntityMappingType, EntityResolutions> resolutionsByEntity;
    
    public NaturalIdResolutionsImpl(final StatefulPersistenceContext persistenceContext) {
        this.resolutionsByEntity = new ConcurrentHashMap<EntityMappingType, EntityResolutions>();
        this.persistenceContext = persistenceContext;
    }
    
    protected SharedSessionContractImplementor session() {
        return this.persistenceContext.getSession();
    }
    
    @Override
    public boolean cacheResolution(final Object id, final Object naturalId, final EntityMappingType entityDescriptor) {
        this.validateNaturalId(entityDescriptor, naturalId);
        return this.cacheResolutionLocally(id, naturalId, entityDescriptor);
    }
    
    @Override
    public void cacheResolutionFromLoad(final Object id, final Object naturalId, final EntityMappingType entityDescriptor) {
        NaturalIdLogging.NATURAL_ID_LOGGER.debugf("Caching resolution natural-id resolution from load (%s) : `%s` -> `%s`", entityDescriptor.getEntityName(), naturalId, id);
        final EntityPersister persister = this.locatePersisterForKey(entityDescriptor.getEntityPersister());
        final NaturalIdMapping naturalIdMapping = entityDescriptor.getNaturalIdMapping();
        if (naturalIdMapping == null) {
            return;
        }
        final boolean justAddedLocally = this.cacheResolution(id, naturalId, entityDescriptor);
        if (justAddedLocally && naturalIdMapping.getCacheAccess() != null) {
            this.manageSharedResolution(persister, id, naturalId, (Object)null, CachedNaturalIdValueSource.LOAD);
        }
    }
    
    private boolean cacheResolutionLocally(final Object id, final Object naturalId, final EntityMappingType entityDescriptor) {
        assert entityDescriptor.getNaturalIdMapping() != null;
        assert this.isValidValue(naturalId, entityDescriptor);
        NaturalIdLogging.NATURAL_ID_LOGGER.debugf("Locally caching natural-id resolution (%s) : `%s` -> `%s`", entityDescriptor.getEntityName(), naturalId, id);
        final EntityMappingType rootEntityDescriptor = entityDescriptor.getRootEntityDescriptor();
        final EntityResolutions previousEntry = this.resolutionsByEntity.get(rootEntityDescriptor);
        EntityResolutions resolutions;
        if (previousEntry != null) {
            resolutions = previousEntry;
        }
        else {
            resolutions = new EntityResolutions(rootEntityDescriptor, this.persistenceContext);
            this.resolutionsByEntity.put(rootEntityDescriptor, resolutions);
        }
        return resolutions.cache(id, naturalId);
    }
    
    @Override
    public Object removeResolution(final Object id, final Object naturalId, final EntityMappingType entityDescriptor) {
        final EntityPersister persister = this.locatePersisterForKey(entityDescriptor.getEntityPersister());
        final NaturalIdMapping naturalIdMapping = persister.getNaturalIdMapping();
        this.validateNaturalId(persister, naturalId);
        final EntityResolutions entityNaturalIdResolutionCache = this.resolutionsByEntity.get(persister);
        Object sessionCachedNaturalIdValues = null;
        if (entityNaturalIdResolutionCache != null) {
            final Resolution cachedNaturalId = entityNaturalIdResolutionCache.pkToNaturalIdMap.remove(id);
            if (cachedNaturalId != null) {
                entityNaturalIdResolutionCache.naturalIdToPkMap.remove(cachedNaturalId);
                sessionCachedNaturalIdValues = cachedNaturalId.getNaturalIdValue();
            }
        }
        return sessionCachedNaturalIdValues;
    }
    
    @Override
    public void manageLocalResolution(final Object id, final Object naturalIdValue, final EntityMappingType entityDescriptor, final CachedNaturalIdValueSource source) {
        final NaturalIdMapping naturalIdMapping = entityDescriptor.getNaturalIdMapping();
        if (naturalIdMapping == null) {
            return;
        }
        this.cacheResolutionLocally(id, naturalIdValue, entityDescriptor);
    }
    
    @Override
    public Object removeLocalResolution(final Object id, final Object naturalId, final EntityMappingType entityDescriptor) {
        NaturalIdLogging.NATURAL_ID_LOGGER.debugf("Removing locally cached natural-id resolution (%s) : `%s` -> `%s`", entityDescriptor.getEntityName(), naturalId, id);
        final NaturalIdMapping naturalIdMapping = entityDescriptor.getNaturalIdMapping();
        if (naturalIdMapping == null) {
            return null;
        }
        final EntityPersister persister = this.locatePersisterForKey(entityDescriptor.getEntityPersister());
        final Object localNaturalIdValues = this.removeNaturalIdCrossReference(id, naturalId, persister);
        return (localNaturalIdValues != null) ? localNaturalIdValues : naturalId;
    }
    
    private Object removeNaturalIdCrossReference(final Object id, final Object naturalIdValue, final EntityPersister persister) {
        this.validateNaturalId(persister, naturalIdValue);
        final EntityResolutions entityResolutions = this.resolutionsByEntity.get(persister);
        Object sessionCachedNaturalIdValues = null;
        if (entityResolutions != null) {
            final Resolution cachedNaturalId = entityResolutions.pkToNaturalIdMap.remove(id);
            if (cachedNaturalId != null) {
                entityResolutions.naturalIdToPkMap.remove(cachedNaturalId);
                sessionCachedNaturalIdValues = cachedNaturalId.getNaturalIdValue();
            }
        }
        if (persister.hasNaturalIdCache()) {
            final NaturalIdDataAccess naturalIdCacheAccessStrategy = persister.getNaturalIdCacheAccessStrategy();
            final Object naturalIdCacheKey = naturalIdCacheAccessStrategy.generateCacheKey(naturalIdValue, persister, this.session());
            naturalIdCacheAccessStrategy.evict(naturalIdCacheKey);
            if (sessionCachedNaturalIdValues != null && !Objects.deepEquals(sessionCachedNaturalIdValues, naturalIdValue)) {
                final Object sessionNaturalIdCacheKey = naturalIdCacheAccessStrategy.generateCacheKey(sessionCachedNaturalIdValues, persister, this.session());
                naturalIdCacheAccessStrategy.evict(sessionNaturalIdCacheKey);
            }
        }
        return sessionCachedNaturalIdValues;
    }
    
    @Override
    public void manageSharedResolution(final Object id, final Object naturalId, final Object previousNaturalId, final EntityMappingType entityDescriptor, final CachedNaturalIdValueSource source) {
        final NaturalIdMapping naturalIdMapping = entityDescriptor.getNaturalIdMapping();
        if (naturalIdMapping == null) {
            return;
        }
        if (naturalIdMapping.getCacheAccess() == null) {
            return;
        }
        this.manageSharedResolution(entityDescriptor.getEntityPersister(), id, naturalId, previousNaturalId, source);
    }
    
    private void manageSharedResolution(final EntityPersister persister, final Object id, final Object naturalIdValues, final Object previousNaturalIdValues, final CachedNaturalIdValueSource source) {
        final NaturalIdDataAccess cacheAccess = persister.getNaturalIdMapping().getCacheAccess();
        if (cacheAccess == null) {
            return;
        }
        final SharedSessionContractImplementor s = this.session();
        final EntityMappingType rootEntityDescriptor = persister.getRootEntityDescriptor();
        final EntityPersister rootEntityPersister = rootEntityDescriptor.getEntityPersister();
        final Object cacheKey = cacheAccess.generateCacheKey(naturalIdValues, rootEntityPersister, s);
        final SessionFactoryImplementor factory = s.getFactory();
        final StatisticsImplementor statistics = factory.getStatistics();
        final EventManager eventManager = s.getEventManager();
        switch (source) {
            case LOAD: {
                if (CacheHelper.fromSharedCache(s, cacheKey, persister, cacheAccess) != null) {
                    return;
                }
                boolean put = false;
                final HibernateMonitoringEvent cachePutEvent = eventManager.beginCachePutEvent();
                try {
                    put = cacheAccess.putFromLoad(s, cacheKey, id, null);
                    if (put && statistics.isStatisticsEnabled()) {
                        statistics.naturalIdCachePut(rootEntityDescriptor.getNavigableRole(), cacheAccess.getRegion().getName());
                    }
                }
                finally {
                    eventManager.completeCachePutEvent(cachePutEvent, this.session(), cacheAccess, rootEntityPersister, put, true, EventManager.CacheActionDescription.ENTITY_LOAD);
                }
                break;
            }
            case INSERT: {
                boolean put = false;
                final HibernateMonitoringEvent cachePutEvent = eventManager.beginCachePutEvent();
                try {
                    put = cacheAccess.insert(s, cacheKey, id);
                    if (put && statistics.isStatisticsEnabled()) {
                        statistics.naturalIdCachePut(rootEntityDescriptor.getNavigableRole(), cacheAccess.getRegion().getName());
                    }
                }
                finally {
                    eventManager.completeCachePutEvent(cachePutEvent, this.session(), cacheAccess, rootEntityPersister, put, true, EventManager.CacheActionDescription.ENTITY_INSERT);
                }
                s.asEventSource().getActionQueue().registerProcess((success, session) -> {
                    if (success) {
                        final boolean put3 = cacheAccess.afterInsert(session, cacheKey, id);
                        if (put3 && statistics.isStatisticsEnabled()) {
                            statistics.naturalIdCachePut(rootEntityDescriptor.getNavigableRole(), cacheAccess.getRegion().getName());
                        }
                    }
                    else {
                        cacheAccess.evict(cacheKey);
                    }
                    return;
                });
                break;
            }
            case UPDATE: {
                final Object previousCacheKey = cacheAccess.generateCacheKey(previousNaturalIdValues, rootEntityPersister, s);
                if (cacheKey.equals(previousCacheKey)) {
                    return;
                }
                final SoftLock removalLock = cacheAccess.lockItem(s, previousCacheKey, null);
                cacheAccess.remove(s, previousCacheKey);
                final SoftLock lock = cacheAccess.lockItem(s, cacheKey, null);
                boolean put2 = false;
                final HibernateMonitoringEvent cachePutEvent2 = eventManager.beginCachePutEvent();
                try {
                    put2 = cacheAccess.update(s, cacheKey, id);
                    if (put2 && statistics.isStatisticsEnabled()) {
                        statistics.naturalIdCachePut(rootEntityDescriptor.getNavigableRole(), cacheAccess.getRegion().getName());
                    }
                }
                finally {
                    eventManager.completeCachePutEvent(cachePutEvent2, this.session(), cacheAccess, rootEntityPersister, put2, true, EventManager.CacheActionDescription.ENTITY_UPDATE);
                }
                s.asEventSource().getActionQueue().registerProcess((success, session) -> {
                    cacheAccess.unlockItem(s, previousCacheKey, removalLock);
                    if (success) {
                        boolean putAfterUpdate = false;
                        final HibernateMonitoringEvent cachePutEventAfterUpdate = eventManager.beginCachePutEvent();
                        try {
                            putAfterUpdate = cacheAccess.afterUpdate(s, cacheKey, id, lock);
                            if (putAfterUpdate && statistics.isStatisticsEnabled()) {
                                statistics.naturalIdCachePut(rootEntityDescriptor.getNavigableRole(), cacheAccess.getRegion().getName());
                            }
                        }
                        finally {
                            eventManager.completeCachePutEvent(cachePutEventAfterUpdate, this.session(), cacheAccess, rootEntityPersister, putAfterUpdate, true, EventManager.CacheActionDescription.ENTITY_AFTER_UPDATE);
                        }
                    }
                    else {
                        cacheAccess.unlockItem(s, cacheKey, lock);
                    }
                    return;
                });
                break;
            }
            default: {
                if (NaturalIdResolutionsImpl.LOG.isDebugEnabled()) {
                    NaturalIdResolutionsImpl.LOG.debug("Unexpected CachedNaturalIdValueSource [" + source);
                    break;
                }
                break;
            }
        }
    }
    
    @Override
    public void removeSharedResolution(final Object id, final Object naturalId, final EntityMappingType entityDescriptor) {
        this.removeSharedResolution(id, naturalId, entityDescriptor, false);
    }
    
    @Override
    public void removeSharedResolution(final Object id, final Object naturalId, final EntityMappingType entityDescriptor, final boolean delayToAfterTransactionCompletion) {
        final NaturalIdMapping naturalIdMapping = entityDescriptor.getNaturalIdMapping();
        if (naturalIdMapping == null) {
            return;
        }
        final NaturalIdDataAccess cacheAccess = naturalIdMapping.getCacheAccess();
        if (cacheAccess == null) {
            return;
        }
        final EntityPersister persister = this.locatePersisterForKey(entityDescriptor.getEntityPersister());
        final Object naturalIdCacheKey = cacheAccess.generateCacheKey(naturalId, persister, this.session());
        if (delayToAfterTransactionCompletion) {
            this.session().asEventSource().getActionQueue().registerProcess((success, session) -> {
                if (success) {
                    cacheAccess.evict(naturalIdCacheKey);
                }
            });
        }
        else {
            cacheAccess.evict(naturalIdCacheKey);
        }
    }
    
    @Override
    public void handleSynchronization(final Object pk, final Object entity, final EntityMappingType entityDescriptor) {
        final NaturalIdMapping naturalIdMapping = entityDescriptor.getNaturalIdMapping();
        if (naturalIdMapping == null) {
            return;
        }
        final EntityPersister persister = this.locatePersisterForKey(entityDescriptor.getEntityPersister());
        final Object naturalIdValuesFromCurrentObjectState = naturalIdMapping.extractNaturalIdFromEntity(entity);
        final boolean changed = !this.sameAsCached(persister, pk, naturalIdValuesFromCurrentObjectState);
        if (changed) {
            final Object cachedNaturalIdValues = this.findCachedNaturalIdById(pk, persister);
            this.cacheResolution(pk, naturalIdValuesFromCurrentObjectState, persister);
            this.stashInvalidNaturalIdReference(persister, cachedNaturalIdValues);
            this.removeSharedResolution(pk, cachedNaturalIdValues, persister, false);
        }
    }
    
    @Override
    public void cleanupFromSynchronizations() {
        this.unStashInvalidNaturalIdReferences();
    }
    
    @Override
    public void handleEviction(final Object id, final Object object, final EntityMappingType entityDescriptor) {
        this.removeResolution(id, this.findCachedNaturalIdById(id, entityDescriptor), entityDescriptor);
    }
    
    public boolean sameAsCached(final EntityPersister persister, final Object pk, final Object naturalIdValues) {
        final EntityResolutions entityNaturalIdResolutionCache = this.resolutionsByEntity.get(persister);
        return entityNaturalIdResolutionCache != null && entityNaturalIdResolutionCache.sameAsCached(pk, naturalIdValues);
    }
    
    protected EntityPersister locatePersisterForKey(final EntityPersister persister) {
        return persister.getRootEntityDescriptor().getEntityPersister();
    }
    
    protected void validateNaturalId(final EntityMappingType entityDescriptor, final Object naturalIdValues) {
        final NaturalIdMapping naturalIdMapping = entityDescriptor.getNaturalIdMapping();
        if (naturalIdMapping == null) {
            throw new IllegalArgumentException("Entity did not define a natural-id");
        }
        naturalIdMapping.validateInternalForm(naturalIdValues);
    }
    
    private boolean isValidValue(final Object naturalIdValues, final EntityMappingType entityDescriptor) {
        final NaturalIdMapping naturalIdMapping = entityDescriptor.getNaturalIdMapping();
        if (naturalIdMapping == null) {
            throw new IllegalArgumentException("Entity did not define a natural-id");
        }
        naturalIdMapping.validateInternalForm(naturalIdValues);
        return true;
    }
    
    @Override
    public Object findCachedNaturalIdById(final Object id, final EntityMappingType entityDescriptor) {
        if (LoadingLogger.TRACE_ENABLED) {
            LoadingLogger.LOGGER.tracef("Starting NaturalIdResolutionsImpl.#findCachedNaturalIdById( `%s`, `%s` )", entityDescriptor.getEntityName(), id);
        }
        final EntityPersister persister = this.locatePersisterForKey(entityDescriptor.getEntityPersister());
        final EntityResolutions entityNaturalIdResolutionCache = this.resolutionsByEntity.get(persister);
        if (entityNaturalIdResolutionCache == null) {
            return null;
        }
        final Resolution cachedNaturalId = entityNaturalIdResolutionCache.pkToNaturalIdMap.get(id);
        if (cachedNaturalId == null) {
            return null;
        }
        return cachedNaturalId.getNaturalIdValue();
    }
    
    @Override
    public Object findCachedIdByNaturalId(final Object naturalId, final EntityMappingType entityDescriptor) {
        if (LoadingLogger.TRACE_ENABLED) {
            LoadingLogger.LOGGER.tracef("Starting NaturalIdResolutionsImpl.#findCachedIdByNaturalId( `%s`, `%s` )", entityDescriptor.getEntityName(), naturalId);
        }
        final EntityPersister persister = this.locatePersisterForKey(entityDescriptor.getEntityPersister());
        this.validateNaturalId(persister, naturalId);
        EntityResolutions entityNaturalIdResolutionCache = this.resolutionsByEntity.get(persister);
        final Resolution cachedNaturalId = new ResolutionImpl(persister, naturalId, this.persistenceContext);
        if (entityNaturalIdResolutionCache != null) {
            final Object pk = entityNaturalIdResolutionCache.naturalIdToPkMap.get(cachedNaturalId);
            if (pk != null) {
                if (NaturalIdResolutionsImpl.LOG.isTraceEnabled()) {
                    NaturalIdResolutionsImpl.LOG.tracef("Resolved natural key (%s) -> primary key (%s) resolution in session cache for `%s`:", naturalId, pk, entityDescriptor.getEntityName());
                }
                return pk;
            }
            if (entityNaturalIdResolutionCache.containsInvalidNaturalIdReference(naturalId)) {
                return NaturalIdResolutions.INVALID_NATURAL_ID_REFERENCE;
            }
        }
        if (!persister.hasNaturalIdCache()) {
            return null;
        }
        final NaturalIdDataAccess naturalIdCacheAccessStrategy = persister.getNaturalIdCacheAccessStrategy();
        final SharedSessionContractImplementor session = this.session();
        final Object naturalIdCacheKey = naturalIdCacheAccessStrategy.generateCacheKey(naturalId, persister, session);
        final Object pk = CacheHelper.fromSharedCache(session, naturalIdCacheKey, persister, true, naturalIdCacheAccessStrategy);
        final SessionFactoryImplementor factory = session.getFactory();
        final StatisticsImplementor statistics = factory.getStatistics();
        final boolean statisticsEnabled = statistics.isStatisticsEnabled();
        if (pk != null) {
            if (statisticsEnabled) {
                statistics.naturalIdCacheHit(StatsHelper.INSTANCE.getRootEntityRole(persister), naturalIdCacheAccessStrategy.getRegion().getName());
            }
            if (NaturalIdResolutionsImpl.LOG.isTraceEnabled()) {
                NaturalIdResolutionsImpl.LOG.tracef("Found natural key [%s] -> primary key [%s] xref in second-level cache for %s", naturalId, pk, persister.getRootEntityName());
            }
            if (entityNaturalIdResolutionCache == null) {
                entityNaturalIdResolutionCache = new EntityResolutions(persister, this.persistenceContext);
                final EntityResolutions existingCache = this.resolutionsByEntity.putIfAbsent(persister, entityNaturalIdResolutionCache);
                if (existingCache != null) {
                    entityNaturalIdResolutionCache = existingCache;
                }
            }
            entityNaturalIdResolutionCache.pkToNaturalIdMap.put(pk, cachedNaturalId);
            entityNaturalIdResolutionCache.naturalIdToPkMap.put(cachedNaturalId, pk);
        }
        else if (statisticsEnabled) {
            statistics.naturalIdCacheMiss(StatsHelper.INSTANCE.getRootEntityRole(persister), naturalIdCacheAccessStrategy.getRegion().getName());
        }
        return pk;
    }
    
    @Override
    public Collection<?> getCachedPkResolutions(final EntityMappingType entityDescriptor) {
        final EntityPersister persister = this.locatePersisterForKey(entityDescriptor.getEntityPersister());
        Collection<Object> pks = null;
        final EntityResolutions entityNaturalIdResolutionCache = this.resolutionsByEntity.get(persister);
        if (entityNaturalIdResolutionCache != null) {
            pks = entityNaturalIdResolutionCache.pkToNaturalIdMap.keySet();
        }
        if (pks == null || pks.isEmpty()) {
            return Collections.emptyList();
        }
        return Collections.unmodifiableCollection((Collection<?>)pks);
    }
    
    public void stashInvalidNaturalIdReference(EntityPersister persister, final Object invalidNaturalIdValues) {
        persister = this.locatePersisterForKey(persister);
        final EntityResolutions entityNaturalIdResolutionCache = this.resolutionsByEntity.get(persister);
        if (entityNaturalIdResolutionCache == null) {
            throw new AssertionFailure("Expecting NaturalIdResolutionCache to exist already for entity " + persister.getEntityName());
        }
        entityNaturalIdResolutionCache.stashInvalidNaturalIdReference(invalidNaturalIdValues);
    }
    
    public void unStashInvalidNaturalIdReferences() {
        for (final EntityResolutions naturalIdResolutionCache : this.resolutionsByEntity.values()) {
            naturalIdResolutionCache.unStashInvalidNaturalIdReferences();
        }
    }
    
    public void clear() {
        this.resolutionsByEntity.clear();
    }
    
    static {
        LOG = Logger.getLogger(NaturalIdResolutionsImpl.class);
    }
    
    private static class EntityResolutions implements Serializable
    {
        private final PersistenceContext persistenceContext;
        private final EntityMappingType entityDescriptor;
        private final Map<Object, Resolution> pkToNaturalIdMap;
        private final Map<Resolution, Object> naturalIdToPkMap;
        private List<Resolution> invalidNaturalIdList;
        
        private EntityResolutions(final EntityMappingType entityDescriptor, final PersistenceContext persistenceContext) {
            this.pkToNaturalIdMap = new ConcurrentHashMap<Object, Resolution>();
            this.naturalIdToPkMap = new ConcurrentHashMap<Resolution, Object>();
            this.entityDescriptor = entityDescriptor;
            this.persistenceContext = persistenceContext;
        }
        
        public EntityMappingType getEntityDescriptor() {
            return this.entityDescriptor;
        }
        
        public EntityPersister getPersister() {
            return this.getEntityDescriptor().getEntityPersister();
        }
        
        public boolean sameAsCached(final Object pk, final Object naturalIdValues) {
            if (pk == null) {
                return false;
            }
            final Resolution initial = this.pkToNaturalIdMap.get(pk);
            return initial != null && initial.isSame(naturalIdValues);
        }
        
        public boolean cache(final Object pk, final Object naturalIdValues) {
            if (pk == null) {
                return false;
            }
            final Resolution initial = this.pkToNaturalIdMap.get(pk);
            if (initial != null) {
                if (initial.isSame(naturalIdValues)) {
                    return false;
                }
                this.naturalIdToPkMap.remove(initial);
            }
            final Resolution cachedNaturalId = new ResolutionImpl(this.getEntityDescriptor(), naturalIdValues, this.persistenceContext);
            this.pkToNaturalIdMap.put(pk, cachedNaturalId);
            this.naturalIdToPkMap.put(cachedNaturalId, pk);
            return true;
        }
        
        public void stashInvalidNaturalIdReference(final Object invalidNaturalIdValues) {
            if (this.invalidNaturalIdList == null) {
                this.invalidNaturalIdList = new ArrayList<Resolution>();
            }
            this.invalidNaturalIdList.add(new ResolutionImpl(this.getEntityDescriptor(), invalidNaturalIdValues, this.persistenceContext));
        }
        
        public boolean containsInvalidNaturalIdReference(final Object naturalIdValues) {
            return this.invalidNaturalIdList != null && this.invalidNaturalIdList.contains(new ResolutionImpl(this.getEntityDescriptor(), naturalIdValues, this.persistenceContext));
        }
        
        public void unStashInvalidNaturalIdReferences() {
            if (this.invalidNaturalIdList != null) {
                this.invalidNaturalIdList.clear();
            }
        }
    }
    
    private static class ResolutionImpl implements Resolution, Serializable
    {
        private final PersistenceContext persistenceContext;
        private final EntityMappingType entityDescriptor;
        private final Object naturalIdValue;
        private final int hashCode;
        
        public ResolutionImpl(final EntityMappingType entityDescriptor, final Object naturalIdValue, final PersistenceContext persistenceContext) {
            this.entityDescriptor = entityDescriptor;
            this.naturalIdValue = naturalIdValue;
            this.persistenceContext = persistenceContext;
            final int prime = 31;
            int hashCodeCalculation = 1;
            hashCodeCalculation = 31 * hashCodeCalculation + entityDescriptor.hashCode();
            hashCodeCalculation = 31 * hashCodeCalculation + entityDescriptor.getNaturalIdMapping().calculateHashCode(naturalIdValue);
            this.hashCode = hashCodeCalculation;
        }
        
        @Override
        public Object getNaturalIdValue() {
            return this.naturalIdValue;
        }
        
        @Override
        public int hashCode() {
            return this.hashCode;
        }
        
        @Override
        public boolean equals(final Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null) {
                return false;
            }
            if (this.getClass() != obj.getClass()) {
                return false;
            }
            final ResolutionImpl other = (ResolutionImpl)obj;
            return this.entityDescriptor.equals(other.entityDescriptor) && this.isSame(other.naturalIdValue);
        }
        
        @Override
        public boolean isSame(final Object otherValue) {
            return this.entityDescriptor.getNaturalIdMapping().areEqual(this.naturalIdValue, otherValue, this.persistenceContext.getSession());
        }
    }
}

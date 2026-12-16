// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.LazyInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistentAttributeInterceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.Versioning;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.TypeHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.entry.StandardCacheEntryImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.HibernateProxy;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.interceptor.EnhancementAsProxyLazinessInterceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.pretty.MessageHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityHolder;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.TwoPhaseLoad;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Status;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.ManagedTypeHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.StatefulPersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.entry.ReferenceCacheEntryImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.entry.CacheEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.stat.spi.StatisticsImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.EntityDataAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.stat.internal.StatsHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.CachedDomainDataAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.CacheHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PostLoadEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.LoadEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.LoadingLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.LoadEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

public class CacheEntityLoaderHelper
{
    public static final CacheEntityLoaderHelper INSTANCE;
    private static final CoreMessageLogger LOG;
    
    private CacheEntityLoaderHelper() {
    }
    
    @Incubating
    public PersistenceContextEntry loadFromSessionCache(final EntityKey keyToLoad, final LoadEventListener.LoadType options, final LockOptions lockOptions, final EventSource session) {
        final Object old = session.getEntityUsingInterceptor(keyToLoad);
        if (old != null) {
            final EntityEntry oldEntry = session.getPersistenceContext().getEntry(old);
            if (options.isCheckDeleted() && oldEntry.getStatus().isDeletedOrGone()) {
                LoadingLogger.LOGGER.debug("Load request found matching entity in context, but it is scheduled for removal; returning null");
                return new PersistenceContextEntry(old, EntityStatus.REMOVED_ENTITY_MARKER);
            }
            if (options.isAllowNulls()) {
                final EntityPersister persister = session.getFactory().getRuntimeMetamodels().getMappingMetamodel().getEntityDescriptor(keyToLoad.getEntityName());
                if (!persister.isInstance(old)) {
                    CacheEntityLoaderHelper.LOG.debugf("Load request found matching entity in context, but the matched entity was of an inconsistent return type.  Setting status as `%s`", EntityStatus.INCONSISTENT_RTN_CLASS_MARKER);
                    return new PersistenceContextEntry(old, EntityStatus.INCONSISTENT_RTN_CLASS_MARKER);
                }
            }
            LoaderHelper.upgradeLock(old, oldEntry, lockOptions, session);
        }
        return new PersistenceContextEntry(old, EntityStatus.MANAGED);
    }
    
    public static PersistenceContextEntry loadFromSessionCacheStatic(final LoadEvent event, final EntityKey keyToLoad, final LoadEventListener.LoadType options) {
        return CacheEntityLoaderHelper.INSTANCE.loadFromSessionCache(event, keyToLoad, options);
    }
    
    public PersistenceContextEntry loadFromSessionCache(final LoadEvent event, final EntityKey keyToLoad, final LoadEventListener.LoadType options) throws HibernateException {
        final SessionImplementor session = event.getSession();
        final Object old = session.getEntityUsingInterceptor(keyToLoad);
        if (old != null) {
            final EntityEntry oldEntry = session.getPersistenceContext().getEntry(old);
            if (options.isCheckDeleted() && oldEntry.getStatus().isDeletedOrGone()) {
                LoadingLogger.LOGGER.debug("Load request found matching entity in context, but it is scheduled for removal; returning null");
                return new PersistenceContextEntry(old, EntityStatus.REMOVED_ENTITY_MARKER);
            }
            if (options.isAllowNulls()) {
                final EntityPersister persister = event.getFactory().getRuntimeMetamodels().getMappingMetamodel().getEntityDescriptor(keyToLoad.getEntityName());
                if (!persister.isInstance(old)) {
                    CacheEntityLoaderHelper.LOG.debug("Load request found matching entity in context, but the matched entity was of an inconsistent return type; returning null");
                    return new PersistenceContextEntry(old, EntityStatus.INCONSISTENT_RTN_CLASS_MARKER);
                }
            }
            LoaderHelper.upgradeLock(old, oldEntry, event.getLockOptions(), event.getSession());
        }
        return new PersistenceContextEntry(old, EntityStatus.MANAGED);
    }
    
    public Object loadFromSecondLevelCache(final LoadEvent event, final EntityPersister persister, final EntityKey entityKey) {
        final Object entity = this.loadFromSecondLevelCache(event.getSession(), event.getInstanceToLoad(), event.getLockMode(), persister, entityKey);
        if (entity != null) {
            final PostLoadEvent postLoadEvent = event.getPostLoadEvent().setEntity(entity).setId(event.getEntityId()).setPersister(persister);
            event.getFactory().getFastSessionServices().firePostLoadEvent(postLoadEvent);
        }
        return entity;
    }
    
    public Object loadFromSecondLevelCache(final EventSource source, final Object entity, final LockMode lockMode, final EntityPersister persister, final EntityKey entityKey) {
        final boolean useCache = persister.canReadFromCache() && source.getCacheMode().isGetEnabled() && lockMode.lessThan(LockMode.READ);
        if (!useCache) {
            return null;
        }
        final Object ce = this.getFromSharedCache(entityKey.getIdentifier(), persister, source);
        if (ce == null) {
            return null;
        }
        return this.processCachedEntry(entity, persister, ce, source, entityKey);
    }
    
    private Object getFromSharedCache(final Object entityId, final EntityPersister persister, final SessionImplementor source) {
        final EntityDataAccess cache = persister.getCacheAccessStrategy();
        final SessionFactoryImplementor factory = source.getFactory();
        final Object ck = cache.generateCacheKey(entityId, persister, factory, source.getTenantIdentifier());
        final Object ce = CacheHelper.fromSharedCache(source, ck, persister, persister.getCacheAccessStrategy());
        final StatisticsImplementor statistics = factory.getStatistics();
        if (statistics.isStatisticsEnabled()) {
            if (ce == null) {
                statistics.entityCacheMiss(StatsHelper.INSTANCE.getRootEntityRole(persister), cache.getRegion().getName());
            }
            else {
                statistics.entityCacheHit(StatsHelper.INSTANCE.getRootEntityRole(persister), cache.getRegion().getName());
            }
        }
        return ce;
    }
    
    private Object processCachedEntry(final Object instanceToLoad, final EntityPersister persister, final Object ce, final EventSource source, final EntityKey entityKey) {
        final CacheEntry entry = (CacheEntry)persister.getCacheEntryStructure().destructure(ce, source.getFactory());
        if (entry.isReferenceEntry()) {
            if (instanceToLoad != null) {
                throw new HibernateException("Attempt to load entity from cache using provided object instance, but cache is storing references: " + entityKey.getIdentifier());
            }
            return this.convertCacheReferenceEntryToEntity((ReferenceCacheEntryImpl)entry, source, entityKey);
        }
        else {
            final Object entity = this.convertCacheEntryToEntity(entry, entityKey.getIdentifier(), source, persister, instanceToLoad, entityKey);
            if (!persister.isInstance(entity)) {
                final PersistenceContext persistenceContext = source.getPersistenceContext();
                persistenceContext.removeEntry(entity);
                persistenceContext.removeEntity(entityKey);
                return null;
            }
            return entity;
        }
    }
    
    private Object convertCacheReferenceEntryToEntity(final ReferenceCacheEntryImpl referenceCacheEntry, final SharedSessionContractImplementor session, final EntityKey entityKey) {
        final Object entity = referenceCacheEntry.getReference();
        if (entity == null) {
            throw new IllegalStateException("Reference cache entry contained null : " + referenceCacheEntry.toString());
        }
        this.makeEntityCircularReferenceSafe(referenceCacheEntry, session, entity, entityKey);
        return entity;
    }
    
    private void makeEntityCircularReferenceSafe(final ReferenceCacheEntryImpl referenceCacheEntry, final SharedSessionContractImplementor session, final Object entity, final EntityKey entityKey) {
        final StatefulPersistenceContext statefulPersistenceContext = (StatefulPersistenceContext)session.getPersistenceContext();
        if (ManagedTypeHelper.isManagedEntity(entity)) {
            final EntityHolder entityHolder = statefulPersistenceContext.addEntityHolder(entityKey, entity);
            final EntityEntry entityEntry = statefulPersistenceContext.addReferenceEntry(entity, Status.READ_ONLY);
            entityHolder.setEntityEntry(entityEntry);
        }
        else {
            TwoPhaseLoad.addUninitializedCachedEntity(entityKey, entity, referenceCacheEntry.getSubclassPersister(), LockMode.NONE, referenceCacheEntry.getVersion(), session);
        }
        statefulPersistenceContext.initializeNonLazyCollections();
    }
    
    private Object convertCacheEntryToEntity(final CacheEntry entry, final Object entityId, final EventSource source, final EntityPersister persister, final Object instanceToLoad, final EntityKey entityKey) {
        final SessionFactoryImplementor factory = source.getFactory();
        if (CacheEntityLoaderHelper.LOG.isTraceEnabled()) {
            CacheEntityLoaderHelper.LOG.tracef("Converting second-level cache entry [%s] into entity : %s", entry, MessageHelper.infoString(persister, entityId, factory));
        }
        final EntityPersister subclassPersister = factory.getRuntimeMetamodels().getMappingMetamodel().getEntityDescriptor(entry.getSubclass());
        final PersistenceContext persistenceContext = source.getPersistenceContextInternal();
        final EntityHolder oldHolder = persistenceContext.getEntityHolder(entityKey);
        Object entity;
        if (instanceToLoad != null) {
            entity = instanceToLoad;
        }
        else if (oldHolder != null && oldHolder.getEntity() != null) {
            entity = oldHolder.getEntity();
        }
        else {
            entity = source.instantiate(subclassPersister, entityId);
        }
        if (ManagedTypeHelper.isPersistentAttributeInterceptable(entity)) {
            final PersistentAttributeInterceptor persistentAttributeInterceptor = ManagedTypeHelper.asPersistentAttributeInterceptable(entity).$$_hibernate_getInterceptor();
            if (persistentAttributeInterceptor == null || persistentAttributeInterceptor instanceof EnhancementAsProxyLazinessInterceptor) {
                persister.getBytecodeEnhancementMetadata().injectInterceptor(entity, entityId, source);
            }
        }
        final EntityHolder holder = persistenceContext.addEntityHolder(entityKey, entity);
        final Object proxy = holder.getProxy();
        boolean isReadOnly;
        if (proxy != null) {
            final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(proxy);
            assert lazyInitializer != null;
            lazyInitializer.setImplementation(entity);
            isReadOnly = lazyInitializer.isReadOnly();
        }
        else {
            isReadOnly = source.isDefaultReadOnly();
        }
        holder.setEntityEntry(persistenceContext.addEntry(entity, Status.LOADING, null, null, entityKey.getIdentifier(), entry.getVersion(), LockMode.NONE, true, persister, false));
        final Type[] types = subclassPersister.getPropertyTypes();
        final Object[] values = ((StandardCacheEntryImpl)entry).assemble(entity, entityId, subclassPersister, source.getInterceptor(), source);
        if (((StandardCacheEntryImpl)entry).isDeepCopyNeeded()) {
            TypeHelper.deepCopy(values, types, subclassPersister.getPropertyUpdateability(), values, source);
        }
        final Object version = Versioning.getVersion(values, subclassPersister);
        CacheEntityLoaderHelper.LOG.tracef("Cached Version : %s", version);
        holder.setEntityEntry(persistenceContext.addEntry(entity, isReadOnly ? Status.READ_ONLY : Status.MANAGED, values, null, entityId, version, LockMode.NONE, true, subclassPersister, false));
        subclassPersister.afterInitialize(entity, source);
        persistenceContext.initializeNonLazyCollections();
        return entity;
    }
    
    static {
        INSTANCE = new CacheEntityLoaderHelper();
        LOG = CoreLogging.messageLogger(CacheEntityLoaderHelper.class);
    }
    
    public enum EntityStatus
    {
        MANAGED, 
        REMOVED_ENTITY_MARKER, 
        INCONSISTENT_RTN_CLASS_MARKER;
    }
    
    public static class PersistenceContextEntry
    {
        private final Object entity;
        private final EntityStatus status;
        
        public PersistenceContextEntry(final Object entity, final EntityStatus status) {
            this.entity = entity;
            this.status = status;
        }
        
        public Object getEntity() {
            return this.entity;
        }
        
        public EntityStatus getStatus() {
            return this.status;
        }
        
        public boolean isManaged() {
            return EntityStatus.MANAGED == this.status;
        }
    }
}

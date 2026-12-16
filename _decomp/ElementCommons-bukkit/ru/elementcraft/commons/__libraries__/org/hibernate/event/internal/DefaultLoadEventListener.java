// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.stat.spi.StatisticsImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistentAttributeInterceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.interceptor.EnhancementAsProxyLazinessInterceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.ManagedTypeHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.SoftLock;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.EntityDataAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.LazyInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.internal.CacheEntityLoaderHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistentAttributeInterceptable;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.HibernateProxy;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityHolder;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.NonUniqueObjectException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.PersistentObjectException;
import ru.elementcraft.commons.__libraries__.org.hibernate.pretty.MessageHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.NonAggregatedIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.CompositeIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.TypeMismatchException;
import ru.elementcraft.commons.__libraries__.org.hibernate.action.internal.DelayedPostInsertIdentifier;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.LoadEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.LoadEventListener;

public class DefaultLoadEventListener implements LoadEventListener
{
    private static final CoreMessageLogger LOG;
    
    @Override
    public void onLoad(final LoadEvent event, final LoadType loadType) throws HibernateException {
        final EntityPersister persister = this.getPersister(event);
        if (persister == null) {
            throw new HibernateException("Unable to locate persister: " + event.getEntityClassName());
        }
        this.checkId(event, loadType, persister);
        this.doOnLoad(persister, event, loadType);
    }
    
    private void checkId(final LoadEvent event, final LoadType loadType, final EntityPersister persister) {
        final Object id = event.getEntityId();
        if (!persister.getIdentifierMapping().getJavaType().isInstance(id) && !(id instanceof DelayedPostInsertIdentifier)) {
            final Class<?> idClass = persister.getIdentifierType().getReturnedClass();
            if (this.handleIdType(persister, event, loadType, idClass)) {
                throw new TypeMismatchException("Supplied id had wrong type: entity '" + persister.getEntityName() + "' has id type '" + idClass + "' but supplied id was of type '" + event.getEntityId().getClass());
            }
        }
    }
    
    protected EntityPersister getPersister(final LoadEvent event) {
        final Object instanceToLoad = event.getInstanceToLoad();
        if (instanceToLoad != null) {
            event.setEntityClassName(instanceToLoad.getClass().getName());
            return event.getSession().getEntityPersister(null, instanceToLoad);
        }
        return event.getFactory().getMappingMetamodel().getEntityDescriptor(event.getEntityClassName());
    }
    
    private void doOnLoad(final EntityPersister persister, final LoadEvent event, final LoadType loadType) {
        try {
            final EntityKey keyToLoad = event.getSession().generateEntityKey(event.getEntityId(), persister);
            if (loadType.isNakedEntityReturned()) {
                event.setResult(this.load(event, persister, keyToLoad, loadType));
            }
            else {
                final Object result = (event.getLockMode() == LockMode.NONE) ? this.proxyOrLoad(event, persister, keyToLoad, loadType) : this.lockAndLoad(event, persister, keyToLoad, loadType);
                event.setResult(result);
            }
        }
        catch (final HibernateException e) {
            DefaultLoadEventListener.LOG.unableToLoadCommand(e);
            throw e;
        }
    }
    
    private boolean handleIdType(final EntityPersister persister, final LoadEvent event, final LoadType loadType, final Class<?> idClass) {
        final EntityIdentifierMapping idMapping = persister.getIdentifierMapping();
        if (!(idMapping instanceof CompositeIdentifierMapping)) {
            return true;
        }
        final CompositeIdentifierMapping compositeIdMapping = (CompositeIdentifierMapping)idMapping;
        final EmbeddableMappingType partMappingType = compositeIdMapping.getPartMappingType();
        if (partMappingType.getNumberOfAttributeMappings() != 1) {
            return !(idMapping instanceof NonAggregatedIdentifierMapping) || !idClass.isInstance(event.getEntityId());
        }
        final AttributeMapping singleIdAttribute = partMappingType.getAttributeMapping(0);
        if (!(singleIdAttribute.getMappedType() instanceof EntityMappingType)) {
            return !idClass.isInstance(event.getEntityId());
        }
        final EntityMappingType parentIdTargetMapping = (EntityMappingType)singleIdAttribute.getMappedType();
        final EntityIdentifierMapping parentIdTargetIdMapping = parentIdTargetMapping.getIdentifierMapping();
        final MappingType parentIdType = (parentIdTargetIdMapping instanceof CompositeIdentifierMapping) ? ((CompositeIdentifierMapping)parentIdTargetIdMapping).getMappedIdEmbeddableTypeDescriptor() : parentIdTargetIdMapping.getMappedType();
        if (parentIdType.getMappedJavaType().getJavaTypeClass().isInstance(event.getEntityId())) {
            this.loadByDerivedIdentitySimplePkValue(event, loadType, persister, compositeIdMapping, (EntityPersister)parentIdTargetMapping);
            return false;
        }
        return !idClass.isInstance(event.getEntityId());
    }
    
    private void loadByDerivedIdentitySimplePkValue(final LoadEvent event, final LoadType options, final EntityPersister dependentPersister, final CompositeIdentifierMapping dependentIdType, final EntityPersister parentPersister) {
        final EventSource session = event.getSession();
        final EntityKey parentEntityKey = session.generateEntityKey(event.getEntityId(), parentPersister);
        final Object parent = this.doLoad(event, parentPersister, parentEntityKey, options);
        final Object dependent = dependentIdType.instantiate();
        dependentIdType.getPartMappingType().setValues(dependent, new Object[] { parent });
        final EntityKey dependentEntityKey = session.generateEntityKey(dependent, dependentPersister);
        event.setEntityId(dependent);
        event.setResult(this.doLoad(event, dependentPersister, dependentEntityKey, options));
    }
    
    private Object load(final LoadEvent event, final EntityPersister persister, final EntityKey keyToLoad, final LoadType options) {
        if (event.getInstanceToLoad() != null) {
            final EventSource session = event.getSession();
            if (session.getPersistenceContextInternal().getEntry(event.getInstanceToLoad()) != null) {
                throw new PersistentObjectException("attempted to load into an instance that was already associated with the session: " + MessageHelper.infoString(persister, event.getEntityId(), event.getFactory()));
            }
            persister.setIdentifier(event.getInstanceToLoad(), event.getEntityId(), session);
        }
        final Object entity = this.doLoad(event, persister, keyToLoad, options);
        final boolean isOptionalInstance = event.getInstanceToLoad() != null;
        if (entity == null && (!options.isAllowNulls() || isOptionalInstance)) {
            event.getFactory().getEntityNotFoundDelegate().handleEntityNotFound(event.getEntityClassName(), event.getEntityId());
        }
        else if (isOptionalInstance && entity != event.getInstanceToLoad()) {
            throw new NonUniqueObjectException(event.getEntityId(), event.getEntityClassName());
        }
        return entity;
    }
    
    private Object proxyOrLoad(final LoadEvent event, final EntityPersister persister, final EntityKey keyToLoad, final LoadType options) {
        if (DefaultLoadEventListener.LOG.isTraceEnabled()) {
            DefaultLoadEventListener.LOG.tracev("Loading entity: {0}", MessageHelper.infoString(persister, event.getEntityId(), persister.getFactory()));
        }
        if (hasBytecodeProxy(persister, options)) {
            return this.loadWithBytecodeProxy(event, persister, keyToLoad, options);
        }
        if (persister.hasProxy()) {
            return this.loadWithRegularProxy(event, persister, keyToLoad, options);
        }
        return this.load(event, persister, keyToLoad, options);
    }
    
    private Object loadWithBytecodeProxy(final LoadEvent event, final EntityPersister persister, final EntityKey keyToLoad, final LoadType options) {
        final EventSource session = event.getSession();
        final PersistenceContext persistenceContext = session.getPersistenceContextInternal();
        final EntityHolder holder = persistenceContext.getEntityHolder(keyToLoad);
        final Object managed = (holder == null) ? null : holder.getEntity();
        if (managed != null) {
            return (options.isCheckDeleted() && wasDeleted(persistenceContext, managed)) ? null : managed;
        }
        if (persister.getRepresentationStrategy().getProxyFactory() != null) {
            return loadWithProxyFactory(event, persister, keyToLoad, holder);
        }
        if (persister.hasSubclasses()) {
            return this.load(event, persister, keyToLoad, options);
        }
        return createBatchLoadableEnhancedProxy(persister, keyToLoad, session);
    }
    
    private Object loadWithRegularProxy(final LoadEvent event, final EntityPersister persister, final EntityKey keyToLoad, final LoadType options) {
        final PersistenceContext persistenceContext = event.getSession().getPersistenceContextInternal();
        final EntityHolder holder = persistenceContext.getEntityHolder(keyToLoad);
        final Object proxy = (holder == null) ? null : holder.getProxy();
        if (proxy != null) {
            return this.narrowedProxy(event, persister, keyToLoad, options, proxy);
        }
        if (options.isAllowProxyCreation()) {
            return createProxyIfNecessary(event, persister, keyToLoad, options, holder);
        }
        return this.load(event, persister, keyToLoad, options);
    }
    
    private static boolean hasBytecodeProxy(final EntityPersister persister, final LoadType options) {
        return options.isAllowProxyCreation() && persister.getEntityPersister().getBytecodeEnhancementMetadata().isEnhancedForLazyLoading();
    }
    
    private static Object loadWithProxyFactory(final LoadEvent event, final EntityPersister persister, final EntityKey keyToLoad, final EntityHolder holder) {
        final EventSource session = event.getSession();
        final PersistenceContext persistenceContext = session.getPersistenceContextInternal();
        final Object proxy;
        if (holder != null && (proxy = holder.getProxy()) != null) {
            DefaultLoadEventListener.LOG.trace("Entity proxy found in session cache");
            if (DefaultLoadEventListener.LOG.isDebugEnabled() && HibernateProxy.extractLazyInitializer(proxy).isUnwrap()) {
                DefaultLoadEventListener.LOG.debug("Ignoring NO_PROXY to honor laziness");
            }
            return persistenceContext.narrowProxy(proxy, persister, keyToLoad, null);
        }
        if (persister.hasSubclasses()) {
            return proxyOrCached(event, persister, keyToLoad);
        }
        return createBatchLoadableEnhancedProxy(persister, keyToLoad, session);
    }
    
    private static PersistentAttributeInterceptable createBatchLoadableEnhancedProxy(final EntityPersister persister, final EntityKey keyToLoad, final EventSource session) {
        if (keyToLoad.isBatchLoadable(session.getLoadQueryInfluencers())) {
            session.getPersistenceContextInternal().getBatchFetchQueue().addBatchLoadableEntityKey(keyToLoad);
        }
        return persister.getBytecodeEnhancementMetadata().createEnhancedProxy(keyToLoad, true, session);
    }
    
    private static Object proxyOrCached(final LoadEvent event, final EntityPersister persister, final EntityKey keyToLoad) {
        final Object cachedEntity = CacheEntityLoaderHelper.INSTANCE.loadFromSecondLevelCache(event.getSession(), null, LockMode.NONE, persister, keyToLoad);
        if (cachedEntity != null) {
            return cachedEntity;
        }
        return createProxy(event, persister, keyToLoad);
    }
    
    private Object narrowedProxy(final LoadEvent event, final EntityPersister persister, final EntityKey keyToLoad, final LoadType options, final Object proxy) {
        if (DefaultLoadEventListener.LOG.isTraceEnabled()) {
            DefaultLoadEventListener.LOG.trace("Entity proxy found in session cache");
        }
        final LazyInitializer li = HibernateProxy.extractLazyInitializer(proxy);
        if (li.isUnwrap()) {
            return li.getImplementation();
        }
        final PersistenceContext persistenceContext = event.getSession().getPersistenceContextInternal();
        if (options.isAllowProxyCreation()) {
            return persistenceContext.narrowProxy(proxy, persister, keyToLoad, null);
        }
        final Object impl = this.proxyImplementation(event, persister, keyToLoad, options);
        return (impl == null) ? null : persistenceContext.narrowProxy(proxy, persister, keyToLoad, impl);
    }
    
    private Object proxyImplementation(final LoadEvent event, final EntityPersister persister, final EntityKey keyToLoad, final LoadType options) {
        final Object entity = this.load(event, persister, keyToLoad, options);
        if (entity != null) {
            return entity;
        }
        if (options != LoadEventListener.INTERNAL_LOAD_NULLABLE) {
            event.getFactory().getEntityNotFoundDelegate().handleEntityNotFound(persister.getEntityName(), keyToLoad.getIdentifier());
        }
        return null;
    }
    
    private static Object createProxyIfNecessary(final LoadEvent event, final EntityPersister persister, final EntityKey keyToLoad, final LoadType options, final EntityHolder holder) {
        final Object existing = (holder == null) ? null : holder.getEntity();
        if (existing != null) {
            if (DefaultLoadEventListener.LOG.isTraceEnabled()) {
                DefaultLoadEventListener.LOG.trace("Entity found in session cache");
            }
            return (options.isCheckDeleted() && wasDeleted(event.getSession().getPersistenceContextInternal(), existing)) ? null : existing;
        }
        if (DefaultLoadEventListener.LOG.isTraceEnabled()) {
            DefaultLoadEventListener.LOG.trace("Creating new proxy for entity");
        }
        return createProxy(event, persister, keyToLoad);
    }
    
    private static boolean wasDeleted(final PersistenceContext persistenceContext, final Object existing) {
        return persistenceContext.getEntry(existing).getStatus().isDeletedOrGone();
    }
    
    private static Object createProxy(final LoadEvent event, final EntityPersister persister, final EntityKey keyToLoad) {
        final EventSource session = event.getSession();
        final Object proxy = persister.createProxy(event.getEntityId(), session);
        final PersistenceContext persistenceContext = session.getPersistenceContextInternal();
        persistenceContext.getBatchFetchQueue().addBatchLoadableEntityKey(keyToLoad);
        persistenceContext.addProxy(keyToLoad, proxy);
        return proxy;
    }
    
    private Object lockAndLoad(final LoadEvent event, final EntityPersister persister, final EntityKey keyToLoad, final LoadType options) {
        final SessionImplementor source = event.getSession();
        final EntityDataAccess cache = persister.getCacheAccessStrategy();
        final boolean canWriteToCache = persister.canWriteToCache();
        Object ck;
        SoftLock lock;
        if (canWriteToCache) {
            ck = cache.generateCacheKey(event.getEntityId(), persister, event.getFactory(), source.getTenantIdentifier());
            lock = cache.lockItem(source, ck, null);
        }
        else {
            lock = null;
            ck = null;
        }
        Object entity;
        try {
            entity = this.load(event, persister, keyToLoad, options);
        }
        finally {
            if (canWriteToCache) {
                cache.unlockItem(source, ck, lock);
            }
        }
        return source.getPersistenceContextInternal().proxyFor(persister, keyToLoad, entity);
    }
    
    private Object doLoad(final LoadEvent event, final EntityPersister persister, final EntityKey keyToLoad, final LoadType options) {
        final EventSource session = event.getSession();
        if (DefaultLoadEventListener.LOG.isTraceEnabled()) {
            DefaultLoadEventListener.LOG.tracev("Attempting to resolve: {0}", MessageHelper.infoString(persister, event.getEntityId(), event.getFactory()));
        }
        if (session.getPersistenceContextInternal().containsDeletedUnloadedEntityKey(keyToLoad)) {
            return null;
        }
        final CacheEntityLoaderHelper.PersistenceContextEntry persistenceContextEntry = CacheEntityLoaderHelper.INSTANCE.loadFromSessionCache(event, keyToLoad, options);
        final Object entity = persistenceContextEntry.getEntity();
        if (entity == null) {
            return this.load(event, persister, keyToLoad);
        }
        if (persistenceContextEntry.isManaged()) {
            initializeIfNecessary(entity);
            return entity;
        }
        return null;
    }
    
    private static void initializeIfNecessary(final Object entity) {
        if (ManagedTypeHelper.isPersistentAttributeInterceptable(entity)) {
            final PersistentAttributeInterceptable interceptable = ManagedTypeHelper.asPersistentAttributeInterceptable(entity);
            final PersistentAttributeInterceptor interceptor = interceptable.$$_hibernate_getInterceptor();
            if (interceptor instanceof EnhancementAsProxyLazinessInterceptor) {
                ((EnhancementAsProxyLazinessInterceptor)interceptor).forceInitialize(entity, null);
            }
        }
    }
    
    private Object load(final LoadEvent event, final EntityPersister persister, final EntityKey keyToLoad) {
        final Object entity = this.loadFromCacheOrDatasource(event, persister, keyToLoad);
        if (entity != null && persister.hasNaturalIdentifier()) {
            event.getSession().getPersistenceContextInternal().getNaturalIdResolutions().cacheResolutionFromLoad(event.getEntityId(), persister.getNaturalIdMapping().extractNaturalIdFromEntity(entity), persister);
        }
        return entity;
    }
    
    private Object loadFromCacheOrDatasource(final LoadEvent event, final EntityPersister persister, final EntityKey keyToLoad) {
        final Object entity = CacheEntityLoaderHelper.INSTANCE.loadFromSecondLevelCache(event, persister, keyToLoad);
        if (entity != null) {
            if (DefaultLoadEventListener.LOG.isTraceEnabled()) {
                DefaultLoadEventListener.LOG.tracev("Resolved object in second-level cache: {0}", MessageHelper.infoString(persister, event.getEntityId(), event.getFactory()));
            }
            return entity;
        }
        if (DefaultLoadEventListener.LOG.isTraceEnabled()) {
            DefaultLoadEventListener.LOG.tracev("Object not resolved in any cache: {0}", MessageHelper.infoString(persister, event.getEntityId(), event.getFactory()));
        }
        return this.loadFromDatasource(event, persister);
    }
    
    protected Object loadFromDatasource(final LoadEvent event, final EntityPersister persister) {
        Object entity = persister.load(event.getEntityId(), event.getInstanceToLoad(), event.getLockOptions(), event.getSession(), event.getReadOnly());
        final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(entity);
        if (lazyInitializer != null) {
            entity = lazyInitializer.getImplementation();
        }
        final StatisticsImplementor statistics = event.getFactory().getStatistics();
        if (event.isAssociationFetch() && statistics.isStatisticsEnabled()) {
            statistics.fetchEntity(event.getEntityClassName());
        }
        return entity;
    }
    
    static {
        LOG = CoreLogging.messageLogger(DefaultLoadEventListener.class);
    }
}

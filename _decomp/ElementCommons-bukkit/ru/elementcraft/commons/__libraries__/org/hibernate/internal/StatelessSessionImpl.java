// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.spi.JtaPlatform;
import ru.elementcraft.commons.__libraries__.jakarta.transaction.SystemException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.internal.jta.JtaStatusHelper;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.FlushMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.CacheMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistentAttributeInterceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistentAttributeInterceptable;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.LazyInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.interceptor.EnhancementAsProxyLazinessInterceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.ManagedTypeHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.spi.BytecodeEnhancementMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.tuple.entity.EntityMetamodel;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityHolder;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.HibernateProxy;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CollectionEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.internal.DefaultInitializeCollectionEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionException;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.EntityDataAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.UnresolvableObjectException;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.CascadingFetchProfile;
import ru.elementcraft.commons.__libraries__.org.hibernate.pretty.MessageHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EffectiveEntityGraph;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.RootGraphImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.GraphSemantic;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EntityGraph;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.CollectionSemantics;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PostDeleteEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PostDeleteEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PostUpsertEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PostUpsertEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PostUpdateEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PostUpdateEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PostInsertEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PostInsertEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PreDeleteEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PreDeleteEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PreUpsertEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PreUpsertEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PreUpdateEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PreUpdateEvent;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PreInsertEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PreInsertEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.TransientObjectException;
import ru.elementcraft.commons.__libraries__.org.hibernate.stat.spi.StatisticsImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.Generator;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.NullnessUtil;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.values.GeneratedValues;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.EventType;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.BeforeExecutionGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.Versioning;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.StatefulPersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.LoadQueryInfluencers;
import ru.elementcraft.commons.__libraries__.org.hibernate.StatelessSession;

public class StatelessSessionImpl extends AbstractSharedSessionContract implements StatelessSession
{
    private static final CoreMessageLogger LOG;
    private final LoadQueryInfluencers influencers;
    private final PersistenceContext temporaryPersistenceContext;
    private final boolean connectionProvided;
    
    public StatelessSessionImpl(final SessionFactoryImpl factory, final SessionCreationOptions options) {
        super(factory, options);
        this.connectionProvided = (options.getConnection() != null);
        this.temporaryPersistenceContext = new StatefulPersistenceContext(this);
        this.setUpMultitenancy(factory, this.influencers = new LoadQueryInfluencers(this.getFactory()));
    }
    
    @Override
    public boolean shouldAutoJoinTransaction() {
        return true;
    }
    
    @Override
    public Object insert(final Object entity) {
        return this.insert(null, entity);
    }
    
    @Override
    public Object insert(final String entityName, final Object entity) {
        this.checkOpen();
        final EntityPersister persister = this.getEntityPersister(entityName, entity);
        final Object[] state = persister.getValues(entity);
        if (persister.isVersioned() && Versioning.seedVersion(entity, state, persister, this)) {
            persister.setValues(entity, state);
        }
        final Generator generator = persister.getGenerator();
        Object id;
        if (!generator.generatedOnExecution(entity, this)) {
            id = ((BeforeExecutionGenerator)generator).generate(this, entity, null, EventType.INSERT);
            if (this.firePreInsert(entity, id, state, persister)) {
                return id;
            }
            this.getInterceptor().onInsert(entity, id, state, persister.getPropertyNames(), persister.getPropertyTypes());
            persister.getInsertCoordinator().insert(entity, id, state, this);
        }
        else {
            if (this.firePreInsert(entity, null, state, persister)) {
                return null;
            }
            this.getInterceptor().onInsert(entity, null, state, persister.getPropertyNames(), persister.getPropertyTypes());
            final GeneratedValues generatedValues = persister.getInsertCoordinator().insert(entity, state, this);
            id = NullnessUtil.castNonNull(generatedValues).getGeneratedValue(persister.getIdentifierMapping());
        }
        persister.setIdentifier(entity, id, this);
        this.forEachOwnedCollection(entity, id, persister, (descriptor, collection) -> {
            descriptor.recreate(collection, id, this);
            final StatisticsImplementor statistics2 = this.getFactory().getStatistics();
            if (statistics2.isStatisticsEnabled()) {
                statistics2.recreateCollection(descriptor.getRole());
            }
            return;
        });
        this.firePostInsert(entity, id, state, persister);
        final StatisticsImplementor statistics = this.getFactory().getStatistics();
        if (statistics.isStatisticsEnabled()) {
            statistics.insertEntity(persister.getEntityName());
        }
        return id;
    }
    
    @Override
    public void delete(final Object entity) {
        this.delete(null, entity);
    }
    
    @Override
    public void delete(final String entityName, final Object entity) {
        this.checkOpen();
        final EntityPersister persister = this.getEntityPersister(entityName, entity);
        final Object id = persister.getIdentifier(entity, this);
        final Object version = persister.getVersion(entity);
        if (!this.firePreDelete(entity, id, persister)) {
            this.getInterceptor().onDelete(entity, id, persister.getPropertyNames(), persister.getPropertyTypes());
            this.forEachOwnedCollection(entity, id, persister, (descriptor, collection) -> {
                descriptor.remove(id, this);
                final StatisticsImplementor statistics2 = this.getFactory().getStatistics();
                if (statistics2.isStatisticsEnabled()) {
                    statistics2.removeCollection(descriptor.getRole());
                }
                return;
            });
            persister.getDeleteCoordinator().delete(entity, id, version, this);
            this.firePostDelete(entity, id, persister);
            final StatisticsImplementor statistics = this.getFactory().getStatistics();
            if (statistics.isStatisticsEnabled()) {
                statistics.deleteEntity(persister.getEntityName());
            }
        }
    }
    
    @Override
    public void update(final Object entity) {
        this.update(null, entity);
    }
    
    @Override
    public void upsert(final Object entity) {
        this.upsert(null, entity);
    }
    
    @Override
    public void update(final String entityName, final Object entity) {
        this.checkOpen();
        final EntityPersister persister = this.getEntityPersister(entityName, entity);
        final Object id = persister.getIdentifier(entity, this);
        final Object[] state = persister.getValues(entity);
        Object oldVersion;
        if (persister.isVersioned()) {
            oldVersion = persister.getVersion(entity);
            final Object newVersion = Versioning.incrementVersion(entity, oldVersion, persister, this);
            Versioning.setVersion(state, newVersion, persister);
            persister.setValues(entity, state);
        }
        else {
            oldVersion = null;
        }
        if (!this.firePreUpdate(entity, id, state, persister)) {
            this.getInterceptor().onUpdate(entity, id, state, persister.getPropertyNames(), persister.getPropertyTypes());
            persister.getUpdateCoordinator().update(entity, id, null, state, oldVersion, null, null, false, this);
            this.forEachOwnedCollection(entity, id, persister, (descriptor, collection) -> {
                descriptor.remove(id, this);
                descriptor.recreate(collection, id, this);
                final StatisticsImplementor statistics2 = this.getFactory().getStatistics();
                if (statistics2.isStatisticsEnabled()) {
                    statistics2.updateCollection(descriptor.getRole());
                }
                return;
            });
            this.firePostUpdate(entity, id, state, persister);
            final StatisticsImplementor statistics = this.getFactory().getStatistics();
            if (statistics.isStatisticsEnabled()) {
                statistics.updateEntity(persister.getEntityName());
            }
        }
    }
    
    @Override
    public void upsert(final String entityName, final Object entity) {
        this.checkOpen();
        final EntityPersister persister = this.getEntityPersister(entityName, entity);
        final Object id = this.idToUpsert(entity, persister);
        final Object[] state = persister.getValues(entity);
        if (!this.firePreUpsert(entity, id, state, persister)) {
            this.getInterceptor().onUpsert(entity, id, state, persister.getPropertyNames(), persister.getPropertyTypes());
            final Object oldVersion = this.versionToUpsert(entity, persister, state);
            persister.getMergeCoordinator().update(entity, id, null, state, oldVersion, null, null, false, this);
            this.forEachOwnedCollection(entity, id, persister, (descriptor, collection) -> {
                descriptor.remove(id, this);
                descriptor.recreate(collection, id, this);
                final StatisticsImplementor statistics = this.getFactory().getStatistics();
                if (statistics.isStatisticsEnabled()) {
                    statistics.updateCollection(descriptor.getRole());
                }
                return;
            });
            this.firePostUpsert(entity, id, state, persister);
        }
    }
    
    private Object versionToUpsert(final Object entity, final EntityPersister persister, final Object[] state) {
        if (!persister.isVersioned()) {
            return null;
        }
        final Object oldVersion = persister.getVersion(entity);
        final Boolean knownTransient = persister.getVersionMapping().getUnsavedStrategy().isUnsaved(oldVersion);
        if (knownTransient != null && knownTransient) {
            if (Versioning.seedVersion(entity, state, persister, this)) {
                persister.setValues(entity, state);
            }
            return state[persister.getVersionProperty()];
        }
        final Object newVersion = Versioning.incrementVersion(entity, oldVersion, persister, this);
        Versioning.setVersion(state, newVersion, persister);
        persister.setValues(entity, state);
        return oldVersion;
    }
    
    private Object idToUpsert(final Object entity, final EntityPersister persister) {
        final Object id = persister.getIdentifier(entity, this);
        final Boolean unsaved = persister.getIdentifierMapping().getUnsavedStrategy().isUnsaved(id);
        if (unsaved != null && unsaved) {
            throw new TransientObjectException("Object passed to upsert() has an unsaved identifier value: " + persister.getEntityName());
        }
        return id;
    }
    
    private boolean firePreInsert(final Object entity, final Object id, final Object[] state, final EntityPersister persister) {
        if (this.fastSessionServices.eventListenerGroup_PRE_INSERT.isEmpty()) {
            return false;
        }
        boolean veto = false;
        final PreInsertEvent event = new PreInsertEvent(entity, id, state, persister, null);
        for (final PreInsertEventListener listener : this.fastSessionServices.eventListenerGroup_PRE_INSERT.listeners()) {
            veto |= listener.onPreInsert(event);
        }
        return veto;
    }
    
    private boolean firePreUpdate(final Object entity, final Object id, final Object[] state, final EntityPersister persister) {
        if (this.fastSessionServices.eventListenerGroup_PRE_UPDATE.isEmpty()) {
            return false;
        }
        boolean veto = false;
        final PreUpdateEvent event = new PreUpdateEvent(entity, id, state, null, persister, null);
        for (final PreUpdateEventListener listener : this.fastSessionServices.eventListenerGroup_PRE_UPDATE.listeners()) {
            veto |= listener.onPreUpdate(event);
        }
        return veto;
    }
    
    private boolean firePreUpsert(final Object entity, final Object id, final Object[] state, final EntityPersister persister) {
        if (this.fastSessionServices.eventListenerGroup_PRE_UPSERT.isEmpty()) {
            return false;
        }
        boolean veto = false;
        final PreUpsertEvent event = new PreUpsertEvent(entity, id, state, persister, null);
        for (final PreUpsertEventListener listener : this.fastSessionServices.eventListenerGroup_PRE_UPSERT.listeners()) {
            veto |= listener.onPreUpsert(event);
        }
        return veto;
    }
    
    private boolean firePreDelete(final Object entity, final Object id, final EntityPersister persister) {
        if (this.fastSessionServices.eventListenerGroup_PRE_DELETE.isEmpty()) {
            return false;
        }
        boolean veto = false;
        final PreDeleteEvent event = new PreDeleteEvent(entity, id, null, persister, null);
        for (final PreDeleteEventListener listener : this.fastSessionServices.eventListenerGroup_PRE_DELETE.listeners()) {
            veto |= listener.onPreDelete(event);
        }
        return veto;
    }
    
    private void firePostInsert(final Object entity, final Object id, final Object[] state, final EntityPersister persister) {
        if (!this.fastSessionServices.eventListenerGroup_POST_INSERT.isEmpty()) {
            final PostInsertEvent event = new PostInsertEvent(entity, id, state, persister, null);
            for (final PostInsertEventListener listener : this.fastSessionServices.eventListenerGroup_POST_INSERT.listeners()) {
                listener.onPostInsert(event);
            }
        }
    }
    
    private void firePostUpdate(final Object entity, final Object id, final Object[] state, final EntityPersister persister) {
        if (!this.fastSessionServices.eventListenerGroup_POST_UPDATE.isEmpty()) {
            final PostUpdateEvent event = new PostUpdateEvent(entity, id, state, null, null, persister, null);
            for (final PostUpdateEventListener listener : this.fastSessionServices.eventListenerGroup_POST_UPDATE.listeners()) {
                listener.onPostUpdate(event);
            }
        }
    }
    
    private void firePostUpsert(final Object entity, final Object id, final Object[] state, final EntityPersister persister) {
        if (!this.fastSessionServices.eventListenerGroup_POST_UPSERT.isEmpty()) {
            final PostUpsertEvent event = new PostUpsertEvent(entity, id, state, null, persister, null);
            for (final PostUpsertEventListener listener : this.fastSessionServices.eventListenerGroup_POST_UPSERT.listeners()) {
                listener.onPostUpsert(event);
            }
        }
    }
    
    private void firePostDelete(final Object entity, final Object id, final EntityPersister persister) {
        if (!this.fastSessionServices.eventListenerGroup_POST_DELETE.isEmpty()) {
            final PostDeleteEvent event = new PostDeleteEvent(entity, id, null, persister, null);
            for (final PostDeleteEventListener listener : this.fastSessionServices.eventListenerGroup_POST_DELETE.listeners()) {
                listener.onPostDelete(event);
            }
        }
    }
    
    private void forEachOwnedCollection(final Object entity, final Object key, final EntityPersister persister, final BiConsumer<CollectionPersister, PersistentCollection<?>> action) {
        persister.visitAttributeMappings(att -> {
            if (att.isPluralAttributeMapping()) {
                final PluralAttributeMapping pluralAttributeMapping = att.asPluralAttributeMapping();
                final CollectionPersister descriptor = pluralAttributeMapping.getCollectionDescriptor();
                if (!descriptor.isInverse()) {
                    final Object collection = att.getPropertyAccess().getGetter().get(entity);
                    PersistentCollection<?> persistentCollection;
                    if (collection instanceof PersistentCollection) {
                        persistentCollection = (PersistentCollection)collection;
                        if (!persistentCollection.wasInitialized()) {
                            return;
                        }
                    }
                    else {
                        persistentCollection = ((collection == null) ? this.instantiateEmpty(key, descriptor) : this.wrap(descriptor, collection));
                    }
                    action.accept(descriptor, persistentCollection);
                }
            }
        });
    }
    
    private PersistentCollection<?> instantiateEmpty(final Object key, final CollectionPersister descriptor) {
        return descriptor.getCollectionSemantics().instantiateWrapper(key, descriptor, this);
    }
    
    private PersistentCollection<?> wrap(final CollectionPersister descriptor, final Object collection) {
        final CollectionSemantics collectionSemantics = descriptor.getCollectionSemantics();
        return collectionSemantics.wrap(collection, descriptor, this);
    }
    
    @Override
    public <T> T get(final Class<T> entityClass, final Object id) {
        return (T)this.get(entityClass.getName(), id);
    }
    
    @Override
    public <T> T get(final Class<T> entityClass, final Object id, final LockMode lockMode) {
        return (T)this.get(entityClass.getName(), id, lockMode);
    }
    
    @Override
    public Object get(final String entityName, final Object id) {
        return this.get(entityName, id, LockMode.NONE);
    }
    
    @Override
    public Object get(final String entityName, final Object id, final LockMode lockMode) {
        this.checkOpen();
        final Object result = this.getEntityPersister(entityName).load(id, null, this.getNullSafeLockMode(lockMode), this);
        if (this.temporaryPersistenceContext.isLoadFinished()) {
            this.temporaryPersistenceContext.clear();
        }
        return result;
    }
    
    @Override
    public <T> T get(final EntityGraph<T> graph, final GraphSemantic graphSemantic, final Object id) {
        return this.get(graph, graphSemantic, id, LockMode.NONE);
    }
    
    @Override
    public <T> T get(final EntityGraph<T> graph, final GraphSemantic graphSemantic, final Object id, final LockMode lockMode) {
        final RootGraphImplementor<T> rootGraph = (RootGraphImplementor)graph;
        this.checkOpen();
        final EffectiveEntityGraph effectiveEntityGraph = this.getLoadQueryInfluencers().getEffectiveEntityGraph();
        effectiveEntityGraph.applyGraph(rootGraph, graphSemantic);
        try {
            return (T)this.get(rootGraph.getGraphedType().getTypeName(), id, lockMode);
        }
        finally {
            effectiveEntityGraph.clear();
        }
    }
    
    private EntityPersister getEntityPersister(final String entityName) {
        return this.getFactory().getMappingMetamodel().getEntityDescriptor(entityName);
    }
    
    @Override
    public void refresh(final Object entity) {
        this.refresh(this.bestGuessEntityName(entity), entity, LockMode.NONE);
    }
    
    @Override
    public void refresh(final String entityName, final Object entity) {
        this.refresh(entityName, entity, LockMode.NONE);
    }
    
    @Override
    public void refresh(final Object entity, final LockMode lockMode) {
        this.refresh(this.bestGuessEntityName(entity), entity, lockMode);
    }
    
    @Override
    public void refresh(final String entityName, final Object entity, final LockMode lockMode) {
        this.checkOpen();
        final EntityPersister persister = this.getEntityPersister(entityName, entity);
        final Object id = persister.getIdentifier(entity, this);
        if (StatelessSessionImpl.LOG.isTraceEnabled()) {
            StatelessSessionImpl.LOG.tracev("Refreshing transient {0}", MessageHelper.infoString(persister, id, this.getFactory()));
        }
        if (persister.canWriteToCache()) {
            final EntityDataAccess cacheAccess = persister.getCacheAccessStrategy();
            if (cacheAccess != null) {
                final Object ck = cacheAccess.generateCacheKey(id, persister, this.getFactory(), this.getTenantIdentifier());
                cacheAccess.evict(ck);
            }
        }
        final Object result = this.getLoadQueryInfluencers().fromInternalFetchProfile(CascadingFetchProfile.REFRESH, () -> persister.load(id, entity, this.getNullSafeLockMode(lockMode), this));
        UnresolvableObjectException.throwIfNull(result, id, persister.getEntityName());
        if (this.temporaryPersistenceContext.isLoadFinished()) {
            this.temporaryPersistenceContext.clear();
        }
    }
    
    @Override
    public Object immediateLoad(final String entityName, final Object id) throws HibernateException {
        if (this.getPersistenceContextInternal().isLoadFinished()) {
            throw new SessionException("proxies cannot be fetched by a stateless session");
        }
        return this.get(entityName, id);
    }
    
    @Override
    public void initializeCollection(final PersistentCollection<?> collection, final boolean writing) throws HibernateException {
        this.checkOpen();
        final PersistenceContext persistenceContext = this.getPersistenceContextInternal();
        final CollectionEntry ce = persistenceContext.getCollectionEntry(collection);
        if (ce == null) {
            throw new HibernateException("no entry for collection");
        }
        if (!collection.wasInitialized()) {
            final CollectionPersister loadedPersister = ce.getLoadedPersister();
            final Object loadedKey = ce.getLoadedKey();
            if (StatelessSessionImpl.LOG.isTraceEnabled()) {
                StatelessSessionImpl.LOG.tracev("Initializing collection {0}", MessageHelper.collectionInfoString(loadedPersister, collection, loadedKey, this));
            }
            loadedPersister.initialize(loadedKey, this);
            DefaultInitializeCollectionEventListener.handlePotentiallyEmptyCollection(collection, persistenceContext, loadedKey, loadedPersister);
            if (StatelessSessionImpl.LOG.isTraceEnabled()) {
                StatelessSessionImpl.LOG.trace("Collection initialized");
            }
            final StatisticsImplementor statistics = this.getFactory().getStatistics();
            if (statistics.isStatisticsEnabled()) {
                statistics.fetchCollection(loadedPersister.getRole());
            }
        }
    }
    
    @Override
    public Object instantiate(final String entityName, final Object id) throws HibernateException {
        return this.instantiate(this.getEntityPersister(entityName), id);
    }
    
    @Override
    public Object instantiate(final EntityPersister persister, final Object id) throws HibernateException {
        this.checkOpen();
        return persister.instantiate(id, this);
    }
    
    @Override
    public Object internalLoad(final String entityName, final Object id, final boolean eager, final boolean nullable) throws HibernateException {
        this.checkOpen();
        final EntityPersister persister = this.getEntityPersister(entityName);
        final EntityKey entityKey = this.generateEntityKey(id, persister);
        final PersistenceContext persistenceContext = this.getPersistenceContext();
        final EntityHolder holder = persistenceContext.getEntityHolder(entityKey);
        if (holder != null && holder.getEntity() != null) {
            return holder.getEntity();
        }
        if (!eager) {
            final EntityMetamodel entityMetamodel = persister.getEntityMetamodel();
            final BytecodeEnhancementMetadata enhancementMetadata = entityMetamodel.getBytecodeEnhancementMetadata();
            if (enhancementMetadata.isEnhancedForLazyLoading()) {
                if (persister.getRepresentationStrategy().getProxyFactory() != null) {
                    final Object proxy = (holder == null) ? null : holder.getProxy();
                    if (proxy != null) {
                        if (StatelessSessionImpl.LOG.isTraceEnabled()) {
                            StatelessSessionImpl.LOG.trace("Entity proxy found in session cache");
                        }
                        if (StatelessSessionImpl.LOG.isDebugEnabled() && HibernateProxy.extractLazyInitializer(proxy).isUnwrap()) {
                            StatelessSessionImpl.LOG.debug("Ignoring NO_PROXY to honor laziness");
                        }
                        return persistenceContext.narrowProxy(proxy, persister, entityKey, null);
                    }
                    if (entityMetamodel.hasSubclasses()) {
                        StatelessSessionImpl.LOG.debug("Creating a HibernateProxy for to-one association with subclasses to honor laziness");
                        return this.createProxy(entityKey);
                    }
                    return enhancementMetadata.createEnhancedProxy(entityKey, false, this);
                }
                else if (!entityMetamodel.hasSubclasses()) {
                    return enhancementMetadata.createEnhancedProxy(entityKey, false, this);
                }
            }
            else if (persister.hasProxy()) {
                final Object existingProxy = (holder == null) ? null : holder.getProxy();
                if (existingProxy != null) {
                    return persistenceContext.narrowProxy(existingProxy, persister, entityKey, null);
                }
                return this.createProxy(entityKey);
            }
        }
        persistenceContext.beforeLoad();
        try {
            return this.get(entityName, id);
        }
        finally {
            persistenceContext.afterLoad();
        }
    }
    
    private Object createProxy(final EntityKey entityKey) {
        final Object proxy = entityKey.getPersister().createProxy(entityKey.getIdentifier(), this);
        this.getPersistenceContext().addProxy(entityKey, proxy);
        return proxy;
    }
    
    @Override
    public void fetch(final Object association) {
        this.checkOpen();
        final PersistenceContext persistenceContext = this.getPersistenceContext();
        final LazyInitializer initializer = HibernateProxy.extractLazyInitializer(association);
        if (initializer != null) {
            if (initializer.isUninitialized()) {
                final String entityName = initializer.getEntityName();
                final Object id = initializer.getIdentifier();
                initializer.setSession(this);
                persistenceContext.beforeLoad();
                try {
                    final Object entity = initializer.getImplementation();
                    if (entity == null) {
                        this.getFactory().getEntityNotFoundDelegate().handleEntityNotFound(entityName, id);
                    }
                    initializer.setImplementation(entity);
                }
                finally {
                    initializer.unsetSession();
                    persistenceContext.afterLoad();
                    if (persistenceContext.isLoadFinished()) {
                        persistenceContext.clear();
                    }
                }
            }
        }
        else if (ManagedTypeHelper.isPersistentAttributeInterceptable(association)) {
            final PersistentAttributeInterceptable interceptable = ManagedTypeHelper.asPersistentAttributeInterceptable(association);
            final PersistentAttributeInterceptor interceptor = interceptable.$$_hibernate_getInterceptor();
            if (interceptor instanceof EnhancementAsProxyLazinessInterceptor) {
                final EnhancementAsProxyLazinessInterceptor proxyInterceptor = (EnhancementAsProxyLazinessInterceptor)interceptor;
                proxyInterceptor.setSession(this);
                try {
                    proxyInterceptor.forceInitialize(association, null);
                }
                finally {
                    proxyInterceptor.unsetSession();
                    if (persistenceContext.isLoadFinished()) {
                        persistenceContext.clear();
                    }
                }
            }
        }
        else if (association instanceof PersistentCollection) {
            final PersistentCollection<?> persistentCollection = (PersistentCollection<?>)association;
            if (!persistentCollection.wasInitialized()) {
                final CollectionPersister collectionDescriptor = this.getFactory().getMappingMetamodel().getCollectionDescriptor(persistentCollection.getRole());
                final Object key = persistentCollection.getKey();
                persistenceContext.addUninitializedCollection(collectionDescriptor, persistentCollection, key);
                persistentCollection.setCurrentSession(this);
                try {
                    collectionDescriptor.initialize(key, this);
                    DefaultInitializeCollectionEventListener.handlePotentiallyEmptyCollection(persistentCollection, this.getPersistenceContextInternal(), key, collectionDescriptor);
                    final StatisticsImplementor statistics = this.getFactory().getStatistics();
                    if (statistics.isStatisticsEnabled()) {
                        statistics.fetchCollection(collectionDescriptor.getRole());
                    }
                }
                finally {
                    persistentCollection.unsetSession(this);
                    if (persistenceContext.isLoadFinished()) {
                        persistenceContext.clear();
                    }
                }
            }
        }
    }
    
    @Override
    public Object getIdentifier(final Object entity) throws HibernateException {
        this.checkOpen();
        return this.getFactory().getPersistenceUnitUtil().getIdentifier(entity);
    }
    
    @Override
    public boolean isAutoCloseSessionEnabled() {
        return this.getFactory().getSessionFactoryOptions().isAutoCloseSessionEnabled();
    }
    
    @Override
    public boolean shouldAutoClose() {
        return this.isAutoCloseSessionEnabled() && !this.isClosed();
    }
    
    private boolean isFlushModeNever() {
        return false;
    }
    
    private void managedClose() {
        if (this.isClosed()) {
            throw new SessionException("Session was already closed");
        }
        this.close();
    }
    
    private void managedFlush() {
        this.checkOpen();
        this.getJdbcCoordinator().executeBatch();
    }
    
    @Override
    public String bestGuessEntityName(Object object) {
        final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(object);
        if (lazyInitializer != null) {
            object = lazyInitializer.getImplementation();
        }
        return this.guessEntityName(object);
    }
    
    @Override
    public CacheMode getCacheMode() {
        return CacheMode.IGNORE;
    }
    
    @Override
    public void setCacheMode(final CacheMode cm) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void setHibernateFlushMode(final FlushMode flushMode) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public Object getContextEntityIdentifier(final Object object) {
        this.checkOpen();
        return null;
    }
    
    @Override
    public String guessEntityName(final Object entity) throws HibernateException {
        this.checkOpen();
        return entity.getClass().getName();
    }
    
    @Override
    public EntityPersister getEntityPersister(final String entityName, final Object object) throws HibernateException {
        this.checkOpen();
        return (entityName == null) ? this.getEntityPersister(this.guessEntityName(object)) : this.getEntityPersister(entityName).getSubclassEntityPersister(object, this.getFactory());
    }
    
    @Override
    public Object getEntityUsingInterceptor(final EntityKey key) throws HibernateException {
        this.checkOpen();
        final PersistenceContext persistenceContext = this.getPersistenceContext();
        final Object result = persistenceContext.getEntity(key);
        if (result != null) {
            return result;
        }
        final Object newObject = this.getInterceptor().getEntity(key.getEntityName(), key.getIdentifier());
        if (newObject != null) {
            persistenceContext.addEntity(key, newObject);
            return newObject;
        }
        return null;
    }
    
    @Override
    public PersistenceContext getPersistenceContext() {
        return this.temporaryPersistenceContext;
    }
    
    @Override
    public void setAutoClear(final boolean enabled) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    protected Object load(final String entityName, final Object identifier) {
        return null;
    }
    
    @Override
    public boolean isDefaultReadOnly() {
        return false;
    }
    
    public void setDefaultReadOnly(final boolean readOnly) throws HibernateException {
        if (readOnly) {
            throw new UnsupportedOperationException();
        }
    }
    
    @Override
    public void afterOperation(final boolean success) {
        this.temporaryPersistenceContext.clear();
        if (!this.isTransactionInProgress()) {
            this.getJdbcCoordinator().afterTransaction();
        }
    }
    
    @Override
    public void afterScrollOperation() {
        this.temporaryPersistenceContext.clear();
    }
    
    @Override
    public void flush() {
    }
    
    @Override
    public LoadQueryInfluencers getLoadQueryInfluencers() {
        return this.influencers;
    }
    
    @Override
    public PersistenceContext getPersistenceContextInternal() {
        return this.temporaryPersistenceContext;
    }
    
    @Override
    public boolean autoFlushIfRequired(final Set<String> querySpaces) throws HibernateException {
        return false;
    }
    
    @Override
    public void afterTransactionBegin() {
        this.afterTransactionBeginEvents();
    }
    
    @Override
    public void beforeTransactionCompletion() {
        this.flushBeforeTransactionCompletion();
        this.beforeTransactionCompletionEvents();
    }
    
    @Override
    public void afterTransactionCompletion(final boolean successful, final boolean delayed) {
        this.afterTransactionCompletionEvents(successful);
        if (this.shouldAutoClose() && !this.isClosed()) {
            this.managedClose();
        }
    }
    
    @Override
    public boolean isTransactionInProgress() {
        return this.connectionProvided || super.isTransactionInProgress();
    }
    
    @Override
    public void flushBeforeTransactionCompletion() {
        boolean flush;
        try {
            flush = (!this.isClosed() && !this.isFlushModeNever() && !JtaStatusHelper.isRollback(this.getJtaPlatform().getCurrentStatus()));
        }
        catch (final SystemException se) {
            throw new HibernateException("could not determine transaction status in beforeCompletion()", se);
        }
        if (flush) {
            this.managedFlush();
        }
    }
    
    private JtaPlatform getJtaPlatform() {
        return this.getFactory().getServiceRegistry().requireService(JtaPlatform.class);
    }
    
    private LockMode getNullSafeLockMode(final LockMode lockMode) {
        return (lockMode == null) ? LockMode.NONE : lockMode;
    }
    
    @Override
    public StatelessSession asStatelessSession() {
        return this;
    }
    
    @Override
    public boolean isStatelessSession() {
        return true;
    }
    
    static {
        LOG = CoreLogging.messageLogger(StatelessSessionImpl.class);
    }
}

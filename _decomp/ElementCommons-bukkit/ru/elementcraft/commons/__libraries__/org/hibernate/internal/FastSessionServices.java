// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PostLoadEvent;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.PessimisticLockScope;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.internal.util.LockOptionsHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.internal.util.ConfigurationHelper;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.SessionFactoryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.internal.EmptyEventManager;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.internal.util.CacheModeHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventType;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.service.spi.EventListenerRegistry;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventManager;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMappingProducerProvider;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.spi.MutationExecutorService;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.format.FormatMapper;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.CacheRetrieveMode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.CacheStoreMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.ParameterMarkerStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.batch.spi.BatchBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EntityCopyObserverFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.FlushMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.CacheMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcServices;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.TransactionCoordinatorBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.spi.MultiTenantConnectionProvider;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.spi.ConnectionProvider;
import ru.elementcraft.commons.__libraries__.org.hibernate.TimeZoneStorageStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.SaveOrUpdateEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.ResolveNaturalIdEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.ReplicateEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.RefreshEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PreUpsertEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PreUpdateEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PreLoadEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PreInsertEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PreDeleteEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PreCollectionUpdateEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PreCollectionRemoveEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PreCollectionRecreateEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PostUpsertEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PostUpdateEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PostLoadEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PostInsertEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PostDeleteEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PostCollectionUpdateEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PostCollectionRemoveEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PostCollectionRecreateEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PersistEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.MergeEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.LockEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.LoadEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.InitializeCollectionEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.FlushEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.FlushEntityEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EvictEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.DirtyCheckEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.DeleteEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.ClearEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.AutoFlushEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.service.spi.EventListenerGroup;
import java.util.Map;

public final class FastSessionServices
{
    final Map<String, Object> defaultSessionProperties;
    public final EventListenerGroup<AutoFlushEventListener> eventListenerGroup_AUTO_FLUSH;
    public final EventListenerGroup<ClearEventListener> eventListenerGroup_CLEAR;
    public final EventListenerGroup<DeleteEventListener> eventListenerGroup_DELETE;
    public final EventListenerGroup<DirtyCheckEventListener> eventListenerGroup_DIRTY_CHECK;
    public final EventListenerGroup<EvictEventListener> eventListenerGroup_EVICT;
    public final EventListenerGroup<FlushEntityEventListener> eventListenerGroup_FLUSH_ENTITY;
    public final EventListenerGroup<FlushEventListener> eventListenerGroup_FLUSH;
    public final EventListenerGroup<InitializeCollectionEventListener> eventListenerGroup_INIT_COLLECTION;
    public final EventListenerGroup<LoadEventListener> eventListenerGroup_LOAD;
    public final EventListenerGroup<LockEventListener> eventListenerGroup_LOCK;
    public final EventListenerGroup<MergeEventListener> eventListenerGroup_MERGE;
    public final EventListenerGroup<PersistEventListener> eventListenerGroup_PERSIST;
    public final EventListenerGroup<PersistEventListener> eventListenerGroup_PERSIST_ONFLUSH;
    public final EventListenerGroup<PostCollectionRecreateEventListener> eventListenerGroup_POST_COLLECTION_RECREATE;
    public final EventListenerGroup<PostCollectionRemoveEventListener> eventListenerGroup_POST_COLLECTION_REMOVE;
    public final EventListenerGroup<PostCollectionUpdateEventListener> eventListenerGroup_POST_COLLECTION_UPDATE;
    public final EventListenerGroup<PostDeleteEventListener> eventListenerGroup_POST_COMMIT_DELETE;
    public final EventListenerGroup<PostDeleteEventListener> eventListenerGroup_POST_DELETE;
    public final EventListenerGroup<PostInsertEventListener> eventListenerGroup_POST_COMMIT_INSERT;
    public final EventListenerGroup<PostInsertEventListener> eventListenerGroup_POST_INSERT;
    public final EventListenerGroup<PostLoadEventListener> eventListenerGroup_POST_LOAD;
    public final EventListenerGroup<PostUpdateEventListener> eventListenerGroup_POST_COMMIT_UPDATE;
    public final EventListenerGroup<PostUpdateEventListener> eventListenerGroup_POST_UPDATE;
    public final EventListenerGroup<PostUpsertEventListener> eventListenerGroup_POST_UPSERT;
    public final EventListenerGroup<PreCollectionRecreateEventListener> eventListenerGroup_PRE_COLLECTION_RECREATE;
    public final EventListenerGroup<PreCollectionRemoveEventListener> eventListenerGroup_PRE_COLLECTION_REMOVE;
    public final EventListenerGroup<PreCollectionUpdateEventListener> eventListenerGroup_PRE_COLLECTION_UPDATE;
    public final EventListenerGroup<PreDeleteEventListener> eventListenerGroup_PRE_DELETE;
    public final EventListenerGroup<PreInsertEventListener> eventListenerGroup_PRE_INSERT;
    public final EventListenerGroup<PreLoadEventListener> eventListenerGroup_PRE_LOAD;
    public final EventListenerGroup<PreUpdateEventListener> eventListenerGroup_PRE_UPDATE;
    public final EventListenerGroup<PreUpsertEventListener> eventListenerGroup_PRE_UPSERT;
    public final EventListenerGroup<RefreshEventListener> eventListenerGroup_REFRESH;
    public final EventListenerGroup<ReplicateEventListener> eventListenerGroup_REPLICATE;
    public final EventListenerGroup<ResolveNaturalIdEventListener> eventListenerGroup_RESOLVE_NATURAL_ID;
    public final EventListenerGroup<SaveOrUpdateEventListener> eventListenerGroup_SAVE;
    public final EventListenerGroup<SaveOrUpdateEventListener> eventListenerGroup_SAVE_UPDATE;
    public final EventListenerGroup<SaveOrUpdateEventListener> eventListenerGroup_UPDATE;
    final boolean disallowOutOfTransactionUpdateOperations;
    final boolean useStreamForLobBinding;
    final int preferredSqlTypeCodeForBoolean;
    final TimeZoneStorageStrategy defaultTimeZoneStorageStrategy;
    final boolean requiresMultiTenantConnectionProvider;
    final ConnectionProvider connectionProvider;
    final MultiTenantConnectionProvider<Object> multiTenantConnectionProvider;
    final ClassLoaderService classLoaderService;
    final TransactionCoordinatorBuilder transactionCoordinatorBuilder;
    public final JdbcServices jdbcServices;
    final boolean isJtaTransactionAccessible;
    final CacheMode initialSessionCacheMode;
    final FlushMode initialSessionFlushMode;
    final boolean discardOnClose;
    final BaselineSessionEventsListenerBuilder defaultSessionEventListeners;
    final LockOptions defaultLockOptions;
    final int defaultJdbcBatchSize;
    public final EntityCopyObserverFactory entityCopyObserverFactory;
    public final BatchBuilder batchBuilder;
    public final Dialect dialect;
    public final ParameterMarkerStrategy parameterMarkerStrategy;
    private final CacheStoreMode defaultCacheStoreMode;
    private final CacheRetrieveMode defaultCacheRetrieveMode;
    private final ConnectionObserverStatsBridge defaultJdbcObservers;
    private final FormatMapper jsonFormatMapper;
    private final FormatMapper xmlFormatMapper;
    private final MutationExecutorService mutationExecutorService;
    private final JdbcValuesMappingProducerProvider jdbcValuesMappingProducerProvider;
    private final EventManager eventManager;
    
    FastSessionServices(final SessionFactoryImplementor sessionFactory) {
        Objects.requireNonNull(sessionFactory);
        final ServiceRegistryImplementor serviceRegistry = sessionFactory.getServiceRegistry();
        final JdbcServices jdbcServices = sessionFactory.getJdbcServices();
        final SessionFactoryOptions sessionFactoryOptions = sessionFactory.getSessionFactoryOptions();
        final EventListenerRegistry eventListenerRegistry = serviceRegistry.requireService(EventListenerRegistry.class);
        this.eventListenerGroup_AUTO_FLUSH = listeners(eventListenerRegistry, EventType.AUTO_FLUSH);
        this.eventListenerGroup_CLEAR = listeners(eventListenerRegistry, EventType.CLEAR);
        this.eventListenerGroup_DELETE = listeners(eventListenerRegistry, EventType.DELETE);
        this.eventListenerGroup_DIRTY_CHECK = listeners(eventListenerRegistry, EventType.DIRTY_CHECK);
        this.eventListenerGroup_EVICT = listeners(eventListenerRegistry, EventType.EVICT);
        this.eventListenerGroup_FLUSH = listeners(eventListenerRegistry, EventType.FLUSH);
        this.eventListenerGroup_FLUSH_ENTITY = listeners(eventListenerRegistry, EventType.FLUSH_ENTITY);
        this.eventListenerGroup_INIT_COLLECTION = listeners(eventListenerRegistry, EventType.INIT_COLLECTION);
        this.eventListenerGroup_LOAD = listeners(eventListenerRegistry, EventType.LOAD);
        this.eventListenerGroup_LOCK = listeners(eventListenerRegistry, EventType.LOCK);
        this.eventListenerGroup_MERGE = listeners(eventListenerRegistry, EventType.MERGE);
        this.eventListenerGroup_PERSIST = listeners(eventListenerRegistry, EventType.PERSIST);
        this.eventListenerGroup_PERSIST_ONFLUSH = listeners(eventListenerRegistry, EventType.PERSIST_ONFLUSH);
        this.eventListenerGroup_POST_COLLECTION_RECREATE = listeners(eventListenerRegistry, EventType.POST_COLLECTION_RECREATE);
        this.eventListenerGroup_POST_COLLECTION_REMOVE = listeners(eventListenerRegistry, EventType.POST_COLLECTION_REMOVE);
        this.eventListenerGroup_POST_COLLECTION_UPDATE = listeners(eventListenerRegistry, EventType.POST_COLLECTION_UPDATE);
        this.eventListenerGroup_POST_COMMIT_DELETE = listeners(eventListenerRegistry, EventType.POST_COMMIT_DELETE);
        this.eventListenerGroup_POST_COMMIT_INSERT = listeners(eventListenerRegistry, EventType.POST_COMMIT_INSERT);
        this.eventListenerGroup_POST_COMMIT_UPDATE = listeners(eventListenerRegistry, EventType.POST_COMMIT_UPDATE);
        this.eventListenerGroup_POST_DELETE = listeners(eventListenerRegistry, EventType.POST_DELETE);
        this.eventListenerGroup_POST_INSERT = listeners(eventListenerRegistry, EventType.POST_INSERT);
        this.eventListenerGroup_POST_LOAD = listeners(eventListenerRegistry, EventType.POST_LOAD);
        this.eventListenerGroup_POST_UPDATE = listeners(eventListenerRegistry, EventType.POST_UPDATE);
        this.eventListenerGroup_POST_UPSERT = listeners(eventListenerRegistry, EventType.POST_UPSERT);
        this.eventListenerGroup_PRE_COLLECTION_RECREATE = listeners(eventListenerRegistry, EventType.PRE_COLLECTION_RECREATE);
        this.eventListenerGroup_PRE_COLLECTION_REMOVE = listeners(eventListenerRegistry, EventType.PRE_COLLECTION_REMOVE);
        this.eventListenerGroup_PRE_COLLECTION_UPDATE = listeners(eventListenerRegistry, EventType.PRE_COLLECTION_UPDATE);
        this.eventListenerGroup_PRE_DELETE = listeners(eventListenerRegistry, EventType.PRE_DELETE);
        this.eventListenerGroup_PRE_INSERT = listeners(eventListenerRegistry, EventType.PRE_INSERT);
        this.eventListenerGroup_PRE_LOAD = listeners(eventListenerRegistry, EventType.PRE_LOAD);
        this.eventListenerGroup_PRE_UPDATE = listeners(eventListenerRegistry, EventType.PRE_UPDATE);
        this.eventListenerGroup_PRE_UPSERT = listeners(eventListenerRegistry, EventType.PRE_UPSERT);
        this.eventListenerGroup_REFRESH = listeners(eventListenerRegistry, EventType.REFRESH);
        this.eventListenerGroup_REPLICATE = listeners(eventListenerRegistry, EventType.REPLICATE);
        this.eventListenerGroup_RESOLVE_NATURAL_ID = listeners(eventListenerRegistry, EventType.RESOLVE_NATURAL_ID);
        this.eventListenerGroup_SAVE = listeners(eventListenerRegistry, EventType.SAVE);
        this.eventListenerGroup_SAVE_UPDATE = listeners(eventListenerRegistry, EventType.SAVE_UPDATE);
        this.eventListenerGroup_UPDATE = listeners(eventListenerRegistry, EventType.UPDATE);
        this.dialect = jdbcServices.getJdbcEnvironment().getDialect();
        this.disallowOutOfTransactionUpdateOperations = !sessionFactoryOptions.isAllowOutOfTransactionUpdateOperations();
        this.useStreamForLobBinding = this.dialect.useInputStreamToInsertBlob();
        this.preferredSqlTypeCodeForBoolean = sessionFactoryOptions.getPreferredSqlTypeCodeForBoolean();
        this.defaultTimeZoneStorageStrategy = sessionFactoryOptions.getDefaultTimeZoneStorageStrategy();
        this.defaultJdbcBatchSize = sessionFactoryOptions.getJdbcBatchSize();
        this.requiresMultiTenantConnectionProvider = sessionFactory.getSessionFactoryOptions().isMultiTenancyEnabled();
        this.parameterMarkerStrategy = serviceRegistry.getService(ParameterMarkerStrategy.class);
        this.mutationExecutorService = serviceRegistry.getService(MutationExecutorService.class);
        this.connectionProvider = (this.requiresMultiTenantConnectionProvider ? null : serviceRegistry.getService(ConnectionProvider.class));
        this.multiTenantConnectionProvider = (this.requiresMultiTenantConnectionProvider ? serviceRegistry.requireService(MultiTenantConnectionProvider.class) : null);
        this.classLoaderService = serviceRegistry.requireService(ClassLoaderService.class);
        this.transactionCoordinatorBuilder = serviceRegistry.getService(TransactionCoordinatorBuilder.class);
        this.jdbcServices = serviceRegistry.requireService(JdbcServices.class);
        this.entityCopyObserverFactory = serviceRegistry.requireService(EntityCopyObserverFactory.class);
        this.jdbcValuesMappingProducerProvider = serviceRegistry.getService(JdbcValuesMappingProducerProvider.class);
        this.isJtaTransactionAccessible = isTransactionAccessible(sessionFactory, this.transactionCoordinatorBuilder);
        this.defaultSessionProperties = initializeDefaultSessionProperties(sessionFactory);
        this.defaultCacheStoreMode = determineCacheStoreMode(this.defaultSessionProperties);
        this.defaultCacheRetrieveMode = determineCacheRetrieveMode(this.defaultSessionProperties);
        this.initialSessionCacheMode = CacheModeHelper.interpretCacheMode(this.defaultCacheStoreMode, this.defaultCacheRetrieveMode);
        this.discardOnClose = sessionFactoryOptions.isReleaseResourcesOnCloseEnabled();
        this.defaultJdbcObservers = new ConnectionObserverStatsBridge(sessionFactory);
        this.defaultSessionEventListeners = sessionFactoryOptions.getBaselineSessionEventsListenerBuilder();
        this.defaultLockOptions = initializeDefaultLockOptions(this.defaultSessionProperties);
        this.initialSessionFlushMode = initializeDefaultFlushMode(this.defaultSessionProperties);
        this.jsonFormatMapper = sessionFactoryOptions.getJsonFormatMapper();
        this.xmlFormatMapper = sessionFactoryOptions.getXmlFormatMapper();
        this.batchBuilder = serviceRegistry.getService(BatchBuilder.class);
        final Collection<EventManager> eventManagers = this.classLoaderService.loadJavaServices(EventManager.class);
        this.eventManager = (eventManagers.isEmpty() ? new EmptyEventManager() : eventManagers.iterator().next());
    }
    
    private static FlushMode initializeDefaultFlushMode(final Map<String, Object> defaultSessionProperties) {
        final Object setMode = defaultSessionProperties.get("ru.elementcraft.commons.__libraries__.org.hibernate.flushMode");
        return ConfigurationHelper.getFlushMode(setMode, FlushMode.AUTO);
    }
    
    private static LockOptions initializeDefaultLockOptions(final Map<String, Object> defaultSessionProperties) {
        final LockOptions def = new LockOptions();
        LockOptionsHelper.applyPropertiesToLockOptions(defaultSessionProperties, () -> def);
        return def;
    }
    
    private static <T> EventListenerGroup<T> listeners(final EventListenerRegistry elr, final EventType<T> type) {
        return elr.getEventListenerGroup(type);
    }
    
    private static boolean isTransactionAccessible(final SessionFactoryImplementor factory, final TransactionCoordinatorBuilder transactionCoordinatorBuilder) {
        return !factory.getSessionFactoryOptions().getJpaCompliance().isJpaTransactionComplianceEnabled() || !transactionCoordinatorBuilder.isJta() || factory.getSessionFactoryOptions().isJtaTransactionAccessEnabled();
    }
    
    private static Map<String, Object> initializeDefaultSessionProperties(final SessionFactoryImplementor factory) {
        final HashMap<String, Object> settings = new HashMap<String, Object>();
        settings.putIfAbsent("ru.elementcraft.commons.__libraries__.org.hibernate.flushMode", FlushMode.AUTO.name());
        settings.putIfAbsent("javax.persistence.lock.scope", PessimisticLockScope.EXTENDED.name());
        settings.putIfAbsent("ru.elementcraft.commons.__libraries__.jakarta.persistence.lock.scope", PessimisticLockScope.EXTENDED.name());
        settings.putIfAbsent("javax.persistence.lock.timeout", -1);
        settings.putIfAbsent("ru.elementcraft.commons.__libraries__.jakarta.persistence.lock.timeout", -1);
        settings.putIfAbsent("javax.persistence.cache.retrieveMode", CacheModeHelper.DEFAULT_RETRIEVE_MODE);
        settings.putIfAbsent("ru.elementcraft.commons.__libraries__.jakarta.persistence.cache.retrieveMode", CacheModeHelper.DEFAULT_RETRIEVE_MODE);
        settings.putIfAbsent("javax.persistence.cache.storeMode", CacheModeHelper.DEFAULT_STORE_MODE);
        settings.putIfAbsent("ru.elementcraft.commons.__libraries__.jakarta.persistence.cache.storeMode", CacheModeHelper.DEFAULT_STORE_MODE);
        final String[] ENTITY_MANAGER_SPECIFIC_PROPERTIES = { "ru.elementcraft.commons.__libraries__.jakarta.persistence.lock.scope", "ru.elementcraft.commons.__libraries__.jakarta.persistence.lock.timeout", "ru.elementcraft.commons.__libraries__.jakarta.persistence.query.timeout", "ru.elementcraft.commons.__libraries__.jakarta.persistence.cache.retrieveMode", "ru.elementcraft.commons.__libraries__.jakarta.persistence.cache.storeMode", "ru.elementcraft.commons.__libraries__.org.hibernate.flushMode", "javax.persistence.lock.scope", "javax.persistence.lock.timeout", "javax.persistence.cache.retrieveMode", "javax.persistence.cache.storeMode", "javax.persistence.query.timeout" };
        final Map<String, Object> properties = factory.getProperties();
        for (final String key : ENTITY_MANAGER_SPECIFIC_PROPERTIES) {
            if (properties.containsKey(key)) {
                settings.put(key, properties.get(key));
            }
        }
        return Collections.unmodifiableMap((Map<? extends String, ?>)settings);
    }
    
    CacheStoreMode getCacheStoreMode(final Map<String, Object> properties) {
        return (properties == null) ? this.defaultCacheStoreMode : determineCacheStoreMode(properties);
    }
    
    CacheRetrieveMode getCacheRetrieveMode(final Map<String, Object> properties) {
        return (properties == null) ? this.defaultCacheRetrieveMode : determineCacheRetrieveMode(properties);
    }
    
    private static CacheRetrieveMode determineCacheRetrieveMode(final Map<String, Object> settings) {
        final CacheRetrieveMode cacheRetrieveMode = settings.get("javax.persistence.cache.retrieveMode");
        if (cacheRetrieveMode == null) {
            return settings.get("ru.elementcraft.commons.__libraries__.jakarta.persistence.cache.retrieveMode");
        }
        return cacheRetrieveMode;
    }
    
    private static CacheStoreMode determineCacheStoreMode(final Map<String, Object> settings) {
        final CacheStoreMode cacheStoreMode = settings.get("javax.persistence.cache.storeMode");
        if (cacheStoreMode == null) {
            return settings.get("ru.elementcraft.commons.__libraries__.jakarta.persistence.cache.storeMode");
        }
        return cacheStoreMode;
    }
    
    public ConnectionObserverStatsBridge getDefaultJdbcObserver() {
        return this.defaultJdbcObservers;
    }
    
    public JdbcValuesMappingProducerProvider getJdbcValuesMappingProducerProvider() {
        return this.jdbcValuesMappingProducerProvider;
    }
    
    public EventManager getEventManager() {
        return this.eventManager;
    }
    
    public boolean useStreamForLobBinding() {
        return this.useStreamForLobBinding;
    }
    
    public void firePostLoadEvent(final PostLoadEvent postLoadEvent) {
        this.eventListenerGroup_POST_LOAD.fireEventOnEachListener(postLoadEvent, PostLoadEventListener::onPostLoad);
    }
    
    public int getPreferredSqlTypeCodeForBoolean() {
        return this.preferredSqlTypeCodeForBoolean;
    }
    
    @Deprecated(forRemoval = true)
    public TimeZoneStorageStrategy getDefaultTimeZoneStorageStrategy() {
        return this.defaultTimeZoneStorageStrategy;
    }
    
    public FormatMapper getJsonFormatMapper() {
        if (this.jsonFormatMapper == null) {
            throw new HibernateException("Could not find a FormatMapper for the JSON format, which is required for mapping JSON types. JSON FormatMapper configuration is automatic, but requires that you have either Jackson or a JSONB implementation like Yasson on the class path.");
        }
        return this.jsonFormatMapper;
    }
    
    public FormatMapper getXmlFormatMapper() {
        if (this.xmlFormatMapper == null) {
            throw new HibernateException("Could not find a FormatMapper for the XML format, which is required for mapping XML types. XML FormatMapper configuration is automatic, but requires that you have either Jackson XML or a JAXB implementation like Glassfish JAXB on the class path.");
        }
        return this.xmlFormatMapper;
    }
    
    @Deprecated(forRemoval = true)
    public MutationExecutorService getMutationExecutorService() {
        return this.mutationExecutorService;
    }
}

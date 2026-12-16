// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.spi.MutableJpaCompliance;
import java.util.Collection;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.EmptyInterceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.format.jaxb.JaxbXmlFormatMapper;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.format.jakartajson.JakartaJsonIntegration;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.format.jackson.JacksonIntegration;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.TransactionCoordinatorBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import java.util.concurrent.Callable;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import java.lang.reflect.Constructor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.selector.spi.StrategySelectionException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.ExtractedDatabaseMetaData;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import java.time.ZoneId;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.internal.StandardTimestampsCacheFactory;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.internal.NoCachingRegionFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.RegionFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.config.ConfigurationHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.internal.JdbcEnvironmentImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.config.spi.StandardConverters;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.NullnessHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.DeprecationLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.PropertiesHelper;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcServices;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.config.spi.ConfigurationService;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.selector.spi.StrategySelector;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.uuid.LocalObjectUuidHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.BootstrapContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.spi.JpaCompliance;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionDescriptor;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ImmutableEntityUpdateQueryHandlingMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.ValueHandlingMode;
import java.util.TimeZone;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.PhysicalConnectionHandlingMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.SchemaAutoTooling;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.TimestampsCacheFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.CacheLayout;
import ru.elementcraft.commons.__libraries__.org.hibernate.TimeZoneStorageStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.SqmTranslatorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.spi.SqmMultiTableInsertStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.spi.SqmMultiTableMutationStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.HqlTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.context.spi.CurrentTenantIdentifierResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.NullPrecedence;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.BatchFetchStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.TempTableDdlTransactionHandling;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.EntityNotFoundDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.EntityNameResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.CustomEntityDirtinessStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.BaselineSessionEventsListenerBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionFactoryObserver;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.StatementInspector;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.Interceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.format.FormatMapper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.StandardServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.SessionFactoryOptions;

public class SessionFactoryOptionsBuilder implements SessionFactoryOptions
{
    private static final CoreMessageLogger log;
    private final String uuid;
    private final StandardServiceRegistry serviceRegistry;
    private Object beanManagerReference;
    private Object validatorFactoryReference;
    private FormatMapper jsonFormatMapper;
    private FormatMapper xmlFormatMapper;
    private final boolean jpaBootstrap;
    private String sessionFactoryName;
    private boolean sessionFactoryNameAlsoJndiName;
    private boolean flushBeforeCompletionEnabled;
    private boolean autoCloseSessionEnabled;
    private boolean jtaTransactionAccessEnabled;
    private boolean allowOutOfTransactionUpdateOperations;
    private boolean releaseResourcesOnCloseEnabled;
    private boolean allowRefreshDetachedEntity;
    private boolean jtaTrackByThread;
    private boolean preferUserTransaction;
    private boolean statisticsEnabled;
    private Interceptor interceptor;
    private Supplier<? extends Interceptor> statelessInterceptorSupplier;
    private StatementInspector statementInspector;
    private final List<SessionFactoryObserver> sessionFactoryObserverList;
    private final BaselineSessionEventsListenerBuilder baselineSessionEventsListenerBuilder;
    private CustomEntityDirtinessStrategy customEntityDirtinessStrategy;
    private final List<EntityNameResolver> entityNameResolvers;
    private EntityNotFoundDelegate entityNotFoundDelegate;
    private boolean identifierRollbackEnabled;
    private boolean checkNullability;
    private boolean initializeLazyStateOutsideTransactions;
    private TempTableDdlTransactionHandling tempTableDdlTransactionHandling;
    private BatchFetchStyle batchFetchStyle;
    private boolean delayBatchFetchLoaderCreations;
    private int defaultBatchFetchSize;
    private Integer maximumFetchDepth;
    private boolean subselectFetchEnabled;
    private NullPrecedence defaultNullPrecedence;
    private boolean orderUpdatesEnabled;
    private boolean orderInsertsEnabled;
    private boolean collectionsInDefaultFetchGroupEnabled;
    private boolean UnownedAssociationTransientCheck;
    private boolean passProcedureParameterNames;
    private final boolean callbacksEnabled;
    private boolean multiTenancyEnabled;
    private CurrentTenantIdentifierResolver<Object> currentTenantIdentifierResolver;
    private SqmFunctionRegistry sqmFunctionRegistry;
    private final HqlTranslator hqlTranslator;
    private final SqmMultiTableMutationStrategy sqmMultiTableMutationStrategy;
    private final SqmMultiTableInsertStrategy sqmMultiTableInsertStrategy;
    private final SqmTranslatorFactory sqmTranslatorFactory;
    private final Boolean useOfJdbcNamedParametersEnabled;
    private boolean namedQueryStartupCheckingEnabled;
    private final boolean preferJavaTimeJdbcTypes;
    private final boolean preferNativeEnumTypes;
    private final int preferredSqlTypeCodeForBoolean;
    private final int preferredSqlTypeCodeForDuration;
    private final int preferredSqlTypeCodeForUuid;
    private final int preferredSqlTypeCodeForInstant;
    private final int preferredSqlTypeCodeForArray;
    private final TimeZoneStorageStrategy defaultTimeZoneStorageStrategy;
    private boolean secondLevelCacheEnabled;
    private boolean queryCacheEnabled;
    private CacheLayout queryCacheLayout;
    private TimestampsCacheFactory timestampsCacheFactory;
    private String cacheRegionPrefix;
    private boolean minimalPutsEnabled;
    private boolean structuredCacheEntriesEnabled;
    private boolean directReferenceCacheEntriesEnabled;
    private boolean autoEvictCollectionCache;
    private SchemaAutoTooling schemaAutoTooling;
    private boolean getGeneratedKeysEnabled;
    private int jdbcBatchSize;
    private boolean jdbcBatchVersionedData;
    private Integer jdbcFetchSize;
    private boolean scrollableResultSetsEnabled;
    private boolean commentsEnabled;
    private PhysicalConnectionHandlingMode connectionHandlingMode;
    private boolean connectionProviderDisablesAutoCommit;
    private TimeZone jdbcTimeZone;
    private final ValueHandlingMode criteriaValueHandlingMode;
    private final boolean criteriaCopyTreeEnabled;
    private final boolean nativeJdbcParametersIgnored;
    private final ImmutableEntityUpdateQueryHandlingMode immutableEntityUpdateQueryHandlingMode;
    private final String defaultCatalog;
    private final String defaultSchema;
    private Map<String, SqmFunctionDescriptor> sqlFunctions;
    private JpaCompliance jpaCompliance;
    private final boolean failOnPaginationOverCollectionFetchEnabled;
    private final boolean inClauseParameterPaddingEnabled;
    private final boolean portableIntegerDivisionEnabled;
    private final int queryStatisticsMaxSize;
    
    public SessionFactoryOptionsBuilder(final StandardServiceRegistry serviceRegistry, final BootstrapContext context) {
        this.uuid = LocalObjectUuidHelper.generateLocalObjectUuid();
        this.sessionFactoryObserverList = new ArrayList<SessionFactoryObserver>();
        this.entityNameResolvers = new ArrayList<EntityNameResolver>();
        this.collectionsInDefaultFetchGroupEnabled = true;
        this.serviceRegistry = serviceRegistry;
        this.jpaBootstrap = context.isJpaBootstrap();
        final StrategySelector strategySelector = serviceRegistry.requireService(StrategySelector.class);
        final ConfigurationService configurationService = serviceRegistry.requireService(ConfigurationService.class);
        final JdbcServices jdbcServices = serviceRegistry.requireService(JdbcServices.class);
        final Dialect dialect = jdbcServices.getJdbcEnvironment().getDialect();
        final Map<String, Object> configurationSettings = new HashMap<String, Object>();
        configurationSettings.putAll(PropertiesHelper.map(dialect.getDefaultProperties()));
        configurationSettings.putAll(configurationService.getSettings());
        this.beanManagerReference = NullnessHelper.coalesceSuppliedValues(() -> configurationSettings.get("ru.elementcraft.commons.__libraries__.jakarta.persistence.bean.manager"), () -> {
            final Object value = configurationSettings.get("javax.persistence.bean.manager");
            if (value != null) {
                DeprecationLogger.DEPRECATION_LOGGER.deprecatedSetting("javax.persistence.bean.manager", "ru.elementcraft.commons.__libraries__.jakarta.persistence.bean.manager");
            }
            return value;
        });
        this.validatorFactoryReference = configurationSettings.getOrDefault("javax.persistence.validation.factory", configurationSettings.get("ru.elementcraft.commons.__libraries__.jakarta.persistence.validation.factory"));
        this.jsonFormatMapper = determineJsonFormatMapper(configurationSettings.get("hibernate.type.json_format_mapper"), strategySelector);
        this.xmlFormatMapper = determineXmlFormatMapper(configurationSettings.get("hibernate.type.xml_format_mapper"), strategySelector);
        this.sessionFactoryName = configurationSettings.get("hibernate.session_factory_name");
        this.sessionFactoryNameAlsoJndiName = configurationService.getSetting("hibernate.session_factory_name_is_jndi", StandardConverters.BOOLEAN, true);
        this.jtaTransactionAccessEnabled = configurationService.getSetting("hibernate.jta.allowTransactionAccess", StandardConverters.BOOLEAN, true);
        this.allowRefreshDetachedEntity = configurationService.getSetting("hibernate.allow_refresh_detached_entity", StandardConverters.BOOLEAN, true);
        this.flushBeforeCompletionEnabled = configurationService.getSetting("hibernate.transaction.flush_before_completion", StandardConverters.BOOLEAN, true);
        this.autoCloseSessionEnabled = configurationService.getSetting("hibernate.transaction.auto_close_session", StandardConverters.BOOLEAN, false);
        this.statisticsEnabled = configurationService.getSetting("hibernate.generate_statistics", StandardConverters.BOOLEAN, false);
        this.interceptor = determineInterceptor(configurationSettings, strategySelector);
        this.statelessInterceptorSupplier = determineStatelessInterceptor(configurationSettings, strategySelector);
        this.statementInspector = strategySelector.resolveStrategy(StatementInspector.class, configurationSettings.get("hibernate.session_factory.statement_inspector"));
        final String autoSessionEventsListenerName = configurationSettings.get("hibernate.session.events.auto");
        final Class<? extends SessionEventListener> autoSessionEventsListener = (autoSessionEventsListenerName == null) ? null : strategySelector.selectStrategyImplementor(SessionEventListener.class, autoSessionEventsListenerName);
        final boolean logSessionMetrics = configurationService.getSetting("hibernate.session.events.log", StandardConverters.BOOLEAN, this.statisticsEnabled);
        this.baselineSessionEventsListenerBuilder = new BaselineSessionEventsListenerBuilder(logSessionMetrics, autoSessionEventsListener);
        this.customEntityDirtinessStrategy = strategySelector.resolveDefaultableStrategy(CustomEntityDirtinessStrategy.class, configurationSettings.get("hibernate.entity_dirtiness_strategy"), DefaultCustomEntityDirtinessStrategy.INSTANCE);
        this.entityNotFoundDelegate = StandardEntityNotFoundDelegate.INSTANCE;
        this.identifierRollbackEnabled = configurationService.getSetting("hibernate.use_identifier_rollback", StandardConverters.BOOLEAN, false);
        this.checkNullability = configurationService.getSetting("hibernate.check_nullability", StandardConverters.BOOLEAN, true);
        this.initializeLazyStateOutsideTransactions = configurationService.getSetting("hibernate.enable_lazy_load_no_trans", StandardConverters.BOOLEAN, false);
        this.multiTenancyEnabled = JdbcEnvironmentImpl.isMultiTenancyEnabled(serviceRegistry);
        this.currentTenantIdentifierResolver = strategySelector.resolveStrategy(CurrentTenantIdentifierResolver.class, configurationSettings.get("hibernate.tenant_identifier_resolver"));
        this.batchFetchStyle = BatchFetchStyle.interpret(configurationSettings.get("hibernate.batch_fetch_style"));
        this.delayBatchFetchLoaderCreations = configurationService.getSetting("hibernate.loader.delay_entity_loader_creations", StandardConverters.BOOLEAN, true);
        this.defaultBatchFetchSize = ConfigurationHelper.getInt("hibernate.default_batch_fetch_size", configurationSettings, -1);
        this.subselectFetchEnabled = ConfigurationHelper.getBoolean("hibernate.use_subselect_fetch", configurationSettings);
        this.maximumFetchDepth = ConfigurationHelper.getInteger("hibernate.max_fetch_depth", configurationSettings);
        final Object defaultNullPrecedence = configurationSettings.get("hibernate.order_by.default_null_ordering");
        if (defaultNullPrecedence instanceof NullPrecedence) {
            this.defaultNullPrecedence = (NullPrecedence)defaultNullPrecedence;
        }
        else if (defaultNullPrecedence instanceof String) {
            this.defaultNullPrecedence = NullPrecedence.parse((String)defaultNullPrecedence);
        }
        else if (defaultNullPrecedence != null) {
            throw new IllegalArgumentException("Configuration property hibernate.order_by.default_null_ordering value [" + defaultNullPrecedence + "] is not supported");
        }
        this.orderUpdatesEnabled = ConfigurationHelper.getBoolean("hibernate.order_updates", configurationSettings);
        this.orderInsertsEnabled = ConfigurationHelper.getBoolean("hibernate.order_inserts", configurationSettings);
        this.callbacksEnabled = ConfigurationHelper.getBoolean("hibernate.jpa_callbacks.enabled", configurationSettings, true);
        this.jtaTrackByThread = configurationService.getSetting("hibernate.jta.track_by_thread", StandardConverters.BOOLEAN, true);
        final String hqlTranslatorImplFqn = ConfigurationHelper.extractPropertyValue("hibernate.query.hql.translator", configurationSettings);
        this.hqlTranslator = this.resolveHqlTranslator(hqlTranslatorImplFqn, serviceRegistry, strategySelector);
        final String sqmTranslatorFactoryImplFqn = ConfigurationHelper.extractPropertyValue("hibernate.query.sqm.translator", configurationSettings);
        this.sqmTranslatorFactory = this.resolveSqmTranslator(sqmTranslatorFactoryImplFqn, strategySelector);
        final String sqmMutationStrategyImplName = ConfigurationHelper.extractPropertyValue("hibernate.query.mutation_strategy", configurationSettings);
        this.sqmMultiTableMutationStrategy = this.resolveSqmMutationStrategy(sqmMutationStrategyImplName, serviceRegistry, strategySelector);
        final String sqmInsertStrategyImplName = ConfigurationHelper.extractValue("hibernate.query.insert_strategy", (Map)configurationSettings, () -> null);
        this.sqmMultiTableInsertStrategy = this.resolveSqmInsertStrategy(sqmInsertStrategyImplName, serviceRegistry, strategySelector);
        this.useOfJdbcNamedParametersEnabled = configurationService.getSetting("hibernate.query.proc.callable_named_params_enabled", StandardConverters.BOOLEAN, true);
        this.namedQueryStartupCheckingEnabled = configurationService.getSetting("hibernate.query.startup_check", StandardConverters.BOOLEAN, true);
        this.preferJavaTimeJdbcTypes = MetadataBuildingContext.isPreferJavaTimeJdbcTypesEnabled(configurationService);
        this.preferNativeEnumTypes = MetadataBuildingContext.isPreferNativeEnumTypesEnabled(configurationService);
        this.preferredSqlTypeCodeForBoolean = ConfigurationHelper.getPreferredSqlTypeCodeForBoolean(serviceRegistry);
        this.preferredSqlTypeCodeForDuration = ConfigurationHelper.getPreferredSqlTypeCodeForDuration(serviceRegistry);
        this.preferredSqlTypeCodeForUuid = ConfigurationHelper.getPreferredSqlTypeCodeForUuid(serviceRegistry);
        this.preferredSqlTypeCodeForInstant = ConfigurationHelper.getPreferredSqlTypeCodeForInstant(serviceRegistry);
        this.preferredSqlTypeCodeForArray = ConfigurationHelper.getPreferredSqlTypeCodeForArray(serviceRegistry);
        this.defaultTimeZoneStorageStrategy = context.getMetadataBuildingOptions().getDefaultTimeZoneStorage();
        final RegionFactory regionFactory = serviceRegistry.getService(RegionFactory.class);
        if (!(regionFactory instanceof NoCachingRegionFactory)) {
            this.secondLevelCacheEnabled = configurationService.getSetting("hibernate.cache.use_second_level_cache", StandardConverters.BOOLEAN, true);
            this.queryCacheEnabled = configurationService.getSetting("hibernate.cache.use_query_cache", StandardConverters.BOOLEAN, false);
            this.queryCacheLayout = configurationService.getSetting("hibernate.cache.query_cache_layout", value -> CacheLayout.valueOf(value.toString().toUpperCase(Locale.ROOT)), CacheLayout.FULL);
            this.timestampsCacheFactory = strategySelector.resolveDefaultableStrategy(TimestampsCacheFactory.class, configurationSettings.get("hibernate.cache.query_cache_factory"), StandardTimestampsCacheFactory.INSTANCE);
            this.cacheRegionPrefix = ConfigurationHelper.extractPropertyValue("hibernate.cache.region_prefix", configurationSettings);
            this.minimalPutsEnabled = configurationService.getSetting("hibernate.cache.use_minimal_puts", StandardConverters.BOOLEAN, regionFactory.isMinimalPutsEnabledByDefault());
            this.structuredCacheEntriesEnabled = configurationService.getSetting("hibernate.cache.use_structured_entries", StandardConverters.BOOLEAN, false);
            this.directReferenceCacheEntriesEnabled = configurationService.getSetting("hibernate.cache.use_reference_entries", StandardConverters.BOOLEAN, false);
            this.autoEvictCollectionCache = configurationService.getSetting("hibernate.cache.auto_evict_collection_cache", StandardConverters.BOOLEAN, false);
        }
        else {
            this.secondLevelCacheEnabled = false;
            this.queryCacheEnabled = false;
            this.queryCacheLayout = CacheLayout.AUTO;
            this.timestampsCacheFactory = null;
            this.cacheRegionPrefix = null;
            this.minimalPutsEnabled = false;
            this.structuredCacheEntriesEnabled = false;
            this.directReferenceCacheEntriesEnabled = false;
            this.autoEvictCollectionCache = false;
        }
        try {
            this.schemaAutoTooling = SchemaAutoTooling.interpret(configurationSettings.get("hibernate.hbm2ddl.auto"));
        }
        catch (final Exception e) {
            SessionFactoryOptionsBuilder.log.warn(e.getMessage() + "  Ignoring");
        }
        final ExtractedDatabaseMetaData meta = jdbcServices.getExtractedMetaDataSupport();
        this.tempTableDdlTransactionHandling = TempTableDdlTransactionHandling.NONE;
        if (meta.doesDataDefinitionCauseTransactionCommit()) {
            if (meta.supportsDataDefinitionInTransaction()) {
                this.tempTableDdlTransactionHandling = TempTableDdlTransactionHandling.ISOLATE_AND_TRANSACT;
            }
            else {
                this.tempTableDdlTransactionHandling = TempTableDdlTransactionHandling.ISOLATE;
            }
        }
        this.jdbcBatchSize = ConfigurationHelper.getInt("hibernate.jdbc.batch_size", configurationSettings, 1);
        if (this.disallowBatchUpdates(dialect, meta)) {
            this.jdbcBatchSize = 0;
        }
        this.jdbcBatchVersionedData = ConfigurationHelper.getBoolean("hibernate.jdbc.batch_versioned_data", configurationSettings, true);
        this.scrollableResultSetsEnabled = ConfigurationHelper.getBoolean("hibernate.jdbc.use_scrollable_resultset", configurationSettings, meta.supportsScrollableResults());
        this.getGeneratedKeysEnabled = ConfigurationHelper.getBoolean("hibernate.jdbc.use_get_generated_keys", configurationSettings, meta.supportsGetGeneratedKeys());
        this.jdbcFetchSize = ConfigurationHelper.getInteger("hibernate.jdbc.fetch_size", configurationSettings);
        this.connectionHandlingMode = this.interpretConnectionHandlingMode(configurationSettings, serviceRegistry);
        this.connectionProviderDisablesAutoCommit = ConfigurationHelper.getBoolean("hibernate.connection.provider_disables_autocommit", configurationSettings, false);
        this.commentsEnabled = ConfigurationHelper.getBoolean("hibernate.use_sql_comments", configurationSettings);
        this.preferUserTransaction = ConfigurationHelper.getBoolean("hibernate.jta.prefer_user_transaction", configurationSettings);
        this.allowOutOfTransactionUpdateOperations = ConfigurationHelper.getBoolean("hibernate.allow_update_outside_transaction", configurationSettings);
        this.releaseResourcesOnCloseEnabled = ConfigurationHelper.getBoolean("hibernate.discard_pc_on_close", configurationSettings);
        final Object jdbcTimeZoneValue = configurationSettings.get("hibernate.jdbc.time_zone");
        if (jdbcTimeZoneValue instanceof TimeZone) {
            this.jdbcTimeZone = (TimeZone)jdbcTimeZoneValue;
        }
        else if (jdbcTimeZoneValue instanceof ZoneId) {
            this.jdbcTimeZone = TimeZone.getTimeZone((ZoneId)jdbcTimeZoneValue);
        }
        else if (jdbcTimeZoneValue instanceof String) {
            this.jdbcTimeZone = TimeZone.getTimeZone(ZoneId.of((String)jdbcTimeZoneValue));
        }
        else if (jdbcTimeZoneValue != null) {
            throw new IllegalArgumentException("Configuration property hibernate.jdbc.time_zone value [" + jdbcTimeZoneValue + "] is not supported");
        }
        this.criteriaValueHandlingMode = ValueHandlingMode.interpret(configurationSettings.get("hibernate.criteria.value_handling_mode"));
        this.criteriaCopyTreeEnabled = ConfigurationHelper.getBoolean("hibernate.criteria.copy_tree", configurationSettings, this.jpaBootstrap);
        this.nativeJdbcParametersIgnored = ConfigurationHelper.getBoolean("hibernate.query.native.ignore_jdbc_parameters", configurationSettings, false);
        this.jpaCompliance = context.getJpaCompliance();
        this.failOnPaginationOverCollectionFetchEnabled = ConfigurationHelper.getBoolean("hibernate.query.fail_on_pagination_over_collection_fetch", configurationSettings);
        this.immutableEntityUpdateQueryHandlingMode = ImmutableEntityUpdateQueryHandlingMode.interpret(configurationSettings.get("hibernate.query.immutable_entity_update_query_handling_mode"));
        this.defaultCatalog = ConfigurationHelper.getString("hibernate.default_catalog", configurationSettings);
        this.defaultSchema = ConfigurationHelper.getString("hibernate.default_schema", configurationSettings);
        this.inClauseParameterPaddingEnabled = ConfigurationHelper.getBoolean("hibernate.query.in_clause_parameter_padding", configurationSettings);
        this.portableIntegerDivisionEnabled = ConfigurationHelper.getBoolean("hibernate.query.hql.portable_integer_division", configurationSettings);
        this.queryStatisticsMaxSize = ConfigurationHelper.getInt("hibernate.statistics.query_max_size", configurationSettings, 5000);
        this.UnownedAssociationTransientCheck = ConfigurationHelper.getBoolean("hibernate.unowned_association_transient_check", configurationSettings, this.isJpaBootstrap());
        this.passProcedureParameterNames = ConfigurationHelper.getBoolean("hibernate.query.pass_procedure_paramater_names", configurationSettings, false);
    }
    
    private boolean disallowBatchUpdates(final Dialect dialect, final ExtractedDatabaseMetaData meta) {
        final Boolean dialectAnswer = dialect.supportsBatchUpdates();
        if (dialectAnswer != null) {
            return !dialectAnswer;
        }
        return !meta.supportsBatchUpdates();
    }
    
    private SqmMultiTableMutationStrategy resolveSqmMutationStrategy(final String strategyName, final StandardServiceRegistry serviceRegistry, final StrategySelector strategySelector) {
        if (strategyName == null) {
            return null;
        }
        return strategySelector.resolveStrategy(SqmMultiTableMutationStrategy.class, strategyName, (SqmMultiTableMutationStrategy)null, strategyClass -> {
            Constructor<SqmMultiTableMutationStrategy> dialectConstructor = null;
            Constructor<SqmMultiTableMutationStrategy> emptyConstructor = null;
            strategyClass.getDeclaredConstructors();
            final Constructor[] array;
            final int length = array.length;
            int i = 0;
            while (i < length) {
                final Constructor declaredConstructor = array[i];
                final Class<?>[] parameterTypes = declaredConstructor.getParameterTypes();
                if (parameterTypes.length == 1 && parameterTypes[0] == Dialect.class) {
                    dialectConstructor = declaredConstructor;
                    break;
                }
                else {
                    if (parameterTypes.length == 0) {
                        emptyConstructor = declaredConstructor;
                    }
                    ++i;
                }
            }
            try {
                if (dialectConstructor != null) {
                    return dialectConstructor.newInstance(serviceRegistry.requireService(JdbcServices.class).getDialect());
                }
                else if (emptyConstructor != null) {
                    return emptyConstructor.newInstance(new Object[0]);
                }
            }
            catch (final Exception e) {
                new StrategySelectionException(String.format("Could not instantiate named strategy class [%s]", strategyClass.getName()), e);
                throw;
            }
            throw new IllegalArgumentException("Cannot instantiate the class [" + strategyClass.getName() + "] because it does not have a constructor that accepts a dialect or an empty constructor");
        });
    }
    
    private SqmMultiTableInsertStrategy resolveSqmInsertStrategy(final String strategyName, final StandardServiceRegistry serviceRegistry, final StrategySelector strategySelector) {
        if (strategyName == null) {
            return null;
        }
        return strategySelector.resolveStrategy(SqmMultiTableInsertStrategy.class, strategyName, (SqmMultiTableInsertStrategy)null, strategyClass -> {
            Constructor<SqmMultiTableInsertStrategy> dialectConstructor = null;
            Constructor<SqmMultiTableInsertStrategy> emptyConstructor = null;
            strategyClass.getDeclaredConstructors();
            final Constructor[] array;
            final int length = array.length;
            int i = 0;
            while (i < length) {
                final Constructor declaredConstructor = array[i];
                final Class<?>[] parameterTypes = declaredConstructor.getParameterTypes();
                if (parameterTypes.length == 1 && parameterTypes[0] == Dialect.class) {
                    dialectConstructor = declaredConstructor;
                    break;
                }
                else {
                    if (parameterTypes.length == 0) {
                        emptyConstructor = declaredConstructor;
                    }
                    ++i;
                }
            }
            try {
                if (dialectConstructor != null) {
                    return dialectConstructor.newInstance(serviceRegistry.requireService(JdbcServices.class).getDialect());
                }
                else if (emptyConstructor != null) {
                    return emptyConstructor.newInstance(new Object[0]);
                }
            }
            catch (final Exception e) {
                new StrategySelectionException(String.format("Could not instantiate named strategy class [%s]", strategyClass.getName()), e);
                throw;
            }
            throw new IllegalArgumentException("Cannot instantiate the class [" + strategyClass.getName() + "] because it does not have a constructor that accepts a dialect or an empty constructor");
        });
    }
    
    private HqlTranslator resolveHqlTranslator(final String producerName, final StandardServiceRegistry serviceRegistry, final StrategySelector strategySelector) {
        if (StringHelper.isEmpty(producerName)) {
            return null;
        }
        return strategySelector.resolveDefaultableStrategy(HqlTranslator.class, producerName, new Callable<HqlTranslator>() {
            @Override
            public HqlTranslator call() throws Exception {
                return serviceRegistry.requireService(ClassLoaderService.class).classForName(producerName).newInstance();
            }
        });
    }
    
    private SqmTranslatorFactory resolveSqmTranslator(final String translatorImplFqn, final StrategySelector strategySelector) {
        if (StringHelper.isEmpty(translatorImplFqn)) {
            return null;
        }
        return strategySelector.resolveStrategy(SqmTranslatorFactory.class, translatorImplFqn);
    }
    
    private static Interceptor determineInterceptor(final Map<String, Object> configurationSettings, final StrategySelector strategySelector) {
        final Object setting = configurationSettings.get("hibernate.session_factory.interceptor");
        return strategySelector.resolveStrategy(Interceptor.class, setting);
    }
    
    private static Supplier<? extends Interceptor> determineStatelessInterceptor(final Map<String, Object> configurationSettings, final StrategySelector strategySelector) {
        final Object setting = configurationSettings.get("hibernate.session_factory.session_scoped_interceptor");
        if (setting == null) {
            return null;
        }
        if (setting instanceof Supplier) {
            return (Supplier)setting;
        }
        if (setting instanceof Class) {
            final Class<? extends Interceptor> clazz = (Class<? extends Interceptor>)setting;
            return interceptorSupplier(clazz);
        }
        return interceptorSupplier(strategySelector.selectStrategyImplementor(Interceptor.class, setting.toString()));
    }
    
    private static Supplier<? extends Interceptor> interceptorSupplier(final Class<? extends Interceptor> clazz) {
        return () -> {
            try {
                return (Interceptor)clazz.newInstance();
            }
            catch (final InstantiationException | IllegalAccessException e) {
                throw new HibernateException("Could not supply session-scoped SessionFactory Interceptor", e);
            }
        };
    }
    
    private PhysicalConnectionHandlingMode interpretConnectionHandlingMode(final Map<String, Object> configurationSettings, final StandardServiceRegistry serviceRegistry) {
        final PhysicalConnectionHandlingMode specifiedHandlingMode = PhysicalConnectionHandlingMode.interpret(configurationSettings.get("hibernate.connection.handling_mode"));
        if (specifiedHandlingMode != null) {
            return specifiedHandlingMode;
        }
        return serviceRegistry.requireService(TransactionCoordinatorBuilder.class).getDefaultConnectionHandlingMode();
    }
    
    private static FormatMapper determineJsonFormatMapper(final Object setting, final StrategySelector strategySelector) {
        return strategySelector.resolveDefaultableStrategy(FormatMapper.class, setting, () -> {
            final FormatMapper jsonJacksonFormatMapper = JacksonIntegration.getJsonJacksonFormatMapperOrNull();
            if (jsonJacksonFormatMapper != null) {
                return jsonJacksonFormatMapper;
            }
            else {
                return JakartaJsonIntegration.getJakartaJsonBFormatMapperOrNull();
            }
        });
    }
    
    private static FormatMapper determineXmlFormatMapper(final Object setting, final StrategySelector strategySelector) {
        return strategySelector.resolveDefaultableStrategy(FormatMapper.class, setting, () -> {
            final FormatMapper jacksonFormatMapper = JacksonIntegration.getXMLJacksonFormatMapperOrNull();
            if (jacksonFormatMapper != null) {
                return jacksonFormatMapper;
            }
            else {
                return new JaxbXmlFormatMapper();
            }
        });
    }
    
    @Override
    public String getUuid() {
        return this.uuid;
    }
    
    @Override
    public StandardServiceRegistry getServiceRegistry() {
        return this.serviceRegistry;
    }
    
    @Override
    public boolean isJpaBootstrap() {
        return this.jpaBootstrap;
    }
    
    @Override
    public boolean isJtaTransactionAccessEnabled() {
        return this.jtaTransactionAccessEnabled;
    }
    
    @Override
    public boolean isAllowRefreshDetachedEntity() {
        return this.allowRefreshDetachedEntity;
    }
    
    @Override
    public boolean isAllowOutOfTransactionUpdateOperations() {
        return this.allowOutOfTransactionUpdateOperations;
    }
    
    @Override
    public boolean isReleaseResourcesOnCloseEnabled() {
        return this.releaseResourcesOnCloseEnabled;
    }
    
    @Override
    public Object getBeanManagerReference() {
        return this.beanManagerReference;
    }
    
    @Override
    public Object getValidatorFactoryReference() {
        return this.validatorFactoryReference;
    }
    
    @Override
    public String getSessionFactoryName() {
        return this.sessionFactoryName;
    }
    
    @Override
    public boolean isSessionFactoryNameAlsoJndiName() {
        return this.sessionFactoryNameAlsoJndiName;
    }
    
    @Override
    public boolean isFlushBeforeCompletionEnabled() {
        return this.flushBeforeCompletionEnabled;
    }
    
    @Override
    public boolean isAutoCloseSessionEnabled() {
        return this.autoCloseSessionEnabled;
    }
    
    @Override
    public boolean isStatisticsEnabled() {
        return this.statisticsEnabled;
    }
    
    @Override
    public Interceptor getInterceptor() {
        return (this.interceptor == null) ? EmptyInterceptor.INSTANCE : this.interceptor;
    }
    
    @Override
    public Supplier<? extends Interceptor> getStatelessInterceptorImplementorSupplier() {
        return this.statelessInterceptorSupplier;
    }
    
    @Override
    public HqlTranslator getCustomHqlTranslator() {
        return this.hqlTranslator;
    }
    
    @Override
    public SqmTranslatorFactory getCustomSqmTranslatorFactory() {
        return this.sqmTranslatorFactory;
    }
    
    @Override
    public SqmMultiTableMutationStrategy getCustomSqmMultiTableMutationStrategy() {
        return this.sqmMultiTableMutationStrategy;
    }
    
    @Override
    public SqmMultiTableInsertStrategy getCustomSqmMultiTableInsertStrategy() {
        return this.sqmMultiTableInsertStrategy;
    }
    
    @Override
    public boolean isUseOfJdbcNamedParametersEnabled() {
        return this.useOfJdbcNamedParametersEnabled;
    }
    
    @Override
    public SqmFunctionRegistry getCustomSqmFunctionRegistry() {
        return this.sqmFunctionRegistry;
    }
    
    @Override
    public StatementInspector getStatementInspector() {
        return this.statementInspector;
    }
    
    @Override
    public SessionFactoryObserver[] getSessionFactoryObservers() {
        return this.sessionFactoryObserverList.toArray(new SessionFactoryObserver[0]);
    }
    
    @Override
    public BaselineSessionEventsListenerBuilder getBaselineSessionEventsListenerBuilder() {
        return this.baselineSessionEventsListenerBuilder;
    }
    
    @Override
    public boolean isIdentifierRollbackEnabled() {
        return this.identifierRollbackEnabled;
    }
    
    @Override
    public boolean isCheckNullability() {
        return this.checkNullability;
    }
    
    @Override
    public boolean isInitializeLazyStateOutsideTransactionsEnabled() {
        return this.initializeLazyStateOutsideTransactions;
    }
    
    @Override
    public TempTableDdlTransactionHandling getTempTableDdlTransactionHandling() {
        return this.tempTableDdlTransactionHandling;
    }
    
    @Override
    public BatchFetchStyle getBatchFetchStyle() {
        return this.batchFetchStyle;
    }
    
    @Override
    public boolean isDelayBatchFetchLoaderCreationsEnabled() {
        return this.delayBatchFetchLoaderCreations;
    }
    
    @Override
    public int getDefaultBatchFetchSize() {
        return this.defaultBatchFetchSize;
    }
    
    @Override
    public Integer getMaximumFetchDepth() {
        return this.maximumFetchDepth;
    }
    
    @Override
    public boolean isSubselectFetchEnabled() {
        return this.subselectFetchEnabled;
    }
    
    @Override
    public NullPrecedence getDefaultNullPrecedence() {
        return this.defaultNullPrecedence;
    }
    
    @Override
    public boolean isOrderUpdatesEnabled() {
        return this.orderUpdatesEnabled;
    }
    
    @Override
    public boolean isOrderInsertsEnabled() {
        return this.orderInsertsEnabled;
    }
    
    @Override
    public boolean isMultiTenancyEnabled() {
        return this.multiTenancyEnabled;
    }
    
    @Override
    public CurrentTenantIdentifierResolver<Object> getCurrentTenantIdentifierResolver() {
        return this.currentTenantIdentifierResolver;
    }
    
    @Override
    public boolean isJtaTrackByThread() {
        return this.jtaTrackByThread;
    }
    
    @Override
    public boolean isNamedQueryStartupCheckingEnabled() {
        return this.namedQueryStartupCheckingEnabled;
    }
    
    @Override
    public boolean isSecondLevelCacheEnabled() {
        return this.secondLevelCacheEnabled;
    }
    
    @Override
    public boolean isQueryCacheEnabled() {
        return this.queryCacheEnabled;
    }
    
    @Override
    public CacheLayout getQueryCacheLayout() {
        return this.queryCacheLayout;
    }
    
    @Override
    public TimestampsCacheFactory getTimestampsCacheFactory() {
        return this.timestampsCacheFactory;
    }
    
    @Override
    public String getCacheRegionPrefix() {
        return this.cacheRegionPrefix;
    }
    
    @Override
    public boolean isMinimalPutsEnabled() {
        return this.minimalPutsEnabled;
    }
    
    @Override
    public boolean isStructuredCacheEntriesEnabled() {
        return this.structuredCacheEntriesEnabled;
    }
    
    @Override
    public boolean isDirectReferenceCacheEntriesEnabled() {
        return this.directReferenceCacheEntriesEnabled;
    }
    
    @Override
    public boolean isAutoEvictCollectionCache() {
        return this.autoEvictCollectionCache;
    }
    
    @Override
    public SchemaAutoTooling getSchemaAutoTooling() {
        return this.schemaAutoTooling;
    }
    
    @Override
    public int getJdbcBatchSize() {
        return this.jdbcBatchSize;
    }
    
    @Override
    public boolean isJdbcBatchVersionedData() {
        return this.jdbcBatchVersionedData;
    }
    
    @Override
    public boolean isScrollableResultSetsEnabled() {
        return this.scrollableResultSetsEnabled;
    }
    
    @Override
    public boolean isGetGeneratedKeysEnabled() {
        return this.getGeneratedKeysEnabled;
    }
    
    @Override
    public Integer getJdbcFetchSize() {
        return this.jdbcFetchSize;
    }
    
    @Override
    public PhysicalConnectionHandlingMode getPhysicalConnectionHandlingMode() {
        return this.connectionHandlingMode;
    }
    
    @Override
    public void setCheckNullability(final boolean enabled) {
        this.checkNullability = enabled;
    }
    
    @Override
    public boolean doesConnectionProviderDisableAutoCommit() {
        return this.connectionProviderDisablesAutoCommit;
    }
    
    @Override
    public boolean isCommentsEnabled() {
        return this.commentsEnabled;
    }
    
    @Override
    public CustomEntityDirtinessStrategy getCustomEntityDirtinessStrategy() {
        return this.customEntityDirtinessStrategy;
    }
    
    @Override
    public EntityNameResolver[] getEntityNameResolvers() {
        return this.entityNameResolvers.toArray(new EntityNameResolver[0]);
    }
    
    @Override
    public EntityNotFoundDelegate getEntityNotFoundDelegate() {
        return this.entityNotFoundDelegate;
    }
    
    @Override
    public Map<String, SqmFunctionDescriptor> getCustomSqlFunctionMap() {
        return (this.sqlFunctions == null) ? Collections.emptyMap() : this.sqlFunctions;
    }
    
    @Override
    public boolean isPreferUserTransaction() {
        return this.preferUserTransaction;
    }
    
    @Override
    public TimeZone getJdbcTimeZone() {
        return this.jdbcTimeZone;
    }
    
    @Override
    public ValueHandlingMode getCriteriaValueHandlingMode() {
        return this.criteriaValueHandlingMode;
    }
    
    @Override
    public boolean isCriteriaCopyTreeEnabled() {
        return this.criteriaCopyTreeEnabled;
    }
    
    @Override
    public boolean getNativeJdbcParametersIgnored() {
        return this.nativeJdbcParametersIgnored;
    }
    
    @Override
    public ImmutableEntityUpdateQueryHandlingMode getImmutableEntityUpdateQueryHandlingMode() {
        return this.immutableEntityUpdateQueryHandlingMode;
    }
    
    @Override
    public String getDefaultCatalog() {
        return this.defaultCatalog;
    }
    
    @Override
    public String getDefaultSchema() {
        return this.defaultSchema;
    }
    
    @Override
    public boolean isFailOnPaginationOverCollectionFetchEnabled() {
        return this.failOnPaginationOverCollectionFetchEnabled;
    }
    
    @Override
    public boolean inClauseParameterPaddingEnabled() {
        return this.inClauseParameterPaddingEnabled;
    }
    
    @Override
    public boolean isPortableIntegerDivisionEnabled() {
        return this.portableIntegerDivisionEnabled;
    }
    
    @Override
    public JpaCompliance getJpaCompliance() {
        return this.jpaCompliance;
    }
    
    @Override
    public int getQueryStatisticsMaxSize() {
        return this.queryStatisticsMaxSize;
    }
    
    @Override
    public boolean areJPACallbacksEnabled() {
        return this.callbacksEnabled;
    }
    
    @Override
    public boolean isCollectionsInDefaultFetchGroupEnabled() {
        return this.collectionsInDefaultFetchGroupEnabled;
    }
    
    @Override
    public boolean isUnownedAssociationTransientCheck() {
        return this.UnownedAssociationTransientCheck;
    }
    
    @Override
    public int getPreferredSqlTypeCodeForBoolean() {
        return this.preferredSqlTypeCodeForBoolean;
    }
    
    @Override
    public int getPreferredSqlTypeCodeForDuration() {
        return this.preferredSqlTypeCodeForDuration;
    }
    
    @Override
    public int getPreferredSqlTypeCodeForUuid() {
        return this.preferredSqlTypeCodeForUuid;
    }
    
    @Override
    public int getPreferredSqlTypeCodeForInstant() {
        return this.preferredSqlTypeCodeForInstant;
    }
    
    @Override
    public int getPreferredSqlTypeCodeForArray() {
        return this.preferredSqlTypeCodeForArray;
    }
    
    @Override
    public TimeZoneStorageStrategy getDefaultTimeZoneStorageStrategy() {
        return this.defaultTimeZoneStorageStrategy;
    }
    
    @Override
    public boolean isPreferJavaTimeJdbcTypesEnabled() {
        return this.preferJavaTimeJdbcTypes;
    }
    
    @Override
    public boolean isPreferNativeEnumTypesEnabled() {
        return this.preferNativeEnumTypes;
    }
    
    @Override
    public FormatMapper getJsonFormatMapper() {
        return this.jsonFormatMapper;
    }
    
    @Override
    public FormatMapper getXmlFormatMapper() {
        return this.xmlFormatMapper;
    }
    
    @Override
    public boolean isPassProcedureParameterNames() {
        return this.passProcedureParameterNames;
    }
    
    public void applyBeanManager(final Object beanManager) {
        this.beanManagerReference = beanManager;
    }
    
    public void applyValidatorFactory(final Object validatorFactory) {
        this.validatorFactoryReference = validatorFactory;
    }
    
    public void applyJsonFormatMapper(final FormatMapper jsonFormatMapper) {
        this.jsonFormatMapper = jsonFormatMapper;
    }
    
    public void applyXmlFormatMapper(final FormatMapper xmlFormatMapper) {
        this.xmlFormatMapper = xmlFormatMapper;
    }
    
    public void applySessionFactoryName(final String sessionFactoryName) {
        this.sessionFactoryName = sessionFactoryName;
    }
    
    public void enableSessionFactoryNameAsJndiName(final boolean isJndiName) {
        this.sessionFactoryNameAlsoJndiName = isJndiName;
    }
    
    public void enableSessionAutoClosing(final boolean autoClosingEnabled) {
        this.autoCloseSessionEnabled = autoClosingEnabled;
    }
    
    public void enableSessionAutoFlushing(final boolean flushBeforeCompletionEnabled) {
        this.flushBeforeCompletionEnabled = flushBeforeCompletionEnabled;
    }
    
    public void enableJtaTrackingByThread(final boolean enabled) {
        this.jtaTrackByThread = enabled;
    }
    
    public void enablePreferUserTransaction(final boolean preferUserTransaction) {
        this.preferUserTransaction = preferUserTransaction;
    }
    
    public void enableStatisticsSupport(final boolean enabled) {
        this.statisticsEnabled = enabled;
    }
    
    public void addSessionFactoryObservers(final SessionFactoryObserver... observers) {
        Collections.addAll(this.sessionFactoryObserverList, observers);
    }
    
    public void applyInterceptor(final Interceptor interceptor) {
        this.interceptor = interceptor;
    }
    
    public void applyStatelessInterceptor(final Class<? extends Interceptor> statelessInterceptorClass) {
        this.applyStatelessInterceptorSupplier(() -> {
            try {
                return (Interceptor)statelessInterceptorClass.newInstance();
            }
            catch (final InstantiationException | IllegalAccessException e) {
                new HibernateException(String.format("Could not supply stateless Interceptor of class %s", statelessInterceptorClass.getName()), e);
                throw;
            }
        });
    }
    
    public void applyStatelessInterceptorSupplier(final Supplier<? extends Interceptor> statelessInterceptorSupplier) {
        this.statelessInterceptorSupplier = statelessInterceptorSupplier;
    }
    
    public void applySqmFunctionRegistry(final SqmFunctionRegistry sqmFunctionRegistry) {
        this.sqmFunctionRegistry = sqmFunctionRegistry;
    }
    
    public void applyStatementInspector(final StatementInspector statementInspector) {
        this.statementInspector = statementInspector;
    }
    
    public void applyCustomEntityDirtinessStrategy(final CustomEntityDirtinessStrategy strategy) {
        this.customEntityDirtinessStrategy = strategy;
    }
    
    public void addEntityNameResolvers(final EntityNameResolver... entityNameResolvers) {
        Collections.addAll(this.entityNameResolvers, entityNameResolvers);
    }
    
    public void applyEntityNotFoundDelegate(final EntityNotFoundDelegate entityNotFoundDelegate) {
        this.entityNotFoundDelegate = entityNotFoundDelegate;
    }
    
    public void enableIdentifierRollbackSupport(final boolean enabled) {
        this.identifierRollbackEnabled = enabled;
    }
    
    public void enableNullabilityChecking(final boolean enabled) {
        this.checkNullability = enabled;
    }
    
    public void allowLazyInitializationOutsideTransaction(final boolean enabled) {
        this.initializeLazyStateOutsideTransactions = enabled;
    }
    
    public void applyTempTableDdlTransactionHandling(final TempTableDdlTransactionHandling handling) {
        this.tempTableDdlTransactionHandling = handling;
    }
    
    @Deprecated(since = "6.0")
    public void applyBatchFetchStyle(final BatchFetchStyle style) {
        this.batchFetchStyle = style;
    }
    
    public void applyDelayedEntityLoaderCreations(final boolean delay) {
        this.delayBatchFetchLoaderCreations = delay;
    }
    
    public void applyDefaultBatchFetchSize(final int size) {
        this.defaultBatchFetchSize = size;
    }
    
    public void applyMaximumFetchDepth(final int depth) {
        this.maximumFetchDepth = depth;
    }
    
    public void applySubselectFetchEnabled(final boolean subselectFetchEnabled) {
        this.subselectFetchEnabled = subselectFetchEnabled;
    }
    
    public void applyDefaultNullPrecedence(final NullPrecedence nullPrecedence) {
        this.defaultNullPrecedence = nullPrecedence;
    }
    
    public void enableOrderingOfInserts(final boolean enabled) {
        this.orderInsertsEnabled = enabled;
    }
    
    public void enableOrderingOfUpdates(final boolean enabled) {
        this.orderUpdatesEnabled = enabled;
    }
    
    public void applyMultiTenancy(final boolean enabled) {
        this.multiTenancyEnabled = enabled;
    }
    
    public void applyCurrentTenantIdentifierResolver(final CurrentTenantIdentifierResolver<?> resolver) {
        this.currentTenantIdentifierResolver = (CurrentTenantIdentifierResolver<Object>)resolver;
    }
    
    public void enableNamedQueryCheckingOnStartup(final boolean enabled) {
        this.namedQueryStartupCheckingEnabled = enabled;
    }
    
    public void enableSecondLevelCacheSupport(final boolean enabled) {
        this.secondLevelCacheEnabled = enabled;
    }
    
    public void enableQueryCacheSupport(final boolean enabled) {
        this.queryCacheEnabled = enabled;
    }
    
    public void applyQueryCacheLayout(final CacheLayout queryCacheLayout) {
        this.queryCacheLayout = queryCacheLayout;
    }
    
    public void applyTimestampsCacheFactory(final TimestampsCacheFactory factory) {
        this.timestampsCacheFactory = factory;
    }
    
    public void applyCacheRegionPrefix(final String prefix) {
        this.cacheRegionPrefix = prefix;
    }
    
    public void enableMinimalPuts(final boolean enabled) {
        this.minimalPutsEnabled = enabled;
    }
    
    public void enabledStructuredCacheEntries(final boolean enabled) {
        this.structuredCacheEntriesEnabled = enabled;
    }
    
    public void allowDirectReferenceCacheEntries(final boolean enabled) {
        this.directReferenceCacheEntriesEnabled = enabled;
    }
    
    public void enableAutoEvictCollectionCaches(final boolean enabled) {
        this.autoEvictCollectionCache = enabled;
    }
    
    public void applyJdbcBatchSize(final int size) {
        this.jdbcBatchSize = size;
    }
    
    public void enableJdbcBatchingForVersionedEntities(final boolean enabled) {
        this.jdbcBatchVersionedData = enabled;
    }
    
    public void enableScrollableResultSupport(final boolean enabled) {
        this.scrollableResultSetsEnabled = enabled;
    }
    
    public void enableGeneratedKeysSupport(final boolean enabled) {
        this.getGeneratedKeysEnabled = enabled;
    }
    
    public void applyJdbcFetchSize(final int size) {
        this.jdbcFetchSize = size;
    }
    
    public void applyConnectionHandlingMode(final PhysicalConnectionHandlingMode mode) {
        this.connectionHandlingMode = mode;
    }
    
    public void applyConnectionProviderDisablesAutoCommit(final boolean providerDisablesAutoCommit) {
        this.connectionProviderDisablesAutoCommit = providerDisablesAutoCommit;
    }
    
    public void enableCommentsSupport(final boolean enabled) {
        this.commentsEnabled = enabled;
    }
    
    public void applySqlFunction(final String registrationName, final SqmFunctionDescriptor sqlFunction) {
        if (this.sqlFunctions == null) {
            this.sqlFunctions = new HashMap<String, SqmFunctionDescriptor>();
        }
        this.sqlFunctions.put(registrationName, sqlFunction);
    }
    
    public void allowOutOfTransactionUpdateOperations(final boolean allow) {
        this.allowOutOfTransactionUpdateOperations = allow;
    }
    
    public void enableReleaseResourcesOnClose(final boolean enable) {
        this.releaseResourcesOnCloseEnabled = enable;
    }
    
    public void enableJpaQueryCompliance(final boolean enabled) {
        this.mutableJpaCompliance().setQueryCompliance(enabled);
    }
    
    private MutableJpaCompliance mutableJpaCompliance() {
        if (!(this.jpaCompliance instanceof MutableJpaCompliance)) {
            throw new IllegalStateException("JpaCompliance is no longer mutable");
        }
        return (MutableJpaCompliance)this.jpaCompliance;
    }
    
    public void enableJpaTransactionCompliance(final boolean enabled) {
        this.mutableJpaCompliance().setTransactionCompliance(enabled);
    }
    
    public void enableJpaListCompliance(final boolean enabled) {
        this.mutableJpaCompliance().setListCompliance(enabled);
    }
    
    public void enableJpaCascadeCompliance(final boolean enabled) {
        this.mutableJpaCompliance().setCascadeCompliance(enabled);
    }
    
    public void enableJpaClosedCompliance(final boolean enabled) {
        this.mutableJpaCompliance().setClosedCompliance(enabled);
    }
    
    public void enableJpaProxyCompliance(final boolean enabled) {
        this.mutableJpaCompliance().setProxyCompliance(enabled);
    }
    
    public void enableJpaCachingCompliance(final boolean enabled) {
        this.mutableJpaCompliance().setCachingCompliance(enabled);
    }
    
    public void enableJpaOrderByMappingCompliance(final boolean enabled) {
        this.mutableJpaCompliance().setOrderByMappingCompliance(enabled);
    }
    
    public void enableGeneratorNameScopeCompliance(final boolean enabled) {
        this.mutableJpaCompliance().setGeneratorNameScopeCompliance(enabled);
    }
    
    public void enableCollectionInDefaultFetchGroup(final boolean enabled) {
        this.collectionsInDefaultFetchGroupEnabled = enabled;
    }
    
    public void disableRefreshDetachedEntity() {
        this.allowRefreshDetachedEntity = false;
    }
    
    public void disableJtaTransactionAccess() {
        this.jtaTransactionAccessEnabled = false;
    }
    
    public SessionFactoryOptions buildOptions() {
        if (this.jpaCompliance instanceof MutableJpaCompliance) {
            this.jpaCompliance = this.mutableJpaCompliance().immutableCopy();
        }
        return this;
    }
    
    static {
        log = CoreLogging.messageLogger(SessionFactoryOptionsBuilder.class);
    }
}

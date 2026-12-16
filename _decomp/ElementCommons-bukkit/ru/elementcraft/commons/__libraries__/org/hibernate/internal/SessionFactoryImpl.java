// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.internal.ExceptionMapperLegacyJpaImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.backend.jta.internal.synchronization.ExceptionMapper;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionEventListener;
import java.util.TimeZone;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.StatementInspector;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import java.lang.invoke.SerializedLambda;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EntityManager;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaBuilder;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Metamodel;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.stat.Statistics;
import ru.elementcraft.commons.__libraries__.org.hibernate.Cache;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.RootGraph;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.HibernateCriteriaBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.config.ConfigurationHelper;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import ru.elementcraft.commons.__libraries__.org.hibernate.CustomEntityDirtinessStrategy;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.EntityNotFoundDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.spi.JpaMetamodelImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.org.hibernate.context.internal.ManagedSessionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.context.internal.ThreadLocalSessionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.context.internal.JTASessionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.spi.JtaPlatform;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.IdentifierGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.UnknownFilterException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.NamedQueryMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.NamedObjectRepository;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.spi.NamedSqmQueryMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmQueryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sql.spi.NativeQueryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryImplementor;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.PersistenceException;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.spi.ProcedureCallImplementor;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Query;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.spi.JdbcConnectionAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.metadata.CollectionMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import javax.naming.RefAddr;
import javax.naming.StringRefAddr;
import javax.naming.Reference;
import ru.elementcraft.commons.__libraries__.org.hibernate.Interceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.LazyInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.HibernateProxy;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.RootGraphImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.MetamodelImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.TransactionCoordinatorBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionBuilderImplementor;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.SynchronizationType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EntityGraph;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.factory.IdentifierGeneratorFactory;
import java.sql.Connection;
import ru.elementcraft.commons.__libraries__.org.hibernate.StatelessSession;
import ru.elementcraft.commons.__libraries__.org.hibernate.Session;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionImplementor;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.cfg.spi.DomainDataRegionConfig;
import java.util.Collections;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.AccessType;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.cfg.internal.DomainDataRegionConfigImpl;
import java.util.concurrent.ConcurrentHashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.PhysicalConnectionHandlingMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.FlushMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.context.spi.CurrentTenantIdentifierResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.cfgxml.spi.CfgXmlAccessService;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.config.spi.ConfigurationService;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.integrator.spi.Integrator;
import ru.elementcraft.commons.__libraries__.org.hibernate.integrator.spi.IntegratorService;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.SessionFactoryServiceRegistryFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.internal.SqlStringGenerationContextImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.KeyValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.SimpleValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.Configurable;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.RootClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.RuntimeModelCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.DeprecationLogger;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.SessionFactoryBasedWrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.RuntimeMetamodels;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.MappingMetamodelImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal.MappingMetamodelImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.internal.RuntimeMetamodelsImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.internal.QueryEngineImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionFactoryObserver;
import ru.elementcraft.commons.__libraries__.org.hibernate.relational.internal.SchemaManagerImpl;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.internal.PersistenceUnitUtilImpl;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.BootstrapContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.stat.spi.StatisticsImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.relational.SchemaManager;
import ru.elementcraft.commons.__libraries__.org.hibernate.EntityNameResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.StatelessSessionBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.profile.FetchProfile;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.FilterDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.Generator;
import ru.elementcraft.commons.__libraries__.org.hibernate.context.spi.CurrentSessionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryEngine;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.CacheImplementor;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.PersistenceUnitUtil;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.RuntimeMetamodelsImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.SqlStringGenerationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcServices;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventEngine;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.SessionFactoryServiceRegistry;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.SessionFactoryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;

public class SessionFactoryImpl extends QueryParameterBindingTypeResolverImpl implements SessionFactoryImplementor
{
    private static final CoreMessageLogger LOG;
    private final String name;
    private final String uuid;
    private transient volatile Status status;
    private final transient SessionFactoryObserverChain observer;
    private final transient SessionFactoryOptions sessionFactoryOptions;
    private final transient Map<String, Object> settings;
    private final transient SessionFactoryServiceRegistry serviceRegistry;
    private final transient EventEngine eventEngine;
    private final transient JdbcServices jdbcServices;
    private final transient SqlStringGenerationContext sqlStringGenerationContext;
    private final transient RuntimeMetamodelsImplementor runtimeMetamodels;
    private final PersistenceUnitUtil jpaPersistenceUnitUtil;
    private final transient CacheImplementor cacheAccess;
    private final transient QueryEngine queryEngine;
    private final transient CurrentSessionContext currentSessionContext;
    private final transient Map<String, Generator> identifierGenerators;
    private final transient Map<String, FilterDefinition> filters;
    private final transient Collection<FilterDefinition> autoEnabledFilters;
    private final transient Map<String, FetchProfile> fetchProfiles;
    private final transient JavaType<Object> tenantIdentifierJavaType;
    private final transient FastSessionServices fastSessionServices;
    private final transient WrapperOptions wrapperOptions;
    private final transient SessionBuilderImpl defaultSessionOpenOptions;
    private final transient SessionBuilderImpl temporarySessionOpenOptions;
    private final transient StatelessSessionBuilder defaultStatelessOptions;
    private final transient EntityNameResolver entityNameResolver;
    private final transient SchemaManager schemaManager;
    private transient StatisticsImplementor statistics;
    
    @Deprecated(since = "6.2", forRemoval = true)
    public SessionFactoryImpl(final MetadataImplementor bootMetamodel, final SessionFactoryOptions options) {
        this(bootMetamodel, options, bootMetamodel.getTypeConfiguration().getMetadataBuildingContext().getBootstrapContext());
    }
    
    public SessionFactoryImpl(final MetadataImplementor bootMetamodel, final SessionFactoryOptions options, final BootstrapContext bootstrapContext) {
        this.status = Status.OPEN;
        this.observer = new SessionFactoryObserverChain();
        this.autoEnabledFilters = new HashSet<FilterDefinition>();
        SessionFactoryImpl.LOG.debug("Building session factory");
        final TypeConfiguration typeConfiguration = bootstrapContext.getTypeConfiguration();
        this.sessionFactoryOptions = options;
        this.serviceRegistry = getServiceRegistry(options, this);
        this.eventEngine = new EventEngine(bootMetamodel, this);
        bootMetamodel.initSessionFactory(this);
        this.name = getSessionFactoryName(options, this.serviceRegistry);
        this.uuid = options.getUuid();
        this.jdbcServices = this.serviceRegistry.requireService(JdbcServices.class);
        this.maskOutSensitiveInformation(this.settings = getSettings(options, this.serviceRegistry));
        this.deprecationCheck(this.settings);
        SessionFactoryImpl.LOG.debugf("Instantiating SessionFactory with settings: %s", this.settings);
        this.logIfEmptyCompositesEnabled(this.settings);
        this.sqlStringGenerationContext = createSqlStringGenerationContext(bootMetamodel, options, this.jdbcServices);
        this.cacheAccess = this.serviceRegistry.getService(CacheImplementor.class);
        this.jpaPersistenceUnitUtil = new PersistenceUnitUtilImpl(this);
        for (final SessionFactoryObserver sessionFactoryObserver : options.getSessionFactoryObservers()) {
            this.observer.addObserver(sessionFactoryObserver);
        }
        this.filters = new HashMap<String, FilterDefinition>(bootMetamodel.getFilterDefinitions());
        SessionFactoryImpl.LOG.debugf("Session factory constructed with filter configurations : %s", this.filters);
        final FilterDefinition tenantFilter = this.filters.get("_tenantId");
        if (tenantFilter == null) {
            this.tenantIdentifierJavaType = options.getDefaultTenantIdentifierJavaType();
        }
        else {
            final JdbcMapping jdbcMapping = tenantFilter.getParameterJdbcMapping("tenantId");
            assert jdbcMapping != null;
            this.tenantIdentifierJavaType = jdbcMapping.getJavaTypeDescriptor();
        }
        for (final Map.Entry<String, FilterDefinition> filterEntry : this.filters.entrySet()) {
            if (filterEntry.getValue().isAutoEnabled()) {
                this.autoEnabledFilters.add(filterEntry.getValue());
            }
        }
        this.entityNameResolver = new CoordinatingEntityNameResolver(this, this.getInterceptor());
        this.schemaManager = new SchemaManagerImpl(this, bootMetamodel);
        final IntegratorObserver integratorObserver = new IntegratorObserver();
        this.observer.addObserver(integratorObserver);
        try {
            this.integrate(bootMetamodel, bootstrapContext, integratorObserver);
            this.identifierGenerators = createGenerators(this.jdbcServices, this.sqlStringGenerationContext, bootMetamodel, bootstrapContext);
            bootMetamodel.orderColumns(false);
            bootMetamodel.validate();
            this.primeSecondLevelCacheRegions(bootMetamodel);
            this.queryEngine = QueryEngineImpl.from(this, bootMetamodel);
            final RuntimeMetamodelsImpl runtimeMetamodelsImpl = new RuntimeMetamodelsImpl();
            this.runtimeMetamodels = runtimeMetamodelsImpl;
            final MappingMetamodelImpl mappingMetamodelImpl = new MappingMetamodelImpl(typeConfiguration, this.serviceRegistry);
            runtimeMetamodelsImpl.setMappingMetamodel(mappingMetamodelImpl);
            this.fastSessionServices = new FastSessionServices(this);
            this.initializeMappingModel(mappingMetamodelImpl, bootstrapContext, bootMetamodel, options);
            runtimeMetamodelsImpl.setJpaMetamodel(mappingMetamodelImpl.getJpaMetamodel());
            this.fetchProfiles = FetchProfileHelper.getFetchProfiles(bootMetamodel, this.runtimeMetamodels);
            this.defaultSessionOpenOptions = this.createDefaultSessionOpenOptionsIfPossible();
            this.temporarySessionOpenOptions = ((this.defaultSessionOpenOptions == null) ? null : this.buildTemporarySessionOpenOptions());
            this.defaultStatelessOptions = ((this.defaultSessionOpenOptions == null) ? null : this.withStatelessOptions());
            this.wrapperOptions = new SessionFactoryBasedWrapperOptions(this);
            this.currentSessionContext = this.buildCurrentSessionContext();
            typeConfiguration.scope(this);
            this.observer.sessionFactoryCreated(this);
            bootstrapContext.getReflectionManager().reset();
        }
        catch (final Exception e) {
            this.disintegrate(e, integratorObserver);
            try {
                this.close();
            }
            catch (final Exception closeException) {
                SessionFactoryImpl.LOG.debugf("Eating error closing the SessionFactory after a failed attempt to start it", new Object[0]);
            }
            throw e;
        }
        SessionFactoryImpl.LOG.debug("Instantiated SessionFactory");
    }
    
    private void deprecationCheck(final Map<String, Object> settings) {
        for (final String s2 : settings.keySet()) {
            final String s = s2;
            switch (s2) {
                case "hibernate.hql.bulk_id_strategy.global_temporary.create_tables": {
                    DeprecationLogger.DEPRECATION_LOGGER.deprecatedSetting("hibernate.hql.bulk_id_strategy.global_temporary.create_tables", "hibernate.query.mutation_strategy.global_temporary.create_tables");
                }
                case "hibernate.hql.bulk_id_strategy.global_temporary.drop_tables": {
                    DeprecationLogger.DEPRECATION_LOGGER.deprecatedSetting("hibernate.hql.bulk_id_strategy.global_temporary.drop_tables", "hibernate.query.mutation_strategy.global_temporary.drop_tables");
                }
                case "hibernate.hql.bulk_id_strategy.persistent.create_tables": {
                    DeprecationLogger.DEPRECATION_LOGGER.deprecatedSetting("hibernate.hql.bulk_id_strategy.persistent.create_tables", "hibernate.query.mutation_strategy.persistent.create_tables");
                }
                case "hibernate.hql.bulk_id_strategy.persistent.drop_tables": {
                    DeprecationLogger.DEPRECATION_LOGGER.deprecatedSetting("hibernate.hql.bulk_id_strategy.persistent.drop_tables", "hibernate.query.mutation_strategy.persistent.drop_tables");
                }
                case "hibernate.hql.bulk_id_strategy.persistent.schema": {
                    DeprecationLogger.DEPRECATION_LOGGER.deprecatedSetting("hibernate.hql.bulk_id_strategy.persistent.schema", "hibernate.query.mutation_strategy.persistent.schema");
                }
                case "hibernate.hql.bulk_id_strategy.persistent.catalog": {
                    DeprecationLogger.DEPRECATION_LOGGER.deprecatedSetting("hibernate.hql.bulk_id_strategy.persistent.catalog", "hibernate.query.mutation_strategy.persistent.catalog");
                }
                case "hibernate.hql.bulk_id_strategy.local_temporary.drop_tables": {
                    DeprecationLogger.DEPRECATION_LOGGER.deprecatedSetting("hibernate.hql.bulk_id_strategy.local_temporary.drop_tables", "hibernate.query.mutation_strategy.local_temporary.drop_tables");
                    continue;
                }
            }
        }
    }
    
    private void initializeMappingModel(final MappingMetamodelImpl mappingMetamodelImpl, final BootstrapContext bootstrapContext, final MetadataImplementor bootMetamodel, final SessionFactoryOptions options) {
        final TypeConfiguration typeConfiguration = mappingMetamodelImpl.getTypeConfiguration();
        mappingMetamodelImpl.finishInitialization(this.runtimeModelCreationContext(bootstrapContext, bootMetamodel, mappingMetamodelImpl, typeConfiguration, options));
    }
    
    private RuntimeModelCreationContext runtimeModelCreationContext(final BootstrapContext bootstrapContext, final MetadataImplementor bootMetamodel, final MappingMetamodelImplementor mappingMetamodel, final TypeConfiguration typeConfiguration, final SessionFactoryOptions options) {
        return new RuntimeModelCreationContext() {
            @Override
            public BootstrapContext getBootstrapContext() {
                return bootstrapContext;
            }
            
            @Override
            public SessionFactoryImplementor getSessionFactory() {
                return SessionFactoryImpl.this;
            }
            
            @Override
            public MetadataImplementor getBootModel() {
                return bootMetamodel;
            }
            
            @Override
            public MappingMetamodelImplementor getDomainModel() {
                return mappingMetamodel;
            }
            
            @Override
            public CacheImplementor getCache() {
                return SessionFactoryImpl.this.cacheAccess;
            }
            
            @Override
            public Map<String, Object> getSettings() {
                return SessionFactoryImpl.this.settings;
            }
            
            @Override
            public Dialect getDialect() {
                return SessionFactoryImpl.this.jdbcServices.getDialect();
            }
            
            @Override
            public SqmFunctionRegistry getFunctionRegistry() {
                return SessionFactoryImpl.this.queryEngine.getSqmFunctionRegistry();
            }
            
            @Override
            public TypeConfiguration getTypeConfiguration() {
                return typeConfiguration;
            }
            
            @Override
            public SessionFactoryOptions getSessionFactoryOptions() {
                return options;
            }
            
            @Override
            public JdbcServices getJdbcServices() {
                return SessionFactoryImpl.this.jdbcServices;
            }
            
            @Override
            public SqlStringGenerationContext getSqlStringGenerationContext() {
                return SessionFactoryImpl.this.sqlStringGenerationContext;
            }
            
            @Override
            public ServiceRegistry getServiceRegistry() {
                return SessionFactoryImpl.this.serviceRegistry;
            }
        };
    }
    
    private static Map<String, Generator> createGenerators(final JdbcServices jdbcServices, final SqlStringGenerationContext sqlStringGenerationContext, final MetadataImplementor bootMetamodel, final BootstrapContext bootstrapContext) {
        final Map<String, Generator> generators = new HashMap<String, Generator>();
        bootMetamodel.getEntityBindings().stream().filter(model -> !model.isInherited()).forEach(model -> {
            final KeyValue id = model.getIdentifier();
            final Generator generator = id.createGenerator(bootstrapContext.getIdentifierGeneratorFactory(), jdbcServices.getJdbcEnvironment().getDialect(), (RootClass)model);
            if (generator instanceof Configurable) {
                final Configurable identifierGenerator = (Configurable)generator;
                identifierGenerator.initialize(sqlStringGenerationContext);
            }
            if (generator.allowAssignedIdentifiers() && id instanceof SimpleValue) {
                final SimpleValue simpleValue = (SimpleValue)id;
                if (simpleValue.getNullValue() == null) {
                    simpleValue.setNullValue("undefined");
                }
            }
            generators.put(model.getEntityName(), generator);
            return;
        });
        return generators;
    }
    
    private static SqlStringGenerationContext createSqlStringGenerationContext(final MetadataImplementor bootMetamodel, final SessionFactoryOptions options, final JdbcServices jdbcServices) {
        return SqlStringGenerationContextImpl.fromExplicit(jdbcServices.getJdbcEnvironment(), bootMetamodel.getDatabase(), options.getDefaultCatalog(), options.getDefaultSchema());
    }
    
    private static SessionFactoryServiceRegistry getServiceRegistry(final SessionFactoryOptions options, final SessionFactoryImplementor self) {
        return options.getServiceRegistry().requireService(SessionFactoryServiceRegistryFactory.class).buildServiceRegistry(self, options);
    }
    
    private void integrate(final MetadataImplementor bootMetamodel, final BootstrapContext bootstrapContext, final IntegratorObserver integratorObserver) {
        for (final Integrator integrator : this.serviceRegistry.requireService(IntegratorService.class).getIntegrators()) {
            integrator.integrate(bootMetamodel, bootstrapContext, this);
            integratorObserver.integrators.add(integrator);
        }
    }
    
    private void disintegrate(final Exception startupException, final IntegratorObserver integratorObserver) {
        for (final Integrator integrator : integratorObserver.integrators) {
            try {
                integrator.disintegrate(this, this.serviceRegistry);
            }
            catch (final Throwable ex) {
                startupException.addSuppressed(ex);
            }
        }
        integratorObserver.integrators.clear();
    }
    
    private static Map<String, Object> getSettings(final SessionFactoryOptions options, final SessionFactoryServiceRegistry serviceRegistry) {
        final Map<String, Object> settings = serviceRegistry.requireService(ConfigurationService.class).getSettings();
        final Map<String, Object> result = new HashMap<String, Object>(settings);
        if (!settings.containsKey("javax.persistence.validation.factory") && !settings.containsKey("ru.elementcraft.commons.__libraries__.jakarta.persistence.validation.factory")) {
            final Object reference = options.getValidatorFactoryReference();
            if (reference != null) {
                result.put("javax.persistence.validation.factory", reference);
                result.put("ru.elementcraft.commons.__libraries__.jakarta.persistence.validation.factory", reference);
            }
        }
        return result;
    }
    
    private static String getSessionFactoryName(final SessionFactoryOptions options, final SessionFactoryServiceRegistry serviceRegistry) {
        final String sessionFactoryName = options.getSessionFactoryName();
        if (sessionFactoryName == null) {
            final CfgXmlAccessService cfgXmlAccessService = serviceRegistry.requireService(CfgXmlAccessService.class);
            if (cfgXmlAccessService.getAggregatedConfig() != null) {
                return cfgXmlAccessService.getAggregatedConfig().getSessionFactoryName();
            }
        }
        return sessionFactoryName;
    }
    
    private SessionBuilderImpl createDefaultSessionOpenOptionsIfPossible() {
        final CurrentTenantIdentifierResolver<Object> currentTenantIdentifierResolver = this.getCurrentTenantIdentifierResolver();
        if (currentTenantIdentifierResolver == null) {
            return this.withOptions();
        }
        return null;
    }
    
    private SessionBuilderImpl buildTemporarySessionOpenOptions() {
        return this.withOptions().autoClose(false).flushMode(FlushMode.MANUAL).connectionHandlingMode(PhysicalConnectionHandlingMode.DELAYED_ACQUISITION_AND_RELEASE_AFTER_STATEMENT);
    }
    
    private void primeSecondLevelCacheRegions(final MetadataImplementor mappingMetadata) {
        final Map<String, DomainDataRegionConfigImpl.Builder> regionConfigBuilders = new ConcurrentHashMap<String, DomainDataRegionConfigImpl.Builder>();
        for (final PersistentClass bootEntityDescriptor : mappingMetadata.getEntityBindings()) {
            final AccessType accessType = AccessType.fromExternalName(bootEntityDescriptor.getCacheConcurrencyStrategy());
            if (accessType != null) {
                if (bootEntityDescriptor.isCached()) {
                    regionConfigBuilders.computeIfAbsent(bootEntityDescriptor.getRootClass().getCacheRegionName(), DomainDataRegionConfigImpl.Builder::new).addEntityConfig(bootEntityDescriptor, accessType);
                }
                if (!(bootEntityDescriptor instanceof RootClass) || !bootEntityDescriptor.hasNaturalId() || bootEntityDescriptor.getNaturalIdCacheRegionName() == null) {
                    continue;
                }
                regionConfigBuilders.computeIfAbsent(bootEntityDescriptor.getNaturalIdCacheRegionName(), DomainDataRegionConfigImpl.Builder::new).addNaturalIdConfig((RootClass)bootEntityDescriptor, accessType);
            }
        }
        for (final ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Collection collection : mappingMetadata.getCollectionBindings()) {
            final AccessType accessType = AccessType.fromExternalName(collection.getCacheConcurrencyStrategy());
            if (accessType != null) {
                regionConfigBuilders.computeIfAbsent(collection.getCacheRegionName(), DomainDataRegionConfigImpl.Builder::new).addCollectionConfig(collection, accessType);
            }
        }
        Set<DomainDataRegionConfig> regionConfigs;
        if (regionConfigBuilders.isEmpty()) {
            regionConfigs = Collections.emptySet();
        }
        else {
            regionConfigs = new HashSet<DomainDataRegionConfig>();
            for (final DomainDataRegionConfigImpl.Builder builder : regionConfigBuilders.values()) {
                regionConfigs.add(builder.build());
            }
        }
        this.getCache().prime(regionConfigs);
    }
    
    @Override
    public SessionImplementor openSession() throws HibernateException {
        if (this.defaultSessionOpenOptions != null) {
            return this.defaultSessionOpenOptions.openSession();
        }
        return this.withOptions().openSession();
    }
    
    @Override
    public SessionImpl openTemporarySession() throws HibernateException {
        if (this.temporarySessionOpenOptions != null) {
            return this.temporarySessionOpenOptions.openSession();
        }
        return this.buildTemporarySessionOpenOptions().openSession();
    }
    
    @Override
    public Session getCurrentSession() throws HibernateException {
        if (this.currentSessionContext == null) {
            throw new HibernateException("No CurrentSessionContext configured");
        }
        return this.currentSessionContext.currentSession();
    }
    
    @Override
    public SessionBuilderImpl withOptions() {
        return new SessionBuilderImpl(this);
    }
    
    @Override
    public StatelessSessionBuilder withStatelessOptions() {
        return new StatelessSessionBuilderImpl(this);
    }
    
    @Override
    public StatelessSession openStatelessSession() {
        if (this.defaultStatelessOptions != null) {
            return this.defaultStatelessOptions.openStatelessSession();
        }
        return this.withStatelessOptions().openStatelessSession();
    }
    
    @Override
    public StatelessSession openStatelessSession(final Connection connection) {
        return this.withStatelessOptions().connection(connection).openStatelessSession();
    }
    
    @Override
    public void addObserver(final SessionFactoryObserver observer) {
        this.observer.addObserver(observer);
    }
    
    @Override
    public Map<String, Object> getProperties() {
        this.validateNotClosed();
        return this.settings;
    }
    
    protected void validateNotClosed() {
        if (this.status == Status.CLOSED) {
            throw new IllegalStateException("EntityManagerFactory is closed");
        }
    }
    
    @Override
    public String getUuid() {
        return this.uuid;
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    @Override
    public TypeConfiguration getTypeConfiguration() {
        return this.runtimeMetamodels.getMappingMetamodel().getTypeConfiguration();
    }
    
    @Override
    public QueryEngine getQueryEngine() {
        return this.queryEngine;
    }
    
    @Override
    public EventEngine getEventEngine() {
        return this.eventEngine;
    }
    
    @Override
    public JdbcServices getJdbcServices() {
        return this.jdbcServices;
    }
    
    @Override
    public SqlStringGenerationContext getSqlStringGenerationContext() {
        return this.sqlStringGenerationContext;
    }
    
    public IdentifierGeneratorFactory getIdentifierGeneratorFactory() {
        return null;
    }
    
    @Deprecated
    @Override
    public DeserializationResolver<?> getDeserializationResolver() {
        return () -> SessionFactoryRegistry.INSTANCE.findSessionFactory(this.uuid, this.name);
    }
    
    @Override
    public <T> List<EntityGraph<? super T>> findEntityGraphsByType(final Class<T> entityClass) {
        return (List<EntityGraph<? super T>>)this.getJpaMetamodel().findEntityGraphsByJavaType(entityClass);
    }
    
    @Override
    public Session createEntityManager() {
        this.validateNotClosed();
        return this.buildEntityManager(SynchronizationType.SYNCHRONIZED, (Map<Object, Object>)null);
    }
    
    private <K, V> Session buildEntityManager(final SynchronizationType synchronizationType, final Map<K, V> map) {
        assert this.status != Status.CLOSED;
        SessionBuilderImplementor builder = this.withOptions();
        builder.autoJoinTransactions(synchronizationType == SynchronizationType.SYNCHRONIZED);
        if (map != null) {
            final Object tenantIdHint = map.get("ru.elementcraft.commons.__libraries__.org.hibernate.tenantId");
            if (tenantIdHint != null) {
                builder = (SessionBuilderImplementor)builder.tenantIdentifier(tenantIdHint);
            }
        }
        final Session session = builder.openSession();
        if (map != null) {
            for (final Map.Entry<K, V> o : map.entrySet()) {
                final K key = o.getKey();
                if (key instanceof String) {
                    final String sKey = (String)key;
                    if ("ru.elementcraft.commons.__libraries__.org.hibernate.tenantId".equals(sKey)) {
                        continue;
                    }
                    session.setProperty(sKey, o.getValue());
                }
            }
        }
        return session;
    }
    
    @Override
    public Session createEntityManager(final Map map) {
        this.validateNotClosed();
        return this.buildEntityManager(SynchronizationType.SYNCHRONIZED, (Map<Object, Object>)map);
    }
    
    @Override
    public Session createEntityManager(final SynchronizationType synchronizationType) {
        this.validateNotClosed();
        this.errorIfResourceLocalDueToExplicitSynchronizationType();
        return this.buildEntityManager(synchronizationType, (Map<Object, Object>)null);
    }
    
    private void errorIfResourceLocalDueToExplicitSynchronizationType() {
        if (!this.getServiceRegistry().requireService(TransactionCoordinatorBuilder.class).isJta()) {
            throw new IllegalStateException("Illegal attempt to specify a SynchronizationType when building an EntityManager from an EntityManagerFactory defined as RESOURCE_LOCAL (as opposed to JTA)");
        }
    }
    
    @Override
    public Session createEntityManager(final SynchronizationType synchronizationType, final Map map) {
        this.validateNotClosed();
        this.errorIfResourceLocalDueToExplicitSynchronizationType();
        return this.buildEntityManager(synchronizationType, (Map<Object, Object>)map);
    }
    
    @Override
    public NodeBuilder getCriteriaBuilder() {
        this.validateNotClosed();
        return this.queryEngine.getCriteriaBuilder();
    }
    
    @Override
    public MetamodelImplementor getMetamodel() {
        this.validateNotClosed();
        return (MetamodelImplementor)this.runtimeMetamodels.getMappingMetamodel();
    }
    
    @Override
    public boolean isOpen() {
        return this.status != Status.CLOSED;
    }
    
    @Override
    public RootGraphImplementor<?> findEntityGraphByName(final String name) {
        return this.getJpaMetamodel().findEntityGraphByName(name);
    }
    
    @Override
    public String bestGuessEntityName(Object object) {
        final LazyInitializer initializer = HibernateProxy.extractLazyInitializer(object);
        if (initializer != null) {
            if (initializer.isUninitialized()) {
                return initializer.getEntityName();
            }
            object = initializer.getImplementation();
        }
        return this.entityNameResolver.resolveEntityName(object);
    }
    
    @Override
    public SessionFactoryOptions getSessionFactoryOptions() {
        return this.sessionFactoryOptions;
    }
    
    public Interceptor getInterceptor() {
        return this.sessionFactoryOptions.getInterceptor();
    }
    
    @Override
    public Reference getReference() {
        SessionFactoryImpl.LOG.debug("Returning a Reference to the SessionFactory");
        return new Reference(SessionFactoryImpl.class.getName(), new StringRefAddr("uuid", this.getUuid()), SessionFactoryRegistry.ObjectFactoryImpl.class.getName(), null);
    }
    
    @Override
    public Type getIdentifierType(final String className) throws MappingException {
        return this.runtimeMetamodels.getMappingMetamodel().getEntityDescriptor(className).getIdentifierType();
    }
    
    @Override
    public String getIdentifierPropertyName(final String className) throws MappingException {
        return this.runtimeMetamodels.getMappingMetamodel().getEntityDescriptor(className).getIdentifierPropertyName();
    }
    
    public CollectionMetadata getCollectionMetadata(final String roleName) throws HibernateException {
        return (CollectionMetadata)this.runtimeMetamodels.getMappingMetamodel().getCollectionDescriptor(roleName);
    }
    
    @Override
    public Type getReferencedPropertyType(final String className, final String propertyName) throws MappingException {
        return this.runtimeMetamodels.getMappingMetamodel().getEntityDescriptor(className).getPropertyType(propertyName);
    }
    
    @Override
    public void close() throws HibernateException {
        synchronized (this) {
            if (this.status != Status.OPEN) {
                if (this.getSessionFactoryOptions().getJpaCompliance().isJpaClosedComplianceEnabled()) {
                    throw new IllegalStateException("EntityManagerFactory is already closed");
                }
                SessionFactoryImpl.LOG.trace("Already closed");
                return;
            }
            else {
                this.status = Status.CLOSING;
            }
        }
        try {
            SessionFactoryImpl.LOG.closing();
            this.observer.sessionFactoryClosing(this);
            if (this.cacheAccess != null) {
                this.cacheAccess.close();
            }
            if (this.runtimeMetamodels != null && this.runtimeMetamodels.getMappingMetamodel() != null) {
                final JdbcConnectionAccess jdbcConnectionAccess = this.jdbcServices.getBootstrapJdbcConnectionAccess();
                this.runtimeMetamodels.getMappingMetamodel().forEachEntityDescriptor(entityPersister -> {
                    if (entityPersister.getSqmMultiTableMutationStrategy() != null) {
                        entityPersister.getSqmMultiTableMutationStrategy().release(this, jdbcConnectionAccess);
                    }
                    if (entityPersister.getSqmMultiTableInsertStrategy() != null) {
                        entityPersister.getSqmMultiTableInsertStrategy().release(this, jdbcConnectionAccess);
                    }
                    return;
                });
                ((MappingMetamodelImpl)this.runtimeMetamodels.getMappingMetamodel()).close();
            }
            if (this.queryEngine != null) {
                this.queryEngine.close();
            }
            if (this.eventEngine != null) {
                this.eventEngine.stop();
            }
        }
        finally {
            this.status = Status.CLOSED;
        }
        this.observer.sessionFactoryClosed(this);
        this.serviceRegistry.destroy();
    }
    
    @Override
    public CacheImplementor getCache() {
        this.validateNotClosed();
        return this.cacheAccess;
    }
    
    @Override
    public PersistenceUnitUtil getPersistenceUnitUtil() {
        this.validateNotClosed();
        return this.jpaPersistenceUnitUtil;
    }
    
    @Override
    public void addNamedQuery(final String name, final Query query) {
        this.validateNotClosed();
        final NamedObjectRepository namedObjectRepository = this.getQueryEngine().getNamedObjectRepository();
        try {
            final ProcedureCallImplementor<?> unwrapped = query.unwrap(ProcedureCallImplementor.class);
            if (unwrapped != null) {
                namedObjectRepository.registerCallableQueryMemento(name, unwrapped.toMemento(name));
                return;
            }
        }
        catch (final PersistenceException ex) {}
        try {
            final QueryImplementor<?> hibernateQuery = query.unwrap(QueryImplementor.class);
            if (hibernateQuery != null) {
                if (hibernateQuery instanceof NativeQueryImplementor) {
                    namedObjectRepository.registerNativeQueryMemento(name, ((NativeQueryImplementor)hibernateQuery).toMemento(name));
                }
                else {
                    final NamedQueryMemento namedQueryMemento = ((SqmQueryImplementor)hibernateQuery).toMemento(name);
                    namedObjectRepository.registerSqmQueryMemento(name, (NamedSqmQueryMemento)namedQueryMemento);
                }
                return;
            }
        }
        catch (final PersistenceException ex2) {}
        throw new PersistenceException(String.format("Unsure how to properly unwrap given Query [%s] as basis for named query", query));
    }
    
    @Override
    public <T> T unwrap(final Class<T> type) {
        if (type.isInstance(this)) {
            return type.cast(this);
        }
        if (type.isInstance(this.serviceRegistry)) {
            return type.cast(this.serviceRegistry);
        }
        if (type.isInstance(this.jdbcServices)) {
            return type.cast(this.jdbcServices);
        }
        if (type.isInstance(this.cacheAccess)) {
            return type.cast(this.cacheAccess);
        }
        if (type.isInstance(this.runtimeMetamodels)) {
            return type.cast(this.runtimeMetamodels);
        }
        if (type.isInstance(this.runtimeMetamodels.getJpaMetamodel())) {
            return type.cast(this.runtimeMetamodels.getJpaMetamodel());
        }
        if (type.isInstance(this.runtimeMetamodels.getMappingMetamodel())) {
            return type.cast(this.runtimeMetamodels.getMappingMetamodel());
        }
        if (type.isInstance(this.queryEngine)) {
            return type.cast(this.queryEngine);
        }
        throw new PersistenceException("Hibernate cannot unwrap EntityManagerFactory as '" + type.getName());
    }
    
    @Override
    public <T> void addNamedEntityGraph(final String graphName, final EntityGraph<T> entityGraph) {
        this.getMappingMetamodel().addNamedEntityGraph(graphName, (RootGraphImplementor<Object>)(RootGraphImplementor)entityGraph);
    }
    
    @Override
    public boolean isClosed() {
        return this.status == Status.CLOSED;
    }
    
    @Override
    public StatisticsImplementor getStatistics() {
        if (this.statistics == null) {
            this.statistics = this.serviceRegistry.requireService(StatisticsImplementor.class);
        }
        return this.statistics;
    }
    
    @Override
    public FilterDefinition getFilterDefinition(final String filterName) throws HibernateException {
        final FilterDefinition def = this.filters.get(filterName);
        if (def == null) {
            throw new UnknownFilterException(filterName);
        }
        return def;
    }
    
    @Override
    public Collection<FilterDefinition> getAutoEnabledFilters() {
        return this.autoEnabledFilters;
    }
    
    @Override
    public boolean containsFetchProfileDefinition(final String name) {
        return this.fetchProfiles.containsKey(name);
    }
    
    @Override
    public Set<String> getDefinedFilterNames() {
        return Collections.unmodifiableSet((Set<? extends String>)this.filters.keySet());
    }
    
    @Override
    public Set<String> getDefinedFetchProfileNames() {
        return Collections.unmodifiableSet((Set<? extends String>)this.fetchProfiles.keySet());
    }
    
    @Deprecated
    @Override
    public IdentifierGenerator getIdentifierGenerator(final String rootEntityName) {
        return (IdentifierGenerator)this.getGenerator(rootEntityName);
    }
    
    @Deprecated
    @Override
    public Generator getGenerator(final String rootEntityName) {
        return this.identifierGenerators.get(rootEntityName);
    }
    
    private boolean canAccessTransactionManager() {
        try {
            return this.serviceRegistry.requireService(JtaPlatform.class).retrieveTransactionManager() != null;
        }
        catch (final Exception e) {
            return false;
        }
    }
    
    private CurrentSessionContext buildCurrentSessionContext() {
        final String sessionContextType = this.settings.get("hibernate.current_session_context_class");
        if (sessionContextType != null) {
            return this.createSessionContext(sessionContextType);
        }
        if (this.canAccessTransactionManager()) {
            return this.createSessionContext("jta");
        }
        return null;
    }
    
    private CurrentSessionContext createSessionContext(final String sessionContextType) {
        switch (sessionContextType) {
            case "jta": {
                return new JTASessionContext(this);
            }
            case "thread": {
                return new ThreadLocalSessionContext(this);
            }
            case "managed": {
                return new ManagedSessionContext(this);
            }
            default: {
                try {
                    return this.serviceRegistry.requireService(ClassLoaderService.class).classForName(sessionContextType).getConstructor(SessionFactoryImplementor.class).newInstance(this);
                }
                catch (final Throwable t) {
                    SessionFactoryImpl.LOG.unableToConstructCurrentSessionContext(sessionContextType, t);
                    return null;
                }
                break;
            }
        }
    }
    
    @Override
    public RuntimeMetamodelsImplementor getRuntimeMetamodels() {
        return this.runtimeMetamodels;
    }
    
    @Override
    public JpaMetamodelImplementor getJpaMetamodel() {
        return this.runtimeMetamodels.getJpaMetamodel();
    }
    
    @Override
    public Integer getMaximumFetchDepth() {
        return this.getSessionFactoryOptions().getMaximumFetchDepth();
    }
    
    @Override
    public ServiceRegistryImplementor getServiceRegistry() {
        return this.serviceRegistry;
    }
    
    @Override
    public EntityNotFoundDelegate getEntityNotFoundDelegate() {
        return this.sessionFactoryOptions.getEntityNotFoundDelegate();
    }
    
    @Override
    public FetchProfile getFetchProfile(final String name) {
        return this.fetchProfiles.get(name);
    }
    
    @Deprecated
    public static Interceptor configuredInterceptor(final Interceptor interceptor, final SessionFactoryOptions options) {
        return configuredInterceptor(interceptor, false, options);
    }
    
    public static Interceptor configuredInterceptor(final Interceptor interceptor, final boolean explicitNoInterceptor, final SessionFactoryOptions options) {
        if (interceptor != null && interceptor != EmptyInterceptor.INSTANCE) {
            return interceptor;
        }
        final Interceptor optionsInterceptor = options.getInterceptor();
        if (optionsInterceptor != null && optionsInterceptor != EmptyInterceptor.INSTANCE) {
            return optionsInterceptor;
        }
        if (explicitNoInterceptor) {
            return null;
        }
        final Supplier<? extends Interceptor> statelessInterceptorImplementorSupplier = options.getStatelessInterceptorImplementorSupplier();
        if (statelessInterceptorImplementorSupplier != null) {
            return (Interceptor)statelessInterceptorImplementorSupplier.get();
        }
        return null;
    }
    
    @Override
    public CustomEntityDirtinessStrategy getCustomEntityDirtinessStrategy() {
        return this.getSessionFactoryOptions().getCustomEntityDirtinessStrategy();
    }
    
    @Override
    public CurrentTenantIdentifierResolver<Object> getCurrentTenantIdentifierResolver() {
        return this.getSessionFactoryOptions().getCurrentTenantIdentifierResolver();
    }
    
    @Override
    public JavaType<Object> getTenantIdentifierJavaType() {
        return this.tenantIdentifierJavaType;
    }
    
    private void writeObject(final ObjectOutputStream out) throws IOException {
        if (SessionFactoryImpl.LOG.isDebugEnabled()) {
            SessionFactoryImpl.LOG.debugf("Serializing: %s", this.getUuid());
        }
        out.defaultWriteObject();
        SessionFactoryImpl.LOG.trace("Serialized");
    }
    
    private void readObject(final ObjectInputStream in) throws IOException, ClassNotFoundException {
        SessionFactoryImpl.LOG.trace("Deserializing");
        in.defaultReadObject();
        if (SessionFactoryImpl.LOG.isDebugEnabled()) {
            SessionFactoryImpl.LOG.debugf("Deserialized: %s", this.getUuid());
        }
    }
    
    private Object readResolve() throws InvalidObjectException {
        SessionFactoryImpl.LOG.trace("Resolving serialized SessionFactory");
        return locateSessionFactoryOnDeserialization(this.getUuid(), this.name);
    }
    
    private static SessionFactory locateSessionFactoryOnDeserialization(final String uuid, final String name) throws InvalidObjectException {
        final SessionFactory uuidResult = SessionFactoryRegistry.INSTANCE.getSessionFactory(uuid);
        if (uuidResult != null) {
            SessionFactoryImpl.LOG.debugf("Resolved SessionFactory by UUID [%s]", uuid);
            return uuidResult;
        }
        if (name != null) {
            final SessionFactory namedResult = SessionFactoryRegistry.INSTANCE.getNamedSessionFactory(name);
            if (namedResult != null) {
                SessionFactoryImpl.LOG.debugf("Resolved SessionFactory by name [%s]", name);
                return namedResult;
            }
        }
        throw new InvalidObjectException("Could not find a SessionFactory [uuid=" + uuid + ",name=" + name);
    }
    
    void serialize(final ObjectOutputStream oos) throws IOException {
        oos.writeUTF(this.getUuid());
        oos.writeBoolean(this.name != null);
        if (this.name != null) {
            oos.writeUTF(this.name);
        }
    }
    
    static SessionFactoryImpl deserialize(final ObjectInputStream ois) throws IOException {
        SessionFactoryImpl.LOG.trace("Deserializing SessionFactory from Session");
        final String uuid = ois.readUTF();
        final boolean isNamed = ois.readBoolean();
        final String name = isNamed ? ois.readUTF() : null;
        return (SessionFactoryImpl)locateSessionFactoryOnDeserialization(uuid, name);
    }
    
    private void maskOutSensitiveInformation(final Map<String, Object> props) {
        this.maskOutIfSet(props, "javax.persistence.jdbc.user");
        this.maskOutIfSet(props, "javax.persistence.jdbc.password");
        this.maskOutIfSet(props, "ru.elementcraft.commons.__libraries__.jakarta.persistence.jdbc.user");
        this.maskOutIfSet(props, "ru.elementcraft.commons.__libraries__.jakarta.persistence.jdbc.password");
        this.maskOutIfSet(props, "hibernate.connection.username");
        this.maskOutIfSet(props, "hibernate.connection.password");
    }
    
    private void maskOutIfSet(final Map<String, Object> props, final String setting) {
        if (props.containsKey(setting)) {
            props.put(setting, "****");
        }
    }
    
    private void logIfEmptyCompositesEnabled(final Map<String, Object> props) {
        final boolean isEmptyCompositesEnabled = ConfigurationHelper.getBoolean("hibernate.create_empty_composites.enabled", props);
        if (isEmptyCompositesEnabled) {
            SessionFactoryImpl.LOG.emptyCompositesEnabled();
        }
    }
    
    @Override
    public FastSessionServices getFastSessionServices() {
        return this.fastSessionServices;
    }
    
    @Override
    public WrapperOptions getWrapperOptions() {
        return this.wrapperOptions;
    }
    
    @Override
    public SchemaManager getSchemaManager() {
        return this.schemaManager;
    }
    
    static {
        LOG = CoreLogging.messageLogger(SessionFactoryImpl.class);
    }
    
    class IntegratorObserver implements SessionFactoryObserver
    {
        private final ArrayList<Integrator> integrators;
        
        IntegratorObserver() {
            this.integrators = new ArrayList<Integrator>();
        }
        
        @Override
        public void sessionFactoryClosed(final SessionFactory factory) {
            for (final Integrator integrator : this.integrators) {
                integrator.disintegrate(SessionFactoryImpl.this, SessionFactoryImpl.this.serviceRegistry);
            }
            this.integrators.clear();
        }
    }
    
    public static class SessionBuilderImpl implements SessionBuilderImplementor, SessionCreationOptions
    {
        private static final Logger log;
        private final SessionFactoryImpl sessionFactory;
        private Interceptor interceptor;
        private StatementInspector statementInspector;
        private Connection connection;
        private PhysicalConnectionHandlingMode connectionHandlingMode;
        private boolean autoJoinTransactions;
        private FlushMode flushMode;
        private boolean autoClose;
        private boolean autoClear;
        private Object tenantIdentifier;
        private TimeZone jdbcTimeZone;
        private boolean explicitNoInterceptor;
        private final int defaultBatchFetchSize;
        private final boolean subselectFetchEnabled;
        private List<SessionEventListener> listeners;
        private final SessionOwnerBehavior sessionOwnerBehavior;
        
        public SessionBuilderImpl(final SessionFactoryImpl sessionFactory) {
            this.autoJoinTransactions = true;
            this.sessionOwnerBehavior = SessionOwnerBehavior.LEGACY_NATIVE;
            this.sessionFactory = sessionFactory;
            final SessionFactoryOptions sessionFactoryOptions = sessionFactory.getSessionFactoryOptions();
            this.statementInspector = sessionFactoryOptions.getStatementInspector();
            this.connectionHandlingMode = sessionFactoryOptions.getPhysicalConnectionHandlingMode();
            this.autoClose = sessionFactoryOptions.isAutoCloseSessionEnabled();
            this.defaultBatchFetchSize = sessionFactoryOptions.getDefaultBatchFetchSize();
            this.subselectFetchEnabled = sessionFactoryOptions.isSubselectFetchEnabled();
            final CurrentTenantIdentifierResolver<Object> currentTenantIdentifierResolver = sessionFactory.getCurrentTenantIdentifierResolver();
            if (currentTenantIdentifierResolver != null) {
                this.tenantIdentifier = currentTenantIdentifierResolver.resolveCurrentTenantIdentifier();
            }
            this.jdbcTimeZone = sessionFactoryOptions.getJdbcTimeZone();
        }
        
        @Override
        public ExceptionMapper getExceptionMapper() {
            return (this.sessionOwnerBehavior == SessionOwnerBehavior.LEGACY_JPA) ? ExceptionMapperLegacyJpaImpl.INSTANCE : null;
        }
        
        @Override
        public boolean shouldAutoJoinTransactions() {
            return this.autoJoinTransactions;
        }
        
        @Override
        public FlushMode getInitialSessionFlushMode() {
            return this.flushMode;
        }
        
        @Override
        public boolean isSubselectFetchEnabled() {
            return this.subselectFetchEnabled;
        }
        
        @Override
        public int getDefaultBatchFetchSize() {
            return this.defaultBatchFetchSize;
        }
        
        @Override
        public boolean shouldAutoClose() {
            return this.autoClose;
        }
        
        @Override
        public boolean shouldAutoClear() {
            return this.autoClear;
        }
        
        @Override
        public Connection getConnection() {
            return this.connection;
        }
        
        @Override
        public Interceptor getInterceptor() {
            return SessionFactoryImpl.configuredInterceptor(this.interceptor, this.explicitNoInterceptor, this.sessionFactory.getSessionFactoryOptions());
        }
        
        @Override
        public StatementInspector getStatementInspector() {
            return this.statementInspector;
        }
        
        @Override
        public PhysicalConnectionHandlingMode getPhysicalConnectionHandlingMode() {
            return this.connectionHandlingMode;
        }
        
        @Override
        public String getTenantIdentifier() {
            if (this.tenantIdentifier == null) {
                return null;
            }
            return this.sessionFactory.getTenantIdentifierJavaType().toString(this.tenantIdentifier);
        }
        
        @Override
        public Object getTenantIdentifierValue() {
            return this.tenantIdentifier;
        }
        
        @Override
        public TimeZone getJdbcTimeZone() {
            return this.jdbcTimeZone;
        }
        
        @Override
        public List<SessionEventListener> getCustomSessionEventListener() {
            return this.listeners;
        }
        
        @Override
        public SessionImpl openSession() {
            SessionBuilderImpl.log.tracef("Opening Hibernate Session.  tenant=%s", this.tenantIdentifier);
            return new SessionImpl(this.sessionFactory, this);
        }
        
        @Override
        public SessionBuilderImpl interceptor(final Interceptor interceptor) {
            this.interceptor = interceptor;
            this.explicitNoInterceptor = false;
            return this;
        }
        
        @Override
        public SessionBuilderImpl noInterceptor() {
            this.interceptor = EmptyInterceptor.INSTANCE;
            this.explicitNoInterceptor = true;
            return this;
        }
        
        @Override
        public SessionBuilderImpl statementInspector(final StatementInspector statementInspector) {
            this.statementInspector = statementInspector;
            return this;
        }
        
        @Override
        public SessionBuilderImpl connection(final Connection connection) {
            this.connection = connection;
            return this;
        }
        
        @Override
        public SessionBuilderImpl connectionHandlingMode(final PhysicalConnectionHandlingMode connectionHandlingMode) {
            this.connectionHandlingMode = connectionHandlingMode;
            return this;
        }
        
        @Override
        public SessionBuilderImpl autoJoinTransactions(final boolean autoJoinTransactions) {
            this.autoJoinTransactions = autoJoinTransactions;
            return this;
        }
        
        @Override
        public SessionBuilderImpl autoClose(final boolean autoClose) {
            this.autoClose = autoClose;
            return this;
        }
        
        @Override
        public SessionBuilderImpl autoClear(final boolean autoClear) {
            this.autoClear = autoClear;
            return this;
        }
        
        @Override
        public SessionBuilderImpl flushMode(final FlushMode flushMode) {
            this.flushMode = flushMode;
            return this;
        }
        
        @Override
        public SessionBuilderImpl tenantIdentifier(final String tenantIdentifier) {
            this.tenantIdentifier = tenantIdentifier;
            return this;
        }
        
        @Override
        public SessionBuilderImpl tenantIdentifier(final Object tenantIdentifier) {
            this.tenantIdentifier = tenantIdentifier;
            return this;
        }
        
        @Override
        public SessionBuilderImpl eventListeners(final SessionEventListener... listeners) {
            if (this.listeners == null) {
                this.listeners = this.sessionFactory.getSessionFactoryOptions().getBaselineSessionEventsListenerBuilder().buildBaselineList();
            }
            Collections.addAll(this.listeners, listeners);
            return this;
        }
        
        @Override
        public SessionBuilderImpl clearEventListeners() {
            if (this.listeners == null) {
                this.listeners = new ArrayList<SessionEventListener>(3);
            }
            else {
                this.listeners.clear();
            }
            return this;
        }
        
        @Override
        public SessionBuilderImpl jdbcTimeZone(final TimeZone timeZone) {
            this.jdbcTimeZone = timeZone;
            return this;
        }
        
        static {
            log = CoreLogging.logger(SessionBuilderImpl.class);
        }
    }
    
    public static class StatelessSessionBuilderImpl implements StatelessSessionBuilder, SessionCreationOptions
    {
        private final SessionFactoryImpl sessionFactory;
        private StatementInspector statementInspector;
        private Connection connection;
        private Object tenantIdentifier;
        
        public StatelessSessionBuilderImpl(final SessionFactoryImpl sessionFactory) {
            this.sessionFactory = sessionFactory;
            this.statementInspector = sessionFactory.getSessionFactoryOptions().getStatementInspector();
            final CurrentTenantIdentifierResolver<Object> tenantIdentifierResolver = sessionFactory.getCurrentTenantIdentifierResolver();
            if (tenantIdentifierResolver != null) {
                this.tenantIdentifier = tenantIdentifierResolver.resolveCurrentTenantIdentifier();
            }
        }
        
        @Override
        public StatelessSession openStatelessSession() {
            return new StatelessSessionImpl(this.sessionFactory, this);
        }
        
        @Override
        public StatelessSessionBuilder connection(final Connection connection) {
            this.connection = connection;
            return this;
        }
        
        @Override
        public StatelessSessionBuilder tenantIdentifier(final String tenantIdentifier) {
            this.tenantIdentifier = tenantIdentifier;
            return this;
        }
        
        @Override
        public StatelessSessionBuilder tenantIdentifier(final Object tenantIdentifier) {
            this.tenantIdentifier = tenantIdentifier;
            return this;
        }
        
        @Override
        public StatelessSessionBuilder statementInspector(final StatementInspector statementInspector) {
            this.statementInspector = statementInspector;
            return this;
        }
        
        @Override
        public boolean shouldAutoJoinTransactions() {
            return true;
        }
        
        @Override
        public FlushMode getInitialSessionFlushMode() {
            return FlushMode.ALWAYS;
        }
        
        @Override
        public boolean isSubselectFetchEnabled() {
            return false;
        }
        
        @Override
        public int getDefaultBatchFetchSize() {
            return -1;
        }
        
        @Override
        public boolean shouldAutoClose() {
            return false;
        }
        
        @Override
        public boolean shouldAutoClear() {
            return false;
        }
        
        @Override
        public Connection getConnection() {
            return this.connection;
        }
        
        @Override
        public Interceptor getInterceptor() {
            return SessionFactoryImpl.configuredInterceptor(EmptyInterceptor.INSTANCE, false, this.sessionFactory.getSessionFactoryOptions());
        }
        
        @Override
        public StatementInspector getStatementInspector() {
            return this.statementInspector;
        }
        
        @Override
        public PhysicalConnectionHandlingMode getPhysicalConnectionHandlingMode() {
            return this.sessionFactory.getSessionFactoryOptions().getPhysicalConnectionHandlingMode();
        }
        
        @Override
        public String getTenantIdentifier() {
            if (this.tenantIdentifier == null) {
                return null;
            }
            return this.sessionFactory.getTenantIdentifierJavaType().toString(this.tenantIdentifier);
        }
        
        @Override
        public Object getTenantIdentifierValue() {
            return this.tenantIdentifier;
        }
        
        @Override
        public TimeZone getJdbcTimeZone() {
            return this.sessionFactory.getSessionFactoryOptions().getJdbcTimeZone();
        }
        
        @Override
        public List<SessionEventListener> getCustomSessionEventListener() {
            return null;
        }
        
        @Override
        public ExceptionMapper getExceptionMapper() {
            return null;
        }
    }
    
    private enum Status
    {
        OPEN, 
        CLOSING, 
        CLOSED;
    }
}

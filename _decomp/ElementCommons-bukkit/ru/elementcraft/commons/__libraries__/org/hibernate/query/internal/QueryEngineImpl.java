// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.config.ConfigurationHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.stat.spi.StatisticsImplementor;
import java.util.function.Supplier;
import java.util.Comparator;
import java.util.Collection;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.StandardSqmTranslatorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.internal.StandardHqlTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.SessionFactoryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.SqmCriteriaNodeBuilder;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.FunctionContributions;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.FunctionContributor;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionDescriptor;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryEngineOptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.spi.SqmCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.SqmCreationOptionsStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.SqmTranslatorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.HqlTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryInterpretationCache;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.query.spi.NativeQueryInterpreter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.NamedObjectRepository;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryEngine;

public class QueryEngineImpl implements QueryEngine
{
    private static final Logger LOG_HQL_FUNCTIONS;
    private final TypeConfiguration typeConfiguration;
    private final NamedObjectRepository namedObjectRepository;
    private final NativeQueryInterpreter nativeQueryInterpreter;
    private final QueryInterpretationCache interpretationCache;
    private final NodeBuilder criteriaBuilder;
    private final HqlTranslator hqlTranslator;
    private final SqmTranslatorFactory sqmTranslatorFactory;
    private final SqmFunctionRegistry sqmFunctionRegistry;
    
    public static QueryEngine from(final SessionFactoryImplementor sessionFactory, final MetadataImplementor metadata) {
        final QueryEngineOptions options = sessionFactory.getSessionFactoryOptions();
        final Dialect dialect = sessionFactory.getJdbcServices().getDialect();
        final TypeConfiguration typeConfiguration = metadata.getTypeConfiguration();
        final HqlTranslator resolveHqlTranslator = resolveHqlTranslator(options, dialect, sessionFactory, new SqmCreationOptionsStandard(options));
        final SqmTranslatorFactory resolveSqmTranslatorFactory = resolveSqmTranslatorFactory(options, dialect);
        final SqmFunctionRegistry functionRegistry = createFunctionRegistry(sessionFactory, metadata, options, dialect);
        final NamedObjectRepository buildNamedQueryRepository = metadata.buildNamedQueryRepository(sessionFactory);
        Objects.requireNonNull(sessionFactory);
        return new QueryEngineImpl(sessionFactory, typeConfiguration, resolveHqlTranslator, resolveSqmTranslatorFactory, functionRegistry, buildNamedQueryRepository, buildInterpretationCache(sessionFactory::getStatistics, sessionFactory.getProperties()), sessionFactory.getServiceRegistry().getService(NativeQueryInterpreter.class));
    }
    
    private static SqmFunctionRegistry createFunctionRegistry(final SessionFactoryImplementor sessionFactory, final MetadataImplementor metadata, final QueryEngineOptions queryEngineOptions, final Dialect dialect) {
        final SqmFunctionRegistry sqmFunctionRegistry = metadata.getFunctionRegistry();
        final Map<String, SqmFunctionDescriptor> customSqlFunctionMap = queryEngineOptions.getCustomSqlFunctionMap();
        final SqmFunctionRegistry obj = sqmFunctionRegistry;
        Objects.requireNonNull(obj);
        customSqlFunctionMap.forEach(obj::register);
        final SqmFunctionRegistry customSqmFunctionRegistry = queryEngineOptions.getCustomSqmFunctionRegistry();
        if (customSqmFunctionRegistry != null) {
            customSqmFunctionRegistry.overlay(sqmFunctionRegistry);
        }
        final FunctionContributions functionContributions = new FunctionContributionsImpl(sessionFactory.getServiceRegistry(), metadata.getTypeConfiguration(), sqmFunctionRegistry);
        for (final FunctionContributor contributor : sortedFunctionContributors(sessionFactory.getServiceRegistry())) {
            contributor.contributeFunctions(functionContributions);
        }
        dialect.initializeFunctionRegistry(functionContributions);
        if (QueryEngineImpl.LOG_HQL_FUNCTIONS.isDebugEnabled()) {
            sqmFunctionRegistry.getFunctionsByName().forEach(entry -> QueryEngineImpl.LOG_HQL_FUNCTIONS.debug(entry.getValue().getSignature(entry.getKey())));
        }
        return sqmFunctionRegistry;
    }
    
    private QueryEngineImpl(final SessionFactoryImplementor sessionFactory, final TypeConfiguration typeConfiguration, final HqlTranslator hqlTranslator, final SqmTranslatorFactory sqmTranslatorFactory, final SqmFunctionRegistry functionRegistry, final NamedObjectRepository namedObjectRepository, final QueryInterpretationCache interpretationCache, final NativeQueryInterpreter nativeQueryInterpreter) {
        this.typeConfiguration = typeConfiguration;
        this.sqmFunctionRegistry = functionRegistry;
        this.sqmTranslatorFactory = sqmTranslatorFactory;
        this.hqlTranslator = hqlTranslator;
        this.namedObjectRepository = namedObjectRepository;
        this.interpretationCache = interpretationCache;
        this.nativeQueryInterpreter = nativeQueryInterpreter;
        final SessionFactoryOptions sessionFactoryOptions = sessionFactory.getSessionFactoryOptions();
        this.criteriaBuilder = new SqmCriteriaNodeBuilder(sessionFactory.getUuid(), sessionFactory.getName(), this, sessionFactoryOptions.getJpaCompliance().isJpaQueryComplianceEnabled(), sessionFactoryOptions.getCriteriaValueHandlingMode(), () -> sessionFactory);
    }
    
    private static HqlTranslator resolveHqlTranslator(final QueryEngineOptions runtimeOptions, final Dialect dialect, final SqmCreationContext sqmCreationContext, final SqmCreationOptions sqmCreationOptions) {
        if (runtimeOptions.getCustomHqlTranslator() != null) {
            return runtimeOptions.getCustomHqlTranslator();
        }
        if (dialect.getHqlTranslator() != null) {
            return dialect.getHqlTranslator();
        }
        return new StandardHqlTranslator(sqmCreationContext, sqmCreationOptions);
    }
    
    private static SqmTranslatorFactory resolveSqmTranslatorFactory(final QueryEngineOptions runtimeOptions, final Dialect dialect) {
        if (runtimeOptions.getCustomSqmTranslatorFactory() != null) {
            return runtimeOptions.getCustomSqmTranslatorFactory();
        }
        if (dialect.getSqmTranslatorFactory() != null) {
            return dialect.getSqmTranslatorFactory();
        }
        return new StandardSqmTranslatorFactory();
    }
    
    private static List<FunctionContributor> sortedFunctionContributors(final ServiceRegistry serviceRegistry) {
        final Collection<FunctionContributor> functionContributors = serviceRegistry.requireService(ClassLoaderService.class).loadJavaServices(FunctionContributor.class);
        final List<FunctionContributor> contributors = new ArrayList<FunctionContributor>(functionContributors);
        contributors.sort(Comparator.comparingInt(FunctionContributor::ordinal).thenComparing(a -> a.getClass().getCanonicalName()));
        return contributors;
    }
    
    private static QueryInterpretationCache buildInterpretationCache(final Supplier<StatisticsImplementor> statisticsSupplier, final Map<String, Object> properties) {
        final boolean explicitUseCache = ConfigurationHelper.getBoolean("hibernate.query.plan_cache_enabled", properties, true);
        final Integer explicitMaxPlanSize = ConfigurationHelper.getInteger("hibernate.query.plan_cache_max_size", properties);
        if (explicitUseCache || (explicitMaxPlanSize != null && explicitMaxPlanSize > 0)) {
            final int size = (explicitMaxPlanSize != null) ? explicitMaxPlanSize : 2048;
            return new QueryInterpretationCacheStandardImpl(size, statisticsSupplier);
        }
        return new QueryInterpretationCacheDisabledImpl(statisticsSupplier);
    }
    
    @Override
    public void validateNamedQueries() {
        this.namedObjectRepository.validateNamedQueries(this);
    }
    
    @Override
    public NamedObjectRepository getNamedObjectRepository() {
        return this.namedObjectRepository;
    }
    
    @Override
    public TypeConfiguration getTypeConfiguration() {
        return this.typeConfiguration;
    }
    
    @Override
    public NodeBuilder getCriteriaBuilder() {
        return this.criteriaBuilder;
    }
    
    @Override
    public HqlTranslator getHqlTranslator() {
        return this.hqlTranslator;
    }
    
    @Override
    public SqmTranslatorFactory getSqmTranslatorFactory() {
        return this.sqmTranslatorFactory;
    }
    
    @Override
    public NativeQueryInterpreter getNativeQueryInterpreter() {
        return this.nativeQueryInterpreter;
    }
    
    @Override
    public QueryInterpretationCache getInterpretationCache() {
        return this.interpretationCache;
    }
    
    @Override
    public SqmFunctionRegistry getSqmFunctionRegistry() {
        return this.sqmFunctionRegistry;
    }
    
    @Override
    public void close() {
        if (this.namedObjectRepository != null) {
            this.namedObjectRepository.close();
        }
        if (this.interpretationCache != null) {
            this.interpretationCache.close();
        }
        if (this.sqmFunctionRegistry != null) {
            this.sqmFunctionRegistry.close();
        }
    }
    
    static {
        LOG_HQL_FUNCTIONS = CoreLogging.logger("ru.elementcraft.commons.__libraries__.org.hibernate.HQL_FUNCTIONS");
    }
    
    private static class FunctionContributionsImpl implements FunctionContributions
    {
        private final ServiceRegistry serviceRegistry;
        private final TypeConfiguration typeConfiguration;
        private final SqmFunctionRegistry functionRegistry;
        
        public FunctionContributionsImpl(final ServiceRegistry serviceRegistry, final TypeConfiguration typeConfiguration, final SqmFunctionRegistry functionRegistry) {
            this.serviceRegistry = serviceRegistry;
            this.typeConfiguration = typeConfiguration;
            this.functionRegistry = functionRegistry;
        }
        
        @Override
        public TypeConfiguration getTypeConfiguration() {
            return this.typeConfiguration;
        }
        
        @Override
        public SqmFunctionRegistry getFunctionRegistry() {
            return this.functionRegistry;
        }
        
        @Override
        public ServiceRegistry getServiceRegistry() {
            return this.serviceRegistry;
        }
    }
}

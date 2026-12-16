// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.SessionFactoryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.SessionFactoryImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.format.FormatMapper;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.PhysicalConnectionHandlingMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.TimestampsCacheFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.CacheLayout;
import ru.elementcraft.commons.__libraries__.org.hibernate.context.spi.CurrentTenantIdentifierResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.NullPrecedence;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.BatchFetchStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.TempTableDdlTransactionHandling;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.EntityNotFoundDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.EntityNameResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.CustomEntityDirtinessStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.StatementInspector;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.Interceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.SessionFactoryBuilder;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.internal.SessionFactoryObserverForBytecodeEnhancer;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionFactoryObserver;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.spi.BytecodeProvider;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionDescriptor;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.BootstrapContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.SessionFactoryBuilderImplementor;

public class SessionFactoryBuilderImpl implements SessionFactoryBuilderImplementor
{
    private final MetadataImplementor metadata;
    private final SessionFactoryOptionsBuilder optionsBuilder;
    private final BootstrapContext bootstrapContext;
    
    public SessionFactoryBuilderImpl(final MetadataImplementor metadata, final BootstrapContext bootstrapContext) {
        this(metadata, new SessionFactoryOptionsBuilder(metadata.getMetadataBuildingOptions().getServiceRegistry(), bootstrapContext), bootstrapContext);
    }
    
    public SessionFactoryBuilderImpl(final MetadataImplementor metadata, final SessionFactoryOptionsBuilder optionsBuilder, final BootstrapContext context) {
        this.metadata = metadata;
        this.optionsBuilder = optionsBuilder;
        this.bootstrapContext = context;
        if (metadata.getSqlFunctionMap() != null) {
            for (final Map.Entry<String, SqmFunctionDescriptor> sqlFunctionEntry : metadata.getSqlFunctionMap().entrySet()) {
                this.applySqlFunction(sqlFunctionEntry.getKey(), sqlFunctionEntry.getValue());
            }
        }
        final BytecodeProvider bytecodeProvider = metadata.getMetadataBuildingOptions().getServiceRegistry().getService(BytecodeProvider.class);
        this.addSessionFactoryObservers(new SessionFactoryObserverForBytecodeEnhancer(bytecodeProvider));
        this.addSessionFactoryObservers(new SessionFactoryObserverForNamedQueryValidation(metadata));
        this.addSessionFactoryObservers(new SessionFactoryObserverForSchemaExport(metadata));
        this.addSessionFactoryObservers(new SessionFactoryObserverForRegistration());
    }
    
    @Deprecated(since = "6.2", forRemoval = true)
    public SessionFactoryBuilderImpl(final MetadataImplementor metadata, final SessionFactoryOptionsBuilder optionsBuilder) {
        this(metadata, optionsBuilder, metadata.getTypeConfiguration().getMetadataBuildingContext().getBootstrapContext());
    }
    
    @Override
    public SessionFactoryBuilder applyBeanManager(final Object beanManager) {
        this.optionsBuilder.applyBeanManager(beanManager);
        return this;
    }
    
    @Override
    public SessionFactoryBuilder applyValidatorFactory(final Object validatorFactory) {
        this.optionsBuilder.applyValidatorFactory(validatorFactory);
        return this;
    }
    
    @Override
    public SessionFactoryBuilder applyName(final String sessionFactoryName) {
        this.optionsBuilder.applySessionFactoryName(sessionFactoryName);
        return this;
    }
    
    @Override
    public SessionFactoryBuilder applyNameAsJndiName(final boolean isJndiName) {
        this.optionsBuilder.enableSessionFactoryNameAsJndiName(isJndiName);
        return this;
    }
    
    @Override
    public SessionFactoryBuilder applyAutoClosing(final boolean enabled) {
        this.optionsBuilder.enableSessionAutoClosing(enabled);
        return this;
    }
    
    @Override
    public SessionFactoryBuilder applyAutoFlushing(final boolean enabled) {
        this.optionsBuilder.enableSessionAutoFlushing(enabled);
        return this;
    }
    
    @Override
    public SessionFactoryBuilder applyJtaTrackingByThread(final boolean enabled) {
        this.optionsBuilder.enableJtaTrackingByThread(enabled);
        return this;
    }
    
    @Override
    public SessionFactoryBuilder applyPreferUserTransactions(final boolean preferUserTransactions) {
        this.optionsBuilder.enablePreferUserTransaction(preferUserTransactions);
        return this;
    }
    
    @Override
    public SessionFactoryBuilder applyStatisticsSupport(final boolean enabled) {
        this.optionsBuilder.enableStatisticsSupport(enabled);
        return this;
    }
    
    @Override
    public SessionFactoryBuilder addSessionFactoryObservers(final SessionFactoryObserver... observers) {
        this.optionsBuilder.addSessionFactoryObservers(observers);
        return this;
    }
    
    @Override
    public SessionFactoryBuilder applyInterceptor(final Interceptor interceptor) {
        this.optionsBuilder.applyInterceptor(interceptor);
        return this;
    }
    
    @Override
    public SessionFactoryBuilder applyStatelessInterceptor(final Class<? extends Interceptor> statelessInterceptorClass) {
        this.optionsBuilder.applyStatelessInterceptor(statelessInterceptorClass);
        return this;
    }
    
    @Override
    public SessionFactoryBuilder applyStatelessInterceptor(final Supplier<? extends Interceptor> statelessInterceptorSupplier) {
        this.optionsBuilder.applyStatelessInterceptorSupplier(statelessInterceptorSupplier);
        return this;
    }
    
    @Override
    public SessionFactoryBuilder applyStatementInspector(final StatementInspector statementInspector) {
        this.optionsBuilder.applyStatementInspector(statementInspector);
        return this;
    }
    
    @Override
    public SessionFactoryBuilder applyCustomEntityDirtinessStrategy(final CustomEntityDirtinessStrategy strategy) {
        this.optionsBuilder.applyCustomEntityDirtinessStrategy(strategy);
        return this;
    }
    
    @Override
    public SessionFactoryBuilder addEntityNameResolver(final EntityNameResolver... entityNameResolvers) {
        this.optionsBuilder.addEntityNameResolvers(entityNameResolvers);
        return this;
    }
    
    @Override
    public SessionFactoryBuilder applyEntityNotFoundDelegate(final EntityNotFoundDelegate entityNotFoundDelegate) {
        this.optionsBuilder.applyEntityNotFoundDelegate(entityNotFoundDelegate);
        return this;
    }
    
    @Override
    public SessionFactoryBuilder applyIdentifierRollbackSupport(final boolean enabled) {
        this.optionsBuilder.enableIdentifierRollbackSupport(enabled);
        return this;
    }
    
    @Override
    public SessionFactoryBuilder applyNullabilityChecking(final boolean enabled) {
        this.optionsBuilder.enableNullabilityChecking(enabled);
        return this;
    }
    
    @Override
    public SessionFactoryBuilder applyLazyInitializationOutsideTransaction(final boolean enabled) {
        this.optionsBuilder.allowLazyInitializationOutsideTransaction(enabled);
        return this;
    }
    
    @Override
    public SessionFactoryBuilder applyTempTableDdlTransactionHandling(final TempTableDdlTransactionHandling handling) {
        this.optionsBuilder.applyTempTableDdlTransactionHandling(handling);
        return this;
    }
    
    @Override
    public SessionFactoryBuilder applyBatchFetchStyle(final BatchFetchStyle style) {
        this.optionsBuilder.applyBatchFetchStyle(style);
        return this;
    }
    
    @Override
    public SessionFactoryBuilder applyDelayedEntityLoaderCreations(final boolean delay) {
        this.optionsBuilder.applyDelayedEntityLoaderCreations(delay);
        return this;
    }
    
    @Override
    public SessionFactoryBuilder applyDefaultBatchFetchSize(final int size) {
        this.optionsBuilder.applyDefaultBatchFetchSize(size);
        return this;
    }
    
    @Override
    public SessionFactoryBuilder applyMaximumFetchDepth(final int depth) {
        this.optionsBuilder.applyMaximumFetchDepth(depth);
        return this;
    }
    
    @Override
    public SessionFactoryBuilder applySubselectFetchEnabled(final boolean enabled) {
        this.optionsBuilder.applySubselectFetchEnabled(enabled);
        return this;
    }
    
    @Override
    public SessionFactoryBuilder applyDefaultNullPrecedence(final NullPrecedence nullPrecedence) {
        this.optionsBuilder.applyDefaultNullPrecedence(nullPrecedence);
        return this;
    }
    
    @Override
    public SessionFactoryBuilder applyOrderingOfInserts(final boolean enabled) {
        this.optionsBuilder.enableOrderingOfInserts(enabled);
        return this;
    }
    
    @Override
    public SessionFactoryBuilder applyOrderingOfUpdates(final boolean enabled) {
        this.optionsBuilder.enableOrderingOfUpdates(enabled);
        return this;
    }
    
    @Override
    public SessionFactoryBuilder applyMultiTenancy(final boolean enabled) {
        this.optionsBuilder.applyMultiTenancy(enabled);
        return this;
    }
    
    @Override
    public SessionFactoryBuilder applyCurrentTenantIdentifierResolver(final CurrentTenantIdentifierResolver<?> resolver) {
        this.optionsBuilder.applyCurrentTenantIdentifierResolver(resolver);
        return this;
    }
    
    @Override
    public SessionFactoryBuilder applyNamedQueryCheckingOnStartup(final boolean enabled) {
        this.optionsBuilder.enableNamedQueryCheckingOnStartup(enabled);
        return this;
    }
    
    @Override
    public SessionFactoryBuilder applySecondLevelCacheSupport(final boolean enabled) {
        this.optionsBuilder.enableSecondLevelCacheSupport(enabled);
        return this;
    }
    
    @Override
    public SessionFactoryBuilder applyQueryCacheSupport(final boolean enabled) {
        this.optionsBuilder.enableQueryCacheSupport(enabled);
        return this;
    }
    
    @Override
    public SessionFactoryBuilder applyQueryCacheLayout(final CacheLayout cacheLayout) {
        this.optionsBuilder.applyQueryCacheLayout(cacheLayout);
        return this;
    }
    
    @Override
    public SessionFactoryBuilder applyTimestampsCacheFactory(final TimestampsCacheFactory factory) {
        this.optionsBuilder.applyTimestampsCacheFactory(factory);
        return this;
    }
    
    @Override
    public SessionFactoryBuilder applyCacheRegionPrefix(final String prefix) {
        this.optionsBuilder.applyCacheRegionPrefix(prefix);
        return this;
    }
    
    @Override
    public SessionFactoryBuilder applyMinimalPutsForCaching(final boolean enabled) {
        this.optionsBuilder.enableMinimalPuts(enabled);
        return this;
    }
    
    @Override
    public SessionFactoryBuilder applyStructuredCacheEntries(final boolean enabled) {
        this.optionsBuilder.enabledStructuredCacheEntries(enabled);
        return this;
    }
    
    @Override
    public SessionFactoryBuilder applyDirectReferenceCaching(final boolean enabled) {
        this.optionsBuilder.allowDirectReferenceCacheEntries(enabled);
        return this;
    }
    
    @Override
    public SessionFactoryBuilder applyAutomaticEvictionOfCollectionCaches(final boolean enabled) {
        this.optionsBuilder.enableAutoEvictCollectionCaches(enabled);
        return this;
    }
    
    @Override
    public SessionFactoryBuilder applyJdbcBatchSize(final int size) {
        this.optionsBuilder.applyJdbcBatchSize(size);
        return this;
    }
    
    @Override
    public SessionFactoryBuilder applyJdbcBatchingForVersionedEntities(final boolean enabled) {
        this.optionsBuilder.enableJdbcBatchingForVersionedEntities(enabled);
        return this;
    }
    
    @Override
    public SessionFactoryBuilder applyScrollableResultsSupport(final boolean enabled) {
        this.optionsBuilder.enableScrollableResultSupport(enabled);
        return this;
    }
    
    @Override
    public SessionFactoryBuilder applyGetGeneratedKeysSupport(final boolean enabled) {
        this.optionsBuilder.enableGeneratedKeysSupport(enabled);
        return this;
    }
    
    @Override
    public SessionFactoryBuilder applyJdbcFetchSize(final int size) {
        this.optionsBuilder.applyJdbcFetchSize(size);
        return this;
    }
    
    @Override
    public SessionFactoryBuilder applyConnectionHandlingMode(final PhysicalConnectionHandlingMode connectionHandlingMode) {
        this.optionsBuilder.applyConnectionHandlingMode(connectionHandlingMode);
        return this;
    }
    
    @Override
    public SessionFactoryBuilder applyConnectionProviderDisablesAutoCommit(final boolean providerDisablesAutoCommit) {
        this.optionsBuilder.applyConnectionProviderDisablesAutoCommit(providerDisablesAutoCommit);
        return this;
    }
    
    @Override
    public SessionFactoryBuilder applySqlComments(final boolean enabled) {
        this.optionsBuilder.enableCommentsSupport(enabled);
        return this;
    }
    
    @Override
    public SessionFactoryBuilder applySqlFunction(final String registrationName, final SqmFunctionDescriptor functionDescriptor) {
        this.optionsBuilder.applySqlFunction(registrationName, functionDescriptor);
        return this;
    }
    
    @Override
    public SessionFactoryBuilder applyCollectionsInDefaultFetchGroup(final boolean enabled) {
        this.optionsBuilder.enableCollectionInDefaultFetchGroup(enabled);
        return this;
    }
    
    @Override
    public SessionFactoryBuilder allowOutOfTransactionUpdateOperations(final boolean allow) {
        this.optionsBuilder.allowOutOfTransactionUpdateOperations(allow);
        return this;
    }
    
    @Override
    public SessionFactoryBuilder enableReleaseResourcesOnCloseEnabled(final boolean enable) {
        this.optionsBuilder.enableReleaseResourcesOnClose(enable);
        return this;
    }
    
    @Override
    public SessionFactoryBuilder enableJpaQueryCompliance(final boolean enabled) {
        this.optionsBuilder.enableJpaQueryCompliance(enabled);
        return this;
    }
    
    @Override
    public SessionFactoryBuilder enableJpaOrderByMappingCompliance(final boolean enabled) {
        this.optionsBuilder.enableJpaOrderByMappingCompliance(enabled);
        return this;
    }
    
    @Override
    public SessionFactoryBuilder enableJpaTransactionCompliance(final boolean enabled) {
        this.optionsBuilder.enableJpaTransactionCompliance(enabled);
        return this;
    }
    
    @Override
    public SessionFactoryBuilder enableJpaListCompliance(final boolean enabled) {
        this.optionsBuilder.enableJpaListCompliance(enabled);
        return this;
    }
    
    @Override
    public SessionFactoryBuilder enableJpaCascadeCompliance(final boolean enabled) {
        this.optionsBuilder.enableJpaCascadeCompliance(enabled);
        return this;
    }
    
    @Override
    public SessionFactoryBuilder enableJpaClosedCompliance(final boolean enabled) {
        this.optionsBuilder.enableJpaClosedCompliance(enabled);
        return this;
    }
    
    @Override
    public SessionFactoryBuilder applyJsonFormatMapper(final FormatMapper jsonFormatMapper) {
        this.optionsBuilder.applyJsonFormatMapper(jsonFormatMapper);
        return this;
    }
    
    @Override
    public SessionFactoryBuilder applyXmlFormatMapper(final FormatMapper xmlFormatMapper) {
        this.optionsBuilder.applyXmlFormatMapper(xmlFormatMapper);
        return this;
    }
    
    @Override
    public void disableRefreshDetachedEntity() {
        this.optionsBuilder.disableRefreshDetachedEntity();
    }
    
    @Override
    public void disableJtaTransactionAccess() {
        this.optionsBuilder.disableJtaTransactionAccess();
    }
    
    @Override
    public SessionFactory build() {
        return new SessionFactoryImpl(this.metadata, this.buildSessionFactoryOptions(), this.bootstrapContext);
    }
    
    @Override
    public SessionFactoryOptions buildSessionFactoryOptions() {
        return this.optionsBuilder.buildOptions();
    }
}

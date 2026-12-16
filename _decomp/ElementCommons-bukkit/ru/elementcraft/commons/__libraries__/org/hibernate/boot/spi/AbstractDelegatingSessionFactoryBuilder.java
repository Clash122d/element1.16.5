// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.SessionFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.format.FormatMapper;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.PhysicalConnectionHandlingMode;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.TimestampsCacheFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.CacheLayout;
import ru.elementcraft.commons.__libraries__.org.hibernate.context.spi.CurrentTenantIdentifierResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.NullPrecedence;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.BatchFetchStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.TempTableDdlTransactionHandling;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.EntityNotFoundDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.EntityNameResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.CustomEntityDirtinessStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionFactoryObserver;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.StatementInspector;
import ru.elementcraft.commons.__libraries__.org.hibernate.Interceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.SessionFactoryBuilder;

public abstract class AbstractDelegatingSessionFactoryBuilder<T extends SessionFactoryBuilder> implements SessionFactoryBuilder
{
    private final SessionFactoryBuilder delegate;
    
    public AbstractDelegatingSessionFactoryBuilder(final SessionFactoryBuilder delegate) {
        this.delegate = delegate;
    }
    
    protected abstract T getThis();
    
    protected SessionFactoryBuilder delegate() {
        return this.delegate;
    }
    
    @Override
    public T applyValidatorFactory(final Object validatorFactory) {
        this.delegate.applyValidatorFactory(validatorFactory);
        return this.getThis();
    }
    
    @Override
    public T applyBeanManager(final Object beanManager) {
        this.delegate.applyBeanManager(beanManager);
        return this.getThis();
    }
    
    @Override
    public T applyName(final String sessionFactoryName) {
        this.delegate.applyName(sessionFactoryName);
        return this.getThis();
    }
    
    @Override
    public T applyNameAsJndiName(final boolean isJndiName) {
        this.delegate.applyNameAsJndiName(isJndiName);
        return this.getThis();
    }
    
    @Override
    public T applyAutoClosing(final boolean enabled) {
        this.delegate.applyAutoClosing(enabled);
        return this.getThis();
    }
    
    @Override
    public T applyAutoFlushing(final boolean enabled) {
        this.delegate.applyAutoFlushing(enabled);
        return this.getThis();
    }
    
    @Override
    public T applyStatisticsSupport(final boolean enabled) {
        this.delegate.applyStatisticsSupport(enabled);
        return this.getThis();
    }
    
    @Override
    public T applyInterceptor(final Interceptor interceptor) {
        this.delegate.applyInterceptor(interceptor);
        return this.getThis();
    }
    
    @Override
    public T applyStatementInspector(final StatementInspector statementInspector) {
        this.delegate.applyStatementInspector(statementInspector);
        return this.getThis();
    }
    
    @Override
    public T addSessionFactoryObservers(final SessionFactoryObserver... observers) {
        this.delegate.addSessionFactoryObservers(observers);
        return this.getThis();
    }
    
    @Override
    public T applyCustomEntityDirtinessStrategy(final CustomEntityDirtinessStrategy strategy) {
        this.delegate.applyCustomEntityDirtinessStrategy(strategy);
        return this.getThis();
    }
    
    @Override
    public T addEntityNameResolver(final EntityNameResolver... entityNameResolvers) {
        this.delegate.addEntityNameResolver(entityNameResolvers);
        return this.getThis();
    }
    
    @Override
    public T applyEntityNotFoundDelegate(final EntityNotFoundDelegate entityNotFoundDelegate) {
        this.delegate.applyEntityNotFoundDelegate(entityNotFoundDelegate);
        return this.getThis();
    }
    
    @Override
    public T applyIdentifierRollbackSupport(final boolean enabled) {
        this.delegate.applyIdentifierRollbackSupport(enabled);
        return this.getThis();
    }
    
    @Override
    public T applyNullabilityChecking(final boolean enabled) {
        this.delegate.applyNullabilityChecking(enabled);
        return this.getThis();
    }
    
    @Override
    public T applyLazyInitializationOutsideTransaction(final boolean enabled) {
        this.delegate.applyLazyInitializationOutsideTransaction(enabled);
        return this.getThis();
    }
    
    @Override
    public T applyTempTableDdlTransactionHandling(final TempTableDdlTransactionHandling handling) {
        this.delegate.applyTempTableDdlTransactionHandling(handling);
        return this.getThis();
    }
    
    @Override
    public T applyBatchFetchStyle(final BatchFetchStyle style) {
        this.delegate.applyBatchFetchStyle(style);
        return this.getThis();
    }
    
    @Override
    public T applyDelayedEntityLoaderCreations(final boolean delay) {
        this.delegate.applyDelayedEntityLoaderCreations(delay);
        return this.getThis();
    }
    
    @Override
    public T applyDefaultBatchFetchSize(final int size) {
        this.delegate.applyDefaultBatchFetchSize(size);
        return this.getThis();
    }
    
    @Override
    public T applyMaximumFetchDepth(final int depth) {
        this.delegate.applyMaximumFetchDepth(depth);
        return this.getThis();
    }
    
    @Override
    public T applySubselectFetchEnabled(final boolean enabled) {
        this.delegate.applySubselectFetchEnabled(enabled);
        return this.getThis();
    }
    
    @Override
    public T applyDefaultNullPrecedence(final NullPrecedence nullPrecedence) {
        this.delegate.applyDefaultNullPrecedence(nullPrecedence);
        return this.getThis();
    }
    
    @Override
    public T applyOrderingOfInserts(final boolean enabled) {
        this.delegate.applyOrderingOfInserts(enabled);
        return this.getThis();
    }
    
    @Override
    public T applyOrderingOfUpdates(final boolean enabled) {
        this.delegate.applyOrderingOfUpdates(enabled);
        return this.getThis();
    }
    
    @Override
    public T applyMultiTenancy(final boolean enabled) {
        this.delegate.applyMultiTenancy(enabled);
        return this.getThis();
    }
    
    @Override
    public T applyCurrentTenantIdentifierResolver(final CurrentTenantIdentifierResolver<?> resolver) {
        this.delegate.applyCurrentTenantIdentifierResolver(resolver);
        return this.getThis();
    }
    
    @Override
    public T applyJtaTrackingByThread(final boolean enabled) {
        this.delegate.applyJtaTrackingByThread(enabled);
        return this.getThis();
    }
    
    @Override
    public T applyPreferUserTransactions(final boolean preferUserTransactions) {
        this.delegate.applyPreferUserTransactions(preferUserTransactions);
        return this.getThis();
    }
    
    @Override
    public T applyNamedQueryCheckingOnStartup(final boolean enabled) {
        this.delegate.applyNamedQueryCheckingOnStartup(enabled);
        return this.getThis();
    }
    
    @Override
    public T applySecondLevelCacheSupport(final boolean enabled) {
        this.delegate.applySecondLevelCacheSupport(enabled);
        return this.getThis();
    }
    
    @Override
    public T applyQueryCacheSupport(final boolean enabled) {
        this.delegate.applyQueryCacheSupport(enabled);
        return this.getThis();
    }
    
    @Override
    public T applyQueryCacheLayout(final CacheLayout cacheLayout) {
        this.delegate.applyQueryCacheLayout(cacheLayout);
        return this.getThis();
    }
    
    @Override
    public T applyTimestampsCacheFactory(final TimestampsCacheFactory factory) {
        this.delegate.applyTimestampsCacheFactory(factory);
        return this.getThis();
    }
    
    @Override
    public T applyCacheRegionPrefix(final String prefix) {
        this.delegate.applyCacheRegionPrefix(prefix);
        return this.getThis();
    }
    
    @Override
    public T applyMinimalPutsForCaching(final boolean enabled) {
        this.delegate.applyMinimalPutsForCaching(enabled);
        return this.getThis();
    }
    
    @Override
    public T applyStructuredCacheEntries(final boolean enabled) {
        this.delegate.applyStructuredCacheEntries(enabled);
        return this.getThis();
    }
    
    @Override
    public T applyDirectReferenceCaching(final boolean enabled) {
        this.delegate.applyDirectReferenceCaching(enabled);
        return this.getThis();
    }
    
    @Override
    public T applyAutomaticEvictionOfCollectionCaches(final boolean enabled) {
        this.delegate.applyAutomaticEvictionOfCollectionCaches(enabled);
        return this.getThis();
    }
    
    @Override
    public T applyJdbcBatchSize(final int size) {
        this.delegate.applyJdbcBatchSize(size);
        return this.getThis();
    }
    
    @Override
    public T applyJdbcBatchingForVersionedEntities(final boolean enabled) {
        this.delegate.applyJdbcBatchingForVersionedEntities(enabled);
        return this.getThis();
    }
    
    @Override
    public T applyScrollableResultsSupport(final boolean enabled) {
        this.delegate.applyScrollableResultsSupport(enabled);
        return this.getThis();
    }
    
    @Override
    public T applyGetGeneratedKeysSupport(final boolean enabled) {
        this.delegate.applyGetGeneratedKeysSupport(enabled);
        return this.getThis();
    }
    
    @Override
    public T applyJdbcFetchSize(final int size) {
        this.delegate.applyJdbcFetchSize(size);
        return this.getThis();
    }
    
    @Override
    public T applyConnectionProviderDisablesAutoCommit(final boolean providerDisablesAutoCommit) {
        this.delegate.applyConnectionProviderDisablesAutoCommit(providerDisablesAutoCommit);
        return this.getThis();
    }
    
    @Override
    public T applySqlComments(final boolean enabled) {
        this.delegate.applySqlComments(enabled);
        return this.getThis();
    }
    
    @Override
    public T applySqlFunction(final String registrationName, final SqmFunctionDescriptor sqlFunction) {
        this.delegate.applySqlFunction(registrationName, sqlFunction);
        return this.getThis();
    }
    
    @Override
    public T applyCollectionsInDefaultFetchGroup(final boolean enabled) {
        this.delegate.applyCollectionsInDefaultFetchGroup(enabled);
        return this.getThis();
    }
    
    @Override
    public T allowOutOfTransactionUpdateOperations(final boolean allow) {
        this.delegate.allowOutOfTransactionUpdateOperations(allow);
        return this.getThis();
    }
    
    @Override
    public T enableReleaseResourcesOnCloseEnabled(final boolean enable) {
        this.delegate.enableReleaseResourcesOnCloseEnabled(enable);
        return this.getThis();
    }
    
    @Override
    public T enableJpaQueryCompliance(final boolean enabled) {
        this.delegate.enableJpaQueryCompliance(enabled);
        return this.getThis();
    }
    
    @Override
    public T enableJpaOrderByMappingCompliance(final boolean enabled) {
        this.delegate.enableJpaOrderByMappingCompliance(enabled);
        return this.getThis();
    }
    
    @Override
    public T enableJpaTransactionCompliance(final boolean enabled) {
        this.delegate.enableJpaTransactionCompliance(enabled);
        return this.getThis();
    }
    
    @Override
    public T enableJpaCascadeCompliance(final boolean enabled) {
        this.delegate.enableJpaCascadeCompliance(enabled);
        return this.getThis();
    }
    
    @Override
    public T enableJpaListCompliance(final boolean enabled) {
        this.delegate.enableJpaListCompliance(enabled);
        return this.getThis();
    }
    
    @Override
    public T enableJpaClosedCompliance(final boolean enabled) {
        this.delegate.enableJpaClosedCompliance(enabled);
        return this.getThis();
    }
    
    @Override
    public T applyStatelessInterceptor(final Supplier<? extends Interceptor> statelessInterceptorSupplier) {
        this.delegate.applyStatelessInterceptor(statelessInterceptorSupplier);
        return this.getThis();
    }
    
    @Override
    public T applyStatelessInterceptor(final Class<? extends Interceptor> statelessInterceptorClass) {
        this.delegate.applyStatelessInterceptor(statelessInterceptorClass);
        return this.getThis();
    }
    
    @Override
    public T applyConnectionHandlingMode(final PhysicalConnectionHandlingMode connectionHandlingMode) {
        this.delegate.applyConnectionHandlingMode(connectionHandlingMode);
        return this.getThis();
    }
    
    @Override
    public T applyJsonFormatMapper(final FormatMapper jsonFormatMapper) {
        this.delegate.applyJsonFormatMapper(jsonFormatMapper);
        return this.getThis();
    }
    
    @Override
    public T applyXmlFormatMapper(final FormatMapper xmlFormatMapper) {
        this.delegate.applyXmlFormatMapper(xmlFormatMapper);
        return this.getThis();
    }
    
    @Override
    public SessionFactory build() {
        return this.delegate.build();
    }
}

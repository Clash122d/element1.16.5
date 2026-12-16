// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot;

import ru.elementcraft.commons.__libraries__.org.hibernate.SessionFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.format.FormatMapper;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.PhysicalConnectionHandlingMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.TimestampsCacheFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.CacheLayout;
import ru.elementcraft.commons.__libraries__.org.hibernate.context.spi.CurrentTenantIdentifierResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.NullPrecedence;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.BatchFetchStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.EntityNotFoundDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.EntityNameResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.CustomEntityDirtinessStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionFactoryObserver;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.StatementInspector;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.Interceptor;

public interface SessionFactoryBuilder
{
    SessionFactoryBuilder applyValidatorFactory(final Object p0);
    
    SessionFactoryBuilder applyBeanManager(final Object p0);
    
    SessionFactoryBuilder applyName(final String p0);
    
    SessionFactoryBuilder applyNameAsJndiName(final boolean p0);
    
    SessionFactoryBuilder applyAutoClosing(final boolean p0);
    
    SessionFactoryBuilder applyAutoFlushing(final boolean p0);
    
    SessionFactoryBuilder applyStatisticsSupport(final boolean p0);
    
    SessionFactoryBuilder applyInterceptor(final Interceptor p0);
    
    SessionFactoryBuilder applyStatelessInterceptor(final Class<? extends Interceptor> p0);
    
    SessionFactoryBuilder applyStatelessInterceptor(final Supplier<? extends Interceptor> p0);
    
    SessionFactoryBuilder applyStatementInspector(final StatementInspector p0);
    
    SessionFactoryBuilder addSessionFactoryObservers(final SessionFactoryObserver... p0);
    
    SessionFactoryBuilder applyCustomEntityDirtinessStrategy(final CustomEntityDirtinessStrategy p0);
    
    SessionFactoryBuilder addEntityNameResolver(final EntityNameResolver... p0);
    
    SessionFactoryBuilder applyEntityNotFoundDelegate(final EntityNotFoundDelegate p0);
    
    SessionFactoryBuilder applyIdentifierRollbackSupport(final boolean p0);
    
    SessionFactoryBuilder applyNullabilityChecking(final boolean p0);
    
    SessionFactoryBuilder applyLazyInitializationOutsideTransaction(final boolean p0);
    
    SessionFactoryBuilder applyTempTableDdlTransactionHandling(final TempTableDdlTransactionHandling p0);
    
    @Deprecated(since = "6.0")
    SessionFactoryBuilder applyBatchFetchStyle(final BatchFetchStyle p0);
    
    SessionFactoryBuilder applyDelayedEntityLoaderCreations(final boolean p0);
    
    SessionFactoryBuilder applyDefaultBatchFetchSize(final int p0);
    
    SessionFactoryBuilder applyMaximumFetchDepth(final int p0);
    
    SessionFactoryBuilder applySubselectFetchEnabled(final boolean p0);
    
    SessionFactoryBuilder applyDefaultNullPrecedence(final NullPrecedence p0);
    
    SessionFactoryBuilder applyOrderingOfInserts(final boolean p0);
    
    SessionFactoryBuilder applyOrderingOfUpdates(final boolean p0);
    
    SessionFactoryBuilder applyMultiTenancy(final boolean p0);
    
    SessionFactoryBuilder applyCurrentTenantIdentifierResolver(final CurrentTenantIdentifierResolver<?> p0);
    
    SessionFactoryBuilder applyJtaTrackingByThread(final boolean p0);
    
    SessionFactoryBuilder applyPreferUserTransactions(final boolean p0);
    
    SessionFactoryBuilder applyNamedQueryCheckingOnStartup(final boolean p0);
    
    SessionFactoryBuilder applySecondLevelCacheSupport(final boolean p0);
    
    SessionFactoryBuilder applyQueryCacheSupport(final boolean p0);
    
    @Incubating
    SessionFactoryBuilder applyQueryCacheLayout(final CacheLayout p0);
    
    SessionFactoryBuilder applyTimestampsCacheFactory(final TimestampsCacheFactory p0);
    
    SessionFactoryBuilder applyCacheRegionPrefix(final String p0);
    
    SessionFactoryBuilder applyMinimalPutsForCaching(final boolean p0);
    
    SessionFactoryBuilder applyStructuredCacheEntries(final boolean p0);
    
    SessionFactoryBuilder applyDirectReferenceCaching(final boolean p0);
    
    SessionFactoryBuilder applyAutomaticEvictionOfCollectionCaches(final boolean p0);
    
    SessionFactoryBuilder applyJdbcBatchSize(final int p0);
    
    SessionFactoryBuilder applyJdbcBatchingForVersionedEntities(final boolean p0);
    
    SessionFactoryBuilder applyScrollableResultsSupport(final boolean p0);
    
    SessionFactoryBuilder applyGetGeneratedKeysSupport(final boolean p0);
    
    SessionFactoryBuilder applyJdbcFetchSize(final int p0);
    
    SessionFactoryBuilder applyConnectionHandlingMode(final PhysicalConnectionHandlingMode p0);
    
    SessionFactoryBuilder applyConnectionProviderDisablesAutoCommit(final boolean p0);
    
    SessionFactoryBuilder applySqlComments(final boolean p0);
    
    SessionFactoryBuilder applySqlFunction(final String p0, final SqmFunctionDescriptor p1);
    
    SessionFactoryBuilder applyCollectionsInDefaultFetchGroup(final boolean p0);
    
    SessionFactoryBuilder allowOutOfTransactionUpdateOperations(final boolean p0);
    
    SessionFactoryBuilder enableReleaseResourcesOnCloseEnabled(final boolean p0);
    
    SessionFactoryBuilder enableJpaQueryCompliance(final boolean p0);
    
    SessionFactoryBuilder enableJpaOrderByMappingCompliance(final boolean p0);
    
    SessionFactoryBuilder enableJpaTransactionCompliance(final boolean p0);
    
    @Deprecated(since = "6.0")
    SessionFactoryBuilder enableJpaListCompliance(final boolean p0);
    
    SessionFactoryBuilder enableJpaCascadeCompliance(final boolean p0);
    
    SessionFactoryBuilder enableJpaClosedCompliance(final boolean p0);
    
    @Incubating
    SessionFactoryBuilder applyJsonFormatMapper(final FormatMapper p0);
    
    @Incubating
    SessionFactoryBuilder applyXmlFormatMapper(final FormatMapper p0);
    
    SessionFactory build();
}

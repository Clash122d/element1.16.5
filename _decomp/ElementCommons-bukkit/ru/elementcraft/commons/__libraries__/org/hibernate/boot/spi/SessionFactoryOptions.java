// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.ObjectJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.format.FormatMapper;
import ru.elementcraft.commons.__libraries__.org.hibernate.TimeZoneStorageStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ImmutableEntityUpdateQueryHandlingMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.spi.JpaCompliance;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.ValueHandlingMode;
import java.util.TimeZone;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.EntityNotFoundDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.EntityNameResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.CustomEntityDirtinessStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.PhysicalConnectionHandlingMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.SchemaAutoTooling;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.TimestampsCacheFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.CacheLayout;
import ru.elementcraft.commons.__libraries__.org.hibernate.context.spi.CurrentTenantIdentifierResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.NullPrecedence;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.BatchFetchStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.TempTableDdlTransactionHandling;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.BaselineSessionEventsListenerBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionFactoryObserver;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.StatementInspector;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.Interceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.StandardServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryEngineOptions;

public interface SessionFactoryOptions extends QueryEngineOptions
{
    String getUuid();
    
    StandardServiceRegistry getServiceRegistry();
    
    Object getBeanManagerReference();
    
    Object getValidatorFactoryReference();
    
    boolean isJpaBootstrap();
    
    boolean isJtaTransactionAccessEnabled();
    
    default boolean isAllowRefreshDetachedEntity() {
        return false;
    }
    
    String getSessionFactoryName();
    
    boolean isSessionFactoryNameAlsoJndiName();
    
    boolean isFlushBeforeCompletionEnabled();
    
    boolean isAutoCloseSessionEnabled();
    
    boolean isStatisticsEnabled();
    
    Interceptor getInterceptor();
    
    Supplier<? extends Interceptor> getStatelessInterceptorImplementorSupplier();
    
    StatementInspector getStatementInspector();
    
    SessionFactoryObserver[] getSessionFactoryObservers();
    
    BaselineSessionEventsListenerBuilder getBaselineSessionEventsListenerBuilder();
    
    boolean isIdentifierRollbackEnabled();
    
    boolean isCheckNullability();
    
    boolean isInitializeLazyStateOutsideTransactionsEnabled();
    
    TempTableDdlTransactionHandling getTempTableDdlTransactionHandling();
    
    @Deprecated(since = "6.0")
    BatchFetchStyle getBatchFetchStyle();
    
    boolean isDelayBatchFetchLoaderCreationsEnabled();
    
    int getDefaultBatchFetchSize();
    
    Integer getMaximumFetchDepth();
    
    boolean isSubselectFetchEnabled();
    
    NullPrecedence getDefaultNullPrecedence();
    
    boolean isOrderUpdatesEnabled();
    
    boolean isOrderInsertsEnabled();
    
    boolean isMultiTenancyEnabled();
    
    CurrentTenantIdentifierResolver<Object> getCurrentTenantIdentifierResolver();
    
    boolean isJtaTrackByThread();
    
    boolean isNamedQueryStartupCheckingEnabled();
    
    boolean isSecondLevelCacheEnabled();
    
    boolean isQueryCacheEnabled();
    
    @Incubating
    CacheLayout getQueryCacheLayout();
    
    TimestampsCacheFactory getTimestampsCacheFactory();
    
    String getCacheRegionPrefix();
    
    boolean isMinimalPutsEnabled();
    
    boolean isStructuredCacheEntriesEnabled();
    
    boolean isDirectReferenceCacheEntriesEnabled();
    
    boolean isAutoEvictCollectionCache();
    
    SchemaAutoTooling getSchemaAutoTooling();
    
    int getJdbcBatchSize();
    
    boolean isJdbcBatchVersionedData();
    
    boolean isScrollableResultSetsEnabled();
    
    boolean isGetGeneratedKeysEnabled();
    
    Integer getJdbcFetchSize();
    
    PhysicalConnectionHandlingMode getPhysicalConnectionHandlingMode();
    
    default boolean doesConnectionProviderDisableAutoCommit() {
        return false;
    }
    
    boolean isCommentsEnabled();
    
    CustomEntityDirtinessStrategy getCustomEntityDirtinessStrategy();
    
    EntityNameResolver[] getEntityNameResolvers();
    
    EntityNotFoundDelegate getEntityNotFoundDelegate();
    
    void setCheckNullability(final boolean p0);
    
    boolean isPreferUserTransaction();
    
    boolean isAllowOutOfTransactionUpdateOperations();
    
    boolean isReleaseResourcesOnCloseEnabled();
    
    TimeZone getJdbcTimeZone();
    
    default ValueHandlingMode getCriteriaValueHandlingMode() {
        return ValueHandlingMode.BIND;
    }
    
    default boolean isCriteriaCopyTreeEnabled() {
        return false;
    }
    
    default boolean getNativeJdbcParametersIgnored() {
        return false;
    }
    
    JpaCompliance getJpaCompliance();
    
    boolean isFailOnPaginationOverCollectionFetchEnabled();
    
    default ImmutableEntityUpdateQueryHandlingMode getImmutableEntityUpdateQueryHandlingMode() {
        return ImmutableEntityUpdateQueryHandlingMode.WARNING;
    }
    
    default String getDefaultCatalog() {
        return null;
    }
    
    default String getDefaultSchema() {
        return null;
    }
    
    default boolean inClauseParameterPaddingEnabled() {
        return false;
    }
    
    default boolean isPortableIntegerDivisionEnabled() {
        return false;
    }
    
    default int getQueryStatisticsMaxSize() {
        return 5000;
    }
    
    default boolean areJPACallbacksEnabled() {
        return true;
    }
    
    boolean isUseOfJdbcNamedParametersEnabled();
    
    default boolean isCollectionsInDefaultFetchGroupEnabled() {
        return false;
    }
    
    boolean isUnownedAssociationTransientCheck();
    
    @Incubating
    int getPreferredSqlTypeCodeForBoolean();
    
    @Incubating
    int getPreferredSqlTypeCodeForDuration();
    
    @Incubating
    int getPreferredSqlTypeCodeForUuid();
    
    @Incubating
    int getPreferredSqlTypeCodeForInstant();
    
    @Incubating
    int getPreferredSqlTypeCodeForArray();
    
    @Incubating
    TimeZoneStorageStrategy getDefaultTimeZoneStorageStrategy();
    
    boolean isPreferJavaTimeJdbcTypesEnabled();
    
    boolean isPreferNativeEnumTypesEnabled();
    
    @Incubating
    FormatMapper getJsonFormatMapper();
    
    @Incubating
    FormatMapper getXmlFormatMapper();
    
    @Incubating
    default JavaType<Object> getDefaultTenantIdentifierJavaType() {
        return ObjectJavaType.INSTANCE;
    }
    
    boolean isPassProcedureParameterNames();
}

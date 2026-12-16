// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.format.FormatMapper;
import ru.elementcraft.commons.__libraries__.org.hibernate.TimeZoneStorageStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ImmutableEntityUpdateQueryHandlingMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.spi.JpaCompliance;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.ValueHandlingMode;
import java.util.TimeZone;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.SqmTranslatorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.HqlTranslator;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionDescriptor;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.EntityNotFoundDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.EntityNameResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.CustomEntityDirtinessStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.PhysicalConnectionHandlingMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.SchemaAutoTooling;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.TimestampsCacheFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.CacheLayout;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.context.spi.CurrentTenantIdentifierResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.NullPrecedence;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.BatchFetchStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.TempTableDdlTransactionHandling;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.BaselineSessionEventsListenerBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionFactoryObserver;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.StatementInspector;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.spi.SqmMultiTableInsertStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.spi.SqmMultiTableMutationStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.Interceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.StandardServiceRegistry;

public class AbstractDelegatingSessionFactoryOptions implements SessionFactoryOptions
{
    private final SessionFactoryOptions delegate;
    
    public AbstractDelegatingSessionFactoryOptions(final SessionFactoryOptions delegate) {
        this.delegate = delegate;
    }
    
    protected SessionFactoryOptions delegate() {
        return this.delegate;
    }
    
    @Override
    public String getUuid() {
        return this.delegate().getUuid();
    }
    
    @Override
    public StandardServiceRegistry getServiceRegistry() {
        return this.delegate.getServiceRegistry();
    }
    
    @Override
    public boolean isJpaBootstrap() {
        return this.delegate.isJpaBootstrap();
    }
    
    @Override
    public boolean isJtaTransactionAccessEnabled() {
        return this.delegate.isJtaTransactionAccessEnabled();
    }
    
    @Override
    public boolean isAllowRefreshDetachedEntity() {
        return this.delegate.isAllowRefreshDetachedEntity();
    }
    
    @Override
    public Object getBeanManagerReference() {
        return this.delegate.getBeanManagerReference();
    }
    
    @Override
    public Object getValidatorFactoryReference() {
        return this.delegate.getValidatorFactoryReference();
    }
    
    @Override
    public String getSessionFactoryName() {
        return this.delegate.getSessionFactoryName();
    }
    
    @Override
    public boolean isSessionFactoryNameAlsoJndiName() {
        return this.delegate.isSessionFactoryNameAlsoJndiName();
    }
    
    @Override
    public boolean isFlushBeforeCompletionEnabled() {
        return this.delegate.isFlushBeforeCompletionEnabled();
    }
    
    @Override
    public boolean isAutoCloseSessionEnabled() {
        return this.delegate.isAutoCloseSessionEnabled();
    }
    
    @Override
    public boolean isStatisticsEnabled() {
        return this.delegate.isStatisticsEnabled();
    }
    
    @Override
    public Interceptor getInterceptor() {
        return this.delegate.getInterceptor();
    }
    
    @Override
    public SqmMultiTableMutationStrategy getCustomSqmMultiTableMutationStrategy() {
        return this.delegate.getCustomSqmMultiTableMutationStrategy();
    }
    
    @Override
    public SqmMultiTableInsertStrategy getCustomSqmMultiTableInsertStrategy() {
        return this.delegate.getCustomSqmMultiTableInsertStrategy();
    }
    
    @Override
    public StatementInspector getStatementInspector() {
        return this.delegate.getStatementInspector();
    }
    
    @Override
    public SessionFactoryObserver[] getSessionFactoryObservers() {
        return this.delegate.getSessionFactoryObservers();
    }
    
    @Override
    public BaselineSessionEventsListenerBuilder getBaselineSessionEventsListenerBuilder() {
        return this.delegate.getBaselineSessionEventsListenerBuilder();
    }
    
    @Override
    public boolean isIdentifierRollbackEnabled() {
        return this.delegate.isIdentifierRollbackEnabled();
    }
    
    @Override
    public boolean isCheckNullability() {
        return this.delegate.isCheckNullability();
    }
    
    @Override
    public boolean isInitializeLazyStateOutsideTransactionsEnabled() {
        return this.delegate.isInitializeLazyStateOutsideTransactionsEnabled();
    }
    
    @Override
    public TempTableDdlTransactionHandling getTempTableDdlTransactionHandling() {
        return this.delegate.getTempTableDdlTransactionHandling();
    }
    
    @Override
    public BatchFetchStyle getBatchFetchStyle() {
        return this.delegate.getBatchFetchStyle();
    }
    
    @Override
    public boolean isDelayBatchFetchLoaderCreationsEnabled() {
        return this.delegate.isDelayBatchFetchLoaderCreationsEnabled();
    }
    
    @Override
    public int getDefaultBatchFetchSize() {
        return this.delegate.getDefaultBatchFetchSize();
    }
    
    @Override
    public Integer getMaximumFetchDepth() {
        return this.delegate.getMaximumFetchDepth();
    }
    
    @Override
    public boolean isSubselectFetchEnabled() {
        return this.delegate.isSubselectFetchEnabled();
    }
    
    @Override
    public NullPrecedence getDefaultNullPrecedence() {
        return this.delegate.getDefaultNullPrecedence();
    }
    
    @Override
    public boolean isOrderUpdatesEnabled() {
        return this.delegate.isOrderUpdatesEnabled();
    }
    
    @Override
    public boolean isOrderInsertsEnabled() {
        return this.delegate.isOrderInsertsEnabled();
    }
    
    @Override
    public boolean isMultiTenancyEnabled() {
        return this.delegate.isMultiTenancyEnabled();
    }
    
    @Override
    public CurrentTenantIdentifierResolver<Object> getCurrentTenantIdentifierResolver() {
        return this.delegate.getCurrentTenantIdentifierResolver();
    }
    
    @Override
    public JavaType<Object> getDefaultTenantIdentifierJavaType() {
        return this.delegate.getDefaultTenantIdentifierJavaType();
    }
    
    @Override
    public boolean isJtaTrackByThread() {
        return this.delegate.isJtaTrackByThread();
    }
    
    @Override
    public boolean isNamedQueryStartupCheckingEnabled() {
        return this.delegate.isNamedQueryStartupCheckingEnabled();
    }
    
    @Override
    public boolean isAllowOutOfTransactionUpdateOperations() {
        return this.delegate.isAllowOutOfTransactionUpdateOperations();
    }
    
    @Override
    public boolean isReleaseResourcesOnCloseEnabled() {
        return this.delegate.isReleaseResourcesOnCloseEnabled();
    }
    
    @Override
    public boolean isSecondLevelCacheEnabled() {
        return this.delegate.isSecondLevelCacheEnabled();
    }
    
    @Override
    public boolean isQueryCacheEnabled() {
        return this.delegate.isQueryCacheEnabled();
    }
    
    @Override
    public CacheLayout getQueryCacheLayout() {
        return this.delegate.getQueryCacheLayout();
    }
    
    @Override
    public TimestampsCacheFactory getTimestampsCacheFactory() {
        return this.delegate.getTimestampsCacheFactory();
    }
    
    @Override
    public String getCacheRegionPrefix() {
        return this.delegate.getCacheRegionPrefix();
    }
    
    @Override
    public boolean isMinimalPutsEnabled() {
        return this.delegate.isMinimalPutsEnabled();
    }
    
    @Override
    public boolean isStructuredCacheEntriesEnabled() {
        return this.delegate.isStructuredCacheEntriesEnabled();
    }
    
    @Override
    public boolean isDirectReferenceCacheEntriesEnabled() {
        return this.delegate.isDirectReferenceCacheEntriesEnabled();
    }
    
    @Override
    public boolean isAutoEvictCollectionCache() {
        return this.delegate.isAutoEvictCollectionCache();
    }
    
    @Override
    public SchemaAutoTooling getSchemaAutoTooling() {
        return this.delegate.getSchemaAutoTooling();
    }
    
    @Override
    public int getJdbcBatchSize() {
        return this.delegate.getJdbcBatchSize();
    }
    
    @Override
    public boolean isJdbcBatchVersionedData() {
        return this.delegate.isJdbcBatchVersionedData();
    }
    
    @Override
    public boolean isScrollableResultSetsEnabled() {
        return this.delegate.isScrollableResultSetsEnabled();
    }
    
    @Override
    public boolean isGetGeneratedKeysEnabled() {
        return this.delegate.isGetGeneratedKeysEnabled();
    }
    
    @Override
    public Integer getJdbcFetchSize() {
        return this.delegate.getJdbcFetchSize();
    }
    
    @Override
    public PhysicalConnectionHandlingMode getPhysicalConnectionHandlingMode() {
        return this.delegate.getPhysicalConnectionHandlingMode();
    }
    
    @Override
    public boolean doesConnectionProviderDisableAutoCommit() {
        return this.delegate.doesConnectionProviderDisableAutoCommit();
    }
    
    @Override
    public boolean isCommentsEnabled() {
        return this.delegate.isCommentsEnabled();
    }
    
    @Override
    public CustomEntityDirtinessStrategy getCustomEntityDirtinessStrategy() {
        return this.delegate.getCustomEntityDirtinessStrategy();
    }
    
    @Override
    public EntityNameResolver[] getEntityNameResolvers() {
        return this.delegate.getEntityNameResolvers();
    }
    
    @Override
    public EntityNotFoundDelegate getEntityNotFoundDelegate() {
        return this.delegate.getEntityNotFoundDelegate();
    }
    
    @Override
    public Map<String, SqmFunctionDescriptor> getCustomSqlFunctionMap() {
        return this.delegate.getCustomSqlFunctionMap();
    }
    
    @Override
    public void setCheckNullability(final boolean enabled) {
        this.delegate.setCheckNullability(enabled);
    }
    
    @Override
    public boolean isPreferUserTransaction() {
        return this.delegate.isPreferUserTransaction();
    }
    
    @Override
    public Supplier<? extends Interceptor> getStatelessInterceptorImplementorSupplier() {
        return this.delegate.getStatelessInterceptorImplementorSupplier();
    }
    
    @Override
    public HqlTranslator getCustomHqlTranslator() {
        return this.delegate.getCustomHqlTranslator();
    }
    
    @Override
    public SqmTranslatorFactory getCustomSqmTranslatorFactory() {
        return this.delegate.getCustomSqmTranslatorFactory();
    }
    
    @Override
    public TimeZone getJdbcTimeZone() {
        return this.delegate.getJdbcTimeZone();
    }
    
    @Override
    public ValueHandlingMode getCriteriaValueHandlingMode() {
        return this.delegate.getCriteriaValueHandlingMode();
    }
    
    @Override
    public boolean isCriteriaCopyTreeEnabled() {
        return this.delegate.isCriteriaCopyTreeEnabled();
    }
    
    @Override
    public boolean getNativeJdbcParametersIgnored() {
        return this.delegate.getNativeJdbcParametersIgnored();
    }
    
    @Override
    public JpaCompliance getJpaCompliance() {
        return this.delegate.getJpaCompliance();
    }
    
    @Override
    public boolean isFailOnPaginationOverCollectionFetchEnabled() {
        return this.delegate.isFailOnPaginationOverCollectionFetchEnabled();
    }
    
    @Override
    public ImmutableEntityUpdateQueryHandlingMode getImmutableEntityUpdateQueryHandlingMode() {
        return this.delegate.getImmutableEntityUpdateQueryHandlingMode();
    }
    
    @Override
    public String getDefaultCatalog() {
        return this.delegate.getDefaultCatalog();
    }
    
    @Override
    public String getDefaultSchema() {
        return this.delegate.getDefaultSchema();
    }
    
    @Override
    public boolean inClauseParameterPaddingEnabled() {
        return this.delegate.inClauseParameterPaddingEnabled();
    }
    
    @Override
    public boolean isPortableIntegerDivisionEnabled() {
        return this.delegate.isPortableIntegerDivisionEnabled();
    }
    
    @Override
    public int getQueryStatisticsMaxSize() {
        return this.delegate.getQueryStatisticsMaxSize();
    }
    
    @Override
    public boolean areJPACallbacksEnabled() {
        return this.delegate.areJPACallbacksEnabled();
    }
    
    @Override
    public boolean isCollectionsInDefaultFetchGroupEnabled() {
        return this.delegate.isCollectionsInDefaultFetchGroupEnabled();
    }
    
    @Override
    public boolean isUnownedAssociationTransientCheck() {
        return this.delegate.isUnownedAssociationTransientCheck();
    }
    
    @Override
    public boolean isUseOfJdbcNamedParametersEnabled() {
        return this.delegate().isUseOfJdbcNamedParametersEnabled();
    }
    
    @Override
    public SqmFunctionRegistry getCustomSqmFunctionRegistry() {
        return this.delegate().getCustomSqmFunctionRegistry();
    }
    
    @Override
    public int getPreferredSqlTypeCodeForBoolean() {
        return this.delegate.getPreferredSqlTypeCodeForBoolean();
    }
    
    @Override
    public int getPreferredSqlTypeCodeForDuration() {
        return this.delegate.getPreferredSqlTypeCodeForDuration();
    }
    
    @Override
    public int getPreferredSqlTypeCodeForUuid() {
        return this.delegate.getPreferredSqlTypeCodeForUuid();
    }
    
    @Override
    public int getPreferredSqlTypeCodeForInstant() {
        return this.delegate.getPreferredSqlTypeCodeForInstant();
    }
    
    @Override
    public int getPreferredSqlTypeCodeForArray() {
        return this.delegate.getPreferredSqlTypeCodeForArray();
    }
    
    @Override
    public TimeZoneStorageStrategy getDefaultTimeZoneStorageStrategy() {
        return this.delegate.getDefaultTimeZoneStorageStrategy();
    }
    
    @Override
    public boolean isPreferJavaTimeJdbcTypesEnabled() {
        return this.delegate.isPreferJavaTimeJdbcTypesEnabled();
    }
    
    @Override
    public boolean isPreferNativeEnumTypesEnabled() {
        return this.delegate.isPreferNativeEnumTypesEnabled();
    }
    
    @Override
    public FormatMapper getJsonFormatMapper() {
        return this.delegate.getJsonFormatMapper();
    }
    
    @Override
    public FormatMapper getXmlFormatMapper() {
        return this.delegate.getXmlFormatMapper();
    }
    
    @Override
    public boolean isPassProcedureParameterNames() {
        return this.delegate.isPassProcedureParameterNames();
    }
}

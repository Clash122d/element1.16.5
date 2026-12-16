// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.stat;

import java.util.Map;
import java.time.Instant;

public interface Statistics
{
    public static final int DEFAULT_QUERY_STATISTICS_MAX_SIZE = 5000;
    
    boolean isStatisticsEnabled();
    
    void setStatisticsEnabled(final boolean p0);
    
    void clear();
    
    void logSummary();
    
    EntityStatistics getEntityStatistics(final String p0);
    
    CollectionStatistics getCollectionStatistics(final String p0);
    
    NaturalIdStatistics getNaturalIdStatistics(final String p0);
    
    QueryStatistics getQueryStatistics(final String p0);
    
    CacheRegionStatistics getDomainDataRegionStatistics(final String p0);
    
    CacheRegionStatistics getQueryRegionStatistics(final String p0);
    
    CacheRegionStatistics getCacheRegionStatistics(final String p0);
    
    long getEntityDeleteCount();
    
    long getEntityInsertCount();
    
    long getEntityLoadCount();
    
    long getEntityFetchCount();
    
    long getEntityUpdateCount();
    
    long getQueryExecutionCount();
    
    long getQueryExecutionMaxTime();
    
    String getQueryExecutionMaxTimeQueryString();
    
    long getQueryCacheHitCount();
    
    long getQueryCacheMissCount();
    
    long getQueryCachePutCount();
    
    long getNaturalIdQueryExecutionCount();
    
    long getNaturalIdQueryExecutionMaxTime();
    
    String getNaturalIdQueryExecutionMaxTimeRegion();
    
    String getNaturalIdQueryExecutionMaxTimeEntity();
    
    long getNaturalIdCacheHitCount();
    
    long getNaturalIdCacheMissCount();
    
    long getNaturalIdCachePutCount();
    
    long getUpdateTimestampsCacheHitCount();
    
    long getUpdateTimestampsCacheMissCount();
    
    long getUpdateTimestampsCachePutCount();
    
    long getFlushCount();
    
    long getConnectCount();
    
    long getSecondLevelCacheHitCount();
    
    long getSecondLevelCacheMissCount();
    
    long getSecondLevelCachePutCount();
    
    long getSessionCloseCount();
    
    long getSessionOpenCount();
    
    long getCollectionLoadCount();
    
    long getCollectionFetchCount();
    
    long getCollectionUpdateCount();
    
    long getCollectionRemoveCount();
    
    long getCollectionRecreateCount();
    
    Instant getStart();
    
    @Deprecated(since = "6.0")
    long getStartTime();
    
    String[] getQueries();
    
    Map<String, Long> getSlowQueries();
    
    String[] getEntityNames();
    
    String[] getCollectionRoleNames();
    
    String[] getSecondLevelCacheRegionNames();
    
    long getSuccessfulTransactionCount();
    
    long getTransactionCount();
    
    long getPrepareStatementCount();
    
    long getCloseStatementCount();
    
    long getOptimisticFailureCount();
    
    long getQueryPlanCacheHitCount();
    
    long getQueryPlanCacheMissCount();
}

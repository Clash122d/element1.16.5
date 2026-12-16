// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.stat.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.stat.EntityStatistics;
import ru.elementcraft.commons.__libraries__.org.hibernate.stat.CollectionStatistics;
import ru.elementcraft.commons.__libraries__.org.hibernate.stat.NaturalIdStatistics;
import ru.elementcraft.commons.__libraries__.org.hibernate.stat.QueryStatistics;
import ru.elementcraft.commons.__libraries__.org.hibernate.stat.CacheRegionStatistics;
import java.util.function.BiFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.QueryResultsRegion;
import org.checkerframework.dataflow.qual.SideEffectFree;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.QueryResultsCache;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.Region;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.NavigableRole;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.NullnessUtil;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.SessionFactoryOptions;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.LongAdder;
import java.time.Instant;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.CacheImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.MappingMetamodelImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;
import ru.elementcraft.commons.__libraries__.org.hibernate.stat.spi.StatisticsImplementor;

public class StatisticsImpl implements StatisticsImplementor, Service
{
    private static final CoreMessageLogger LOG;
    private final MappingMetamodelImplementor metamodel;
    private final CacheImplementor cache;
    private final String[] allEntityNames;
    private final String[] allCollectionRoles;
    private final boolean secondLevelCacheEnabled;
    private final boolean queryCacheEnabled;
    private volatile boolean isStatisticsEnabled;
    private volatile Instant startTime;
    private final LongAdder sessionOpenCount;
    private final LongAdder sessionCloseCount;
    private final LongAdder flushCount;
    private final LongAdder connectCount;
    private final LongAdder prepareStatementCount;
    private final LongAdder closeStatementCount;
    private final LongAdder entityLoadCount;
    private final LongAdder entityUpdateCount;
    private final LongAdder entityInsertCount;
    private final LongAdder entityDeleteCount;
    private final LongAdder entityFetchCount;
    private final LongAdder collectionLoadCount;
    private final LongAdder collectionUpdateCount;
    private final LongAdder collectionRemoveCount;
    private final LongAdder collectionRecreateCount;
    private final LongAdder collectionFetchCount;
    private final LongAdder secondLevelCacheHitCount;
    private final LongAdder secondLevelCacheMissCount;
    private final LongAdder secondLevelCachePutCount;
    private final LongAdder naturalIdCacheHitCount;
    private final LongAdder naturalIdCacheMissCount;
    private final LongAdder naturalIdCachePutCount;
    private final LongAdder naturalIdQueryExecutionCount;
    private final AtomicLong naturalIdQueryExecutionMaxTime;
    private volatile String naturalIdQueryExecutionMaxTimeRegion;
    private volatile String naturalIdQueryExecutionMaxTimeEntity;
    private final LongAdder queryExecutionCount;
    private final AtomicLong queryExecutionMaxTime;
    private volatile String queryExecutionMaxTimeQueryString;
    private final LongAdder queryCacheHitCount;
    private final LongAdder queryCacheMissCount;
    private final LongAdder queryCachePutCount;
    private final LongAdder queryPlanCacheHitCount;
    private final LongAdder queryPlanCacheMissCount;
    private final LongAdder updateTimestampsCacheHitCount;
    private final LongAdder updateTimestampsCacheMissCount;
    private final LongAdder updateTimestampsCachePutCount;
    private final LongAdder committedTransactionCount;
    private final LongAdder transactionCount;
    private final LongAdder optimisticFailureCount;
    private final StatsNamedContainer<EntityStatisticsImpl> entityStatsMap;
    private final StatsNamedContainer<NaturalIdStatisticsImpl> naturalIdQueryStatsMap;
    private final StatsNamedContainer<CollectionStatisticsImpl> collectionStatsMap;
    private final StatsNamedContainer<QueryStatisticsImpl> queryStatsMap;
    private final StatsNamedContainer<CacheRegionStatisticsImpl> l2CacheStatsMap;
    private final Map<String, Long> slowQueries;
    
    public StatisticsImpl(final SessionFactoryImplementor sessionFactory) {
        this.sessionOpenCount = new LongAdder();
        this.sessionCloseCount = new LongAdder();
        this.flushCount = new LongAdder();
        this.connectCount = new LongAdder();
        this.prepareStatementCount = new LongAdder();
        this.closeStatementCount = new LongAdder();
        this.entityLoadCount = new LongAdder();
        this.entityUpdateCount = new LongAdder();
        this.entityInsertCount = new LongAdder();
        this.entityDeleteCount = new LongAdder();
        this.entityFetchCount = new LongAdder();
        this.collectionLoadCount = new LongAdder();
        this.collectionUpdateCount = new LongAdder();
        this.collectionRemoveCount = new LongAdder();
        this.collectionRecreateCount = new LongAdder();
        this.collectionFetchCount = new LongAdder();
        this.secondLevelCacheHitCount = new LongAdder();
        this.secondLevelCacheMissCount = new LongAdder();
        this.secondLevelCachePutCount = new LongAdder();
        this.naturalIdCacheHitCount = new LongAdder();
        this.naturalIdCacheMissCount = new LongAdder();
        this.naturalIdCachePutCount = new LongAdder();
        this.naturalIdQueryExecutionCount = new LongAdder();
        this.naturalIdQueryExecutionMaxTime = new AtomicLong();
        this.queryExecutionCount = new LongAdder();
        this.queryExecutionMaxTime = new AtomicLong();
        this.queryCacheHitCount = new LongAdder();
        this.queryCacheMissCount = new LongAdder();
        this.queryCachePutCount = new LongAdder();
        this.queryPlanCacheHitCount = new LongAdder();
        this.queryPlanCacheMissCount = new LongAdder();
        this.updateTimestampsCacheHitCount = new LongAdder();
        this.updateTimestampsCacheMissCount = new LongAdder();
        this.updateTimestampsCachePutCount = new LongAdder();
        this.committedTransactionCount = new LongAdder();
        this.transactionCount = new LongAdder();
        this.optimisticFailureCount = new LongAdder();
        this.entityStatsMap = new StatsNamedContainer<EntityStatisticsImpl>();
        this.naturalIdQueryStatsMap = new StatsNamedContainer<NaturalIdStatisticsImpl>();
        this.collectionStatsMap = new StatsNamedContainer<CollectionStatisticsImpl>();
        this.l2CacheStatsMap = new StatsNamedContainer<CacheRegionStatisticsImpl>();
        this.slowQueries = new ConcurrentHashMap<String, Long>();
        Objects.requireNonNull(sessionFactory);
        final SessionFactoryOptions sessionFactoryOptions = sessionFactory.getSessionFactoryOptions();
        this.queryStatsMap = new StatsNamedContainer<QueryStatisticsImpl>(sessionFactoryOptions.getQueryStatisticsMaxSize(), 20);
        this.resetStart();
        this.metamodel = sessionFactory.getRuntimeMetamodels().getMappingMetamodel();
        this.cache = sessionFactory.getCache();
        this.secondLevelCacheEnabled = sessionFactoryOptions.isSecondLevelCacheEnabled();
        this.queryCacheEnabled = sessionFactoryOptions.isQueryCacheEnabled();
        final List<String> entityNames = new ArrayList<String>();
        this.metamodel.forEachEntityDescriptor(entityDescriptor -> entityNames.add(entityDescriptor.getEntityName()));
        this.allEntityNames = entityNames.toArray(new String[0]);
        final List<String> collectionRoles = new ArrayList<String>();
        this.metamodel.forEachCollectionDescriptor(collectionDescriptor -> collectionRoles.add(collectionDescriptor.getRole()));
        this.allCollectionRoles = collectionRoles.toArray(new String[0]);
    }
    
    @Override
    public void clear() {
        this.secondLevelCacheHitCount.reset();
        this.secondLevelCacheMissCount.reset();
        this.secondLevelCachePutCount.reset();
        this.naturalIdCacheHitCount.reset();
        this.naturalIdCacheMissCount.reset();
        this.naturalIdCachePutCount.reset();
        this.naturalIdQueryExecutionCount.reset();
        this.naturalIdQueryExecutionMaxTime.set(0L);
        this.naturalIdQueryExecutionMaxTimeRegion = null;
        this.naturalIdQueryExecutionMaxTimeEntity = null;
        this.sessionCloseCount.reset();
        this.sessionOpenCount.reset();
        this.flushCount.reset();
        this.connectCount.reset();
        this.prepareStatementCount.reset();
        this.closeStatementCount.reset();
        this.entityDeleteCount.reset();
        this.entityInsertCount.reset();
        this.entityUpdateCount.reset();
        this.entityLoadCount.reset();
        this.entityFetchCount.reset();
        this.collectionRemoveCount.reset();
        this.collectionUpdateCount.reset();
        this.collectionRecreateCount.reset();
        this.collectionLoadCount.reset();
        this.collectionFetchCount.reset();
        this.queryExecutionCount.reset();
        this.queryCacheHitCount.reset();
        this.queryExecutionMaxTime.set(0L);
        this.queryExecutionMaxTimeQueryString = null;
        this.queryCacheMissCount.reset();
        this.queryCachePutCount.reset();
        this.updateTimestampsCacheMissCount.reset();
        this.updateTimestampsCacheHitCount.reset();
        this.updateTimestampsCachePutCount.reset();
        this.transactionCount.reset();
        this.committedTransactionCount.reset();
        this.optimisticFailureCount.reset();
        this.entityStatsMap.clear();
        this.collectionStatsMap.clear();
        this.naturalIdQueryStatsMap.clear();
        this.l2CacheStatsMap.clear();
        this.queryStatsMap.clear();
        this.queryPlanCacheHitCount.reset();
        this.queryPlanCacheMissCount.reset();
        this.resetStart();
    }
    
    private void resetStart() {
        this.startTime = Instant.now();
    }
    
    @Override
    public Instant getStart() {
        return this.startTime;
    }
    
    @Override
    public long getStartTime() {
        return this.startTime.toEpochMilli();
    }
    
    @Override
    public boolean isStatisticsEnabled() {
        return this.isStatisticsEnabled;
    }
    
    @Override
    public void setStatisticsEnabled(final boolean enabled) {
        this.isStatisticsEnabled = enabled;
    }
    
    @Override
    public String[] getEntityNames() {
        return this.allEntityNames;
    }
    
    @Override
    public EntityStatisticsImpl getEntityStatistics(final String entityName) {
        return NullnessUtil.castNonNull(this.entityStatsMap.getOrCompute(entityName, this::instantiateEntityStatistics));
    }
    
    @Override
    public long getEntityLoadCount() {
        return this.entityLoadCount.sum();
    }
    
    @Override
    public long getEntityFetchCount() {
        return this.entityFetchCount.sum();
    }
    
    @Override
    public long getEntityDeleteCount() {
        return this.entityDeleteCount.sum();
    }
    
    @Override
    public long getEntityInsertCount() {
        return this.entityInsertCount.sum();
    }
    
    @Override
    public long getEntityUpdateCount() {
        return this.entityUpdateCount.sum();
    }
    
    @Override
    public long getOptimisticFailureCount() {
        return this.optimisticFailureCount.sum();
    }
    
    @Override
    public void loadEntity(final String entityName) {
        this.entityLoadCount.increment();
        this.getEntityStatistics(entityName).incrementLoadCount();
    }
    
    @Override
    public void fetchEntity(final String entityName) {
        this.entityFetchCount.increment();
        this.getEntityStatistics(entityName).incrementFetchCount();
    }
    
    @Override
    public void updateEntity(final String entityName) {
        this.entityUpdateCount.increment();
        this.getEntityStatistics(entityName).incrementUpdateCount();
    }
    
    @Override
    public void insertEntity(final String entityName) {
        this.entityInsertCount.increment();
        this.getEntityStatistics(entityName).incrementInsertCount();
    }
    
    @Override
    public void deleteEntity(final String entityName) {
        this.entityDeleteCount.increment();
        this.getEntityStatistics(entityName).incrementDeleteCount();
    }
    
    @Override
    public void optimisticFailure(final String entityName) {
        this.optimisticFailureCount.increment();
        this.getEntityStatistics(entityName).incrementOptimisticFailureCount();
    }
    
    @Override
    public void entityCachePut(final NavigableRole entityName, final String regionName) {
        this.secondLevelCachePutCount.increment();
        this.getDomainDataRegionStatistics(regionName).incrementPutCount();
        this.getEntityStatistics(entityName.getFullPath()).incrementCachePutCount();
    }
    
    @Override
    public void entityCacheHit(final NavigableRole entityName, final String regionName) {
        this.secondLevelCacheHitCount.increment();
        this.getDomainDataRegionStatistics(regionName).incrementHitCount();
        this.getEntityStatistics(entityName.getFullPath()).incrementCacheHitCount();
    }
    
    @Override
    public void entityCacheMiss(final NavigableRole entityName, final String regionName) {
        this.secondLevelCacheMissCount.increment();
        this.getDomainDataRegionStatistics(regionName).incrementMissCount();
        this.getEntityStatistics(entityName.getFullPath()).incrementCacheMissCount();
    }
    
    @Override
    public String[] getCollectionRoleNames() {
        return this.allCollectionRoles;
    }
    
    @Override
    public CollectionStatisticsImpl getCollectionStatistics(final String role) {
        return NullnessUtil.castNonNull(this.collectionStatsMap.getOrCompute(role, this::instantiateCollectionStatistics));
    }
    
    @Override
    public long getCollectionLoadCount() {
        return this.collectionLoadCount.sum();
    }
    
    @Override
    public long getCollectionFetchCount() {
        return this.collectionFetchCount.sum();
    }
    
    @Override
    public long getCollectionUpdateCount() {
        return this.collectionUpdateCount.sum();
    }
    
    @Override
    public long getCollectionRemoveCount() {
        return this.collectionRemoveCount.sum();
    }
    
    @Override
    public long getCollectionRecreateCount() {
        return this.collectionRecreateCount.sum();
    }
    
    @Override
    public void loadCollection(final String role) {
        this.collectionLoadCount.increment();
        this.getCollectionStatistics(role).incrementLoadCount();
    }
    
    @Override
    public void fetchCollection(final String role) {
        this.collectionFetchCount.increment();
        this.getCollectionStatistics(role).incrementFetchCount();
    }
    
    @Override
    public void updateCollection(final String role) {
        this.collectionUpdateCount.increment();
        this.getCollectionStatistics(role).incrementUpdateCount();
    }
    
    @Override
    public void recreateCollection(final String role) {
        this.collectionRecreateCount.increment();
        this.getCollectionStatistics(role).incrementRecreateCount();
    }
    
    @Override
    public void removeCollection(final String role) {
        this.collectionRemoveCount.increment();
        this.getCollectionStatistics(role).incrementRemoveCount();
    }
    
    @Override
    public void collectionCachePut(final NavigableRole collectionRole, final String regionName) {
        this.secondLevelCachePutCount.increment();
        this.getDomainDataRegionStatistics(regionName).incrementPutCount();
        this.getCollectionStatistics(collectionRole.getFullPath()).incrementCachePutCount();
    }
    
    @Override
    public void collectionCacheHit(final NavigableRole collectionRole, final String regionName) {
        this.secondLevelCacheHitCount.increment();
        this.getDomainDataRegionStatistics(regionName).incrementHitCount();
        this.getCollectionStatistics(collectionRole.getFullPath()).incrementCacheHitCount();
    }
    
    @Override
    public void collectionCacheMiss(final NavigableRole collectionRole, final String regionName) {
        this.secondLevelCacheMissCount.increment();
        this.getDomainDataRegionStatistics(regionName).incrementMissCount();
        this.getCollectionStatistics(collectionRole.getFullPath()).incrementCacheMissCount();
    }
    
    @Override
    public NaturalIdStatisticsImpl getNaturalIdStatistics(final String rootEntityName) {
        return NullnessUtil.castNonNull(this.naturalIdQueryStatsMap.getOrCompute(rootEntityName, this::instantiateNaturalStatistics));
    }
    
    @Override
    public long getNaturalIdQueryExecutionCount() {
        return this.naturalIdQueryExecutionCount.sum();
    }
    
    @Override
    public long getNaturalIdQueryExecutionMaxTime() {
        return this.naturalIdQueryExecutionMaxTime.get();
    }
    
    @Override
    public String getNaturalIdQueryExecutionMaxTimeRegion() {
        return this.naturalIdQueryExecutionMaxTimeRegion;
    }
    
    @Override
    public String getNaturalIdQueryExecutionMaxTimeEntity() {
        return this.naturalIdQueryExecutionMaxTimeEntity;
    }
    
    @Override
    public long getNaturalIdCacheHitCount() {
        return this.naturalIdCacheHitCount.sum();
    }
    
    @Override
    public long getNaturalIdCacheMissCount() {
        return this.naturalIdCacheMissCount.sum();
    }
    
    @Override
    public long getNaturalIdCachePutCount() {
        return this.naturalIdCachePutCount.sum();
    }
    
    @Override
    public void naturalIdCachePut(final NavigableRole rootEntityName, final String regionName) {
        this.naturalIdCachePutCount.increment();
        this.getDomainDataRegionStatistics(regionName).incrementPutCount();
        this.getNaturalIdStatistics(rootEntityName.getFullPath()).incrementCachePutCount();
    }
    
    @Override
    public void naturalIdCacheHit(final NavigableRole rootEntityName, final String regionName) {
        this.naturalIdCacheHitCount.increment();
        this.getDomainDataRegionStatistics(regionName).incrementHitCount();
        this.getNaturalIdStatistics(rootEntityName.getFullPath()).incrementCacheHitCount();
    }
    
    @Override
    public void naturalIdCacheMiss(final NavigableRole rootEntityName, final String regionName) {
        this.naturalIdCacheMissCount.increment();
        this.getDomainDataRegionStatistics(regionName).incrementMissCount();
        this.getNaturalIdStatistics(rootEntityName.getFullPath()).incrementCacheMissCount();
    }
    
    @Override
    public void naturalIdQueryExecuted(final String rootEntityName, final long time) {
        this.naturalIdQueryExecutionCount.increment();
        boolean isLongestQuery;
        for (long old = this.naturalIdQueryExecutionMaxTime.get(); (isLongestQuery = (time > old)) && !this.naturalIdQueryExecutionMaxTime.compareAndSet(old, time); old = this.naturalIdQueryExecutionMaxTime.get()) {}
        if (isLongestQuery) {
            this.naturalIdQueryExecutionMaxTimeEntity = rootEntityName;
        }
        final EntityPersister rootEntityPersister = this.metamodel.getEntityDescriptor(rootEntityName);
        this.getNaturalIdStatistics(rootEntityName).queryExecuted(time);
        if (isLongestQuery && rootEntityPersister.hasNaturalIdCache()) {
            this.naturalIdQueryExecutionMaxTimeRegion = rootEntityPersister.getNaturalIdCacheAccessStrategy().getRegion().getName();
        }
    }
    
    @Override
    public String[] getSecondLevelCacheRegionNames() {
        return this.cache.getCacheRegionNames().toArray(new String[0]);
    }
    
    @Override
    public CacheRegionStatisticsImpl getDomainDataRegionStatistics(final String regionName) {
        return NullnessUtil.castNonNull(this.l2CacheStatsMap.getOrCompute(regionName, this::instantiateCacheRegionStatistics));
    }
    
    @Override
    public CacheRegionStatisticsImpl getQueryRegionStatistics(final String regionName) {
        return this.l2CacheStatsMap.getOrCompute(regionName, new Function<String, CacheRegionStatisticsImpl>() {
            @Override
            public CacheRegionStatisticsImpl apply(final String regionName1) {
                return StatisticsImpl.this.computeQueryRegionStatistics(regionName1);
            }
        });
    }
    
    private CacheRegionStatisticsImpl computeQueryRegionStatistics(final String regionName) {
        final QueryResultsCache regionAccess = this.cache.getQueryResultsCacheStrictly(regionName);
        if (regionAccess == null) {
            return null;
        }
        return new CacheRegionStatisticsImpl(regionAccess.getRegion());
    }
    
    @Override
    public CacheRegionStatisticsImpl getCacheRegionStatistics(final String regionName) {
        if (!this.secondLevelCacheEnabled) {
            return null;
        }
        return this.l2CacheStatsMap.getOrCompute(regionName, new Function<String, CacheRegionStatisticsImpl>() {
            @Override
            public CacheRegionStatisticsImpl apply(final String regionName1) {
                return StatisticsImpl.this.createCacheRegionStatistics(regionName1);
            }
        });
    }
    
    @Override
    public long getSecondLevelCacheHitCount() {
        return this.secondLevelCacheHitCount.sum();
    }
    
    @Override
    public long getSecondLevelCacheMissCount() {
        return this.secondLevelCacheMissCount.sum();
    }
    
    @Override
    public long getSecondLevelCachePutCount() {
        return this.secondLevelCachePutCount.sum();
    }
    
    @Override
    public long getUpdateTimestampsCacheHitCount() {
        return this.updateTimestampsCacheHitCount.sum();
    }
    
    @Override
    public long getUpdateTimestampsCacheMissCount() {
        return this.updateTimestampsCacheMissCount.sum();
    }
    
    @Override
    public long getUpdateTimestampsCachePutCount() {
        return this.updateTimestampsCachePutCount.sum();
    }
    
    @Override
    public void updateTimestampsCacheHit() {
        this.updateTimestampsCacheHitCount.increment();
    }
    
    @Override
    public void updateTimestampsCacheMiss() {
        this.updateTimestampsCacheMissCount.increment();
    }
    
    @Override
    public void updateTimestampsCachePut() {
        this.updateTimestampsCachePutCount.increment();
    }
    
    @Override
    public String[] getQueries() {
        return this.queryStatsMap.keysAsArray();
    }
    
    @Override
    public QueryStatisticsImpl getQueryStatistics(final String queryString) {
        return NullnessUtil.castNonNull(this.queryStatsMap.getOrCompute(queryString, QueryStatisticsImpl::new));
    }
    
    @Override
    public long getQueryExecutionCount() {
        return this.queryExecutionCount.sum();
    }
    
    @Override
    public long getQueryCacheHitCount() {
        return this.queryCacheHitCount.sum();
    }
    
    @Override
    public long getQueryCacheMissCount() {
        return this.queryCacheMissCount.sum();
    }
    
    @Override
    public long getQueryCachePutCount() {
        return this.queryCachePutCount.sum();
    }
    
    @Override
    public String getQueryExecutionMaxTimeQueryString() {
        return this.queryExecutionMaxTimeQueryString;
    }
    
    @Override
    public long getQueryExecutionMaxTime() {
        return this.queryExecutionMaxTime.get();
    }
    
    @Override
    public void queryExecuted(final String hql, final int rows, final long time) {
        StatisticsImpl.LOG.hql(hql, time, (long)rows);
        this.queryExecutionCount.increment();
        boolean isLongestQuery;
        for (long old = this.queryExecutionMaxTime.get(); (isLongestQuery = (time > old)) && !this.queryExecutionMaxTime.compareAndSet(old, time); old = this.queryExecutionMaxTime.get()) {}
        if (isLongestQuery) {
            this.queryExecutionMaxTimeQueryString = hql;
        }
        if (hql != null) {
            this.getQueryStatistics(hql).executed(rows, time);
        }
    }
    
    @Override
    public void queryCacheHit(final String hql, final String regionName) {
        StatisticsImpl.LOG.tracef("Statistics#queryCacheHit( `%s`, `%s` )", hql, regionName);
        this.queryCacheHitCount.increment();
        this.getQueryRegionStats(regionName).incrementHitCount();
        if (hql != null) {
            this.getQueryStatistics(hql).incrementCacheHitCount();
        }
    }
    
    @Override
    public void queryCacheMiss(final String hql, final String regionName) {
        StatisticsImpl.LOG.tracef("Statistics#queryCacheMiss( `%s`, `%s` )", hql, regionName);
        this.queryCacheMissCount.increment();
        this.getQueryRegionStats(regionName).incrementMissCount();
        if (hql != null) {
            this.getQueryStatistics(hql).incrementCacheMissCount();
        }
    }
    
    @Override
    public void queryCachePut(final String hql, final String regionName) {
        StatisticsImpl.LOG.tracef("Statistics#queryCachePut( `%s`, `%s` )", hql, regionName);
        this.queryCachePutCount.increment();
        this.getQueryRegionStats(regionName).incrementPutCount();
        if (hql != null) {
            this.getQueryStatistics(hql).incrementCachePutCount();
        }
    }
    
    @Override
    public long getQueryPlanCacheHitCount() {
        return this.queryPlanCacheHitCount.sum();
    }
    
    @Override
    public long getQueryPlanCacheMissCount() {
        return this.queryPlanCacheMissCount.sum();
    }
    
    @Override
    public void queryCompiled(final String hql, final long microseconds) {
        this.queryPlanCacheMissCount.increment();
        if (hql != null) {
            this.getQueryStatistics(hql).compiled(microseconds);
        }
    }
    
    @Override
    public void queryPlanCacheHit(final String query) {
        this.queryPlanCacheHitCount.increment();
        if (query != null) {
            this.getQueryStatistics(query).incrementPlanCacheHitCount();
        }
    }
    
    @Override
    public void queryPlanCacheMiss(final String query) {
        this.queryPlanCacheMissCount.increment();
        if (query != null) {
            this.getQueryStatistics(query).incrementPlanCacheMissCount();
        }
    }
    
    private CacheRegionStatisticsImpl getQueryRegionStats(final String regionName) {
        return NullnessUtil.castNonNull(this.l2CacheStatsMap.getOrCompute(regionName, this::instantiateCacheRegionStatsForQueryResults));
    }
    
    @Override
    public long getSessionOpenCount() {
        return this.sessionOpenCount.sum();
    }
    
    @Override
    public long getSessionCloseCount() {
        return this.sessionCloseCount.sum();
    }
    
    @Override
    public long getFlushCount() {
        return this.flushCount.sum();
    }
    
    @Override
    public long getConnectCount() {
        return this.connectCount.sum();
    }
    
    @Override
    public long getSuccessfulTransactionCount() {
        return this.committedTransactionCount.sum();
    }
    
    @Override
    public long getTransactionCount() {
        return this.transactionCount.sum();
    }
    
    @Override
    public long getCloseStatementCount() {
        return this.closeStatementCount.sum();
    }
    
    @Override
    public long getPrepareStatementCount() {
        return this.prepareStatementCount.sum();
    }
    
    @Override
    public void openSession() {
        this.sessionOpenCount.increment();
    }
    
    @Override
    public void closeSession() {
        this.sessionCloseCount.increment();
    }
    
    @Override
    public void flush() {
        this.flushCount.increment();
    }
    
    @Override
    public void connect() {
        this.connectCount.increment();
    }
    
    @Override
    public void prepareStatement() {
        this.prepareStatementCount.increment();
    }
    
    @Override
    public void closeStatement() {
        this.closeStatementCount.increment();
    }
    
    @Override
    public void endTransaction(final boolean success) {
        this.transactionCount.increment();
        if (success) {
            this.committedTransactionCount.increment();
        }
    }
    
    @Override
    public void logSummary() {
        StatisticsImpl.LOG.loggingStatistics();
        StatisticsImpl.LOG.startTime(this.startTime.toEpochMilli());
        StatisticsImpl.LOG.sessionsOpened(this.sessionOpenCount.sum());
        StatisticsImpl.LOG.sessionsClosed(this.sessionCloseCount.sum());
        StatisticsImpl.LOG.transactions(this.transactionCount.sum());
        StatisticsImpl.LOG.successfulTransactions(this.committedTransactionCount.sum());
        StatisticsImpl.LOG.optimisticLockFailures(this.optimisticFailureCount.sum());
        StatisticsImpl.LOG.flushes(this.flushCount.sum());
        StatisticsImpl.LOG.connectionsObtained(this.connectCount.sum());
        StatisticsImpl.LOG.statementsPrepared(this.prepareStatementCount.sum());
        StatisticsImpl.LOG.statementsClosed(this.closeStatementCount.sum());
        StatisticsImpl.LOG.secondLevelCachePuts(this.secondLevelCachePutCount.sum());
        StatisticsImpl.LOG.secondLevelCacheHits(this.secondLevelCacheHitCount.sum());
        StatisticsImpl.LOG.secondLevelCacheMisses(this.secondLevelCacheMissCount.sum());
        StatisticsImpl.LOG.entitiesLoaded(this.entityLoadCount.sum());
        StatisticsImpl.LOG.entitiesUpdated(this.entityUpdateCount.sum());
        StatisticsImpl.LOG.entitiesInserted(this.entityInsertCount.sum());
        StatisticsImpl.LOG.entitiesDeleted(this.entityDeleteCount.sum());
        StatisticsImpl.LOG.entitiesFetched(this.entityFetchCount.sum());
        StatisticsImpl.LOG.collectionsLoaded(this.collectionLoadCount.sum());
        StatisticsImpl.LOG.collectionsUpdated(this.collectionUpdateCount.sum());
        StatisticsImpl.LOG.collectionsRemoved(this.collectionRemoveCount.sum());
        StatisticsImpl.LOG.collectionsRecreated(this.collectionRecreateCount.sum());
        StatisticsImpl.LOG.collectionsFetched(this.collectionFetchCount.sum());
        StatisticsImpl.LOG.naturalIdCachePuts(this.naturalIdCachePutCount.sum());
        StatisticsImpl.LOG.naturalIdCacheHits(this.naturalIdCacheHitCount.sum());
        StatisticsImpl.LOG.naturalIdCacheMisses(this.naturalIdCacheMissCount.sum());
        StatisticsImpl.LOG.naturalIdMaxQueryTime(this.naturalIdQueryExecutionMaxTime.get());
        StatisticsImpl.LOG.naturalIdQueriesExecuted(this.naturalIdQueryExecutionCount.sum());
        StatisticsImpl.LOG.queriesExecuted(this.queryExecutionCount.sum());
        StatisticsImpl.LOG.queryCachePuts(this.queryCachePutCount.sum());
        StatisticsImpl.LOG.timestampCachePuts(this.updateTimestampsCachePutCount.sum());
        StatisticsImpl.LOG.timestampCacheHits(this.updateTimestampsCacheHitCount.sum());
        StatisticsImpl.LOG.timestampCacheMisses(this.updateTimestampsCacheMissCount.sum());
        StatisticsImpl.LOG.queryCacheHits(this.queryCacheHitCount.sum());
        StatisticsImpl.LOG.queryCacheMisses(this.queryCacheMissCount.sum());
        StatisticsImpl.LOG.maxQueryTime(this.queryExecutionMaxTime.get());
        StatisticsImpl.LOG.queryPlanCacheHits(this.queryPlanCacheHitCount.sum());
        StatisticsImpl.LOG.queryPlanCacheMisses(this.queryPlanCacheMissCount.sum());
    }
    
    @SideEffectFree
    @Override
    public String toString() {
        return "Statistics[start time=" + this.startTime + ",sessions opened=" + this.sessionOpenCount + ",sessions closed=" + this.sessionCloseCount + ",transactions=" + this.transactionCount + ",successful transactions=" + this.committedTransactionCount + ",optimistic lock failures=" + this.optimisticFailureCount + ",flushes=" + this.flushCount + ",connections obtained=" + this.connectCount + ",statements prepared=" + this.prepareStatementCount + ",statements closed=" + this.closeStatementCount + ",second level cache puts=" + this.secondLevelCachePutCount + ",second level cache hits=" + this.secondLevelCacheHitCount + ",second level cache misses=" + this.secondLevelCacheMissCount + ",entities loaded=" + this.entityLoadCount + ",entities updated=" + this.entityUpdateCount + ",entities inserted=" + this.entityInsertCount + ",entities deleted=" + this.entityDeleteCount + ",entities fetched=" + this.entityFetchCount + ",collections loaded=" + this.collectionLoadCount + ",collections updated=" + this.collectionUpdateCount + ",collections removed=" + this.collectionRemoveCount + ",collections recreated=" + this.collectionRecreateCount + ",collections fetched=" + this.collectionFetchCount + ",naturalId queries executed to database=" + this.naturalIdQueryExecutionCount + ",naturalId cache puts=" + this.naturalIdCachePutCount + ",naturalId cache hits=" + this.naturalIdCacheHitCount + ",naturalId cache misses=" + this.naturalIdCacheMissCount + ",naturalId max query time=" + this.naturalIdQueryExecutionMaxTime + ",queries executed to database=" + this.queryExecutionCount + ",query cache puts=" + this.queryCachePutCount + ",query cache hits=" + this.queryCacheHitCount + ",query cache misses=" + this.queryCacheMissCount + ",update timestamps cache puts=" + this.updateTimestampsCachePutCount + ",update timestamps cache hits=" + this.updateTimestampsCacheHitCount + ",update timestamps cache misses=" + this.updateTimestampsCacheMissCount + ",max query time=" + this.queryExecutionMaxTime + ",query plan cache hits=" + this.queryPlanCacheHitCount + ",query plan cache misses=" + this.queryPlanCacheMissCount;
    }
    
    private EntityStatisticsImpl instantiateEntityStatistics(final String entityName) {
        return new EntityStatisticsImpl(this.metamodel.getEntityDescriptor(entityName));
    }
    
    private CollectionStatisticsImpl instantiateCollectionStatistics(final String role) {
        return new CollectionStatisticsImpl(this.metamodel.getCollectionDescriptor(role));
    }
    
    private NaturalIdStatisticsImpl instantiateNaturalStatistics(final String entityName) {
        final EntityPersister entityDescriptor = this.metamodel.getEntityDescriptor(entityName);
        if (!entityDescriptor.hasNaturalIdentifier()) {
            throw new IllegalArgumentException("Given entity [" + entityName + "] does not define natural-id");
        }
        return new NaturalIdStatisticsImpl(entityDescriptor);
    }
    
    private CacheRegionStatisticsImpl instantiateCacheRegionStatistics(final String regionName) {
        final Region region = this.cache.getRegion(regionName);
        if (region == null) {
            throw new IllegalArgumentException("Unknown cache region : " + regionName);
        }
        if (region instanceof QueryResultsRegion) {
            throw new IllegalArgumentException("Region name [" + regionName + "] referred to a query result region, not a domain data region");
        }
        return new CacheRegionStatisticsImpl(region);
    }
    
    private CacheRegionStatisticsImpl instantiateCacheRegionStatsForQueryResults(final String regionName) {
        return new CacheRegionStatisticsImpl(this.cache.getQueryResultsCache(regionName).getRegion());
    }
    
    private CacheRegionStatisticsImpl createCacheRegionStatistics(final String regionName) {
        Region region = this.cache.getRegion(regionName);
        if (region == null) {
            if (!this.queryCacheEnabled) {
                return null;
            }
            region = this.cache.getQueryResultsCache(regionName).getRegion();
        }
        return new CacheRegionStatisticsImpl(region);
    }
    
    @Override
    public Map<String, Long> getSlowQueries() {
        return this.slowQueries;
    }
    
    @Override
    public void slowQuery(final String sql, final long executionTime) {
        this.slowQueries.merge(sql, executionTime, Math::max);
    }
    
    static {
        LOG = CoreLogging.messageLogger(StatisticsImpl.class);
    }
}

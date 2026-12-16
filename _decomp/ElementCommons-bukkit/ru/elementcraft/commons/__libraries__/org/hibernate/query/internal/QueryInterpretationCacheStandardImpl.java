// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.QueryLogging;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.ParameterMetadataImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.SimpleHqlInterpretationImpl;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.DomainParameterXref;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.HqlTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.NonSelectQueryPlan;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.SelectQueryPlan;
import ru.elementcraft.commons.__libraries__.org.hibernate.stat.spi.StatisticsImplementor;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sql.spi.ParameterInterpretation;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.HqlInterpretation;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryPlan;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.BoundedConcurrentHashMap;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryInterpretationCache;

public class QueryInterpretationCacheStandardImpl implements QueryInterpretationCache
{
    private static final Logger log;
    private final BoundedConcurrentHashMap<Key, QueryPlan> queryPlanCache;
    private final BoundedConcurrentHashMap<Object, HqlInterpretation<?>> hqlInterpretationCache;
    private final BoundedConcurrentHashMap<String, ParameterInterpretation> nativeQueryParamCache;
    private final Supplier<StatisticsImplementor> statisticsSupplier;
    
    public QueryInterpretationCacheStandardImpl(final int maxQueryPlanCount, final Supplier<StatisticsImplementor> statisticsSupplier) {
        QueryInterpretationCacheStandardImpl.log.debugf("Starting QueryInterpretationCache(%s)", maxQueryPlanCount);
        this.queryPlanCache = new BoundedConcurrentHashMap<Key, QueryPlan>(maxQueryPlanCount, 20, BoundedConcurrentHashMap.Eviction.LIRS);
        this.hqlInterpretationCache = new BoundedConcurrentHashMap<Object, HqlInterpretation<?>>(maxQueryPlanCount, 20, BoundedConcurrentHashMap.Eviction.LIRS);
        this.nativeQueryParamCache = new BoundedConcurrentHashMap<String, ParameterInterpretation>(maxQueryPlanCount, 20, BoundedConcurrentHashMap.Eviction.LIRS);
        this.statisticsSupplier = statisticsSupplier;
    }
    
    @Override
    public int getNumberOfCachedHqlInterpretations() {
        return this.hqlInterpretationCache.size();
    }
    
    @Override
    public int getNumberOfCachedQueryPlans() {
        return this.queryPlanCache.size();
    }
    
    @Override
    public <R> SelectQueryPlan<R> resolveSelectQueryPlan(final Key key, final Supplier<SelectQueryPlan<R>> creator) {
        QueryInterpretationCacheStandardImpl.log.tracef("QueryPlan#getSelectQueryPlan(%s)", key);
        final StatisticsImplementor statistics = this.statisticsSupplier.get();
        final boolean stats = statistics.isStatisticsEnabled();
        final SelectQueryPlan<R> cached = this.queryPlanCache.get(key);
        if (cached != null) {
            if (stats) {
                statistics.queryPlanCacheHit(key.getQueryString());
            }
            return cached;
        }
        final SelectQueryPlan<R> plan = creator.get();
        this.queryPlanCache.put(key.prepareForStore(), plan);
        if (stats) {
            statistics.queryPlanCacheMiss(key.getQueryString());
        }
        return plan;
    }
    
    @Override
    public NonSelectQueryPlan getNonSelectQueryPlan(final Key key) {
        QueryInterpretationCacheStandardImpl.log.tracef("QueryPlan#getNonSelectQueryPlan(%s)", key);
        return null;
    }
    
    @Override
    public void cacheNonSelectQueryPlan(final Key key, final NonSelectQueryPlan plan) {
        QueryInterpretationCacheStandardImpl.log.tracef("QueryPlan#cacheNonSelectQueryPlan(%s)", key);
    }
    
    @Override
    public <R> HqlInterpretation<R> resolveHqlInterpretation(final String queryString, final Class<R> expectedResultType, final HqlTranslator translator) {
        QueryInterpretationCacheStandardImpl.log.tracef("QueryPlan#resolveHqlInterpretation( `%s` )", queryString);
        final StatisticsImplementor statistics = this.statisticsSupplier.get();
        final Object cacheKey = (expectedResultType != null) ? new HqlInterpretationCacheKey(queryString, expectedResultType) : queryString;
        final HqlInterpretation<?> existing = this.hqlInterpretationCache.get(cacheKey);
        if (existing != null) {
            if (statistics.isStatisticsEnabled()) {
                statistics.queryPlanCacheHit(queryString);
            }
            return (HqlInterpretation<R>)existing;
        }
        if (expectedResultType != null) {
            final HqlInterpretation<?> existingQueryOnly = this.hqlInterpretationCache.get(queryString);
            if (existingQueryOnly != null) {
                if (statistics.isStatisticsEnabled()) {
                    statistics.queryPlanCacheHit(queryString);
                }
                return (HqlInterpretation<R>)existingQueryOnly;
            }
        }
        final HqlInterpretation<R> hqlInterpretation = createHqlInterpretation(queryString, expectedResultType, translator, statistics);
        this.hqlInterpretationCache.put(cacheKey, hqlInterpretation);
        return hqlInterpretation;
    }
    
    protected static <R> HqlInterpretation<R> createHqlInterpretation(final String queryString, final Class<R> expectedResultType, final HqlTranslator translator, final StatisticsImplementor statistics) {
        final boolean stats = statistics.isStatisticsEnabled();
        final long startTime = stats ? System.nanoTime() : 0L;
        final SqmStatement<R> sqmStatement = translator.translate(queryString, expectedResultType);
        DomainParameterXref domainParameterXref;
        ParameterMetadataImplementor parameterMetadata;
        if (sqmStatement.getSqmParameters().isEmpty()) {
            domainParameterXref = DomainParameterXref.EMPTY;
            parameterMetadata = ParameterMetadataImpl.EMPTY;
        }
        else {
            domainParameterXref = DomainParameterXref.from(sqmStatement);
            parameterMetadata = new ParameterMetadataImpl(domainParameterXref.getQueryParameters());
        }
        if (stats) {
            final long endTime = System.nanoTime();
            final long microseconds = TimeUnit.MICROSECONDS.convert(endTime - startTime, TimeUnit.NANOSECONDS);
            statistics.queryCompiled(queryString, microseconds);
        }
        return new SimpleHqlInterpretationImpl<R>(sqmStatement, parameterMetadata, domainParameterXref);
    }
    
    @Override
    public ParameterInterpretation resolveNativeQueryParameters(final String queryString, final Function<String, ParameterInterpretation> creator) {
        QueryInterpretationCacheStandardImpl.log.tracef("QueryPlan#resolveNativeQueryParameters(%s)", queryString);
        return this.nativeQueryParamCache.computeIfAbsent(queryString, s -> {
            final ParameterInterpretation interpretation = creator.apply(queryString);
            QueryInterpretationCacheStandardImpl.log.debugf("Creating and caching NativeQuery ParameterInterpretation - %s", interpretation);
            return interpretation;
        });
    }
    
    @Override
    public boolean isEnabled() {
        return true;
    }
    
    @Override
    public void close() {
        this.hqlInterpretationCache.clear();
        this.nativeQueryParamCache.clear();
        this.queryPlanCache.clear();
    }
    
    static {
        log = QueryLogging.subLogger("plan.cache");
    }
    
    private static final class HqlInterpretationCacheKey
    {
        private final String queryString;
        private final Class<?> expectedResultType;
        
        public HqlInterpretationCacheKey(final String queryString, final Class<?> expectedResultType) {
            this.queryString = queryString;
            this.expectedResultType = expectedResultType;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (o.getClass() != HqlInterpretationCacheKey.class) {
                return false;
            }
            final HqlInterpretationCacheKey that = (HqlInterpretationCacheKey)o;
            return this.queryString.equals(that.queryString) && this.expectedResultType.equals(that.expectedResultType);
        }
        
        @Override
        public int hashCode() {
            int result = this.queryString.hashCode();
            result = 31 * result + this.expectedResultType.hashCode();
            return result;
        }
    }
}

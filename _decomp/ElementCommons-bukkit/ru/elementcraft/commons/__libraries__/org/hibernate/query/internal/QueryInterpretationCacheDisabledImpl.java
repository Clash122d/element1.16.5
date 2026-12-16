// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sql.spi.ParameterInterpretation;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.ParameterMetadataImplementor;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.DomainParameterXref;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.HqlInterpretation;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.HqlTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.NonSelectQueryPlan;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.SelectQueryPlan;
import ru.elementcraft.commons.__libraries__.org.hibernate.stat.spi.StatisticsImplementor;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryInterpretationCache;

public class QueryInterpretationCacheDisabledImpl implements QueryInterpretationCache
{
    private final Supplier<StatisticsImplementor> statisticsSupplier;
    
    public QueryInterpretationCacheDisabledImpl(final Supplier<StatisticsImplementor> statisticsSupplier) {
        this.statisticsSupplier = statisticsSupplier;
    }
    
    @Override
    public int getNumberOfCachedHqlInterpretations() {
        return 0;
    }
    
    @Override
    public int getNumberOfCachedQueryPlans() {
        return 0;
    }
    
    @Override
    public <R> SelectQueryPlan<R> resolveSelectQueryPlan(final Key key, final Supplier<SelectQueryPlan<R>> creator) {
        final StatisticsImplementor statistics = this.statisticsSupplier.get();
        if (statistics.isStatisticsEnabled()) {
            statistics.queryPlanCacheMiss(key.getQueryString());
        }
        return creator.get();
    }
    
    @Override
    public NonSelectQueryPlan getNonSelectQueryPlan(final Key key) {
        return null;
    }
    
    @Override
    public void cacheNonSelectQueryPlan(final Key key, final NonSelectQueryPlan plan) {
    }
    
    @Override
    public <R> HqlInterpretation<R> resolveHqlInterpretation(final String queryString, final Class<R> expectedResultType, final HqlTranslator translator) {
        final StatisticsImplementor statistics = this.statisticsSupplier.get();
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
        return new HqlInterpretation<R>() {
            @Override
            public SqmStatement<R> getSqmStatement() {
                return sqmStatement;
            }
            
            @Override
            public ParameterMetadataImplementor getParameterMetadata() {
                return parameterMetadata;
            }
            
            @Override
            public DomainParameterXref getDomainParameterXref() {
                return domainParameterXref;
            }
            
            @Override
            public void validateResultType(final Class<?> resultType) {
                assert sqmStatement instanceof SqmSelectStatement;
                ((SqmSelectStatement)sqmStatement).validateResultType(resultType);
            }
        };
    }
    
    @Override
    public ParameterInterpretation resolveNativeQueryParameters(final String queryString, final Function<String, ParameterInterpretation> creator) {
        return creator.apply(queryString);
    }
    
    @Override
    public boolean isEnabled() {
        return false;
    }
    
    @Override
    public void close() {
    }
}

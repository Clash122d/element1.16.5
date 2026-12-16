// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.ListResultsConsumer;
import java.util.Set;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.CacheMode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.CacheStoreMode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.CacheRetrieveMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ResultListTransformer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.TupleTransformer;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.AppliedGraph;
import ru.elementcraft.commons.__libraries__.org.hibernate.FlushMode;

public class DelegatingQueryOptions implements QueryOptions
{
    private final QueryOptions queryOptions;
    
    public DelegatingQueryOptions(final QueryOptions queryOptions) {
        this.queryOptions = queryOptions;
    }
    
    @Override
    public Integer getTimeout() {
        return this.queryOptions.getTimeout();
    }
    
    @Override
    public FlushMode getFlushMode() {
        return this.queryOptions.getFlushMode();
    }
    
    @Override
    public Boolean isReadOnly() {
        return this.queryOptions.isReadOnly();
    }
    
    @Override
    public AppliedGraph getAppliedGraph() {
        return this.queryOptions.getAppliedGraph();
    }
    
    @Override
    public TupleTransformer<?> getTupleTransformer() {
        return this.queryOptions.getTupleTransformer();
    }
    
    @Override
    public ResultListTransformer<?> getResultListTransformer() {
        return this.queryOptions.getResultListTransformer();
    }
    
    @Override
    public Boolean isResultCachingEnabled() {
        return this.queryOptions.isResultCachingEnabled();
    }
    
    @Override
    public CacheRetrieveMode getCacheRetrieveMode() {
        return this.queryOptions.getCacheRetrieveMode();
    }
    
    @Override
    public CacheStoreMode getCacheStoreMode() {
        return this.queryOptions.getCacheStoreMode();
    }
    
    @Override
    public Boolean getQueryPlanCachingEnabled() {
        return this.queryOptions.getQueryPlanCachingEnabled();
    }
    
    @Override
    public CacheMode getCacheMode() {
        return this.queryOptions.getCacheMode();
    }
    
    @Override
    public String getResultCacheRegionName() {
        return this.queryOptions.getResultCacheRegionName();
    }
    
    @Override
    public LockOptions getLockOptions() {
        return this.queryOptions.getLockOptions();
    }
    
    @Override
    public String getComment() {
        return this.queryOptions.getComment();
    }
    
    @Override
    public List<String> getDatabaseHints() {
        return this.queryOptions.getDatabaseHints();
    }
    
    @Override
    public Integer getFetchSize() {
        return this.queryOptions.getFetchSize();
    }
    
    @Override
    public Set<String> getEnabledFetchProfiles() {
        return this.queryOptions.getEnabledFetchProfiles();
    }
    
    @Override
    public Set<String> getDisabledFetchProfiles() {
        return this.queryOptions.getDisabledFetchProfiles();
    }
    
    @Override
    public Limit getLimit() {
        return this.queryOptions.getLimit();
    }
    
    @Override
    public Integer getFirstRow() {
        return this.queryOptions.getFirstRow();
    }
    
    @Override
    public Integer getMaxRows() {
        return this.queryOptions.getMaxRows();
    }
    
    @Override
    public Limit getEffectiveLimit() {
        return this.queryOptions.getEffectiveLimit();
    }
    
    @Override
    public boolean hasLimit() {
        return this.queryOptions.hasLimit();
    }
    
    @Override
    public ListResultsConsumer.UniqueSemantic getUniqueSemantic() {
        return this.queryOptions.getUniqueSemantic();
    }
}

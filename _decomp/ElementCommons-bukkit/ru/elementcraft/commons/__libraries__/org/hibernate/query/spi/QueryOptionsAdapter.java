// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.spi;

import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ResultListTransformer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.TupleTransformer;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.AppliedGraph;
import ru.elementcraft.commons.__libraries__.org.hibernate.CacheMode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.CacheStoreMode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.CacheRetrieveMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.FlushMode;
import java.util.Collections;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;

public abstract class QueryOptionsAdapter implements QueryOptions
{
    @Override
    public Limit getLimit() {
        return Limit.NONE;
    }
    
    @Override
    public Integer getFetchSize() {
        return null;
    }
    
    @Override
    public String getComment() {
        return null;
    }
    
    @Override
    public LockOptions getLockOptions() {
        return LockOptions.NONE;
    }
    
    @Override
    public List<String> getDatabaseHints() {
        return Collections.emptyList();
    }
    
    @Override
    public Integer getTimeout() {
        return null;
    }
    
    @Override
    public FlushMode getFlushMode() {
        return null;
    }
    
    @Override
    public Boolean isReadOnly() {
        return null;
    }
    
    @Override
    public CacheRetrieveMode getCacheRetrieveMode() {
        return CacheRetrieveMode.BYPASS;
    }
    
    @Override
    public CacheStoreMode getCacheStoreMode() {
        return CacheStoreMode.BYPASS;
    }
    
    @Override
    public CacheMode getCacheMode() {
        return CacheMode.IGNORE;
    }
    
    @Override
    public Boolean isResultCachingEnabled() {
        return null;
    }
    
    @Override
    public Boolean getQueryPlanCachingEnabled() {
        return null;
    }
    
    @Override
    public String getResultCacheRegionName() {
        return null;
    }
    
    @Override
    public AppliedGraph getAppliedGraph() {
        return null;
    }
    
    @Override
    public TupleTransformer<?> getTupleTransformer() {
        return null;
    }
    
    @Override
    public ResultListTransformer<?> getResultListTransformer() {
        return null;
    }
    
    @Override
    public Set<String> getEnabledFetchProfiles() {
        return null;
    }
    
    @Override
    public Set<String> getDisabledFetchProfiles() {
        return null;
    }
}

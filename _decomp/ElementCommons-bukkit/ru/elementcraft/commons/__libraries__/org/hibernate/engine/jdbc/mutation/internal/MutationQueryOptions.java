// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.Limit;
import java.util.Set;
import java.util.Collections;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.CacheStoreMode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.CacheRetrieveMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ResultListTransformer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.TupleTransformer;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.AppliedGraph;
import ru.elementcraft.commons.__libraries__.org.hibernate.FlushMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;

public class MutationQueryOptions implements QueryOptions
{
    public static final MutationQueryOptions INSTANCE;
    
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
    public Boolean isResultCachingEnabled() {
        return null;
    }
    
    @Override
    public Boolean getQueryPlanCachingEnabled() {
        return null;
    }
    
    @Override
    public CacheRetrieveMode getCacheRetrieveMode() {
        return null;
    }
    
    @Override
    public CacheStoreMode getCacheStoreMode() {
        return null;
    }
    
    @Override
    public String getResultCacheRegionName() {
        return null;
    }
    
    @Override
    public LockOptions getLockOptions() {
        return LockOptions.NONE;
    }
    
    @Override
    public String getComment() {
        return null;
    }
    
    @Override
    public List<String> getDatabaseHints() {
        return Collections.emptyList();
    }
    
    @Override
    public Integer getFetchSize() {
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
    
    @Override
    public Limit getLimit() {
        return LimitImpl.INSTANCE;
    }
    
    static {
        INSTANCE = new MutationQueryOptions();
    }
    
    private static class LimitImpl extends Limit
    {
        public static final LimitImpl INSTANCE;
        
        @Override
        public void setFirstRow(final Integer firstRow) {
        }
        
        @Override
        public void setMaxRows(final int maxRows) {
        }
        
        @Override
        public void setMaxRows(final Integer maxRows) {
        }
        
        @Override
        public Limit makeCopy() {
            return this;
        }
        
        static {
            INSTANCE = new LimitImpl();
        }
    }
}

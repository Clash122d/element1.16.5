// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.ListResultsConsumer;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.CacheMode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.CacheStoreMode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.CacheRetrieveMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ResultListTransformer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.TupleTransformer;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.AppliedGraph;
import ru.elementcraft.commons.__libraries__.org.hibernate.FlushMode;

public interface QueryOptions
{
    public static final QueryOptions NONE = new QueryOptionsAdapter() {};
    public static final QueryOptions READ_WRITE = new QueryOptionsAdapter() {
        @Override
        public Boolean isReadOnly() {
            return Boolean.FALSE;
        }
    };
    public static final QueryOptions READ_ONLY = new QueryOptionsAdapter() {
        @Override
        public Boolean isReadOnly() {
            return Boolean.TRUE;
        }
    };
    
    Integer getTimeout();
    
    FlushMode getFlushMode();
    
    Boolean isReadOnly();
    
    AppliedGraph getAppliedGraph();
    
    TupleTransformer<?> getTupleTransformer();
    
    ResultListTransformer<?> getResultListTransformer();
    
    Boolean isResultCachingEnabled();
    
    CacheRetrieveMode getCacheRetrieveMode();
    
    CacheStoreMode getCacheStoreMode();
    
    default CacheMode getCacheMode() {
        return CacheMode.fromJpaModes(this.getCacheRetrieveMode(), this.getCacheStoreMode());
    }
    
    String getResultCacheRegionName();
    
    Boolean getQueryPlanCachingEnabled();
    
    Set<String> getEnabledFetchProfiles();
    
    Set<String> getDisabledFetchProfiles();
    
    LockOptions getLockOptions();
    
    String getComment();
    
    List<String> getDatabaseHints();
    
    Integer getFetchSize();
    
    Limit getLimit();
    
    default Integer getFirstRow() {
        return this.getLimit().getFirstRow();
    }
    
    default Integer getMaxRows() {
        return this.getLimit().getMaxRows();
    }
    
    default Limit getEffectiveLimit() {
        final Limit explicit = this.getLimit();
        return (explicit != null) ? explicit : Limit.NONE;
    }
    
    default boolean hasLimit() {
        final Limit limit = this.getLimit();
        return limit != null && (limit.getFirstRow() != null || limit.getMaxRows() != null);
    }
    
    default ListResultsConsumer.UniqueSemantic getUniqueSemantic() {
        return null;
    }
}

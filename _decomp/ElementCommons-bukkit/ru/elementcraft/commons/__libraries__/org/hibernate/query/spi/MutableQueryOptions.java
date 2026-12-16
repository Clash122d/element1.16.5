// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.graph.GraphSemantic;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.RootGraphImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ResultListTransformer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.TupleTransformer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.QueryLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.CacheMode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.CacheStoreMode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.CacheRetrieveMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.FlushMode;

public interface MutableQueryOptions extends QueryOptions
{
    void setFlushMode(final FlushMode p0);
    
    void setCacheRetrieveMode(final CacheRetrieveMode p0);
    
    void setCacheStoreMode(final CacheStoreMode p0);
    
    default void setCacheMode(CacheMode cacheMode) {
        if (cacheMode == null) {
            QueryLogging.QUERY_LOGGER.debug("Null CacheMode passed to #setCacheMode; falling back to `NORMAL`");
            cacheMode = CacheMode.NORMAL;
        }
        this.setCacheRetrieveMode(cacheMode.getJpaRetrieveMode());
        this.setCacheStoreMode(cacheMode.getJpaStoreMode());
    }
    
    void setResultCachingEnabled(final boolean p0);
    
    void setResultCacheRegionName(final String p0);
    
    void setQueryPlanCachingEnabled(final Boolean p0);
    
    void setTimeout(final int p0);
    
    void setFetchSize(final int p0);
    
    void setReadOnly(final boolean p0);
    
    void setComment(final String p0);
    
    void addDatabaseHint(final String p0);
    
    void setTupleTransformer(final TupleTransformer<?> p0);
    
    void setResultListTransformer(final ResultListTransformer<?> p0);
    
    void applyGraph(final RootGraphImplementor<?> p0, final GraphSemantic p1);
    
    void enableFetchProfile(final String p0);
    
    void disableFetchProfile(final String p0);
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.caching.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.internal.CachedJdbcValuesMetadata;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.QueryKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.stat.spi.StatisticsImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.QueryResultsCache;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.caching.QueryCachePutManager;

public class QueryCachePutManagerEnabledImpl implements QueryCachePutManager
{
    private final QueryResultsCache queryCache;
    private final StatisticsImplementor statistics;
    private final QueryKey queryKey;
    private final String queryIdentifier;
    private final List<Object> dataToCache;
    
    public QueryCachePutManagerEnabledImpl(final QueryResultsCache queryCache, final StatisticsImplementor statistics, final QueryKey queryKey, final String queryIdentifier, final CachedJdbcValuesMetadata metadataForCache) {
        this.dataToCache = new ArrayList<Object>();
        this.queryCache = queryCache;
        this.statistics = statistics;
        this.queryKey = queryKey;
        this.queryIdentifier = queryIdentifier;
        if (metadataForCache != null) {
            this.dataToCache.add(metadataForCache);
        }
    }
    
    @Override
    public void registerJdbcRow(final Object values) {
        this.dataToCache.add(values);
    }
    
    @Override
    public void finishUp(final SharedSessionContractImplementor session) {
        this.finishUp(this.dataToCache.size() - 1, session);
    }
    
    @Override
    public void finishUp(final int resultCount, final SharedSessionContractImplementor session) {
        if (!this.dataToCache.isEmpty()) {
            this.dataToCache.add(resultCount);
        }
        final boolean put = this.queryCache.put(this.queryKey, this.dataToCache, session);
        if (put && this.statistics.isStatisticsEnabled()) {
            this.statistics.queryCachePut(this.queryIdentifier, this.queryCache.getRegion().getName());
        }
    }
}

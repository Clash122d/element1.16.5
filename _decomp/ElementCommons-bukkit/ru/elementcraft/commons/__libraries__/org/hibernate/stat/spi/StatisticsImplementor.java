// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.stat.spi;

import java.util.Collections;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.NavigableRole;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;
import ru.elementcraft.commons.__libraries__.org.hibernate.stat.Statistics;

public interface StatisticsImplementor extends Statistics, Service
{
    void openSession();
    
    void closeSession();
    
    void flush();
    
    void connect();
    
    void prepareStatement();
    
    void closeStatement();
    
    void endTransaction(final boolean p0);
    
    void loadEntity(final String p0);
    
    void fetchEntity(final String p0);
    
    void updateEntity(final String p0);
    
    void insertEntity(final String p0);
    
    void deleteEntity(final String p0);
    
    void optimisticFailure(final String p0);
    
    void loadCollection(final String p0);
    
    void fetchCollection(final String p0);
    
    void updateCollection(final String p0);
    
    void recreateCollection(final String p0);
    
    void removeCollection(final String p0);
    
    void entityCachePut(final NavigableRole p0, final String p1);
    
    void entityCacheHit(final NavigableRole p0, final String p1);
    
    void entityCacheMiss(final NavigableRole p0, final String p1);
    
    void collectionCachePut(final NavigableRole p0, final String p1);
    
    void collectionCacheHit(final NavigableRole p0, final String p1);
    
    void collectionCacheMiss(final NavigableRole p0, final String p1);
    
    void naturalIdCachePut(final NavigableRole p0, final String p1);
    
    void naturalIdCacheHit(final NavigableRole p0, final String p1);
    
    void naturalIdCacheMiss(final NavigableRole p0, final String p1);
    
    void naturalIdQueryExecuted(final String p0, final long p1);
    
    void queryCachePut(final String p0, final String p1);
    
    void queryCacheHit(final String p0, final String p1);
    
    void queryCacheMiss(final String p0, final String p1);
    
    void queryExecuted(final String p0, final int p1, final long p2);
    
    void updateTimestampsCacheHit();
    
    void updateTimestampsCacheMiss();
    
    void updateTimestampsCachePut();
    
    default void queryPlanCacheHit(final String query) {
    }
    
    default void queryPlanCacheMiss(final String query) {
    }
    
    default void queryCompiled(final String hql, final long microseconds) {
    }
    
    default void slowQuery(final String sql, final long executionTime) {
    }
    
    default Map<String, Long> getSlowQueries() {
        return Collections.emptyMap();
    }
}

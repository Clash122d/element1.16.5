// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.stat.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.Region;
import org.checkerframework.dataflow.qual.SideEffectFree;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import java.util.concurrent.atomic.LongAdder;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.stat.CollectionStatistics;

public class CollectionStatisticsImpl extends AbstractCacheableDataStatistics implements CollectionStatistics, Serializable
{
    private final String collectionRole;
    private final LongAdder loadCount;
    private final LongAdder fetchCount;
    private final LongAdder updateCount;
    private final LongAdder removeCount;
    private final LongAdder recreateCount;
    
    CollectionStatisticsImpl(final CollectionPersister persister) {
        super(() -> (persister.getCacheAccessStrategy() != null) ? persister.getCacheAccessStrategy().getRegion() : null);
        this.loadCount = new LongAdder();
        this.fetchCount = new LongAdder();
        this.updateCount = new LongAdder();
        this.removeCount = new LongAdder();
        this.recreateCount = new LongAdder();
        this.collectionRole = persister.getRole();
    }
    
    @Override
    public long getLoadCount() {
        return this.loadCount.sum();
    }
    
    @Override
    public long getFetchCount() {
        return this.fetchCount.sum();
    }
    
    @Override
    public long getRecreateCount() {
        return this.recreateCount.sum();
    }
    
    @Override
    public long getRemoveCount() {
        return this.removeCount.sum();
    }
    
    @Override
    public long getUpdateCount() {
        return this.updateCount.sum();
    }
    
    void incrementLoadCount() {
        this.loadCount.increment();
    }
    
    void incrementFetchCount() {
        this.fetchCount.increment();
    }
    
    void incrementUpdateCount() {
        this.updateCount.increment();
    }
    
    void incrementRecreateCount() {
        this.recreateCount.increment();
    }
    
    void incrementRemoveCount() {
        this.removeCount.increment();
    }
    
    @SideEffectFree
    @Override
    public String toString() {
        final StringBuilder buffer = new StringBuilder().append("CollectionStatistics").append("[collectionRole=").append(this.collectionRole).append(",loadCount=").append(this.loadCount).append(",fetchCount=").append(this.fetchCount).append(",recreateCount=").append(this.recreateCount).append(",removeCount=").append(this.removeCount).append(",updateCount=").append(this.updateCount);
        this.appendCacheStats(buffer);
        return buffer.append(']').toString();
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.stat.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.Region;
import org.checkerframework.dataflow.qual.SideEffectFree;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import java.util.concurrent.atomic.LongAdder;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.stat.EntityStatistics;

public class EntityStatisticsImpl extends AbstractCacheableDataStatistics implements EntityStatistics, Serializable
{
    private final String rootEntityName;
    private final LongAdder loadCount;
    private final LongAdder updateCount;
    private final LongAdder insertCount;
    private final LongAdder deleteCount;
    private final LongAdder fetchCount;
    private final LongAdder optimisticFailureCount;
    
    EntityStatisticsImpl(final EntityPersister rootEntityDescriptor) {
        super(() -> (rootEntityDescriptor.getCacheAccessStrategy() != null) ? rootEntityDescriptor.getCacheAccessStrategy().getRegion() : null);
        this.loadCount = new LongAdder();
        this.updateCount = new LongAdder();
        this.insertCount = new LongAdder();
        this.deleteCount = new LongAdder();
        this.fetchCount = new LongAdder();
        this.optimisticFailureCount = new LongAdder();
        this.rootEntityName = rootEntityDescriptor.getRootEntityName();
    }
    
    @Override
    public long getDeleteCount() {
        return this.deleteCount.sum();
    }
    
    @Override
    public long getInsertCount() {
        return this.insertCount.sum();
    }
    
    @Override
    public long getLoadCount() {
        return this.loadCount.sum();
    }
    
    @Override
    public long getUpdateCount() {
        return this.updateCount.sum();
    }
    
    @Override
    public long getFetchCount() {
        return this.fetchCount.sum();
    }
    
    @Override
    public long getOptimisticFailureCount() {
        return this.optimisticFailureCount.sum();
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
    
    void incrementInsertCount() {
        this.insertCount.increment();
    }
    
    void incrementDeleteCount() {
        this.deleteCount.increment();
    }
    
    void incrementOptimisticFailureCount() {
        this.optimisticFailureCount.increment();
    }
    
    @SideEffectFree
    @Override
    public String toString() {
        final StringBuilder buffer = new StringBuilder().append("EntityStatistics").append("[rootEntityName=").append(this.rootEntityName).append(",loadCount=").append(this.loadCount).append(",updateCount=").append(this.updateCount).append(",insertCount=").append(this.insertCount).append(",deleteCount=").append(this.deleteCount).append(",fetchCount=").append(this.fetchCount).append(",optimisticLockFailureCount=").append(this.optimisticFailureCount);
        this.appendCacheStats(buffer);
        return buffer.append(']').toString();
    }
}

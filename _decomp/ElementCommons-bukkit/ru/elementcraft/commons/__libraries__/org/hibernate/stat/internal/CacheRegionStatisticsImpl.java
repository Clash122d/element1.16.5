// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.stat.internal;

import org.checkerframework.dataflow.qual.SideEffectFree;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.ExtendedStatisticsSupport;
import java.util.concurrent.atomic.LongAdder;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.Region;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.stat.CacheRegionStatistics;

public class CacheRegionStatisticsImpl implements CacheRegionStatistics, Serializable
{
    private final transient Region region;
    private final LongAdder hitCount;
    private final LongAdder missCount;
    private final LongAdder putCount;
    
    CacheRegionStatisticsImpl(final Region region) {
        this.hitCount = new LongAdder();
        this.missCount = new LongAdder();
        this.putCount = new LongAdder();
        this.region = region;
    }
    
    @Override
    public String getRegionName() {
        return this.region.getName();
    }
    
    @Override
    public long getHitCount() {
        return this.hitCount.sum();
    }
    
    @Override
    public long getMissCount() {
        return this.missCount.sum();
    }
    
    @Override
    public long getPutCount() {
        return this.putCount.sum();
    }
    
    @Override
    public long getElementCountInMemory() {
        if (this.region instanceof ExtendedStatisticsSupport) {
            return ((ExtendedStatisticsSupport)this.region).getElementCountInMemory();
        }
        return Long.MIN_VALUE;
    }
    
    @Override
    public long getElementCountOnDisk() {
        if (this.region instanceof ExtendedStatisticsSupport) {
            return ((ExtendedStatisticsSupport)this.region).getElementCountOnDisk();
        }
        return Long.MIN_VALUE;
    }
    
    @Override
    public long getSizeInMemory() {
        if (this.region instanceof ExtendedStatisticsSupport) {
            return ((ExtendedStatisticsSupport)this.region).getSizeInMemory();
        }
        return Long.MIN_VALUE;
    }
    
    void incrementHitCount() {
        this.hitCount.increment();
    }
    
    void incrementMissCount() {
        this.missCount.increment();
    }
    
    void incrementPutCount() {
        this.putCount.increment();
    }
    
    @SideEffectFree
    @Override
    public String toString() {
        final String buf = "CacheRegionStatistics[region=" + this.region.getName() + ",hitCount=" + this.hitCount + ",missCount=" + this.missCount + ",putCount=" + this.putCount + ",elementCountInMemory=" + this.getElementCountInMemory() + ",elementCountOnDisk=" + this.getElementCountOnDisk() + ",sizeInMemory=" + this.getSizeInMemory();
        return buf;
    }
}

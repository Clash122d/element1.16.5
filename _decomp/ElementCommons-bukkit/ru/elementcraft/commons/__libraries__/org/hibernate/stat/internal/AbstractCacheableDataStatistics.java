// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.stat.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.NullnessUtil;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.Region;
import java.util.function.Supplier;
import java.util.concurrent.atomic.LongAdder;
import ru.elementcraft.commons.__libraries__.org.hibernate.stat.CacheableDataStatistics;

public abstract class AbstractCacheableDataStatistics implements CacheableDataStatistics
{
    private final String cacheRegionName;
    private final LongAdder cacheHitCount;
    private final LongAdder cacheMissCount;
    private final LongAdder cachePutCount;
    
    public AbstractCacheableDataStatistics(final Supplier<Region> regionSupplier) {
        final Region region = regionSupplier.get();
        if (region == null) {
            this.cacheRegionName = null;
            this.cacheHitCount = null;
            this.cacheMissCount = null;
            this.cachePutCount = null;
        }
        else {
            this.cacheRegionName = region.getName();
            this.cacheHitCount = new LongAdder();
            this.cacheMissCount = new LongAdder();
            this.cachePutCount = new LongAdder();
        }
    }
    
    @Override
    public String getCacheRegionName() {
        return this.cacheRegionName;
    }
    
    @Override
    public long getCacheHitCount() {
        if (this.cacheRegionName == null) {
            return Long.MIN_VALUE;
        }
        return NullnessUtil.castNonNull(this.cacheHitCount).sum();
    }
    
    @Override
    public long getCachePutCount() {
        if (this.cacheRegionName == null) {
            return Long.MIN_VALUE;
        }
        return NullnessUtil.castNonNull(this.cachePutCount).sum();
    }
    
    @Override
    public long getCacheMissCount() {
        if (this.cacheRegionName == null) {
            return Long.MIN_VALUE;
        }
        return NullnessUtil.castNonNull(this.cacheMissCount).sum();
    }
    
    public void incrementCacheHitCount() {
        if (this.cacheRegionName == null) {
            throw new IllegalStateException("Illegal attempt to increment cache hit count for non-cached data");
        }
        NullnessUtil.castNonNull(this.cacheHitCount).increment();
    }
    
    public void incrementCacheMissCount() {
        if (this.cacheRegionName == null) {
            throw new IllegalStateException("Illegal attempt to increment cache miss count for non-cached data");
        }
        NullnessUtil.castNonNull(this.cacheMissCount).increment();
    }
    
    public void incrementCachePutCount() {
        if (this.cacheRegionName == null) {
            throw new IllegalStateException("Illegal attempt to increment cache put count for non-cached data");
        }
        NullnessUtil.castNonNull(this.cachePutCount).increment();
    }
    
    protected void appendCacheStats(final StringBuilder buf) {
        buf.append(",cacheRegion=").append(this.cacheRegionName);
        if (this.cacheRegionName == null) {
            return;
        }
        buf.append(",cacheHitCount=").append(this.getCacheHitCount()).append(",cacheMissCount=").append(this.getCacheMissCount()).append(",cachePutCount=").append(this.getCachePutCount());
    }
}

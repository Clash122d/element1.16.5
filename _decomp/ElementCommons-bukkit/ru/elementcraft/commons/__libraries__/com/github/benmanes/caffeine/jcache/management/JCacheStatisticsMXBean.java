// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.jcache.management;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.LongAdder;
import ru.elementcraft.commons.__libraries__.javax.cache.management.CacheStatisticsMXBean;

public final class JCacheStatisticsMXBean implements CacheStatisticsMXBean
{
    private final LongAdder puts;
    private final LongAdder hits;
    private final LongAdder misses;
    private final LongAdder removals;
    private final LongAdder evictions;
    private final LongAdder putTimeNanos;
    private final LongAdder getTimeNanos;
    private final LongAdder removeTimeNanos;
    private volatile boolean enabled;
    
    public JCacheStatisticsMXBean() {
        this.puts = new LongAdder();
        this.hits = new LongAdder();
        this.misses = new LongAdder();
        this.removals = new LongAdder();
        this.evictions = new LongAdder();
        this.putTimeNanos = new LongAdder();
        this.getTimeNanos = new LongAdder();
        this.removeTimeNanos = new LongAdder();
    }
    
    public boolean isEnabled() {
        return this.enabled;
    }
    
    public void enable(final boolean enabled) {
        this.enabled = enabled;
    }
    
    @Override
    public void clear() {
        this.puts.reset();
        this.misses.reset();
        this.removals.reset();
        this.hits.reset();
        this.evictions.reset();
        this.getTimeNanos.reset();
        this.putTimeNanos.reset();
        this.removeTimeNanos.reset();
    }
    
    @Override
    public long getCacheHits() {
        return this.hits.sum();
    }
    
    @Override
    public float getCacheHitPercentage() {
        final long requestCount = this.getCacheGets();
        return (requestCount == 0L) ? 0.0f : (100.0f * (this.getCacheHits() / (float)requestCount));
    }
    
    public void recordHits(final long count) {
        if (this.enabled) {
            this.hits.add(count);
        }
    }
    
    @Override
    public long getCacheMisses() {
        return this.misses.sum();
    }
    
    @Override
    public float getCacheMissPercentage() {
        final long requestCount = this.getCacheGets();
        return (requestCount == 0L) ? 0.0f : (100.0f * (this.getCacheMisses() / (float)requestCount));
    }
    
    public void recordMisses(final long count) {
        if (this.enabled) {
            this.misses.add(count);
        }
    }
    
    @Override
    public long getCacheGets() {
        return this.getCacheHits() + this.getCacheMisses();
    }
    
    @Override
    public long getCachePuts() {
        return this.puts.sum();
    }
    
    public void recordPuts(final long count) {
        if (this.enabled && count != 0L) {
            this.puts.add(count);
        }
    }
    
    @Override
    public long getCacheRemovals() {
        return this.removals.sum();
    }
    
    public void recordRemovals(final long count) {
        if (this.enabled) {
            this.removals.add(count);
        }
    }
    
    @Override
    public long getCacheEvictions() {
        return this.evictions.sum();
    }
    
    public void recordEvictions(final long count) {
        if (this.enabled) {
            this.evictions.add(count);
        }
    }
    
    @Override
    public float getAverageGetTime() {
        return average(this.getCacheGets(), this.getTimeNanos.sum());
    }
    
    public void recordGetTime(final long durationNanos) {
        if (this.enabled && durationNanos != 0L) {
            this.getTimeNanos.add(durationNanos);
        }
    }
    
    @Override
    public float getAveragePutTime() {
        return average(this.getCachePuts(), this.putTimeNanos.sum());
    }
    
    public void recordPutTime(final long durationNanos) {
        if (this.enabled && durationNanos != 0L) {
            this.putTimeNanos.add(durationNanos);
        }
    }
    
    @Override
    public float getAverageRemoveTime() {
        return average(this.getCacheRemovals(), this.removeTimeNanos.sum());
    }
    
    public void recordRemoveTime(final long durationNanos) {
        if (this.enabled && durationNanos != 0L) {
            this.removeTimeNanos.add(durationNanos);
        }
    }
    
    private static float average(final long requestCount, final long opsTimeNanos) {
        if (requestCount == 0L || opsTimeNanos == 0L) {
            return 0.0f;
        }
        final long opsTimeMicro = TimeUnit.NANOSECONDS.toMicros(opsTimeNanos);
        return opsTimeMicro / (float)requestCount;
    }
}

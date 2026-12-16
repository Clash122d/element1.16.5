// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.jcache.bean;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.javax.cache.management.CacheStatisticsMXBean;

public class JCacheStatisticsMXBean implements CacheStatisticsMXBean
{
    private final AtomicLong removals;
    private final AtomicLong hits;
    private final AtomicLong puts;
    private final AtomicLong misses;
    private final AtomicLong evictions;
    private final AtomicLong removeTime;
    private final AtomicLong getTime;
    private final AtomicLong putTime;
    
    public JCacheStatisticsMXBean() {
        this.removals = new AtomicLong();
        this.hits = new AtomicLong();
        this.puts = new AtomicLong();
        this.misses = new AtomicLong();
        this.evictions = new AtomicLong();
        this.removeTime = new AtomicLong();
        this.getTime = new AtomicLong();
        this.putTime = new AtomicLong();
    }
    
    @Override
    public void clear() {
        this.removals.set(0L);
        this.hits.set(0L);
        this.puts.set(0L);
        this.misses.set(0L);
        this.evictions.set(0L);
        this.removeTime.set(0L);
        this.getTime.set(0L);
        this.putTime.set(0L);
    }
    
    public void addHits(final long value) {
        this.hits.addAndGet(value);
    }
    
    @Override
    public long getCacheHits() {
        return this.hits.get();
    }
    
    @Override
    public float getCacheHitPercentage() {
        final long gets = this.getCacheGets();
        if (gets == 0L) {
            return 0.0f;
        }
        return this.getCacheHits() * 100L / (float)gets;
    }
    
    public void addMisses(final long value) {
        this.misses.addAndGet(value);
    }
    
    @Override
    public long getCacheMisses() {
        return this.misses.get();
    }
    
    @Override
    public float getCacheMissPercentage() {
        final long gets = this.getCacheGets();
        if (gets == 0L) {
            return 0.0f;
        }
        return this.getCacheMisses() * 100L / (float)gets;
    }
    
    @Override
    public long getCacheGets() {
        return this.hits.get() + this.misses.get();
    }
    
    public void addPuts(final long value) {
        this.puts.addAndGet(value);
    }
    
    @Override
    public long getCachePuts() {
        return this.puts.get();
    }
    
    public void addRemovals(final long value) {
        this.removals.addAndGet(value);
    }
    
    @Override
    public long getCacheRemovals() {
        return this.removals.get();
    }
    
    public void addEvictions(final long value) {
        this.evictions.addAndGet(value);
    }
    
    @Override
    public long getCacheEvictions() {
        return this.evictions.get();
    }
    
    private float get(final long value, final long timeInNanos) {
        if (value == 0L || timeInNanos == 0L) {
            return 0.0f;
        }
        final long timeInMicrosec = TimeUnit.NANOSECONDS.toMicros(timeInNanos);
        return (float)(timeInMicrosec / value);
    }
    
    public void addGetTime(final long value) {
        this.getTime.addAndGet(value);
    }
    
    @Override
    public float getAverageGetTime() {
        return this.get(this.getCacheGets(), this.getTime.get());
    }
    
    public void addPutTime(final long value) {
        this.putTime.addAndGet(value);
    }
    
    @Override
    public float getAveragePutTime() {
        return this.get(this.getCachePuts(), this.putTime.get());
    }
    
    public void addRemoveTime(final long value) {
        this.removeTime.addAndGet(value);
    }
    
    @Override
    public float getAverageRemoveTime() {
        return this.get(this.getCachePuts(), this.removeTime.get());
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.stat.internal;

import org.checkerframework.dataflow.qual.SideEffectFree;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.LongAdder;
import ru.elementcraft.commons.__libraries__.org.hibernate.stat.QueryStatistics;

public class QueryStatisticsImpl implements QueryStatistics
{
    private final String query;
    private final LongAdder cacheHitCount;
    private final LongAdder cacheMissCount;
    private final LongAdder cachePutCount;
    private final LongAdder executionCount;
    private final LongAdder executionRowCount;
    private final AtomicLong executionMaxTime;
    private final AtomicLong executionMinTime;
    private final AtomicLong totalExecutionTime;
    private final LongAdder planCacheHitCount;
    private final LongAdder planCacheMissCount;
    private final AtomicLong planCompilationTotalMicroseconds;
    private final Lock readLock;
    private final Lock writeLock;
    
    public QueryStatisticsImpl(final String query) {
        this.cacheHitCount = new LongAdder();
        this.cacheMissCount = new LongAdder();
        this.cachePutCount = new LongAdder();
        this.executionCount = new LongAdder();
        this.executionRowCount = new LongAdder();
        this.executionMaxTime = new AtomicLong();
        this.executionMinTime = new AtomicLong(Long.MAX_VALUE);
        this.totalExecutionTime = new AtomicLong();
        this.planCacheHitCount = new LongAdder();
        this.planCacheMissCount = new LongAdder();
        this.planCompilationTotalMicroseconds = new AtomicLong();
        this.query = query;
        final ReadWriteLock lock = new ReentrantReadWriteLock();
        this.readLock = lock.readLock();
        this.writeLock = lock.writeLock();
    }
    
    @Override
    public long getExecutionCount() {
        return this.executionCount.sum();
    }
    
    @Override
    public long getCacheHitCount() {
        return this.cacheHitCount.sum();
    }
    
    @Override
    public long getCachePutCount() {
        return this.cachePutCount.sum();
    }
    
    @Override
    public long getCacheMissCount() {
        return this.cacheMissCount.sum();
    }
    
    @Override
    public long getExecutionRowCount() {
        return this.executionRowCount.sum();
    }
    
    @Override
    public long getExecutionAvgTime() {
        return (long)this.getExecutionAvgTimeAsDouble();
    }
    
    @Override
    public double getExecutionAvgTimeAsDouble() {
        this.writeLock.lock();
        try {
            double avgExecutionTime = 0.0;
            final long ec = this.executionCount.sum();
            if (ec > 0L) {
                avgExecutionTime = this.totalExecutionTime.get() / (double)ec;
            }
            return avgExecutionTime;
        }
        finally {
            this.writeLock.unlock();
        }
    }
    
    @Override
    public long getExecutionMaxTime() {
        return this.executionMaxTime.get();
    }
    
    @Override
    public long getExecutionMinTime() {
        return this.executionMinTime.get();
    }
    
    @Override
    public long getExecutionTotalTime() {
        return this.totalExecutionTime.get();
    }
    
    @Override
    public long getPlanCacheHitCount() {
        return this.planCacheHitCount.sum();
    }
    
    @Override
    public long getPlanCacheMissCount() {
        return this.planCacheMissCount.sum();
    }
    
    @Override
    public long getPlanCompilationTotalMicroseconds() {
        return this.planCompilationTotalMicroseconds.get();
    }
    
    public void executed(final long rows, final long time) {
        this.readLock.lock();
        try {
            for (long old = this.executionMinTime.get(); time < old && !this.executionMinTime.compareAndSet(old, time); old = this.executionMinTime.get()) {}
            for (long old = this.executionMaxTime.get(); time > old && !this.executionMaxTime.compareAndSet(old, time); old = this.executionMaxTime.get()) {}
            this.executionCount.increment();
            this.executionRowCount.add(rows);
            this.totalExecutionTime.addAndGet(time);
        }
        finally {
            this.readLock.unlock();
        }
    }
    
    void compiled(final long microseconds) {
        this.planCacheMissCount.increment();
        this.planCompilationTotalMicroseconds.addAndGet(microseconds);
    }
    
    void incrementCacheHitCount() {
        this.cacheHitCount.increment();
    }
    
    void incrementCacheMissCount() {
        this.cacheMissCount.increment();
    }
    
    void incrementCachePutCount() {
        this.cachePutCount.increment();
    }
    
    void incrementPlanCacheHitCount() {
        this.planCacheHitCount.increment();
    }
    
    void incrementPlanCacheMissCount() {
        this.planCacheMissCount.increment();
    }
    
    @SideEffectFree
    @Override
    public String toString() {
        return "QueryStatistics[query=" + this.query + ",cacheHitCount=" + this.cacheHitCount + ",cacheMissCount=" + this.cacheMissCount + ",cachePutCount=" + this.cachePutCount + ",planCacheHitCount=" + this.planCacheHitCount + ",planCacheMissCount=" + this.planCacheMissCount + ",executionCount=" + this.executionCount + ",executionRowCount=" + this.executionRowCount + ",executionAvgTime=" + this.getExecutionAvgTime() + ",executionMaxTime=" + this.executionMaxTime + ",executionMinTime=" + this.executionMinTime;
    }
}

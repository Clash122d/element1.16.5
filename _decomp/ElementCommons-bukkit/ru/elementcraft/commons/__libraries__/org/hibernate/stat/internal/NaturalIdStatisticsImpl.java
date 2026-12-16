// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.stat.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.Region;
import org.checkerframework.dataflow.qual.SideEffectFree;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.atomic.AtomicLong;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.stat.NaturalIdStatistics;

public class NaturalIdStatisticsImpl extends AbstractCacheableDataStatistics implements NaturalIdStatistics, Serializable
{
    private final String rootEntityName;
    private final AtomicLong executionCount;
    private final AtomicLong executionMaxTime;
    private final AtomicLong executionMinTime;
    private final AtomicLong totalExecutionTime;
    private final Lock readLock;
    private final Lock writeLock;
    
    NaturalIdStatisticsImpl(final EntityPersister rootEntityDescriptor) {
        super(() -> (rootEntityDescriptor.getNaturalIdCacheAccessStrategy() != null) ? rootEntityDescriptor.getNaturalIdCacheAccessStrategy().getRegion() : null);
        this.executionCount = new AtomicLong();
        this.executionMaxTime = new AtomicLong();
        this.executionMinTime = new AtomicLong(Long.MAX_VALUE);
        this.totalExecutionTime = new AtomicLong();
        this.rootEntityName = rootEntityDescriptor.getRootEntityName();
        final ReadWriteLock lock = new ReentrantReadWriteLock();
        this.readLock = lock.readLock();
        this.writeLock = lock.writeLock();
    }
    
    @Override
    public long getExecutionCount() {
        return this.executionCount.get();
    }
    
    @Override
    public long getExecutionAvgTime() {
        this.writeLock.lock();
        try {
            long avgExecutionTime = 0L;
            if (this.executionCount.get() > 0L) {
                avgExecutionTime = this.totalExecutionTime.get() / this.executionCount.get();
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
    
    void queryExecuted(final long time) {
        this.readLock.lock();
        try {
            for (long old = this.executionMinTime.get(); time < old && !this.executionMinTime.compareAndSet(old, time); old = this.executionMinTime.get()) {}
            for (long old = this.executionMaxTime.get(); time > old && !this.executionMaxTime.compareAndSet(old, time); old = this.executionMaxTime.get()) {}
            this.executionCount.getAndIncrement();
            this.totalExecutionTime.addAndGet(time);
        }
        finally {
            this.readLock.unlock();
        }
    }
    
    @SideEffectFree
    @Override
    public String toString() {
        final StringBuilder buf = new StringBuilder().append("NaturalIdCacheStatistics").append("[rootEntityName=").append(this.rootEntityName).append(",executionCount=").append(this.executionCount).append(",executionAvgTime=").append(this.getExecutionAvgTime()).append(",executionMinTime=").append(this.executionMinTime).append(",executionMaxTime=").append(this.executionMaxTime);
        this.appendCacheStats(buf);
        return buf.append(']').toString();
    }
}

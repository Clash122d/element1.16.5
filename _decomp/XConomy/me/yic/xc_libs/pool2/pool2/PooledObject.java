// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.pool2.pool2;

import java.io.PrintWriter;
import java.time.Instant;
import java.time.temporal.Temporal;
import java.time.Duration;
import java.util.Deque;

public interface PooledObject<T> extends Comparable<PooledObject<T>>
{
    boolean allocate();
    
    int compareTo(final PooledObject<T> p0);
    
    boolean deallocate();
    
    boolean endEvictionTest(final Deque<PooledObject<T>> p0);
    
    boolean equals(final Object p0);
    
    default Duration getActiveDuration() {
        final Instant lastReturnInstant = this.getLastReturnInstant();
        final Instant lastBorrowInstant = this.getLastBorrowInstant();
        return lastReturnInstant.isAfter(lastBorrowInstant) ? Duration.between(lastBorrowInstant, lastReturnInstant) : Duration.between(lastBorrowInstant, Instant.now());
    }
    
    @Deprecated
    default Duration getActiveTime() {
        return this.getActiveDuration();
    }
    
    @Deprecated
    long getActiveTimeMillis();
    
    default long getBorrowedCount() {
        return -1L;
    }
    
    default Instant getCreateInstant() {
        return Instant.ofEpochMilli(this.getCreateTime());
    }
    
    @Deprecated
    long getCreateTime();
    
    default Duration getIdleDuration() {
        return Duration.ofMillis(this.getIdleTimeMillis());
    }
    
    @Deprecated
    default Duration getIdleTime() {
        return Duration.ofMillis(this.getIdleTimeMillis());
    }
    
    @Deprecated
    long getIdleTimeMillis();
    
    default Instant getLastBorrowInstant() {
        return Instant.ofEpochMilli(this.getLastBorrowTime());
    }
    
    @Deprecated
    long getLastBorrowTime();
    
    default Instant getLastReturnInstant() {
        return Instant.ofEpochMilli(this.getLastReturnTime());
    }
    
    @Deprecated
    long getLastReturnTime();
    
    default Instant getLastUsedInstant() {
        return Instant.ofEpochMilli(this.getLastUsedTime());
    }
    
    @Deprecated
    long getLastUsedTime();
    
    T getObject();
    
    PooledObjectState getState();
    
    int hashCode();
    
    void invalidate();
    
    void markAbandoned();
    
    void markReturning();
    
    void printStackTrace(final PrintWriter p0);
    
    void setLogAbandoned(final boolean p0);
    
    default void setRequireFullStackTrace(final boolean requireFullStackTrace) {
    }
    
    boolean startEvictionTest();
    
    String toString();
    
    void use();
}

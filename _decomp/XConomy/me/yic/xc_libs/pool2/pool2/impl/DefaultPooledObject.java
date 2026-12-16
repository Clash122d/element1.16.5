// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.pool2.pool2.impl;

import java.io.PrintWriter;
import me.yic.xc_libs.pool2.pool2.TrackedUse;
import java.time.temporal.Temporal;
import java.time.Duration;
import java.util.Deque;
import java.time.Instant;
import java.time.Clock;
import me.yic.xc_libs.pool2.pool2.PooledObjectState;
import me.yic.xc_libs.pool2.pool2.PooledObject;

public class DefaultPooledObject<T> implements PooledObject<T>
{
    private final T object;
    private PooledObjectState state;
    private final Clock systemClock;
    private final Instant createInstant;
    private volatile Instant lastBorrowInstant;
    private volatile Instant lastUseInstant;
    private volatile Instant lastReturnInstant;
    private volatile boolean logAbandoned;
    private volatile CallStack borrowedBy;
    private volatile CallStack usedBy;
    private volatile long borrowedCount;
    
    public DefaultPooledObject(final T object) {
        this.state = PooledObjectState.IDLE;
        this.systemClock = Clock.systemUTC();
        this.createInstant = this.now();
        this.lastBorrowInstant = this.createInstant;
        this.lastUseInstant = this.createInstant;
        this.lastReturnInstant = this.createInstant;
        this.borrowedBy = NoOpCallStack.INSTANCE;
        this.usedBy = NoOpCallStack.INSTANCE;
        this.object = object;
    }
    
    @Override
    public synchronized boolean allocate() {
        if (this.state == PooledObjectState.IDLE) {
            this.state = PooledObjectState.ALLOCATED;
            this.lastBorrowInstant = this.now();
            this.lastUseInstant = this.lastBorrowInstant;
            ++this.borrowedCount;
            if (this.logAbandoned) {
                this.borrowedBy.fillInStackTrace();
            }
            return true;
        }
        if (this.state == PooledObjectState.EVICTION) {
            this.state = PooledObjectState.EVICTION_RETURN_TO_HEAD;
        }
        return false;
    }
    
    @Override
    public int compareTo(final PooledObject<T> other) {
        final int compareTo = this.getLastReturnInstant().compareTo(other.getLastReturnInstant());
        if (compareTo == 0) {
            return System.identityHashCode(this) - System.identityHashCode(other);
        }
        return compareTo;
    }
    
    @Override
    public synchronized boolean deallocate() {
        if (this.state == PooledObjectState.ALLOCATED || this.state == PooledObjectState.RETURNING) {
            this.state = PooledObjectState.IDLE;
            this.lastReturnInstant = this.now();
            this.borrowedBy.clear();
            return true;
        }
        return false;
    }
    
    @Override
    public synchronized boolean endEvictionTest(final Deque<PooledObject<T>> idleQueue) {
        if (this.state == PooledObjectState.EVICTION) {
            this.state = PooledObjectState.IDLE;
            return true;
        }
        if (this.state == PooledObjectState.EVICTION_RETURN_TO_HEAD) {
            this.state = PooledObjectState.IDLE;
            if (!idleQueue.offerFirst(this)) {}
        }
        return false;
    }
    
    @Override
    public long getActiveTimeMillis() {
        return this.getActiveDuration().toMillis();
    }
    
    @Override
    public long getBorrowedCount() {
        return this.borrowedCount;
    }
    
    @Override
    public Instant getCreateInstant() {
        return this.createInstant;
    }
    
    @Override
    public long getCreateTime() {
        return this.createInstant.toEpochMilli();
    }
    
    @Override
    public Duration getIdleDuration() {
        final Duration elapsed = Duration.between(this.lastReturnInstant, this.now());
        return elapsed.isNegative() ? Duration.ZERO : elapsed;
    }
    
    @Override
    public Duration getIdleTime() {
        return this.getIdleDuration();
    }
    
    @Override
    public long getIdleTimeMillis() {
        return this.getIdleDuration().toMillis();
    }
    
    @Override
    public Instant getLastBorrowInstant() {
        return this.lastBorrowInstant;
    }
    
    @Override
    public long getLastBorrowTime() {
        return this.lastBorrowInstant.toEpochMilli();
    }
    
    @Override
    public Instant getLastReturnInstant() {
        return this.lastReturnInstant;
    }
    
    @Override
    public long getLastReturnTime() {
        return this.lastReturnInstant.toEpochMilli();
    }
    
    @Override
    public Instant getLastUsedInstant() {
        if (this.object instanceof TrackedUse) {
            return PoolImplUtils.max(((TrackedUse)this.object).getLastUsedInstant(), this.lastUseInstant);
        }
        return this.lastUseInstant;
    }
    
    @Override
    public long getLastUsedTime() {
        return this.getLastUsedInstant().toEpochMilli();
    }
    
    @Override
    public T getObject() {
        return this.object;
    }
    
    @Override
    public synchronized PooledObjectState getState() {
        return this.state;
    }
    
    @Override
    public synchronized void invalidate() {
        this.state = PooledObjectState.INVALID;
    }
    
    @Override
    public synchronized void markAbandoned() {
        this.state = PooledObjectState.ABANDONED;
    }
    
    @Override
    public synchronized void markReturning() {
        this.state = PooledObjectState.RETURNING;
    }
    
    private Instant now() {
        return this.systemClock.instant();
    }
    
    @Override
    public void printStackTrace(final PrintWriter writer) {
        boolean written = this.borrowedBy.printStackTrace(writer);
        written |= this.usedBy.printStackTrace(writer);
        if (written) {
            writer.flush();
        }
    }
    
    @Override
    public void setLogAbandoned(final boolean logAbandoned) {
        this.logAbandoned = logAbandoned;
    }
    
    @Override
    public void setRequireFullStackTrace(final boolean requireFullStackTrace) {
        this.borrowedBy = CallStackUtils.newCallStack("'Pooled object created' yyyy-MM-dd HH:mm:ss Z 'by the following code has not been returned to the pool:'", true, requireFullStackTrace);
        this.usedBy = CallStackUtils.newCallStack("The last code to use this object was:", false, requireFullStackTrace);
    }
    
    @Override
    public synchronized boolean startEvictionTest() {
        if (this.state == PooledObjectState.IDLE) {
            this.state = PooledObjectState.EVICTION;
            return true;
        }
        return false;
    }
    
    @Override
    public String toString() {
        final StringBuilder result = new StringBuilder();
        result.append("Object: ");
        result.append(this.object.toString());
        result.append(", State: ");
        synchronized (this) {
            result.append(this.state.toString());
        }
        return result.toString();
    }
    
    @Override
    public void use() {
        this.lastUseInstant = this.now();
        this.usedBy.fillInStackTrace();
    }
}

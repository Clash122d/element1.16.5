// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

public final class BatchOptions
{
    private ExecutionMode executionMode;
    private long responseTimeout;
    private int retryAttempts;
    private long retryInterval;
    private long syncTimeout;
    private int syncSlaves;
    private int syncLocals;
    private boolean syncAOF;
    private boolean skipResult;
    
    private BatchOptions() {
        this.executionMode = ExecutionMode.IN_MEMORY;
        this.retryAttempts = -1;
    }
    
    public static BatchOptions defaults() {
        return new BatchOptions();
    }
    
    public long getResponseTimeout() {
        return this.responseTimeout;
    }
    
    public BatchOptions responseTimeout(final long timeout, final TimeUnit unit) {
        this.responseTimeout = unit.toMillis(timeout);
        return this;
    }
    
    public int getRetryAttempts() {
        return this.retryAttempts;
    }
    
    public BatchOptions retryAttempts(final int retryAttempts) {
        this.retryAttempts = retryAttempts;
        return this;
    }
    
    public long getRetryInterval() {
        return this.retryInterval;
    }
    
    public BatchOptions retryInterval(final long retryInterval, final TimeUnit retryIntervalUnit) {
        this.retryInterval = retryIntervalUnit.toMillis(retryInterval);
        return this;
    }
    
    @Deprecated
    public BatchOptions syncSlaves(final int slaves, final long timeout, final TimeUnit unit) {
        this.syncSlaves = slaves;
        this.syncTimeout = unit.toMillis(timeout);
        return this;
    }
    
    public BatchOptions sync(final int slaves, final Duration timeout) {
        this.syncSlaves = slaves;
        this.syncTimeout = timeout.toMillis();
        return this;
    }
    
    public long getSyncTimeout() {
        return this.syncTimeout;
    }
    
    public int getSyncSlaves() {
        return this.syncSlaves;
    }
    
    public BatchOptions skipResult() {
        this.skipResult = true;
        return this;
    }
    
    public BatchOptions syncAOF(final int localNum, final int slaves, final Duration timeout) {
        this.syncSlaves = slaves;
        this.syncAOF = true;
        this.syncLocals = localNum;
        this.syncTimeout = timeout.toMillis();
        return this;
    }
    
    public boolean isSkipResult() {
        return this.skipResult;
    }
    
    public int getSyncLocals() {
        return this.syncLocals;
    }
    
    public boolean isSyncAOF() {
        return this.syncAOF;
    }
    
    public BatchOptions executionMode(final ExecutionMode executionMode) {
        this.executionMode = executionMode;
        return this;
    }
    
    public ExecutionMode getExecutionMode() {
        return this.executionMode;
    }
    
    @Override
    public String toString() {
        return "BatchOptions [queueStore=" + this.executionMode + "]";
    }
    
    public enum ExecutionMode
    {
        REDIS_READ_ATOMIC, 
        REDIS_WRITE_ATOMIC, 
        IN_MEMORY, 
        IN_MEMORY_ATOMIC;
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.concurrent.TimeUnit;

public final class TransactionOptions
{
    private long responseTimeout;
    private int retryAttempts;
    private long retryInterval;
    private int syncSlaves;
    private long syncTimeout;
    private long timeout;
    
    private TransactionOptions() {
        this.responseTimeout = 3000L;
        this.retryAttempts = 3;
        this.retryInterval = 1500L;
        this.syncSlaves = 0;
        this.syncTimeout = 5000L;
        this.timeout = 5000L;
    }
    
    public static TransactionOptions defaults() {
        return new TransactionOptions();
    }
    
    public long getResponseTimeout() {
        return this.responseTimeout;
    }
    
    public TransactionOptions responseTimeout(final long timeout, final TimeUnit unit) {
        this.responseTimeout = unit.toMillis(timeout);
        return this;
    }
    
    public int getRetryAttempts() {
        return this.retryAttempts;
    }
    
    public TransactionOptions retryAttempts(final int retryAttempts) {
        this.retryAttempts = retryAttempts;
        return this;
    }
    
    public long getRetryInterval() {
        return this.retryInterval;
    }
    
    public TransactionOptions retryInterval(final long retryInterval, final TimeUnit retryIntervalUnit) {
        this.retryInterval = retryIntervalUnit.toMillis(retryInterval);
        return this;
    }
    
    @Deprecated
    public TransactionOptions syncSlavesTimeout(final long syncTimeout, final TimeUnit syncUnit) {
        this.syncTimeout = syncUnit.toMillis(syncTimeout);
        return this;
    }
    
    public long getSyncTimeout() {
        return this.syncTimeout;
    }
    
    public TransactionOptions syncSlaves(final int slaves, final long timeout, final TimeUnit unit) {
        this.syncSlaves = slaves;
        this.syncTimeout = unit.toMillis(timeout);
        return this;
    }
    
    public int getSyncSlaves() {
        return this.syncSlaves;
    }
    
    public long getTimeout() {
        return this.timeout;
    }
    
    public TransactionOptions timeout(final long timeout, final TimeUnit timeoutUnit) {
        if (timeout == -1L) {
            this.timeout = timeout;
            return this;
        }
        this.timeout = timeoutUnit.toMillis(timeout);
        return this;
    }
}

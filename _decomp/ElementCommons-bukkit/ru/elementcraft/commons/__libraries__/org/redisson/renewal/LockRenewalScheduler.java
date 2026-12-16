// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.renewal;

import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import java.util.concurrent.atomic.AtomicReference;

public final class LockRenewalScheduler
{
    private final AtomicReference<LockTask> reference;
    private final AtomicReference<FastMultilockTask> multilockReference;
    private final AtomicReference<ReadLockTask> readLockReference;
    private final CommandAsyncExecutor executor;
    private final int batchSize;
    private final long internalLockLeaseTime;
    
    public LockRenewalScheduler(final CommandAsyncExecutor executor) {
        this.reference = new AtomicReference<LockTask>();
        this.multilockReference = new AtomicReference<FastMultilockTask>();
        this.readLockReference = new AtomicReference<ReadLockTask>();
        this.executor = executor;
        this.internalLockLeaseTime = executor.getServiceManager().getCfg().getLockWatchdogTimeout();
        this.batchSize = executor.getServiceManager().getCfg().getLockWatchdogBatchSize();
    }
    
    public void renewReadLock(final String name, final Long threadId, final String lockName, final String keyPrefix) {
        this.readLockReference.compareAndSet(null, new ReadLockTask(this.internalLockLeaseTime, this.executor, this.batchSize));
        final ReadLockTask task = this.readLockReference.get();
        task.add(name, lockName, threadId, keyPrefix);
    }
    
    public void renewFastMultiLock(final String name, final Long threadId, final String lockName, final Collection<String> fields) {
        this.multilockReference.compareAndSet(null, new FastMultilockTask(this.internalLockLeaseTime, this.executor));
        final FastMultilockTask task = this.multilockReference.get();
        task.add(name, lockName, threadId, fields);
    }
    
    public void renewLock(final String name, final Long threadId, final String lockName) {
        this.reference.compareAndSet(null, new LockTask(this.internalLockLeaseTime, this.executor, this.batchSize));
        final LockTask task = this.reference.get();
        task.add(name, lockName, threadId);
    }
    
    public void cancelReadLockRenewal(final String name, final Long threadId) {
        final ReadLockTask rtask = this.readLockReference.get();
        if (rtask != null) {
            rtask.cancelExpirationRenewal(name, threadId);
        }
    }
    
    public void cancelFastMultilockRenewl(final String name, final Long threadId) {
        final FastMultilockTask mtask = this.multilockReference.get();
        if (mtask != null) {
            mtask.cancelExpirationRenewal(name, threadId);
        }
    }
    
    public void cancelLockRenewal(final String name, final Long threadId) {
        final LockTask task = this.reference.get();
        if (task != null) {
            task.cancelExpirationRenewal(name, threadId);
        }
    }
}

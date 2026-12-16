// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.redisson.api.ObjectListener;
import java.util.stream.Stream;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.ListIterator;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisResponseTimeoutException;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RLockAsync;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import java.util.concurrent.ThreadLocalRandom;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.concurrent.TimeUnit;
import java.util.Collection;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RLock;

public class RedissonMultiLock implements RLock
{
    final List<RLock> locks;
    
    public RedissonMultiLock(final RLock... locks) {
        this.locks = new ArrayList<RLock>();
        if (locks.length == 0) {
            throw new IllegalArgumentException("Lock objects are not defined");
        }
        this.locks.addAll(Arrays.asList(locks));
    }
    
    @Override
    public void lock() {
        try {
            this.lockInterruptibly();
        }
        catch (final InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    
    @Override
    public void lock(final long leaseTime, final TimeUnit unit) {
        try {
            this.lockInterruptibly(leaseTime, unit);
        }
        catch (final InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    
    @Override
    public RFuture<Void> lockAsync(final long leaseTime, final TimeUnit unit) {
        return this.lockAsync(leaseTime, unit, Thread.currentThread().getId());
    }
    
    @Override
    public RFuture<Void> lockAsync(long leaseTime, final TimeUnit unit, final long threadId) {
        final long baseWaitTime = this.locks.size() * 1500;
        long waitTime;
        if (leaseTime <= 0L) {
            waitTime = baseWaitTime;
        }
        else {
            leaseTime = (waitTime = unit.toMillis(leaseTime));
            if (waitTime <= 2000L) {
                waitTime = 2000L;
            }
            else if (waitTime <= baseWaitTime) {
                waitTime = ThreadLocalRandom.current().nextLong(waitTime / 2L, waitTime);
            }
            else {
                waitTime = ThreadLocalRandom.current().nextLong(baseWaitTime, waitTime);
            }
        }
        final CompletionStage<Void> f = this.tryLockAsyncCycle(threadId, leaseTime, TimeUnit.MILLISECONDS, waitTime);
        return new CompletableFutureWrapper<Void>(f);
    }
    
    protected CompletionStage<Void> tryLockAsyncCycle(final long threadId, final long leaseTime, final TimeUnit unit, final long waitTime) {
        return this.tryLockAsync(waitTime, leaseTime, unit, threadId).thenCompose(res -> {
            if (res) {
                return CompletableFuture.completedFuture((Object)null);
            }
            else {
                return (CompletionStage<Object>)this.tryLockAsyncCycle(threadId, leaseTime, unit, waitTime);
            }
        });
    }
    
    @Override
    public void lockInterruptibly() throws InterruptedException {
        this.lockInterruptibly(-1L, null);
    }
    
    @Override
    public void lockInterruptibly(long leaseTime, final TimeUnit unit) throws InterruptedException {
        final long baseWaitTime = this.locks.size() * 1500;
        long waitTime;
        do {
            if (leaseTime <= 0L) {
                waitTime = baseWaitTime;
            }
            else {
                waitTime = unit.toMillis(leaseTime);
                if (waitTime <= baseWaitTime) {
                    waitTime = ThreadLocalRandom.current().nextLong(waitTime / 2L, waitTime);
                }
                else {
                    waitTime = ThreadLocalRandom.current().nextLong(baseWaitTime, waitTime);
                }
            }
            if (leaseTime > 0L) {
                leaseTime = unit.toMillis(leaseTime);
            }
        } while (!this.tryLock(waitTime, leaseTime, TimeUnit.MILLISECONDS));
    }
    
    @Override
    public boolean tryLock() {
        try {
            return this.tryLock(-1L, -1L, null);
        }
        catch (final InterruptedException e) {
            Thread.currentThread().interrupt();
            return false;
        }
    }
    
    protected void unlockInner(final Collection<RLock> locks) {
        locks.stream().map((Function<? super RLock, ?>)RLockAsync::unlockAsync).forEach(f -> {
            try {
                f.toCompletableFuture().join();
            }
            catch (final Exception ex) {}
        });
    }
    
    protected RFuture<Void> unlockInnerAsync(final Collection<RLock> locks, final long threadId) {
        final CompletableFuture[] s = locks.stream().map(l -> l.unlockAsync(threadId).toCompletableFuture()).toArray(CompletableFuture[]::new);
        final CompletableFuture<Void> future = CompletableFuture.allOf((CompletableFuture<?>[])s);
        return new CompletableFutureWrapper<Void>(future);
    }
    
    @Override
    public boolean tryLock(final long waitTime, final TimeUnit unit) throws InterruptedException {
        return this.tryLock(waitTime, -1L, unit);
    }
    
    protected int failedLocksLimit() {
        return 0;
    }
    
    @Override
    public boolean tryLock(final long waitTime, final long leaseTime, final TimeUnit unit) throws InterruptedException {
        long newLeaseTime = -1L;
        if (leaseTime > 0L) {
            if (waitTime > 0L) {
                newLeaseTime = unit.toMillis(waitTime) * 2L;
            }
            else {
                newLeaseTime = unit.toMillis(leaseTime);
            }
        }
        long time = System.currentTimeMillis();
        long remainTime = -1L;
        if (waitTime > 0L) {
            remainTime = unit.toMillis(waitTime);
        }
        final long lockWaitTime = this.calcLockWaitTime(remainTime);
        int failedLocksLimit = this.failedLocksLimit();
        final List<RLock> acquiredLocks = new ArrayList<RLock>(this.locks.size());
        final ListIterator<RLock> iterator = this.locks.listIterator();
        while (iterator.hasNext()) {
            final RLock lock = iterator.next();
            boolean lockAcquired;
            try {
                if (waitTime <= 0L && leaseTime <= 0L) {
                    lockAcquired = lock.tryLock();
                }
                else {
                    final long awaitTime = Math.min(lockWaitTime, remainTime);
                    lockAcquired = lock.tryLock(awaitTime, newLeaseTime, TimeUnit.MILLISECONDS);
                }
            }
            catch (final RedisResponseTimeoutException e) {
                this.unlockInner(Arrays.asList(lock));
                lockAcquired = false;
            }
            catch (final Exception e2) {
                lockAcquired = false;
            }
            if (lockAcquired) {
                acquiredLocks.add(lock);
            }
            else {
                if (this.locks.size() - acquiredLocks.size() == this.failedLocksLimit()) {
                    break;
                }
                if (failedLocksLimit == 0) {
                    this.unlockInner(acquiredLocks);
                    if (waitTime <= 0L) {
                        return false;
                    }
                    failedLocksLimit = this.failedLocksLimit();
                    acquiredLocks.clear();
                    while (iterator.hasPrevious()) {
                        iterator.previous();
                    }
                }
                else {
                    --failedLocksLimit;
                }
            }
            if (remainTime > 0L) {
                remainTime -= System.currentTimeMillis() - time;
                time = System.currentTimeMillis();
                if (remainTime <= 0L) {
                    this.unlockInner(acquiredLocks);
                    return false;
                }
                continue;
            }
        }
        if (leaseTime > 0L) {
            acquiredLocks.stream().map(l -> l).map(l -> l.expireAsync()).forEach(f -> f.toCompletableFuture().join());
        }
        return true;
    }
    
    @Override
    public RFuture<Boolean> tryLockAsync(final long waitTime, final long leaseTime, final TimeUnit unit, final long threadId) {
        final LockState state = new LockState(waitTime, leaseTime, unit, threadId);
        final CompletionStage<Boolean> f = state.tryAcquireLockAsync(this.locks.listIterator());
        return new CompletableFutureWrapper<Boolean>(f);
    }
    
    @Override
    public RFuture<Boolean> tryLockAsync(final long waitTime, final long leaseTime, final TimeUnit unit) {
        return this.tryLockAsync(waitTime, leaseTime, unit, Thread.currentThread().getId());
    }
    
    protected long calcLockWaitTime(final long remainTime) {
        return remainTime;
    }
    
    @Override
    public RFuture<Void> unlockAsync(final long threadId) {
        return this.unlockInnerAsync(this.locks, threadId);
    }
    
    @Override
    public void unlock() {
        this.locks.forEach(Lock::unlock);
    }
    
    @Override
    public Condition newCondition() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public RFuture<Boolean> forceUnlockAsync() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public RFuture<Void> unlockAsync() {
        return this.unlockAsync(Thread.currentThread().getId());
    }
    
    @Override
    public RFuture<Boolean> tryLockAsync() {
        return this.tryLockAsync(Thread.currentThread().getId());
    }
    
    @Override
    public RFuture<Void> lockAsync() {
        return this.lockAsync(Thread.currentThread().getId());
    }
    
    @Override
    public RFuture<Void> lockAsync(final long threadId) {
        return this.lockAsync(-1L, null, threadId);
    }
    
    @Override
    public RFuture<Boolean> tryLockAsync(final long threadId) {
        return this.tryLockAsync(-1L, -1L, null, threadId);
    }
    
    @Override
    public RFuture<Boolean> tryLockAsync(final long waitTime, final TimeUnit unit) {
        return this.tryLockAsync(waitTime, -1L, unit);
    }
    
    @Override
    public RFuture<Integer> getHoldCountAsync() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public String getName() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public boolean forceUnlock() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public boolean isLocked() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public RFuture<Boolean> isLockedAsync() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public boolean isHeldByThread(final long threadId) {
        return this.locks.stream().map(l -> l.isHeldByThread(threadId)).reduce(Boolean.valueOf(true), (r, u) -> r && u);
    }
    
    @Override
    public RFuture<Boolean> isHeldByThreadAsync(final long threadId) {
        final CompletableFuture<Boolean>[] s = this.locks.stream().map(l -> l.isHeldByThreadAsync(threadId).toCompletableFuture()).toArray(CompletableFuture[]::new);
        final CompletableFuture<Void> future = CompletableFuture.allOf((CompletableFuture<?>[])s);
        final CompletableFuture<Boolean> f = future.thenApply(v -> Stream.of((CompletableFuture[])s).map(r2 -> r2.getNow(false)).reduce(Boolean.valueOf(true), (r, u) -> r && u));
        return new CompletableFutureWrapper<Boolean>(f);
    }
    
    @Override
    public boolean isHeldByCurrentThread() {
        return this.locks.stream().map(l -> l.isHeldByCurrentThread()).reduce(Boolean.valueOf(true), (r, u) -> r && u);
    }
    
    @Override
    public int getHoldCount() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public RFuture<Long> remainTimeToLiveAsync() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public long remainTimeToLive() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public int addListener(final ObjectListener listener) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void removeListener(final int listenerId) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public RFuture<Integer> addListenerAsync(final ObjectListener listener) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public RFuture<Void> removeListenerAsync(final int listenerId) {
        throw new UnsupportedOperationException();
    }
    
    class LockState
    {
        private final long newLeaseTime;
        private final long lockWaitTime;
        private final List<RLock> acquiredLocks;
        private final long waitTime;
        private final long threadId;
        private final long leaseTime;
        private final TimeUnit unit;
        private long remainTime;
        private long time;
        private int failedLocksLimit;
        
        LockState(final long waitTime, final long leaseTime, final TimeUnit unit, final long threadId) {
            this.time = System.currentTimeMillis();
            this.waitTime = waitTime;
            this.leaseTime = leaseTime;
            this.unit = unit;
            this.threadId = threadId;
            if (leaseTime > 0L) {
                if (waitTime > 0L) {
                    this.newLeaseTime = unit.toMillis(waitTime) * 2L;
                }
                else {
                    this.newLeaseTime = unit.toMillis(leaseTime);
                }
            }
            else {
                this.newLeaseTime = -1L;
            }
            this.remainTime = -1L;
            if (waitTime > 0L) {
                this.remainTime = unit.toMillis(waitTime);
            }
            this.lockWaitTime = RedissonMultiLock.this.calcLockWaitTime(this.remainTime);
            this.failedLocksLimit = RedissonMultiLock.this.failedLocksLimit();
            this.acquiredLocks = new ArrayList<RLock>(RedissonMultiLock.this.locks.size());
        }
        
        CompletionStage<Boolean> tryAcquireLockAsync(final ListIterator<RLock> iterator) {
            if (!iterator.hasNext()) {
                return this.checkLeaseTimeAsync();
            }
            final RLock lock = iterator.next();
            RFuture<Boolean> lockAcquiredFuture;
            if (this.waitTime <= 0L && this.leaseTime <= 0L) {
                lockAcquiredFuture = lock.tryLockAsync(this.threadId);
            }
            else {
                final long awaitTime = Math.min(this.lockWaitTime, this.remainTime);
                lockAcquiredFuture = lock.tryLockAsync(awaitTime, this.newLeaseTime, TimeUnit.MILLISECONDS, this.threadId);
            }
            return lockAcquiredFuture.exceptionally(e -> null).thenCompose(res -> {
                boolean lockAcquired = false;
                if (res != null) {
                    lockAcquired = res;
                }
                else {
                    RedissonMultiLock.this.unlockInnerAsync(Arrays.asList(lock), this.threadId);
                }
                if (lockAcquired) {
                    this.acquiredLocks.add(lock);
                }
                else if (RedissonMultiLock.this.locks.size() - this.acquiredLocks.size() == RedissonMultiLock.this.failedLocksLimit()) {
                    return this.checkLeaseTimeAsync();
                }
                else if (this.failedLocksLimit == 0) {
                    return RedissonMultiLock.this.unlockInnerAsync(this.acquiredLocks, this.threadId).thenCompose(r -> {
                        if (this.waitTime <= 0L) {
                            return CompletableFuture.completedFuture(false);
                        }
                        else {
                            this.failedLocksLimit = RedissonMultiLock.this.failedLocksLimit();
                            this.acquiredLocks.clear();
                            while (iterator.hasPrevious()) {
                                iterator.previous();
                            }
                            return this.checkRemainTimeAsync(iterator);
                        }
                    });
                }
                else {
                    --this.failedLocksLimit;
                }
                return this.checkRemainTimeAsync(iterator);
            });
        }
        
        private CompletableFuture<Boolean> checkLeaseTimeAsync() {
            if (this.leaseTime > 0L) {
                final List<CompletableFuture<Boolean>> futures = new ArrayList<CompletableFuture<Boolean>>();
                for (final RLock rLock : this.acquiredLocks) {
                    final RFuture<Boolean> future = ((RedissonBaseLock)rLock).expireAsync();
                    futures.add(future.toCompletableFuture());
                }
                final CompletableFuture<Void> f = CompletableFuture.allOf((CompletableFuture<?>[])futures.toArray(new CompletableFuture[0]));
                return f.thenApply(r -> true);
            }
            return CompletableFuture.completedFuture(true);
        }
        
        private CompletionStage<Boolean> checkRemainTimeAsync(final ListIterator<RLock> iterator) {
            if (this.remainTime > 0L) {
                this.remainTime += -(System.currentTimeMillis() - this.time);
                this.time = System.currentTimeMillis();
                if (this.remainTime <= 0L) {
                    return RedissonMultiLock.this.unlockInnerAsync(this.acquiredLocks, this.threadId).thenApply(res -> false);
                }
            }
            return this.tryAcquireLockAsync(iterator);
        }
    }
}

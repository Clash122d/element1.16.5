// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import java.util.Iterator;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.MultimapBuilder;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableListMultimap;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Preconditions;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.LinkedHashMultimap;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Maps;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Multimap;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ListMultimap;

interface CycleDetectingLock<ID>
{
    ListMultimap<Thread, ID> lockOrDetectPotentialLocksCycle();
    
    void unlock();
    
    public static class CycleDetectingLockFactory<ID>
    {
        private static Map<Thread, ReentrantCycleDetectingLock<?>> lockThreadIsWaitingOn;
        private static final Multimap<Thread, ReentrantCycleDetectingLock<?>> locksOwnedByThread;
        
        CycleDetectingLock<ID> create(final ID userLockId) {
            return new ReentrantCycleDetectingLock<ID>(this, userLockId, new ReentrantLock());
        }
        
        static {
            CycleDetectingLockFactory.lockThreadIsWaitingOn = (Map<Thread, ReentrantCycleDetectingLock<?>>)Maps.newHashMap();
            locksOwnedByThread = LinkedHashMultimap.create();
        }
        
        static class ReentrantCycleDetectingLock<ID> implements CycleDetectingLock<ID>
        {
            private final Lock lockImplementation;
            private final ID userLockId;
            private final CycleDetectingLockFactory<ID> lockFactory;
            private Thread lockOwnerThread;
            private int lockReentranceCount;
            
            ReentrantCycleDetectingLock(final CycleDetectingLockFactory<ID> lockFactory, final ID userLockId, final Lock lockImplementation) {
                this.lockOwnerThread = null;
                this.lockReentranceCount = 0;
                this.lockFactory = lockFactory;
                this.userLockId = Preconditions.checkNotNull(userLockId, (Object)"userLockId");
                this.lockImplementation = Preconditions.checkNotNull(lockImplementation, (Object)"lockImplementation");
            }
            
            @Override
            public ListMultimap<Thread, ID> lockOrDetectPotentialLocksCycle() {
                final Thread currentThread = Thread.currentThread();
                synchronized (CycleDetectingLockFactory.class) {
                    this.checkState();
                    if (this.lockOwnerThread != currentThread) {
                        CycleDetectingLockFactory.lockThreadIsWaitingOn.put(currentThread, this);
                        final ListMultimap<Thread, ID> locksInCycle = this.detectPotentialLocksCycle();
                        if (!locksInCycle.isEmpty()) {
                            CycleDetectingLockFactory.lockThreadIsWaitingOn.remove(currentThread);
                            return locksInCycle;
                        }
                    }
                }
                this.lockImplementation.lock();
                synchronized (CycleDetectingLockFactory.class) {
                    CycleDetectingLockFactory.lockThreadIsWaitingOn.remove(currentThread);
                    this.checkState();
                    this.lockOwnerThread = currentThread;
                    ++this.lockReentranceCount;
                    CycleDetectingLockFactory.locksOwnedByThread.put(currentThread, this);
                }
                return (ListMultimap<Thread, ID>)ImmutableListMultimap.of();
            }
            
            @Override
            public void unlock() {
                final Thread currentThread = Thread.currentThread();
                synchronized (CycleDetectingLockFactory.class) {
                    this.checkState();
                    Preconditions.checkState(this.lockOwnerThread != null, (Object)"Thread is trying to unlock a lock that is not locked");
                    Preconditions.checkState(this.lockOwnerThread == currentThread, (Object)"Thread is trying to unlock a lock owned by another thread");
                    this.lockImplementation.unlock();
                    --this.lockReentranceCount;
                    if (this.lockReentranceCount == 0) {
                        this.lockOwnerThread = null;
                        Preconditions.checkState(CycleDetectingLockFactory.locksOwnedByThread.remove(currentThread, this), (Object)"Internal error: Can not find this lock in locks owned by a current thread");
                        if (CycleDetectingLockFactory.locksOwnedByThread.get(currentThread).isEmpty()) {
                            CycleDetectingLockFactory.locksOwnedByThread.removeAll(currentThread);
                        }
                    }
                }
            }
            
            void checkState() throws IllegalStateException {
                final Thread currentThread = Thread.currentThread();
                Preconditions.checkState(!CycleDetectingLockFactory.lockThreadIsWaitingOn.containsKey(currentThread), (Object)"Internal error: Thread should not be in a waiting thread on a lock now");
                if (this.lockOwnerThread != null) {
                    Preconditions.checkState(this.lockReentranceCount >= 0, (Object)"Internal error: Lock ownership and reentrance count internal states do not match");
                    Preconditions.checkState(CycleDetectingLockFactory.locksOwnedByThread.get(this.lockOwnerThread).contains(this), (Object)"Internal error: Set of locks owned by a current thread and lock ownership status do not match");
                }
                else {
                    Preconditions.checkState(this.lockReentranceCount == 0, (Object)"Internal error: Reentrance count of a non locked lock is expect to be zero");
                    Preconditions.checkState(!CycleDetectingLockFactory.locksOwnedByThread.values().contains(this), (Object)"Internal error: Non locked lock should not be owned by any thread");
                }
            }
            
            private ListMultimap<Thread, ID> detectPotentialLocksCycle() {
                final Thread currentThread = Thread.currentThread();
                if (this.lockOwnerThread == null || this.lockOwnerThread == currentThread) {
                    return (ListMultimap<Thread, ID>)ImmutableListMultimap.of();
                }
                final ListMultimap<Thread, ID> potentialLocksCycle = MultimapBuilder.linkedHashKeys().arrayListValues().build();
                ReentrantCycleDetectingLock<?> lockOwnerWaitingOn = this;
                while (lockOwnerWaitingOn != null && lockOwnerWaitingOn.lockOwnerThread != null) {
                    final Thread threadOwnerThreadWaits = lockOwnerWaitingOn.lockOwnerThread;
                    lockOwnerWaitingOn = this.addAllLockIdsAfter(threadOwnerThreadWaits, lockOwnerWaitingOn, potentialLocksCycle);
                    if (threadOwnerThreadWaits == currentThread) {
                        return potentialLocksCycle;
                    }
                }
                return (ListMultimap<Thread, ID>)ImmutableListMultimap.of();
            }
            
            private ReentrantCycleDetectingLock<?> addAllLockIdsAfter(final Thread thread, final ReentrantCycleDetectingLock<?> lock, final ListMultimap<Thread, ID> potentialLocksCycle) {
                boolean found = false;
                final Collection<ReentrantCycleDetectingLock<?>> ownedLocks = CycleDetectingLockFactory.locksOwnedByThread.get(thread);
                Preconditions.checkNotNull(ownedLocks, (Object)"Internal error: No locks were found taken by a thread");
                for (final ReentrantCycleDetectingLock<?> ownedLock : ownedLocks) {
                    if (ownedLock == lock) {
                        found = true;
                    }
                    if (found && ownedLock.lockFactory == this.lockFactory) {
                        final ID userLockId = (ID)ownedLock.userLockId;
                        potentialLocksCycle.put(thread, userLockId);
                    }
                }
                Preconditions.checkState(found, (Object)"Internal error: We can not find locks that created a cycle that we detected");
                final ReentrantCycleDetectingLock<?> unownedLock = CycleDetectingLockFactory.lockThreadIsWaitingOn.get(thread);
                if (unownedLock != null && unownedLock.lockFactory == this.lockFactory) {
                    final ID typed = (ID)unownedLock.userLockId;
                    potentialLocksCycle.put(thread, typed);
                }
                return unownedLock;
            }
            
            @Override
            public String toString() {
                final Thread thread = this.lockOwnerThread;
                if (thread != null) {
                    return String.format("%s[%s][locked by %s]", super.toString(), this.userLockId, thread);
                }
                return String.format("%s[%s][unlocked]", super.toString(), this.userLockId);
            }
        }
    }
}

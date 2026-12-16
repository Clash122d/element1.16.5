// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.common.util.concurrent;

import java.util.logging.Level;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Sets;
import java.util.logging.Logger;
import ru.elementcraft.commons.__libraries__.javax.annotation.CheckForNull;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.com.google.j2objc.annotations.ReflectionSupport;
import ru.elementcraft.commons.__libraries__.com.google.common.annotations.GwtCompatible;

@ElementTypesAreNonnullByDefault
@GwtCompatible(emulated = true)
@ReflectionSupport(ReflectionSupport.Level.FULL)
abstract class AggregateFutureState<OutputT> extends TrustedFuture<OutputT>
{
    @CheckForNull
    private volatile Set<Throwable> seenExceptions;
    private volatile int remaining;
    private static final AtomicHelper ATOMIC_HELPER;
    private static final Logger log;
    
    AggregateFutureState(final int remainingFutures) {
        this.seenExceptions = null;
        this.remaining = remainingFutures;
    }
    
    final Set<Throwable> getOrInitSeenExceptions() {
        Set<Throwable> seenExceptionsLocal = this.seenExceptions;
        if (seenExceptionsLocal == null) {
            seenExceptionsLocal = Sets.newConcurrentHashSet();
            this.addInitialException(seenExceptionsLocal);
            AggregateFutureState.ATOMIC_HELPER.compareAndSetSeenExceptions(this, null, seenExceptionsLocal);
            seenExceptionsLocal = Objects.requireNonNull(this.seenExceptions);
        }
        return seenExceptionsLocal;
    }
    
    abstract void addInitialException(final Set<Throwable> seen);
    
    final int decrementRemainingAndGet() {
        return AggregateFutureState.ATOMIC_HELPER.decrementAndGetRemainingCount(this);
    }
    
    final void clearSeenExceptions() {
        this.seenExceptions = null;
    }
    
    static {
        log = Logger.getLogger(AggregateFutureState.class.getName());
        Throwable thrownReflectionFailure = null;
        AtomicHelper helper;
        try {
            helper = new SafeAtomicHelper(AtomicReferenceFieldUpdater.newUpdater(AggregateFutureState.class, Set.class, "seenExceptions"), AtomicIntegerFieldUpdater.newUpdater(AggregateFutureState.class, "remaining"));
        }
        catch (final RuntimeException | Error reflectionFailure) {
            thrownReflectionFailure = reflectionFailure;
            helper = new SynchronizedAtomicHelper();
        }
        ATOMIC_HELPER = helper;
        if (thrownReflectionFailure != null) {
            AggregateFutureState.log.log(Level.SEVERE, "SafeAtomicHelper is broken!", thrownReflectionFailure);
        }
    }
    
    private abstract static class AtomicHelper
    {
        abstract void compareAndSetSeenExceptions(final AggregateFutureState<?> state, @CheckForNull final Set<Throwable> expect, final Set<Throwable> update);
        
        abstract int decrementAndGetRemainingCount(final AggregateFutureState<?> state);
    }
    
    private static final class SafeAtomicHelper extends AtomicHelper
    {
        final AtomicReferenceFieldUpdater<AggregateFutureState<?>, Set<Throwable>> seenExceptionsUpdater;
        final AtomicIntegerFieldUpdater<AggregateFutureState<?>> remainingCountUpdater;
        
        SafeAtomicHelper(final AtomicReferenceFieldUpdater seenExceptionsUpdater, final AtomicIntegerFieldUpdater remainingCountUpdater) {
            this.seenExceptionsUpdater = seenExceptionsUpdater;
            this.remainingCountUpdater = remainingCountUpdater;
        }
        
        @Override
        void compareAndSetSeenExceptions(final AggregateFutureState<?> state, @CheckForNull final Set<Throwable> expect, final Set<Throwable> update) {
            this.seenExceptionsUpdater.compareAndSet(state, expect, update);
        }
        
        @Override
        int decrementAndGetRemainingCount(final AggregateFutureState<?> state) {
            return this.remainingCountUpdater.decrementAndGet(state);
        }
    }
    
    private static final class SynchronizedAtomicHelper extends AtomicHelper
    {
        @Override
        void compareAndSetSeenExceptions(final AggregateFutureState<?> state, @CheckForNull final Set<Throwable> expect, final Set<Throwable> update) {
            synchronized (state) {
                if (((AggregateFutureState<Object>)state).seenExceptions == expect) {
                    ((AggregateFutureState<Object>)state).seenExceptions = update;
                }
            }
        }
        
        @Override
        int decrementAndGetRemainingCount(final AggregateFutureState<?> state) {
            synchronized (state) {
                return --((AggregateFutureState<Object>)state).remaining;
            }
        }
    }
}

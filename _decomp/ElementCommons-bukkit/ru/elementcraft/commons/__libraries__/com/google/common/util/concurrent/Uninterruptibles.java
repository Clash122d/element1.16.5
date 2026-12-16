// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.common.util.concurrent;

import ru.elementcraft.commons.__libraries__.com.google.common.base.Verify;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.Semaphore;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.TimeoutException;
import ru.elementcraft.commons.__libraries__.com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Preconditions;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.TimeUnit;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.com.google.common.annotations.GwtIncompatible;
import ru.elementcraft.commons.__libraries__.com.google.common.annotations.J2ktIncompatible;
import java.util.concurrent.CountDownLatch;
import ru.elementcraft.commons.__libraries__.com.google.common.annotations.GwtCompatible;

@ElementTypesAreNonnullByDefault
@GwtCompatible(emulated = true)
public final class Uninterruptibles
{
    @J2ktIncompatible
    @GwtIncompatible
    public static void awaitUninterruptibly(final CountDownLatch latch) {
        boolean interrupted = false;
        while (true) {
            try {
                latch.await();
            }
            catch (final InterruptedException e) {
                interrupted = true;
                continue;
            }
            finally {
                if (interrupted) {
                    Thread.currentThread().interrupt();
                }
            }
            break;
        }
    }
    
    @J2ktIncompatible
    @GwtIncompatible
    public static boolean awaitUninterruptibly(final CountDownLatch latch, final Duration timeout) {
        return awaitUninterruptibly(latch, Internal.toNanosSaturated(timeout), TimeUnit.NANOSECONDS);
    }
    
    @J2ktIncompatible
    @GwtIncompatible
    public static boolean awaitUninterruptibly(final CountDownLatch latch, final long timeout, final TimeUnit unit) {
        boolean interrupted = false;
        try {
            long remainingNanos = unit.toNanos(timeout);
            final long end = System.nanoTime() + remainingNanos;
            try {
                return latch.await(remainingNanos, TimeUnit.NANOSECONDS);
            }
            catch (final InterruptedException e) {
                interrupted = true;
                remainingNanos = end - System.nanoTime();
            }
        }
        finally {
            if (interrupted) {
                Thread.currentThread().interrupt();
            }
        }
    }
    
    @J2ktIncompatible
    @GwtIncompatible
    public static boolean awaitUninterruptibly(final Condition condition, final Duration timeout) {
        return awaitUninterruptibly(condition, Internal.toNanosSaturated(timeout), TimeUnit.NANOSECONDS);
    }
    
    @J2ktIncompatible
    @GwtIncompatible
    public static boolean awaitUninterruptibly(final Condition condition, final long timeout, final TimeUnit unit) {
        boolean interrupted = false;
        try {
            long remainingNanos = unit.toNanos(timeout);
            final long end = System.nanoTime() + remainingNanos;
            try {
                return condition.await(remainingNanos, TimeUnit.NANOSECONDS);
            }
            catch (final InterruptedException e) {
                interrupted = true;
                remainingNanos = end - System.nanoTime();
            }
        }
        finally {
            if (interrupted) {
                Thread.currentThread().interrupt();
            }
        }
    }
    
    @J2ktIncompatible
    @GwtIncompatible
    public static void joinUninterruptibly(final Thread toJoin) {
        boolean interrupted = false;
        while (true) {
            try {
                toJoin.join();
            }
            catch (final InterruptedException e) {
                interrupted = true;
                continue;
            }
            finally {
                if (interrupted) {
                    Thread.currentThread().interrupt();
                }
            }
            break;
        }
    }
    
    @J2ktIncompatible
    @GwtIncompatible
    public static void joinUninterruptibly(final Thread toJoin, final Duration timeout) {
        joinUninterruptibly(toJoin, Internal.toNanosSaturated(timeout), TimeUnit.NANOSECONDS);
    }
    
    @J2ktIncompatible
    @GwtIncompatible
    public static void joinUninterruptibly(final Thread toJoin, final long timeout, final TimeUnit unit) {
        Preconditions.checkNotNull(toJoin);
        boolean interrupted = false;
        try {
            long remainingNanos = unit.toNanos(timeout);
            final long end = System.nanoTime() + remainingNanos;
            try {
                TimeUnit.NANOSECONDS.timedJoin(toJoin, remainingNanos);
            }
            catch (final InterruptedException e) {
                interrupted = true;
                remainingNanos = end - System.nanoTime();
            }
        }
        finally {
            if (interrupted) {
                Thread.currentThread().interrupt();
            }
        }
    }
    
    @ParametricNullness
    @CanIgnoreReturnValue
    public static <V> V getUninterruptibly(final Future<V> future) throws ExecutionException {
        boolean interrupted = false;
        try {
            return future.get();
        }
        catch (final InterruptedException e) {
            interrupted = true;
            return future.get();
        }
        finally {
            if (interrupted) {
                Thread.currentThread().interrupt();
            }
        }
    }
    
    @ParametricNullness
    @CanIgnoreReturnValue
    @J2ktIncompatible
    @GwtIncompatible
    public static <V> V getUninterruptibly(final Future<V> future, final Duration timeout) throws ExecutionException, TimeoutException {
        return getUninterruptibly(future, Internal.toNanosSaturated(timeout), TimeUnit.NANOSECONDS);
    }
    
    @ParametricNullness
    @CanIgnoreReturnValue
    @J2ktIncompatible
    @GwtIncompatible
    public static <V> V getUninterruptibly(final Future<V> future, final long timeout, final TimeUnit unit) throws ExecutionException, TimeoutException {
        boolean interrupted = false;
        try {
            long remainingNanos = unit.toNanos(timeout);
            final long end = System.nanoTime() + remainingNanos;
            try {
                return future.get(remainingNanos, TimeUnit.NANOSECONDS);
            }
            catch (final InterruptedException e) {
                interrupted = true;
                remainingNanos = end - System.nanoTime();
            }
        }
        finally {
            if (interrupted) {
                Thread.currentThread().interrupt();
            }
        }
    }
    
    @J2ktIncompatible
    @GwtIncompatible
    public static <E> E takeUninterruptibly(final BlockingQueue<E> queue) {
        boolean interrupted = false;
        try {
            return queue.take();
        }
        catch (final InterruptedException e) {
            interrupted = true;
            return queue.take();
        }
        finally {
            if (interrupted) {
                Thread.currentThread().interrupt();
            }
        }
    }
    
    @J2ktIncompatible
    @GwtIncompatible
    public static <E> void putUninterruptibly(final BlockingQueue<E> queue, final E element) {
        boolean interrupted = false;
        while (true) {
            try {
                queue.put(element);
            }
            catch (final InterruptedException e) {
                interrupted = true;
                continue;
            }
            finally {
                if (interrupted) {
                    Thread.currentThread().interrupt();
                }
            }
            break;
        }
    }
    
    @J2ktIncompatible
    @GwtIncompatible
    public static void sleepUninterruptibly(final Duration sleepFor) {
        sleepUninterruptibly(Internal.toNanosSaturated(sleepFor), TimeUnit.NANOSECONDS);
    }
    
    @J2ktIncompatible
    @GwtIncompatible
    public static void sleepUninterruptibly(final long sleepFor, final TimeUnit unit) {
        boolean interrupted = false;
        try {
            long remainingNanos = unit.toNanos(sleepFor);
            final long end = System.nanoTime() + remainingNanos;
            try {
                TimeUnit.NANOSECONDS.sleep(remainingNanos);
            }
            catch (final InterruptedException e) {
                interrupted = true;
                remainingNanos = end - System.nanoTime();
            }
        }
        finally {
            if (interrupted) {
                Thread.currentThread().interrupt();
            }
        }
    }
    
    @J2ktIncompatible
    @GwtIncompatible
    public static boolean tryAcquireUninterruptibly(final Semaphore semaphore, final Duration timeout) {
        return tryAcquireUninterruptibly(semaphore, Internal.toNanosSaturated(timeout), TimeUnit.NANOSECONDS);
    }
    
    @J2ktIncompatible
    @GwtIncompatible
    public static boolean tryAcquireUninterruptibly(final Semaphore semaphore, final long timeout, final TimeUnit unit) {
        return tryAcquireUninterruptibly(semaphore, 1, timeout, unit);
    }
    
    @J2ktIncompatible
    @GwtIncompatible
    public static boolean tryAcquireUninterruptibly(final Semaphore semaphore, final int permits, final Duration timeout) {
        return tryAcquireUninterruptibly(semaphore, permits, Internal.toNanosSaturated(timeout), TimeUnit.NANOSECONDS);
    }
    
    @J2ktIncompatible
    @GwtIncompatible
    public static boolean tryAcquireUninterruptibly(final Semaphore semaphore, final int permits, final long timeout, final TimeUnit unit) {
        boolean interrupted = false;
        try {
            long remainingNanos = unit.toNanos(timeout);
            final long end = System.nanoTime() + remainingNanos;
            try {
                return semaphore.tryAcquire(permits, remainingNanos, TimeUnit.NANOSECONDS);
            }
            catch (final InterruptedException e) {
                interrupted = true;
                remainingNanos = end - System.nanoTime();
            }
        }
        finally {
            if (interrupted) {
                Thread.currentThread().interrupt();
            }
        }
    }
    
    @J2ktIncompatible
    @GwtIncompatible
    public static boolean tryLockUninterruptibly(final Lock lock, final Duration timeout) {
        return tryLockUninterruptibly(lock, Internal.toNanosSaturated(timeout), TimeUnit.NANOSECONDS);
    }
    
    @J2ktIncompatible
    @GwtIncompatible
    public static boolean tryLockUninterruptibly(final Lock lock, final long timeout, final TimeUnit unit) {
        boolean interrupted = false;
        try {
            long remainingNanos = unit.toNanos(timeout);
            final long end = System.nanoTime() + remainingNanos;
            try {
                return lock.tryLock(remainingNanos, TimeUnit.NANOSECONDS);
            }
            catch (final InterruptedException e) {
                interrupted = true;
                remainingNanos = end - System.nanoTime();
            }
        }
        finally {
            if (interrupted) {
                Thread.currentThread().interrupt();
            }
        }
    }
    
    @J2ktIncompatible
    @GwtIncompatible
    public static void awaitTerminationUninterruptibly(final ExecutorService executor) {
        Verify.verify(awaitTerminationUninterruptibly(executor, Long.MAX_VALUE, TimeUnit.NANOSECONDS));
    }
    
    @J2ktIncompatible
    @GwtIncompatible
    public static boolean awaitTerminationUninterruptibly(final ExecutorService executor, final Duration timeout) {
        return awaitTerminationUninterruptibly(executor, Internal.toNanosSaturated(timeout), TimeUnit.NANOSECONDS);
    }
    
    @J2ktIncompatible
    @GwtIncompatible
    public static boolean awaitTerminationUninterruptibly(final ExecutorService executor, final long timeout, final TimeUnit unit) {
        boolean interrupted = false;
        try {
            long remainingNanos = unit.toNanos(timeout);
            final long end = System.nanoTime() + remainingNanos;
            try {
                return executor.awaitTermination(remainingNanos, TimeUnit.NANOSECONDS);
            }
            catch (final InterruptedException e) {
                interrupted = true;
                remainingNanos = end - System.nanoTime();
            }
        }
        finally {
            if (interrupted) {
                Thread.currentThread().interrupt();
            }
        }
    }
    
    private Uninterruptibles() {
    }
}

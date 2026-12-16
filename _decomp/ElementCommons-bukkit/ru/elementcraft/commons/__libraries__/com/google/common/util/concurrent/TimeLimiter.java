// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.common.util.concurrent;

import ru.elementcraft.commons.__libraries__.com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.Callable;
import java.time.Duration;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.com.google.common.annotations.GwtIncompatible;
import ru.elementcraft.commons.__libraries__.com.google.common.annotations.J2ktIncompatible;
import ru.elementcraft.commons.__libraries__.com.google.errorprone.annotations.DoNotMock;

@DoNotMock("Use FakeTimeLimiter")
@ElementTypesAreNonnullByDefault
@J2ktIncompatible
@GwtIncompatible
public interface TimeLimiter
{
     <T> T newProxy(final T target, final Class<T> interfaceType, final long timeoutDuration, final TimeUnit timeoutUnit);
    
    default <T> T newProxy(final T target, final Class<T> interfaceType, final Duration timeout) {
        return this.newProxy(target, interfaceType, Internal.toNanosSaturated(timeout), TimeUnit.NANOSECONDS);
    }
    
    @ParametricNullness
    @CanIgnoreReturnValue
     <T> T callWithTimeout(final Callable<T> callable, final long timeoutDuration, final TimeUnit timeoutUnit) throws TimeoutException, InterruptedException, ExecutionException;
    
    @ParametricNullness
    @CanIgnoreReturnValue
    default <T> T callWithTimeout(final Callable<T> callable, final Duration timeout) throws TimeoutException, InterruptedException, ExecutionException {
        return this.callWithTimeout(callable, Internal.toNanosSaturated(timeout), TimeUnit.NANOSECONDS);
    }
    
    @ParametricNullness
    @CanIgnoreReturnValue
     <T> T callUninterruptiblyWithTimeout(final Callable<T> callable, final long timeoutDuration, final TimeUnit timeoutUnit) throws TimeoutException, ExecutionException;
    
    @ParametricNullness
    @CanIgnoreReturnValue
    default <T> T callUninterruptiblyWithTimeout(final Callable<T> callable, final Duration timeout) throws TimeoutException, ExecutionException {
        return this.callUninterruptiblyWithTimeout(callable, Internal.toNanosSaturated(timeout), TimeUnit.NANOSECONDS);
    }
    
    void runWithTimeout(final Runnable runnable, final long timeoutDuration, final TimeUnit timeoutUnit) throws TimeoutException, InterruptedException;
    
    default void runWithTimeout(final Runnable runnable, final Duration timeout) throws TimeoutException, InterruptedException {
        this.runWithTimeout(runnable, Internal.toNanosSaturated(timeout), TimeUnit.NANOSECONDS);
    }
    
    void runUninterruptiblyWithTimeout(final Runnable runnable, final long timeoutDuration, final TimeUnit timeoutUnit) throws TimeoutException;
    
    default void runUninterruptiblyWithTimeout(final Runnable runnable, final Duration timeout) throws TimeoutException {
        this.runUninterruptiblyWithTimeout(runnable, Internal.toNanosSaturated(timeout), TimeUnit.NANOSECONDS);
    }
}

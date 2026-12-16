// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.common.util.concurrent;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Callable;
import ru.elementcraft.commons.__libraries__.com.google.errorprone.annotations.CanIgnoreReturnValue;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Preconditions;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.com.google.common.annotations.GwtIncompatible;
import ru.elementcraft.commons.__libraries__.com.google.common.annotations.J2ktIncompatible;

@ElementTypesAreNonnullByDefault
@J2ktIncompatible
@GwtIncompatible
public final class FakeTimeLimiter implements TimeLimiter
{
    @CanIgnoreReturnValue
    @Override
    public <T> T newProxy(final T target, final Class<T> interfaceType, final long timeoutDuration, final TimeUnit timeoutUnit) {
        Preconditions.checkNotNull(target);
        Preconditions.checkNotNull(interfaceType);
        Preconditions.checkNotNull(timeoutUnit);
        return target;
    }
    
    @ParametricNullness
    @CanIgnoreReturnValue
    @Override
    public <T> T callWithTimeout(final Callable<T> callable, final long timeoutDuration, final TimeUnit timeoutUnit) throws ExecutionException {
        Preconditions.checkNotNull(callable);
        Preconditions.checkNotNull(timeoutUnit);
        try {
            return callable.call();
        }
        catch (final RuntimeException e) {
            throw new UncheckedExecutionException(e);
        }
        catch (final Exception e2) {
            Platform.restoreInterruptIfIsInterruptedException(e2);
            throw new ExecutionException(e2);
        }
        catch (final Error e3) {
            throw new ExecutionError(e3);
        }
    }
    
    @ParametricNullness
    @CanIgnoreReturnValue
    @Override
    public <T> T callUninterruptiblyWithTimeout(final Callable<T> callable, final long timeoutDuration, final TimeUnit timeoutUnit) throws ExecutionException {
        return (T)this.callWithTimeout((Callable<Object>)callable, timeoutDuration, timeoutUnit);
    }
    
    @Override
    public void runWithTimeout(final Runnable runnable, final long timeoutDuration, final TimeUnit timeoutUnit) {
        Preconditions.checkNotNull(runnable);
        Preconditions.checkNotNull(timeoutUnit);
        try {
            runnable.run();
        }
        catch (final RuntimeException e) {
            throw new UncheckedExecutionException(e);
        }
        catch (final Error e2) {
            throw new ExecutionError(e2);
        }
    }
    
    @Override
    public void runUninterruptiblyWithTimeout(final Runnable runnable, final long timeoutDuration, final TimeUnit timeoutUnit) {
        this.runWithTimeout(runnable, timeoutDuration, timeoutUnit);
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.guava.util.concurrent;

import java.util.concurrent.TimeoutException;
import java.util.concurrent.Future;
import com.sekwah.advancedportals.shadowed.guava.base.Preconditions;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.ScheduledFuture;
import com.sekwah.advancedportals.shadowed.errorprone.annotations.concurrent.LazyInit;
import com.sekwah.advancedportals.shadowed.javax.annotation.CheckForNull;
import com.sekwah.advancedportals.shadowed.guava.annotations.GwtIncompatible;
import com.sekwah.advancedportals.shadowed.guava.annotations.J2ktIncompatible;

@ElementTypesAreNonnullByDefault
@J2ktIncompatible
@GwtIncompatible
final class TimeoutFuture<V> extends TrustedFuture<V>
{
    @CheckForNull
    @LazyInit
    private ListenableFuture<V> delegateRef;
    @CheckForNull
    @LazyInit
    private ScheduledFuture<?> timer;
    
    static <V> ListenableFuture<V> create(final ListenableFuture<V> delegate, final long time, final TimeUnit unit, final ScheduledExecutorService scheduledExecutor) {
        final TimeoutFuture<V> result = new TimeoutFuture<V>(delegate);
        final Fire<V> fire = new Fire<V>(result);
        result.timer = scheduledExecutor.schedule(fire, time, unit);
        delegate.addListener(fire, MoreExecutors.directExecutor());
        return result;
    }
    
    private TimeoutFuture(final ListenableFuture<V> delegate) {
        this.delegateRef = Preconditions.checkNotNull(delegate);
    }
    
    @CheckForNull
    @Override
    protected String pendingToString() {
        final ListenableFuture<? extends V> localInputFuture = (ListenableFuture<? extends V>)this.delegateRef;
        final ScheduledFuture<?> localTimer = this.timer;
        if (localInputFuture != null) {
            String message = "inputFuture=[" + localInputFuture + "]";
            if (localTimer != null) {
                final long delay = localTimer.getDelay(TimeUnit.MILLISECONDS);
                if (delay > 0L) {
                    message = message + ", remaining delay=[" + delay + " ms]";
                }
            }
            return message;
        }
        return null;
    }
    
    @Override
    protected void afterDone() {
        this.maybePropagateCancellationTo(this.delegateRef);
        final Future<?> localTimer = this.timer;
        if (localTimer != null) {
            localTimer.cancel(false);
        }
        this.delegateRef = null;
        this.timer = null;
    }
    
    private static final class Fire<V> implements Runnable
    {
        @CheckForNull
        @LazyInit
        TimeoutFuture<V> timeoutFutureRef;
        
        Fire(final TimeoutFuture<V> timeoutFuture) {
            this.timeoutFutureRef = timeoutFuture;
        }
        
        @Override
        public void run() {
            final TimeoutFuture<V> timeoutFuture = this.timeoutFutureRef;
            if (timeoutFuture == null) {
                return;
            }
            final ListenableFuture<V> delegate = (ListenableFuture<V>)((TimeoutFuture<Object>)timeoutFuture).delegateRef;
            if (delegate == null) {
                return;
            }
            this.timeoutFutureRef = null;
            if (delegate.isDone()) {
                timeoutFuture.setFuture((ListenableFuture<?>)delegate);
            }
            else {
                try {
                    final ScheduledFuture<?> timer = ((TimeoutFuture<Object>)timeoutFuture).timer;
                    ((TimeoutFuture<Object>)timeoutFuture).timer = null;
                    String message = "Timed out";
                    try {
                        if (timer != null) {
                            final long overDelayMs = Math.abs(timer.getDelay(TimeUnit.MILLISECONDS));
                            if (overDelayMs > 10L) {
                                message = message + " (timeout delayed by " + overDelayMs + " ms after scheduled time)";
                            }
                        }
                        message = message + ": " + delegate;
                    }
                    finally {
                        timeoutFuture.setException(new TimeoutFutureException(message));
                    }
                }
                finally {
                    delegate.cancel(true);
                }
            }
        }
    }
    
    private static final class TimeoutFutureException extends TimeoutException
    {
        private TimeoutFutureException(final String message) {
            super(message);
        }
        
        @Override
        public synchronized Throwable fillInStackTrace() {
            this.setStackTrace(new StackTraceElement[0]);
            return this;
        }
    }
}

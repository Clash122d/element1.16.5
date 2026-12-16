// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.common.util.concurrent;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.Callable;
import java.time.Duration;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.com.google.common.annotations.GwtIncompatible;
import ru.elementcraft.commons.__libraries__.com.google.common.annotations.J2ktIncompatible;
import java.util.concurrent.ScheduledExecutorService;

@ElementTypesAreNonnullByDefault
@J2ktIncompatible
@GwtIncompatible
public interface ListeningScheduledExecutorService extends ScheduledExecutorService, ListeningExecutorService
{
    ListenableScheduledFuture<?> schedule(final Runnable command, final long delay, final TimeUnit unit);
    
    default ListenableScheduledFuture<?> schedule(final Runnable command, final Duration delay) {
        return this.schedule(command, Internal.toNanosSaturated(delay), TimeUnit.NANOSECONDS);
    }
    
     <V> ListenableScheduledFuture<V> schedule(final Callable<V> callable, final long delay, final TimeUnit unit);
    
    default <V> ListenableScheduledFuture<V> schedule(final Callable<V> callable, final Duration delay) {
        return this.schedule(callable, Internal.toNanosSaturated(delay), TimeUnit.NANOSECONDS);
    }
    
    ListenableScheduledFuture<?> scheduleAtFixedRate(final Runnable command, final long initialDelay, final long period, final TimeUnit unit);
    
    default ListenableScheduledFuture<?> scheduleAtFixedRate(final Runnable command, final Duration initialDelay, final Duration period) {
        return this.scheduleAtFixedRate(command, Internal.toNanosSaturated(initialDelay), Internal.toNanosSaturated(period), TimeUnit.NANOSECONDS);
    }
    
    ListenableScheduledFuture<?> scheduleWithFixedDelay(final Runnable command, final long initialDelay, final long delay, final TimeUnit unit);
    
    default ListenableScheduledFuture<?> scheduleWithFixedDelay(final Runnable command, final Duration initialDelay, final Duration delay) {
        return this.scheduleWithFixedDelay(command, Internal.toNanosSaturated(initialDelay), Internal.toNanosSaturated(delay), TimeUnit.NANOSECONDS);
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.concurrent.Callable;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

public interface RScheduledExecutorServiceAsync extends RExecutorServiceAsync
{
    RScheduledFuture<?> scheduleAsync(final Runnable p0, final long p1, final TimeUnit p2);
    
    RScheduledFuture<?> scheduleAsync(final String p0, final Runnable p1, final Duration p2);
    
    RScheduledFuture<?> scheduleAsync(final Runnable p0, final long p1, final TimeUnit p2, final long p3, final TimeUnit p4);
    
    RScheduledFuture<?> scheduleAsync(final String p0, final Runnable p1, final Duration p2, final Duration p3);
    
     <V> RScheduledFuture<V> scheduleAsync(final Callable<V> p0, final long p1, final TimeUnit p2);
    
     <V> RScheduledFuture<V> scheduleAsync(final String p0, final Callable<V> p1, final Duration p2);
    
     <V> RScheduledFuture<V> scheduleAsync(final Callable<V> p0, final long p1, final TimeUnit p2, final long p3, final TimeUnit p4);
    
     <V> RScheduledFuture<V> scheduleAsync(final String p0, final Callable<V> p1, final Duration p2, final Duration p3);
    
    RScheduledFuture<?> scheduleAtFixedRateAsync(final Runnable p0, final long p1, final long p2, final TimeUnit p3);
    
    RScheduledFuture<?> scheduleAtFixedRateAsync(final String p0, final Runnable p1, final Duration p2, final Duration p3);
    
    RScheduledFuture<?> scheduleWithFixedDelayAsync(final Runnable p0, final long p1, final long p2, final TimeUnit p3);
    
    RScheduledFuture<?> scheduleWithFixedDelayAsync(final String p0, final Runnable p1, final Duration p2, final Duration p3);
    
    RScheduledFuture<?> scheduleAsync(final Runnable p0, final CronSchedule p1);
    
    RScheduledFuture<?> scheduleAsync(final String p0, final Runnable p1, final CronSchedule p2);
}

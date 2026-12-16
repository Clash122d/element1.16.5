// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.Callable;
import java.time.Duration;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.ScheduledExecutorService;

public interface RScheduledExecutorService extends RExecutorService, ScheduledExecutorService, RScheduledExecutorServiceAsync
{
    RScheduledFuture<?> schedule(final Runnable p0, final long p1, final TimeUnit p2);
    
    RScheduledFuture<?> schedule(final String p0, final Runnable p1, final Duration p2);
    
    RScheduledFuture<?> schedule(final Runnable p0, final long p1, final TimeUnit p2, final long p3, final TimeUnit p4);
    
    RScheduledFuture<?> schedule(final String p0, final Runnable p1, final Duration p2, final Duration p3);
    
     <V> RScheduledFuture<V> schedule(final Callable<V> p0, final long p1, final TimeUnit p2);
    
     <V> RScheduledFuture<V> schedule(final String p0, final Callable<V> p1, final Duration p2);
    
     <V> RScheduledFuture<V> schedule(final Callable<V> p0, final long p1, final TimeUnit p2, final long p3, final TimeUnit p4);
    
     <V> RScheduledFuture<V> schedule(final String p0, final Callable<V> p1, final Duration p2, final Duration p3);
    
    RScheduledFuture<?> scheduleAtFixedRate(final Runnable p0, final long p1, final long p2, final TimeUnit p3);
    
    RScheduledFuture<?> scheduleAtFixedRate(final String p0, final Runnable p1, final Duration p2, final Duration p3);
    
    RScheduledFuture<?> scheduleWithFixedDelay(final Runnable p0, final long p1, final long p2, final TimeUnit p3);
    
    RScheduledFuture<?> scheduleWithFixedDelay(final String p0, final Runnable p1, final Duration p2, final Duration p3);
    
    RScheduledFuture<?> schedule(final Runnable p0, final CronSchedule p1);
    
    RScheduledFuture<?> schedule(final String p0, final Runnable p1, final CronSchedule p2);
}

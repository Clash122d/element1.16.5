// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.time.Duration;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.Callable;
import java.util.Set;

public interface RExecutorServiceAsync
{
    RFuture<Boolean> hasTaskAsync(final String p0);
    
    RFuture<Integer> getTaskCountAsync();
    
    RFuture<Set<String>> getTaskIdsAsync();
    
    RFuture<Boolean> cancelTaskAsync(final String p0);
    
    RFuture<Boolean> deleteAsync();
    
     <T> RExecutorFuture<T> submitAsync(final Callable<T> p0);
    
     <T> RExecutorFuture<T> submitAsync(final String p0, final Callable<T> p1);
    
     <T> RExecutorFuture<T> submitAsync(final Callable<T> p0, final long p1, final TimeUnit p2);
    
     <T> RExecutorFuture<T> submitAsync(final String p0, final Callable<T> p1, final Duration p2);
    
    RExecutorBatchFuture submitAsync(final Callable<?>... p0);
    
    RExecutorFuture<?> submitAsync(final Runnable p0);
    
    RExecutorFuture<?> submitAsync(final String p0, final Runnable p1);
    
    RExecutorFuture<?> submitAsync(final Runnable p0, final long p1, final TimeUnit p2);
    
    RExecutorFuture<?> submitAsync(final String p0, final Runnable p1, final Duration p2);
    
    RExecutorBatchFuture submitAsync(final Runnable... p0);
}

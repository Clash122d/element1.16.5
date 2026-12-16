// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

public interface RAtomicLongAsync extends RExpirableAsync
{
    RFuture<Boolean> compareAndSetAsync(final long p0, final long p1);
    
    RFuture<Long> addAndGetAsync(final long p0);
    
    RFuture<Long> decrementAndGetAsync();
    
    RFuture<Long> getAsync();
    
    RFuture<Long> getAndDeleteAsync();
    
    RFuture<Long> getAndAddAsync(final long p0);
    
    RFuture<Long> getAndSetAsync(final long p0);
    
    RFuture<Long> incrementAndGetAsync();
    
    RFuture<Long> getAndIncrementAsync();
    
    RFuture<Long> getAndDecrementAsync();
    
    RFuture<Void> setAsync(final long p0);
    
    RFuture<Boolean> setIfLessAsync(final long p0, final long p1);
    
    RFuture<Boolean> setIfGreaterAsync(final long p0, final long p1);
    
    RFuture<Integer> addListenerAsync(final ObjectListener p0);
}

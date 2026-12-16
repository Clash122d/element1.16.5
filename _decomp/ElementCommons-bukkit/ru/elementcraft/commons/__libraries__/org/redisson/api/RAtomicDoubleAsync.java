// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

public interface RAtomicDoubleAsync extends RExpirableAsync
{
    RFuture<Boolean> compareAndSetAsync(final double p0, final double p1);
    
    RFuture<Double> addAndGetAsync(final double p0);
    
    RFuture<Double> decrementAndGetAsync();
    
    RFuture<Double> getAsync();
    
    RFuture<Double> getAndDeleteAsync();
    
    RFuture<Double> getAndAddAsync(final double p0);
    
    RFuture<Double> getAndSetAsync(final double p0);
    
    RFuture<Double> incrementAndGetAsync();
    
    RFuture<Double> getAndIncrementAsync();
    
    RFuture<Double> getAndDecrementAsync();
    
    RFuture<Void> setAsync(final double p0);
    
    RFuture<Boolean> setIfLessAsync(final double p0, final double p1);
    
    RFuture<Boolean> setIfGreaterAsync(final double p0, final double p1);
    
    RFuture<Integer> addListenerAsync(final ObjectListener p0);
}

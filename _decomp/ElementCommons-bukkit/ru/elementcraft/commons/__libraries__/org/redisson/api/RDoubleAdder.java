// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.concurrent.TimeUnit;

public interface RDoubleAdder extends RExpirable, RDestroyable
{
    void add(final double p0);
    
    void increment();
    
    void decrement();
    
    double sum();
    
    void reset();
    
    RFuture<Double> sumAsync();
    
    RFuture<Double> sumAsync(final long p0, final TimeUnit p1);
    
    RFuture<Void> resetAsync();
    
    RFuture<Void> resetAsync(final long p0, final TimeUnit p1);
}

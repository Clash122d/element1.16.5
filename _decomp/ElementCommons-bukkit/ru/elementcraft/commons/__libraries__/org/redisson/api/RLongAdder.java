// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.concurrent.TimeUnit;

public interface RLongAdder extends RExpirable, RDestroyable
{
    void add(final long p0);
    
    void increment();
    
    void decrement();
    
    long sum();
    
    void reset();
    
    RFuture<Long> sumAsync();
    
    RFuture<Long> sumAsync(final long p0, final TimeUnit p1);
    
    RFuture<Void> resetAsync();
    
    RFuture<Void> resetAsync(final long p0, final TimeUnit p1);
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.concurrent.TimeUnit;

public interface RCountDownLatchAsync extends RObjectAsync
{
    RFuture<Void> awaitAsync();
    
    RFuture<Boolean> awaitAsync(final long p0, final TimeUnit p1);
    
    RFuture<Void> countDownAsync();
    
    RFuture<Long> getCountAsync();
    
    RFuture<Boolean> trySetCountAsync(final long p0);
}

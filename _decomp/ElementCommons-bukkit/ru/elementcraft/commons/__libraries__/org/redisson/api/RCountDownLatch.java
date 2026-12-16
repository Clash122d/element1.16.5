// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.concurrent.TimeUnit;

public interface RCountDownLatch extends RObject, RCountDownLatchAsync
{
    void await() throws InterruptedException;
    
    boolean await(final long p0, final TimeUnit p1) throws InterruptedException;
    
    void countDown();
    
    long getCount();
    
    boolean trySetCount(final long p0);
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.concurrent.TimeUnit;

public interface RFencedLock extends RLock, RFencedLockAsync
{
    Long getToken();
    
    Long lockAndGetToken();
    
    Long lockAndGetToken(final long p0, final TimeUnit p1);
    
    Long tryLockAndGetToken();
    
    Long tryLockAndGetToken(final long p0, final TimeUnit p1);
    
    Long tryLockAndGetToken(final long p0, final long p1, final TimeUnit p2);
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.time.Duration;
import java.time.Instant;
import java.util.Date;
import java.util.concurrent.TimeUnit;

public interface RExpirable extends RObject, RExpirableAsync
{
    @Deprecated
    boolean expire(final long p0, final TimeUnit p1);
    
    @Deprecated
    boolean expireAt(final long p0);
    
    @Deprecated
    boolean expireAt(final Date p0);
    
    boolean expire(final Instant p0);
    
    boolean expireIfSet(final Instant p0);
    
    boolean expireIfNotSet(final Instant p0);
    
    boolean expireIfGreater(final Instant p0);
    
    boolean expireIfLess(final Instant p0);
    
    boolean expire(final Duration p0);
    
    boolean expireIfSet(final Duration p0);
    
    boolean expireIfNotSet(final Duration p0);
    
    boolean expireIfGreater(final Duration p0);
    
    boolean expireIfLess(final Duration p0);
    
    boolean clearExpire();
    
    long remainTimeToLive();
    
    long getExpireTime();
}

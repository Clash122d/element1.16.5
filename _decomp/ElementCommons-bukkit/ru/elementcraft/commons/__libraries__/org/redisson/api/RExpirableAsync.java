// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.time.Duration;
import java.time.Instant;
import java.util.Date;
import java.util.concurrent.TimeUnit;

public interface RExpirableAsync extends RObjectAsync
{
    @Deprecated
    RFuture<Boolean> expireAsync(final long p0, final TimeUnit p1);
    
    @Deprecated
    RFuture<Boolean> expireAtAsync(final Date p0);
    
    @Deprecated
    RFuture<Boolean> expireAtAsync(final long p0);
    
    RFuture<Boolean> expireAsync(final Instant p0);
    
    RFuture<Boolean> expireIfSetAsync(final Instant p0);
    
    RFuture<Boolean> expireIfNotSetAsync(final Instant p0);
    
    RFuture<Boolean> expireIfGreaterAsync(final Instant p0);
    
    RFuture<Boolean> expireIfLessAsync(final Instant p0);
    
    RFuture<Boolean> expireAsync(final Duration p0);
    
    RFuture<Boolean> expireIfSetAsync(final Duration p0);
    
    RFuture<Boolean> expireIfNotSetAsync(final Duration p0);
    
    RFuture<Boolean> expireIfGreaterAsync(final Duration p0);
    
    RFuture<Boolean> expireIfLessAsync(final Duration p0);
    
    RFuture<Boolean> clearExpireAsync();
    
    RFuture<Long> remainTimeToLiveAsync();
    
    RFuture<Long> getExpireTimeAsync();
}

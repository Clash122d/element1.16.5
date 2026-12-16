// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.time.Duration;
import java.time.Instant;
import java.util.Date;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;
import java.util.concurrent.TimeUnit;

public interface RExpirableRx extends RObjectRx
{
    @Deprecated
    Single<Boolean> expire(final long p0, final TimeUnit p1);
    
    @Deprecated
    Single<Boolean> expireAt(final Date p0);
    
    @Deprecated
    Single<Boolean> expireAt(final long p0);
    
    Single<Boolean> expire(final Instant p0);
    
    Single<Boolean> expireIfSet(final Instant p0);
    
    Single<Boolean> expireIfNotSet(final Instant p0);
    
    Single<Boolean> expireIfGreater(final Instant p0);
    
    Single<Boolean> expireIfLess(final Instant p0);
    
    Single<Boolean> expire(final Duration p0);
    
    Single<Boolean> expireIfSet(final Duration p0);
    
    Single<Boolean> expireIfNotSet(final Duration p0);
    
    Single<Boolean> expireIfGreater(final Duration p0);
    
    Single<Boolean> expireIfLess(final Duration p0);
    
    Single<Boolean> clearExpire();
    
    Single<Long> remainTimeToLive();
    
    Single<Long> getExpireTime();
}

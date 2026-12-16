// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.time.Duration;
import java.time.Instant;
import java.util.Date;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;
import java.util.concurrent.TimeUnit;

public interface RExpirableReactive extends RObjectReactive
{
    @Deprecated
    Mono<Boolean> expire(final long p0, final TimeUnit p1);
    
    @Deprecated
    Mono<Boolean> expireAt(final Date p0);
    
    @Deprecated
    Mono<Boolean> expireAt(final long p0);
    
    Mono<Boolean> expire(final Instant p0);
    
    Mono<Boolean> expireIfSet(final Instant p0);
    
    Mono<Boolean> expireIfNotSet(final Instant p0);
    
    Mono<Boolean> expireIfGreater(final Instant p0);
    
    Mono<Boolean> expireIfLess(final Instant p0);
    
    Mono<Boolean> expire(final Duration p0);
    
    Mono<Boolean> expireIfSet(final Duration p0);
    
    Mono<Boolean> expireIfNotSet(final Duration p0);
    
    Mono<Boolean> expireIfGreater(final Duration p0);
    
    Mono<Boolean> expireIfLess(final Duration p0);
    
    Mono<Boolean> clearExpire();
    
    Mono<Long> remainTimeToLive();
    
    Mono<Long> getExpireTime();
}

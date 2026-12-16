// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.time.Instant;
import java.util.concurrent.TimeUnit;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;

public interface RBucketReactive<V> extends RExpirableReactive
{
    Mono<Long> size();
    
    Mono<Boolean> setIfAbsent(final V p0);
    
    Mono<Boolean> setIfAbsent(final V p0, final Duration p1);
    
    @Deprecated
    Mono<Boolean> trySet(final V p0);
    
    @Deprecated
    Mono<Boolean> trySet(final V p0, final long p1, final TimeUnit p2);
    
    Mono<Boolean> setIfExists(final V p0);
    
    @Deprecated
    Mono<Boolean> setIfExists(final V p0, final long p1, final TimeUnit p2);
    
    Mono<Boolean> setIfExists(final V p0, final Duration p1);
    
    Mono<Boolean> compareAndSet(final V p0, final V p1);
    
    Mono<V> getAndSet(final V p0);
    
    @Deprecated
    Mono<V> getAndSet(final V p0, final long p1, final TimeUnit p2);
    
    Mono<V> getAndSet(final V p0, final Duration p1);
    
    Mono<V> getAndExpire(final Duration p0);
    
    Mono<V> getAndExpire(final Instant p0);
    
    Mono<V> getAndClearExpire();
    
    Mono<V> get();
    
    Mono<V> getAndDelete();
    
    Mono<Void> set(final V p0);
    
    @Deprecated
    Mono<Void> set(final V p0, final long p1, final TimeUnit p2);
    
    Mono<Void> set(final V p0, final Duration p1);
    
    Mono<Void> setAndKeepTTL(final V p0);
    
    Mono<Integer> addListener(final ObjectListener p0);
    
    Mono<V> findCommon(final String p0);
    
    Mono<Long> findCommonLength(final String p0);
}

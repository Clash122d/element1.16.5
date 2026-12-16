// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;
import java.time.Instant;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Maybe;
import java.util.concurrent.TimeUnit;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public interface RBucketRx<V> extends RExpirableRx
{
    Single<Long> size();
    
    Single<Boolean> setIfAbsent(final V p0);
    
    Single<Boolean> setIfAbsent(final V p0, final Duration p1);
    
    @Deprecated
    Single<Boolean> trySet(final V p0);
    
    @Deprecated
    Single<Boolean> trySet(final V p0, final long p1, final TimeUnit p2);
    
    Single<Boolean> setIfExists(final V p0);
    
    @Deprecated
    Single<Boolean> setIfExists(final V p0, final long p1, final TimeUnit p2);
    
    Single<Boolean> setIfExists(final V p0, final Duration p1);
    
    Single<Boolean> compareAndSet(final V p0, final V p1);
    
    Maybe<V> getAndSet(final V p0);
    
    @Deprecated
    Maybe<V> getAndSet(final V p0, final long p1, final TimeUnit p2);
    
    Maybe<V> getAndSet(final V p0, final Duration p1);
    
    Maybe<V> getAndExpire(final Duration p0);
    
    Maybe<V> getAndExpire(final Instant p0);
    
    Maybe<V> getAndClearExpire();
    
    Maybe<V> get();
    
    Maybe<V> getAndDelete();
    
    Completable set(final V p0);
    
    @Deprecated
    Completable set(final V p0, final long p1, final TimeUnit p2);
    
    Completable set(final V p0, final Duration p1);
    
    Completable setAndKeepTTL(final V p0);
    
    Single<Integer> addListener(final ObjectListener p0);
    
    Single<V> findCommon(final String p0);
    
    Single<Long> findCommonLength(final String p0);
}

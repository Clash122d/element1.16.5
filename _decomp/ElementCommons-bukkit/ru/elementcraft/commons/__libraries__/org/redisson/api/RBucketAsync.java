// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.time.Instant;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

public interface RBucketAsync<V> extends RExpirableAsync
{
    RFuture<Long> sizeAsync();
    
    RFuture<V> getAsync();
    
    RFuture<V> getAndDeleteAsync();
    
    @Deprecated
    RFuture<Boolean> trySetAsync(final V p0);
    
    @Deprecated
    RFuture<Boolean> trySetAsync(final V p0, final long p1, final TimeUnit p2);
    
    RFuture<Boolean> setIfAbsentAsync(final V p0);
    
    RFuture<Boolean> setIfAbsentAsync(final V p0, final Duration p1);
    
    RFuture<Boolean> setIfExistsAsync(final V p0);
    
    RFuture<Boolean> setIfExistsAsync(final V p0, final long p1, final TimeUnit p2);
    
    RFuture<Boolean> setIfExistsAsync(final V p0, final Duration p1);
    
    RFuture<Boolean> compareAndSetAsync(final V p0, final V p1);
    
    RFuture<V> getAndSetAsync(final V p0);
    
    RFuture<V> getAndSetAsync(final V p0, final long p1, final TimeUnit p2);
    
    RFuture<V> getAndSetAsync(final V p0, final Duration p1);
    
    RFuture<V> getAndExpireAsync(final Duration p0);
    
    RFuture<V> getAndExpireAsync(final Instant p0);
    
    RFuture<V> getAndClearExpireAsync();
    
    RFuture<Void> setAsync(final V p0);
    
    RFuture<Void> setAsync(final V p0, final long p1, final TimeUnit p2);
    
    RFuture<Void> setAsync(final V p0, final Duration p1);
    
    RFuture<Void> setAndKeepTTLAsync(final V p0);
    
    RFuture<Integer> addListenerAsync(final ObjectListener p0);
    
    RFuture<V> findCommonAsync(final String p0);
    
    RFuture<Long> findCommonLengthAsync(final String p0);
}

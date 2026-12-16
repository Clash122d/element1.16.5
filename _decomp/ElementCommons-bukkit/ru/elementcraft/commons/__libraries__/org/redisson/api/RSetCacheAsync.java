// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.Map;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

public interface RSetCacheAsync<V> extends RSetAsync<V>
{
    RFuture<Boolean> addAsync(final V p0, final long p1, final TimeUnit p2);
    
    RFuture<Integer> sizeAsync();
    
    @Deprecated
    RFuture<Boolean> tryAddAsync(final long p0, final TimeUnit p1, final V... p2);
    
    RFuture<Boolean> addIfAbsentAsync(final Duration p0, final V p1);
    
    RFuture<Boolean> addIfExistsAsync(final Duration p0, final V p1);
    
    RFuture<Boolean> addIfLessAsync(final Duration p0, final V p1);
    
    RFuture<Boolean> addIfGreaterAsync(final Duration p0, final V p1);
    
    RFuture<Integer> addAllAsync(final Map<V, Duration> p0);
    
    RFuture<Integer> addAllIfAbsentAsync(final Map<V, Duration> p0);
    
    RFuture<Boolean> addIfAbsentAsync(final Map<V, Duration> p0);
    
    RFuture<Integer> addAllIfExistAsync(final Map<V, Duration> p0);
    
    RFuture<Integer> addAllIfGreaterAsync(final Map<V, Duration> p0);
    
    RFuture<Integer> addAllIfLessAsync(final Map<V, Duration> p0);
    
    RFuture<Integer> addListenerAsync(final ObjectListener p0);
}

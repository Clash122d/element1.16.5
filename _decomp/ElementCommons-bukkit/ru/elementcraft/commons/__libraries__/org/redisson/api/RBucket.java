// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.time.Instant;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

public interface RBucket<V> extends RExpirable, RBucketAsync<V>
{
    long size();
    
    V get();
    
    V getAndDelete();
    
    @Deprecated
    boolean trySet(final V p0);
    
    @Deprecated
    boolean trySet(final V p0, final long p1, final TimeUnit p2);
    
    boolean setIfAbsent(final V p0);
    
    boolean setIfAbsent(final V p0, final Duration p1);
    
    boolean setIfExists(final V p0);
    
    @Deprecated
    boolean setIfExists(final V p0, final long p1, final TimeUnit p2);
    
    boolean setIfExists(final V p0, final Duration p1);
    
    boolean compareAndSet(final V p0, final V p1);
    
    V getAndSet(final V p0);
    
    @Deprecated
    V getAndSet(final V p0, final long p1, final TimeUnit p2);
    
    V getAndSet(final V p0, final Duration p1);
    
    V getAndExpire(final Duration p0);
    
    V getAndExpire(final Instant p0);
    
    V getAndClearExpire();
    
    void set(final V p0);
    
    @Deprecated
    void set(final V p0, final long p1, final TimeUnit p2);
    
    void set(final V p0, final Duration p1);
    
    void setAndKeepTTL(final V p0);
    
    int addListener(final ObjectListener p0);
    
    V findCommon(final String p0);
    
    long findCommonLength(final String p0);
}

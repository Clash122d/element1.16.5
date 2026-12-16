// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.Map;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

public interface RSetCache<V> extends RSet<V>, RExpirable, RSetCacheAsync<V>, RDestroyable
{
    boolean add(final V p0, final long p1, final TimeUnit p2);
    
    int size();
    
    @Deprecated
    boolean tryAdd(final long p0, final TimeUnit p1, final V... p2);
    
    boolean addIfAbsent(final Duration p0, final V p1);
    
    boolean addIfExists(final Duration p0, final V p1);
    
    boolean addIfLess(final Duration p0, final V p1);
    
    boolean addIfGreater(final Duration p0, final V p1);
    
    int addAll(final Map<V, Duration> p0);
    
    int addAllIfAbsent(final Map<V, Duration> p0);
    
    boolean addIfAbsent(final Map<V, Duration> p0);
    
    int addAllIfExist(final Map<V, Duration> p0);
    
    int addAllIfGreater(final Map<V, Duration> p0);
    
    int addAllIfLess(final Map<V, Duration> p0);
    
    int addListener(final ObjectListener p0);
}

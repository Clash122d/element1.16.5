// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.org.redisson.api.map.event.MapEntryListener;
import java.util.Set;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import java.time.Duration;

public interface RMapCache<K, V> extends RMap<K, V>, RMapCacheAsync<K, V>
{
    void setMaxSize(final int p0);
    
    void setMaxSize(final int p0, final EvictionMode p1);
    
    boolean trySetMaxSize(final int p0);
    
    boolean trySetMaxSize(final int p0, final EvictionMode p1);
    
    V computeIfAbsent(final K p0, final Duration p1, final Function<? super K, ? extends V> p2);
    
    V putIfAbsent(final K p0, final V p1, final long p2, final TimeUnit p3);
    
    V putIfAbsent(final K p0, final V p1, final long p2, final TimeUnit p3, final long p4, final TimeUnit p5);
    
    V put(final K p0, final V p1, final long p2, final TimeUnit p3);
    
    V put(final K p0, final V p1, final long p2, final TimeUnit p3, final long p4, final TimeUnit p5);
    
    boolean fastPut(final K p0, final V p1, final long p2, final TimeUnit p3);
    
    boolean fastPut(final K p0, final V p1, final long p2, final TimeUnit p3, final long p4, final TimeUnit p5);
    
    boolean fastPutIfAbsent(final K p0, final V p1, final long p2, final TimeUnit p3);
    
    boolean fastPutIfAbsent(final K p0, final V p1, final long p2, final TimeUnit p3, final long p4, final TimeUnit p5);
    
    void putAll(final Map<? extends K, ? extends V> p0, final long p1, final TimeUnit p2);
    
    @Deprecated
    boolean updateEntryExpiration(final K p0, final long p1, final TimeUnit p2, final long p3, final TimeUnit p4);
    
    boolean expireEntry(final K p0, final Duration p1, final Duration p2);
    
    int expireEntries(final Set<K> p0, final Duration p1, final Duration p2);
    
    boolean expireEntryIfNotSet(final K p0, final Duration p1, final Duration p2);
    
    int expireEntriesIfNotSet(final Set<K> p0, final Duration p1, final Duration p2);
    
    V getWithTTLOnly(final K p0);
    
    Map<K, V> getAllWithTTLOnly(final Set<K> p0);
    
    int size();
    
    int addListener(final MapEntryListener p0);
    
    void removeListener(final int p0);
    
    long remainTimeToLive(final K p0);
}

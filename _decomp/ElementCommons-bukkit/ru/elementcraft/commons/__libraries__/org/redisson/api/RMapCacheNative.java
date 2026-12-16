// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.Map;
import java.util.Set;
import java.time.Duration;

public interface RMapCacheNative<K, V> extends RMap<K, V>, RMapCacheNativeAsync<K, V>
{
    V put(final K p0, final V p1, final Duration p2);
    
    boolean fastPut(final K p0, final V p1, final Duration p2);
    
    V putIfAbsent(final K p0, final V p1, final Duration p2);
    
    boolean fastPutIfAbsent(final K p0, final V p1, final Duration p2);
    
    long remainTimeToLive(final K p0);
    
    Map<K, Long> remainTimeToLive(final Set<K> p0);
    
    void putAll(final Map<? extends K, ? extends V> p0, final Duration p1);
    
    Boolean clearExpire(final K p0);
    
    Map<K, Boolean> clearExpire(final Set<K> p0);
    
    boolean expireEntry(final K p0, final Duration p1);
    
    boolean expireEntryIfNotSet(final K p0, final Duration p1);
    
    boolean expireEntryIfGreater(final K p0, final Duration p1);
    
    boolean expireEntryIfLess(final K p0, final Duration p1);
    
    int expireEntries(final Set<K> p0, final Duration p1);
    
    int expireEntriesIfGreater(final Set<K> p0, final Duration p1);
    
    int expireEntriesIfLess(final Set<K> p0, final Duration p1);
    
    int expireEntriesIfNotSet(final Set<K> p0, final Duration p1);
    
    int addListener(final ObjectListener p0);
}

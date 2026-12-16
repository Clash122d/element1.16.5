// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.Map;
import java.util.Collection;
import java.util.Set;

public interface RLocalCachedMap<K, V> extends RMap<K, V>
{
    void preloadCache();
    
    void preloadCache(final int p0);
    
    RFuture<Void> clearLocalCacheAsync();
    
    void clearLocalCache();
    
    Set<K> cachedKeySet();
    
    Collection<V> cachedValues();
    
    Set<Map.Entry<K, V>> cachedEntrySet();
    
    Map<K, V> getCachedMap();
    
    int addListener(final ObjectListener p0);
}

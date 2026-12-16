// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.Map;
import java.util.Collection;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;

public interface RLocalCachedMapReactive<K, V> extends RMapReactive<K, V>
{
    Mono<Void> clearLocalCache();
    
    Set<K> cachedKeySet();
    
    Collection<V> cachedValues();
    
    Set<Map.Entry<K, V>> cachedEntrySet();
    
    Map<K, V> getCachedMap();
}

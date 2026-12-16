// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.Map;
import java.util.Collection;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;

public interface RLocalCachedMapRx<K, V> extends RMapRx<K, V>
{
    Completable clearLocalCache();
    
    Set<K> cachedKeySet();
    
    Collection<V> cachedValues();
    
    Set<Map.Entry<K, V>> cachedEntrySet();
    
    Map<K, V> getCachedMap();
}

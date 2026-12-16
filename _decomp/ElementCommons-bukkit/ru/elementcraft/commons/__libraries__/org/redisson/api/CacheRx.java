// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Maybe;

public interface CacheRx<K, V>
{
    Maybe<V> get(final K p0);
    
    Single<Map<K, V>> getAll(final Set<? extends K> p0);
    
    Single<Boolean> containsKey(final K p0);
    
    Completable put(final K p0, final V p1);
    
    Maybe<V> getAndPut(final K p0, final V p1);
    
    Completable putAll(final Map<? extends K, ? extends V> p0);
    
    Single<Boolean> putIfAbsent(final K p0, final V p1);
    
    Single<Boolean> remove(final K p0);
    
    Single<Boolean> remove(final K p0, final V p1);
    
    Maybe<V> getAndRemove(final K p0);
    
    Single<Boolean> replace(final K p0, final V p1, final V p2);
    
    Single<Boolean> replace(final K p0, final V p1);
    
    Maybe<V> getAndReplace(final K p0, final V p1);
    
    Completable removeAll(final Set<? extends K> p0);
    
    Completable clear();
}

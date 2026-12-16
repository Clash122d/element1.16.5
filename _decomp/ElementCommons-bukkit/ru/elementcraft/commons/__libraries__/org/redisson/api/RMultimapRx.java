// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.Set;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public interface RMultimapRx<K, V> extends RExpirableRx
{
    Single<Integer> size();
    
    Single<Boolean> containsKey(final Object p0);
    
    Single<Boolean> containsValue(final Object p0);
    
    Single<Boolean> containsEntry(final Object p0, final Object p1);
    
    Single<Boolean> put(final K p0, final V p1);
    
    Single<Boolean> remove(final Object p0, final Object p1);
    
    Single<Boolean> putAll(final K p0, final Iterable<? extends V> p1);
    
    Single<Integer> keySize();
    
    Single<Void> fastReplaceValues(final K p0, final Iterable<? extends V> p1);
    
    Single<Long> fastRemove(final K... p0);
    
    Single<Long> fastRemoveValue(final V... p0);
    
    Single<Set<K>> readAllKeySet();
}

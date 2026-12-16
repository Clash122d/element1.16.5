// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.Map;
import java.util.Set;
import java.util.Collection;

public interface RMultimap<K, V> extends RExpirable, RMultimapAsync<K, V>
{
    RCountDownLatch getCountDownLatch(final K p0);
    
    RPermitExpirableSemaphore getPermitExpirableSemaphore(final K p0);
    
    RSemaphore getSemaphore(final K p0);
    
    RLock getFairLock(final K p0);
    
    RReadWriteLock getReadWriteLock(final K p0);
    
    RLock getLock(final K p0);
    
    int size();
    
    boolean isEmpty();
    
    boolean containsKey(final Object p0);
    
    boolean containsValue(final Object p0);
    
    boolean containsEntry(final Object p0, final Object p1);
    
    boolean put(final K p0, final V p1);
    
    boolean remove(final Object p0, final Object p1);
    
    boolean putAll(final K p0, final Iterable<? extends V> p1);
    
    Collection<V> replaceValues(final K p0, final Iterable<? extends V> p1);
    
    void fastReplaceValues(final K p0, final Iterable<? extends V> p1);
    
    Collection<V> removeAll(final Object p0);
    
    void clear();
    
    Collection<V> get(final K p0);
    
    Collection<V> getAll(final K p0);
    
    Set<K> keySet();
    
    int keySize();
    
    Collection<V> values();
    
    Collection<Map.Entry<K, V>> entries();
    
    long fastRemove(final K... p0);
    
    long fastRemoveValue(final V... p0);
    
    Set<K> readAllKeySet();
}

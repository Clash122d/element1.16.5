// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.redisson.api.mapreduce.RMapReduce;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;

public interface RMap<K, V> extends ConcurrentMap<K, V>, RExpirable, RMapAsync<K, V>, RDestroyable
{
    void loadAll(final boolean p0, final int p1);
    
    void loadAll(final Set<? extends K> p0, final boolean p1, final int p2);
    
    V get(final Object p0);
    
    V put(final K p0, final V p1);
    
    V putIfAbsent(final K p0, final V p1);
    
    V putIfExists(final K p0, final V p1);
    
    Set<K> randomKeys(final int p0);
    
    Map<K, V> randomEntries(final int p0);
    
     <KOut, VOut> RMapReduce<K, V, KOut, VOut> mapReduce();
    
    RCountDownLatch getCountDownLatch(final K p0);
    
    RPermitExpirableSemaphore getPermitExpirableSemaphore(final K p0);
    
    RSemaphore getSemaphore(final K p0);
    
    RLock getFairLock(final K p0);
    
    RReadWriteLock getReadWriteLock(final K p0);
    
    RLock getLock(final K p0);
    
    int valueSize(final K p0);
    
    V addAndGet(final K p0, final Number p1);
    
    boolean containsKey(final Object p0);
    
    boolean containsValue(final Object p0);
    
    V remove(final Object p0);
    
    V replace(final K p0, final V p1);
    
    boolean replace(final K p0, final V p1, final V p2);
    
    boolean remove(final Object p0, final Object p1);
    
    void putAll(final Map<? extends K, ? extends V> p0);
    
    void putAll(final Map<? extends K, ? extends V> p0, final int p1);
    
    Map<K, V> getAll(final Set<K> p0);
    
    long fastRemove(final K... p0);
    
    boolean fastPut(final K p0, final V p1);
    
    boolean fastReplace(final K p0, final V p1);
    
    boolean fastPutIfAbsent(final K p0, final V p1);
    
    boolean fastPutIfExists(final K p0, final V p1);
    
    Set<K> readAllKeySet();
    
    Collection<V> readAllValues();
    
    Set<Map.Entry<K, V>> readAllEntrySet();
    
    Map<K, V> readAllMap();
    
    Set<K> keySet();
    
    Set<K> keySet(final int p0);
    
    Set<K> keySet(final String p0, final int p1);
    
    Set<K> keySet(final String p0);
    
    Collection<V> values();
    
    Collection<V> values(final String p0);
    
    Collection<V> values(final String p0, final int p1);
    
    Collection<V> values(final int p0);
    
    Set<Map.Entry<K, V>> entrySet();
    
    Set<Map.Entry<K, V>> entrySet(final String p0);
    
    Set<Map.Entry<K, V>> entrySet(final String p0, final int p1);
    
    Set<Map.Entry<K, V>> entrySet(final int p0);
    
    int addListener(final ObjectListener p0);
}

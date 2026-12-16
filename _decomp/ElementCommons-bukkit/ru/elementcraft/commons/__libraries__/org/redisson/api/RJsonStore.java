// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.time.Instant;
import java.time.Duration;
import java.util.Map;
import java.util.Set;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.codec.JsonCodec;

public interface RJsonStore<K, V> extends RExpirable, RJsonStoreAsync<K, V>
{
     <T> T get(final K p0, final JsonCodec p1, final String... p2);
    
    boolean setIfAbsent(final K p0, final String p1, final Object p2);
    
    boolean setIfExists(final K p0, final String p1, final Object p2);
    
    boolean compareAndSet(final K p0, final String p1, final Object p2, final Object p3);
    
     <T> T getAndSet(final K p0, final JsonCodec p1, final String p2, final Object p3);
    
    void set(final K p0, final String p1, final Object p2);
    
    Long stringSize(final K p0, final String p1);
    
    List<Long> stringSizeMulti(final K p0, final String p1);
    
    long stringAppend(final K p0, final String p1, final Object p2);
    
    List<Long> stringAppendMulti(final K p0, final String p1, final Object p2);
    
    long arrayAppend(final K p0, final String p1, final Object... p2);
    
    List<Long> arrayAppendMulti(final K p0, final String p1, final Object... p2);
    
    long arrayIndex(final K p0, final String p1, final Object p2);
    
    List<Long> arrayIndexMulti(final K p0, final String p1, final Object p2);
    
    long arrayIndex(final K p0, final String p1, final Object p2, final long p3, final long p4);
    
    List<Long> arrayIndexMulti(final K p0, final String p1, final Object p2, final long p3, final long p4);
    
    long arrayInsert(final K p0, final String p1, final long p2, final Object... p3);
    
    List<Long> arrayInsertMulti(final K p0, final String p1, final long p2, final Object... p3);
    
    long arraySize(final K p0, final String p1);
    
    List<Long> arraySizeMulti(final K p0, final String p1);
    
     <T> T arrayPollLast(final K p0, final JsonCodec p1, final String p2);
    
     <T> List<T> arrayPollLastMulti(final K p0, final JsonCodec p1, final String p2);
    
     <T> T arrayPollFirst(final K p0, final JsonCodec p1, final String p2);
    
     <T> List<T> arrayPollFirstMulti(final K p0, final JsonCodec p1, final String p2);
    
     <T> T arrayPop(final K p0, final JsonCodec p1, final String p2, final long p3);
    
     <T> List<T> arrayPopMulti(final K p0, final JsonCodec p1, final String p2, final long p3);
    
    long arrayTrim(final K p0, final String p1, final long p2, final long p3);
    
    List<Long> arrayTrimMulti(final K p0, final String p1, final long p2, final long p3);
    
    boolean clear(final K p0);
    
    long clear(final Set<K> p0);
    
    long clear(final String p0, final Set<K> p1);
    
     <T extends Number> T incrementAndGet(final K p0, final String p1, final T p2);
    
     <T extends Number> List<T> incrementAndGetMulti(final K p0, final String p1, final T p2);
    
    void merge(final K p0, final String p1, final Object p2);
    
    long countKeys(final K p0);
    
    long countKeys(final K p0, final String p1);
    
    List<Long> countKeysMulti(final K p0, final String p1);
    
    List<String> getKeys(final K p0);
    
    List<String> getKeys(final K p0, final String p1);
    
    List<List<String>> getKeysMulti(final K p0, final String p1);
    
    boolean toggle(final K p0, final String p1);
    
    List<Boolean> toggleMulti(final K p0, final String p1);
    
    JsonType getType(final K p0);
    
    JsonType getType(final K p0, final String p1);
    
    boolean delete(final K p0);
    
    long delete(final Set<K> p0);
    
    long delete(final String p0, final Set<K> p1);
    
    long sizeInMemory(final K p0);
    
    V get(final K p0);
    
    Map<K, V> get(final Set<K> p0);
    
    Map<K, V> get(final String p0, final Set<K> p1);
    
    V getAndDelete(final K p0);
    
    boolean setIfAbsent(final K p0, final V p1);
    
    boolean setIfAbsent(final K p0, final V p1, final Duration p2);
    
    boolean setIfExists(final K p0, final V p1);
    
    boolean setIfExists(final K p0, final V p1, final Duration p2);
    
    boolean compareAndSet(final K p0, final V p1, final V p2);
    
    V getAndSet(final K p0, final V p1);
    
    V getAndSet(final K p0, final V p1, final Duration p2);
    
    V getAndExpire(final K p0, final Duration p1);
    
    V getAndExpire(final K p0, final Instant p1);
    
    V getAndClearExpire(final K p0);
    
    void set(final K p0, final V p1);
    
    void set(final Map<K, V> p0);
    
    void set(final String p0, final Map<K, V> p1);
    
    void set(final K p0, final V p1, final Duration p2);
    
    void set(final Map<K, V> p0, final Duration p1);
    
    void setAndKeepTTL(final K p0, final V p1);
    
    int addListener(final ObjectListener p0);
    
    long remainTimeToLive(final K p0);
    
    Set<K> keySet();
    
    Set<K> keySet(final int p0);
    
    Set<K> keySet(final String p0, final int p1);
    
    Set<K> keySet(final String p0);
    
    boolean containsKey(final Object p0);
    
    Set<K> readAllKeySet();
    
    int size();
    
    RCountDownLatch getCountDownLatch(final K p0);
    
    RPermitExpirableSemaphore getPermitExpirableSemaphore(final K p0);
    
    RSemaphore getSemaphore(final K p0);
    
    RLock getFairLock(final K p0);
    
    RReadWriteLock getReadWriteLock(final K p0);
    
    RLock getLock(final K p0);
}

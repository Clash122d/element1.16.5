// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.codec.JsonCodec;

public interface RJsonBucket<V> extends RBucket<V>, RJsonBucketAsync<V>
{
     <T> T get(final JsonCodec p0, final String... p1);
    
    boolean setIfAbsent(final String p0, final Object p1);
    
    @Deprecated
    boolean trySet(final String p0, final Object p1);
    
    boolean setIfExists(final String p0, final Object p1);
    
    boolean compareAndSet(final String p0, final Object p1, final Object p2);
    
     <T> T getAndSet(final JsonCodec p0, final String p1, final Object p2);
    
    void set(final String p0, final Object p1);
    
    Long stringSize(final String p0);
    
    List<Long> stringSizeMulti(final String p0);
    
    long stringAppend(final String p0, final Object p1);
    
    List<Long> stringAppendMulti(final String p0, final Object p1);
    
    long arrayAppend(final String p0, final Object... p1);
    
    List<Long> arrayAppendMulti(final String p0, final Object... p1);
    
    long arrayIndex(final String p0, final Object p1);
    
    List<Long> arrayIndexMulti(final String p0, final Object p1);
    
    long arrayIndex(final String p0, final Object p1, final long p2, final long p3);
    
    List<Long> arrayIndexMulti(final String p0, final Object p1, final long p2, final long p3);
    
    long arrayInsert(final String p0, final long p1, final Object... p2);
    
    List<Long> arrayInsertMulti(final String p0, final long p1, final Object... p2);
    
    long arraySize(final String p0);
    
    List<Long> arraySizeMulti(final String p0);
    
     <T> T arrayPollLast(final JsonCodec p0, final String p1);
    
     <T> List<T> arrayPollLastMulti(final JsonCodec p0, final String p1);
    
     <T> T arrayPollFirst(final JsonCodec p0, final String p1);
    
     <T> List<T> arrayPollFirstMulti(final JsonCodec p0, final String p1);
    
     <T> T arrayPop(final JsonCodec p0, final String p1, final long p2);
    
     <T> List<T> arrayPopMulti(final JsonCodec p0, final String p1, final long p2);
    
    long arrayTrim(final String p0, final long p1, final long p2);
    
    List<Long> arrayTrimMulti(final String p0, final long p1, final long p2);
    
    long clear();
    
    long clear(final String p0);
    
     <T extends Number> T incrementAndGet(final String p0, final T p1);
    
     <T extends Number> List<T> incrementAndGetMulti(final String p0, final T p1);
    
    void merge(final String p0, final Object p1);
    
    long countKeys();
    
    long countKeys(final String p0);
    
    List<Long> countKeysMulti(final String p0);
    
    List<String> getKeys();
    
    List<String> getKeys(final String p0);
    
    List<List<String>> getKeysMulti(final String p0);
    
    boolean toggle(final String p0);
    
    List<Boolean> toggleMulti(final String p0);
    
    JsonType getType();
    
    JsonType getType(final String p0);
    
    long delete(final String p0);
}

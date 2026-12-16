// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.List;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;
import ru.elementcraft.commons.__libraries__.org.redisson.codec.JsonCodec;

public interface RJsonBucketReactive<V> extends RBucketReactive<V>
{
     <T> Mono<T> get(final JsonCodec p0, final String... p1);
    
    Mono<Boolean> setIfAbsent(final String p0, final Object p1);
    
    @Deprecated
    Mono<Boolean> trySet(final String p0, final Object p1);
    
    Mono<Boolean> setIfExists(final String p0, final Object p1);
    
    Mono<Boolean> compareAndSet(final String p0, final Object p1, final Object p2);
    
     <T> Mono<T> getAndSet(final JsonCodec p0, final String p1, final Object p2);
    
    Mono<Void> set(final String p0, final Object p1);
    
    Mono<Long> stringSize(final String p0);
    
    Mono<List<Long>> stringSizeMulti(final String p0);
    
    Mono<Long> stringAppend(final String p0, final Object p1);
    
    Mono<List<Long>> stringAppendMulti(final String p0, final Object p1);
    
    Mono<Long> arrayAppend(final String p0, final Object... p1);
    
    Mono<List<Long>> arrayAppendMulti(final String p0, final Object... p1);
    
    Mono<Long> arrayIndex(final String p0, final Object p1);
    
    Mono<List<Long>> arrayIndexMulti(final String p0, final Object p1);
    
    Mono<Long> arrayIndex(final String p0, final Object p1, final Long p2, final Long p3);
    
    Mono<List<Long>> arrayIndexMulti(final String p0, final Object p1, final Long p2, final Long p3);
    
    Mono<Long> arrayInsert(final String p0, final Long p1, final Object... p2);
    
    Mono<List<Long>> arrayInsertMulti(final String p0, final Long p1, final Object... p2);
    
    Mono<Long> arraySize(final String p0);
    
    Mono<List<Long>> arraySizeMulti(final String p0);
    
     <T> Mono<T> arrayPollLast(final JsonCodec p0, final String p1);
    
     <T> Mono<List<T>> arrayPollLastMulti(final JsonCodec p0, final String p1);
    
     <T> Mono<T> arrayPollFirst(final JsonCodec p0, final String p1);
    
     <T> Mono<List<T>> arrayPollFirstMulti(final JsonCodec p0, final String p1);
    
     <T> Mono<T> arrayPop(final JsonCodec p0, final String p1, final Long p2);
    
     <T> Mono<List<T>> arrayPopMulti(final JsonCodec p0, final String p1, final Long p2);
    
    Mono<Long> arrayTrim(final String p0, final Long p1, final Long p2);
    
    Mono<List<Long>> arrayTrimMulti(final String p0, final Long p1, final Long p2);
    
    Mono<Long> clear();
    
    Mono<Long> clear(final String p0);
    
     <T extends Number> Mono<T> incrementAndGet(final String p0, final T p1);
    
     <T extends Number> Mono<List<T>> incrementAndGetMulti(final String p0, final T p1);
    
    Mono<Void> merge(final String p0, final Object p1);
    
    Mono<Long> countKeys();
    
    Mono<Long> countKeys(final String p0);
    
    Mono<List<Long>> countKeysMulti(final String p0);
    
    Mono<List<String>> getKeys();
    
    Mono<List<String>> getKeys(final String p0);
    
    Mono<List<List<String>>> getKeysMulti(final String p0);
    
    Mono<Boolean> toggle(final String p0);
    
    Mono<List<Boolean>> toggleMulti(final String p0);
    
    Mono<JsonType> getType();
    
    Mono<JsonType> getType(final String p0);
    
    Mono<Long> delete(final String p0);
}

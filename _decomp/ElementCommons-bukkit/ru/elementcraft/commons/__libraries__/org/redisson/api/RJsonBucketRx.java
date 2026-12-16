// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.List;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Maybe;
import ru.elementcraft.commons.__libraries__.org.redisson.codec.JsonCodec;

public interface RJsonBucketRx<V> extends RBucketRx<V>
{
     <T> Maybe<T> get(final JsonCodec p0, final String... p1);
    
    Single<Boolean> setIfAbsent(final String p0, final Object p1);
    
    @Deprecated
    Single<Boolean> trySet(final String p0, final Object p1);
    
    Single<Boolean> setIfExists(final String p0, final Object p1);
    
    Single<Boolean> compareAndSet(final String p0, final Object p1, final Object p2);
    
     <T> Maybe<T> getAndSet(final JsonCodec p0, final String p1, final Object p2);
    
    Completable set(final String p0, final Object p1);
    
    Maybe<Long> stringSize(final String p0);
    
    Single<List<Long>> stringSizeMulti(final String p0);
    
    Single<Long> stringAppend(final String p0, final Object p1);
    
    Single<List<Long>> stringAppendMulti(final String p0, final Object p1);
    
    Single<Long> arrayAppend(final String p0, final Object... p1);
    
    Single<List<Long>> arrayAppendMulti(final String p0, final Object... p1);
    
    Single<Long> arrayIndex(final String p0, final Object p1);
    
    Single<List<Long>> arrayIndexMulti(final String p0, final Object p1);
    
    Single<Long> arrayIndex(final String p0, final Object p1, final Long p2, final Long p3);
    
    Single<List<Long>> arrayIndexMulti(final String p0, final Object p1, final Long p2, final Long p3);
    
    Single<Long> arrayInsert(final String p0, final Long p1, final Object... p2);
    
    Single<List<Long>> arrayInsertMulti(final String p0, final Long p1, final Object... p2);
    
    Single<Long> arraySize(final String p0);
    
    Single<List<Long>> arraySizeMulti(final String p0);
    
     <T> Maybe<T> arrayPollLast(final JsonCodec p0, final String p1);
    
     <T> Single<List<T>> arrayPollLastMulti(final JsonCodec p0, final String p1);
    
     <T> Maybe<T> arrayPollFirst(final JsonCodec p0, final String p1);
    
     <T> Single<List<T>> arrayPollFirstMulti(final JsonCodec p0, final String p1);
    
     <T> Maybe<T> arrayPop(final JsonCodec p0, final String p1, final Long p2);
    
     <T> Single<List<T>> arrayPopMulti(final JsonCodec p0, final String p1, final Long p2);
    
    Single<Long> arrayTrim(final String p0, final Long p1, final Long p2);
    
    Single<List<Long>> arrayTrimMulti(final String p0, final Long p1, final Long p2);
    
    Single<Long> clear();
    
    Single<Long> clear(final String p0);
    
     <T extends Number> Maybe<T> incrementAndGet(final String p0, final T p1);
    
     <T extends Number> Single<List<T>> incrementAndGetMulti(final String p0, final T p1);
    
    Completable merge(final String p0, final Object p1);
    
    Single<Long> countKeys();
    
    Single<Long> countKeys(final String p0);
    
    Single<List<Long>> countKeysMulti(final String p0);
    
    Single<List<String>> getKeys();
    
    Single<List<String>> getKeys(final String p0);
    
    Single<List<List<String>>> getKeysMulti(final String p0);
    
    Single<Boolean> toggle(final String p0);
    
    Single<List<Boolean>> toggleMulti(final String p0);
    
    Single<JsonType> getType();
    
    Single<JsonType> getType(final String p0);
    
    Single<Long> delete(final String p0);
}

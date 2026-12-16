// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.org.redisson.api.stream.StreamTrimArgs;
import ru.elementcraft.commons.__libraries__.org.redisson.api.stream.StreamReadArgs;
import ru.elementcraft.commons.__libraries__.org.redisson.api.stream.StreamMultiReadArgs;
import ru.elementcraft.commons.__libraries__.org.redisson.api.stream.StreamAddArgs;
import ru.elementcraft.commons.__libraries__.org.redisson.api.stream.StreamReadGroupArgs;
import ru.elementcraft.commons.__libraries__.org.redisson.api.stream.StreamMultiReadGroupArgs;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.List;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;
import ru.elementcraft.commons.__libraries__.org.redisson.api.stream.StreamCreateGroupArgs;

public interface RStreamRx<K, V> extends RExpirableRx
{
    Completable createGroup(final StreamCreateGroupArgs p0);
    
    Completable removeGroup(final String p0);
    
    Completable createConsumer(final String p0, final String p1);
    
    Single<Long> removeConsumer(final String p0, final String p1);
    
    Completable updateGroupMessageId(final String p0, final StreamMessageId p1);
    
    Single<Long> ack(final String p0, final StreamMessageId... p1);
    
    Single<PendingResult> getPendingInfo(final String p0);
    
    Single<List<PendingEntry>> listPending(final String p0, final StreamMessageId p1, final StreamMessageId p2, final int p3);
    
    Single<List<PendingEntry>> listPending(final String p0, final String p1, final StreamMessageId p2, final StreamMessageId p3, final int p4);
    
    Single<List<PendingEntry>> listPending(final String p0, final StreamMessageId p1, final StreamMessageId p2, final long p3, final TimeUnit p4, final int p5);
    
    Single<List<PendingEntry>> listPending(final String p0, final String p1, final StreamMessageId p2, final StreamMessageId p3, final long p4, final TimeUnit p5, final int p6);
    
    Single<Map<StreamMessageId, Map<K, V>>> pendingRange(final String p0, final StreamMessageId p1, final StreamMessageId p2, final long p3, final TimeUnit p4, final int p5);
    
    Single<Map<StreamMessageId, Map<K, V>>> pendingRange(final String p0, final String p1, final StreamMessageId p2, final StreamMessageId p3, final long p4, final TimeUnit p5, final int p6);
    
    Single<Map<StreamMessageId, Map<K, V>>> claim(final String p0, final String p1, final long p2, final TimeUnit p3, final StreamMessageId... p4);
    
    Single<AutoClaimResult<K, V>> autoClaim(final String p0, final String p1, final long p2, final TimeUnit p3, final StreamMessageId p4, final int p5);
    
    Single<FastAutoClaimResult> fastAutoClaim(final String p0, final String p1, final long p2, final TimeUnit p3, final StreamMessageId p4, final int p5);
    
    Single<Map<String, Map<StreamMessageId, Map<K, V>>>> readGroup(final String p0, final String p1, final StreamMultiReadGroupArgs p2);
    
    Single<Map<StreamMessageId, Map<K, V>>> readGroup(final String p0, final String p1, final StreamReadGroupArgs p2);
    
    Single<Long> size();
    
    Single<StreamMessageId> add(final StreamAddArgs<K, V> p0);
    
    Completable add(final StreamMessageId p0, final StreamAddArgs<K, V> p1);
    
    Single<Map<String, Map<StreamMessageId, Map<K, V>>>> read(final StreamMultiReadArgs p0);
    
    Single<Map<StreamMessageId, Map<K, V>>> read(final StreamReadArgs p0);
    
    Single<Map<StreamMessageId, Map<K, V>>> range(final StreamMessageId p0, final StreamMessageId p1);
    
    Single<Map<StreamMessageId, Map<K, V>>> range(final int p0, final StreamMessageId p1, final StreamMessageId p2);
    
    Single<Map<StreamMessageId, Map<K, V>>> rangeReversed(final StreamMessageId p0, final StreamMessageId p1);
    
    Single<Map<StreamMessageId, Map<K, V>>> rangeReversed(final int p0, final StreamMessageId p1, final StreamMessageId p2);
    
    Single<Long> remove(final StreamMessageId... p0);
    
    Single<Long> trim(final StreamTrimArgs p0);
    
    Single<Long> trimNonStrict(final StreamTrimArgs p0);
    
    Single<StreamInfo<K, V>> getInfo();
    
    Single<List<StreamGroup>> listGroups();
    
    Single<List<StreamConsumer>> listConsumers(final String p0);
    
    Single<Map<StreamMessageId, Map<K, V>>> pendingRange(final String p0, final StreamMessageId p1, final StreamMessageId p2, final int p3);
    
    Single<Map<StreamMessageId, Map<K, V>>> pendingRange(final String p0, final String p1, final StreamMessageId p2, final StreamMessageId p3, final int p4);
    
    Single<Integer> addListener(final ObjectListener p0);
}

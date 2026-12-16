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
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;
import ru.elementcraft.commons.__libraries__.org.redisson.api.stream.StreamCreateGroupArgs;

public interface RStreamReactive<K, V> extends RExpirableReactive
{
    Mono<Void> createGroup(final StreamCreateGroupArgs p0);
    
    Mono<Void> removeGroup(final String p0);
    
    Mono<Void> createConsumer(final String p0, final String p1);
    
    Mono<Long> removeConsumer(final String p0, final String p1);
    
    Mono<Void> updateGroupMessageId(final String p0, final StreamMessageId p1);
    
    Mono<Long> ack(final String p0, final StreamMessageId... p1);
    
    Mono<PendingResult> getPendingInfo(final String p0);
    
    Mono<List<PendingEntry>> listPending(final String p0, final StreamMessageId p1, final StreamMessageId p2, final int p3);
    
    Mono<List<PendingEntry>> listPending(final String p0, final String p1, final StreamMessageId p2, final StreamMessageId p3, final int p4);
    
    Mono<List<PendingEntry>> listPending(final String p0, final StreamMessageId p1, final StreamMessageId p2, final long p3, final TimeUnit p4, final int p5);
    
    Mono<List<PendingEntry>> listPending(final String p0, final String p1, final StreamMessageId p2, final StreamMessageId p3, final long p4, final TimeUnit p5, final int p6);
    
    Mono<Map<StreamMessageId, Map<K, V>>> pendingRange(final String p0, final StreamMessageId p1, final StreamMessageId p2, final long p3, final TimeUnit p4, final int p5);
    
    Mono<Map<StreamMessageId, Map<K, V>>> pendingRange(final String p0, final String p1, final StreamMessageId p2, final StreamMessageId p3, final long p4, final TimeUnit p5, final int p6);
    
    Mono<Map<StreamMessageId, Map<K, V>>> claim(final String p0, final String p1, final long p2, final TimeUnit p3, final StreamMessageId... p4);
    
    Mono<AutoClaimResult<K, V>> autoClaim(final String p0, final String p1, final long p2, final TimeUnit p3, final StreamMessageId p4, final int p5);
    
    Mono<FastAutoClaimResult> fastAutoClaim(final String p0, final String p1, final long p2, final TimeUnit p3, final StreamMessageId p4, final int p5);
    
    Mono<Map<String, Map<StreamMessageId, Map<K, V>>>> readGroup(final String p0, final String p1, final StreamMultiReadGroupArgs p2);
    
    Mono<Map<StreamMessageId, Map<K, V>>> readGroup(final String p0, final String p1, final StreamReadGroupArgs p2);
    
    Mono<Long> size();
    
    Mono<StreamMessageId> add(final StreamAddArgs<K, V> p0);
    
    Mono<Void> add(final StreamMessageId p0, final StreamAddArgs<K, V> p1);
    
    Mono<Map<String, Map<StreamMessageId, Map<K, V>>>> read(final StreamMultiReadArgs p0);
    
    Mono<Map<StreamMessageId, Map<K, V>>> read(final StreamReadArgs p0);
    
    Mono<Map<StreamMessageId, Map<K, V>>> range(final StreamMessageId p0, final StreamMessageId p1);
    
    Mono<Map<StreamMessageId, Map<K, V>>> range(final int p0, final StreamMessageId p1, final StreamMessageId p2);
    
    Mono<Map<StreamMessageId, Map<K, V>>> rangeReversed(final StreamMessageId p0, final StreamMessageId p1);
    
    Mono<Map<StreamMessageId, Map<K, V>>> rangeReversed(final int p0, final StreamMessageId p1, final StreamMessageId p2);
    
    Mono<Long> remove(final StreamMessageId... p0);
    
    Mono<Long> trim(final StreamTrimArgs p0);
    
    Mono<Long> trimNonStrict(final StreamTrimArgs p0);
    
    Mono<StreamInfo<K, V>> getInfo();
    
    Mono<List<StreamGroup>> listGroups();
    
    Mono<List<StreamConsumer>> listConsumers(final String p0);
    
    Mono<Map<StreamMessageId, Map<K, V>>> pendingRange(final String p0, final StreamMessageId p1, final StreamMessageId p2, final int p3);
    
    Mono<Map<StreamMessageId, Map<K, V>>> pendingRange(final String p0, final String p1, final StreamMessageId p2, final StreamMessageId p3, final int p4);
    
    Mono<Integer> addListener(final ObjectListener p0);
}

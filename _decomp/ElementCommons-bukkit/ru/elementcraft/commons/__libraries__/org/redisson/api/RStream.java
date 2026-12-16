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
import ru.elementcraft.commons.__libraries__.org.redisson.api.stream.StreamCreateGroupArgs;

public interface RStream<K, V> extends RStreamAsync<K, V>, RExpirable
{
    void createGroup(final StreamCreateGroupArgs p0);
    
    void removeGroup(final String p0);
    
    void createConsumer(final String p0, final String p1);
    
    long removeConsumer(final String p0, final String p1);
    
    void updateGroupMessageId(final String p0, final StreamMessageId p1);
    
    long ack(final String p0, final StreamMessageId... p1);
    
    PendingResult getPendingInfo(final String p0);
    
    List<PendingEntry> listPending(final String p0, final StreamMessageId p1, final StreamMessageId p2, final int p3);
    
    List<PendingEntry> listPending(final String p0, final String p1, final StreamMessageId p2, final StreamMessageId p3, final int p4);
    
    List<PendingEntry> listPending(final String p0, final StreamMessageId p1, final StreamMessageId p2, final long p3, final TimeUnit p4, final int p5);
    
    List<PendingEntry> listPending(final String p0, final String p1, final StreamMessageId p2, final StreamMessageId p3, final long p4, final TimeUnit p5, final int p6);
    
    Map<StreamMessageId, Map<K, V>> pendingRange(final String p0, final StreamMessageId p1, final StreamMessageId p2, final int p3);
    
    Map<StreamMessageId, Map<K, V>> pendingRange(final String p0, final String p1, final StreamMessageId p2, final StreamMessageId p3, final int p4);
    
    Map<StreamMessageId, Map<K, V>> pendingRange(final String p0, final StreamMessageId p1, final StreamMessageId p2, final long p3, final TimeUnit p4, final int p5);
    
    Map<StreamMessageId, Map<K, V>> pendingRange(final String p0, final String p1, final StreamMessageId p2, final StreamMessageId p3, final long p4, final TimeUnit p5, final int p6);
    
    AutoClaimResult<K, V> autoClaim(final String p0, final String p1, final long p2, final TimeUnit p3, final StreamMessageId p4, final int p5);
    
    Map<StreamMessageId, Map<K, V>> claim(final String p0, final String p1, final long p2, final TimeUnit p3, final StreamMessageId... p4);
    
    List<StreamMessageId> fastClaim(final String p0, final String p1, final long p2, final TimeUnit p3, final StreamMessageId... p4);
    
    FastAutoClaimResult fastAutoClaim(final String p0, final String p1, final long p2, final TimeUnit p3, final StreamMessageId p4, final int p5);
    
    Map<String, Map<StreamMessageId, Map<K, V>>> readGroup(final String p0, final String p1, final StreamMultiReadGroupArgs p2);
    
    Map<StreamMessageId, Map<K, V>> readGroup(final String p0, final String p1, final StreamReadGroupArgs p2);
    
    long size();
    
    StreamMessageId add(final StreamAddArgs<K, V> p0);
    
    void add(final StreamMessageId p0, final StreamAddArgs<K, V> p1);
    
    Map<String, Map<StreamMessageId, Map<K, V>>> read(final StreamMultiReadArgs p0);
    
    Map<StreamMessageId, Map<K, V>> read(final StreamReadArgs p0);
    
    Map<StreamMessageId, Map<K, V>> range(final StreamMessageId p0, final StreamMessageId p1);
    
    Map<StreamMessageId, Map<K, V>> range(final int p0, final StreamMessageId p1, final StreamMessageId p2);
    
    Map<StreamMessageId, Map<K, V>> rangeReversed(final StreamMessageId p0, final StreamMessageId p1);
    
    Map<StreamMessageId, Map<K, V>> rangeReversed(final int p0, final StreamMessageId p1, final StreamMessageId p2);
    
    long remove(final StreamMessageId... p0);
    
    long trim(final StreamTrimArgs p0);
    
    long trimNonStrict(final StreamTrimArgs p0);
    
    StreamInfo<K, V> getInfo();
    
    List<StreamGroup> listGroups();
    
    List<StreamConsumer> listConsumers(final String p0);
    
    int addListener(final ObjectListener p0);
}

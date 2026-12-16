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
import java.util.List;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.api.stream.StreamCreateGroupArgs;

public interface RStreamAsync<K, V> extends RExpirableAsync
{
    RFuture<Void> createGroupAsync(final StreamCreateGroupArgs p0);
    
    RFuture<Void> removeGroupAsync(final String p0);
    
    RFuture<Void> createConsumerAsync(final String p0, final String p1);
    
    RFuture<Long> removeConsumerAsync(final String p0, final String p1);
    
    RFuture<Void> updateGroupMessageIdAsync(final String p0, final StreamMessageId p1);
    
    RFuture<Long> ackAsync(final String p0, final StreamMessageId... p1);
    
    RFuture<PendingResult> getPendingInfoAsync(final String p0);
    
    RFuture<List<PendingEntry>> listPendingAsync(final String p0, final StreamMessageId p1, final StreamMessageId p2, final long p3, final TimeUnit p4, final int p5);
    
    RFuture<List<PendingEntry>> listPendingAsync(final String p0, final String p1, final StreamMessageId p2, final StreamMessageId p3, final long p4, final TimeUnit p5, final int p6);
    
    RFuture<List<PendingEntry>> listPendingAsync(final String p0, final StreamMessageId p1, final StreamMessageId p2, final int p3);
    
    RFuture<List<PendingEntry>> listPendingAsync(final String p0, final String p1, final StreamMessageId p2, final StreamMessageId p3, final int p4);
    
    RFuture<Map<StreamMessageId, Map<K, V>>> pendingRangeAsync(final String p0, final StreamMessageId p1, final StreamMessageId p2, final int p3);
    
    RFuture<Map<StreamMessageId, Map<K, V>>> pendingRangeAsync(final String p0, final String p1, final StreamMessageId p2, final StreamMessageId p3, final int p4);
    
    RFuture<Map<StreamMessageId, Map<K, V>>> pendingRangeAsync(final String p0, final StreamMessageId p1, final StreamMessageId p2, final long p3, final TimeUnit p4, final int p5);
    
    RFuture<Map<StreamMessageId, Map<K, V>>> pendingRangeAsync(final String p0, final String p1, final StreamMessageId p2, final StreamMessageId p3, final long p4, final TimeUnit p5, final int p6);
    
    RFuture<AutoClaimResult<K, V>> autoClaimAsync(final String p0, final String p1, final long p2, final TimeUnit p3, final StreamMessageId p4, final int p5);
    
    RFuture<FastAutoClaimResult> fastAutoClaimAsync(final String p0, final String p1, final long p2, final TimeUnit p3, final StreamMessageId p4, final int p5);
    
    RFuture<Map<StreamMessageId, Map<K, V>>> claimAsync(final String p0, final String p1, final long p2, final TimeUnit p3, final StreamMessageId... p4);
    
    RFuture<List<StreamMessageId>> fastClaimAsync(final String p0, final String p1, final long p2, final TimeUnit p3, final StreamMessageId... p4);
    
    RFuture<Map<String, Map<StreamMessageId, Map<K, V>>>> readGroupAsync(final String p0, final String p1, final StreamMultiReadGroupArgs p2);
    
    RFuture<Map<StreamMessageId, Map<K, V>>> readGroupAsync(final String p0, final String p1, final StreamReadGroupArgs p2);
    
    RFuture<Long> sizeAsync();
    
    RFuture<StreamMessageId> addAsync(final StreamAddArgs<K, V> p0);
    
    RFuture<Void> addAsync(final StreamMessageId p0, final StreamAddArgs<K, V> p1);
    
    RFuture<Map<String, Map<StreamMessageId, Map<K, V>>>> readAsync(final StreamMultiReadArgs p0);
    
    RFuture<Map<StreamMessageId, Map<K, V>>> readAsync(final StreamReadArgs p0);
    
    RFuture<Map<StreamMessageId, Map<K, V>>> rangeAsync(final StreamMessageId p0, final StreamMessageId p1);
    
    RFuture<Map<StreamMessageId, Map<K, V>>> rangeAsync(final int p0, final StreamMessageId p1, final StreamMessageId p2);
    
    RFuture<Map<StreamMessageId, Map<K, V>>> rangeReversedAsync(final StreamMessageId p0, final StreamMessageId p1);
    
    RFuture<Map<StreamMessageId, Map<K, V>>> rangeReversedAsync(final int p0, final StreamMessageId p1, final StreamMessageId p2);
    
    RFuture<Long> removeAsync(final StreamMessageId... p0);
    
    RFuture<Long> trimAsync(final StreamTrimArgs p0);
    
    RFuture<Long> trimNonStrictAsync(final StreamTrimArgs p0);
    
    RFuture<StreamInfo<K, V>> getInfoAsync();
    
    RFuture<List<StreamGroup>> listGroupsAsync();
    
    RFuture<List<StreamConsumer>> listConsumersAsync(final String p0);
    
    RFuture<Integer> addListenerAsync(final ObjectListener p0);
}

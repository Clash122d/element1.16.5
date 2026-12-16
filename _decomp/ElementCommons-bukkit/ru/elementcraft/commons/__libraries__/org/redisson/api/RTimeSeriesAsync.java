// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.time.Duration;
import java.util.concurrent.TimeUnit;
import java.util.Collection;
import java.util.Map;

public interface RTimeSeriesAsync<V, L> extends RExpirableAsync
{
    RFuture<Void> addAsync(final long p0, final V p1);
    
    RFuture<Void> addAsync(final long p0, final V p1, final L p2);
    
    RFuture<Void> addAllAsync(final Map<Long, V> p0);
    
    RFuture<Void> addAllAsync(final Collection<TimeSeriesEntry<V, L>> p0);
    
    @Deprecated
    RFuture<Void> addAsync(final long p0, final V p1, final long p2, final TimeUnit p3);
    
    RFuture<Void> addAsync(final long p0, final V p1, final Duration p2);
    
    RFuture<Void> addAsync(final long p0, final V p1, final L p2, final Duration p3);
    
    @Deprecated
    RFuture<Void> addAllAsync(final Map<Long, V> p0, final long p1, final TimeUnit p2);
    
    RFuture<Void> addAllAsync(final Map<Long, V> p0, final Duration p1);
    
    RFuture<Void> addAllAsync(final Collection<TimeSeriesEntry<V, L>> p0, final Duration p1);
    
    RFuture<Integer> sizeAsync();
    
    RFuture<V> getAsync(final long p0);
    
    RFuture<TimeSeriesEntry<V, L>> getEntryAsync(final long p0);
    
    RFuture<Boolean> removeAsync(final long p0);
    
    RFuture<V> getAndRemoveAsync(final long p0);
    
    RFuture<TimeSeriesEntry<V, L>> getAndRemoveEntryAsync(final long p0);
    
    RFuture<Collection<V>> pollFirstAsync(final int p0);
    
    RFuture<Collection<TimeSeriesEntry<V, L>>> pollFirstEntriesAsync(final int p0);
    
    RFuture<Collection<V>> pollLastAsync(final int p0);
    
    RFuture<Collection<TimeSeriesEntry<V, L>>> pollLastEntriesAsync(final int p0);
    
    RFuture<V> pollFirstAsync();
    
    RFuture<TimeSeriesEntry<V, L>> pollFirstEntryAsync();
    
    RFuture<V> pollLastAsync();
    
    RFuture<TimeSeriesEntry<V, L>> pollLastEntryAsync();
    
    RFuture<V> lastAsync();
    
    RFuture<TimeSeriesEntry<V, L>> lastEntryAsync();
    
    RFuture<V> firstAsync();
    
    RFuture<TimeSeriesEntry<V, L>> firstEntryAsync();
    
    RFuture<Long> firstTimestampAsync();
    
    RFuture<Long> lastTimestampAsync();
    
    RFuture<Collection<V>> lastAsync(final int p0);
    
    RFuture<Collection<TimeSeriesEntry<V, L>>> lastEntriesAsync(final int p0);
    
    RFuture<Collection<V>> firstAsync(final int p0);
    
    RFuture<Collection<TimeSeriesEntry<V, L>>> firstEntriesAsync(final int p0);
    
    RFuture<Integer> removeRangeAsync(final long p0, final long p1);
    
    RFuture<Collection<V>> rangeAsync(final long p0, final long p1);
    
    RFuture<Collection<V>> rangeAsync(final long p0, final long p1, final int p2);
    
    RFuture<Collection<V>> rangeReversedAsync(final long p0, final long p1);
    
    RFuture<Collection<V>> rangeReversedAsync(final long p0, final long p1, final int p2);
    
    RFuture<Collection<TimeSeriesEntry<V, L>>> entryRangeAsync(final long p0, final long p1);
    
    RFuture<Collection<TimeSeriesEntry<V, L>>> entryRangeAsync(final long p0, final long p1, final int p2);
    
    RFuture<Collection<TimeSeriesEntry<V, L>>> entryRangeReversedAsync(final long p0, final long p1);
    
    RFuture<Collection<TimeSeriesEntry<V, L>>> entryRangeReversedAsync(final long p0, final long p1, final int p2);
    
    RFuture<Integer> addListenerAsync(final ObjectListener p0);
}

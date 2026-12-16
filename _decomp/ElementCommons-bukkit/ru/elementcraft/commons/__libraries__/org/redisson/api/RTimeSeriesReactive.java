// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.time.Duration;
import java.util.concurrent.TimeUnit;
import java.util.Collection;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Flux;

public interface RTimeSeriesReactive<V, L> extends RExpirableReactive
{
    Flux<V> iterator();
    
    Mono<Void> add(final long p0, final V p1);
    
    Mono<Void> add(final long p0, final V p1, final L p2);
    
    Mono<Void> addAll(final Map<Long, V> p0);
    
    Mono<Void> addAll(final Collection<TimeSeriesEntry<V, L>> p0);
    
    @Deprecated
    Mono<Void> add(final long p0, final V p1, final long p2, final TimeUnit p3);
    
    Mono<Void> add(final long p0, final V p1, final Duration p2);
    
    Mono<Void> add(final long p0, final V p1, final L p2, final Duration p3);
    
    @Deprecated
    Mono<Void> addAll(final Map<Long, V> p0, final long p1, final TimeUnit p2);
    
    Mono<Void> addAll(final Map<Long, V> p0, final Duration p1);
    
    Mono<Void> addAll(final Collection<TimeSeriesEntry<V, L>> p0, final Duration p1);
    
    Mono<Integer> size();
    
    Mono<V> get(final long p0);
    
    Mono<TimeSeriesEntry<V, L>> getEntry(final long p0);
    
    Mono<Boolean> remove(final long p0);
    
    Mono<V> getAndRemove(final long p0);
    
    Mono<TimeSeriesEntry<V, L>> getAndRemoveEntry(final long p0);
    
    Mono<Collection<V>> pollFirst(final int p0);
    
    Mono<Collection<TimeSeriesEntry<V, L>>> pollFirstEntries(final int p0);
    
    Mono<Collection<V>> pollLast(final int p0);
    
    Mono<Collection<TimeSeriesEntry<V, L>>> pollLastEntries(final int p0);
    
    Mono<V> pollFirst();
    
    Mono<TimeSeriesEntry<V, L>> pollFirstEntry();
    
    Mono<V> pollLast();
    
    Mono<TimeSeriesEntry<V, L>> pollLastEntry();
    
    Mono<V> last();
    
    Mono<TimeSeriesEntry<V, L>> lastEntry();
    
    Mono<V> first();
    
    Mono<TimeSeriesEntry<V, L>> firstEntry();
    
    Mono<Long> firstTimestamp();
    
    Mono<Long> lastTimestamp();
    
    Mono<Collection<V>> last(final int p0);
    
    Mono<Collection<TimeSeriesEntry<V, L>>> lastEntries(final int p0);
    
    Mono<Collection<V>> first(final int p0);
    
    Mono<Collection<TimeSeriesEntry<V, L>>> firstEntries(final int p0);
    
    Mono<Integer> removeRange(final long p0, final long p1);
    
    Mono<Collection<V>> range(final long p0, final long p1);
    
    Mono<Collection<V>> range(final long p0, final long p1, final int p2);
    
    Mono<Collection<V>> rangeReversed(final long p0, final long p1);
    
    Mono<Collection<V>> rangeReversed(final long p0, final long p1, final int p2);
    
    Mono<Collection<TimeSeriesEntry<V, L>>> entryRange(final long p0, final long p1);
    
    Mono<Collection<TimeSeriesEntry<V, L>>> entryRange(final long p0, final long p1, final int p2);
    
    Mono<Collection<TimeSeriesEntry<V, L>>> entryRangeReversed(final long p0, final long p1);
    
    Mono<Collection<TimeSeriesEntry<V, L>>> entryRangeReversed(final long p0, final long p1, final int p2);
    
    Mono<Integer> addListener(final ObjectListener p0);
}

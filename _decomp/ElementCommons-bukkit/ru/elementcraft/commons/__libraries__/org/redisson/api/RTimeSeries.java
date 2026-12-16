// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.Iterator;
import java.util.stream.Stream;
import java.time.Duration;
import java.util.concurrent.TimeUnit;
import java.util.Collection;
import java.util.Map;

public interface RTimeSeries<V, L> extends RExpirable, Iterable<V>, RTimeSeriesAsync<V, L>, RDestroyable
{
    void add(final long p0, final V p1);
    
    void add(final long p0, final V p1, final L p2);
    
    void addAll(final Map<Long, V> p0);
    
    void addAll(final Collection<TimeSeriesEntry<V, L>> p0);
    
    @Deprecated
    void add(final long p0, final V p1, final long p2, final TimeUnit p3);
    
    void add(final long p0, final V p1, final Duration p2);
    
    void add(final long p0, final V p1, final L p2, final Duration p3);
    
    @Deprecated
    void addAll(final Map<Long, V> p0, final long p1, final TimeUnit p2);
    
    void addAll(final Map<Long, V> p0, final Duration p1);
    
    void addAll(final Collection<TimeSeriesEntry<V, L>> p0, final Duration p1);
    
    int size();
    
    V get(final long p0);
    
    TimeSeriesEntry<V, L> getEntry(final long p0);
    
    boolean remove(final long p0);
    
    V getAndRemove(final long p0);
    
    TimeSeriesEntry<V, L> getAndRemoveEntry(final long p0);
    
    Collection<V> pollFirst(final int p0);
    
    Collection<TimeSeriesEntry<V, L>> pollFirstEntries(final int p0);
    
    Collection<V> pollLast(final int p0);
    
    Collection<TimeSeriesEntry<V, L>> pollLastEntries(final int p0);
    
    V pollFirst();
    
    TimeSeriesEntry<V, L> pollFirstEntry();
    
    V pollLast();
    
    TimeSeriesEntry<V, L> pollLastEntry();
    
    V last();
    
    TimeSeriesEntry<V, L> lastEntry();
    
    V first();
    
    TimeSeriesEntry<V, L> firstEntry();
    
    Long firstTimestamp();
    
    Long lastTimestamp();
    
    Collection<V> last(final int p0);
    
    Collection<TimeSeriesEntry<V, L>> lastEntries(final int p0);
    
    Collection<V> first(final int p0);
    
    Collection<TimeSeriesEntry<V, L>> firstEntries(final int p0);
    
    int removeRange(final long p0, final long p1);
    
    Collection<V> range(final long p0, final long p1);
    
    Collection<V> range(final long p0, final long p1, final int p2);
    
    Collection<V> rangeReversed(final long p0, final long p1);
    
    Collection<V> rangeReversed(final long p0, final long p1, final int p2);
    
    Collection<TimeSeriesEntry<V, L>> entryRange(final long p0, final long p1);
    
    Collection<TimeSeriesEntry<V, L>> entryRange(final long p0, final long p1, final int p2);
    
    Collection<TimeSeriesEntry<V, L>> entryRangeReversed(final long p0, final long p1);
    
    Collection<TimeSeriesEntry<V, L>> entryRangeReversed(final long p0, final long p1, final int p2);
    
    Stream<V> stream();
    
    Stream<V> stream(final int p0);
    
    Iterator<V> iterator(final int p0);
    
    int addListener(final ObjectListener p0);
}

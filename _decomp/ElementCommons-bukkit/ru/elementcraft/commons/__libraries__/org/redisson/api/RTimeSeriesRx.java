// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Maybe;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;
import java.time.Duration;
import java.util.concurrent.TimeUnit;
import java.util.Collection;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;

public interface RTimeSeriesRx<V, L> extends RExpirableRx
{
    Flowable<V> iterator();
    
    Completable add(final long p0, final V p1);
    
    Completable add(final long p0, final V p1, final L p2);
    
    Completable addAll(final Map<Long, V> p0);
    
    Completable addAll(final Collection<TimeSeriesEntry<V, L>> p0);
    
    @Deprecated
    Completable add(final long p0, final V p1, final long p2, final TimeUnit p3);
    
    Completable add(final long p0, final V p1, final Duration p2);
    
    Completable add(final long p0, final V p1, final L p2, final Duration p3);
    
    @Deprecated
    Completable addAll(final Map<Long, V> p0, final long p1, final TimeUnit p2);
    
    Completable addAll(final Map<Long, V> p0, final Duration p1);
    
    Completable addAll(final Collection<TimeSeriesEntry<V, L>> p0, final Duration p1);
    
    Single<Integer> size();
    
    Maybe<V> get(final long p0);
    
    Maybe<TimeSeriesEntry<V, L>> getEntry(final long p0);
    
    Single<Boolean> remove(final long p0);
    
    Maybe<V> getAndRemove(final long p0);
    
    Maybe<TimeSeriesEntry<V, L>> getAndRemoveEntry(final long p0);
    
    Single<Collection<V>> pollFirst(final int p0);
    
    Single<Collection<TimeSeriesEntry<V, L>>> pollFirstEntries(final int p0);
    
    Single<Collection<V>> pollLast(final int p0);
    
    Single<Collection<TimeSeriesEntry<V, L>>> pollLastEntries(final int p0);
    
    Maybe<V> pollFirst();
    
    Maybe<TimeSeriesEntry<V, L>> pollFirstEntry();
    
    Maybe<V> pollLast();
    
    Maybe<TimeSeriesEntry<V, L>> pollLastEntry();
    
    Maybe<V> last();
    
    Maybe<TimeSeriesEntry<V, L>> lastEntry();
    
    Maybe<V> first();
    
    Maybe<TimeSeriesEntry<V, L>> firstEntry();
    
    Single<Long> firstTimestamp();
    
    Single<Long> lastTimestamp();
    
    Single<Collection<V>> last(final int p0);
    
    Single<Collection<TimeSeriesEntry<V, L>>> lastEntries(final int p0);
    
    Single<Collection<V>> first(final int p0);
    
    Single<Collection<TimeSeriesEntry<V, L>>> firstEntries(final int p0);
    
    Single<Integer> removeRange(final long p0, final long p1);
    
    Single<Collection<V>> range(final long p0, final long p1);
    
    Single<Collection<V>> range(final long p0, final long p1, final int p2);
    
    Single<Collection<V>> rangeReversed(final long p0, final long p1);
    
    Single<Collection<V>> rangeReversed(final long p0, final long p1, final int p2);
    
    Single<Collection<TimeSeriesEntry<V, L>>> entryRange(final long p0, final long p1);
    
    Single<Collection<TimeSeriesEntry<V, L>>> entryRange(final long p0, final long p1, final int p2);
    
    Single<Collection<TimeSeriesEntry<V, L>>> entryRangeReversed(final long p0, final long p1);
    
    Single<Collection<TimeSeriesEntry<V, L>>> entryRangeReversed(final long p0, final long p1, final int p2);
    
    Single<Integer> addListener(final ObjectListener p0);
}

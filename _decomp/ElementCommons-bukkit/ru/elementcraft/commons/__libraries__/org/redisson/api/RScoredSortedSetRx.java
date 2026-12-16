// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RankedEntry;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.ScoredEntry;
import java.util.Collection;
import java.util.Map;
import java.util.List;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Maybe;
import java.util.concurrent.TimeUnit;
import java.util.Set;

public interface RScoredSortedSetRx<V> extends RExpirableRx, RSortableRx<Set<V>>
{
    Maybe<V> pollLastFromAny(final long p0, final TimeUnit p1, final String... p2);
    
    Single<List<V>> pollLastFromAny(final Duration p0, final int p1, final String... p2);
    
    Single<List<V>> pollLastFromAny(final int p0, final String... p1);
    
    Single<Map<String, Map<V, Double>>> pollLastEntriesFromAny(final int p0, final String... p1);
    
    Single<Map<String, Map<V, Double>>> pollLastEntriesFromAny(final Duration p0, final int p1, final String... p2);
    
    Maybe<V> pollFirstFromAny(final long p0, final TimeUnit p1, final String... p2);
    
    Single<List<V>> pollFirstFromAny(final Duration p0, final int p1, final String... p2);
    
    Single<List<V>> pollFirstFromAny(final int p0, final String... p1);
    
    Single<Map<String, Map<V, Double>>> pollFirstEntriesFromAny(final int p0, final String... p1);
    
    Single<Map<String, Map<V, Double>>> pollFirstEntriesFromAny(final Duration p0, final int p1, final String... p2);
    
    Maybe<V> pollFirst(final long p0, final TimeUnit p1);
    
    Single<List<V>> pollFirst(final Duration p0, final int p1);
    
    Maybe<V> pollLast(final long p0, final TimeUnit p1);
    
    Single<List<V>> pollLast(final Duration p0, final int p1);
    
    Single<Collection<V>> pollFirst(final int p0);
    
    Single<Collection<V>> pollLast(final int p0);
    
    Maybe<V> pollFirst();
    
    Maybe<ScoredEntry<V>> pollFirstEntry();
    
    Single<List<ScoredEntry<V>>> pollFirstEntries(final int p0);
    
    Single<List<ScoredEntry<V>>> pollFirstEntries(final Duration p0, final int p1);
    
    Maybe<V> pollLast();
    
    Maybe<ScoredEntry<V>> pollLastEntry();
    
    Single<List<ScoredEntry<V>>> pollLastEntries(final int p0);
    
    Single<List<ScoredEntry<V>>> pollLastEntries(final Duration p0, final int p1);
    
    Maybe<V> first();
    
    Maybe<ScoredEntry<V>> firstEntry();
    
    Maybe<V> last();
    
    Maybe<ScoredEntry<V>> lastEntry();
    
    Maybe<Double> firstScore();
    
    Maybe<Double> lastScore();
    
    Maybe<V> random();
    
    Single<Collection<V>> random(final int p0);
    
    Single<Map<V, Double>> randomEntries(final int p0);
    
    Flowable<V> iterator(final String p0);
    
    Flowable<V> iterator(final int p0);
    
    Flowable<V> iterator(final String p0, final int p1);
    
    Flowable<V> iterator();
    
    Flowable<ScoredEntry<V>> entryIterator();
    
    Flowable<ScoredEntry<V>> entryIterator(final String p0);
    
    Flowable<ScoredEntry<V>> entryIterator(final int p0);
    
    Flowable<ScoredEntry<V>> entryIterator(final String p0, final int p1);
    
    Single<Integer> removeRangeByScore(final double p0, final boolean p1, final double p2, final boolean p3);
    
    Single<Integer> removeRangeByRank(final int p0, final int p1);
    
    Maybe<Integer> rank(final V p0);
    
    Maybe<RankedEntry<V>> rankEntry(final V p0);
    
    Maybe<Integer> revRank(final V p0);
    
    Maybe<RankedEntry<V>> revRankEntry(final V p0);
    
    Single<List<Integer>> revRank(final Collection<V> p0);
    
    Maybe<Double> getScore(final V p0);
    
    Single<List<Double>> getScore(final Collection<V> p0);
    
    Single<Boolean> add(final double p0, final V p1);
    
    Single<Integer> addAll(final Map<V, Double> p0);
    
    Single<Integer> addAllIfAbsent(final Map<V, Double> p0);
    
    Single<Integer> addAllIfExist(final Map<V, Double> p0);
    
    Single<Integer> addAllIfGreater(final Map<V, Double> p0);
    
    Single<Integer> addAllIfLess(final Map<V, Double> p0);
    
    Single<Integer> addAndGetRank(final double p0, final V p1);
    
    Single<Integer> addAndGetRevRank(final double p0, final V p1);
    
    Single<List<Integer>> addAndGetRevRank(final Map<? extends V, Double> p0);
    
    @Deprecated
    Single<Boolean> tryAdd(final double p0, final V p1);
    
    Single<Boolean> addIfAbsent(final double p0, final V p1);
    
    Single<Boolean> addIfExists(final double p0, final V p1);
    
    Single<Boolean> addIfLess(final double p0, final V p1);
    
    Single<Boolean> addIfGreater(final double p0, final V p1);
    
    Single<Boolean> replace(final V p0, final V p1);
    
    Single<Boolean> remove(final V p0);
    
    Single<Integer> size();
    
    Single<Boolean> contains(final V p0);
    
    Single<Boolean> containsAll(final Collection<?> p0);
    
    Single<Boolean> removeAll(final Collection<?> p0);
    
    Single<Boolean> retainAll(final Collection<?> p0);
    
    Single<Double> addScore(final V p0, final Number p1);
    
    Single<Integer> addScoreAndGetRevRank(final V p0, final Number p1);
    
    Single<Integer> addScoreAndGetRank(final V p0, final Number p1);
    
    Single<Integer> rangeTo(final String p0, final int p1, final int p2);
    
    Single<Integer> rangeTo(final String p0, final double p1, final boolean p2, final double p3, final boolean p4);
    
    Single<Integer> rangeTo(final String p0, final double p1, final boolean p2, final double p3, final boolean p4, final int p5, final int p6);
    
    Single<Integer> revRangeTo(final String p0, final int p1, final int p2);
    
    Single<Integer> revRangeTo(final String p0, final double p1, final boolean p2, final double p3, final boolean p4);
    
    Single<Integer> revRangeTo(final String p0, final double p1, final boolean p2, final double p3, final boolean p4, final int p5, final int p6);
    
    Single<Collection<V>> valueRange(final int p0, final int p1);
    
    Single<Collection<ScoredEntry<V>>> entryRange(final int p0, final int p1);
    
    Single<Collection<V>> valueRange(final double p0, final boolean p1, final double p2, final boolean p3);
    
    Single<Collection<ScoredEntry<V>>> entryRange(final double p0, final boolean p1, final double p2, final boolean p3);
    
    Single<Collection<V>> valueRange(final double p0, final boolean p1, final double p2, final boolean p3, final int p4, final int p5);
    
    Single<Collection<ScoredEntry<V>>> entryRange(final double p0, final boolean p1, final double p2, final boolean p3, final int p4, final int p5);
    
    Single<Collection<V>> valueRangeReversed(final int p0, final int p1);
    
    Single<Collection<V>> valueRangeReversed(final double p0, final boolean p1, final double p2, final boolean p3);
    
    Single<Collection<V>> valueRangeReversed(final double p0, final boolean p1, final double p2, final boolean p3, final int p4, final int p5);
    
    Single<Collection<ScoredEntry<V>>> entryRangeReversed(final int p0, final int p1);
    
    Single<Collection<ScoredEntry<V>>> entryRangeReversed(final double p0, final boolean p1, final double p2, final boolean p3);
    
    Single<Collection<ScoredEntry<V>>> entryRangeReversed(final double p0, final boolean p1, final double p2, final boolean p3, final int p4, final int p5);
    
    Single<Integer> count(final double p0, final boolean p1, final double p2, final boolean p3);
    
    Single<Collection<V>> readAll();
    
    Single<Integer> intersection(final String... p0);
    
    Single<Integer> intersection(final RScoredSortedSet.Aggregate p0, final String... p1);
    
    Single<Integer> intersection(final Map<String, Double> p0);
    
    Single<Integer> intersection(final RScoredSortedSet.Aggregate p0, final Map<String, Double> p1);
    
    Single<Collection<V>> readIntersection(final String... p0);
    
    Single<Collection<V>> readIntersection(final RScoredSortedSet.Aggregate p0, final String... p1);
    
    Single<Collection<V>> readIntersection(final Map<String, Double> p0);
    
    Single<Collection<V>> readIntersection(final RScoredSortedSet.Aggregate p0, final Map<String, Double> p1);
    
    Single<Integer> countIntersection(final String... p0);
    
    Single<Integer> countIntersection(final int p0, final String... p1);
    
    Single<Integer> union(final String... p0);
    
    Single<Integer> union(final RScoredSortedSet.Aggregate p0, final String... p1);
    
    Single<Integer> union(final Map<String, Double> p0);
    
    Single<Integer> union(final RScoredSortedSet.Aggregate p0, final Map<String, Double> p1);
    
    Single<Collection<V>> readUnion(final String... p0);
    
    Single<Collection<V>> readUnion(final RScoredSortedSet.Aggregate p0, final String... p1);
    
    Single<Collection<V>> readUnion(final Map<String, Double> p0);
    
    Single<Collection<V>> readUnion(final RScoredSortedSet.Aggregate p0, final Map<String, Double> p1);
    
    Single<Collection<V>> readDiff(final String... p0);
    
    Single<Integer> diff(final String... p0);
    
    Single<V> takeFirst();
    
    Single<V> takeLast();
    
    Flowable<V> takeFirstElements();
    
    Flowable<V> takeLastElements();
    
    Single<Integer> addListener(final ObjectListener p0);
}

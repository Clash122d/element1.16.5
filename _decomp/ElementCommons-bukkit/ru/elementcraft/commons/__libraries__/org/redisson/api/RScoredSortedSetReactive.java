// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RankedEntry;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Flux;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.ScoredEntry;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Maybe;
import java.util.Collection;
import java.util.Map;
import java.util.List;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;
import java.util.concurrent.TimeUnit;
import java.util.Set;

public interface RScoredSortedSetReactive<V> extends RExpirableReactive, RSortableReactive<Set<V>>
{
    Mono<V> pollLastFromAny(final long p0, final TimeUnit p1, final String... p2);
    
    Mono<List<V>> pollLastFromAny(final Duration p0, final int p1, final String... p2);
    
    Mono<List<V>> pollLastFromAny(final int p0, final String... p1);
    
    Mono<Map<String, Map<V, Double>>> pollLastEntriesFromAny(final int p0, final String... p1);
    
    Mono<Map<String, Map<V, Double>>> pollLastEntriesFromAny(final Duration p0, final int p1, final String... p2);
    
    Mono<V> pollFirstFromAny(final long p0, final TimeUnit p1, final String... p2);
    
    Mono<List<V>> pollFirstFromAny(final Duration p0, final int p1, final String... p2);
    
    Mono<List<V>> pollFirstFromAny(final int p0, final String... p1);
    
    Mono<Map<String, Map<V, Double>>> pollFirstEntriesFromAny(final int p0, final String... p1);
    
    Mono<Map<String, Map<V, Double>>> pollFirstEntriesFromAny(final Duration p0, final int p1, final String... p2);
    
    Mono<V> pollFirst(final long p0, final TimeUnit p1);
    
    Mono<List<V>> pollFirst(final Duration p0, final int p1);
    
    Mono<V> pollLast(final long p0, final TimeUnit p1);
    
    Mono<List<V>> pollLast(final Duration p0, final int p1);
    
    Mono<Collection<V>> pollFirst(final int p0);
    
    Mono<Collection<V>> pollLast(final int p0);
    
    Mono<V> pollFirst();
    
    Maybe<ScoredEntry<V>> pollFirstEntry();
    
    Single<List<ScoredEntry<V>>> pollFirstEntries(final int p0);
    
    Single<List<ScoredEntry<V>>> pollFirstEntries(final Duration p0, final int p1);
    
    Mono<V> pollLast();
    
    Maybe<ScoredEntry<V>> pollLastEntry();
    
    Single<List<ScoredEntry<V>>> pollLastEntries(final int p0);
    
    Single<List<ScoredEntry<V>>> pollLastEntries(final Duration p0, final int p1);
    
    Mono<V> first();
    
    Mono<ScoredEntry<V>> firstEntry();
    
    Mono<V> last();
    
    Mono<ScoredEntry<V>> lastEntry();
    
    Mono<Double> firstScore();
    
    Mono<Double> lastScore();
    
    Mono<V> random();
    
    Mono<Collection<V>> random(final int p0);
    
    Mono<Map<V, Double>> randomEntries(final int p0);
    
    Flux<V> iterator(final String p0);
    
    Flux<V> iterator(final int p0);
    
    Flux<V> iterator(final String p0, final int p1);
    
    Flux<V> iterator();
    
    Flux<ScoredEntry<V>> entryIterator();
    
    Flux<ScoredEntry<V>> entryIterator(final String p0);
    
    Flux<ScoredEntry<V>> entryIterator(final int p0);
    
    Flux<ScoredEntry<V>> entryIterator(final String p0, final int p1);
    
    Mono<Integer> removeRangeByScore(final double p0, final boolean p1, final double p2, final boolean p3);
    
    Mono<Integer> removeRangeByRank(final int p0, final int p1);
    
    Mono<Integer> rank(final V p0);
    
    Mono<RankedEntry<V>> rankEntry(final V p0);
    
    Mono<Integer> revRank(final V p0);
    
    Mono<RankedEntry<V>> revRankEntry(final V p0);
    
    Mono<List<Integer>> revRank(final Collection<V> p0);
    
    Mono<Double> getScore(final V p0);
    
    Mono<List<Double>> getScore(final Collection<V> p0);
    
    Mono<Boolean> add(final double p0, final V p1);
    
    Mono<Integer> addAll(final Map<V, Double> p0);
    
    Mono<Integer> addAllIfAbsent(final Map<V, Double> p0);
    
    Mono<Integer> addAllIfExist(final Map<V, Double> p0);
    
    Mono<Integer> addAllIfGreater(final Map<V, Double> p0);
    
    Mono<Integer> addAllIfLess(final Map<V, Double> p0);
    
    Mono<Integer> addAndGetRank(final double p0, final V p1);
    
    Mono<Integer> addAndGetRevRank(final double p0, final V p1);
    
    Mono<List<Integer>> addAndGetRevRank(final Map<? extends V, Double> p0);
    
    @Deprecated
    Mono<Boolean> tryAdd(final double p0, final V p1);
    
    Mono<Boolean> addIfAbsent(final double p0, final V p1);
    
    Mono<Boolean> addIfExists(final double p0, final V p1);
    
    Mono<Boolean> addIfLess(final double p0, final V p1);
    
    Mono<Boolean> addIfGreater(final double p0, final V p1);
    
    Mono<Boolean> replace(final V p0, final V p1);
    
    Mono<Boolean> remove(final V p0);
    
    Mono<Integer> size();
    
    Mono<Boolean> contains(final V p0);
    
    Mono<Boolean> containsAll(final Collection<?> p0);
    
    Mono<Boolean> removeAll(final Collection<?> p0);
    
    Mono<Boolean> retainAll(final Collection<?> p0);
    
    Mono<Double> addScore(final V p0, final Number p1);
    
    Mono<Integer> addScoreAndGetRevRank(final V p0, final Number p1);
    
    Mono<Integer> addScoreAndGetRank(final V p0, final Number p1);
    
    Mono<Collection<V>> valueRange(final int p0, final int p1);
    
    Mono<Collection<ScoredEntry<V>>> entryRange(final int p0, final int p1);
    
    Mono<Collection<V>> valueRange(final double p0, final boolean p1, final double p2, final boolean p3);
    
    Mono<Collection<ScoredEntry<V>>> entryRange(final double p0, final boolean p1, final double p2, final boolean p3);
    
    Mono<Collection<V>> valueRange(final double p0, final boolean p1, final double p2, final boolean p3, final int p4, final int p5);
    
    Mono<Collection<ScoredEntry<V>>> entryRange(final double p0, final boolean p1, final double p2, final boolean p3, final int p4, final int p5);
    
    Mono<Collection<V>> valueRangeReversed(final int p0, final int p1);
    
    Mono<Collection<V>> valueRangeReversed(final double p0, final boolean p1, final double p2, final boolean p3);
    
    Mono<Collection<V>> valueRangeReversed(final double p0, final boolean p1, final double p2, final boolean p3, final int p4, final int p5);
    
    Mono<Collection<ScoredEntry<V>>> entryRangeReversed(final int p0, final int p1);
    
    Mono<Collection<ScoredEntry<V>>> entryRangeReversed(final double p0, final boolean p1, final double p2, final boolean p3);
    
    Mono<Collection<ScoredEntry<V>>> entryRangeReversed(final double p0, final boolean p1, final double p2, final boolean p3, final int p4, final int p5);
    
    Mono<Integer> count(final double p0, final boolean p1, final double p2, final boolean p3);
    
    Mono<Collection<V>> readAll();
    
    Mono<Integer> rangeTo(final String p0, final int p1, final int p2);
    
    Mono<Integer> rangeTo(final String p0, final double p1, final boolean p2, final double p3, final boolean p4);
    
    Mono<Integer> rangeTo(final String p0, final double p1, final boolean p2, final double p3, final boolean p4, final int p5, final int p6);
    
    Mono<Integer> revRangeTo(final String p0, final int p1, final int p2);
    
    Mono<Integer> revRangeTo(final String p0, final double p1, final boolean p2, final double p3, final boolean p4);
    
    Mono<Integer> revRangeTo(final String p0, final double p1, final boolean p2, final double p3, final boolean p4, final int p5, final int p6);
    
    Mono<Integer> intersection(final String... p0);
    
    Mono<Integer> intersection(final RScoredSortedSet.Aggregate p0, final String... p1);
    
    Mono<Integer> intersection(final Map<String, Double> p0);
    
    Mono<Integer> intersection(final RScoredSortedSet.Aggregate p0, final Map<String, Double> p1);
    
    Mono<Collection<V>> readIntersection(final String... p0);
    
    Mono<Collection<V>> readIntersection(final RScoredSortedSet.Aggregate p0, final String... p1);
    
    Mono<Collection<V>> readIntersection(final Map<String, Double> p0);
    
    Mono<Collection<V>> readIntersection(final RScoredSortedSet.Aggregate p0, final Map<String, Double> p1);
    
    Mono<Integer> countIntersection(final String... p0);
    
    Mono<Integer> countIntersection(final int p0, final String... p1);
    
    Mono<Integer> union(final String... p0);
    
    Mono<Integer> union(final RScoredSortedSet.Aggregate p0, final String... p1);
    
    Mono<Integer> union(final Map<String, Double> p0);
    
    Mono<Integer> union(final RScoredSortedSet.Aggregate p0, final Map<String, Double> p1);
    
    Mono<Collection<V>> readUnion(final String... p0);
    
    Mono<Collection<V>> readUnion(final RScoredSortedSet.Aggregate p0, final String... p1);
    
    Mono<Collection<V>> readUnion(final Map<String, Double> p0);
    
    Mono<Collection<V>> readUnion(final RScoredSortedSet.Aggregate p0, final Map<String, Double> p1);
    
    Mono<Collection<V>> readDiff(final String... p0);
    
    Mono<Integer> diff(final String... p0);
    
    Mono<V> takeFirst();
    
    Mono<V> takeLast();
    
    Flux<V> takeFirstElements();
    
    Flux<V> takeLastElements();
    
    Mono<Integer> addListener(final ObjectListener p0);
}

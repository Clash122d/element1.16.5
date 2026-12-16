// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RankedEntry;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.ScoredEntry;
import java.util.Collection;
import java.util.Map;
import java.util.List;
import java.time.Duration;
import java.util.concurrent.TimeUnit;
import java.util.Set;

public interface RScoredSortedSetAsync<V> extends RExpirableAsync, RSortableAsync<Set<V>>
{
    RFuture<V> pollLastFromAnyAsync(final long p0, final TimeUnit p1, final String... p2);
    
    RFuture<List<V>> pollLastFromAnyAsync(final Duration p0, final int p1, final String... p2);
    
    RFuture<List<V>> pollLastFromAnyAsync(final int p0, final String... p1);
    
    RFuture<Map<String, Map<V, Double>>> pollLastEntriesFromAnyAsync(final int p0, final String... p1);
    
    RFuture<Map<String, Map<V, Double>>> pollLastEntriesFromAnyAsync(final Duration p0, final int p1, final String... p2);
    
    RFuture<V> pollFirstFromAnyAsync(final long p0, final TimeUnit p1, final String... p2);
    
    RFuture<List<V>> pollFirstFromAnyAsync(final Duration p0, final int p1, final String... p2);
    
    RFuture<List<V>> pollFirstFromAnyAsync(final int p0, final String... p1);
    
    RFuture<Map<String, Map<V, Double>>> pollFirstEntriesFromAnyAsync(final int p0, final String... p1);
    
    RFuture<Map<String, Map<V, Double>>> pollFirstEntriesFromAnyAsync(final Duration p0, final int p1, final String... p2);
    
    RFuture<V> pollFirstAsync(final long p0, final TimeUnit p1);
    
    RFuture<List<V>> pollFirstAsync(final Duration p0, final int p1);
    
    RFuture<V> takeFirstAsync();
    
    RFuture<V> takeLastAsync();
    
    RFuture<V> pollLastAsync(final long p0, final TimeUnit p1);
    
    RFuture<List<V>> pollLastAsync(final Duration p0, final int p1);
    
    RFuture<Collection<V>> pollFirstAsync(final int p0);
    
    RFuture<Collection<V>> pollLastAsync(final int p0);
    
    RFuture<V> pollFirstAsync();
    
    RFuture<ScoredEntry<V>> pollFirstEntryAsync();
    
    RFuture<List<ScoredEntry<V>>> pollFirstEntriesAsync(final int p0);
    
    RFuture<List<ScoredEntry<V>>> pollFirstEntriesAsync(final Duration p0, final int p1);
    
    RFuture<V> pollLastAsync();
    
    RFuture<ScoredEntry<V>> pollLastEntryAsync();
    
    RFuture<List<ScoredEntry<V>>> pollLastEntriesAsync(final int p0);
    
    RFuture<List<ScoredEntry<V>>> pollLastEntriesAsync(final Duration p0, final int p1);
    
    RFuture<V> firstAsync();
    
    RFuture<ScoredEntry<V>> firstEntryAsync();
    
    RFuture<V> lastAsync();
    
    RFuture<ScoredEntry<V>> lastEntryAsync();
    
    RFuture<Double> firstScoreAsync();
    
    RFuture<Double> lastScoreAsync();
    
    RFuture<V> randomAsync();
    
    RFuture<Collection<V>> randomAsync(final int p0);
    
    RFuture<Map<V, Double>> randomEntriesAsync(final int p0);
    
    RFuture<Integer> addAllAsync(final Map<V, Double> p0);
    
    RFuture<Integer> addAllIfAbsentAsync(final Map<V, Double> p0);
    
    RFuture<Integer> addAllIfExistAsync(final Map<V, Double> p0);
    
    RFuture<Integer> addAllIfGreaterAsync(final Map<V, Double> p0);
    
    RFuture<Integer> addAllIfLessAsync(final Map<V, Double> p0);
    
    RFuture<Integer> removeRangeByScoreAsync(final double p0, final boolean p1, final double p2, final boolean p3);
    
    RFuture<Integer> removeRangeByRankAsync(final int p0, final int p1);
    
    RFuture<Integer> rankAsync(final V p0);
    
    RFuture<RankedEntry<V>> rankEntryAsync(final V p0);
    
    RFuture<Integer> revRankAsync(final V p0);
    
    RFuture<RankedEntry<V>> revRankEntryAsync(final V p0);
    
    RFuture<List<Integer>> revRankAsync(final Collection<V> p0);
    
    RFuture<Double> getScoreAsync(final V p0);
    
    RFuture<List<Double>> getScoreAsync(final Collection<V> p0);
    
    RFuture<Boolean> addAsync(final double p0, final V p1);
    
    RFuture<Integer> addAndGetRankAsync(final double p0, final V p1);
    
    RFuture<Integer> addAndGetRevRankAsync(final double p0, final V p1);
    
    RFuture<List<Integer>> addAndGetRevRankAsync(final Map<? extends V, Double> p0);
    
    @Deprecated
    RFuture<Boolean> tryAddAsync(final double p0, final V p1);
    
    RFuture<Boolean> addIfAbsentAsync(final double p0, final V p1);
    
    RFuture<Boolean> addIfExistsAsync(final double p0, final V p1);
    
    RFuture<Boolean> addIfLessAsync(final double p0, final V p1);
    
    RFuture<Boolean> addIfGreaterAsync(final double p0, final V p1);
    
    RFuture<Boolean> removeAsync(final V p0);
    
    RFuture<Boolean> replaceAsync(final V p0, final V p1);
    
    RFuture<Integer> sizeAsync();
    
    RFuture<Boolean> containsAsync(final Object p0);
    
    RFuture<Boolean> containsAllAsync(final Collection<?> p0);
    
    RFuture<Boolean> removeAllAsync(final Collection<?> p0);
    
    RFuture<Boolean> retainAllAsync(final Collection<?> p0);
    
    RFuture<Double> addScoreAsync(final V p0, final Number p1);
    
    RFuture<Integer> addScoreAndGetRevRankAsync(final V p0, final Number p1);
    
    RFuture<Integer> addScoreAndGetRankAsync(final V p0, final Number p1);
    
    RFuture<Integer> rangeToAsync(final String p0, final int p1, final int p2);
    
    RFuture<Integer> rangeToAsync(final String p0, final double p1, final boolean p2, final double p3, final boolean p4);
    
    RFuture<Integer> rangeToAsync(final String p0, final double p1, final boolean p2, final double p3, final boolean p4, final int p5, final int p6);
    
    RFuture<Integer> revRangeToAsync(final String p0, final int p1, final int p2);
    
    RFuture<Integer> revRangeToAsync(final String p0, final double p1, final boolean p2, final double p3, final boolean p4);
    
    RFuture<Integer> revRangeToAsync(final String p0, final double p1, final boolean p2, final double p3, final boolean p4, final int p5, final int p6);
    
    RFuture<Collection<V>> valueRangeAsync(final int p0, final int p1);
    
    RFuture<Collection<V>> valueRangeReversedAsync(final int p0, final int p1);
    
    RFuture<Collection<ScoredEntry<V>>> entryRangeAsync(final int p0, final int p1);
    
    RFuture<Collection<ScoredEntry<V>>> entryRangeReversedAsync(final int p0, final int p1);
    
    RFuture<Collection<V>> valueRangeAsync(final double p0, final boolean p1, final double p2, final boolean p3);
    
    RFuture<Collection<V>> valueRangeReversedAsync(final double p0, final boolean p1, final double p2, final boolean p3);
    
    RFuture<Collection<ScoredEntry<V>>> entryRangeAsync(final double p0, final boolean p1, final double p2, final boolean p3);
    
    RFuture<Collection<V>> valueRangeAsync(final double p0, final boolean p1, final double p2, final boolean p3, final int p4, final int p5);
    
    RFuture<Collection<V>> valueRangeReversedAsync(final double p0, final boolean p1, final double p2, final boolean p3, final int p4, final int p5);
    
    RFuture<Collection<ScoredEntry<V>>> entryRangeAsync(final double p0, final boolean p1, final double p2, final boolean p3, final int p4, final int p5);
    
    RFuture<Collection<ScoredEntry<V>>> entryRangeReversedAsync(final double p0, final boolean p1, final double p2, final boolean p3);
    
    RFuture<Collection<ScoredEntry<V>>> entryRangeReversedAsync(final double p0, final boolean p1, final double p2, final boolean p3, final int p4, final int p5);
    
    RFuture<Integer> countAsync(final double p0, final boolean p1, final double p2, final boolean p3);
    
    RFuture<Collection<V>> readAllAsync();
    
    RFuture<Integer> intersectionAsync(final String... p0);
    
    RFuture<Integer> intersectionAsync(final RScoredSortedSet.Aggregate p0, final String... p1);
    
    RFuture<Integer> intersectionAsync(final Map<String, Double> p0);
    
    RFuture<Integer> intersectionAsync(final RScoredSortedSet.Aggregate p0, final Map<String, Double> p1);
    
    RFuture<Collection<V>> readIntersectionAsync(final String... p0);
    
    RFuture<Collection<V>> readIntersectionAsync(final RScoredSortedSet.Aggregate p0, final String... p1);
    
    RFuture<Collection<V>> readIntersectionAsync(final Map<String, Double> p0);
    
    RFuture<Collection<V>> readIntersectionAsync(final RScoredSortedSet.Aggregate p0, final Map<String, Double> p1);
    
    RFuture<Integer> countIntersectionAsync(final String... p0);
    
    RFuture<Integer> countIntersectionAsync(final int p0, final String... p1);
    
    RFuture<Integer> unionAsync(final String... p0);
    
    RFuture<Integer> unionAsync(final RScoredSortedSet.Aggregate p0, final String... p1);
    
    RFuture<Integer> unionAsync(final Map<String, Double> p0);
    
    RFuture<Integer> unionAsync(final RScoredSortedSet.Aggregate p0, final Map<String, Double> p1);
    
    RFuture<Collection<V>> readUnionAsync(final String... p0);
    
    RFuture<Collection<V>> readUnionAsync(final RScoredSortedSet.Aggregate p0, final String... p1);
    
    RFuture<Collection<V>> readUnionAsync(final Map<String, Double> p0);
    
    RFuture<Collection<V>> readUnionAsync(final RScoredSortedSet.Aggregate p0, final Map<String, Double> p1);
    
    RFuture<Collection<V>> readDiffAsync(final String... p0);
    
    RFuture<Integer> diffAsync(final String... p0);
    
    RFuture<Integer> addListenerAsync(final ObjectListener p0);
}

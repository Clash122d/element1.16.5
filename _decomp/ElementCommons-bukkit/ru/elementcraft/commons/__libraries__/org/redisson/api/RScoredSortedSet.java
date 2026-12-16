// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.Iterator;
import java.util.stream.Stream;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RankedEntry;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.ScoredEntry;
import java.util.Collection;
import java.util.concurrent.CompletionStage;
import java.util.function.Function;
import java.util.function.Consumer;
import java.util.Map;
import java.util.List;
import java.time.Duration;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.api.mapreduce.RCollectionMapReduce;
import java.util.Set;

public interface RScoredSortedSet<V> extends RScoredSortedSetAsync<V>, Iterable<V>, RExpirable, RSortable<Set<V>>
{
     <KOut, VOut> RCollectionMapReduce<V, KOut, VOut> mapReduce();
    
    V pollLastFromAny(final long p0, final TimeUnit p1, final String... p2);
    
    List<V> pollLastFromAny(final Duration p0, final int p1, final String... p2);
    
    List<V> pollLastFromAny(final int p0, final String... p1);
    
    Map<String, Map<V, Double>> pollLastEntriesFromAny(final int p0, final String... p1);
    
    Map<String, Map<V, Double>> pollLastEntriesFromAny(final Duration p0, final int p1, final String... p2);
    
    V pollFirstFromAny(final long p0, final TimeUnit p1, final String... p2);
    
    List<V> pollFirstFromAny(final Duration p0, final int p1, final String... p2);
    
    List<V> pollFirstFromAny(final int p0, final String... p1);
    
    Map<String, Map<V, Double>> pollFirstEntriesFromAny(final int p0, final String... p1);
    
    Map<String, Map<V, Double>> pollFirstEntriesFromAny(final Duration p0, final int p1, final String... p2);
    
    V takeFirst();
    
    V takeLast();
    
    @Deprecated
    int subscribeOnFirstElements(final Consumer<V> p0);
    
    @Deprecated
    int subscribeOnLastElements(final Consumer<V> p0);
    
    int subscribeOnFirstElements(final Function<V, CompletionStage<Void>> p0);
    
    int subscribeOnLastElements(final Function<V, CompletionStage<Void>> p0);
    
    void unsubscribe(final int p0);
    
    V pollFirst(final long p0, final TimeUnit p1);
    
    List<V> pollFirst(final Duration p0, final int p1);
    
    V pollLast(final long p0, final TimeUnit p1);
    
    List<V> pollLast(final Duration p0, final int p1);
    
    Collection<V> pollFirst(final int p0);
    
    Collection<V> pollLast(final int p0);
    
    V pollFirst();
    
    ScoredEntry<V> pollFirstEntry();
    
    List<ScoredEntry<V>> pollFirstEntries(final int p0);
    
    List<ScoredEntry<V>> pollFirstEntries(final Duration p0, final int p1);
    
    V pollLast();
    
    ScoredEntry<V> pollLastEntry();
    
    List<ScoredEntry<V>> pollLastEntries(final int p0);
    
    List<ScoredEntry<V>> pollLastEntries(final Duration p0, final int p1);
    
    V first();
    
    ScoredEntry<V> firstEntry();
    
    V last();
    
    ScoredEntry<V> lastEntry();
    
    Double firstScore();
    
    Double lastScore();
    
    V random();
    
    Collection<V> random(final int p0);
    
    Map<V, Double> randomEntries(final int p0);
    
    int addAll(final Map<V, Double> p0);
    
    int addAllIfAbsent(final Map<V, Double> p0);
    
    int addAllIfExist(final Map<V, Double> p0);
    
    int addAllIfGreater(final Map<V, Double> p0);
    
    int addAllIfLess(final Map<V, Double> p0);
    
    int removeRangeByScore(final double p0, final boolean p1, final double p2, final boolean p3);
    
    int removeRangeByRank(final int p0, final int p1);
    
    Integer rank(final V p0);
    
    RankedEntry<V> rankEntry(final V p0);
    
    Integer revRank(final V p0);
    
    RankedEntry<V> revRankEntry(final V p0);
    
    List<Integer> revRank(final Collection<V> p0);
    
    Double getScore(final V p0);
    
    List<Double> getScore(final List<V> p0);
    
    boolean add(final double p0, final V p1);
    
    Integer addAndGetRank(final double p0, final V p1);
    
    Integer addAndGetRevRank(final double p0, final V p1);
    
    List<Integer> addAndGetRevRank(final Map<? extends V, Double> p0);
    
    @Deprecated
    boolean tryAdd(final double p0, final V p1);
    
    boolean addIfAbsent(final double p0, final V p1);
    
    boolean addIfExists(final double p0, final V p1);
    
    boolean addIfLess(final double p0, final V p1);
    
    boolean addIfGreater(final double p0, final V p1);
    
    boolean replace(final V p0, final V p1);
    
    int size();
    
    boolean isEmpty();
    
    Stream<V> stream();
    
    Stream<V> stream(final String p0);
    
    Stream<V> stream(final int p0);
    
    Stream<V> stream(final String p0, final int p1);
    
    Iterator<V> iterator(final String p0);
    
    Iterator<V> iterator(final int p0);
    
    Iterator<V> iterator(final String p0, final int p1);
    
    Iterator<ScoredEntry<V>> entryIterator();
    
    Iterator<ScoredEntry<V>> entryIterator(final String p0);
    
    Iterator<ScoredEntry<V>> entryIterator(final int p0);
    
    Iterator<ScoredEntry<V>> entryIterator(final String p0, final int p1);
    
    Iterator<V> distributedIterator(final int p0);
    
    Iterator<V> distributedIterator(final String p0);
    
    Iterator<V> distributedIterator(final String p0, final String p1, final int p2);
    
    boolean contains(final Object p0);
    
    Object[] toArray();
    
     <T> T[] toArray(final T[] p0);
    
    boolean remove(final Object p0);
    
    boolean containsAll(final Collection<?> p0);
    
    boolean removeAll(final Collection<?> p0);
    
    boolean retainAll(final Collection<?> p0);
    
    void clear();
    
    Double addScore(final V p0, final Number p1);
    
    Integer addScoreAndGetRank(final V p0, final Number p1);
    
    Integer addScoreAndGetRevRank(final V p0, final Number p1);
    
    int rangeTo(final String p0, final int p1, final int p2);
    
    int rangeTo(final String p0, final double p1, final boolean p2, final double p3, final boolean p4);
    
    int rangeTo(final String p0, final double p1, final boolean p2, final double p3, final boolean p4, final int p5, final int p6);
    
    int revRangeTo(final String p0, final int p1, final int p2);
    
    int revRangeTo(final String p0, final double p1, final boolean p2, final double p3, final boolean p4);
    
    int revRangeTo(final String p0, final double p1, final boolean p2, final double p3, final boolean p4, final int p5, final int p6);
    
    Collection<V> valueRange(final int p0, final int p1);
    
    Collection<V> valueRangeReversed(final int p0, final int p1);
    
    Collection<ScoredEntry<V>> entryRange(final int p0, final int p1);
    
    Collection<ScoredEntry<V>> entryRangeReversed(final int p0, final int p1);
    
    Collection<V> valueRange(final double p0, final boolean p1, final double p2, final boolean p3);
    
    Collection<V> valueRangeReversed(final double p0, final boolean p1, final double p2, final boolean p3);
    
    Collection<ScoredEntry<V>> entryRange(final double p0, final boolean p1, final double p2, final boolean p3);
    
    Collection<V> valueRange(final double p0, final boolean p1, final double p2, final boolean p3, final int p4, final int p5);
    
    Collection<V> valueRangeReversed(final double p0, final boolean p1, final double p2, final boolean p3, final int p4, final int p5);
    
    Collection<ScoredEntry<V>> entryRange(final double p0, final boolean p1, final double p2, final boolean p3, final int p4, final int p5);
    
    Collection<ScoredEntry<V>> entryRangeReversed(final double p0, final boolean p1, final double p2, final boolean p3);
    
    Collection<ScoredEntry<V>> entryRangeReversed(final double p0, final boolean p1, final double p2, final boolean p3, final int p4, final int p5);
    
    int count(final double p0, final boolean p1, final double p2, final boolean p3);
    
    Collection<V> readAll();
    
    int intersection(final String... p0);
    
    int intersection(final Aggregate p0, final String... p1);
    
    int intersection(final Map<String, Double> p0);
    
    int intersection(final Aggregate p0, final Map<String, Double> p1);
    
    Collection<V> readIntersection(final String... p0);
    
    Collection<V> readIntersection(final Aggregate p0, final String... p1);
    
    Collection<V> readIntersection(final Map<String, Double> p0);
    
    Integer countIntersection(final String... p0);
    
    Integer countIntersection(final int p0, final String... p1);
    
    Collection<V> readIntersection(final Aggregate p0, final Map<String, Double> p1);
    
    int union(final String... p0);
    
    int union(final Aggregate p0, final String... p1);
    
    int union(final Map<String, Double> p0);
    
    int union(final Aggregate p0, final Map<String, Double> p1);
    
    Collection<V> readUnion(final String... p0);
    
    Collection<V> readUnion(final Aggregate p0, final String... p1);
    
    Collection<V> readUnion(final Map<String, Double> p0);
    
    Collection<V> readUnion(final Aggregate p0, final Map<String, Double> p1);
    
    Collection<V> readDiff(final String... p0);
    
    int diff(final String... p0);
    
    int addListener(final ObjectListener p0);
    
    public enum Aggregate
    {
        SUM, 
        MAX, 
        MIN;
    }
}

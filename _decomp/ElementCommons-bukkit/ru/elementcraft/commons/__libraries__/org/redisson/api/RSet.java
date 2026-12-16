// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.api.mapreduce.RCollectionMapReduce;
import java.util.Iterator;
import java.util.stream.Stream;
import java.util.Collection;
import java.util.Set;

public interface RSet<V> extends Set<V>, RExpirable, RSetAsync<V>, RSortable<Set<V>>
{
    int addAllCounted(final Collection<? extends V> p0);
    
    int removeAllCounted(final Collection<? extends V> p0);
    
    RCountDownLatch getCountDownLatch(final V p0);
    
    RPermitExpirableSemaphore getPermitExpirableSemaphore(final V p0);
    
    RSemaphore getSemaphore(final V p0);
    
    RLock getFairLock(final V p0);
    
    RReadWriteLock getReadWriteLock(final V p0);
    
    RLock getLock(final V p0);
    
    Stream<V> stream(final int p0);
    
    Stream<V> stream(final String p0, final int p1);
    
    Stream<V> stream(final String p0);
    
    Iterator<V> iterator(final int p0);
    
    Iterator<V> iterator(final String p0, final int p1);
    
    Iterator<V> iterator(final String p0);
    
    Iterator<V> distributedIterator(final int p0);
    
    Iterator<V> distributedIterator(final String p0);
    
    Iterator<V> distributedIterator(final String p0, final String p1, final int p2);
    
     <KOut, VOut> RCollectionMapReduce<V, KOut, VOut> mapReduce();
    
    Set<V> removeRandom(final int p0);
    
    V removeRandom();
    
    V random();
    
    Set<V> random(final int p0);
    
    boolean move(final String p0, final V p1);
    
    Set<V> readAll();
    
    int union(final String... p0);
    
    Set<V> readUnion(final String... p0);
    
    int diff(final String... p0);
    
    Set<V> readDiff(final String... p0);
    
    int intersection(final String... p0);
    
    Set<V> readIntersection(final String... p0);
    
    Integer countIntersection(final String... p0);
    
    Integer countIntersection(final int p0, final String... p1);
    
    boolean tryAdd(final V... p0);
    
    List<V> containsEach(final Collection<V> p0);
    
    int addListener(final ObjectListener p0);
}

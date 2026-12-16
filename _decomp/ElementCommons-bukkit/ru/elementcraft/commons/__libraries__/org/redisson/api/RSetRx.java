// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.List;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Maybe;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;
import java.util.Collection;
import java.util.Set;

public interface RSetRx<V> extends RCollectionRx<V>, RSortableRx<Set<V>>
{
    Single<Integer> addAllCounted(final Collection<? extends V> p0);
    
    Single<Integer> removeAllCounted(final Collection<? extends V> p0);
    
    RPermitExpirableSemaphoreRx getPermitExpirableSemaphore(final V p0);
    
    RSemaphoreRx getSemaphore(final V p0);
    
    RLockRx getFairLock(final V p0);
    
    RReadWriteLockRx getReadWriteLock(final V p0);
    
    RLockRx getLock(final V p0);
    
    Flowable<V> iterator(final int p0);
    
    Flowable<V> iterator(final String p0, final int p1);
    
    Flowable<V> iterator(final String p0);
    
    Single<Set<V>> removeRandom(final int p0);
    
    Maybe<V> removeRandom();
    
    Maybe<V> random();
    
    Single<Set<V>> random(final int p0);
    
    Single<Boolean> move(final String p0, final V p1);
    
    Single<Set<V>> readAll();
    
    Single<Integer> union(final String... p0);
    
    Single<Set<V>> readUnion(final String... p0);
    
    Single<Integer> diff(final String... p0);
    
    Single<Set<V>> readDiff(final String... p0);
    
    Single<Integer> intersection(final String... p0);
    
    Single<Integer> countIntersection(final String... p0);
    
    Single<Integer> countIntersection(final int p0, final String... p1);
    
    Single<Set<V>> readIntersection(final String... p0);
    
    Single<Boolean> tryAdd(final V... p0);
    
    Single<List<V>> containsEach(final Collection<V> p0);
    
    Single<Integer> addListener(final ObjectListener p0);
}

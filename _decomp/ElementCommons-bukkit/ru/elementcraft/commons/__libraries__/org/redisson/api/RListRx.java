// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Maybe;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;
import java.util.List;

public interface RListRx<V> extends RCollectionRx<V>, RSortableRx<List<V>>
{
    Single<List<V>> get(final int... p0);
    
    Single<Integer> addAfter(final V p0, final V p1);
    
    Single<Integer> addBefore(final V p0, final V p1);
    
    Flowable<V> descendingIterator();
    
    Flowable<V> descendingIterator(final int p0);
    
    Flowable<V> iterator(final int p0);
    
    Single<Integer> lastIndexOf(final Object p0);
    
    Single<Integer> indexOf(final Object p0);
    
    Completable add(final int p0, final V p1);
    
    Single<Boolean> addAll(final int p0, final Collection<? extends V> p1);
    
    Completable fastSet(final int p0, final V p1);
    
    Maybe<V> set(final int p0, final V p1);
    
    Maybe<V> get(final int p0);
    
    Maybe<V> remove(final int p0);
    
    Single<List<V>> readAll();
    
    Completable trim(final int p0, final int p1);
    
    Completable fastRemove(final int p0);
    
    Single<List<V>> range(final int p0);
    
    Single<List<V>> range(final int p0, final int p1);
    
    Single<Integer> addListener(final ObjectListener p0);
}

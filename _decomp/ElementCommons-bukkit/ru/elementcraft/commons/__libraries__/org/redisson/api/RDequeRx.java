// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.org.redisson.api.queue.DequeMoveArgs;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Maybe;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public interface RDequeRx<V> extends RQueueRx<V>
{
    Single<Integer> addFirstIfExists(final V... p0);
    
    Single<Integer> addLastIfExists(final V... p0);
    
    Single<Integer> addFirst(final V... p0);
    
    Single<Integer> addLast(final V... p0);
    
    Flowable<V> descendingIterator();
    
    Single<Boolean> removeLastOccurrence(final Object p0);
    
    Maybe<V> removeLast();
    
    Maybe<V> removeFirst();
    
    Single<Boolean> removeFirstOccurrence(final Object p0);
    
    Completable push(final V p0);
    
    Maybe<V> pop();
    
    Maybe<V> pollLast();
    
    Maybe<V> pollFirst();
    
    Flowable<V> pollLast(final int p0);
    
    Flowable<V> pollFirst(final int p0);
    
    Maybe<V> peekLast();
    
    Maybe<V> peekFirst();
    
    Single<Boolean> offerLast(final V p0);
    
    Maybe<V> getLast();
    
    Completable addLast(final V p0);
    
    Completable addFirst(final V p0);
    
    Single<Boolean> offerFirst(final V p0);
    
    Maybe<V> move(final DequeMoveArgs p0);
}

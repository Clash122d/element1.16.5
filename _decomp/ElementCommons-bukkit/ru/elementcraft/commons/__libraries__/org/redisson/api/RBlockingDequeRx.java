// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Maybe;
import java.util.concurrent.TimeUnit;

public interface RBlockingDequeRx<V> extends RDequeRx<V>, RBlockingQueueRx<V>
{
    Maybe<V> pollFirstFromAny(final long p0, final TimeUnit p1, final String... p2);
    
    Maybe<V> pollLastFromAny(final long p0, final TimeUnit p1, final String... p2);
    
    Completable putFirst(final V p0);
    
    Completable putLast(final V p0);
    
    Maybe<V> pollLast(final long p0, final TimeUnit p1);
    
    Single<V> takeLast();
    
    Maybe<V> pollFirst(final long p0, final TimeUnit p1);
    
    Single<V> takeFirst();
    
    Flowable<V> takeFirstElements();
    
    Flowable<V> takeLastElements();
}

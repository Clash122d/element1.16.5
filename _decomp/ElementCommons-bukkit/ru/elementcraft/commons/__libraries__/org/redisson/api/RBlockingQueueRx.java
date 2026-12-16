// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Maybe;
import java.util.concurrent.TimeUnit;

public interface RBlockingQueueRx<V> extends RQueueRx<V>
{
    Maybe<V> pollFromAny(final long p0, final TimeUnit p1, final String... p2);
    
    Maybe<Entry<String, V>> pollFromAnyWithName(final Duration p0, final String... p1) throws InterruptedException;
    
    Maybe<Entry<String, V>> pollLastFromAnyWithName(final Duration p0, final String... p1) throws InterruptedException;
    
    Maybe<Map<String, List<V>>> pollFirstFromAny(final Duration p0, final int p1, final String... p2);
    
    Maybe<Map<String, List<V>>> pollLastFromAny(final Duration p0, final int p1, final String... p2);
    
    Single<Integer> drainTo(final Collection<? super V> p0, final int p1);
    
    Single<Integer> drainTo(final Collection<? super V> p0);
    
    Maybe<V> pollLastAndOfferFirstTo(final String p0, final long p1, final TimeUnit p2);
    
    Maybe<V> poll(final long p0, final TimeUnit p1);
    
    Single<V> take();
    
    Single<V> takeLastAndOfferFirstTo(final String p0);
    
    Completable put(final V p0);
    
    Flowable<V> takeElements();
}

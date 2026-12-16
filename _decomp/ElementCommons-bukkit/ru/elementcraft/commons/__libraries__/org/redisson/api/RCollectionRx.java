// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;

public interface RCollectionRx<V> extends RExpirableRx
{
    Flowable<V> iterator();
    
    Single<Boolean> retainAll(final Collection<?> p0);
    
    Single<Boolean> removeAll(final Collection<?> p0);
    
    Single<Boolean> contains(final V p0);
    
    Single<Boolean> containsAll(final Collection<?> p0);
    
    Single<Boolean> remove(final V p0);
    
    Single<Integer> size();
    
    Single<Boolean> add(final V p0);
    
    Single<Boolean> addAll(final Publisher<? extends V> p0);
    
    Single<Boolean> addAll(final Collection<? extends V> p0);
}

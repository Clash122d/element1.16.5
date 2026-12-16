// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.List;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Maybe;

public interface RQueueRx<V> extends RCollectionRx<V>
{
    Maybe<V> peek();
    
    Maybe<V> poll();
    
    Single<List<V>> poll(final int p0);
    
    Single<Boolean> offer(final V p0);
    
    Maybe<V> pollLastAndOfferFirstTo(final String p0);
    
    Single<List<V>> readAll();
    
    Single<Integer> addListener(final ObjectListener p0);
}

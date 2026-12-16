// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public interface RRingBufferRx<V> extends RQueueRx<V>
{
    Single<Boolean> trySetCapacity(final int p0);
    
    Completable setCapacity(final int p0);
    
    Single<Integer> remainingCapacity();
    
    Single<Integer> capacity();
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public interface RHyperLogLogRx<V> extends RExpirableRx
{
    Single<Boolean> add(final V p0);
    
    Single<Boolean> addAll(final Collection<V> p0);
    
    Single<Long> count();
    
    Single<Long> countWith(final String... p0);
    
    Completable mergeWith(final String... p0);
}

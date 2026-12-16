// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.Collection;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public interface RBloomFilterRx<T> extends RExpirableRx
{
    Single<Boolean> add(final T p0);
    
    Single<Long> add(final Collection<T> p0);
    
    Single<Boolean> contains(final T p0);
    
    Single<Long> contains(final Collection<T> p0);
    
    Single<Boolean> tryInit(final long p0, final double p1);
    
    Single<Long> getExpectedInsertions();
    
    Single<Double> getFalseProbability();
    
    Single<Long> getSize();
    
    Single<Integer> getHashIterations();
    
    Single<Long> count();
}

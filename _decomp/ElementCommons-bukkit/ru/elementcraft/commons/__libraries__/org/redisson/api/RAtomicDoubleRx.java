// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public interface RAtomicDoubleRx extends RExpirableRx
{
    Single<Boolean> compareAndSet(final double p0, final double p1);
    
    Single<Double> addAndGet(final double p0);
    
    Single<Double> decrementAndGet();
    
    Single<Double> get();
    
    Single<Double> getAndDelete();
    
    Single<Double> getAndAdd(final double p0);
    
    Single<Double> getAndSet(final double p0);
    
    Single<Double> incrementAndGet();
    
    Single<Double> getAndIncrement();
    
    Single<Double> getAndDecrement();
    
    Completable set(final double p0);
    
    Single<Boolean> setIfLess(final double p0, final double p1);
    
    Single<Boolean> setIfGreater(final double p0, final double p1);
}

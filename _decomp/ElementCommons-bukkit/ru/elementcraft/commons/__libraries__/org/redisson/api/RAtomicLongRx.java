// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public interface RAtomicLongRx extends RExpirableRx
{
    Single<Boolean> compareAndSet(final long p0, final long p1);
    
    Single<Long> addAndGet(final long p0);
    
    Single<Long> decrementAndGet();
    
    Single<Long> get();
    
    Single<Long> getAndDelete();
    
    Single<Long> getAndAdd(final long p0);
    
    Single<Long> getAndSet(final long p0);
    
    Single<Long> incrementAndGet();
    
    Single<Long> getAndIncrement();
    
    Single<Long> getAndDecrement();
    
    Completable set(final long p0);
    
    Single<Boolean> setIfLess(final long p0, final long p1);
    
    Single<Boolean> setIfGreater(final long p0, final long p1);
}

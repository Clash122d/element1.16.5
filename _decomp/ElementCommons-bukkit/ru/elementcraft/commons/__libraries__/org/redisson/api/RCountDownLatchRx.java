// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;

public interface RCountDownLatchRx extends RObjectRx
{
    Completable await();
    
    Single<Boolean> await(final long p0, final TimeUnit p1);
    
    Completable countDown();
    
    Single<Long> getCount();
    
    Single<Boolean> trySetCount(final long p0);
}

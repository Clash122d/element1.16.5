// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Maybe;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public interface RFencedLockRx extends RLockRx
{
    Single<Long> getToken();
    
    Single<Long> lockAndGetToken();
    
    Single<Long> lockAndGetToken(final long p0, final TimeUnit p1);
    
    Maybe<Long> tryLockAndGetToken();
    
    Maybe<Long> tryLockAndGetToken(final long p0, final TimeUnit p1);
    
    Maybe<Long> tryLockAndGetToken(final long p0, final long p1, final TimeUnit p2);
}

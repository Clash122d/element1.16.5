// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public interface RTransferQueueRx<V> extends RBlockingQueueRx<V>
{
    Single<Boolean> tryTransfer(final V p0);
    
    Completable transfer(final V p0);
    
    Single<Boolean> tryTransfer(final V p0, final long p1, final TimeUnit p2);
}

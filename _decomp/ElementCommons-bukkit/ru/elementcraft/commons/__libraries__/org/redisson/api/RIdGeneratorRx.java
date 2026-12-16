// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public interface RIdGeneratorRx extends RExpirableRx
{
    Single<Boolean> tryInit(final long p0, final long p1);
    
    Single<Long> nextId();
}

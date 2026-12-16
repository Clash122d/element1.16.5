// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;
import java.util.concurrent.TimeUnit;

public interface RMultimapCacheRx<K, V>
{
    Single<Boolean> expireKey(final K p0, final long p1, final TimeUnit p2);
}

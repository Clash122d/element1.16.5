// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.concurrent.TimeUnit;

public interface RMultimapCacheAsync<K, V> extends RMultimapAsync<K, V>
{
    RFuture<Boolean> expireKeyAsync(final K p0, final long p1, final TimeUnit p2);
}

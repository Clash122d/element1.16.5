// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.concurrent.TimeUnit;

public interface RMultimapCache<K, V> extends RMultimap<K, V>, RMultimapCacheAsync<K, V>
{
    boolean expireKey(final K p0, final long p1, final TimeUnit p2);
}

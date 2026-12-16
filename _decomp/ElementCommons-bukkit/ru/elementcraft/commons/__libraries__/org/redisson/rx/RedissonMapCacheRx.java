// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.rx;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RMap;

public class RedissonMapCacheRx<K, V> extends RedissonMapRx<K, V>
{
    public RedissonMapCacheRx(final RMap<K, V> instance, final CommandRxExecutor executor) {
        super(instance, executor);
    }
}

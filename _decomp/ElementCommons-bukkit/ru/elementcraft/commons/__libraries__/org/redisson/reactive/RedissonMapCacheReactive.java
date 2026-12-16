// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.reactive;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RMap;

public class RedissonMapCacheReactive<K, V> extends RedissonMapReactive<K, V>
{
    public RedissonMapCacheReactive(final RMap<K, V> map, final CommandReactiveExecutor commandExecutor) {
        super(map, commandExecutor);
    }
}

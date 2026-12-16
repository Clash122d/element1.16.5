// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.reactive;

import ru.elementcraft.commons.__libraries__.org.redisson.BaseRedissonList;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonList;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RListReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RListMultimap;

public class RedissonListMultimapCacheReactive<K, V>
{
    private final RListMultimap<K, V> instance;
    private final CommandReactiveExecutor commandExecutor;
    
    public RedissonListMultimapCacheReactive(final RListMultimap<K, V> instance, final CommandReactiveExecutor commandExecutor) {
        this.instance = instance;
        this.commandExecutor = commandExecutor;
    }
    
    public RListReactive<V> get(final K key) {
        final RedissonList<V> list = (RedissonList)this.instance.get(key);
        return ReactiveProxyBuilder.create(this.commandExecutor, list, new RedissonListReactive((BaseRedissonList<Object>)list), RListReactive.class);
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.reactive;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RSet;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonSet;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSetReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonReactiveClient;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSetMultimap;

public class RedissonSetMultimapCacheReactive<K, V>
{
    private final RSetMultimap<K, V> instance;
    private final CommandReactiveExecutor commandExecutor;
    private final RedissonReactiveClient redisson;
    
    public RedissonSetMultimapCacheReactive(final RSetMultimap<K, V> instance, final CommandReactiveExecutor commandExecutor, final RedissonReactiveClient redisson) {
        this.instance = instance;
        this.redisson = redisson;
        this.commandExecutor = commandExecutor;
    }
    
    public RSetReactive<V> get(final K key) {
        final RedissonSet<V> set = (RedissonSet)this.instance.get(key);
        return ReactiveProxyBuilder.create(this.commandExecutor, set, new RedissonSetReactive((RSet<Object>)set, this.redisson), RSetReactive.class);
    }
}

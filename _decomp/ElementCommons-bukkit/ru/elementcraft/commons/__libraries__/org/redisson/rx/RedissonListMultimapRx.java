// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.rx;

import ru.elementcraft.commons.__libraries__.org.redisson.BaseRedissonList;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonList;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RListRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RListMultimap;

public class RedissonListMultimapRx<K, V>
{
    private final CommandRxExecutor commandExecutor;
    private final RListMultimap<K, V> instance;
    
    public RedissonListMultimapRx(final RListMultimap<K, V> instance, final CommandRxExecutor commandExecutor) {
        this.instance = instance;
        this.commandExecutor = commandExecutor;
    }
    
    public RListRx<V> get(final K key) {
        final RedissonList<V> list = (RedissonList)this.instance.get(key);
        return RxProxyBuilder.create(this.commandExecutor, list, new RedissonListRx((BaseRedissonList<Object>)list), RListRx.class);
    }
}

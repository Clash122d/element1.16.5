// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.rx;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RSet;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonSet;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSetRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSetMultimap;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonRxClient;

public class RedissonSetMultimapRx<K, V>
{
    private final RedissonRxClient redisson;
    private final CommandRxExecutor commandExecutor;
    private final RSetMultimap<K, V> instance;
    
    public RedissonSetMultimapRx(final RSetMultimap<K, V> instance, final CommandRxExecutor commandExecutor, final RedissonRxClient redisson) {
        this.instance = instance;
        this.redisson = redisson;
        this.commandExecutor = commandExecutor;
    }
    
    public RSetRx<V> get(final K key) {
        final RedissonSet<V> set = (RedissonSet)this.instance.get(key);
        return RxProxyBuilder.create(this.commandExecutor, set, new RedissonSetRx((RSet<Object>)set, this.redisson), RSetRx.class);
    }
}

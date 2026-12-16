// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.reactive;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RSet;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSetReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonSetMultimap;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonReactiveClient;

public class RedissonSetMultimapReactive<K, V>
{
    private final RedissonReactiveClient redisson;
    private final CommandReactiveExecutor commandExecutor;
    private final RedissonSetMultimap<K, V> instance;
    
    public RedissonSetMultimapReactive(final CommandReactiveExecutor commandExecutor, final String name, final RedissonReactiveClient redisson) {
        this.instance = new RedissonSetMultimap<K, V>(commandExecutor, name);
        this.redisson = redisson;
        this.commandExecutor = commandExecutor;
    }
    
    public RedissonSetMultimapReactive(final Codec codec, final CommandReactiveExecutor commandExecutor, final String name, final RedissonReactiveClient redisson) {
        this.instance = new RedissonSetMultimap<K, V>(codec, commandExecutor, name);
        this.redisson = redisson;
        this.commandExecutor = commandExecutor;
    }
    
    public RSetReactive<V> get(final K key) {
        final RSet<V> set = this.instance.get(key);
        return ReactiveProxyBuilder.create(this.commandExecutor, set, new RedissonSetReactive((RSet<Object>)set, this.redisson), RSetReactive.class);
    }
}

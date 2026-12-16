// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.reactive;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RList;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RListReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonListMultimap;

public class RedissonListMultimapReactive<K, V>
{
    private final CommandReactiveExecutor commandExecutor;
    private final RedissonListMultimap<K, V> instance;
    
    public RedissonListMultimapReactive(final CommandReactiveExecutor commandExecutor, final String name) {
        this.instance = new RedissonListMultimap<K, V>(commandExecutor, name);
        this.commandExecutor = commandExecutor;
    }
    
    public RedissonListMultimapReactive(final Codec codec, final CommandReactiveExecutor commandExecutor, final String name) {
        this.instance = new RedissonListMultimap<K, V>(codec, commandExecutor, name);
        this.commandExecutor = commandExecutor;
    }
    
    public RListReactive<V> get(final K key) {
        final RList<V> list = this.instance.get(key);
        return ReactiveProxyBuilder.create(this.commandExecutor, list, new RedissonListReactive(this.instance.getCodec(), this.commandExecutor, list.getName()), RListReactive.class);
    }
}

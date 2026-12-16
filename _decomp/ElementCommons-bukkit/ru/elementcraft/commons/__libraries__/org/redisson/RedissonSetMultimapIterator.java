// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;

public class RedissonSetMultimapIterator<K, V, M> extends RedissonMultiMapIterator<K, V, M>
{
    public RedissonSetMultimapIterator(final RedissonMultimap<K, V> map, final CommandAsyncExecutor commandExecutor, final Codec codec) {
        super(map, commandExecutor, codec);
    }
    
    @Override
    protected Iterator<V> getIterator(final String name) {
        final RedissonSet<V> set = new RedissonSet<V>(this.codec, this.commandExecutor, this.map.getValuesName(name), null);
        return set.iterator();
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.mapreduce;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RListMultimap;
import io.netty.buffer.ByteBuf;
import java.io.IOException;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.Hash;
import java.util.BitSet;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;
import ru.elementcraft.commons.__libraries__.org.redisson.api.mapreduce.RCollector;

public class Collector<K, V> implements RCollector<K, V>
{
    private RedissonClient client;
    private String name;
    private int parts;
    private Codec codec;
    private long timeout;
    private BitSet expirationsBitSet;
    
    public Collector(final Codec codec, final RedissonClient client, final String name, final int parts, final long timeout) {
        this.expirationsBitSet = new BitSet();
        this.client = client;
        this.name = name;
        this.parts = parts;
        this.codec = codec;
        this.timeout = timeout;
        this.expirationsBitSet = new BitSet(parts);
    }
    
    @Override
    public void emit(final K key, final V value) {
        try {
            final ByteBuf encodedKey = this.codec.getValueEncoder().encode(key);
            final long hash = Hash.hash64(encodedKey);
            encodedKey.release();
            final int part = (int)Math.abs(hash % this.parts);
            final String partName = this.name + ":" + part;
            final RListMultimap<K, V> multimap = this.client.getListMultimap(partName, this.codec);
            multimap.put(key, value);
            if (this.timeout > 0L && !this.expirationsBitSet.get(part)) {
                multimap.expire(Duration.ofMillis(this.timeout));
                this.expirationsBitSet.set(part);
            }
        }
        catch (final IOException e) {
            throw new IllegalArgumentException(e);
        }
    }
}

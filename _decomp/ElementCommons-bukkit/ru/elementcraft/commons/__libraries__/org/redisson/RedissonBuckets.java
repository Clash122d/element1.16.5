// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import java.util.Iterator;
import java.io.IOException;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import java.util.stream.Stream;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.decoder.BucketsDecoder;
import java.util.AbstractMap;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.MultiDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.decoder.MapGetAllDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.codec.CompositeCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.StringCodec;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBuckets;

public class RedissonBuckets implements RBuckets
{
    protected final Codec codec;
    protected final CommandAsyncExecutor commandExecutor;
    
    public RedissonBuckets(final CommandAsyncExecutor commandExecutor) {
        this(commandExecutor.getServiceManager().getCfg().getCodec(), commandExecutor);
    }
    
    public RedissonBuckets(final Codec codec, final CommandAsyncExecutor commandExecutor) {
        this.codec = commandExecutor.getServiceManager().getCodec(codec);
        this.commandExecutor = commandExecutor;
    }
    
    @Override
    public <V> Map<String, V> get(final String... keys) {
        final RFuture<Map<String, V>> future = this.getAsync(keys);
        return this.commandExecutor.get(future);
    }
    
    @Override
    public boolean trySet(final Map<String, ?> buckets) {
        final RFuture<Boolean> future = this.trySetAsync(buckets);
        return this.commandExecutor.get(future);
    }
    
    @Override
    public void set(final Map<String, ?> buckets) {
        this.commandExecutor.get(this.setAsync(buckets));
    }
    
    @Override
    public <V> RFuture<Map<String, V>> getAsync(final String... keys) {
        if (keys.length == 0) {
            return new CompletableFutureWrapper<Map<String, V>>(Collections.emptyMap());
        }
        final List<Object> keysList = Arrays.stream(keys).map(k -> this.commandExecutor.getServiceManager().getConfig().getNameMapper().map(k)).collect((Collector<? super Object, ?, List<Object>>)Collectors.toList());
        final Codec commandCodec = new CompositeCodec(StringCodec.INSTANCE, this.codec, this.codec);
        final RedisCommand<Map<Object, Object>> command = new RedisCommand<Map<Object, Object>>("MGET", new MapGetAllDecoder(keysList, 0));
        return this.commandExecutor.readBatchedAsync(commandCodec, command, (SlotCallback<Map<Object, Object>, Map<String, V>>)new SlotCallback<Map<Object, Object>, Map<String, V>>() {
            @Override
            public Map<String, V> onResult(final Collection<Map<Object, Object>> result) {
                return result.stream().flatMap(c -> c.entrySet().stream()).filter(e -> e.getKey() != null && e.getValue() != null).map(e -> {
                    final String key = RedissonBuckets.this.commandExecutor.getServiceManager().getConfig().getNameMapper().unmap(e.getKey());
                    return new AbstractMap.SimpleEntry(key, e.getValue());
                }).collect(Collectors.toMap(e -> e.getKey(), e -> e.getValue()));
            }
            
            @Override
            public RedisCommand<Map<Object, Object>> createCommand(final List<Object> keys) {
                return new RedisCommand<Map<Object, Object>>("MGET", new BucketsDecoder(keys));
            }
        }, keysList.toArray(new Object[0]));
    }
    
    @Override
    public RFuture<Boolean> trySetAsync(final Map<String, ?> buckets) {
        if (buckets.isEmpty()) {
            return new CompletableFutureWrapper<Boolean>(false);
        }
        final Map<String, ?> mappedBuckets = this.map(buckets);
        return this.commandExecutor.writeBatchedAsync(this.codec, RedisCommands.MSETNX, (SlotCallback<Boolean, Boolean>)new BooleanSlotCallback() {
            @Override
            public Object[] createParams(final List<Object> keys) {
                final List<Object> params = new ArrayList<Object>(keys.size());
                for (final Object key : keys) {
                    params.add(key);
                    try {
                        params.add(RedissonBuckets.this.codec.getValueEncoder().encode(mappedBuckets.get(key)));
                    }
                    catch (final IOException e) {
                        throw new IllegalArgumentException(e);
                    }
                }
                return params.toArray();
            }
        }, mappedBuckets.keySet().toArray(new Object[0]));
    }
    
    private Map<String, ?> map(final Map<String, ?> buckets) {
        return buckets.entrySet().stream().collect(Collectors.toMap(e -> this.commandExecutor.getServiceManager().getConfig().getNameMapper().map(e.getKey()), e -> e.getValue()));
    }
    
    @Override
    public RFuture<Void> setAsync(final Map<String, ?> buckets) {
        if (buckets.isEmpty()) {
            return new CompletableFutureWrapper<Void>((Void)null);
        }
        final Map<String, ?> mappedBuckets = this.map(buckets);
        return this.commandExecutor.writeBatchedAsync(this.codec, RedisCommands.MSET, (SlotCallback<Void, Void>)new VoidSlotCallback() {
            @Override
            public Object[] createParams(final List<Object> keys) {
                final List<Object> params = new ArrayList<Object>(keys.size());
                for (final Object key : keys) {
                    params.add(key);
                    try {
                        params.add(RedissonBuckets.this.codec.getValueEncoder().encode(mappedBuckets.get(key)));
                    }
                    catch (final IOException e) {
                        throw new IllegalArgumentException(e);
                    }
                }
                return params.toArray();
            }
        }, mappedBuckets.keySet().toArray(new Object[0]));
    }
}

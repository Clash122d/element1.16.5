// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import java.util.Iterator;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import java.util.stream.Stream;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.decoder.BucketsDecoder;
import java.util.AbstractMap;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.MultiDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.decoder.MapGetAllDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.codec.JsonCodecWrapper;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.codec.JsonCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RJsonBuckets;

public final class RedissonJsonBuckets implements RJsonBuckets
{
    protected final JsonCodec codec;
    protected final CommandAsyncExecutor commandExecutor;
    
    RedissonJsonBuckets(final JsonCodec codec, final CommandAsyncExecutor commandExecutor) {
        this.codec = codec;
        this.commandExecutor = commandExecutor;
    }
    
    @Override
    public <V> Map<String, V> get(final String... keys) {
        final RFuture<Map<String, V>> future = this.getAsync(keys);
        return this.commandExecutor.get(future);
    }
    
    @Override
    public <V> RFuture<Map<String, V>> getAsync(final String... keys) {
        return this.getAsync(this.codec, ".", keys);
    }
    
    @Override
    public <V> Map<String, V> get(final JsonCodec codec, final String path, final String... keys) {
        final RFuture<Map<String, V>> future = this.getAsync(codec, path, keys);
        return this.commandExecutor.get(future);
    }
    
    @Override
    public <V> RFuture<Map<String, V>> getAsync(final JsonCodec codec, final String path, final String... keys) {
        if (keys.length == 0) {
            return new CompletableFutureWrapper<Map<String, V>>(Collections.emptyMap());
        }
        final List<Object> keysList = Arrays.stream(keys).map(k -> this.commandExecutor.getServiceManager().getConfig().getNameMapper().map(k)).collect((Collector<? super Object, ?, List<Object>>)Collectors.toList());
        final JsonCodecWrapper jsonCodec = new JsonCodecWrapper(codec);
        final RedisCommand<Map<Object, Object>> command = new RedisCommand<Map<Object, Object>>("JSON.MGET", new MapGetAllDecoder(keysList, 0));
        return this.commandExecutor.readBatchedAsync(jsonCodec, command, (SlotCallback<Map<Object, Object>, Map<String, V>>)new SlotCallback<Map<Object, Object>, Map<String, V>>() {
            @Override
            public Map<String, V> onResult(final Collection<Map<Object, Object>> result) {
                return result.stream().flatMap(c -> c.entrySet().stream()).filter(e -> e.getKey() != null && e.getValue() != null).map(e -> {
                    final String key = RedissonJsonBuckets.this.commandExecutor.getServiceManager().getConfig().getNameMapper().unmap(e.getKey());
                    return new AbstractMap.SimpleEntry(key, e.getValue());
                }).collect(Collectors.toMap(e -> e.getKey(), e -> e.getValue()));
            }
            
            @Override
            public RedisCommand<Map<Object, Object>> createCommand(final List<Object> keys) {
                return new RedisCommand<Map<Object, Object>>("JSON.MGET", new BucketsDecoder(keys));
            }
            
            @Override
            public Object[] createParams(final List<Object> params) {
                final ArrayList<Object> newParams = new ArrayList<Object>(params);
                newParams.add(path);
                return newParams.toArray();
            }
        }, keysList.toArray(new Object[0]));
    }
    
    @Override
    public void set(final Map<String, ?> buckets) {
        this.commandExecutor.get(this.setAsync(buckets));
    }
    
    @Override
    public RFuture<Void> setAsync(final Map<String, ?> buckets) {
        return this.setAsync(this.codec, ".", buckets);
    }
    
    @Override
    public void set(final JsonCodec codec, final String path, final Map<String, ?> buckets) {
        this.commandExecutor.get(this.setAsync(codec, path, buckets));
    }
    
    @Override
    public RFuture<Void> setAsync(final JsonCodec codec, final String path, final Map<String, ?> buckets) {
        if (buckets.isEmpty()) {
            return new CompletableFutureWrapper<Void>((Void)null);
        }
        final Map<String, ?> mappedBuckets = buckets.entrySet().stream().collect(Collectors.toMap(e -> this.commandExecutor.getServiceManager().getConfig().getNameMapper().map(e.getKey()), (Function<? super Object, ?>)Map.Entry::getValue));
        final JsonCodecWrapper jsonCodec = new JsonCodecWrapper(codec);
        return this.commandExecutor.writeBatchedAsync(jsonCodec, RedisCommands.JSON_MSET, (SlotCallback<Void, Void>)new VoidSlotCallback() {
            @Override
            public Object[] createParams(final List<Object> keys) {
                final List<Object> params = new ArrayList<Object>(keys.size());
                for (final Object key : keys) {
                    params.add(key);
                    params.add(path);
                    try {
                        params.add(jsonCodec.getValueEncoder().encode(mappedBuckets.get(key)));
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

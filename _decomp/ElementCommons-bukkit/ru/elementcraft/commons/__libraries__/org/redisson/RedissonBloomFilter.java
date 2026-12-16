// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import java.time.Instant;
import java.util.Date;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.DoubleCodec;
import java.util.concurrent.TimeUnit;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.MultiDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.ObjectMapReplayDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.StringCodec;
import java.util.Iterator;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.LinkedList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.LongCodec;
import java.util.ArrayList;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.Collection;
import java.util.Arrays;
import io.netty.buffer.ByteBuf;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.Hash;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBloomFilter;

public class RedissonBloomFilter<T> extends RedissonExpirable implements RBloomFilter<T>
{
    volatile long size;
    volatile int hashIterations;
    final CommandAsyncExecutor commandExecutor;
    String configName;
    
    protected RedissonBloomFilter(final CommandAsyncExecutor commandExecutor, final String name) {
        super(commandExecutor, name);
        this.commandExecutor = commandExecutor;
        this.configName = RedissonObject.suffixName(this.getRawName(), "config");
    }
    
    protected RedissonBloomFilter(final Codec codec, final CommandAsyncExecutor commandExecutor, final String name) {
        super(codec, commandExecutor, name);
        this.commandExecutor = commandExecutor;
        this.configName = RedissonObject.suffixName(this.getRawName(), "config");
    }
    
    private int optimalNumOfHashFunctions(final long n, final long m) {
        return Math.max(1, (int)Math.round(m / (double)n * Math.log(2.0)));
    }
    
    private long optimalNumOfBits(final long n, double p) {
        if (p == 0.0) {
            p = Double.MIN_VALUE;
        }
        return (long)(-n * Math.log(p) / (Math.log(2.0) * Math.log(2.0)));
    }
    
    private long[] hash(final Object object) {
        final ByteBuf state = this.encode(object);
        try {
            return Hash.hash128(state);
        }
        finally {
            state.release();
        }
    }
    
    @Override
    public boolean add(final T object) {
        return this.add(Arrays.asList(object)) > 0L;
    }
    
    @Override
    public RFuture<Boolean> addAsync(final T object) {
        final CompletionStage<Boolean> f = this.addAsync(Arrays.asList(object)).thenApply(r -> r > 0L);
        return new CompletableFutureWrapper<Boolean>(f);
    }
    
    @Override
    public RFuture<Long> addAsync(final Collection<T> objects) {
        CompletionStage<Void> future = (CompletionStage<Void>)CompletableFuture.completedFuture((Object)null);
        if (this.size == 0L) {
            future = this.readConfigAsync();
        }
        final CompletionStage<Long> f = future.thenCompose(r -> {
            final List<Long> allIndexes = this.index(objects);
            final List<Object> params = new ArrayList<Object>();
            params.add(this.size);
            params.add(this.hashIterations);
            final int s = allIndexes.size() / objects.size();
            params.add(s);
            params.addAll(allIndexes);
            return this.commandExecutor.evalWriteAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.EVAL_LONG, "local size = redis.call('hget', KEYS[1], 'size');local hashIterations = redis.call('hget', KEYS[1], 'hashIterations');assert(size == ARGV[1] and hashIterations == ARGV[2], 'Bloom filter config has been changed')local k = 0;local c = 0;for i = 4, #ARGV, 1 do local r = redis.call('setbit', KEYS[2], ARGV[i], 1); if r == 0 then k = k + 1;end; if ((i - 4) + 1) % ARGV[3] == 0 then if k > 0 then c = c + 1;end; k = 0; end; end; return c;", Arrays.asList(this.configName, this.getRawName()), params.toArray());
        });
        return new CompletableFutureWrapper<Long>(f);
    }
    
    @Override
    public long add(final Collection<T> objects) {
        return this.get(this.addAsync(objects));
    }
    
    private long[] hash(final long hash1, final long hash2, final int iterations, final long size) {
        final long[] indexes = new long[iterations];
        long hash3 = hash1;
        for (int i = 0; i < iterations; ++i) {
            indexes[i] = (hash3 & Long.MAX_VALUE) % size;
            if (i % 2 == 0) {
                hash3 += hash2;
            }
            else {
                hash3 += hash1;
            }
        }
        return indexes;
    }
    
    @Override
    public RFuture<Long> containsAsync(final Collection<T> objects) {
        CompletionStage<Long> f = (CompletionStage<Long>)CompletableFuture.completedFuture((Object)null);
        if (this.size == 0L) {
            f = this.readConfigAsync().handle((r, e) -> {
                if (e instanceof IllegalArgumentException) {
                    return Long.valueOf(0L);
                }
                else {
                    return null;
                }
            });
        }
        f = f.thenCompose(r -> {
            if (r != null) {
                return (CompletionStage<Long>)(CompletionStage<Long>)CompletableFuture.completedFuture(r);
            }
            else {
                final List<Long> allIndexes = this.index(objects);
                final List<Object> params = new ArrayList<Object>();
                params.add(this.size);
                params.add(this.hashIterations);
                params.add(objects.size());
                params.addAll(allIndexes);
                return (CompletionStage<Long>)(CompletionStage<Long>)this.commandExecutor.evalWriteAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.EVAL_LONG, "local size = redis.call('hget', KEYS[1], 'size');local hashIterations = redis.call('hget', KEYS[1], 'hashIterations');if size ~= ARGV[1] or hashIterations ~= ARGV[2] then return 0;end;local k = 0;local c = 0;local cc = (#ARGV - 3) / ARGV[3];for i = 4, #ARGV, 1 do local r = redis.call('getbit', KEYS[2], ARGV[i]); if r == 0 then k = k + 1;end; if ((i - 4) + 1) % cc == 0 then if k > 0 then c = c + 1;end; k = 0; end; end; return ARGV[3] - c;", Arrays.asList(this.configName, this.getRawName()), params.toArray());
            }
        });
        return new CompletableFutureWrapper<Long>(f);
    }
    
    @Override
    public long contains(final Collection<T> objects) {
        return this.get(this.containsAsync(objects));
    }
    
    List<Long> index(final Collection<T> objects) {
        final List<Long> allIndexes = new LinkedList<Long>();
        for (final T object : objects) {
            final long[] hashes = this.hash(object);
            final long[] indexes = this.hash(hashes[0], hashes[1], this.hashIterations, this.size);
            allIndexes.addAll(Arrays.stream(indexes).boxed().collect((Collector<? super Long, ?, Collection<? extends Long>>)Collectors.toList()));
        }
        return allIndexes;
    }
    
    @Override
    public boolean contains(final T object) {
        return this.contains(Arrays.asList(object)) > 0L;
    }
    
    @Override
    public RFuture<Boolean> containsAsync(final T object) {
        final CompletionStage<Boolean> f = this.containsAsync(Arrays.asList(object)).thenApply(r -> r > 0L);
        return new CompletableFutureWrapper<Boolean>(f);
    }
    
    @Override
    public long count() {
        return this.get(this.countAsync());
    }
    
    @Override
    public RFuture<Long> countAsync() {
        final CompletionStage<Void> f = this.readConfigAsync();
        final CompletionStage<Long> res = f.thenCompose(r -> {
            final RedissonBitSet bs = new RedissonBitSet(this.commandExecutor, this.getName());
            return bs.cardinalityAsync().thenApply(c -> Math.round(-this.size / (double)this.hashIterations * Math.log(1.0 - c / (double)this.size)));
        });
        return new CompletableFutureWrapper<Long>(res);
    }
    
    @Override
    public RFuture<Boolean> deleteAsync() {
        return this.deleteAsync(this.getRawName(), this.configName);
    }
    
    public RFuture<Boolean> copyAsync(final List<Object> keys, final int database, final boolean replace) {
        final String newName = keys.get(1);
        final List<Object> kks = Arrays.asList(this.getRawName(), this.configName, newName, RedissonObject.suffixName(newName, "config"));
        return super.copyAsync(kks, database, replace);
    }
    
    @Override
    public RFuture<Long> sizeInMemoryAsync() {
        final List<Object> keys = Arrays.asList(this.getRawName(), this.configName);
        return super.sizeInMemoryAsync(keys);
    }
    
    CompletionStage<Void> readConfigAsync() {
        final RFuture<Map<String, String>> future = this.commandExecutor.readAsync(this.configName, StringCodec.INSTANCE, new RedisCommand<Object>("HGETALL", (MultiDecoder<Object>)new ObjectMapReplayDecoder()), this.configName);
        return future.thenAccept(config -> this.readConfig(config));
    }
    
    private void readConfig(final Map<String, String> config) {
        if (config.get("hashIterations") == null || config.get("size") == null) {
            throw new IllegalStateException("Bloom filter is not initialized!");
        }
        this.size = Long.valueOf(config.get("size"));
        this.hashIterations = Integer.valueOf(config.get("hashIterations"));
    }
    
    protected long getMaxSize() {
        return 4294967294L;
    }
    
    @Override
    public boolean tryInit(final long expectedInsertions, final double falseProbability) {
        return this.get(this.tryInitAsync(expectedInsertions, falseProbability));
    }
    
    @Override
    public RFuture<Boolean> tryInitAsync(final long expectedInsertions, final double falseProbability) {
        if (falseProbability > 1.0) {
            throw new IllegalArgumentException("Bloom filter false probability can't be greater than 1");
        }
        if (falseProbability < 0.0) {
            throw new IllegalArgumentException("Bloom filter false probability can't be negative");
        }
        this.size = this.optimalNumOfBits(expectedInsertions, falseProbability);
        if (this.size == 0L) {
            throw new IllegalArgumentException("Bloom filter calculated size is " + this.size);
        }
        if (this.size > this.getMaxSize()) {
            throw new IllegalArgumentException("Bloom filter size can't be greater than " + this.getMaxSize() + ". But calculated size is " + this.size);
        }
        this.hashIterations = this.optimalNumOfHashFunctions(expectedInsertions, this.size);
        return this.commandExecutor.evalWriteAsync(this.configName, StringCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "if redis.call('exists', KEYS[1]) == 1 then return 0;end; redis.call('hset', KEYS[1], 'size', ARGV[1]);redis.call('hset', KEYS[1], 'hashIterations', ARGV[2]);redis.call('hset', KEYS[1], 'expectedInsertions', ARGV[3]);redis.call('hset', KEYS[1], 'falseProbability', ARGV[4]);return 1;", Arrays.asList(this.configName), this.size, this.hashIterations, expectedInsertions, falseProbability);
    }
    
    public RFuture<Boolean> expireAsync(final long timeToLive, final TimeUnit timeUnit, final String param, final String... keys) {
        return super.expireAsync(timeToLive, timeUnit, param, this.getRawName(), this.configName);
    }
    
    @Override
    protected RFuture<Boolean> expireAtAsync(final long timestamp, final String param, final String... keys) {
        return super.expireAtAsync(timestamp, param, this.getRawName(), this.configName);
    }
    
    @Override
    public RFuture<Boolean> clearExpireAsync() {
        return this.clearExpireAsync(this.getRawName(), this.configName);
    }
    
    @Override
    public long getExpectedInsertions() {
        return this.get(this.getExpectedInsertionsAsync());
    }
    
    @Override
    public RFuture<Long> getExpectedInsertionsAsync() {
        return this.readSettingAsync(RedisCommands.EVAL_LONG, LongCodec.INSTANCE, "expectedInsertions");
    }
    
    private <T> RFuture<T> readSettingAsync(final RedisCommand<T> evalCommandType, final Codec codec, final String settingName) {
        return this.commandExecutor.evalReadAsync(this.configName, codec, evalCommandType, "if redis.call('exists', KEYS[1]) == 0 then assert(false, 'Bloom filter is not initialized')end; return redis.call('hget', KEYS[1], ARGV[1]);", Arrays.asList(this.configName), settingName);
    }
    
    @Override
    public double getFalseProbability() {
        return this.get(this.getFalseProbabilityAsync());
    }
    
    @Override
    public RFuture<Double> getFalseProbabilityAsync() {
        return this.readSettingAsync(RedisCommands.EVAL_DOUBLE, DoubleCodec.INSTANCE, "falseProbability");
    }
    
    @Override
    public long getSize() {
        return this.get(this.getSizeAsync());
    }
    
    @Override
    public RFuture<Long> getSizeAsync() {
        return this.readSettingAsync(RedisCommands.EVAL_LONG, LongCodec.INSTANCE, "size");
    }
    
    @Override
    public int getHashIterations() {
        return this.get(this.getHashIterationsAsync());
    }
    
    @Override
    public RFuture<Integer> getHashIterationsAsync() {
        return this.readSettingAsync(RedisCommands.EVAL_INTEGER, LongCodec.INSTANCE, "hashIterations");
    }
    
    @Override
    public RFuture<Boolean> isExistsAsync() {
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.EXISTS, this.getRawName(), this.configName);
    }
    
    @Override
    public RFuture<Void> renameAsync(final String newName) {
        final String nn = this.mapName(newName);
        final String newConfigName = RedissonObject.suffixName(nn, "config");
        final List<Object> kks = Arrays.asList(this.getRawName(), this.configName, nn, newConfigName);
        return this.renameAsync(this.commandExecutor, kks, () -> {
            this.setName(newName);
            this.configName = newConfigName;
        });
    }
    
    @Override
    public RFuture<Boolean> renamenxAsync(final String newName) {
        final String nn = this.mapName(newName);
        final String newConfigName = RedissonObject.suffixName(nn, "config");
        final List<Object> kks = Arrays.asList(this.getRawName(), this.configName, nn, newConfigName);
        return this.renamenxAsync(this.commandExecutor, kks, value -> {
            if (value) {
                this.setName(newName);
                this.configName = newConfigName;
            }
        });
    }
}

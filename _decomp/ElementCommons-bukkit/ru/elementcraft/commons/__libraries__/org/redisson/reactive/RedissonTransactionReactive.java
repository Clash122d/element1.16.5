// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.reactive;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSetCache;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSetCacheReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonReactiveClient;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSet;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSetReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMapCache;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMapCacheReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMap;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMapReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBucketReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.RedissonTransaction;
import ru.elementcraft.commons.__libraries__.org.redisson.api.TransactionOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RTransaction;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RTransactionReactive;

public class RedissonTransactionReactive implements RTransactionReactive
{
    private final RTransaction transaction;
    private final CommandReactiveExecutor executorService;
    
    public RedissonTransactionReactive(final CommandReactiveExecutor executorService, final TransactionOptions options) {
        this.transaction = new RedissonTransaction(executorService, options);
        this.executorService = executorService;
    }
    
    @Override
    public <V> RBucketReactive<V> getBucket(final String name) {
        return ReactiveProxyBuilder.create(this.executorService, this.transaction.getBucket(name), RBucketReactive.class);
    }
    
    @Override
    public <V> RBucketReactive<V> getBucket(final String name, final Codec codec) {
        return ReactiveProxyBuilder.create(this.executorService, this.transaction.getBucket(name, codec), RBucketReactive.class);
    }
    
    @Override
    public <K, V> RMapReactive<K, V> getMap(final String name) {
        final RMap<K, V> map = this.transaction.getMap(name);
        return ReactiveProxyBuilder.create(this.executorService, map, new RedissonMapReactive((RMap<Object, Object>)map, null), RMapReactive.class);
    }
    
    @Override
    public <K, V> RMapReactive<K, V> getMap(final String name, final Codec codec) {
        final RMap<K, V> map = this.transaction.getMap(name, codec);
        return ReactiveProxyBuilder.create(this.executorService, map, new RedissonMapReactive((RMap<Object, Object>)map, null), RMapReactive.class);
    }
    
    @Override
    public <K, V> RMapCacheReactive<K, V> getMapCache(final String name, final Codec codec) {
        final RMapCache<K, V> map = this.transaction.getMapCache(name, codec);
        return ReactiveProxyBuilder.create(this.executorService, map, new RedissonMapCacheReactive((RMap<Object, Object>)map, this.executorService), RMapCacheReactive.class);
    }
    
    @Override
    public <K, V> RMapCacheReactive<K, V> getMapCache(final String name) {
        final RMapCache<K, V> map = this.transaction.getMapCache(name);
        return ReactiveProxyBuilder.create(this.executorService, map, new RedissonMapCacheReactive((RMap<Object, Object>)map, this.executorService), RMapCacheReactive.class);
    }
    
    @Override
    public <V> RSetReactive<V> getSet(final String name) {
        final RSet<V> set = this.transaction.getSet(name);
        return ReactiveProxyBuilder.create(this.executorService, set, new RedissonSetReactive((RSet<Object>)set, null), RSetReactive.class);
    }
    
    @Override
    public <V> RSetReactive<V> getSet(final String name, final Codec codec) {
        final RSet<V> set = this.transaction.getSet(name, codec);
        return ReactiveProxyBuilder.create(this.executorService, set, new RedissonSetReactive((RSet<Object>)set, null), RSetReactive.class);
    }
    
    @Override
    public <V> RSetCacheReactive<V> getSetCache(final String name) {
        final RSetCache<V> set = this.transaction.getSetCache(name);
        return ReactiveProxyBuilder.create(this.executorService, set, new RedissonSetCacheReactive((RSetCache<Object>)set, null), RSetCacheReactive.class);
    }
    
    @Override
    public <V> RSetCacheReactive<V> getSetCache(final String name, final Codec codec) {
        final RSetCache<V> set = this.transaction.getSetCache(name, codec);
        return ReactiveProxyBuilder.create(this.executorService, set, new RedissonSetCacheReactive((RSetCache<Object>)set, null), RSetCacheReactive.class);
    }
    
    @Override
    public Mono<Void> commit() {
        return this.executorService.reactive(() -> this.transaction.commitAsync());
    }
    
    @Override
    public Mono<Void> rollback() {
        return this.executorService.reactive(() -> this.transaction.rollbackAsync());
    }
}

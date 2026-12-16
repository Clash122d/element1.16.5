// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.rx;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSetCache;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSetCacheRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonRxClient;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonReactiveClient;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSet;
import ru.elementcraft.commons.__libraries__.org.redisson.reactive.RedissonSetReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSetRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMapCache;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMapCacheRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMap;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMapRx;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBucketRx;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.RedissonTransaction;
import ru.elementcraft.commons.__libraries__.org.redisson.api.TransactionOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RTransaction;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RTransactionRx;

public class RedissonTransactionRx implements RTransactionRx
{
    private final RTransaction transaction;
    private final CommandRxExecutor executorService;
    
    public RedissonTransactionRx(final CommandRxExecutor executorService, final TransactionOptions options) {
        this.transaction = new RedissonTransaction(executorService, options);
        this.executorService = executorService;
    }
    
    @Override
    public <V> RBucketRx<V> getBucket(final String name) {
        return RxProxyBuilder.create(this.executorService, this.transaction.getBucket(name), RBucketRx.class);
    }
    
    @Override
    public <V> RBucketRx<V> getBucket(final String name, final Codec codec) {
        return RxProxyBuilder.create(this.executorService, this.transaction.getBucket(name, codec), RBucketRx.class);
    }
    
    @Override
    public <K, V> RMapRx<K, V> getMap(final String name) {
        final RMap<K, V> map = this.transaction.getMap(name);
        return RxProxyBuilder.create(this.executorService, map, new RedissonMapRx((RMap<Object, Object>)map, null), RMapRx.class);
    }
    
    @Override
    public <K, V> RMapRx<K, V> getMap(final String name, final Codec codec) {
        final RMap<K, V> map = this.transaction.getMap(name, codec);
        return RxProxyBuilder.create(this.executorService, map, new RedissonMapRx((RMap<Object, Object>)map, null), RMapRx.class);
    }
    
    @Override
    public <K, V> RMapCacheRx<K, V> getMapCache(final String name, final Codec codec) {
        final RMapCache<K, V> map = this.transaction.getMapCache(name, codec);
        return RxProxyBuilder.create(this.executorService, map, new RedissonMapCacheRx((RMap<Object, Object>)map, this.executorService), RMapCacheRx.class);
    }
    
    @Override
    public <K, V> RMapCacheRx<K, V> getMapCache(final String name) {
        final RMapCache<K, V> map = this.transaction.getMapCache(name);
        return RxProxyBuilder.create(this.executorService, map, new RedissonMapCacheRx((RMap<Object, Object>)map, this.executorService), RMapCacheRx.class);
    }
    
    @Override
    public <V> RSetRx<V> getSet(final String name) {
        final RSet<V> set = this.transaction.getSet(name);
        return RxProxyBuilder.create(this.executorService, set, new RedissonSetReactive((RSet<Object>)set, null), RSetRx.class);
    }
    
    @Override
    public <V> RSetRx<V> getSet(final String name, final Codec codec) {
        final RSet<V> set = this.transaction.getSet(name, codec);
        return RxProxyBuilder.create(this.executorService, set, new RedissonSetRx((RSet<Object>)set, null), RSetRx.class);
    }
    
    @Override
    public <V> RSetCacheRx<V> getSetCache(final String name) {
        final RSetCache<V> set = this.transaction.getSetCache(name);
        return RxProxyBuilder.create(this.executorService, set, new RedissonSetCacheRx((RSetCache<Object>)set, null), RSetCacheRx.class);
    }
    
    @Override
    public <V> RSetCacheRx<V> getSetCache(final String name, final Codec codec) {
        final RSetCache<V> set = this.transaction.getSetCache(name, codec);
        return RxProxyBuilder.create(this.executorService, set, new RedissonSetCacheRx((RSetCache<Object>)set, null), RSetCacheRx.class);
    }
    
    @Override
    public Completable commit() {
        return this.executorService.flowable(() -> this.transaction.commitAsync()).ignoreElements();
    }
    
    @Override
    public Completable rollback() {
        return this.executorService.flowable(() -> this.transaction.rollbackAsync()).ignoreElements();
    }
}

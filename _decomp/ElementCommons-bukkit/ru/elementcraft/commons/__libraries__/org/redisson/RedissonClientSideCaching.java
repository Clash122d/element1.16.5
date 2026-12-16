// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RGeo;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBlockingDeque;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBlockingQueue;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RDeque;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RQueue;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RList;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RScoredSortedSet;
import ru.elementcraft.commons.__libraries__.org.redisson.api.MapOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMap;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSet;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RStream;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBucket;
import java.lang.reflect.Proxy;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.Arrays;
import java.lang.reflect.Method;
import java.lang.reflect.InvocationHandler;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.pubsub.PublishSubscribeService;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.TrackingListener;
import ru.elementcraft.commons.__libraries__.org.redisson.cache.ReferenceCacheMap;
import ru.elementcraft.commons.__libraries__.org.redisson.cache.LFUCacheMap;
import ru.elementcraft.commons.__libraries__.org.redisson.cache.LRUCacheMap;
import ru.elementcraft.commons.__libraries__.org.redisson.cache.NoneCacheMap;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.ClientSideCachingParams;
import java.util.concurrent.ConcurrentHashMap;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.ClientSideCachingOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.redisson.cache.CacheKeyParams;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RClientSideCaching;

public final class RedissonClientSideCaching implements RClientSideCaching
{
    Map<CacheKeyParams, Object> cache;
    final Map<String, Set<CacheKeyParams>> name2cacheKey;
    final CommandAsyncExecutor commandExecutor;
    final int listenerId;
    
    RedissonClientSideCaching(final CommandAsyncExecutor commandExecutor, final ClientSideCachingOptions options) {
        this.name2cacheKey = new ConcurrentHashMap<String, Set<CacheKeyParams>>();
        final ClientSideCachingParams params = (ClientSideCachingParams)options;
        if (params.getEvictionPolicy() == ClientSideCachingOptions.EvictionPolicy.NONE) {
            this.cache = new NoneCacheMap<CacheKeyParams, Object>(params.getTtl(), params.getIdleTime());
        }
        if (params.getEvictionPolicy() == ClientSideCachingOptions.EvictionPolicy.LRU) {
            this.cache = new LRUCacheMap<CacheKeyParams, Object>(params.getSize(), params.getTtl(), params.getIdleTime());
        }
        if (params.getEvictionPolicy() == ClientSideCachingOptions.EvictionPolicy.LFU) {
            this.cache = new LFUCacheMap<CacheKeyParams, Object>(params.getSize(), params.getTtl(), params.getIdleTime());
        }
        if (params.getEvictionPolicy() == ClientSideCachingOptions.EvictionPolicy.SOFT) {
            this.cache = (Map<CacheKeyParams, Object>)ReferenceCacheMap.soft(params.getTtl(), params.getIdleTime());
        }
        if (params.getEvictionPolicy() == ClientSideCachingOptions.EvictionPolicy.WEAK) {
            this.cache = (Map<CacheKeyParams, Object>)ReferenceCacheMap.weak(params.getTtl(), params.getIdleTime());
        }
        final CommandAsyncExecutor tracked = commandExecutor.copy(true);
        this.commandExecutor = this.create(tracked, CommandAsyncExecutor.class);
        final PublishSubscribeService subscribeService = this.commandExecutor.getConnectionManager().getSubscribeService();
        final CompletableFuture<Integer> r = subscribeService.subscribe(this.commandExecutor, new TrackingListener() {
            @Override
            public void onChange(final String name) {
                final Set<CacheKeyParams> keys = RedissonClientSideCaching.this.name2cacheKey.remove(name);
                if (keys == null) {
                    return;
                }
                for (final CacheKeyParams key : keys) {
                    RedissonClientSideCaching.this.cache.remove(key);
                }
            }
        });
        this.listenerId = r.join();
    }
    
    public <T> T create(final Object instance, final Class<T> clazz) {
        final InvocationHandler handler = new InvocationHandler() {
            @Override
            public Object invoke(final Object proxy, final Method method, final Object[] args) throws Throwable {
                if (!method.getName().contains("read")) {
                    return method.invoke(instance, args);
                }
                final String name = Arrays.stream(args).filter(r -> r instanceof String).findFirst().orElse(null);
                if (name == null) {
                    return method.invoke(instance, args);
                }
                final CacheKeyParams key = new CacheKeyParams(args);
                final Set<CacheKeyParams> values = RedissonClientSideCaching.this.name2cacheKey.computeIfAbsent(name, v -> Collections.newSetFromMap(new ConcurrentHashMap<Object, Boolean>()));
                values.add(key);
                return RedissonClientSideCaching.this.cache.computeIfAbsent(key, k -> {
                    final Object val$instance = instance;
                    try {
                        return method.invoke(instance, args);
                    }
                    catch (final IllegalAccessException | InvocationTargetException e) {
                        throw new IllegalStateException(e);
                    }
                });
            }
        };
        return (T)Proxy.newProxyInstance(clazz.getClassLoader(), new Class[] { clazz }, handler);
    }
    
    @Override
    public <V> RBucket<V> getBucket(final String name) {
        return new RedissonBucket<V>(this.commandExecutor, name);
    }
    
    @Override
    public <V> RBucket<V> getBucket(final String name, final Codec codec) {
        return new RedissonBucket<V>(codec, this.commandExecutor, name);
    }
    
    @Override
    public <K, V> RStream<K, V> getStream(final String name) {
        return new RedissonStream<K, V>(this.commandExecutor, name);
    }
    
    @Override
    public <K, V> RStream<K, V> getStream(final String name, final Codec codec) {
        return new RedissonStream<K, V>(codec, this.commandExecutor, name);
    }
    
    @Override
    public <V> RSet<V> getSet(final String name) {
        return new RedissonSet<V>(this.commandExecutor, name, null);
    }
    
    @Override
    public <V> RSet<V> getSet(final String name, final Codec codec) {
        return new RedissonSet<V>(codec, this.commandExecutor, name, null);
    }
    
    @Override
    public <K, V> RMap<K, V> getMap(final String name) {
        return new RedissonMap<K, V>(this.commandExecutor, name, null, null, null);
    }
    
    @Override
    public <K, V> RMap<K, V> getMap(final String name, final Codec codec) {
        return new RedissonMap<K, V>(codec, this.commandExecutor, name, null, null, null);
    }
    
    @Override
    public <V> RScoredSortedSet<V> getScoredSortedSet(final String name) {
        return new RedissonScoredSortedSet<V>(this.commandExecutor, name, null);
    }
    
    @Override
    public <V> RScoredSortedSet<V> getScoredSortedSet(final String name, final Codec codec) {
        return new RedissonScoredSortedSet<V>(codec, this.commandExecutor, name, null);
    }
    
    @Override
    public <V> RList<V> getList(final String name) {
        return new RedissonList<V>(this.commandExecutor, name, null);
    }
    
    @Override
    public <V> RList<V> getList(final String name, final Codec codec) {
        return new RedissonList<V>(codec, this.commandExecutor, name, null);
    }
    
    @Override
    public <V> RQueue<V> getQueue(final String name) {
        return new RedissonQueue<V>(this.commandExecutor, name, null);
    }
    
    @Override
    public <V> RQueue<V> getQueue(final String name, final Codec codec) {
        return new RedissonQueue<V>(codec, this.commandExecutor, name, null);
    }
    
    @Override
    public <V> RDeque<V> getDeque(final String name) {
        return new RedissonDeque<V>(this.commandExecutor, name, null);
    }
    
    @Override
    public <V> RDeque<V> getDeque(final String name, final Codec codec) {
        return new RedissonDeque<V>(codec, this.commandExecutor, name, null);
    }
    
    @Override
    public <V> RBlockingQueue<V> getBlockingQueue(final String name) {
        return new RedissonBlockingQueue<V>(this.commandExecutor, name, null);
    }
    
    @Override
    public <V> RBlockingQueue<V> getBlockingQueue(final String name, final Codec codec) {
        return new RedissonBlockingQueue<V>(codec, this.commandExecutor, name, null);
    }
    
    @Override
    public <V> RBlockingDeque<V> getBlockingDeque(final String name) {
        return new RedissonBlockingDeque<V>(this.commandExecutor, name, null);
    }
    
    @Override
    public <V> RBlockingDeque<V> getBlockingDeque(final String name, final Codec codec) {
        return new RedissonBlockingDeque<V>(codec, this.commandExecutor, name, null);
    }
    
    @Override
    public <V> RGeo<V> getGeo(final String name) {
        return new RedissonGeo<V>(this.commandExecutor, name, null);
    }
    
    @Override
    public <V> RGeo<V> getGeo(final String name, final Codec codec) {
        return new RedissonGeo<V>(codec, this.commandExecutor, name, null);
    }
    
    @Override
    public void destroy() {
        final PublishSubscribeService subscribeService = this.commandExecutor.getConnectionManager().getSubscribeService();
        this.commandExecutor.get(subscribeService.removeFlushListenerAsync(this.listenerId));
    }
}

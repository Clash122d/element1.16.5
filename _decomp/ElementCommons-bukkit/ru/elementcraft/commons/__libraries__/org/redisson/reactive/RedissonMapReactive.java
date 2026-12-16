// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.reactive;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RReadWriteLock;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RReadWriteLockReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RLock;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RLockReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSemaphore;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSemaphoreReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RPermitExpirableSemaphore;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RPermitExpirableSemaphoreReactive;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.FluxSink;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Flux;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonMap;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMap;

public class RedissonMapReactive<K, V>
{
    private final RMap<K, V> map;
    private final CommandReactiveExecutor commandExecutor;
    
    public RedissonMapReactive(final RMap<K, V> map, final CommandReactiveExecutor commandExecutor) {
        this.map = map;
        this.commandExecutor = commandExecutor;
    }
    
    public Publisher<Map.Entry<K, V>> entryIterator() {
        return this.entryIterator(null);
    }
    
    public Publisher<Map.Entry<K, V>> entryIterator(final int count) {
        return this.entryIterator(null, count);
    }
    
    public Publisher<Map.Entry<K, V>> entryIterator(final String pattern) {
        return this.entryIterator(pattern, 10);
    }
    
    public Publisher<Map.Entry<K, V>> entryIterator(final String pattern, final int count) {
        return (Publisher<Map.Entry<K, V>>)Flux.create((Consumer<? super FluxSink<Object>>)new MapReactiveIterator((RedissonMap)this.map, pattern, count));
    }
    
    public Publisher<V> valueIterator() {
        return this.valueIterator(null);
    }
    
    public Publisher<V> valueIterator(final String pattern) {
        return this.valueIterator(pattern, 10);
    }
    
    public Publisher<V> valueIterator(final int count) {
        return this.valueIterator(null, count);
    }
    
    public Publisher<V> valueIterator(final String pattern, final int count) {
        return (Publisher<V>)Flux.create((Consumer<? super FluxSink<Object>>)new MapReactiveIterator<K, V, V>((RedissonMap)this.map, pattern, count) {
            @Override
            V getValue(final Map.Entry<Object, Object> entry) {
                return (V)entry.getValue();
            }
        });
    }
    
    public Publisher<K> keyIterator() {
        return this.keyIterator(null);
    }
    
    public Publisher<K> keyIterator(final String pattern) {
        return this.keyIterator(pattern, 10);
    }
    
    public Publisher<K> keyIterator(final int count) {
        return this.keyIterator(null, count);
    }
    
    public Publisher<K> keyIterator(final String pattern, final int count) {
        return (Publisher<K>)Flux.create((Consumer<? super FluxSink<Object>>)new MapReactiveIterator<K, V, K>((RedissonMap)this.map, pattern, count) {
            @Override
            K getValue(final Map.Entry<Object, Object> entry) {
                return (K)entry.getKey();
            }
        });
    }
    
    public RPermitExpirableSemaphoreReactive getPermitExpirableSemaphore(final K key) {
        final RPermitExpirableSemaphore s = this.map.getPermitExpirableSemaphore(key);
        return ReactiveProxyBuilder.create(this.commandExecutor, s, RPermitExpirableSemaphoreReactive.class);
    }
    
    public RSemaphoreReactive getSemaphore(final K key) {
        final RSemaphore s = this.map.getSemaphore(key);
        return ReactiveProxyBuilder.create(this.commandExecutor, s, RSemaphoreReactive.class);
    }
    
    public RLockReactive getFairLock(final K key) {
        final RLock lock = this.map.getFairLock(key);
        return ReactiveProxyBuilder.create(this.commandExecutor, lock, RLockReactive.class);
    }
    
    public RReadWriteLockReactive getReadWriteLock(final K key) {
        final RReadWriteLock lock = this.map.getReadWriteLock(key);
        return ReactiveProxyBuilder.create(this.commandExecutor, lock, RReadWriteLockReactive.class);
    }
    
    public RLockReactive getLock(final K key) {
        final RLock lock = this.map.getLock(key);
        return ReactiveProxyBuilder.create(this.commandExecutor, lock, RLockReactive.class);
    }
}

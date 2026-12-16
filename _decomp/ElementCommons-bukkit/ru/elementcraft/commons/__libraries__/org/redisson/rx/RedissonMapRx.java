// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.rx;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RReadWriteLock;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RReadWriteLockRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RLock;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RLockRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSemaphore;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSemaphoreRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RPermitExpirableSemaphore;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RPermitExpirableSemaphoreRx;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonMap;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMap;

public class RedissonMapRx<K, V>
{
    private final RMap<K, V> instance;
    private final CommandRxExecutor executor;
    
    public RedissonMapRx(final RMap<K, V> instance, final CommandRxExecutor executor) {
        this.instance = instance;
        this.executor = executor;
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
        return new RedissonMapRxIterator((RedissonMap)this.instance, pattern, count).create();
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
        return new RedissonMapRxIterator<K, V, V>((RedissonMap)this.instance, pattern, count) {
            @Override
            V getValue(final Map.Entry<Object, Object> entry) {
                return (V)entry.getValue();
            }
        }.create();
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
        return new RedissonMapRxIterator<K, V, K>((RedissonMap)this.instance, pattern, count) {
            @Override
            K getValue(final Map.Entry<Object, Object> entry) {
                return (K)entry.getKey();
            }
        }.create();
    }
    
    public RPermitExpirableSemaphoreRx getPermitExpirableSemaphore(final K key) {
        final RPermitExpirableSemaphore s = this.instance.getPermitExpirableSemaphore(key);
        return RxProxyBuilder.create(this.executor, s, RPermitExpirableSemaphoreRx.class);
    }
    
    public RSemaphoreRx getSemaphore(final K key) {
        final RSemaphore s = this.instance.getSemaphore(key);
        return RxProxyBuilder.create(this.executor, s, RSemaphoreRx.class);
    }
    
    public RLockRx getFairLock(final K key) {
        final RLock lock = this.instance.getFairLock(key);
        return RxProxyBuilder.create(this.executor, lock, RLockRx.class);
    }
    
    public RReadWriteLockRx getReadWriteLock(final K key) {
        final RReadWriteLock lock = this.instance.getReadWriteLock(key);
        return RxProxyBuilder.create(this.executor, lock, RReadWriteLockRx.class);
    }
    
    public RLockRx getLock(final K key) {
        final RLock lock = this.instance.getLock(key);
        return RxProxyBuilder.create(this.executor, lock, RLockRx.class);
    }
}

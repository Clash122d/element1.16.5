// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.reactive;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RReadWriteLockReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RLockReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSemaphoreReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RPermitExpirableSemaphoreReactive;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.FluxSink;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Flux;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonObject;
import ru.elementcraft.commons.__libraries__.org.redisson.ScanIterator;
import ru.elementcraft.commons.__libraries__.org.redisson.ScanResult;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClient;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonReactiveClient;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSetCache;

public class RedissonSetCacheReactive<V>
{
    private final RSetCache<V> instance;
    private final RedissonReactiveClient redisson;
    
    public RedissonSetCacheReactive(final RSetCache<V> instance, final RedissonReactiveClient redisson) {
        this.instance = instance;
        this.redisson = redisson;
    }
    
    public Publisher<V> iterator() {
        return (Publisher<V>)Flux.create((Consumer<? super FluxSink<Object>>)new SetReactiveIterator<V>() {
            @Override
            protected RFuture<ScanResult<Object>> scanIterator(final RedisClient client, final String nextIterPos) {
                return ((ScanIterator)RedissonSetCacheReactive.this.instance).scanIteratorAsync(((RedissonObject)RedissonSetCacheReactive.this.instance).getRawName(), client, nextIterPos, null, 10);
            }
        });
    }
    
    public Publisher<Boolean> addAll(final Publisher<? extends V> c) {
        return new PublisherAdder<V>() {
            @Override
            public RFuture<Boolean> add(final Object o) {
                return RedissonSetCacheReactive.this.instance.addAsync(o);
            }
        }.addAll(c);
    }
    
    public RPermitExpirableSemaphoreReactive getPermitExpirableSemaphore(final V value) {
        final String name = ((RedissonObject)this.instance).getLockByValue(value, "permitexpirablesemaphore");
        return this.redisson.getPermitExpirableSemaphore(name);
    }
    
    public RSemaphoreReactive getSemaphore(final V value) {
        final String name = ((RedissonObject)this.instance).getLockByValue(value, "semaphore");
        return this.redisson.getSemaphore(name);
    }
    
    public RLockReactive getFairLock(final V value) {
        final String name = ((RedissonObject)this.instance).getLockByValue(value, "fairlock");
        return this.redisson.getFairLock(name);
    }
    
    public RReadWriteLockReactive getReadWriteLock(final V value) {
        final String name = ((RedissonObject)this.instance).getLockByValue(value, "rw_lock");
        return this.redisson.getReadWriteLock(name);
    }
    
    public RLockReactive getLock(final V value) {
        final String name = ((RedissonObject)this.instance).getLockByValue(value, "lock");
        return this.redisson.getLock(name);
    }
}

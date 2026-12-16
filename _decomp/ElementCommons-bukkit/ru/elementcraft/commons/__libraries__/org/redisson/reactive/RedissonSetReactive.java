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
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClient;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonReactiveClient;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSet;

public class RedissonSetReactive<V>
{
    private final RSet<V> instance;
    private final RedissonReactiveClient redisson;
    
    public RedissonSetReactive(final RSet<V> instance, final RedissonReactiveClient redisson) {
        this.instance = instance;
        this.redisson = redisson;
    }
    
    public Publisher<Boolean> addAll(final Publisher<? extends V> c) {
        return new PublisherAdder<Object>() {
            @Override
            public RFuture<Boolean> add(final Object e) {
                return RedissonSetReactive.this.instance.addAsync(e);
            }
        }.addAll(c);
    }
    
    public Publisher<V> iterator(final int count) {
        return this.iterator(null, count);
    }
    
    public Publisher<V> iterator(final String pattern) {
        return this.iterator(pattern, 10);
    }
    
    public Publisher<V> iterator(final String pattern, final int count) {
        return (Publisher<V>)Flux.create((Consumer<? super FluxSink<Object>>)new SetReactiveIterator<V>() {
            @Override
            protected RFuture<ScanResult<Object>> scanIterator(final RedisClient client, final String nextIterPos) {
                return ((ScanIterator)RedissonSetReactive.this.instance).scanIteratorAsync(((RedissonObject)RedissonSetReactive.this.instance).getRawName(), client, nextIterPos, pattern, count);
            }
        });
    }
    
    public Publisher<V> iterator() {
        return this.iterator(null, 10);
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

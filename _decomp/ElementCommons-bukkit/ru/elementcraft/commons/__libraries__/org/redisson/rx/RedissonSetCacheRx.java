// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.rx;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RReadWriteLockRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RLockRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSemaphoreRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RPermitExpirableSemaphoreRx;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonObject;
import ru.elementcraft.commons.__libraries__.org.redisson.ScanIterator;
import ru.elementcraft.commons.__libraries__.org.redisson.ScanResult;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClient;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonRxClient;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSetCache;

public class RedissonSetCacheRx<V>
{
    private final RSetCache<V> instance;
    private final RedissonRxClient redisson;
    
    public RedissonSetCacheRx(final RSetCache<V> instance, final RedissonRxClient redisson) {
        this.instance = instance;
        this.redisson = redisson;
    }
    
    public Publisher<V> iterator() {
        return new SetRxIterator<V>() {
            @Override
            protected RFuture<ScanResult<Object>> scanIterator(final RedisClient client, final String nextIterPos) {
                return ((ScanIterator)RedissonSetCacheRx.this.instance).scanIteratorAsync(((RedissonObject)RedissonSetCacheRx.this.instance).getRawName(), client, nextIterPos, null, 10);
            }
        }.create();
    }
    
    public Single<Boolean> addAll(final Publisher<? extends V> c) {
        return new PublisherAdder<V>() {
            @Override
            public RFuture<Boolean> add(final Object o) {
                return RedissonSetCacheRx.this.instance.addAsync(o);
            }
        }.addAll(c);
    }
    
    public RPermitExpirableSemaphoreRx getPermitExpirableSemaphore(final V value) {
        final String name = ((RedissonObject)this.instance).getLockByValue(value, "permitexpirablesemaphore");
        return this.redisson.getPermitExpirableSemaphore(name);
    }
    
    public RSemaphoreRx getSemaphore(final V value) {
        final String name = ((RedissonObject)this.instance).getLockByValue(value, "semaphore");
        return this.redisson.getSemaphore(name);
    }
    
    public RLockRx getFairLock(final V value) {
        final String name = ((RedissonObject)this.instance).getLockByValue(value, "fairlock");
        return this.redisson.getFairLock(name);
    }
    
    public RReadWriteLockRx getReadWriteLock(final V value) {
        final String name = ((RedissonObject)this.instance).getLockByValue(value, "rw_lock");
        return this.redisson.getReadWriteLock(name);
    }
    
    public RLockRx getLock(final V value) {
        final String name = ((RedissonObject)this.instance).getLockByValue(value, "lock");
        return this.redisson.getLock(name);
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.rx;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.function.Supplier;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBlockingQueueAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonBlockingDeque;

public class RedissonBlockingDequeRx<V> extends RedissonBlockingQueueRx<V>
{
    private final RedissonBlockingDeque<V> queue;
    
    public RedissonBlockingDequeRx(final RedissonBlockingDeque<V> queue) {
        super((RBlockingQueueAsync<V>)queue);
        this.queue = queue;
    }
    
    public Flowable<V> takeFirstElements() {
        final RedissonBlockingDeque<V> queue = this.queue;
        Objects.requireNonNull(queue);
        return ElementsStream.takeElements((Supplier<RFuture<V>>)queue::takeFirstAsync);
    }
    
    public Flowable<V> takeLastElements() {
        final RedissonBlockingDeque<V> queue = this.queue;
        Objects.requireNonNull(queue);
        return ElementsStream.takeElements((Supplier<RFuture<V>>)queue::takeLastAsync);
    }
}

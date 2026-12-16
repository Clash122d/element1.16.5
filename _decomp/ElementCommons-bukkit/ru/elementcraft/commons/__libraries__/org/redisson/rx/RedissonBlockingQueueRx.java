// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.rx;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.function.Supplier;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.org.redisson.BaseRedissonList;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBlockingQueueAsync;

public class RedissonBlockingQueueRx<V> extends RedissonListRx<V>
{
    private final RBlockingQueueAsync<V> queue;
    
    public RedissonBlockingQueueRx(final RBlockingQueueAsync<V> queue) {
        super((BaseRedissonList)queue);
        this.queue = queue;
    }
    
    public Flowable<V> takeElements() {
        final RBlockingQueueAsync<V> queue = this.queue;
        Objects.requireNonNull(queue);
        return ElementsStream.takeElements((Supplier<RFuture<V>>)queue::takeAsync);
    }
}

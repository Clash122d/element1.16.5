// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.reactive;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.concurrent.Callable;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Flux;
import ru.elementcraft.commons.__libraries__.org.redisson.BaseRedissonList;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBlockingQueue;

public class RedissonBlockingQueueReactive<V> extends RedissonListReactive<V>
{
    private final RBlockingQueue<V> queue;
    
    public RedissonBlockingQueueReactive(final RBlockingQueue<V> queue) {
        super((BaseRedissonList)queue);
        this.queue = queue;
    }
    
    public Flux<V> takeElements() {
        return ElementsStream.takeElements((Callable<RFuture<V>>)new Callable<RFuture<V>>() {
            @Override
            public RFuture<V> call() throws Exception {
                return RedissonBlockingQueueReactive.this.queue.takeAsync();
            }
        });
    }
}

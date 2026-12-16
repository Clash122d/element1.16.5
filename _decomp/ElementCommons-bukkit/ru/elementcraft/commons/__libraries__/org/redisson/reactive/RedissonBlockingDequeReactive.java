// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.reactive;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.concurrent.Callable;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Flux;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBlockingQueue;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonBlockingDeque;

public class RedissonBlockingDequeReactive<V> extends RedissonBlockingQueueReactive<V>
{
    private final RedissonBlockingDeque<V> queue;
    
    public RedissonBlockingDequeReactive(final RedissonBlockingDeque<V> queue) {
        super((RBlockingQueue<V>)queue);
        this.queue = queue;
    }
    
    public Flux<V> takeFirstElements() {
        return ElementsStream.takeElements((Callable<RFuture<V>>)new Callable<RFuture<V>>() {
            @Override
            public RFuture<V> call() throws Exception {
                return RedissonBlockingDequeReactive.this.queue.takeFirstAsync();
            }
        });
    }
    
    public Flux<V> takeLastElements() {
        return ElementsStream.takeElements((Callable<RFuture<V>>)new Callable<RFuture<V>>() {
            @Override
            public RFuture<V> call() throws Exception {
                return RedissonBlockingDequeReactive.this.queue.takeLastAsync();
            }
        });
    }
}

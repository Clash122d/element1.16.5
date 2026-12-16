// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.reactive;

import java.util.function.LongConsumer;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.FluxSink;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.concurrent.Callable;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Flux;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonTransferQueue;

public class RedissonTransferQueueReactive<V>
{
    private final RedissonTransferQueue<V> queue;
    
    public RedissonTransferQueueReactive(final RedissonTransferQueue<V> queue) {
        this.queue = queue;
    }
    
    public Flux<V> takeElements() {
        final RedissonTransferQueue<V> queue = this.queue;
        Objects.requireNonNull(queue);
        return ElementsStream.takeElements((Callable<RFuture<V>>)queue::takeAsync);
    }
    
    public Publisher<V> iterator() {
        return (Publisher<V>)Flux.create((Consumer<? super FluxSink<Object>>)new Consumer<FluxSink<V>>() {
            @Override
            public void accept(final FluxSink<V> emitter) {
                emitter.onRequest(new LongConsumer() {
                    int currentIndex = 0;
                    
                    @Override
                    public void accept(final long value) {
                        this.onRequest(true, emitter, value);
                    }
                    
                    protected void onRequest(final boolean forward, final FluxSink<V> emitter, final long n) {
                        RedissonTransferQueueReactive.this.queue.getValueAsync(this.currentIndex).whenComplete((value, e) -> {
                            if (e != null) {
                                emitter.error(e);
                            }
                            else {
                                if (value != null) {
                                    emitter.next(value);
                                    if (forward) {
                                        ++this.currentIndex;
                                    }
                                    else {
                                        --this.currentIndex;
                                    }
                                }
                                if (value == null) {
                                    emitter.complete();
                                }
                                else if (n - 1L != 0L) {
                                    this.onRequest(forward, emitter, n - 1L);
                                }
                            }
                        });
                    }
                });
            }
        });
    }
    
    public Publisher<Boolean> addAll(final Publisher<? extends V> c) {
        return new PublisherAdder<V>() {
            @Override
            public RFuture<Boolean> add(final Object o) {
                return RedissonTransferQueueReactive.this.queue.addAsync(o);
            }
        }.addAll(c);
    }
}

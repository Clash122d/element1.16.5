// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.reactive;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Flux;
import java.util.function.LongConsumer;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.FluxSink;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonList;
import ru.elementcraft.commons.__libraries__.org.redisson.BaseRedissonList;

public class RedissonListReactive<V>
{
    private final BaseRedissonList<V> instance;
    
    public RedissonListReactive(final BaseRedissonList<V> instance) {
        this.instance = instance;
    }
    
    public RedissonListReactive(final CommandReactiveExecutor commandExecutor, final String name) {
        this.instance = new RedissonList<V>(commandExecutor, name, null);
    }
    
    public RedissonListReactive(final Codec codec, final CommandReactiveExecutor commandExecutor, final String name) {
        this.instance = new RedissonList<V>(codec, commandExecutor, name, null);
    }
    
    public Publisher<V> descendingIterator() {
        return this.iterator(-1, false);
    }
    
    public Publisher<V> iterator() {
        return this.iterator(0, true);
    }
    
    public Publisher<V> descendingIterator(final int startIndex) {
        return this.iterator(startIndex, false);
    }
    
    public Publisher<V> iterator(final int startIndex) {
        return this.iterator(startIndex, true);
    }
    
    private Publisher<V> iterator(final int startIndex, final boolean forward) {
        return (Publisher<V>)Flux.create((Consumer<? super FluxSink<Object>>)new Consumer<FluxSink<V>>() {
            @Override
            public void accept(final FluxSink<V> emitter) {
                emitter.onRequest(new LongConsumer() {
                    int currentIndex = startIndex;
                    volatile boolean maxAccepted;
                    
                    @Override
                    public void accept(final long value) {
                        if (Long.MAX_VALUE == value) {
                            this.maxAccepted = true;
                        }
                        if (this.maxAccepted && value != Long.MAX_VALUE) {
                            return;
                        }
                        this.onRequest(forward, emitter, value);
                    }
                    
                    private void onRequest(final boolean forward, final FluxSink<V> emitter, final long n) {
                        RedissonListReactive.this.instance.getAsync(this.currentIndex).whenComplete((value, e) -> {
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
                return RedissonListReactive.this.instance.addAsync(o);
            }
        }.addAll(c);
    }
}

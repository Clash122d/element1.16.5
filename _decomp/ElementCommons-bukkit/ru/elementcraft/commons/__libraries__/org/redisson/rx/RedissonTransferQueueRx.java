// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.rx;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.LongConsumer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.processors.ReplayProcessor;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.function.Supplier;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonTransferQueue;

public class RedissonTransferQueueRx<V>
{
    private final RedissonTransferQueue<V> queue;
    
    public RedissonTransferQueueRx(final RedissonTransferQueue<V> queue) {
        this.queue = queue;
    }
    
    public Flowable<V> takeElements() {
        final RedissonTransferQueue<V> queue = this.queue;
        Objects.requireNonNull(queue);
        return ElementsStream.takeElements((Supplier<RFuture<V>>)queue::takeAsync);
    }
    
    public Publisher<V> iterator() {
        final ReplayProcessor<V> p = ReplayProcessor.create();
        return (Publisher<V>)p.doOnRequest(new LongConsumer() {
            private int currentIndex = 0;
            
            @Override
            public void accept(final long n) throws Exception {
                RedissonTransferQueueRx.this.queue.getValueAsync(this.currentIndex).whenComplete((value, e) -> {
                    final Object val$p = p;
                    if (e != null) {
                        p.onError(e);
                    }
                    else {
                        if (value != null) {
                            p.onNext(value);
                            ++this.currentIndex;
                        }
                        if (value == null) {
                            p.onComplete();
                        }
                        else if (n - 1L != 0L) {
                            try {
                                this.accept(n - 1L);
                            }
                            catch (final Exception e2) {
                                e2.printStackTrace();
                            }
                        }
                    }
                });
            }
        });
    }
    
    public Single<Boolean> addAll(final Publisher<? extends V> c) {
        return new PublisherAdder<V>() {
            @Override
            public RFuture<Boolean> add(final Object o) {
                return RedissonTransferQueueRx.this.queue.addAsync(o);
            }
        }.addAll(c);
    }
}

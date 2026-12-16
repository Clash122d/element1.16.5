// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.reactive;

import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.MonoSink;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.BaseSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;

public abstract class PublisherAdder<V>
{
    public abstract RFuture<Boolean> add(final Object p0);
    
    public Publisher<Boolean> addAll(final Publisher<? extends V> c) {
        return (Publisher<Boolean>)Mono.create(emitter -> emitter.onRequest(n -> c.subscribe(new BaseSubscriber<V>() {
            volatile boolean completed;
            final AtomicLong values;
            Subscription s;
            volatile Boolean lastSize;
            final /* synthetic */ MonoSink val$emitter;
            
            {
                this.values = new AtomicLong();
                this.lastSize = false;
            }
            
            @Override
            protected void hookOnSubscribe(final Subscription s) {
                (this.s = s).request(1L);
            }
            
            @Override
            protected void hookOnNext(final V o) {
                this.values.getAndIncrement();
                PublisherAdder.this.add(o).whenComplete((res, e) -> {
                    final Object val$emitter = this.val$emitter;
                    if (e != null) {
                        emitter.error(e);
                    }
                    else {
                        if (res) {
                            this.lastSize = true;
                        }
                        this.s.request(1L);
                        if (this.values.decrementAndGet() == 0L && this.completed) {
                            emitter.success(this.lastSize);
                        }
                    }
                });
            }
            
            @Override
            protected void hookOnComplete() {
                this.completed = true;
                if (this.values.get() == 0L) {
                    this.val$emitter.success(this.lastSize);
                }
            }
        })));
    }
}

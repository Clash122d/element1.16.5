// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.reactive;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.FluxSink;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.MessageListener;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Flux;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RTopic;

public class RedissonTopicReactive
{
    private final RTopic topic;
    
    public RedissonTopicReactive(final RTopic topic) {
        this.topic = topic;
    }
    
    public <M> Flux<M> getMessages(final Class<M> type) {
        return Flux.create(emitter -> emitter.onRequest(n -> {
            final AtomicLong counter = new AtomicLong(n);
            final RFuture<Integer> t2 = this.topic.addListenerAsync((Class<Object>)type, new MessageListener<M>() {
                final /* synthetic */ FluxSink val$emitter;
                final /* synthetic */ AtomicLong val$counter;
                
                @Override
                public void onMessage(final CharSequence channel, final M msg) {
                    this.val$emitter.next(msg);
                    if (this.val$counter.decrementAndGet() == 0L) {
                        RedissonTopicReactive.this.topic.removeListenerAsync(this);
                        this.val$emitter.complete();
                    }
                }
            });
            t2.whenComplete((id, e) -> {
                if (e != null) {
                    emitter.error(e);
                }
                else {
                    emitter.onDispose(() -> this.topic.removeListenerAsync(id));
                }
            });
        }));
    }
}

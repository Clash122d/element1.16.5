// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.reactive;

import ru.elementcraft.commons.__libraries__.reactor.core.publisher.FluxSink;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Flux;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RReliableTopic;

public class RedissonReliableTopicReactive
{
    private final RReliableTopic topic;
    
    public RedissonReliableTopicReactive(final RReliableTopic topic) {
        this.topic = topic;
    }
    
    public <M> Flux<M> getMessages(final Class<M> type) {
        return Flux.create(emitter -> emitter.onRequest(n -> {
            final AtomicLong counter = new AtomicLong(n);
            final AtomicReference<String> idRef = new AtomicReference<String>();
            final RFuture<String> t2 = this.topic.addListenerAsync(type, (channel, msg) -> {
                emitter.next(msg);
                if (counter.decrementAndGet() == 0L) {
                    this.topic.removeListenerAsync(idRef.get());
                    emitter.complete();
                }
                return;
            });
            t2.whenComplete((id, e) -> {
                if (e != null) {
                    emitter.error(e);
                }
                else {
                    idRef.set(id);
                    emitter.onDispose(() -> this.topic.removeListenerAsync(id));
                }
            });
        }));
    }
}

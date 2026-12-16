// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.rx;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.processors.ReplayProcessor;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RReliableTopic;

public class RedissonReliableTopicRx
{
    private final RReliableTopic topic;
    
    public RedissonReliableTopicRx(final RReliableTopic topic) {
        this.topic = topic;
    }
    
    public <M> Flowable<M> getMessages(final Class<M> type) {
        final ReplayProcessor<M> p = ReplayProcessor.create();
        return p.doOnRequest(n -> {
            final AtomicLong counter = new AtomicLong(n);
            final AtomicReference<String> idRef = new AtomicReference<String>();
            final RFuture<String> t2 = this.topic.addListenerAsync(type, (channel, msg) -> {
                p.onNext(msg);
                if (counter.decrementAndGet() == 0L) {
                    this.topic.removeListenerAsync(idRef.get());
                    p.onComplete();
                }
                return;
            });
            t2.whenComplete((id, e) -> {
                if (e != null) {
                    p.onError(e);
                }
                else {
                    idRef.set(id);
                    p.doOnCancel(() -> this.topic.removeListenerAsync(id));
                }
            });
        });
    }
}

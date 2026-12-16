// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.rx;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Action;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.MessageListener;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.LongConsumer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.processors.ReplayProcessor;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RTopic;

public class RedissonTopicRx
{
    private final RTopic topic;
    
    public RedissonTopicRx(final RTopic topic) {
        this.topic = topic;
    }
    
    public <M> Flowable<M> getMessages(final Class<M> type) {
        final ReplayProcessor<M> p = ReplayProcessor.create();
        return p.doOnRequest(new LongConsumer() {
            @Override
            public void accept(final long n) throws Exception {
                final AtomicLong counter = new AtomicLong(n);
                final RFuture<Integer> t = RedissonTopicRx.this.topic.addListenerAsync((Class<Object>)type, new MessageListener<M>() {
                    @Override
                    public void onMessage(final CharSequence channel, final M msg) {
                        p.onNext(msg);
                        if (counter.decrementAndGet() == 0L) {
                            RedissonTopicRx.this.topic.removeListenerAsync(this);
                            p.onComplete();
                        }
                    }
                });
                t.whenComplete((id, e) -> {
                    final Object val$p = p;
                    if (e != null) {
                        p.onError(e);
                    }
                    else {
                        p.doOnCancel(new Action() {
                            final /* synthetic */ Integer val$id;
                            
                            @Override
                            public void run() throws Exception {
                                RedissonTopicRx.this.topic.removeListenerAsync(this.val$id);
                            }
                        });
                    }
                });
            }
        });
    }
}

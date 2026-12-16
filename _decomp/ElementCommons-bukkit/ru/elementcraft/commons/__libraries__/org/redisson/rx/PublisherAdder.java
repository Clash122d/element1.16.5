// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.rx;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Action;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Consumer;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicBoolean;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.LongConsumer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.processors.ReplayProcessor;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;

public abstract class PublisherAdder<V>
{
    public abstract RFuture<Boolean> add(final Object p0);
    
    public Single<Boolean> addAll(final Publisher<? extends V> c) {
        final Flowable<? extends V> cc = Flowable.fromPublisher(c);
        final ReplayProcessor<Boolean> p = ReplayProcessor.create();
        return p.doOnRequest(new LongConsumer() {
            @Override
            public void accept(final long t) throws Exception {
                final AtomicBoolean completed = new AtomicBoolean();
                final AtomicLong values = new AtomicLong();
                final AtomicBoolean lastSize = new AtomicBoolean();
                cc.subscribe(new Consumer<V>() {
                    @Override
                    public void accept(final V t) throws Exception {
                        values.getAndIncrement();
                        PublisherAdder.this.add(t).whenComplete((res, e) -> {
                            final Object val$p = p;
                            final Object val$lastSize = lastSize;
                            final Object val$values = values;
                            final Object val$completed = completed;
                            if (e != null) {
                                p.onError(e);
                            }
                            else {
                                if (res) {
                                    lastSize.set(true);
                                }
                                if (values.decrementAndGet() == 0L && completed.get()) {
                                    p.onNext(lastSize.get());
                                    p.onComplete();
                                }
                            }
                        });
                    }
                }, new Consumer<Throwable>() {
                    @Override
                    public void accept(final Throwable t) throws Exception {
                        p.onError(t);
                    }
                }, new Action() {
                    @Override
                    public void run() throws Exception {
                        completed.set(true);
                        if (values.get() == 0L) {
                            p.onNext(lastSize.get());
                            p.onComplete();
                        }
                    }
                });
            }
        }).singleOrError();
    }
}

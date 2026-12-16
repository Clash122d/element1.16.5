// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.rx;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Action;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.LongConsumer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.processors.ReplayProcessor;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.function.Supplier;

public class ElementsStream
{
    public static <V> Flowable<V> takeElements(final Supplier<RFuture<V>> callable) {
        final ReplayProcessor<V> p = ReplayProcessor.create();
        return p.doOnRequest(new LongConsumer() {
            @Override
            public void accept(final long n) throws Exception {
                final AtomicLong counter = new AtomicLong(n);
                final AtomicReference<RFuture<V>> futureRef = new AtomicReference<RFuture<V>>();
                take(callable, p, counter, (AtomicReference<RFuture<Object>>)futureRef);
                p.doOnCancel(new Action() {
                    @Override
                    public void run() throws Exception {
                        futureRef.get().cancel(true);
                    }
                });
            }
        });
    }
    
    private static <V> void take(final Supplier<RFuture<V>> factory, final ReplayProcessor<V> p, final AtomicLong counter, final AtomicReference<RFuture<V>> futureRef) {
        final RFuture<V> future = factory.get();
        futureRef.set(future);
        future.whenComplete((res, e) -> {
            if (e != null) {
                p.onError(e);
            }
            else {
                p.onNext(res);
                if (counter.decrementAndGet() == 0L) {
                    p.onComplete();
                }
                take(factory, p, counter, (AtomicReference<RFuture<Object>>)futureRef);
            }
        });
    }
}

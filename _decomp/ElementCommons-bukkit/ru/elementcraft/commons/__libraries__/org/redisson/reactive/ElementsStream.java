// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.reactive;

import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Flux;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.FluxSink;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.concurrent.Callable;

public class ElementsStream
{
    private static <V> void take(final Callable<RFuture<V>> factory, final FluxSink<V> emitter, final AtomicLong counter, final AtomicReference<RFuture<V>> futureRef) {
        RFuture<V> future;
        try {
            future = factory.call();
        }
        catch (final Exception e) {
            emitter.error(e);
            return;
        }
        futureRef.set(future);
        final Exception e;
        future.whenComplete((res, e) -> {
            if (e != null) {
                emitter.error(e);
            }
            else {
                emitter.next(res);
                if (counter.decrementAndGet() != 0L) {
                    take(factory, emitter, counter, (AtomicReference<RFuture<Object>>)futureRef);
                }
            }
        });
    }
    
    public static <V> Flux<V> takeElements(final Callable<RFuture<V>> callable) {
        return Flux.create(emitter -> {
            final AtomicReference<RFuture<Object>> futureRef = new AtomicReference<RFuture<Object>>();
            emitter.onRequest(n -> {
                final AtomicLong counter = new AtomicLong(n);
                take(callable, emitter, counter, (AtomicReference<RFuture<Object>>)futureRef);
                return;
            });
            emitter.onDispose(() -> futureRef.get().cancel(true));
        });
    }
}

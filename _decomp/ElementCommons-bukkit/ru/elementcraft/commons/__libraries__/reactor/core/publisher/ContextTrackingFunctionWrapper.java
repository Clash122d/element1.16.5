// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.CorePublisher;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import java.util.function.Function;

class ContextTrackingFunctionWrapper<T, V> implements Function<Publisher<T>, CorePublisher<V>>
{
    static final String CONTEXT_MARKER_PREFIX = "ru.elementcraft.commons.__libraries__.reactor.core.context.marker.";
    final Function<? super Publisher<T>, ? extends Publisher<V>> transformer;
    final String marker;
    
    ContextTrackingFunctionWrapper(final Function<? super Publisher<T>, ? extends Publisher<V>> transformer) {
        this(transformer, transformer.toString());
    }
    
    ContextTrackingFunctionWrapper(final Function<? super Publisher<T>, ? extends Publisher<V>> transformer, final String marker) {
        this.transformer = transformer;
        this.marker = marker;
    }
    
    @Override
    public CorePublisher<V> apply(Publisher<T> source) {
        final String key = "ru.elementcraft.commons.__libraries__.reactor.core.context.marker." + System.identityHashCode(source);
        source = (Publisher)Operators.liftPublisher((p, actual) -> {
            final Context ctx = actual.currentContext();
            if (!ctx.hasKey(key)) {
                new IllegalStateException("Context loss after applying " + this.marker);
                throw;
            }
            else {
                final Context newContext = ctx.delete(key);
                return new FluxContextWrite.ContextWriteSubscriber(actual, newContext);
            }
        }).apply((Publisher<Object>)source);
        final Publisher<V> result = (Publisher<V>)this.transformer.apply(source);
        return new CorePublisher<V>() {
            @Override
            public void subscribe(final CoreSubscriber<? super V> actual) {
                final Context ctx = actual.currentContext().put(key, true);
                final CoreSubscriber<V> subscriber = new FluxContextWrite.ContextWriteSubscriber<V>(actual, ctx);
                if (result instanceof CorePublisher) {
                    ((CorePublisher)result).subscribe(subscriber);
                }
                else {
                    result.subscribe(subscriber);
                }
            }
            
            @Override
            public void subscribe(final Subscriber<? super V> subscriber) {
                this.subscribe(Operators.toCoreSubscriber((Subscriber<? super Object>)subscriber));
            }
        };
    }
}

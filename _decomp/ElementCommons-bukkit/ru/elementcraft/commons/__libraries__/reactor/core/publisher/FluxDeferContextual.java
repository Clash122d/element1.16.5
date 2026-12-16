// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.reactor.util.context.ContextView;
import java.util.function.Function;

final class FluxDeferContextual<T> extends Flux<T> implements SourceProducer<T>
{
    final Function<ContextView, ? extends Publisher<? extends T>> contextualPublisherFactory;
    
    FluxDeferContextual(final Function<ContextView, ? extends Publisher<? extends T>> contextualPublisherFactory) {
        this.contextualPublisherFactory = Objects.requireNonNull(contextualPublisherFactory, "contextualPublisherFactory");
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super T> actual) {
        final Context ctx = actual.currentContext();
        Publisher<? extends T> p;
        try {
            p = Objects.requireNonNull((Publisher<? extends T>)this.contextualPublisherFactory.apply(ctx.readOnly()), "The Publisher returned by the contextualPublisherFactory is null");
        }
        catch (final Throwable e) {
            Operators.error(actual, Operators.onOperatorError(e, ctx));
            return;
        }
        Operators.toFluxOrMono(p).subscribe(actual);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
}

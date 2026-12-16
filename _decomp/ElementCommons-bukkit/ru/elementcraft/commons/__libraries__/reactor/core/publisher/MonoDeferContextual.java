// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.reactor.util.context.ContextView;
import java.util.function.Function;

final class MonoDeferContextual<T> extends Mono<T> implements SourceProducer<T>
{
    final Function<ContextView, ? extends Mono<? extends T>> contextualMonoFactory;
    
    MonoDeferContextual(final Function<ContextView, ? extends Mono<? extends T>> contextualMonoFactory) {
        this.contextualMonoFactory = Objects.requireNonNull(contextualMonoFactory, "contextualMonoFactory");
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super T> actual) {
        final Context ctx = actual.currentContext();
        Mono<? extends T> p;
        try {
            p = Objects.requireNonNull((Mono<? extends T>)this.contextualMonoFactory.apply(ctx), "The Mono returned by the contextualMonoFactory is null");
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

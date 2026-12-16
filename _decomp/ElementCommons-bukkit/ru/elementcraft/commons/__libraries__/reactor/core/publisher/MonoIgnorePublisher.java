// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.CorePublisher;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;

final class MonoIgnorePublisher<T> extends Mono<T> implements Scannable, OptimizableOperator<T, T>
{
    final Publisher<? extends T> source;
    @Nullable
    final OptimizableOperator<?, T> optimizableOperator;
    
    MonoIgnorePublisher(final Publisher<? extends T> source) {
        this.source = (Publisher<? extends T>)Operators.toFluxOrMono((Publisher<Object>)Objects.requireNonNull((Publisher<T>)source, "publisher"));
        if (source instanceof OptimizableOperator) {
            final OptimizableOperator<?, T> optimSource = (OptimizableOperator)source;
            this.optimizableOperator = optimSource;
        }
        else {
            this.optimizableOperator = null;
        }
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super T> actual) {
        try {
            this.source.subscribe(this.subscribeOrReturn(actual));
        }
        catch (final Throwable e) {
            Operators.error(actual, Operators.onOperatorError(e, actual.currentContext()));
        }
    }
    
    @Override
    public final CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> actual) throws Throwable {
        return new MonoIgnoreElements.IgnoreElementsSubscriber<Object>(actual);
    }
    
    @Override
    public final CorePublisher<? extends T> source() {
        return (CorePublisher<? extends T>)this;
    }
    
    @Override
    public final OptimizableOperator<?, ? extends T> nextOptimizableSource() {
        return (OptimizableOperator<?, ? extends T>)this.optimizableOperator;
    }
    
    @Nullable
    @Override
    public Object scanUnsafe(final Attr key) {
        if (key == Attr.PARENT) {
            return this.source;
        }
        if (key == Attr.RUN_STYLE) {
            return Attr.RunStyle.SYNC;
        }
        if (key == InternalProducerAttr.INSTANCE) {
            return true;
        }
        return null;
    }
}

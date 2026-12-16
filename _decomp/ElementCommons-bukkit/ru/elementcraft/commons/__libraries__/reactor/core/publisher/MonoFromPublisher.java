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

final class MonoFromPublisher<T> extends Mono<T> implements Scannable, OptimizableOperator<T, T>
{
    final Publisher<? extends T> source;
    @Nullable
    final OptimizableOperator<?, T> optimizableOperator;
    
    MonoFromPublisher(final Publisher<? extends T> source) {
        this.source = Objects.requireNonNull(source, "publisher");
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
            CoreSubscriber<? super T> subscriber = this.subscribeOrReturn(actual);
            if (subscriber == null) {
                return;
            }
            subscriber = Operators.restoreContextOnSubscriberIfPublisherNonInternal(this.source, subscriber);
            this.source.subscribe(subscriber);
        }
        catch (final Throwable e) {
            Operators.error(actual, Operators.onOperatorError(e, actual.currentContext()));
        }
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> actual) throws Throwable {
        return new MonoNext.NextSubscriber<Object>(actual);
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

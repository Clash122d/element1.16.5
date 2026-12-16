// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.CorePublisher;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;

abstract class FluxFromMonoOperator<I, O> extends Flux<O> implements Scannable, OptimizableOperator<O, I>
{
    protected final Mono<? extends I> source;
    @Nullable
    final OptimizableOperator<?, I> optimizableOperator;
    
    protected FluxFromMonoOperator(final Mono<? extends I> source) {
        this.source = Objects.requireNonNull(source);
        if (source instanceof OptimizableOperator) {
            final OptimizableOperator<?, I> optimSource = (OptimizableOperator)source;
            this.optimizableOperator = optimSource;
        }
        else {
            this.optimizableOperator = null;
        }
    }
    
    @Nullable
    @Override
    public Object scanUnsafe(final Attr key) {
        if (key == Attr.PREFETCH) {
            return this.getPrefetch();
        }
        if (key == Attr.PARENT) {
            return this.source;
        }
        if (key == InternalProducerAttr.INSTANCE) {
            return true;
        }
        return null;
    }
    
    @Override
    public final void subscribe(CoreSubscriber<? super O> subscriber) {
        OptimizableOperator operator = this;
        try {
            while (true) {
                subscriber = operator.subscribeOrReturn(subscriber);
                if (subscriber == null) {
                    return;
                }
                final OptimizableOperator newSource = operator.nextOptimizableSource();
                if (newSource == null) {
                    subscriber = Operators.restoreContextOnSubscriberIfPublisherNonInternal(operator.source(), subscriber);
                    operator.source().subscribe(subscriber);
                    return;
                }
                operator = newSource;
            }
        }
        catch (final Throwable e) {
            Operators.reportThrowInSubscribe(subscriber, e);
        }
    }
    
    @Nullable
    @Override
    public abstract CoreSubscriber<? super I> subscribeOrReturn(final CoreSubscriber<? super O> p0) throws Throwable;
    
    @Override
    public final CorePublisher<? extends I> source() {
        return this.source;
    }
    
    @Override
    public final OptimizableOperator<?, ? extends I> nextOptimizableSource() {
        return (OptimizableOperator<?, ? extends I>)this.optimizableOperator;
    }
}

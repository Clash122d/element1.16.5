// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.CorePublisher;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;

abstract class InternalConnectableFluxOperator<I, O> extends ConnectableFlux<O> implements Scannable, OptimizableOperator<O, I>
{
    final ConnectableFlux<I> source;
    @Nullable
    final OptimizableOperator<?, I> optimizableOperator;
    
    public InternalConnectableFluxOperator(final ConnectableFlux<I> source) {
        this.source = source;
        if (source instanceof OptimizableOperator) {
            final OptimizableOperator<?, I> optimSource = (OptimizableOperator)source;
            this.optimizableOperator = optimSource;
        }
        else {
            this.optimizableOperator = null;
        }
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
        return (CorePublisher<? extends I>)this.source;
    }
    
    @Override
    public final OptimizableOperator<?, ? extends I> nextOptimizableSource() {
        return (OptimizableOperator<?, ? extends I>)this.optimizableOperator;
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
}

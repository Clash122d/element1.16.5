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
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;

final class MonoSourceFuseable<I> extends Mono<I> implements Fuseable, Scannable, OptimizableOperator<I, I>
{
    final Publisher<? extends I> source;
    @Nullable
    final OptimizableOperator<?, I> optimizableOperator;
    
    MonoSourceFuseable(final Publisher<? extends I> source) {
        this.source = Objects.requireNonNull(source);
        if (source instanceof OptimizableOperator) {
            final OptimizableOperator<?, I> optimSource = (OptimizableOperator)source;
            this.optimizableOperator = optimSource;
        }
        else {
            this.optimizableOperator = null;
        }
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super I> actual) {
        this.source.subscribe(actual);
    }
    
    @Override
    public final CoreSubscriber<? super I> subscribeOrReturn(final CoreSubscriber<? super I> actual) {
        return actual;
    }
    
    @Override
    public final CorePublisher<? extends I> source() {
        return (CorePublisher<? extends I>)this;
    }
    
    @Override
    public final OptimizableOperator<?, ? extends I> nextOptimizableSource() {
        return (OptimizableOperator<?, ? extends I>)this.optimizableOperator;
    }
    
    @Nullable
    @Override
    public Object scanUnsafe(final Attr key) {
        if (key == Attr.PARENT) {
            return this.source;
        }
        if (key == Attr.RUN_STYLE) {
            return Scannable.from(this.source).scanUnsafe(key);
        }
        return null;
    }
}

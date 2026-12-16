// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;

final class ParallelLiftFuseable<I, O> extends ParallelFlux<O> implements Scannable, Fuseable
{
    final Operators.LiftFunction<I, O> liftFunction;
    final ParallelFlux<I> source;
    
    ParallelLiftFuseable(final ParallelFlux<I> p, final Operators.LiftFunction<I, O> liftFunction) {
        this.source = ParallelFlux.from((ParallelFlux<I>)Objects.requireNonNull((ParallelFlux<T>)p, "source"));
        this.liftFunction = liftFunction;
    }
    
    @Override
    public int getPrefetch() {
        return this.source.getPrefetch();
    }
    
    @Override
    public int parallelism() {
        return this.source.parallelism();
    }
    
    @Nullable
    @Override
    public Object scanUnsafe(final Attr key) {
        if (key == Attr.PARENT) {
            return this.source;
        }
        if (key == Attr.PREFETCH) {
            return this.getPrefetch();
        }
        if (key == Attr.RUN_STYLE) {
            return Scannable.from(this.source).scanUnsafe(key);
        }
        if (key == Attr.LIFTER) {
            return this.liftFunction.name;
        }
        if (key == InternalProducerAttr.INSTANCE) {
            return true;
        }
        return null;
    }
    
    @Override
    public String stepName() {
        if (this.source instanceof Scannable) {
            return Scannable.from(this.source).stepName();
        }
        return super.stepName();
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super O>[] s) {
        final CoreSubscriber<? super I>[] subscribers = new CoreSubscriber[this.parallelism()];
        for (int i = 0; i < subscribers.length; ++i) {
            final CoreSubscriber<? super O> actual = s[i];
            CoreSubscriber<? super I> converted = Objects.requireNonNull((CoreSubscriber<? super I>)this.liftFunction.lifter.apply(this.source, Operators.restoreContextOnSubscriberIfAutoCPEnabled(this.source, (CoreSubscriber<? super Object>)actual)), "Lifted subscriber MUST NOT be null");
            Objects.requireNonNull(converted, "Lifted subscriber MUST NOT be null");
            if (actual instanceof QueueSubscription && !(converted instanceof QueueSubscription)) {
                converted = new FluxHide.SuppressFuseableSubscriber<Object>(converted);
            }
            subscribers[i] = converted;
        }
        this.source.subscribe(subscribers);
    }
}

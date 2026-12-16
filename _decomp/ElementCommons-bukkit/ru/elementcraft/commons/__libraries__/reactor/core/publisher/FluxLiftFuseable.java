// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;

final class FluxLiftFuseable<I, O> extends InternalFluxOperator<I, O> implements Fuseable
{
    final Operators.LiftFunction<I, O> liftFunction;
    
    FluxLiftFuseable(final Publisher<I> p, final Operators.LiftFunction<I, O> liftFunction) {
        super(Flux.from((Publisher<? extends I>)p));
        this.liftFunction = liftFunction;
    }
    
    @Override
    public String stepName() {
        if (this.source instanceof Scannable) {
            return Scannable.from(this.source).stepName();
        }
        return super.stepName();
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.from(this.source).scanUnsafe(key);
        }
        if (key == Scannable.Attr.LIFTER) {
            return this.liftFunction.name;
        }
        return super.scanUnsafe(key);
    }
    
    @Override
    public CoreSubscriber<? super I> subscribeOrReturn(final CoreSubscriber<? super O> actual) {
        CoreSubscriber<? super I> input = (CoreSubscriber<? super I>)this.liftFunction.lifter.apply(this.source, Operators.restoreContextOnSubscriberIfAutoCPEnabled(this.source, (CoreSubscriber<? super Object>)actual));
        Objects.requireNonNull(input, "Lifted subscriber MUST NOT be null");
        if (actual instanceof QueueSubscription && !(input instanceof QueueSubscription)) {
            input = new FluxHide.SuppressFuseableSubscriber<Object>(input);
        }
        return Operators.restoreContextOnSubscriberIfAutoCPEnabled(this, (CoreSubscriber<? super Object>)input);
    }
}

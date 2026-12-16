// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposable;
import java.util.function.Consumer;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;

final class ConnectableLiftFuseable<I, O> extends InternalConnectableFluxOperator<I, O> implements Scannable, Fuseable
{
    final Operators.LiftFunction<I, O> liftFunction;
    
    ConnectableLiftFuseable(final ConnectableFlux<I> p, final Operators.LiftFunction<I, O> liftFunction) {
        super(Objects.requireNonNull(p, "source"));
        this.liftFunction = liftFunction;
    }
    
    @Override
    public int getPrefetch() {
        return this.source.getPrefetch();
    }
    
    @Override
    public void connect(final Consumer<? super Disposable> cancelSupport) {
        this.source.connect(cancelSupport);
    }
    
    @Nullable
    @Override
    public Object scanUnsafe(final Attr key) {
        if (key == Attr.PREFETCH) {
            return this.source.getPrefetch();
        }
        if (key == Attr.PARENT) {
            return this.source;
        }
        if (key == Attr.RUN_STYLE) {
            return Scannable.from(this.source).scanUnsafe(key);
        }
        if (key == Attr.LIFTER) {
            return this.liftFunction.name;
        }
        return super.scanUnsafe(key);
    }
    
    @Override
    public String stepName() {
        if (this.source instanceof Scannable) {
            return Scannable.from(this.source).stepName();
        }
        return super.stepName();
    }
    
    @Override
    public final CoreSubscriber<? super I> subscribeOrReturn(final CoreSubscriber<? super O> actual) {
        CoreSubscriber<? super I> input = (CoreSubscriber<? super I>)this.liftFunction.lifter.apply(this.source, Operators.restoreContextOnSubscriberIfAutoCPEnabled(this.source, (CoreSubscriber<? super Object>)actual));
        Objects.requireNonNull(input, "Lifted subscriber MUST NOT be null");
        if (actual instanceof QueueSubscription && !(input instanceof QueueSubscription)) {
            input = new FluxHide.SuppressFuseableSubscriber<Object>(input);
        }
        return input;
    }
}

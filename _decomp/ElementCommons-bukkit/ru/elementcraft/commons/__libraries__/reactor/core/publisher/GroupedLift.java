// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;

final class GroupedLift<K, I, O> extends GroupedFlux<K, O> implements Scannable
{
    final Operators.LiftFunction<I, O> liftFunction;
    final GroupedFlux<K, I> source;
    
    GroupedLift(final GroupedFlux<K, I> p, final Operators.LiftFunction<I, O> liftFunction) {
        this.source = Objects.requireNonNull(p, "source");
        this.liftFunction = liftFunction;
    }
    
    @Override
    public int getPrefetch() {
        return this.source.getPrefetch();
    }
    
    @Override
    public K key() {
        return this.source.key();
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
    public void subscribe(final CoreSubscriber<? super O> actual) {
        final CoreSubscriber<? super I> input = (CoreSubscriber<? super I>)this.liftFunction.lifter.apply(this.source, Operators.restoreContextOnSubscriberIfAutoCPEnabled(this.source, (CoreSubscriber<? super Object>)actual));
        Objects.requireNonNull(input, "Lifted subscriber MUST NOT be null");
        this.source.subscribe((CoreSubscriber<? super Object>)input);
    }
}

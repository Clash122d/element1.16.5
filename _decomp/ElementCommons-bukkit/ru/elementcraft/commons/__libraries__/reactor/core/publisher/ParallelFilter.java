// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.function.Predicate;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;

final class ParallelFilter<T> extends ParallelFlux<T> implements Scannable
{
    final ParallelFlux<T> source;
    final Predicate<? super T> predicate;
    
    ParallelFilter(final ParallelFlux<T> source, final Predicate<? super T> predicate) {
        this.source = ParallelFlux.from(source);
        this.predicate = predicate;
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
            return Attr.RunStyle.SYNC;
        }
        if (key == InternalProducerAttr.INSTANCE) {
            return true;
        }
        return null;
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super T>[] subscribers) {
        if (!this.validate(subscribers)) {
            return;
        }
        final int n = subscribers.length;
        final CoreSubscriber<? super T>[] parents = new CoreSubscriber[n];
        final boolean conditional = subscribers[0] instanceof Fuseable.ConditionalSubscriber;
        for (int i = 0; i < n; ++i) {
            if (conditional) {
                parents[i] = new FluxFilter.FilterConditionalSubscriber<Object>((Fuseable.ConditionalSubscriber)subscribers[i], this.predicate);
            }
            else {
                parents[i] = new FluxFilter.FilterSubscriber<Object>(subscribers[i], this.predicate);
            }
        }
        this.source.subscribe(parents);
    }
    
    @Override
    public int parallelism() {
        return this.source.parallelism();
    }
}

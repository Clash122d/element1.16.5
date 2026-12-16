// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;

final class ParallelMap<T, R> extends ParallelFlux<R> implements Scannable
{
    final ParallelFlux<T> source;
    final Function<? super T, ? extends R> mapper;
    
    ParallelMap(final ParallelFlux<T> source, final Function<? super T, ? extends R> mapper) {
        this.source = ParallelFlux.from(source);
        this.mapper = mapper;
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
    public void subscribe(final CoreSubscriber<? super R>[] subscribers) {
        if (!this.validate(subscribers)) {
            return;
        }
        final int n = subscribers.length;
        final CoreSubscriber<? super T>[] parents = new CoreSubscriber[n];
        final boolean conditional = subscribers[0] instanceof Fuseable.ConditionalSubscriber;
        for (int i = 0; i < n; ++i) {
            if (conditional) {
                parents[i] = new FluxMap.MapConditionalSubscriber<Object, Object>((Fuseable.ConditionalSubscriber)subscribers[i], this.mapper);
            }
            else {
                parents[i] = new FluxMap.MapSubscriber<Object, Object>(subscribers[i], this.mapper);
            }
        }
        this.source.subscribe(parents);
    }
    
    @Override
    public int parallelism() {
        return this.source.parallelism();
    }
}

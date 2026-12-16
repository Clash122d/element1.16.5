// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.Objects;
import java.util.Queue;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;

final class ParallelConcatMap<T, R> extends ParallelFlux<R> implements Scannable
{
    final ParallelFlux<T> source;
    final Function<? super T, ? extends Publisher<? extends R>> mapper;
    final Supplier<? extends Queue<T>> queueSupplier;
    final int prefetch;
    final FluxConcatMap.ErrorMode errorMode;
    
    ParallelConcatMap(final ParallelFlux<T> source, final Function<? super T, ? extends Publisher<? extends R>> mapper, final Supplier<? extends Queue<T>> queueSupplier, final int prefetch, final FluxConcatMap.ErrorMode errorMode) {
        this.source = ParallelFlux.from(source);
        this.mapper = Objects.requireNonNull(mapper, "mapper");
        this.queueSupplier = Objects.requireNonNull(queueSupplier, "queueSupplier");
        this.prefetch = prefetch;
        this.errorMode = Objects.requireNonNull(errorMode, "errorMode");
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
        if (key == Attr.DELAY_ERROR) {
            return this.errorMode != FluxConcatMap.ErrorMode.IMMEDIATE;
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
    public int getPrefetch() {
        return this.prefetch;
    }
    
    @Override
    public int parallelism() {
        return this.source.parallelism();
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super R>[] subscribers) {
        if (!this.validate(subscribers)) {
            return;
        }
        final int n = subscribers.length;
        final CoreSubscriber<T>[] parents = new CoreSubscriber[n];
        for (int i = 0; i < n; ++i) {
            parents[i] = FluxConcatMap.subscriber((CoreSubscriber<? super Object>)subscribers[i], (Function<? super T, ? extends Publisher<?>>)this.mapper, this.queueSupplier, this.prefetch, this.errorMode);
        }
        this.source.subscribe(parents);
    }
}

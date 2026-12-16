// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;

final class ParallelFluxHide<T> extends ParallelFlux<T> implements Scannable
{
    final ParallelFlux<T> source;
    
    ParallelFluxHide(final ParallelFlux<T> source) {
        this.source = ParallelFlux.from(source);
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
        for (int i = 0; i < n; ++i) {
            parents[i] = new FluxHide.HideSubscriber<Object>(subscribers[i]);
        }
        this.source.subscribe(parents);
    }
}

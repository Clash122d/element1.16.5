// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.Queue;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.reactor.core.scheduler.Scheduler;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;

final class ParallelRunOn<T> extends ParallelFlux<T> implements Scannable
{
    final ParallelFlux<? extends T> source;
    final Scheduler scheduler;
    final int prefetch;
    final Supplier<Queue<T>> queueSupplier;
    
    ParallelRunOn(final ParallelFlux<? extends T> parent, final Scheduler scheduler, final int prefetch, final Supplier<Queue<T>> queueSupplier) {
        if (prefetch <= 0) {
            throw new IllegalArgumentException("prefetch > 0 required but it was " + prefetch);
        }
        this.source = ParallelFlux.from(parent);
        this.scheduler = scheduler;
        this.prefetch = prefetch;
        this.queueSupplier = queueSupplier;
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
            return Attr.RunStyle.ASYNC;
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
        final CoreSubscriber<T>[] parents = new CoreSubscriber[n];
        final boolean conditional = subscribers[0] instanceof Fuseable.ConditionalSubscriber;
        for (int i = 0; i < n; ++i) {
            final Scheduler.Worker w = this.scheduler.createWorker();
            if (conditional) {
                parents[i] = new FluxPublishOn.PublishOnConditionalSubscriber<T>((Fuseable.ConditionalSubscriber)subscribers[i], this.scheduler, w, true, this.prefetch, this.prefetch, this.queueSupplier);
            }
            else {
                parents[i] = new FluxPublishOn.PublishOnSubscriber<T>(subscribers[i], this.scheduler, w, true, this.prefetch, this.prefetch, this.queueSupplier);
            }
        }
        this.source.subscribe(parents);
    }
    
    @Override
    public int getPrefetch() {
        return this.prefetch;
    }
    
    @Override
    public int parallelism() {
        return this.source.parallelism();
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;

final class ParallelFluxOnAssembly<T> extends ParallelFlux<T> implements Fuseable, AssemblyOp, Scannable
{
    final ParallelFlux<T> source;
    final FluxOnAssembly.AssemblySnapshot stacktrace;
    
    ParallelFluxOnAssembly(final ParallelFlux<T> source, final FluxOnAssembly.AssemblySnapshot stacktrace) {
        this.source = ParallelFlux.from(source);
        this.stacktrace = stacktrace;
    }
    
    @Override
    public int getPrefetch() {
        return this.source.getPrefetch();
    }
    
    @Override
    public int parallelism() {
        return this.source.parallelism();
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super T>[] subscribers) {
        if (!this.validate(subscribers)) {
            return;
        }
        final int n = subscribers.length;
        final CoreSubscriber<? super T>[] parents = new CoreSubscriber[n];
        for (int i = 0; i < n; ++i) {
            CoreSubscriber<? super T> s = subscribers[i];
            if (s instanceof ConditionalSubscriber) {
                final ConditionalSubscriber<? super T> cs = (ConditionalSubscriber)s;
                s = new FluxOnAssembly.OnAssemblyConditionalSubscriber<Object>(cs, this.stacktrace, this.source, this);
            }
            else {
                s = new FluxOnAssembly.OnAssemblySubscriber<Object>(s, this.stacktrace, this.source, this);
            }
            parents[i] = s;
        }
        this.source.subscribe(parents);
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
        if (key == Attr.ACTUAL_METADATA) {
            return !this.stacktrace.isCheckpoint;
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
    public String stepName() {
        return this.stacktrace.operatorAssemblyInformation();
    }
    
    @Override
    public String toString() {
        return this.stacktrace.operatorAssemblyInformation();
    }
}

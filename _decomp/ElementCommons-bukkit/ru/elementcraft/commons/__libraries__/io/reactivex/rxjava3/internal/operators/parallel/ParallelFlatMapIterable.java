// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.parallel;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableFlattenIterable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.parallel.ParallelFlowable;

public final class ParallelFlatMapIterable<T, R> extends ParallelFlowable<R>
{
    final ParallelFlowable<T> source;
    final Function<? super T, ? extends Iterable<? extends R>> mapper;
    final int prefetch;
    
    public ParallelFlatMapIterable(final ParallelFlowable<T> source, final Function<? super T, ? extends Iterable<? extends R>> mapper, final int prefetch) {
        this.source = source;
        this.mapper = mapper;
        this.prefetch = prefetch;
    }
    
    @Override
    public int parallelism() {
        return this.source.parallelism();
    }
    
    @Override
    public void subscribe(Subscriber<? super R>[] subscribers) {
        subscribers = RxJavaPlugins.onSubscribe((ParallelFlowable<Object>)this, (Subscriber<? super Object>[])subscribers);
        if (!this.validate(subscribers)) {
            return;
        }
        final int n = subscribers.length;
        final Subscriber<T>[] parents = new Subscriber[n];
        for (int i = 0; i < n; ++i) {
            parents[i] = FlowableFlattenIterable.subscribe((Subscriber<? super Object>)subscribers[i], (Function<? super T, ? extends Iterable<?>>)this.mapper, this.prefetch);
        }
        this.source.subscribe(parents);
    }
}

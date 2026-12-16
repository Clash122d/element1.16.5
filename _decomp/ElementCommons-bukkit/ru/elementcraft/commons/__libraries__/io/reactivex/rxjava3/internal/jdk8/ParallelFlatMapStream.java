// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.jdk8;

import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import java.util.stream.Stream;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.parallel.ParallelFlowable;

public final class ParallelFlatMapStream<T, R> extends ParallelFlowable<R>
{
    final ParallelFlowable<T> source;
    final Function<? super T, ? extends Stream<? extends R>> mapper;
    final int prefetch;
    
    public ParallelFlatMapStream(final ParallelFlowable<T> source, final Function<? super T, ? extends Stream<? extends R>> mapper, final int prefetch) {
        this.source = source;
        this.mapper = mapper;
        this.prefetch = prefetch;
    }
    
    @Override
    public int parallelism() {
        return this.source.parallelism();
    }
    
    @Override
    public void subscribe(final Subscriber<? super R>[] subscribers) {
        if (!this.validate(subscribers)) {
            return;
        }
        final int n = subscribers.length;
        final Subscriber<T>[] parents = new Subscriber[n];
        for (int i = 0; i < n; ++i) {
            parents[i] = FlowableFlatMapStream.subscribe((Subscriber<? super Object>)subscribers[i], (Function<? super T, ? extends Stream<?>>)this.mapper, this.prefetch);
        }
        this.source.subscribe(parents);
    }
}

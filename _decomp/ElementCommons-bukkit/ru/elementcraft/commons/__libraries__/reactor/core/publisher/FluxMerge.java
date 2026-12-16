// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import java.util.function.IntFunction;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import java.util.Queue;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;

final class FluxMerge<T> extends Flux<T> implements SourceProducer<T>
{
    final Publisher<? extends T>[] sources;
    final boolean delayError;
    final int maxConcurrency;
    final Supplier<? extends Queue<T>> mainQueueSupplier;
    final int prefetch;
    final Supplier<? extends Queue<T>> innerQueueSupplier;
    
    FluxMerge(final Publisher<? extends T>[] sources, final boolean delayError, final int maxConcurrency, final Supplier<? extends Queue<T>> mainQueueSupplier, final int prefetch, final Supplier<? extends Queue<T>> innerQueueSupplier) {
        if (prefetch <= 0) {
            throw new IllegalArgumentException("prefetch > 0 required but it was " + prefetch);
        }
        if (maxConcurrency <= 0) {
            throw new IllegalArgumentException("maxConcurrency > 0 required but it was " + maxConcurrency);
        }
        Operators.toFluxOrMono((Publisher<?>[])(this.sources = Objects.requireNonNull(sources, "sources")));
        this.delayError = delayError;
        this.maxConcurrency = maxConcurrency;
        this.prefetch = prefetch;
        this.mainQueueSupplier = Objects.requireNonNull(mainQueueSupplier, "mainQueueSupplier");
        this.innerQueueSupplier = Objects.requireNonNull(innerQueueSupplier, "innerQueueSupplier");
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super T> actual) {
        final FluxFlatMap.FlatMapMain<Publisher<? extends T>, T> merger = new FluxFlatMap.FlatMapMain<Publisher<? extends T>, T>(actual, Flux.identityFunction(), this.delayError, this.maxConcurrency, this.mainQueueSupplier, this.prefetch, this.innerQueueSupplier);
        merger.onSubscribe(new FluxArray.ArraySubscription<Object>((CoreSubscriber<?>)merger, (Object[])this.sources));
    }
    
    FluxMerge<T> mergeAdditionalSource(final Publisher<? extends T> source, final IntFunction<Supplier<? extends Queue<T>>> newQueueSupplier) {
        final int n = this.sources.length;
        final Publisher<? extends T>[] newArray = new Publisher[n + 1];
        System.arraycopy(this.sources, 0, newArray, 0, n);
        newArray[n] = source;
        int mc = this.maxConcurrency;
        Supplier<? extends Queue<T>> newMainQueue;
        if (mc != Integer.MAX_VALUE) {
            ++mc;
            newMainQueue = newQueueSupplier.apply(mc);
        }
        else {
            newMainQueue = this.mainQueueSupplier;
        }
        return new FluxMerge<T>(newArray, this.delayError, mc, newMainQueue, this.prefetch, this.innerQueueSupplier);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.DELAY_ERROR) {
            return this.delayError;
        }
        if (key == Scannable.Attr.PREFETCH) {
            return this.prefetch;
        }
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
}
